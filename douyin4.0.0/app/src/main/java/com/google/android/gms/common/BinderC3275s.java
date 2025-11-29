package com.google.android.gms.common;

import java.util.Arrays;

/* renamed from: com.google.android.gms.common.s */
/* loaded from: classes.dex */
final class BinderC3275s extends AbstractBinderC3274q {

    /* renamed from: a */
    private final byte[] f21666a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public BinderC3275s(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f21666a = bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.common.AbstractBinderC3274q
    /* renamed from: c */
    public final byte[] mo21105c() {
        return this.f21666a;
    }
}
