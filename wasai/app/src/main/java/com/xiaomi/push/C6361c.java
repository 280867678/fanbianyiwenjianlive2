package com.xiaomi.push;

import io.agora.rtc.Constants;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;

/* renamed from: com.xiaomi.push.c */
/* loaded from: classes2.dex */
public final class C6361c {

    /* renamed from: a */
    private final int f24134a;

    /* renamed from: a */
    private final OutputStream f24135a;

    /* renamed from: a */
    private final byte[] f24136a;

    /* renamed from: b */
    private int f24137b;

    /* renamed from: com.xiaomi.push.c$a */
    /* loaded from: classes2.dex */
    public static class C6362a extends IOException {
        C6362a() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
    }

    private C6361c(OutputStream outputStream, byte[] bArr) {
        this.f24135a = outputStream;
        this.f24136a = bArr;
        this.f24137b = 0;
        this.f24134a = bArr.length;
    }

    private C6361c(byte[] bArr, int i, int i2) {
        this.f24135a = null;
        this.f24136a = bArr;
        this.f24137b = i;
        this.f24134a = i + i2;
    }

    /* renamed from: a */
    public static int m2474a(int i) {
        if (i >= 0) {
            return m2430d(i);
        }
        return 10;
    }

    /* renamed from: a */
    public static int m2472a(int i, int i2) {
        return m2435c(i) + m2474a(i2);
    }

    /* renamed from: a */
    public static int m2470a(int i, long j) {
        return m2435c(i) + m2460a(j);
    }

    /* renamed from: a */
    public static int m2468a(int i, C6293a aVar) {
        return m2435c(i) + m2458a(aVar);
    }

    /* renamed from: a */
    public static int m2466a(int i, AbstractC6439e eVar) {
        return m2435c(i) + m2456a(eVar);
    }

    /* renamed from: a */
    public static int m2464a(int i, String str) {
        return m2435c(i) + m2452a(str);
    }

    /* renamed from: a */
    public static int m2462a(int i, boolean z) {
        return m2435c(i) + m2450a(z);
    }

    /* renamed from: a */
    public static int m2460a(long j) {
        return m2432c(j);
    }

    /* renamed from: a */
    public static int m2458a(C6293a aVar) {
        return m2430d(aVar.m2709a()) + aVar.m2709a();
    }

    /* renamed from: a */
    public static int m2456a(AbstractC6439e eVar) {
        int b = eVar.mo26328b();
        return m2430d(b) + b;
    }

    /* renamed from: a */
    public static int m2452a(String str) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            return m2430d(bytes.length) + bytes.length;
        } catch (UnsupportedEncodingException unused) {
            throw new RuntimeException("UTF-8 not supported.");
        }
    }

    /* renamed from: a */
    public static int m2450a(boolean z) {
        return 1;
    }

    /* renamed from: a */
    public static C6361c m2454a(OutputStream outputStream) {
        return m2453a(outputStream, 4096);
    }

    /* renamed from: a */
    public static C6361c m2453a(OutputStream outputStream, int i) {
        return new C6361c(outputStream, new byte[i]);
    }

    /* renamed from: a */
    public static C6361c m2447a(byte[] bArr, int i, int i2) {
        return new C6361c(bArr, i, i2);
    }

    /* renamed from: b */
    public static int m2444b(int i) {
        return m2430d(i);
    }

    /* renamed from: b */
    public static int m2442b(int i, int i2) {
        return m2435c(i) + m2444b(i2);
    }

    /* renamed from: b */
    public static int m2440b(int i, long j) {
        return m2435c(i) + m2438b(j);
    }

    /* renamed from: b */
    public static int m2438b(long j) {
        return m2432c(j);
    }

    /* renamed from: c */
    public static int m2435c(int i) {
        return m2430d(C6468f.m1941a(i, 0));
    }

    /* renamed from: c */
    public static int m2432c(long j) {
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

    /* renamed from: c */
    private void m2436c() {
        OutputStream outputStream = this.f24135a;
        if (outputStream != null) {
            outputStream.write(this.f24136a, 0, this.f24137b);
            this.f24137b = 0;
            return;
        }
        throw new C6362a();
    }

    /* renamed from: d */
    public static int m2430d(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    /* renamed from: a */
    public int m2477a() {
        if (this.f24135a == null) {
            return this.f24134a - this.f24137b;
        }
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array.");
    }

    /* renamed from: a */
    public void m2476a() {
        if (this.f24135a != null) {
            m2436c();
        }
    }

    /* renamed from: a */
    public void m2475a(byte b) {
        if (this.f24137b == this.f24134a) {
            m2436c();
        }
        byte[] bArr = this.f24136a;
        int i = this.f24137b;
        this.f24137b = i + 1;
        bArr[i] = b;
    }

    /* renamed from: a */
    public void m2473a(int i) {
        if (i >= 0) {
            m2429d(i);
        } else {
            m2431c(i);
        }
    }

    /* renamed from: a */
    public void m2471a(int i, int i2) {
        m2433c(i, 0);
        m2473a(i2);
    }

    /* renamed from: a */
    public void m2469a(int i, long j) {
        m2433c(i, 0);
        m2459a(j);
    }

    /* renamed from: a */
    public void m2467a(int i, C6293a aVar) {
        m2433c(i, 2);
        m2457a(aVar);
    }

    /* renamed from: a */
    public void m2465a(int i, AbstractC6439e eVar) {
        m2433c(i, 2);
        m2455a(eVar);
    }

    /* renamed from: a */
    public void m2463a(int i, String str) {
        m2433c(i, 2);
        m2451a(str);
    }

    /* renamed from: a */
    public void m2461a(int i, boolean z) {
        m2433c(i, 0);
        m2449a(z);
    }

    /* renamed from: a */
    public void m2459a(long j) {
        m2431c(j);
    }

    /* renamed from: a */
    public void m2457a(C6293a aVar) {
        byte[] a = aVar.m2708a();
        m2429d(a.length);
        m2448a(a);
    }

    /* renamed from: a */
    public void m2455a(AbstractC6439e eVar) {
        m2429d(eVar.mo26326a());
        eVar.mo2084a(this);
    }

    /* renamed from: a */
    public void m2451a(String str) {
        byte[] bytes = str.getBytes("UTF-8");
        m2429d(bytes.length);
        m2448a(bytes);
    }

    /* renamed from: a */
    public void m2449a(boolean z) {
        m2434c(z ? 1 : 0);
    }

    /* renamed from: a */
    public void m2448a(byte[] bArr) {
        m2446a(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public void m2446a(byte[] bArr, int i, int i2) {
        int i3 = this.f24134a;
        int i4 = this.f24137b;
        if (i3 - i4 >= i2) {
            System.arraycopy(bArr, i, this.f24136a, i4, i2);
            this.f24137b += i2;
            return;
        }
        int i5 = i3 - i4;
        System.arraycopy(bArr, i, this.f24136a, i4, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        this.f24137b = this.f24134a;
        m2436c();
        if (i7 <= this.f24134a) {
            System.arraycopy(bArr, i6, this.f24136a, 0, i7);
            this.f24137b = i7;
            return;
        }
        this.f24135a.write(bArr, i6, i7);
    }

    /* renamed from: b */
    public void m2445b() {
        if (m2477a() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    /* renamed from: b */
    public void m2443b(int i) {
        m2429d(i);
    }

    /* renamed from: b */
    public void m2441b(int i, int i2) {
        m2433c(i, 0);
        m2443b(i2);
    }

    /* renamed from: b */
    public void m2439b(int i, long j) {
        m2433c(i, 0);
        m2437b(j);
    }

    /* renamed from: b */
    public void m2437b(long j) {
        m2431c(j);
    }

    /* renamed from: c */
    public void m2434c(int i) {
        m2475a((byte) i);
    }

    /* renamed from: c */
    public void m2433c(int i, int i2) {
        m2429d(C6468f.m1941a(i, i2));
    }

    /* renamed from: c */
    public void m2431c(long j) {
        while (((-128) & j) != 0) {
            m2434c((((int) j) & Constants.ERR_WATERMARKR_INFO) | 128);
            j >>>= 7;
        }
        m2434c((int) j);
    }

    /* renamed from: d */
    public void m2429d(int i) {
        while ((i & (-128)) != 0) {
            m2434c((i & Constants.ERR_WATERMARKR_INFO) | 128);
            i >>>= 7;
        }
        m2434c(i);
    }
}
