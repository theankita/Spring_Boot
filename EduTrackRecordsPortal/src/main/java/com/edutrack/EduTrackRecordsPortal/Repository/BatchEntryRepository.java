package com.edutrack.EduTrackRecordsPortal.Repository;

import com.edutrack.EduTrackRecordsPortal.Entity.BatchEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface BatchEntryRepository extends MongoRepository<BatchEntry, ObjectId>
{
}