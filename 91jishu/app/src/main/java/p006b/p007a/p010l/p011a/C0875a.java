package p006b.p007a.p010l.p011a;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.StateSet;
import androidx.appcompat.widget.C0286x;
import androidx.core.content.p005d.C0484g;
import androidx.core.graphics.drawable.AbstractC0486b;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p006b.p007a.p010l.p011a.C0883b;
import p006b.p007a.p010l.p011a.C0888d;
import p006b.p007a.p012m.C0891b;
import p006b.p020d.C0931d;
import p006b.p020d.C0940h;
import p006b.p059r.p060a.p061a.C1344c;
import p006b.p059r.p060a.p061a.C1354i;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

@SuppressLint({"RestrictedAPI"})
/* renamed from: b.a.l.a.a */
/* loaded from: classes.dex */
public class C0875a extends C0888d implements AbstractC0486b {

    /* renamed from: o */
    private static final String f4679o = C0875a.class.getSimpleName();

    /* renamed from: p */
    private C0878c f4680p;

    /* renamed from: q */
    private AbstractC0882g f4681q;

    /* renamed from: r */
    private int f4682r;

    /* renamed from: s */
    private int f4683s;

    /* renamed from: t */
    private boolean f4684t;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.a.l.a.a$b */
    /* loaded from: classes.dex */
    public static class C0877b extends AbstractC0882g {

        /* renamed from: a */
        private final Animatable f4685a;

        C0877b(Animatable animatable) {
            super();
            this.f4685a = animatable;
        }

        @Override // p006b.p007a.p010l.p011a.C0875a.AbstractC0882g
        /* renamed from: c */
        public void mo22715c() {
            this.f4685a.start();
        }

        @Override // p006b.p007a.p010l.p011a.C0875a.AbstractC0882g
        /* renamed from: d */
        public void mo22714d() {
            this.f4685a.stop();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.a.l.a.a$c */
    /* loaded from: classes.dex */
    public static class C0878c extends C0888d.C0889a {

        /* renamed from: K */
        C0931d<Long> f4686K;

        /* renamed from: L */
        C0940h<Integer> f4687L;

        C0878c(C0878c c0878c, C0875a c0875a, Resources resources) {
            super(c0878c, c0875a, resources);
            C0940h<Integer> c0940h;
            if (c0878c != null) {
                this.f4686K = c0878c.f4686K;
                c0940h = c0878c.f4687L;
            } else {
                this.f4686K = new C0931d<>();
                c0940h = new C0940h<>();
            }
            this.f4687L = c0940h;
        }

        /* renamed from: D */
        private static long m22725D(int i, int i2) {
            return i2 | (i << 32);
        }

        /* renamed from: B */
        int m22727B(int[] iArr, Drawable drawable, int i) {
            int m22672z = super.m22672z(iArr, drawable);
            this.f4687L.m22517j(m22672z, Integer.valueOf(i));
            return m22672z;
        }

        /* renamed from: C */
        int m22726C(int i, int i2, Drawable drawable, boolean z) {
            int m22704a = super.m22704a(drawable);
            long m22725D = m22725D(i, i2);
            long j = z ? IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT : 0L;
            long j2 = m22704a;
            this.f4686K.m22576a(m22725D, Long.valueOf(j2 | j));
            if (z) {
                this.f4686K.m22576a(m22725D(i2, i), Long.valueOf(IjkMediaMeta.AV_CH_WIDE_RIGHT | j2 | j));
            }
            return m22704a;
        }

        /* renamed from: E */
        int m22724E(int i) {
            if (i < 0) {
                return 0;
            }
            return this.f4687L.m22521f(i, 0).intValue();
        }

        /* renamed from: F */
        int m22723F(int[] iArr) {
            int m22675A = super.m22675A(iArr);
            return m22675A >= 0 ? m22675A : super.m22675A(StateSet.WILD_CARD);
        }

        /* renamed from: G */
        int m22722G(int i, int i2) {
            return (int) this.f4686K.m22571f(m22725D(i, i2), -1L).longValue();
        }

        /* renamed from: H */
        boolean m22721H(int i, int i2) {
            return (this.f4686K.m22571f(m22725D(i, i2), -1L).longValue() & IjkMediaMeta.AV_CH_WIDE_RIGHT) != 0;
        }

        /* renamed from: I */
        boolean m22720I(int i, int i2) {
            return (this.f4686K.m22571f(m22725D(i, i2), -1L).longValue() & IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT) != 0;
        }

        @Override // p006b.p007a.p010l.p011a.C0888d.C0889a, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new C0875a(this, null);
        }

        @Override // p006b.p007a.p010l.p011a.C0888d.C0889a, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new C0875a(this, resources);
        }

        @Override // p006b.p007a.p010l.p011a.C0888d.C0889a, p006b.p007a.p010l.p011a.C0883b.AbstractC0886c
        /* renamed from: r */
        void mo22673r() {
            this.f4686K = this.f4686K.clone();
            this.f4687L = this.f4687L.clone();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.a.l.a.a$d */
    /* loaded from: classes.dex */
    public static class C0879d extends AbstractC0882g {

        /* renamed from: a */
        private final C1344c f4688a;

        C0879d(C1344c c1344c) {
            super();
            this.f4688a = c1344c;
        }

        @Override // p006b.p007a.p010l.p011a.C0875a.AbstractC0882g
        /* renamed from: c */
        public void mo22715c() {
            this.f4688a.start();
        }

        @Override // p006b.p007a.p010l.p011a.C0875a.AbstractC0882g
        /* renamed from: d */
        public void mo22714d() {
            this.f4688a.stop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.a.l.a.a$e */
    /* loaded from: classes.dex */
    public static class C0880e extends AbstractC0882g {

        /* renamed from: a */
        private final ObjectAnimator f4689a;

        /* renamed from: b */
        private final boolean f4690b;

        C0880e(AnimationDrawable animationDrawable, boolean z, boolean z2) {
            super();
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i = z ? numberOfFrames - 1 : 0;
            int i2 = z ? 0 : numberOfFrames - 1;
            C0881f c0881f = new C0881f(animationDrawable, z);
            ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i, i2);
            if (Build.VERSION.SDK_INT >= 18) {
                ofInt.setAutoCancel(true);
            }
            ofInt.setDuration(c0881f.m22719a());
            ofInt.setInterpolator(c0881f);
            this.f4690b = z2;
            this.f4689a = ofInt;
        }

        @Override // p006b.p007a.p010l.p011a.C0875a.AbstractC0882g
        /* renamed from: a */
        public boolean mo22717a() {
            return this.f4690b;
        }

        @Override // p006b.p007a.p010l.p011a.C0875a.AbstractC0882g
        /* renamed from: b */
        public void mo22716b() {
            this.f4689a.reverse();
        }

        @Override // p006b.p007a.p010l.p011a.C0875a.AbstractC0882g
        /* renamed from: c */
        public void mo22715c() {
            this.f4689a.start();
        }

        @Override // p006b.p007a.p010l.p011a.C0875a.AbstractC0882g
        /* renamed from: d */
        public void mo22714d() {
            this.f4689a.cancel();
        }
    }

    /* renamed from: b.a.l.a.a$f */
    /* loaded from: classes.dex */
    private static class C0881f implements TimeInterpolator {

        /* renamed from: a */
        private int[] f4691a;

        /* renamed from: b */
        private int f4692b;

        /* renamed from: c */
        private int f4693c;

        C0881f(AnimationDrawable animationDrawable, boolean z) {
            m22718b(animationDrawable, z);
        }

        /* renamed from: a */
        int m22719a() {
            return this.f4693c;
        }

        /* renamed from: b */
        int m22718b(AnimationDrawable animationDrawable, boolean z) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.f4692b = numberOfFrames;
            int[] iArr = this.f4691a;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.f4691a = new int[numberOfFrames];
            }
            int[] iArr2 = this.f4691a;
            int i = 0;
            for (int i2 = 0; i2 < numberOfFrames; i2++) {
                int duration = animationDrawable.getDuration(z ? (numberOfFrames - i2) - 1 : i2);
                iArr2[i2] = duration;
                i += duration;
            }
            this.f4693c = i;
            return i;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            int i = (int) ((f * this.f4693c) + 0.5f);
            int i2 = this.f4692b;
            int[] iArr = this.f4691a;
            int i3 = 0;
            while (i3 < i2 && i >= iArr[i3]) {
                i -= iArr[i3];
                i3++;
            }
            return (i3 / i2) + (i3 < i2 ? i / this.f4693c : 0.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.a.l.a.a$g */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0882g {
        private AbstractC0882g() {
        }

        /* renamed from: a */
        public boolean mo22717a() {
            return false;
        }

        /* renamed from: b */
        public void mo22716b() {
        }

        /* renamed from: c */
        public abstract void mo22715c();

        /* renamed from: d */
        public abstract void mo22714d();
    }

    public C0875a() {
        this(null, null);
    }

    C0875a(C0878c c0878c, Resources resources) {
        super(null);
        this.f4682r = -1;
        this.f4683s = -1;
        mo22678h(new C0878c(c0878c, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }

    /* renamed from: m */
    public static C0875a m22735m(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        String name = xmlPullParser.getName();
        if (name.equals("animated-selector")) {
            C0875a c0875a = new C0875a();
            c0875a.m22734n(context, resources, xmlPullParser, attributeSet, theme);
            return c0875a;
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid animated-selector tag " + name);
    }

    /* renamed from: o */
    private void m22733o(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next != 1) {
                int depth2 = xmlPullParser.getDepth();
                if (depth2 < depth && next == 3) {
                    return;
                }
                if (next == 2 && depth2 <= depth) {
                    if (xmlPullParser.getName().equals("item")) {
                        m22731q(context, resources, xmlPullParser, attributeSet, theme);
                    } else if (xmlPullParser.getName().equals("transition")) {
                        m22730r(context, resources, xmlPullParser, attributeSet, theme);
                    }
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: p */
    private void m22732p() {
        onStateChange(getState());
    }

    /* renamed from: q */
    private int m22731q(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int next;
        TypedArray m24572k = C0484g.m24572k(resources, theme, attributeSet, C0891b.f4755h);
        int resourceId = m24572k.getResourceId(C0891b.f4756i, 0);
        int resourceId2 = m24572k.getResourceId(C0891b.f4757j, -1);
        Drawable m25469j = resourceId2 > 0 ? C0286x.m25471h().m25469j(context, resourceId2) : null;
        m24572k.recycle();
        int[] m22676k = m22676k(attributeSet);
        if (m25469j == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
            m25469j = xmlPullParser.getName().equals("vector") ? C1354i.m20904c(resources, xmlPullParser, attributeSet, theme) : Build.VERSION.SDK_INT >= 21 ? Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme) : Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet);
        }
        if (m25469j != null) {
            return this.f4680p.m22727B(m22676k, m25469j, resourceId);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
    }

    /* renamed from: r */
    private int m22730r(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int next;
        TypedArray m24572k = C0484g.m24572k(resources, theme, attributeSet, C0891b.f4758k);
        int resourceId = m24572k.getResourceId(C0891b.f4761n, -1);
        int resourceId2 = m24572k.getResourceId(C0891b.f4760m, -1);
        int resourceId3 = m24572k.getResourceId(C0891b.f4759l, -1);
        Drawable m25469j = resourceId3 > 0 ? C0286x.m25471h().m25469j(context, resourceId3) : null;
        boolean z = m24572k.getBoolean(C0891b.f4762o, false);
        m24572k.recycle();
        if (m25469j == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
            m25469j = xmlPullParser.getName().equals("animated-vector") ? C1344c.m20937a(context, resources, xmlPullParser, attributeSet, theme) : Build.VERSION.SDK_INT >= 21 ? Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme) : Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet);
        }
        if (m25469j == null) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
        } else if (resourceId != -1 && resourceId2 != -1) {
            return this.f4680p.m22726C(resourceId, resourceId2, m25469j, z);
        } else {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires 'fromId' & 'toId' attributes");
        }
    }

    /* renamed from: s */
    private boolean m22729s(int i) {
        int m22712c;
        int m22722G;
        AbstractC0882g c0877b;
        AbstractC0882g abstractC0882g = this.f4681q;
        if (abstractC0882g == null) {
            m22712c = m22712c();
        } else if (i == this.f4682r) {
            return true;
        } else {
            if (i == this.f4683s && abstractC0882g.mo22717a()) {
                abstractC0882g.mo22716b();
                this.f4682r = this.f4683s;
                this.f4683s = i;
                return true;
            }
            m22712c = this.f4682r;
            abstractC0882g.mo22714d();
        }
        this.f4681q = null;
        this.f4683s = -1;
        this.f4682r = -1;
        C0878c c0878c = this.f4680p;
        int m22724E = c0878c.m22724E(m22712c);
        int m22724E2 = c0878c.m22724E(i);
        if (m22724E2 == 0 || m22724E == 0 || (m22722G = c0878c.m22722G(m22724E, m22724E2)) < 0) {
            return false;
        }
        boolean m22720I = c0878c.m22720I(m22724E, m22724E2);
        m22708g(m22722G);
        Drawable current = getCurrent();
        if (current instanceof AnimationDrawable) {
            c0877b = new C0880e((AnimationDrawable) current, c0878c.m22721H(m22724E, m22724E2), m22720I);
        } else if (!(current instanceof C1344c)) {
            if (current instanceof Animatable) {
                c0877b = new C0877b((Animatable) current);
            }
            return false;
        } else {
            c0877b = new C0879d((C1344c) current);
        }
        c0877b.mo22715c();
        this.f4681q = c0877b;
        this.f4683s = m22712c;
        this.f4682r = i;
        return true;
    }

    /* renamed from: t */
    private void m22728t(TypedArray typedArray) {
        C0878c c0878c = this.f4680p;
        if (Build.VERSION.SDK_INT >= 21) {
            c0878c.f4720d |= typedArray.getChangingConfigurations();
        }
        c0878c.m22683x(typedArray.getBoolean(C0891b.f4751d, c0878c.f4725i));
        c0878c.m22687t(typedArray.getBoolean(C0891b.f4752e, c0878c.f4728l));
        c0878c.m22686u(typedArray.getInt(C0891b.f4753f, c0878c.f4708A));
        c0878c.m22685v(typedArray.getInt(C0891b.f4754g, c0878c.f4709B));
        setDither(typedArray.getBoolean(C0891b.f4749b, c0878c.f4740x));
    }

    @Override // p006b.p007a.p010l.p011a.C0888d, p006b.p007a.p010l.p011a.C0883b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // p006b.p007a.p010l.p011a.C0883b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean canApplyTheme() {
        return super.canApplyTheme();
    }

    @Override // p006b.p007a.p010l.p011a.C0883b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void draw(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // p006b.p007a.p010l.p011a.C0883b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // p006b.p007a.p010l.p011a.C0883b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getChangingConfigurations() {
        return super.getChangingConfigurations();
    }

    @Override // p006b.p007a.p010l.p011a.C0883b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // p006b.p007a.p010l.p011a.C0883b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void getHotspotBounds(Rect rect) {
        super.getHotspotBounds(rect);
    }

    @Override // p006b.p007a.p010l.p011a.C0883b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getIntrinsicHeight() {
        return super.getIntrinsicHeight();
    }

    @Override // p006b.p007a.p010l.p011a.C0883b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getIntrinsicWidth() {
        return super.getIntrinsicWidth();
    }

    @Override // p006b.p007a.p010l.p011a.C0883b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // p006b.p007a.p010l.p011a.C0883b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // p006b.p007a.p010l.p011a.C0883b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // p006b.p007a.p010l.p011a.C0883b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void getOutline(Outline outline) {
        super.getOutline(outline);
    }

    @Override // p006b.p007a.p010l.p011a.C0883b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p006b.p007a.p010l.p011a.C0888d, p006b.p007a.p010l.p011a.C0883b
    /* renamed from: h */
    public void mo22678h(C0883b.AbstractC0886c abstractC0886c) {
        super.mo22678h(abstractC0886c);
        if (abstractC0886c instanceof C0878c) {
            this.f4680p = (C0878c) abstractC0886c;
        }
    }

    @Override // p006b.p007a.p010l.p011a.C0883b, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void invalidateDrawable(Drawable drawable) {
        super.invalidateDrawable(drawable);
    }

    @Override // p006b.p007a.p010l.p011a.C0883b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean isAutoMirrored() {
        return super.isAutoMirrored();
    }

    @Override // p006b.p007a.p010l.p011a.C0888d, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // p006b.p007a.p010l.p011a.C0883b, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        AbstractC0882g abstractC0882g = this.f4681q;
        if (abstractC0882g != null) {
            abstractC0882g.mo22714d();
            this.f4681q = null;
            m22708g(this.f4682r);
            this.f4682r = -1;
            this.f4683s = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p006b.p007a.p010l.p011a.C0888d
    /* renamed from: l */
    public C0878c mo22677j() {
        return new C0878c(this.f4680p, this, null);
    }

    @Override // p006b.p007a.p010l.p011a.C0888d, p006b.p007a.p010l.p011a.C0883b, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f4684t && super.mutate() == this) {
            this.f4680p.mo22673r();
            this.f4684t = true;
        }
        return this;
    }

    /* renamed from: n */
    public void m22734n(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        TypedArray m24572k = C0484g.m24572k(resources, theme, attributeSet, C0891b.f4748a);
        setVisible(m24572k.getBoolean(C0891b.f4750c, true), true);
        m22728t(m24572k);
        m22707i(resources);
        m24572k.recycle();
        m22733o(context, resources, xmlPullParser, attributeSet, theme);
        m22732p();
    }

    @Override // p006b.p007a.p010l.p011a.C0883b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean onLayoutDirectionChanged(int i) {
        return super.onLayoutDirectionChanged(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p006b.p007a.p010l.p011a.C0888d, p006b.p007a.p010l.p011a.C0883b, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        int m22723F = this.f4680p.m22723F(iArr);
        boolean z = m22723F != m22712c() && (m22729s(m22723F) || m22708g(m22723F));
        Drawable current = getCurrent();
        return current != null ? z | current.setState(iArr) : z;
    }

    @Override // p006b.p007a.p010l.p011a.C0883b, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        super.scheduleDrawable(drawable, runnable, j);
    }

    @Override // p006b.p007a.p010l.p011a.C0883b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i) {
        super.setAlpha(i);
    }

    @Override // p006b.p007a.p010l.p011a.C0883b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAutoMirrored(boolean z) {
        super.setAutoMirrored(z);
    }

    @Override // p006b.p007a.p010l.p011a.C0883b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // p006b.p007a.p010l.p011a.C0883b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setDither(boolean z) {
        super.setDither(z);
    }

    @Override // p006b.p007a.p010l.p011a.C0883b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
        super.setHotspot(f, f2);
    }

    @Override // p006b.p007a.p010l.p011a.C0883b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // p006b.p007a.p010l.p011a.C0883b, android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public /* bridge */ /* synthetic */ void setTintList(ColorStateList colorStateList) {
        super.setTintList(colorStateList);
    }

    @Override // p006b.p007a.p010l.p011a.C0883b, android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public /* bridge */ /* synthetic */ void setTintMode(PorterDuff.Mode mode) {
        super.setTintMode(mode);
    }

    @Override // p006b.p007a.p010l.p011a.C0883b, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        AbstractC0882g abstractC0882g = this.f4681q;
        if (abstractC0882g != null && (visible || z2)) {
            if (z) {
                abstractC0882g.mo22715c();
            } else {
                jumpToCurrentState();
            }
        }
        return visible;
    }

    @Override // p006b.p007a.p010l.p011a.C0883b, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        super.unscheduleDrawable(drawable, runnable);
    }
}
