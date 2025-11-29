package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.export.external.DexLoader;

/* loaded from: classes5.dex */
public class TbsVideoUtils {

    /* renamed from: a */
    private static C13231s f46039a;

    /* renamed from: a */
    private static void m27125a(Context context) {
        synchronized (TbsVideoUtils.class) {
            if (f46039a == null) {
                C13199f.m27023a(true).m27025a(context, false, false);
                C13238u a = C13199f.m27023a(true).m27027a();
                DexLoader dexLoader = null;
                if (a != null) {
                    dexLoader = a.m26795b();
                }
                if (dexLoader != null) {
                    f46039a = new C13231s(dexLoader);
                }
            }
        }
    }

    public static void deleteVideoCache(Context context, String str) {
        m27125a(context);
        C13231s sVar = f46039a;
        if (sVar != null) {
            sVar.m26832a(context, str);
        }
    }

    public static String getCurWDPDecodeType(Context context) {
        m27125a(context);
        C13231s sVar = f46039a;
        return sVar != null ? sVar.m26833a(context) : "";
    }
}
