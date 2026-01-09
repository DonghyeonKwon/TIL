package jpabasic.pratice_project.domain.ranking.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class DailyRankingRow {
    private Long userId;
    private String nickname;
    private Long totalScore;
    private Long matchCount;

    public DailyRankingRow(){}

    public DailyRankingRow(Long userId, String nickname, Long totalScore, Long matchCount) {
        this.userId = userId;
        this.nickname = nickname;
        this.totalScore = totalScore;
        this.matchCount = matchCount;
    }
}
