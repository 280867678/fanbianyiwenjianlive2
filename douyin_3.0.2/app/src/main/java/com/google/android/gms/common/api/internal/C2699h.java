package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.gms.common.C2544R;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.internal.C2801af;
import com.google.android.gms.common.internal.C2847bk;
import com.google.android.gms.common.util.VisibleForTesting;
import javax.annotation.concurrent.GuardedBy;

@KeepForSdk
@Deprecated
/* renamed from: com.google.android.gms.common.api.internal.h */
/* loaded from: classes.dex */
public final class C2699h {

    /* renamed from: a */
    private static final Object f19216a = new Object();
    @GuardedBy("sLock")

    /* renamed from: b */
    private static C2699h f19217b;

    /* renamed from: c */
    private final String f19218c;

    /* renamed from: d */
    private final Status f19219d;

    /* renamed from: e */
    private final boolean f19220e;

    /* renamed from: f */
    private final boolean f19221f;

    @VisibleForTesting
    @KeepForSdk
    C2699h(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("google_app_measurement_enable", "integer", resources.getResourcePackageName(C2544R.string.common_google_play_services_unknown_issue));
        boolean z = true;
        if (identifier != 0) {
            z = resources.getInteger(identifier) == 0 ? false : z;
            this.f19221f = !z;
        } else {
            this.f19221f = false;
        }
        this.f19220e = z;
        String a = C2847bk.m19002a(context);
        a = a == null ? new C2801af(context).m19034a("google_app_id") : a;
        if (TextUtils.isEmpty(a)) {
            this.f19219d = new Status(10, "Missing google app id value from from string resources with name google_app_id.");
            this.f19218c = null;
            return;
        }
        this.f19218c = a;
        this.f19219d = Status.f18813a;
    }

    @VisibleForTesting
    @KeepForSdk
    C2699h(String str, boolean z) {
        this.f19218c = str;
        this.f19219d = Status.f18813a;
        this.f19220e = z;
        this.f19221f = !z;
    }

    @KeepForSdk
    /* renamed from: a */
    public static Status m19417a(Context context, String str, boolean z) {
        C2793aa.m19049a(context, "Context must not be null.");
        C2793aa.m19047a(str, (Object) "App ID must be nonempty.");
        synchronized (f19216a) {
            if (f19217b != null) {
                return f19217b.m19416a(str);
            }
            C2699h hVar = new C2699h(str, z);
            f19217b = hVar;
            return hVar.f19219d;
        }
    }

    @VisibleForTesting
    @KeepForSdk
    /* renamed from: a */
    final Status m19416a(String str) {
        String str2 = this.f19218c;
        if (str2 == null || str2.equals(str)) {
            return Status.f18813a;
        }
        String str3 = this.f19218c;
        StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 97);
        sb.append("Initialize was called with two different Google App IDs.  Only the first app ID will be used: '");
        sb.append(str3);
        sb.append("'.");
        return new Status(10, sb.toString());
    }

    @KeepForSdk
    /* renamed from: a */
    public static Status m19418a(Context context) {
        Status status;
        C2793aa.m19049a(context, "Context must not be null.");
        synchronized (f19216a) {
            if (f19217b == null) {
                f19217b = new C2699h(context);
            }
            status = f19217b.f19219d;
        }
        return status;
    }

    @KeepForSdk
    /* renamed from: a */
    public static String m19419a() {
        return m19414b("getGoogleAppId").f19218c;
    }

    @KeepForSdk
    /* renamed from: b */
    public static boolean m19415b() {
        C2699h b = m19414b("isMeasurementEnabled");
        return b.f19219d.m19865d() && b.f19220e;
    }

    @KeepForSdk
    /* renamed from: c */
    public static boolean m19413c() {
        return m19414b("isMeasurementExplicitlyDisabled").f19221f;
    }

    @VisibleForTesting
    @KeepForSdk
    /* renamed from: d */
    static void m19412d() {
        synchronized (f19216a) {
            f19217b = null;
        }
    }

    @KeepForSdk
    /* renamed from: b */
    private static C2699h m19414b(String str) {
        C2699h hVar;
        synchronized (f19216a) {
            if (f19217b != null) {
                hVar = f19217b;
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
}
