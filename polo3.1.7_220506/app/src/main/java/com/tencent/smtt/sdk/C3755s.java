package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.export.external.DexLoader;

/* renamed from: com.tencent.smtt.sdk.s */
/* loaded from: classes2.dex */
public class C3755s {

    /* renamed from: a */
    public DexLoader f11232a;

    public C3755s(DexLoader dexLoader) {
        this.f11232a = null;
        this.f11232a = dexLoader;
    }

    /* renamed from: a */
    public String m11572a(Context context) {
        Object newInstance;
        Object invokeMethod;
        DexLoader dexLoader = this.f11232a;
        return (dexLoader == null || (newInstance = dexLoader.newInstance("com.tencent.tbs.utils.TbsVideoUtilsProxy", new Class[0], new Object[0])) == null || (invokeMethod = this.f11232a.invokeMethod(newInstance, "com.tencent.tbs.utils.TbsVideoUtilsProxy", "getCurWDPDecodeType", new Class[]{Context.class}, context)) == null) ? "" : String.valueOf(invokeMethod);
    }

    /* renamed from: a */
    public void m11571a(Context context, String str) {
        Object newInstance;
        DexLoader dexLoader = this.f11232a;
        if (dexLoader != null && (newInstance = dexLoader.newInstance("com.tencent.tbs.utils.TbsVideoUtilsProxy", new Class[0], new Object[0])) != null) {
            this.f11232a.invokeMethod(newInstance, "com.tencent.tbs.utils.TbsVideoUtilsProxy", "deleteVideoCache", new Class[]{Context.class, String.class}, context, str);
        }
    }
}
