package com.xiaomi.mipush.sdk;

import com.xiaomi.push.EnumC17027hk;
import java.util.HashMap;

/* renamed from: com.xiaomi.mipush.sdk.bd */
/* loaded from: classes3.dex */
public class C16723bd {

    /* renamed from: a */
    private static HashMap<EnumC16739e, C16724a> f52554a = new HashMap<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.mipush.sdk.bd$a */
    /* loaded from: classes3.dex */
    public static class C16724a {

        /* renamed from: a */
        public String f52555a;

        /* renamed from: b */
        public String f52556b;

        public C16724a(String str, String str2) {
            this.f52555a = str;
            this.f52556b = str2;
        }
    }

    static {
        m21702a(EnumC16739e.ASSEMBLE_PUSH_HUAWEI, new C16724a("com.xiaomi.assemble.control.HmsPushManager", "newInstance"));
        m21702a(EnumC16739e.ASSEMBLE_PUSH_FCM, new C16724a("com.xiaomi.assemble.control.FCMPushManager", "newInstance"));
        m21702a(EnumC16739e.ASSEMBLE_PUSH_COS, new C16724a("com.xiaomi.assemble.control.COSPushManager", "newInstance"));
        m21702a(EnumC16739e.ASSEMBLE_PUSH_FTOS, new C16724a("com.xiaomi.assemble.control.FTOSPushManager", "newInstance"));
    }

    /* renamed from: a */
    public static C16724a m21703a(EnumC16739e eVar) {
        return f52554a.get(eVar);
    }

    /* renamed from: a */
    private static void m21702a(EnumC16739e eVar, C16724a aVar) {
        if (aVar != null) {
            f52554a.put(eVar, aVar);
        }
    }

    /* renamed from: b */
    public static EnumC17027hk m21701b(EnumC16739e eVar) {
        return EnumC17027hk.AggregatePushSwitch;
    }

    /* renamed from: c */
    public static EnumC16711at m21700c(EnumC16739e eVar) {
        int i = C16725be.f52557a[eVar.ordinal()];
        if (i == 1) {
            return EnumC16711at.UPLOAD_HUAWEI_TOKEN;
        }
        if (i == 2) {
            return EnumC16711at.UPLOAD_FCM_TOKEN;
        }
        if (i == 3) {
            return EnumC16711at.UPLOAD_COS_TOKEN;
        }
        if (i != 4) {
            return null;
        }
        return EnumC16711at.UPLOAD_FTOS_TOKEN;
    }
}
