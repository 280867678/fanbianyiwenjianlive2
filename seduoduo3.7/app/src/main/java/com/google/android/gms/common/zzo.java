package com.google.android.gms.common;

import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class zzo extends zzm {

    /* renamed from: e */
    public final Callable<String> f20137e;

    public zzo(Callable<String> callable) {
        super(false, null, null);
        this.f20137e = callable;
    }

    @Override // com.google.android.gms.common.zzm
    /* renamed from: a */
    public final String mo24696a() {
        try {
            return this.f20137e.call();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
