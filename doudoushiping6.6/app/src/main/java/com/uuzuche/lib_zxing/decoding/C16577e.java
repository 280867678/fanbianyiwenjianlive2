package com.uuzuche.lib_zxing.decoding;

import android.app.Activity;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* renamed from: com.uuzuche.lib_zxing.decoding.e */
/* loaded from: classes5.dex */
public final class C16577e {

    /* renamed from: a */
    private static final int f52080a = 300;

    /* renamed from: c */
    private final Activity f52082c;

    /* renamed from: b */
    private final ScheduledExecutorService f52081b = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC16579a());

    /* renamed from: d */
    private ScheduledFuture<?> f52083d = null;

    public C16577e(Activity activity) {
        this.f52082c = activity;
        m22322a();
    }

    /* renamed from: a */
    public void m22322a() {
        m22320c();
        this.f52083d = this.f52081b.schedule(new DialogInterface$OnCancelListenerC16576d(this.f52082c), 300L, TimeUnit.SECONDS);
    }

    /* renamed from: c */
    private void m22320c() {
        ScheduledFuture<?> scheduledFuture = this.f52083d;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f52083d = null;
        }
    }

    /* renamed from: b */
    public void m22321b() {
        m22320c();
        this.f52081b.shutdown();
    }

    /* renamed from: com.uuzuche.lib_zxing.decoding.e$a */
    /* loaded from: classes5.dex */
    private static final class ThreadFactoryC16579a implements ThreadFactory {
        private ThreadFactoryC16579a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setDaemon(true);
            return thread;
        }
    }
}
