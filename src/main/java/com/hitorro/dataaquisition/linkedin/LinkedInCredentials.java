package com.hitorro.dataaquisition.linkedin;

import java.util.Map;

/**
 * LinkedIn API credentials, read from the environment (LINKEDIN_API_KEY / LINKEDIN_API_SECRET).
 * There is deliberately no default or fallback value.
 */
public record LinkedInCredentials(String apiKey, String apiSecret) {

  public static final String ENV_KEY = "LINKEDIN_API_KEY";
  public static final String ENV_SECRET = "LINKEDIN_API_SECRET";

  public static LinkedInCredentials fromEnv() {
    return from(System.getenv());
  }

  public static LinkedInCredentials from(Map<String, String> env) {
    return new LinkedInCredentials(require(env, ENV_KEY), require(env, ENV_SECRET));
  }

  private static String require(Map<String, String> env, String name) {
    String v = env.get(name);
    if (v == null || v.isBlank()) {
      throw new IllegalStateException("Missing required environment variable " + name);
    }
    return v;
  }

  @Override
  public String toString() {
    return "LinkedInCredentials[redacted]";
  }
}
