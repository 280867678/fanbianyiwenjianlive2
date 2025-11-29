package com.google.android.gms.ads.internal.util;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.ads.zzbew;
import com.google.android.gms.internal.ads.zzfey;
import com.google.android.gms.internal.ads.zzfqr;

@SafeParcelable.Class(creator = "ExceptionParcelCreator")
/* loaded from: classes6.dex */
public final class zzbd extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbd> CREATOR = new zzbe();
    @SafeParcelable.Field(m926id = 1)
    public final String zza;
    @SafeParcelable.Field(m926id = 2)
    public final int zzb;

    @SafeParcelable.Constructor
    public zzbd(@Nullable @SafeParcelable.Param(m925id = 1) String str, @SafeParcelable.Param(m925id = 2) int i) {
        this.zza = str == null ? "" : str;
        this.zzb = i;
    }

    @Nullable
    public static zzbd zza(Throwable th) {
        String str;
        zzbew zza = zzfey.zza(th);
        if (zzfqr.zzd(th.getMessage())) {
            str = zza.zzb;
        } else {
            str = th.getMessage();
        }
        return new zzbd(str, zza.zza);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, this.zza, false);
        SafeParcelWriter.writeInt(parcel, 2, this.zzb);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }
}
