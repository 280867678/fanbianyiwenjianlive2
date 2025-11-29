package com.flurry.sdk;

import android.support.annotation.NonNull;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes.dex */
public final class dw implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final ThreadGroup f1949a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1950b = 1;

    public dw(String str) {
        this.f1949a = new ThreadGroup(str);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(@NonNull Runnable runnable) {
        Thread thread = new Thread(this.f1949a, runnable);
        thread.setName(this.f1949a.getName() + ":" + thread.getId());
        thread.setPriority(this.f1950b);
        return thread;
    }
}
