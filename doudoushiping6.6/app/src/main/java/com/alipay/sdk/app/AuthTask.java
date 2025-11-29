package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.app.p079a.C2728a;
import com.alipay.sdk.app.p079a.C2734c;
import com.alipay.sdk.p078a.C2721c;
import com.alipay.sdk.p080b.C2746a;
import com.alipay.sdk.p084f.p085a.C2763a;
import com.alipay.sdk.p086g.C2773a;
import com.alipay.sdk.p086g.C2775b;
import com.alipay.sdk.protocol.C2782b;
import com.alipay.sdk.protocol.EnumC2781a;
import com.alipay.sdk.util.C2788e;
import com.alipay.sdk.util.C2789f;
import com.alipay.sdk.util.C2797m;
import com.alipay.sdk.util.C2799o;
import com.alipay.sdk.widget.C2802a;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class AuthTask {

    /* renamed from: a */
    static final Object f5386a = C2789f.class;

    /* renamed from: b */
    private Activity f5387b;

    /* renamed from: c */
    private C2802a f5388c;

    public AuthTask(Activity activity) {
        this.f5387b = activity;
        C2775b.m66662a().m66661a(this.f5387b);
        this.f5388c = new C2802a(activity, C2802a.f5790c);
    }

    /* renamed from: a */
    private C2789f.AbstractC2790a m66885a() {
        return new C2727a(this);
    }

    /* renamed from: b */
    private void m66881b() {
        C2802a aVar = this.f5388c;
        if (aVar != null) {
            aVar.m66497b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m66879c() {
        C2802a aVar = this.f5388c;
        if (aVar != null) {
            aVar.m66495c();
        }
    }

    public synchronized Map<String, String> authV2(String str, boolean z) {
        C2773a aVar;
        aVar = new C2773a(this.f5387b, str, "authV2");
        return C2797m.m66544a(aVar, innerAuth(aVar, str, z));
    }

    public synchronized String auth(String str, boolean z) {
        return innerAuth(new C2773a(this.f5387b, str, "auth"), str, z);
    }

    public synchronized String innerAuth(C2773a aVar, String str, boolean z) {
        String c;
        Activity activity;
        String str2;
        if (z) {
            m66881b();
        }
        C2775b.m66662a().m66661a(this.f5387b);
        c = C2743j.m66787c();
        C2742i.m66794a("");
        try {
            c = m66884a(this.f5387b, str, aVar);
            C2728a.m66831b(aVar, C2734c.f5493b, C2734c.f5462O, "" + SystemClock.elapsedRealtime());
            C2746a.m66762j().m66775a(aVar, this.f5387b);
            m66879c();
            activity = this.f5387b;
            str2 = aVar.f5678p;
        } catch (Exception e) {
            C2788e.m66577a(e);
            C2728a.m66831b(aVar, C2734c.f5493b, C2734c.f5462O, "" + SystemClock.elapsedRealtime());
            C2746a.m66762j().m66775a(aVar, this.f5387b);
            m66879c();
            activity = this.f5387b;
            str2 = aVar.f5678p;
        }
        C2728a.m66832b(activity, aVar, str, str2);
        return c;
    }

    /* renamed from: a */
    private String m66884a(Activity activity, String str, C2773a aVar) {
        String a = aVar.m66677a(str);
        List<C2746a.C2747a> i = C2746a.m66762j().m66763i();
        if (!C2746a.m66762j().f5594a || i == null) {
            i = C2742i.f5542a;
        }
        if (C2799o.m66519b(aVar, this.f5387b, i)) {
            String a2 = new C2789f(activity, aVar, m66885a()).m66566a(a);
            if (!TextUtils.equals(a2, C2789f.f5748a) && !TextUtils.equals(a2, C2789f.f5749b)) {
                return TextUtils.isEmpty(a2) ? C2743j.m66787c() : a2;
            }
            C2728a.m66837a(aVar, C2734c.f5493b, C2734c.f5475aa);
            return m66880b(activity, a, aVar);
        }
        C2728a.m66837a(aVar, C2734c.f5493b, C2734c.f5476ab);
        return m66880b(activity, a, aVar);
    }

    /* renamed from: b */
    private String m66880b(Activity activity, String str, C2773a aVar) {
        EnumC2744k kVar;
        m66881b();
        try {
            try {
                List<C2782b> a = C2782b.m66601a(new C2763a().mo66689a(aVar, activity, str).m66704c().optJSONObject(C2721c.f5373c).optJSONObject(C2721c.f5374d));
                m66879c();
                for (int i = 0; i < a.size(); i++) {
                    if (a.get(i).m66600b() == EnumC2781a.WapPay) {
                        String a2 = m66882a(aVar, a.get(i));
                        m66879c();
                        return a2;
                    }
                }
            } catch (IOException e) {
                kVar = EnumC2744k.m66780b(EnumC2744k.NETWORK_ERROR.m66784a());
                C2728a.m66833a(aVar, C2734c.f5474a, e);
                m66879c();
            } catch (Throwable th) {
                C2728a.m66835a(aVar, C2734c.f5493b, C2734c.f5513v, th);
            }
            m66879c();
            kVar = null;
            if (kVar == null) {
                kVar = EnumC2744k.m66780b(EnumC2744k.FAILED.m66784a());
            }
            return C2743j.m66791a(kVar.m66784a(), kVar.m66781b(), "");
        } catch (Throwable th2) {
            m66879c();
            throw th2;
        }
    }

    /* renamed from: a */
    private String m66882a(C2773a aVar, C2782b bVar) {
        String[] c = bVar.m66598c();
        Bundle bundle = new Bundle();
        bundle.putString("url", c[0]);
        Intent intent = new Intent(this.f5387b, H5AuthActivity.class);
        intent.putExtras(bundle);
        C2773a.C2774a.m66665a(aVar, intent);
        this.f5387b.startActivity(intent);
        synchronized (f5386a) {
            try {
                f5386a.wait();
            } catch (InterruptedException unused) {
                return C2743j.m66787c();
            }
        }
        String a = C2743j.m66792a();
        return TextUtils.isEmpty(a) ? C2743j.m66787c() : a;
    }
}
