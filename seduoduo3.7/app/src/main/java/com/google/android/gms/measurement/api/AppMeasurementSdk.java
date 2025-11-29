package com.google.android.gms.measurement.api;

import android.os.Bundle;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.internal.measurement.zzag;
import com.google.android.gms.measurement.internal.zzhc;
import com.google.android.gms.measurement.internal.zzhd;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.5.0 */
@KeepForSdk
/* loaded from: classes.dex */
public class AppMeasurementSdk {

    /* renamed from: a */
    public final zzag f21051a;

    /* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.5.0 */
    @KeepForSdk
    /* loaded from: classes.dex */
    public static final class ConditionalUserProperty {
    }

    /* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.5.0 */
    @ShowFirstParty
    @KeepForSdk
    /* loaded from: classes.dex */
    public interface EventInterceptor extends zzhd {
    }

    /* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.5.0 */
    @ShowFirstParty
    @KeepForSdk
    /* loaded from: classes.dex */
    public interface OnEventListener extends zzhc {
    }

    public AppMeasurementSdk(zzag zzagVar) {
        this.f21051a = zzagVar;
    }

    @KeepForSdk
    /* renamed from: a */
    public void m22857a(String str, String str2, Bundle bundle) {
        this.f21051a.m24605a(str, str2, bundle);
    }

    @ShowFirstParty
    @KeepForSdk
    /* renamed from: a */
    public void m22858a(OnEventListener onEventListener) {
        this.f21051a.m24610a(onEventListener);
    }

    /* renamed from: a */
    public final void m22856a(boolean z) {
        this.f21051a.m24602a(z);
    }
}
