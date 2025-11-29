package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.app.statistic.C0944a;
import com.alipay.sdk.data.C0952a;
import com.alipay.sdk.packet.impl.C0971a;
import com.alipay.sdk.protocol.C0977b;
import com.alipay.sdk.protocol.EnumC0976a;
import com.alipay.sdk.sys.C0978a;
import com.alipay.sdk.sys.C0980b;
import com.alipay.sdk.util.C0986c;
import com.alipay.sdk.util.C0988e;
import com.alipay.sdk.util.C0996l;
import com.alipay.sdk.util.C0998n;
import com.alipay.sdk.widget.C1001a;
import com.coremedia.iso.boxes.AuthorBox;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class AuthTask {

    /* renamed from: a */
    static final Object f900a = C0988e.class;

    /* renamed from: b */
    private Activity f901b;

    /* renamed from: c */
    private C1001a f902c;

    public AuthTask(Activity activity) {
        this.f901b = activity;
        C0980b.m1275a().mo12714a(this.f901b);
        this.f902c = new C1001a(activity, "去支付宝授权");
    }

    /* renamed from: a */
    private C0988e.AbstractC0989a m1043a() {
        return new C0934a(this);
    }

    /* renamed from: b */
    private void m1048b() {
        C1001a aVar = this.f902c;
        if (aVar != null) {
            aVar.mo12744b();
        }
    }

    /* access modifiers changed from: public */
    /* renamed from: c */
    private void m1049c() {
        C1001a aVar = this.f902c;
        if (aVar != null) {
            aVar.mo12745c();
        }
    }

    public synchronized Map<String, String> authV2(String str, boolean z) {
        C0978a aVar;
        aVar = new C0978a(this.f901b, str, "authV2");
        return C0996l.m1352a(aVar, innerAuth(aVar, str, z));
    }

    public synchronized String auth(String str, boolean z) {
        return innerAuth(new C0978a(this.f901b, str, AuthorBox.TYPE), str, z);
    }

    public synchronized String innerAuth(C0978a aVar, String str, boolean z) {
        String c;
        Activity activity;
        String str2;
        if (z) {
            m1048b();
        }
        C0980b.m1275a().mo12714a(this.f901b);
        c = C0942j.m1097c();
        C0941i.m1090a("");
        try {
            c = m1044a(this.f901b, str, aVar);
            C0944a.m1112b(aVar, "biz", "PgReturn", "" + SystemClock.elapsedRealtime());
            C0952a.m1149j().mo12675a(aVar, this.f901b);
            m1049c();
            activity = this.f901b;
            str2 = aVar.f1026p;
        } catch (Exception e) {
            C0986c.m1317a(e);
            C0944a.m1112b(aVar, "biz", "PgReturn", "" + SystemClock.elapsedRealtime());
            C0952a.m1149j().mo12675a(aVar, this.f901b);
            m1049c();
            activity = this.f901b;
            str2 = aVar.f1026p;
        } catch (Throwable th) {
            C0944a.m1112b(aVar, "biz", "PgReturn", "" + SystemClock.elapsedRealtime());
            C0952a.m1149j().mo12675a(aVar, this.f901b);
            m1049c();
            C0944a.m1111b(this.f901b, aVar, str, aVar.f1026p);
            throw th;
        }
        C0944a.m1111b(activity, aVar, str, str2);
        return c;
    }

    /* renamed from: a */
    private String m1044a(Activity activity, String str, C0978a aVar) {
        String a = aVar.mo12711a(str);
        List<C0952a.C0953a> i = C0952a.m1149j().mo12683i();
        if (!C0952a.m1149j().f981a || i == null) {
            i = C0941i.f943a;
        }
        if (C0998n.m1377b(aVar, this.f901b, i)) {
            String a2 = new C0988e(activity, aVar, m1043a()).mo12737a(a);
            if (!TextUtils.equals(a2, "failed") && !TextUtils.equals(a2, "scheme_failed")) {
                return TextUtils.isEmpty(a2) ? C0942j.m1097c() : a2;
            }
            C0944a.m1106a(aVar, "biz", "LogBindCalledH5");
            return m1047b(activity, a, aVar);
        }
        C0944a.m1106a(aVar, "biz", "LogCalledH5");
        return m1047b(activity, a, aVar);
    }

    /* renamed from: b */
    private String m1047b(Activity activity, String str, C0978a aVar) {
        EnumC0943k kVar;
        m1048b();
        try {
            List<C0977b> a = C0977b.m1252a(new C0971a().mo12700a(aVar, activity, str).mo12693c().optJSONObject("form").optJSONObject("onload"));
            m1049c();
            for (int i = 0; i < a.size(); i++) {
                if (a.get(i).mo12709b() == EnumC0976a.WapPay) {
                    String a2 = m1045a(aVar, a.get(i));
                    m1049c();
                    return a2;
                }
            }
        } catch (IOException e) {
            EnumC0943k b = EnumC0943k.m1100b(EnumC0943k.NETWORK_ERROR.mo12662a());
            C0944a.m1110a(aVar, "net", e);
            m1049c();
            kVar = b;
        } catch (Throwable th) {
            m1049c();
            throw th;
        }
        m1049c();
        kVar = null;
        if (kVar == null) {
            kVar = EnumC0943k.m1100b(EnumC0943k.FAILED.mo12662a());
        }
        return C0942j.m1093a(kVar.mo12662a(), kVar.mo12665b(), "");
    }

    /* renamed from: a */
    private String m1045a(C0978a aVar, C0977b bVar) {
        String[] c = bVar.mo12710c();
        Bundle bundle = new Bundle();
        bundle.putString("url", c[0]);
        Intent intent = new Intent(this.f901b, H5AuthActivity.class);
        intent.putExtras(bundle);
        C0978a.C0979a.m1273a(aVar, intent);
        this.f901b.startActivity(intent);
        synchronized (f900a) {
            try {
                f900a.wait();
            } catch (InterruptedException unused) {
                return C0942j.m1097c();
            }
        }
        String a = C0942j.m1092a();
        if (TextUtils.isEmpty(a)) {
            return C0942j.m1097c();
        }
        return a;
    }
}
