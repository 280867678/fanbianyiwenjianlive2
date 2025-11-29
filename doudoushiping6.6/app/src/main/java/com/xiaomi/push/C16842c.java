package com.xiaomi.push;

import com.tencent.tinker.loader.shareutil.ShareElfFile;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;

/* renamed from: com.xiaomi.push.c */
/* loaded from: classes5.dex */
public final class C16842c {

    /* renamed from: a */
    private final byte[] f52868a;

    /* renamed from: b */
    private final int f52869b;

    /* renamed from: c */
    private int f52870c;

    /* renamed from: d */
    private final OutputStream f52871d;

    /* renamed from: com.xiaomi.push.c$a */
    /* loaded from: classes5.dex */
    public static class C16843a extends IOException {
        C16843a() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
    }

    private C16842c(OutputStream outputStream, byte[] bArr) {
        this.f52871d = outputStream;
        this.f52868a = bArr;
        this.f52870c = 0;
        this.f52869b = bArr.length;
    }

    private C16842c(byte[] bArr, int i, int i2) {
        this.f52871d = null;
        this.f52868a = bArr;
        this.f52870c = i;
        this.f52869b = i + i2;
    }

    /* renamed from: a */
    public static C16842c m21197a(OutputStream outputStream) {
        return m21196a(outputStream, 4096);
    }

    /* renamed from: a */
    public static C16842c m21196a(OutputStream outputStream, int i) {
        return new C16842c(outputStream, new byte[i]);
    }

    /* renamed from: a */
    public static C16842c m21192a(byte[] bArr, int i, int i2) {
        return new C16842c(bArr, i, i2);
    }

    /* renamed from: b */
    public static int m21187b(int i, C16774a aVar) {
        return m21164f(i) + m21182b(aVar);
    }

    /* renamed from: b */
    public static int m21186b(int i, AbstractC16893dg dgVar) {
        return m21164f(i) + m21181b(dgVar);
    }

    /* renamed from: b */
    public static int m21185b(int i, String str) {
        return m21164f(i) + m21180b(str);
    }

    /* renamed from: b */
    public static int m21184b(int i, boolean z) {
        return m21164f(i) + m21179b(z);
    }

    /* renamed from: b */
    public static int m21182b(C16774a aVar) {
        return m21161h(aVar.m21468a()) + aVar.m21468a();
    }

    /* renamed from: b */
    public static int m21181b(AbstractC16893dg dgVar) {
        int l = dgVar.mo20842l();
        return m21161h(l) + l;
    }

    /* renamed from: b */
    public static int m21180b(String str) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            return m21161h(bytes.length) + bytes.length;
        } catch (UnsupportedEncodingException unused) {
            throw new RuntimeException("UTF-8 not supported.");
        }
    }

    /* renamed from: b */
    public static int m21179b(boolean z) {
        return 1;
    }

    /* renamed from: c */
    public static int m21176c(int i) {
        if (i >= 0) {
            return m21161h(i);
        }
        return 10;
    }

    /* renamed from: c */
    public static int m21175c(int i, int i2) {
        return m21164f(i) + m21176c(i2);
    }

    /* renamed from: c */
    public static int m21174c(int i, long j) {
        return m21164f(i) + m21173c(j);
    }

    /* renamed from: c */
    public static int m21173c(long j) {
        return m21163f(j);
    }

    /* renamed from: d */
    public static int m21171d(int i) {
        return m21161h(i);
    }

    /* renamed from: d */
    public static int m21170d(int i, int i2) {
        return m21164f(i) + m21171d(i2);
    }

    /* renamed from: d */
    public static int m21169d(int i, long j) {
        return m21164f(i) + m21168d(j);
    }

    /* renamed from: d */
    public static int m21168d(long j) {
        return m21163f(j);
    }

    /* renamed from: d */
    private void m21172d() {
        OutputStream outputStream = this.f52871d;
        if (outputStream != null) {
            outputStream.write(this.f52868a, 0, this.f52870c);
            this.f52870c = 0;
            return;
        }
        throw new C16843a();
    }

    /* renamed from: f */
    public static int m21164f(int i) {
        return m21161h(C16919ed.m20729a(i, 0));
    }

    /* renamed from: f */
    public static int m21163f(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (j & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    /* renamed from: h */
    public static int m21161h(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & ShareElfFile.SectionHeader.SHF_MASKPROC) == 0 ? 4 : 5;
    }

    /* renamed from: a */
    public void m21209a() {
        if (this.f52871d != null) {
            m21172d();
        }
    }

    /* renamed from: a */
    public void m21208a(byte b) {
        if (this.f52870c == this.f52869b) {
            m21172d();
        }
        byte[] bArr = this.f52868a;
        int i = this.f52870c;
        this.f52870c = i + 1;
        bArr[i] = b;
    }

    /* renamed from: a */
    public void m21207a(int i) {
        if (i >= 0) {
            m21162g(i);
        } else {
            m21165e(i);
        }
    }

    /* renamed from: a */
    public void m21206a(int i, int i2) {
        m21166e(i, 0);
        m21207a(i2);
    }

    /* renamed from: a */
    public void m21205a(int i, long j) {
        m21166e(i, 0);
        m21200a(j);
    }

    /* renamed from: a */
    public void m21204a(int i, C16774a aVar) {
        m21166e(i, 2);
        m21199a(aVar);
    }

    /* renamed from: a */
    public void m21203a(int i, AbstractC16893dg dgVar) {
        m21166e(i, 2);
        m21198a(dgVar);
    }

    /* renamed from: a */
    public void m21202a(int i, String str) {
        m21166e(i, 2);
        m21195a(str);
    }

    /* renamed from: a */
    public void m21201a(int i, boolean z) {
        m21166e(i, 0);
        m21194a(z);
    }

    /* renamed from: a */
    public void m21200a(long j) {
        m21165e(j);
    }

    /* renamed from: a */
    public void m21199a(C16774a aVar) {
        byte[] b = aVar.m21465b();
        m21162g(b.length);
        m21193a(b);
    }

    /* renamed from: a */
    public void m21198a(AbstractC16893dg dgVar) {
        m21162g(dgVar.mo20843k());
        dgVar.mo20848a(this);
    }

    /* renamed from: a */
    public void m21195a(String str) {
        byte[] bytes = str.getBytes("UTF-8");
        m21162g(bytes.length);
        m21193a(bytes);
    }

    /* renamed from: a */
    public void m21194a(boolean z) {
        m21167e(z ? 1 : 0);
    }

    /* renamed from: a */
    public void m21193a(byte[] bArr) {
        m21178b(bArr, 0, bArr.length);
    }

    /* renamed from: b */
    public int m21191b() {
        if (this.f52871d == null) {
            return this.f52869b - this.f52870c;
        }
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array.");
    }

    /* renamed from: b */
    public void m21190b(int i) {
        m21162g(i);
    }

    /* renamed from: b */
    public void m21189b(int i, int i2) {
        m21166e(i, 0);
        m21190b(i2);
    }

    /* renamed from: b */
    public void m21188b(int i, long j) {
        m21166e(i, 0);
        m21183b(j);
    }

    /* renamed from: b */
    public void m21183b(long j) {
        m21165e(j);
    }

    /* renamed from: b */
    public void m21178b(byte[] bArr, int i, int i2) {
        int i3 = this.f52869b;
        int i4 = this.f52870c;
        if (i3 - i4 >= i2) {
            System.arraycopy(bArr, i, this.f52868a, i4, i2);
            this.f52870c += i2;
            return;
        }
        int i5 = i3 - i4;
        System.arraycopy(bArr, i, this.f52868a, i4, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        this.f52870c = this.f52869b;
        m21172d();
        if (i7 <= this.f52869b) {
            System.arraycopy(bArr, i6, this.f52868a, 0, i7);
            this.f52870c = i7;
            return;
        }
        this.f52871d.write(bArr, i6, i7);
    }

    /* renamed from: c */
    public void m21177c() {
        if (m21191b() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    /* renamed from: e */
    public void m21167e(int i) {
        m21208a((byte) i);
    }

    /* renamed from: e */
    public void m21166e(int i, int i2) {
        m21162g(C16919ed.m20729a(i, i2));
    }

    /* renamed from: e */
    public void m21165e(long j) {
        while (((-128) & j) != 0) {
            m21167e((((int) j) & 127) | 128);
            j >>>= 7;
        }
        m21167e((int) j);
    }

    /* renamed from: g */
    public void m21162g(int i) {
        while ((i & (-128)) != 0) {
            m21167e((i & 127) | 128);
            i >>>= 7;
        }
        m21167e(i);
    }
}
