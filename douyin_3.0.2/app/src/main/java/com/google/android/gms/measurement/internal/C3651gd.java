package com.google.android.gms.measurement.internal;

import com.google.android.gms.measurement.AppMeasurement;
import com.liulishuo.filedownloader.model.FileDownloadModel;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gd */
/* loaded from: classes.dex */
public class C3651gd {

    /* renamed from: b */
    public static final String[] f21043b = {"firebase_last_notification", "first_open_time", "first_visit_time", "last_deep_link_referrer", "user_id", "first_open_after_install", "lifetime_user_engagement", "session_user_engagement", "non_personalized_ads", "ga_session_number", "ga_session_id", "last_gclid", "session_number", "session_id"};

    /* renamed from: c */
    public static final String[] f21044c = {AppMeasurement.C3474e.f20617a, "_fot", "_fvt", "_ldl", FileDownloadModel.f25357c, "_fi", "_lte", "_se", "_npa", "_sno", "_sid", "_lgclid", "_sno", "_sid"};

    /* renamed from: a */
    public static String m16204a(String str) {
        return C3685hk.m16134a(str, f21043b, f21044c);
    }
}
