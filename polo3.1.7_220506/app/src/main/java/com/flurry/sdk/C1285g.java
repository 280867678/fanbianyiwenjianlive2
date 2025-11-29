package com.flurry.sdk;

import java.util.concurrent.Future;

/* renamed from: com.flurry.sdk.g */
/* loaded from: classes.dex */
public class C1285g extends C1350i {
    public C1285g(String str) {
        super(str, null, true);
    }

    @Override // com.flurry.sdk.C1350i, com.flurry.sdk.AbstractC1320h
    public Future<Void> runAfter(Runnable runnable, long j) {
        return super.runAfter(runnable, j);
    }

    @Override // com.flurry.sdk.C1350i, com.flurry.sdk.AbstractC1320h
    public Future<Void> runAsync(Runnable runnable) {
        return super.runAsync(runnable);
    }

    @Override // com.flurry.sdk.C1350i, com.flurry.sdk.AbstractC1320h
    public void runSync(Runnable runnable) {
        super.runSync(runnable);
    }
}
