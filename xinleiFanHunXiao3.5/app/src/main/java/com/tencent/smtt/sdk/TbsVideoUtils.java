package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.export.external.DexLoader;

/* loaded from: classes9.dex */
public class TbsVideoUtils {

    /* renamed from: a */
    private static C8593s f3582a;

    /* renamed from: a */
    private static void m924a(Context context) {
        synchronized (TbsVideoUtils.class) {
            if (f3582a == null) {
                C8561f.m822a(true).m824a(context, false, false);
                C8600u a = C8561f.m822a(true).m826a();
                DexLoader dexLoader = null;
                if (a != null) {
                    dexLoader = a.m594b();
                }
                if (dexLoader != null) {
                    f3582a = new C8593s(dexLoader);
                }
            }
        }
    }

    public static void deleteVideoCache(Context context, String str) {
        m924a(context);
        C8593s sVar = f3582a;
        if (sVar != null) {
            sVar.m631a(context, str);
        }
    }

    public static String getCurWDPDecodeType(Context context) {
        m924a(context);
        C8593s sVar = f3582a;
        return sVar != null ? sVar.m632a(context) : "";
    }
}
