package com.aliyun.private_service;

import android.content.Context;
import com.aliyun.utils.NativeLoader;

/* loaded from: classes3.dex */
public class PrivateService {
    static {
        NativeLoader.loadPlayer();
    }

    @Deprecated
    public static void initService(Context context, String str) {
        if (context != null) {
            nInitService(context.getApplicationContext(), str);
        }
    }

    public static native void nInitService(Object obj, String str);

    public static native void nInitService(Object obj, byte[] bArr);

    public static void initService(Context context, byte[] bArr) {
        if (context != null) {
            nInitService(context.getApplicationContext(), bArr);
        }
    }
}
