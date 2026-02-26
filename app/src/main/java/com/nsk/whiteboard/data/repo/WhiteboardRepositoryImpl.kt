package com.nsk.whiteboard.data.repo

import com.nsk.whiteboard.domain.repo.WhiteboardRepository

class WhiteboardRepositoryImpl  (private val storage: WhiteboardStorage
) : WhiteboardRepository {
}