package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.export.external.DexLoader;

/* loaded from: classes4.dex */
public class TbsVideoUtils {

    /* renamed from: a */
    public static C2644t f1552a;

    /* renamed from: a */
    public static void m775a(Context context) {
        synchronized (TbsVideoUtils.class) {
            if (f1552a == null) {
                C2608g.m657a(true).m659a(context, false, false);
                C2659v a = C2608g.m657a(true).m661a();
                DexLoader dexLoader = null;
                if (a != null) {
                    dexLoader = a.m362b();
                }
                if (dexLoader != null) {
                    f1552a = new C2644t(dexLoader);
                }
            }
        }
    }

    public static void deleteVideoCache(Context context, String str) {
        m775a(context);
        C2644t tVar = f1552a;
        if (tVar != null) {
            tVar.m433a(context, str);
        }
    }

    public static String getCurWDPDecodeType(Context context) {
        m775a(context);
        C2644t tVar = f1552a;
        return tVar != null ? tVar.m434a(context) : "";
    }
}
