package com.flatm8.backend.common;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String resource_name ,Long id) {
        super(resource_name + " not found with ID: " + id);
    }
}
