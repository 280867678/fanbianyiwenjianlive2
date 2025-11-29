package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.app.p107a.C1436a;
import com.alipay.sdk.app.p107a.C1442b;
import com.alipay.sdk.p106a.C1424c;
import com.alipay.sdk.p108b.C1446a;
import com.alipay.sdk.p112f.p113a.C1463a;
import com.alipay.sdk.p114g.C1473a;
import com.alipay.sdk.p114g.C1475b;
import com.alipay.sdk.protocol.C1481b;
import com.alipay.sdk.protocol.EnumC1480a;
import com.alipay.sdk.util.C1487e;
import com.alipay.sdk.util.C1488f;
import com.alipay.sdk.util.C1496j;
import com.alipay.sdk.util.C1498l;
import com.alipay.sdk.widget.C1501a;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class AuthTask {

    /* renamed from: a */
    static final Object f9614a = C1488f.class;

    /* renamed from: b */
    private Activity f9615b;

    /* renamed from: c */
    private C1501a f9616c;

    public AuthTask(Activity activity) {
        this.f9615b = activity;
        C1475b.m28768a().m28767a(this.f9615b);
        this.f9616c = new C1501a(activity, C1501a.f10032c);
    }

    /* renamed from: a */
    private C1488f.AbstractC1492c m28995a() {
        return new C1488f.AbstractC1492c() { // from class: com.alipay.sdk.app.AuthTask.1
            @Override // com.alipay.sdk.util.C1488f.AbstractC1492c
            /* renamed from: a */
            public void mo28669a() {
            }

            @Override // com.alipay.sdk.util.C1488f.AbstractC1492c
            /* renamed from: b */
            public void mo28668b() {
                AuthTask.this.m28989c();
            }
        };
    }

    /* renamed from: b */
    private void m28991b() {
        C1501a aVar = this.f9616c;
        if (aVar != null) {
            aVar.m28601b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m28989c() {
        C1501a aVar = this.f9616c;
        if (aVar != null) {
            aVar.m28599c();
        }
    }

    public synchronized Map<String, String> authV2(String str, boolean z) {
        C1473a aVar;
        aVar = new C1473a(this.f9615b, str, "authV2");
        return C1496j.m28655a(aVar, innerAuth(aVar, str, z));
    }

    public synchronized String auth(String str, boolean z) {
        return innerAuth(new C1473a(this.f9615b, str, C1442b.f9737d), str, z);
    }

    public synchronized String innerAuth(C1473a aVar, String str, boolean z) {
        String c;
        Activity activity;
        String str2;
        if (z) {
            m28991b();
        }
        C1475b.m28768a().m28767a(this.f9615b);
        c = C1443b.m28898c();
        C1435a.m28947a("");
        try {
            c = m28994a(this.f9615b, str, aVar);
            C1436a.m28937b(aVar, C1442b.f9735b, C1442b.f9703P, "" + SystemClock.elapsedRealtime());
            C1436a.m28937b(aVar, C1442b.f9735b, C1442b.f9704Q, C1496j.m28653a(c, C1496j.f10016a) + "|" + C1496j.m28653a(c, C1496j.f10017b));
            if (!C1446a.m28867p().m28869n()) {
                C1446a.m28867p().m28886a(aVar, this.f9615b);
            }
            m28989c();
            activity = this.f9615b;
            str2 = aVar.f9923q;
        } catch (Exception e) {
            C1487e.m28689a(e);
            C1436a.m28937b(aVar, C1442b.f9735b, C1442b.f9703P, "" + SystemClock.elapsedRealtime());
            C1436a.m28937b(aVar, C1442b.f9735b, C1442b.f9704Q, C1496j.m28653a(c, C1496j.f10016a) + "|" + C1496j.m28653a(c, C1496j.f10017b));
            if (!C1446a.m28867p().m28869n()) {
                C1446a.m28867p().m28886a(aVar, this.f9615b);
            }
            m28989c();
            activity = this.f9615b;
            str2 = aVar.f9923q;
        }
        C1436a.m28938b(activity, aVar, str, str2);
        return c;
    }

    /* renamed from: a */
    private String m28994a(Activity activity, String str, C1473a aVar) {
        String a = aVar.m28785a(str);
        List<C1446a.C1448a> o = C1446a.m28867p().m28868o();
        if (!C1446a.m28867p().f9840a || o == null) {
            o = C1435a.f9678a;
        }
        if (C1498l.m28627b(aVar, this.f9615b, o)) {
            String a2 = new C1488f(activity, aVar, m28995a()).m28678a(a);
            if (!TextUtils.equals(a2, C1488f.f9992a) && !TextUtils.equals(a2, C1488f.f9993b)) {
                return TextUtils.isEmpty(a2) ? C1443b.m28898c() : a2;
            }
            C1436a.m28943a(aVar, C1442b.f9735b, C1442b.f9717ac);
            return m28990b(activity, a, aVar);
        }
        C1436a.m28943a(aVar, C1442b.f9735b, C1442b.f9718ad);
        return m28990b(activity, a, aVar);
    }

    /* renamed from: b */
    private String m28990b(Activity activity, String str, C1473a aVar) {
        EnumC1444c cVar;
        m28991b();
        try {
            try {
                List<C1481b> a = C1481b.m28713a(new C1463a().mo28797a(aVar, activity, str).m28812c().optJSONObject(C1424c.f9601c).optJSONObject(C1424c.f9602d));
                m28989c();
                for (int i = 0; i < a.size(); i++) {
                    if (a.get(i).m28712b() == EnumC1480a.WapPay) {
                        String a2 = m28992a(aVar, a.get(i));
                        m28989c();
                        return a2;
                    }
                }
            } catch (IOException e) {
                cVar = EnumC1444c.m28891b(EnumC1444c.NETWORK_ERROR.m28895a());
                C1436a.m28939a(aVar, C1442b.f9714a, e);
                m28989c();
            } catch (Throwable th) {
                C1436a.m28941a(aVar, C1442b.f9735b, C1442b.f9756w, th);
            }
            m28989c();
            cVar = null;
            if (cVar == null) {
                cVar = EnumC1444c.m28891b(EnumC1444c.FAILED.m28895a());
            }
            return C1443b.m28902a(cVar.m28895a(), cVar.m28892b(), "");
        } catch (Throwable th2) {
            m28989c();
            throw th2;
        }
    }

    /* renamed from: a */
    private String m28992a(C1473a aVar, C1481b bVar) {
        String[] c = bVar.m28710c();
        Bundle bundle = new Bundle();
        bundle.putString("url", c[0]);
        Intent intent = new Intent(this.f9615b, H5AuthActivity.class);
        intent.putExtras(bundle);
        C1473a.C1474a.m28771a(aVar, intent);
        this.f9615b.startActivity(intent);
        synchronized (f9614a) {
            try {
                f9614a.wait();
            } catch (InterruptedException unused) {
                return C1443b.m28898c();
            }
        }
        String a = C1443b.m28903a();
        return TextUtils.isEmpty(a) ? C1443b.m28898c() : a;
    }
}
