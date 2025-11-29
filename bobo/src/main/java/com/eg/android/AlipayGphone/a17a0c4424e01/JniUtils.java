package com.eg.android.AlipayGphone.a17a0c4424e01;

import android.content.Context;

public class JniUtils {
    private static volatile JniUtils singleton;

    public native String signParam(Context context, String str);

    static {
        System.loadLibrary("signParam");
    }

    private JniUtils() {
    }

    public static JniUtils getInstance() {
        if (singleton == null) {
            synchronized (JniUtils.class) {
                if (singleton == null) {
                    singleton = new JniUtils();
                }
            }
        }
        return singleton;
    }
}
