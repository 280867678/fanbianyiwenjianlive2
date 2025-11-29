package tencent.p537qh;

import java.util.Objects;
import tencent.p127dc.C1551r;
import tencent.p159ec.InMemoryRepo;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.C2793i0;
import tencent.p332jt.Interceptor;
import tencent.p332jt.Request;
import tencent.p444nh.LSJUtil;
import tencent.p456nt.RealInterceptorChain;
import tencent.p583s1.outline;
import tencent.p723wh.LTRequestUtil;

/* renamed from: tencent.qh.s */
/* loaded from: classes.dex */
public class LutubeInterceptor implements Interceptor {

    /* renamed from: a */
    public static String f18188a = "";

    @Override // tencent.p332jt.Interceptor
    /* renamed from: a */
    public C2793i0 mo61a(Interceptor.AbstractC2808a aVar) {
        Request d0Var = ((RealInterceptorChain) aVar).f15039e;
        Objects.requireNonNull(d0Var);
        Request.C2780a aVar2 = new Request.C2780a(d0Var);
        aVar2.f12106c.m7594e("user-agent");
        String str = InMemoryRepo.m8890a().f8449a;
        if (LSJUtil.m6735y()) {
            String str2 = C1551r.f7692a;
            aVar2.f12106c.m7598a("x-version", LTRequestUtil.m1786a(C1551r.f7698g, Boolean.TRUE));
            if (!f18188a.isEmpty()) {
                StringBuilder T = outline.m3646T("lu_s=");
                T.append(f18188a);
                aVar2.f12106c.m7598a("cookie", T.toString());
                aVar2.m7662a();
            }
            str = "okhttp/4.7.2";
        } else if (LSJUtil.m6737w()) {
            str = "okhttp/3.12.0";
        }
        aVar2.f12106c.m7598a("user-agent", str);
        C2793i0 a = ((RealInterceptorChain) aVar).m6688a(aVar2.m7662a());
        String str3 = null;
        if (LSJUtil.m6735y()) {
            String c = a.f12176f.m7605c("Set-Cookie");
            if (c == null) {
                c = null;
            }
            if (c != null && c.contains("lu_s")) {
                f18188a = c.substring(5);
            }
        }
        String c2 = a.f12176f.m7605c("x-vtag");
        if (c2 == null) {
            c2 = null;
        }
        if (c2 == null) {
            return a;
        }
        String c3 = a.f12176f.m7605c("x-vtag");
        if (c3 != null) {
            str3 = c3;
        }
        String W = a.f12177g.m7634W();
        if (LSJUtil.m6735y() || LSJUtil.m6737w()) {
            W = LSJUtil.m6755e(LSJUtil.m6735y() ? LSJUtil.m6749k(C1551r.f7699h) : "db6f7f9e5d7a770e0e3497a7d7a077f5", LSJUtil.m6748l(str3), W);
        }
        AbstractC2797k0 S = AbstractC2797k0.m7635S(a.f12177g.mo5351Q(), W);
        C2793i0.C2794a aVar3 = new C2793i0.C2794a(a);
        aVar3.f12191g = S;
        return aVar3.m7641a();
    }
}
