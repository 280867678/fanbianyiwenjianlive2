package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C3253a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import java.util.ArrayList;
import java.util.HashMap;

@KeepForSdk
@SafeParcelable.Class(creator = "StringToIntConverterCreator")
/* loaded from: classes.dex */
public final class StringToIntConverter extends AbstractSafeParcelable implements FastJsonResponse.AbstractC3280a<String, Integer> {
    public static final Parcelable.Creator<StringToIntConverter> CREATOR = new C3278b();
    @SafeParcelable.VersionField(m21350id = 1)

    /* renamed from: a */
    private final int f21670a;

    /* renamed from: b */
    private final HashMap<String, Integer> f21671b;

    /* renamed from: c */
    private final SparseArray<String> f21672c;
    @SafeParcelable.Field(getter = "getSerializedMap", m21352id = 2)

    /* renamed from: d */
    private final ArrayList<zaa> f21673d;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public StringToIntConverter(@SafeParcelable.Param(m21351id = 1) int i, @SafeParcelable.Param(m21351id = 2) ArrayList<zaa> arrayList) {
        this.f21670a = i;
        this.f21671b = new HashMap<>();
        this.f21672c = new SparseArray<>();
        this.f21673d = null;
        ArrayList<zaa> arrayList2 = arrayList;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            zaa zaaVar = arrayList2.get(i2);
            i2++;
            zaa zaaVar2 = zaaVar;
            m21244a(zaaVar2.f21674a, zaaVar2.f21675b);
        }
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse.AbstractC3280a
    /* renamed from: a */
    public final int mo21195a() {
        return 7;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse.AbstractC3280a
    /* renamed from: b */
    public final int mo21193b() {
        return 0;
    }

    @SafeParcelable.Class(creator = "StringToIntConverterEntryCreator")
    /* loaded from: classes.dex */
    public static final class zaa extends AbstractSafeParcelable {
        public static final Parcelable.Creator<zaa> CREATOR = new C3279c();
        @SafeParcelable.Field(m21352id = 2)

        /* renamed from: a */
        final String f21674a;
        @SafeParcelable.Field(m21352id = 3)

        /* renamed from: b */
        final int f21675b;
        @SafeParcelable.VersionField(m21350id = 1)

        /* renamed from: c */
        private final int f21676c;

        /* JADX INFO: Access modifiers changed from: package-private */
        @SafeParcelable.Constructor
        public zaa(@SafeParcelable.Param(m21351id = 1) int i, @SafeParcelable.Param(m21351id = 2) String str, @SafeParcelable.Param(m21351id = 3) int i2) {
            this.f21676c = i;
            this.f21674a = str;
            this.f21675b = i2;
        }

        zaa(String str, int i) {
            this.f21676c = 1;
            this.f21674a = str;
            this.f21675b = i;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            int a = C3253a.m21349a(parcel);
            C3253a.m21343a(parcel, 1, this.f21676c);
            C3253a.m21328a(parcel, 2, this.f21674a, false);
            C3253a.m21343a(parcel, 3, this.f21675b);
            C3253a.m21348a(parcel, a);
        }
    }

    @KeepForSdk
    public StringToIntConverter() {
        this.f21670a = 1;
        this.f21671b = new HashMap<>();
        this.f21672c = new SparseArray<>();
        this.f21673d = null;
    }

    @KeepForSdk
    /* renamed from: a */
    public final StringToIntConverter m21244a(String str, int i) {
        this.f21671b.put(str, Integer.valueOf(i));
        this.f21672c.put(i, str);
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C3253a.m21349a(parcel);
        C3253a.m21343a(parcel, 1, this.f21670a);
        ArrayList arrayList = new ArrayList();
        for (String str : this.f21671b.keySet()) {
            arrayList.add(new zaa(str, this.f21671b.get(str).intValue()));
        }
        C3253a.m21292h(parcel, 2, arrayList, false);
        C3253a.m21348a(parcel, a);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse.AbstractC3280a
    /* renamed from: a */
    public final /* synthetic */ String mo21194a(Integer num) {
        String str = this.f21672c.get(num.intValue());
        return (str != null || !this.f21671b.containsKey("gms_unknown")) ? str : "gms_unknown";
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse.AbstractC3280a
    /* renamed from: b */
    public final /* synthetic */ Integer mo21192b(String str) {
        Integer num = this.f21671b.get(str);
        return num == null ? this.f21671b.get("gms_unknown") : num;
    }
}
