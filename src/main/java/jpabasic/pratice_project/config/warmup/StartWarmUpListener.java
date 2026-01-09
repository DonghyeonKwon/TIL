package jpabasic.pratice_project.config.warmup;

import jpabasic.pratice_project.domain.ranking.service.RankingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class StartWarmUpListener {
    private final RankingService rankingService;

    @EventListener(ApplicationReadyEvent.class)
    public void warmUo() {
        LocalDate today = LocalDate.parse("2025-12-30");
        List<Integer> limits = List.of(100);

        long start = System.currentTimeMillis();

        for (int limit : limits) {
            try {
                rankingService.getDailyRanking(today, limit);
                log.info("Cache warmup done: date={}, limit={}", today, limit);
            } catch (Exception e) {
                log.warn("Cache warmup failed: date={}, limit={}, err={}", today, limit, e.toString());
            }
        }

        log.info("Cache warmup finished in {} ms", System.currentTimeMillis() - start);
    }
}
