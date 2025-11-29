package tencent.p465o7;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.w0 */
/* loaded from: classes.dex */
public final class C3997w0 {

    /* renamed from: a */
    public final C3790i3 f16118a;

    /* renamed from: b */
    public C3806j4 f16119b;

    /* renamed from: c */
    public final C3696c f16120c = new C3696c();

    /* renamed from: d */
    public final C4010wd f16121d = new C4010wd();

    public C3997w0() {
        C3790i3 i3Var = new C3790i3();
        this.f16118a = i3Var;
        this.f16119b = i3Var.f15708b.m6108a();
        i3Var.f15710d.f16124a.put("internal.registerCallback", new Callable() { // from class: tencent.o7.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C3997w0 w0Var = C3997w0.this;
                Objects.requireNonNull(w0Var);
                return new C3950sd(w0Var.f16121d);
            }
        });
        i3Var.f15710d.f16124a.put("internal.eventLogger", new Callable() { // from class: tencent.o7.a0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new C3944s7(C3997w0.this.f16120c);
            }
        });
    }

    /* renamed from: a */
    public final void m5607a(C3687b5 b5Var) {
        AbstractC3801j jVar;
        try {
            this.f16119b = this.f16118a.f15708b.m6108a();
            if (!(this.f16118a.m6169a(this.f16119b, (C3747f5[]) b5Var.m6362u().toArray(new C3747f5[0])) instanceof C3771h)) {
                for (C4044z4 z4Var : b5Var.m6364s().m5566v()) {
                    List u = z4Var.m5485u();
                    String t = z4Var.m5486t();
                    Iterator it = u.iterator();
                    while (it.hasNext()) {
                        AbstractC3891p a = this.f16118a.m6169a(this.f16119b, (C3747f5) it.next());
                        if (a instanceof C3846m) {
                            C3806j4 j4Var = this.f16119b;
                            if (!j4Var.m6102g(t)) {
                                jVar = null;
                            } else {
                                AbstractC3891p d = j4Var.m6105d(t);
                                if (d instanceof AbstractC3801j) {
                                    jVar = (AbstractC3801j) d;
                                } else {
                                    throw new IllegalStateException("Invalid function name: ".concat(String.valueOf(t)));
                                }
                            }
                            if (jVar != null) {
                                jVar.mo5609a(this.f16119b, Collections.singletonList(a));
                            } else {
                                throw new IllegalStateException("Rule function is undefined: ".concat(String.valueOf(t)));
                            }
                        } else {
                            throw new IllegalArgumentException("Invalid rule definition");
                        }
                    }
                }
                return;
            }
            throw new IllegalStateException("Program loading failed");
        } catch (Throwable th) {
            throw new C3923r1(th);
        }
    }

    /* renamed from: b */
    public final boolean m5606b(C3681b bVar) {
        try {
            C3696c cVar = this.f16120c;
            cVar.f15571a = bVar;
            cVar.f15572b = bVar.clone();
            cVar.f15573c.clear();
            this.f16118a.f15709c.m6103f("runtime.counter", new C3786i(Double.valueOf(0.0d)));
            this.f16121d.m5588a(this.f16119b.m6108a(), this.f16120c);
            C3696c cVar2 = this.f16120c;
            if (!(!cVar2.f15572b.equals(cVar2.f15571a))) {
                if (!(!this.f16120c.f15573c.isEmpty())) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            throw new C3923r1(th);
        }
    }
}
