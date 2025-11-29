package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.alipay.sdk.util.g;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.y;
import com.google.android.gms.common.server.converter.zaa;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.util.c;
import com.google.android.gms.common.util.r;
import com.google.android.gms.common.util.s;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@ShowFirstParty
@KeepForSdk
/* loaded from: classes.dex */
public abstract class FastJsonResponse {

    @VisibleForTesting
    @SafeParcelable.Class(creator = "FieldCreator")
    @ShowFirstParty
    @KeepForSdk
    /* loaded from: classes.dex */
    public static class Field<I, O> extends AbstractSafeParcelable {
        public static final i CREATOR = new i();
        @SafeParcelable.VersionField(getter = "getVersionCode", id = 1)
        private final int o0;
        @SafeParcelable.Field(getter = "getTypeIn", id = 2)
        protected final int p0;
        @SafeParcelable.Field(getter = "isTypeInArray", id = 3)
        protected final boolean q0;
        @SafeParcelable.Field(getter = "getTypeOut", id = 4)
        protected final int r0;
        @SafeParcelable.Field(getter = "isTypeOutArray", id = 5)
        protected final boolean s0;
        @SafeParcelable.Field(getter = "getOutputFieldName", id = 6)
        protected final String t0;
        @SafeParcelable.Field(getter = "getSafeParcelableFieldId", id = 7)
        protected final int u0;
        protected final Class<? extends FastJsonResponse> v0;
        @SafeParcelable.Field(getter = "getConcreteTypeName", id = 8)
        private final String w0;
        private zak x0;
        @SafeParcelable.Field(getter = "getWrappedConverter", id = 9, type = "com.google.android.gms.common.server.converter.ConverterWrapper")
        private a<I, O> y0;

        /* JADX INFO: Access modifiers changed from: package-private */
        @SafeParcelable.Constructor
        public Field(@SafeParcelable.Param(id = 1) int i, @SafeParcelable.Param(id = 2) int i2, @SafeParcelable.Param(id = 3) boolean z, @SafeParcelable.Param(id = 4) int i3, @SafeParcelable.Param(id = 5) boolean z2, @SafeParcelable.Param(id = 6) String str, @SafeParcelable.Param(id = 7) int i4, @SafeParcelable.Param(id = 8) String str2, @SafeParcelable.Param(id = 9) zaa zaaVar) {
            this.o0 = i;
            this.p0 = i2;
            this.q0 = z;
            this.r0 = i3;
            this.s0 = z2;
            this.t0 = str;
            this.u0 = i4;
            if (str2 == null) {
                this.v0 = null;
                this.w0 = null;
            } else {
                this.v0 = SafeParcelResponse.class;
                this.w0 = str2;
            }
            if (zaaVar == null) {
                this.y0 = null;
            } else {
                this.y0 = (a<I, O>) zaaVar.X();
            }
        }

        @KeepForSdk
        public static Field<Double, Double> c(String str, int i) {
            return new Field<>(4, false, 4, false, str, i, null, null);
        }

        private final String c0() {
            String str = this.w0;
            if (str == null) {
                return null;
            }
            return str;
        }

        @KeepForSdk
        public static Field<Float, Float> d(String str, int i) {
            return new Field<>(3, false, 3, false, str, i, null, null);
        }

        private final zaa d0() {
            a<I, O> aVar = this.y0;
            if (aVar == null) {
                return null;
            }
            return zaa.a(aVar);
        }

        @VisibleForTesting
        @KeepForSdk
        public static Field<Integer, Integer> e(String str, int i) {
            return new Field<>(0, false, 0, false, str, i, null, null);
        }

        @KeepForSdk
        public static Field<Long, Long> f(String str, int i) {
            return new Field<>(2, false, 2, false, str, i, null, null);
        }

        @KeepForSdk
        public static Field<String, String> g(String str, int i) {
            return new Field<>(7, false, 7, false, str, i, null, null);
        }

        @KeepForSdk
        public static Field<ArrayList<String>, ArrayList<String>> h(String str, int i) {
            return new Field<>(7, true, 7, true, str, i, null, null);
        }

        @KeepForSdk
        public int X() {
            return this.u0;
        }

        public final Field<I, O> Y() {
            return new Field<>(this.o0, this.p0, this.q0, this.r0, this.s0, this.t0, this.u0, this.w0, d0());
        }

        public final boolean Z() {
            return this.y0 != null;
        }

        public final void a(zak zakVar) {
            this.x0 = zakVar;
        }

        public final FastJsonResponse a0() throws InstantiationException, IllegalAccessException {
            Class<? extends FastJsonResponse> cls = this.v0;
            if (cls != SafeParcelResponse.class) {
                return (FastJsonResponse) cls.newInstance();
            }
            a0.a(this.x0, "The field mapping dictionary must be set if the concrete type is a SafeParcelResponse object.");
            return new SafeParcelResponse(this.x0, this.w0);
        }

        public final O b(I i) {
            return this.y0.b(i);
        }

        public final Map<String, Field<?, ?>> b0() {
            a0.a(this.w0);
            a0.a(this.x0);
            return this.x0.e(this.w0);
        }

        public String toString() {
            y.a a2 = y.a(this).a("versionCode", Integer.valueOf(this.o0)).a("typeIn", Integer.valueOf(this.p0)).a("typeInArray", Boolean.valueOf(this.q0)).a("typeOut", Integer.valueOf(this.r0)).a("typeOutArray", Boolean.valueOf(this.s0)).a("outputFieldName", this.t0).a("safeParcelFieldId", Integer.valueOf(this.u0)).a("concreteTypeName", c0());
            Class<? extends FastJsonResponse> cls = this.v0;
            if (cls != null) {
                a2.a("concreteType.class", cls.getCanonicalName());
            }
            a<I, O> aVar = this.y0;
            if (aVar != null) {
                a2.a("converterName", aVar.getClass().getCanonicalName());
            }
            return a2.toString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            int a2 = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
            com.google.android.gms.common.internal.safeparcel.a.a(parcel, 1, this.o0);
            com.google.android.gms.common.internal.safeparcel.a.a(parcel, 2, this.p0);
            com.google.android.gms.common.internal.safeparcel.a.a(parcel, 3, this.q0);
            com.google.android.gms.common.internal.safeparcel.a.a(parcel, 4, this.r0);
            com.google.android.gms.common.internal.safeparcel.a.a(parcel, 5, this.s0);
            com.google.android.gms.common.internal.safeparcel.a.a(parcel, 6, this.t0, false);
            com.google.android.gms.common.internal.safeparcel.a.a(parcel, 7, X());
            com.google.android.gms.common.internal.safeparcel.a.a(parcel, 8, c0(), false);
            com.google.android.gms.common.internal.safeparcel.a.a(parcel, 9, (Parcelable) d0(), i, false);
            com.google.android.gms.common.internal.safeparcel.a.a(parcel, a2);
        }

        @KeepForSdk
        public static Field<Boolean, Boolean> b(String str, int i) {
            return new Field<>(6, false, 6, false, str, i, null, null);
        }

        public final I a(O o) {
            return this.y0.a(o);
        }

        @VisibleForTesting
        @KeepForSdk
        public static Field<byte[], byte[]> a(String str, int i) {
            return new Field<>(8, false, 8, false, str, i, null, null);
        }

        @KeepForSdk
        public static <T extends FastJsonResponse> Field<ArrayList<T>, ArrayList<T>> b(String str, int i, Class<T> cls) {
            return new Field<>(11, true, 11, true, str, i, cls, null);
        }

        @KeepForSdk
        public static <T extends FastJsonResponse> Field<T, T> a(String str, int i, Class<T> cls) {
            return new Field<>(11, false, 11, false, str, i, cls, null);
        }

        @KeepForSdk
        public static Field a(String str, int i, a<?, ?> aVar, boolean z) {
            return new Field(aVar.V(), z, aVar.W(), false, str, i, null, aVar);
        }

        private Field(int i, boolean z, int i2, boolean z2, String str, int i3, Class<? extends FastJsonResponse> cls, a<I, O> aVar) {
            this.o0 = 1;
            this.p0 = i;
            this.q0 = z;
            this.r0 = i2;
            this.s0 = z2;
            this.t0 = str;
            this.u0 = i3;
            this.v0 = cls;
            if (cls == null) {
                this.w0 = null;
            } else {
                this.w0 = cls.getCanonicalName();
            }
            this.y0 = aVar;
        }
    }

    @ShowFirstParty
    /* loaded from: classes.dex */
    public interface a<I, O> {
        int V();

        int W();

        I a(O o);

        O b(I i);
    }

    private final <I, O> void a(Field<I, O> field, I i) {
        String str = field.t0;
        O b2 = field.b(i);
        int i2 = field.r0;
        switch (i2) {
            case 0:
                if (a(str, b2)) {
                    a((Field<?, ?>) field, str, ((Integer) b2).intValue());
                    return;
                }
                return;
            case 1:
                a((Field<?, ?>) field, str, (BigInteger) b2);
                return;
            case 2:
                if (a(str, b2)) {
                    a((Field<?, ?>) field, str, ((Long) b2).longValue());
                    return;
                }
                return;
            case 3:
            default:
                StringBuilder sb = new StringBuilder(44);
                sb.append("Unsupported type for conversion: ");
                sb.append(i2);
                throw new IllegalStateException(sb.toString());
            case 4:
                if (a(str, b2)) {
                    a((Field<?, ?>) field, str, ((Double) b2).doubleValue());
                    return;
                }
                return;
            case 5:
                a((Field<?, ?>) field, str, (BigDecimal) b2);
                return;
            case 6:
                if (a(str, b2)) {
                    a((Field<?, ?>) field, str, ((Boolean) b2).booleanValue());
                    return;
                }
                return;
            case 7:
                a((Field<?, ?>) field, str, (String) b2);
                return;
            case 8:
            case 9:
                if (a(str, b2)) {
                    a((Field<?, ?>) field, str, (byte[]) b2);
                    return;
                }
                return;
        }
    }

    @KeepForSdk
    protected abstract Object a(String str);

    @KeepForSdk
    public abstract Map<String, Field<?, ?>> a();

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    public boolean b(Field field) {
        if (field.r0 != 11) {
            return b(field.t0);
        }
        if (field.s0) {
            String str = field.t0;
            throw new UnsupportedOperationException("Concrete type arrays not supported");
        }
        String str2 = field.t0;
        throw new UnsupportedOperationException("Concrete types not supported");
    }

    @KeepForSdk
    protected abstract boolean b(String str);

    public final <O> void c(Field<ArrayList<Long>, O> field, ArrayList<Long> arrayList) {
        if (((Field) field).y0 != null) {
            a((Field<Field<ArrayList<Long>, O>, O>) field, (Field<ArrayList<Long>, O>) arrayList);
        } else {
            e(field, field.t0, arrayList);
        }
    }

    public final <O> void d(Field<ArrayList<Float>, O> field, ArrayList<Float> arrayList) {
        if (((Field) field).y0 != null) {
            a((Field<Field<ArrayList<Float>, O>, O>) field, (Field<ArrayList<Float>, O>) arrayList);
        } else {
            f(field, field.t0, arrayList);
        }
    }

    public final <O> void e(Field<ArrayList<Double>, O> field, ArrayList<Double> arrayList) {
        if (((Field) field).y0 != null) {
            a((Field<Field<ArrayList<Double>, O>, O>) field, (Field<ArrayList<Double>, O>) arrayList);
        } else {
            g(field, field.t0, arrayList);
        }
    }

    public final <O> void f(Field<ArrayList<BigDecimal>, O> field, ArrayList<BigDecimal> arrayList) {
        if (((Field) field).y0 != null) {
            a((Field<Field<ArrayList<BigDecimal>, O>, O>) field, (Field<ArrayList<BigDecimal>, O>) arrayList);
        } else {
            h(field, field.t0, arrayList);
        }
    }

    public final <O> void g(Field<ArrayList<Boolean>, O> field, ArrayList<Boolean> arrayList) {
        if (((Field) field).y0 != null) {
            a((Field<Field<ArrayList<Boolean>, O>, O>) field, (Field<ArrayList<Boolean>, O>) arrayList);
        } else {
            i(field, field.t0, arrayList);
        }
    }

    public final <O> void h(Field<ArrayList<String>, O> field, ArrayList<String> arrayList) {
        if (((Field) field).y0 != null) {
            a((Field<Field<ArrayList<String>, O>, O>) field, (Field<ArrayList<String>, O>) arrayList);
        } else {
            b(field, field.t0, arrayList);
        }
    }

    protected void i(Field<?, ?> field, String str, ArrayList<Boolean> arrayList) {
        throw new UnsupportedOperationException("Boolean list not supported");
    }

    @KeepForSdk
    public String toString() {
        Map<String, Field<?, ?>> a2 = a();
        StringBuilder sb = new StringBuilder(100);
        for (String str : a2.keySet()) {
            Field<?, ?> field = a2.get(str);
            if (b(field)) {
                Object b2 = b(field, a(field));
                if (sb.length() == 0) {
                    sb.append("{");
                } else {
                    sb.append(",");
                }
                sb.append("\"");
                sb.append(str);
                sb.append("\":");
                if (b2 != null) {
                    switch (field.r0) {
                        case 8:
                            sb.append("\"");
                            sb.append(c.a((byte[]) b2));
                            sb.append("\"");
                            continue;
                        case 9:
                            sb.append("\"");
                            sb.append(c.b((byte[]) b2));
                            sb.append("\"");
                            continue;
                        case 10:
                            s.a(sb, (HashMap) b2);
                            continue;
                        default:
                            if (!field.q0) {
                                a(sb, field, b2);
                                break;
                            } else {
                                ArrayList arrayList = (ArrayList) b2;
                                sb.append("[");
                                int size = arrayList.size();
                                for (int i = 0; i < size; i++) {
                                    if (i > 0) {
                                        sb.append(",");
                                    }
                                    Object obj = arrayList.get(i);
                                    if (obj != null) {
                                        a(sb, field, obj);
                                    }
                                }
                                sb.append("]");
                                continue;
                            }
                    }
                } else {
                    sb.append("null");
                }
            }
        }
        if (sb.length() > 0) {
            sb.append(g.f3195d);
        } else {
            sb.append("{}");
        }
        return sb.toString();
    }

    protected void c(Field<?, ?> field, String str, ArrayList<Integer> arrayList) {
        throw new UnsupportedOperationException("Integer list not supported");
    }

    protected void d(Field<?, ?> field, String str, ArrayList<BigInteger> arrayList) {
        throw new UnsupportedOperationException("BigInteger list not supported");
    }

    protected void e(Field<?, ?> field, String str, ArrayList<Long> arrayList) {
        throw new UnsupportedOperationException("Long list not supported");
    }

    protected void f(Field<?, ?> field, String str, ArrayList<Float> arrayList) {
        throw new UnsupportedOperationException("Float list not supported");
    }

    protected void g(Field<?, ?> field, String str, ArrayList<Double> arrayList) {
        throw new UnsupportedOperationException("Double list not supported");
    }

    protected void h(Field<?, ?> field, String str, ArrayList<BigDecimal> arrayList) {
        throw new UnsupportedOperationException("BigDecimal list not supported");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    public static <O, I> I b(Field<I, O> field, Object obj) {
        return ((Field) field).y0 != null ? field.a((Field<I, O>) obj) : obj;
    }

    public final <O> void b(Field<ArrayList<BigInteger>, O> field, ArrayList<BigInteger> arrayList) {
        if (((Field) field).y0 != null) {
            a((Field<Field<ArrayList<BigInteger>, O>, O>) field, (Field<ArrayList<BigInteger>, O>) arrayList);
        } else {
            d(field, field.t0, arrayList);
        }
    }

    @KeepForSdk
    protected void b(Field<?, ?> field, String str, ArrayList<String> arrayList) {
        throw new UnsupportedOperationException("String list not supported");
    }

    public final <O> void a(Field<Integer, O> field, int i) {
        if (((Field) field).y0 != null) {
            a((Field<Field<Integer, O>, O>) field, (Field<Integer, O>) Integer.valueOf(i));
        } else {
            a((Field<?, ?>) field, field.t0, i);
        }
    }

    public final <O> void a(Field<ArrayList<Integer>, O> field, ArrayList<Integer> arrayList) {
        if (((Field) field).y0 != null) {
            a((Field<Field<ArrayList<Integer>, O>, O>) field, (Field<ArrayList<Integer>, O>) arrayList);
        } else {
            c(field, field.t0, arrayList);
        }
    }

    public final <O> void a(Field<BigInteger, O> field, BigInteger bigInteger) {
        if (((Field) field).y0 != null) {
            a((Field<Field<BigInteger, O>, O>) field, (Field<BigInteger, O>) bigInteger);
        } else {
            a(field, field.t0, bigInteger);
        }
    }

    public final <O> void a(Field<Long, O> field, long j) {
        if (((Field) field).y0 != null) {
            a((Field<Field<Long, O>, O>) field, (Field<Long, O>) Long.valueOf(j));
        } else {
            a((Field<?, ?>) field, field.t0, j);
        }
    }

    public final <O> void a(Field<Float, O> field, float f) {
        if (((Field) field).y0 != null) {
            a((Field<Field<Float, O>, O>) field, (Field<Float, O>) Float.valueOf(f));
        } else {
            a((Field<?, ?>) field, field.t0, f);
        }
    }

    public final <O> void a(Field<Double, O> field, double d2) {
        if (((Field) field).y0 != null) {
            a((Field<Field<Double, O>, O>) field, (Field<Double, O>) Double.valueOf(d2));
        } else {
            a(field, field.t0, d2);
        }
    }

    public final <O> void a(Field<BigDecimal, O> field, BigDecimal bigDecimal) {
        if (((Field) field).y0 != null) {
            a((Field<Field<BigDecimal, O>, O>) field, (Field<BigDecimal, O>) bigDecimal);
        } else {
            a(field, field.t0, bigDecimal);
        }
    }

    public final <O> void a(Field<Boolean, O> field, boolean z) {
        if (((Field) field).y0 != null) {
            a((Field<Field<Boolean, O>, O>) field, (Field<Boolean, O>) Boolean.valueOf(z));
        } else {
            a(field, field.t0, z);
        }
    }

    public final <O> void a(Field<String, O> field, String str) {
        if (((Field) field).y0 != null) {
            a((Field<Field<String, O>, O>) field, (Field<String, O>) str);
        } else {
            a(field, field.t0, str);
        }
    }

    public final <O> void a(Field<byte[], O> field, byte[] bArr) {
        if (((Field) field).y0 != null) {
            a((Field<Field<byte[], O>, O>) field, (Field<byte[], O>) bArr);
        } else {
            a((Field<?, ?>) field, field.t0, bArr);
        }
    }

    public final <O> void a(Field<Map<String, String>, O> field, Map<String, String> map) {
        if (((Field) field).y0 != null) {
            a((Field<Field<Map<String, String>, O>, O>) field, (Field<Map<String, String>, O>) map);
        } else {
            a(field, field.t0, map);
        }
    }

    @KeepForSdk
    protected void a(Field<?, ?> field, String str, int i) {
        throw new UnsupportedOperationException("Integer not supported");
    }

    protected void a(Field<?, ?> field, String str, BigInteger bigInteger) {
        throw new UnsupportedOperationException("BigInteger not supported");
    }

    @KeepForSdk
    protected void a(Field<?, ?> field, String str, long j) {
        throw new UnsupportedOperationException("Long not supported");
    }

    protected void a(Field<?, ?> field, String str, float f) {
        throw new UnsupportedOperationException("Float not supported");
    }

    protected void a(Field<?, ?> field, String str, double d2) {
        throw new UnsupportedOperationException("Double not supported");
    }

    protected void a(Field<?, ?> field, String str, BigDecimal bigDecimal) {
        throw new UnsupportedOperationException("BigDecimal not supported");
    }

    @KeepForSdk
    protected void a(Field<?, ?> field, String str, boolean z) {
        throw new UnsupportedOperationException("Boolean not supported");
    }

    @KeepForSdk
    protected void a(Field<?, ?> field, String str, String str2) {
        throw new UnsupportedOperationException("String not supported");
    }

    @KeepForSdk
    protected void a(Field<?, ?> field, String str, byte[] bArr) {
        throw new UnsupportedOperationException("byte[] not supported");
    }

    protected void a(Field<?, ?> field, String str, Map<String, String> map) {
        throw new UnsupportedOperationException("String map not supported");
    }

    private static <O> boolean a(String str, O o) {
        if (o != null) {
            return true;
        }
        if (!Log.isLoggable("FastJsonResponse", 6)) {
            return false;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 58);
        sb.append("Output field (");
        sb.append(str);
        sb.append(") has a null value, but expected a primitive");
        Log.e("FastJsonResponse", sb.toString());
        return false;
    }

    @KeepForSdk
    public <T extends FastJsonResponse> void a(Field<?, ?> field, String str, T t) {
        throw new UnsupportedOperationException("Concrete type not supported");
    }

    @KeepForSdk
    public <T extends FastJsonResponse> void a(Field<?, ?> field, String str, ArrayList<T> arrayList) {
        throw new UnsupportedOperationException("Concrete type array not supported");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    public Object a(Field field) {
        String str = field.t0;
        if (field.v0 == null) {
            return a(str);
        }
        a0.b(a(str) == null, "Concrete field shouldn't be value object: %s", field.t0);
        boolean z = field.s0;
        try {
            char upperCase = Character.toUpperCase(str.charAt(0));
            String substring = str.substring(1);
            StringBuilder sb = new StringBuilder(String.valueOf(substring).length() + 4);
            sb.append("get");
            sb.append(upperCase);
            sb.append(substring);
            return getClass().getMethod(sb.toString(), new Class[0]).invoke(this, new Object[0]);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private static void a(StringBuilder sb, Field field, Object obj) {
        int i = field.p0;
        if (i == 11) {
            sb.append(((FastJsonResponse) field.v0.cast(obj)).toString());
        } else if (i == 7) {
            sb.append("\"");
            sb.append(r.a((String) obj));
            sb.append("\"");
        } else {
            sb.append(obj);
        }
    }
}
