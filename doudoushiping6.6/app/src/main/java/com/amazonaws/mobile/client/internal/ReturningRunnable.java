package com.amazonaws.mobile.client.internal;

import com.amazonaws.mobile.client.Callback;

/* loaded from: classes2.dex */
public abstract class ReturningRunnable<R> {

    /* renamed from: a */
    private final String f6807a;

    /* renamed from: b */
    public abstract R mo65375b() throws Exception;

    public ReturningRunnable() {
        this.f6807a = null;
    }

    public ReturningRunnable(String str) {
        this.f6807a = str;
    }

    /* renamed from: c */
    public R m65374c() throws Exception {
        return mo65375b();
    }

    /* renamed from: a */
    public void m65377a(final Callback<R> callback) {
        new Thread(new Runnable() { // from class: com.amazonaws.mobile.client.internal.ReturningRunnable.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    callback.mo65381a((Callback) ReturningRunnable.this.mo65375b());
                } catch (Exception e) {
                    if (ReturningRunnable.this.f6807a == null) {
                        callback.mo65382a(e);
                    } else {
                        callback.mo65382a(new Exception(ReturningRunnable.this.f6807a, e));
                    }
                }
            }
        }).start();
    }
}
