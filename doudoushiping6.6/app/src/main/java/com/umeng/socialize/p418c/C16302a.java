package com.umeng.socialize.p418c;

import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.umeng.socialize.utils.C16506e;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: com.umeng.socialize.c.a */
/* loaded from: classes5.dex */
public class C16302a {

    /* renamed from: a */
    public static boolean f50860a;

    /* renamed from: b */
    private static Handler f50861b;

    /* renamed from: c */
    private static ExecutorService f50862c = Executors.newFixedThreadPool(5);

    /* renamed from: d */
    private static ExecutorService f50863d = Executors.newFixedThreadPool(5);

    /* renamed from: a */
    public static void m23290a(Runnable runnable) {
        if (f50861b == null) {
            f50861b = new Handler(Looper.getMainLooper());
        }
        f50861b.post(runnable);
    }

    /* renamed from: a */
    public static void m23289a(Runnable runnable, boolean z) {
        if (!f50860a) {
            new Thread(runnable).start();
        } else if (z) {
            f50863d.execute(runnable);
        } else {
            f50862c.execute(runnable);
        }
    }

    /* renamed from: com.umeng.socialize.c.a$a */
    /* loaded from: classes5.dex */
    public static abstract class AbstractC16303a<T> extends AbstractC16304b {

        /* renamed from: e */
        Dialog f50864e = null;

        public AbstractC16303a(Context context) {
        }

        @Override // com.umeng.socialize.p418c.C16302a.AbstractC16304b
        /* renamed from: a */
        protected void mo23288a(Object obj) {
            super.mo23288a(obj);
            C16506e.m22543a(this.f50864e);
        }

        @Override // com.umeng.socialize.p418c.C16302a.AbstractC16304b
        /* renamed from: c */
        protected void mo23286c() {
            super.mo23286c();
            C16506e.m22533b(this.f50864e);
        }
    }

    /* renamed from: com.umeng.socialize.c.a$b */
    /* loaded from: classes5.dex */
    public static abstract class AbstractC16304b<Result> {

        /* renamed from: f */
        protected Runnable f50865f;

        /* renamed from: a */
        protected void mo23288a(Result result) {
        }

        /* renamed from: b */
        protected abstract Result mo23287b();

        /* renamed from: c */
        protected void mo23286c() {
        }

        /* renamed from: d */
        public final AbstractC16304b<Result> m23285d() {
            this.f50865f = new Runnable() { // from class: com.umeng.socialize.c.a.b.1
                @Override // java.lang.Runnable
                public void run() {
                    final Object b = AbstractC16304b.this.mo23287b();
                    C16302a.m23290a(new Runnable() { // from class: com.umeng.socialize.c.a.b.1.1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public void run() {
                            AbstractC16304b.this.mo23288a(b);
                        }
                    });
                }
            };
            C16302a.m23290a(new Runnable() { // from class: com.umeng.socialize.c.a.b.2
                @Override // java.lang.Runnable
                public void run() {
                    AbstractC16304b.this.mo23286c();
                }
            });
            C16302a.m23289a(this.f50865f, false);
            return this;
        }
    }
}
