package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

/* loaded from: classes6.dex */
public final class zzarf implements Comparator<zzare>, Parcelable {
    public static final Parcelable.Creator<zzarf> CREATOR = new zzarc();
    public final int zza;
    public final zzare[] zzb;
    public int zzc;

    public zzarf(Parcel parcel) {
        zzare[] zzareVarArr = (zzare[]) parcel.createTypedArray(zzare.CREATOR);
        this.zzb = zzareVarArr;
        this.zza = zzareVarArr.length;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(zzare zzareVar, zzare zzareVar2) {
        UUID uuid;
        UUID uuid2;
        UUID uuid3;
        UUID uuid4;
        zzare zzareVar3 = zzareVar;
        zzare zzareVar4 = zzareVar2;
        UUID uuid5 = zzaor.zzb;
        uuid = zzareVar3.zze;
        if (uuid5.equals(uuid)) {
            UUID uuid6 = zzaor.zzb;
            uuid4 = zzareVar4.zze;
            return !uuid6.equals(uuid4) ? 1 : 0;
        }
        uuid2 = zzareVar3.zze;
        uuid3 = zzareVar4.zze;
        return uuid2.compareTo(uuid3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zzarf.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.zzb, ((zzarf) obj).zzb);
    }

    public final int hashCode() {
        int i = this.zzc;
        if (i != 0) {
            return i;
        }
        int hashCode = Arrays.hashCode(this.zzb);
        this.zzc = hashCode;
        return hashCode;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedArray(this.zzb, 0);
    }

    public final zzare zza(int i) {
        return this.zzb[i];
    }

    public zzarf(List<zzare> list) {
        this(false, (zzare[]) list.toArray(new zzare[list.size()]));
    }

    public zzarf(boolean z, zzare... zzareVarArr) {
        UUID uuid;
        UUID uuid2;
        UUID uuid3;
        zzareVarArr = z ? (zzare[]) zzareVarArr.clone() : zzareVarArr;
        Arrays.sort(zzareVarArr, this);
        int i = 1;
        while (true) {
            int length = zzareVarArr.length;
            if (i < length) {
                uuid = zzareVarArr[i - 1].zze;
                uuid2 = zzareVarArr[i].zze;
                if (!uuid.equals(uuid2)) {
                    i++;
                } else {
                    uuid3 = zzareVarArr[i].zze;
                    String valueOf = String.valueOf(uuid3);
                    String.valueOf(valueOf).length();
                    throw new IllegalArgumentException("Duplicate data for uuid: ".concat(String.valueOf(valueOf)));
                }
            } else {
                this.zzb = zzareVarArr;
                this.zza = length;
                return;
            }
        }
    }

    public zzarf(zzare... zzareVarArr) {
        this(true, zzareVarArr);
    }
}
