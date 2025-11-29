package com.google.android.gms.measurement.internal;

import com.google.android.gms.measurement.AppMeasurement;
import com.liulishuo.filedownloader.model.FileDownloadModel;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public class d6 {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f6458a = {"firebase_last_notification", "first_open_time", "first_visit_time", "last_deep_link_referrer", "user_id", "first_open_after_install", "lifetime_user_engagement", "session_user_engagement", "non_personalized_ads", "ga_session_number", "ga_session_id", "last_gclid", "session_number", "session_id"};

    /* renamed from: b  reason: collision with root package name */
    public static final String[] f6459b = {AppMeasurement.e.f6405c, "_fot", "_fvt", "_ldl", FileDownloadModel.C0, "_fi", "_lte", "_se", "_npa", "_sno", "_sid", "_lgclid", "_sno", "_sid"};

    public static String a(String str) {
        return k7.a(str, f6458a, f6459b);
    }
}
