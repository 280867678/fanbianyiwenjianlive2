package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C3253a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;

@ShowFirstParty
@SafeParcelable.Class(creator = "FieldMapPairCreator")
/* loaded from: classes.dex */
public final class zam extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zam> CREATOR = new C3291j();
    @SafeParcelable.Field(m21352id = 2)

    /* renamed from: a */
    final String f21724a;
    @SafeParcelable.Field(m21352id = 3)

    /* renamed from: b */
    final FastJsonResponse.Field<?, ?> f21725b;
    @SafeParcelable.VersionField(m21350id = 1)

    /* renamed from: c */
    private final int f21726c;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public zam(@SafeParcelable.Param(m21351id = 1) int i, @SafeParcelable.Param(m21351id = 2) String str, @SafeParcelable.Param(m21351id = 3) FastJsonResponse.Field<?, ?> field) {
        this.f21726c = i;
        this.f21724a = str;
        this.f21725b = field;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zam(String str, FastJsonResponse.Field<?, ?> field) {
        this.f21726c = 1;
        this.f21724a = str;
        this.f21725b = field;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C3253a.m21349a(parcel);
        C3253a.m21343a(parcel, 1, this.f21726c);
        C3253a.m21328a(parcel, 2, this.f21724a, false);
        C3253a.m21338a(parcel, 3, (Parcelable) this.f21725b, i, false);
        C3253a.m21348a(parcel, a);
    }
}
