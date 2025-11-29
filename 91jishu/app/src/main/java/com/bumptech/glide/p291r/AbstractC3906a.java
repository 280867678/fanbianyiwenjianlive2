package com.bumptech.glide.p291r;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.arialyy.aria.util.BufferedRandomAccessFile;
import com.bumptech.glide.EnumC3448h;
import com.bumptech.glide.load.AbstractC3537g;
import com.bumptech.glide.load.AbstractC3546n;
import com.bumptech.glide.load.C3539i;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.EnumC3496b;
import com.bumptech.glide.load.p274o.AbstractC3627j;
import com.bumptech.glide.load.p280q.p281d.AbstractC3788m;
import com.bumptech.glide.load.p280q.p281d.C3779i;
import com.bumptech.glide.load.p280q.p281d.C3780j;
import com.bumptech.glide.load.p280q.p281d.C3796n;
import com.bumptech.glide.load.p280q.p281d.C3801p;
import com.bumptech.glide.load.p280q.p281d.C3803r;
import com.bumptech.glide.load.p280q.p285h.C3831c;
import com.bumptech.glide.load.p280q.p285h.C3835f;
import com.bumptech.glide.load.p280q.p285h.C3842i;
import com.bumptech.glide.p291r.AbstractC3906a;
import com.bumptech.glide.p294s.C3940c;
import com.bumptech.glide.p295t.C3945b;
import com.bumptech.glide.p295t.C3956j;
import com.bumptech.glide.p295t.C3957k;
import com.p380uc.crashsdk.export.LogType;
import java.util.Map;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.bumptech.glide.r.a */
/* loaded from: classes.dex */
public abstract class AbstractC3906a<T extends AbstractC3906a<T>> implements Cloneable {

    /* renamed from: a */
    private int f14848a;

    /* renamed from: e */
    private Drawable f14852e;

    /* renamed from: f */
    private int f14853f;

    /* renamed from: g */
    private Drawable f14854g;

    /* renamed from: h */
    private int f14855h;

    /* renamed from: m */
    private boolean f14860m;

    /* renamed from: o */
    private Drawable f14862o;

    /* renamed from: p */
    private int f14863p;

    /* renamed from: t */
    private boolean f14867t;

    /* renamed from: u */
    private Resources.Theme f14868u;

    /* renamed from: v */
    private boolean f14869v;

    /* renamed from: w */
    private boolean f14870w;

    /* renamed from: x */
    private boolean f14871x;

    /* renamed from: z */
    private boolean f14873z;

    /* renamed from: b */
    private float f14849b = 1.0f;

    /* renamed from: c */
    private AbstractC3627j f14850c = AbstractC3627j.f14290e;

    /* renamed from: d */
    private EnumC3448h f14851d = EnumC3448h.NORMAL;

    /* renamed from: i */
    private boolean f14856i = true;

    /* renamed from: j */
    private int f14857j = -1;

    /* renamed from: k */
    private int f14858k = -1;

    /* renamed from: l */
    private AbstractC3537g f14859l = C3940c.m12996b();

    /* renamed from: n */
    private boolean f14861n = true;

    /* renamed from: q */
    private C3542j f14864q = new C3542j();

    /* renamed from: r */
    private Map<Class<?>, AbstractC3546n<?>> f14865r = new C3945b();

    /* renamed from: s */
    private Class<?> f14866s = Object.class;

    /* renamed from: y */
    private boolean f14872y = true;

    /* renamed from: I */
    private boolean m13119I(int i) {
        return m13118J(this.f14848a, i);
    }

    /* renamed from: J */
    private static boolean m13118J(int i, int i2) {
        return (i & i2) != 0;
    }

    /* renamed from: X */
    private T m13113X(AbstractC3788m abstractC3788m, AbstractC3546n<Bitmap> abstractC3546n) {
        return m13111c0(abstractC3788m, abstractC3546n, false);
    }

    /* renamed from: c0 */
    private T m13111c0(AbstractC3788m abstractC3788m, AbstractC3546n<Bitmap> abstractC3546n, boolean z) {
        T m13106l0 = z ? m13106l0(abstractC3788m, abstractC3546n) : m13112Y(abstractC3788m, abstractC3546n);
        m13106l0.f14872y = true;
        return m13106l0;
    }

    /* renamed from: d0 */
    private T m13110d0() {
        return this;
    }

    /* renamed from: A */
    public final Resources.Theme m13127A() {
        return this.f14868u;
    }

    /* renamed from: B */
    public final Map<Class<?>, AbstractC3546n<?>> m13126B() {
        return this.f14865r;
    }

    /* renamed from: C */
    public final boolean m13125C() {
        return this.f14873z;
    }

    /* renamed from: D */
    public final boolean m13124D() {
        return this.f14870w;
    }

    /* renamed from: E */
    public final boolean m13123E() {
        return this.f14869v;
    }

    /* renamed from: F */
    public final boolean m13122F() {
        return this.f14856i;
    }

    /* renamed from: G */
    public final boolean m13121G() {
        return m13119I(8);
    }

    /* renamed from: H */
    public boolean m13120H() {
        return this.f14872y;
    }

    /* renamed from: K */
    public final boolean m13117K() {
        return this.f14861n;
    }

    /* renamed from: L */
    public final boolean m13116L() {
        return this.f14860m;
    }

    /* renamed from: M */
    public final boolean m13115M() {
        return m13119I(IjkMediaMeta.FF_PROFILE_H264_INTRA);
    }

    /* renamed from: N */
    public final boolean m13114N() {
        return C3957k.m12940t(this.f14858k, this.f14857j);
    }

    /* renamed from: O */
    public T mo7633O() {
        this.f14867t = true;
        return m13110d0();
    }

    /* renamed from: P */
    public T mo7612P() {
        return m13112Y(AbstractC3788m.f14578e, new C3779i());
    }

    /* renamed from: Q */
    public T mo7610Q() {
        return m13113X(AbstractC3788m.f14577d, new C3780j());
    }

    /* renamed from: R */
    public T mo7608R() {
        return m13113X(AbstractC3788m.f14576c, new C3803r());
    }

    /* renamed from: Y */
    final T m13112Y(AbstractC3788m abstractC3788m, AbstractC3546n<Bitmap> abstractC3546n) {
        if (this.f14869v) {
            return (T) clone().m13112Y(abstractC3788m, abstractC3546n);
        }
        mo7580h(abstractC3788m);
        return m13107k0(abstractC3546n, false);
    }

    /* renamed from: Z */
    public T mo7599Z(int i, int i2) {
        if (this.f14869v) {
            return (T) clone().mo7599Z(i, i2);
        }
        this.f14858k = i;
        this.f14857j = i2;
        this.f14848a |= IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
        return m13109e0();
    }

    /* renamed from: a */
    public T mo7597a(AbstractC3906a<?> abstractC3906a) {
        if (this.f14869v) {
            return (T) clone().mo7597a(abstractC3906a);
        }
        if (m13118J(abstractC3906a.f14848a, 2)) {
            this.f14849b = abstractC3906a.f14849b;
        }
        if (m13118J(abstractC3906a.f14848a, 262144)) {
            this.f14870w = abstractC3906a.f14870w;
        }
        if (m13118J(abstractC3906a.f14848a, LogType.ANR)) {
            this.f14873z = abstractC3906a.f14873z;
        }
        if (m13118J(abstractC3906a.f14848a, 4)) {
            this.f14850c = abstractC3906a.f14850c;
        }
        if (m13118J(abstractC3906a.f14848a, 8)) {
            this.f14851d = abstractC3906a.f14851d;
        }
        if (m13118J(abstractC3906a.f14848a, 16)) {
            this.f14852e = abstractC3906a.f14852e;
            this.f14853f = 0;
            this.f14848a &= -33;
        }
        if (m13118J(abstractC3906a.f14848a, 32)) {
            this.f14853f = abstractC3906a.f14853f;
            this.f14852e = null;
            this.f14848a &= -17;
        }
        if (m13118J(abstractC3906a.f14848a, 64)) {
            this.f14854g = abstractC3906a.f14854g;
            this.f14855h = 0;
            this.f14848a &= -129;
        }
        if (m13118J(abstractC3906a.f14848a, 128)) {
            this.f14855h = abstractC3906a.f14855h;
            this.f14854g = null;
            this.f14848a &= -65;
        }
        if (m13118J(abstractC3906a.f14848a, LogType.UNEXP)) {
            this.f14856i = abstractC3906a.f14856i;
        }
        if (m13118J(abstractC3906a.f14848a, IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED)) {
            this.f14858k = abstractC3906a.f14858k;
            this.f14857j = abstractC3906a.f14857j;
        }
        if (m13118J(abstractC3906a.f14848a, 1024)) {
            this.f14859l = abstractC3906a.f14859l;
        }
        if (m13118J(abstractC3906a.f14848a, 4096)) {
            this.f14866s = abstractC3906a.f14866s;
        }
        if (m13118J(abstractC3906a.f14848a, 8192)) {
            this.f14862o = abstractC3906a.f14862o;
            this.f14863p = 0;
            this.f14848a &= -16385;
        }
        if (m13118J(abstractC3906a.f14848a, 16384)) {
            this.f14863p = abstractC3906a.f14863p;
            this.f14862o = null;
            this.f14848a &= -8193;
        }
        if (m13118J(abstractC3906a.f14848a, 32768)) {
            this.f14868u = abstractC3906a.f14868u;
        }
        if (m13118J(abstractC3906a.f14848a, BufferedRandomAccessFile.BuffSz_)) {
            this.f14861n = abstractC3906a.f14861n;
        }
        if (m13118J(abstractC3906a.f14848a, 131072)) {
            this.f14860m = abstractC3906a.f14860m;
        }
        if (m13118J(abstractC3906a.f14848a, IjkMediaMeta.FF_PROFILE_H264_INTRA)) {
            this.f14865r.putAll(abstractC3906a.f14865r);
            this.f14872y = abstractC3906a.f14872y;
        }
        if (m13118J(abstractC3906a.f14848a, 524288)) {
            this.f14871x = abstractC3906a.f14871x;
        }
        if (!this.f14861n) {
            this.f14865r.clear();
            int i = this.f14848a & (-2049);
            this.f14848a = i;
            this.f14860m = false;
            this.f14848a = i & (-131073);
            this.f14872y = true;
        }
        this.f14848a |= abstractC3906a.f14848a;
        this.f14864q.m13925c(abstractC3906a.f14864q);
        return m13109e0();
    }

    /* renamed from: a0 */
    public T mo7596a0(int i) {
        if (this.f14869v) {
            return (T) clone().mo7596a0(i);
        }
        this.f14855h = i;
        int i2 = this.f14848a | 128;
        this.f14848a = i2;
        this.f14854g = null;
        this.f14848a = i2 & (-65);
        return m13109e0();
    }

    /* renamed from: b */
    public T mo7632b() {
        if (!this.f14867t || this.f14869v) {
            this.f14869v = true;
            return mo7633O();
        }
        throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
    }

    /* renamed from: b0 */
    public T mo7594b0(EnumC3448h enumC3448h) {
        if (this.f14869v) {
            return (T) clone().mo7594b0(enumC3448h);
        }
        this.f14851d = (EnumC3448h) C3956j.m12961d(enumC3448h);
        this.f14848a |= 8;
        return m13109e0();
    }

    /* renamed from: c */
    public T mo7592c() {
        return m13106l0(AbstractC3788m.f14578e, new C3779i());
    }

    @Override // 
    /* renamed from: d */
    public T clone() {
        try {
            T t = (T) super.clone();
            C3542j c3542j = new C3542j();
            t.f14864q = c3542j;
            c3542j.m13925c(this.f14864q);
            C3945b c3945b = new C3945b();
            t.f14865r = c3945b;
            c3945b.putAll(this.f14865r);
            t.f14867t = false;
            t.f14869v = false;
            return t;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: e */
    public T mo7588e(Class<?> cls) {
        if (this.f14869v) {
            return (T) clone().mo7588e(cls);
        }
        this.f14866s = (Class) C3956j.m12961d(cls);
        this.f14848a |= 4096;
        return m13109e0();
    }

    /* renamed from: e0 */
    public final T m13109e0() {
        if (!this.f14867t) {
            return m13110d0();
        }
        throw new IllegalStateException("You cannot modify locked T, consider clone()");
    }

    public boolean equals(Object obj) {
        if (obj instanceof AbstractC3906a) {
            AbstractC3906a abstractC3906a = (AbstractC3906a) obj;
            return Float.compare(abstractC3906a.f14849b, this.f14849b) == 0 && this.f14853f == abstractC3906a.f14853f && C3957k.m12956d(this.f14852e, abstractC3906a.f14852e) && this.f14855h == abstractC3906a.f14855h && C3957k.m12956d(this.f14854g, abstractC3906a.f14854g) && this.f14863p == abstractC3906a.f14863p && C3957k.m12956d(this.f14862o, abstractC3906a.f14862o) && this.f14856i == abstractC3906a.f14856i && this.f14857j == abstractC3906a.f14857j && this.f14858k == abstractC3906a.f14858k && this.f14860m == abstractC3906a.f14860m && this.f14861n == abstractC3906a.f14861n && this.f14870w == abstractC3906a.f14870w && this.f14871x == abstractC3906a.f14871x && this.f14850c.equals(abstractC3906a.f14850c) && this.f14851d == abstractC3906a.f14851d && this.f14864q.equals(abstractC3906a.f14864q) && this.f14865r.equals(abstractC3906a.f14865r) && this.f14866s.equals(abstractC3906a.f14866s) && C3957k.m12956d(this.f14859l, abstractC3906a.f14859l) && C3957k.m12956d(this.f14868u, abstractC3906a.f14868u);
        }
        return false;
    }

    /* renamed from: f */
    public T mo7586f(AbstractC3627j abstractC3627j) {
        if (this.f14869v) {
            return (T) clone().mo7586f(abstractC3627j);
        }
        this.f14850c = (AbstractC3627j) C3956j.m12961d(abstractC3627j);
        this.f14848a |= 4;
        return m13109e0();
    }

    /* renamed from: f0 */
    public <Y> T mo7585f0(C3539i<Y> c3539i, Y y) {
        if (this.f14869v) {
            return (T) clone().mo7585f0(c3539i, y);
        }
        C3956j.m12961d(c3539i);
        C3956j.m12961d(y);
        this.f14864q.m13924d(c3539i, y);
        return m13109e0();
    }

    /* renamed from: g */
    public T mo7583g() {
        return mo7585f0(C3842i.f14688b, Boolean.TRUE);
    }

    /* renamed from: g0 */
    public T mo7582g0(AbstractC3537g abstractC3537g) {
        if (this.f14869v) {
            return (T) clone().mo7582g0(abstractC3537g);
        }
        this.f14859l = (AbstractC3537g) C3956j.m12961d(abstractC3537g);
        this.f14848a |= 1024;
        return m13109e0();
    }

    /* renamed from: h */
    public T mo7580h(AbstractC3788m abstractC3788m) {
        return mo7585f0(AbstractC3788m.f14581h, C3956j.m12961d(abstractC3788m));
    }

    /* renamed from: h0 */
    public T mo7579h0(float f) {
        if (this.f14869v) {
            return (T) clone().mo7579h0(f);
        }
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.f14849b = f;
        this.f14848a |= 2;
        return m13109e0();
    }

    public int hashCode() {
        return C3957k.m12945o(this.f14868u, C3957k.m12945o(this.f14859l, C3957k.m12945o(this.f14866s, C3957k.m12945o(this.f14865r, C3957k.m12945o(this.f14864q, C3957k.m12945o(this.f14851d, C3957k.m12945o(this.f14850c, C3957k.m12944p(this.f14871x, C3957k.m12944p(this.f14870w, C3957k.m12944p(this.f14861n, C3957k.m12944p(this.f14860m, C3957k.m12946n(this.f14858k, C3957k.m12946n(this.f14857j, C3957k.m12944p(this.f14856i, C3957k.m12945o(this.f14862o, C3957k.m12946n(this.f14863p, C3957k.m12945o(this.f14854g, C3957k.m12946n(this.f14855h, C3957k.m12945o(this.f14852e, C3957k.m12946n(this.f14853f, C3957k.m12948l(this.f14849b)))))))))))))))))))));
    }

    /* renamed from: i */
    public T mo7577i(int i) {
        if (this.f14869v) {
            return (T) clone().mo7577i(i);
        }
        this.f14853f = i;
        int i2 = this.f14848a | 32;
        this.f14848a = i2;
        this.f14852e = null;
        this.f14848a = i2 & (-17);
        return m13109e0();
    }

    /* renamed from: i0 */
    public T mo7576i0(boolean z) {
        if (this.f14869v) {
            return (T) clone().mo7576i0(true);
        }
        this.f14856i = !z;
        this.f14848a |= LogType.UNEXP;
        return m13109e0();
    }

    /* renamed from: j */
    public T mo7631j(EnumC3496b enumC3496b) {
        C3956j.m12961d(enumC3496b);
        return (T) mo7585f0(C3796n.f14583a, enumC3496b).mo7585f0(C3842i.f14687a, enumC3496b);
    }

    /* renamed from: j0 */
    public T mo7574j0(AbstractC3546n<Bitmap> abstractC3546n) {
        return m13107k0(abstractC3546n, true);
    }

    /* renamed from: k */
    public final AbstractC3627j m13108k() {
        return this.f14850c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k0 */
    T m13107k0(AbstractC3546n<Bitmap> abstractC3546n, boolean z) {
        if (this.f14869v) {
            return (T) clone().m13107k0(abstractC3546n, z);
        }
        C3801p c3801p = new C3801p(abstractC3546n, z);
        m13104m0(Bitmap.class, abstractC3546n, z);
        m13104m0(Drawable.class, c3801p, z);
        m13104m0(BitmapDrawable.class, c3801p.m13457b(), z);
        m13104m0(C3831c.class, new C3835f(abstractC3546n), z);
        return m13109e0();
    }

    /* renamed from: l0 */
    final T m13106l0(AbstractC3788m abstractC3788m, AbstractC3546n<Bitmap> abstractC3546n) {
        if (this.f14869v) {
            return (T) clone().m13106l0(abstractC3788m, abstractC3546n);
        }
        mo7580h(abstractC3788m);
        return mo7574j0(abstractC3546n);
    }

    /* renamed from: m */
    public final int m13105m() {
        return this.f14853f;
    }

    /* renamed from: m0 */
    <Y> T m13104m0(Class<Y> cls, AbstractC3546n<Y> abstractC3546n, boolean z) {
        if (this.f14869v) {
            return (T) clone().m13104m0(cls, abstractC3546n, z);
        }
        C3956j.m12961d(cls);
        C3956j.m12961d(abstractC3546n);
        this.f14865r.put(cls, abstractC3546n);
        int i = this.f14848a | IjkMediaMeta.FF_PROFILE_H264_INTRA;
        this.f14848a = i;
        this.f14861n = true;
        int i2 = i | BufferedRandomAccessFile.BuffSz_;
        this.f14848a = i2;
        this.f14872y = false;
        if (z) {
            this.f14848a = i2 | 131072;
            this.f14860m = true;
        }
        return m13109e0();
    }

    /* renamed from: n */
    public final Drawable m13103n() {
        return this.f14852e;
    }

    /* renamed from: n0 */
    public T mo7570n0(boolean z) {
        if (this.f14869v) {
            return (T) clone().mo7570n0(z);
        }
        this.f14873z = z;
        this.f14848a |= LogType.ANR;
        return m13109e0();
    }

    /* renamed from: o */
    public final Drawable m13102o() {
        return this.f14862o;
    }

    /* renamed from: p */
    public final int m13101p() {
        return this.f14863p;
    }

    /* renamed from: q */
    public final boolean m13100q() {
        return this.f14871x;
    }

    /* renamed from: r */
    public final C3542j m13099r() {
        return this.f14864q;
    }

    /* renamed from: s */
    public final int m13098s() {
        return this.f14857j;
    }

    /* renamed from: t */
    public final int m13097t() {
        return this.f14858k;
    }

    /* renamed from: u */
    public final Drawable m13096u() {
        return this.f14854g;
    }

    /* renamed from: v */
    public final int m13095v() {
        return this.f14855h;
    }

    /* renamed from: w */
    public final EnumC3448h m13094w() {
        return this.f14851d;
    }

    /* renamed from: x */
    public final Class<?> m13093x() {
        return this.f14866s;
    }

    /* renamed from: y */
    public final AbstractC3537g m13092y() {
        return this.f14859l;
    }

    /* renamed from: z */
    public final float m13091z() {
        return this.f14849b;
    }
}
