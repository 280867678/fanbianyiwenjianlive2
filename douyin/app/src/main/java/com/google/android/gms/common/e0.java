package com.google.android.gms.common;

import java.util.concurrent.Callable;

/* loaded from: classes.dex */
final class e0 extends c0 {
    private final Callable<String> e;

    private e0(Callable<String> callable) {
        super(false, null, null);
        this.e = callable;
    }

    @Override // com.google.android.gms.common.c0
    final String a() {
        try {
            return this.e.call();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
