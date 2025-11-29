package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import java.util.Map;

/* renamed from: com.xiaomi.mipush.sdk.f */
/* loaded from: classes5.dex */
public class C16740f {
    /* renamed from: a */
    public static void m21687a() {
        C16761s.m21531a(C16720ba.m21710b(EnumC16739e.ASSEMBLE_PUSH_FCM), "fcm", 1L, "some fcm messages was deleted ");
    }

    /* renamed from: a */
    public static void m21686a(Context context) {
        C16720ba.m21721a(context, EnumC16739e.ASSEMBLE_PUSH_FCM);
    }

    /* renamed from: a */
    public static void m21685a(Context context, String str) {
        C16720ba.m21720a(context, EnumC16739e.ASSEMBLE_PUSH_FCM, str);
    }

    /* renamed from: a */
    public static void m21684a(Context context, Map<String, String> map) {
        PushMessageReceiver c;
        String str = map.get("pushMsg");
        if (!TextUtils.isEmpty(str) && (c = C16720ba.m21709c(context)) != null) {
            c.mo21881c(context, C16720ba.m21715a(str));
        }
    }

    /* renamed from: a */
    public static void m21683a(Intent intent) {
        C16720ba.m21718a(intent);
    }

    /* renamed from: b */
    public static void m21681b(Context context, Map<String, String> map) {
        PushMessageReceiver c;
        String str = map.get("pushMsg");
        if (!TextUtils.isEmpty(str) && (c = C16720ba.m21709c(context)) != null) {
            c.mo21885a(context, C16720ba.m21715a(str));
        }
    }

    /* renamed from: b */
    public static boolean m21682b(Context context) {
        return C16720ba.m21712b(context, EnumC16739e.ASSEMBLE_PUSH_FCM) && AbstractC16744j.m21575r(context);
    }
}
