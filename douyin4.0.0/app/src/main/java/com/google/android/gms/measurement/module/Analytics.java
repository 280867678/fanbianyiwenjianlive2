package com.google.android.gms.measurement.module;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.RequiresPermission;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.internal.measurement.zzv;
import com.google.android.gms.measurement.internal.C3985fb;
import com.google.android.gms.measurement.internal.C4011ga;
import com.google.android.gms.measurement.internal.C4012gb;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@ShowFirstParty
/* loaded from: classes.dex */
public class Analytics {
    @ShowFirstParty
    @KeepForSdk

    /* renamed from: a */
    public static final String f23579a = "crash";
    @ShowFirstParty
    @KeepForSdk

    /* renamed from: b */
    public static final String f23580b = "fcm";
    @ShowFirstParty
    @KeepForSdk

    /* renamed from: c */
    public static final String f23581c = "fiam";

    /* renamed from: d */
    private static volatile Analytics f23582d;

    /* renamed from: e */
    private final C3985fb f23583e;

    /* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
    @ShowFirstParty
    @KeepForSdk
    /* renamed from: com.google.android.gms.measurement.module.Analytics$a */
    /* loaded from: classes.dex */
    public static final class C4144a extends C4012gb {
        @ShowFirstParty
        @KeepForSdk

        /* renamed from: a */
        public static final String f23584a = "_ae";
        @ShowFirstParty
        @KeepForSdk

        /* renamed from: b */
        public static final String f23585b = "_ar";

        private C4144a() {
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
    @ShowFirstParty
    @KeepForSdk
    /* renamed from: com.google.android.gms.measurement.module.Analytics$b */
    /* loaded from: classes.dex */
    public static final class C4145b extends C4011ga {
        @ShowFirstParty
        @KeepForSdk

        /* renamed from: a */
        public static final String f23586a = "fatal";
        @ShowFirstParty
        @KeepForSdk

        /* renamed from: b */
        public static final String f23587b = "timestamp";
        @ShowFirstParty
        @KeepForSdk

        /* renamed from: c */
        public static final String f23588c = "type";

        private C4145b() {
        }
    }

    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE", "android.permission.WAKE_LOCK"})
    @ShowFirstParty
    @Keep
    public static Analytics getInstance(Context context) {
        if (f23582d == null) {
            synchronized (Analytics.class) {
                if (f23582d == null) {
                    f23582d = new Analytics(C3985fb.m18923a(context, (zzv) null));
                }
            }
        }
        return f23582d;
    }

    private Analytics(C3985fb fbVar) {
        C3156aa.m21635a(fbVar);
        this.f23583e = fbVar;
    }
}
