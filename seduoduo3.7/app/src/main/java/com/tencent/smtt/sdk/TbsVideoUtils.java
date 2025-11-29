package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.export.external.DexLoader;

/* loaded from: classes2.dex */
public class TbsVideoUtils {

    /* renamed from: a */
    public static C4842q f33402a;

    /* renamed from: a */
    public static void m8085a(Context context) {
        synchronized (TbsVideoUtils.class) {
            if (f33402a == null) {
                C4810d.m8036a(true).m8038a(context, false, false);
                C4844s a = C4810d.m8036a(true).m8040a();
                DexLoader dexLoader = null;
                if (a != null) {
                    dexLoader = a.m7836b();
                }
                if (dexLoader != null) {
                    f33402a = new C4842q(dexLoader);
                }
            }
        }
    }

    public static void deleteVideoCache(Context context, String str) {
        m8085a(context);
        C4842q qVar = f33402a;
        if (qVar != null) {
            qVar.m7848a(context, str);
        }
    }

    public static String getCurWDPDecodeType(Context context) {
        m8085a(context);
        C4842q qVar = f33402a;
        return qVar != null ? qVar.m7849a(context) : "";
    }
}
