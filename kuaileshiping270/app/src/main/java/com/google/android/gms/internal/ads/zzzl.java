package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.id3.ChapterTocFrame;
import java.util.Arrays;

/* loaded from: classes6.dex */
public final class zzzl extends zzzu {
    public static final Parcelable.Creator<zzzl> CREATOR = new zzzk();
    public final String zza;
    public final boolean zzb;
    public final boolean zzc;
    public final String[] zzd;
    public final zzzu[] zze;

    public zzzl(Parcel parcel) {
        super(ChapterTocFrame.f1180ID);
        String readString = parcel.readString();
        int i = zzfn.zza;
        this.zza = readString;
        boolean z = true;
        this.zzb = parcel.readByte() != 0;
        this.zzc = parcel.readByte() == 0 ? false : z;
        this.zzd = (String[]) zzfn.zzC(parcel.createStringArray());
        int readInt = parcel.readInt();
        this.zze = new zzzu[readInt];
        for (int i2 = 0; i2 < readInt; i2++) {
            this.zze[i2] = (zzzu) parcel.readParcelable(zzzu.class.getClassLoader());
        }
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzzl.class == obj.getClass()) {
            zzzl zzzlVar = (zzzl) obj;
            if (this.zzb == zzzlVar.zzb && this.zzc == zzzlVar.zzc && zzfn.zzP(this.zza, zzzlVar.zza) && Arrays.equals(this.zzd, zzzlVar.zzd) && Arrays.equals(this.zze, zzzlVar.zze)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = ((((this.zzb ? 1 : 0) + 527) * 31) + (this.zzc ? 1 : 0)) * 31;
        String str = this.zza;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.zza);
        parcel.writeByte(this.zzb ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.zzc ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.zzd);
        parcel.writeInt(this.zze.length);
        for (zzzu zzzuVar : this.zze) {
            parcel.writeParcelable(zzzuVar, 0);
        }
    }

    public zzzl(String str, boolean z, boolean z2, String[] strArr, zzzu[] zzzuVarArr) {
        super(ChapterTocFrame.f1180ID);
        this.zza = str;
        this.zzb = z;
        this.zzc = z2;
        this.zzd = strArr;
        this.zze = zzzuVarArr;
    }
}
