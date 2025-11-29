package com.tencent.p409mm.opensdk.channel.p410a;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.p409mm.opensdk.constants.Build;
import com.tencent.p409mm.opensdk.constants.ConstantsAPI;
import com.tencent.p409mm.opensdk.utils.C4180d;
import com.tencent.p409mm.opensdk.utils.Log;

/* renamed from: com.tencent.mm.opensdk.channel.a.a */
/* loaded from: classes.dex */
public final class C4162a {

    /* renamed from: com.tencent.mm.opensdk.channel.a.a$a */
    /* loaded from: classes.dex */
    public static class C4163a {

        /* renamed from: a */
        public String f18790a;
        public String action;

        /* renamed from: b */
        public long f18791b;
        public Bundle bundle;
        public String content;
    }

    /* renamed from: a */
    public static boolean m5684a(Context context, C4163a aVar) {
        String str;
        String str2;
        if (context == null) {
            str = "MicroMsg.SDK.MMessage";
            str2 = "send fail, invalid argument";
        } else if (C4180d.m5660b(aVar.action)) {
            str = "MicroMsg.SDK.MMessage";
            str2 = "send fail, action is null";
        } else {
            String str3 = null;
            if (!C4180d.m5660b(aVar.f18790a)) {
                str3 = aVar.f18790a + ".permission.MM_MESSAGE";
            }
            Intent intent = new Intent(aVar.action);
            if (aVar.bundle != null) {
                intent.putExtras(aVar.bundle);
            }
            String packageName = context.getPackageName();
            intent.putExtra(ConstantsAPI.SDK_VERSION, Build.SDK_INT);
            intent.putExtra(ConstantsAPI.APP_PACKAGE, packageName);
            intent.putExtra(ConstantsAPI.CONTENT, aVar.content);
            intent.putExtra(ConstantsAPI.APP_SUPORT_CONTENT_TYPE, aVar.f18791b);
            intent.putExtra(ConstantsAPI.CHECK_SUM, C4164b.m5683a(aVar.content, Build.SDK_INT, packageName));
            context.sendBroadcast(intent, str3);
            Log.m5670d("MicroMsg.SDK.MMessage", "send mm message, intent=" + intent + ", perm=" + str3);
            return true;
        }
        Log.m5669e(str, str2);
        return false;
    }
}
