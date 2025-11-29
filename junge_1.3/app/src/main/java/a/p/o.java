package a.p;

import android.os.Bundle;
import android.os.Parcelable;
import java.io.Serializable;

/* loaded from: classes.dex */
public abstract class o<T> {

    /* renamed from: b  reason: collision with root package name */
    public static final o<Integer> f1216b = new c(false);

    /* renamed from: c  reason: collision with root package name */
    public static final o<Integer> f1217c = new d(false);

    /* renamed from: d  reason: collision with root package name */
    public static final o<int[]> f1218d = new e(true);

    /* renamed from: e  reason: collision with root package name */
    public static final o<Long> f1219e = new f(false);

    /* renamed from: f  reason: collision with root package name */
    public static final o<long[]> f1220f = new g(true);

    /* renamed from: g  reason: collision with root package name */
    public static final o<Float> f1221g = new h(false);
    public static final o<float[]> h = new i(true);
    public static final o<Boolean> i = new j(false);
    public static final o<boolean[]> j = new k(true);
    public static final o<String> k = new a(true);
    public static final o<String[]> l = new b(true);

    /* renamed from: a  reason: collision with root package name */
    public final boolean f1222a;

    /* loaded from: classes.dex */
    public static class a extends o<String> {
        public a(boolean z) {
            super(z);
        }

        @Override // a.p.o
        public String a(Bundle bundle, String str) {
            return (String) bundle.get(str);
        }

        @Override // a.p.o
        public String b() {
            return "string";
        }

        @Override // a.p.o
        public String c(String str) {
            return str;
        }

        @Override // a.p.o
        public void d(Bundle bundle, String str, String str2) {
            bundle.putString(str, str2);
        }
    }

    /* loaded from: classes.dex */
    public static class b extends o<String[]> {
        public b(boolean z) {
            super(z);
        }

        @Override // a.p.o
        public String[] a(Bundle bundle, String str) {
            return (String[]) bundle.get(str);
        }

        @Override // a.p.o
        public String b() {
            return "string[]";
        }

        @Override // a.p.o
        public String[] c(String str) {
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // a.p.o
        public void d(Bundle bundle, String str, String[] strArr) {
            bundle.putStringArray(str, strArr);
        }
    }

    /* loaded from: classes.dex */
    public static class c extends o<Integer> {
        public c(boolean z) {
            super(z);
        }

        @Override // a.p.o
        public Integer a(Bundle bundle, String str) {
            return (Integer) bundle.get(str);
        }

        @Override // a.p.o
        public String b() {
            return "integer";
        }

        @Override // a.p.o
        public Integer c(String str) {
            return Integer.valueOf(str.startsWith("0x") ? Integer.parseInt(str.substring(2), 16) : Integer.parseInt(str));
        }

        @Override // a.p.o
        public void d(Bundle bundle, String str, Integer num) {
            bundle.putInt(str, num.intValue());
        }
    }

    /* loaded from: classes.dex */
    public static class d extends o<Integer> {
        public d(boolean z) {
            super(z);
        }

        @Override // a.p.o
        public Integer a(Bundle bundle, String str) {
            return (Integer) bundle.get(str);
        }

        @Override // a.p.o
        public String b() {
            return "reference";
        }

        @Override // a.p.o
        public Integer c(String str) {
            throw new UnsupportedOperationException("References don't support parsing string values.");
        }

        @Override // a.p.o
        public void d(Bundle bundle, String str, Integer num) {
            bundle.putInt(str, num.intValue());
        }
    }

    /* loaded from: classes.dex */
    public static class e extends o<int[]> {
        public e(boolean z) {
            super(z);
        }

        @Override // a.p.o
        public int[] a(Bundle bundle, String str) {
            return (int[]) bundle.get(str);
        }

        @Override // a.p.o
        public String b() {
            return "integer[]";
        }

        @Override // a.p.o
        public int[] c(String str) {
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // a.p.o
        public void d(Bundle bundle, String str, int[] iArr) {
            bundle.putIntArray(str, iArr);
        }
    }

    /* loaded from: classes.dex */
    public static class f extends o<Long> {
        public f(boolean z) {
            super(z);
        }

        @Override // a.p.o
        public Long a(Bundle bundle, String str) {
            return (Long) bundle.get(str);
        }

        @Override // a.p.o
        public String b() {
            return "long";
        }

        @Override // a.p.o
        public Long c(String str) {
            if (str.endsWith("L")) {
                str = str.substring(0, str.length() - 1);
            }
            return Long.valueOf(str.startsWith("0x") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str));
        }

        @Override // a.p.o
        public void d(Bundle bundle, String str, Long l) {
            bundle.putLong(str, l.longValue());
        }
    }

    /* loaded from: classes.dex */
    public static class g extends o<long[]> {
        public g(boolean z) {
            super(z);
        }

        @Override // a.p.o
        public long[] a(Bundle bundle, String str) {
            return (long[]) bundle.get(str);
        }

        @Override // a.p.o
        public String b() {
            return "long[]";
        }

        @Override // a.p.o
        public long[] c(String str) {
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // a.p.o
        public void d(Bundle bundle, String str, long[] jArr) {
            bundle.putLongArray(str, jArr);
        }
    }

    /* loaded from: classes.dex */
    public static class h extends o<Float> {
        public h(boolean z) {
            super(z);
        }

        @Override // a.p.o
        public Float a(Bundle bundle, String str) {
            return (Float) bundle.get(str);
        }

        @Override // a.p.o
        public String b() {
            return "float";
        }

        @Override // a.p.o
        public Float c(String str) {
            return Float.valueOf(Float.parseFloat(str));
        }

        @Override // a.p.o
        public void d(Bundle bundle, String str, Float f2) {
            bundle.putFloat(str, f2.floatValue());
        }
    }

    /* loaded from: classes.dex */
    public static class i extends o<float[]> {
        public i(boolean z) {
            super(z);
        }

        @Override // a.p.o
        public float[] a(Bundle bundle, String str) {
            return (float[]) bundle.get(str);
        }

        @Override // a.p.o
        public String b() {
            return "float[]";
        }

        @Override // a.p.o
        public float[] c(String str) {
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // a.p.o
        public void d(Bundle bundle, String str, float[] fArr) {
            bundle.putFloatArray(str, fArr);
        }
    }

    /* loaded from: classes.dex */
    public static class j extends o<Boolean> {
        public j(boolean z) {
            super(z);
        }

        @Override // a.p.o
        public Boolean a(Bundle bundle, String str) {
            return (Boolean) bundle.get(str);
        }

        @Override // a.p.o
        public String b() {
            return "boolean";
        }

        @Override // a.p.o
        public Boolean c(String str) {
            if ("true".equals(str)) {
                return Boolean.TRUE;
            }
            if ("false".equals(str)) {
                return Boolean.FALSE;
            }
            throw new IllegalArgumentException("A boolean NavType only accepts \"true\" or \"false\" values.");
        }

        @Override // a.p.o
        public void d(Bundle bundle, String str, Boolean bool) {
            bundle.putBoolean(str, bool.booleanValue());
        }
    }

    /* loaded from: classes.dex */
    public static class k extends o<boolean[]> {
        public k(boolean z) {
            super(z);
        }

        @Override // a.p.o
        public boolean[] a(Bundle bundle, String str) {
            return (boolean[]) bundle.get(str);
        }

        @Override // a.p.o
        public String b() {
            return "boolean[]";
        }

        @Override // a.p.o
        public boolean[] c(String str) {
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // a.p.o
        public void d(Bundle bundle, String str, boolean[] zArr) {
            bundle.putBooleanArray(str, zArr);
        }
    }

    /* loaded from: classes.dex */
    public static final class l<D extends Enum> extends p<D> {
        public final Class<D> n;

        public l(Class<D> cls) {
            super(false, cls);
            if (cls.isEnum()) {
                this.n = cls;
                return;
            }
            throw new IllegalArgumentException(cls + " is not an Enum type.");
        }

        @Override // a.p.o.p, a.p.o
        public String b() {
            return this.n.getName();
        }

        /* renamed from: f */
        public D e(String str) {
            D[] enumConstants;
            for (D d2 : this.n.getEnumConstants()) {
                if (d2.name().equals(str)) {
                    return d2;
                }
            }
            throw new IllegalArgumentException("Enum value " + str + " not found for type " + this.n.getName() + ".");
        }
    }

    /* loaded from: classes.dex */
    public static final class m<D extends Parcelable> extends o<D[]> {
        public final Class<D[]> m;

        public m(Class<D> cls) {
            super(true);
            if (Parcelable.class.isAssignableFrom(cls)) {
                try {
                    this.m = (Class<D[]>) Class.forName("[L" + cls.getName() + ";");
                } catch (ClassNotFoundException e2) {
                    throw new RuntimeException(e2);
                }
            } else {
                throw new IllegalArgumentException(cls + " does not implement Parcelable.");
            }
        }

        @Override // a.p.o
        public Object a(Bundle bundle, String str) {
            return (Parcelable[]) bundle.get(str);
        }

        @Override // a.p.o
        public String b() {
            return this.m.getName();
        }

        @Override // a.p.o
        public Object c(String str) {
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // a.p.o
        public void d(Bundle bundle, String str, Object obj) {
            Parcelable[] parcelableArr = (Parcelable[]) obj;
            this.m.cast(parcelableArr);
            bundle.putParcelableArray(str, parcelableArr);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || m.class != obj.getClass()) {
                return false;
            }
            return this.m.equals(((m) obj).m);
        }

        public int hashCode() {
            return this.m.hashCode();
        }
    }

    /* loaded from: classes.dex */
    public static final class n<D> extends o<D> {
        public final Class<D> m;

        public n(Class<D> cls) {
            super(true);
            if (Parcelable.class.isAssignableFrom(cls) || Serializable.class.isAssignableFrom(cls)) {
                this.m = cls;
                return;
            }
            throw new IllegalArgumentException(cls + " does not implement Parcelable or Serializable.");
        }

        @Override // a.p.o
        public D a(Bundle bundle, String str) {
            return (D) bundle.get(str);
        }

        @Override // a.p.o
        public String b() {
            return this.m.getName();
        }

        @Override // a.p.o
        public D c(String str) {
            throw new UnsupportedOperationException("Parcelables don't support default values.");
        }

        @Override // a.p.o
        public void d(Bundle bundle, String str, D d2) {
            this.m.cast(d2);
            if (d2 == null || (d2 instanceof Parcelable)) {
                bundle.putParcelable(str, (Parcelable) d2);
            } else if (d2 instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) d2);
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || n.class != obj.getClass()) {
                return false;
            }
            return this.m.equals(((n) obj).m);
        }

        public int hashCode() {
            return this.m.hashCode();
        }
    }

    /* renamed from: a.p.o$o  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0025o<D extends Serializable> extends o<D[]> {
        public final Class<D[]> m;

        public C0025o(Class<D> cls) {
            super(true);
            if (Serializable.class.isAssignableFrom(cls)) {
                try {
                    this.m = (Class<D[]>) Class.forName("[L" + cls.getName() + ";");
                } catch (ClassNotFoundException e2) {
                    throw new RuntimeException(e2);
                }
            } else {
                throw new IllegalArgumentException(cls + " does not implement Serializable.");
            }
        }

        @Override // a.p.o
        public Object a(Bundle bundle, String str) {
            return (Serializable[]) bundle.get(str);
        }

        @Override // a.p.o
        public String b() {
            return this.m.getName();
        }

        @Override // a.p.o
        public Object c(String str) {
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.io.Serializable[], java.io.Serializable] */
        /* JADX WARN: Unknown variable types count: 1 */
        @Override // a.p.o
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void d(android.os.Bundle r2, java.lang.String r3, java.lang.Object r4) {
            /*
                r1 = this;
                java.io.Serializable[] r4 = (java.io.Serializable[]) r4
                java.lang.Class<D extends java.io.Serializable[]> r0 = r1.m
                r0.cast(r4)
                r2.putSerializable(r3, r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: a.p.o.C0025o.d(android.os.Bundle, java.lang.String, java.lang.Object):void");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C0025o.class != obj.getClass()) {
                return false;
            }
            return this.m.equals(((C0025o) obj).m);
        }

        public int hashCode() {
            return this.m.hashCode();
        }
    }

    /* loaded from: classes.dex */
    public static class p<D extends Serializable> extends o<D> {
        public final Class<D> m;

        public p(Class<D> cls) {
            super(true);
            if (!Serializable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException(cls + " does not implement Serializable.");
            } else if (!cls.isEnum()) {
                this.m = cls;
            } else {
                throw new IllegalArgumentException(cls + " is an Enum. You should use EnumType instead.");
            }
        }

        public p(boolean z, Class<D> cls) {
            super(z);
            if (Serializable.class.isAssignableFrom(cls)) {
                this.m = cls;
                return;
            }
            throw new IllegalArgumentException(cls + " does not implement Serializable.");
        }

        @Override // a.p.o
        public Object a(Bundle bundle, String str) {
            return (Serializable) bundle.get(str);
        }

        @Override // a.p.o
        public String b() {
            return this.m.getName();
        }

        @Override // a.p.o
        public void d(Bundle bundle, String str, Object obj) {
            Serializable serializable = (Serializable) obj;
            this.m.cast(serializable);
            bundle.putSerializable(str, serializable);
        }

        /* renamed from: e */
        public D c(String str) {
            throw new UnsupportedOperationException("Serializables don't support default values.");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return this.m.equals(((p) obj).m);
        }

        public int hashCode() {
            return this.m.hashCode();
        }
    }

    public o(boolean z) {
        this.f1222a = z;
    }

    public abstract T a(Bundle bundle, String str);

    public abstract String b();

    public abstract T c(String str);

    public abstract void d(Bundle bundle, String str, T t);

    public String toString() {
        return b();
    }
}
