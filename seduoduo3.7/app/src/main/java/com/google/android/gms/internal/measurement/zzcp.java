package com.google.android.gms.internal.measurement;

import android.content.Context;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzcp extends zzdk {

    /* renamed from: a */
    public final Context f20368a;

    /* renamed from: b */
    public final zzeb<zzdx<zzcy>> f20369b;

    public zzcp(Context context, zzeb<zzdx<zzcy>> zzebVar) {
        if (context != null) {
            this.f20368a = context;
            this.f20369b = zzebVar;
            return;
        }
        throw new NullPointerException("Null context");
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    /* renamed from: a */
    public final Context mo23913a() {
        return this.f20368a;
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    /* renamed from: b */
    public final zzeb<zzdx<zzcy>> mo23912b() {
        return this.f20369b;
    }

    public final boolean equals(Object obj) {
        zzeb<zzdx<zzcy>> zzebVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzdk) {
            zzdk zzdkVar = (zzdk) obj;
            if (this.f20368a.equals(zzdkVar.mo23913a()) && ((zzebVar = this.f20369b) != null ? zzebVar.equals(zzdkVar.mo23912b()) : zzdkVar.mo23912b() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f20368a.hashCode() ^ 1000003) * 1000003;
        zzeb<zzdx<zzcy>> zzebVar = this.f20369b;
        return hashCode ^ (zzebVar == null ? 0 : zzebVar.hashCode());
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f20368a);
        String valueOf2 = String.valueOf(this.f20369b);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 46 + String.valueOf(valueOf2).length());
        sb.append("FlagsContext{context=");
        sb.append(valueOf);
        sb.append(", hermeticFileOverrides=");
        sb.append(valueOf2);
        sb.append("}");
        return sb.toString();
    }
}
