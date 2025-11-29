package com.google.android.gms.measurement.module;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.RequiresPermission;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.internal.measurement.zzv;
import com.google.android.gms.measurement.internal.C3622fb;
import com.google.android.gms.measurement.internal.C3648ga;
import com.google.android.gms.measurement.internal.C3649gb;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@ShowFirstParty
/* loaded from: classes.dex */
public class Analytics {
    @ShowFirstParty
    @KeepForSdk

    /* renamed from: a */
    public static final String f21553a = "crash";
    @ShowFirstParty
    @KeepForSdk

    /* renamed from: b */
    public static final String f21554b = "fcm";
    @ShowFirstParty
    @KeepForSdk

    /* renamed from: c */
    public static final String f21555c = "fiam";

    /* renamed from: d */
    private static volatile Analytics f21556d;

    /* renamed from: e */
    private final C3622fb f21557e;

    /* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
    @ShowFirstParty
    @KeepForSdk
    /* renamed from: com.google.android.gms.measurement.module.Analytics$a */
    /* loaded from: classes.dex */
    public static final class C3781a extends C3649gb {
        @ShowFirstParty
        @KeepForSdk

        /* renamed from: a */
        public static final String f21558a = "_ae";
        @ShowFirstParty
        @KeepForSdk

        /* renamed from: b */
        public static final String f21559b = "_ar";

        private C3781a() {
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
    @ShowFirstParty
    @KeepForSdk
    /* renamed from: com.google.android.gms.measurement.module.Analytics$b */
    /* loaded from: classes.dex */
    public static final class C3782b extends C3648ga {
        @ShowFirstParty
        @KeepForSdk

        /* renamed from: a */
        public static final String f21560a = "fatal";
        @ShowFirstParty
        @KeepForSdk

        /* renamed from: b */
        public static final String f21561b = "timestamp";
        @ShowFirstParty
        @KeepForSdk

        /* renamed from: c */
        public static final String f21562c = "type";

        private C3782b() {
        }
    }

    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE", "android.permission.WAKE_LOCK"})
    @ShowFirstParty
    @Keep
    public static Analytics getInstance(Context context) {
        if (f21556d == null) {
            synchronized (Analytics.class) {
                if (f21556d == null) {
                    f21556d = new Analytics(C3622fb.m16338a(context, (zzv) null));
                }
            }
        }
        return f21556d;
    }

    private Analytics(C3622fb fbVar) {
        C2793aa.m19050a(fbVar);
        this.f21557e = fbVar;
    }
}
