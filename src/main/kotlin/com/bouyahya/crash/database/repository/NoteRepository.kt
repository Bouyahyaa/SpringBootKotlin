package com.bouyahya.crash.database.repository

import com.bouyahya.crash.database.model.Note
import org.bson.types.ObjectId
import org.springframework.data.mongodb.repository.MongoRepository

interface NoteRepository : MongoRepository<Note, ObjectId> {
    fun findByOwner(ownerId: ObjectId): List<Note>
}