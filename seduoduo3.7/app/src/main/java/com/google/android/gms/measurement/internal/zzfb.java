package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzfb {
    @NonNull

    /* renamed from: a */
    public String f21405a;
    @NonNull

    /* renamed from: b */
    public String f21406b;

    /* renamed from: c */
    public long f21407c;
    @NonNull

    /* renamed from: d */
    public Bundle f21408d;

    public zzfb(@NonNull String str, @NonNull String str2, @Nullable Bundle bundle, long j) {
        this.f21405a = str;
        this.f21406b = str2;
        this.f21408d = bundle == null ? new Bundle() : bundle;
        this.f21407c = j;
    }

    /* renamed from: a */
    public static zzfb m22493a(zzar zzarVar) {
        return new zzfb(zzarVar.f21113a, zzarVar.f21115c, zzarVar.f21114b.m22736l(), zzarVar.f21116d);
    }

    public final String toString() {
        String str = this.f21406b;
        String str2 = this.f21405a;
        String valueOf = String.valueOf(this.f21408d);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 21 + String.valueOf(str2).length() + String.valueOf(valueOf).length());
        sb.append("origin=");
        sb.append(str);
        sb.append(",name=");
        sb.append(str2);
        sb.append(",params=");
        sb.append(valueOf);
        return sb.toString();
    }

    /* renamed from: a */
    public final zzar m22494a() {
        return new zzar(this.f21405a, new zzam(new Bundle(this.f21408d)), this.f21406b, this.f21407c);
    }
}
