package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C3253a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import java.util.ArrayList;
import java.util.Map;

@ShowFirstParty
@SafeParcelable.Class(creator = "FieldMappingDictionaryEntryCreator")
/* loaded from: classes.dex */
public final class zal extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zal> CREATOR = new C3293l();
    @SafeParcelable.Field(m21352id = 2)

    /* renamed from: a */
    final String f21721a;
    @SafeParcelable.Field(m21352id = 3)

    /* renamed from: b */
    final ArrayList<zam> f21722b;
    @SafeParcelable.VersionField(m21350id = 1)

    /* renamed from: c */
    private final int f21723c;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public zal(@SafeParcelable.Param(m21351id = 1) int i, @SafeParcelable.Param(m21351id = 2) String str, @SafeParcelable.Param(m21351id = 3) ArrayList<zam> arrayList) {
        this.f21723c = i;
        this.f21721a = str;
        this.f21722b = arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zal(String str, Map<String, FastJsonResponse.Field<?, ?>> map) {
        ArrayList<zam> arrayList;
        this.f21723c = 1;
        this.f21721a = str;
        if (map == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList<>();
            for (String str2 : map.keySet()) {
                arrayList.add(new zam(str2, map.get(str2)));
            }
        }
        this.f21722b = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C3253a.m21349a(parcel);
        C3253a.m21343a(parcel, 1, this.f21723c);
        C3253a.m21328a(parcel, 2, this.f21721a, false);
        C3253a.m21292h(parcel, 3, this.f21722b, false);
        C3253a.m21348a(parcel, a);
    }
}
