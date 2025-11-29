package com.p037io.liquidlink.p042e;

import android.net.Uri;
import com.p037io.liquidlink.p038a.C3040c;
import com.p037io.liquidlink.p046i.C3088a;
import com.p054pm.liquidlink.p056b.C3571a;
import com.p054pm.liquidlink.p056b.C3572b;
import com.p054pm.liquidlink.p056b.EnumC3573c;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.concurrent.Callable;
import org.seamless.xhtml.XHTMLElement;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.io.liquidlink.e.j */
/* loaded from: classes7.dex */
public class CallableC3063j implements Callable {

    /* renamed from: a */
    final /* synthetic */ Uri f1302a;

    /* renamed from: b */
    final /* synthetic */ HandlerC3054a f1303b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CallableC3063j(HandlerC3054a aVar, Uri uri) {
        this.f1303b = aVar;
        this.f1302a = uri;
    }

    /* renamed from: a */
    public C3572b call() {
        C3572b bVar;
        String a;
        C3572b a2;
        String a3;
        if (!this.f1303b.f1314d.m1526a()) {
            String c = this.f1303b.f1318h.m1464c();
            C3572b bVar2 = new C3572b(EnumC3573c.ERROR, -12);
            bVar2.m1272b("初始化时错误：" + c);
            return bVar2;
        }
        Uri uri = this.f1302a;
        if (uri == null) {
            C3040c a4 = this.f1303b.f1320j.m1520a();
            this.f1303b.f1320j.m1514b();
            IdentityHashMap identityHashMap = new IdentityHashMap();
            identityHashMap.put("model", this.f1303b.f1319i.m1375f());
            identityHashMap.put("buildId", this.f1303b.f1319i.m1374g());
            identityHashMap.put("buildDisplay", this.f1303b.f1319i.m1373h());
            identityHashMap.put("brand", this.f1303b.f1319i.m1372i());
            identityHashMap.putAll(this.f1303b.f1319i.m1367n());
            if (a4 != null) {
                if (a4.m1504c(2)) {
                    identityHashMap.put("pbHtml", a4.m1508b());
                }
                if (a4.m1504c(1)) {
                    identityHashMap.put("pbText", a4.m1512a());
                }
            }
            C3571a a5 = C3571a.m1278a(true);
            a3 = this.f1303b.m1431a(false, "decode-wakeup-url");
            a2 = a5.m1281a(a3, this.f1303b.m1407i(), identityHashMap);
        } else {
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null || pathSegments.size() <= 0) {
                bVar = new C3572b(EnumC3573c.SUCCESS, 1);
            } else if (pathSegments.get(0).equalsIgnoreCase("c")) {
                if (pathSegments.size() > 1) {
                    String a6 = C3088a.m1330a(pathSegments.get(1), 8);
                    C3572b bVar3 = new C3572b(EnumC3573c.SUCCESS, 1);
                    bVar3.m1270c(a6);
                    return bVar3;
                }
                C3572b bVar4 = new C3572b(EnumC3573c.SUCCESS, 1);
                bVar4.m1270c("");
                return bVar4;
            } else if (pathSegments.get(0).equalsIgnoreCase(XHTMLElement.XPATH_PREFIX)) {
                HashMap hashMap = new HashMap();
                hashMap.put("wakeupUrl", this.f1302a.toString());
                C3571a a7 = C3571a.m1278a(true);
                a = this.f1303b.m1431a(false, "decode-wakeup-url");
                a2 = a7.m1281a(a, this.f1303b.m1407i(), hashMap);
            } else {
                bVar = new C3572b(EnumC3573c.SUCCESS, 1);
            }
            bVar.m1272b("The wakeup parameter is invalid");
            return bVar;
        }
        this.f1303b.m1412d(a2.m1267e());
        return a2;
    }
}
