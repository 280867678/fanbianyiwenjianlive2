package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.app.p114a.C1648a;
import com.alipay.sdk.app.p114a.C1654b;
import com.alipay.sdk.p113a.C1636c;
import com.alipay.sdk.p115b.C1658a;
import com.alipay.sdk.p119f.p120a.C1675a;
import com.alipay.sdk.p121g.C1685a;
import com.alipay.sdk.p121g.C1687b;
import com.alipay.sdk.protocol.C1693b;
import com.alipay.sdk.protocol.EnumC1692a;
import com.alipay.sdk.util.C1699e;
import com.alipay.sdk.util.C1700f;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.util.C1710l;
import com.alipay.sdk.widget.C1713a;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class AuthTask {

    /* renamed from: a */
    static final Object f11144a = C1700f.class;

    /* renamed from: b */
    private Activity f11145b;

    /* renamed from: c */
    private C1713a f11146c;

    public AuthTask(Activity activity) {
        this.f11145b = activity;
        C1687b.m32612a().m32611a(this.f11145b);
        this.f11146c = new C1713a(activity, C1713a.f11562c);
    }

    /* renamed from: a */
    private C1700f.AbstractC1704c m32839a() {
        return new C1700f.AbstractC1704c() { // from class: com.alipay.sdk.app.AuthTask.1
            @Override // com.alipay.sdk.util.C1700f.AbstractC1704c
            /* renamed from: a */
            public void mo32513a() {
            }

            @Override // com.alipay.sdk.util.C1700f.AbstractC1704c
            /* renamed from: b */
            public void mo32512b() {
                AuthTask.this.m32833c();
            }
        };
    }

    /* renamed from: b */
    private void m32835b() {
        C1713a aVar = this.f11146c;
        if (aVar != null) {
            aVar.m32445b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m32833c() {
        C1713a aVar = this.f11146c;
        if (aVar != null) {
            aVar.m32443c();
        }
    }

    public synchronized Map<String, String> authV2(String str, boolean z) {
        C1685a aVar;
        aVar = new C1685a(this.f11145b, str, "authV2");
        return C1708j.m32499a(aVar, innerAuth(aVar, str, z));
    }

    public synchronized String auth(String str, boolean z) {
        return innerAuth(new C1685a(this.f11145b, str, C1654b.f11267d), str, z);
    }

    public synchronized String innerAuth(C1685a aVar, String str, boolean z) {
        String c;
        Activity activity;
        String str2;
        if (z) {
            m32835b();
        }
        C1687b.m32612a().m32611a(this.f11145b);
        c = C1655b.m32742c();
        C1647a.m32791a("");
        try {
            c = m32838a(this.f11145b, str, aVar);
            C1648a.m32781b(aVar, C1654b.f11265b, C1654b.f11233P, "" + SystemClock.elapsedRealtime());
            C1648a.m32781b(aVar, C1654b.f11265b, C1654b.f11234Q, C1708j.m32497a(c, C1708j.f11546a) + "|" + C1708j.m32497a(c, C1708j.f11547b));
            if (!C1658a.m32711p().m32713n()) {
                C1658a.m32711p().m32730a(aVar, this.f11145b);
            }
            m32833c();
            activity = this.f11145b;
            str2 = aVar.f11453q;
        } catch (Exception e) {
            C1699e.m32533a(e);
            C1648a.m32781b(aVar, C1654b.f11265b, C1654b.f11233P, "" + SystemClock.elapsedRealtime());
            C1648a.m32781b(aVar, C1654b.f11265b, C1654b.f11234Q, C1708j.m32497a(c, C1708j.f11546a) + "|" + C1708j.m32497a(c, C1708j.f11547b));
            if (!C1658a.m32711p().m32713n()) {
                C1658a.m32711p().m32730a(aVar, this.f11145b);
            }
            m32833c();
            activity = this.f11145b;
            str2 = aVar.f11453q;
        }
        C1648a.m32782b(activity, aVar, str, str2);
        return c;
    }

    /* renamed from: a */
    private String m32838a(Activity activity, String str, C1685a aVar) {
        String a = aVar.m32629a(str);
        List<C1658a.C1660a> o = C1658a.m32711p().m32712o();
        if (!C1658a.m32711p().f11370a || o == null) {
            o = C1647a.f11208a;
        }
        if (C1710l.m32471b(aVar, this.f11145b, o)) {
            String a2 = new C1700f(activity, aVar, m32839a()).m32522a(a);
            if (!TextUtils.equals(a2, C1700f.f11522a) && !TextUtils.equals(a2, C1700f.f11523b)) {
                return TextUtils.isEmpty(a2) ? C1655b.m32742c() : a2;
            }
            C1648a.m32787a(aVar, C1654b.f11265b, C1654b.f11247ac);
            return m32834b(activity, a, aVar);
        }
        C1648a.m32787a(aVar, C1654b.f11265b, C1654b.f11248ad);
        return m32834b(activity, a, aVar);
    }

    /* renamed from: b */
    private String m32834b(Activity activity, String str, C1685a aVar) {
        EnumC1656c cVar;
        m32835b();
        try {
            try {
                List<C1693b> a = C1693b.m32557a(new C1675a().mo32641a(aVar, activity, str).m32656c().optJSONObject(C1636c.f11131c).optJSONObject(C1636c.f11132d));
                m32833c();
                for (int i = 0; i < a.size(); i++) {
                    if (a.get(i).m32556b() == EnumC1692a.WapPay) {
                        String a2 = m32836a(aVar, a.get(i));
                        m32833c();
                        return a2;
                    }
                }
            } catch (IOException e) {
                cVar = EnumC1656c.m32735b(EnumC1656c.NETWORK_ERROR.m32739a());
                C1648a.m32783a(aVar, C1654b.f11244a, e);
                m32833c();
            } catch (Throwable th) {
                C1648a.m32785a(aVar, C1654b.f11265b, C1654b.f11286w, th);
            }
            m32833c();
            cVar = null;
            if (cVar == null) {
                cVar = EnumC1656c.m32735b(EnumC1656c.FAILED.m32739a());
            }
            return C1655b.m32746a(cVar.m32739a(), cVar.m32736b(), "");
        } catch (Throwable th2) {
            m32833c();
            throw th2;
        }
    }

    /* renamed from: a */
    private String m32836a(C1685a aVar, C1693b bVar) {
        String[] c = bVar.m32554c();
        Bundle bundle = new Bundle();
        bundle.putString("url", c[0]);
        Intent intent = new Intent(this.f11145b, H5AuthActivity.class);
        intent.putExtras(bundle);
        C1685a.C1686a.m32615a(aVar, intent);
        this.f11145b.startActivity(intent);
        synchronized (f11144a) {
            try {
                f11144a.wait();
            } catch (InterruptedException unused) {
                return C1655b.m32742c();
            }
        }
        String a = C1655b.m32747a();
        return TextUtils.isEmpty(a) ? C1655b.m32742c() : a;
    }
}
