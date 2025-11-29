package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class(creator = "GassResponseParcelCreator")
/* loaded from: classes6.dex */
public final class zzfnr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzfnr> CREATOR = new zzfns();
    @SafeParcelable.VersionField(m924id = 1)
    public final int zza;
    @SafeParcelable.Field(getter = "getAfmaSignalsAsBytes", m926id = 2, type = "byte[]")
    public zzajp zzb = null;
    public byte[] zzc;

    @SafeParcelable.Constructor
    public zzfnr(@SafeParcelable.Param(m925id = 1) int i, @SafeParcelable.Param(m925id = 2) byte[] bArr) {
        this.zza = i;
        this.zzc = bArr;
        zzb();
    }

    private final void zzb() {
        zzajp zzajpVar = this.zzb;
        if (zzajpVar == null && this.zzc != null) {
            return;
        }
        if (zzajpVar != null && this.zzc == null) {
            return;
        }
        if (zzajpVar != null && this.zzc != null) {
            throw new IllegalStateException("Invalid internal representation - full");
        } else if (zzajpVar == null && this.zzc == null) {
            throw new IllegalStateException("Invalid internal representation - empty");
        } else {
            throw new IllegalStateException("Impossible");
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, this.zza);
        byte[] bArr = this.zzc;
        if (bArr == null) {
            bArr = this.zzb.zzar();
        }
        SafeParcelWriter.writeByteArray(parcel, 2, bArr, false);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }

    public final zzajp zza() {
        if (this.zzb == null) {
            try {
                this.zzb = zzajp.zze(this.zzc, zzgjx.zza());
                this.zzc = null;
            } catch (zzgkx | NullPointerException e) {
                throw new IllegalStateException(e);
            }
        }
        zzb();
        return this.zzb;
    }
}
