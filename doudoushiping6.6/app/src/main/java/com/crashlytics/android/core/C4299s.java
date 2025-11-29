package com.crashlytics.android.core;

import io.fabric.sdk.android.C17558d;
import io.fabric.sdk.android.services.settings.C17719t;
import java.lang.Thread;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.crashlytics.android.core.s */
/* loaded from: classes2.dex */
class C4299s implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    private final AbstractC4300a f12576a;

    /* renamed from: b */
    private final AbstractC4301b f12577b;

    /* renamed from: c */
    private final boolean f12578c;

    /* renamed from: d */
    private final Thread.UncaughtExceptionHandler f12579d;

    /* renamed from: e */
    private final AtomicBoolean f12580e = new AtomicBoolean(false);

    /* renamed from: com.crashlytics.android.core.s$a */
    /* loaded from: classes2.dex */
    interface AbstractC4300a {
        /* renamed from: a */
        void mo56271a(AbstractC4301b bVar, Thread thread, Throwable th, boolean z);
    }

    /* renamed from: com.crashlytics.android.core.s$b */
    /* loaded from: classes2.dex */
    interface AbstractC4301b {
        /* renamed from: a */
        C17719t mo56270a();
    }

    public C4299s(AbstractC4300a aVar, AbstractC4301b bVar, boolean z, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f12576a = aVar;
        this.f12577b = bVar;
        this.f12578c = z;
        this.f12579d = uncaughtExceptionHandler;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Thread$UncaughtExceptionHandler] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Thread$UncaughtExceptionHandler] */
    /* JADX WARN: Type inference failed for: r3v3, types: [io.fabric.sdk.android.l] */
    /* JADX WARN: Type inference failed for: r4v1, types: [io.fabric.sdk.android.l] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Thread] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Thread] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.concurrent.atomic.AtomicBoolean] */
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        ?? r0 = "Crashlytics completed exception processing. Invoking default exception handler.";
        this.f12580e.set(true);
        try {
            try {
                this.f12576a.mo56271a(this.f12577b, thread, th, this.f12578c);
            } catch (Exception e) {
                C17558d.m18063i().mo17992e(C4287m.f12538a, "An error occurred in the uncaught exception handler", e);
            }
        } finally {
            C17558d.m18063i().mo18001a(C4287m.f12538a, r0);
            this.f12579d.uncaughtException(thread, th);
            this.f12580e.set(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m56272a() {
        return this.f12580e.get();
    }
}
