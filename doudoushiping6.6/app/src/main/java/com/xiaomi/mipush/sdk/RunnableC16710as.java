package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.AbstractC17066iw;
import com.xiaomi.push.C16777ac;
import com.xiaomi.push.C16800as;
import com.xiaomi.push.C16978g;
import com.xiaomi.push.C17000go;
import com.xiaomi.push.C17035hs;
import com.xiaomi.push.C17048ie;
import com.xiaomi.push.C17063it;
import com.xiaomi.push.EnumC17022hf;
import com.xiaomi.push.EnumC17032hp;
import com.xiaomi.push.service.C17223v;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.mipush.sdk.as */
/* loaded from: classes3.dex */
public final class RunnableC16710as implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f52514a;

    /* renamed from: b */
    final /* synthetic */ boolean f52515b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC16710as(Context context, boolean z) {
        this.f52514a = context;
        this.f52515b = z;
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
        AbstractC16662c.m22023a("do sync info");
        C17048ie ieVar = new C17048ie(C17223v.m19084a(), false);
        C16712au a = C16712au.m21784a(this.f52514a);
        ieVar.m19958c(EnumC17032hp.SyncInfo.f53842a);
        ieVar.m19962b(a.m21774c());
        ieVar.m19955d(this.f52514a.getPackageName());
        ieVar.f54108a = new HashMap();
        Map<String, String> map2 = ieVar.f54108a;
        Context context = this.f52514a;
        AbstractC17066iw.m19694a(map2, "app_version", C16978g.m20456a(context, context.getPackageName()));
        Map<String, String> map3 = ieVar.f54108a;
        Context context2 = this.f52514a;
        AbstractC17066iw.m19694a(map3, C16737c.f52587c, Integer.toString(C16978g.m20453b(context2, context2.getPackageName())));
        AbstractC17066iw.m19694a(ieVar.f54108a, "push_sdk_vn", "3_8_5");
        AbstractC17066iw.m19694a(ieVar.f54108a, "push_sdk_vc", Integer.toString(30805));
        AbstractC17066iw.m19694a(ieVar.f54108a, "token", a.m21771d());
        C17000go.m20375a(this.f52514a, ieVar.f54108a);
        if (!C17063it.m19699g()) {
            String a2 = C16800as.m21354a(C17000go.m20357f(this.f52514a));
            String h = C17000go.m20354h(this.f52514a);
            if (!TextUtils.isEmpty(h)) {
                a2 = a2 + C16737c.f52602r + h;
            }
            if (!TextUtils.isEmpty(a2)) {
                AbstractC17066iw.m19694a(ieVar.f54108a, C16737c.f52588d, a2);
            }
        }
        C16777ac.m21460a(this.f52514a).m21458a(ieVar.f54108a);
        AbstractC17066iw.m19694a(ieVar.f54108a, C16737c.f52590f, a.m21770e());
        AbstractC17066iw.m19694a(ieVar.f54108a, C16737c.f52591g, a.m21769f());
        AbstractC17066iw.m19694a(ieVar.f54108a, C16737c.f52592h, AbstractC16744j.m21568y(this.f52514a).replace(C16737c.f52602r, C16737c.f52603s));
        if (this.f52515b) {
            Map<String, String> map4 = ieVar.f54108a;
            c = C16709ar.m21788c(AbstractC16744j.m21618b(this.f52514a));
            AbstractC17066iw.m19694a(map4, C16737c.f52593i, c);
            Map<String, String> map5 = ieVar.f54108a;
            c2 = C16709ar.m21788c(AbstractC16744j.m21609c(this.f52514a));
            AbstractC17066iw.m19694a(map5, C16737c.f52595k, c2);
            map = ieVar.f54108a;
            str2 = C16709ar.m21788c(AbstractC16744j.m21605d(this.f52514a));
            str = C16737c.f52597m;
        } else {
            Map<String, String> map6 = ieVar.f54108a;
            d = C16709ar.m21787d(AbstractC16744j.m21618b(this.f52514a));
            AbstractC17066iw.m19694a(map6, C16737c.f52594j, d);
            Map<String, String> map7 = ieVar.f54108a;
            d2 = C16709ar.m21787d(AbstractC16744j.m21609c(this.f52514a));
            AbstractC17066iw.m19694a(map7, "topics", d2);
            map = ieVar.f54108a;
            str2 = C16709ar.m21787d(AbstractC16744j.m21605d(this.f52514a));
            str = C16737c.f52598n;
        }
        AbstractC17066iw.m19694a(map, str, str2);
        C16702al.m21843a(this.f52514a).m21831a((C16702al) ieVar, EnumC17022hf.Notification, false, (C17035hs) null);
    }
}
