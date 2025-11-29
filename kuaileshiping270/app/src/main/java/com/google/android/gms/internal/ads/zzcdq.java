package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
@SafeParcelable.Class(creator = "NonagonRequestParcelCreator")
/* loaded from: classes6.dex */
public final class zzcdq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzcdq> CREATOR = new zzcdr();
    @SafeParcelable.Field(m926id = 1)
    public final Bundle zza;
    @SafeParcelable.Field(m926id = 2)
    public final zzcjf zzb;
    @SafeParcelable.Field(m926id = 3)
    public final ApplicationInfo zzc;
    @SafeParcelable.Field(m926id = 4)
    public final String zzd;
    @SafeParcelable.Field(m926id = 5)
    public final List<String> zze;
    @Nullable
    @SafeParcelable.Field(m926id = 6)
    public final PackageInfo zzf;
    @SafeParcelable.Field(m926id = 7)
    public final String zzg;
    @SafeParcelable.Field(m926id = 9)
    public final String zzh;
    @Nullable
    @SafeParcelable.Field(m926id = 10)
    public zzffu zzi;
    @Nullable
    @SafeParcelable.Field(m926id = 11)
    public String zzj;

    @SafeParcelable.Constructor
    public zzcdq(@SafeParcelable.Param(m925id = 1) Bundle bundle, @SafeParcelable.Param(m925id = 2) zzcjf zzcjfVar, @SafeParcelable.Param(m925id = 3) ApplicationInfo applicationInfo, @SafeParcelable.Param(m925id = 4) String str, @SafeParcelable.Param(m925id = 5) List<String> list, @Nullable @SafeParcelable.Param(m925id = 6) PackageInfo packageInfo, @SafeParcelable.Param(m925id = 7) String str2, @SafeParcelable.Param(m925id = 9) String str3, @SafeParcelable.Param(m925id = 10) zzffu zzffuVar, @SafeParcelable.Param(m925id = 11) String str4) {
        this.zza = bundle;
        this.zzb = zzcjfVar;
        this.zzd = str;
        this.zzc = applicationInfo;
        this.zze = list;
        this.zzf = packageInfo;
        this.zzg = str2;
        this.zzh = str3;
        this.zzi = zzffuVar;
        this.zzj = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeBundle(parcel, 1, this.zza, false);
        SafeParcelWriter.writeParcelable(parcel, 2, this.zzb, i, false);
        SafeParcelWriter.writeParcelable(parcel, 3, this.zzc, i, false);
        SafeParcelWriter.writeString(parcel, 4, this.zzd, false);
        SafeParcelWriter.writeStringList(parcel, 5, this.zze, false);
        SafeParcelWriter.writeParcelable(parcel, 6, this.zzf, i, false);
        SafeParcelWriter.writeString(parcel, 7, this.zzg, false);
        SafeParcelWriter.writeString(parcel, 9, this.zzh, false);
        SafeParcelWriter.writeParcelable(parcel, 10, this.zzi, i, false);
        SafeParcelWriter.writeString(parcel, 11, this.zzj, false);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }
}
