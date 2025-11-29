package com.fasterxml.jackson.core.util;

import java.io.OutputStream;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: com.fasterxml.jackson.core.util.c */
/* loaded from: classes3.dex */
public final class C4832c extends OutputStream {

    /* renamed from: a */
    public static final byte[] f14460a = new byte[0];

    /* renamed from: b */
    static final int f14461b = 40;

    /* renamed from: c */
    private static final int f14462c = 500;

    /* renamed from: d */
    private static final int f14463d = 262144;

    /* renamed from: e */
    private final C4830a f14464e;

    /* renamed from: f */
    private final LinkedList<byte[]> f14465f;

    /* renamed from: g */
    private int f14466g;

    /* renamed from: h */
    private byte[] f14467h;

    /* renamed from: i */
    private int f14468i;

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
    }

    public C4832c() {
        this((C4830a) null);
    }

    public C4832c(C4830a aVar) {
        this(aVar, 500);
    }

    public C4832c(int i) {
        this(null, i);
    }

    public C4832c(C4830a aVar, int i) {
        this.f14465f = new LinkedList<>();
        this.f14464e = aVar;
        this.f14467h = aVar == null ? new byte[i] : aVar.m54034a(2);
    }

    /* renamed from: a */
    public void m54017a() {
        this.f14466g = 0;
        this.f14468i = 0;
        if (!this.f14465f.isEmpty()) {
            this.f14465f.clear();
        }
    }

    /* renamed from: b */
    public int m54015b() {
        return this.f14466g + this.f14468i;
    }

    /* renamed from: c */
    public void m54013c() {
        byte[] bArr;
        m54017a();
        C4830a aVar = this.f14464e;
        if (aVar != null && (bArr = this.f14467h) != null) {
            aVar.m54032a(2, bArr);
            this.f14467h = null;
        }
    }

    /* renamed from: a */
    public void m54016a(int i) {
        if (this.f14468i >= this.f14467h.length) {
            m54003i();
        }
        byte[] bArr = this.f14467h;
        int i2 = this.f14468i;
        this.f14468i = i2 + 1;
        bArr[i2] = (byte) i;
    }

    /* renamed from: b */
    public void m54014b(int i) {
        int i2 = this.f14468i;
        int i3 = i2 + 1;
        byte[] bArr = this.f14467h;
        if (i3 < bArr.length) {
            this.f14468i = i2 + 1;
            bArr[i2] = (byte) (i >> 8);
            int i4 = this.f14468i;
            this.f14468i = i4 + 1;
            bArr[i4] = (byte) i;
            return;
        }
        m54016a(i >> 8);
        m54016a(i);
    }

    /* renamed from: c */
    public void m54012c(int i) {
        int i2 = this.f14468i;
        int i3 = i2 + 2;
        byte[] bArr = this.f14467h;
        if (i3 < bArr.length) {
            this.f14468i = i2 + 1;
            bArr[i2] = (byte) (i >> 16);
            int i4 = this.f14468i;
            this.f14468i = i4 + 1;
            bArr[i4] = (byte) (i >> 8);
            int i5 = this.f14468i;
            this.f14468i = i5 + 1;
            bArr[i5] = (byte) i;
            return;
        }
        m54016a(i >> 16);
        m54016a(i >> 8);
        m54016a(i);
    }

    /* renamed from: d */
    public void m54010d(int i) {
        int i2 = this.f14468i;
        int i3 = i2 + 3;
        byte[] bArr = this.f14467h;
        if (i3 < bArr.length) {
            this.f14468i = i2 + 1;
            bArr[i2] = (byte) (i >> 24);
            int i4 = this.f14468i;
            this.f14468i = i4 + 1;
            bArr[i4] = (byte) (i >> 16);
            int i5 = this.f14468i;
            this.f14468i = i5 + 1;
            bArr[i5] = (byte) (i >> 8);
            int i6 = this.f14468i;
            this.f14468i = i6 + 1;
            bArr[i6] = (byte) i;
            return;
        }
        m54016a(i >> 24);
        m54016a(i >> 16);
        m54016a(i >> 8);
        m54016a(i);
    }

    /* renamed from: d */
    public byte[] m54011d() {
        int i = this.f14466g + this.f14468i;
        if (i == 0) {
            return f14460a;
        }
        byte[] bArr = new byte[i];
        Iterator<byte[]> it2 = this.f14465f.iterator();
        int i2 = 0;
        while (it2.hasNext()) {
            byte[] next = it2.next();
            int length = next.length;
            System.arraycopy(next, 0, bArr, i2, length);
            i2 += length;
        }
        System.arraycopy(this.f14467h, 0, bArr, i2, this.f14468i);
        int i3 = i2 + this.f14468i;
        if (i3 == i) {
            if (!this.f14465f.isEmpty()) {
                m54017a();
            }
            return bArr;
        }
        throw new RuntimeException("Internal error: total len assumed to be " + i + ", copied " + i3 + " bytes");
    }

    /* renamed from: e */
    public byte[] m54009e() {
        m54017a();
        return this.f14467h;
    }

    /* renamed from: f */
    public byte[] m54007f() {
        m54003i();
        return this.f14467h;
    }

    /* renamed from: e */
    public byte[] m54008e(int i) {
        this.f14468i = i;
        return m54011d();
    }

    /* renamed from: g */
    public byte[] m54005g() {
        return this.f14467h;
    }

    /* renamed from: f */
    public void m54006f(int i) {
        this.f14468i = i;
    }

    /* renamed from: h */
    public int m54004h() {
        return this.f14468i;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        while (true) {
            int min = Math.min(this.f14467h.length - this.f14468i, i2);
            if (min > 0) {
                System.arraycopy(bArr, i, this.f14467h, this.f14468i, min);
                i += min;
                this.f14468i += min;
                i2 -= min;
            }
            if (i2 > 0) {
                m54003i();
            } else {
                return;
            }
        }
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        m54016a(i);
    }

    /* renamed from: i */
    private void m54003i() {
        int length = this.f14466g + this.f14467h.length;
        if (length >= 0) {
            this.f14466g = length;
            int max = Math.max(this.f14466g >> 1, 1000);
            if (max > 262144) {
                max = 262144;
            }
            this.f14465f.add(this.f14467h);
            this.f14467h = new byte[max];
            this.f14468i = 0;
            return;
        }
        throw new IllegalStateException("Maximum Java array size (2GB) exceeded by `ByteArrayBuilder`");
    }
}
