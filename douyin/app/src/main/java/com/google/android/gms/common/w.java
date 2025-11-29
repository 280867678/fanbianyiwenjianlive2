package com.google.android.gms.common;

import java.util.Arrays;

/* loaded from: classes.dex */
final class w extends v {
    private final byte[] e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public w(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.e = bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.common.v
    public final byte[] v() {
        return this.e;
    }
}
