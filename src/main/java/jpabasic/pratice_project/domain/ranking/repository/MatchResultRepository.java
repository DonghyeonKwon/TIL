package jpabasic.pratice_project.domain.ranking.repository;

import io.lettuce.core.dynamic.annotation.Param;
import jpabasic.pratice_project.domain.ranking.dto.DailyRankingRow;
import jpabasic.pratice_project.domain.ranking.entity.MatchResult;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;

public interface MatchResultRepository extends JpaRepository<MatchResult, Long> {
    @Query("""
        select new jpabasic.pratice_project.domain.ranking.dto.DailyRankingRow(
            u.id,
            u.nickname,
            sum(mr.score),
            count(mr.id)
        )
        from MatchResult mr
        join mr.match m
        join mr.user u
        where m.playedAt >= :start and m.playedAt < :end
        group by u.id, u.nickname
        order by sum(mr.score) desc
    """)
    List<DailyRankingRow> findDailyRanking(
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end,
            Pageable pageable
    );
}
