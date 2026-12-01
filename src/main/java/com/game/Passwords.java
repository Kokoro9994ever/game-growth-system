package com.game;
import java.security.*;

public final class Passwords {
    private Passwords() {}
    private static byte[] parseHex(String s) {
        if (s == null || s.length() % 2 != 0) throw new IllegalArgumentException("Invalid hash");
        byte[] bytes = new byte[s.length()/2];
        for (int i=0; i<bytes.length; i++) {
            int hi=Character.digit(s.charAt(i*2),16), lo=Character.digit(s.charAt(i*2+1),16);
            if (hi<0 || lo<0) throw new IllegalArgumentException("Invalid hash");
            bytes[i]=(byte)((hi<<4)|lo);
        }
        return bytes;
    }
    public static boolean verify(String password, String salt, String expected) {
        try {
            byte[] hash = MessageDigest.getInstance("SHA-256").digest((salt+password).getBytes(java.nio.charset.StandardCharsets.UTF_8));
            return MessageDigest.isEqual(hash,parseHex(expected));
        } catch (NoSuchAlgorithmException | IllegalArgumentException e) { return false; }
    }
}
