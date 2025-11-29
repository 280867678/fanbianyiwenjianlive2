package a.b.w.d.a;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.l0;
import a.b.a.p;
import a.b.v.l.j;
import a.b.v.l.s;
import a.b.w.a.a;
import a.b.w.d.a.b;
import a.b.w.d.a.e;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v4.content.m.h;
import android.util.AttributeSet;
import android.util.Log;
import android.util.StateSet;
import android.util.Xml;
import com.yalantis.ucrop.view.CropImageView;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: AnimatedStateListDrawableCompat.java */
/* loaded from: classes.dex */
public class a extends a.b.w.d.a.e {
    private static final String A = "transition";
    private static final String B = "item";
    private static final String C = ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable";
    private static final String D = ": <transition> tag requires 'fromId' & 'toId' attributes";
    private static final String E = ": <item> tag requires a 'drawable' attribute or child tag defining a drawable";
    private static final String z = a.class.getSimpleName();
    private c u;
    private g v;
    private int w;
    private int x;
    private boolean y;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AnimatedStateListDrawableCompat.java */
    /* loaded from: classes.dex */
    public static class b extends g {

        /* renamed from: a  reason: collision with root package name */
        private final Animatable f677a;

        b(Animatable animatable) {
            super();
            this.f677a = animatable;
        }

        @Override // a.b.w.d.a.a.g
        public void c() {
            this.f677a.start();
        }

        @Override // a.b.w.d.a.a.g
        public void d() {
            this.f677a.stop();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnimatedStateListDrawableCompat.java */
    /* loaded from: classes.dex */
    public static class c extends e.a {
        private static final long M = 4294967296L;
        private static final long N = 8589934592L;
        j<Long> K;
        s<Integer> L;

        c(@h0 c cVar, @g0 a aVar, @h0 Resources resources) {
            super(cVar, aVar, resources);
            if (cVar != null) {
                this.K = cVar.K;
                this.L = cVar.L;
                return;
            }
            this.K = new j<>();
            this.L = new s<>();
        }

        private static long f(int i2, int i3) {
            return i3 | (i2 << 32);
        }

        int a(int i2, int i3, @g0 Drawable drawable, boolean z) {
            int a2 = super.a(drawable);
            long f2 = f(i2, i3);
            long j2 = z ? N : 0L;
            long j3 = a2;
            this.K.a(f2, (long) Long.valueOf(j3 | j2));
            if (z) {
                this.K.a(f(i3, i2), (long) Long.valueOf(M | j3 | j2));
            }
            return a2;
        }

        int b(@g0 int[] iArr) {
            int a2 = super.a(iArr);
            return a2 >= 0 ? a2 : super.a(StateSet.WILD_CARD);
        }

        int c(int i2, int i3) {
            return (int) this.K.b(f(i2, i3), -1L).longValue();
        }

        int d(int i2) {
            if (i2 < 0) {
                return 0;
            }
            return this.L.b(i2, 0).intValue();
        }

        boolean e(int i2, int i3) {
            return (this.K.b(f(i2, i3), -1L).longValue() & N) != 0;
        }

        @Override // a.b.w.d.a.e.a, android.graphics.drawable.Drawable.ConstantState
        @g0
        public Drawable newDrawable() {
            return new a(this, null);
        }

        @Override // a.b.w.d.a.e.a, a.b.w.d.a.b.c
        void q() {
            this.K = this.K.clone();
            this.L = this.L.clone();
        }

        boolean d(int i2, int i3) {
            return (this.K.b(f(i2, i3), -1L).longValue() & M) != 0;
        }

        @Override // a.b.w.d.a.e.a, android.graphics.drawable.Drawable.ConstantState
        @g0
        public Drawable newDrawable(Resources resources) {
            return new a(this, resources);
        }

        int a(@g0 int[] iArr, @g0 Drawable drawable, int i2) {
            int a2 = super.a(iArr, drawable);
            this.L.c(a2, Integer.valueOf(i2));
            return a2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AnimatedStateListDrawableCompat.java */
    /* loaded from: classes.dex */
    public static class d extends g {

        /* renamed from: a  reason: collision with root package name */
        private final a.b.m.a.c f678a;

        d(a.b.m.a.c cVar) {
            super();
            this.f678a = cVar;
        }

        @Override // a.b.w.d.a.a.g
        public void c() {
            this.f678a.start();
        }

        @Override // a.b.w.d.a.a.g
        public void d() {
            this.f678a.stop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AnimatedStateListDrawableCompat.java */
    /* loaded from: classes.dex */
    public static class e extends g {

        /* renamed from: a  reason: collision with root package name */
        private final ObjectAnimator f679a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f680b;

        e(AnimationDrawable animationDrawable, boolean z, boolean z2) {
            super();
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i2 = z ? numberOfFrames - 1 : 0;
            int i3 = z ? 0 : numberOfFrames - 1;
            f fVar = new f(animationDrawable, z);
            ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i2, i3);
            if (Build.VERSION.SDK_INT >= 18) {
                ofInt.setAutoCancel(true);
            }
            ofInt.setDuration(fVar.a());
            ofInt.setInterpolator(fVar);
            this.f680b = z2;
            this.f679a = ofInt;
        }

        @Override // a.b.w.d.a.a.g
        public boolean a() {
            return this.f680b;
        }

        @Override // a.b.w.d.a.a.g
        public void b() {
            this.f679a.reverse();
        }

        @Override // a.b.w.d.a.a.g
        public void c() {
            this.f679a.start();
        }

        @Override // a.b.w.d.a.a.g
        public void d() {
            this.f679a.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AnimatedStateListDrawableCompat.java */
    /* loaded from: classes.dex */
    public static abstract class g {
        private g() {
        }

        public boolean a() {
            return false;
        }

        public void b() {
        }

        public abstract void c();

        public abstract void d();
    }

    public a() {
        this(null, null);
    }

    private int e(@g0 Context context, @g0 Resources resources, @g0 XmlPullParser xmlPullParser, @g0 AttributeSet attributeSet, @h0 Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray a2 = h.a(resources, theme, attributeSet, a.l.AnimatedStateListDrawableTransition);
        int resourceId = a2.getResourceId(a.l.AnimatedStateListDrawableTransition_android_fromId, -1);
        int resourceId2 = a2.getResourceId(a.l.AnimatedStateListDrawableTransition_android_toId, -1);
        int resourceId3 = a2.getResourceId(a.l.AnimatedStateListDrawableTransition_android_drawable, -1);
        Drawable c2 = resourceId3 > 0 ? a.b.w.c.a.a.c(context, resourceId3) : null;
        boolean z2 = a2.getBoolean(a.l.AnimatedStateListDrawableTransition_android_reversible, false);
        a2.recycle();
        if (c2 == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + C);
            } else if (xmlPullParser.getName().equals("animated-vector")) {
                c2 = a.b.m.a.c.a(context, resources, xmlPullParser, attributeSet, theme);
            } else if (Build.VERSION.SDK_INT >= 21) {
                c2 = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
            } else {
                c2 = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet);
            }
        }
        if (c2 == null) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + C);
        } else if (resourceId != -1 && resourceId2 != -1) {
            return this.u.a(resourceId, resourceId2, c2, z2);
        } else {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + D);
        }
    }

    private void f() {
        onStateChange(getState());
    }

    private boolean g(int i2) {
        int i3;
        int c2;
        g gVar;
        g gVar2 = this.v;
        if (gVar2 == null) {
            i3 = c();
        } else if (i2 == this.w) {
            return true;
        } else {
            if (i2 != this.x || !gVar2.a()) {
                i3 = this.w;
                gVar2.d();
            } else {
                gVar2.b();
                this.w = this.x;
                this.x = i2;
                return true;
            }
        }
        this.v = null;
        this.x = -1;
        this.w = -1;
        c cVar = this.u;
        int d2 = cVar.d(i3);
        int d3 = cVar.d(i2);
        if (d3 == 0 || d2 == 0 || (c2 = cVar.c(d2, d3)) < 0) {
            return false;
        }
        boolean e2 = cVar.e(d2, d3);
        a(c2);
        Drawable current = getCurrent();
        if (current instanceof AnimationDrawable) {
            gVar = new e((AnimationDrawable) current, cVar.d(d2, d3), e2);
        } else if (current instanceof a.b.m.a.c) {
            gVar = new d((a.b.m.a.c) current);
        } else {
            if (current instanceof Animatable) {
                gVar = new b((Animatable) current);
            }
            return false;
        }
        gVar.c();
        this.v = gVar;
        this.x = i3;
        this.w = i2;
        return true;
    }

    @Override // a.b.w.d.a.e
    public /* bridge */ /* synthetic */ void a(int[] iArr, Drawable drawable) {
        super.a(iArr, drawable);
    }

    @Override // a.b.w.d.a.e, a.b.w.d.a.b, android.graphics.drawable.Drawable
    @l0(21)
    public /* bridge */ /* synthetic */ void applyTheme(@g0 Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // a.b.w.d.a.b
    public /* bridge */ /* synthetic */ void c(int i2) {
        super.c(i2);
    }

    @Override // a.b.w.d.a.b, android.graphics.drawable.Drawable
    @l0(21)
    public /* bridge */ /* synthetic */ boolean canApplyTheme() {
        return super.canApplyTheme();
    }

    @Override // a.b.w.d.a.b
    public /* bridge */ /* synthetic */ void d(int i2) {
        super.d(i2);
    }

    @Override // a.b.w.d.a.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void draw(@g0 Canvas canvas) {
        super.draw(canvas);
    }

    @Override // a.b.w.d.a.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // a.b.w.d.a.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getChangingConfigurations() {
        return super.getChangingConfigurations();
    }

    @Override // a.b.w.d.a.b, android.graphics.drawable.Drawable
    @g0
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // a.b.w.d.a.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void getHotspotBounds(@g0 Rect rect) {
        super.getHotspotBounds(rect);
    }

    @Override // a.b.w.d.a.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getIntrinsicHeight() {
        return super.getIntrinsicHeight();
    }

    @Override // a.b.w.d.a.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getIntrinsicWidth() {
        return super.getIntrinsicWidth();
    }

    @Override // a.b.w.d.a.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // a.b.w.d.a.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // a.b.w.d.a.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // a.b.w.d.a.b, android.graphics.drawable.Drawable
    @l0(21)
    public /* bridge */ /* synthetic */ void getOutline(@g0 Outline outline) {
        super.getOutline(outline);
    }

    @Override // a.b.w.d.a.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(@g0 Rect rect) {
        return super.getPadding(rect);
    }

    @Override // a.b.w.d.a.b, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void invalidateDrawable(@g0 Drawable drawable) {
        super.invalidateDrawable(drawable);
    }

    @Override // a.b.w.d.a.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean isAutoMirrored() {
        return super.isAutoMirrored();
    }

    @Override // a.b.w.d.a.e, a.b.w.d.a.b, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // a.b.w.d.a.b, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        g gVar = this.v;
        if (gVar != null) {
            gVar.d();
            this.v = null;
            a(this.w);
            this.w = -1;
            this.x = -1;
        }
    }

    @Override // a.b.w.d.a.e, a.b.w.d.a.b, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.y && super.mutate() == this) {
            this.u.q();
            this.y = true;
        }
        return this;
    }

    @Override // a.b.w.d.a.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean onLayoutDirectionChanged(int i2) {
        return super.onLayoutDirectionChanged(i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // a.b.w.d.a.e, a.b.w.d.a.b, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        int b2 = this.u.b(iArr);
        boolean z2 = b2 != c() && (g(b2) || a(b2));
        Drawable current = getCurrent();
        return current != null ? z2 | current.setState(iArr) : z2;
    }

    @Override // a.b.w.d.a.b, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void scheduleDrawable(@g0 Drawable drawable, @g0 Runnable runnable, long j2) {
        super.scheduleDrawable(drawable, runnable, j2);
    }

    @Override // a.b.w.d.a.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i2) {
        super.setAlpha(i2);
    }

    @Override // a.b.w.d.a.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAutoMirrored(boolean z2) {
        super.setAutoMirrored(z2);
    }

    @Override // a.b.w.d.a.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // a.b.w.d.a.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setDither(boolean z2) {
        super.setDither(z2);
    }

    @Override // a.b.w.d.a.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f2, float f3) {
        super.setHotspot(f2, f3);
    }

    @Override // a.b.w.d.a.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i2, int i3, int i4, int i5) {
        super.setHotspotBounds(i2, i3, i4, i5);
    }

    @Override // a.b.w.d.a.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setTintList(ColorStateList colorStateList) {
        super.setTintList(colorStateList);
    }

    @Override // a.b.w.d.a.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setTintMode(@g0 PorterDuff.Mode mode) {
        super.setTintMode(mode);
    }

    @Override // a.b.w.d.a.b, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z2, boolean z3) {
        boolean visible = super.setVisible(z2, z3);
        if (this.v != null && (visible || z3)) {
            if (z2) {
                this.v.c();
            } else {
                jumpToCurrentState();
            }
        }
        return visible;
    }

    @Override // a.b.w.d.a.b, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void unscheduleDrawable(@g0 Drawable drawable, @g0 Runnable runnable) {
        super.unscheduleDrawable(drawable, runnable);
    }

    a(@h0 c cVar, @h0 Resources resources) {
        super(null);
        this.w = -1;
        this.x = -1;
        a(new c(cVar, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }

    @h0
    public static a a(@g0 Context context, @p int i2, @h0 Resources.Theme theme) {
        int next;
        try {
            Resources resources = context.getResources();
            XmlResourceParser xml = resources.getXml(i2);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            while (true) {
                next = xml.next();
                if (next == 2 || next == 1) {
                    break;
                }
            }
            if (next == 2) {
                return b(context, resources, (XmlPullParser) xml, asAttributeSet, theme);
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e2) {
            Log.e(z, "parser error", e2);
            return null;
        } catch (XmlPullParserException e3) {
            Log.e(z, "parser error", e3);
            return null;
        }
    }

    private void c(@g0 Context context, @g0 Resources resources, @g0 XmlPullParser xmlPullParser, @g0 AttributeSet attributeSet, @h0 Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next != 1) {
                int depth2 = xmlPullParser.getDepth();
                if (depth2 < depth && next == 3) {
                    return;
                }
                if (next == 2 && depth2 <= depth) {
                    if (xmlPullParser.getName().equals(B)) {
                        d(context, resources, xmlPullParser, attributeSet, theme);
                    } else if (xmlPullParser.getName().equals(A)) {
                        e(context, resources, xmlPullParser, attributeSet, theme);
                    }
                }
            } else {
                return;
            }
        }
    }

    private int d(@g0 Context context, @g0 Resources resources, @g0 XmlPullParser xmlPullParser, @g0 AttributeSet attributeSet, @h0 Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray a2 = h.a(resources, theme, attributeSet, a.l.AnimatedStateListDrawableItem);
        int resourceId = a2.getResourceId(a.l.AnimatedStateListDrawableItem_android_id, 0);
        int resourceId2 = a2.getResourceId(a.l.AnimatedStateListDrawableItem_android_drawable, -1);
        Drawable c2 = resourceId2 > 0 ? a.b.w.c.a.a.c(context, resourceId2) : null;
        a2.recycle();
        int[] a3 = a(attributeSet);
        if (c2 == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + E);
            } else if (xmlPullParser.getName().equals("vector")) {
                c2 = a.b.m.a.j.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
            } else if (Build.VERSION.SDK_INT >= 21) {
                c2 = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
            } else {
                c2 = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet);
            }
        }
        if (c2 != null) {
            return this.u.a(a3, c2, resourceId);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + E);
    }

    public static a b(@g0 Context context, @g0 Resources resources, @g0 XmlPullParser xmlPullParser, @g0 AttributeSet attributeSet, @h0 Resources.Theme theme) throws IOException, XmlPullParserException {
        String name = xmlPullParser.getName();
        if (name.equals("animated-selector")) {
            a aVar = new a();
            aVar.a(context, resources, xmlPullParser, attributeSet, theme);
            return aVar;
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid animated-selector tag " + name);
    }

    /* compiled from: AnimatedStateListDrawableCompat.java */
    /* loaded from: classes.dex */
    private static class f implements TimeInterpolator {

        /* renamed from: a  reason: collision with root package name */
        private int[] f681a;

        /* renamed from: b  reason: collision with root package name */
        private int f682b;

        /* renamed from: c  reason: collision with root package name */
        private int f683c;

        f(AnimationDrawable animationDrawable, boolean z) {
            a(animationDrawable, z);
        }

        int a(AnimationDrawable animationDrawable, boolean z) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.f682b = numberOfFrames;
            int[] iArr = this.f681a;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.f681a = new int[numberOfFrames];
            }
            int[] iArr2 = this.f681a;
            int i2 = 0;
            for (int i3 = 0; i3 < numberOfFrames; i3++) {
                int duration = animationDrawable.getDuration(z ? (numberOfFrames - i3) - 1 : i3);
                iArr2[i3] = duration;
                i2 += duration;
            }
            this.f683c = i2;
            return i2;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f2) {
            int i2 = (int) ((f2 * this.f683c) + 0.5f);
            int i3 = this.f682b;
            int[] iArr = this.f681a;
            int i4 = 0;
            while (i4 < i3 && i2 >= iArr[i4]) {
                i2 -= iArr[i4];
                i4++;
            }
            return (i4 / i3) + (i4 < i3 ? i2 / this.f683c : CropImageView.DEFAULT_ASPECT_RATIO);
        }

        int a() {
            return this.f683c;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // a.b.w.d.a.e, a.b.w.d.a.b
    public c b() {
        return new c(this.u, this, null);
    }

    @Override // a.b.w.d.a.e
    public void a(@g0 Context context, @g0 Resources resources, @g0 XmlPullParser xmlPullParser, @g0 AttributeSet attributeSet, @h0 Resources.Theme theme) throws XmlPullParserException, IOException {
        TypedArray a2 = h.a(resources, theme, attributeSet, a.l.AnimatedStateListDrawableCompat);
        setVisible(a2.getBoolean(a.l.AnimatedStateListDrawableCompat_android_visible, true), true);
        a(a2);
        a(resources);
        a2.recycle();
        c(context, resources, xmlPullParser, attributeSet, theme);
        f();
    }

    public void a(@g0 int[] iArr, @g0 Drawable drawable, int i2) {
        if (drawable != null) {
            this.u.a(iArr, drawable, i2);
            onStateChange(getState());
            return;
        }
        throw new IllegalArgumentException("Drawable must not be null");
    }

    public <T extends Drawable & Animatable> void a(int i2, int i3, @g0 T t, boolean z2) {
        if (t != null) {
            this.u.a(i2, i3, t, z2);
            return;
        }
        throw new IllegalArgumentException("Transition drawable must not be null");
    }

    private void a(TypedArray typedArray) {
        c cVar = this.u;
        if (Build.VERSION.SDK_INT >= 21) {
            cVar.f700d |= typedArray.getChangingConfigurations();
        }
        cVar.b(typedArray.getBoolean(a.l.AnimatedStateListDrawableCompat_android_variablePadding, cVar.f705i));
        cVar.a(typedArray.getBoolean(a.l.AnimatedStateListDrawableCompat_android_constantSize, cVar.l));
        cVar.b(typedArray.getInt(a.l.AnimatedStateListDrawableCompat_android_enterFadeDuration, cVar.A));
        cVar.c(typedArray.getInt(a.l.AnimatedStateListDrawableCompat_android_exitFadeDuration, cVar.B));
        setDither(typedArray.getBoolean(a.l.AnimatedStateListDrawableCompat_android_dither, cVar.x));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // a.b.w.d.a.e, a.b.w.d.a.b
    public void a() {
        super.a();
        this.y = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // a.b.w.d.a.e, a.b.w.d.a.b
    public void a(@g0 b.c cVar) {
        super.a(cVar);
        if (cVar instanceof c) {
            this.u = (c) cVar;
        }
    }
}
