package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.lody.virtual.server.p371pm.VUserManagerService;

@KeepForSdk
/* loaded from: classes.dex */
public class Feature extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Feature> CREATOR = new zzb();

    /* renamed from: a */
    public final String f19878a;
    @Deprecated

    /* renamed from: b */
    public final int f19879b;

    /* renamed from: c */
    public final long f19880c;

    @SafeParcelable.Constructor
    public Feature(@SafeParcelable.Param(id = 1) String str, @SafeParcelable.Param(id = 2) int i, @SafeParcelable.Param(id = 3) long j) {
        this.f19878a = str;
        this.f19879b = i;
        this.f19880c = j;
    }

    @KeepForSdk
    /* renamed from: a */
    public String m24987a() {
        return this.f19878a;
    }

    @KeepForSdk
    /* renamed from: e */
    public long m24986e() {
        long j = this.f19880c;
        return j == -1 ? this.f19879b : j;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof Feature) {
            Feature feature = (Feature) obj;
            if (((m24987a() != null && m24987a().equals(feature.m24987a())) || (m24987a() == null && feature.m24987a() == null)) && m24986e() == feature.m24986e()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.m24862a(m24987a(), Long.valueOf(m24986e()));
    }

    public String toString() {
        return Objects.m24864a(this).m24861a(VUserManagerService.TAG_NAME, m24987a()).m24861a(VUserManagerService.ATTR_USER_VERSION, Long.valueOf(m24986e())).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = SafeParcelWriter.m24824a(parcel);
        SafeParcelWriter.m24812a(parcel, 1, m24987a(), false);
        SafeParcelWriter.m24821a(parcel, 2, this.f19879b);
        SafeParcelWriter.m24820a(parcel, 3, m24986e());
        SafeParcelWriter.m24823a(parcel, a);
    }
}
