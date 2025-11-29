package com.google.android.gms.common.server.response;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.alipay.sdk.util.g;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.util.b;
import com.google.android.gms.common.util.c;
import com.google.android.gms.common.util.r;
import com.google.android.gms.common.util.s;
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
    public static final Parcelable.Creator<SafeParcelResponse> CREATOR = new m();
    @SafeParcelable.VersionField(getter = "getVersionCode", id = 1)
    private final int o0;
    @SafeParcelable.Field(getter = "getParcel", id = 2)
    private final Parcel p0;
    private final int q0;
    @SafeParcelable.Field(getter = "getFieldMappingDictionary", id = 3)
    private final zak r0;
    private final String s0;
    private int t0;
    private int u0;

    public SafeParcelResponse(zak zakVar, String str) {
        this.o0 = 1;
        this.p0 = Parcel.obtain();
        this.q0 = 0;
        this.r0 = (zak) a0.a(zakVar);
        this.s0 = (String) a0.a(str);
        this.t0 = 0;
    }

    @KeepForSdk
    public static <T extends FastJsonResponse & SafeParcelable> SafeParcelResponse a(T t) {
        String canonicalName = t.getClass().getCanonicalName();
        zak zakVar = new zak(t.getClass());
        a(zakVar, t);
        zakVar.Y();
        zakVar.X();
        return new SafeParcelResponse(t, zakVar, canonicalName);
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0005, code lost:
        if (r0 != 1) goto L_0x001a;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final android.os.Parcel c() {
        /*
            r2 = this;
            int r0 = r2.t0
            if (r0 == 0) goto L_0x0008
            r1 = 1
            if (r0 == r1) goto L_0x0010
            goto L_0x001a
        L_0x0008:
            android.os.Parcel r0 = r2.p0
            int r0 = com.google.android.gms.common.internal.safeparcel.a.a(r0)
            r2.u0 = r0
        L_0x0010:
            android.os.Parcel r0 = r2.p0
            int r1 = r2.u0
            com.google.android.gms.common.internal.safeparcel.a.a(r0, r1)
            r0 = 2
            r2.t0 = r0
        L_0x001a:
            android.os.Parcel r0 = r2.p0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.SafeParcelResponse.c():android.os.Parcel");
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    public boolean b(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void d(FastJsonResponse.Field<?, ?> field, String str, ArrayList<BigInteger> arrayList) {
        c(field);
        int size = arrayList.size();
        BigInteger[] bigIntegerArr = new BigInteger[size];
        for (int i = 0; i < size; i++) {
            bigIntegerArr[i] = arrayList.get(i);
        }
        a.a(this.p0, field.X(), bigIntegerArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void e(FastJsonResponse.Field<?, ?> field, String str, ArrayList<Long> arrayList) {
        c(field);
        int size = arrayList.size();
        long[] jArr = new long[size];
        for (int i = 0; i < size; i++) {
            jArr[i] = arrayList.get(i).longValue();
        }
        a.a(this.p0, field.X(), jArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void f(FastJsonResponse.Field<?, ?> field, String str, ArrayList<Float> arrayList) {
        c(field);
        int size = arrayList.size();
        float[] fArr = new float[size];
        for (int i = 0; i < size; i++) {
            fArr[i] = arrayList.get(i).floatValue();
        }
        a.a(this.p0, field.X(), fArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void g(FastJsonResponse.Field<?, ?> field, String str, ArrayList<Double> arrayList) {
        c(field);
        int size = arrayList.size();
        double[] dArr = new double[size];
        for (int i = 0; i < size; i++) {
            dArr[i] = arrayList.get(i).doubleValue();
        }
        a.a(this.p0, field.X(), dArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void h(FastJsonResponse.Field<?, ?> field, String str, ArrayList<BigDecimal> arrayList) {
        c(field);
        int size = arrayList.size();
        BigDecimal[] bigDecimalArr = new BigDecimal[size];
        for (int i = 0; i < size; i++) {
            bigDecimalArr[i] = arrayList.get(i);
        }
        a.a(this.p0, field.X(), bigDecimalArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void i(FastJsonResponse.Field<?, ?> field, String str, ArrayList<Boolean> arrayList) {
        c(field);
        int size = arrayList.size();
        boolean[] zArr = new boolean[size];
        for (int i = 0; i < size; i++) {
            zArr[i] = arrayList.get(i).booleanValue();
        }
        a.a(this.p0, field.X(), zArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public String toString() {
        a0.a(this.r0, "Cannot convert to JSON on client side.");
        Parcel c2 = c();
        c2.setDataPosition(0);
        StringBuilder sb = new StringBuilder(100);
        a(sb, this.r0.e(this.s0), c2);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zak zakVar;
        int a2 = a.a(parcel);
        a.a(parcel, 1, this.o0);
        a.a(parcel, 2, c(), false);
        int i2 = this.q0;
        if (i2 == 0) {
            zakVar = null;
        } else if (i2 == 1) {
            zakVar = this.r0;
        } else if (i2 == 2) {
            zakVar = this.r0;
        } else {
            StringBuilder sb = new StringBuilder(34);
            sb.append("Invalid creation type: ");
            sb.append(i2);
            throw new IllegalStateException(sb.toString());
        }
        a.a(parcel, 3, (Parcelable) zakVar, i, false);
        a.a(parcel, a2);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected void b(FastJsonResponse.Field<?, ?> field, String str, ArrayList<String> arrayList) {
        c(field);
        int size = arrayList.size();
        String[] strArr = new String[size];
        for (int i = 0; i < size; i++) {
            strArr[i] = arrayList.get(i);
        }
        a.a(this.p0, field.X(), strArr, true);
    }

    private final void c(FastJsonResponse.Field<?, ?> field) {
        if (field.u0 != -1) {
            Parcel parcel = this.p0;
            if (parcel != null) {
                int i = this.t0;
                if (i == 0) {
                    this.u0 = a.a(parcel);
                    this.t0 = 1;
                } else if (i == 1) {
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("Unknown parse state in SafeParcelResponse.");
                    }
                    throw new IllegalStateException("Attempted to parse JSON with a SafeParcelResponse object that is already filled with data.");
                }
            } else {
                throw new IllegalStateException("Internal Parcel object is null.");
            }
        } else {
            throw new IllegalStateException("Field does not have a valid safe parcelable field id.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void a(zak zakVar, FastJsonResponse fastJsonResponse) {
        Class<?> cls = fastJsonResponse.getClass();
        if (!zakVar.a(cls)) {
            Map<String, FastJsonResponse.Field<?, ?>> a2 = fastJsonResponse.a();
            zakVar.a(cls, a2);
            for (String str : a2.keySet()) {
                FastJsonResponse.Field<?, ?> field = a2.get(str);
                Class<? extends FastJsonResponse> cls2 = field.v0;
                if (cls2 != null) {
                    try {
                        a(zakVar, (FastJsonResponse) cls2.newInstance());
                    } catch (IllegalAccessException e) {
                        String valueOf = String.valueOf(field.v0.getCanonicalName());
                        throw new IllegalStateException(valueOf.length() != 0 ? "Could not access object of type ".concat(valueOf) : new String("Could not access object of type "), e);
                    } catch (InstantiationException e2) {
                        String valueOf2 = String.valueOf(field.v0.getCanonicalName());
                        throw new IllegalStateException(valueOf2.length() != 0 ? "Could not instantiate an object of type ".concat(valueOf2) : new String("Could not instantiate an object of type "), e2);
                    }
                }
            }
        }
    }

    private SafeParcelResponse(SafeParcelable safeParcelable, zak zakVar, String str) {
        this.o0 = 1;
        this.p0 = Parcel.obtain();
        safeParcelable.writeToParcel(this.p0, 0);
        this.q0 = 1;
        this.r0 = (zak) a0.a(zakVar);
        this.s0 = (String) a0.a(str);
        this.t0 = 2;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void c(FastJsonResponse.Field<?, ?> field, String str, ArrayList<Integer> arrayList) {
        c(field);
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = arrayList.get(i).intValue();
        }
        a.a(this.p0, field.X(), iArr, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public SafeParcelResponse(@SafeParcelable.Param(id = 1) int i, @SafeParcelable.Param(id = 2) Parcel parcel, @SafeParcelable.Param(id = 3) zak zakVar) {
        this.o0 = i;
        this.p0 = (Parcel) a0.a(parcel);
        this.q0 = 2;
        this.r0 = zakVar;
        zak zakVar2 = this.r0;
        if (zakVar2 == null) {
            this.s0 = null;
        } else {
            this.s0 = zakVar2.Z();
        }
        this.t0 = 2;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public Map<String, FastJsonResponse.Field<?, ?>> a() {
        zak zakVar = this.r0;
        if (zakVar == null) {
            return null;
        }
        return zakVar.e(this.s0);
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    public Object a(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected void a(FastJsonResponse.Field<?, ?> field, String str, int i) {
        c(field);
        a.a(this.p0, field.X(), i);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void a(FastJsonResponse.Field<?, ?> field, String str, BigInteger bigInteger) {
        c(field);
        a.a(this.p0, field.X(), bigInteger, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected void a(FastJsonResponse.Field<?, ?> field, String str, long j) {
        c(field);
        a.a(this.p0, field.X(), j);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void a(FastJsonResponse.Field<?, ?> field, String str, float f) {
        c(field);
        a.a(this.p0, field.X(), f);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void a(FastJsonResponse.Field<?, ?> field, String str, double d2) {
        c(field);
        a.a(this.p0, field.X(), d2);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void a(FastJsonResponse.Field<?, ?> field, String str, BigDecimal bigDecimal) {
        c(field);
        a.a(this.p0, field.X(), bigDecimal, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected void a(FastJsonResponse.Field<?, ?> field, String str, boolean z) {
        c(field);
        a.a(this.p0, field.X(), z);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected void a(FastJsonResponse.Field<?, ?> field, String str, String str2) {
        c(field);
        a.a(this.p0, field.X(), str2, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected void a(FastJsonResponse.Field<?, ?> field, String str, byte[] bArr) {
        c(field);
        a.a(this.p0, field.X(), bArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void a(FastJsonResponse.Field<?, ?> field, String str, Map<String, String> map) {
        c(field);
        Bundle bundle = new Bundle();
        for (String str2 : map.keySet()) {
            bundle.putString(str2, map.get(str2));
        }
        a.a(this.p0, field.X(), bundle, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public <T extends FastJsonResponse> void a(FastJsonResponse.Field<?, ?> field, String str, T t) {
        c(field);
        a.a(this.p0, field.X(), ((SafeParcelResponse) t).c(), true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public <T extends FastJsonResponse> void a(FastJsonResponse.Field<?, ?> field, String str, ArrayList<T> arrayList) {
        c(field);
        ArrayList arrayList2 = new ArrayList();
        arrayList.size();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            T t = arrayList.get(i);
            i++;
            arrayList2.add(((SafeParcelResponse) t).c());
        }
        a.h(this.p0, field.X(), arrayList2, true);
    }

    private final void a(StringBuilder sb, Map<String, FastJsonResponse.Field<?, ?>> map, Parcel parcel) {
        SparseArray sparseArray = new SparseArray();
        for (Map.Entry<String, FastJsonResponse.Field<?, ?>> entry : map.entrySet()) {
            sparseArray.put(entry.getValue().X(), entry);
        }
        sb.append('{');
        int b2 = SafeParcelReader.b(parcel);
        boolean z = false;
        while (parcel.dataPosition() < b2) {
            int a2 = SafeParcelReader.a(parcel);
            Map.Entry entry2 = (Map.Entry) sparseArray.get(SafeParcelReader.a(a2));
            if (entry2 != null) {
                if (z) {
                    sb.append(",");
                }
                FastJsonResponse.Field<?, ?> field = (FastJsonResponse.Field) entry2.getValue();
                sb.append("\"");
                sb.append((String) entry2.getKey());
                sb.append("\":");
                if (field.Z()) {
                    int i = field.r0;
                    switch (i) {
                        case 0:
                            a(sb, field, FastJsonResponse.b(field, Integer.valueOf(SafeParcelReader.T(parcel, a2))));
                            break;
                        case 1:
                            a(sb, field, FastJsonResponse.b(field, SafeParcelReader.c(parcel, a2)));
                            break;
                        case 2:
                            a(sb, field, FastJsonResponse.b(field, Long.valueOf(SafeParcelReader.V(parcel, a2))));
                            break;
                        case 3:
                            a(sb, field, FastJsonResponse.b(field, Float.valueOf(SafeParcelReader.Q(parcel, a2))));
                            break;
                        case 4:
                            a(sb, field, FastJsonResponse.b(field, Double.valueOf(SafeParcelReader.O(parcel, a2))));
                            break;
                        case 5:
                            a(sb, field, FastJsonResponse.b(field, SafeParcelReader.a(parcel, a2)));
                            break;
                        case 6:
                            a(sb, field, FastJsonResponse.b(field, Boolean.valueOf(SafeParcelReader.K(parcel, a2))));
                            break;
                        case 7:
                            a(sb, field, FastJsonResponse.b(field, SafeParcelReader.F(parcel, a2)));
                            break;
                        case 8:
                        case 9:
                            a(sb, field, FastJsonResponse.b(field, SafeParcelReader.h(parcel, a2)));
                            break;
                        case 10:
                            Bundle g = SafeParcelReader.g(parcel, a2);
                            HashMap hashMap = new HashMap();
                            for (String str : g.keySet()) {
                                hashMap.put(str, g.getString(str));
                            }
                            a(sb, field, FastJsonResponse.b(field, hashMap));
                            break;
                        case 11:
                            throw new IllegalArgumentException("Method does not accept concrete type.");
                        default:
                            StringBuilder sb2 = new StringBuilder(36);
                            sb2.append("Unknown field out type = ");
                            sb2.append(i);
                            throw new IllegalArgumentException(sb2.toString());
                    }
                } else if (field.s0) {
                    sb.append("[");
                    switch (field.r0) {
                        case 0:
                            b.a(sb, SafeParcelReader.u(parcel, a2));
                            break;
                        case 1:
                            b.a(sb, SafeParcelReader.d(parcel, a2));
                            break;
                        case 2:
                            b.a(sb, SafeParcelReader.w(parcel, a2));
                            break;
                        case 3:
                            b.a(sb, SafeParcelReader.o(parcel, a2));
                            break;
                        case 4:
                            b.a(sb, SafeParcelReader.l(parcel, a2));
                            break;
                        case 5:
                            b.a(sb, SafeParcelReader.b(parcel, a2));
                            break;
                        case 6:
                            b.a(sb, SafeParcelReader.e(parcel, a2));
                            break;
                        case 7:
                            b.a(sb, SafeParcelReader.G(parcel, a2));
                            break;
                        case 8:
                        case 9:
                        case 10:
                            throw new UnsupportedOperationException("List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported");
                        case 11:
                            Parcel[] z2 = SafeParcelReader.z(parcel, a2);
                            int length = z2.length;
                            for (int i2 = 0; i2 < length; i2++) {
                                if (i2 > 0) {
                                    sb.append(",");
                                }
                                z2[i2].setDataPosition(0);
                                a(sb, field.b0(), z2[i2]);
                            }
                            break;
                        default:
                            throw new IllegalStateException("Unknown field type out.");
                    }
                    sb.append("]");
                } else {
                    switch (field.r0) {
                        case 0:
                            sb.append(SafeParcelReader.T(parcel, a2));
                            break;
                        case 1:
                            sb.append(SafeParcelReader.c(parcel, a2));
                            break;
                        case 2:
                            sb.append(SafeParcelReader.V(parcel, a2));
                            break;
                        case 3:
                            sb.append(SafeParcelReader.Q(parcel, a2));
                            break;
                        case 4:
                            sb.append(SafeParcelReader.O(parcel, a2));
                            break;
                        case 5:
                            sb.append(SafeParcelReader.a(parcel, a2));
                            break;
                        case 6:
                            sb.append(SafeParcelReader.K(parcel, a2));
                            break;
                        case 7:
                            String F = SafeParcelReader.F(parcel, a2);
                            sb.append("\"");
                            sb.append(r.a(F));
                            sb.append("\"");
                            break;
                        case 8:
                            byte[] h = SafeParcelReader.h(parcel, a2);
                            sb.append("\"");
                            sb.append(c.a(h));
                            sb.append("\"");
                            break;
                        case 9:
                            byte[] h2 = SafeParcelReader.h(parcel, a2);
                            sb.append("\"");
                            sb.append(c.b(h2));
                            sb.append("\"");
                            break;
                        case 10:
                            Bundle g2 = SafeParcelReader.g(parcel, a2);
                            Set<String> keySet = g2.keySet();
                            keySet.size();
                            sb.append("{");
                            boolean z3 = true;
                            for (String str2 : keySet) {
                                if (!z3) {
                                    sb.append(",");
                                }
                                sb.append("\"");
                                sb.append(str2);
                                sb.append("\"");
                                sb.append(":");
                                sb.append("\"");
                                sb.append(r.a(g2.getString(str2)));
                                sb.append("\"");
                                z3 = false;
                            }
                            sb.append(g.f3195d);
                            break;
                        case 11:
                            Parcel y = SafeParcelReader.y(parcel, a2);
                            y.setDataPosition(0);
                            a(sb, field.b0(), y);
                            break;
                        default:
                            throw new IllegalStateException("Unknown field type out");
                    }
                }
                z = true;
            }
        }
        if (parcel.dataPosition() == b2) {
            sb.append('}');
            return;
        }
        StringBuilder sb3 = new StringBuilder(37);
        sb3.append("Overread allowed size end=");
        sb3.append(b2);
        throw new SafeParcelReader.ParseException(sb3.toString(), parcel);
    }

    private final void a(StringBuilder sb, FastJsonResponse.Field<?, ?> field, Object obj) {
        if (field.q0) {
            ArrayList arrayList = (ArrayList) obj;
            sb.append("[");
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (i != 0) {
                    sb.append(",");
                }
                a(sb, field.p0, arrayList.get(i));
            }
            sb.append("]");
            return;
        }
        a(sb, field.p0, obj);
    }

    private static void a(StringBuilder sb, int i, Object obj) {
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
                sb.append(r.a(obj.toString()));
                sb.append("\"");
                return;
            case 8:
                sb.append("\"");
                sb.append(c.a((byte[]) obj));
                sb.append("\"");
                return;
            case 9:
                sb.append("\"");
                sb.append(c.b((byte[]) obj));
                sb.append("\"");
                return;
            case 10:
                s.a(sb, (HashMap) obj);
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
