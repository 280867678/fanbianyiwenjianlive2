package com.gg.ssp.net.x.d.b;

import android.text.TextUtils;
import android.webkit.URLUtil;
import com.amazonaws.http.HttpHeader;
import com.gg.ssp.net.x.d.f.b;
import com.gg.ssp.net.x.d.f.e;
import com.gg.ssp.net.x.d.g;
import com.gg.ssp.net.x.d.m;

/* compiled from: DefaultRedirectHandler */
public class c implements f {
    @Override // com.gg.ssp.net.x.d.b.f
    public m a(e eVar) {
        if (!(eVar instanceof b)) {
            return null;
        }
        b bVar = (b) eVar;
        m o = bVar.o();
        String a = bVar.a(HttpHeader.LOCATION);
        if (TextUtils.isEmpty(a)) {
            return null;
        }
        if (!URLUtil.isHttpsUrl(a) && !URLUtil.isHttpUrl(a)) {
            String h = o.h();
            if (a.startsWith("/")) {
                int indexOf = h.indexOf("/", 8);
                if (indexOf != -1) {
                    h = h.substring(0, indexOf);
                }
            } else {
                int lastIndexOf = h.lastIndexOf("/");
                if (lastIndexOf >= 8) {
                    h = h.substring(0, lastIndexOf + 1);
                } else {
                    h = h + "/";
                }
            }
            a = h + a;
        }
        o.c(a);
        int j = eVar.j();
        if (j == 301 || j == 302 || j == 303) {
            o.e();
            o.a(g.GET);
        }
        return o;
    }
}
