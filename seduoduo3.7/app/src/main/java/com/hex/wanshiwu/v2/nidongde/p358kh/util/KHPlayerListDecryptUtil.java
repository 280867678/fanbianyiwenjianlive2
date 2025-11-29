package com.hex.wanshiwu.v2.nidongde.p358kh.util;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.util.KHPlayerListDecryptUtil */
/* loaded from: classes2.dex */
public class KHPlayerListDecryptUtil {

    /* renamed from: a */
    public static final byte[] f30154a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, 62, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51};

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.kh.util.KHPlayerListDecryptUtil$a */
    /* loaded from: classes2.dex */
    public static class C4279a {

        /* renamed from: a */
        public int f30155a;

        public C4279a(int i) {
            this.f30155a = i;
        }
    }

    /* renamed from: a */
    public static BufferedReader m13061a(InputStream inputStream) {
        return m13062a(new BufferedReader(new InputStreamReader(inputStream)));
    }

    /* renamed from: b */
    public static boolean m13053b(byte[] bArr) {
        return bArr == null || bArr.length == 0;
    }

    /* renamed from: a */
    public static BufferedReader m13062a(BufferedReader bufferedReader) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            String str = null;
            try {
                str = bufferedReader.readLine();
            } catch (IOException e) {
                e.printStackTrace();
            }
            if (str == null) {
                return new BufferedReader(new InputStreamReader(new ByteArrayInputStream(m13057a(sb.toString()).getBytes())));
            }
            sb.append(str.trim());
        }
    }

    /* renamed from: a */
    public static String m13057a(String str) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec("dvR9K^MZaFA3XQPz".getBytes("utf-8"), "AES");
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(2, secretKeySpec);
            try {
                return new String(cipher.doFinal(m13060a((CharSequence) str)), "utf-8");
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception e) {
            System.out.println(e.toString());
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m13060a(CharSequence charSequence) {
        return m13056a(m13059a(charSequence, StandardCharsets.UTF_8));
    }

    /* renamed from: a */
    public static byte[] m13056a(byte[] bArr) {
        return m13053b(bArr) ? bArr : m13055a(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public static byte[] m13059a(CharSequence charSequence, Charset charset) {
        if (charSequence == null) {
            return null;
        }
        return charset == null ? charSequence.toString().getBytes() : charSequence.toString().getBytes(charset);
    }

    /* renamed from: a */
    public static byte m13054a(byte[] bArr, C4279a aVar, int i) {
        byte b;
        while (true) {
            int i2 = aVar.f30155a;
            if (i2 > i) {
                return (byte) -2;
            }
            aVar.f30155a = i2 + 1;
            byte b2 = bArr[i2];
            if (b2 > -1 && (b = f30154a[b2]) > -1) {
                return b;
            }
        }
    }

    /* renamed from: a */
    public static byte[] m13055a(byte[] bArr, int i, int i2) {
        if (m13053b(bArr)) {
            return bArr;
        }
        C4279a aVar = new C4279a(i);
        int i3 = (i + i2) - 1;
        int i4 = 0;
        byte[] bArr2 = new byte[(i2 * 3) / 4];
        while (aVar.f30155a <= i3) {
            byte a = m13054a(bArr, aVar, i3);
            byte a2 = m13054a(bArr, aVar, i3);
            byte a3 = m13054a(bArr, aVar, i3);
            byte a4 = m13054a(bArr, aVar, i3);
            if (-2 != a2) {
                bArr2[i4] = (byte) ((a << 2) | (a2 >>> 4));
                i4++;
            }
            if (-2 != a3) {
                bArr2[i4] = (byte) (((a2 & 15) << 4) | (a3 >>> 2));
                i4++;
            }
            if (-2 != a4) {
                bArr2[i4] = (byte) (((a3 & 3) << 6) | a4);
                i4++;
            }
        }
        if (i4 == bArr2.length) {
            return bArr2;
        }
        byte[] bArr3 = new byte[i4];
        m13058a(bArr2, bArr3, i4);
        return bArr3;
    }

    /* renamed from: a */
    public static Object m13058a(Object obj, Object obj2, int i) {
        System.arraycopy(obj, 0, obj2, 0, i);
        return obj2;
    }
}
