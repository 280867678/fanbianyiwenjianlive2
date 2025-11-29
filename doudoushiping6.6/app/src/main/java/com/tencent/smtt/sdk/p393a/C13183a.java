package com.tencent.smtt.sdk.p393a;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* renamed from: com.tencent.smtt.sdk.a.a */
/* loaded from: classes3.dex */
public class C13183a {
    /* renamed from: a */
    public static String m27083a(long j) {
        return String.format(Locale.getDefault(), "%d(%s)", Long.valueOf(j), new SimpleDateFormat("MM-dd HH:mm:ss.SSS", Locale.getDefault()).format(new Date(j)));
    }
}
