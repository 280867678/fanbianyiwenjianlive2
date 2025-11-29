package com.huawei.updatesdk.p353a.p354a.p359c;

import java.io.UnsupportedEncodingException;

/* renamed from: com.huawei.updatesdk.a.a.c.b */
/* loaded from: classes.dex */
public class C3490b {

    /* renamed from: a */
    private byte[] f16420a;

    /* renamed from: b */
    private int f16421b = 1024;

    /* renamed from: c */
    private int f16422c = 0;

    public C3490b() {
        this.f16420a = null;
        this.f16420a = new byte[this.f16421b];
    }

    /* renamed from: a */
    public static String m7742a(byte[] bArr) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        char[] cArr2 = new char[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            cArr2[i] = cArr[(b >>> 4) & 15];
            i = i2 + 1;
            cArr2[i2] = cArr[b & 15];
        }
        return String.valueOf(cArr2);
    }

    /* renamed from: a */
    public String m7743a() {
        int i = this.f16422c;
        if (i <= 0) {
            return null;
        }
        try {
            return new String(this.f16420a, 0, i, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public void m7741a(byte[] bArr, int i) {
        if (i > 0) {
            byte[] bArr2 = this.f16420a;
            int length = bArr2.length;
            int i2 = this.f16422c;
            if (length - i2 >= i) {
                System.arraycopy(bArr, 0, bArr2, i2, i);
            } else {
                byte[] bArr3 = new byte[(bArr2.length + i) << 1];
                System.arraycopy(bArr2, 0, bArr3, 0, i2);
                System.arraycopy(bArr, 0, bArr3, this.f16422c, i);
                this.f16420a = bArr3;
            }
            this.f16422c += i;
        }
    }
}
