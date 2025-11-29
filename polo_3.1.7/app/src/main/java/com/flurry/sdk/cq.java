package com.flurry.sdk;

import android.content.Context;

/* loaded from: classes.dex */
public final class cq {
    public static cp a(Context context, String str) {
        if (str.startsWith("http://") || str.startsWith("https://")) {
            return new cm(str);
        }
        return new cn(context, str);
    }
}
