package tencent.p465o7;

import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.ea */
/* loaded from: classes.dex */
public final class C3737ea {

    /* renamed from: a */
    public static final Unsafe f15633a;

    /* renamed from: b */
    public static final Class f15634b = C3868n6.m5833a();

    /* renamed from: c */
    public static final boolean f15635c;

    /* renamed from: d */
    public static final AbstractC3722da f15636d;

    /* renamed from: e */
    public static final boolean f15637e;

    /* renamed from: f */
    public static final boolean f15638f;

    /* renamed from: g */
    public static final long f15639g;

    /* renamed from: h */
    public static final boolean f15640h;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0133  */
    static {
        /*
            Method dump skipped, instructions count: 311
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p465o7.C3737ea.<clinit>():void");
    }

    /* renamed from: a */
    public static int m6268a(Class cls) {
        if (f15638f) {
            return f15636d.m6289i(cls);
        }
        return -1;
    }

    /* renamed from: b */
    public static Field m6267b() {
        Field field;
        Field field2;
        int i = C3868n6.f15948a;
        try {
            field = Buffer.class.getDeclaredField("effectiveDirectAddress");
        } catch (Throwable unused) {
            field = null;
        }
        if (field != null) {
            return field;
        }
        try {
            field2 = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            field2 = null;
        }
        if (field2 == null || field2.getType() != Long.TYPE) {
            return null;
        }
        return field2;
    }

    /* renamed from: c */
    public static void m6266c(Object obj, long j, byte b) {
        long j2 = (-4) & j;
        AbstractC3722da daVar = f15636d;
        int j3 = daVar.m6288j(obj, j2);
        int i = ((~((int) j)) & 3) << 3;
        daVar.m6284n(obj, j2, ((255 & b) << i) | (j3 & (~(NeuQuant.maxnetpos << i))));
    }

    /* renamed from: d */
    public static void m6265d(Object obj, long j, byte b) {
        long j2 = (-4) & j;
        AbstractC3722da daVar = f15636d;
        int i = (((int) j) & 3) << 3;
        daVar.m6284n(obj, j2, ((255 & b) << i) | (daVar.m6288j(obj, j2) & (~(NeuQuant.maxnetpos << i))));
    }

    /* renamed from: e */
    public static double m6264e(Object obj, long j) {
        return f15636d.mo6297a(obj, j);
    }

    /* renamed from: f */
    public static float m6263f(Object obj, long j) {
        return f15636d.mo6296b(obj, j);
    }

    /* renamed from: g */
    public static int m6262g(Object obj, long j) {
        return f15636d.m6288j(obj, j);
    }

    /* renamed from: h */
    public static long m6261h(Object obj, long j) {
        return f15636d.m6287k(obj, j);
    }

    /* renamed from: i */
    public static Object m6260i(Class cls) {
        try {
            return f15633a.allocateInstance(cls);
        } catch (InstantiationException e) {
            throw new IllegalStateException(e);
        }
    }

    /* renamed from: j */
    public static Object m6259j(Object obj, long j) {
        return f15636d.m6285m(obj, j);
    }

    /* renamed from: k */
    public static Unsafe m6258k() {
        try {
            return (Unsafe) AccessController.doPrivileged(new C3677aa());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: l */
    public static /* bridge */ /* synthetic */ void m6257l(Throwable th) {
        Logger.getLogger(C3737ea.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
    }

    /* renamed from: m */
    public static void m6256m(Object obj, long j, double d) {
        f15636d.mo6293e(obj, j, d);
    }

    /* renamed from: n */
    public static void m6255n(Object obj, long j, long j2) {
        f15636d.m6283o(obj, j, j2);
    }

    /* renamed from: o */
    public static /* bridge */ /* synthetic */ boolean m6254o(Object obj, long j) {
        return ((byte) ((f15636d.m6288j(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & NeuQuant.maxnetpos)) != 0;
    }

    /* renamed from: p */
    public static /* bridge */ /* synthetic */ boolean m6253p(Object obj, long j) {
        return ((byte) ((f15636d.m6288j(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & NeuQuant.maxnetpos)) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: q */
    public static boolean m6252q(Class cls) {
        int i = C3868n6.f15948a;
        try {
            Class cls2 = f15634b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: r */
    public static boolean m6251r(Object obj, long j) {
        return f15636d.mo6291g(obj, j);
    }

    /* renamed from: s */
    public static int m6250s(Class cls) {
        if (f15638f) {
            return f15636d.m6290h(cls);
        }
        return -1;
    }
}
