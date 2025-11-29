package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.export.external.DexLoader;

/* renamed from: com.tencent.smtt.sdk.s */
class C4692s {

    /* renamed from: a */
    private DexLoader f2577a = null;

    public C4692s(DexLoader dexLoader) {
        this.f2577a = dexLoader;
    }

    /* renamed from: a */
    public String mo52431a(Context context) {
        Object newInstance;
        Object invokeMethod;
        DexLoader dexLoader = this.f2577a;
        return (dexLoader == null || (newInstance = dexLoader.newInstance("com.tencent.tbs.utils.TbsVideoUtilsProxy", new Class[0], new Object[0])) == null || (invokeMethod = this.f2577a.invokeMethod(newInstance, "com.tencent.tbs.utils.TbsVideoUtilsProxy", "getCurWDPDecodeType", new Class[]{Context.class}, new Object[]{context})) == null) ? "" : String.valueOf(invokeMethod);
    }

    /* renamed from: a */
    public void mo52432a(Context context, String str) {
        Object newInstance;
        DexLoader dexLoader = this.f2577a;
        if (dexLoader != null && (newInstance = dexLoader.newInstance("com.tencent.tbs.utils.TbsVideoUtilsProxy", new Class[0], new Object[0])) != null) {
            this.f2577a.invokeMethod(newInstance, "com.tencent.tbs.utils.TbsVideoUtilsProxy", "deleteVideoCache", new Class[]{Context.class, String.class}, context, str);
        }
    }
}
