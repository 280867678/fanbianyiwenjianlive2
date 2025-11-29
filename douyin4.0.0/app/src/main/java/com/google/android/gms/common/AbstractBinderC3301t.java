package com.google.android.gms.common;

import java.lang.ref.WeakReference;

/* renamed from: com.google.android.gms.common.t */
/* loaded from: classes.dex */
abstract class AbstractBinderC3301t extends AbstractBinderC3274q {

    /* renamed from: b */
    private static final WeakReference<byte[]> f21765b = new WeakReference<>(null);

    /* renamed from: a */
    private WeakReference<byte[]> f21766a = f21765b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractBinderC3301t(byte[] bArr) {
        super(bArr);
    }

    /* renamed from: d */
    protected abstract byte[] mo20969d();

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.common.AbstractBinderC3274q
    /* renamed from: c */
    public final byte[] mo21105c() {
        byte[] bArr;
        synchronized (this) {
            bArr = this.f21766a.get();
            if (bArr == null) {
                bArr = mo20969d();
                this.f21766a = new WeakReference<>(bArr);
            }
        }
        return bArr;
    }
}
