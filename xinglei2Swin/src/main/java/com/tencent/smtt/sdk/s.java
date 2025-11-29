package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.export.external.DexLoader;

class s {
    private DexLoader a = null;

    public s(DexLoader dexLoader) {
        this.a = dexLoader;
    }

    public String a(Context context) {
        DexLoader dexLoader = this.a;
        if (dexLoader != null) {
            Object newInstance = dexLoader.newInstance("com.tencent.tbs.utils.TbsVideoUtilsProxy", new Class[0], new Object[0]);
            if (newInstance != null) {
                Object invokeMethod = this.a.invokeMethod(newInstance, "com.tencent.tbs.utils.TbsVideoUtilsProxy", "getCurWDPDecodeType", new Class[]{Context.class}, context);
                if (invokeMethod != null) {
                    return String.valueOf(invokeMethod);
                }
            }
        }
        return "";
    }

    public void a(Context context, String str) {
        DexLoader dexLoader = this.a;
        if (dexLoader != null) {
            Object newInstance = dexLoader.newInstance("com.tencent.tbs.utils.TbsVideoUtilsProxy", new Class[0], new Object[0]);
            if (newInstance != null) {
                this.a.invokeMethod(newInstance, "com.tencent.tbs.utils.TbsVideoUtilsProxy", "deleteVideoCache", new Class[]{Context.class, String.class}, context, str);
            }
        }
    }
}
