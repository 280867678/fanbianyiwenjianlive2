package com.yanzhenjie.permission.util;

/* loaded from: classes10.dex */
public class StringUtils {
    private static final char[] DIGITS_ARRAY = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private static final String DIGITS_TEXT = "0123456789ABCDEF";

    public static String textToHex(String str) {
        StringBuilder sb = new StringBuilder();
        byte[] bytes = str.getBytes();
        for (int i = 0; i < bytes.length; i++) {
            sb.append(DIGITS_ARRAY[(bytes[i] & 240) >> 4]);
            sb.append(DIGITS_ARRAY[bytes[i] & 15]);
        }
        return sb.toString().trim();
    }

    public static String hexToText(String str) {
        char[] charArray = str.toCharArray();
        byte[] bArr = new byte[str.length() / 2];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (((DIGITS_TEXT.indexOf(charArray[i2]) * 16) + DIGITS_TEXT.indexOf(charArray[i2 + 1])) & 255);
        }
        return new String(bArr);
    }
}
