package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C2890a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@ShowFirstParty
@SafeParcelable.Class(creator = "FieldMappingDictionaryCreator")
/* loaded from: classes.dex */
public final class zak extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zak> CREATOR = new C2929k();
    @SafeParcelable.VersionField(m18765id = 1)

    /* renamed from: a */
    private final int f19691a;

    /* renamed from: b */
    private final HashMap<String, Map<String, FastJsonResponse.Field<?, ?>>> f19692b;
    @SafeParcelable.Field(getter = "getSerializedDictionary", m18767id = 2)

    /* renamed from: c */
    private final ArrayList<zal> f19693c;
    @SafeParcelable.Field(getter = "getRootClassName", m18767id = 3)

    /* renamed from: d */
    private final String f19694d;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public zak(@SafeParcelable.Param(m18766id = 1) int i, @SafeParcelable.Param(m18766id = 2) ArrayList<zal> arrayList, @SafeParcelable.Param(m18766id = 3) String str) {
        this.f19691a = i;
        this.f19693c = null;
        HashMap<String, Map<String, FastJsonResponse.Field<?, ?>>> hashMap = new HashMap<>();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            zal zalVar = arrayList.get(i2);
            String str2 = zalVar.f19695a;
            HashMap hashMap2 = new HashMap();
            int size2 = zalVar.f19696b.size();
            for (int i3 = 0; i3 < size2; i3++) {
                zam zamVar = zalVar.f19696b.get(i3);
                hashMap2.put(zamVar.f19698a, zamVar.f19699b);
            }
            hashMap.put(str2, hashMap2);
        }
        this.f19692b = hashMap;
        this.f19694d = (String) C2793aa.m19050a(str);
        m18546a();
    }

    /* renamed from: a */
    public final void m18546a() {
        for (String str : this.f19692b.keySet()) {
            Map<String, FastJsonResponse.Field<?, ?>> map = this.f19692b.get(str);
            for (String str2 : map.keySet()) {
                map.get(str2).m18630a(this);
            }
        }
    }

    /* renamed from: b */
    public final void m18542b() {
        for (String str : this.f19692b.keySet()) {
            Map<String, FastJsonResponse.Field<?, ?>> map = this.f19692b.get(str);
            HashMap hashMap = new HashMap();
            for (String str2 : map.keySet()) {
                hashMap.put(str2, map.get(str2).m18632a());
            }
            this.f19692b.put(str, hashMap);
        }
    }

    public zak(Class<? extends FastJsonResponse> cls) {
        this.f19691a = 1;
        this.f19693c = null;
        this.f19692b = new HashMap<>();
        this.f19694d = cls.getCanonicalName();
    }

    /* renamed from: a */
    public final void m18544a(Class<? extends FastJsonResponse> cls, Map<String, FastJsonResponse.Field<?, ?>> map) {
        this.f19692b.put(cls.getCanonicalName(), map);
    }

    /* renamed from: a */
    public final Map<String, FastJsonResponse.Field<?, ?>> m18543a(String str) {
        return this.f19692b.get(str);
    }

    /* renamed from: a */
    public final boolean m18545a(Class<? extends FastJsonResponse> cls) {
        return this.f19692b.containsKey(cls.getCanonicalName());
    }

    /* renamed from: c */
    public final String m18541c() {
        return this.f19694d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        for (String str : this.f19692b.keySet()) {
            sb.append(str);
            sb.append(":\n");
            Map<String, FastJsonResponse.Field<?, ?>> map = this.f19692b.get(str);
            for (String str2 : map.keySet()) {
                sb.append("  ");
                sb.append(str2);
                sb.append(": ");
                sb.append(map.get(str2));
            }
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C2890a.m18764a(parcel);
        C2890a.m18758a(parcel, 1, this.f19691a);
        ArrayList arrayList = new ArrayList();
        for (String str : this.f19692b.keySet()) {
            arrayList.add(new zal(str, this.f19692b.get(str)));
        }
        C2890a.m18707h(parcel, 2, arrayList, false);
        C2890a.m18743a(parcel, 3, this.f19694d, false);
        C2890a.m18763a(parcel, a);
    }
}
