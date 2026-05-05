package com.re.bai4.exception;

import java.util.Map;

public record ApiError(String message, Map<String, String> fieldErrors) {}
