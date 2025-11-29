package tencent.p558r7;

import androidx.recyclerview.widget.RecyclerView;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.d5 */
/* loaded from: classes.dex */
public final class C4806d5 extends FutureTask implements Comparable {

    /* renamed from: a */
    public final long f18783a;

    /* renamed from: b */
    public final boolean f18784b;

    /* renamed from: c */
    public final String f18785c;

    /* renamed from: d */
    public final /* synthetic */ C4830f5 f18786d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4806d5(C4830f5 f5Var, Runnable runnable, boolean z, String str) {
        super(runnable, null);
        this.f18786d = f5Var;
        long andIncrement = C4830f5.f18829k.getAndIncrement();
        this.f18783a = andIncrement;
        this.f18785c = str;
        this.f18784b = z;
        if (andIncrement == RecyclerView.FOREVER_NS) {
            f5Var.f18755a.mo4174d().f19578f.m3909a("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C4806d5 d5Var = (C4806d5) obj;
        boolean z = this.f18784b;
        if (z != d5Var.f18784b) {
            return !z ? 1 : -1;
        }
        int i = (this.f18783a > d5Var.f18783a ? 1 : (this.f18783a == d5Var.f18783a ? 0 : -1));
        if (i < 0) {
            return -1;
        }
        if (i > 0) {
            return 1;
        }
        this.f18786d.f18755a.mo4174d().f19579g.m3908b("Two tasks share the same index. index", Long.valueOf(this.f18783a));
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    public final void setException(Throwable th) {
        this.f18786d.f18755a.mo4174d().f19578f.m3908b(this.f18785c, th);
        super.setException(th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4806d5(C4830f5 f5Var, Callable callable, boolean z) {
        super(callable);
        this.f18786d = f5Var;
        long andIncrement = C4830f5.f18829k.getAndIncrement();
        this.f18783a = andIncrement;
        this.f18785c = "Task exception on worker thread";
        this.f18784b = z;
        if (andIncrement == RecyclerView.FOREVER_NS) {
            f5Var.f18755a.mo4174d().f19578f.m3909a("Tasks index overflow");
        }
    }
}
