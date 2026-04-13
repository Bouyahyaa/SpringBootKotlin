package com.bouyahya.crash.security

import com.bouyahya.crash.database.repository.UserRepository
import org.springframework.stereotype.Service

@Service
class AuthService(
    private val jwtService: JwtService,
    private val userRepository: UserRepository,
    private val hashEncoder: HashEncoder
) {}