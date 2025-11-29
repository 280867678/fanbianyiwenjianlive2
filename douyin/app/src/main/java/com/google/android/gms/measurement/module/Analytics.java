package com.google.android.gms.measurement.module;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.RequiresPermission;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.internal.measurement.zzv;
import com.google.android.gms.measurement.internal.a6;
import com.google.android.gms.measurement.internal.b5;
import com.google.android.gms.measurement.internal.b6;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@ShowFirstParty
/* loaded from: classes.dex */
public class Analytics {
    @ShowFirstParty
    @KeepForSdk

    /* renamed from: b  reason: collision with root package name */
    public static final String f6700b = "crash";
    @ShowFirstParty
    @KeepForSdk

    /* renamed from: c  reason: collision with root package name */
    public static final String f6701c = "fcm";
    @ShowFirstParty
    @KeepForSdk

    /* renamed from: d  reason: collision with root package name */
    public static final String f6702d = "fiam";
    private static volatile Analytics e;

    /* renamed from: a  reason: collision with root package name */
    private final b5 f6703a;

    /* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
    @ShowFirstParty
    @KeepForSdk
    /* loaded from: classes.dex */
    public static final class a extends b6 {
        @ShowFirstParty
        @KeepForSdk

        /* renamed from: c  reason: collision with root package name */
        public static final String f6704c = "_ae";
        @ShowFirstParty
        @KeepForSdk

        /* renamed from: d  reason: collision with root package name */
        public static final String f6705d = "_ar";

        private a() {
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
    @ShowFirstParty
    @KeepForSdk
    /* loaded from: classes.dex */
    public static final class b extends a6 {
        @ShowFirstParty
        @KeepForSdk

        /* renamed from: c  reason: collision with root package name */
        public static final String f6706c = "fatal";
        @ShowFirstParty
        @KeepForSdk

        /* renamed from: d  reason: collision with root package name */
        public static final String f6707d = "timestamp";
        @ShowFirstParty
        @KeepForSdk
        public static final String e = "type";

        private b() {
        }
    }

    private Analytics(b5 b5Var) {
        a0.a(b5Var);
        this.f6703a = b5Var;
    }

    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE", "android.permission.WAKE_LOCK"})
    @ShowFirstParty
    @Keep
    public static Analytics getInstance(Context context) {
        if (e == null) {
            synchronized (Analytics.class) {
                if (e == null) {
                    e = new Analytics(b5.a(context, (zzv) null));
                }
            }
        }
        return e;
    }
}
