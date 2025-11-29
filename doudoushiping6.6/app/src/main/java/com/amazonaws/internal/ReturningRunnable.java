package com.amazonaws.internal;

import com.amazonaws.async.Callback;

/* loaded from: classes2.dex */
public abstract class ReturningRunnable<R> {

    /* renamed from: a */
    private final String f6352a;

    /* renamed from: a */
    public abstract R m65903a() throws Exception;

    public ReturningRunnable() {
        this.f6352a = null;
    }

    public ReturningRunnable(String str) {
        this.f6352a = str;
    }

    /* renamed from: b */
    public R m65900b() throws Exception {
        return m65903a();
    }

    /* renamed from: a */
    public void m65902a(final Callback<R> callback) {
        new Thread(new Runnable() { // from class: com.amazonaws.internal.ReturningRunnable.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    callback.m66300a((Callback) ReturningRunnable.this.m65903a());
                } catch (Exception e) {
                    if (ReturningRunnable.this.f6352a == null) {
                        callback.m66301a(e);
                    } else {
                        callback.m66301a(new Exception(ReturningRunnable.this.f6352a, e));
                    }
                }
            }
        }).start();
    }
}
