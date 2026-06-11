package com.test.ollama.model;

import java.util.List;

public record CountryCities(String country, List<String> cities) {
}