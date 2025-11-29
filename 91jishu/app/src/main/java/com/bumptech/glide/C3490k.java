package com.bumptech.glide;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.widget.ImageView;
import com.bumptech.glide.load.p274o.AbstractC3627j;
import com.bumptech.glide.p291r.AbstractC3906a;
import com.bumptech.glide.p291r.AbstractC3908c;
import com.bumptech.glide.p291r.AbstractC3909d;
import com.bumptech.glide.p291r.AbstractC3911e;
import com.bumptech.glide.p291r.C3907b;
import com.bumptech.glide.p291r.C3912f;
import com.bumptech.glide.p291r.C3914h;
import com.bumptech.glide.p291r.C3916i;
import com.bumptech.glide.p291r.p292j.AbstractC3926i;
import com.bumptech.glide.p291r.p292j.AbstractC3927j;
import com.bumptech.glide.p291r.p292j.C3923g;
import com.bumptech.glide.p294s.C3938a;
import com.bumptech.glide.p295t.C3948e;
import com.bumptech.glide.p295t.C3956j;
import com.bumptech.glide.p295t.C3957k;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: com.bumptech.glide.k */
/* loaded from: classes.dex */
public class C3490k<TranscodeType> extends AbstractC3906a<C3490k<TranscodeType>> implements Cloneable {

    /* renamed from: A */
    protected static final C3912f f14001A = new C3912f().mo7586f(AbstractC3627j.f14288c).mo7594b0(EnumC3448h.LOW).mo7576i0(true);

    /* renamed from: B */
    private final Context f14002B;

    /* renamed from: C */
    private final ComponentCallbacks2C3492l f14003C;

    /* renamed from: D */
    private final Class<TranscodeType> f14004D;

    /* renamed from: G */
    private final ComponentCallbacks2C3436c f14005G;

    /* renamed from: H */
    private final C3444e f14006H;

    /* renamed from: I */
    private AbstractC3852m<?, ? super TranscodeType> f14007I;

    /* renamed from: J */
    private Object f14008J;

    /* renamed from: K */
    private List<AbstractC3911e<TranscodeType>> f14009K;

    /* renamed from: L */
    private C3490k<TranscodeType> f14010L;

    /* renamed from: M */
    private C3490k<TranscodeType> f14011M;

    /* renamed from: N */
    private Float f14012N;

    /* renamed from: O */
    private boolean f14013O = true;

    /* renamed from: P */
    private boolean f14014P;

    /* renamed from: Q */
    private boolean f14015Q;

    /* renamed from: com.bumptech.glide.k$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C3491a {

        /* renamed from: a */
        static final /* synthetic */ int[] f14016a;

        /* renamed from: b */
        static final /* synthetic */ int[] f14017b;

        static {
            int[] iArr = new int[EnumC3448h.values().length];
            f14017b = iArr;
            try {
                iArr[EnumC3448h.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14017b[EnumC3448h.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14017b[EnumC3448h.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14017b[EnumC3448h.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f14016a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14016a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14016a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14016a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14016a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f14016a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f14016a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f14016a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    @SuppressLint({"CheckResult"})
    public C3490k(ComponentCallbacks2C3436c componentCallbacks2C3436c, ComponentCallbacks2C3492l componentCallbacks2C3492l, Class<TranscodeType> cls, Context context) {
        this.f14005G = componentCallbacks2C3436c;
        this.f14003C = componentCallbacks2C3492l;
        this.f14004D = cls;
        this.f14002B = context;
        this.f14007I = componentCallbacks2C3492l.m13997r(cls);
        this.f14006H = componentCallbacks2C3436c.m14183j();
        m14010v0(componentCallbacks2C3492l.m13999p());
        mo7597a(componentCallbacks2C3492l.m13998q());
    }

    /* renamed from: A0 */
    private boolean m14019A0(AbstractC3906a<?> abstractC3906a, AbstractC3908c abstractC3908c) {
        return !abstractC3906a.m13122F() && abstractC3908c.isComplete();
    }

    /* renamed from: G0 */
    private C3490k<TranscodeType> m14018G0(Object obj) {
        if (m13123E()) {
            return mo7590d().m14018G0(obj);
        }
        this.f14008J = obj;
        this.f14014P = true;
        return m13109e0();
    }

    /* renamed from: H0 */
    private AbstractC3908c m14017H0(Object obj, AbstractC3926i<TranscodeType> abstractC3926i, AbstractC3911e<TranscodeType> abstractC3911e, AbstractC3906a<?> abstractC3906a, AbstractC3909d abstractC3909d, AbstractC3852m<?, ? super TranscodeType> abstractC3852m, EnumC3448h enumC3448h, int i, int i2, Executor executor) {
        Context context = this.f14002B;
        C3444e c3444e = this.f14006H;
        return C3914h.m13062w(context, c3444e, obj, this.f14008J, this.f14004D, abstractC3906a, i, i2, enumC3448h, abstractC3926i, abstractC3911e, this.f14009K, abstractC3909d, c3444e.m14156f(), abstractC3852m.m13330b(), executor);
    }

    /* renamed from: q0 */
    private AbstractC3908c m14014q0(AbstractC3926i<TranscodeType> abstractC3926i, AbstractC3911e<TranscodeType> abstractC3911e, AbstractC3906a<?> abstractC3906a, Executor executor) {
        return m14013r0(new Object(), abstractC3926i, abstractC3911e, null, this.f14007I, abstractC3906a.m13094w(), abstractC3906a.m13097t(), abstractC3906a.m13098s(), abstractC3906a, executor);
    }

    /* renamed from: r0 */
    private AbstractC3908c m14013r0(Object obj, AbstractC3926i<TranscodeType> abstractC3926i, AbstractC3911e<TranscodeType> abstractC3911e, AbstractC3909d abstractC3909d, AbstractC3852m<?, ? super TranscodeType> abstractC3852m, EnumC3448h enumC3448h, int i, int i2, AbstractC3906a<?> abstractC3906a, Executor executor) {
        C3907b c3907b;
        C3907b c3907b2;
        if (this.f14011M != null) {
            c3907b2 = new C3907b(obj, abstractC3909d);
            c3907b = c3907b2;
        } else {
            c3907b = null;
            c3907b2 = abstractC3909d;
        }
        AbstractC3908c m14012s0 = m14012s0(obj, abstractC3926i, abstractC3911e, c3907b2, abstractC3852m, enumC3448h, i, i2, abstractC3906a, executor);
        if (c3907b == null) {
            return m14012s0;
        }
        int m13097t = this.f14011M.m13097t();
        int m13098s = this.f14011M.m13098s();
        if (C3957k.m12940t(i, i2) && !this.f14011M.m13114N()) {
            m13097t = abstractC3906a.m13097t();
            m13098s = abstractC3906a.m13098s();
        }
        C3490k<TranscodeType> c3490k = this.f14011M;
        C3907b c3907b3 = c3907b;
        c3907b3.m13086o(m14012s0, c3490k.m14013r0(obj, abstractC3926i, abstractC3911e, c3907b3, c3490k.f14007I, c3490k.m13094w(), m13097t, m13098s, this.f14011M, executor));
        return c3907b3;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [com.bumptech.glide.r.a] */
    /* renamed from: s0 */
    private AbstractC3908c m14012s0(Object obj, AbstractC3926i<TranscodeType> abstractC3926i, AbstractC3911e<TranscodeType> abstractC3911e, AbstractC3909d abstractC3909d, AbstractC3852m<?, ? super TranscodeType> abstractC3852m, EnumC3448h enumC3448h, int i, int i2, AbstractC3906a<?> abstractC3906a, Executor executor) {
        C3490k<TranscodeType> c3490k = this.f14010L;
        if (c3490k == null) {
            if (this.f14012N == null) {
                return m14017H0(obj, abstractC3926i, abstractC3911e, abstractC3906a, abstractC3909d, abstractC3852m, enumC3448h, i, i2, executor);
            }
            C3916i c3916i = new C3916i(obj, abstractC3909d);
            c3916i.m13045n(m14017H0(obj, abstractC3926i, abstractC3911e, abstractC3906a, c3916i, abstractC3852m, enumC3448h, i, i2, executor), m14017H0(obj, abstractC3926i, abstractC3911e, abstractC3906a.clone().mo7579h0(this.f14012N.floatValue()), c3916i, abstractC3852m, m14011u0(enumC3448h), i, i2, executor));
            return c3916i;
        } else if (this.f14015Q) {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        } else {
            AbstractC3852m<?, ? super TranscodeType> abstractC3852m2 = c3490k.f14013O ? abstractC3852m : c3490k.f14007I;
            EnumC3448h m13094w = c3490k.m13121G() ? this.f14010L.m13094w() : m14011u0(enumC3448h);
            int m13097t = this.f14010L.m13097t();
            int m13098s = this.f14010L.m13098s();
            if (C3957k.m12940t(i, i2) && !this.f14010L.m13114N()) {
                m13097t = abstractC3906a.m13097t();
                m13098s = abstractC3906a.m13098s();
            }
            C3916i c3916i2 = new C3916i(obj, abstractC3909d);
            AbstractC3908c m14017H0 = m14017H0(obj, abstractC3926i, abstractC3911e, abstractC3906a, c3916i2, abstractC3852m, enumC3448h, i, i2, executor);
            this.f14015Q = true;
            C3490k<TranscodeType> c3490k2 = this.f14010L;
            AbstractC3908c m14013r0 = c3490k2.m14013r0(obj, abstractC3926i, abstractC3911e, c3916i2, abstractC3852m2, m13094w, m13097t, m13098s, c3490k2, executor);
            this.f14015Q = false;
            c3916i2.m13045n(m14017H0, m14013r0);
            return c3916i2;
        }
    }

    /* renamed from: u0 */
    private EnumC3448h m14011u0(EnumC3448h enumC3448h) {
        int i = C3491a.f14017b[enumC3448h.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return EnumC3448h.HIGH;
            }
            if (i == 3 || i == 4) {
                return EnumC3448h.IMMEDIATE;
            }
            throw new IllegalArgumentException("unknown priority: " + m13094w());
        }
        return EnumC3448h.NORMAL;
    }

    @SuppressLint({"CheckResult"})
    /* renamed from: v0 */
    private void m14010v0(List<AbstractC3911e<Object>> list) {
        for (AbstractC3911e<Object> abstractC3911e : list) {
            mo7569o0(abstractC3911e);
        }
    }

    /* renamed from: x0 */
    private <Y extends AbstractC3926i<TranscodeType>> Y m14008x0(Y y, AbstractC3911e<TranscodeType> abstractC3911e, AbstractC3906a<?> abstractC3906a, Executor executor) {
        C3956j.m12961d(y);
        if (this.f14014P) {
            AbstractC3908c m14014q0 = m14014q0(y, abstractC3911e, abstractC3906a, executor);
            AbstractC3908c mo13028j = y.mo13028j();
            if (m14014q0.mo13055d(mo13028j) && !m14019A0(abstractC3906a, mo13028j)) {
                if (!((AbstractC3908c) C3956j.m12961d(mo13028j)).isRunning()) {
                    mo13028j.mo13051h();
                }
                return y;
            }
            this.f14003C.m14000o(y);
            y.mo13030e(m14014q0);
            this.f14003C.m14003D(y, m14014q0);
            return y;
        }
        throw new IllegalArgumentException("You must call #load() before calling #into()");
    }

    /* renamed from: B0 */
    public C3490k<TranscodeType> mo7622B0(Uri uri) {
        return m14018G0(uri);
    }

    /* renamed from: C0 */
    public C3490k<TranscodeType> mo7621C0(File file) {
        return m14018G0(file);
    }

    /* renamed from: D0 */
    public C3490k<TranscodeType> mo7620D0(Integer num) {
        return m14018G0(num).mo7597a(C3912f.m13080r0(C3938a.m13001b(this.f14002B)));
    }

    /* renamed from: E0 */
    public C3490k<TranscodeType> mo7619E0(Object obj) {
        return m14018G0(obj);
    }

    /* renamed from: F0 */
    public C3490k<TranscodeType> mo7618F0(String str) {
        return m14018G0(str);
    }

    /* renamed from: I0 */
    public AbstractC3926i<TranscodeType> m14016I0() {
        return m14015J0(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    /* renamed from: J0 */
    public AbstractC3926i<TranscodeType> m14015J0(int i, int i2) {
        return m14009w0(C3923g.m13035h(this.f14003C, i, i2));
    }

    /* renamed from: K0 */
    public C3490k<TranscodeType> mo7617K0(AbstractC3852m<?, ? super TranscodeType> abstractC3852m) {
        if (m13123E()) {
            return mo7590d().mo7617K0(abstractC3852m);
        }
        this.f14007I = (AbstractC3852m) C3956j.m12961d(abstractC3852m);
        this.f14013O = false;
        return m13109e0();
    }

    /* renamed from: o0 */
    public C3490k<TranscodeType> mo7569o0(AbstractC3911e<TranscodeType> abstractC3911e) {
        if (m13123E()) {
            return mo7590d().mo7569o0(abstractC3911e);
        }
        if (abstractC3911e != null) {
            if (this.f14009K == null) {
                this.f14009K = new ArrayList();
            }
            this.f14009K.add(abstractC3911e);
        }
        return m13109e0();
    }

    @Override // com.bumptech.glide.p291r.AbstractC3906a
    /* renamed from: p0 */
    public C3490k<TranscodeType> mo7597a(AbstractC3906a<?> abstractC3906a) {
        C3956j.m12961d(abstractC3906a);
        return (C3490k) super.mo7597a(abstractC3906a);
    }

    @Override // com.bumptech.glide.p291r.AbstractC3906a
    /* renamed from: t0 */
    public C3490k<TranscodeType> mo7590d() {
        C3490k<TranscodeType> c3490k = (C3490k) super.clone();
        c3490k.f14007I = (AbstractC3852m<?, ? super TranscodeType>) c3490k.f14007I.clone();
        if (c3490k.f14009K != null) {
            c3490k.f14009K = new ArrayList(c3490k.f14009K);
        }
        C3490k<TranscodeType> c3490k2 = c3490k.f14010L;
        if (c3490k2 != null) {
            c3490k.f14010L = c3490k2.mo7590d();
        }
        C3490k<TranscodeType> c3490k3 = c3490k.f14011M;
        if (c3490k3 != null) {
            c3490k.f14011M = c3490k3.mo7590d();
        }
        return c3490k;
    }

    /* renamed from: w0 */
    public <Y extends AbstractC3926i<TranscodeType>> Y m14009w0(Y y) {
        return (Y) m14007y0(y, null, C3948e.m12979b());
    }

    /* renamed from: y0 */
    <Y extends AbstractC3926i<TranscodeType>> Y m14007y0(Y y, AbstractC3911e<TranscodeType> abstractC3911e, Executor executor) {
        return (Y) m14008x0(y, abstractC3911e, this, executor);
    }

    /* renamed from: z0 */
    public AbstractC3927j<ImageView, TranscodeType> m14006z0(ImageView imageView) {
        C3490k<TranscodeType> c3490k;
        C3957k.m12958b();
        C3956j.m12961d(imageView);
        if (!m13115M() && m13117K() && imageView.getScaleType() != null) {
            switch (C3491a.f14016a[imageView.getScaleType().ordinal()]) {
                case 1:
                    c3490k = clone().mo7612P();
                    break;
                case 2:
                case 6:
                    c3490k = clone().mo7610Q();
                    break;
                case 3:
                case 4:
                case 5:
                    c3490k = clone().mo7608R();
                    break;
            }
            return (AbstractC3927j) m14008x0(this.f14006H.m14161a(imageView, this.f14004D), null, c3490k, C3948e.m12979b());
        }
        c3490k = this;
        return (AbstractC3927j) m14008x0(this.f14006H.m14161a(imageView, this.f14004D), null, c3490k, C3948e.m12979b());
    }
}
