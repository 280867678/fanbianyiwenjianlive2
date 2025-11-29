package com.alipay.p066b.p067a.p068a.p069a.p070a;

import com.alipay.p066b.p067a.p068a.p069a.C2688a;
import com.amazonaws.services.p092s3.internal.crypto.JceEncryptionConstants;
import com.umeng.commonsdk.proguard.C16075n;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.alipay.b.a.a.a.a.c */
/* loaded from: classes2.dex */
public final class C2691c {

    /* renamed from: a */
    private static String f5281a = "idnjfhncnsfuobcnt847y929o449u474w7j3h22aoddc98euk#%&&)*&^%#";

    /* renamed from: a */
    public static String m66991a() {
        String str = new String();
        for (int i = 0; i < f5281a.length() - 1; i += 4) {
            str = str + f5281a.charAt(i);
        }
        return str;
    }

    /* renamed from: a */
    public static String m66989a(String str, String str2) {
        try {
            PBEKeySpec a = m66990a(str);
            byte[] bytes = str2.getBytes();
            byte[] b = m66987b();
            SecretKeySpec secretKeySpec = new SecretKeySpec(SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(a).getEncoded(), JceEncryptionConstants.f8529a);
            Cipher cipher = Cipher.getInstance(JceEncryptionConstants.f8530b);
            cipher.init(1, secretKeySpec, new IvParameterSpec(b));
            byte[] salt = a.getSalt();
            ByteBuffer allocate = ByteBuffer.allocate(salt.length + cipher.getOutputSize(bytes.length));
            allocate.put(salt);
            cipher.doFinal(ByteBuffer.wrap(bytes), allocate);
            return m66988a(allocate.array());
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static String m66988a(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (byte b : bArr) {
            stringBuffer.append("0123456789ABCDEF".charAt((b >> 4) & 15));
            stringBuffer.append("0123456789ABCDEF".charAt(b & C16075n.f50006m));
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    private static PBEKeySpec m66990a(String str) {
        Class<?> cls = Class.forName(new String(C2689a.m66993a("amF2YS5zZWN1cml0eS5TZWN1cmVSYW5kb20=")));
        Object newInstance = cls.newInstance();
        byte[] bArr = new byte[16];
        Method method = cls.getMethod("nextBytes", bArr.getClass());
        method.setAccessible(true);
        method.invoke(newInstance, bArr);
        return new PBEKeySpec(str.toCharArray(), bArr, 10, 128);
    }

    /* renamed from: b */
    public static String m66986b(String str, String str2) {
        byte[] bArr;
        try {
            PBEKeySpec a = m66990a(str);
            int length = str2.length() / 2;
            byte[] bArr2 = new byte[length];
            for (int i = 0; i < length; i++) {
                int i2 = i * 2;
                bArr2[i] = Integer.valueOf(str2.substring(i2, i2 + 2), 16).byteValue();
            }
            byte[] b = m66987b();
            if (bArr2.length <= 16) {
                bArr = null;
            } else {
                SecretKeySpec secretKeySpec = new SecretKeySpec(SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(new PBEKeySpec(a.getPassword(), Arrays.copyOf(bArr2, 16), 10, 128)).getEncoded(), JceEncryptionConstants.f8529a);
                Cipher cipher = Cipher.getInstance(JceEncryptionConstants.f8530b);
                cipher.init(2, secretKeySpec, new IvParameterSpec(b));
                bArr = cipher.doFinal(bArr2, 16, bArr2.length - 16);
            }
        } catch (Exception unused) {
        }
        if (bArr != null) {
            String str3 = new String(bArr);
            if (C2688a.m66998c(str3)) {
                return str3;
            }
            return null;
        }
        throw new Exception();
    }

    /* renamed from: b */
    private static byte[] m66987b() {
        try {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 48; i += 2) {
                sb.append("AsAgAtA5A6AdAgABABACADAfAsAdAfAsAgAaAgA3A5A6=8=0".charAt(i));
            }
            return C2689a.m66993a(sb.toString());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
