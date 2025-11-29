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
final class C3269gz {

    /* renamed from: a */
    static final boolean f20239a;

    /* renamed from: b */
    private static final Logger f20240b = Logger.getLogger(C3269gz.class.getName());

    /* renamed from: c */
    private static final Unsafe f20241c = m17636c();

    /* renamed from: d */
    private static final Class<?> f20242d = C3147cs.m18097b();

    /* renamed from: e */
    private static final boolean f20243e = m17630d(Long.TYPE);

    /* renamed from: f */
    private static final boolean f20244f = m17630d(Integer.TYPE);

    /* renamed from: g */
    private static final AbstractC3273d f20245g;

    /* renamed from: h */
    private static final boolean f20246h;

    /* renamed from: i */
    private static final boolean f20247i;

    /* renamed from: j */
    private static final long f20248j;

    /* renamed from: k */
    private static final long f20249k;

    /* renamed from: l */
    private static final long f20250l;

    /* renamed from: m */
    private static final long f20251m;

    /* renamed from: n */
    private static final long f20252n;

    /* renamed from: o */
    private static final long f20253o;

    /* renamed from: p */
    private static final long f20254p;

    /* renamed from: q */
    private static final long f20255q;

    /* renamed from: r */
    private static final long f20256r;

    /* renamed from: s */
    private static final long f20257s;

    /* renamed from: t */
    private static final long f20258t;

    /* renamed from: u */
    private static final long f20259u;

    /* renamed from: v */
    private static final long f20260v;

    /* renamed from: w */
    private static final long f20261w;

    /* renamed from: x */
    private static final int f20262x;

    private C3269gz() {
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.gz$a */
    /* loaded from: classes.dex */
    static final class C3270a extends AbstractC3273d {
        C3270a(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.measurement.C3269gz.AbstractC3273d
        /* renamed from: a */
        public final byte mo17613a(Object obj, long j) {
            if (C3269gz.f20239a) {
                return C3269gz.m17617k(obj, j);
            }
            return C3269gz.m17616l(obj, j);
        }

        @Override // com.google.android.gms.internal.measurement.C3269gz.AbstractC3273d
        /* renamed from: a */
        public final void mo17612a(Object obj, long j, byte b) {
            if (C3269gz.f20239a) {
                C3269gz.m17633c(obj, j, b);
            } else {
                C3269gz.m17628d(obj, j, b);
            }
        }

        @Override // com.google.android.gms.internal.measurement.C3269gz.AbstractC3273d
        /* renamed from: b */
        public final boolean mo17606b(Object obj, long j) {
            if (C3269gz.f20239a) {
                return C3269gz.m17615m(obj, j);
            }
            return C3269gz.m17614n(obj, j);
        }

        @Override // com.google.android.gms.internal.measurement.C3269gz.AbstractC3273d
        /* renamed from: a */
        public final void mo17607a(Object obj, long j, boolean z) {
            if (C3269gz.f20239a) {
                C3269gz.m17627d(obj, j, z);
            } else {
                C3269gz.m17624e(obj, j, z);
            }
        }

        @Override // com.google.android.gms.internal.measurement.C3269gz.AbstractC3273d
        /* renamed from: c */
        public final float mo17605c(Object obj, long j) {
            return Float.intBitsToFloat(m17603e(obj, j));
        }

        @Override // com.google.android.gms.internal.measurement.C3269gz.AbstractC3273d
        /* renamed from: a */
        public final void mo17610a(Object obj, long j, float f) {
            m17609a(obj, j, Float.floatToIntBits(f));
        }

        @Override // com.google.android.gms.internal.measurement.C3269gz.AbstractC3273d
        /* renamed from: d */
        public final double mo17604d(Object obj, long j) {
            return Double.longBitsToDouble(m17602f(obj, j));
        }

        @Override // com.google.android.gms.internal.measurement.C3269gz.AbstractC3273d
        /* renamed from: a */
        public final void mo17611a(Object obj, long j, double d) {
            m17608a(obj, j, Double.doubleToLongBits(d));
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.gz$b */
    /* loaded from: classes.dex */
    static final class C3271b extends AbstractC3273d {
        C3271b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.measurement.C3269gz.AbstractC3273d
        /* renamed from: a */
        public final byte mo17613a(Object obj, long j) {
            return this.f20263a.getByte(obj, j);
        }

        @Override // com.google.android.gms.internal.measurement.C3269gz.AbstractC3273d
        /* renamed from: a */
        public final void mo17612a(Object obj, long j, byte b) {
            this.f20263a.putByte(obj, j, b);
        }

        @Override // com.google.android.gms.internal.measurement.C3269gz.AbstractC3273d
        /* renamed from: b */
        public final boolean mo17606b(Object obj, long j) {
            return this.f20263a.getBoolean(obj, j);
        }

        @Override // com.google.android.gms.internal.measurement.C3269gz.AbstractC3273d
        /* renamed from: a */
        public final void mo17607a(Object obj, long j, boolean z) {
            this.f20263a.putBoolean(obj, j, z);
        }

        @Override // com.google.android.gms.internal.measurement.C3269gz.AbstractC3273d
        /* renamed from: c */
        public final float mo17605c(Object obj, long j) {
            return this.f20263a.getFloat(obj, j);
        }

        @Override // com.google.android.gms.internal.measurement.C3269gz.AbstractC3273d
        /* renamed from: a */
        public final void mo17610a(Object obj, long j, float f) {
            this.f20263a.putFloat(obj, j, f);
        }

        @Override // com.google.android.gms.internal.measurement.C3269gz.AbstractC3273d
        /* renamed from: d */
        public final double mo17604d(Object obj, long j) {
            return this.f20263a.getDouble(obj, j);
        }

        @Override // com.google.android.gms.internal.measurement.C3269gz.AbstractC3273d
        /* renamed from: a */
        public final void mo17611a(Object obj, long j, double d) {
            this.f20263a.putDouble(obj, j, d);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.gz$c */
    /* loaded from: classes.dex */
    static final class C3272c extends AbstractC3273d {
        C3272c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.measurement.C3269gz.AbstractC3273d
        /* renamed from: a */
        public final byte mo17613a(Object obj, long j) {
            if (C3269gz.f20239a) {
                return C3269gz.m17617k(obj, j);
            }
            return C3269gz.m17616l(obj, j);
        }

        @Override // com.google.android.gms.internal.measurement.C3269gz.AbstractC3273d
        /* renamed from: a */
        public final void mo17612a(Object obj, long j, byte b) {
            if (C3269gz.f20239a) {
                C3269gz.m17633c(obj, j, b);
            } else {
                C3269gz.m17628d(obj, j, b);
            }
        }

        @Override // com.google.android.gms.internal.measurement.C3269gz.AbstractC3273d
        /* renamed from: b */
        public final boolean mo17606b(Object obj, long j) {
            if (C3269gz.f20239a) {
                return C3269gz.m17615m(obj, j);
            }
            return C3269gz.m17614n(obj, j);
        }

        @Override // com.google.android.gms.internal.measurement.C3269gz.AbstractC3273d
        /* renamed from: a */
        public final void mo17607a(Object obj, long j, boolean z) {
            if (C3269gz.f20239a) {
                C3269gz.m17627d(obj, j, z);
            } else {
                C3269gz.m17624e(obj, j, z);
            }
        }

        @Override // com.google.android.gms.internal.measurement.C3269gz.AbstractC3273d
        /* renamed from: c */
        public final float mo17605c(Object obj, long j) {
            return Float.intBitsToFloat(m17603e(obj, j));
        }

        @Override // com.google.android.gms.internal.measurement.C3269gz.AbstractC3273d
        /* renamed from: a */
        public final void mo17610a(Object obj, long j, float f) {
            m17609a(obj, j, Float.floatToIntBits(f));
        }

        @Override // com.google.android.gms.internal.measurement.C3269gz.AbstractC3273d
        /* renamed from: d */
        public final double mo17604d(Object obj, long j) {
            return Double.longBitsToDouble(m17602f(obj, j));
        }

        @Override // com.google.android.gms.internal.measurement.C3269gz.AbstractC3273d
        /* renamed from: a */
        public final void mo17611a(Object obj, long j, double d) {
            m17608a(obj, j, Double.doubleToLongBits(d));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m17654a() {
        return f20247i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.gz$d */
    /* loaded from: classes.dex */
    public static abstract class AbstractC3273d {

        /* renamed from: a */
        Unsafe f20263a;

        AbstractC3273d(Unsafe unsafe) {
            this.f20263a = unsafe;
        }

        /* renamed from: a */
        public abstract byte mo17613a(Object obj, long j);

        /* renamed from: a */
        public abstract void mo17612a(Object obj, long j, byte b);

        /* renamed from: a */
        public abstract void mo17611a(Object obj, long j, double d);

        /* renamed from: a */
        public abstract void mo17610a(Object obj, long j, float f);

        /* renamed from: a */
        public abstract void mo17607a(Object obj, long j, boolean z);

        /* renamed from: b */
        public abstract boolean mo17606b(Object obj, long j);

        /* renamed from: c */
        public abstract float mo17605c(Object obj, long j);

        /* renamed from: d */
        public abstract double mo17604d(Object obj, long j);

        /* renamed from: e */
        public final int m17603e(Object obj, long j) {
            return this.f20263a.getInt(obj, j);
        }

        /* renamed from: a */
        public final void m17609a(Object obj, long j, int i) {
            this.f20263a.putInt(obj, j, i);
        }

        /* renamed from: f */
        public final long m17602f(Object obj, long j) {
            return this.f20263a.getLong(obj, j);
        }

        /* renamed from: a */
        public final void m17608a(Object obj, long j, long j2) {
            this.f20263a.putLong(obj, j, j2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static boolean m17641b() {
        return f20246h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T> T m17653a(Class<T> cls) {
        try {
            return (T) f20241c.allocateInstance(cls);
        } catch (InstantiationException e) {
            throw new IllegalStateException(e);
        }
    }

    /* renamed from: b */
    private static int m17640b(Class<?> cls) {
        if (f20247i) {
            return f20245g.f20263a.arrayBaseOffset(cls);
        }
        return -1;
    }

    /* renamed from: c */
    private static int m17635c(Class<?> cls) {
        if (f20247i) {
            return f20245g.f20263a.arrayIndexScale(cls);
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m17651a(Object obj, long j) {
        return f20245g.m17603e(obj, j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m17647a(Object obj, long j, int i) {
        f20245g.m17609a(obj, j, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static long m17639b(Object obj, long j) {
        return f20245g.m17602f(obj, j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m17646a(Object obj, long j, long j2) {
        f20245g.m17608a(obj, j, j2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static boolean m17634c(Object obj, long j) {
        return f20245g.mo17606b(obj, j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m17644a(Object obj, long j, boolean z) {
        f20245g.mo17607a(obj, j, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static float m17629d(Object obj, long j) {
        return f20245g.mo17605c(obj, j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m17648a(Object obj, long j, float f) {
        f20245g.mo17610a(obj, j, f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static double m17625e(Object obj, long j) {
        return f20245g.mo17604d(obj, j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m17649a(Object obj, long j, double d) {
        f20245g.mo17611a(obj, j, d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static Object m17622f(Object obj, long j) {
        return f20245g.f20263a.getObject(obj, j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m17645a(Object obj, long j, Object obj2) {
        f20245g.f20263a.putObject(obj, j, obj2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static byte m17643a(byte[] bArr, long j) {
        return f20245g.mo17613a(bArr, f20248j + j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m17642a(byte[] bArr, long j, byte b) {
        f20245g.mo17612a((Object) bArr, f20248j + j, b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static Unsafe m17636c() {
        try {
            return (Unsafe) AccessController.doPrivileged(new C3276hb());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: d */
    private static boolean m17631d() {
        Unsafe unsafe = f20241c;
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
            if (C3147cs.m18099a()) {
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
            Logger logger = f20240b;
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
    private static boolean m17626e() {
        Unsafe unsafe = f20241c;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("getLong", Object.class, Long.TYPE);
            if (m17623f() == null) {
                return false;
            }
            if (C3147cs.m18099a()) {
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
            Logger logger = f20240b;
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
    private static boolean m17630d(Class<?> cls) {
        if (!C3147cs.m18099a()) {
            return false;
        }
        try {
            Class<?> cls2 = f20242d;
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
    private static Field m17623f() {
        Field a;
        if (C3147cs.m18099a() && (a = m17652a(Buffer.class, "effectiveDirectAddress")) != null) {
            return a;
        }
        Field a2 = m17652a(Buffer.class, "address");
        if (a2 == null || a2.getType() != Long.TYPE) {
            return null;
        }
        return a2;
    }

    /* renamed from: a */
    private static Field m17652a(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public static byte m17617k(Object obj, long j) {
        return (byte) (m17651a(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public static byte m17616l(Object obj, long j) {
        return (byte) (m17651a(obj, (-4) & j) >>> ((int) ((j & 3) << 3)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m17633c(Object obj, long j, byte b) {
        long j2 = (-4) & j;
        int a = m17651a(obj, j2);
        int i = ((~((int) j)) & 3) << 3;
        m17647a(obj, j2, ((255 & b) << i) | (a & (~(255 << i))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static void m17628d(Object obj, long j, byte b) {
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        m17647a(obj, j2, ((255 & b) << i) | (m17651a(obj, j2) & (~(255 << i))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public static boolean m17615m(Object obj, long j) {
        return m17617k(obj, j) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public static boolean m17614n(Object obj, long j) {
        return m17616l(obj, j) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static void m17627d(Object obj, long j, boolean z) {
        m17633c(obj, j, z ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static void m17624e(Object obj, long j, boolean z) {
        m17628d(obj, j, z ? (byte) 1 : (byte) 0);
    }

    static {
        AbstractC3273d dVar;
        AbstractC3273d dVar2 = null;
        if (f20241c != null) {
            if (!C3147cs.m18099a()) {
                dVar2 = new C3271b(f20241c);
            } else if (f20243e) {
                dVar2 = new C3272c(f20241c);
            } else if (f20244f) {
                dVar2 = new C3270a(f20241c);
            }
        }
        f20245g = dVar2;
        f20246h = m17626e();
        f20247i = m17631d();
        f20248j = m17640b(byte[].class);
        f20249k = m17640b(boolean[].class);
        f20250l = m17635c(boolean[].class);
        f20251m = m17640b(int[].class);
        f20252n = m17635c(int[].class);
        f20253o = m17640b(long[].class);
        f20254p = m17635c(long[].class);
        f20255q = m17640b(float[].class);
        f20256r = m17635c(float[].class);
        f20257s = m17640b(double[].class);
        f20258t = m17635c(double[].class);
        f20259u = m17640b(Object[].class);
        f20260v = m17635c(Object[].class);
        Field f = m17623f();
        f20261w = (f == null || (dVar = f20245g) == null) ? -1L : dVar.f20263a.objectFieldOffset(f);
        f20262x = (int) (f20248j & 7);
        f20239a = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }
}
