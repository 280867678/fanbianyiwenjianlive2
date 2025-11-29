package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C3253a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;

@SafeParcelable.Class(creator = "ConverterWrapperCreator")
/* loaded from: classes.dex */
public final class zaa extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zaa> CREATOR = new C3277a();
    @SafeParcelable.VersionField(m21350id = 1)

    /* renamed from: a */
    private final int f21677a;
    @SafeParcelable.Field(getter = "getStringToIntConverter", m21352id = 2)

    /* renamed from: b */
    private final StringToIntConverter f21678b;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public zaa(@SafeParcelable.Param(m21351id = 1) int i, @SafeParcelable.Param(m21351id = 2) StringToIntConverter stringToIntConverter) {
        this.f21677a = i;
        this.f21678b = stringToIntConverter;
    }

    private zaa(StringToIntConverter stringToIntConverter) {
        this.f21677a = 1;
        this.f21678b = stringToIntConverter;
    }

    /* renamed from: a */
    public static zaa m21242a(FastJsonResponse.AbstractC3280a<?, ?> aVar) {
        if (aVar instanceof StringToIntConverter) {
            return new zaa((StringToIntConverter) aVar);
        }
        throw new IllegalArgumentException("Unsupported safe parcelable field converter class.");
    }

    /* renamed from: a */
    public final FastJsonResponse.AbstractC3280a<?, ?> m21243a() {
        StringToIntConverter stringToIntConverter = this.f21678b;
        if (stringToIntConverter != null) {
            return stringToIntConverter;
        }
        throw new IllegalStateException("There was no converter wrapped in this ConverterWrapper.");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C3253a.m21349a(parcel);
        C3253a.m21343a(parcel, 1, this.f21677a);
        C3253a.m21338a(parcel, 2, (Parcelable) this.f21678b, i, false);
        C3253a.m21348a(parcel, a);
    }
}
