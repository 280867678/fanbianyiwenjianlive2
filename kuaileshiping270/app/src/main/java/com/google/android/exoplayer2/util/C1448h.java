package com.google.android.exoplayer2.util;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;

/* renamed from: com.google.android.exoplayer2.util.h */
/* loaded from: classes3.dex */
public final class C1448h {
    public static final int OooO00o(Context context, int i) {
        C1907tw.OooO0o0(context, "$this$dp2px");
        Resources resources = context.getResources();
        C1907tw.OooO0Oo(resources, "resources");
        return (int) ((i * resources.getDisplayMetrics().density) + 0.5f);
    }

    public static final int OooO0O0(View view, int i) {
        C1907tw.OooO0o0(view, "$this$dp2px");
        Resources resources = view.getResources();
        C1907tw.OooO0Oo(resources, "resources");
        return (int) ((i * resources.getDisplayMetrics().density) + 0.5f);
    }

    public static final int OooO0OO(Context context) {
        C1907tw.OooO0o0(context, "$this$screenWidthPx");
        Resources resources = context.getResources();
        C1907tw.OooO0Oo(resources, "resources");
        return resources.getDisplayMetrics().widthPixels;
    }
}
