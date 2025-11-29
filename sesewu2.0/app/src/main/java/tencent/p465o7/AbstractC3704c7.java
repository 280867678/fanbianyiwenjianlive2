package tencent.p465o7;

import java.util.logging.Logger;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.c7 */
/* loaded from: classes.dex */
public abstract class AbstractC3704c7 extends C3913q6 {

    /* renamed from: b */
    public static final Logger f15582b = Logger.getLogger(AbstractC3704c7.class.getName());

    /* renamed from: c */
    public static final boolean f15583c = C3737ea.f15638f;

    /* renamed from: a */
    public C3719d7 f15584a;

    public AbstractC3704c7() {
    }

    public /* synthetic */ AbstractC3704c7(C3689b7 b7Var) {
    }

    /* renamed from: a */
    public static int m6319a(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    /* renamed from: b */
    public static int m6318b(long j) {
        int i;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            i = 6;
        } else {
            i = 2;
        }
        if (((-2097152) & j) != 0) {
            i += 2;
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? i + 1 : i;
    }

    /* renamed from: r */
    public static int m6317r(AbstractC4018x6 x6Var) {
        int h = x6Var.mo5563h();
        return m6319a(h) + h;
    }

    @Deprecated
    /* renamed from: s */
    public static int m6316s(int i, AbstractC4005w8 w8Var, AbstractC3766g9 g9Var) {
        int a = m6319a(i << 3);
        int i2 = a + a;
        AbstractC3838l6 l6Var = (AbstractC3838l6) w8Var;
        int f = l6Var.mo5670f();
        if (f == -1) {
            f = g9Var.mo5458c(l6Var);
            l6Var.mo5669h(f);
        }
        return i2 + f;
    }

    /* renamed from: t */
    public static int m6315t(int i) {
        if (i >= 0) {
            return m6319a(i);
        }
        return 10;
    }

    /* renamed from: u */
    public static int m6314u(AbstractC4005w8 w8Var, AbstractC3766g9 g9Var) {
        AbstractC3838l6 l6Var = (AbstractC3838l6) w8Var;
        int f = l6Var.mo5670f();
        if (f == -1) {
            f = g9Var.mo5458c(l6Var);
            l6Var.mo5669h(f);
        }
        return m6319a(f) + f;
    }

    /* renamed from: v */
    public static int m6313v(String str) {
        int i;
        try {
            i = C3812ja.m6097c(str);
        } catch (C3782ha unused) {
            i = str.getBytes(C3675a8.f15512a).length;
        }
        return m6319a(i) + i;
    }

    /* renamed from: w */
    public static int m6312w(int i) {
        return m6319a(i << 3);
    }

    /* renamed from: c */
    public abstract void mo5481c(byte b);

    /* renamed from: d */
    public abstract void mo5480d(int i, boolean z);

    /* renamed from: e */
    public abstract void mo5479e(int i, AbstractC4018x6 x6Var);

    /* renamed from: f */
    public abstract void mo5478f(int i, int i2);

    /* renamed from: g */
    public abstract void mo5477g(int i);

    /* renamed from: h */
    public abstract void mo5476h(int i, long j);

    /* renamed from: i */
    public abstract void mo5475i(long j);

    /* renamed from: j */
    public abstract void mo5474j(int i, int i2);

    /* renamed from: k */
    public abstract void mo5473k(int i);

    /* renamed from: l */
    public abstract void mo5472l(int i, String str);

    /* renamed from: m */
    public abstract void mo5471m(int i, int i2);

    /* renamed from: n */
    public abstract void mo5470n(int i, int i2);

    /* renamed from: o */
    public abstract void mo5469o(int i);

    /* renamed from: p */
    public abstract void mo5468p(int i, long j);

    /* renamed from: q */
    public abstract void mo5467q(long j);
}
