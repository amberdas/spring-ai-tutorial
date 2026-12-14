package com.beansandbrain.tripmate;

public record AnswerWithUsage(String answer, Integer promptTokens, Integer completionTokens) {
}
