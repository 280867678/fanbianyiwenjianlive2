package com.google.android.gms.internal.measurement;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.gz */
/* loaded from: classes.dex */
final class C3632gz {

    /* renamed from: a */
    static final boolean f22265a;

    /* renamed from: b */
    private static final Logger f22266b = Logger.getLogger(C3632gz.class.getName());

    /* renamed from: c */
    private static final Unsafe f22267c = m20221c();

    /* renamed from: d */
    private static final Class<?> f22268d = C3510cs.m20682b();

    /* renamed from: e */
    private static final boolean f22269e = m20215d(Long.TYPE);

    /* renamed from: f */
    private static final boolean f22270f = m20215d(Integer.TYPE);

    /* renamed from: g */
    private static final AbstractC3636d f22271g;

    /* renamed from: h */
    private static final boolean f22272h;

    /* renamed from: i */
    private static final boolean f22273i;

    /* renamed from: j */
    private static final long f22274j;

    /* renamed from: k */
    private static final long f22275k;

    /* renamed from: l */
    private static final long f22276l;

    /* renamed from: m */
    private static final long f22277m;

    /* renamed from: n */
    private static final long f22278n;

    /* renamed from: o */
    private static final long f22279o;

    /* renamed from: p */
    private static final long f22280p;

    /* renamed from: q */
    private static final long f22281q;

    /* renamed from: r */
    private static final long f22282r;

    /* renamed from: s */
    private static final long f22283s;

    /* renamed from: t */
    private static final long f22284t;

    /* renamed from: u */
    private static final long f22285u;

    /* renamed from: v */
    private static final long f22286v;

    /* renamed from: w */
    private static final long f22287w;

    /* renamed from: x */
    private static final int f22288x;

    private C3632gz() {
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.gz$a */
    /* loaded from: classes.dex */
    static final class C3633a extends AbstractC3636d {
        C3633a(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.measurement.C3632gz.AbstractC3636d
        /* renamed from: a */
        public final byte mo20198a(Object obj, long j) {
            if (C3632gz.f22265a) {
                return C3632gz.m20202k(obj, j);
            }
            return C3632gz.m20201l(obj, j);
        }

        @Override // com.google.android.gms.internal.measurement.C3632gz.AbstractC3636d
        /* renamed from: a */
        public final void mo20197a(Object obj, long j, byte b) {
            if (C3632gz.f22265a) {
                C3632gz.m20218c(obj, j, b);
            } else {
                C3632gz.m20213d(obj, j, b);
            }
        }

        @Override // com.google.android.gms.internal.measurement.C3632gz.AbstractC3636d
        /* renamed from: b */
        public final boolean mo20191b(Object obj, long j) {
            if (C3632gz.f22265a) {
                return C3632gz.m20200m(obj, j);
            }
            return C3632gz.m20199n(obj, j);
        }

        @Override // com.google.android.gms.internal.measurement.C3632gz.AbstractC3636d
        /* renamed from: a */
        public final void mo20192a(Object obj, long j, boolean z) {
            if (C3632gz.f22265a) {
                C3632gz.m20212d(obj, j, z);
            } else {
                C3632gz.m20209e(obj, j, z);
            }
        }

        @Override // com.google.android.gms.internal.measurement.C3632gz.AbstractC3636d
        /* renamed from: c */
        public final float mo20190c(Object obj, long j) {
            return Float.intBitsToFloat(m20188e(obj, j));
        }

        @Override // com.google.android.gms.internal.measurement.C3632gz.AbstractC3636d
        /* renamed from: a */
        public final void mo20195a(Object obj, long j, float f) {
            m20194a(obj, j, Float.floatToIntBits(f));
        }

        @Override // com.google.android.gms.internal.measurement.C3632gz.AbstractC3636d
        /* renamed from: d */
        public final double mo20189d(Object obj, long j) {
            return Double.longBitsToDouble(m20187f(obj, j));
        }

        @Override // com.google.android.gms.internal.measurement.C3632gz.AbstractC3636d
        /* renamed from: a */
        public final void mo20196a(Object obj, long j, double d) {
            m20193a(obj, j, Double.doubleToLongBits(d));
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.gz$b */
    /* loaded from: classes.dex */
    static final class C3634b extends AbstractC3636d {
        C3634b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.measurement.C3632gz.AbstractC3636d
        /* renamed from: a */
        public final byte mo20198a(Object obj, long j) {
            return this.f22289a.getByte(obj, j);
        }

        @Override // com.google.android.gms.internal.measurement.C3632gz.AbstractC3636d
        /* renamed from: a */
        public final void mo20197a(Object obj, long j, byte b) {
            this.f22289a.putByte(obj, j, b);
        }

        @Override // com.google.android.gms.internal.measurement.C3632gz.AbstractC3636d
        /* renamed from: b */
        public final boolean mo20191b(Object obj, long j) {
            return this.f22289a.getBoolean(obj, j);
        }

        @Override // com.google.android.gms.internal.measurement.C3632gz.AbstractC3636d
        /* renamed from: a */
        public final void mo20192a(Object obj, long j, boolean z) {
            this.f22289a.putBoolean(obj, j, z);
        }

        @Override // com.google.android.gms.internal.measurement.C3632gz.AbstractC3636d
        /* renamed from: c */
        public final float mo20190c(Object obj, long j) {
            return this.f22289a.getFloat(obj, j);
        }

        @Override // com.google.android.gms.internal.measurement.C3632gz.AbstractC3636d
        /* renamed from: a */
        public final void mo20195a(Object obj, long j, float f) {
            this.f22289a.putFloat(obj, j, f);
        }

        @Override // com.google.android.gms.internal.measurement.C3632gz.AbstractC3636d
        /* renamed from: d */
        public final double mo20189d(Object obj, long j) {
            return this.f22289a.getDouble(obj, j);
        }

        @Override // com.google.android.gms.internal.measurement.C3632gz.AbstractC3636d
        /* renamed from: a */
        public final void mo20196a(Object obj, long j, double d) {
            this.f22289a.putDouble(obj, j, d);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.gz$c */
    /* loaded from: classes.dex */
    static final class C3635c extends AbstractC3636d {
        C3635c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.measurement.C3632gz.AbstractC3636d
        /* renamed from: a */
        public final byte mo20198a(Object obj, long j) {
            if (C3632gz.f22265a) {
                return C3632gz.m20202k(obj, j);
            }
            return C3632gz.m20201l(obj, j);
        }

        @Override // com.google.android.gms.internal.measurement.C3632gz.AbstractC3636d
        /* renamed from: a */
        public final void mo20197a(Object obj, long j, byte b) {
            if (C3632gz.f22265a) {
                C3632gz.m20218c(obj, j, b);
            } else {
                C3632gz.m20213d(obj, j, b);
            }
        }

        @Override // com.google.android.gms.internal.measurement.C3632gz.AbstractC3636d
        /* renamed from: b */
        public final boolean mo20191b(Object obj, long j) {
            if (C3632gz.f22265a) {
                return C3632gz.m20200m(obj, j);
            }
            return C3632gz.m20199n(obj, j);
        }

        @Override // com.google.android.gms.internal.measurement.C3632gz.AbstractC3636d
        /* renamed from: a */
        public final void mo20192a(Object obj, long j, boolean z) {
            if (C3632gz.f22265a) {
                C3632gz.m20212d(obj, j, z);
            } else {
                C3632gz.m20209e(obj, j, z);
            }
        }

        @Override // com.google.android.gms.internal.measurement.C3632gz.AbstractC3636d
        /* renamed from: c */
        public final float mo20190c(Object obj, long j) {
            return Float.intBitsToFloat(m20188e(obj, j));
        }

        @Override // com.google.android.gms.internal.measurement.C3632gz.AbstractC3636d
        /* renamed from: a */
        public final void mo20195a(Object obj, long j, float f) {
            m20194a(obj, j, Float.floatToIntBits(f));
        }

        @Override // com.google.android.gms.internal.measurement.C3632gz.AbstractC3636d
        /* renamed from: d */
        public final double mo20189d(Object obj, long j) {
            return Double.longBitsToDouble(m20187f(obj, j));
        }

        @Override // com.google.android.gms.internal.measurement.C3632gz.AbstractC3636d
        /* renamed from: a */
        public final void mo20196a(Object obj, long j, double d) {
            m20193a(obj, j, Double.doubleToLongBits(d));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m20239a() {
        return f22273i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.gz$d */
    /* loaded from: classes.dex */
    public static abstract class AbstractC3636d {

        /* renamed from: a */
        Unsafe f22289a;

        AbstractC3636d(Unsafe unsafe) {
            this.f22289a = unsafe;
        }

        /* renamed from: a */
        public abstract byte mo20198a(Object obj, long j);

        /* renamed from: a */
        public abstract void mo20197a(Object obj, long j, byte b);

        /* renamed from: a */
        public abstract void mo20196a(Object obj, long j, double d);

        /* renamed from: a */
        public abstract void mo20195a(Object obj, long j, float f);

        /* renamed from: a */
        public abstract void mo20192a(Object obj, long j, boolean z);

        /* renamed from: b */
        public abstract boolean mo20191b(Object obj, long j);

        /* renamed from: c */
        public abstract float mo20190c(Object obj, long j);

        /* renamed from: d */
        public abstract double mo20189d(Object obj, long j);

        /* renamed from: e */
        public final int m20188e(Object obj, long j) {
            return this.f22289a.getInt(obj, j);
        }

        /* renamed from: a */
        public final void m20194a(Object obj, long j, int i) {
            this.f22289a.putInt(obj, j, i);
        }

        /* renamed from: f */
        public final long m20187f(Object obj, long j) {
            return this.f22289a.getLong(obj, j);
        }

        /* renamed from: a */
        public final void m20193a(Object obj, long j, long j2) {
            this.f22289a.putLong(obj, j, j2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static boolean m20226b() {
        return f22272h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T> T m20238a(Class<T> cls) {
        try {
            return (T) f22267c.allocateInstance(cls);
        } catch (InstantiationException e) {
            throw new IllegalStateException(e);
        }
    }

    /* renamed from: b */
    private static int m20225b(Class<?> cls) {
        if (f22273i) {
            return f22271g.f22289a.arrayBaseOffset(cls);
        }
        return -1;
    }

    /* renamed from: c */
    private static int m20220c(Class<?> cls) {
        if (f22273i) {
            return f22271g.f22289a.arrayIndexScale(cls);
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m20236a(Object obj, long j) {
        return f22271g.m20188e(obj, j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m20232a(Object obj, long j, int i) {
        f22271g.m20194a(obj, j, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static long m20224b(Object obj, long j) {
        return f22271g.m20187f(obj, j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m20231a(Object obj, long j, long j2) {
        f22271g.m20193a(obj, j, j2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static boolean m20219c(Object obj, long j) {
        return f22271g.mo20191b(obj, j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m20229a(Object obj, long j, boolean z) {
        f22271g.mo20192a(obj, j, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static float m20214d(Object obj, long j) {
        return f22271g.mo20190c(obj, j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m20233a(Object obj, long j, float f) {
        f22271g.mo20195a(obj, j, f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static double m20210e(Object obj, long j) {
        return f22271g.mo20189d(obj, j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m20234a(Object obj, long j, double d) {
        f22271g.mo20196a(obj, j, d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static Object m20207f(Object obj, long j) {
        return f22271g.f22289a.getObject(obj, j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m20230a(Object obj, long j, Object obj2) {
        f22271g.f22289a.putObject(obj, j, obj2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static byte m20228a(byte[] bArr, long j) {
        return f22271g.mo20198a(bArr, f22274j + j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m20227a(byte[] bArr, long j, byte b) {
        f22271g.mo20197a((Object) bArr, f22274j + j, b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static Unsafe m20221c() {
        try {
            return (Unsafe) AccessController.doPrivileged(new C3639hb());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: d */
    private static boolean m20216d() {
        Unsafe unsafe = f22267c;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("arrayBaseOffset", Class.class);
            cls.getMethod("arrayIndexScale", Class.class);
            cls.getMethod("getInt", Object.class, Long.TYPE);
            cls.getMethod("putInt", Object.class, Long.TYPE, Integer.TYPE);
            cls.getMethod("getLong", Object.class, Long.TYPE);
            cls.getMethod("putLong", Object.class, Long.TYPE, Long.TYPE);
            cls.getMethod("getObject", Object.class, Long.TYPE);
            cls.getMethod("putObject", Object.class, Long.TYPE, Object.class);
            if (C3510cs.m20684a()) {
                return true;
            }
            cls.getMethod("getByte", Object.class, Long.TYPE);
            cls.getMethod("putByte", Object.class, Long.TYPE, Byte.TYPE);
            cls.getMethod("getBoolean", Object.class, Long.TYPE);
            cls.getMethod("putBoolean", Object.class, Long.TYPE, Boolean.TYPE);
            cls.getMethod("getFloat", Object.class, Long.TYPE);
            cls.getMethod("putFloat", Object.class, Long.TYPE, Float.TYPE);
            cls.getMethod("getDouble", Object.class, Long.TYPE);
            cls.getMethod("putDouble", Object.class, Long.TYPE, Double.TYPE);
            return true;
        } catch (Throwable th) {
            Logger logger = f22266b;
            Level level = Level.WARNING;
            String valueOf = String.valueOf(th);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 71);
            sb.append("platform method missing - proto runtime falling back to safer methods: ");
            sb.append(valueOf);
            logger.logp(level, "com.google.protobuf.UnsafeUtil", "supportsUnsafeArrayOperations", sb.toString());
            return false;
        }
    }

    /* renamed from: e */
    private static boolean m20211e() {
        Unsafe unsafe = f22267c;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("getLong", Object.class, Long.TYPE);
            if (m20208f() == null) {
                return false;
            }
            if (C3510cs.m20684a()) {
                return true;
            }
            cls.getMethod("getByte", Long.TYPE);
            cls.getMethod("putByte", Long.TYPE, Byte.TYPE);
            cls.getMethod("getInt", Long.TYPE);
            cls.getMethod("putInt", Long.TYPE, Integer.TYPE);
            cls.getMethod("getLong", Long.TYPE);
            cls.getMethod("putLong", Long.TYPE, Long.TYPE);
            cls.getMethod("copyMemory", Long.TYPE, Long.TYPE, Long.TYPE);
            cls.getMethod("copyMemory", Object.class, Long.TYPE, Object.class, Long.TYPE, Long.TYPE);
            return true;
        } catch (Throwable th) {
            Logger logger = f22266b;
            Level level = Level.WARNING;
            String valueOf = String.valueOf(th);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 71);
            sb.append("platform method missing - proto runtime falling back to safer methods: ");
            sb.append(valueOf);
            logger.logp(level, "com.google.protobuf.UnsafeUtil", "supportsUnsafeByteBufferOperations", sb.toString());
            return false;
        }
    }

    /* renamed from: d */
    private static boolean m20215d(Class<?> cls) {
        if (!C3510cs.m20684a()) {
            return false;
        }
        try {
            Class<?> cls2 = f22268d;
            cls2.getMethod("peekLong", cls, Boolean.TYPE);
            cls2.getMethod("pokeLong", cls, Long.TYPE, Boolean.TYPE);
            cls2.getMethod("pokeInt", cls, Integer.TYPE, Boolean.TYPE);
            cls2.getMethod("peekInt", cls, Boolean.TYPE);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, Integer.TYPE, Integer.TYPE);
            cls2.getMethod("peekByteArray", cls, byte[].class, Integer.TYPE, Integer.TYPE);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: f */
    private static Field m20208f() {
        Field a;
        if (C3510cs.m20684a() && (a = m20237a(Buffer.class, "effectiveDirectAddress")) != null) {
            return a;
        }
        Field a2 = m20237a(Buffer.class, "address");
        if (a2 == null || a2.getType() != Long.TYPE) {
            return null;
        }
        return a2;
    }

    /* renamed from: a */
    private static Field m20237a(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public static byte m20202k(Object obj, long j) {
        return (byte) (m20236a(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public static byte m20201l(Object obj, long j) {
        return (byte) (m20236a(obj, (-4) & j) >>> ((int) ((j & 3) << 3)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m20218c(Object obj, long j, byte b) {
        long j2 = (-4) & j;
        int a = m20236a(obj, j2);
        int i = ((~((int) j)) & 3) << 3;
        m20232a(obj, j2, ((255 & b) << i) | (a & (~(255 << i))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static void m20213d(Object obj, long j, byte b) {
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        m20232a(obj, j2, ((255 & b) << i) | (m20236a(obj, j2) & (~(255 << i))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public static boolean m20200m(Object obj, long j) {
        return m20202k(obj, j) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public static boolean m20199n(Object obj, long j) {
        return m20201l(obj, j) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static void m20212d(Object obj, long j, boolean z) {
        m20218c(obj, j, z ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static void m20209e(Object obj, long j, boolean z) {
        m20213d(obj, j, z ? (byte) 1 : (byte) 0);
    }

    static {
        AbstractC3636d dVar;
        AbstractC3636d dVar2 = null;
        if (f22267c != null) {
            if (!C3510cs.m20684a()) {
                dVar2 = new C3634b(f22267c);
            } else if (f22269e) {
                dVar2 = new C3635c(f22267c);
            } else if (f22270f) {
                dVar2 = new C3633a(f22267c);
            }
        }
        f22271g = dVar2;
        f22272h = m20211e();
        f22273i = m20216d();
        f22274j = m20225b(byte[].class);
        f22275k = m20225b(boolean[].class);
        f22276l = m20220c(boolean[].class);
        f22277m = m20225b(int[].class);
        f22278n = m20220c(int[].class);
        f22279o = m20225b(long[].class);
        f22280p = m20220c(long[].class);
        f22281q = m20225b(float[].class);
        f22282r = m20220c(float[].class);
        f22283s = m20225b(double[].class);
        f22284t = m20220c(double[].class);
        f22285u = m20225b(Object[].class);
        f22286v = m20220c(Object[].class);
        Field f = m20208f();
        f22287w = (f == null || (dVar = f22271g) == null) ? -1L : dVar.f22289a.objectFieldOffset(f);
        f22288x = (int) (f22274j & 7);
        f22265a = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }
}
