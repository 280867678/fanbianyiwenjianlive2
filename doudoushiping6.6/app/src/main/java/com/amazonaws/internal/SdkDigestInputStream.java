package com.amazonaws.internal;

import java.io.IOException;
import java.io.InputStream;
import java.security.DigestInputStream;
import java.security.MessageDigest;

/* loaded from: classes2.dex */
public class SdkDigestInputStream extends DigestInputStream implements MetricAware {

    /* renamed from: a */
    static final /* synthetic */ boolean f6355a = !SdkDigestInputStream.class.desiredAssertionStatus();

    /* renamed from: b */
    private static final int f6356b = 2048;

    public SdkDigestInputStream(InputStream inputStream, MessageDigest messageDigest) {
        super(inputStream, messageDigest);
    }

    @Override // com.amazonaws.internal.MetricAware
    @Deprecated
    /* renamed from: d */
    public final boolean mo65812d() {
        if (this.in instanceof MetricAware) {
            return ((MetricAware) this.in).mo65812d();
        }
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        if (j <= 0) {
            return j;
        }
        byte[] bArr = new byte[(int) Math.min(2048L, j)];
        long j2 = j;
        while (j2 > 0) {
            int read = read(bArr, 0, (int) Math.min(j2, bArr.length));
            if (read != -1) {
                j2 -= read;
            } else if (j2 == j) {
                return -1L;
            } else {
                return j - j2;
            }
        }
        if (f6355a || j2 == 0) {
            return j;
        }
        throw new AssertionError();
    }
}
