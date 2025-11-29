package tencent.p465o7;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.da */
/* loaded from: classes.dex */
public abstract class AbstractC3722da {

    /* renamed from: a */
    public final Unsafe f15617a;

    public AbstractC3722da(Unsafe unsafe) {
        this.f15617a = unsafe;
    }

    /* renamed from: a */
    public abstract double mo6297a(Object obj, long j);

    /* renamed from: b */
    public abstract float mo6296b(Object obj, long j);

    /* renamed from: c */
    public abstract void mo6295c(Object obj, long j, boolean z);

    /* renamed from: d */
    public abstract void mo6294d(Object obj, long j, byte b);

    /* renamed from: e */
    public abstract void mo6293e(Object obj, long j, double d);

    /* renamed from: f */
    public abstract void mo6292f(Object obj, long j, float f);

    /* renamed from: g */
    public abstract boolean mo6291g(Object obj, long j);

    /* renamed from: h */
    public final int m6290h(Class cls) {
        return this.f15617a.arrayBaseOffset(cls);
    }

    /* renamed from: i */
    public final int m6289i(Class cls) {
        return this.f15617a.arrayIndexScale(cls);
    }

    /* renamed from: j */
    public final int m6288j(Object obj, long j) {
        return this.f15617a.getInt(obj, j);
    }

    /* renamed from: k */
    public final long m6287k(Object obj, long j) {
        return this.f15617a.getLong(obj, j);
    }

    /* renamed from: l */
    public final long m6286l(Field field) {
        return this.f15617a.objectFieldOffset(field);
    }

    /* renamed from: m */
    public final Object m6285m(Object obj, long j) {
        return this.f15617a.getObject(obj, j);
    }

    /* renamed from: n */
    public final void m6284n(Object obj, long j, int i) {
        this.f15617a.putInt(obj, j, i);
    }

    /* renamed from: o */
    public final void m6283o(Object obj, long j, long j2) {
        this.f15617a.putLong(obj, j, j2);
    }

    /* renamed from: p */
    public final void m6282p(Object obj, long j, Object obj2) {
        this.f15617a.putObject(obj, j, obj2);
    }
}
