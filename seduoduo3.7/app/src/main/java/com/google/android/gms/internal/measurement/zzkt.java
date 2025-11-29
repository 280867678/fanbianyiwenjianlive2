package com.google.android.gms.internal.measurement;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzkt {

    /* renamed from: a */
    public static final Logger f20788a = Logger.getLogger(zzkt.class.getName());

    /* renamed from: b */
    public static final Unsafe f20789b = m23207c();

    /* renamed from: c */
    public static final Class<?> f20790c = zzgj.m23789b();

    /* renamed from: d */
    public static final boolean f20791d = m23201d(Long.TYPE);

    /* renamed from: e */
    public static final boolean f20792e = m23201d(Integer.TYPE);

    /* renamed from: f */
    public static final zzd f20793f;

    /* renamed from: g */
    public static final boolean f20794g;

    /* renamed from: h */
    public static final boolean f20795h;

    /* renamed from: i */
    public static final long f20796i;

    /* renamed from: j */
    public static final long f20797j;

    /* renamed from: k */
    public static final long f20798k;

    /* renamed from: l */
    public static final long f20799l;

    /* renamed from: m */
    public static final long f20800m;

    /* renamed from: n */
    public static final long f20801n;

    /* renamed from: o */
    public static final long f20802o;

    /* renamed from: p */
    public static final long f20803p;

    /* renamed from: q */
    public static final long f20804q;

    /* renamed from: r */
    public static final long f20805r;

    /* renamed from: s */
    public static final long f20806s;

    /* renamed from: t */
    public static final long f20807t;

    /* renamed from: u */
    public static final long f20808u;

    /* renamed from: v */
    public static final long f20809v;

    /* renamed from: w */
    public static final int f20810w;

    /* renamed from: x */
    public static final boolean f20811x;

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
    /* loaded from: classes.dex */
    static final class zzb extends zzd {
        public zzb(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.measurement.zzkt.zzd
        /* renamed from: a */
        public final byte mo23184a(Object obj, long j) {
            return this.f20812a.getByte(obj, j);
        }

        @Override // com.google.android.gms.internal.measurement.zzkt.zzd
        /* renamed from: b */
        public final boolean mo23177b(Object obj, long j) {
            return this.f20812a.getBoolean(obj, j);
        }

        @Override // com.google.android.gms.internal.measurement.zzkt.zzd
        /* renamed from: c */
        public final float mo23176c(Object obj, long j) {
            return this.f20812a.getFloat(obj, j);
        }

        @Override // com.google.android.gms.internal.measurement.zzkt.zzd
        /* renamed from: d */
        public final double mo23175d(Object obj, long j) {
            return this.f20812a.getDouble(obj, j);
        }

        @Override // com.google.android.gms.internal.measurement.zzkt.zzd
        /* renamed from: a */
        public final void mo23183a(Object obj, long j, byte b) {
            this.f20812a.putByte(obj, j, b);
        }

        @Override // com.google.android.gms.internal.measurement.zzkt.zzd
        /* renamed from: a */
        public final void mo23178a(Object obj, long j, boolean z) {
            this.f20812a.putBoolean(obj, j, z);
        }

        @Override // com.google.android.gms.internal.measurement.zzkt.zzd
        /* renamed from: a */
        public final void mo23181a(Object obj, long j, float f) {
            this.f20812a.putFloat(obj, j, f);
        }

        @Override // com.google.android.gms.internal.measurement.zzkt.zzd
        /* renamed from: a */
        public final void mo23182a(Object obj, long j, double d) {
            this.f20812a.putDouble(obj, j, d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
    /* loaded from: classes.dex */
    public static abstract class zzd {

        /* renamed from: a */
        public Unsafe f20812a;

        public zzd(Unsafe unsafe) {
            this.f20812a = unsafe;
        }

        /* renamed from: a */
        public abstract byte mo23184a(Object obj, long j);

        /* renamed from: a */
        public abstract void mo23183a(Object obj, long j, byte b);

        /* renamed from: a */
        public abstract void mo23182a(Object obj, long j, double d);

        /* renamed from: a */
        public abstract void mo23181a(Object obj, long j, float f);

        /* renamed from: a */
        public final void m23180a(Object obj, long j, int i) {
            this.f20812a.putInt(obj, j, i);
        }

        /* renamed from: a */
        public abstract void mo23178a(Object obj, long j, boolean z);

        /* renamed from: b */
        public abstract boolean mo23177b(Object obj, long j);

        /* renamed from: c */
        public abstract float mo23176c(Object obj, long j);

        /* renamed from: d */
        public abstract double mo23175d(Object obj, long j);

        /* renamed from: e */
        public final int m23174e(Object obj, long j) {
            return this.f20812a.getInt(obj, j);
        }

        /* renamed from: f */
        public final long m23173f(Object obj, long j) {
            return this.f20812a.getLong(obj, j);
        }

        /* renamed from: a */
        public final void m23179a(Object obj, long j, long j2) {
            this.f20812a.putLong(obj, j, j2);
        }
    }

    static {
        zzd zzdVar;
        zzd zzdVar2 = null;
        if (f20789b != null) {
            if (!zzgj.m23791a()) {
                zzdVar2 = new zzb(f20789b);
            } else if (f20791d) {
                zzdVar2 = new zzc(f20789b);
            } else if (f20792e) {
                zzdVar2 = new zza(f20789b);
            }
        }
        f20793f = zzdVar2;
        f20794g = m23197e();
        f20795h = m23202d();
        f20796i = m23211b(byte[].class);
        f20797j = m23211b(boolean[].class);
        f20798k = m23206c(boolean[].class);
        f20799l = m23211b(int[].class);
        f20800m = m23206c(int[].class);
        f20801n = m23211b(long[].class);
        f20802o = m23206c(long[].class);
        f20803p = m23211b(float[].class);
        f20804q = m23206c(float[].class);
        f20805r = m23211b(double[].class);
        f20806s = m23206c(double[].class);
        f20807t = m23211b(Object[].class);
        f20808u = m23206c(Object[].class);
        Field f = m23194f();
        f20809v = (f == null || (zzdVar = f20793f) == null) ? -1L : zzdVar.f20812a.objectFieldOffset(f);
        f20810w = (int) (f20796i & 7);
        f20811x = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* renamed from: a */
    public static boolean m23225a() {
        return f20795h;
    }

    /* renamed from: b */
    public static boolean m23212b() {
        return f20794g;
    }

    /* renamed from: c */
    public static int m23206c(Class<?> cls) {
        if (f20795h) {
            return f20793f.f20812a.arrayIndexScale(cls);
        }
        return -1;
    }

    /* renamed from: d */
    public static float m23200d(Object obj, long j) {
        return f20793f.mo23176c(obj, j);
    }

    /* renamed from: e */
    public static double m23196e(Object obj, long j) {
        return f20793f.mo23175d(obj, j);
    }

    /* renamed from: f */
    public static Object m23193f(Object obj, long j) {
        return f20793f.f20812a.getObject(obj, j);
    }

    /* renamed from: k */
    public static byte m23188k(Object obj, long j) {
        return (byte) (m23222a(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3)));
    }

    /* renamed from: l */
    public static byte m23187l(Object obj, long j) {
        return (byte) (m23222a(obj, (-4) & j) >>> ((int) ((j & 3) << 3)));
    }

    /* renamed from: m */
    public static boolean m23186m(Object obj, long j) {
        return m23188k(obj, j) != 0;
    }

    /* renamed from: n */
    public static boolean m23185n(Object obj, long j) {
        return m23187l(obj, j) != 0;
    }

    /* renamed from: a */
    public static <T> T m23224a(Class<T> cls) {
        try {
            return (T) f20789b.allocateInstance(cls);
        } catch (InstantiationException e) {
            throw new IllegalStateException(e);
        }
    }

    /* renamed from: b */
    public static int m23211b(Class<?> cls) {
        if (f20795h) {
            return f20793f.f20812a.arrayBaseOffset(cls);
        }
        return -1;
    }

    /* renamed from: d */
    public static boolean m23202d() {
        Unsafe unsafe = f20789b;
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
            if (zzgj.m23791a()) {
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
            Logger logger = f20788a;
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
    public static boolean m23197e() {
        Unsafe unsafe = f20789b;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("getLong", Object.class, Long.TYPE);
            if (m23194f() == null) {
                return false;
            }
            if (zzgj.m23791a()) {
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
            Logger logger = f20788a;
            Level level = Level.WARNING;
            String valueOf = String.valueOf(th);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 71);
            sb.append("platform method missing - proto runtime falling back to safer methods: ");
            sb.append(valueOf);
            logger.logp(level, "com.google.protobuf.UnsafeUtil", "supportsUnsafeByteBufferOperations", sb.toString());
            return false;
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
    /* loaded from: classes.dex */
    static final class zza extends zzd {
        public zza(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.measurement.zzkt.zzd
        /* renamed from: a */
        public final byte mo23184a(Object obj, long j) {
            return zzkt.f20811x ? zzkt.m23188k(obj, j) : zzkt.m23187l(obj, j);
        }

        @Override // com.google.android.gms.internal.measurement.zzkt.zzd
        /* renamed from: b */
        public final boolean mo23177b(Object obj, long j) {
            return zzkt.f20811x ? zzkt.m23186m(obj, j) : zzkt.m23185n(obj, j);
        }

        @Override // com.google.android.gms.internal.measurement.zzkt.zzd
        /* renamed from: c */
        public final float mo23176c(Object obj, long j) {
            return Float.intBitsToFloat(m23174e(obj, j));
        }

        @Override // com.google.android.gms.internal.measurement.zzkt.zzd
        /* renamed from: d */
        public final double mo23175d(Object obj, long j) {
            return Double.longBitsToDouble(m23173f(obj, j));
        }

        @Override // com.google.android.gms.internal.measurement.zzkt.zzd
        /* renamed from: a */
        public final void mo23183a(Object obj, long j, byte b) {
            if (zzkt.f20811x) {
                zzkt.m23204c(obj, j, b);
            } else {
                zzkt.m23199d(obj, j, b);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzkt.zzd
        /* renamed from: a */
        public final void mo23178a(Object obj, long j, boolean z) {
            if (zzkt.f20811x) {
                zzkt.m23198d(obj, j, z);
            } else {
                zzkt.m23195e(obj, j, z);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzkt.zzd
        /* renamed from: a */
        public final void mo23181a(Object obj, long j, float f) {
            m23180a(obj, j, Float.floatToIntBits(f));
        }

        @Override // com.google.android.gms.internal.measurement.zzkt.zzd
        /* renamed from: a */
        public final void mo23182a(Object obj, long j, double d) {
            m23179a(obj, j, Double.doubleToLongBits(d));
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
    /* loaded from: classes.dex */
    static final class zzc extends zzd {
        public zzc(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.measurement.zzkt.zzd
        /* renamed from: a */
        public final byte mo23184a(Object obj, long j) {
            return zzkt.f20811x ? zzkt.m23188k(obj, j) : zzkt.m23187l(obj, j);
        }

        @Override // com.google.android.gms.internal.measurement.zzkt.zzd
        /* renamed from: b */
        public final boolean mo23177b(Object obj, long j) {
            return zzkt.f20811x ? zzkt.m23186m(obj, j) : zzkt.m23185n(obj, j);
        }

        @Override // com.google.android.gms.internal.measurement.zzkt.zzd
        /* renamed from: c */
        public final float mo23176c(Object obj, long j) {
            return Float.intBitsToFloat(m23174e(obj, j));
        }

        @Override // com.google.android.gms.internal.measurement.zzkt.zzd
        /* renamed from: d */
        public final double mo23175d(Object obj, long j) {
            return Double.longBitsToDouble(m23173f(obj, j));
        }

        @Override // com.google.android.gms.internal.measurement.zzkt.zzd
        /* renamed from: a */
        public final void mo23183a(Object obj, long j, byte b) {
            if (zzkt.f20811x) {
                zzkt.m23204c(obj, j, b);
            } else {
                zzkt.m23199d(obj, j, b);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzkt.zzd
        /* renamed from: a */
        public final void mo23178a(Object obj, long j, boolean z) {
            if (zzkt.f20811x) {
                zzkt.m23198d(obj, j, z);
            } else {
                zzkt.m23195e(obj, j, z);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzkt.zzd
        /* renamed from: a */
        public final void mo23181a(Object obj, long j, float f) {
            m23180a(obj, j, Float.floatToIntBits(f));
        }

        @Override // com.google.android.gms.internal.measurement.zzkt.zzd
        /* renamed from: a */
        public final void mo23182a(Object obj, long j, double d) {
            m23179a(obj, j, Double.doubleToLongBits(d));
        }
    }

    /* renamed from: c */
    public static boolean m23205c(Object obj, long j) {
        return f20793f.mo23177b(obj, j);
    }

    /* renamed from: f */
    public static Field m23194f() {
        Field a;
        if (zzgj.m23791a() && (a = m23223a(Buffer.class, "effectiveDirectAddress")) != null) {
            return a;
        }
        Field a2 = m23223a(Buffer.class, "address");
        if (a2 == null || a2.getType() != Long.TYPE) {
            return null;
        }
        return a2;
    }

    /* renamed from: a */
    public static int m23222a(Object obj, long j) {
        return f20793f.m23174e(obj, j);
    }

    /* renamed from: b */
    public static long m23210b(Object obj, long j) {
        return f20793f.m23173f(obj, j);
    }

    /* renamed from: c */
    public static Unsafe m23207c() {
        try {
            return (Unsafe) AccessController.doPrivileged(new zzkv());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static void m23218a(Object obj, long j, int i) {
        f20793f.m23180a(obj, j, i);
    }

    /* renamed from: a */
    public static void m23217a(Object obj, long j, long j2) {
        f20793f.m23179a(obj, j, j2);
    }

    /* renamed from: c */
    public static void m23204c(Object obj, long j, byte b) {
        long j2 = (-4) & j;
        int a = m23222a(obj, j2);
        int i = ((~((int) j)) & 3) << 3;
        m23218a(obj, j2, ((255 & b) << i) | (a & (~(255 << i))));
    }

    /* renamed from: a */
    public static void m23215a(Object obj, long j, boolean z) {
        f20793f.mo23178a(obj, j, z);
    }

    /* renamed from: a */
    public static void m23219a(Object obj, long j, float f) {
        f20793f.mo23181a(obj, j, f);
    }

    /* renamed from: a */
    public static void m23220a(Object obj, long j, double d) {
        f20793f.mo23182a(obj, j, d);
    }

    /* renamed from: a */
    public static void m23216a(Object obj, long j, Object obj2) {
        f20793f.f20812a.putObject(obj, j, obj2);
    }

    /* renamed from: a */
    public static byte m23214a(byte[] bArr, long j) {
        return f20793f.mo23184a(bArr, f20796i + j);
    }

    /* renamed from: a */
    public static void m23213a(byte[] bArr, long j, byte b) {
        f20793f.mo23183a((Object) bArr, f20796i + j, b);
    }

    /* renamed from: a */
    public static Field m23223a(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: e */
    public static void m23195e(Object obj, long j, boolean z) {
        m23199d(obj, j, z ? (byte) 1 : (byte) 0);
    }

    /* renamed from: d */
    public static boolean m23201d(Class<?> cls) {
        if (!zzgj.m23791a()) {
            return false;
        }
        try {
            Class<?> cls2 = f20790c;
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

    /* renamed from: d */
    public static void m23199d(Object obj, long j, byte b) {
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        m23218a(obj, j2, ((255 & b) << i) | (m23222a(obj, j2) & (~(255 << i))));
    }

    /* renamed from: d */
    public static void m23198d(Object obj, long j, boolean z) {
        m23204c(obj, j, z ? (byte) 1 : (byte) 0);
    }
}
