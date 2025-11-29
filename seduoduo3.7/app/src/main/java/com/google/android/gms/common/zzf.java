package com.google.android.gms.common;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzf extends zze {

    /* renamed from: b */
    public final byte[] f20125b;

    public zzf(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f20125b = bArr;
    }

    @Override // com.google.android.gms.common.zze
    /* renamed from: t */
    public final byte[] mo24705t() {
        return this.f20125b;
    }
}
