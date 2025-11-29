package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@KeepForSdk
@SafeParcelable.Class(creator = "MethodInvocationCreator")
/* loaded from: classes6.dex */
public class MethodInvocation extends AbstractSafeParcelable {
    @RecentlyNonNull
    public static final Parcelable.Creator<MethodInvocation> CREATOR = new zan();
    @SafeParcelable.Field(getter = "getMethodKey", m926id = 1)
    public final int zaa;
    @SafeParcelable.Field(getter = "getResultStatusCode", m926id = 2)
    public final int zab;
    @SafeParcelable.Field(getter = "getConnectionResultStatusCode", m926id = 3)
    public final int zac;
    @SafeParcelable.Field(getter = "getStartTimeMillis", m926id = 4)
    public final long zad;
    @SafeParcelable.Field(getter = "getEndTimeMillis", m926id = 5)
    public final long zae;
    @Nullable
    @SafeParcelable.Field(getter = "getCallingModuleId", m926id = 6)
    public final String zaf;
    @Nullable
    @SafeParcelable.Field(getter = "getCallingEntryPoint", m926id = 7)
    public final String zag;
    @SafeParcelable.Field(defaultValue = "0", getter = "getServiceId", m926id = 8)
    public final int zah;

    @SafeParcelable.Constructor
    public MethodInvocation(@SafeParcelable.Param(m925id = 1) int i, @SafeParcelable.Param(m925id = 2) int i2, @SafeParcelable.Param(m925id = 3) int i3, @SafeParcelable.Param(m925id = 4) long j, @SafeParcelable.Param(m925id = 5) long j2, @Nullable @SafeParcelable.Param(m925id = 6) String str, @Nullable @SafeParcelable.Param(m925id = 7) String str2, @SafeParcelable.Param(m925id = 8) int i4) {
        this.zaa = i;
        this.zab = i2;
        this.zac = i3;
        this.zad = j;
        this.zae = j2;
        this.zaf = str;
        this.zag = str2;
        this.zah = i4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, this.zaa);
        SafeParcelWriter.writeInt(parcel, 2, this.zab);
        SafeParcelWriter.writeInt(parcel, 3, this.zac);
        SafeParcelWriter.writeLong(parcel, 4, this.zad);
        SafeParcelWriter.writeLong(parcel, 5, this.zae);
        SafeParcelWriter.writeString(parcel, 6, this.zaf, false);
        SafeParcelWriter.writeString(parcel, 7, this.zag, false);
        SafeParcelWriter.writeInt(parcel, 8, this.zah);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }
}
