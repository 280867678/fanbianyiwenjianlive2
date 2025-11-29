package com.bumptech.glide.p292r;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.arialyy.aria.util.BufferedRandomAccessFile;
import com.bumptech.glide.EnumC3430h;
import com.bumptech.glide.load.AbstractC3519g;
import com.bumptech.glide.load.AbstractC3528n;
import com.bumptech.glide.load.C3521i;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.EnumC3478b;
import com.bumptech.glide.load.p275o.AbstractC3609j;
import com.bumptech.glide.load.p281q.p282d.AbstractC3770m;
import com.bumptech.glide.load.p281q.p282d.C3761i;
import com.bumptech.glide.load.p281q.p282d.C3762j;
import com.bumptech.glide.load.p281q.p282d.C3778n;
import com.bumptech.glide.load.p281q.p282d.C3783p;
import com.bumptech.glide.load.p281q.p282d.C3785r;
import com.bumptech.glide.load.p281q.p286h.C3813c;
import com.bumptech.glide.load.p281q.p286h.C3817f;
import com.bumptech.glide.load.p281q.p286h.C3824i;
import com.bumptech.glide.p292r.AbstractC3888a;
import com.bumptech.glide.p295s.C3922c;
import com.bumptech.glide.p296t.C3927b;
import com.bumptech.glide.p296t.C3938j;
import com.bumptech.glide.p296t.C3939k;
import com.p381uc.crashsdk.export.LogType;
import java.util.Map;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.bumptech.glide.r.a */
/* loaded from: classes.dex */
public abstract class AbstractC3888a<T extends AbstractC3888a<T>> implements Cloneable {

    /* renamed from: a */
    private int f14842a;

    /* renamed from: e */
    private Drawable f14846e;

    /* renamed from: f */
    private int f14847f;

    /* renamed from: g */
    private Drawable f14848g;

    /* renamed from: h */
    private int f14849h;

    /* renamed from: m */
    private boolean f14854m;

    /* renamed from: o */
    private Drawable f14856o;

    /* renamed from: p */
    private int f14857p;

    /* renamed from: t */
    private boolean f14861t;

    /* renamed from: u */
    private Resources.Theme f14862u;

    /* renamed from: v */
    private boolean f14863v;

    /* renamed from: w */
    private boolean f14864w;

    /* renamed from: x */
    private boolean f14865x;

    /* renamed from: z */
    private boolean f14867z;

    /* renamed from: b */
    private float f14843b = 1.0f;

    /* renamed from: c */
    private AbstractC3609j f14844c = AbstractC3609j.f14284e;

    /* renamed from: d */
    private EnumC3430h f14845d = EnumC3430h.NORMAL;

    /* renamed from: i */
    private boolean f14850i = true;

    /* renamed from: j */
    private int f14851j = -1;

    /* renamed from: k */
    private int f14852k = -1;

    /* renamed from: l */
    private AbstractC3519g f14853l = C3922c.m17404b();

    /* renamed from: n */
    private boolean f14855n = true;

    /* renamed from: q */
    private C3524j f14858q = new C3524j();

    /* renamed from: r */
    private Map<Class<?>, AbstractC3528n<?>> f14859r = new C3927b();

    /* renamed from: s */
    private Class<?> f14860s = Object.class;

    /* renamed from: y */
    private boolean f14866y = true;

    /* renamed from: I */
    private boolean m17188I(int i) {
        return m17189J(this.f14842a, i);
    }

    /* renamed from: J */
    private static boolean m17189J(int i, int i2) {
        return (i & i2) != 0;
    }

    /* renamed from: X */
    private T m17190X(AbstractC3770m abstractC3770m, AbstractC3528n<Bitmap> abstractC3528n) {
        return m17191c0(abstractC3770m, abstractC3528n, false);
    }

    /* renamed from: c0 */
    private T m17191c0(AbstractC3770m abstractC3770m, AbstractC3528n<Bitmap> abstractC3528n, boolean z) {
        T mo13637l0 = z ? mo13637l0(abstractC3770m, abstractC3528n) : mo13615Y(abstractC3770m, abstractC3528n);
        mo13637l0.f14866y = true;
        return mo13637l0;
    }

    /* renamed from: d0 */
    private T m17192d0() {
        return this;
    }

    /* renamed from: A */
    public final Resources.Theme mo13599A() {
        return this.f14862u;
    }

    /* renamed from: B */
    public final Map<Class<?>, AbstractC3528n<?>> mo13600B() {
        return this.f14859r;
    }

    /* renamed from: C */
    public final boolean mo13601C() {
        return this.f14867z;
    }

    /* renamed from: D */
    public final boolean mo13602D() {
        return this.f14864w;
    }

    /* renamed from: E */
    public final boolean mo13603E() {
        return this.f14863v;
    }

    /* renamed from: F */
    public final boolean mo13604F() {
        return this.f14850i;
    }

    /* renamed from: G */
    public final boolean mo13605G() {
        return m17188I(8);
    }

    /* renamed from: H */
    public boolean mo13606H() {
        return this.f14866y;
    }

    /* renamed from: K */
    public final boolean mo13607K() {
        return this.f14855n;
    }

    /* renamed from: L */
    public final boolean mo13608L() {
        return this.f14854m;
    }

    /* renamed from: M */
    public final boolean mo13609M() {
        return m17188I(IjkMediaMeta.FF_PROFILE_H264_INTRA);
    }

    /* renamed from: N */
    public final boolean mo13610N() {
        return C3939k.m17460t(this.f14852k, this.f14851j);
    }

    /* renamed from: O */
    public T mo13611O() {
        this.f14861t = true;
        return m17192d0();
    }

    /* renamed from: P */
    public T mo13612P() {
        return mo13615Y(AbstractC3770m.f14572e, new C3761i());
    }

    /* renamed from: Q */
    public T mo13613Q() {
        return m17190X(AbstractC3770m.f14571d, new C3762j());
    }

    /* renamed from: R */
    public T mo13614R() {
        return m17190X(AbstractC3770m.f14570c, new C3785r());
    }

    /* renamed from: Y */
    final T mo13615Y(AbstractC3770m abstractC3770m, AbstractC3528n<Bitmap> abstractC3528n) {
        if (this.f14863v) {
            return (T) clone().mo13615Y(abstractC3770m, abstractC3528n);
        }
        mo13628h(abstractC3770m);
        return mo13636k0(abstractC3528n, false);
    }

    /* renamed from: Z */
    public T mo13616Z(int i, int i2) {
        if (this.f14863v) {
            return (T) clone().mo13616Z(i, i2);
        }
        this.f14852k = i;
        this.f14851j = i2;
        this.f14842a |= IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
        return mo13622e0();
    }

    /* renamed from: a */
    public T mo12899a(AbstractC3888a<?> abstractC3888a) {
        if (this.f14863v) {
            return (T) clone().mo12899a(abstractC3888a);
        }
        if (m17189J(abstractC3888a.f14842a, 2)) {
            this.f14843b = abstractC3888a.f14843b;
        }
        if (m17189J(abstractC3888a.f14842a, 262144)) {
            this.f14864w = abstractC3888a.f14864w;
        }
        if (m17189J(abstractC3888a.f14842a, LogType.ANR)) {
            this.f14867z = abstractC3888a.f14867z;
        }
        if (m17189J(abstractC3888a.f14842a, 4)) {
            this.f14844c = abstractC3888a.f14844c;
        }
        if (m17189J(abstractC3888a.f14842a, 8)) {
            this.f14845d = abstractC3888a.f14845d;
        }
        if (m17189J(abstractC3888a.f14842a, 16)) {
            this.f14846e = abstractC3888a.f14846e;
            this.f14847f = 0;
            this.f14842a &= -33;
        }
        if (m17189J(abstractC3888a.f14842a, 32)) {
            this.f14847f = abstractC3888a.f14847f;
            this.f14846e = null;
            this.f14842a &= -17;
        }
        if (m17189J(abstractC3888a.f14842a, 64)) {
            this.f14848g = abstractC3888a.f14848g;
            this.f14849h = 0;
            this.f14842a &= -129;
        }
        if (m17189J(abstractC3888a.f14842a, 128)) {
            this.f14849h = abstractC3888a.f14849h;
            this.f14848g = null;
            this.f14842a &= -65;
        }
        if (m17189J(abstractC3888a.f14842a, LogType.UNEXP)) {
            this.f14850i = abstractC3888a.f14850i;
        }
        if (m17189J(abstractC3888a.f14842a, IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED)) {
            this.f14852k = abstractC3888a.f14852k;
            this.f14851j = abstractC3888a.f14851j;
        }
        if (m17189J(abstractC3888a.f14842a, 1024)) {
            this.f14853l = abstractC3888a.f14853l;
        }
        if (m17189J(abstractC3888a.f14842a, 4096)) {
            this.f14860s = abstractC3888a.f14860s;
        }
        if (m17189J(abstractC3888a.f14842a, 8192)) {
            this.f14856o = abstractC3888a.f14856o;
            this.f14857p = 0;
            this.f14842a &= -16385;
        }
        if (m17189J(abstractC3888a.f14842a, 16384)) {
            this.f14857p = abstractC3888a.f14857p;
            this.f14856o = null;
            this.f14842a &= -8193;
        }
        if (m17189J(abstractC3888a.f14842a, 32768)) {
            this.f14862u = abstractC3888a.f14862u;
        }
        if (m17189J(abstractC3888a.f14842a, BufferedRandomAccessFile.BuffSz_)) {
            this.f14855n = abstractC3888a.f14855n;
        }
        if (m17189J(abstractC3888a.f14842a, 131072)) {
            this.f14854m = abstractC3888a.f14854m;
        }
        if (m17189J(abstractC3888a.f14842a, IjkMediaMeta.FF_PROFILE_H264_INTRA)) {
            this.f14859r.putAll(abstractC3888a.f14859r);
            this.f14866y = abstractC3888a.f14866y;
        }
        if (m17189J(abstractC3888a.f14842a, 524288)) {
            this.f14865x = abstractC3888a.f14865x;
        }
        if (!this.f14855n) {
            this.f14859r.clear();
            int i = this.f14842a & (-2049);
            this.f14842a = i;
            this.f14854m = false;
            this.f14842a = i & (-131073);
            this.f14866y = true;
        }
        this.f14842a |= abstractC3888a.f14842a;
        this.f14858q.mo13003c(abstractC3888a.f14858q);
        return mo13622e0();
    }

    /* renamed from: a0 */
    public T mo13617a0(int i) {
        if (this.f14863v) {
            return (T) clone().mo13617a0(i);
        }
        this.f14849h = i;
        int i2 = this.f14842a | 128;
        this.f14842a = i2;
        this.f14848g = null;
        this.f14842a = i2 & (-65);
        return mo13622e0();
    }

    /* renamed from: b */
    public T mo13618b() {
        if (!this.f14861t || this.f14863v) {
            this.f14863v = true;
            return mo13611O();
        }
        throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
    }

    /* renamed from: b0 */
    public T mo13619b0(EnumC3430h enumC3430h) {
        if (this.f14863v) {
            return (T) clone().mo13619b0(enumC3430h);
        }
        this.f14845d = (EnumC3430h) C3938j.m17439d(enumC3430h);
        this.f14842a |= 8;
        return mo13622e0();
    }

    /* renamed from: c */
    public T mo13620c() {
        return mo13637l0(AbstractC3770m.f14572e, new C3761i());
    }

    @Override // 
    /* renamed from: d */
    public T clone() {
        try {
            T t = (T) super.clone();
            C3524j c3524j = new C3524j();
            t.f14858q = c3524j;
            c3524j.mo13003c(this.f14858q);
            C3927b c3927b = new C3927b();
            t.f14859r = c3927b;
            c3927b.putAll(this.f14859r);
            t.f14861t = false;
            t.f14863v = false;
            return t;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: e */
    public T mo13621e(Class<?> cls) {
        if (this.f14863v) {
            return (T) clone().mo13621e(cls);
        }
        this.f14860s = (Class) C3938j.m17439d(cls);
        this.f14842a |= 4096;
        return mo13622e0();
    }

    /* renamed from: e0 */
    public final T mo13622e0() {
        if (!this.f14861t) {
            return m17192d0();
        }
        throw new IllegalStateException("You cannot modify locked T, consider clone()");
    }

    public boolean equals(Object obj) {
        if (obj instanceof AbstractC3888a) {
            AbstractC3888a abstractC3888a = (AbstractC3888a) obj;
            return Float.compare(abstractC3888a.f14843b, this.f14843b) == 0 && this.f14847f == abstractC3888a.f14847f && C3939k.m17444d(this.f14846e, abstractC3888a.f14846e) && this.f14849h == abstractC3888a.f14849h && C3939k.m17444d(this.f14848g, abstractC3888a.f14848g) && this.f14857p == abstractC3888a.f14857p && C3939k.m17444d(this.f14856o, abstractC3888a.f14856o) && this.f14850i == abstractC3888a.f14850i && this.f14851j == abstractC3888a.f14851j && this.f14852k == abstractC3888a.f14852k && this.f14854m == abstractC3888a.f14854m && this.f14855n == abstractC3888a.f14855n && this.f14864w == abstractC3888a.f14864w && this.f14865x == abstractC3888a.f14865x && this.f14844c.equals(abstractC3888a.f14844c) && this.f14845d == abstractC3888a.f14845d && this.f14858q.equals(abstractC3888a.f14858q) && this.f14859r.equals(abstractC3888a.f14859r) && this.f14860s.equals(abstractC3888a.f14860s) && C3939k.m17444d(this.f14853l, abstractC3888a.f14853l) && C3939k.m17444d(this.f14862u, abstractC3888a.f14862u);
        }
        return false;
    }

    /* renamed from: f */
    public T mo13624f(AbstractC3609j abstractC3609j) {
        if (this.f14863v) {
            return (T) clone().mo13624f(abstractC3609j);
        }
        this.f14844c = (AbstractC3609j) C3938j.m17439d(abstractC3609j);
        this.f14842a |= 4;
        return mo13622e0();
    }

    /* renamed from: f0 */
    public <Y> T mo13625f0(C3521i<Y> c3521i, Y y) {
        if (this.f14863v) {
            return (T) clone().mo13625f0(c3521i, y);
        }
        C3938j.m17439d(c3521i);
        C3938j.m17439d(y);
        this.f14858q.mo13004d(c3521i, y);
        return mo13622e0();
    }

    /* renamed from: g */
    public T mo13626g() {
        return mo13625f0(C3824i.f14682b, Boolean.TRUE);
    }

    /* renamed from: g0 */
    public T mo13627g0(AbstractC3519g abstractC3519g) {
        if (this.f14863v) {
            return (T) clone().mo13627g0(abstractC3519g);
        }
        this.f14853l = (AbstractC3519g) C3938j.m17439d(abstractC3519g);
        this.f14842a |= 1024;
        return mo13622e0();
    }

    /* renamed from: h */
    public T mo13628h(AbstractC3770m abstractC3770m) {
        return mo13625f0(AbstractC3770m.f14575h, C3938j.m17439d(abstractC3770m));
    }

    /* renamed from: h0 */
    public T mo13629h0(float f) {
        if (this.f14863v) {
            return (T) clone().mo13629h0(f);
        }
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.f14843b = f;
        this.f14842a |= 2;
        return mo13622e0();
    }

    public int hashCode() {
        return C3939k.m17455o(this.f14862u, C3939k.m17455o(this.f14853l, C3939k.m17455o(this.f14860s, C3939k.m17455o(this.f14859r, C3939k.m17455o(this.f14858q, C3939k.m17455o(this.f14845d, C3939k.m17455o(this.f14844c, C3939k.m17456p(this.f14865x, C3939k.m17456p(this.f14864w, C3939k.m17456p(this.f14855n, C3939k.m17456p(this.f14854m, C3939k.m17454n(this.f14852k, C3939k.m17454n(this.f14851j, C3939k.m17456p(this.f14850i, C3939k.m17455o(this.f14856o, C3939k.m17454n(this.f14857p, C3939k.m17455o(this.f14848g, C3939k.m17454n(this.f14849h, C3939k.m17455o(this.f14846e, C3939k.m17454n(this.f14847f, C3939k.m17452l(this.f14843b)))))))))))))))))))));
    }

    /* renamed from: i */
    public T mo13631i(int i) {
        if (this.f14863v) {
            return (T) clone().mo13631i(i);
        }
        this.f14847f = i;
        int i2 = this.f14842a | 32;
        this.f14842a = i2;
        this.f14846e = null;
        this.f14842a = i2 & (-17);
        return mo13622e0();
    }

    /* renamed from: i0 */
    public T mo13632i0(boolean z) {
        if (this.f14863v) {
            return (T) clone().mo13632i0(true);
        }
        this.f14850i = !z;
        this.f14842a |= LogType.UNEXP;
        return mo13622e0();
    }

    /* renamed from: j */
    public T mo13633j(EnumC3478b enumC3478b) {
        C3938j.m17439d(enumC3478b);
        return (T) mo13625f0(C3778n.f14577a, enumC3478b).mo13625f0(C3824i.f14681a, enumC3478b);
    }

    /* renamed from: j0 */
    public T mo13634j0(AbstractC3528n<Bitmap> abstractC3528n) {
        return mo13636k0(abstractC3528n, true);
    }

    /* renamed from: k */
    public final AbstractC3609j mo13635k() {
        return this.f14844c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k0 */
    T mo13636k0(AbstractC3528n<Bitmap> abstractC3528n, boolean z) {
        if (this.f14863v) {
            return (T) clone().mo13636k0(abstractC3528n, z);
        }
        C3783p c3783p = new C3783p(abstractC3528n, z);
        mo13639m0(Bitmap.class, abstractC3528n, z);
        mo13639m0(Drawable.class, c3783p, z);
        mo13639m0(BitmapDrawable.class, c3783p.mo13391b(), z);
        mo13639m0(C3813c.class, new C3817f(abstractC3528n), z);
        return mo13622e0();
    }

    /* renamed from: l0 */
    final T mo13637l0(AbstractC3770m abstractC3770m, AbstractC3528n<Bitmap> abstractC3528n) {
        if (this.f14863v) {
            return (T) clone().mo13637l0(abstractC3770m, abstractC3528n);
        }
        mo13628h(abstractC3770m);
        return mo13634j0(abstractC3528n);
    }

    /* renamed from: m */
    public final int mo13638m() {
        return this.f14847f;
    }

    /* renamed from: m0 */
    <Y> T mo13639m0(Class<Y> cls, AbstractC3528n<Y> abstractC3528n, boolean z) {
        if (this.f14863v) {
            return (T) clone().mo13639m0(cls, abstractC3528n, z);
        }
        C3938j.m17439d(cls);
        C3938j.m17439d(abstractC3528n);
        this.f14859r.put(cls, abstractC3528n);
        int i = this.f14842a | IjkMediaMeta.FF_PROFILE_H264_INTRA;
        this.f14842a = i;
        this.f14855n = true;
        int i2 = i | BufferedRandomAccessFile.BuffSz_;
        this.f14842a = i2;
        this.f14866y = false;
        if (z) {
            this.f14842a = i2 | 131072;
            this.f14854m = true;
        }
        return mo13622e0();
    }

    /* renamed from: n */
    public final Drawable mo13640n() {
        return this.f14846e;
    }

    /* renamed from: n0 */
    public T mo13641n0(boolean z) {
        if (this.f14863v) {
            return (T) clone().mo13641n0(z);
        }
        this.f14867z = z;
        this.f14842a |= LogType.ANR;
        return mo13622e0();
    }

    /* renamed from: o */
    public final Drawable mo13642o() {
        return this.f14856o;
    }

    /* renamed from: p */
    public final int mo13643p() {
        return this.f14857p;
    }

    /* renamed from: q */
    public final boolean mo13644q() {
        return this.f14865x;
    }

    /* renamed from: r */
    public final C3524j mo13645r() {
        return this.f14858q;
    }

    /* renamed from: s */
    public final int mo13646s() {
        return this.f14851j;
    }

    /* renamed from: t */
    public final int mo13647t() {
        return this.f14852k;
    }

    /* renamed from: u */
    public final Drawable mo13648u() {
        return this.f14848g;
    }

    /* renamed from: v */
    public final int mo13649v() {
        return this.f14849h;
    }

    /* renamed from: w */
    public final EnumC3430h mo13650w() {
        return this.f14845d;
    }

    /* renamed from: x */
    public final Class<?> mo13651x() {
        return this.f14860s;
    }

    /* renamed from: y */
    public final AbstractC3519g mo13652y() {
        return this.f14853l;
    }

    /* renamed from: z */
    public final float mo13653z() {
        return this.f14843b;
    }
}
