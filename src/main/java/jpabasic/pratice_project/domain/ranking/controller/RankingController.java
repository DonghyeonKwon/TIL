package jpabasic.pratice_project.domain.ranking.controller;

import jpabasic.pratice_project.domain.ranking.dto.DailyRankingRow;
import jpabasic.pratice_project.domain.ranking.service.RankingService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/rankings")
public class RankingController {

    private final RankingService rankingService;

    @GetMapping("/daily")
    public List<DailyRankingRow> daily(
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            @RequestParam(defaultValue = "100") int limit
    ) {
        LocalDate target = (date != null) ? date : LocalDate.now();
        int safeLimit = Math.min(Math.max(limit, 1), 500);
        return rankingService.getDailyRanking(target, safeLimit);
    }
}
