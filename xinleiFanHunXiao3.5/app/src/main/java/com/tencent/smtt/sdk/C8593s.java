package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.export.external.DexLoader;

/* renamed from: com.tencent.smtt.sdk.s */
/* loaded from: classes9.dex */
class C8593s {

    /* renamed from: a */
    private DexLoader f3827a;

    public C8593s(DexLoader dexLoader) {
        this.f3827a = null;
        this.f3827a = dexLoader;
    }

    /* renamed from: a */
    public String m632a(Context context) {
        Object newInstance;
        Object invokeMethod;
        DexLoader dexLoader = this.f3827a;
        return (dexLoader == null || (newInstance = dexLoader.newInstance("com.tencent.tbs.utils.TbsVideoUtilsProxy", new Class[0], new Object[0])) == null || (invokeMethod = this.f3827a.invokeMethod(newInstance, "com.tencent.tbs.utils.TbsVideoUtilsProxy", "getCurWDPDecodeType", new Class[]{Context.class}, context)) == null) ? "" : String.valueOf(invokeMethod);
    }

    /* renamed from: a */
    public void m631a(Context context, String str) {
        Object newInstance;
        DexLoader dexLoader = this.f3827a;
        if (dexLoader != null && (newInstance = dexLoader.newInstance("com.tencent.tbs.utils.TbsVideoUtilsProxy", new Class[0], new Object[0])) != null) {
            this.f3827a.invokeMethod(newInstance, "com.tencent.tbs.utils.TbsVideoUtilsProxy", "deleteVideoCache", new Class[]{Context.class, String.class}, context, str);
        }
    }
}
