package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C2890a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;

@ShowFirstParty
@SafeParcelable.Class(creator = "FieldMapPairCreator")
/* loaded from: classes.dex */
public final class zam extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zam> CREATOR = new C2928j();
    @SafeParcelable.Field(m18767id = 2)

    /* renamed from: a */
    final String f19698a;
    @SafeParcelable.Field(m18767id = 3)

    /* renamed from: b */
    final FastJsonResponse.Field<?, ?> f19699b;
    @SafeParcelable.VersionField(m18765id = 1)

    /* renamed from: c */
    private final int f19700c;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public zam(@SafeParcelable.Param(m18766id = 1) int i, @SafeParcelable.Param(m18766id = 2) String str, @SafeParcelable.Param(m18766id = 3) FastJsonResponse.Field<?, ?> field) {
        this.f19700c = i;
        this.f19698a = str;
        this.f19699b = field;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zam(String str, FastJsonResponse.Field<?, ?> field) {
        this.f19700c = 1;
        this.f19698a = str;
        this.f19699b = field;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C2890a.m18764a(parcel);
        C2890a.m18758a(parcel, 1, this.f19700c);
        C2890a.m18743a(parcel, 2, this.f19698a, false);
        C2890a.m18753a(parcel, 3, (Parcelable) this.f19699b, i, false);
        C2890a.m18763a(parcel, a);
    }
}
