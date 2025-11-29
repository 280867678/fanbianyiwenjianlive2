package com.alipay.security.mobile.module.p325a.p326a;

import com.alipay.security.mobile.module.p325a.C2654a;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.alipay.security.mobile.module.a.a.c */
/* loaded from: classes.dex */
public final class C2657c {

    /* renamed from: a */
    public static String f9034a = "idnjfhncnsfuobcnt847y929o449u474w7j3h22aoddc98euk#%&&)*&^%#";

    /* renamed from: a */
    public static String m35308a() {
        String str = new String();
        for (int i = 0; i < f9034a.length() - 1; i += 4) {
            str = str + f9034a.charAt(i);
        }
        return str;
    }

    /* renamed from: a */
    public static String m35306a(String str, String str2) {
        try {
            PBEKeySpec a = m35307a(str);
            byte[] bytes = str2.getBytes();
            byte[] b = m35304b();
            SecretKeySpec secretKeySpec = new SecretKeySpec(SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(a).getEncoded(), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, secretKeySpec, new IvParameterSpec(b));
            byte[] salt = a.getSalt();
            ByteBuffer allocate = ByteBuffer.allocate(salt.length + cipher.getOutputSize(bytes.length));
            allocate.put(salt);
            cipher.doFinal(ByteBuffer.wrap(bytes), allocate);
            return m35305a(allocate.array());
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static String m35305a(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (byte b : bArr) {
            stringBuffer.append("0123456789ABCDEF".charAt((b >> 4) & 15));
            stringBuffer.append("0123456789ABCDEF".charAt(b & 15));
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public static PBEKeySpec m35307a(String str) {
        Class<?> cls = Class.forName(new String(C2655a.m35310a("amF2YS5zZWN1cml0eS5TZWN1cmVSYW5kb20=")));
        Object newInstance = cls.newInstance();
        byte[] bArr = new byte[16];
        Method method = cls.getMethod("nextBytes", bArr.getClass());
        method.setAccessible(true);
        method.invoke(newInstance, bArr);
        return new PBEKeySpec(str.toCharArray(), bArr, 10, 128);
    }

    /* renamed from: b */
    public static String m35303b(String str, String str2) {
        byte[] bArr;
        try {
            PBEKeySpec a = m35307a(str);
            int length = str2.length() / 2;
            byte[] bArr2 = new byte[length];
            for (int i = 0; i < length; i++) {
                int i2 = i * 2;
                bArr2[i] = Integer.valueOf(str2.substring(i2, i2 + 2), 16).byteValue();
            }
            byte[] b = m35304b();
            if (bArr2.length <= 16) {
                bArr = null;
            } else {
                SecretKeySpec secretKeySpec = new SecretKeySpec(SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(new PBEKeySpec(a.getPassword(), Arrays.copyOf(bArr2, 16), 10, 128)).getEncoded(), "AES");
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                cipher.init(2, secretKeySpec, new IvParameterSpec(b));
                bArr = cipher.doFinal(bArr2, 16, bArr2.length - 16);
            }
        } catch (Exception unused) {
        }
        if (bArr != null) {
            String str3 = new String(bArr);
            if (C2654a.m35315c(str3)) {
                return str3;
            }
            return null;
        }
        throw new Exception();
    }

    /* renamed from: b */
    public static byte[] m35304b() {
        try {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 48; i += 2) {
                sb.append("AsAgAtA5A6AdAgABABACADAfAsAdAfAsAgAaAgA3A5A6=8=0".charAt(i));
            }
            return C2655a.m35310a(sb.toString());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
