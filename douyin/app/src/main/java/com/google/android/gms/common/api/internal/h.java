package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.gms.common.R;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.internal.f0;
import com.google.android.gms.common.internal.m1;
import com.google.android.gms.common.util.VisibleForTesting;
import javax.annotation.concurrent.GuardedBy;

@KeepForSdk
@Deprecated
/* loaded from: classes.dex */
public final class h {
    private static final Object e = new Object();
    @GuardedBy("sLock")
    private static h f;

    /* renamed from: a  reason: collision with root package name */
    private final String f5820a;

    /* renamed from: b  reason: collision with root package name */
    private final Status f5821b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f5822c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f5823d;

    @VisibleForTesting
    @KeepForSdk
    h(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("google_app_measurement_enable", "integer", resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue));
        boolean z = true;
        if (identifier != 0) {
            z = resources.getInteger(identifier) == 0 ? false : z;
            this.f5823d = !z;
        } else {
            this.f5823d = false;
        }
        this.f5822c = z;
        String a2 = m1.a(context);
        a2 = a2 == null ? new f0(context).a("google_app_id") : a2;
        if (TextUtils.isEmpty(a2)) {
            this.f5821b = new Status(10, "Missing google app id value from from string resources with name google_app_id.");
            this.f5820a = null;
            return;
        }
        this.f5820a = a2;
        this.f5821b = Status.s0;
    }

    @KeepForSdk
    public static Status a(Context context, String str, boolean z) {
        a0.a(context, "Context must not be null.");
        a0.a(str, (Object) "App ID must be nonempty.");
        synchronized (e) {
            if (f != null) {
                return f.a(str);
            }
            h hVar = new h(str, z);
            f = hVar;
            return hVar.f5821b;
        }
    }

    @KeepForSdk
    public static String b() {
        return b("getGoogleAppId").f5820a;
    }

    @KeepForSdk
    public static boolean c() {
        h b2 = b("isMeasurementEnabled");
        return b2.f5821b.d0() && b2.f5822c;
    }

    @KeepForSdk
    public static boolean d() {
        return b("isMeasurementExplicitlyDisabled").f5823d;
    }

    @KeepForSdk
    private static h b(String str) {
        h hVar;
        synchronized (e) {
            if (f != null) {
                hVar = f;
            } else {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 34);
                sb.append("Initialize must be called before ");
                sb.append(str);
                sb.append(".");
                throw new IllegalStateException(sb.toString());
            }
        }
        return hVar;
    }

    @VisibleForTesting
    @KeepForSdk
    final Status a(String str) {
        String str2 = this.f5820a;
        if (str2 == null || str2.equals(str)) {
            return Status.s0;
        }
        String str3 = this.f5820a;
        StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 97);
        sb.append("Initialize was called with two different Google App IDs.  Only the first app ID will be used: '");
        sb.append(str3);
        sb.append("'.");
        return new Status(10, sb.toString());
    }

    @KeepForSdk
    public static Status a(Context context) {
        Status status;
        a0.a(context, "Context must not be null.");
        synchronized (e) {
            if (f == null) {
                f = new h(context);
            }
            status = f.f5821b;
        }
        return status;
    }

    @VisibleForTesting
    @KeepForSdk
    h(String str, boolean z) {
        this.f5820a = str;
        this.f5821b = Status.s0;
        this.f5822c = z;
        this.f5823d = !z;
    }

    @VisibleForTesting
    @KeepForSdk
    static void a() {
        synchronized (e) {
            f = null;
        }
    }
}
