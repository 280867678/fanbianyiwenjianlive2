package com.google.android.gms.common.server.response;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.alipay.sdk.util.C1705g;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.internal.safeparcel.C3253a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.common.util.C3315b;
import com.google.android.gms.common.util.C3316c;
import com.google.android.gms.common.util.C3331r;
import com.google.android.gms.common.util.C3332s;
import com.google.android.gms.common.util.VisibleForTesting;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

@VisibleForTesting
@KeepForSdk
@SafeParcelable.Class(creator = "SafeParcelResponseCreator")
/* loaded from: classes.dex */
public class SafeParcelResponse extends FastSafeParcelableJsonResponse {
    @KeepForSdk
    public static final Parcelable.Creator<SafeParcelResponse> CREATOR = new C3294m();
    @SafeParcelable.VersionField(getter = "getVersionCode", m21350id = 1)

    /* renamed from: a */
    private final int f21710a;
    @SafeParcelable.Field(getter = "getParcel", m21352id = 2)

    /* renamed from: b */
    private final Parcel f21711b;

    /* renamed from: c */
    private final int f21712c;
    @SafeParcelable.Field(getter = "getFieldMappingDictionary", m21352id = 3)

    /* renamed from: d */
    private final zak f21713d;

    /* renamed from: e */
    private final String f21714e;

    /* renamed from: f */
    private int f21715f;

    /* renamed from: g */
    private int f21716g;

    public SafeParcelResponse(zak zakVar, String str) {
        this.f21710a = 1;
        this.f21711b = Parcel.obtain();
        this.f21712c = 0;
        this.f21713d = (zak) C3156aa.m21635a(zakVar);
        this.f21714e = (String) C3156aa.m21635a(str);
        this.f21715f = 0;
    }

    private SafeParcelResponse(SafeParcelable safeParcelable, zak zakVar, String str) {
        this.f21710a = 1;
        this.f21711b = Parcel.obtain();
        safeParcelable.writeToParcel(this.f21711b, 0);
        this.f21712c = 1;
        this.f21713d = (zak) C3156aa.m21635a(zakVar);
        this.f21714e = (String) C3156aa.m21635a(str);
        this.f21715f = 2;
    }

    @KeepForSdk
    /* renamed from: a */
    public static <T extends FastJsonResponse & SafeParcelable> SafeParcelResponse m21149a(T t) {
        String canonicalName = t.getClass().getCanonicalName();
        zak zakVar = new zak(t.getClass());
        m21148a(zakVar, t);
        zakVar.m21127b();
        zakVar.m21131a();
        return new SafeParcelResponse(t, zakVar, canonicalName);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private static void m21148a(zak zakVar, FastJsonResponse fastJsonResponse) {
        Class<?> cls = fastJsonResponse.getClass();
        if (!zakVar.m21130a((Class<? extends FastJsonResponse>) cls)) {
            Map<String, FastJsonResponse.Field<?, ?>> a = fastJsonResponse.mo21162a();
            zakVar.m21129a(cls, a);
            for (String str : a.keySet()) {
                FastJsonResponse.Field<?, ?> field = a.get(str);
                Class<? extends FastJsonResponse> cls2 = field.f21685g;
                if (cls2 != null) {
                    try {
                        m21148a(zakVar, (FastJsonResponse) cls2.newInstance());
                    } catch (IllegalAccessException e) {
                        String valueOf = String.valueOf(field.f21685g.getCanonicalName());
                        throw new IllegalStateException(valueOf.length() != 0 ? "Could not access object of type ".concat(valueOf) : new String("Could not access object of type "), e);
                    } catch (InstantiationException e2) {
                        String valueOf2 = String.valueOf(field.f21685g.getCanonicalName());
                        throw new IllegalStateException(valueOf2.length() != 0 ? "Could not instantiate an object of type ".concat(valueOf2) : new String("Could not instantiate an object of type "), e2);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public SafeParcelResponse(@SafeParcelable.Param(m21351id = 1) int i, @SafeParcelable.Param(m21351id = 2) Parcel parcel, @SafeParcelable.Param(m21351id = 3) zak zakVar) {
        this.f21710a = i;
        this.f21711b = (Parcel) C3156aa.m21635a(parcel);
        this.f21712c = 2;
        this.f21713d = zakVar;
        zak zakVar2 = this.f21713d;
        if (zakVar2 == null) {
            this.f21714e = null;
        } else {
            this.f21714e = zakVar2.m21126c();
        }
        this.f21715f = 2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zak zakVar;
        int a = C3253a.m21349a(parcel);
        C3253a.m21343a(parcel, 1, this.f21710a);
        C3253a.m21339a(parcel, 2, m21141c(), false);
        int i2 = this.f21712c;
        switch (i2) {
            case 0:
                zakVar = null;
                break;
            case 1:
                zakVar = this.f21713d;
                break;
            case 2:
                zakVar = this.f21713d;
                break;
            default:
                StringBuilder sb = new StringBuilder(34);
                sb.append("Invalid creation type: ");
                sb.append(i2);
                throw new IllegalStateException(sb.toString());
        }
        C3253a.m21338a(parcel, 3, (Parcelable) zakVar, i, false);
        C3253a.m21348a(parcel, a);
    }

    /* renamed from: c */
    private final Parcel m21141c() {
        switch (this.f21715f) {
            case 0:
                this.f21716g = C3253a.m21349a(this.f21711b);
            case 1:
                C3253a.m21348a(this.f21711b, this.f21716g);
                this.f21715f = 2;
                break;
        }
        return this.f21711b;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: a */
    public Map<String, FastJsonResponse.Field<?, ?>> mo21162a() {
        zak zakVar = this.f21713d;
        if (zakVar == null) {
            return null;
        }
        return zakVar.m21128a(this.f21714e);
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: a */
    public Object mo21147a(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: b */
    public boolean mo21142b(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    /* renamed from: c */
    private final void m21140c(FastJsonResponse.Field<?, ?> field) {
        if (field.f21684f != -1) {
            Parcel parcel = this.f21711b;
            if (parcel != null) {
                switch (this.f21715f) {
                    case 0:
                        this.f21716g = C3253a.m21349a(parcel);
                        this.f21715f = 1;
                        return;
                    case 1:
                        return;
                    case 2:
                        throw new IllegalStateException("Attempted to parse JSON with a SafeParcelResponse object that is already filled with data.");
                    default:
                        throw new IllegalStateException("Unknown parse state in SafeParcelResponse.");
                }
            } else {
                throw new IllegalStateException("Internal Parcel object is null.");
            }
        } else {
            throw new IllegalStateException("Field does not have a valid safe parcelable field id.");
        }
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: a */
    protected void mo21159a(FastJsonResponse.Field<?, ?> field, String str, int i) {
        m21140c(field);
        C3253a.m21343a(this.f21711b, field.m21210b(), i);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: a */
    protected final void mo21153a(FastJsonResponse.Field<?, ?> field, String str, ArrayList<Integer> arrayList) {
        m21140c(field);
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = arrayList.get(i).intValue();
        }
        C3253a.m21318a(this.f21711b, field.m21210b(), iArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: a */
    protected final void mo21154a(FastJsonResponse.Field<?, ?> field, String str, BigInteger bigInteger) {
        m21140c(field);
        C3253a.m21326a(this.f21711b, field.m21210b(), bigInteger, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: b */
    protected final void mo21143b(FastJsonResponse.Field<?, ?> field, String str, ArrayList<BigInteger> arrayList) {
        m21140c(field);
        int size = arrayList.size();
        BigInteger[] bigIntegerArr = new BigInteger[size];
        for (int i = 0; i < size; i++) {
            bigIntegerArr[i] = arrayList.get(i);
        }
        C3253a.m21311a(this.f21711b, field.m21210b(), bigIntegerArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: a */
    protected void mo21158a(FastJsonResponse.Field<?, ?> field, String str, long j) {
        m21140c(field);
        C3253a.m21342a(this.f21711b, field.m21210b(), j);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: c */
    protected final void mo21139c(FastJsonResponse.Field<?, ?> field, String str, ArrayList<Long> arrayList) {
        m21140c(field);
        int size = arrayList.size();
        long[] jArr = new long[size];
        for (int i = 0; i < size; i++) {
            jArr[i] = arrayList.get(i).longValue();
        }
        C3253a.m21317a(this.f21711b, field.m21210b(), jArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: a */
    protected final void mo21160a(FastJsonResponse.Field<?, ?> field, String str, float f) {
        m21140c(field);
        C3253a.m21344a(this.f21711b, field.m21210b(), f);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: d */
    protected final void mo21138d(FastJsonResponse.Field<?, ?> field, String str, ArrayList<Float> arrayList) {
        m21140c(field);
        int size = arrayList.size();
        float[] fArr = new float[size];
        for (int i = 0; i < size; i++) {
            fArr[i] = arrayList.get(i).floatValue();
        }
        C3253a.m21319a(this.f21711b, field.m21210b(), fArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: a */
    protected final void mo21161a(FastJsonResponse.Field<?, ?> field, String str, double d) {
        m21140c(field);
        C3253a.m21345a(this.f21711b, field.m21210b(), d);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: e */
    protected final void mo21137e(FastJsonResponse.Field<?, ?> field, String str, ArrayList<Double> arrayList) {
        m21140c(field);
        int size = arrayList.size();
        double[] dArr = new double[size];
        for (int i = 0; i < size; i++) {
            dArr[i] = arrayList.get(i).doubleValue();
        }
        C3253a.m21320a(this.f21711b, field.m21210b(), dArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: a */
    protected final void mo21155a(FastJsonResponse.Field<?, ?> field, String str, BigDecimal bigDecimal) {
        m21140c(field);
        C3253a.m21327a(this.f21711b, field.m21210b(), bigDecimal, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: f */
    protected final void mo21136f(FastJsonResponse.Field<?, ?> field, String str, ArrayList<BigDecimal> arrayList) {
        m21140c(field);
        int size = arrayList.size();
        BigDecimal[] bigDecimalArr = new BigDecimal[size];
        for (int i = 0; i < size; i++) {
            bigDecimalArr[i] = arrayList.get(i);
        }
        C3253a.m21312a(this.f21711b, field.m21210b(), bigDecimalArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: a */
    protected void mo21151a(FastJsonResponse.Field<?, ?> field, String str, boolean z) {
        m21140c(field);
        C3253a.m21323a(this.f21711b, field.m21210b(), z);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: g */
    protected final void mo21135g(FastJsonResponse.Field<?, ?> field, String str, ArrayList<Boolean> arrayList) {
        m21140c(field);
        int size = arrayList.size();
        boolean[] zArr = new boolean[size];
        for (int i = 0; i < size; i++) {
            zArr[i] = arrayList.get(i).booleanValue();
        }
        C3253a.m21310a(this.f21711b, field.m21210b(), zArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: a */
    protected void mo21156a(FastJsonResponse.Field<?, ?> field, String str, String str2) {
        m21140c(field);
        C3253a.m21328a(this.f21711b, field.m21210b(), str2, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: h */
    protected void mo21134h(FastJsonResponse.Field<?, ?> field, String str, ArrayList<String> arrayList) {
        m21140c(field);
        int size = arrayList.size();
        String[] strArr = new String[size];
        for (int i = 0; i < size; i++) {
            strArr[i] = arrayList.get(i);
        }
        C3253a.m21313a(this.f21711b, field.m21210b(), strArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: a */
    protected void mo21150a(FastJsonResponse.Field<?, ?> field, String str, byte[] bArr) {
        m21140c(field);
        C3253a.m21322a(this.f21711b, field.m21210b(), bArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: a */
    protected final void mo21152a(FastJsonResponse.Field<?, ?> field, String str, Map<String, String> map) {
        m21140c(field);
        Bundle bundle = new Bundle();
        for (String str2 : map.keySet()) {
            bundle.putString(str2, map.get(str2));
        }
        C3253a.m21341a(this.f21711b, field.m21210b(), bundle, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: a */
    public <T extends FastJsonResponse> void mo21157a(FastJsonResponse.Field<?, ?> field, String str, T t) {
        m21140c(field);
        C3253a.m21339a(this.f21711b, field.m21210b(), ((SafeParcelResponse) t).m21141c(), true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: i */
    public <T extends FastJsonResponse> void mo21133i(FastJsonResponse.Field<?, ?> field, String str, ArrayList<T> arrayList) {
        m21140c(field);
        ArrayList arrayList2 = new ArrayList();
        arrayList.size();
        ArrayList<T> arrayList3 = arrayList;
        int size = arrayList3.size();
        int i = 0;
        while (i < size) {
            T t = arrayList3.get(i);
            i++;
            arrayList2.add(((SafeParcelResponse) t).m21141c());
        }
        C3253a.m21291i(this.f21711b, field.m21210b(), arrayList2, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public String toString() {
        C3156aa.m21634a(this.f21713d, "Cannot convert to JSON on client side.");
        Parcel c = m21141c();
        c.setDataPosition(0);
        StringBuilder sb = new StringBuilder(100);
        m21144a(sb, this.f21713d.m21128a(this.f21714e), c);
        return sb.toString();
    }

    /* renamed from: a */
    private final void m21144a(StringBuilder sb, Map<String, FastJsonResponse.Field<?, ?>> map, Parcel parcel) {
        SparseArray sparseArray = new SparseArray();
        for (Map.Entry<String, FastJsonResponse.Field<?, ?>> entry : map.entrySet()) {
            sparseArray.put(entry.getValue().m21210b(), entry);
        }
        sb.append('{');
        int b = SafeParcelReader.m21381b(parcel);
        boolean z = false;
        while (parcel.dataPosition() < b) {
            int a = SafeParcelReader.m21387a(parcel);
            Map.Entry entry2 = (Map.Entry) sparseArray.get(SafeParcelReader.m21388a(a));
            if (entry2 != null) {
                if (z) {
                    sb.append(",");
                }
                FastJsonResponse.Field<?, ?> field = (FastJsonResponse.Field) entry2.getValue();
                sb.append("\"");
                sb.append((String) entry2.getKey());
                sb.append("\":");
                if (field.m21206c()) {
                    switch (field.f21681c) {
                        case 0:
                            m21145a(sb, field, m21236a(field, Integer.valueOf(SafeParcelReader.m21371h(parcel, a))));
                            break;
                        case 1:
                            m21145a(sb, field, m21236a((FastJsonResponse.Field<Object, O>) field, (Object) SafeParcelReader.m21367l(parcel, a)));
                            break;
                        case 2:
                            m21145a(sb, field, m21236a(field, Long.valueOf(SafeParcelReader.m21369j(parcel, a))));
                            break;
                        case 3:
                            m21145a(sb, field, m21236a(field, Float.valueOf(SafeParcelReader.m21366m(parcel, a))));
                            break;
                        case 4:
                            m21145a(sb, field, m21236a(field, Double.valueOf(SafeParcelReader.m21364o(parcel, a))));
                            break;
                        case 5:
                            m21145a(sb, field, m21236a((FastJsonResponse.Field<Object, O>) field, (Object) SafeParcelReader.m21362q(parcel, a)));
                            break;
                        case 6:
                            m21145a(sb, field, m21236a(field, Boolean.valueOf(SafeParcelReader.m21378c(parcel, a))));
                            break;
                        case 7:
                            m21145a(sb, field, m21236a((FastJsonResponse.Field<Object, O>) field, (Object) SafeParcelReader.m21361r(parcel, a)));
                            break;
                        case 8:
                        case 9:
                            m21145a(sb, field, m21236a((FastJsonResponse.Field<Object, O>) field, (Object) SafeParcelReader.m21358u(parcel, a)));
                            break;
                        case 10:
                            Bundle t = SafeParcelReader.m21359t(parcel, a);
                            HashMap hashMap = new HashMap();
                            for (String str : t.keySet()) {
                                hashMap.put(str, t.getString(str));
                            }
                            m21145a(sb, field, m21236a((FastJsonResponse.Field<Object, O>) field, (Object) hashMap));
                            break;
                        case 11:
                            throw new IllegalArgumentException("Method does not accept concrete type.");
                        default:
                            int i = field.f21681c;
                            StringBuilder sb2 = new StringBuilder(36);
                            sb2.append("Unknown field out type = ");
                            sb2.append(i);
                            throw new IllegalArgumentException(sb2.toString());
                    }
                } else if (field.f21682d) {
                    sb.append("[");
                    switch (field.f21681c) {
                        case 0:
                            C3315b.m21073a(sb, SafeParcelReader.m21354y(parcel, a));
                            break;
                        case 1:
                            C3315b.m21071a(sb, SafeParcelReader.m21414A(parcel, a));
                            break;
                        case 2:
                            C3315b.m21072a(sb, SafeParcelReader.m21353z(parcel, a));
                            break;
                        case 3:
                            C3315b.m21074a(sb, SafeParcelReader.m21413B(parcel, a));
                            break;
                        case 4:
                            C3315b.m21075a(sb, SafeParcelReader.m21412C(parcel, a));
                            break;
                        case 5:
                            C3315b.m21071a(sb, SafeParcelReader.m21411D(parcel, a));
                            break;
                        case 6:
                            C3315b.m21069a(sb, SafeParcelReader.m21356w(parcel, a));
                            break;
                        case 7:
                            C3315b.m21070a(sb, SafeParcelReader.m21410E(parcel, a));
                            break;
                        case 8:
                        case 9:
                        case 10:
                            throw new UnsupportedOperationException("List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported");
                        case 11:
                            Parcel[] X = SafeParcelReader.m21391X(parcel, a);
                            int length = X.length;
                            for (int i2 = 0; i2 < length; i2++) {
                                if (i2 > 0) {
                                    sb.append(",");
                                }
                                X[i2].setDataPosition(0);
                                m21144a(sb, field.m21202e(), X[i2]);
                            }
                            break;
                        default:
                            throw new IllegalStateException("Unknown field type out.");
                    }
                    sb.append("]");
                } else {
                    switch (field.f21681c) {
                        case 0:
                            sb.append(SafeParcelReader.m21371h(parcel, a));
                            break;
                        case 1:
                            sb.append(SafeParcelReader.m21367l(parcel, a));
                            break;
                        case 2:
                            sb.append(SafeParcelReader.m21369j(parcel, a));
                            break;
                        case 3:
                            sb.append(SafeParcelReader.m21366m(parcel, a));
                            break;
                        case 4:
                            sb.append(SafeParcelReader.m21364o(parcel, a));
                            break;
                        case 5:
                            sb.append(SafeParcelReader.m21362q(parcel, a));
                            break;
                        case 6:
                            sb.append(SafeParcelReader.m21378c(parcel, a));
                            break;
                        case 7:
                            String r = SafeParcelReader.m21361r(parcel, a);
                            sb.append("\"");
                            sb.append(C3331r.m20998b(r));
                            sb.append("\"");
                            break;
                        case 8:
                            byte[] u = SafeParcelReader.m21358u(parcel, a);
                            sb.append("\"");
                            sb.append(C3316c.m21058a(u));
                            sb.append("\"");
                            break;
                        case 9:
                            byte[] u2 = SafeParcelReader.m21358u(parcel, a);
                            sb.append("\"");
                            sb.append(C3316c.m21056b(u2));
                            sb.append("\"");
                            break;
                        case 10:
                            Bundle t2 = SafeParcelReader.m21359t(parcel, a);
                            Set<String> keySet = t2.keySet();
                            keySet.size();
                            sb.append("{");
                            boolean z2 = true;
                            for (String str2 : keySet) {
                                if (!z2) {
                                    sb.append(",");
                                }
                                sb.append("\"");
                                sb.append(str2);
                                sb.append("\"");
                                sb.append(":");
                                sb.append("\"");
                                sb.append(C3331r.m20998b(t2.getString(str2)));
                                sb.append("\"");
                                z2 = false;
                            }
                            sb.append(C1705g.f11538d);
                            break;
                        case 11:
                            Parcel W = SafeParcelReader.m21392W(parcel, a);
                            W.setDataPosition(0);
                            m21144a(sb, field.m21202e(), W);
                            break;
                        default:
                            throw new IllegalStateException("Unknown field type out");
                    }
                }
                z = true;
            }
        }
        if (parcel.dataPosition() == b) {
            sb.append('}');
            return;
        }
        StringBuilder sb3 = new StringBuilder(37);
        sb3.append("Overread allowed size end=");
        sb3.append(b);
        throw new SafeParcelReader.ParseException(sb3.toString(), parcel);
    }

    /* renamed from: a */
    private final void m21145a(StringBuilder sb, FastJsonResponse.Field<?, ?> field, Object obj) {
        if (field.f21680b) {
            ArrayList arrayList = (ArrayList) obj;
            sb.append("[");
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (i != 0) {
                    sb.append(",");
                }
                m21146a(sb, field.f21679a, arrayList.get(i));
            }
            sb.append("]");
            return;
        }
        m21146a(sb, field.f21679a, obj);
    }

    /* renamed from: a */
    private static void m21146a(StringBuilder sb, int i, Object obj) {
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                sb.append(obj);
                return;
            case 7:
                sb.append("\"");
                sb.append(C3331r.m20998b(obj.toString()));
                sb.append("\"");
                return;
            case 8:
                sb.append("\"");
                sb.append(C3316c.m21058a((byte[]) obj));
                sb.append("\"");
                return;
            case 9:
                sb.append("\"");
                sb.append(C3316c.m21056b((byte[]) obj));
                sb.append("\"");
                return;
            case 10:
                C3332s.m20997a(sb, (HashMap) obj);
                return;
            case 11:
                throw new IllegalArgumentException("Method does not accept concrete type.");
            default:
                StringBuilder sb2 = new StringBuilder(26);
                sb2.append("Unknown type = ");
                sb2.append(i);
                throw new IllegalArgumentException(sb2.toString());
        }
    }
}
