package com.alipay.p188b.p189a.p190a.p191a.p192a;

import com.alipay.p188b.p189a.p190a.p191a.C1831a;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.alipay.b.a.a.a.a.c */
/* loaded from: classes.dex */
public final class C1834c {

    /* renamed from: a */
    private static String f8103a = new String("idnjfhncnsfuobcnt847y929o449u474w7j3h22aoddc98euk#%&&)*&^%#");

    /* renamed from: a */
    public static String m16608a() {
        String str = new String();
        for (int i = 0; i < f8103a.length() - 1; i += 4) {
            str = str + f8103a.charAt(i);
        }
        return str;
    }

    /* renamed from: a */
    public static String m16606a(String str, String str2) {
        try {
            try {
                PBEKeySpec a = m16607a(str);
                byte[] bytes = str2.getBytes();
                SecretKeySpec secretKeySpec = new SecretKeySpec(SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(a).getEncoded(), "AES");
                Cipher instance = Cipher.getInstance("AES/CBC/PKCS5Padding");
                instance.init(1, secretKeySpec, new IvParameterSpec(new byte[instance.getBlockSize()]));
                byte[] salt = a.getSalt();
                ByteBuffer allocate = ByteBuffer.allocate(salt.length + instance.getOutputSize(bytes.length));
                allocate.put(salt);
                instance.doFinal(ByteBuffer.wrap(bytes), allocate);
                return m16601b(allocate.array());
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception unused2) {
            return m16601b(m16604a(m16605a(str.getBytes()), str2.getBytes()));
        }
    }

    /* renamed from: a */
    private static PBEKeySpec m16607a(String str) {
        Class<?> cls = Class.forName(new String(C1832a.m16610a("amF2YS5zZWN1cml0eS5TZWN1cmVSYW5kb20=")));
        Object newInstance = cls.newInstance();
        byte[] bArr = new byte[16];
        Method method = cls.getMethod("nextBytes", bArr.getClass());
        method.setAccessible(true);
        method.invoke(newInstance, bArr);
        return new PBEKeySpec(str.toCharArray(), bArr, 10, 128);
    }

    /* renamed from: a */
    private static byte[] m16605a(byte[] bArr) {
        KeyGenerator instance = KeyGenerator.getInstance("AES");
        Class<?> cls = Class.forName(new String(C1832a.m16610a("amF2YS5zZWN1cml0eS5TZWN1cmVSYW5kb20=")));
        Object invoke = cls.getMethod("getInstance", String.class, String.class).invoke(null, "SHA1PRNG", "Crypto");
        Method method = cls.getMethod("setSeed", bArr.getClass());
        method.setAccessible(true);
        method.invoke(invoke, bArr);
        KeyGenerator.class.getMethod("init", Integer.TYPE, cls).invoke(instance, 128, invoke);
        return instance.generateKey().getEncoded();
    }

    /* renamed from: a */
    private static byte[] m16604a(byte[] bArr, byte[] bArr2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            Cipher instance = Cipher.getInstance("AES/CBC/PKCS5Padding");
            instance.init(1, secretKeySpec, new IvParameterSpec(new byte[instance.getBlockSize()]));
            return instance.doFinal(bArr2);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static String m16602b(String str, String str2) {
        String str3;
        byte[] bArr;
        try {
            PBEKeySpec a = m16607a(str);
            byte[] b = m16603b(str2);
            if (b.length <= 16) {
                bArr = null;
            } else {
                SecretKeySpec secretKeySpec = new SecretKeySpec(SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(new PBEKeySpec(a.getPassword(), Arrays.copyOf(b, 16), 10, 128)).getEncoded(), "AES");
                Cipher instance = Cipher.getInstance("AES/CBC/PKCS5Padding");
                instance.init(2, secretKeySpec, new IvParameterSpec(new byte[instance.getBlockSize()]));
                bArr = instance.doFinal(b, 16, b.length - 16);
            }
        } catch (Exception unused) {
        }
        if (bArr != null) {
            String str4 = new String(bArr);
            if (C1831a.m16615c(str4)) {
                return str4;
            }
            try {
                byte[] a2 = m16605a(str.getBytes());
                byte[] b2 = m16603b(str2);
                SecretKeySpec secretKeySpec2 = new SecretKeySpec(a2, "AES");
                Cipher instance2 = Cipher.getInstance("AES/CBC/PKCS5Padding");
                instance2.init(2, secretKeySpec2, new IvParameterSpec(new byte[instance2.getBlockSize()]));
                str3 = new String(instance2.doFinal(b2));
            } catch (Exception unused2) {
            }
            if (C1831a.m16615c(str3)) {
                return str3;
            }
            return null;
        }
        throw new Exception();
    }

    /* renamed from: b */
    private static String m16601b(byte[] bArr) {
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

    /* renamed from: b */
    private static byte[] m16603b(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = Integer.valueOf(str.substring(i2, i2 + 2), 16).byteValue();
        }
        return bArr;
    }
}
