package com.google.android.gms.common;

import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public abstract class zzg extends zze {

    /* renamed from: b */
    public static final WeakReference<byte[]> f20126b = new WeakReference<>(null);

    /* renamed from: c */
    public WeakReference<byte[]> f20127c = f20126b;

    public zzg(byte[] bArr) {
        super(bArr);
    }

    @Override // com.google.android.gms.common.zze
    /* renamed from: t */
    public final byte[] mo24705t() {
        byte[] bArr;
        synchronized (this) {
            bArr = this.f20127c.get();
            if (bArr == null) {
                bArr = mo24704u();
                this.f20127c = new WeakReference<>(bArr);
            }
        }
        return bArr;
    }

    /* renamed from: u */
    public abstract byte[] mo24704u();
}
