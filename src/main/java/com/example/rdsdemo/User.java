package com.example.rdsdemo;

import java.time.OffsetDateTime;

public record User(long id, String name, String email, OffsetDateTime createdAt) {}
