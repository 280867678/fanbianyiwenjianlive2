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
import p006b.p007a.p010l.p011a.C0891b;
import p006b.p007a.p010l.p011a.C0896d;
import p006b.p007a.p012m.C0899b;
import p006b.p020d.C0939d;
import p006b.p020d.C0948h;
import p006b.p059r.p060a.p061a.C1352c;
import p006b.p059r.p060a.p061a.C1362i;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

@SuppressLint({"RestrictedAPI"})
/* renamed from: b.a.l.a.a */
/* loaded from: classes.dex */
public class C0883a extends C0896d implements AbstractC0486b {

    /* renamed from: o */
    private static final String f4664o = C0883a.class.getSimpleName();

    /* renamed from: p */
    private C0886c f4665p;

    /* renamed from: q */
    private AbstractC0890g f4666q;

    /* renamed from: r */
    private int f4667r;

    /* renamed from: s */
    private int f4668s;

    /* renamed from: t */
    private boolean f4669t;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.a.l.a.a$b */
    /* loaded from: classes.dex */
    public static class C0885b extends AbstractC0890g {

        /* renamed from: a */
        private final Animatable f4670a;

        C0885b(Animatable animatable) {
            super();
            this.f4670a = animatable;
        }

        @Override // p006b.p007a.p010l.p011a.C0883a.AbstractC0890g
        /* renamed from: c */
        public void mo23760c() {
            this.f4670a.start();
        }

        @Override // p006b.p007a.p010l.p011a.C0883a.AbstractC0890g
        /* renamed from: d */
        public void mo23759d() {
            this.f4670a.stop();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.a.l.a.a$c */
    /* loaded from: classes.dex */
    public static class C0886c extends C0896d.C0897a {

        /* renamed from: K */
        C0939d<Long> f4671K;

        /* renamed from: L */
        C0948h<Integer> f4672L;

        C0886c(C0886c c0886c, C0883a c0883a, Resources resources) {
            super(c0886c, c0883a, resources);
            C0948h<Integer> c0948h;
            if (c0886c != null) {
                this.f4671K = c0886c.f4671K;
                c0948h = c0886c.f4672L;
            } else {
                this.f4671K = new C0939d<>();
                c0948h = new C0948h<>();
            }
            this.f4672L = c0948h;
        }

        /* renamed from: D */
        private static long m23770D(int i, int i2) {
            return i2 | (i << 32);
        }

        /* renamed from: B */
        int m23772B(int[] iArr, Drawable drawable, int i) {
            int m23717z = super.m23717z(iArr, drawable);
            this.f4672L.m23562j(m23717z, Integer.valueOf(i));
            return m23717z;
        }

        /* renamed from: C */
        int m23771C(int i, int i2, Drawable drawable, boolean z) {
            int m23749a = super.m23749a(drawable);
            long m23770D = m23770D(i, i2);
            long j = z ? IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT : 0L;
            long j2 = m23749a;
            this.f4671K.m23621a(m23770D, Long.valueOf(j2 | j));
            if (z) {
                this.f4671K.m23621a(m23770D(i2, i), Long.valueOf(IjkMediaMeta.AV_CH_WIDE_RIGHT | j2 | j));
            }
            return m23749a;
        }

        /* renamed from: E */
        int m23769E(int i) {
            if (i < 0) {
                return 0;
            }
            return this.f4672L.m23566f(i, 0).intValue();
        }

        /* renamed from: F */
        int m23768F(int[] iArr) {
            int m23720A = super.m23720A(iArr);
            return m23720A >= 0 ? m23720A : super.m23720A(StateSet.WILD_CARD);
        }

        /* renamed from: G */
        int m23767G(int i, int i2) {
            return (int) this.f4671K.m23616f(m23770D(i, i2), -1L).longValue();
        }

        /* renamed from: H */
        boolean m23766H(int i, int i2) {
            return (this.f4671K.m23616f(m23770D(i, i2), -1L).longValue() & IjkMediaMeta.AV_CH_WIDE_RIGHT) != 0;
        }

        /* renamed from: I */
        boolean m23765I(int i, int i2) {
            return (this.f4671K.m23616f(m23770D(i, i2), -1L).longValue() & IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT) != 0;
        }

        @Override // p006b.p007a.p010l.p011a.C0896d.C0897a, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new C0883a(this, null);
        }

        @Override // p006b.p007a.p010l.p011a.C0896d.C0897a, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new C0883a(this, resources);
        }

        @Override // p006b.p007a.p010l.p011a.C0896d.C0897a, p006b.p007a.p010l.p011a.C0891b.AbstractC0894c
        /* renamed from: r */
        void mo23718r() {
            this.f4671K = this.f4671K.clone();
            this.f4672L = this.f4672L.clone();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.a.l.a.a$d */
    /* loaded from: classes.dex */
    public static class C0887d extends AbstractC0890g {

        /* renamed from: a */
        private final C1352c f4673a;

        C0887d(C1352c c1352c) {
            super();
            this.f4673a = c1352c;
        }

        @Override // p006b.p007a.p010l.p011a.C0883a.AbstractC0890g
        /* renamed from: c */
        public void mo23760c() {
            this.f4673a.start();
        }

        @Override // p006b.p007a.p010l.p011a.C0883a.AbstractC0890g
        /* renamed from: d */
        public void mo23759d() {
            this.f4673a.stop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.a.l.a.a$e */
    /* loaded from: classes.dex */
    public static class C0888e extends AbstractC0890g {

        /* renamed from: a */
        private final ObjectAnimator f4674a;

        /* renamed from: b */
        private final boolean f4675b;

        C0888e(AnimationDrawable animationDrawable, boolean z, boolean z2) {
            super();
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i = z ? numberOfFrames - 1 : 0;
            int i2 = z ? 0 : numberOfFrames - 1;
            C0889f c0889f = new C0889f(animationDrawable, z);
            ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i, i2);
            if (Build.VERSION.SDK_INT >= 18) {
                ofInt.setAutoCancel(true);
            }
            ofInt.setDuration(c0889f.m23764a());
            ofInt.setInterpolator(c0889f);
            this.f4675b = z2;
            this.f4674a = ofInt;
        }

        @Override // p006b.p007a.p010l.p011a.C0883a.AbstractC0890g
        /* renamed from: a */
        public boolean mo23762a() {
            return this.f4675b;
        }

        @Override // p006b.p007a.p010l.p011a.C0883a.AbstractC0890g
        /* renamed from: b */
        public void mo23761b() {
            this.f4674a.reverse();
        }

        @Override // p006b.p007a.p010l.p011a.C0883a.AbstractC0890g
        /* renamed from: c */
        public void mo23760c() {
            this.f4674a.start();
        }

        @Override // p006b.p007a.p010l.p011a.C0883a.AbstractC0890g
        /* renamed from: d */
        public void mo23759d() {
            this.f4674a.cancel();
        }
    }

    /* renamed from: b.a.l.a.a$f */
    /* loaded from: classes.dex */
    private static class C0889f implements TimeInterpolator {

        /* renamed from: a */
        private int[] f4676a;

        /* renamed from: b */
        private int f4677b;

        /* renamed from: c */
        private int f4678c;

        C0889f(AnimationDrawable animationDrawable, boolean z) {
            m23763b(animationDrawable, z);
        }

        /* renamed from: a */
        int m23764a() {
            return this.f4678c;
        }

        /* renamed from: b */
        int m23763b(AnimationDrawable animationDrawable, boolean z) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.f4677b = numberOfFrames;
            int[] iArr = this.f4676a;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.f4676a = new int[numberOfFrames];
            }
            int[] iArr2 = this.f4676a;
            int i = 0;
            for (int i2 = 0; i2 < numberOfFrames; i2++) {
                int duration = animationDrawable.getDuration(z ? (numberOfFrames - i2) - 1 : i2);
                iArr2[i2] = duration;
                i += duration;
            }
            this.f4678c = i;
            return i;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            int i = (int) ((f * this.f4678c) + 0.5f);
            int i2 = this.f4677b;
            int[] iArr = this.f4676a;
            int i3 = 0;
            while (i3 < i2 && i >= iArr[i3]) {
                i -= iArr[i3];
                i3++;
            }
            return (i3 / i2) + (i3 < i2 ? i / this.f4678c : 0.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.a.l.a.a$g */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0890g {
        private AbstractC0890g() {
        }

        /* renamed from: a */
        public boolean mo23762a() {
            return false;
        }

        /* renamed from: b */
        public void mo23761b() {
        }

        /* renamed from: c */
        public abstract void mo23760c();

        /* renamed from: d */
        public abstract void mo23759d();
    }

    public C0883a() {
        this(null, null);
    }

    C0883a(C0886c c0886c, Resources resources) {
        super(null);
        this.f4667r = -1;
        this.f4668s = -1;
        mo23723h(new C0886c(c0886c, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }

    /* renamed from: m */
    public static C0883a m23780m(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        String name = xmlPullParser.getName();
        if (name.equals("animated-selector")) {
            C0883a c0883a = new C0883a();
            c0883a.m23779n(context, resources, xmlPullParser, attributeSet, theme);
            return c0883a;
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid animated-selector tag " + name);
    }

    /* renamed from: o */
    private void m23778o(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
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
                        m23776q(context, resources, xmlPullParser, attributeSet, theme);
                    } else if (xmlPullParser.getName().equals("transition")) {
                        m23775r(context, resources, xmlPullParser, attributeSet, theme);
                    }
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: p */
    private void m23777p() {
        onStateChange(getState());
    }

    /* renamed from: q */
    private int m23776q(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int next;
        TypedArray m25607k = C0484g.m25607k(resources, theme, attributeSet, C0899b.f4740h);
        int resourceId = m25607k.getResourceId(C0899b.f4741i, 0);
        int resourceId2 = m25607k.getResourceId(C0899b.f4742j, -1);
        Drawable m26504j = resourceId2 > 0 ? C0286x.m26506h().m26504j(context, resourceId2) : null;
        m25607k.recycle();
        int[] m23721k = m23721k(attributeSet);
        if (m26504j == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
            m26504j = xmlPullParser.getName().equals("vector") ? C1362i.m21949c(resources, xmlPullParser, attributeSet, theme) : Build.VERSION.SDK_INT >= 21 ? Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme) : Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet);
        }
        if (m26504j != null) {
            return this.f4665p.m23772B(m23721k, m26504j, resourceId);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
    }

    /* renamed from: r */
    private int m23775r(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int next;
        TypedArray m25607k = C0484g.m25607k(resources, theme, attributeSet, C0899b.f4743k);
        int resourceId = m25607k.getResourceId(C0899b.f4746n, -1);
        int resourceId2 = m25607k.getResourceId(C0899b.f4745m, -1);
        int resourceId3 = m25607k.getResourceId(C0899b.f4744l, -1);
        Drawable m26504j = resourceId3 > 0 ? C0286x.m26506h().m26504j(context, resourceId3) : null;
        boolean z = m25607k.getBoolean(C0899b.f4747o, false);
        m25607k.recycle();
        if (m26504j == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
            m26504j = xmlPullParser.getName().equals("animated-vector") ? C1352c.m21982a(context, resources, xmlPullParser, attributeSet, theme) : Build.VERSION.SDK_INT >= 21 ? Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme) : Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet);
        }
        if (m26504j == null) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
        } else if (resourceId != -1 && resourceId2 != -1) {
            return this.f4665p.m23771C(resourceId, resourceId2, m26504j, z);
        } else {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires 'fromId' & 'toId' attributes");
        }
    }

    /* renamed from: s */
    private boolean m23774s(int i) {
        int m23757c;
        int m23767G;
        AbstractC0890g c0885b;
        AbstractC0890g abstractC0890g = this.f4666q;
        if (abstractC0890g == null) {
            m23757c = m23757c();
        } else if (i == this.f4667r) {
            return true;
        } else {
            if (i == this.f4668s && abstractC0890g.mo23762a()) {
                abstractC0890g.mo23761b();
                this.f4667r = this.f4668s;
                this.f4668s = i;
                return true;
            }
            m23757c = this.f4667r;
            abstractC0890g.mo23759d();
        }
        this.f4666q = null;
        this.f4668s = -1;
        this.f4667r = -1;
        C0886c c0886c = this.f4665p;
        int m23769E = c0886c.m23769E(m23757c);
        int m23769E2 = c0886c.m23769E(i);
        if (m23769E2 == 0 || m23769E == 0 || (m23767G = c0886c.m23767G(m23769E, m23769E2)) < 0) {
            return false;
        }
        boolean m23765I = c0886c.m23765I(m23769E, m23769E2);
        m23753g(m23767G);
        Drawable current = getCurrent();
        if (current instanceof AnimationDrawable) {
            c0885b = new C0888e((AnimationDrawable) current, c0886c.m23766H(m23769E, m23769E2), m23765I);
        } else if (!(current instanceof C1352c)) {
            if (current instanceof Animatable) {
                c0885b = new C0885b((Animatable) current);
            }
            return false;
        } else {
            c0885b = new C0887d((C1352c) current);
        }
        c0885b.mo23760c();
        this.f4666q = c0885b;
        this.f4668s = m23757c;
        this.f4667r = i;
        return true;
    }

    /* renamed from: t */
    private void m23773t(TypedArray typedArray) {
        C0886c c0886c = this.f4665p;
        if (Build.VERSION.SDK_INT >= 21) {
            c0886c.f4705d |= typedArray.getChangingConfigurations();
        }
        c0886c.m23728x(typedArray.getBoolean(C0899b.f4736d, c0886c.f4710i));
        c0886c.m23732t(typedArray.getBoolean(C0899b.f4737e, c0886c.f4713l));
        c0886c.m23731u(typedArray.getInt(C0899b.f4738f, c0886c.f4693A));
        c0886c.m23730v(typedArray.getInt(C0899b.f4739g, c0886c.f4694B));
        setDither(typedArray.getBoolean(C0899b.f4734b, c0886c.f4725x));
    }

    @Override // p006b.p007a.p010l.p011a.C0896d, p006b.p007a.p010l.p011a.C0891b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // p006b.p007a.p010l.p011a.C0891b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean canApplyTheme() {
        return super.canApplyTheme();
    }

    @Override // p006b.p007a.p010l.p011a.C0891b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void draw(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // p006b.p007a.p010l.p011a.C0891b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // p006b.p007a.p010l.p011a.C0891b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getChangingConfigurations() {
        return super.getChangingConfigurations();
    }

    @Override // p006b.p007a.p010l.p011a.C0891b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // p006b.p007a.p010l.p011a.C0891b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void getHotspotBounds(Rect rect) {
        super.getHotspotBounds(rect);
    }

    @Override // p006b.p007a.p010l.p011a.C0891b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getIntrinsicHeight() {
        return super.getIntrinsicHeight();
    }

    @Override // p006b.p007a.p010l.p011a.C0891b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getIntrinsicWidth() {
        return super.getIntrinsicWidth();
    }

    @Override // p006b.p007a.p010l.p011a.C0891b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // p006b.p007a.p010l.p011a.C0891b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // p006b.p007a.p010l.p011a.C0891b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // p006b.p007a.p010l.p011a.C0891b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void getOutline(Outline outline) {
        super.getOutline(outline);
    }

    @Override // p006b.p007a.p010l.p011a.C0891b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p006b.p007a.p010l.p011a.C0896d, p006b.p007a.p010l.p011a.C0891b
    /* renamed from: h */
    public void mo23723h(C0891b.AbstractC0894c abstractC0894c) {
        super.mo23723h(abstractC0894c);
        if (abstractC0894c instanceof C0886c) {
            this.f4665p = (C0886c) abstractC0894c;
        }
    }

    @Override // p006b.p007a.p010l.p011a.C0891b, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void invalidateDrawable(Drawable drawable) {
        super.invalidateDrawable(drawable);
    }

    @Override // p006b.p007a.p010l.p011a.C0891b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean isAutoMirrored() {
        return super.isAutoMirrored();
    }

    @Override // p006b.p007a.p010l.p011a.C0896d, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // p006b.p007a.p010l.p011a.C0891b, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        AbstractC0890g abstractC0890g = this.f4666q;
        if (abstractC0890g != null) {
            abstractC0890g.mo23759d();
            this.f4666q = null;
            m23753g(this.f4667r);
            this.f4667r = -1;
            this.f4668s = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p006b.p007a.p010l.p011a.C0896d
    /* renamed from: l */
    public C0886c mo23722j() {
        return new C0886c(this.f4665p, this, null);
    }

    @Override // p006b.p007a.p010l.p011a.C0896d, p006b.p007a.p010l.p011a.C0891b, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f4669t && super.mutate() == this) {
            this.f4665p.mo23718r();
            this.f4669t = true;
        }
        return this;
    }

    /* renamed from: n */
    public void m23779n(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        TypedArray m25607k = C0484g.m25607k(resources, theme, attributeSet, C0899b.f4733a);
        setVisible(m25607k.getBoolean(C0899b.f4735c, true), true);
        m23773t(m25607k);
        m23752i(resources);
        m25607k.recycle();
        m23778o(context, resources, xmlPullParser, attributeSet, theme);
        m23777p();
    }

    @Override // p006b.p007a.p010l.p011a.C0891b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean onLayoutDirectionChanged(int i) {
        return super.onLayoutDirectionChanged(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p006b.p007a.p010l.p011a.C0896d, p006b.p007a.p010l.p011a.C0891b, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        int m23768F = this.f4665p.m23768F(iArr);
        boolean z = m23768F != m23757c() && (m23774s(m23768F) || m23753g(m23768F));
        Drawable current = getCurrent();
        return current != null ? z | current.setState(iArr) : z;
    }

    @Override // p006b.p007a.p010l.p011a.C0891b, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        super.scheduleDrawable(drawable, runnable, j);
    }

    @Override // p006b.p007a.p010l.p011a.C0891b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i) {
        super.setAlpha(i);
    }

    @Override // p006b.p007a.p010l.p011a.C0891b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAutoMirrored(boolean z) {
        super.setAutoMirrored(z);
    }

    @Override // p006b.p007a.p010l.p011a.C0891b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // p006b.p007a.p010l.p011a.C0891b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setDither(boolean z) {
        super.setDither(z);
    }

    @Override // p006b.p007a.p010l.p011a.C0891b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
        super.setHotspot(f, f2);
    }

    @Override // p006b.p007a.p010l.p011a.C0891b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // p006b.p007a.p010l.p011a.C0891b, android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public /* bridge */ /* synthetic */ void setTintList(ColorStateList colorStateList) {
        super.setTintList(colorStateList);
    }

    @Override // p006b.p007a.p010l.p011a.C0891b, android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public /* bridge */ /* synthetic */ void setTintMode(PorterDuff.Mode mode) {
        super.setTintMode(mode);
    }

    @Override // p006b.p007a.p010l.p011a.C0891b, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        AbstractC0890g abstractC0890g = this.f4666q;
        if (abstractC0890g != null && (visible || z2)) {
            if (z) {
                abstractC0890g.mo23760c();
            } else {
                jumpToCurrentState();
            }
        }
        return visible;
    }

    @Override // p006b.p007a.p010l.p011a.C0891b, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        super.unscheduleDrawable(drawable, runnable);
    }
}
