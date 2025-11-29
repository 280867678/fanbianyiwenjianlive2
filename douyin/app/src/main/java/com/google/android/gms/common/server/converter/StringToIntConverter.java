package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;
import com.google.android.gms.common.server.response.FastJsonResponse;
import java.util.ArrayList;
import java.util.HashMap;

@KeepForSdk
@SafeParcelable.Class(creator = "StringToIntConverterCreator")
/* loaded from: classes.dex */
public final class StringToIntConverter extends AbstractSafeParcelable implements FastJsonResponse.a<String, Integer> {
    public static final Parcelable.Creator<StringToIntConverter> CREATOR = new b();
    @SafeParcelable.VersionField(id = 1)
    private final int o0;
    private final HashMap<String, Integer> p0;
    private final SparseArray<String> q0;
    @SafeParcelable.Field(getter = "getSerializedMap", id = 2)
    private final ArrayList<zaa> r0;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public StringToIntConverter(@SafeParcelable.Param(id = 1) int i, @SafeParcelable.Param(id = 2) ArrayList<zaa> arrayList) {
        this.o0 = i;
        this.p0 = new HashMap<>();
        this.q0 = new SparseArray<>();
        this.r0 = null;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            zaa zaaVar = arrayList.get(i2);
            i2++;
            zaa zaaVar2 = zaaVar;
            a(zaaVar2.p0, zaaVar2.q0);
        }
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse.a
    public final int V() {
        return 7;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse.a
    public final int W() {
        return 0;
    }

    @KeepForSdk
    public final StringToIntConverter a(String str, int i) {
        this.p0.put(str, Integer.valueOf(i));
        this.q0.put(i, str);
        return this;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse.a
    public final /* synthetic */ Integer b(String str) {
        Integer num = this.p0.get(str);
        return num == null ? this.p0.get("gms_unknown") : num;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a2 = a.a(parcel);
        a.a(parcel, 1, this.o0);
        ArrayList arrayList = new ArrayList();
        for (String str : this.p0.keySet()) {
            arrayList.add(new zaa(str, this.p0.get(str).intValue()));
        }
        a.j(parcel, 2, arrayList, false);
        a.a(parcel, a2);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse.a
    public final /* synthetic */ String a(Integer num) {
        String str = this.q0.get(num.intValue());
        return (str != null || !this.p0.containsKey("gms_unknown")) ? str : "gms_unknown";
    }

    @SafeParcelable.Class(creator = "StringToIntConverterEntryCreator")
    /* loaded from: classes.dex */
    public static final class zaa extends AbstractSafeParcelable {
        public static final Parcelable.Creator<zaa> CREATOR = new c();
        @SafeParcelable.VersionField(id = 1)
        private final int o0;
        @SafeParcelable.Field(id = 2)
        final String p0;
        @SafeParcelable.Field(id = 3)
        final int q0;

        /* JADX INFO: Access modifiers changed from: package-private */
        @SafeParcelable.Constructor
        public zaa(@SafeParcelable.Param(id = 1) int i, @SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) int i2) {
            this.o0 = i;
            this.p0 = str;
            this.q0 = i2;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            int a2 = a.a(parcel);
            a.a(parcel, 1, this.o0);
            a.a(parcel, 2, this.p0, false);
            a.a(parcel, 3, this.q0);
            a.a(parcel, a2);
        }

        zaa(String str, int i) {
            this.o0 = 1;
            this.p0 = str;
            this.q0 = i;
        }
    }

    @KeepForSdk
    public StringToIntConverter() {
        this.o0 = 1;
        this.p0 = new HashMap<>();
        this.q0 = new SparseArray<>();
        this.r0 = null;
    }
}
