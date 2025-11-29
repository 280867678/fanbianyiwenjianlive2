package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.C17001gp;
import com.xiaomi.push.C17035hs;
import com.xiaomi.push.C17040hx;
import com.xiaomi.push.C17048ie;
import com.xiaomi.push.C17088m;
import com.xiaomi.push.EnumC17022hf;
import com.xiaomi.push.EnumC17028hl;
import com.xiaomi.push.EnumC17032hp;
import com.xiaomi.push.service.C17219s;
import com.xiaomi.push.service.C17221t;

/* renamed from: com.xiaomi.mipush.sdk.ab */
/* loaded from: classes3.dex */
public class C16692ab extends C17088m.AbstractRunnableC17089a {

    /* renamed from: a */
    private Context f52475a;

    public C16692ab(Context context) {
        this.f52475a = context;
    }

    @Override // com.xiaomi.push.C17088m.AbstractRunnableC17089a
    /* renamed from: a */
    public String mo19187a() {
        return "2";
    }

    @Override // java.lang.Runnable
    public void run() {
        C17219s a = C17219s.m19098a(this.f52475a);
        C17040hx hxVar = new C17040hx();
        hxVar.m20071a(C17221t.m19089a(a, EnumC17028hl.MISC_CONFIG));
        hxVar.m20066b(C17221t.m19089a(a, EnumC17028hl.PLUGIN_CONFIG));
        C17048ie ieVar = new C17048ie("-1", false);
        ieVar.m19958c(EnumC17032hp.DailyCheckClientConfig.f53842a);
        ieVar.m19965a(C17001gp.m20341a(hxVar));
        C16702al.m21843a(this.f52475a).m21833a((C16702al) ieVar, EnumC17022hf.Notification, (C17035hs) null);
    }
}
