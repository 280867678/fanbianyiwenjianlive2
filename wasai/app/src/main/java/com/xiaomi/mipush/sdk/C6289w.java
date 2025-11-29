package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.C6302ai;
import com.xiaomi.push.C6557hs;
import com.xiaomi.push.C6562hx;
import com.xiaomi.push.C6570ie;
import com.xiaomi.push.C6581ip;
import com.xiaomi.push.EnumC6544hf;
import com.xiaomi.push.EnumC6550hl;
import com.xiaomi.push.EnumC6554hp;
import com.xiaomi.push.service.C6665aq;
import com.xiaomi.push.service.C6667ar;

/* renamed from: com.xiaomi.mipush.sdk.w */
/* loaded from: classes2.dex */
public class C6289w extends C6302ai.AbstractRunnableC6303a {

    /* renamed from: a */
    private Context f23964a;

    public C6289w(Context context) {
        this.f23964a = context;
    }

    @Override // com.xiaomi.push.C6302ai.AbstractRunnableC6303a
    /* renamed from: a */
    public String mo26299a() {
        return "2";
    }

    @Override // java.lang.Runnable
    public void run() {
        C6665aq a = C6665aq.m676a(this.f23964a);
        C6562hx hxVar = new C6562hx();
        hxVar.m1405a(C6667ar.m668a(a, EnumC6550hl.MISC_CONFIG));
        hxVar.m1400b(C6667ar.m668a(a, EnumC6550hl.PLUGIN_CONFIG));
        C6570ie ieVar = new C6570ie("-1", false);
        ieVar.m1254c(EnumC6554hp.DailyCheckClientConfig.f25135a);
        ieVar.m1261a(C6581ip.m1017a(hxVar));
        C6222af.m3023a(this.f23964a).m3013a((C6222af) ieVar, EnumC6544hf.Notification, (C6557hs) null);
    }
}
