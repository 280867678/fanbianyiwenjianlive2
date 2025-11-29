package tencent.p518pt;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import tencent.p176et.C1795b;
import tencent.p332jt.C2793i0;
import tencent.p332jt.C2805v;
import tencent.p332jt.Interceptor;
import tencent.p332jt.OkHttpClient;
import tencent.p332jt.Protocol;
import tencent.p332jt.Request;
import tencent.p363kt.C3002e;
import tencent.p363kt.Internal;
import tencent.p425mt.RealConnection;
import tencent.p456nt.ExchangeCodec;
import tencent.p456nt.HttpHeaders;
import tencent.p456nt.RealInterceptorChain;
import tencent.p456nt.StatusLine;
import tencent.p518pt.Http2Stream;
import tencent.p704vt.AbstractC5977y;
import tencent.p704vt.Sink;

/* renamed from: tencent.pt.o */
/* loaded from: classes.dex */
public final class Http2ExchangeCodec implements ExchangeCodec {

    /* renamed from: g */
    public static final List<String> f17476g = C3002e.m7293o("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* renamed from: h */
    public static final List<String> f17477h = C3002e.m7293o("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* renamed from: a */
    public final Interceptor.AbstractC2808a f17478a;

    /* renamed from: b */
    public final RealConnection f17479b;

    /* renamed from: c */
    public final Http2Connection f17480c;

    /* renamed from: d */
    public volatile Http2Stream f17481d;

    /* renamed from: e */
    public final Protocol f17482e;

    /* renamed from: f */
    public volatile boolean f17483f;

    public Http2ExchangeCodec(OkHttpClient a0Var, RealConnection fVar, Interceptor.AbstractC2808a aVar, Http2Connection fVar2) {
        this.f17479b = fVar;
        this.f17478a = aVar;
        this.f17480c = fVar2;
        List<Protocol> list = a0Var.f12029c;
        Protocol b0Var = Protocol.H2_PRIOR_KNOWLEDGE;
        this.f17482e = !list.contains(b0Var) ? Protocol.HTTP_2 : b0Var;
    }

    @Override // tencent.p456nt.ExchangeCodec
    /* renamed from: a */
    public void mo4854a() {
        ((Http2Stream.C4416a) this.f17481d.m4832f()).close();
    }

    @Override // tencent.p456nt.ExchangeCodec
    /* renamed from: b */
    public void mo4853b(Request d0Var) {
        int i;
        Http2Stream qVar;
        if (this.f17481d == null) {
            boolean z = false;
            boolean z2 = d0Var.f12101d != null;
            C2805v vVar = d0Var.f12100c;
            ArrayList arrayList = new ArrayList(vVar.m7601g() + 4);
            arrayList.add(new C4395c(C4395c.f17393f, d0Var.f12099b));
            arrayList.add(new C4395c(C4395c.f17394g, C1795b.m8851g(d0Var.f12098a)));
            String c = d0Var.f12100c.m7605c("Host");
            if (c != null) {
                arrayList.add(new C4395c(C4395c.f17396i, c));
            }
            arrayList.add(new C4395c(C4395c.f17395h, d0Var.f12098a.f12290a));
            int g = vVar.m7601g();
            for (int i2 = 0; i2 < g; i2++) {
                String lowerCase = vVar.m7604d(i2).toLowerCase(Locale.US);
                if (!f17476g.contains(lowerCase) || (lowerCase.equals("te") && vVar.m7600h(i2).equals("trailers"))) {
                    arrayList.add(new C4395c(lowerCase, vVar.m7600h(i2)));
                }
            }
            Http2Connection fVar = this.f17480c;
            boolean z3 = !z2;
            synchronized (fVar.f17444v) {
                synchronized (fVar) {
                    if (fVar.f17428f > 1073741823) {
                        fVar.m4866W(ErrorCode.REFUSED_STREAM);
                    }
                    if (!fVar.f17429g) {
                        i = fVar.f17428f;
                        fVar.f17428f = i + 2;
                        qVar = new Http2Stream(i, fVar, z3, false, null);
                        if (!z2 || fVar.f17440r == 0 || qVar.f17496b == 0) {
                            z = true;
                        }
                        if (qVar.m4830h()) {
                            fVar.f17425c.put(Integer.valueOf(i), qVar);
                        }
                    } else {
                        throw new ConnectionShutdownException();
                    }
                }
                fVar.f17444v.m4823S(z3, i, arrayList);
            }
            if (z) {
                fVar.f17444v.flush();
            }
            this.f17481d = qVar;
            if (!this.f17483f) {
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                this.f17481d.f17503i.mo2033g(((RealInterceptorChain) this.f17478a).f15042h, timeUnit);
                this.f17481d.f17504j.mo2033g(((RealInterceptorChain) this.f17478a).f15043i, timeUnit);
                return;
            }
            this.f17481d.m4833e(ErrorCode.CANCEL);
            throw new IOException("Canceled");
        }
    }

    @Override // tencent.p456nt.ExchangeCodec
    /* renamed from: c */
    public void mo4852c() {
        this.f17480c.f17444v.flush();
    }

    @Override // tencent.p456nt.ExchangeCodec
    public void cancel() {
        this.f17483f = true;
        if (this.f17481d != null) {
            this.f17481d.m4833e(ErrorCode.CANCEL);
        }
    }

    @Override // tencent.p456nt.ExchangeCodec
    /* renamed from: d */
    public long mo4851d(C2793i0 i0Var) {
        return HttpHeaders.m6694a(i0Var);
    }

    @Override // tencent.p456nt.ExchangeCodec
    /* renamed from: e */
    public AbstractC5977y mo4850e(C2793i0 i0Var) {
        return this.f17481d.f17501g;
    }

    @Override // tencent.p456nt.ExchangeCodec
    /* renamed from: f */
    public Sink mo4849f(Request d0Var, long j) {
        return this.f17481d.m4832f();
    }

    @Override // tencent.p456nt.ExchangeCodec
    /* renamed from: g */
    public C2793i0.C2794a mo4848g(boolean z) {
        C2805v removeFirst;
        Http2Stream qVar = this.f17481d;
        synchronized (qVar) {
            qVar.f17503i.m2140i();
            while (qVar.f17499e.isEmpty() && qVar.f17505k == null) {
                qVar.m4828j();
            }
            qVar.f17503i.m4825n();
            if (!qVar.f17499e.isEmpty()) {
                removeFirst = qVar.f17499e.removeFirst();
            } else {
                IOException iOException = qVar.f17506l;
                if (iOException != null) {
                    throw iOException;
                }
                throw new StreamResetException(qVar.f17505k);
            }
        }
        Protocol b0Var = this.f17482e;
        ArrayList arrayList = new ArrayList(20);
        int g = removeFirst.m7601g();
        StatusLine iVar = null;
        for (int i = 0; i < g; i++) {
            String d = removeFirst.m7604d(i);
            String h = removeFirst.m7600h(i);
            if (d.equals(":status")) {
                iVar = StatusLine.m6684a("HTTP/1.1 " + h);
            } else if (!f17477h.contains(d)) {
                Objects.requireNonNull((OkHttpClient.C2774a) Internal.f12973a);
                arrayList.add(d);
                arrayList.add(h.trim());
            }
        }
        if (iVar != null) {
            C2793i0.C2794a aVar = new C2793i0.C2794a();
            aVar.f12186b = b0Var;
            aVar.f12187c = iVar.f15050b;
            aVar.f12188d = iVar.f15051c;
            C2805v.C2806a aVar2 = new C2805v.C2806a();
            Collections.addAll(aVar2.f12288a, (String[]) arrayList.toArray(new String[arrayList.size()]));
            aVar.f12190f = aVar2;
            if (z) {
                Objects.requireNonNull((OkHttpClient.C2774a) Internal.f12973a);
                if (aVar.f12187c == 100) {
                    return null;
                }
            }
            return aVar;
        }
        throw new ProtocolException("Expected ':status' header not present");
    }

    @Override // tencent.p456nt.ExchangeCodec
    /* renamed from: h */
    public RealConnection mo4847h() {
        return this.f17479b;
    }
}
