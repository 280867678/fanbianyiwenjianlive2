package com.google.android.gms.common;

import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
abstract class x extends v {
    private static final WeakReference<byte[]> f = new WeakReference<>(null);
    private WeakReference<byte[]> e = f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public x(byte[] bArr) {
        super(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.common.v
    public final byte[] v() {
        byte[] bArr;
        synchronized (this) {
            bArr = this.e.get();
            if (bArr == null) {
                bArr = w();
                this.e = new WeakReference<>(bArr);
            }
        }
        return bArr;
    }

    protected abstract byte[] w();
}
