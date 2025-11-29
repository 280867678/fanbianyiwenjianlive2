package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.settings.SettingsDataProvider;
import java.lang.Thread;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public class CrashlyticsUncaughtExceptionHandler implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    public final CrashListener f27001a;

    /* renamed from: b */
    public final SettingsDataProvider f27002b;

    /* renamed from: c */
    public final Thread.UncaughtExceptionHandler f27003c;

    /* renamed from: d */
    public final AtomicBoolean f27004d = new AtomicBoolean(false);

    /* loaded from: classes2.dex */
    interface CrashListener {
        /* renamed from: a */
        void mo16297a(SettingsDataProvider settingsDataProvider, Thread thread, Throwable th);
    }

    public CrashlyticsUncaughtExceptionHandler(CrashListener crashListener, SettingsDataProvider settingsDataProvider, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f27001a = crashListener;
        this.f27002b = settingsDataProvider;
        this.f27003c = uncaughtExceptionHandler;
    }

    /* renamed from: a */
    public boolean m16298a() {
        return this.f27004d.get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Thread$UncaughtExceptionHandler] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Thread$UncaughtExceptionHandler] */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.google.firebase.crashlytics.internal.Logger] */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.google.firebase.crashlytics.internal.Logger] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Thread] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.concurrent.atomic.AtomicBoolean] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Thread] */
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        this.f27004d.set(true);
        ?? r1 = "Crashlytics completed exception processing. Invoking default exception handler.";
        try {
            try {
                if (thread == 0) {
                    Logger.m16548a().m16544b("Could not handle uncaught exception; null thread");
                } else if (th == null) {
                    Logger.m16548a().m16544b("Could not handle uncaught exception; null throwable");
                } else {
                    this.f27001a.mo16297a(this.f27002b, thread, th);
                }
            } catch (Exception e) {
                Logger.m16548a().m16543b("An error occurred in the uncaught exception handler", e);
            }
            Logger.m16548a().m16546a(r1);
            r1 = this.f27003c;
            r1.uncaughtException(thread, th);
            thread = this.f27004d;
            thread.set(false);
        } catch (Throwable th2) {
            Logger.m16548a().m16546a(r1);
            this.f27003c.uncaughtException(thread, th);
            this.f27004d.set(false);
            throw th2;
        }
    }
}
