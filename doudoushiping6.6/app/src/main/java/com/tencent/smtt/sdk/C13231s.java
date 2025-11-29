package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.export.external.DexLoader;

/* renamed from: com.tencent.smtt.sdk.s */
/* loaded from: classes5.dex */
class C13231s {

    /* renamed from: a */
    private DexLoader f46284a;

    public C13231s(DexLoader dexLoader) {
        this.f46284a = null;
        this.f46284a = dexLoader;
    }

    /* renamed from: a */
    public String m26833a(Context context) {
        Object newInstance;
        Object invokeMethod;
        DexLoader dexLoader = this.f46284a;
        return (dexLoader == null || (newInstance = dexLoader.newInstance("com.tencent.tbs.utils.TbsVideoUtilsProxy", new Class[0], new Object[0])) == null || (invokeMethod = this.f46284a.invokeMethod(newInstance, "com.tencent.tbs.utils.TbsVideoUtilsProxy", "getCurWDPDecodeType", new Class[]{Context.class}, context)) == null) ? "" : String.valueOf(invokeMethod);
    }

    /* renamed from: a */
    public void m26832a(Context context, String str) {
        Object newInstance;
        DexLoader dexLoader = this.f46284a;
        if (dexLoader != null && (newInstance = dexLoader.newInstance("com.tencent.tbs.utils.TbsVideoUtilsProxy", new Class[0], new Object[0])) != null) {
            this.f46284a.invokeMethod(newInstance, "com.tencent.tbs.utils.TbsVideoUtilsProxy", "deleteVideoCache", new Class[]{Context.class, String.class}, context, str);
        }
    }
}
