package com.google.android.gms.common;

import java.lang.ref.WeakReference;

/* renamed from: com.google.android.gms.common.t */
/* loaded from: classes.dex */
abstract class AbstractBinderC2938t extends AbstractBinderC2911q {

    /* renamed from: b */
    private static final WeakReference<byte[]> f19739b = new WeakReference<>(null);

    /* renamed from: a */
    private WeakReference<byte[]> f19740a = f19739b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractBinderC2938t(byte[] bArr) {
        super(bArr);
    }

    /* renamed from: d */
    protected abstract byte[] mo18384d();

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.common.AbstractBinderC2911q
    /* renamed from: c */
    public final byte[] mo18520c() {
        byte[] bArr;
        synchronized (this) {
            bArr = this.f19740a.get();
            if (bArr == null) {
                bArr = mo18384d();
                this.f19740a = new WeakReference<>(bArr);
            }
        }
        return bArr;
    }
}
