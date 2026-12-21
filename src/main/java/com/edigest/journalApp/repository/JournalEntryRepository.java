package com.edigest.journalApp.repository;


import com.edigest.journalApp.entity.JournalEntry;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface JournalEntryRepository extends CrudRepository<JournalEntry, String>{

}
