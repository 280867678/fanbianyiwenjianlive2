package com.io.liquidlink.p070e;

import android.net.Uri;
import com.io.liquidlink.p066a.C2058c;
import com.io.liquidlink.p074i.C2106a;
import com.pm.liquidlink.p088b.C2711a;
import com.pm.liquidlink.p088b.C2712b;
import com.pm.liquidlink.p088b.EnumC2713c;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.concurrent.Callable;

/* access modifiers changed from: package-private */
/* renamed from: com.io.liquidlink.e.j */
public class CallableC2081j implements Callable {

    /* renamed from: a */
    final /* synthetic */ Uri f1466a;

    /* renamed from: b */
    final /* synthetic */ HandlerC2072a f1467b;

    CallableC2081j(HandlerC2072a aVar, Uri uri) {
        this.f1467b = aVar;
        this.f1466a = uri;
    }

    /* renamed from: a */
    public C2712b call() {
        C2712b bVar;
        C2712b a;
        if (!this.f1467b.f1478d.mo33344a()) {
            String c = this.f1467b.f1482h.mo33393c();
            C2712b bVar2 = new C2712b(EnumC2713c.ERROR, -12);
            bVar2.mo39770b("初始化时错误：" + c);
            return bVar2;
        }
        Uri uri = this.f1466a;
        if (uri == null) {
            C2058c a2 = this.f1467b.f1484j.mo33349a();
            this.f1467b.f1484j.mo33351b();
            IdentityHashMap identityHashMap = new IdentityHashMap();
            identityHashMap.put("model", this.f1467b.f1483i.mo33462f());
            identityHashMap.put("buildId", this.f1467b.f1483i.mo33463g());
            identityHashMap.put("buildDisplay", this.f1467b.f1483i.mo33464h());
            identityHashMap.put("brand", this.f1467b.f1483i.mo33465i());
            identityHashMap.putAll(this.f1467b.f1483i.mo33470n());
            if (a2 != null) {
                if (a2.mo33360c(2)) {
                    identityHashMap.put("pbHtml", a2.mo33356b());
                }
                if (a2.mo33360c(1)) {
                    identityHashMap.put("pbText", a2.mo33353a());
                }
            }
            a = C2711a.m2072a(true).mo39765a(this.f1467b.m1807a(false, "decode-wakeup-url"), this.f1467b.mo33442i(), identityHashMap);
        } else {
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null || pathSegments.size() <= 0) {
                bVar = new C2712b(EnumC2713c.SUCCESS, 1);
            } else if (pathSegments.get(0).equalsIgnoreCase("c")) {
                if (pathSegments.size() > 1) {
                    String a3 = C2106a.m1922a(pathSegments.get(1), 8);
                    C2712b bVar3 = new C2712b(EnumC2713c.SUCCESS, 1);
                    bVar3.mo39772c(a3);
                    return bVar3;
                }
                C2712b bVar4 = new C2712b(EnumC2713c.SUCCESS, 1);
                bVar4.mo39772c("");
                return bVar4;
            } else if (pathSegments.get(0).equalsIgnoreCase("h")) {
                HashMap hashMap = new HashMap();
                hashMap.put("wakeupUrl", this.f1466a.toString());
                a = C2711a.m2072a(true).mo39765a(this.f1467b.m1807a(false, "decode-wakeup-url"), this.f1467b.mo33442i(), hashMap);
            } else {
                bVar = new C2712b(EnumC2713c.SUCCESS, 1);
            }
            bVar.mo39770b("The wakeup parameter is invalid");
            return bVar;
        }
        this.f1467b.mo33438d(a.mo39775e());
        return a;
    }
}
