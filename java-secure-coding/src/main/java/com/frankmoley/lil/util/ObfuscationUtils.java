package com.frankmoley.lil.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

import org.apache.commons.codec.binary.Hex;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class ObfuscationUtils {
  private static final Logger LOGGER = LoggerFactory.getLogger(ObfuscationUtils.class);

  public static String obfuscateData(String data) {
    try {
      MessageDigest digest = MessageDigest.getInstance("SHA-256");
      byte[] encodedHash = digest.digest(data.getBytes(StandardCharsets.UTF_8));
      return new String(Hex.encodeHex(encodedHash));
    } catch (Exception ex) {
      LOGGER.error("Error hashing data, outputting empty string instead");
      return "";
    }
  }
}
