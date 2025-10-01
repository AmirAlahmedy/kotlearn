package amir.learn.kotlin

import org.springframework.data.repository.CrudRepository

interface MessageRepository: CrudRepository<Message, String>