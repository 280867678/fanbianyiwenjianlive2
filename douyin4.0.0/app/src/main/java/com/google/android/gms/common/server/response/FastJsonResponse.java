package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.alipay.sdk.util.C1705g;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.internal.C3262y;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C3253a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.converter.zaa;
import com.google.android.gms.common.util.C3316c;
import com.google.android.gms.common.util.C3331r;
import com.google.android.gms.common.util.C3332s;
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
    public interface AbstractC3280a<I, O> {
        /* renamed from: a */
        int mo21195a();

        /* renamed from: a */
        I mo21194a(O o);

        /* renamed from: b */
        int mo21193b();

        /* renamed from: b */
        O mo21192b(I i);
    }

    @KeepForSdk
    /* renamed from: a */
    protected abstract Object mo21147a(String str);

    @KeepForSdk
    /* renamed from: a */
    public abstract Map<String, Field<?, ?>> mo21162a();

    @KeepForSdk
    /* renamed from: b */
    protected abstract boolean mo21142b(String str);

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    /* renamed from: a */
    public boolean m21241a(Field field) {
        if (field.f21681c != 11) {
            return mo21142b(field.f21683e);
        }
        if (field.f21682d) {
            String str = field.f21683e;
            throw new UnsupportedOperationException("Concrete type arrays not supported");
        }
        String str2 = field.f21683e;
        throw new UnsupportedOperationException("Concrete types not supported");
    }

    @VisibleForTesting
    @SafeParcelable.Class(creator = "FieldCreator")
    @ShowFirstParty
    @KeepForSdk
    /* loaded from: classes.dex */
    public static class Field<I, O> extends AbstractSafeParcelable {
        public static final C3290i CREATOR = new C3290i();
        @SafeParcelable.Field(getter = "getTypeIn", m21352id = 2)

        /* renamed from: a */
        protected final int f21679a;
        @SafeParcelable.Field(getter = "isTypeInArray", m21352id = 3)

        /* renamed from: b */
        protected final boolean f21680b;
        @SafeParcelable.Field(getter = "getTypeOut", m21352id = 4)

        /* renamed from: c */
        protected final int f21681c;
        @SafeParcelable.Field(getter = "isTypeOutArray", m21352id = 5)

        /* renamed from: d */
        protected final boolean f21682d;
        @SafeParcelable.Field(getter = "getOutputFieldName", m21352id = 6)

        /* renamed from: e */
        protected final String f21683e;
        @SafeParcelable.Field(getter = "getSafeParcelableFieldId", m21352id = 7)

        /* renamed from: f */
        protected final int f21684f;

        /* renamed from: g */
        protected final Class<? extends FastJsonResponse> f21685g;
        @SafeParcelable.VersionField(getter = "getVersionCode", m21350id = 1)

        /* renamed from: h */
        private final int f21686h;
        @SafeParcelable.Field(getter = "getConcreteTypeName", m21352id = 8)

        /* renamed from: i */
        private final String f21687i;

        /* renamed from: j */
        private zak f21688j;
        @SafeParcelable.Field(getter = "getWrappedConverter", m21352id = 9, type = "com.google.android.gms.common.server.converter.ConverterWrapper")

        /* renamed from: k */
        private AbstractC3280a<I, O> f21689k;

        /* JADX INFO: Access modifiers changed from: package-private */
        @SafeParcelable.Constructor
        public Field(@SafeParcelable.Param(m21351id = 1) int i, @SafeParcelable.Param(m21351id = 2) int i2, @SafeParcelable.Param(m21351id = 3) boolean z, @SafeParcelable.Param(m21351id = 4) int i3, @SafeParcelable.Param(m21351id = 5) boolean z2, @SafeParcelable.Param(m21351id = 6) String str, @SafeParcelable.Param(m21351id = 7) int i4, @SafeParcelable.Param(m21351id = 8) String str2, @SafeParcelable.Param(m21351id = 9) zaa zaaVar) {
            this.f21686h = i;
            this.f21679a = i2;
            this.f21680b = z;
            this.f21681c = i3;
            this.f21682d = z2;
            this.f21683e = str;
            this.f21684f = i4;
            if (str2 == null) {
                this.f21685g = null;
                this.f21687i = null;
            } else {
                this.f21685g = SafeParcelResponse.class;
                this.f21687i = str2;
            }
            if (zaaVar == null) {
                this.f21689k = null;
            } else {
                this.f21689k = (AbstractC3280a<I, O>) zaaVar.m21243a();
            }
        }

        private Field(int i, boolean z, int i2, boolean z2, String str, int i3, Class<? extends FastJsonResponse> cls, AbstractC3280a<I, O> aVar) {
            this.f21686h = 1;
            this.f21679a = i;
            this.f21680b = z;
            this.f21681c = i2;
            this.f21682d = z2;
            this.f21683e = str;
            this.f21684f = i3;
            this.f21685g = cls;
            if (cls == null) {
                this.f21687i = null;
            } else {
                this.f21687i = cls.getCanonicalName();
            }
            this.f21689k = aVar;
        }

        /* renamed from: a */
        public final Field<I, O> m21217a() {
            return new Field<>(this.f21686h, this.f21679a, this.f21680b, this.f21681c, this.f21682d, this.f21683e, this.f21684f, this.f21687i, m21198g());
        }

        @KeepForSdk
        /* renamed from: b */
        public int m21210b() {
            return this.f21684f;
        }

        /* renamed from: f */
        private final String m21200f() {
            String str = this.f21687i;
            if (str == null) {
                return null;
            }
            return str;
        }

        /* renamed from: c */
        public final boolean m21206c() {
            return this.f21689k != null;
        }

        /* renamed from: a */
        public final void m21215a(zak zakVar) {
            this.f21688j = zakVar;
        }

        /* renamed from: g */
        private final zaa m21198g() {
            AbstractC3280a<I, O> aVar = this.f21689k;
            if (aVar == null) {
                return null;
            }
            return zaa.m21242a(aVar);
        }

        /* renamed from: d */
        public final FastJsonResponse m21204d() throws InstantiationException, IllegalAccessException {
            Class<? extends FastJsonResponse> cls = this.f21685g;
            if (cls != SafeParcelResponse.class) {
                return (FastJsonResponse) cls.newInstance();
            }
            C3156aa.m21634a(this.f21688j, "The field mapping dictionary must be set if the concrete type is a SafeParcelResponse object.");
            return new SafeParcelResponse(this.f21688j, this.f21687i);
        }

        /* renamed from: e */
        public final Map<String, Field<?, ?>> m21202e() {
            C3156aa.m21635a(this.f21687i);
            C3156aa.m21635a(this.f21688j);
            return this.f21688j.m21128a(this.f21687i);
        }

        /* renamed from: a */
        public final O m21214a(I i) {
            return this.f21689k.mo21192b(i);
        }

        /* renamed from: b */
        public final I m21209b(O o) {
            return this.f21689k.mo21194a(o);
        }

        @VisibleForTesting
        @KeepForSdk
        /* renamed from: a */
        public static Field<Integer, Integer> m21213a(String str, int i) {
            return new Field<>(0, false, 0, false, str, i, null, null);
        }

        @KeepForSdk
        /* renamed from: b */
        public static Field<Long, Long> m21208b(String str, int i) {
            return new Field<>(2, false, 2, false, str, i, null, null);
        }

        @KeepForSdk
        /* renamed from: c */
        public static Field<Float, Float> m21205c(String str, int i) {
            return new Field<>(3, false, 3, false, str, i, null, null);
        }

        @KeepForSdk
        /* renamed from: d */
        public static Field<Double, Double> m21203d(String str, int i) {
            return new Field<>(4, false, 4, false, str, i, null, null);
        }

        @KeepForSdk
        /* renamed from: e */
        public static Field<Boolean, Boolean> m21201e(String str, int i) {
            return new Field<>(6, false, 6, false, str, i, null, null);
        }

        @KeepForSdk
        /* renamed from: f */
        public static Field<String, String> m21199f(String str, int i) {
            return new Field<>(7, false, 7, false, str, i, null, null);
        }

        @KeepForSdk
        /* renamed from: g */
        public static Field<ArrayList<String>, ArrayList<String>> m21197g(String str, int i) {
            return new Field<>(7, true, 7, true, str, i, null, null);
        }

        @VisibleForTesting
        @KeepForSdk
        /* renamed from: h */
        public static Field<byte[], byte[]> m21196h(String str, int i) {
            return new Field<>(8, false, 8, false, str, i, null, null);
        }

        @KeepForSdk
        /* renamed from: a */
        public static <T extends FastJsonResponse> Field<T, T> m21211a(String str, int i, Class<T> cls) {
            return new Field<>(11, false, 11, false, str, i, cls, null);
        }

        @KeepForSdk
        /* renamed from: b */
        public static <T extends FastJsonResponse> Field<ArrayList<T>, ArrayList<T>> m21207b(String str, int i, Class<T> cls) {
            return new Field<>(11, true, 11, true, str, i, cls, null);
        }

        @KeepForSdk
        /* renamed from: a */
        public static Field m21212a(String str, int i, AbstractC3280a<?, ?> aVar, boolean z) {
            return new Field(aVar.mo21195a(), z, aVar.mo21193b(), false, str, i, null, aVar);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            int a = C3253a.m21349a(parcel);
            C3253a.m21343a(parcel, 1, this.f21686h);
            C3253a.m21343a(parcel, 2, this.f21679a);
            C3253a.m21323a(parcel, 3, this.f21680b);
            C3253a.m21343a(parcel, 4, this.f21681c);
            C3253a.m21323a(parcel, 5, this.f21682d);
            C3253a.m21328a(parcel, 6, this.f21683e, false);
            C3253a.m21343a(parcel, 7, m21210b());
            C3253a.m21328a(parcel, 8, m21200f(), false);
            C3253a.m21338a(parcel, 9, (Parcelable) m21198g(), i, false);
            C3253a.m21348a(parcel, a);
        }

        public String toString() {
            C3262y.C3263a a = C3262y.m21262a(this).m21259a("versionCode", Integer.valueOf(this.f21686h)).m21259a("typeIn", Integer.valueOf(this.f21679a)).m21259a("typeInArray", Boolean.valueOf(this.f21680b)).m21259a("typeOut", Integer.valueOf(this.f21681c)).m21259a("typeOutArray", Boolean.valueOf(this.f21682d)).m21259a("outputFieldName", this.f21683e).m21259a("safeParcelFieldId", Integer.valueOf(this.f21684f)).m21259a("concreteTypeName", m21200f());
            Class<? extends FastJsonResponse> cls = this.f21685g;
            if (cls != null) {
                a.m21259a("concreteType.class", cls.getCanonicalName());
            }
            AbstractC3280a<I, O> aVar = this.f21689k;
            if (aVar != null) {
                a.m21259a("converterName", aVar.getClass().getCanonicalName());
            }
            return a.toString();
        }
    }

    /* renamed from: b */
    private final <I, O> void m21225b(Field<I, O> field, I i) {
        String str = field.f21683e;
        O a = field.m21214a((Field<I, O>) i);
        switch (field.f21681c) {
            case 0:
                if (m21228a(str, a)) {
                    mo21159a((Field<?, ?>) field, str, ((Integer) a).intValue());
                    return;
                }
                return;
            case 1:
                mo21154a((Field<?, ?>) field, str, (BigInteger) a);
                return;
            case 2:
                if (m21228a(str, a)) {
                    mo21158a((Field<?, ?>) field, str, ((Long) a).longValue());
                    return;
                }
                return;
            case 3:
            default:
                int i2 = field.f21681c;
                StringBuilder sb = new StringBuilder(44);
                sb.append("Unsupported type for conversion: ");
                sb.append(i2);
                throw new IllegalStateException(sb.toString());
            case 4:
                if (m21228a(str, a)) {
                    mo21161a((Field<?, ?>) field, str, ((Double) a).doubleValue());
                    return;
                }
                return;
            case 5:
                mo21155a((Field<?, ?>) field, str, (BigDecimal) a);
                return;
            case 6:
                if (m21228a(str, a)) {
                    mo21151a((Field<?, ?>) field, str, ((Boolean) a).booleanValue());
                    return;
                }
                return;
            case 7:
                mo21156a((Field<?, ?>) field, str, (String) a);
                return;
            case 8:
            case 9:
                if (m21228a(str, a)) {
                    mo21150a((Field<?, ?>) field, str, (byte[]) a);
                    return;
                }
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static <O, I> I m21236a(Field<I, O> field, Object obj) {
        return ((Field) field).f21689k != null ? field.m21209b(obj) : obj;
    }

    /* renamed from: a */
    public final <O> void m21238a(Field<Integer, O> field, int i) {
        if (((Field) field).f21689k != null) {
            m21225b((Field<Field<Integer, O>, O>) field, (Field<Integer, O>) Integer.valueOf(i));
        } else {
            mo21159a((Field<?, ?>) field, field.f21683e, i);
        }
    }

    /* renamed from: a */
    public final <O> void m21232a(Field<ArrayList<Integer>, O> field, ArrayList<Integer> arrayList) {
        if (((Field) field).f21689k != null) {
            m21225b((Field<Field<ArrayList<Integer>, O>, O>) field, (Field<ArrayList<Integer>, O>) arrayList);
        } else {
            mo21153a(field, field.f21683e, arrayList);
        }
    }

    /* renamed from: a */
    public final <O> void m21233a(Field<BigInteger, O> field, BigInteger bigInteger) {
        if (((Field) field).f21689k != null) {
            m21225b((Field<Field<BigInteger, O>, O>) field, (Field<BigInteger, O>) bigInteger);
        } else {
            mo21154a(field, field.f21683e, bigInteger);
        }
    }

    /* renamed from: b */
    public final <O> void m21224b(Field<ArrayList<BigInteger>, O> field, ArrayList<BigInteger> arrayList) {
        if (((Field) field).f21689k != null) {
            m21225b((Field<Field<ArrayList<BigInteger>, O>, O>) field, (Field<ArrayList<BigInteger>, O>) arrayList);
        } else {
            mo21143b(field, field.f21683e, arrayList);
        }
    }

    /* renamed from: a */
    public final <O> void m21237a(Field<Long, O> field, long j) {
        if (((Field) field).f21689k != null) {
            m21225b((Field<Field<Long, O>, O>) field, (Field<Long, O>) Long.valueOf(j));
        } else {
            mo21158a((Field<?, ?>) field, field.f21683e, j);
        }
    }

    /* renamed from: c */
    public final <O> void m21223c(Field<ArrayList<Long>, O> field, ArrayList<Long> arrayList) {
        if (((Field) field).f21689k != null) {
            m21225b((Field<Field<ArrayList<Long>, O>, O>) field, (Field<ArrayList<Long>, O>) arrayList);
        } else {
            mo21139c(field, field.f21683e, arrayList);
        }
    }

    /* renamed from: a */
    public final <O> void m21239a(Field<Float, O> field, float f) {
        if (((Field) field).f21689k != null) {
            m21225b((Field<Field<Float, O>, O>) field, (Field<Float, O>) Float.valueOf(f));
        } else {
            mo21160a((Field<?, ?>) field, field.f21683e, f);
        }
    }

    /* renamed from: d */
    public final <O> void m21222d(Field<ArrayList<Float>, O> field, ArrayList<Float> arrayList) {
        if (((Field) field).f21689k != null) {
            m21225b((Field<Field<ArrayList<Float>, O>, O>) field, (Field<ArrayList<Float>, O>) arrayList);
        } else {
            mo21138d(field, field.f21683e, arrayList);
        }
    }

    /* renamed from: a */
    public final <O> void m21240a(Field<Double, O> field, double d) {
        if (((Field) field).f21689k != null) {
            m21225b((Field<Field<Double, O>, O>) field, (Field<Double, O>) Double.valueOf(d));
        } else {
            mo21161a(field, field.f21683e, d);
        }
    }

    /* renamed from: e */
    public final <O> void m21221e(Field<ArrayList<Double>, O> field, ArrayList<Double> arrayList) {
        if (((Field) field).f21689k != null) {
            m21225b((Field<Field<ArrayList<Double>, O>, O>) field, (Field<ArrayList<Double>, O>) arrayList);
        } else {
            mo21137e(field, field.f21683e, arrayList);
        }
    }

    /* renamed from: a */
    public final <O> void m21234a(Field<BigDecimal, O> field, BigDecimal bigDecimal) {
        if (((Field) field).f21689k != null) {
            m21225b((Field<Field<BigDecimal, O>, O>) field, (Field<BigDecimal, O>) bigDecimal);
        } else {
            mo21155a(field, field.f21683e, bigDecimal);
        }
    }

    /* renamed from: f */
    public final <O> void m21220f(Field<ArrayList<BigDecimal>, O> field, ArrayList<BigDecimal> arrayList) {
        if (((Field) field).f21689k != null) {
            m21225b((Field<Field<ArrayList<BigDecimal>, O>, O>) field, (Field<ArrayList<BigDecimal>, O>) arrayList);
        } else {
            mo21136f(field, field.f21683e, arrayList);
        }
    }

    /* renamed from: a */
    public final <O> void m21230a(Field<Boolean, O> field, boolean z) {
        if (((Field) field).f21689k != null) {
            m21225b((Field<Field<Boolean, O>, O>) field, (Field<Boolean, O>) Boolean.valueOf(z));
        } else {
            mo21151a(field, field.f21683e, z);
        }
    }

    /* renamed from: g */
    public final <O> void m21219g(Field<ArrayList<Boolean>, O> field, ArrayList<Boolean> arrayList) {
        if (((Field) field).f21689k != null) {
            m21225b((Field<Field<ArrayList<Boolean>, O>, O>) field, (Field<ArrayList<Boolean>, O>) arrayList);
        } else {
            mo21135g(field, field.f21683e, arrayList);
        }
    }

    /* renamed from: a */
    public final <O> void m21235a(Field<String, O> field, String str) {
        if (((Field) field).f21689k != null) {
            m21225b((Field<Field<String, O>, O>) field, (Field<String, O>) str);
        } else {
            mo21156a(field, field.f21683e, str);
        }
    }

    /* renamed from: h */
    public final <O> void m21218h(Field<ArrayList<String>, O> field, ArrayList<String> arrayList) {
        if (((Field) field).f21689k != null) {
            m21225b((Field<Field<ArrayList<String>, O>, O>) field, (Field<ArrayList<String>, O>) arrayList);
        } else {
            mo21134h(field, field.f21683e, arrayList);
        }
    }

    /* renamed from: a */
    public final <O> void m21229a(Field<byte[], O> field, byte[] bArr) {
        if (((Field) field).f21689k != null) {
            m21225b((Field<Field<byte[], O>, O>) field, (Field<byte[], O>) bArr);
        } else {
            mo21150a((Field<?, ?>) field, field.f21683e, bArr);
        }
    }

    /* renamed from: a */
    public final <O> void m21231a(Field<Map<String, String>, O> field, Map<String, String> map) {
        if (((Field) field).f21689k != null) {
            m21225b((Field<Field<Map<String, String>, O>, O>) field, (Field<Map<String, String>, O>) map);
        } else {
            mo21152a(field, field.f21683e, map);
        }
    }

    @KeepForSdk
    /* renamed from: a */
    protected void mo21159a(Field<?, ?> field, String str, int i) {
        throw new UnsupportedOperationException("Integer not supported");
    }

    /* renamed from: a */
    protected void mo21153a(Field<?, ?> field, String str, ArrayList<Integer> arrayList) {
        throw new UnsupportedOperationException("Integer list not supported");
    }

    /* renamed from: a */
    protected void mo21154a(Field<?, ?> field, String str, BigInteger bigInteger) {
        throw new UnsupportedOperationException("BigInteger not supported");
    }

    /* renamed from: b */
    protected void mo21143b(Field<?, ?> field, String str, ArrayList<BigInteger> arrayList) {
        throw new UnsupportedOperationException("BigInteger list not supported");
    }

    @KeepForSdk
    /* renamed from: a */
    protected void mo21158a(Field<?, ?> field, String str, long j) {
        throw new UnsupportedOperationException("Long not supported");
    }

    /* renamed from: c */
    protected void mo21139c(Field<?, ?> field, String str, ArrayList<Long> arrayList) {
        throw new UnsupportedOperationException("Long list not supported");
    }

    /* renamed from: a */
    protected void mo21160a(Field<?, ?> field, String str, float f) {
        throw new UnsupportedOperationException("Float not supported");
    }

    /* renamed from: d */
    protected void mo21138d(Field<?, ?> field, String str, ArrayList<Float> arrayList) {
        throw new UnsupportedOperationException("Float list not supported");
    }

    /* renamed from: a */
    protected void mo21161a(Field<?, ?> field, String str, double d) {
        throw new UnsupportedOperationException("Double not supported");
    }

    /* renamed from: e */
    protected void mo21137e(Field<?, ?> field, String str, ArrayList<Double> arrayList) {
        throw new UnsupportedOperationException("Double list not supported");
    }

    /* renamed from: a */
    protected void mo21155a(Field<?, ?> field, String str, BigDecimal bigDecimal) {
        throw new UnsupportedOperationException("BigDecimal not supported");
    }

    /* renamed from: f */
    protected void mo21136f(Field<?, ?> field, String str, ArrayList<BigDecimal> arrayList) {
        throw new UnsupportedOperationException("BigDecimal list not supported");
    }

    @KeepForSdk
    /* renamed from: a */
    protected void mo21151a(Field<?, ?> field, String str, boolean z) {
        throw new UnsupportedOperationException("Boolean not supported");
    }

    /* renamed from: g */
    protected void mo21135g(Field<?, ?> field, String str, ArrayList<Boolean> arrayList) {
        throw new UnsupportedOperationException("Boolean list not supported");
    }

    @KeepForSdk
    /* renamed from: a */
    protected void mo21156a(Field<?, ?> field, String str, String str2) {
        throw new UnsupportedOperationException("String not supported");
    }

    @KeepForSdk
    /* renamed from: h */
    protected void mo21134h(Field<?, ?> field, String str, ArrayList<String> arrayList) {
        throw new UnsupportedOperationException("String list not supported");
    }

    @KeepForSdk
    /* renamed from: a */
    protected void mo21150a(Field<?, ?> field, String str, byte[] bArr) {
        throw new UnsupportedOperationException("byte[] not supported");
    }

    /* renamed from: a */
    protected void mo21152a(Field<?, ?> field, String str, Map<String, String> map) {
        throw new UnsupportedOperationException("String map not supported");
    }

    /* renamed from: a */
    private static <O> boolean m21228a(String str, O o) {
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
    public <T extends FastJsonResponse> void mo21157a(Field<?, ?> field, String str, T t) {
        throw new UnsupportedOperationException("Concrete type not supported");
    }

    @KeepForSdk
    /* renamed from: i */
    public <T extends FastJsonResponse> void mo21133i(Field<?, ?> field, String str, ArrayList<T> arrayList) {
        throw new UnsupportedOperationException("Concrete type array not supported");
    }

    @KeepForSdk
    public String toString() {
        Map<String, Field<?, ?>> a = mo21162a();
        StringBuilder sb = new StringBuilder(100);
        for (String str : a.keySet()) {
            Field<?, ?> field = a.get(str);
            if (m21241a(field)) {
                Object a2 = m21236a(field, m21226b(field));
                if (sb.length() == 0) {
                    sb.append("{");
                } else {
                    sb.append(",");
                }
                sb.append("\"");
                sb.append(str);
                sb.append("\":");
                if (a2 != null) {
                    switch (field.f21681c) {
                        case 8:
                            sb.append("\"");
                            sb.append(C3316c.m21058a((byte[]) a2));
                            sb.append("\"");
                            continue;
                        case 9:
                            sb.append("\"");
                            sb.append(C3316c.m21056b((byte[]) a2));
                            sb.append("\"");
                            continue;
                        case 10:
                            C3332s.m20997a(sb, (HashMap) a2);
                            continue;
                        default:
                            if (!field.f21680b) {
                                m21227a(sb, field, a2);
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
                                        m21227a(sb, field, obj);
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
            sb.append(C1705g.f11538d);
        } else {
            sb.append("{}");
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    /* renamed from: b */
    public Object m21226b(Field field) {
        String str = field.f21683e;
        if (field.f21685g == null) {
            return mo21147a(field.f21683e);
        }
        C3156aa.m21629a(mo21147a(field.f21683e) == null, "Concrete field shouldn't be value object: %s", field.f21683e);
        boolean z = field.f21682d;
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
    private static void m21227a(StringBuilder sb, Field field, Object obj) {
        if (field.f21679a == 11) {
            sb.append(((FastJsonResponse) field.f21685g.cast(obj)).toString());
        } else if (field.f21679a == 7) {
            sb.append("\"");
            sb.append(C3331r.m20998b((String) obj));
            sb.append("\"");
        } else {
            sb.append(obj);
        }
    }
}
