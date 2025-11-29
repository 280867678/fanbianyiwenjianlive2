package com.bumptech.glide;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.widget.ImageView;
import com.bumptech.glide.load.p279o.AbstractC3700j;
import com.bumptech.glide.p296r.AbstractC3979a;
import com.bumptech.glide.p296r.AbstractC3981c;
import com.bumptech.glide.p296r.AbstractC3982d;
import com.bumptech.glide.p296r.AbstractC3984e;
import com.bumptech.glide.p296r.C3980b;
import com.bumptech.glide.p296r.C3985f;
import com.bumptech.glide.p296r.C3987h;
import com.bumptech.glide.p296r.C3989i;
import com.bumptech.glide.p296r.p297j.AbstractC3999i;
import com.bumptech.glide.p296r.p297j.AbstractC4000j;
import com.bumptech.glide.p296r.p297j.C3996g;
import com.bumptech.glide.p299s.C4011a;
import com.bumptech.glide.p300t.C4021e;
import com.bumptech.glide.p300t.C4029j;
import com.bumptech.glide.p300t.C4030k;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: com.bumptech.glide.k */
/* loaded from: classes.dex */
public class C3563k<TranscodeType> extends AbstractC3979a<C3563k<TranscodeType>> implements Cloneable {

    /* renamed from: A */
    protected static final C3985f f14174A = new C3985f().mo8399g(AbstractC3700j.f14461c).mo8405d0(EnumC3521h.LOW).mo8388k0(true);

    /* renamed from: B */
    private final Context f14175B;

    /* renamed from: C */
    private final ComponentCallbacks2C3565l f14176C;

    /* renamed from: D */
    private final Class<TranscodeType> f14177D;

    /* renamed from: G */
    private final ComponentCallbacks2C3509c f14178G;

    /* renamed from: H */
    private final C3517e f14179H;

    /* renamed from: I */
    private AbstractC3925m<?, ? super TranscodeType> f14180I;

    /* renamed from: J */
    private Object f14181J;

    /* renamed from: K */
    private List<AbstractC3984e<TranscodeType>> f14182K;

    /* renamed from: L */
    private C3563k<TranscodeType> f14183L;

    /* renamed from: M */
    private C3563k<TranscodeType> f14184M;

    /* renamed from: N */
    private Float f14185N;

    /* renamed from: O */
    private boolean f14186O = true;

    /* renamed from: P */
    private boolean f14187P;

    /* renamed from: Q */
    private boolean f14188Q;

    /* renamed from: com.bumptech.glide.k$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C3564a {

        /* renamed from: a */
        static final /* synthetic */ int[] f14189a;

        /* renamed from: b */
        static final /* synthetic */ int[] f14190b;

        static {
            int[] iArr = new int[EnumC3521h.values().length];
            f14190b = iArr;
            try {
                iArr[EnumC3521h.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14190b[EnumC3521h.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14190b[EnumC3521h.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14190b[EnumC3521h.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f14189a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14189a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14189a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14189a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14189a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f14189a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f14189a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f14189a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    @SuppressLint({"CheckResult"})
    public C3563k(ComponentCallbacks2C3509c componentCallbacks2C3509c, ComponentCallbacks2C3565l componentCallbacks2C3565l, Class<TranscodeType> cls, Context context) {
        this.f14178G = componentCallbacks2C3509c;
        this.f14176C = componentCallbacks2C3565l;
        this.f14177D = cls;
        this.f14175B = context;
        this.f14180I = componentCallbacks2C3565l.m14908r(cls);
        this.f14179H = componentCallbacks2C3509c.m15094j();
        m14919x0(componentCallbacks2C3565l.m14910p());
        mo8413a(componentCallbacks2C3565l.m14909q());
    }

    /* renamed from: C0 */
    private boolean m14928C0(AbstractC3979a<?> abstractC3979a, AbstractC3981c abstractC3981c) {
        return !abstractC3979a.m14031H() && abstractC3981c.isComplete();
    }

    /* renamed from: I0 */
    private C3563k<TranscodeType> m14927I0(Object obj) {
        if (m14032G()) {
            return mo8403e().m14927I0(obj);
        }
        this.f14181J = obj;
        this.f14187P = true;
        return m14018g0();
    }

    /* renamed from: J0 */
    private AbstractC3981c m14926J0(Object obj, AbstractC3999i<TranscodeType> abstractC3999i, AbstractC3984e<TranscodeType> abstractC3984e, AbstractC3979a<?> abstractC3979a, AbstractC3982d abstractC3982d, AbstractC3925m<?, ? super TranscodeType> abstractC3925m, EnumC3521h enumC3521h, int i, int i2, Executor executor) {
        Context context = this.f14175B;
        C3517e c3517e = this.f14179H;
        return C3987h.m13973w(context, c3517e, obj, this.f14181J, this.f14177D, abstractC3979a, i, i2, enumC3521h, abstractC3999i, abstractC3984e, this.f14182K, abstractC3982d, c3517e.m15067f(), abstractC3925m.m14241b(), executor);
    }

    /* renamed from: s0 */
    private AbstractC3981c m14923s0(AbstractC3999i<TranscodeType> abstractC3999i, AbstractC3984e<TranscodeType> abstractC3984e, AbstractC3979a<?> abstractC3979a, Executor executor) {
        return m14922t0(new Object(), abstractC3999i, abstractC3984e, null, this.f14180I, abstractC3979a.m14003y(), abstractC3979a.m14006v(), abstractC3979a.m14007u(), abstractC3979a, executor);
    }

    /* renamed from: t0 */
    private AbstractC3981c m14922t0(Object obj, AbstractC3999i<TranscodeType> abstractC3999i, AbstractC3984e<TranscodeType> abstractC3984e, AbstractC3982d abstractC3982d, AbstractC3925m<?, ? super TranscodeType> abstractC3925m, EnumC3521h enumC3521h, int i, int i2, AbstractC3979a<?> abstractC3979a, Executor executor) {
        C3980b c3980b;
        C3980b c3980b2;
        if (this.f14184M != null) {
            c3980b2 = new C3980b(obj, abstractC3982d);
            c3980b = c3980b2;
        } else {
            c3980b = null;
            c3980b2 = abstractC3982d;
        }
        AbstractC3981c m14921u0 = m14921u0(obj, abstractC3999i, abstractC3984e, c3980b2, abstractC3925m, enumC3521h, i, i2, abstractC3979a, executor);
        if (c3980b == null) {
            return m14921u0;
        }
        int m14006v = this.f14184M.m14006v();
        int m14007u = this.f14184M.m14007u();
        if (C4030k.m13851t(i, i2) && !this.f14184M.m14023P()) {
            m14006v = abstractC3979a.m14006v();
            m14007u = abstractC3979a.m14007u();
        }
        C3563k<TranscodeType> c3563k = this.f14184M;
        C3980b c3980b3 = c3980b;
        c3980b3.m13997o(m14921u0, c3563k.m14922t0(obj, abstractC3999i, abstractC3984e, c3980b3, c3563k.f14180I, c3563k.m14003y(), m14006v, m14007u, this.f14184M, executor));
        return c3980b3;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [com.bumptech.glide.r.a] */
    /* renamed from: u0 */
    private AbstractC3981c m14921u0(Object obj, AbstractC3999i<TranscodeType> abstractC3999i, AbstractC3984e<TranscodeType> abstractC3984e, AbstractC3982d abstractC3982d, AbstractC3925m<?, ? super TranscodeType> abstractC3925m, EnumC3521h enumC3521h, int i, int i2, AbstractC3979a<?> abstractC3979a, Executor executor) {
        C3563k<TranscodeType> c3563k = this.f14183L;
        if (c3563k == null) {
            if (this.f14185N == null) {
                return m14926J0(obj, abstractC3999i, abstractC3984e, abstractC3979a, abstractC3982d, abstractC3925m, enumC3521h, i, i2, executor);
            }
            C3989i c3989i = new C3989i(obj, abstractC3982d);
            c3989i.m13956n(m14926J0(obj, abstractC3999i, abstractC3984e, abstractC3979a, c3989i, abstractC3925m, enumC3521h, i, i2, executor), m14926J0(obj, abstractC3999i, abstractC3984e, abstractC3979a.clone().mo8390j0(this.f14185N.floatValue()), c3989i, abstractC3925m, m14920w0(enumC3521h), i, i2, executor));
            return c3989i;
        } else if (this.f14188Q) {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        } else {
            AbstractC3925m<?, ? super TranscodeType> abstractC3925m2 = c3563k.f14186O ? abstractC3925m : c3563k.f14180I;
            EnumC3521h m14003y = c3563k.m14030I() ? this.f14183L.m14003y() : m14920w0(enumC3521h);
            int m14006v = this.f14183L.m14006v();
            int m14007u = this.f14183L.m14007u();
            if (C4030k.m13851t(i, i2) && !this.f14183L.m14023P()) {
                m14006v = abstractC3979a.m14006v();
                m14007u = abstractC3979a.m14007u();
            }
            C3989i c3989i2 = new C3989i(obj, abstractC3982d);
            AbstractC3981c m14926J0 = m14926J0(obj, abstractC3999i, abstractC3984e, abstractC3979a, c3989i2, abstractC3925m, enumC3521h, i, i2, executor);
            this.f14188Q = true;
            C3563k<TranscodeType> c3563k2 = this.f14183L;
            AbstractC3981c m14922t0 = c3563k2.m14922t0(obj, abstractC3999i, abstractC3984e, c3989i2, abstractC3925m2, m14003y, m14006v, m14007u, c3563k2, executor);
            this.f14188Q = false;
            c3989i2.m13956n(m14926J0, m14922t0);
            return c3989i2;
        }
    }

    /* renamed from: w0 */
    private EnumC3521h m14920w0(EnumC3521h enumC3521h) {
        int i = C3564a.f14190b[enumC3521h.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return EnumC3521h.HIGH;
            }
            if (i == 3 || i == 4) {
                return EnumC3521h.IMMEDIATE;
            }
            throw new IllegalArgumentException("unknown priority: " + m14003y());
        }
        return EnumC3521h.NORMAL;
    }

    @SuppressLint({"CheckResult"})
    /* renamed from: x0 */
    private void m14919x0(List<AbstractC3984e<Object>> list) {
        for (AbstractC3984e<Object> abstractC3984e : list) {
            mo8380q0(abstractC3984e);
        }
    }

    /* renamed from: z0 */
    private <Y extends AbstractC3999i<TranscodeType>> Y m14917z0(Y y, AbstractC3984e<TranscodeType> abstractC3984e, AbstractC3979a<?> abstractC3979a, Executor executor) {
        C4029j.m13872d(y);
        if (this.f14187P) {
            AbstractC3981c m14923s0 = m14923s0(y, abstractC3984e, abstractC3979a, executor);
            AbstractC3981c mo13939j = y.mo13939j();
            if (m14923s0.mo13966d(mo13939j) && !m14928C0(abstractC3979a, mo13939j)) {
                if (!((AbstractC3981c) C4029j.m13872d(mo13939j)).isRunning()) {
                    mo13939j.mo13962h();
                }
                return y;
            }
            this.f14176C.m14911o(y);
            y.mo13941e(m14923s0);
            this.f14176C.m14914E(y, m14923s0);
            return y;
        }
        throw new IllegalArgumentException("You must call #load() before calling #into()");
    }

    /* renamed from: A0 */
    <Y extends AbstractC3999i<TranscodeType>> Y m14930A0(Y y, AbstractC3984e<TranscodeType> abstractC3984e, Executor executor) {
        return (Y) m14917z0(y, abstractC3984e, this, executor);
    }

    /* renamed from: B0 */
    public AbstractC4000j<ImageView, TranscodeType> m14929B0(ImageView imageView) {
        C3563k<TranscodeType> c3563k;
        C4030k.m13869b();
        C4029j.m13872d(imageView);
        if (!m14024O() && m14026M() && imageView.getScaleType() != null) {
            switch (C3564a.f14189a[imageView.getScaleType().ordinal()]) {
                case 1:
                    c3563k = clone().mo8425R();
                    break;
                case 2:
                case 6:
                    c3563k = clone().mo8418X();
                    break;
                case 3:
                case 4:
                case 5:
                    c3563k = clone().mo8416Y();
                    break;
            }
            return (AbstractC4000j) m14917z0(this.f14179H.m15072a(imageView, this.f14177D), null, c3563k, C4021e.m13890b());
        }
        c3563k = this;
        return (AbstractC4000j) m14917z0(this.f14179H.m15072a(imageView, this.f14177D), null, c3563k, C4021e.m13890b());
    }

    /* renamed from: D0 */
    public C3563k<TranscodeType> mo8435D0(Uri uri) {
        return m14927I0(uri);
    }

    /* renamed from: E0 */
    public C3563k<TranscodeType> mo8434E0(File file) {
        return m14927I0(file);
    }

    /* renamed from: F0 */
    public C3563k<TranscodeType> mo8433F0(Integer num) {
        return m14927I0(num).mo8413a(C3985f.m13991t0(C4011a.m13912b(this.f14175B)));
    }

    /* renamed from: G0 */
    public C3563k<TranscodeType> mo8432G0(Object obj) {
        return m14927I0(obj);
    }

    /* renamed from: H0 */
    public C3563k<TranscodeType> mo8431H0(String str) {
        return m14927I0(str);
    }

    /* renamed from: K0 */
    public AbstractC3999i<TranscodeType> m14925K0() {
        return m14924L0(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    /* renamed from: L0 */
    public AbstractC3999i<TranscodeType> m14924L0(int i, int i2) {
        return m14918y0(C3996g.m13946h(this.f14176C, i, i2));
    }

    /* renamed from: M0 */
    public C3563k<TranscodeType> mo8430M0(AbstractC3925m<?, ? super TranscodeType> abstractC3925m) {
        if (m14032G()) {
            return mo8403e().mo8430M0(abstractC3925m);
        }
        this.f14180I = (AbstractC3925m) C4029j.m13872d(abstractC3925m);
        this.f14186O = false;
        return m14018g0();
    }

    /* renamed from: q0 */
    public C3563k<TranscodeType> mo8380q0(AbstractC3984e<TranscodeType> abstractC3984e) {
        if (m14032G()) {
            return mo8403e().mo8380q0(abstractC3984e);
        }
        if (abstractC3984e != null) {
            if (this.f14182K == null) {
                this.f14182K = new ArrayList();
            }
            this.f14182K.add(abstractC3984e);
        }
        return m14018g0();
    }

    @Override // com.bumptech.glide.p296r.AbstractC3979a
    /* renamed from: r0 */
    public C3563k<TranscodeType> mo8413a(AbstractC3979a<?> abstractC3979a) {
        C4029j.m13872d(abstractC3979a);
        return (C3563k) super.mo8413a(abstractC3979a);
    }

    @Override // com.bumptech.glide.p296r.AbstractC3979a
    /* renamed from: v0 */
    public C3563k<TranscodeType> mo8403e() {
        C3563k<TranscodeType> c3563k = (C3563k) super.clone();
        c3563k.f14180I = (AbstractC3925m<?, ? super TranscodeType>) c3563k.f14180I.clone();
        if (c3563k.f14182K != null) {
            c3563k.f14182K = new ArrayList(c3563k.f14182K);
        }
        C3563k<TranscodeType> c3563k2 = c3563k.f14183L;
        if (c3563k2 != null) {
            c3563k.f14183L = c3563k2.mo8403e();
        }
        C3563k<TranscodeType> c3563k3 = c3563k.f14184M;
        if (c3563k3 != null) {
            c3563k.f14184M = c3563k3.mo8403e();
        }
        return c3563k;
    }

    /* renamed from: y0 */
    public <Y extends AbstractC3999i<TranscodeType>> Y m14918y0(Y y) {
        return (Y) m14930A0(y, null, C4021e.m13890b());
    }
}
