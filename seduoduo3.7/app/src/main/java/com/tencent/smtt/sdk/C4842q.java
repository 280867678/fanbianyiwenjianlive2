package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.export.external.DexLoader;

/* renamed from: com.tencent.smtt.sdk.q */
/* loaded from: classes2.dex */
public class C4842q {

    /* renamed from: a */
    public DexLoader f33594a;

    public C4842q(DexLoader dexLoader) {
        this.f33594a = null;
        this.f33594a = dexLoader;
    }

    /* renamed from: a */
    public String m7849a(Context context) {
        Object newInstance;
        Object invokeMethod;
        DexLoader dexLoader = this.f33594a;
        return (dexLoader == null || (newInstance = dexLoader.newInstance("com.tencent.tbs.utils.TbsVideoUtilsProxy", new Class[0], new Object[0])) == null || (invokeMethod = this.f33594a.invokeMethod(newInstance, "com.tencent.tbs.utils.TbsVideoUtilsProxy", "getCurWDPDecodeType", new Class[]{Context.class}, context)) == null) ? "" : String.valueOf(invokeMethod);
    }

    /* renamed from: a */
    public void m7848a(Context context, String str) {
        Object newInstance;
        DexLoader dexLoader = this.f33594a;
        if (dexLoader != null && (newInstance = dexLoader.newInstance("com.tencent.tbs.utils.TbsVideoUtilsProxy", new Class[0], new Object[0])) != null) {
            this.f33594a.invokeMethod(newInstance, "com.tencent.tbs.utils.TbsVideoUtilsProxy", "deleteVideoCache", new Class[]{Context.class, String.class}, context, str);
        }
    }
}
