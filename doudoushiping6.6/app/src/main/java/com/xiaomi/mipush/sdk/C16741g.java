package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import java.util.Map;

/* renamed from: com.xiaomi.mipush.sdk.g */
/* loaded from: classes3.dex */
public class C16741g {

    /* renamed from: a */
    private static long f52622a;

    /* renamed from: b */
    private static volatile boolean f52623b;

    /* renamed from: a */
    public static void m21678a(Context context, String str) {
        C16720ba.m21720a(context, EnumC16739e.ASSEMBLE_PUSH_FTOS, str);
    }

    /* renamed from: a */
    public static void m21677a(Context context, Map<String, String> map) {
        PushMessageReceiver c;
        if (map != null && map.containsKey("pushMsg")) {
            String str = map.get("pushMsg");
            if (!TextUtils.isEmpty(str) && (c = C16720ba.m21709c(context)) != null) {
                MiPushMessage a = C16720ba.m21715a(str);
                if (!a.getExtra().containsKey("notify_effect")) {
                    c.mo21882b(context, a);
                }
            }
        }
    }

    /* renamed from: a */
    public static void m21676a(boolean z) {
        f52623b = z;
    }

    /* renamed from: a */
    public static boolean m21680a() {
        return f52623b;
    }

    /* renamed from: a */
    public static boolean m21679a(Context context) {
        return C16720ba.m21713b(context);
    }

    /* renamed from: b */
    public static void m21675b(Context context) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (m21680a()) {
            long j = f52622a;
            if (j <= 0 || j + C16737c.f52584N <= elapsedRealtime) {
                f52622a = elapsedRealtime;
                m21674c(context);
            }
        }
    }

    /* renamed from: c */
    private static void m21674c(Context context) {
        AbstractC16690a c = C16716ax.m21743a(context).m21733c(EnumC16739e.ASSEMBLE_PUSH_FTOS);
        if (c != null) {
            AbstractC16662c.m22023a("ASSEMBLE_PUSH :  register fun touch os when network change!");
            c.mo21744a();
        }
    }
}
