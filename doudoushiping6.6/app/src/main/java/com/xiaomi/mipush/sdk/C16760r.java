package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.C17035hs;
import com.xiaomi.push.C17048ie;
import com.xiaomi.push.EnumC17022hf;
import com.xiaomi.push.EnumC17032hp;
import com.xiaomi.push.service.C17223v;

/* renamed from: com.xiaomi.mipush.sdk.r */
/* loaded from: classes5.dex */
public class C16760r {
    /* renamed from: a */
    public static void m21535a(Context context, String str) {
        C17048ie ieVar = new C17048ie();
        ieVar.m19958c(EnumC17032hp.VRUpload.f53842a);
        ieVar.m19962b(C16712au.m21784a(context).m21774c());
        ieVar.m19955d(context.getPackageName());
        ieVar.m19970a("data", str);
        ieVar.m19971a(C17223v.m19084a());
        C16702al.m21843a(context).m21833a((C16702al) ieVar, EnumC17022hf.Notification, (C17035hs) null);
    }
}
