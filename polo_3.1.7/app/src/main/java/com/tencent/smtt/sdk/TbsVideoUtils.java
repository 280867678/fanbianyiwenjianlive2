package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.export.external.DexLoader;

/* loaded from: classes2.dex */
public class TbsVideoUtils {

    /* renamed from: a  reason: collision with root package name */
    public static s f6930a;

    public static void a(Context context) {
        synchronized (TbsVideoUtils.class) {
            if (f6930a == null) {
                f.a(true).a(context, false, false);
                u a2 = f.a(true).a();
                DexLoader dexLoader = null;
                if (a2 != null) {
                    dexLoader = a2.b();
                }
                if (dexLoader != null) {
                    f6930a = new s(dexLoader);
                }
            }
        }
    }

    public static void deleteVideoCache(Context context, String str) {
        a(context);
        s sVar = f6930a;
        if (sVar != null) {
            sVar.a(context, str);
        }
    }

    public static String getCurWDPDecodeType(Context context) {
        a(context);
        s sVar = f6930a;
        return sVar != null ? sVar.a(context) : "";
    }
}
