package com.io.liquidlink.e;

import android.net.Uri;
import com.pm.liquidlink.b.a;
import com.pm.liquidlink.b.b;
import com.pm.liquidlink.b.c;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class j implements Callable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ Uri f506a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ a f507b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(a aVar, Uri uri) {
        this.f507b = aVar;
        this.f506a = uri;
    }

    /* renamed from: a */
    public b call() {
        b bVar;
        String a2;
        b a3;
        String a4;
        if (!this.f507b.d.a()) {
            String c = this.f507b.h.c();
            b bVar2 = new b(c.ERROR, -12);
            bVar2.b("初始化时错误：" + c);
            return bVar2;
        }
        Uri uri = this.f506a;
        if (uri == null) {
            com.io.liquidlink.a.c a5 = this.f507b.j.a();
            this.f507b.j.b();
            IdentityHashMap identityHashMap = new IdentityHashMap();
            identityHashMap.put("model", this.f507b.i.f());
            identityHashMap.put("buildId", this.f507b.i.g());
            identityHashMap.put("buildDisplay", this.f507b.i.h());
            identityHashMap.put("brand", this.f507b.i.i());
            identityHashMap.putAll(this.f507b.i.n());
            if (a5 != null) {
                if (a5.c(2)) {
                    identityHashMap.put("pbHtml", a5.b());
                }
                if (a5.c(1)) {
                    identityHashMap.put("pbText", a5.a());
                }
            }
            a a6 = a.a(true);
            a4 = this.f507b.a(false, "decode-wakeup-url");
            a3 = a6.a(a4, this.f507b.i(), identityHashMap);
        } else {
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null || pathSegments.size() <= 0) {
                bVar = new b(c.SUCCESS, 1);
            } else if (pathSegments.get(0).equalsIgnoreCase("c")) {
                if (pathSegments.size() > 1) {
                    String a7 = com.io.liquidlink.i.a.a(pathSegments.get(1), 8);
                    b bVar3 = new b(c.SUCCESS, 1);
                    bVar3.c(a7);
                    return bVar3;
                }
                b bVar4 = new b(c.SUCCESS, 1);
                bVar4.c("");
                return bVar4;
            } else if (pathSegments.get(0).equalsIgnoreCase("h")) {
                HashMap hashMap = new HashMap();
                hashMap.put("wakeupUrl", this.f506a.toString());
                a a8 = a.a(true);
                a2 = this.f507b.a(false, "decode-wakeup-url");
                a3 = a8.a(a2, this.f507b.i(), hashMap);
            } else {
                bVar = new b(c.SUCCESS, 1);
            }
            bVar.b("The wakeup parameter is invalid");
            return bVar;
        }
        this.f507b.d(a3.e());
        return a3;
    }
}
