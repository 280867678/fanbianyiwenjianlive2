package com.seven.movie.commonsdk.utils;

import com.amazonaws.services.s3.internal.crypto.JceEncryptionConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class AesUtil {
    public static String aesFileKey = "wiBBjPCpQ6B7mk97";
    private static String aesKey = "Y5djB0D93sIbeRzZ";
    private static String hexStr = "0123456789abcdef";

    public static String getKey() {
        return aesKey;
    }

    public static String encryptToHex(String str, String str2) {
        try {
            return bytesToHexString(aesEncryptToBytes(str, str2));
        } catch (String str3) {
            System.out.println(str3.toString());
            return null;
        }
    }

    public static String decryptHex(String str, String str2) {
        try {
            return aesDecryptByBytes(hexStringToBytes(str), str2);
        } catch (String str3) {
            System.out.println(str3.toString());
            return null;
        }
    }

    public static String bytesToHexString(byte[] bArr) {
        String str = "";
        for (int i = 0; i < bArr.length; i++) {
            String valueOf = String.valueOf(hexStr.charAt((bArr[i] & 240) >> 4));
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(valueOf);
            stringBuilder.append(String.valueOf(hexStr.charAt(bArr[i] & 15)));
            valueOf = stringBuilder.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(valueOf);
            str = stringBuilder.toString();
        }
        return str;
    }

    public static byte[] hexStringToBytes(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (((byte) (hexStr.indexOf(str.charAt(i2)) << 4)) | ((byte) hexStr.indexOf(str.charAt(i2 + 1))));
        }
        return bArr;
    }

    private static byte[] aesEncryptToBytes(String str, String str2) throws Exception {
        Cipher instance = Cipher.getInstance("AES/CBC/PKCS7Padding");
        str2 = str2.getBytes();
        instance.init(1, new SecretKeySpec(str2, JceEncryptionConstants.SYMMETRIC_KEY_ALGORITHM), new IvParameterSpec(str2));
        return instance.doFinal(str.getBytes());
    }

    private static String aesDecryptByBytes(byte[] bArr, String str) throws Exception {
        Cipher instance = Cipher.getInstance("AES/CBC/PKCS7Padding");
        str = str.getBytes();
        instance.init(2, new SecretKeySpec(str, JceEncryptionConstants.SYMMETRIC_KEY_ALGORITHM), new IvParameterSpec(str));
        return new String(instance.doFinal(bArr));
    }

    public static List<String> getSubUtil(String str, String str2) {
        List<String> arrayList = new ArrayList();
        str = Pattern.compile(str2).matcher(str);
        while (str.find() != null) {
            arrayList.add(str.group(1));
        }
        return arrayList;
    }

    public static String getSubUtilSimple(String str, String str2) {
        str = Pattern.compile(str2).matcher(str);
        return str.find() != null ? str.group(1) : "";
    }
}
