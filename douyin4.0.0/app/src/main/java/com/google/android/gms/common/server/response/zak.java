package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C3253a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@ShowFirstParty
@SafeParcelable.Class(creator = "FieldMappingDictionaryCreator")
/* loaded from: classes.dex */
public final class zak extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zak> CREATOR = new C3292k();
    @SafeParcelable.VersionField(m21350id = 1)

    /* renamed from: a */
    private final int f21717a;

    /* renamed from: b */
    private final HashMap<String, Map<String, FastJsonResponse.Field<?, ?>>> f21718b;
    @SafeParcelable.Field(getter = "getSerializedDictionary", m21352id = 2)

    /* renamed from: c */
    private final ArrayList<zal> f21719c;
    @SafeParcelable.Field(getter = "getRootClassName", m21352id = 3)

    /* renamed from: d */
    private final String f21720d;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public zak(@SafeParcelable.Param(m21351id = 1) int i, @SafeParcelable.Param(m21351id = 2) ArrayList<zal> arrayList, @SafeParcelable.Param(m21351id = 3) String str) {
        this.f21717a = i;
        this.f21719c = null;
        HashMap<String, Map<String, FastJsonResponse.Field<?, ?>>> hashMap = new HashMap<>();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            zal zalVar = arrayList.get(i2);
            String str2 = zalVar.f21721a;
            HashMap hashMap2 = new HashMap();
            int size2 = zalVar.f21722b.size();
            for (int i3 = 0; i3 < size2; i3++) {
                zam zamVar = zalVar.f21722b.get(i3);
                hashMap2.put(zamVar.f21724a, zamVar.f21725b);
            }
            hashMap.put(str2, hashMap2);
        }
        this.f21718b = hashMap;
        this.f21720d = (String) C3156aa.m21635a(str);
        m21131a();
    }

    /* renamed from: a */
    public final void m21131a() {
        for (String str : this.f21718b.keySet()) {
            Map<String, FastJsonResponse.Field<?, ?>> map = this.f21718b.get(str);
            for (String str2 : map.keySet()) {
                map.get(str2).m21215a(this);
            }
        }
    }

    /* renamed from: b */
    public final void m21127b() {
        for (String str : this.f21718b.keySet()) {
            Map<String, FastJsonResponse.Field<?, ?>> map = this.f21718b.get(str);
            HashMap hashMap = new HashMap();
            for (String str2 : map.keySet()) {
                hashMap.put(str2, map.get(str2).m21217a());
            }
            this.f21718b.put(str, hashMap);
        }
    }

    public zak(Class<? extends FastJsonResponse> cls) {
        this.f21717a = 1;
        this.f21719c = null;
        this.f21718b = new HashMap<>();
        this.f21720d = cls.getCanonicalName();
    }

    /* renamed from: a */
    public final void m21129a(Class<? extends FastJsonResponse> cls, Map<String, FastJsonResponse.Field<?, ?>> map) {
        this.f21718b.put(cls.getCanonicalName(), map);
    }

    /* renamed from: a */
    public final Map<String, FastJsonResponse.Field<?, ?>> m21128a(String str) {
        return this.f21718b.get(str);
    }

    /* renamed from: a */
    public final boolean m21130a(Class<? extends FastJsonResponse> cls) {
        return this.f21718b.containsKey(cls.getCanonicalName());
    }

    /* renamed from: c */
    public final String m21126c() {
        return this.f21720d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        for (String str : this.f21718b.keySet()) {
            sb.append(str);
            sb.append(":\n");
            Map<String, FastJsonResponse.Field<?, ?>> map = this.f21718b.get(str);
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
        int a = C3253a.m21349a(parcel);
        C3253a.m21343a(parcel, 1, this.f21717a);
        ArrayList arrayList = new ArrayList();
        for (String str : this.f21718b.keySet()) {
            arrayList.add(new zal(str, this.f21718b.get(str)));
        }
        C3253a.m21292h(parcel, 2, arrayList, false);
        C3253a.m21328a(parcel, 3, this.f21720d, false);
        C3253a.m21348a(parcel, a);
    }
}
