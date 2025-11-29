package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.export.external.DexLoader;

/* loaded from: classes2.dex */
public class TbsVideoUtils {

    /* renamed from: a */
    public static C3755s f10987a;

    /* renamed from: a */
    public static void m11864a(Context context) {
        synchronized (TbsVideoUtils.class) {
            if (f10987a == null) {
                C3723f.m11762a(true).m11764a(context, false, false);
                C3762u a = C3723f.m11762a(true).m11766a();
                DexLoader dexLoader = null;
                if (a != null) {
                    dexLoader = a.m11534b();
                }
                if (dexLoader != null) {
                    f10987a = new C3755s(dexLoader);
                }
            }
        }
    }

    public static void deleteVideoCache(Context context, String str) {
        m11864a(context);
        C3755s sVar = f10987a;
        if (sVar != null) {
            sVar.m11571a(context, str);
        }
    }

    public static String getCurWDPDecodeType(Context context) {
        m11864a(context);
        C3755s sVar = f10987a;
        return sVar != null ? sVar.m11572a(context) : "";
    }
}
