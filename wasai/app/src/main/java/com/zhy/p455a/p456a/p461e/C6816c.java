package com.zhy.p455a.p456a.p461e;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* compiled from: Platform.java */
/* renamed from: com.zhy.a.a.e.c */
/* loaded from: classes2.dex */
public class C6816c {

    /* renamed from: a */
    private static final C6816c f26193a = m343c();

    /* renamed from: a */
    public static C6816c m345a() {
        L.m346a(f26193a.getClass().toString());
        return f26193a;
    }

    /* renamed from: c */
    private static C6816c m343c() {
        try {
            Class.forName("android.os.Build");
            if (Build.VERSION.SDK_INT != 0) {
                return new C6817a();
            }
        } catch (ClassNotFoundException unused) {
        }
        return new C6816c();
    }

    /* renamed from: b */
    public Executor mo342b() {
        return Executors.newCachedThreadPool();
    }

    /* renamed from: a */
    public void m344a(Runnable runnable) {
        mo342b().execute(runnable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Platform.java */
    /* renamed from: com.zhy.a.a.e.c$a */
    /* loaded from: classes2.dex */
    public static class C6817a extends C6816c {
        C6817a() {
        }

        @Override // com.zhy.p455a.p456a.p461e.C6816c
        /* renamed from: b */
        public Executor mo342b() {
            return new ExecutorC6818a();
        }

        /* compiled from: Platform.java */
        /* renamed from: com.zhy.a.a.e.c$a$a */
        /* loaded from: classes2.dex */
        static class ExecutorC6818a implements Executor {

            /* renamed from: a */
            private final Handler f26194a = new Handler(Looper.getMainLooper());

            ExecutorC6818a() {
            }

            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                this.f26194a.post(runnable);
            }
        }
    }
}
