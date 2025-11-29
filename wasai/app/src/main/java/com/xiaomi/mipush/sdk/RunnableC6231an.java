package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.AbstractC6615n;
import com.xiaomi.push.C6324ax;
import com.xiaomi.push.C6347bm;
import com.xiaomi.push.C6501g;
import com.xiaomi.push.C6557hs;
import com.xiaomi.push.C6565i;
import com.xiaomi.push.C6570ie;
import com.xiaomi.push.C6613l;
import com.xiaomi.push.EnumC6544hf;
import com.xiaomi.push.EnumC6554hp;
import com.xiaomi.push.service.C6669at;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.mipush.sdk.an */
/* loaded from: classes2.dex */
public final class RunnableC6231an implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f23844a;

    /* renamed from: b */
    final /* synthetic */ boolean f23845b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC6231an(Context context, boolean z) {
        this.f23844a = context;
        this.f23845b = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        String str2;
        Map<String, String> map;
        String d;
        String d2;
        String c;
        String c2;
        AbstractC6188c.m3173a("do sync info");
        C6570ie ieVar = new C6570ie(C6669at.m663a(), false);
        C6232ao a = C6232ao.m2965a(this.f23844a);
        ieVar.m1254c(EnumC6554hp.SyncInfo.f25135a);
        ieVar.m1258b(a.m2956c());
        ieVar.m1251d(this.f23844a.getPackageName());
        ieVar.f25408a = new HashMap();
        Map<String, String> map2 = ieVar.f25408a;
        Context context = this.f23844a;
        AbstractC6615n.m920a(map2, "app_version", C6501g.m1805a(context, context.getPackageName()));
        Map<String, String> map3 = ieVar.f25408a;
        Context context2 = this.f23844a;
        AbstractC6615n.m920a(map3, "app_version_code", Integer.toString(C6501g.m1808a(context2, context2.getPackageName())));
        AbstractC6615n.m920a(ieVar.f25408a, "push_sdk_vn", "3_8_5");
        AbstractC6615n.m920a(ieVar.f25408a, "push_sdk_vc", Integer.toString(30805));
        AbstractC6615n.m920a(ieVar.f25408a, JThirdPlatFormInterface.KEY_TOKEN, a.m2955d());
        C6565i.m1361a(this.f23844a, ieVar.f25408a);
        if (!C6613l.m925d()) {
            String a2 = C6347bm.m2521a(C6565i.m1341f(this.f23844a));
            String h = C6565i.m1339h(this.f23844a);
            if (!TextUtils.isEmpty(h)) {
                a2 = a2 + "," + h;
            }
            if (!TextUtils.isEmpty(a2)) {
                AbstractC6615n.m920a(ieVar.f25408a, "imei_md5", a2);
            }
        }
        C6324ax.m2631a(this.f23844a).m2629a(ieVar.f25408a);
        AbstractC6615n.m920a(ieVar.f25408a, "reg_id", a.m2954e());
        AbstractC6615n.m920a(ieVar.f25408a, "reg_secret", a.m2953f());
        AbstractC6615n.m920a(ieVar.f25408a, "accept_time", AbstractC6266g.m2807x(this.f23844a).replace(",", "-"));
        if (this.f23845b) {
            Map<String, String> map4 = ieVar.f25408a;
            c = C6230am.m2969c(AbstractC6266g.m2845b(this.f23844a));
            AbstractC6615n.m920a(map4, "aliases_md5", c);
            Map<String, String> map5 = ieVar.f25408a;
            c2 = C6230am.m2969c(AbstractC6266g.m2840c(this.f23844a));
            AbstractC6615n.m920a(map5, "topics_md5", c2);
            map = ieVar.f25408a;
            str2 = "accounts_md5";
            str = C6230am.m2969c(AbstractC6266g.m2836d(this.f23844a));
        } else {
            Map<String, String> map6 = ieVar.f25408a;
            d = C6230am.m2968d(AbstractC6266g.m2845b(this.f23844a));
            AbstractC6615n.m920a(map6, "aliases", d);
            Map<String, String> map7 = ieVar.f25408a;
            d2 = C6230am.m2968d(AbstractC6266g.m2840c(this.f23844a));
            AbstractC6615n.m920a(map7, "topics", d2);
            map = ieVar.f25408a;
            str2 = "user_accounts";
            str = C6230am.m2968d(AbstractC6266g.m2836d(this.f23844a));
        }
        AbstractC6615n.m920a(map, str2, str);
        C6222af.m3023a(this.f23844a).m3011a((C6222af) ieVar, EnumC6544hf.Notification, false, (C6557hs) null);
    }
}
