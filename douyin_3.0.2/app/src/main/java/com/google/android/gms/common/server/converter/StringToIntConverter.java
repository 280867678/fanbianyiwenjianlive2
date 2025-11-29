package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C2890a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import java.util.ArrayList;
import java.util.HashMap;

@KeepForSdk
@SafeParcelable.Class(creator = "StringToIntConverterCreator")
/* loaded from: classes.dex */
public final class StringToIntConverter extends AbstractSafeParcelable implements FastJsonResponse.AbstractC2917a<String, Integer> {
    public static final Parcelable.Creator<StringToIntConverter> CREATOR = new C2915b();
    @SafeParcelable.VersionField(m18765id = 1)

    /* renamed from: a */
    private final int f19644a;

    /* renamed from: b */
    private final HashMap<String, Integer> f19645b;

    /* renamed from: c */
    private final SparseArray<String> f19646c;
    @SafeParcelable.Field(getter = "getSerializedMap", m18767id = 2)

    /* renamed from: d */
    private final ArrayList<zaa> f19647d;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public StringToIntConverter(@SafeParcelable.Param(m18766id = 1) int i, @SafeParcelable.Param(m18766id = 2) ArrayList<zaa> arrayList) {
        this.f19644a = i;
        this.f19645b = new HashMap<>();
        this.f19646c = new SparseArray<>();
        this.f19647d = null;
        ArrayList<zaa> arrayList2 = arrayList;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            zaa zaaVar = arrayList2.get(i2);
            i2++;
            zaa zaaVar2 = zaaVar;
            m18659a(zaaVar2.f19648a, zaaVar2.f19649b);
        }
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse.AbstractC2917a
    /* renamed from: a */
    public final int mo18610a() {
        return 7;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse.AbstractC2917a
    /* renamed from: b */
    public final int mo18608b() {
        return 0;
    }

    @SafeParcelable.Class(creator = "StringToIntConverterEntryCreator")
    /* loaded from: classes.dex */
    public static final class zaa extends AbstractSafeParcelable {
        public static final Parcelable.Creator<zaa> CREATOR = new C2916c();
        @SafeParcelable.Field(m18767id = 2)

        /* renamed from: a */
        final String f19648a;
        @SafeParcelable.Field(m18767id = 3)

        /* renamed from: b */
        final int f19649b;
        @SafeParcelable.VersionField(m18765id = 1)

        /* renamed from: c */
        private final int f19650c;

        /* JADX INFO: Access modifiers changed from: package-private */
        @SafeParcelable.Constructor
        public zaa(@SafeParcelable.Param(m18766id = 1) int i, @SafeParcelable.Param(m18766id = 2) String str, @SafeParcelable.Param(m18766id = 3) int i2) {
            this.f19650c = i;
            this.f19648a = str;
            this.f19649b = i2;
        }

        zaa(String str, int i) {
            this.f19650c = 1;
            this.f19648a = str;
            this.f19649b = i;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            int a = C2890a.m18764a(parcel);
            C2890a.m18758a(parcel, 1, this.f19650c);
            C2890a.m18743a(parcel, 2, this.f19648a, false);
            C2890a.m18758a(parcel, 3, this.f19649b);
            C2890a.m18763a(parcel, a);
        }
    }

    @KeepForSdk
    public StringToIntConverter() {
        this.f19644a = 1;
        this.f19645b = new HashMap<>();
        this.f19646c = new SparseArray<>();
        this.f19647d = null;
    }

    @KeepForSdk
    /* renamed from: a */
    public final StringToIntConverter m18659a(String str, int i) {
        this.f19645b.put(str, Integer.valueOf(i));
        this.f19646c.put(i, str);
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C2890a.m18764a(parcel);
        C2890a.m18758a(parcel, 1, this.f19644a);
        ArrayList arrayList = new ArrayList();
        for (String str : this.f19645b.keySet()) {
            arrayList.add(new zaa(str, this.f19645b.get(str).intValue()));
        }
        C2890a.m18707h(parcel, 2, arrayList, false);
        C2890a.m18763a(parcel, a);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse.AbstractC2917a
    /* renamed from: a */
    public final /* synthetic */ String mo18609a(Integer num) {
        String str = this.f19646c.get(num.intValue());
        return (str != null || !this.f19645b.containsKey("gms_unknown")) ? str : "gms_unknown";
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse.AbstractC2917a
    /* renamed from: b */
    public final /* synthetic */ Integer mo18607b(String str) {
        Integer num = this.f19645b.get(str);
        return num == null ? this.f19645b.get("gms_unknown") : num;
    }
}
