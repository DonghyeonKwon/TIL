package jpabasic.pratice_project.domain.ranking.service;

import jpabasic.pratice_project.domain.ranking.dto.DailyRankingRow;

import java.time.LocalDate;
import java.util.List;

public interface RankingService {
    List<DailyRankingRow> getDailyRanking(LocalDate date, int limit);
}
