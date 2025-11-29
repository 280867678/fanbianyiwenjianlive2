package tencent.p307j4;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* renamed from: tencent.j4.m */
/* loaded from: classes.dex */
public final class ExecutionModule_ExecutorFactory implements Object<Executor> {

    /* compiled from: ExecutionModule_ExecutorFactory.java */
    /* renamed from: tencent.j4.m$a */
    /* loaded from: classes.dex */
    public static final class C2586a {

        /* renamed from: a */
        public static final ExecutionModule_ExecutorFactory f11475a = new ExecutionModule_ExecutorFactory();
    }

    public Object get() {
        return new SafeLoggingExecutor(Executors.newSingleThreadExecutor());
    }
}
