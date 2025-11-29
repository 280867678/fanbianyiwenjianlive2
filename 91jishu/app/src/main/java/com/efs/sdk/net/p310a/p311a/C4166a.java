package com.efs.sdk.net.p310a.p311a;

import java.io.FilterOutputStream;
import java.io.OutputStream;

/* renamed from: com.efs.sdk.net.a.a.a */
/* loaded from: classes.dex */
public final class C4166a extends FilterOutputStream {

    /* renamed from: a */
    private long f15412a;

    public C4166a(OutputStream outputStream) {
        super(outputStream);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i) {
        ((FilterOutputStream) this).out.write(i);
        this.f15412a++;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        ((FilterOutputStream) this).out.write(bArr, i, i2);
        this.f15412a += i2;
    }
}
