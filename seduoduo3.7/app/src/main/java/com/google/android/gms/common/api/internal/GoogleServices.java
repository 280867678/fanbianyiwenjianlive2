package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.gms.common.C3155R;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.StringResourceValueReader;
import com.google.android.gms.common.internal.zzp;
import com.google.android.gms.common.util.VisibleForTesting;

@KeepForSdk
@Deprecated
/* loaded from: classes.dex */
public final class GoogleServices {

    /* renamed from: a */
    public static final Object f19912a = new Object();

    /* renamed from: b */
    public static GoogleServices f19913b;

    /* renamed from: c */
    public final String f19914c;

    /* renamed from: d */
    public final Status f19915d;

    /* renamed from: e */
    public final boolean f19916e;

    /* renamed from: f */
    public final boolean f19917f;

    @VisibleForTesting
    @KeepForSdk
    public GoogleServices(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("google_app_measurement_enable", "integer", resources.getResourcePackageName(C3155R.string.common_google_play_services_unknown_issue));
        boolean z = true;
        if (identifier != 0) {
            z = resources.getInteger(identifier) == 0 ? false : z;
            this.f19917f = !z;
        } else {
            this.f19917f = false;
        }
        this.f19916e = z;
        String a = zzp.m24778a(context);
        a = a == null ? new StringResourceValueReader(context).m24847a("google_app_id") : a;
        if (TextUtils.isEmpty(a)) {
            this.f19915d = new Status(10, "Missing google app id value from from string resources with name google_app_id.");
            this.f19914c = null;
            return;
        }
        this.f19914c = a;
        this.f19915d = Status.f19895a;
    }

    @KeepForSdk
    /* renamed from: a */
    public static Status m24950a(Context context) {
        Status status;
        Preconditions.m24857a(context, "Context must not be null.");
        synchronized (f19912a) {
            if (f19913b == null) {
                f19913b = new GoogleServices(context);
            }
            status = f19913b.f19915d;
        }
        return status;
    }

    @KeepForSdk
    /* renamed from: b */
    public static boolean m24948b() {
        return m24949a("isMeasurementExplicitlyDisabled").f19917f;
    }

    @KeepForSdk
    /* renamed from: a */
    public static String m24951a() {
        return m24949a("getGoogleAppId").f19914c;
    }

    @KeepForSdk
    /* renamed from: a */
    public static GoogleServices m24949a(String str) {
        GoogleServices googleServices;
        synchronized (f19912a) {
            if (f19913b != null) {
                googleServices = f19913b;
            } else {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 34);
                sb.append("Initialize must be called before ");
                sb.append(str);
                sb.append(".");
                throw new IllegalStateException(sb.toString());
            }
        }
        return googleServices;
    }
}
