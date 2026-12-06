package com.hitorro.dataaquisition;

import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** HITORRO-17: LinkedIn credentials must not be committed in the source tree, and the path must be gitignored. */
class NoCommittedLinkedInCredsTest {

  private static final Path CREDS = Path.of("src/main/java/com/hitorro/dataaquisition/linkedin/linkedin_creds.txt");

  @Test
  void linkedinCredsFileIsNotInTree() {
    assertFalse(Files.exists(CREDS), "plaintext credentials file must not be committed: " + CREDS);
  }

  @Test
  void linkedinCredsPathIsGitignored() throws Exception {
    String gi = Files.readString(Path.of(".gitignore"));
    assertTrue(gi.contains("linkedin_creds.txt"), ".gitignore must list linkedin_creds.txt");
  }
}
