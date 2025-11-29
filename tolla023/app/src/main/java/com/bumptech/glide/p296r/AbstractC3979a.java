package com.bumptech.glide.p296r;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.arialyy.aria.util.BufferedRandomAccessFile;
import com.bumptech.glide.EnumC3521h;
import com.bumptech.glide.load.AbstractC3610g;
import com.bumptech.glide.load.AbstractC3619n;
import com.bumptech.glide.load.C3612i;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.EnumC3569b;
import com.bumptech.glide.load.p279o.AbstractC3700j;
import com.bumptech.glide.load.p285q.p286d.AbstractC3861m;
import com.bumptech.glide.load.p285q.p286d.C3837c0;
import com.bumptech.glide.load.p285q.p286d.C3852i;
import com.bumptech.glide.load.p285q.p286d.C3853j;
import com.bumptech.glide.load.p285q.p286d.C3854k;
import com.bumptech.glide.load.p285q.p286d.C3869n;
import com.bumptech.glide.load.p285q.p286d.C3874p;
import com.bumptech.glide.load.p285q.p286d.C3876r;
import com.bumptech.glide.load.p285q.p290h.C3904c;
import com.bumptech.glide.load.p285q.p290h.C3908f;
import com.bumptech.glide.load.p285q.p290h.C3915i;
import com.bumptech.glide.p296r.AbstractC3979a;
import com.bumptech.glide.p299s.C4013c;
import com.bumptech.glide.p300t.C4018b;
import com.bumptech.glide.p300t.C4029j;
import com.bumptech.glide.p300t.C4030k;
import com.p385uc.crashsdk.export.LogType;
import java.util.Map;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.bumptech.glide.r.a */
/* loaded from: classes.dex */
public abstract class AbstractC3979a<T extends AbstractC3979a<T>> implements Cloneable {

    /* renamed from: a */
    private int f15021a;

    /* renamed from: e */
    private Drawable f15025e;

    /* renamed from: f */
    private int f15026f;

    /* renamed from: g */
    private Drawable f15027g;

    /* renamed from: h */
    private int f15028h;

    /* renamed from: m */
    private boolean f15033m;

    /* renamed from: o */
    private Drawable f15035o;

    /* renamed from: p */
    private int f15036p;

    /* renamed from: t */
    private boolean f15040t;

    /* renamed from: u */
    private Resources.Theme f15041u;

    /* renamed from: v */
    private boolean f15042v;

    /* renamed from: w */
    private boolean f15043w;

    /* renamed from: x */
    private boolean f15044x;

    /* renamed from: z */
    private boolean f15046z;

    /* renamed from: b */
    private float f15022b = 1.0f;

    /* renamed from: c */
    private AbstractC3700j f15023c = AbstractC3700j.f14463e;

    /* renamed from: d */
    private EnumC3521h f15024d = EnumC3521h.NORMAL;

    /* renamed from: i */
    private boolean f15029i = true;

    /* renamed from: j */
    private int f15030j = -1;

    /* renamed from: k */
    private int f15031k = -1;

    /* renamed from: l */
    private AbstractC3610g f15032l = C4013c.m13907b();

    /* renamed from: n */
    private boolean f15034n = true;

    /* renamed from: q */
    private C3615j f15037q = new C3615j();

    /* renamed from: r */
    private Map<Class<?>, AbstractC3619n<?>> f15038r = new C4018b();

    /* renamed from: s */
    private Class<?> f15039s = Object.class;

    /* renamed from: y */
    private boolean f15045y = true;

    /* renamed from: K */
    private boolean m14028K(int i) {
        return m14027L(this.f15021a, i);
    }

    /* renamed from: L */
    private static boolean m14027L(int i, int i2) {
        return (i & i2) != 0;
    }

    /* renamed from: Z */
    private T m14022Z(AbstractC3861m abstractC3861m, AbstractC3619n<Bitmap> abstractC3619n) {
        return m14020e0(abstractC3861m, abstractC3619n, false);
    }

    /* renamed from: e0 */
    private T m14020e0(AbstractC3861m abstractC3861m, AbstractC3619n<Bitmap> abstractC3619n, boolean z) {
        T m14015n0 = z ? m14015n0(abstractC3861m, abstractC3619n) : m14021a0(abstractC3861m, abstractC3619n);
        m14015n0.f15045y = true;
        return m14015n0;
    }

    /* renamed from: f0 */
    private T m14019f0() {
        return this;
    }

    /* renamed from: A */
    public final AbstractC3610g m14038A() {
        return this.f15032l;
    }

    /* renamed from: B */
    public final float m14037B() {
        return this.f15022b;
    }

    /* renamed from: C */
    public final Resources.Theme m14036C() {
        return this.f15041u;
    }

    /* renamed from: D */
    public final Map<Class<?>, AbstractC3619n<?>> m14035D() {
        return this.f15038r;
    }

    /* renamed from: E */
    public final boolean m14034E() {
        return this.f15046z;
    }

    /* renamed from: F */
    public final boolean m14033F() {
        return this.f15043w;
    }

    /* renamed from: G */
    public final boolean m14032G() {
        return this.f15042v;
    }

    /* renamed from: H */
    public final boolean m14031H() {
        return this.f15029i;
    }

    /* renamed from: I */
    public final boolean m14030I() {
        return m14028K(8);
    }

    /* renamed from: J */
    public boolean m14029J() {
        return this.f15045y;
    }

    /* renamed from: M */
    public final boolean m14026M() {
        return this.f15034n;
    }

    /* renamed from: N */
    public final boolean m14025N() {
        return this.f15033m;
    }

    /* renamed from: O */
    public final boolean m14024O() {
        return m14028K(IjkMediaMeta.FF_PROFILE_H264_INTRA);
    }

    /* renamed from: P */
    public final boolean m14023P() {
        return C4030k.m13851t(this.f15031k, this.f15030j);
    }

    /* renamed from: Q */
    public T mo8446Q() {
        this.f15040t = true;
        return m14019f0();
    }

    /* renamed from: R */
    public T mo8425R() {
        return m14021a0(AbstractC3861m.f14751e, new C3852i());
    }

    /* renamed from: X */
    public T mo8418X() {
        return m14022Z(AbstractC3861m.f14750d, new C3853j());
    }

    /* renamed from: Y */
    public T mo8416Y() {
        return m14022Z(AbstractC3861m.f14749c, new C3876r());
    }

    /* renamed from: a */
    public T mo8413a(AbstractC3979a<?> abstractC3979a) {
        if (this.f15042v) {
            return (T) clone().mo8413a(abstractC3979a);
        }
        if (m14027L(abstractC3979a.f15021a, 2)) {
            this.f15022b = abstractC3979a.f15022b;
        }
        if (m14027L(abstractC3979a.f15021a, 262144)) {
            this.f15043w = abstractC3979a.f15043w;
        }
        if (m14027L(abstractC3979a.f15021a, LogType.ANR)) {
            this.f15046z = abstractC3979a.f15046z;
        }
        if (m14027L(abstractC3979a.f15021a, 4)) {
            this.f15023c = abstractC3979a.f15023c;
        }
        if (m14027L(abstractC3979a.f15021a, 8)) {
            this.f15024d = abstractC3979a.f15024d;
        }
        if (m14027L(abstractC3979a.f15021a, 16)) {
            this.f15025e = abstractC3979a.f15025e;
            this.f15026f = 0;
            this.f15021a &= -33;
        }
        if (m14027L(abstractC3979a.f15021a, 32)) {
            this.f15026f = abstractC3979a.f15026f;
            this.f15025e = null;
            this.f15021a &= -17;
        }
        if (m14027L(abstractC3979a.f15021a, 64)) {
            this.f15027g = abstractC3979a.f15027g;
            this.f15028h = 0;
            this.f15021a &= -129;
        }
        if (m14027L(abstractC3979a.f15021a, 128)) {
            this.f15028h = abstractC3979a.f15028h;
            this.f15027g = null;
            this.f15021a &= -65;
        }
        if (m14027L(abstractC3979a.f15021a, LogType.UNEXP)) {
            this.f15029i = abstractC3979a.f15029i;
        }
        if (m14027L(abstractC3979a.f15021a, IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED)) {
            this.f15031k = abstractC3979a.f15031k;
            this.f15030j = abstractC3979a.f15030j;
        }
        if (m14027L(abstractC3979a.f15021a, 1024)) {
            this.f15032l = abstractC3979a.f15032l;
        }
        if (m14027L(abstractC3979a.f15021a, 4096)) {
            this.f15039s = abstractC3979a.f15039s;
        }
        if (m14027L(abstractC3979a.f15021a, 8192)) {
            this.f15035o = abstractC3979a.f15035o;
            this.f15036p = 0;
            this.f15021a &= -16385;
        }
        if (m14027L(abstractC3979a.f15021a, 16384)) {
            this.f15036p = abstractC3979a.f15036p;
            this.f15035o = null;
            this.f15021a &= -8193;
        }
        if (m14027L(abstractC3979a.f15021a, 32768)) {
            this.f15041u = abstractC3979a.f15041u;
        }
        if (m14027L(abstractC3979a.f15021a, BufferedRandomAccessFile.BuffSz_)) {
            this.f15034n = abstractC3979a.f15034n;
        }
        if (m14027L(abstractC3979a.f15021a, 131072)) {
            this.f15033m = abstractC3979a.f15033m;
        }
        if (m14027L(abstractC3979a.f15021a, IjkMediaMeta.FF_PROFILE_H264_INTRA)) {
            this.f15038r.putAll(abstractC3979a.f15038r);
            this.f15045y = abstractC3979a.f15045y;
        }
        if (m14027L(abstractC3979a.f15021a, 524288)) {
            this.f15044x = abstractC3979a.f15044x;
        }
        if (!this.f15034n) {
            this.f15038r.clear();
            int i = this.f15021a & (-2049);
            this.f15021a = i;
            this.f15033m = false;
            this.f15021a = i & (-131073);
            this.f15045y = true;
        }
        this.f15021a |= abstractC3979a.f15021a;
        this.f15037q.m14836c(abstractC3979a.f15037q);
        return m14018g0();
    }

    /* renamed from: a0 */
    final T m14021a0(AbstractC3861m abstractC3861m, AbstractC3619n<Bitmap> abstractC3619n) {
        if (this.f15042v) {
            return (T) clone().m14021a0(abstractC3861m, abstractC3619n);
        }
        mo8394i(abstractC3861m);
        return m14016m0(abstractC3619n, false);
    }

    /* renamed from: b */
    public T mo8444b() {
        if (!this.f15040t || this.f15042v) {
            this.f15042v = true;
            return mo8446Q();
        }
        throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
    }

    /* renamed from: b0 */
    public T mo8411b0(int i, int i2) {
        if (this.f15042v) {
            return (T) clone().mo8411b0(i, i2);
        }
        this.f15031k = i;
        this.f15030j = i2;
        this.f15021a |= IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
        return m14018g0();
    }

    /* renamed from: c */
    public T mo8409c() {
        return m14015n0(AbstractC3861m.f14751e, new C3852i());
    }

    /* renamed from: c0 */
    public T mo8408c0(int i) {
        if (this.f15042v) {
            return (T) clone().mo8408c0(i);
        }
        this.f15028h = i;
        int i2 = this.f15021a | 128;
        this.f15021a = i2;
        this.f15027g = null;
        this.f15021a = i2 & (-65);
        return m14018g0();
    }

    /* renamed from: d */
    public T mo8406d() {
        return m14015n0(AbstractC3861m.f14750d, new C3854k());
    }

    /* renamed from: d0 */
    public T mo8405d0(EnumC3521h enumC3521h) {
        if (this.f15042v) {
            return (T) clone().mo8405d0(enumC3521h);
        }
        this.f15024d = (EnumC3521h) C4029j.m13872d(enumC3521h);
        this.f15021a |= 8;
        return m14018g0();
    }

    @Override // 
    /* renamed from: e */
    public T clone() {
        try {
            T t = (T) super.clone();
            C3615j c3615j = new C3615j();
            t.f15037q = c3615j;
            c3615j.m14836c(this.f15037q);
            C4018b c4018b = new C4018b();
            t.f15038r = c4018b;
            c4018b.putAll(this.f15038r);
            t.f15040t = false;
            t.f15042v = false;
            return t;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof AbstractC3979a) {
            AbstractC3979a abstractC3979a = (AbstractC3979a) obj;
            return Float.compare(abstractC3979a.f15022b, this.f15022b) == 0 && this.f15026f == abstractC3979a.f15026f && C4030k.m13867d(this.f15025e, abstractC3979a.f15025e) && this.f15028h == abstractC3979a.f15028h && C4030k.m13867d(this.f15027g, abstractC3979a.f15027g) && this.f15036p == abstractC3979a.f15036p && C4030k.m13867d(this.f15035o, abstractC3979a.f15035o) && this.f15029i == abstractC3979a.f15029i && this.f15030j == abstractC3979a.f15030j && this.f15031k == abstractC3979a.f15031k && this.f15033m == abstractC3979a.f15033m && this.f15034n == abstractC3979a.f15034n && this.f15043w == abstractC3979a.f15043w && this.f15044x == abstractC3979a.f15044x && this.f15023c.equals(abstractC3979a.f15023c) && this.f15024d == abstractC3979a.f15024d && this.f15037q.equals(abstractC3979a.f15037q) && this.f15038r.equals(abstractC3979a.f15038r) && this.f15039s.equals(abstractC3979a.f15039s) && C4030k.m13867d(this.f15032l, abstractC3979a.f15032l) && C4030k.m13867d(this.f15041u, abstractC3979a.f15041u);
        }
        return false;
    }

    /* renamed from: f */
    public T mo8401f(Class<?> cls) {
        if (this.f15042v) {
            return (T) clone().mo8401f(cls);
        }
        this.f15039s = (Class) C4029j.m13872d(cls);
        this.f15021a |= 4096;
        return m14018g0();
    }

    /* renamed from: g */
    public T mo8399g(AbstractC3700j abstractC3700j) {
        if (this.f15042v) {
            return (T) clone().mo8399g(abstractC3700j);
        }
        this.f15023c = (AbstractC3700j) C4029j.m13872d(abstractC3700j);
        this.f15021a |= 4;
        return m14018g0();
    }

    /* renamed from: g0 */
    public final T m14018g0() {
        if (!this.f15040t) {
            return m14019f0();
        }
        throw new IllegalStateException("You cannot modify locked T, consider clone()");
    }

    /* renamed from: h */
    public T mo8397h() {
        return mo8396h0(C3915i.f14861b, Boolean.TRUE);
    }

    /* renamed from: h0 */
    public <Y> T mo8396h0(C3612i<Y> c3612i, Y y) {
        if (this.f15042v) {
            return (T) clone().mo8396h0(c3612i, y);
        }
        C4029j.m13872d(c3612i);
        C4029j.m13872d(y);
        this.f15037q.m14835d(c3612i, y);
        return m14018g0();
    }

    public int hashCode() {
        return C4030k.m13856o(this.f15041u, C4030k.m13856o(this.f15032l, C4030k.m13856o(this.f15039s, C4030k.m13856o(this.f15038r, C4030k.m13856o(this.f15037q, C4030k.m13856o(this.f15024d, C4030k.m13856o(this.f15023c, C4030k.m13855p(this.f15044x, C4030k.m13855p(this.f15043w, C4030k.m13855p(this.f15034n, C4030k.m13855p(this.f15033m, C4030k.m13857n(this.f15031k, C4030k.m13857n(this.f15030j, C4030k.m13855p(this.f15029i, C4030k.m13856o(this.f15035o, C4030k.m13857n(this.f15036p, C4030k.m13856o(this.f15027g, C4030k.m13857n(this.f15028h, C4030k.m13856o(this.f15025e, C4030k.m13857n(this.f15026f, C4030k.m13859l(this.f15022b)))))))))))))))))))));
    }

    /* renamed from: i */
    public T mo8394i(AbstractC3861m abstractC3861m) {
        return mo8396h0(AbstractC3861m.f14754h, C4029j.m13872d(abstractC3861m));
    }

    /* renamed from: i0 */
    public T mo8393i0(AbstractC3610g abstractC3610g) {
        if (this.f15042v) {
            return (T) clone().mo8393i0(abstractC3610g);
        }
        this.f15032l = (AbstractC3610g) C4029j.m13872d(abstractC3610g);
        this.f15021a |= 1024;
        return m14018g0();
    }

    /* renamed from: j */
    public T mo8391j(int i) {
        if (this.f15042v) {
            return (T) clone().mo8391j(i);
        }
        this.f15026f = i;
        int i2 = this.f15021a | 32;
        this.f15021a = i2;
        this.f15025e = null;
        this.f15021a = i2 & (-17);
        return m14018g0();
    }

    /* renamed from: j0 */
    public T mo8390j0(float f) {
        if (this.f15042v) {
            return (T) clone().mo8390j0(f);
        }
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.f15022b = f;
        this.f15021a |= 2;
        return m14018g0();
    }

    /* renamed from: k */
    public T mo8443k(EnumC3569b enumC3569b) {
        C4029j.m13872d(enumC3569b);
        return (T) mo8396h0(C3869n.f14756a, enumC3569b).mo8396h0(C3915i.f14860a, enumC3569b);
    }

    /* renamed from: k0 */
    public T mo8388k0(boolean z) {
        if (this.f15042v) {
            return (T) clone().mo8388k0(true);
        }
        this.f15029i = !z;
        this.f15021a |= LogType.UNEXP;
        return m14018g0();
    }

    /* renamed from: l */
    public T mo8442l(long j) {
        return mo8396h0(C3837c0.f14724a, Long.valueOf(j));
    }

    /* renamed from: l0 */
    public T mo8386l0(AbstractC3619n<Bitmap> abstractC3619n) {
        return m14016m0(abstractC3619n, true);
    }

    /* renamed from: m */
    public final AbstractC3700j m14017m() {
        return this.f15023c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m0 */
    T m14016m0(AbstractC3619n<Bitmap> abstractC3619n, boolean z) {
        if (this.f15042v) {
            return (T) clone().m14016m0(abstractC3619n, z);
        }
        C3874p c3874p = new C3874p(abstractC3619n, z);
        m14013o0(Bitmap.class, abstractC3619n, z);
        m14013o0(Drawable.class, c3874p, z);
        m14013o0(BitmapDrawable.class, c3874p.m14368b(), z);
        m14013o0(C3904c.class, new C3908f(abstractC3619n), z);
        return m14018g0();
    }

    /* renamed from: n0 */
    final T m14015n0(AbstractC3861m abstractC3861m, AbstractC3619n<Bitmap> abstractC3619n) {
        if (this.f15042v) {
            return (T) clone().m14015n0(abstractC3861m, abstractC3619n);
        }
        mo8394i(abstractC3861m);
        return mo8386l0(abstractC3619n);
    }

    /* renamed from: o */
    public final int m14014o() {
        return this.f15026f;
    }

    /* renamed from: o0 */
    <Y> T m14013o0(Class<Y> cls, AbstractC3619n<Y> abstractC3619n, boolean z) {
        if (this.f15042v) {
            return (T) clone().m14013o0(cls, abstractC3619n, z);
        }
        C4029j.m13872d(cls);
        C4029j.m13872d(abstractC3619n);
        this.f15038r.put(cls, abstractC3619n);
        int i = this.f15021a | IjkMediaMeta.FF_PROFILE_H264_INTRA;
        this.f15021a = i;
        this.f15034n = true;
        int i2 = i | BufferedRandomAccessFile.BuffSz_;
        this.f15021a = i2;
        this.f15045y = false;
        if (z) {
            this.f15021a = i2 | 131072;
            this.f15033m = true;
        }
        return m14018g0();
    }

    /* renamed from: p */
    public final Drawable m14012p() {
        return this.f15025e;
    }

    /* renamed from: p0 */
    public T mo8381p0(boolean z) {
        if (this.f15042v) {
            return (T) clone().mo8381p0(z);
        }
        this.f15046z = z;
        this.f15021a |= LogType.ANR;
        return m14018g0();
    }

    /* renamed from: q */
    public final Drawable m14011q() {
        return this.f15035o;
    }

    /* renamed from: r */
    public final int m14010r() {
        return this.f15036p;
    }

    /* renamed from: s */
    public final boolean m14009s() {
        return this.f15044x;
    }

    /* renamed from: t */
    public final C3615j m14008t() {
        return this.f15037q;
    }

    /* renamed from: u */
    public final int m14007u() {
        return this.f15030j;
    }

    /* renamed from: v */
    public final int m14006v() {
        return this.f15031k;
    }

    /* renamed from: w */
    public final Drawable m14005w() {
        return this.f15027g;
    }

    /* renamed from: x */
    public final int m14004x() {
        return this.f15028h;
    }

    /* renamed from: y */
    public final EnumC3521h m14003y() {
        return this.f15024d;
    }

    /* renamed from: z */
    public final Class<?> m14002z() {
        return this.f15039s;
    }
}
