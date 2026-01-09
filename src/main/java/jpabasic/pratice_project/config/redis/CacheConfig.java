package jpabasic.pratice_project.config.redis;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.support.NoOpCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;
import org.springframework.data.redis.serializer.StringRedisSerializer;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

@Configuration
public class CacheConfig {

    @Bean
    @ConditionalOnProperty(name = "cache.enabled", havingValue = "false")
    public CacheManager noOpCacheManager() {
        return new NoOpCacheManager();
    }

    @Configuration
    @EnableCaching
    @ConditionalOnProperty(name = "cache.enabled", havingValue = "true", matchIfMissing = true)
    static class RedisCacheEnabledConfig {

        @Value("${cache.rank-daily-ttl-seconds:10}")
        private long rankDailyTtlSeconds;

        @Bean
        public CacheManager redisCacheManager(RedisConnectionFactory connectionFactory) {
            RedisCacheConfiguration base = RedisCacheConfiguration.defaultCacheConfig()
                    .serializeKeysWith(
                            RedisSerializationContext.SerializationPair.fromSerializer(new StringRedisSerializer())
                    )
                    .serializeValuesWith(
                            RedisSerializationContext.SerializationPair.fromSerializer(new GenericJackson2JsonRedisSerializer())
                    );

            Map<String, RedisCacheConfiguration> configs = new HashMap<>();
            configs.put("rank:daily", base.entryTtl(Duration.ofSeconds(rankDailyTtlSeconds)));

            return RedisCacheManager.builder(connectionFactory)
                    .cacheDefaults(base)
                    .withInitialCacheConfigurations(configs)
                    .build();
        }
    }
}
