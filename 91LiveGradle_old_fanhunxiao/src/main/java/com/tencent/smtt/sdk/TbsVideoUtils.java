package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.export.external.DexLoader;

public class TbsVideoUtils {

    /* renamed from: a */
    private static C4692s f2332a;

    /* renamed from: a */
    private static void m2440a(Context context) {
        synchronized (TbsVideoUtils.class) {
            if (f2332a == null) {
                C4660f.m2539a(true).mo52303a(context, false, false);
                C4699u a = C4660f.m2539a(true).mo52302a();
                DexLoader dexLoader = null;
                if (a != null) {
                    dexLoader = a.mo52445b();
                }
                if (dexLoader != null) {
                    f2332a = new C4692s(dexLoader);
                }
            }
        }
    }

    public static void deleteVideoCache(Context context, String str) {
        m2440a(context);
        C4692s sVar = f2332a;
        if (sVar != null) {
            sVar.mo52432a(context, str);
        }
    }

    public static String getCurWDPDecodeType(Context context) {
        m2440a(context);
        C4692s sVar = f2332a;
        return sVar != null ? sVar.mo52431a(context) : "";
    }
}
