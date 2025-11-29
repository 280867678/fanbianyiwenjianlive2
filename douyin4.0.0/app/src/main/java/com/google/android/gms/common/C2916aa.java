package com.google.android.gms.common;

import java.util.concurrent.Callable;

/* renamed from: com.google.android.gms.common.aa */
/* loaded from: classes.dex */
final class C2916aa extends C3343y {

    /* renamed from: b */
    private final Callable<String> f20835b;

    private C2916aa(Callable<String> callable) {
        super(false, null, null);
        this.f20835b = callable;
    }

    @Override // com.google.android.gms.common.C3343y
    /* renamed from: b */
    final String mo20963b() {
        try {
            return this.f20835b.call();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
