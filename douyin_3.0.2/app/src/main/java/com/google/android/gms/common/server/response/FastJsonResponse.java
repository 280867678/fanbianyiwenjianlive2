package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.alipay.sdk.util.C1493g;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.internal.C2899y;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C2890a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.converter.zaa;
import com.google.android.gms.common.util.C2953c;
import com.google.android.gms.common.util.C2968r;
import com.google.android.gms.common.util.C2969s;
import com.google.android.gms.common.util.VisibleForTesting;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@ShowFirstParty
@KeepForSdk
/* loaded from: classes.dex */
public abstract class FastJsonResponse {

    @ShowFirstParty
    /* renamed from: com.google.android.gms.common.server.response.FastJsonResponse$a */
    /* loaded from: classes.dex */
    public interface AbstractC2917a<I, O> {
        /* renamed from: a */
        int mo18610a();

        /* renamed from: a */
        I mo18609a(O o);

        /* renamed from: b */
        int mo18608b();

        /* renamed from: b */
        O mo18607b(I i);
    }

    @KeepForSdk
    /* renamed from: a */
    protected abstract Object mo18562a(String str);

    @KeepForSdk
    /* renamed from: a */
    public abstract Map<String, Field<?, ?>> mo18577a();

    @KeepForSdk
    /* renamed from: b */
    protected abstract boolean mo18557b(String str);

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    /* renamed from: a */
    public boolean m18656a(Field field) {
        if (field.f19655c != 11) {
            return mo18557b(field.f19657e);
        }
        if (field.f19656d) {
            String str = field.f19657e;
            throw new UnsupportedOperationException("Concrete type arrays not supported");
        }
        String str2 = field.f19657e;
        throw new UnsupportedOperationException("Concrete types not supported");
    }

    @VisibleForTesting
    @SafeParcelable.Class(creator = "FieldCreator")
    @ShowFirstParty
    @KeepForSdk
    /* loaded from: classes.dex */
    public static class Field<I, O> extends AbstractSafeParcelable {
        public static final C2927i CREATOR = new C2927i();
        @SafeParcelable.Field(getter = "getTypeIn", m18767id = 2)

        /* renamed from: a */
        protected final int f19653a;
        @SafeParcelable.Field(getter = "isTypeInArray", m18767id = 3)

        /* renamed from: b */
        protected final boolean f19654b;
        @SafeParcelable.Field(getter = "getTypeOut", m18767id = 4)

        /* renamed from: c */
        protected final int f19655c;
        @SafeParcelable.Field(getter = "isTypeOutArray", m18767id = 5)

        /* renamed from: d */
        protected final boolean f19656d;
        @SafeParcelable.Field(getter = "getOutputFieldName", m18767id = 6)

        /* renamed from: e */
        protected final String f19657e;
        @SafeParcelable.Field(getter = "getSafeParcelableFieldId", m18767id = 7)

        /* renamed from: f */
        protected final int f19658f;

        /* renamed from: g */
        protected final Class<? extends FastJsonResponse> f19659g;
        @SafeParcelable.VersionField(getter = "getVersionCode", m18765id = 1)

        /* renamed from: h */
        private final int f19660h;
        @SafeParcelable.Field(getter = "getConcreteTypeName", m18767id = 8)

        /* renamed from: i */
        private final String f19661i;

        /* renamed from: j */
        private zak f19662j;
        @SafeParcelable.Field(getter = "getWrappedConverter", m18767id = 9, type = "com.google.android.gms.common.server.converter.ConverterWrapper")

        /* renamed from: k */
        private AbstractC2917a<I, O> f19663k;

        /* JADX INFO: Access modifiers changed from: package-private */
        @SafeParcelable.Constructor
        public Field(@SafeParcelable.Param(m18766id = 1) int i, @SafeParcelable.Param(m18766id = 2) int i2, @SafeParcelable.Param(m18766id = 3) boolean z, @SafeParcelable.Param(m18766id = 4) int i3, @SafeParcelable.Param(m18766id = 5) boolean z2, @SafeParcelable.Param(m18766id = 6) String str, @SafeParcelable.Param(m18766id = 7) int i4, @SafeParcelable.Param(m18766id = 8) String str2, @SafeParcelable.Param(m18766id = 9) zaa zaaVar) {
            this.f19660h = i;
            this.f19653a = i2;
            this.f19654b = z;
            this.f19655c = i3;
            this.f19656d = z2;
            this.f19657e = str;
            this.f19658f = i4;
            if (str2 == null) {
                this.f19659g = null;
                this.f19661i = null;
            } else {
                this.f19659g = SafeParcelResponse.class;
                this.f19661i = str2;
            }
            if (zaaVar == null) {
                this.f19663k = null;
            } else {
                this.f19663k = (AbstractC2917a<I, O>) zaaVar.m18658a();
            }
        }

        private Field(int i, boolean z, int i2, boolean z2, String str, int i3, Class<? extends FastJsonResponse> cls, AbstractC2917a<I, O> aVar) {
            this.f19660h = 1;
            this.f19653a = i;
            this.f19654b = z;
            this.f19655c = i2;
            this.f19656d = z2;
            this.f19657e = str;
            this.f19658f = i3;
            this.f19659g = cls;
            if (cls == null) {
                this.f19661i = null;
            } else {
                this.f19661i = cls.getCanonicalName();
            }
            this.f19663k = aVar;
        }

        /* renamed from: a */
        public final Field<I, O> m18632a() {
            return new Field<>(this.f19660h, this.f19653a, this.f19654b, this.f19655c, this.f19656d, this.f19657e, this.f19658f, this.f19661i, m18613g());
        }

        @KeepForSdk
        /* renamed from: b */
        public int m18625b() {
            return this.f19658f;
        }

        /* renamed from: f */
        private final String m18615f() {
            String str = this.f19661i;
            if (str == null) {
                return null;
            }
            return str;
        }

        /* renamed from: c */
        public final boolean m18621c() {
            return this.f19663k != null;
        }

        /* renamed from: a */
        public final void m18630a(zak zakVar) {
            this.f19662j = zakVar;
        }

        /* renamed from: g */
        private final zaa m18613g() {
            AbstractC2917a<I, O> aVar = this.f19663k;
            if (aVar == null) {
                return null;
            }
            return zaa.m18657a(aVar);
        }

        /* renamed from: d */
        public final FastJsonResponse m18619d() throws InstantiationException, IllegalAccessException {
            Class<? extends FastJsonResponse> cls = this.f19659g;
            if (cls != SafeParcelResponse.class) {
                return (FastJsonResponse) cls.newInstance();
            }
            C2793aa.m19049a(this.f19662j, "The field mapping dictionary must be set if the concrete type is a SafeParcelResponse object.");
            return new SafeParcelResponse(this.f19662j, this.f19661i);
        }

        /* renamed from: e */
        public final Map<String, Field<?, ?>> m18617e() {
            C2793aa.m19050a(this.f19661i);
            C2793aa.m19050a(this.f19662j);
            return this.f19662j.m18543a(this.f19661i);
        }

        /* renamed from: a */
        public final O m18629a(I i) {
            return this.f19663k.mo18607b(i);
        }

        /* renamed from: b */
        public final I m18624b(O o) {
            return this.f19663k.mo18609a(o);
        }

        @VisibleForTesting
        @KeepForSdk
        /* renamed from: a */
        public static Field<Integer, Integer> m18628a(String str, int i) {
            return new Field<>(0, false, 0, false, str, i, null, null);
        }

        @KeepForSdk
        /* renamed from: b */
        public static Field<Long, Long> m18623b(String str, int i) {
            return new Field<>(2, false, 2, false, str, i, null, null);
        }

        @KeepForSdk
        /* renamed from: c */
        public static Field<Float, Float> m18620c(String str, int i) {
            return new Field<>(3, false, 3, false, str, i, null, null);
        }

        @KeepForSdk
        /* renamed from: d */
        public static Field<Double, Double> m18618d(String str, int i) {
            return new Field<>(4, false, 4, false, str, i, null, null);
        }

        @KeepForSdk
        /* renamed from: e */
        public static Field<Boolean, Boolean> m18616e(String str, int i) {
            return new Field<>(6, false, 6, false, str, i, null, null);
        }

        @KeepForSdk
        /* renamed from: f */
        public static Field<String, String> m18614f(String str, int i) {
            return new Field<>(7, false, 7, false, str, i, null, null);
        }

        @KeepForSdk
        /* renamed from: g */
        public static Field<ArrayList<String>, ArrayList<String>> m18612g(String str, int i) {
            return new Field<>(7, true, 7, true, str, i, null, null);
        }

        @VisibleForTesting
        @KeepForSdk
        /* renamed from: h */
        public static Field<byte[], byte[]> m18611h(String str, int i) {
            return new Field<>(8, false, 8, false, str, i, null, null);
        }

        @KeepForSdk
        /* renamed from: a */
        public static <T extends FastJsonResponse> Field<T, T> m18626a(String str, int i, Class<T> cls) {
            return new Field<>(11, false, 11, false, str, i, cls, null);
        }

        @KeepForSdk
        /* renamed from: b */
        public static <T extends FastJsonResponse> Field<ArrayList<T>, ArrayList<T>> m18622b(String str, int i, Class<T> cls) {
            return new Field<>(11, true, 11, true, str, i, cls, null);
        }

        @KeepForSdk
        /* renamed from: a */
        public static Field m18627a(String str, int i, AbstractC2917a<?, ?> aVar, boolean z) {
            return new Field(aVar.mo18610a(), z, aVar.mo18608b(), false, str, i, null, aVar);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            int a = C2890a.m18764a(parcel);
            C2890a.m18758a(parcel, 1, this.f19660h);
            C2890a.m18758a(parcel, 2, this.f19653a);
            C2890a.m18738a(parcel, 3, this.f19654b);
            C2890a.m18758a(parcel, 4, this.f19655c);
            C2890a.m18738a(parcel, 5, this.f19656d);
            C2890a.m18743a(parcel, 6, this.f19657e, false);
            C2890a.m18758a(parcel, 7, m18625b());
            C2890a.m18743a(parcel, 8, m18615f(), false);
            C2890a.m18753a(parcel, 9, (Parcelable) m18613g(), i, false);
            C2890a.m18763a(parcel, a);
        }

        public String toString() {
            C2899y.C2900a a = C2899y.m18677a(this).m18674a("versionCode", Integer.valueOf(this.f19660h)).m18674a("typeIn", Integer.valueOf(this.f19653a)).m18674a("typeInArray", Boolean.valueOf(this.f19654b)).m18674a("typeOut", Integer.valueOf(this.f19655c)).m18674a("typeOutArray", Boolean.valueOf(this.f19656d)).m18674a("outputFieldName", this.f19657e).m18674a("safeParcelFieldId", Integer.valueOf(this.f19658f)).m18674a("concreteTypeName", m18615f());
            Class<? extends FastJsonResponse> cls = this.f19659g;
            if (cls != null) {
                a.m18674a("concreteType.class", cls.getCanonicalName());
            }
            AbstractC2917a<I, O> aVar = this.f19663k;
            if (aVar != null) {
                a.m18674a("converterName", aVar.getClass().getCanonicalName());
            }
            return a.toString();
        }
    }

    /* renamed from: b */
    private final <I, O> void m18640b(Field<I, O> field, I i) {
        String str = field.f19657e;
        O a = field.m18629a((Field<I, O>) i);
        switch (field.f19655c) {
            case 0:
                if (m18643a(str, a)) {
                    mo18574a((Field<?, ?>) field, str, ((Integer) a).intValue());
                    return;
                }
                return;
            case 1:
                mo18569a((Field<?, ?>) field, str, (BigInteger) a);
                return;
            case 2:
                if (m18643a(str, a)) {
                    mo18573a((Field<?, ?>) field, str, ((Long) a).longValue());
                    return;
                }
                return;
            case 3:
            default:
                int i2 = field.f19655c;
                StringBuilder sb = new StringBuilder(44);
                sb.append("Unsupported type for conversion: ");
                sb.append(i2);
                throw new IllegalStateException(sb.toString());
            case 4:
                if (m18643a(str, a)) {
                    mo18576a((Field<?, ?>) field, str, ((Double) a).doubleValue());
                    return;
                }
                return;
            case 5:
                mo18570a((Field<?, ?>) field, str, (BigDecimal) a);
                return;
            case 6:
                if (m18643a(str, a)) {
                    mo18566a((Field<?, ?>) field, str, ((Boolean) a).booleanValue());
                    return;
                }
                return;
            case 7:
                mo18571a((Field<?, ?>) field, str, (String) a);
                return;
            case 8:
            case 9:
                if (m18643a(str, a)) {
                    mo18565a((Field<?, ?>) field, str, (byte[]) a);
                    return;
                }
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static <O, I> I m18651a(Field<I, O> field, Object obj) {
        return ((Field) field).f19663k != null ? field.m18624b(obj) : obj;
    }

    /* renamed from: a */
    public final <O> void m18653a(Field<Integer, O> field, int i) {
        if (((Field) field).f19663k != null) {
            m18640b((Field<Field<Integer, O>, O>) field, (Field<Integer, O>) Integer.valueOf(i));
        } else {
            mo18574a((Field<?, ?>) field, field.f19657e, i);
        }
    }

    /* renamed from: a */
    public final <O> void m18647a(Field<ArrayList<Integer>, O> field, ArrayList<Integer> arrayList) {
        if (((Field) field).f19663k != null) {
            m18640b((Field<Field<ArrayList<Integer>, O>, O>) field, (Field<ArrayList<Integer>, O>) arrayList);
        } else {
            mo18568a(field, field.f19657e, arrayList);
        }
    }

    /* renamed from: a */
    public final <O> void m18648a(Field<BigInteger, O> field, BigInteger bigInteger) {
        if (((Field) field).f19663k != null) {
            m18640b((Field<Field<BigInteger, O>, O>) field, (Field<BigInteger, O>) bigInteger);
        } else {
            mo18569a(field, field.f19657e, bigInteger);
        }
    }

    /* renamed from: b */
    public final <O> void m18639b(Field<ArrayList<BigInteger>, O> field, ArrayList<BigInteger> arrayList) {
        if (((Field) field).f19663k != null) {
            m18640b((Field<Field<ArrayList<BigInteger>, O>, O>) field, (Field<ArrayList<BigInteger>, O>) arrayList);
        } else {
            mo18558b(field, field.f19657e, arrayList);
        }
    }

    /* renamed from: a */
    public final <O> void m18652a(Field<Long, O> field, long j) {
        if (((Field) field).f19663k != null) {
            m18640b((Field<Field<Long, O>, O>) field, (Field<Long, O>) Long.valueOf(j));
        } else {
            mo18573a((Field<?, ?>) field, field.f19657e, j);
        }
    }

    /* renamed from: c */
    public final <O> void m18638c(Field<ArrayList<Long>, O> field, ArrayList<Long> arrayList) {
        if (((Field) field).f19663k != null) {
            m18640b((Field<Field<ArrayList<Long>, O>, O>) field, (Field<ArrayList<Long>, O>) arrayList);
        } else {
            mo18554c(field, field.f19657e, arrayList);
        }
    }

    /* renamed from: a */
    public final <O> void m18654a(Field<Float, O> field, float f) {
        if (((Field) field).f19663k != null) {
            m18640b((Field<Field<Float, O>, O>) field, (Field<Float, O>) Float.valueOf(f));
        } else {
            mo18575a((Field<?, ?>) field, field.f19657e, f);
        }
    }

    /* renamed from: d */
    public final <O> void m18637d(Field<ArrayList<Float>, O> field, ArrayList<Float> arrayList) {
        if (((Field) field).f19663k != null) {
            m18640b((Field<Field<ArrayList<Float>, O>, O>) field, (Field<ArrayList<Float>, O>) arrayList);
        } else {
            mo18553d(field, field.f19657e, arrayList);
        }
    }

    /* renamed from: a */
    public final <O> void m18655a(Field<Double, O> field, double d) {
        if (((Field) field).f19663k != null) {
            m18640b((Field<Field<Double, O>, O>) field, (Field<Double, O>) Double.valueOf(d));
        } else {
            mo18576a(field, field.f19657e, d);
        }
    }

    /* renamed from: e */
    public final <O> void m18636e(Field<ArrayList<Double>, O> field, ArrayList<Double> arrayList) {
        if (((Field) field).f19663k != null) {
            m18640b((Field<Field<ArrayList<Double>, O>, O>) field, (Field<ArrayList<Double>, O>) arrayList);
        } else {
            mo18552e(field, field.f19657e, arrayList);
        }
    }

    /* renamed from: a */
    public final <O> void m18649a(Field<BigDecimal, O> field, BigDecimal bigDecimal) {
        if (((Field) field).f19663k != null) {
            m18640b((Field<Field<BigDecimal, O>, O>) field, (Field<BigDecimal, O>) bigDecimal);
        } else {
            mo18570a(field, field.f19657e, bigDecimal);
        }
    }

    /* renamed from: f */
    public final <O> void m18635f(Field<ArrayList<BigDecimal>, O> field, ArrayList<BigDecimal> arrayList) {
        if (((Field) field).f19663k != null) {
            m18640b((Field<Field<ArrayList<BigDecimal>, O>, O>) field, (Field<ArrayList<BigDecimal>, O>) arrayList);
        } else {
            mo18551f(field, field.f19657e, arrayList);
        }
    }

    /* renamed from: a */
    public final <O> void m18645a(Field<Boolean, O> field, boolean z) {
        if (((Field) field).f19663k != null) {
            m18640b((Field<Field<Boolean, O>, O>) field, (Field<Boolean, O>) Boolean.valueOf(z));
        } else {
            mo18566a(field, field.f19657e, z);
        }
    }

    /* renamed from: g */
    public final <O> void m18634g(Field<ArrayList<Boolean>, O> field, ArrayList<Boolean> arrayList) {
        if (((Field) field).f19663k != null) {
            m18640b((Field<Field<ArrayList<Boolean>, O>, O>) field, (Field<ArrayList<Boolean>, O>) arrayList);
        } else {
            mo18550g(field, field.f19657e, arrayList);
        }
    }

    /* renamed from: a */
    public final <O> void m18650a(Field<String, O> field, String str) {
        if (((Field) field).f19663k != null) {
            m18640b((Field<Field<String, O>, O>) field, (Field<String, O>) str);
        } else {
            mo18571a(field, field.f19657e, str);
        }
    }

    /* renamed from: h */
    public final <O> void m18633h(Field<ArrayList<String>, O> field, ArrayList<String> arrayList) {
        if (((Field) field).f19663k != null) {
            m18640b((Field<Field<ArrayList<String>, O>, O>) field, (Field<ArrayList<String>, O>) arrayList);
        } else {
            mo18549h(field, field.f19657e, arrayList);
        }
    }

    /* renamed from: a */
    public final <O> void m18644a(Field<byte[], O> field, byte[] bArr) {
        if (((Field) field).f19663k != null) {
            m18640b((Field<Field<byte[], O>, O>) field, (Field<byte[], O>) bArr);
        } else {
            mo18565a((Field<?, ?>) field, field.f19657e, bArr);
        }
    }

    /* renamed from: a */
    public final <O> void m18646a(Field<Map<String, String>, O> field, Map<String, String> map) {
        if (((Field) field).f19663k != null) {
            m18640b((Field<Field<Map<String, String>, O>, O>) field, (Field<Map<String, String>, O>) map);
        } else {
            mo18567a(field, field.f19657e, map);
        }
    }

    @KeepForSdk
    /* renamed from: a */
    protected void mo18574a(Field<?, ?> field, String str, int i) {
        throw new UnsupportedOperationException("Integer not supported");
    }

    /* renamed from: a */
    protected void mo18568a(Field<?, ?> field, String str, ArrayList<Integer> arrayList) {
        throw new UnsupportedOperationException("Integer list not supported");
    }

    /* renamed from: a */
    protected void mo18569a(Field<?, ?> field, String str, BigInteger bigInteger) {
        throw new UnsupportedOperationException("BigInteger not supported");
    }

    /* renamed from: b */
    protected void mo18558b(Field<?, ?> field, String str, ArrayList<BigInteger> arrayList) {
        throw new UnsupportedOperationException("BigInteger list not supported");
    }

    @KeepForSdk
    /* renamed from: a */
    protected void mo18573a(Field<?, ?> field, String str, long j) {
        throw new UnsupportedOperationException("Long not supported");
    }

    /* renamed from: c */
    protected void mo18554c(Field<?, ?> field, String str, ArrayList<Long> arrayList) {
        throw new UnsupportedOperationException("Long list not supported");
    }

    /* renamed from: a */
    protected void mo18575a(Field<?, ?> field, String str, float f) {
        throw new UnsupportedOperationException("Float not supported");
    }

    /* renamed from: d */
    protected void mo18553d(Field<?, ?> field, String str, ArrayList<Float> arrayList) {
        throw new UnsupportedOperationException("Float list not supported");
    }

    /* renamed from: a */
    protected void mo18576a(Field<?, ?> field, String str, double d) {
        throw new UnsupportedOperationException("Double not supported");
    }

    /* renamed from: e */
    protected void mo18552e(Field<?, ?> field, String str, ArrayList<Double> arrayList) {
        throw new UnsupportedOperationException("Double list not supported");
    }

    /* renamed from: a */
    protected void mo18570a(Field<?, ?> field, String str, BigDecimal bigDecimal) {
        throw new UnsupportedOperationException("BigDecimal not supported");
    }

    /* renamed from: f */
    protected void mo18551f(Field<?, ?> field, String str, ArrayList<BigDecimal> arrayList) {
        throw new UnsupportedOperationException("BigDecimal list not supported");
    }

    @KeepForSdk
    /* renamed from: a */
    protected void mo18566a(Field<?, ?> field, String str, boolean z) {
        throw new UnsupportedOperationException("Boolean not supported");
    }

    /* renamed from: g */
    protected void mo18550g(Field<?, ?> field, String str, ArrayList<Boolean> arrayList) {
        throw new UnsupportedOperationException("Boolean list not supported");
    }

    @KeepForSdk
    /* renamed from: a */
    protected void mo18571a(Field<?, ?> field, String str, String str2) {
        throw new UnsupportedOperationException("String not supported");
    }

    @KeepForSdk
    /* renamed from: h */
    protected void mo18549h(Field<?, ?> field, String str, ArrayList<String> arrayList) {
        throw new UnsupportedOperationException("String list not supported");
    }

    @KeepForSdk
    /* renamed from: a */
    protected void mo18565a(Field<?, ?> field, String str, byte[] bArr) {
        throw new UnsupportedOperationException("byte[] not supported");
    }

    /* renamed from: a */
    protected void mo18567a(Field<?, ?> field, String str, Map<String, String> map) {
        throw new UnsupportedOperationException("String map not supported");
    }

    /* renamed from: a */
    private static <O> boolean m18643a(String str, O o) {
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
    /* renamed from: a */
    public <T extends FastJsonResponse> void mo18572a(Field<?, ?> field, String str, T t) {
        throw new UnsupportedOperationException("Concrete type not supported");
    }

    @KeepForSdk
    /* renamed from: i */
    public <T extends FastJsonResponse> void mo18548i(Field<?, ?> field, String str, ArrayList<T> arrayList) {
        throw new UnsupportedOperationException("Concrete type array not supported");
    }

    @KeepForSdk
    public String toString() {
        Map<String, Field<?, ?>> a = mo18577a();
        StringBuilder sb = new StringBuilder(100);
        for (String str : a.keySet()) {
            Field<?, ?> field = a.get(str);
            if (m18656a(field)) {
                Object a2 = m18651a(field, m18641b(field));
                if (sb.length() == 0) {
                    sb.append("{");
                } else {
                    sb.append(",");
                }
                sb.append("\"");
                sb.append(str);
                sb.append("\":");
                if (a2 != null) {
                    switch (field.f19655c) {
                        case 8:
                            sb.append("\"");
                            sb.append(C2953c.m18473a((byte[]) a2));
                            sb.append("\"");
                            continue;
                        case 9:
                            sb.append("\"");
                            sb.append(C2953c.m18471b((byte[]) a2));
                            sb.append("\"");
                            continue;
                        case 10:
                            C2969s.m18412a(sb, (HashMap) a2);
                            continue;
                        default:
                            if (!field.f19654b) {
                                m18642a(sb, field, a2);
                                break;
                            } else {
                                ArrayList arrayList = (ArrayList) a2;
                                sb.append("[");
                                int size = arrayList.size();
                                for (int i = 0; i < size; i++) {
                                    if (i > 0) {
                                        sb.append(",");
                                    }
                                    Object obj = arrayList.get(i);
                                    if (obj != null) {
                                        m18642a(sb, field, obj);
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
            sb.append(C1493g.f10008d);
        } else {
            sb.append("{}");
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    /* renamed from: b */
    public Object m18641b(Field field) {
        String str = field.f19657e;
        if (field.f19659g == null) {
            return mo18562a(field.f19657e);
        }
        C2793aa.m19044a(mo18562a(field.f19657e) == null, "Concrete field shouldn't be value object: %s", field.f19657e);
        boolean z = field.f19656d;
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

    /* renamed from: a */
    private static void m18642a(StringBuilder sb, Field field, Object obj) {
        if (field.f19653a == 11) {
            sb.append(((FastJsonResponse) field.f19659g.cast(obj)).toString());
        } else if (field.f19653a == 7) {
            sb.append("\"");
            sb.append(C2968r.m18413b((String) obj));
            sb.append("\"");
        } else {
            sb.append(obj);
        }
    }
}
