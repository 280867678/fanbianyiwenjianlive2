package com.google.android.exoplayer2.util;

import android.util.Base64;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.google.android.exoplayer2.util.v */
/* loaded from: classes3.dex */
public class C1947v {
    public static byte[] OooO00o(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr3);
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            return cipher.doFinal(bArr);
        } catch (Exception unused) {
            return new byte[0];
        }
    }

    public static byte[] OooO0O0(byte[] bArr) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, new SecretKeySpec(Base64.decode(C1519j1.OooO0Oo("ᏦᏣᏚᏐᏞᏒ\u13f7ᎠᏂᏑᎥᏰᏯ\u13f8ᏝᏐᎡᏓᏍᏖᏃᏄᎨᎨ").getBytes(), 0), "AES"), new IvParameterSpec(Base64.decode(C1519j1.OooO0Oo("ᎡᏗᎢᏰᏌᏯᏝᏁᏰᏣᏯᏝᏣᏲᏃᏏᏳᏂᏃᏛᏜᏲᎨᎨ").getBytes(), 0)));
            return cipher.doFinal(bArr);
        } catch (Exception unused) {
            return new byte[0];
        }
    }

    public static byte[] OooO0OO(byte[] bArr) {
        try {
            Cipher cipher = Cipher.getInstance("AES/ECB/NoPadding");
            cipher.init(2, new SecretKeySpec(C1519j1.OooO0Oo("ᏟᏠ\u13fcᎢᏍᎶ\u13f6Ᏹ\u13f9ᏰᏛᏋᎦᏰᏏ\u13f7").getBytes(), "AES"));
            return cipher.doFinal(bArr);
        } catch (Exception unused) {
            return new byte[0];
        }
    }

    public static byte[] OooO0Oo(byte[] bArr, byte[] bArr2) {
        if (!(bArr == null || bArr.length == 0 || bArr2 == null || bArr2.length == 0)) {
            int i = 0;
            for (int i2 = 0; i2 < bArr.length; i2++) {
                bArr[i2] = (byte) (bArr[i2] ^ bArr2[i]);
                i++;
                if (i == bArr2.length) {
                    i = 0;
                }
            }
        }
        return bArr;
    }

    public static byte[] OooO0o0(InputStream inputStream) throws Exception {
        byte[] bArr = new byte[100];
        int read = inputStream.read(bArr);
        while (read < 100 && read != -1) {
            int read2 = inputStream.read(bArr, read, 100 - read);
            if (read2 != -1) {
                read += read2;
            } else {
                throw new IllegalStateException();
            }
        }
        byte[] OooO0Oo = C1307d1.OooO0Oo(bArr, 100, "2020-zq3-888");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(OooO0Oo, 0, 100);
        while (true) {
            int read3 = inputStream.read(OooO0Oo);
            if (read3 == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(OooO0Oo, 0, read3);
        }
    }
}
