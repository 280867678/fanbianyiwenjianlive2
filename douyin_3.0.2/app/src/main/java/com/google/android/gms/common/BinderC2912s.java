package com.google.android.gms.common;

import java.util.Arrays;

/* renamed from: com.google.android.gms.common.s */
/* loaded from: classes.dex */
final class BinderC2912s extends AbstractBinderC2911q {

    /* renamed from: a */
    private final byte[] f19640a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public BinderC2912s(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f19640a = bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.common.AbstractBinderC2911q
    /* renamed from: c */
    public final byte[] mo18520c() {
        return this.f19640a;
    }
}
