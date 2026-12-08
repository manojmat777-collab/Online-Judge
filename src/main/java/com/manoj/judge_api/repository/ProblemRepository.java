package com.manoj.judge_api.repository;

import com.manoj.judge_api.entity.Problem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProblemRepository extends JpaRepository<Problem, Long> {
}