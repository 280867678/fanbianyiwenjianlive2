package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.app.statistic.C0994a;
import com.alipay.sdk.app.statistic.C1000c;
import com.alipay.sdk.cons.C1003c;
import com.alipay.sdk.data.C1004a;
import com.alipay.sdk.packet.impl.C1023a;
import com.alipay.sdk.protocol.C1030b;
import com.alipay.sdk.protocol.EnumC1029a;
import com.alipay.sdk.sys.C1031a;
import com.alipay.sdk.sys.C1033b;
import com.alipay.sdk.util.C1040c;
import com.alipay.sdk.util.C1042e;
import com.alipay.sdk.util.C1050l;
import com.alipay.sdk.util.C1052n;
import com.alipay.sdk.widget.C1055a;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class AuthTask {

    /* renamed from: a */
    static final Object f242a = C1042e.class;

    /* renamed from: b */
    private Activity f243b;

    /* renamed from: c */
    private C1055a f244c;

    public AuthTask(Activity activity) {
        this.f243b = activity;
        C1033b.m2087a().m2086a(this.f243b);
        this.f244c = new C1055a(activity, C1055a.f675c);
    }

    /* renamed from: a */
    private C1042e.AbstractC1043a m2310a() {
        return new C0983a(this);
    }

    /* renamed from: b */
    private void m2306b() {
        C1055a aVar = this.f244c;
        if (aVar != null) {
            aVar.m1948b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m2304c() {
        C1055a aVar = this.f244c;
        if (aVar != null) {
            aVar.m1946c();
        }
    }

    public synchronized Map<String, String> authV2(String str, boolean z) {
        C1031a aVar;
        aVar = new C1031a(this.f243b, str, "authV2");
        return C1050l.m1995a(aVar, innerAuth(aVar, str, z));
    }

    public synchronized String auth(String str, boolean z) {
        return innerAuth(new C1031a(this.f243b, str, "auth"), str, z);
    }

    public synchronized String innerAuth(C1031a aVar, String str, boolean z) {
        String c;
        Activity activity;
        String str2;
        if (z) {
            m2306b();
        }
        C1033b.m2087a().m2086a(this.f243b);
        c = C0992j.m2258c();
        C0991i.m2265a("");
        try {
            c = m2309a(this.f243b, str, aVar);
            C0994a.m2242b(aVar, C1000c.f373b, C1000c.f342O, "" + SystemClock.elapsedRealtime());
            C1004a.m2192j().m2205a(aVar, this.f243b);
            m2304c();
            activity = this.f243b;
            str2 = aVar.f579p;
        } catch (Exception e) {
            C1040c.m2031a(e);
            C0994a.m2242b(aVar, C1000c.f373b, C1000c.f342O, "" + SystemClock.elapsedRealtime());
            C1004a.m2192j().m2205a(aVar, this.f243b);
            m2304c();
            activity = this.f243b;
            str2 = aVar.f579p;
        }
        C0994a.m2243b(activity, aVar, str, str2);
        return c;
    }

    /* renamed from: a */
    private String m2309a(Activity activity, String str, C1031a aVar) {
        String a = aVar.m2102a(str);
        List<C1004a.C1005a> i = C1004a.m2192j().m2193i();
        if (!C1004a.m2192j().f484a || i == null) {
            i = C0991i.f306a;
        }
        if (C1052n.m1970b(aVar, this.f243b, i)) {
            String a2 = new C1042e(activity, aVar, m2310a()).m2017a(a);
            if (!TextUtils.equals(a2, C1042e.f633a) && !TextUtils.equals(a2, C1042e.f634b)) {
                return TextUtils.isEmpty(a2) ? C0992j.m2258c() : a2;
            }
            C0994a.m2248a(aVar, C1000c.f373b, C1000c.f355aa);
            return m2305b(activity, a, aVar);
        }
        C0994a.m2248a(aVar, C1000c.f373b, C1000c.f356ab);
        return m2305b(activity, a, aVar);
    }

    /* renamed from: b */
    private String m2305b(Activity activity, String str, C1031a aVar) {
        EnumC0993k kVar;
        m2306b();
        try {
            try {
                List<C1030b> a = C1030b.m2108a(new C1023a().mo2116a(aVar, activity, str).m2137c().optJSONObject(C1003c.f445c).optJSONObject(C1003c.f446d));
                m2304c();
                for (int i = 0; i < a.size(); i++) {
                    if (a.get(i).m2107b() == EnumC1029a.WapPay) {
                        String a2 = m2307a(aVar, a.get(i));
                        m2304c();
                        return a2;
                    }
                }
                m2304c();
                kVar = null;
            } catch (IOException e) {
                kVar = EnumC0993k.m2251b(EnumC0993k.NETWORK_ERROR.m2255a());
                C0994a.m2244a(aVar, C1000c.f354a, e);
                m2304c();
            }
            if (kVar == null) {
                kVar = EnumC0993k.m2251b(EnumC0993k.FAILED.m2255a());
            }
            return C0992j.m2262a(kVar.m2255a(), kVar.m2252b(), "");
        }
    }

    /* renamed from: a */
    private String m2307a(C1031a aVar, C1030b bVar) {
        String[] c = bVar.m2105c();
        Bundle bundle = new Bundle();
        bundle.putString("url", c[0]);
        Intent intent = new Intent(this.f243b, H5AuthActivity.class);
        intent.putExtras(bundle);
        C1031a.C1032a.m2090a(aVar, intent);
        this.f243b.startActivity(intent);
        synchronized (f242a) {
            try {
                f242a.wait();
            } catch (InterruptedException unused) {
                return C0992j.m2258c();
            }
        }
        String a = C0992j.m2263a();
        return TextUtils.isEmpty(a) ? C0992j.m2258c() : a;
    }
}
