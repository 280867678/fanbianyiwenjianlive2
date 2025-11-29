package tencent.p118d3;

import java.util.concurrent.Executor;

/* renamed from: tencent.d3.e */
/* loaded from: classes.dex */
public final class Executors {

    /* renamed from: a */
    public static final Executor f7199a = new ExecutorC1476a();

    /* renamed from: b */
    public static final Executor f7200b = new ExecutorC1477b();

    /* compiled from: Executors.java */
    /* renamed from: tencent.d3.e$a */
    /* loaded from: classes.dex */
    public class ExecutorC1476a implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            C1479j.m9251f().post(runnable);
        }
    }

    /* compiled from: Executors.java */
    /* renamed from: tencent.d3.e$b */
    /* loaded from: classes.dex */
    public class ExecutorC1477b implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            runnable.run();
        }
    }
}
