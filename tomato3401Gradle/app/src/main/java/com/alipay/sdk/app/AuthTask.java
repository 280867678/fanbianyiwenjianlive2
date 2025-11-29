package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.data.a;
import com.alipay.sdk.sys.a;
import com.alipay.sdk.sys.b;
import com.alipay.sdk.util.c;
import com.alipay.sdk.util.e;
import com.alipay.sdk.util.l;
import com.alipay.sdk.util.n;
import com.alipay.sdk.widget.a;
import com.coremedia.iso.boxes.AuthorBox;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class AuthTask {

    /* renamed from: a  reason: collision with root package name */
    static final Object f343a = e.class;

    /* renamed from: b  reason: collision with root package name */
    private Activity f344b;
    private a c;

    public AuthTask(Activity activity) {
        this.f344b = activity;
        b.a().a(this.f344b);
        this.c = new a(activity, "去支付宝授权");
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
        aVar = new com.alipay.sdk.sys.a(this.f344b, str, "authV2");
        return l.a(aVar, innerAuth(aVar, str, z));
    }

    public synchronized String auth(String str, boolean z) {
        return innerAuth(new com.alipay.sdk.sys.a(this.f344b, str, AuthorBox.TYPE), str, z);
    }

    public synchronized String innerAuth(com.alipay.sdk.sys.a aVar, String str, boolean z) {
        String c;
        Activity activity;
        String str2;
        if (z) {
            b();
        }
        b.a().a(this.f344b);
        c = j.c();
        i.a("");
        try {
            c = a(this.f344b, str, aVar);
            com.alipay.sdk.app.statistic.a.b(aVar, "biz", "PgReturn", "" + SystemClock.elapsedRealtime());
            com.alipay.sdk.data.a.j().a(aVar, this.f344b);
            c();
            activity = this.f344b;
            str2 = aVar.p;
        } catch (Exception e) {
            c.a(e);
            com.alipay.sdk.app.statistic.a.b(aVar, "biz", "PgReturn", "" + SystemClock.elapsedRealtime());
            com.alipay.sdk.data.a.j().a(aVar, this.f344b);
            c();
            activity = this.f344b;
            str2 = aVar.p;
        }
        com.alipay.sdk.app.statistic.a.b(activity, aVar, str, str2);
        return c;
    }

    private String a(Activity activity, String str, com.alipay.sdk.sys.a aVar) {
        String a2 = aVar.a(str);
        List<a.C0010a> i = com.alipay.sdk.data.a.j().i();
        if (!com.alipay.sdk.data.a.j().f375a || i == null) {
            i = i.f365a;
        }
        if (n.b(aVar, this.f344b, i)) {
            String a3 = new e(activity, aVar, a()).a(a2);
            if (!TextUtils.equals(a3, "failed") && !TextUtils.equals(a3, "scheme_failed")) {
                return TextUtils.isEmpty(a3) ? j.c() : a3;
            }
            com.alipay.sdk.app.statistic.a.a(aVar, "biz", "LogBindCalledH5");
            return b(activity, a2, aVar);
        }
        com.alipay.sdk.app.statistic.a.a(aVar, "biz", "LogCalledH5");
        return b(activity, a2, aVar);
    }

    private String b(Activity activity, String str, com.alipay.sdk.sys.a aVar) {
        k kVar;
        b();
        try {
            try {
                List<com.alipay.sdk.protocol.b> a2 = com.alipay.sdk.protocol.b.a(new com.alipay.sdk.packet.impl.a().a(aVar, activity, str).c().optJSONObject("form").optJSONObject("onload"));
                c();
                for (int i = 0; i < a2.size(); i++) {
                    if (a2.get(i).b() == com.alipay.sdk.protocol.a.WapPay) {
                        return a(aVar, a2.get(i));
                    }
                }
            } finally {
                c();
            }
        } catch (IOException e) {
            kVar = k.b(k.NETWORK_ERROR.a());
            com.alipay.sdk.app.statistic.a.a(aVar, "net", e);
        } catch (Throwable th) {
            com.alipay.sdk.app.statistic.a.a(aVar, "biz", "H5AuthDataAnalysisError", th);
        }
        c();
        kVar = null;
        if (kVar == null) {
            kVar = k.b(k.FAILED.a());
        }
        return j.a(kVar.a(), kVar.b(), "");
    }

    private String a(com.alipay.sdk.sys.a aVar, com.alipay.sdk.protocol.b bVar) {
        String[] c = bVar.c();
        Bundle bundle = new Bundle();
        bundle.putString("url", c[0]);
        Intent intent = new Intent(this.f344b, H5AuthActivity.class);
        intent.putExtras(bundle);
        a.C0012a.a(aVar, intent);
        this.f344b.startActivity(intent);
        synchronized (f343a) {
            try {
                f343a.wait();
            } catch (InterruptedException unused) {
                return j.c();
            }
        }
        String a2 = j.a();
        return TextUtils.isEmpty(a2) ? j.c() : a2;
    }
}
