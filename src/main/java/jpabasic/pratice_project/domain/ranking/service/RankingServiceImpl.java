package jpabasic.pratice_project.domain.ranking.service;


import jpabasic.pratice_project.domain.ranking.dto.DailyRankingRow;
import jpabasic.pratice_project.domain.ranking.repository.MatchResultRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RankingServiceImpl implements RankingService{

    private final MatchResultRepository matchResultRepository;

    @Override
    @Cacheable(
            cacheNames = "rank:daily",
            key = "'date:' + #date + ':limit:' + #limit",
            sync = true
    )
    public List<DailyRankingRow> getDailyRanking(LocalDate date, int limit) {
        LocalDateTime start = date.atStartOfDay();
        LocalDateTime end = date.plusDays(1).atStartOfDay();

        return matchResultRepository.findDailyRanking(
                start,
                end,
                PageRequest.of(0, limit)
        );
    }
}
