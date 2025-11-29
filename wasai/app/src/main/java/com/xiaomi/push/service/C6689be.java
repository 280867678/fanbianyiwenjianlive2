package com.xiaomi.push.service;

import com.huawei.hms.framework.common.ContainerUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6344bj;

/* renamed from: com.xiaomi.push.service.be */
/* loaded from: classes2.dex */
public class C6689be {

    /* renamed from: a */
    private static int f25973a = 8;

    /* renamed from: d */
    private int f25977d = -666;

    /* renamed from: a */
    private byte[] f25974a = new byte[256];

    /* renamed from: c */
    private int f25976c = 0;

    /* renamed from: b */
    private int f25975b = 0;

    /* renamed from: a */
    public static int m609a(byte b) {
        return b >= 0 ? b : b + 256;
    }

    /* renamed from: a */
    private void m610a() {
        this.f25976c = 0;
        this.f25975b = 0;
    }

    /* renamed from: a */
    private void m608a(int i, byte[] bArr, boolean z) {
        int length = bArr.length;
        for (int i2 = 0; i2 < 256; i2++) {
            this.f25974a[i2] = (byte) i2;
        }
        this.f25976c = 0;
        this.f25975b = 0;
        while (true) {
            int i3 = this.f25975b;
            if (i3 >= i) {
                break;
            }
            this.f25976c = ((this.f25976c + m609a(this.f25974a[i3])) + m609a(bArr[this.f25975b % length])) % 256;
            m605a(this.f25974a, this.f25975b, this.f25976c);
            this.f25975b++;
        }
        if (i != 256) {
            this.f25977d = ((this.f25976c + m609a(this.f25974a[i])) + m609a(bArr[i % length])) % 256;
        }
        if (z) {
            StringBuilder sb = new StringBuilder();
            sb.append("S_");
            int i4 = i - 1;
            sb.append(i4);
            sb.append(":");
            for (int i5 = 0; i5 <= i; i5++) {
                sb.append(" ");
                sb.append(m609a(this.f25974a[i5]));
            }
            sb.append("   j_");
            sb.append(i4);
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb.append(this.f25976c);
            sb.append("   j_");
            sb.append(i);
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb.append(this.f25977d);
            sb.append("   S_");
            sb.append(i4);
            sb.append("[j_");
            sb.append(i4);
            sb.append("]=");
            sb.append(m609a(this.f25974a[this.f25976c]));
            sb.append("   S_");
            sb.append(i4);
            sb.append("[j_");
            sb.append(i);
            sb.append("]=");
            sb.append(m609a(this.f25974a[this.f25977d]));
            if (this.f25974a[1] != 0) {
                sb.append("   S[1]!=0");
            }
            AbstractC6188c.m3173a(sb.toString());
        }
    }

    /* renamed from: a */
    private void m606a(byte[] bArr) {
        m608a(256, bArr, false);
    }

    /* renamed from: a */
    private static void m605a(byte[] bArr, int i, int i2) {
        byte b = bArr[i];
        bArr[i] = bArr[i2];
        bArr[i2] = b;
    }

    /* renamed from: a */
    public static byte[] m607a(String str, String str2) {
        byte[] a = C6344bj.m2533a(str);
        byte[] bytes = str2.getBytes();
        byte[] bArr = new byte[a.length + 1 + bytes.length];
        for (int i = 0; i < a.length; i++) {
            bArr[i] = a[i];
        }
        bArr[a.length] = 95;
        for (int i2 = 0; i2 < bytes.length; i2++) {
            bArr[a.length + 1 + i2] = bytes[i2];
        }
        return bArr;
    }

    /* renamed from: a */
    public static byte[] m604a(byte[] bArr, String str) {
        return m603a(bArr, C6344bj.m2533a(str));
    }

    /* renamed from: a */
    public static byte[] m603a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr2.length];
        C6689be beVar = new C6689be();
        beVar.m606a(bArr);
        beVar.m610a();
        for (int i = 0; i < bArr2.length; i++) {
            bArr3[i] = (byte) (bArr2[i] ^ beVar.m611a());
        }
        return bArr3;
    }

    /* renamed from: a */
    public static byte[] m602a(byte[] bArr, byte[] bArr2, boolean z, int i, int i2) {
        byte[] bArr3;
        int i3;
        if (i < 0 || i > bArr2.length || i + i2 > bArr2.length) {
            throw new IllegalArgumentException("start = " + i + " len = " + i2);
        }
        if (!z) {
            bArr3 = new byte[i2];
            i3 = 0;
        } else {
            bArr3 = bArr2;
            i3 = i;
        }
        C6689be beVar = new C6689be();
        beVar.m606a(bArr);
        beVar.m610a();
        for (int i4 = 0; i4 < i2; i4++) {
            bArr3[i3 + i4] = (byte) (bArr2[i + i4] ^ beVar.m611a());
        }
        return bArr3;
    }

    /* renamed from: a */
    byte m611a() {
        this.f25975b = (this.f25975b + 1) % 256;
        this.f25976c = (this.f25976c + m609a(this.f25974a[this.f25975b])) % 256;
        m605a(this.f25974a, this.f25975b, this.f25976c);
        byte[] bArr = this.f25974a;
        return bArr[(m609a(bArr[this.f25975b]) + m609a(this.f25974a[this.f25976c])) % 256];
    }
}
