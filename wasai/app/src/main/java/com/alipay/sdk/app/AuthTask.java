package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.alipay.sdk.app.p200a.C1869a;
import com.alipay.sdk.p202c.C1893a;
import com.alipay.sdk.p202c.C1895c;
import com.alipay.sdk.p205f.p206a.C1905a;
import com.alipay.sdk.p207g.C1914b;
import com.alipay.sdk.p207g.EnumC1913a;
import com.alipay.sdk.p208h.C1915a;
import com.alipay.sdk.p208h.C1916b;
import com.alipay.sdk.p210j.C1923e;
import com.alipay.sdk.p210j.C1928i;
import com.alipay.sdk.p210j.C1930k;
import com.alipay.sdk.p211k.C1934a;
import com.tencent.open.SocialConstants;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class AuthTask {

    /* renamed from: a */
    static final Object f8169a = C1923e.class;

    /* renamed from: b */
    private Activity f8170b;

    /* renamed from: c */
    private C1934a f8171c;

    public AuthTask(Activity activity) {
        this.f8170b = activity;
        C1916b a = C1916b.m16403a();
        Activity activity2 = this.f8170b;
        C1895c.m16454a();
        a.m16402a(activity2);
        C1869a.m16489a(activity);
        this.f8171c = new C1934a(activity, "去支付宝授权");
    }

    /* renamed from: a */
    private void m16503a() {
        C1934a aVar = this.f8171c;
        if (aVar != null) {
            aVar.m16337a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m16498b() {
        C1934a aVar = this.f8171c;
        if (aVar != null) {
            aVar.m16334b();
        }
    }

    public synchronized Map<String, String> authV2(String str, boolean z) {
        return C1928i.m16368a(auth(str, z));
    }

    public synchronized String auth(String str, boolean z) {
        String a;
        Activity activity;
        Activity activity2;
        String a2;
        if (z) {
            m16503a();
        }
        C1916b a3 = C1916b.m16403a();
        Activity activity3 = this.f8170b;
        C1895c.m16454a();
        a3.m16402a(activity3);
        a = C1880j.m16474a();
        try {
            activity2 = this.f8170b;
            a2 = new C1915a(this.f8170b).m16410a(str);
        } catch (Exception unused) {
            C1893a.m16455b().m16456a(this.f8170b);
            m16498b();
            activity = this.f8170b;
        } catch (Throwable th) {
            C1893a.m16455b().m16456a(this.f8170b);
            m16498b();
            C1869a.m16488a(this.f8170b, str);
            throw th;
        }
        if (m16501a(activity2)) {
            String a4 = new C1923e(activity2, new C1872b(this)).m16377a(a2);
            if (!TextUtils.equals(a4, "failed")) {
                a = TextUtils.isEmpty(a4) ? C1880j.m16474a() : a4;
                C1893a.m16455b().m16456a(this.f8170b);
                m16498b();
                activity = this.f8170b;
                C1869a.m16488a(activity, str);
            }
        }
        a = m16502a(activity2, a2);
        C1893a.m16455b().m16456a(this.f8170b);
        m16498b();
        activity = this.f8170b;
        C1869a.m16488a(activity, str);
        return a;
    }

    /* renamed from: a */
    private String m16502a(Activity activity, String str) {
        EnumC1881k kVar;
        m16503a();
        try {
            try {
                List<C1914b> a = C1914b.m16411a(new C1905a().mo16426a(activity, str).m16428a().optJSONObject("form").optJSONObject("onload"));
                m16498b();
                for (int i = 0; i < a.size(); i++) {
                    if (a.get(i).f8286a == EnumC1913a.WapPay) {
                        String a2 = m16499a(a.get(i));
                        m16498b();
                        return a2;
                    }
                }
            } catch (IOException e) {
                EnumC1881k a3 = EnumC1881k.m16472a(EnumC1881k.NETWORK_ERROR.f8228h);
                C1869a.m16485a("net", e);
                m16498b();
                kVar = a3;
            } catch (Throwable th) {
                C1869a.m16486a("biz", "H5AuthDataAnalysisError", th);
            }
            m16498b();
            kVar = null;
            if (kVar == null) {
                kVar = EnumC1881k.m16472a(EnumC1881k.FAILED.f8228h);
            }
            return C1880j.m16473a(kVar.f8228h, kVar.f8229i, "");
        } catch (Throwable th2) {
            m16498b();
            throw th2;
        }
    }

    /* renamed from: a */
    private static boolean m16501a(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(C1930k.m16365a(), 128);
            if (packageInfo == null) {
                return false;
            }
            return packageInfo.versionCode >= 73;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: a */
    private String m16499a(C1914b bVar) {
        String[] strArr = bVar.f8287b;
        Bundle bundle = new Bundle();
        bundle.putString(SocialConstants.PARAM_URL, strArr[0]);
        Intent intent = new Intent(this.f8170b, H5AuthActivity.class);
        intent.putExtras(bundle);
        this.f8170b.startActivity(intent);
        synchronized (f8169a) {
            try {
                f8169a.wait();
            } catch (InterruptedException unused) {
                return C1880j.m16474a();
            }
        }
        String str = C1880j.f8219a;
        return TextUtils.isEmpty(str) ? C1880j.m16474a() : str;
    }
}
