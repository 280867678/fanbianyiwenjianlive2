package com.io.liquidlink.e;

import android.net.Uri;
import com.pm.liquidlink.b.a;
import com.pm.liquidlink.b.b;
import com.pm.liquidlink.b.c;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.concurrent.Callable;
import org.seamless.xhtml.XHTMLElement;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public class j implements Callable {
    final /* synthetic */ Uri a;
    final /* synthetic */ a b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(a aVar, Uri uri) {
        this.b = aVar;
        this.a = uri;
    }

    /* renamed from: a */
    public b call() {
        b bVar;
        String a;
        b a2;
        String a3;
        if (!this.b.d.a()) {
            String c = this.b.h.c();
            b bVar2 = new b(c.ERROR, -12);
            bVar2.b("初始化时错误：" + c);
            return bVar2;
        }
        Uri uri = this.a;
        if (uri == null) {
            com.io.liquidlink.a.c a4 = this.b.j.a();
            this.b.j.b();
            IdentityHashMap identityHashMap = new IdentityHashMap();
            identityHashMap.put("model", this.b.i.f());
            identityHashMap.put("buildId", this.b.i.g());
            identityHashMap.put("buildDisplay", this.b.i.h());
            identityHashMap.put("brand", this.b.i.i());
            identityHashMap.putAll(this.b.i.n());
            if (a4 != null) {
                if (a4.c(2)) {
                    identityHashMap.put("pbHtml", a4.b());
                }
                if (a4.c(1)) {
                    identityHashMap.put("pbText", a4.a());
                }
            }
            a a5 = a.a(true);
            a3 = this.b.a(false, "decode-wakeup-url");
            a2 = a5.a(a3, this.b.i(), identityHashMap);
        } else {
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null || pathSegments.size() <= 0) {
                bVar = new b(c.SUCCESS, 1);
            } else if (pathSegments.get(0).equalsIgnoreCase("c")) {
                if (pathSegments.size() > 1) {
                    String a6 = com.io.liquidlink.i.a.a(pathSegments.get(1), 8);
                    b bVar3 = new b(c.SUCCESS, 1);
                    bVar3.c(a6);
                    return bVar3;
                }
                b bVar4 = new b(c.SUCCESS, 1);
                bVar4.c("");
                return bVar4;
            } else if (pathSegments.get(0).equalsIgnoreCase(XHTMLElement.XPATH_PREFIX)) {
                HashMap hashMap = new HashMap();
                hashMap.put("wakeupUrl", this.a.toString());
                a a7 = a.a(true);
                a = this.b.a(false, "decode-wakeup-url");
                a2 = a7.a(a, this.b.i(), hashMap);
            } else {
                bVar = new b(c.SUCCESS, 1);
            }
            bVar.b("The wakeup parameter is invalid");
            return bVar;
        }
        this.b.d(a2.e());
        return a2;
    }
}
