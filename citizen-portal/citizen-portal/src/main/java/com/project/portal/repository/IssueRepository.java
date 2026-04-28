package com.project.portal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.portal.model.Issue;

public interface IssueRepository extends JpaRepository<Issue, Long> {
}