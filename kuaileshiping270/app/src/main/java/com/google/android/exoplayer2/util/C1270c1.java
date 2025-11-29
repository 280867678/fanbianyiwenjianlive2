package com.google.android.exoplayer2.util;

import android.app.Application;
import android.text.TextUtils;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;

/* renamed from: com.google.android.exoplayer2.util.c1 */
/* loaded from: classes3.dex */
public final class C1270c1 {
    public static final C1270c1 OooO00o = new C1270c1();

    public final boolean OooO00o(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        C1907tw.OooO0o0(activityLifecycleCallbacks, WebvttCueParser.TAG_ITALIC);
        String property = System.getProperty("http.proxyHost");
        String property2 = System.getProperty("http.proxyPort");
        if (property2 == null) {
            property2 = "-1";
        }
        return !TextUtils.isEmpty(property) && Integer.parseInt(property2) != -1;
    }
}
