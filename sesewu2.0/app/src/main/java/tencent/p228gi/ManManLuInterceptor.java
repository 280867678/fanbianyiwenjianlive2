package tencent.p228gi;

import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.C2793i0;
import tencent.p332jt.Interceptor;
import tencent.p332jt.Request;
import tencent.p444nh.LSJUtil;
import tencent.p456nt.RealInterceptorChain;
import tencent.p507pi.ManManLuHandler;
import tencent.p583s1.outline;

/* renamed from: tencent.gi.b */
/* loaded from: classes.dex */
public class ManManLuInterceptor implements Interceptor {
    @Override // tencent.p332jt.Interceptor
    /* renamed from: a */
    public C2793i0 mo61a(Interceptor.AbstractC2808a aVar) {
        String str;
        Request d0Var = ((RealInterceptorChain) aVar).f15039e;
        Objects.requireNonNull(d0Var);
        Request.C2780a aVar2 = new Request.C2780a(d0Var);
        String f = d0Var.f12098a.m7588f();
        ManManLuHandler aVar3 = ManManLuHandler.f17258a;
        Map<String, String> c = ManManLuHandler.m4902c(f.substring(1));
        aVar2.f12106c.m7594e("user-agent");
        for (Map.Entry entry : ((LinkedHashMap) c).entrySet()) {
            aVar2.f12106c.m7598a((String) entry.getKey(), (String) entry.getValue());
        }
        ManManLuHandler aVar4 = ManManLuHandler.f17258a;
        if (!ManManLuHandler.m4903b().isEmpty()) {
            StringBuilder T = outline.m3646T("Bearer ");
            T.append(ManManLuHandler.m4903b());
            aVar2.f12106c.m7598a("authorization", T.toString());
        }
        C2793i0 a = ((RealInterceptorChain) aVar).m6688a(aVar2.m7662a());
        String c2 = a.f12176f.m7605c("x-response-length");
        String str2 = null;
        if (c2 == null) {
            c2 = null;
        }
        if (c2 == null) {
            return a;
        }
        String c3 = a.f12176f.m7605c("x-app-name");
        if (c3 == null) {
            c3 = null;
        }
        if (c3 == null) {
            return a;
        }
        String c4 = a.f12176f.m7605c("x-app-name");
        if (c4 == null) {
            c4 = null;
        }
        if (!c4.equals("app")) {
            return a;
        }
        String c5 = a.f12176f.m7605c("x-response-length");
        if (c5 != null) {
            str2 = c5;
        }
        try {
            str = LSJUtil.m6758b(new IvParameterSpec(LSJUtil.m6754f(str2).substring(8, 24).getBytes(StandardCharsets.UTF_8)), new SecretKeySpec(LSJUtil.m6754f("6e561ccd4aade2fed458d4da61e76770").getBytes(StandardCharsets.UTF_8), "AES"), a.f12177g.m7634W());
        } catch (Exception e) {
            e.printStackTrace();
            str = "";
        }
        AbstractC2797k0 S = AbstractC2797k0.m7635S(a.f12177g.mo5351Q(), str);
        C2793i0.C2794a aVar5 = new C2793i0.C2794a(a);
        aVar5.f12191g = S;
        return aVar5.m7641a();
    }
}
