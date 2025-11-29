package com.amazonaws.event;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes2.dex */
public class ProgressListenerCallbackExecutor {

    /* renamed from: a */
    static ExecutorService f6221a = m66029c();

    /* renamed from: b */
    private final ProgressListener f6222b;

    /* renamed from: a */
    public static Future<?> m66032a(final ProgressListener progressListener, final ProgressEvent progressEvent) {
        if (progressListener == null) {
            return null;
        }
        return f6221a.submit(new Runnable() { // from class: com.amazonaws.event.ProgressListenerCallbackExecutor.1
            @Override // java.lang.Runnable
            public void run() {
                ProgressListener.this.progressChanged(progressEvent);
            }
        });
    }

    public ProgressListenerCallbackExecutor(ProgressListener progressListener) {
        this.f6222b = progressListener;
    }

    public ProgressListenerCallbackExecutor() {
        this.f6222b = null;
    }

    /* renamed from: a */
    public void m66034a(final ProgressEvent progressEvent) {
        if (this.f6222b != null) {
            f6221a.submit(new Runnable() { // from class: com.amazonaws.event.ProgressListenerCallbackExecutor.2
                @Override // java.lang.Runnable
                public void run() {
                    ProgressListenerCallbackExecutor.this.f6222b.progressChanged(progressEvent);
                }
            });
        }
    }

    /* renamed from: a */
    protected ProgressListener m66035a() {
        return this.f6222b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public static ExecutorService m66030b() {
        return f6221a;
    }

    /* renamed from: a */
    public static ProgressListenerCallbackExecutor m66033a(ProgressListener progressListener) {
        if (progressListener == null) {
            return null;
        }
        return new ProgressListenerCallbackExecutor(progressListener);
    }

    /* renamed from: c */
    static ExecutorService m66029c() {
        return Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.amazonaws.event.ProgressListenerCallbackExecutor.3
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable);
                thread.setName("android-sdk-progress-listener-callback-thread");
                thread.setDaemon(true);
                return thread;
            }
        });
    }
}
