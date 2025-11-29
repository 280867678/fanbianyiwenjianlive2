package com.efs.sdk.net.p311a.p312a;

import java.io.FilterOutputStream;
import java.io.OutputStream;

/* renamed from: com.efs.sdk.net.a.a.a */
/* loaded from: classes.dex */
public final class C4144a extends FilterOutputStream {

    /* renamed from: a */
    private long f15400a;

    public C4144a(OutputStream outputStream) {
        super(outputStream);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i) {
        ((FilterOutputStream) this).out.write(i);
        this.f15400a++;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        ((FilterOutputStream) this).out.write(bArr, i, i2);
        this.f15400a += i2;
    }
}
