package com.google.android.gms.measurement.module;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.measurement.internal.zzgb;
import com.google.android.gms.measurement.internal.zzgy;
import com.google.android.gms.measurement.internal.zzhb;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
@ShowFirstParty
/* loaded from: classes.dex */
public class Analytics {

    /* renamed from: a */
    public static volatile Analytics f22036a;

    /* renamed from: b */
    public final zzgb f22037b;

    /* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
    @ShowFirstParty
    @KeepForSdk
    /* loaded from: classes.dex */
    public static final class Event extends zzgy {
    }

    /* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
    @ShowFirstParty
    @KeepForSdk
    /* loaded from: classes.dex */
    public static final class Param extends zzhb {
    }

    public Analytics(zzgb zzgbVar) {
        Preconditions.m24858a(zzgbVar);
        this.f22037b = zzgbVar;
    }

    @ShowFirstParty
    @Keep
    public static Analytics getInstance(Context context) {
        if (f22036a == null) {
            synchronized (Analytics.class) {
                if (f22036a == null) {
                    f22036a = new Analytics(zzgb.m22400a(context, null, null));
                }
            }
        }
        return f22036a;
    }
}
