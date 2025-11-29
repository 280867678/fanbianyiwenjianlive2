package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import c.a.b.c.c;
import c.a.b.d.a;
import c.a.b.i.a;
import c.a.b.i.b;
import com.alipay.sdk.util.e;
import com.alipay.sdk.util.f;
import com.alipay.sdk.util.j;
import com.alipay.sdk.util.l;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class AuthTask {

    /* renamed from: c  reason: collision with root package name */
    static final Object f3128c = f.class;

    /* renamed from: a  reason: collision with root package name */
    private Activity f3129a;

    /* renamed from: b  reason: collision with root package name */
    private com.alipay.sdk.widget.a f3130b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements f.d {
        a() {
        }

        @Override // com.alipay.sdk.util.f.d
        public void a() {
        }

        @Override // com.alipay.sdk.util.f.d
        public void b() {
            AuthTask.this.c();
        }
    }

    public AuthTask(Activity activity) {
        this.f3129a = activity;
        b.d().a(this.f3129a);
        this.f3130b = new com.alipay.sdk.widget.a(activity, com.alipay.sdk.widget.a.k);
    }

    private void b() {
        com.alipay.sdk.widget.a aVar = this.f3130b;
        if (aVar != null) {
            aVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        com.alipay.sdk.widget.a aVar = this.f3130b;
        if (aVar != null) {
            aVar.c();
        }
    }

    public synchronized String auth(String str, boolean z) {
        return innerAuth(new c.a.b.i.a(this.f3129a, str, com.alipay.sdk.app.c.b.n), str, z);
    }

    public synchronized Map<String, String> authV2(String str, boolean z) {
        c.a.b.i.a aVar;
        aVar = new c.a.b.i.a(this.f3129a, str, "authV2");
        return j.a(aVar, innerAuth(aVar, str, z));
    }

    public synchronized String innerAuth(c.a.b.i.a aVar, String str, boolean z) {
        String c2;
        Activity activity;
        String str2;
        if (z) {
            b();
        }
        b.d().a(this.f3129a);
        c2 = b.c();
        com.alipay.sdk.app.a.a("");
        try {
            c2 = a(this.f3129a, str, aVar);
            com.alipay.sdk.app.c.a.b(aVar, com.alipay.sdk.app.c.b.l, com.alipay.sdk.app.c.b.Z, "" + SystemClock.elapsedRealtime());
            com.alipay.sdk.app.c.a.b(aVar, com.alipay.sdk.app.c.b.l, com.alipay.sdk.app.c.b.a0, j.a(c2, j.f3200a) + "|" + j.a(c2, j.f3201b));
            if (!c.a.b.d.a.p().n()) {
                c.a.b.d.a.p().a(aVar, this.f3129a);
            }
            c();
            activity = this.f3129a;
            str2 = aVar.f2635d;
        } catch (Exception e) {
            e.a(e);
            com.alipay.sdk.app.c.a.b(aVar, com.alipay.sdk.app.c.b.l, com.alipay.sdk.app.c.b.Z, "" + SystemClock.elapsedRealtime());
            com.alipay.sdk.app.c.a.b(aVar, com.alipay.sdk.app.c.b.l, com.alipay.sdk.app.c.b.a0, j.a(c2, j.f3200a) + "|" + j.a(c2, j.f3201b));
            if (!c.a.b.d.a.p().n()) {
                c.a.b.d.a.p().a(aVar, this.f3129a);
            }
            c();
            activity = this.f3129a;
            str2 = aVar.f2635d;
        }
        com.alipay.sdk.app.c.a.b(activity, aVar, str, str2);
        return c2;
    }

    private f.d a() {
        return new a();
    }

    private String a(Activity activity, String str, c.a.b.i.a aVar) {
        String a2 = aVar.a(str);
        List<a.b> o = c.a.b.d.a.p().o();
        if (!c.a.b.d.a.p().g || o == null) {
            o = com.alipay.sdk.app.a.f3152d;
        }
        if (l.b(aVar, this.f3129a, o)) {
            String a3 = new f(activity, aVar, a()).a(a2);
            if (!TextUtils.equals(a3, f.h) && !TextUtils.equals(a3, f.i)) {
                return TextUtils.isEmpty(a3) ? b.c() : a3;
            }
            com.alipay.sdk.app.c.a.a(aVar, com.alipay.sdk.app.c.b.l, com.alipay.sdk.app.c.b.m0);
            return b(activity, a2, aVar);
        }
        com.alipay.sdk.app.c.a.a(aVar, com.alipay.sdk.app.c.b.l, com.alipay.sdk.app.c.b.n0);
        return b(activity, a2, aVar);
    }

    private String b(Activity activity, String str, c.a.b.i.a aVar) {
        c cVar;
        b();
        try {
            try {
                List<com.alipay.sdk.protocol.b> a2 = com.alipay.sdk.protocol.b.a(new c.a.b.h.f.a().a(aVar, activity, str).c().optJSONObject(c.f2588c).optJSONObject(c.f2589d));
                c();
                for (int i = 0; i < a2.size(); i++) {
                    if (a2.get(i).b() == com.alipay.sdk.protocol.a.WapPay) {
                        String a3 = a(aVar, a2.get(i));
                        c();
                        return a3;
                    }
                }
                c();
                cVar = null;
            } catch (IOException e) {
                cVar = c.b(c.NETWORK_ERROR.a());
                com.alipay.sdk.app.c.a.a(aVar, com.alipay.sdk.app.c.b.k, e);
                c();
            }
            if (cVar == null) {
                cVar = c.b(c.FAILED.a());
            }
            return b.a(cVar.a(), cVar.b(), "");
        }
    }

    private String a(c.a.b.i.a aVar, com.alipay.sdk.protocol.b bVar) {
        String[] c2 = bVar.c();
        Bundle bundle = new Bundle();
        bundle.putString("url", c2[0]);
        Intent intent = new Intent(this.f3129a, H5AuthActivity.class);
        intent.putExtras(bundle);
        a.C0092a.a(aVar, intent);
        this.f3129a.startActivity(intent);
        synchronized (f3128c) {
            try {
                f3128c.wait();
            } catch (InterruptedException unused) {
                return b.c();
            }
        }
        String a2 = b.a();
        return TextUtils.isEmpty(a2) ? b.c() : a2;
    }
}
