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
import androidx.appcompat.widget.C0275x;
import androidx.core.content.p005d.C0473g;
import androidx.core.graphics.drawable.AbstractC0475b;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p006b.p007a.p010l.p011a.C0865b;
import p006b.p007a.p010l.p011a.C0870d;
import p006b.p007a.p012m.C0873b;
import p006b.p020d.C0913d;
import p006b.p020d.C0922h;
import p006b.p059r.p060a.p061a.C1326c;
import p006b.p059r.p060a.p061a.C1336i;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

@SuppressLint({"RestrictedAPI"})
/* renamed from: b.a.l.a.a */
/* loaded from: classes.dex */
public class C0857a extends C0870d implements AbstractC0475b {

    /* renamed from: o */
    private static final String f4673o = C0857a.class.getSimpleName();

    /* renamed from: p */
    private C0860c f4674p;

    /* renamed from: q */
    private AbstractC0864g f4675q;

    /* renamed from: r */
    private int f4676r;

    /* renamed from: s */
    private int f4677s;

    /* renamed from: t */
    private boolean f4678t;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.a.l.a.a$b */
    /* loaded from: classes.dex */
    public static class C0859b extends AbstractC0864g {

        /* renamed from: a */
        private final Animatable f4679a;

        C0859b(Animatable animatable) {
            super();
            this.f4679a = animatable;
        }

        @Override // p006b.p007a.p010l.p011a.C0857a.AbstractC0864g
        /* renamed from: c */
        public void mo5061c() {
            this.f4679a.start();
        }

        @Override // p006b.p007a.p010l.p011a.C0857a.AbstractC0864g
        /* renamed from: d */
        public void mo5062d() {
            this.f4679a.stop();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.a.l.a.a$c */
    /* loaded from: classes.dex */
    public static class C0860c extends C0870d.C0871a {

        /* renamed from: K */
        C0913d<Long> f4680K;

        /* renamed from: L */
        C0922h<Integer> f4681L;

        C0860c(C0860c c0860c, C0857a c0857a, Resources resources) {
            super(c0860c, c0857a, resources);
            C0922h<Integer> c0922h;
            if (c0860c != null) {
                this.f4680K = c0860c.f4680K;
                c0922h = c0860c.f4681L;
            } else {
                this.f4680K = new C0913d<>();
                c0922h = new C0922h<>();
            }
            this.f4681L = c0922h;
        }

        /* renamed from: D */
        private static long m4878D(int i, int i2) {
            return i2 | (i << 32);
        }

        /* renamed from: B */
        int mo5063B(int[] iArr, Drawable drawable, int i) {
            int mo5146z = super.mo5146z(iArr, drawable);
            this.f4681L.mo5407j(mo5146z, Integer.valueOf(i));
            return mo5146z;
        }

        /* renamed from: C */
        int mo5064C(int i, int i2, Drawable drawable, boolean z) {
            int mo5091a = super.mo5091a(drawable);
            long m4878D = m4878D(i, i2);
            long j = z ? IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT : 0L;
            long j2 = mo5091a;
            this.f4680K.mo5289a(m4878D, Long.valueOf(j2 | j));
            if (z) {
                this.f4680K.mo5289a(m4878D(i2, i), Long.valueOf(IjkMediaMeta.AV_CH_WIDE_RIGHT | j2 | j));
            }
            return mo5091a;
        }

        /* renamed from: E */
        int mo5065E(int i) {
            if (i < 0) {
                return 0;
            }
            return this.f4681L.mo5403f(i, 0).intValue();
        }

        /* renamed from: F */
        int mo5066F(int[] iArr) {
            int mo5145A = super.mo5145A(iArr);
            return mo5145A >= 0 ? mo5145A : super.mo5145A(StateSet.WILD_CARD);
        }

        /* renamed from: G */
        int mo5067G(int i, int i2) {
            return (int) this.f4680K.mo5294f(m4878D(i, i2), -1L).longValue();
        }

        /* renamed from: H */
        boolean mo5068H(int i, int i2) {
            return (this.f4680K.mo5294f(m4878D(i, i2), -1L).longValue() & IjkMediaMeta.AV_CH_WIDE_RIGHT) != 0;
        }

        /* renamed from: I */
        boolean mo5069I(int i, int i2) {
            return (this.f4680K.mo5294f(m4878D(i, i2), -1L).longValue() & IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT) != 0;
        }

        @Override // p006b.p007a.p010l.p011a.C0870d.C0871a, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new C0857a(this, null);
        }

        @Override // p006b.p007a.p010l.p011a.C0870d.C0871a, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new C0857a(this, resources);
        }

        @Override // p006b.p007a.p010l.p011a.C0870d.C0871a, p006b.p007a.p010l.p011a.C0865b.AbstractC0868c
        /* renamed from: r */
        void mo5072r() {
            this.f4680K = this.f4680K.clone();
            this.f4681L = this.f4681L.clone();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.a.l.a.a$d */
    /* loaded from: classes.dex */
    public static class C0861d extends AbstractC0864g {

        /* renamed from: a */
        private final C1326c f4682a;

        C0861d(C1326c c1326c) {
            super();
            this.f4682a = c1326c;
        }

        @Override // p006b.p007a.p010l.p011a.C0857a.AbstractC0864g
        /* renamed from: c */
        public void mo5061c() {
            this.f4682a.start();
        }

        @Override // p006b.p007a.p010l.p011a.C0857a.AbstractC0864g
        /* renamed from: d */
        public void mo5062d() {
            this.f4682a.stop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.a.l.a.a$e */
    /* loaded from: classes.dex */
    public static class C0862e extends AbstractC0864g {

        /* renamed from: a */
        private final ObjectAnimator f4683a;

        /* renamed from: b */
        private final boolean f4684b;

        C0862e(AnimationDrawable animationDrawable, boolean z, boolean z2) {
            super();
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i = z ? numberOfFrames - 1 : 0;
            int i2 = z ? 0 : numberOfFrames - 1;
            C0863f c0863f = new C0863f(animationDrawable, z);
            ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i, i2);
            if (Build.VERSION.SDK_INT >= 18) {
                ofInt.setAutoCancel(true);
            }
            ofInt.setDuration(c0863f.mo5075a());
            ofInt.setInterpolator(c0863f);
            this.f4684b = z2;
            this.f4683a = ofInt;
        }

        @Override // p006b.p007a.p010l.p011a.C0857a.AbstractC0864g
        /* renamed from: a */
        public boolean mo5073a() {
            return this.f4684b;
        }

        @Override // p006b.p007a.p010l.p011a.C0857a.AbstractC0864g
        /* renamed from: b */
        public void mo5074b() {
            this.f4683a.reverse();
        }

        @Override // p006b.p007a.p010l.p011a.C0857a.AbstractC0864g
        /* renamed from: c */
        public void mo5061c() {
            this.f4683a.start();
        }

        @Override // p006b.p007a.p010l.p011a.C0857a.AbstractC0864g
        /* renamed from: d */
        public void mo5062d() {
            this.f4683a.cancel();
        }
    }

    /* renamed from: b.a.l.a.a$f */
    /* loaded from: classes.dex */
    private static class C0863f implements TimeInterpolator {

        /* renamed from: a */
        private int[] f4685a;

        /* renamed from: b */
        private int f4686b;

        /* renamed from: c */
        private int f4687c;

        C0863f(AnimationDrawable animationDrawable, boolean z) {
            mo5076b(animationDrawable, z);
        }

        /* renamed from: a */
        int mo5075a() {
            return this.f4687c;
        }

        /* renamed from: b */
        int mo5076b(AnimationDrawable animationDrawable, boolean z) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.f4686b = numberOfFrames;
            int[] iArr = this.f4685a;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.f4685a = new int[numberOfFrames];
            }
            int[] iArr2 = this.f4685a;
            int i = 0;
            for (int i2 = 0; i2 < numberOfFrames; i2++) {
                int duration = animationDrawable.getDuration(z ? (numberOfFrames - i2) - 1 : i2);
                iArr2[i2] = duration;
                i += duration;
            }
            this.f4687c = i;
            return i;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            int i = (int) ((f * this.f4687c) + 0.5f);
            int i2 = this.f4686b;
            int[] iArr = this.f4685a;
            int i3 = 0;
            while (i3 < i2 && i >= iArr[i3]) {
                i -= iArr[i3];
                i3++;
            }
            return (i3 / i2) + (i3 < i2 ? i / this.f4687c : 0.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.a.l.a.a$g */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0864g {
        private AbstractC0864g() {
        }

        /* renamed from: a */
        public boolean mo5073a() {
            return false;
        }

        /* renamed from: b */
        public void mo5074b() {
        }

        /* renamed from: c */
        public abstract void mo5061c();

        /* renamed from: d */
        public abstract void mo5062d();
    }

    public C0857a() {
        this(null, null);
    }

    C0857a(C0860c c0860c, Resources resources) {
        super(null);
        this.f4676r = -1;
        this.f4677s = -1;
        mo5041h(new C0860c(c0860c, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }

    /* renamed from: m */
    public static C0857a m4864m(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        String name = xmlPullParser.getName();
        if (name.equals("animated-selector")) {
            C0857a c0857a = new C0857a();
            c0857a.mo5049n(context, resources, xmlPullParser, attributeSet, theme);
            return c0857a;
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid animated-selector tag " + name);
    }

    /* renamed from: o */
    private void m4865o(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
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
                        m4867q(context, resources, xmlPullParser, attributeSet, theme);
                    } else if (xmlPullParser.getName().equals("transition")) {
                        m4868r(context, resources, xmlPullParser, attributeSet, theme);
                    }
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: p */
    private void m4866p() {
        onStateChange(getState());
    }

    /* renamed from: q */
    private int m4867q(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int next;
        TypedArray m2543k = C0473g.m2543k(resources, theme, attributeSet, C0873b.f4749h);
        int resourceId = m2543k.getResourceId(C0873b.f4750i, 0);
        int resourceId2 = m2543k.getResourceId(C0873b.f4751j, -1);
        Drawable mo1889j = resourceId2 > 0 ? C0275x.m1474h().mo1889j(context, resourceId2) : null;
        m2543k.recycle();
        int[] mo5144k = mo5144k(attributeSet);
        if (mo1889j == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
            mo1889j = xmlPullParser.getName().equals("vector") ? C1336i.m7121c(resources, xmlPullParser, attributeSet, theme) : Build.VERSION.SDK_INT >= 21 ? Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme) : Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet);
        }
        if (mo1889j != null) {
            return this.f4674p.mo5063B(mo5144k, mo1889j, resourceId);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
    }

    /* renamed from: r */
    private int m4868r(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int next;
        TypedArray m2543k = C0473g.m2543k(resources, theme, attributeSet, C0873b.f4752k);
        int resourceId = m2543k.getResourceId(C0873b.f4755n, -1);
        int resourceId2 = m2543k.getResourceId(C0873b.f4754m, -1);
        int resourceId3 = m2543k.getResourceId(C0873b.f4753l, -1);
        Drawable mo1889j = resourceId3 > 0 ? C0275x.m1474h().mo1889j(context, resourceId3) : null;
        boolean z = m2543k.getBoolean(C0873b.f4756o, false);
        m2543k.recycle();
        if (mo1889j == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
            mo1889j = xmlPullParser.getName().equals("animated-vector") ? C1326c.m7088a(context, resources, xmlPullParser, attributeSet, theme) : Build.VERSION.SDK_INT >= 21 ? Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme) : Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet);
        }
        if (mo1889j == null) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
        } else if (resourceId != -1 && resourceId2 != -1) {
            return this.f4674p.mo5064C(resourceId, resourceId2, mo1889j, z);
        } else {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires 'fromId' & 'toId' attributes");
        }
    }

    /* renamed from: s */
    private boolean m4869s(int i) {
        int mo5079c;
        int mo5067G;
        AbstractC0864g c0859b;
        AbstractC0864g abstractC0864g = this.f4675q;
        if (abstractC0864g == null) {
            mo5079c = mo5079c();
        } else if (i == this.f4676r) {
            return true;
        } else {
            if (i == this.f4677s && abstractC0864g.mo5073a()) {
                abstractC0864g.mo5074b();
                this.f4676r = this.f4677s;
                this.f4677s = i;
                return true;
            }
            mo5079c = this.f4676r;
            abstractC0864g.mo5062d();
        }
        this.f4675q = null;
        this.f4677s = -1;
        this.f4676r = -1;
        C0860c c0860c = this.f4674p;
        int mo5065E = c0860c.mo5065E(mo5079c);
        int mo5065E2 = c0860c.mo5065E(i);
        if (mo5065E2 == 0 || mo5065E == 0 || (mo5067G = c0860c.mo5067G(mo5065E, mo5065E2)) < 0) {
            return false;
        }
        boolean mo5069I = c0860c.mo5069I(mo5065E, mo5065E2);
        mo5080g(mo5067G);
        Drawable current = getCurrent();
        if (current instanceof AnimationDrawable) {
            c0859b = new C0862e((AnimationDrawable) current, c0860c.mo5068H(mo5065E, mo5065E2), mo5069I);
        } else if (!(current instanceof C1326c)) {
            if (current instanceof Animatable) {
                c0859b = new C0859b((Animatable) current);
            }
            return false;
        } else {
            c0859b = new C0861d((C1326c) current);
        }
        c0859b.mo5061c();
        this.f4675q = c0859b;
        this.f4677s = mo5079c;
        this.f4676r = i;
        return true;
    }

    /* renamed from: t */
    private void m4870t(TypedArray typedArray) {
        C0860c c0860c = this.f4674p;
        if (Build.VERSION.SDK_INT >= 21) {
            c0860c.f4714d |= typedArray.getChangingConfigurations();
        }
        c0860c.mo5113x(typedArray.getBoolean(C0873b.f4745d, c0860c.f4719i));
        c0860c.mo5109t(typedArray.getBoolean(C0873b.f4746e, c0860c.f4722l));
        c0860c.mo5110u(typedArray.getInt(C0873b.f4747f, c0860c.f4702A));
        c0860c.mo5111v(typedArray.getInt(C0873b.f4748g, c0860c.f4703B));
        setDither(typedArray.getBoolean(C0873b.f4743b, c0860c.f4734x));
    }

    @Override // p006b.p007a.p010l.p011a.C0870d, p006b.p007a.p010l.p011a.C0865b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // p006b.p007a.p010l.p011a.C0865b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean canApplyTheme() {
        return super.canApplyTheme();
    }

    @Override // p006b.p007a.p010l.p011a.C0865b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void draw(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // p006b.p007a.p010l.p011a.C0865b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // p006b.p007a.p010l.p011a.C0865b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getChangingConfigurations() {
        return super.getChangingConfigurations();
    }

    @Override // p006b.p007a.p010l.p011a.C0865b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // p006b.p007a.p010l.p011a.C0865b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void getHotspotBounds(Rect rect) {
        super.getHotspotBounds(rect);
    }

    @Override // p006b.p007a.p010l.p011a.C0865b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getIntrinsicHeight() {
        return super.getIntrinsicHeight();
    }

    @Override // p006b.p007a.p010l.p011a.C0865b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getIntrinsicWidth() {
        return super.getIntrinsicWidth();
    }

    @Override // p006b.p007a.p010l.p011a.C0865b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // p006b.p007a.p010l.p011a.C0865b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // p006b.p007a.p010l.p011a.C0865b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // p006b.p007a.p010l.p011a.C0865b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void getOutline(Outline outline) {
        super.getOutline(outline);
    }

    @Override // p006b.p007a.p010l.p011a.C0865b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p006b.p007a.p010l.p011a.C0870d, p006b.p007a.p010l.p011a.C0865b
    /* renamed from: h */
    public void mo5041h(C0865b.AbstractC0868c abstractC0868c) {
        super.mo5041h(abstractC0868c);
        if (abstractC0868c instanceof C0860c) {
            this.f4674p = (C0860c) abstractC0868c;
        }
    }

    @Override // p006b.p007a.p010l.p011a.C0865b, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void invalidateDrawable(Drawable drawable) {
        super.invalidateDrawable(drawable);
    }

    @Override // p006b.p007a.p010l.p011a.C0865b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean isAutoMirrored() {
        return super.isAutoMirrored();
    }

    @Override // p006b.p007a.p010l.p011a.C0870d, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // p006b.p007a.p010l.p011a.C0865b, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        AbstractC0864g abstractC0864g = this.f4675q;
        if (abstractC0864g != null) {
            abstractC0864g.mo5062d();
            this.f4675q = null;
            mo5080g(this.f4676r);
            this.f4676r = -1;
            this.f4677s = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p006b.p007a.p010l.p011a.C0870d
    /* renamed from: l */
    public C0860c mo5045j() {
        return new C0860c(this.f4674p, this, null);
    }

    @Override // p006b.p007a.p010l.p011a.C0870d, p006b.p007a.p010l.p011a.C0865b, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f4678t && super.mutate() == this) {
            this.f4674p.mo5072r();
            this.f4678t = true;
        }
        return this;
    }

    /* renamed from: n */
    public void mo5049n(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        TypedArray m2543k = C0473g.m2543k(resources, theme, attributeSet, C0873b.f4742a);
        setVisible(m2543k.getBoolean(C0873b.f4744c, true), true);
        m4870t(m2543k);
        mo5082i(resources);
        m2543k.recycle();
        m4865o(context, resources, xmlPullParser, attributeSet, theme);
        m4866p();
    }

    @Override // p006b.p007a.p010l.p011a.C0865b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean onLayoutDirectionChanged(int i) {
        return super.onLayoutDirectionChanged(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p006b.p007a.p010l.p011a.C0870d, p006b.p007a.p010l.p011a.C0865b, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        int mo5066F = this.f4674p.mo5066F(iArr);
        boolean z = mo5066F != mo5079c() && (m4869s(mo5066F) || mo5080g(mo5066F));
        Drawable current = getCurrent();
        return current != null ? z | current.setState(iArr) : z;
    }

    @Override // p006b.p007a.p010l.p011a.C0865b, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        super.scheduleDrawable(drawable, runnable, j);
    }

    @Override // p006b.p007a.p010l.p011a.C0865b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i) {
        super.setAlpha(i);
    }

    @Override // p006b.p007a.p010l.p011a.C0865b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAutoMirrored(boolean z) {
        super.setAutoMirrored(z);
    }

    @Override // p006b.p007a.p010l.p011a.C0865b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // p006b.p007a.p010l.p011a.C0865b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setDither(boolean z) {
        super.setDither(z);
    }

    @Override // p006b.p007a.p010l.p011a.C0865b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
        super.setHotspot(f, f2);
    }

    @Override // p006b.p007a.p010l.p011a.C0865b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // p006b.p007a.p010l.p011a.C0865b, android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0475b
    public /* bridge */ /* synthetic */ void setTintList(ColorStateList colorStateList) {
        super.setTintList(colorStateList);
    }

    @Override // p006b.p007a.p010l.p011a.C0865b, android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0475b
    public /* bridge */ /* synthetic */ void setTintMode(PorterDuff.Mode mode) {
        super.setTintMode(mode);
    }

    @Override // p006b.p007a.p010l.p011a.C0865b, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        AbstractC0864g abstractC0864g = this.f4675q;
        if (abstractC0864g != null && (visible || z2)) {
            if (z) {
                abstractC0864g.mo5061c();
            } else {
                jumpToCurrentState();
            }
        }
        return visible;
    }

    @Override // p006b.p007a.p010l.p011a.C0865b, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        super.unscheduleDrawable(drawable, runnable);
    }
}
