package com.huawei.hmf.tasks;

import com.huawei.hmf.tasks.p303a.C3196a;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* renamed from: com.huawei.hmf.tasks.g */
/* loaded from: classes.dex */
public final class C3213g {

    /* renamed from: a */
    private static final C3213g f15295a = new C3213g();

    /* renamed from: c */
    private final ExecutorService f15297c = C3196a.m9445a();

    /* renamed from: b */
    private final Executor f15296b = new ExecutorC3214a();

    /* renamed from: d */
    private final Executor f15298d = C3196a.m9444b();

    /* renamed from: com.huawei.hmf.tasks.g$a */
    /* loaded from: classes.dex */
    static final class ExecutorC3214a implements Executor {
        ExecutorC3214a() {
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    }

    private C3213g() {
    }

    /* renamed from: a */
    public static Executor m9416a() {
        return f15295a.f15298d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static ExecutorService m9415b() {
        return f15295a.f15297c;
    }
}
