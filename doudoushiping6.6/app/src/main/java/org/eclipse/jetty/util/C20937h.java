package org.eclipse.jetty.util;

import java.io.ByteArrayOutputStream;

/* renamed from: org.eclipse.jetty.util.h */
/* loaded from: classes.dex */
public class C20937h extends ByteArrayOutputStream {
    public C20937h() {
    }

    public C20937h(int i) {
        super(i);
    }

    /* renamed from: a */
    public byte[] m3187a() {
        return this.buf;
    }

    /* renamed from: b */
    public int m3185b() {
        return this.count;
    }

    /* renamed from: a */
    public void m3186a(int i) {
        this.count = i;
    }

    /* renamed from: b */
    public void m3184b(int i) {
        reset();
        if (this.buf.length < i) {
            this.buf = new byte[i];
        }
    }

    /* renamed from: c */
    public void m3183c(int i) {
        byte[] bArr = this.buf;
        int i2 = this.count;
        this.count = i2 + 1;
        bArr[i2] = (byte) i;
    }
}
