package com.amazonaws.mobile.client.internal;

import android.util.Log;
import com.amazonaws.mobile.client.Callback;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes2.dex */
public class InternalCallback<R> implements Callback<R> {

    /* renamed from: a */
    private static final String f6796a = "InternalCallback";

    /* renamed from: b */
    private Callback<R> f6797b;

    /* renamed from: c */
    private Mode f6798c;

    /* renamed from: d */
    private CountDownLatch f6799d;

    /* renamed from: e */
    private Runnable f6800e;

    /* renamed from: f */
    private R f6801f;

    /* renamed from: g */
    private Exception f6802g;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public enum Mode {
        Callback,
        Async,
        Sync,
        Done
    }

    public InternalCallback() {
        this(null);
    }

    public InternalCallback(Callback<R> callback) {
        this.f6797b = callback;
        this.f6798c = Mode.Callback;
        this.f6799d = new CountDownLatch(1);
    }

    @Override // com.amazonaws.mobile.client.Callback
    /* renamed from: a */
    public void mo65381a(R r) {
        m65380a(r, null);
    }

    @Override // com.amazonaws.mobile.client.Callback
    /* renamed from: a */
    public void mo65382a(Exception exc) {
        m65380a(null, exc);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.amazonaws.mobile.client.internal.InternalCallback$2 */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C29182 {

        /* renamed from: a */
        static final /* synthetic */ int[] f6805a = new int[Mode.values().length];

        static {
            try {
                f6805a[Mode.Callback.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6805a[Mode.Async.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6805a[Mode.Sync.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6805a[Mode.Done.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m65380a(R r, Exception exc) {
        int i = C29182.f6805a[this.f6798c.ordinal()];
        if (i == 1 || i == 2) {
            if (exc == null) {
                this.f6797b.mo65381a((Callback<R>) r);
            } else {
                this.f6797b.mo65382a(exc);
            }
        } else if (i == 3) {
            this.f6801f = r;
            this.f6802g = exc;
            this.f6799d.countDown();
        } else if (i == 4) {
            Log.w(f6796a, "Library attempted to call user callback twice, expected only once");
        }
        this.f6798c = Mode.Done;
        this.f6797b = null;
    }

    /* renamed from: a */
    public void m65379a(final Runnable runnable) {
        if (this.f6798c == Mode.Done) {
            Log.e(f6796a, "Duplicate call to execute code.", new RuntimeException("Internal error, duplicate call"));
        }
        this.f6798c = Mode.Async;
        this.f6799d = null;
        new Thread(new Runnable() { // from class: com.amazonaws.mobile.client.internal.InternalCallback.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    runnable.run();
                } catch (Exception e) {
                    InternalCallback.this.m65380a(null, e);
                }
            }
        }).start();
    }

    /* renamed from: b */
    public R m65378b(Runnable runnable) throws Exception {
        if (this.f6798c == Mode.Done) {
            Log.e(f6796a, "Duplicate call to execute code.", new RuntimeException("Internal error, duplicate call"));
        }
        this.f6798c = Mode.Sync;
        try {
            runnable.run();
            this.f6799d.await();
        } catch (Exception e) {
            this.f6802g = e;
        }
        Exception exc = this.f6802g;
        R r = this.f6801f;
        this.f6802g = null;
        this.f6801f = null;
        if (exc == null) {
            return r;
        }
        throw exc;
    }
}
