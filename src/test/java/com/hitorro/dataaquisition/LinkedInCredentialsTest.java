package com.hitorro.dataaquisition;

import com.hitorro.dataaquisition.linkedin.LinkedInCredentials;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class LinkedInCredentialsTest {
  @Test
  void readsFromEnv() {
    var c = LinkedInCredentials.from(Map.of("LINKEDIN_API_KEY", "k", "LINKEDIN_API_SECRET", "s"));
    assertEquals("k", c.apiKey());
    assertEquals("s", c.apiSecret());
  }

  @Test
  void noDefaultWhenMissing() {
    assertThrows(IllegalStateException.class, () -> LinkedInCredentials.from(Map.of()));
    assertThrows(IllegalStateException.class,
        () -> LinkedInCredentials.from(Map.of("LINKEDIN_API_KEY", "k")));
  }
}
