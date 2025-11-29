package com.p037io.liquidlink.p042e;

import android.net.Uri;
import com.p037io.liquidlink.p038a.C3042c;
import com.p037io.liquidlink.p046i.C3090a;
import com.p054pm.liquidlink.p056b.C3583a;
import com.p054pm.liquidlink.p056b.C3584b;
import com.p054pm.liquidlink.p056b.EnumC3585c;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.concurrent.Callable;
import org.seamless.xhtml.XHTMLElement;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.io.liquidlink.e.j */
/* loaded from: classes6.dex */
public class CallableC3065j implements Callable {

    /* renamed from: a */
    final /* synthetic */ Uri f1302a;

    /* renamed from: b */
    final /* synthetic */ HandlerC3056a f1303b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CallableC3065j(HandlerC3056a aVar, Uri uri) {
        this.f1303b = aVar;
        this.f1302a = uri;
    }

    /* renamed from: a */
    public C3584b call() {
        C3584b bVar;
        String a;
        C3584b a2;
        String a3;
        if (!this.f1303b.f1314d.m1653a()) {
            String c = this.f1303b.f1318h.m1591c();
            C3584b bVar2 = new C3584b(EnumC3585c.ERROR, -12);
            bVar2.m1399b("初始化时错误：" + c);
            return bVar2;
        }
        Uri uri = this.f1302a;
        if (uri == null) {
            C3042c a4 = this.f1303b.f1320j.m1647a();
            this.f1303b.f1320j.m1641b();
            IdentityHashMap identityHashMap = new IdentityHashMap();
            identityHashMap.put("model", this.f1303b.f1319i.m1502f());
            identityHashMap.put("buildId", this.f1303b.f1319i.m1501g());
            identityHashMap.put("buildDisplay", this.f1303b.f1319i.m1500h());
            identityHashMap.put("brand", this.f1303b.f1319i.m1499i());
            identityHashMap.putAll(this.f1303b.f1319i.m1494n());
            if (a4 != null) {
                if (a4.m1631c(2)) {
                    identityHashMap.put("pbHtml", a4.m1635b());
                }
                if (a4.m1631c(1)) {
                    identityHashMap.put("pbText", a4.m1639a());
                }
            }
            C3583a a5 = C3583a.m1405a(true);
            a3 = this.f1303b.m1558a(false, "decode-wakeup-url");
            a2 = a5.m1408a(a3, this.f1303b.m1534i(), identityHashMap);
        } else {
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null || pathSegments.size() <= 0) {
                bVar = new C3584b(EnumC3585c.SUCCESS, 1);
            } else if (pathSegments.get(0).equalsIgnoreCase("c")) {
                if (pathSegments.size() > 1) {
                    String a6 = C3090a.m1457a(pathSegments.get(1), 8);
                    C3584b bVar3 = new C3584b(EnumC3585c.SUCCESS, 1);
                    bVar3.m1397c(a6);
                    return bVar3;
                }
                C3584b bVar4 = new C3584b(EnumC3585c.SUCCESS, 1);
                bVar4.m1397c("");
                return bVar4;
            } else if (pathSegments.get(0).equalsIgnoreCase(XHTMLElement.XPATH_PREFIX)) {
                HashMap hashMap = new HashMap();
                hashMap.put("wakeupUrl", this.f1302a.toString());
                C3583a a7 = C3583a.m1405a(true);
                a = this.f1303b.m1558a(false, "decode-wakeup-url");
                a2 = a7.m1408a(a, this.f1303b.m1534i(), hashMap);
            } else {
                bVar = new C3584b(EnumC3585c.SUCCESS, 1);
            }
            bVar.m1399b("The wakeup parameter is invalid");
            return bVar;
        }
        this.f1303b.m1539d(a2.m1394e());
        return a2;
    }
}
