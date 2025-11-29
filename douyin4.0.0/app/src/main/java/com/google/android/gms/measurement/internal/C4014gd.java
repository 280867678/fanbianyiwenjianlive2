package com.google.android.gms.measurement.internal;

import com.google.android.gms.measurement.AppMeasurement;
import com.liulishuo.filedownloader.model.FileDownloadModel;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gd */
/* loaded from: classes.dex */
public class C4014gd {

    /* renamed from: b */
    public static final String[] f23069b = {"firebase_last_notification", "first_open_time", "first_visit_time", "last_deep_link_referrer", "user_id", "first_open_after_install", "lifetime_user_engagement", "session_user_engagement", "non_personalized_ads", "ga_session_number", "ga_session_id", "last_gclid", "session_number", "session_id"};

    /* renamed from: c */
    public static final String[] f23070c = {AppMeasurement.C3837e.f22643a, "_fot", "_fvt", "_ldl", FileDownloadModel.f27541c, "_fi", "_lte", "_se", "_npa", "_sno", "_sid", "_lgclid", "_sno", "_sid"};

    /* renamed from: a */
    public static String m18789a(String str) {
        return C4048hk.m18719a(str, f23069b, f23070c);
    }
}
