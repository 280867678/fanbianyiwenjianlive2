package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C2890a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;

@SafeParcelable.Class(creator = "ConverterWrapperCreator")
/* loaded from: classes.dex */
public final class zaa extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zaa> CREATOR = new C2914a();
    @SafeParcelable.VersionField(m18765id = 1)

    /* renamed from: a */
    private final int f19651a;
    @SafeParcelable.Field(getter = "getStringToIntConverter", m18767id = 2)

    /* renamed from: b */
    private final StringToIntConverter f19652b;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public zaa(@SafeParcelable.Param(m18766id = 1) int i, @SafeParcelable.Param(m18766id = 2) StringToIntConverter stringToIntConverter) {
        this.f19651a = i;
        this.f19652b = stringToIntConverter;
    }

    private zaa(StringToIntConverter stringToIntConverter) {
        this.f19651a = 1;
        this.f19652b = stringToIntConverter;
    }

    /* renamed from: a */
    public static zaa m18657a(FastJsonResponse.AbstractC2917a<?, ?> aVar) {
        if (aVar instanceof StringToIntConverter) {
            return new zaa((StringToIntConverter) aVar);
        }
        throw new IllegalArgumentException("Unsupported safe parcelable field converter class.");
    }

    /* renamed from: a */
    public final FastJsonResponse.AbstractC2917a<?, ?> m18658a() {
        StringToIntConverter stringToIntConverter = this.f19652b;
        if (stringToIntConverter != null) {
            return stringToIntConverter;
        }
        throw new IllegalStateException("There was no converter wrapped in this ConverterWrapper.");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C2890a.m18764a(parcel);
        C2890a.m18758a(parcel, 1, this.f19651a);
        C2890a.m18753a(parcel, 2, (Parcelable) this.f19652b, i, false);
        C2890a.m18763a(parcel, a);
    }
}
