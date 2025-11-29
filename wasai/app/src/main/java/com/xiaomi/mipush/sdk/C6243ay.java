package com.xiaomi.mipush.sdk;

import com.xiaomi.push.EnumC6549hk;
import java.util.HashMap;

/* renamed from: com.xiaomi.mipush.sdk.ay */
/* loaded from: classes2.dex */
public class C6243ay {

    /* renamed from: a */
    private static HashMap<EnumC6236ar, C6244a> f23881a = new HashMap<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.mipush.sdk.ay$a */
    /* loaded from: classes2.dex */
    public static class C6244a {

        /* renamed from: a */
        public String f23882a;

        /* renamed from: b */
        public String f23883b;

        public C6244a(String str, String str2) {
            this.f23882a = str;
            this.f23883b = str2;
        }
    }

    static {
        m2907a(EnumC6236ar.ASSEMBLE_PUSH_HUAWEI, new C6244a("com.xiaomi.assemble.control.HmsPushManager", "newInstance"));
        m2907a(EnumC6236ar.ASSEMBLE_PUSH_FCM, new C6244a("com.xiaomi.assemble.control.FCMPushManager", "newInstance"));
        m2907a(EnumC6236ar.ASSEMBLE_PUSH_COS, new C6244a("com.xiaomi.assemble.control.COSPushManager", "newInstance"));
        m2907a(EnumC6236ar.ASSEMBLE_PUSH_FTOS, new C6244a("com.xiaomi.assemble.control.FTOSPushManager", "newInstance"));
    }

    /* renamed from: a */
    public static C6244a m2908a(EnumC6236ar arVar) {
        return f23881a.get(arVar);
    }

    /* renamed from: a */
    private static void m2907a(EnumC6236ar arVar, C6244a aVar) {
        if (aVar != null) {
            f23881a.put(arVar, aVar);
        }
    }

    /* renamed from: b */
    public static EnumC6549hk m2906b(EnumC6236ar arVar) {
        return EnumC6549hk.AggregatePushSwitch;
    }

    /* renamed from: c */
    public static EnumC6229al m2905c(EnumC6236ar arVar) {
        switch (arVar) {
            case ASSEMBLE_PUSH_HUAWEI:
                return EnumC6229al.UPLOAD_HUAWEI_TOKEN;
            case ASSEMBLE_PUSH_FCM:
                return EnumC6229al.UPLOAD_FCM_TOKEN;
            case ASSEMBLE_PUSH_COS:
                return EnumC6229al.UPLOAD_COS_TOKEN;
            case ASSEMBLE_PUSH_FTOS:
                return EnumC6229al.UPLOAD_FTOS_TOKEN;
            default:
                return null;
        }
    }
}
