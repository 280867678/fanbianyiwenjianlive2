package tencent.p467o9;

import android.os.Bundle;
import java.util.concurrent.Callable;

/* compiled from: CrashlyticsController.java */
/* renamed from: tencent.o9.y */
/* loaded from: classes.dex */
public class CallableC4086y implements Callable<Void> {

    /* renamed from: a */
    public final /* synthetic */ long f16335a;
    public final /* synthetic */ C4082v this$0;

    public CallableC4086y(C4082v vVar, long j) {
        this.this$0 = vVar;
        this.f16335a = j;
    }

    @Override // java.util.concurrent.Callable
    public Void call() {
        Bundle bundle = new Bundle();
        bundle.putInt("fatal", 1);
        bundle.putLong("timestamp", this.f16335a);
        this.this$0.f16325j.mo7055a("_ae", bundle);
        return null;
    }
}
