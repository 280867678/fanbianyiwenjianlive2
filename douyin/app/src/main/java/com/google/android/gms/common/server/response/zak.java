package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;
import com.google.android.gms.common.server.response.FastJsonResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@ShowFirstParty
@SafeParcelable.Class(creator = "FieldMappingDictionaryCreator")
/* loaded from: classes.dex */
public final class zak extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zak> CREATOR = new k();
    @SafeParcelable.VersionField(id = 1)
    private final int o0;
    private final HashMap<String, Map<String, FastJsonResponse.Field<?, ?>>> p0;
    @SafeParcelable.Field(getter = "getSerializedDictionary", id = 2)
    private final ArrayList<zal> q0;
    @SafeParcelable.Field(getter = "getRootClassName", id = 3)
    private final String r0;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public zak(@SafeParcelable.Param(id = 1) int i, @SafeParcelable.Param(id = 2) ArrayList<zal> arrayList, @SafeParcelable.Param(id = 3) String str) {
        this.o0 = i;
        this.q0 = null;
        HashMap<String, Map<String, FastJsonResponse.Field<?, ?>>> hashMap = new HashMap<>();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            zal zalVar = arrayList.get(i2);
            String str2 = zalVar.p0;
            HashMap hashMap2 = new HashMap();
            int size2 = zalVar.q0.size();
            for (int i3 = 0; i3 < size2; i3++) {
                zam zamVar = zalVar.q0.get(i3);
                hashMap2.put(zamVar.p0, zamVar.q0);
            }
            hashMap.put(str2, hashMap2);
        }
        this.p0 = hashMap;
        this.r0 = (String) a0.a(str);
        X();
    }

    public final void X() {
        for (String str : this.p0.keySet()) {
            Map<String, FastJsonResponse.Field<?, ?>> map = this.p0.get(str);
            for (String str2 : map.keySet()) {
                map.get(str2).a(this);
            }
        }
    }

    public final void Y() {
        for (String str : this.p0.keySet()) {
            Map<String, FastJsonResponse.Field<?, ?>> map = this.p0.get(str);
            HashMap hashMap = new HashMap();
            for (String str2 : map.keySet()) {
                hashMap.put(str2, map.get(str2).Y());
            }
            this.p0.put(str, hashMap);
        }
    }

    public final String Z() {
        return this.r0;
    }

    public final void a(Class<? extends FastJsonResponse> cls, Map<String, FastJsonResponse.Field<?, ?>> map) {
        this.p0.put(cls.getCanonicalName(), map);
    }

    public final Map<String, FastJsonResponse.Field<?, ?>> e(String str) {
        return this.p0.get(str);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        for (String str : this.p0.keySet()) {
            sb.append(str);
            sb.append(":\n");
            Map<String, FastJsonResponse.Field<?, ?>> map = this.p0.get(str);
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
        int a2 = a.a(parcel);
        a.a(parcel, 1, this.o0);
        ArrayList arrayList = new ArrayList();
        for (String str : this.p0.keySet()) {
            arrayList.add(new zal(str, this.p0.get(str)));
        }
        a.j(parcel, 2, arrayList, false);
        a.a(parcel, 3, this.r0, false);
        a.a(parcel, a2);
    }

    public final boolean a(Class<? extends FastJsonResponse> cls) {
        return this.p0.containsKey(cls.getCanonicalName());
    }

    public zak(Class<? extends FastJsonResponse> cls) {
        this.o0 = 1;
        this.q0 = null;
        this.p0 = new HashMap<>();
        this.r0 = cls.getCanonicalName();
    }
}
