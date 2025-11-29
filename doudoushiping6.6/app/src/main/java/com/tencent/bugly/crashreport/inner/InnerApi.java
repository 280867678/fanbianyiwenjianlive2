package com.tencent.bugly.crashreport.inner;

import com.tencent.bugly.crashreport.crash.C12234d;
import com.tencent.bugly.proguard.C12296x;
import java.util.Map;

/* loaded from: classes5.dex */
public class InnerApi {
    public static void postU3dCrashAsync(String str, String str2, String str3) {
        if (str == null || str2 == null || str3 == null) {
            C12296x.m30569e("post u3d fail args null", new Object[0]);
        }
        C12296x.m30576a("post u3d crash %s %s", str, str2);
        C12234d.m30823a(Thread.currentThread(), 4, str, str2, str3, null);
    }

    public static void postCocos2dxCrashAsync(int i, String str, String str2, String str3) {
        if (str == null || str2 == null || str3 == null) {
            C12296x.m30569e("post cocos2d-x fail args null", new Object[0]);
        } else if (i == 5 || i == 6) {
            C12296x.m30576a("post cocos2d-x crash %s %s", str, str2);
            C12234d.m30823a(Thread.currentThread(), i, str, str2, str3, null);
        } else {
            C12296x.m30569e("post cocos2d-x fail category illeagle: %d", Integer.valueOf(i));
        }
    }

    public static void postH5CrashAsync(Thread thread, String str, String str2, String str3, Map<String, String> map) {
        if (str == null || str2 == null || str3 == null) {
            C12296x.m30569e("post h5 fail args null", new Object[0]);
            return;
        }
        C12296x.m30576a("post h5 crash %s %s", str, str2);
        C12234d.m30823a(thread, 8, str, str2, str3, map);
    }
}
