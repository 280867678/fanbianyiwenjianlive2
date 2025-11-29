package com.flurry.sdk;

import android.support.annotation.NonNull;

/* renamed from: com.flurry.sdk.io */
/* loaded from: classes.dex */
public final class C1367io extends AbstractC1394jn {
    public C1367io(AbstractC1396jp jpVar) {
        super(jpVar);
    }

    @Override // com.flurry.sdk.AbstractC1397jq
    /* renamed from: a */
    public final EnumC1395jo mo19325a() {
        return EnumC1395jo.FLUSH_FRAME;
    }

    /* renamed from: a */
    public static C1367io m19342a(int i, @NonNull String str) {
        return new C1367io(new C1368ip(i, str));
    }
}
