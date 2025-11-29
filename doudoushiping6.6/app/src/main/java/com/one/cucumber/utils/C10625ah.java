package com.one.cucumber.utils;

import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import kotlin.jvm.internal.C19592n;

/* renamed from: com.one.cucumber.utils.ah */
/* loaded from: classes2.dex */
public class C10625ah {

    /* renamed from: d */
    private static final byte[] f36110d = {C19592n.f60139a, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    /* renamed from: a */
    private C10627a f36111a = new C10627a();

    /* renamed from: b */
    private C10627a f36112b = new C10627a();

    /* renamed from: c */
    private int[] f36113c = new int[16];

    /* renamed from: a */
    private static int m36649a(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        int i8 = i + ((i3 & i2) | (i4 & (i2 ^ (-1)))) + i5 + i7;
        return ((i8 >>> (32 - i6)) | (i8 << i6)) + i2;
    }

    /* renamed from: b */
    private static int m36635b(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        int i8 = i + ((i3 & (i4 ^ (-1))) | (i2 & i4)) + i5 + i7;
        return ((i8 >>> (32 - i6)) | (i8 << i6)) + i2;
    }

    /* renamed from: c */
    private static int m36627c(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        int i8 = i + ((i3 ^ i2) ^ i4) + i5 + i7;
        return ((i8 >>> (32 - i6)) | (i8 << i6)) + i2;
    }

    /* renamed from: d */
    private static int m36623d(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        int i8 = i + (i3 ^ ((i4 ^ (-1)) | i2)) + i5 + i7;
        return ((i8 >>> (32 - i6)) | (i8 << i6)) + i2;
    }

    public C10625ah() {
        m36628c();
    }

    /* renamed from: a */
    public static void m36637a(String[] strArr) {
        if (strArr.length == 0) {
            System.err.println("Please specify a file.");
            return;
        }
        for (String str : strArr) {
            try {
                m36634b(new File(str));
            } catch (IOException e) {
                System.err.println(e.getMessage());
            }
        }
    }

    /* renamed from: a */
    public byte[] m36651a() {
        if (!this.f36112b.f36115b) {
            this.f36112b.m36612f(this.f36111a);
            long j = this.f36112b.f36117d;
            int i = (int) ((j >>> 3) & 63);
            m36647a(this.f36112b, f36110d, 0, i < 56 ? 56 - i : 120 - i);
            m36647a(this.f36112b, m36648a(j), 0, 8);
            this.f36112b.f36115b = true;
        }
        return m36638a(this.f36112b.f36116c, 16);
    }

    /* renamed from: b */
    public String m36636b() {
        return m36622d(m36651a());
    }

    /* renamed from: a */
    public static byte[] m36641a(byte[] bArr) {
        C10625ah ahVar = new C10625ah();
        ahVar.m36624c(bArr);
        return ahVar.m36651a();
    }

    /* renamed from: b */
    public static String m36630b(byte[] bArr) {
        C10625ah ahVar = new C10625ah();
        ahVar.m36624c(bArr);
        return ahVar.m36636b();
    }

    /* renamed from: a */
    public static byte[] m36644a(InputStream inputStream) throws IOException {
        C10625ah ahVar = new C10625ah();
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr);
            if (read == -1) {
                return ahVar.m36651a();
            }
            ahVar.m36640a(bArr, read);
        }
    }

    /* renamed from: b */
    public static String m36633b(InputStream inputStream) throws IOException {
        C10625ah ahVar = new C10625ah();
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr);
            if (read == -1) {
                return ahVar.m36636b();
            }
            ahVar.m36640a(bArr, read);
        }
    }

    /* renamed from: a */
    public static byte[] m36645a(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] a = m36644a(fileInputStream);
        fileInputStream.close();
        return a;
    }

    /* renamed from: b */
    public static String m36634b(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        String b = m36633b(fileInputStream);
        fileInputStream.close();
        return b;
    }

    /* renamed from: a */
    public static byte[] m36643a(String str) {
        C10625ah ahVar = new C10625ah();
        ahVar.m36626c(str);
        return ahVar.m36651a();
    }

    /* renamed from: b */
    public static String m36632b(String str) {
        C10625ah ahVar = new C10625ah();
        ahVar.m36626c(str);
        return ahVar.m36636b();
    }

    /* renamed from: a */
    public static byte[] m36642a(String str, String str2) throws UnsupportedEncodingException {
        C10625ah ahVar = new C10625ah();
        ahVar.m36625c(str, str2);
        return ahVar.m36651a();
    }

    /* renamed from: b */
    public static String m36631b(String str, String str2) throws UnsupportedEncodingException {
        C10625ah ahVar = new C10625ah();
        ahVar.m36625c(str, str2);
        return ahVar.m36636b();
    }

    /* renamed from: c */
    public void m36628c() {
        this.f36111a.m36621a();
        this.f36112b.f36115b = false;
    }

    public String toString() {
        return m36636b();
    }

    /* renamed from: a */
    private void m36647a(C10627a aVar, byte[] bArr, int i, int i2) {
        int i3 = 0;
        this.f36112b.f36115b = false;
        if (i2 + i > bArr.length) {
            i2 = bArr.length - i;
        }
        int i4 = ((int) (aVar.f36117d >>> 3)) & 63;
        aVar.f36117d += i2 << 3;
        int i5 = 64 - i4;
        if (i2 >= i5) {
            System.arraycopy(bArr, i, aVar.f36118e, i4, i5);
            m36646a(aVar, m36629b(aVar.f36118e, 64, 0));
            while (i5 + 63 < i2) {
                m36646a(aVar, m36629b(bArr, 64, i5));
                i5 += 64;
            }
            i3 = i5;
            i4 = 0;
        }
        if (i3 < i2) {
            for (int i6 = i3; i6 < i2; i6++) {
                aVar.f36118e[(i4 + i6) - i3] = bArr[i6 + i];
            }
        }
    }

    /* renamed from: a */
    public void m36639a(byte[] bArr, int i, int i2) {
        m36647a(this.f36111a, bArr, i, i2);
    }

    /* renamed from: a */
    public void m36640a(byte[] bArr, int i) {
        m36639a(bArr, 0, i);
    }

    /* renamed from: c */
    public void m36624c(byte[] bArr) {
        m36639a(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public void m36650a(byte b) {
        m36640a(new byte[]{b}, 1);
    }

    /* renamed from: c */
    public void m36626c(String str) {
        if (!TextUtils.isEmpty(str)) {
            m36624c(str.getBytes());
        }
    }

    /* renamed from: c */
    public void m36625c(String str, String str2) throws UnsupportedEncodingException {
        if (!TextUtils.isEmpty(str)) {
            m36624c(str.getBytes(str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.utils.ah$a */
    /* loaded from: classes4.dex */
    public class C10627a {

        /* renamed from: b */
        private boolean f36115b;

        /* renamed from: c */
        private int[] f36116c;

        /* renamed from: d */
        private long f36117d;

        /* renamed from: e */
        private byte[] f36118e;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m36621a() {
            int[] iArr = this.f36116c;
            iArr[0] = 1732584193;
            iArr[1] = -271733879;
            iArr[2] = -1732584194;
            iArr[3] = 271733878;
            this.f36117d = 0L;
        }

        private C10627a() {
            this.f36115b = true;
            this.f36116c = new int[4];
            this.f36118e = new byte[64];
            m36621a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: f */
        public void m36612f(C10627a aVar) {
            byte[] bArr = aVar.f36118e;
            byte[] bArr2 = this.f36118e;
            System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
            int[] iArr = aVar.f36116c;
            int[] iArr2 = this.f36116c;
            System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
            this.f36115b = aVar.f36115b;
            this.f36117d = aVar.f36117d;
        }
    }

    /* renamed from: d */
    private static String m36622d(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (byte b : bArr) {
            int i = b & 255;
            if (i < 16) {
                stringBuffer.append("0");
            }
            stringBuffer.append(Integer.toHexString(i));
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    private static byte[] m36648a(long j) {
        return new byte[]{(byte) (j & 255), (byte) ((j >>> 8) & 255), (byte) ((j >>> 16) & 255), (byte) ((j >>> 24) & 255), (byte) ((j >>> 32) & 255), (byte) ((j >>> 40) & 255), (byte) ((j >>> 48) & 255), (byte) ((j >>> 56) & 255)};
    }

    /* renamed from: a */
    private static byte[] m36638a(int[] iArr, int i) {
        byte[] bArr = new byte[i];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3 += 4) {
            bArr[i3] = (byte) (iArr[i2] & 255);
            bArr[i3 + 1] = (byte) ((iArr[i2] >>> 8) & 255);
            bArr[i3 + 2] = (byte) ((iArr[i2] >>> 16) & 255);
            bArr[i3 + 3] = (byte) ((iArr[i2] >>> 24) & 255);
            i2++;
        }
        return bArr;
    }

    /* renamed from: b */
    private int[] m36629b(byte[] bArr, int i, int i2) {
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4 += 4) {
            this.f36113c[i3] = (bArr[i4 + i2] & 255) | ((bArr[(i4 + 1) + i2] & 255) << 8) | ((bArr[(i4 + 2) + i2] & 255) << 16) | ((bArr[(i4 + 3) + i2] & 255) << 24);
            i3++;
        }
        return this.f36113c;
    }

    /* renamed from: a */
    private static void m36646a(C10627a aVar, int[] iArr) {
        int i = aVar.f36116c[0];
        int i2 = aVar.f36116c[1];
        int i3 = aVar.f36116c[2];
        int i4 = aVar.f36116c[3];
        int a = m36649a(i, i2, i3, i4, iArr[0], 7, -680876936);
        int a2 = m36649a(i4, a, i2, i3, iArr[1], 12, -389564586);
        int a3 = m36649a(i3, a2, a, i2, iArr[2], 17, 606105819);
        int a4 = m36649a(i2, a3, a2, a, iArr[3], 22, -1044525330);
        int a5 = m36649a(a, a4, a3, a2, iArr[4], 7, -176418897);
        int a6 = m36649a(a2, a5, a4, a3, iArr[5], 12, 1200080426);
        int a7 = m36649a(a3, a6, a5, a4, iArr[6], 17, -1473231341);
        int a8 = m36649a(a4, a7, a6, a5, iArr[7], 22, -45705983);
        int a9 = m36649a(a5, a8, a7, a6, iArr[8], 7, 1770035416);
        int a10 = m36649a(a6, a9, a8, a7, iArr[9], 12, -1958414417);
        int a11 = m36649a(a7, a10, a9, a8, iArr[10], 17, -42063);
        int a12 = m36649a(a8, a11, a10, a9, iArr[11], 22, -1990404162);
        int a13 = m36649a(a9, a12, a11, a10, iArr[12], 7, 1804603682);
        int a14 = m36649a(a10, a13, a12, a11, iArr[13], 12, -40341101);
        int a15 = m36649a(a11, a14, a13, a12, iArr[14], 17, -1502002290);
        int a16 = m36649a(a12, a15, a14, a13, iArr[15], 22, 1236535329);
        int b = m36635b(a13, a16, a15, a14, iArr[1], 5, -165796510);
        int b2 = m36635b(a14, b, a16, a15, iArr[6], 9, -1069501632);
        int b3 = m36635b(a15, b2, b, a16, iArr[11], 14, 643717713);
        int b4 = m36635b(a16, b3, b2, b, iArr[0], 20, -373897302);
        int b5 = m36635b(b, b4, b3, b2, iArr[5], 5, -701558691);
        int b6 = m36635b(b2, b5, b4, b3, iArr[10], 9, 38016083);
        int b7 = m36635b(b3, b6, b5, b4, iArr[15], 14, -660478335);
        int b8 = m36635b(b4, b7, b6, b5, iArr[4], 20, -405537848);
        int b9 = m36635b(b5, b8, b7, b6, iArr[9], 5, 568446438);
        int b10 = m36635b(b6, b9, b8, b7, iArr[14], 9, -1019803690);
        int b11 = m36635b(b7, b10, b9, b8, iArr[3], 14, -187363961);
        int b12 = m36635b(b8, b11, b10, b9, iArr[8], 20, 1163531501);
        int b13 = m36635b(b9, b12, b11, b10, iArr[13], 5, -1444681467);
        int b14 = m36635b(b10, b13, b12, b11, iArr[2], 9, -51403784);
        int b15 = m36635b(b11, b14, b13, b12, iArr[7], 14, 1735328473);
        int b16 = m36635b(b12, b15, b14, b13, iArr[12], 20, -1926607734);
        int c = m36627c(b13, b16, b15, b14, iArr[5], 4, -378558);
        int c2 = m36627c(b14, c, b16, b15, iArr[8], 11, -2022574463);
        int c3 = m36627c(b15, c2, c, b16, iArr[11], 16, 1839030562);
        int c4 = m36627c(b16, c3, c2, c, iArr[14], 23, -35309556);
        int c5 = m36627c(c, c4, c3, c2, iArr[1], 4, -1530992060);
        int c6 = m36627c(c2, c5, c4, c3, iArr[4], 11, 1272893353);
        int c7 = m36627c(c3, c6, c5, c4, iArr[7], 16, -155497632);
        int c8 = m36627c(c4, c7, c6, c5, iArr[10], 23, -1094730640);
        int c9 = m36627c(c5, c8, c7, c6, iArr[13], 4, 681279174);
        int c10 = m36627c(c6, c9, c8, c7, iArr[0], 11, -358537222);
        int c11 = m36627c(c7, c10, c9, c8, iArr[3], 16, -722521979);
        int c12 = m36627c(c8, c11, c10, c9, iArr[6], 23, 76029189);
        int c13 = m36627c(c9, c12, c11, c10, iArr[9], 4, -640364487);
        int c14 = m36627c(c10, c13, c12, c11, iArr[12], 11, -421815835);
        int c15 = m36627c(c11, c14, c13, c12, iArr[15], 16, 530742520);
        int c16 = m36627c(c12, c15, c14, c13, iArr[2], 23, -995338651);
        int d = m36623d(c13, c16, c15, c14, iArr[0], 6, -198630844);
        int d2 = m36623d(c14, d, c16, c15, iArr[7], 10, 1126891415);
        int d3 = m36623d(c15, d2, d, c16, iArr[14], 15, -1416354905);
        int d4 = m36623d(c16, d3, d2, d, iArr[5], 21, -57434055);
        int d5 = m36623d(d, d4, d3, d2, iArr[12], 6, 1700485571);
        int d6 = m36623d(d2, d5, d4, d3, iArr[3], 10, -1894986606);
        int d7 = m36623d(d3, d6, d5, d4, iArr[10], 15, -1051523);
        int d8 = m36623d(d4, d7, d6, d5, iArr[1], 21, -2054922799);
        int d9 = m36623d(d5, d8, d7, d6, iArr[8], 6, 1873313359);
        int d10 = m36623d(d6, d9, d8, d7, iArr[15], 10, -30611744);
        int d11 = m36623d(d7, d10, d9, d8, iArr[6], 15, -1560198380);
        int d12 = m36623d(d8, d11, d10, d9, iArr[13], 21, 1309151649);
        int d13 = m36623d(d9, d12, d11, d10, iArr[4], 6, -145523070);
        int d14 = m36623d(d10, d13, d12, d11, iArr[11], 10, -1120210379);
        int d15 = m36623d(d11, d14, d13, d12, iArr[2], 15, 718787259);
        int d16 = m36623d(d12, d15, d14, d13, iArr[9], 21, -343485551);
        int[] iArr2 = aVar.f36116c;
        iArr2[0] = iArr2[0] + d13;
        int[] iArr3 = aVar.f36116c;
        iArr3[1] = iArr3[1] + d16;
        int[] iArr4 = aVar.f36116c;
        iArr4[2] = iArr4[2] + d15;
        int[] iArr5 = aVar.f36116c;
        iArr5[3] = iArr5[3] + d14;
    }
}
