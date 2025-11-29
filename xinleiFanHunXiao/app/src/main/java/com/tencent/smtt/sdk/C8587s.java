package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.export.external.DexLoader;

/* renamed from: com.tencent.smtt.sdk.s */
/* loaded from: classes12.dex */
class C8587s {

    /* renamed from: a */
    private DexLoader f3829a;

    public C8587s(DexLoader dexLoader) {
        this.f3829a = null;
        this.f3829a = dexLoader;
    }

    /* renamed from: a */
    public String m759a(Context context) {
        Object newInstance;
        Object invokeMethod;
        DexLoader dexLoader = this.f3829a;
        return (dexLoader == null || (newInstance = dexLoader.newInstance("com.tencent.tbs.utils.TbsVideoUtilsProxy", new Class[0], new Object[0])) == null || (invokeMethod = this.f3829a.invokeMethod(newInstance, "com.tencent.tbs.utils.TbsVideoUtilsProxy", "getCurWDPDecodeType", new Class[]{Context.class}, context)) == null) ? "" : String.valueOf(invokeMethod);
    }

    /* renamed from: a */
    public void m758a(Context context, String str) {
        Object newInstance;
        DexLoader dexLoader = this.f3829a;
        if (dexLoader != null && (newInstance = dexLoader.newInstance("com.tencent.tbs.utils.TbsVideoUtilsProxy", new Class[0], new Object[0])) != null) {
            this.f3829a.invokeMethod(newInstance, "com.tencent.tbs.utils.TbsVideoUtilsProxy", "deleteVideoCache", new Class[]{Context.class, String.class}, context, str);
        }
    }
}
