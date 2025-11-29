package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.app.statistic.c;
import com.alipay.sdk.data.a;
import com.alipay.sdk.sys.a;
import com.alipay.sdk.sys.b;
import com.alipay.sdk.util.e;
import com.alipay.sdk.util.l;
import com.alipay.sdk.util.n;
import com.alipay.sdk.widget.a;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class AuthTask {
    static final Object a = e.class;
    private Activity b;
    private a c;

    public AuthTask(Activity activity) {
        this.b = activity;
        b.a().a(this.b);
        this.c = new a(activity, a.c);
    }

    private e.a a() {
        return new a(this);
    }

    private void b() {
        a aVar = this.c;
        if (aVar != null) {
            aVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        a aVar = this.c;
        if (aVar != null) {
            aVar.c();
        }
    }

    public synchronized Map<String, String> authV2(String str, boolean z) {
        com.alipay.sdk.sys.a aVar;
        aVar = new com.alipay.sdk.sys.a(this.b, str, "authV2");
        return l.a(aVar, innerAuth(aVar, str, z));
    }

    public synchronized String auth(String str, boolean z) {
        return innerAuth(new com.alipay.sdk.sys.a(this.b, str, "auth"), str, z);
    }

    public synchronized String innerAuth(com.alipay.sdk.sys.a aVar, String str, boolean z) {
        String c;
        Activity activity;
        String str2;
        if (z) {
            b();
        }
        b.a().a(this.b);
        c = j.c();
        i.a("");
        try {
            c = a(this.b, str, aVar);
            com.alipay.sdk.app.statistic.a.b(aVar, c.b, c.O, "" + SystemClock.elapsedRealtime());
            com.alipay.sdk.data.a.j().a(aVar, this.b);
            c();
            activity = this.b;
            str2 = aVar.p;
        } catch (Exception e) {
            com.alipay.sdk.util.c.a(e);
            com.alipay.sdk.app.statistic.a.b(aVar, c.b, c.O, "" + SystemClock.elapsedRealtime());
            com.alipay.sdk.data.a.j().a(aVar, this.b);
            c();
            activity = this.b;
            str2 = aVar.p;
        }
        com.alipay.sdk.app.statistic.a.b(activity, aVar, str, str2);
        return c;
    }

    private String a(Activity activity, String str, com.alipay.sdk.sys.a aVar) {
        String a2 = aVar.a(str);
        List<a.C0012a> i = com.alipay.sdk.data.a.j().i();
        if (!com.alipay.sdk.data.a.j().a || i == null) {
            i = i.a;
        }
        if (n.b(aVar, this.b, i)) {
            String a3 = new e(activity, aVar, a()).a(a2);
            if (!TextUtils.equals(a3, e.a) && !TextUtils.equals(a3, e.b)) {
                return TextUtils.isEmpty(a3) ? j.c() : a3;
            }
            com.alipay.sdk.app.statistic.a.a(aVar, c.b, c.aa);
            return b(activity, a2, aVar);
        }
        com.alipay.sdk.app.statistic.a.a(aVar, c.b, c.ab);
        return b(activity, a2, aVar);
    }

    private String b(Activity activity, String str, com.alipay.sdk.sys.a aVar) {
        k kVar;
        b();
        try {
            try {
                List<com.alipay.sdk.protocol.b> a2 = com.alipay.sdk.protocol.b.a(new com.alipay.sdk.packet.impl.a().a(aVar, activity, str).c().optJSONObject(com.alipay.sdk.cons.c.c).optJSONObject(com.alipay.sdk.cons.c.d));
                c();
                for (int i = 0; i < a2.size(); i++) {
                    if (a2.get(i).b() == com.alipay.sdk.protocol.a.WapPay) {
                        String a3 = a(aVar, a2.get(i));
                        c();
                        return a3;
                    }
                }
                c();
                kVar = null;
            } catch (IOException e) {
                kVar = k.b(k.NETWORK_ERROR.a());
                com.alipay.sdk.app.statistic.a.a(aVar, c.a, e);
                c();
            }
            if (kVar == null) {
                kVar = k.b(k.FAILED.a());
            }
            return j.a(kVar.a(), kVar.b(), "");
        }
    }

    private String a(com.alipay.sdk.sys.a aVar, com.alipay.sdk.protocol.b bVar) {
        String[] c = bVar.c();
        Bundle bundle = new Bundle();
        bundle.putString("url", c[0]);
        Intent intent = new Intent(this.b, H5AuthActivity.class);
        intent.putExtras(bundle);
        a.C0014a.a(aVar, intent);
        this.b.startActivity(intent);
        synchronized (a) {
            try {
                a.wait();
            } catch (InterruptedException unused) {
                return j.c();
            }
        }
        String a2 = j.a();
        return TextUtils.isEmpty(a2) ? j.c() : a2;
    }
}
