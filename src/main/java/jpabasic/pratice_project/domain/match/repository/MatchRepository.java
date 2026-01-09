package jpabasic.pratice_project.domain.match.repository;

import jpabasic.pratice_project.domain.match.entity.Match;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MatchRepository extends JpaRepository<Match, Long> {
}
