package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.service.C17138ao;
import com.xiaomi.push.service.C17139ap;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.xiaomi.push.gm */
/* loaded from: classes5.dex */
public class C16998gm {

    /* renamed from: a */
    private static volatile C16998gm f53508a;

    /* renamed from: b */
    private final Context f53509b;

    /* renamed from: c */
    private Map<String, AbstractC16999gn> f53510c = new HashMap();

    private C16998gm(Context context) {
        this.f53509b = context;
    }

    /* renamed from: a */
    public static C16998gm m20386a(Context context) {
        if (context == null) {
            AbstractC16662c.m22013d("[TinyDataManager]:mContext is null, TinyDataManager.getInstance(Context) failed.");
            return null;
        }
        if (f53508a == null) {
            synchronized (C16998gm.class) {
                if (f53508a == null) {
                    f53508a = new C16998gm(context);
                }
            }
        }
        return f53508a;
    }

    /* renamed from: a */
    private boolean m20382a(String str, String str2, String str3, String str4, long j, String str5) {
        C17026hj hjVar = new C17026hj();
        hjVar.m20274d(str3);
        hjVar.m20278c(str4);
        hjVar.m20293a(j);
        hjVar.m20282b(str5);
        hjVar.m20287a(true);
        hjVar.m20290a("push_sdk_channel");
        hjVar.m20271e(str2);
        return m20384a(hjVar, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public AbstractC16999gn m20387a() {
        AbstractC16999gn gnVar = this.f53510c.get("UPLOADER_PUSH_CHANNEL");
        if (gnVar != null) {
            return gnVar;
        }
        AbstractC16999gn gnVar2 = this.f53510c.get("UPLOADER_HTTP");
        if (gnVar2 != null) {
            return gnVar2;
        }
        return null;
    }

    /* renamed from: a */
    public void m20385a(AbstractC16999gn gnVar, String str) {
        if (gnVar == null) {
            AbstractC16662c.m22013d("[TinyDataManager]: please do not add null mUploader to TinyDataManager.");
        } else if (TextUtils.isEmpty(str)) {
            AbstractC16662c.m22013d("[TinyDataManager]: can not add a provider from unkown resource.");
        } else {
            m20381b().put(str, gnVar);
        }
    }

    /* renamed from: a */
    public boolean m20384a(C17026hj hjVar, String str) {
        if (TextUtils.isEmpty(str)) {
            AbstractC16662c.m22023a("pkgName is null or empty, upload ClientUploadDataItem failed.");
            return false;
        } else if (C17138ao.m19422a(hjVar, false)) {
            return false;
        } else {
            if (TextUtils.isEmpty(hjVar.m20276d())) {
                hjVar.m20269f(C17138ao.m19424a());
            }
            hjVar.m20267g(str);
            C17139ap.m19417a(this.f53509b, hjVar);
            return true;
        }
    }

    /* renamed from: a */
    public boolean m20383a(String str, String str2, long j, String str3) {
        return m20382a(this.f53509b.getPackageName(), this.f53509b.getPackageName(), str, str2, j, str3);
    }

    /* renamed from: b */
    Map<String, AbstractC16999gn> m20381b() {
        return this.f53510c;
    }
}
