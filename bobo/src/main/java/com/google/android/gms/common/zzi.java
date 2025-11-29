package com.google.android.gms.common;

import java.util.Arrays;

/* access modifiers changed from: package-private */
public final class zzi extends zzh {
    private final byte[] zzflc;

    zzi(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.zzflc = bArr;
    }

    /* access modifiers changed from: package-private */
    @Override // com.google.android.gms.common.zzh
    public final byte[] getBytes() {
        return this.zzflc;
    }
}
