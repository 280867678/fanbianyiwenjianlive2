package com.google.android.gms.common.server.response;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.alipay.sdk.util.C1493g;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.internal.safeparcel.C2890a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.common.util.C2952b;
import com.google.android.gms.common.util.C2953c;
import com.google.android.gms.common.util.C2968r;
import com.google.android.gms.common.util.C2969s;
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
    public static final Parcelable.Creator<SafeParcelResponse> CREATOR = new C2931m();
    @SafeParcelable.VersionField(getter = "getVersionCode", m18765id = 1)

    /* renamed from: a */
    private final int f19684a;
    @SafeParcelable.Field(getter = "getParcel", m18767id = 2)

    /* renamed from: b */
    private final Parcel f19685b;

    /* renamed from: c */
    private final int f19686c;
    @SafeParcelable.Field(getter = "getFieldMappingDictionary", m18767id = 3)

    /* renamed from: d */
    private final zak f19687d;

    /* renamed from: e */
    private final String f19688e;

    /* renamed from: f */
    private int f19689f;

    /* renamed from: g */
    private int f19690g;

    public SafeParcelResponse(zak zakVar, String str) {
        this.f19684a = 1;
        this.f19685b = Parcel.obtain();
        this.f19686c = 0;
        this.f19687d = (zak) C2793aa.m19050a(zakVar);
        this.f19688e = (String) C2793aa.m19050a(str);
        this.f19689f = 0;
    }

    private SafeParcelResponse(SafeParcelable safeParcelable, zak zakVar, String str) {
        this.f19684a = 1;
        this.f19685b = Parcel.obtain();
        safeParcelable.writeToParcel(this.f19685b, 0);
        this.f19686c = 1;
        this.f19687d = (zak) C2793aa.m19050a(zakVar);
        this.f19688e = (String) C2793aa.m19050a(str);
        this.f19689f = 2;
    }

    @KeepForSdk
    /* renamed from: a */
    public static <T extends FastJsonResponse & SafeParcelable> SafeParcelResponse m18564a(T t) {
        String canonicalName = t.getClass().getCanonicalName();
        zak zakVar = new zak(t.getClass());
        m18563a(zakVar, t);
        zakVar.m18542b();
        zakVar.m18546a();
        return new SafeParcelResponse(t, zakVar, canonicalName);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private static void m18563a(zak zakVar, FastJsonResponse fastJsonResponse) {
        Class<?> cls = fastJsonResponse.getClass();
        if (!zakVar.m18545a((Class<? extends FastJsonResponse>) cls)) {
            Map<String, FastJsonResponse.Field<?, ?>> a = fastJsonResponse.mo18577a();
            zakVar.m18544a(cls, a);
            for (String str : a.keySet()) {
                FastJsonResponse.Field<?, ?> field = a.get(str);
                Class<? extends FastJsonResponse> cls2 = field.f19659g;
                if (cls2 != null) {
                    try {
                        m18563a(zakVar, (FastJsonResponse) cls2.newInstance());
                    } catch (IllegalAccessException e) {
                        String valueOf = String.valueOf(field.f19659g.getCanonicalName());
                        throw new IllegalStateException(valueOf.length() != 0 ? "Could not access object of type ".concat(valueOf) : new String("Could not access object of type "), e);
                    } catch (InstantiationException e2) {
                        String valueOf2 = String.valueOf(field.f19659g.getCanonicalName());
                        throw new IllegalStateException(valueOf2.length() != 0 ? "Could not instantiate an object of type ".concat(valueOf2) : new String("Could not instantiate an object of type "), e2);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public SafeParcelResponse(@SafeParcelable.Param(m18766id = 1) int i, @SafeParcelable.Param(m18766id = 2) Parcel parcel, @SafeParcelable.Param(m18766id = 3) zak zakVar) {
        this.f19684a = i;
        this.f19685b = (Parcel) C2793aa.m19050a(parcel);
        this.f19686c = 2;
        this.f19687d = zakVar;
        zak zakVar2 = this.f19687d;
        if (zakVar2 == null) {
            this.f19688e = null;
        } else {
            this.f19688e = zakVar2.m18541c();
        }
        this.f19689f = 2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zak zakVar;
        int a = C2890a.m18764a(parcel);
        C2890a.m18758a(parcel, 1, this.f19684a);
        C2890a.m18754a(parcel, 2, m18556c(), false);
        int i2 = this.f19686c;
        switch (i2) {
            case 0:
                zakVar = null;
                break;
            case 1:
                zakVar = this.f19687d;
                break;
            case 2:
                zakVar = this.f19687d;
                break;
            default:
                StringBuilder sb = new StringBuilder(34);
                sb.append("Invalid creation type: ");
                sb.append(i2);
                throw new IllegalStateException(sb.toString());
        }
        C2890a.m18753a(parcel, 3, (Parcelable) zakVar, i, false);
        C2890a.m18763a(parcel, a);
    }

    /* renamed from: c */
    private final Parcel m18556c() {
        switch (this.f19689f) {
            case 0:
                this.f19690g = C2890a.m18764a(this.f19685b);
            case 1:
                C2890a.m18763a(this.f19685b, this.f19690g);
                this.f19689f = 2;
                break;
        }
        return this.f19685b;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: a */
    public Map<String, FastJsonResponse.Field<?, ?>> mo18577a() {
        zak zakVar = this.f19687d;
        if (zakVar == null) {
            return null;
        }
        return zakVar.m18543a(this.f19688e);
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: a */
    public Object mo18562a(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: b */
    public boolean mo18557b(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    /* renamed from: c */
    private final void m18555c(FastJsonResponse.Field<?, ?> field) {
        if (field.f19658f != -1) {
            Parcel parcel = this.f19685b;
            if (parcel != null) {
                switch (this.f19689f) {
                    case 0:
                        this.f19690g = C2890a.m18764a(parcel);
                        this.f19689f = 1;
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
    protected void mo18574a(FastJsonResponse.Field<?, ?> field, String str, int i) {
        m18555c(field);
        C2890a.m18758a(this.f19685b, field.m18625b(), i);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: a */
    protected final void mo18568a(FastJsonResponse.Field<?, ?> field, String str, ArrayList<Integer> arrayList) {
        m18555c(field);
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = arrayList.get(i).intValue();
        }
        C2890a.m18733a(this.f19685b, field.m18625b(), iArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: a */
    protected final void mo18569a(FastJsonResponse.Field<?, ?> field, String str, BigInteger bigInteger) {
        m18555c(field);
        C2890a.m18741a(this.f19685b, field.m18625b(), bigInteger, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: b */
    protected final void mo18558b(FastJsonResponse.Field<?, ?> field, String str, ArrayList<BigInteger> arrayList) {
        m18555c(field);
        int size = arrayList.size();
        BigInteger[] bigIntegerArr = new BigInteger[size];
        for (int i = 0; i < size; i++) {
            bigIntegerArr[i] = arrayList.get(i);
        }
        C2890a.m18726a(this.f19685b, field.m18625b(), bigIntegerArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: a */
    protected void mo18573a(FastJsonResponse.Field<?, ?> field, String str, long j) {
        m18555c(field);
        C2890a.m18757a(this.f19685b, field.m18625b(), j);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: c */
    protected final void mo18554c(FastJsonResponse.Field<?, ?> field, String str, ArrayList<Long> arrayList) {
        m18555c(field);
        int size = arrayList.size();
        long[] jArr = new long[size];
        for (int i = 0; i < size; i++) {
            jArr[i] = arrayList.get(i).longValue();
        }
        C2890a.m18732a(this.f19685b, field.m18625b(), jArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: a */
    protected final void mo18575a(FastJsonResponse.Field<?, ?> field, String str, float f) {
        m18555c(field);
        C2890a.m18759a(this.f19685b, field.m18625b(), f);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: d */
    protected final void mo18553d(FastJsonResponse.Field<?, ?> field, String str, ArrayList<Float> arrayList) {
        m18555c(field);
        int size = arrayList.size();
        float[] fArr = new float[size];
        for (int i = 0; i < size; i++) {
            fArr[i] = arrayList.get(i).floatValue();
        }
        C2890a.m18734a(this.f19685b, field.m18625b(), fArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: a */
    protected final void mo18576a(FastJsonResponse.Field<?, ?> field, String str, double d) {
        m18555c(field);
        C2890a.m18760a(this.f19685b, field.m18625b(), d);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: e */
    protected final void mo18552e(FastJsonResponse.Field<?, ?> field, String str, ArrayList<Double> arrayList) {
        m18555c(field);
        int size = arrayList.size();
        double[] dArr = new double[size];
        for (int i = 0; i < size; i++) {
            dArr[i] = arrayList.get(i).doubleValue();
        }
        C2890a.m18735a(this.f19685b, field.m18625b(), dArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: a */
    protected final void mo18570a(FastJsonResponse.Field<?, ?> field, String str, BigDecimal bigDecimal) {
        m18555c(field);
        C2890a.m18742a(this.f19685b, field.m18625b(), bigDecimal, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: f */
    protected final void mo18551f(FastJsonResponse.Field<?, ?> field, String str, ArrayList<BigDecimal> arrayList) {
        m18555c(field);
        int size = arrayList.size();
        BigDecimal[] bigDecimalArr = new BigDecimal[size];
        for (int i = 0; i < size; i++) {
            bigDecimalArr[i] = arrayList.get(i);
        }
        C2890a.m18727a(this.f19685b, field.m18625b(), bigDecimalArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: a */
    protected void mo18566a(FastJsonResponse.Field<?, ?> field, String str, boolean z) {
        m18555c(field);
        C2890a.m18738a(this.f19685b, field.m18625b(), z);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: g */
    protected final void mo18550g(FastJsonResponse.Field<?, ?> field, String str, ArrayList<Boolean> arrayList) {
        m18555c(field);
        int size = arrayList.size();
        boolean[] zArr = new boolean[size];
        for (int i = 0; i < size; i++) {
            zArr[i] = arrayList.get(i).booleanValue();
        }
        C2890a.m18725a(this.f19685b, field.m18625b(), zArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: a */
    protected void mo18571a(FastJsonResponse.Field<?, ?> field, String str, String str2) {
        m18555c(field);
        C2890a.m18743a(this.f19685b, field.m18625b(), str2, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: h */
    protected void mo18549h(FastJsonResponse.Field<?, ?> field, String str, ArrayList<String> arrayList) {
        m18555c(field);
        int size = arrayList.size();
        String[] strArr = new String[size];
        for (int i = 0; i < size; i++) {
            strArr[i] = arrayList.get(i);
        }
        C2890a.m18728a(this.f19685b, field.m18625b(), strArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: a */
    protected void mo18565a(FastJsonResponse.Field<?, ?> field, String str, byte[] bArr) {
        m18555c(field);
        C2890a.m18737a(this.f19685b, field.m18625b(), bArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: a */
    protected final void mo18567a(FastJsonResponse.Field<?, ?> field, String str, Map<String, String> map) {
        m18555c(field);
        Bundle bundle = new Bundle();
        for (String str2 : map.keySet()) {
            bundle.putString(str2, map.get(str2));
        }
        C2890a.m18756a(this.f19685b, field.m18625b(), bundle, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: a */
    public <T extends FastJsonResponse> void mo18572a(FastJsonResponse.Field<?, ?> field, String str, T t) {
        m18555c(field);
        C2890a.m18754a(this.f19685b, field.m18625b(), ((SafeParcelResponse) t).m18556c(), true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: i */
    public <T extends FastJsonResponse> void mo18548i(FastJsonResponse.Field<?, ?> field, String str, ArrayList<T> arrayList) {
        m18555c(field);
        ArrayList arrayList2 = new ArrayList();
        arrayList.size();
        ArrayList<T> arrayList3 = arrayList;
        int size = arrayList3.size();
        int i = 0;
        while (i < size) {
            T t = arrayList3.get(i);
            i++;
            arrayList2.add(((SafeParcelResponse) t).m18556c());
        }
        C2890a.m18706i(this.f19685b, field.m18625b(), arrayList2, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public String toString() {
        C2793aa.m19049a(this.f19687d, "Cannot convert to JSON on client side.");
        Parcel c = m18556c();
        c.setDataPosition(0);
        StringBuilder sb = new StringBuilder(100);
        m18559a(sb, this.f19687d.m18543a(this.f19688e), c);
        return sb.toString();
    }

    /* renamed from: a */
    private final void m18559a(StringBuilder sb, Map<String, FastJsonResponse.Field<?, ?>> map, Parcel parcel) {
        SparseArray sparseArray = new SparseArray();
        for (Map.Entry<String, FastJsonResponse.Field<?, ?>> entry : map.entrySet()) {
            sparseArray.put(entry.getValue().m18625b(), entry);
        }
        sb.append('{');
        int b = SafeParcelReader.m18796b(parcel);
        boolean z = false;
        while (parcel.dataPosition() < b) {
            int a = SafeParcelReader.m18802a(parcel);
            Map.Entry entry2 = (Map.Entry) sparseArray.get(SafeParcelReader.m18803a(a));
            if (entry2 != null) {
                if (z) {
                    sb.append(",");
                }
                FastJsonResponse.Field<?, ?> field = (FastJsonResponse.Field) entry2.getValue();
                sb.append("\"");
                sb.append((String) entry2.getKey());
                sb.append("\":");
                if (field.m18621c()) {
                    switch (field.f19655c) {
                        case 0:
                            m18560a(sb, field, m18651a(field, Integer.valueOf(SafeParcelReader.m18786h(parcel, a))));
                            break;
                        case 1:
                            m18560a(sb, field, m18651a((FastJsonResponse.Field<Object, O>) field, (Object) SafeParcelReader.m18782l(parcel, a)));
                            break;
                        case 2:
                            m18560a(sb, field, m18651a(field, Long.valueOf(SafeParcelReader.m18784j(parcel, a))));
                            break;
                        case 3:
                            m18560a(sb, field, m18651a(field, Float.valueOf(SafeParcelReader.m18781m(parcel, a))));
                            break;
                        case 4:
                            m18560a(sb, field, m18651a(field, Double.valueOf(SafeParcelReader.m18779o(parcel, a))));
                            break;
                        case 5:
                            m18560a(sb, field, m18651a((FastJsonResponse.Field<Object, O>) field, (Object) SafeParcelReader.m18777q(parcel, a)));
                            break;
                        case 6:
                            m18560a(sb, field, m18651a(field, Boolean.valueOf(SafeParcelReader.m18793c(parcel, a))));
                            break;
                        case 7:
                            m18560a(sb, field, m18651a((FastJsonResponse.Field<Object, O>) field, (Object) SafeParcelReader.m18776r(parcel, a)));
                            break;
                        case 8:
                        case 9:
                            m18560a(sb, field, m18651a((FastJsonResponse.Field<Object, O>) field, (Object) SafeParcelReader.m18773u(parcel, a)));
                            break;
                        case 10:
                            Bundle t = SafeParcelReader.m18774t(parcel, a);
                            HashMap hashMap = new HashMap();
                            for (String str : t.keySet()) {
                                hashMap.put(str, t.getString(str));
                            }
                            m18560a(sb, field, m18651a((FastJsonResponse.Field<Object, O>) field, (Object) hashMap));
                            break;
                        case 11:
                            throw new IllegalArgumentException("Method does not accept concrete type.");
                        default:
                            int i = field.f19655c;
                            StringBuilder sb2 = new StringBuilder(36);
                            sb2.append("Unknown field out type = ");
                            sb2.append(i);
                            throw new IllegalArgumentException(sb2.toString());
                    }
                } else if (field.f19656d) {
                    sb.append("[");
                    switch (field.f19655c) {
                        case 0:
                            C2952b.m18488a(sb, SafeParcelReader.m18769y(parcel, a));
                            break;
                        case 1:
                            C2952b.m18486a(sb, SafeParcelReader.m18829A(parcel, a));
                            break;
                        case 2:
                            C2952b.m18487a(sb, SafeParcelReader.m18768z(parcel, a));
                            break;
                        case 3:
                            C2952b.m18489a(sb, SafeParcelReader.m18828B(parcel, a));
                            break;
                        case 4:
                            C2952b.m18490a(sb, SafeParcelReader.m18827C(parcel, a));
                            break;
                        case 5:
                            C2952b.m18486a(sb, SafeParcelReader.m18826D(parcel, a));
                            break;
                        case 6:
                            C2952b.m18484a(sb, SafeParcelReader.m18771w(parcel, a));
                            break;
                        case 7:
                            C2952b.m18485a(sb, SafeParcelReader.m18825E(parcel, a));
                            break;
                        case 8:
                        case 9:
                        case 10:
                            throw new UnsupportedOperationException("List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported");
                        case 11:
                            Parcel[] X = SafeParcelReader.m18806X(parcel, a);
                            int length = X.length;
                            for (int i2 = 0; i2 < length; i2++) {
                                if (i2 > 0) {
                                    sb.append(",");
                                }
                                X[i2].setDataPosition(0);
                                m18559a(sb, field.m18617e(), X[i2]);
                            }
                            break;
                        default:
                            throw new IllegalStateException("Unknown field type out.");
                    }
                    sb.append("]");
                } else {
                    switch (field.f19655c) {
                        case 0:
                            sb.append(SafeParcelReader.m18786h(parcel, a));
                            break;
                        case 1:
                            sb.append(SafeParcelReader.m18782l(parcel, a));
                            break;
                        case 2:
                            sb.append(SafeParcelReader.m18784j(parcel, a));
                            break;
                        case 3:
                            sb.append(SafeParcelReader.m18781m(parcel, a));
                            break;
                        case 4:
                            sb.append(SafeParcelReader.m18779o(parcel, a));
                            break;
                        case 5:
                            sb.append(SafeParcelReader.m18777q(parcel, a));
                            break;
                        case 6:
                            sb.append(SafeParcelReader.m18793c(parcel, a));
                            break;
                        case 7:
                            String r = SafeParcelReader.m18776r(parcel, a);
                            sb.append("\"");
                            sb.append(C2968r.m18413b(r));
                            sb.append("\"");
                            break;
                        case 8:
                            byte[] u = SafeParcelReader.m18773u(parcel, a);
                            sb.append("\"");
                            sb.append(C2953c.m18473a(u));
                            sb.append("\"");
                            break;
                        case 9:
                            byte[] u2 = SafeParcelReader.m18773u(parcel, a);
                            sb.append("\"");
                            sb.append(C2953c.m18471b(u2));
                            sb.append("\"");
                            break;
                        case 10:
                            Bundle t2 = SafeParcelReader.m18774t(parcel, a);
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
                                sb.append(C2968r.m18413b(t2.getString(str2)));
                                sb.append("\"");
                                z2 = false;
                            }
                            sb.append(C1493g.f10008d);
                            break;
                        case 11:
                            Parcel W = SafeParcelReader.m18807W(parcel, a);
                            W.setDataPosition(0);
                            m18559a(sb, field.m18617e(), W);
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
    private final void m18560a(StringBuilder sb, FastJsonResponse.Field<?, ?> field, Object obj) {
        if (field.f19654b) {
            ArrayList arrayList = (ArrayList) obj;
            sb.append("[");
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (i != 0) {
                    sb.append(",");
                }
                m18561a(sb, field.f19653a, arrayList.get(i));
            }
            sb.append("]");
            return;
        }
        m18561a(sb, field.f19653a, obj);
    }

    /* renamed from: a */
    private static void m18561a(StringBuilder sb, int i, Object obj) {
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
                sb.append(C2968r.m18413b(obj.toString()));
                sb.append("\"");
                return;
            case 8:
                sb.append("\"");
                sb.append(C2953c.m18473a((byte[]) obj));
                sb.append("\"");
                return;
            case 9:
                sb.append("\"");
                sb.append(C2953c.m18471b((byte[]) obj));
                sb.append("\"");
                return;
            case 10:
                C2969s.m18412a(sb, (HashMap) obj);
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
