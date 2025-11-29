package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C2890a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import java.util.ArrayList;
import java.util.Map;

@ShowFirstParty
@SafeParcelable.Class(creator = "FieldMappingDictionaryEntryCreator")
/* loaded from: classes.dex */
public final class zal extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zal> CREATOR = new C2930l();
    @SafeParcelable.Field(m18767id = 2)

    /* renamed from: a */
    final String f19695a;
    @SafeParcelable.Field(m18767id = 3)

    /* renamed from: b */
    final ArrayList<zam> f19696b;
    @SafeParcelable.VersionField(m18765id = 1)

    /* renamed from: c */
    private final int f19697c;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public zal(@SafeParcelable.Param(m18766id = 1) int i, @SafeParcelable.Param(m18766id = 2) String str, @SafeParcelable.Param(m18766id = 3) ArrayList<zam> arrayList) {
        this.f19697c = i;
        this.f19695a = str;
        this.f19696b = arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zal(String str, Map<String, FastJsonResponse.Field<?, ?>> map) {
        ArrayList<zam> arrayList;
        this.f19697c = 1;
        this.f19695a = str;
        if (map == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList<>();
            for (String str2 : map.keySet()) {
                arrayList.add(new zam(str2, map.get(str2)));
            }
        }
        this.f19696b = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C2890a.m18764a(parcel);
        C2890a.m18758a(parcel, 1, this.f19697c);
        C2890a.m18743a(parcel, 2, this.f19695a, false);
        C2890a.m18707h(parcel, 3, this.f19696b, false);
        C2890a.m18763a(parcel, a);
    }
}
