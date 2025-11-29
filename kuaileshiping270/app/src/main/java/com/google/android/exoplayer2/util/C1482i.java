package com.google.android.exoplayer2.util;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* renamed from: com.google.android.exoplayer2.util.i */
/* loaded from: classes3.dex */
public final class C1482i {
    public static final void OooO00o(Context context, String str) {
        C1907tw.OooO0o0(context, "$this$openBrowser");
        C1907tw.OooO0o0(str, "url");
        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
    }
}
