package tencent.p467o9;

import java.util.concurrent.Callable;

/* compiled from: CrashlyticsController.java */
/* renamed from: tencent.o9.w */
/* loaded from: classes.dex */
public class CallableC4084w implements Callable<Void> {

    /* renamed from: a */
    public final /* synthetic */ long f16332a;

    /* renamed from: b */
    public final /* synthetic */ String f16333b;
    public final /* synthetic */ C4082v this$0;

    public CallableC4084w(C4082v vVar, long j, String str) {
        this.this$0 = vVar;
        this.f16332a = j;
        this.f16333b = str;
    }

    @Override // java.util.concurrent.Callable
    public Void call() {
        CrashlyticsUncaughtExceptionHandler f0Var = this.this$0.f16327l;
        if (f0Var != null && f0Var.f16238e.get()) {
            return null;
        }
        this.this$0.f16323h.f17156b.mo4914c(this.f16332a, this.f16333b);
        return null;
    }
}
