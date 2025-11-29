package com.google.android.gms.common;

import java.util.concurrent.Callable;

/* renamed from: com.google.android.gms.common.aa */
/* loaded from: classes.dex */
final class C2553aa extends C2980y {

    /* renamed from: b */
    private final Callable<String> f18809b;

    private C2553aa(Callable<String> callable) {
        super(false, null, null);
        this.f18809b = callable;
    }

    @Override // com.google.android.gms.common.C2980y
    /* renamed from: b */
    final String mo18378b() {
        try {
            return this.f18809b.call();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
