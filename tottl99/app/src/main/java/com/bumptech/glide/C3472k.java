package com.bumptech.glide;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.widget.ImageView;
import com.bumptech.glide.load.p275o.AbstractC3609j;
import com.bumptech.glide.p292r.AbstractC3888a;
import com.bumptech.glide.p292r.AbstractC3890c;
import com.bumptech.glide.p292r.AbstractC3891d;
import com.bumptech.glide.p292r.AbstractC3893e;
import com.bumptech.glide.p292r.C3889b;
import com.bumptech.glide.p292r.C3894f;
import com.bumptech.glide.p292r.C3896h;
import com.bumptech.glide.p292r.C3898i;
import com.bumptech.glide.p292r.p293j.AbstractC3908i;
import com.bumptech.glide.p292r.p293j.AbstractC3909j;
import com.bumptech.glide.p292r.p293j.C3905g;
import com.bumptech.glide.p295s.C3920a;
import com.bumptech.glide.p296t.C3930e;
import com.bumptech.glide.p296t.C3938j;
import com.bumptech.glide.p296t.C3939k;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: com.bumptech.glide.k */
/* loaded from: classes.dex */
public class C3472k<TranscodeType> extends AbstractC3888a<C3472k<TranscodeType>> implements Cloneable {

    /* renamed from: A */
    protected static final C3894f f13995A = new C3894f().mo13624f(AbstractC3609j.f14282c).mo13619b0(EnumC3430h.LOW).mo13632i0(true);

    /* renamed from: B */
    private final Context f13996B;

    /* renamed from: C */
    private final ComponentCallbacks2C3474l f13997C;

    /* renamed from: D */
    private final Class<TranscodeType> f13998D;

    /* renamed from: G */
    private final ComponentCallbacks2C3418c f13999G;

    /* renamed from: H */
    private final C3426e f14000H;

    /* renamed from: I */
    private AbstractC3834m<?, ? super TranscodeType> f14001I;

    /* renamed from: J */
    private Object f14002J;

    /* renamed from: K */
    private List<AbstractC3893e<TranscodeType>> f14003K;

    /* renamed from: L */
    private C3472k<TranscodeType> f14004L;

    /* renamed from: M */
    private C3472k<TranscodeType> f14005M;

    /* renamed from: N */
    private Float f14006N;

    /* renamed from: O */
    private boolean f14007O = true;

    /* renamed from: P */
    private boolean f14008P;

    /* renamed from: Q */
    private boolean f14009Q;

    /* renamed from: com.bumptech.glide.k$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C3473a {

        /* renamed from: a */
        static final /* synthetic */ int[] f14010a;

        /* renamed from: b */
        static final /* synthetic */ int[] f14011b;

        static {
            int[] iArr = new int[EnumC3430h.values().length];
            f14011b = iArr;
            try {
                iArr[EnumC3430h.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14011b[EnumC3430h.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14011b[EnumC3430h.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14011b[EnumC3430h.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f14010a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14010a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14010a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14010a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14010a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f14010a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f14010a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f14010a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    @SuppressLint({"CheckResult"})
    public C3472k(ComponentCallbacks2C3418c componentCallbacks2C3418c, ComponentCallbacks2C3474l componentCallbacks2C3474l, Class<TranscodeType> cls, Context context) {
        this.f13999G = componentCallbacks2C3418c;
        this.f13997C = componentCallbacks2C3474l;
        this.f13998D = cls;
        this.f13996B = context;
        this.f14001I = componentCallbacks2C3474l.mo12926r(cls);
        this.f14000H = componentCallbacks2C3418c.mo12718j();
        m15860v0(componentCallbacks2C3474l.mo12924p());
        mo12899a(componentCallbacks2C3474l.mo12925q());
    }

    /* renamed from: A0 */
    private boolean m15853A0(AbstractC3888a<?> abstractC3888a, AbstractC3890c abstractC3890c) {
        return !abstractC3888a.mo13604F() && abstractC3890c.isComplete();
    }

    /* renamed from: G0 */
    private C3472k<TranscodeType> m15854G0(Object obj) {
        if (mo13603E()) {
            return mo12901d().m15854G0(obj);
        }
        this.f14002J = obj;
        this.f14008P = true;
        return mo13622e0();
    }

    /* renamed from: H0 */
    private AbstractC3890c m15855H0(Object obj, AbstractC3908i<TranscodeType> abstractC3908i, AbstractC3893e<TranscodeType> abstractC3893e, AbstractC3888a<?> abstractC3888a, AbstractC3891d abstractC3891d, AbstractC3834m<?, ? super TranscodeType> abstractC3834m, EnumC3430h enumC3430h, int i, int i2, Executor executor) {
        Context context = this.f13996B;
        C3426e c3426e = this.f14000H;
        return C3896h.m17297w(context, c3426e, obj, this.f14002J, this.f13998D, abstractC3888a, i, i2, enumC3430h, abstractC3908i, abstractC3893e, this.f14003K, abstractC3891d, c3426e.mo12741f(), abstractC3834m.mo13491b(), executor);
    }

    /* renamed from: q0 */
    private AbstractC3890c m15856q0(AbstractC3908i<TranscodeType> abstractC3908i, AbstractC3893e<TranscodeType> abstractC3893e, AbstractC3888a<?> abstractC3888a, Executor executor) {
        return m15857r0(new Object(), abstractC3908i, abstractC3893e, null, this.f14001I, abstractC3888a.mo13650w(), abstractC3888a.mo13647t(), abstractC3888a.mo13646s(), abstractC3888a, executor);
    }

    /* renamed from: r0 */
    private AbstractC3890c m15857r0(Object obj, AbstractC3908i<TranscodeType> abstractC3908i, AbstractC3893e<TranscodeType> abstractC3893e, AbstractC3891d abstractC3891d, AbstractC3834m<?, ? super TranscodeType> abstractC3834m, EnumC3430h enumC3430h, int i, int i2, AbstractC3888a<?> abstractC3888a, Executor executor) {
        C3889b c3889b;
        C3889b c3889b2;
        if (this.f14005M != null) {
            c3889b2 = new C3889b(obj, abstractC3891d);
            c3889b = c3889b2;
        } else {
            c3889b = null;
            c3889b2 = abstractC3891d;
        }
        AbstractC3890c m15858s0 = m15858s0(obj, abstractC3908i, abstractC3893e, c3889b2, abstractC3834m, enumC3430h, i, i2, abstractC3888a, executor);
        if (c3889b == null) {
            return m15858s0;
        }
        int mo13647t = this.f14005M.mo13647t();
        int mo13646s = this.f14005M.mo13646s();
        if (C3939k.m17460t(i, i2) && !this.f14005M.mo13610N()) {
            mo13647t = abstractC3888a.mo13647t();
            mo13646s = abstractC3888a.mo13646s();
        }
        C3472k<TranscodeType> c3472k = this.f14005M;
        C3889b c3889b3 = c3889b;
        c3889b3.mo13667o(m15858s0, c3472k.m15857r0(obj, abstractC3908i, abstractC3893e, c3889b3, c3472k.f14001I, c3472k.mo13650w(), mo13647t, mo13646s, this.f14005M, executor));
        return c3889b3;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [com.bumptech.glide.r.a] */
    /* renamed from: s0 */
    private AbstractC3890c m15858s0(Object obj, AbstractC3908i<TranscodeType> abstractC3908i, AbstractC3893e<TranscodeType> abstractC3893e, AbstractC3891d abstractC3891d, AbstractC3834m<?, ? super TranscodeType> abstractC3834m, EnumC3430h enumC3430h, int i, int i2, AbstractC3888a<?> abstractC3888a, Executor executor) {
        C3472k<TranscodeType> c3472k = this.f14004L;
        if (c3472k == null) {
            if (this.f14006N == null) {
                return m15855H0(obj, abstractC3908i, abstractC3893e, abstractC3888a, abstractC3891d, abstractC3834m, enumC3430h, i, i2, executor);
            }
            C3898i c3898i = new C3898i(obj, abstractC3891d);
            c3898i.mo13674n(m15855H0(obj, abstractC3908i, abstractC3893e, abstractC3888a, c3898i, abstractC3834m, enumC3430h, i, i2, executor), m15855H0(obj, abstractC3908i, abstractC3893e, abstractC3888a.clone().mo13629h0(this.f14006N.floatValue()), c3898i, abstractC3834m, m15859u0(enumC3430h), i, i2, executor));
            return c3898i;
        } else if (this.f14009Q) {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        } else {
            AbstractC3834m<?, ? super TranscodeType> abstractC3834m2 = c3472k.f14007O ? abstractC3834m : c3472k.f14001I;
            EnumC3430h mo13650w = c3472k.mo13605G() ? this.f14004L.mo13650w() : m15859u0(enumC3430h);
            int mo13647t = this.f14004L.mo13647t();
            int mo13646s = this.f14004L.mo13646s();
            if (C3939k.m17460t(i, i2) && !this.f14004L.mo13610N()) {
                mo13647t = abstractC3888a.mo13647t();
                mo13646s = abstractC3888a.mo13646s();
            }
            C3898i c3898i2 = new C3898i(obj, abstractC3891d);
            AbstractC3890c m15855H0 = m15855H0(obj, abstractC3908i, abstractC3893e, abstractC3888a, c3898i2, abstractC3834m, enumC3430h, i, i2, executor);
            this.f14009Q = true;
            C3472k<TranscodeType> c3472k2 = this.f14004L;
            AbstractC3890c m15857r0 = c3472k2.m15857r0(obj, abstractC3908i, abstractC3893e, c3898i2, abstractC3834m2, mo13650w, mo13647t, mo13646s, c3472k2, executor);
            this.f14009Q = false;
            c3898i2.mo13674n(m15855H0, m15857r0);
            return c3898i2;
        }
    }

    /* renamed from: u0 */
    private EnumC3430h m15859u0(EnumC3430h enumC3430h) {
        int i = C3473a.f14011b[enumC3430h.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return EnumC3430h.HIGH;
            }
            if (i == 3 || i == 4) {
                return EnumC3430h.IMMEDIATE;
            }
            throw new IllegalArgumentException("unknown priority: " + mo13650w());
        }
        return EnumC3430h.NORMAL;
    }

    @SuppressLint({"CheckResult"})
    /* renamed from: v0 */
    private void m15860v0(List<AbstractC3893e<Object>> list) {
        for (AbstractC3893e<Object> abstractC3893e : list) {
            mo12902o0(abstractC3893e);
        }
    }

    /* renamed from: x0 */
    private <Y extends AbstractC3908i<TranscodeType>> Y m15861x0(Y y, AbstractC3893e<TranscodeType> abstractC3893e, AbstractC3888a<?> abstractC3888a, Executor executor) {
        C3938j.m17439d(y);
        if (this.f14008P) {
            AbstractC3890c m15856q0 = m15856q0(y, abstractC3893e, abstractC3888a, executor);
            AbstractC3890c mo13681j = y.mo13681j();
            if (m15856q0.mo13658d(mo13681j) && !m15853A0(abstractC3888a, mo13681j)) {
                if (!((AbstractC3890c) C3938j.m17439d(mo13681j)).isRunning()) {
                    mo13681j.mo13662h();
                }
                return y;
            }
            this.f13997C.mo12919o(y);
            y.mo13680e(m15856q0);
            this.f13997C.mo12911D(y, m15856q0);
            return y;
        }
        throw new IllegalArgumentException("You must call #load() before calling #into()");
    }

    /* renamed from: B0 */
    public C3472k<TranscodeType> mo12891B0(Uri uri) {
        return m15854G0(uri);
    }

    /* renamed from: C0 */
    public C3472k<TranscodeType> mo12892C0(File file) {
        return m15854G0(file);
    }

    /* renamed from: D0 */
    public C3472k<TranscodeType> mo12893D0(Integer num) {
        return m15854G0(num).mo12899a(C3894f.m17279r0(C3920a.m17399b(this.f13996B)));
    }

    /* renamed from: E0 */
    public C3472k<TranscodeType> mo12894E0(Object obj) {
        return m15854G0(obj);
    }

    /* renamed from: F0 */
    public C3472k<TranscodeType> mo12895F0(String str) {
        return m15854G0(str);
    }

    /* renamed from: I0 */
    public AbstractC3908i<TranscodeType> mo12896I0() {
        return mo12897J0(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    /* renamed from: J0 */
    public AbstractC3908i<TranscodeType> mo12897J0(int i, int i2) {
        return mo12905w0(C3905g.m17352h(this.f13997C, i, i2));
    }

    /* renamed from: K0 */
    public C3472k<TranscodeType> mo12898K0(AbstractC3834m<?, ? super TranscodeType> abstractC3834m) {
        if (mo13603E()) {
            return mo12901d().mo12898K0(abstractC3834m);
        }
        this.f14001I = (AbstractC3834m) C3938j.m17439d(abstractC3834m);
        this.f14007O = false;
        return mo13622e0();
    }

    /* renamed from: o0 */
    public C3472k<TranscodeType> mo12902o0(AbstractC3893e<TranscodeType> abstractC3893e) {
        if (mo13603E()) {
            return mo12901d().mo12902o0(abstractC3893e);
        }
        if (abstractC3893e != null) {
            if (this.f14003K == null) {
                this.f14003K = new ArrayList();
            }
            this.f14003K.add(abstractC3893e);
        }
        return mo13622e0();
    }

    @Override // com.bumptech.glide.p292r.AbstractC3888a
    /* renamed from: p0 */
    public C3472k<TranscodeType> mo12899a(AbstractC3888a<?> abstractC3888a) {
        C3938j.m17439d(abstractC3888a);
        return (C3472k) super.mo12899a(abstractC3888a);
    }

    @Override // com.bumptech.glide.p292r.AbstractC3888a
    /* renamed from: t0 */
    public C3472k<TranscodeType> mo12901d() {
        C3472k<TranscodeType> c3472k = (C3472k) super.clone();
        c3472k.f14001I = (AbstractC3834m<?, ? super TranscodeType>) c3472k.f14001I.clone();
        if (c3472k.f14003K != null) {
            c3472k.f14003K = new ArrayList(c3472k.f14003K);
        }
        C3472k<TranscodeType> c3472k2 = c3472k.f14004L;
        if (c3472k2 != null) {
            c3472k.f14004L = c3472k2.mo12901d();
        }
        C3472k<TranscodeType> c3472k3 = c3472k.f14005M;
        if (c3472k3 != null) {
            c3472k.f14005M = c3472k3.mo12901d();
        }
        return c3472k;
    }

    /* renamed from: w0 */
    public <Y extends AbstractC3908i<TranscodeType>> Y mo12905w0(Y y) {
        return (Y) mo12906y0(y, null, C3930e.m17421b());
    }

    /* renamed from: y0 */
    <Y extends AbstractC3908i<TranscodeType>> Y mo12906y0(Y y, AbstractC3893e<TranscodeType> abstractC3893e, Executor executor) {
        return (Y) m15861x0(y, abstractC3893e, this, executor);
    }

    /* renamed from: z0 */
    public AbstractC3909j<ImageView, TranscodeType> mo12907z0(ImageView imageView) {
        C3472k<TranscodeType> c3472k;
        C3939k.m17442b();
        C3938j.m17439d(imageView);
        if (!mo13609M() && mo13607K() && imageView.getScaleType() != null) {
            switch (C3473a.f14010a[imageView.getScaleType().ordinal()]) {
                case 1:
                    c3472k = clone().mo13612P();
                    break;
                case 2:
                case 6:
                    c3472k = clone().mo13613Q();
                    break;
                case 3:
                case 4:
                case 5:
                    c3472k = clone().mo13614R();
                    break;
            }
            return (AbstractC3909j) m15861x0(this.f14000H.mo12736a(imageView, this.f13998D), null, c3472k, C3930e.m17421b());
        }
        c3472k = this;
        return (AbstractC3909j) m15861x0(this.f14000H.mo12736a(imageView, this.f13998D), null, c3472k, C3930e.m17421b());
    }
}
