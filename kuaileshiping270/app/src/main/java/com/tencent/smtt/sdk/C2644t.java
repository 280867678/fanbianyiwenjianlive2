package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.export.external.DexLoader;

/* renamed from: com.tencent.smtt.sdk.t */
/* loaded from: classes4.dex */
public class C2644t {

    /* renamed from: a */
    public DexLoader f1824a;

    public C2644t(DexLoader dexLoader) {
        this.f1824a = null;
        this.f1824a = dexLoader;
    }

    /* renamed from: a */
    public String m434a(Context context) {
        Object newInstance;
        Object invokeMethod;
        DexLoader dexLoader = this.f1824a;
        return (dexLoader == null || (newInstance = dexLoader.newInstance("com.tencent.tbs.utils.TbsVideoUtilsProxy", new Class[0], new Object[0])) == null || (invokeMethod = this.f1824a.invokeMethod(newInstance, "com.tencent.tbs.utils.TbsVideoUtilsProxy", "getCurWDPDecodeType", new Class[]{Context.class}, context)) == null) ? "" : String.valueOf(invokeMethod);
    }

    /* renamed from: a */
    public void m433a(Context context, String str) {
        Object newInstance;
        DexLoader dexLoader = this.f1824a;
        if (dexLoader != null && (newInstance = dexLoader.newInstance("com.tencent.tbs.utils.TbsVideoUtilsProxy", new Class[0], new Object[0])) != null) {
            this.f1824a.invokeMethod(newInstance, "com.tencent.tbs.utils.TbsVideoUtilsProxy", "deleteVideoCache", new Class[]{Context.class, String.class}, context, str);
        }
    }
}
