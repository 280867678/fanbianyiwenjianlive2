package tencent.p743x6;

import android.os.ConditionVariable;
import java.util.Objects;

/* renamed from: tencent.x6.q */
/* loaded from: classes.dex */
public class SimpleCache extends Thread {

    /* renamed from: a */
    public final /* synthetic */ ConditionVariable f25304a;
    public final /* synthetic */ C6745r this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleCache(C6745r rVar, String str, ConditionVariable conditionVariable) {
        super(str);
        this.this$0 = rVar;
        this.f25304a = conditionVariable;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        synchronized (this.this$0) {
            this.f25304a.open();
            C6745r.m1287m(this.this$0);
            Objects.requireNonNull((LeastRecentlyUsedCacheEvictor) this.this$0.f25307b);
        }
    }
}
