package com.google.android.gms.internal.ads;

import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.List;

@SafeParcelable.Class(creator = "AdRequestParcelCreator")
/* loaded from: classes6.dex */
public final class zzbfd extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbfd> CREATOR = new zzbff();
    @SafeParcelable.Field(m926id = 1)
    public final int zza;
    @SafeParcelable.Field(m926id = 2)
    @Deprecated
    public final long zzb;
    @SafeParcelable.Field(m926id = 3)
    public final Bundle zzc;
    @SafeParcelable.Field(m926id = 4)
    @Deprecated
    public final int zzd;
    @SafeParcelable.Field(m926id = 5)
    public final List<String> zze;
    @SafeParcelable.Field(m926id = 6)
    public final boolean zzf;
    @SafeParcelable.Field(m926id = 7)
    public final int zzg;
    @SafeParcelable.Field(m926id = 8)
    public final boolean zzh;
    @SafeParcelable.Field(m926id = 9)
    public final String zzi;
    @SafeParcelable.Field(m926id = 10)
    public final zzbkm zzj;
    @SafeParcelable.Field(m926id = 11)
    public final Location zzk;
    @SafeParcelable.Field(m926id = 12)
    public final String zzl;
    @SafeParcelable.Field(m926id = 13)
    public final Bundle zzm;
    @SafeParcelable.Field(m926id = 14)
    public final Bundle zzn;
    @SafeParcelable.Field(m926id = 15)
    public final List<String> zzo;
    @SafeParcelable.Field(m926id = 16)
    public final String zzp;
    @SafeParcelable.Field(m926id = 17)
    public final String zzq;
    @SafeParcelable.Field(m926id = 18)
    @Deprecated
    public final boolean zzr;
    @Nullable
    @SafeParcelable.Field(m926id = 19)
    public final zzbeu zzs;
    @SafeParcelable.Field(m926id = 20)
    public final int zzt;
    @Nullable
    @SafeParcelable.Field(m926id = 21)
    public final String zzu;
    @SafeParcelable.Field(m926id = 22)
    public final List<String> zzv;
    @SafeParcelable.Field(m926id = 23)
    public final int zzw;
    @Nullable
    @SafeParcelable.Field(m926id = 24)
    public final String zzx;

    @SafeParcelable.Constructor
    public zzbfd(@SafeParcelable.Param(m925id = 1) int i, @SafeParcelable.Param(m925id = 2) long j, @SafeParcelable.Param(m925id = 3) Bundle bundle, @SafeParcelable.Param(m925id = 4) int i2, @SafeParcelable.Param(m925id = 5) List<String> list, @SafeParcelable.Param(m925id = 6) boolean z, @SafeParcelable.Param(m925id = 7) int i3, @SafeParcelable.Param(m925id = 8) boolean z2, @SafeParcelable.Param(m925id = 9) String str, @SafeParcelable.Param(m925id = 10) zzbkm zzbkmVar, @SafeParcelable.Param(m925id = 11) Location location, @SafeParcelable.Param(m925id = 12) String str2, @SafeParcelable.Param(m925id = 13) Bundle bundle2, @SafeParcelable.Param(m925id = 14) Bundle bundle3, @SafeParcelable.Param(m925id = 15) List<String> list2, @SafeParcelable.Param(m925id = 16) String str3, @SafeParcelable.Param(m925id = 17) String str4, @SafeParcelable.Param(m925id = 18) boolean z3, @SafeParcelable.Param(m925id = 19) zzbeu zzbeuVar, @SafeParcelable.Param(m925id = 20) int i4, @Nullable @SafeParcelable.Param(m925id = 21) String str5, @SafeParcelable.Param(m925id = 22) List<String> list3, @SafeParcelable.Param(m925id = 23) int i5, @SafeParcelable.Param(m925id = 24) String str6) {
        this.zza = i;
        this.zzb = j;
        this.zzc = bundle == null ? new Bundle() : bundle;
        this.zzd = i2;
        this.zze = list;
        this.zzf = z;
        this.zzg = i3;
        this.zzh = z2;
        this.zzi = str;
        this.zzj = zzbkmVar;
        this.zzk = location;
        this.zzl = str2;
        this.zzm = bundle2 == null ? new Bundle() : bundle2;
        this.zzn = bundle3;
        this.zzo = list2;
        this.zzp = str3;
        this.zzq = str4;
        this.zzr = z3;
        this.zzs = zzbeuVar;
        this.zzt = i4;
        this.zzu = str5;
        this.zzv = list3 == null ? new ArrayList<>() : list3;
        this.zzw = i5;
        this.zzx = str6;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzbfd)) {
            return false;
        }
        zzbfd zzbfdVar = (zzbfd) obj;
        return this.zza == zzbfdVar.zza && this.zzb == zzbfdVar.zzb && zzcja.zza(this.zzc, zzbfdVar.zzc) && this.zzd == zzbfdVar.zzd && Objects.equal(this.zze, zzbfdVar.zze) && this.zzf == zzbfdVar.zzf && this.zzg == zzbfdVar.zzg && this.zzh == zzbfdVar.zzh && Objects.equal(this.zzi, zzbfdVar.zzi) && Objects.equal(this.zzj, zzbfdVar.zzj) && Objects.equal(this.zzk, zzbfdVar.zzk) && Objects.equal(this.zzl, zzbfdVar.zzl) && zzcja.zza(this.zzm, zzbfdVar.zzm) && zzcja.zza(this.zzn, zzbfdVar.zzn) && Objects.equal(this.zzo, zzbfdVar.zzo) && Objects.equal(this.zzp, zzbfdVar.zzp) && Objects.equal(this.zzq, zzbfdVar.zzq) && this.zzr == zzbfdVar.zzr && this.zzt == zzbfdVar.zzt && Objects.equal(this.zzu, zzbfdVar.zzu) && Objects.equal(this.zzv, zzbfdVar.zzv) && this.zzw == zzbfdVar.zzw && Objects.equal(this.zzx, zzbfdVar.zzx);
    }

    public final int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.zza), Long.valueOf(this.zzb), this.zzc, Integer.valueOf(this.zzd), this.zze, Boolean.valueOf(this.zzf), Integer.valueOf(this.zzg), Boolean.valueOf(this.zzh), this.zzi, this.zzj, this.zzk, this.zzl, this.zzm, this.zzn, this.zzo, this.zzp, this.zzq, Boolean.valueOf(this.zzr), Integer.valueOf(this.zzt), this.zzu, this.zzv, Integer.valueOf(this.zzw), this.zzx);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, this.zza);
        SafeParcelWriter.writeLong(parcel, 2, this.zzb);
        SafeParcelWriter.writeBundle(parcel, 3, this.zzc, false);
        SafeParcelWriter.writeInt(parcel, 4, this.zzd);
        SafeParcelWriter.writeStringList(parcel, 5, this.zze, false);
        SafeParcelWriter.writeBoolean(parcel, 6, this.zzf);
        SafeParcelWriter.writeInt(parcel, 7, this.zzg);
        SafeParcelWriter.writeBoolean(parcel, 8, this.zzh);
        SafeParcelWriter.writeString(parcel, 9, this.zzi, false);
        SafeParcelWriter.writeParcelable(parcel, 10, this.zzj, i, false);
        SafeParcelWriter.writeParcelable(parcel, 11, this.zzk, i, false);
        SafeParcelWriter.writeString(parcel, 12, this.zzl, false);
        SafeParcelWriter.writeBundle(parcel, 13, this.zzm, false);
        SafeParcelWriter.writeBundle(parcel, 14, this.zzn, false);
        SafeParcelWriter.writeStringList(parcel, 15, this.zzo, false);
        SafeParcelWriter.writeString(parcel, 16, this.zzp, false);
        SafeParcelWriter.writeString(parcel, 17, this.zzq, false);
        SafeParcelWriter.writeBoolean(parcel, 18, this.zzr);
        SafeParcelWriter.writeParcelable(parcel, 19, this.zzs, i, false);
        SafeParcelWriter.writeInt(parcel, 20, this.zzt);
        SafeParcelWriter.writeString(parcel, 21, this.zzu, false);
        SafeParcelWriter.writeStringList(parcel, 22, this.zzv, false);
        SafeParcelWriter.writeInt(parcel, 23, this.zzw);
        SafeParcelWriter.writeString(parcel, 24, this.zzx, false);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }
}
