package com.kuaishou.weapon.p0;

import android.content.Context;
import java.io.File;

/* renamed from: com.kuaishou.weapon.p0.ﹶ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0223 {
    /* renamed from: ʻ  reason: contains not printable characters */
    public static boolean m2328(Context context) {
        if (!C0077.m1494(context, new String[]{C0077.f45})) {
            return false;
        }
        String[] strArr = {"/storage/emulated/0/DCIM/Camera/virtual.mp4", "/storage/emulated/0/DCIM/Camera1/virtual.mp4"};
        for (int i = 0; i < 2; i++) {
            if (new File(strArr[i]).exists()) {
                return true;
            }
        }
        return false;
    }
}
