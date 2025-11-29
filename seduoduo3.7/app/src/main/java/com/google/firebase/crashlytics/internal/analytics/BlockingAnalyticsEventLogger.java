package com.google.firebase.crashlytics.internal.analytics;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.Logger;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class BlockingAnalyticsEventLogger implements AnalyticsEventReceiver, AnalyticsEventLogger {

    /* renamed from: a */
    public final CrashlyticsOriginAnalyticsEventLogger f26844a;

    /* renamed from: b */
    public final int f26845b;

    /* renamed from: c */
    public final TimeUnit f26846c;

    /* renamed from: e */
    public CountDownLatch f26848e;

    /* renamed from: d */
    public final Object f26847d = new Object();

    /* renamed from: f */
    public boolean f26849f = false;

    public BlockingAnalyticsEventLogger(@NonNull CrashlyticsOriginAnalyticsEventLogger crashlyticsOriginAnalyticsEventLogger, int i, TimeUnit timeUnit) {
        this.f26844a = crashlyticsOriginAnalyticsEventLogger;
        this.f26845b = i;
        this.f26846c = timeUnit;
    }

    @Override // com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger
    /* renamed from: a */
    public void mo16508a(@NonNull String str, @Nullable Bundle bundle) {
        synchronized (this.f26847d) {
            Logger.m16548a().m16546a("Logging Crashlytics event to Firebase");
            this.f26848e = new CountDownLatch(1);
            this.f26849f = false;
            this.f26844a.mo16508a(str, bundle);
            Logger.m16548a().m16546a("Awaiting app exception callback from FA...");
            try {
                if (this.f26848e.await(this.f26845b, this.f26846c)) {
                    this.f26849f = true;
                    Logger.m16548a().m16546a("App exception callback received from FA listener.");
                } else {
                    Logger.m16548a().m16546a("Timeout exceeded while awaiting app exception callback from FA listener.");
                }
            } catch (InterruptedException unused) {
                Logger.m16548a().m16546a("Interrupted while awaiting app exception callback from FA listener.");
            }
            this.f26848e = null;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.analytics.AnalyticsEventReceiver
    public void onEvent(@NonNull String str, @NonNull Bundle bundle) {
        CountDownLatch countDownLatch = this.f26848e;
        if (countDownLatch != null && "_ae".equals(str)) {
            countDownLatch.countDown();
        }
    }
}
