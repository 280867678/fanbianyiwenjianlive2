package com.flurry.sdk;

import android.content.Context;

/* renamed from: com.flurry.sdk.cq */
/* loaded from: classes.dex */
public final class C1137cq {
    /* renamed from: a */
    public static AbstractRunnableC1136cp m19635a(Context context, String str) {
        if (str.startsWith("http://") || str.startsWith("https://")) {
            return new C1133cm(str);
        }
        return new C1134cn(context, str);
    }
}
