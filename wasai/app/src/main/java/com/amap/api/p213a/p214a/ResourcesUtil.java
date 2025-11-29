package com.amap.api.p213a.p214a;

import android.content.Context;
import android.content.res.AssetManager;
import java.io.File;

/* renamed from: com.amap.api.a.a.eh */
/* loaded from: classes.dex */
public class ResourcesUtil {

    /* renamed from: a */
    private static boolean f9437a = new File("/system/framework/amap.jar").exists();

    /* renamed from: a */
    public static AssetManager m15467a(Context context) {
        if (context == null) {
            return null;
        }
        AssetManager assets = context.getAssets();
        if (f9437a) {
            try {
                assets.getClass().getDeclaredMethod("addAssetPath", String.class).invoke(assets, "/system/framework/amap.jar");
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "ResourcesUtil", "getSelfAssets");
            }
        }
        return assets;
    }

    /* renamed from: a */
    public static int m15466a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
