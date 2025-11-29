package tencent.p467o9;

import java.util.concurrent.Callable;

/* compiled from: CrashlyticsController.java */
/* renamed from: tencent.o9.x */
/* loaded from: classes.dex */
public class CallableC4085x implements Callable<Void> {

    /* renamed from: a */
    public final /* synthetic */ String f16334a;
    public final /* synthetic */ C4082v this$0;

    public CallableC4085x(C4082v vVar, String str) {
        this.this$0 = vVar;
        this.f16334a = str;
    }

    @Override // java.util.concurrent.Callable
    public Void call() {
        C4082v.m5383a(this.this$0, this.f16334a);
        return null;
    }
}
