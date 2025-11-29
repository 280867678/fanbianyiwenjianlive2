package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.C16777ac;
import com.xiaomi.push.C16800as;
import com.xiaomi.push.C17000go;
import com.xiaomi.push.C17035hs;
import com.xiaomi.push.C17048ie;
import com.xiaomi.push.C17063it;
import com.xiaomi.push.EnumC17022hf;
import com.xiaomi.push.EnumC17032hp;
import com.xiaomi.push.service.C17223v;
import java.util.HashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.mipush.sdk.m */
/* loaded from: classes3.dex */
public final class RunnableC16754m implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        Context context;
        Context context2;
        Context context3;
        String f;
        Context context4;
        Context context5;
        Context context6;
        Context context7;
        Context context8;
        if (!C17063it.m19699g()) {
            context = AbstractC16744j.f52637k;
            if (C17000go.m20357f(context) == null) {
                context8 = AbstractC16744j.f52637k;
                if (!C16777ac.m21460a(context8).mo19061a()) {
                    return;
                }
            }
            C17048ie ieVar = new C17048ie();
            context2 = AbstractC16744j.f52637k;
            ieVar.m19962b(C16712au.m21784a(context2).m21774c());
            ieVar.m19958c(EnumC17032hp.ClientInfoUpdate.f53842a);
            ieVar.m19971a(C17223v.m19084a());
            ieVar.m19968a(new HashMap());
            String str = "";
            context3 = AbstractC16744j.f52637k;
            if (!TextUtils.isEmpty(C17000go.m20357f(context3))) {
                str = str + C16800as.m21354a(f);
            }
            context4 = AbstractC16744j.f52637k;
            String h = C17000go.m20354h(context4);
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(h)) {
                str = str + C16737c.f52602r + h;
            }
            if (!TextUtils.isEmpty(str)) {
                ieVar.m19977a().put(C16737c.f52588d, str);
            }
            context5 = AbstractC16744j.f52637k;
            C16777ac.m21460a(context5).m21458a(ieVar.m19977a());
            context6 = AbstractC16744j.f52637k;
            C17000go.m20375a(context6, ieVar.f54108a);
            int a = C17000go.m20380a();
            if (a >= 0) {
                ieVar.m19977a().put("space_id", Integer.toString(a));
            }
            context7 = AbstractC16744j.f52637k;
            C16702al.m21843a(context7).m21831a((C16702al) ieVar, EnumC17022hf.Notification, false, (C17035hs) null);
        }
    }
}
