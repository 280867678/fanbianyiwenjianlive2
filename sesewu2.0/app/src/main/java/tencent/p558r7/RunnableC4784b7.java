package tencent.p558r7;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.b7 */
/* loaded from: classes.dex */
public final class RunnableC4784b7 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f18723a;

    /* renamed from: b */
    public final /* synthetic */ C4904l7 f18724b;

    public RunnableC4784b7(C4904l7 l7Var, AtomicReference atomicReference) {
        this.f18724b = l7Var;
        this.f18723a = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        synchronized (this.f18723a) {
            AtomicReference atomicReference = this.f18723a;
            C4866i5 i5Var = this.f18724b.f18755a;
            C4836g gVar = i5Var.f18955g;
            String m = i5Var.m4161q().m3949m();
            C4912m3 m3Var = C4924n3.f19142L;
            Objects.requireNonNull(gVar);
            if (m == null) {
                str = (String) m3Var.m4056a(null);
            } else {
                str = (String) m3Var.m4056a(gVar.f18850c.mo4269b(m, m3Var.f19090a));
            }
            atomicReference.set(str);
            this.f18723a.notify();
        }
    }
}
