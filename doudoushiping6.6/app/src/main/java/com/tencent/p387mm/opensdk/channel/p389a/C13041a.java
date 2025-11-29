package com.tencent.p387mm.opensdk.channel.p389a;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.tencent.p387mm.opensdk.constants.ConstantsAPI;
import com.tencent.p387mm.opensdk.p388a.C13040d;

/* renamed from: com.tencent.mm.opensdk.channel.a.a */
/* loaded from: classes5.dex */
public final class C13041a {

    /* renamed from: com.tencent.mm.opensdk.channel.a.a$a */
    /* loaded from: classes5.dex */
    public static class C13042a {

        /* renamed from: W */
        public String f45632W;

        /* renamed from: X */
        public String f45633X;

        /* renamed from: Y */
        public long f45634Y;
        public Bundle bundle;
        public String content;
    }

    /* renamed from: a */
    public static boolean m27389a(Context context, C13042a aVar) {
        String str;
        if (context == null) {
            str = "send fail, invalid argument";
        } else if (C13040d.m27390h(aVar.f45633X)) {
            str = "send fail, action is null";
        } else {
            String str2 = null;
            if (!C13040d.m27390h(aVar.f45632W)) {
                str2 = aVar.f45632W + ".permission.MM_MESSAGE";
            }
            Intent intent = new Intent(aVar.f45633X);
            if (aVar.bundle != null) {
                intent.putExtras(aVar.bundle);
            }
            String packageName = context.getPackageName();
            intent.putExtra(ConstantsAPI.SDK_VERSION, 620756993);
            intent.putExtra(ConstantsAPI.APP_PACKAGE, packageName);
            intent.putExtra(ConstantsAPI.CONTENT, aVar.content);
            intent.putExtra(ConstantsAPI.APP_SUPORT_CONTENT_TYPE, aVar.f45634Y);
            intent.putExtra(ConstantsAPI.CHECK_SUM, C13043b.m27388a(aVar.content, 620756993, packageName));
            context.sendBroadcast(intent, str2);
            Log.d("MicroMsg.SDK.MMessage", "send mm message, intent=" + intent + ", perm=" + str2);
            return true;
        }
        Log.e("MicroMsg.SDK.MMessage", str);
        return false;
    }
}
