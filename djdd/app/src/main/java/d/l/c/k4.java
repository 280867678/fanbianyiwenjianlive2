package d.l.c;

import android.text.TextUtils;
import com.jg.bh.BH;
import com.xiaomi.push.service.m;
import d.l.a.a.a.c;
import d.l.c.j3;
import java.util.HashMap;

/* loaded from: classes.dex */
class k4 {
    public static void a(m.b bVar, String str, s4 s4Var) {
        String str2;
        j3.c cVar = new j3.c();
        if (!TextUtils.isEmpty(bVar.c)) {
            cVar.a(bVar.c);
        }
        if (!TextUtils.isEmpty(bVar.f)) {
            cVar.d(bVar.f);
        }
        if (!TextUtils.isEmpty(bVar.g)) {
            cVar.e(bVar.g);
        }
        cVar.b(bVar.e ? BH.BH_TAG : "0");
        if (!TextUtils.isEmpty(bVar.d)) {
            cVar.c(bVar.d);
        } else {
            cVar.c("XIAOMI-SASL");
        }
        l4 l4Var = new l4();
        l4Var.c(bVar.b);
        l4Var.a(Integer.parseInt(bVar.h));
        l4Var.b(bVar.a);
        l4Var.a("BIND", (String) null);
        l4Var.a(l4Var.d());
        c.m5604a("[Slim]: bind id=" + l4Var.d());
        HashMap hashMap = new HashMap();
        hashMap.put("challenge", str);
        hashMap.put("token", bVar.c);
        hashMap.put("chid", bVar.h);
        hashMap.put("from", bVar.b);
        hashMap.put("id", l4Var.d());
        hashMap.put("to", "xiaomi.com");
        if (bVar.e) {
            hashMap.put("kick", BH.BH_TAG);
        } else {
            hashMap.put("kick", "0");
        }
        if (!TextUtils.isEmpty(bVar.f)) {
            hashMap.put("client_attrs", bVar.f);
        } else {
            hashMap.put("client_attrs", "");
        }
        if (!TextUtils.isEmpty(bVar.g)) {
            hashMap.put("cloud_attrs", bVar.g);
        } else {
            hashMap.put("cloud_attrs", "");
        }
        if (bVar.d.equals("XIAOMI-PASS") || bVar.d.equals("XMPUSH-PASS")) {
            str2 = x.a(bVar.d, null, hashMap, bVar.i);
        } else {
            bVar.d.equals("XIAOMI-SASL");
            str2 = null;
        }
        cVar.f(str2);
        l4Var.a(cVar.m5686a(), (String) null);
        s4Var.a(l4Var);
    }

    public static void a(String str, String str2, s4 s4Var) {
        l4 l4Var = new l4();
        l4Var.c(str2);
        l4Var.a(Integer.parseInt(str));
        l4Var.a("UBND", (String) null);
        s4Var.a(l4Var);
    }
}
