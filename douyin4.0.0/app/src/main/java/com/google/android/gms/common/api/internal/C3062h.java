package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.gms.common.C2907R;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.internal.C3164af;
import com.google.android.gms.common.internal.C3210bk;
import com.google.android.gms.common.util.VisibleForTesting;
import javax.annotation.concurrent.GuardedBy;

@KeepForSdk
@Deprecated
/* renamed from: com.google.android.gms.common.api.internal.h */
/* loaded from: classes.dex */
public final class C3062h {

    /* renamed from: a */
    private static final Object f21242a = new Object();
    @GuardedBy("sLock")

    /* renamed from: b */
    private static C3062h f21243b;

    /* renamed from: c */
    private final String f21244c;

    /* renamed from: d */
    private final Status f21245d;

    /* renamed from: e */
    private final boolean f21246e;

    /* renamed from: f */
    private final boolean f21247f;

    @VisibleForTesting
    @KeepForSdk
    C3062h(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("google_app_measurement_enable", "integer", resources.getResourcePackageName(C2907R.string.common_google_play_services_unknown_issue));
        boolean z = true;
        if (identifier != 0) {
            z = resources.getInteger(identifier) == 0 ? false : z;
            this.f21247f = !z;
        } else {
            this.f21247f = false;
        }
        this.f21246e = z;
        String a = C3210bk.m21587a(context);
        a = a == null ? new C3164af(context).m21619a("google_app_id") : a;
        if (TextUtils.isEmpty(a)) {
            this.f21245d = new Status(10, "Missing google app id value from from string resources with name google_app_id.");
            this.f21244c = null;
            return;
        }
        this.f21244c = a;
        this.f21245d = Status.f20839a;
    }

    @VisibleForTesting
    @KeepForSdk
    C3062h(String str, boolean z) {
        this.f21244c = str;
        this.f21245d = Status.f20839a;
        this.f21246e = z;
        this.f21247f = !z;
    }

    @KeepForSdk
    /* renamed from: a */
    public static Status m22002a(Context context, String str, boolean z) {
        C3156aa.m21634a(context, "Context must not be null.");
        C3156aa.m21632a(str, (Object) "App ID must be nonempty.");
        synchronized (f21242a) {
            if (f21243b != null) {
                return f21243b.m22001a(str);
            }
            C3062h hVar = new C3062h(str, z);
            f21243b = hVar;
            return hVar.f21245d;
        }
    }

    @VisibleForTesting
    @KeepForSdk
    /* renamed from: a */
    final Status m22001a(String str) {
        String str2 = this.f21244c;
        if (str2 == null || str2.equals(str)) {
            return Status.f20839a;
        }
        String str3 = this.f21244c;
        StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 97);
        sb.append("Initialize was called with two different Google App IDs.  Only the first app ID will be used: '");
        sb.append(str3);
        sb.append("'.");
        return new Status(10, sb.toString());
    }

    @KeepForSdk
    /* renamed from: a */
    public static Status m22003a(Context context) {
        Status status;
        C3156aa.m21634a(context, "Context must not be null.");
        synchronized (f21242a) {
            if (f21243b == null) {
                f21243b = new C3062h(context);
            }
            status = f21243b.f21245d;
        }
        return status;
    }

    @KeepForSdk
    /* renamed from: a */
    public static String m22004a() {
        return m21999b("getGoogleAppId").f21244c;
    }

    @KeepForSdk
    /* renamed from: b */
    public static boolean m22000b() {
        C3062h b = m21999b("isMeasurementEnabled");
        return b.f21245d.m22450d() && b.f21246e;
    }

    @KeepForSdk
    /* renamed from: c */
    public static boolean m21998c() {
        return m21999b("isMeasurementExplicitlyDisabled").f21247f;
    }

    @VisibleForTesting
    @KeepForSdk
    /* renamed from: d */
    static void m21997d() {
        synchronized (f21242a) {
            f21243b = null;
        }
    }

    @KeepForSdk
    /* renamed from: b */
    private static C3062h m21999b(String str) {
        C3062h hVar;
        synchronized (f21242a) {
            if (f21243b != null) {
                hVar = f21243b;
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
