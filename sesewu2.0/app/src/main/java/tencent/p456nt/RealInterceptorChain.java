package tencent.p456nt;

import java.util.List;
import javax.annotation.Nullable;
import tencent.p332jt.AbstractC2791i;
import tencent.p332jt.C2793i0;
import tencent.p332jt.Interceptor;
import tencent.p332jt.Request;
import tencent.p425mt.Exchange;
import tencent.p425mt.Transmitter;
import tencent.p583s1.outline;

/* renamed from: tencent.nt.f */
/* loaded from: classes.dex */
public final class RealInterceptorChain implements Interceptor.AbstractC2808a {

    /* renamed from: a */
    public final List<Interceptor> f15035a;

    /* renamed from: b */
    public final Transmitter f15036b;
    @Nullable

    /* renamed from: c */
    public final Exchange f15037c;

    /* renamed from: d */
    public final int f15038d;

    /* renamed from: e */
    public final Request f15039e;

    /* renamed from: f */
    public final AbstractC2791i f15040f;

    /* renamed from: g */
    public final int f15041g;

    /* renamed from: h */
    public final int f15042h;

    /* renamed from: i */
    public final int f15043i;

    /* renamed from: j */
    public int f15044j;

    public RealInterceptorChain(List<Interceptor> list, Transmitter kVar, @Nullable Exchange dVar, int i, Request d0Var, AbstractC2791i iVar, int i2, int i3, int i4) {
        this.f15035a = list;
        this.f15036b = kVar;
        this.f15037c = dVar;
        this.f15038d = i;
        this.f15039e = d0Var;
        this.f15040f = iVar;
        this.f15041g = i2;
        this.f15042h = i3;
        this.f15043i = i4;
    }

    /* renamed from: a */
    public C2793i0 m6688a(Request d0Var) {
        return m6687b(d0Var, this.f15036b, this.f15037c);
    }

    /* renamed from: b */
    public C2793i0 m6687b(Request d0Var, Transmitter kVar, @Nullable Exchange dVar) {
        if (this.f15038d < this.f15035a.size()) {
            this.f15044j++;
            Exchange dVar2 = this.f15037c;
            if (dVar2 != null && !dVar2.m6978b().m6959k(d0Var.f12098a)) {
                StringBuilder T = outline.m3646T("network interceptor ");
                T.append(this.f15035a.get(this.f15038d - 1));
                T.append(" must retain the same host and port");
                throw new IllegalStateException(T.toString());
            }
            if (this.f15037c == null || this.f15044j <= 1) {
                List<Interceptor> list = this.f15035a;
                int i = this.f15038d;
                RealInterceptorChain fVar = new RealInterceptorChain(list, kVar, dVar, i + 1, d0Var, this.f15040f, this.f15041g, this.f15042h, this.f15043i);
                Interceptor xVar = list.get(i);
                C2793i0 a = xVar.mo61a(fVar);
                if (dVar != null && this.f15038d + 1 < this.f15035a.size() && fVar.f15044j != 1) {
                    throw new IllegalStateException("network interceptor " + xVar + " must call proceed() exactly once");
                } else if (a == null) {
                    throw new NullPointerException("interceptor " + xVar + " returned null");
                } else if (a.f12177g != null) {
                    return a;
                } else {
                    throw new IllegalStateException("interceptor " + xVar + " returned a response with no body");
                }
            } else {
                StringBuilder T2 = outline.m3646T("network interceptor ");
                T2.append(this.f15035a.get(this.f15038d - 1));
                T2.append(" must call proceed() exactly once");
                throw new IllegalStateException(T2.toString());
            }
        } else {
            throw new AssertionError();
        }
    }
}
