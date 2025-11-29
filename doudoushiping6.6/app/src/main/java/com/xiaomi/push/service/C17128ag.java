package com.xiaomi.push.service;

import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16797ap;

/* renamed from: com.xiaomi.push.service.ag */
/* loaded from: classes5.dex */
public class C17128ag {

    /* renamed from: a */
    private static int f54572a = 8;

    /* renamed from: e */
    private int f54576e = -666;

    /* renamed from: b */
    private byte[] f54573b = new byte[256];

    /* renamed from: d */
    private int f54575d = 0;

    /* renamed from: c */
    private int f54574c = 0;

    /* renamed from: a */
    public static int m19464a(byte b) {
        return b >= 0 ? b : b + 256;
    }

    /* renamed from: a */
    private void m19463a(int i, byte[] bArr, boolean z) {
        int length = bArr.length;
        for (int i2 = 0; i2 < 256; i2++) {
            this.f54573b[i2] = (byte) i2;
        }
        this.f54575d = 0;
        this.f54574c = 0;
        while (true) {
            int i3 = this.f54574c;
            if (i3 >= i) {
                break;
            }
            this.f54575d = ((this.f54575d + m19464a(this.f54573b[i3])) + m19464a(bArr[this.f54574c % length])) % 256;
            m19460a(this.f54573b, this.f54574c, this.f54575d);
            this.f54574c++;
        }
        if (i != 256) {
            this.f54576e = ((this.f54575d + m19464a(this.f54573b[i])) + m19464a(bArr[i % length])) % 256;
        }
        if (z) {
            StringBuilder sb = new StringBuilder();
            sb.append("S_");
            int i4 = i - 1;
            sb.append(i4);
            sb.append(C16737c.f52579I);
            for (int i5 = 0; i5 <= i; i5++) {
                sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                sb.append(m19464a(this.f54573b[i5]));
            }
            sb.append("   j_");
            sb.append(i4);
            sb.append("=");
            sb.append(this.f54575d);
            sb.append("   j_");
            sb.append(i);
            sb.append("=");
            sb.append(this.f54576e);
            sb.append("   S_");
            sb.append(i4);
            sb.append("[j_");
            sb.append(i4);
            sb.append("]=");
            sb.append(m19464a(this.f54573b[this.f54575d]));
            sb.append("   S_");
            sb.append(i4);
            sb.append("[j_");
            sb.append(i);
            sb.append("]=");
            sb.append(m19464a(this.f54573b[this.f54576e]));
            if (this.f54573b[1] != 0) {
                sb.append("   S[1]!=0");
            }
            AbstractC16662c.m22023a(sb.toString());
        }
    }

    /* renamed from: a */
    private void m19461a(byte[] bArr) {
        m19463a(256, bArr, false);
    }

    /* renamed from: a */
    private static void m19460a(byte[] bArr, int i, int i2) {
        byte b = bArr[i];
        bArr[i] = bArr[i2];
        bArr[i2] = b;
    }

    /* renamed from: a */
    public static byte[] m19462a(String str, String str2) {
        byte[] c = C16797ap.m21361c(str);
        byte[] bytes = str2.getBytes();
        byte[] bArr = new byte[c.length + 1 + bytes.length];
        for (int i = 0; i < c.length; i++) {
            bArr[i] = c[i];
        }
        bArr[c.length] = 95;
        for (int i2 = 0; i2 < bytes.length; i2++) {
            bArr[c.length + 1 + i2] = bytes[i2];
        }
        return bArr;
    }

    /* renamed from: a */
    public static byte[] m19459a(byte[] bArr, String str) {
        return m19458a(bArr, C16797ap.m21361c(str));
    }

    /* renamed from: a */
    public static byte[] m19458a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr2.length];
        C17128ag agVar = new C17128ag();
        agVar.m19461a(bArr);
        agVar.m19456b();
        for (int i = 0; i < bArr2.length; i++) {
            bArr3[i] = (byte) (bArr2[i] ^ agVar.m19465a());
        }
        return bArr3;
    }

    /* renamed from: a */
    public static byte[] m19457a(byte[] bArr, byte[] bArr2, boolean z, int i, int i2) {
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
        C17128ag agVar = new C17128ag();
        agVar.m19461a(bArr);
        agVar.m19456b();
        for (int i4 = 0; i4 < i2; i4++) {
            bArr3[i3 + i4] = (byte) (bArr2[i + i4] ^ agVar.m19465a());
        }
        return bArr3;
    }

    /* renamed from: b */
    private void m19456b() {
        this.f54575d = 0;
        this.f54574c = 0;
    }

    /* renamed from: a */
    byte m19465a() {
        this.f54574c = (this.f54574c + 1) % 256;
        this.f54575d = (this.f54575d + m19464a(this.f54573b[this.f54574c])) % 256;
        m19460a(this.f54573b, this.f54574c, this.f54575d);
        byte[] bArr = this.f54573b;
        return bArr[(m19464a(bArr[this.f54574c]) + m19464a(this.f54573b[this.f54575d])) % 256];
    }
}
