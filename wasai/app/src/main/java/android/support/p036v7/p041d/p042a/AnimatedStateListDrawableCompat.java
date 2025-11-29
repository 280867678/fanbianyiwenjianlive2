package android.support.p036v7.p041d.p042a;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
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
import android.support.p010c.p011a.AnimatedVectorDrawableCompat;
import android.support.p010c.p011a.VectorDrawableCompat;
import android.support.p025v4.content.p030a.TypedArrayUtils;
import android.support.p025v4.p033f.LongSparseArray;
import android.support.p025v4.p033f.SparseArrayCompat;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.p039c.p040a.AppCompatResources;
import android.support.p036v7.p041d.p042a.DrawableContainer;
import android.support.p036v7.p041d.p042a.StateListDrawable;
import android.util.AttributeSet;
import android.util.StateSet;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: android.support.v7.d.a.a */
/* loaded from: classes.dex */
public class AnimatedStateListDrawableCompat extends StateListDrawable {

    /* renamed from: a */
    private static final String f2953a = "a";

    /* renamed from: b */
    private C0580b f2954b;

    /* renamed from: c */
    private AbstractC0584f f2955c;

    /* renamed from: d */
    private int f2956d;

    /* renamed from: e */
    private int f2957e;

    /* renamed from: f */
    private boolean f2958f;

    @Override // android.support.p036v7.p041d.p042a.StateListDrawable, android.support.p036v7.p041d.p042a.DrawableContainer, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // android.support.p036v7.p041d.p042a.StateListDrawable, android.support.p036v7.p041d.p042a.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // android.support.p036v7.p041d.p042a.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean canApplyTheme() {
        return super.canApplyTheme();
    }

    @Override // android.support.p036v7.p041d.p042a.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void draw(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // android.support.p036v7.p041d.p042a.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // android.support.p036v7.p041d.p042a.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getChangingConfigurations() {
        return super.getChangingConfigurations();
    }

    @Override // android.support.p036v7.p041d.p042a.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.support.p036v7.p041d.p042a.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void getHotspotBounds(Rect rect) {
        super.getHotspotBounds(rect);
    }

    @Override // android.support.p036v7.p041d.p042a.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getIntrinsicHeight() {
        return super.getIntrinsicHeight();
    }

    @Override // android.support.p036v7.p041d.p042a.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getIntrinsicWidth() {
        return super.getIntrinsicWidth();
    }

    @Override // android.support.p036v7.p041d.p042a.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // android.support.p036v7.p041d.p042a.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.support.p036v7.p041d.p042a.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // android.support.p036v7.p041d.p042a.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void getOutline(Outline outline) {
        super.getOutline(outline);
    }

    @Override // android.support.p036v7.p041d.p042a.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // android.support.p036v7.p041d.p042a.DrawableContainer, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void invalidateDrawable(Drawable drawable) {
        super.invalidateDrawable(drawable);
    }

    @Override // android.support.p036v7.p041d.p042a.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean isAutoMirrored() {
        return super.isAutoMirrored();
    }

    @Override // android.support.p036v7.p041d.p042a.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean onLayoutDirectionChanged(int i) {
        return super.onLayoutDirectionChanged(i);
    }

    @Override // android.support.p036v7.p041d.p042a.DrawableContainer, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        super.scheduleDrawable(drawable, runnable, j);
    }

    @Override // android.support.p036v7.p041d.p042a.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i) {
        super.setAlpha(i);
    }

    @Override // android.support.p036v7.p041d.p042a.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAutoMirrored(boolean z) {
        super.setAutoMirrored(z);
    }

    @Override // android.support.p036v7.p041d.p042a.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // android.support.p036v7.p041d.p042a.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setDither(boolean z) {
        super.setDither(z);
    }

    @Override // android.support.p036v7.p041d.p042a.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
        super.setHotspot(f, f2);
    }

    @Override // android.support.p036v7.p041d.p042a.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // android.support.p036v7.p041d.p042a.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setTintList(ColorStateList colorStateList) {
        super.setTintList(colorStateList);
    }

    @Override // android.support.p036v7.p041d.p042a.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setTintMode(PorterDuff.Mode mode) {
        super.setTintMode(mode);
    }

    @Override // android.support.p036v7.p041d.p042a.DrawableContainer, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        super.unscheduleDrawable(drawable, runnable);
    }

    public AnimatedStateListDrawableCompat() {
        this(null, null);
    }

    AnimatedStateListDrawableCompat(C0580b bVar, Resources resources) {
        super(null);
        this.f2956d = -1;
        this.f2957e = -1;
        mo23121a(new C0580b(bVar, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }

    /* renamed from: a */
    public static AnimatedStateListDrawableCompat m23182a(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws IOException, XmlPullParserException {
        String name = xmlPullParser.getName();
        if (name.equals("animated-selector")) {
            AnimatedStateListDrawableCompat aVar = new AnimatedStateListDrawableCompat();
            aVar.mo23118b(context, resources, xmlPullParser, attributeSet, theme);
            return aVar;
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid animated-selector tag " + name);
    }

    @Override // android.support.p036v7.p041d.p042a.StateListDrawable
    /* renamed from: b */
    public void mo23118b(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        TypedArray a = TypedArrayUtils.m24416a(resources, theme, attributeSet, C0512a.C0522j.AnimatedStateListDrawableCompat);
        setVisible(a.getBoolean(C0512a.C0522j.AnimatedStateListDrawableCompat_android_visible, true), true);
        m23181a(a);
        m23159a(resources);
        a.recycle();
        m23179c(context, resources, xmlPullParser, attributeSet, theme);
        m23177e();
    }

    @Override // android.support.p036v7.p041d.p042a.DrawableContainer, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (this.f2955c != null && (visible || z2)) {
            if (z) {
                this.f2955c.mo23165a();
            } else {
                jumpToCurrentState();
            }
        }
        return visible;
    }

    @Override // android.support.p036v7.p041d.p042a.DrawableContainer, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        AbstractC0584f fVar = this.f2955c;
        if (fVar != null) {
            fVar.mo23164b();
            this.f2955c = null;
            m23160a(this.f2956d);
            this.f2956d = -1;
            this.f2957e = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p036v7.p041d.p042a.StateListDrawable, android.support.p036v7.p041d.p042a.DrawableContainer, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        int a = this.f2954b.m23172a(iArr);
        boolean z = a != m23155d() && (m23180b(a) || m23160a(a));
        Drawable current = getCurrent();
        return current != null ? z | current.setState(iArr) : z;
    }

    /* renamed from: b */
    private boolean m23180b(int i) {
        int i2;
        int a;
        AbstractC0584f fVar;
        AbstractC0584f fVar2 = this.f2955c;
        if (fVar2 == null) {
            i2 = m23155d();
        } else if (i == this.f2956d) {
            return true;
        } else {
            if (i != this.f2957e || !fVar2.mo23163c()) {
                i2 = this.f2956d;
                fVar2.mo23164b();
            } else {
                fVar2.mo23162d();
                this.f2956d = this.f2957e;
                this.f2957e = i;
                return true;
            }
        }
        this.f2955c = null;
        this.f2957e = -1;
        this.f2956d = -1;
        C0580b bVar = this.f2954b;
        int a2 = bVar.m23175a(i2);
        int a3 = bVar.m23175a(i);
        if (a3 == 0 || a2 == 0 || (a = bVar.m23174a(a2, a3)) < 0) {
            return false;
        }
        boolean c = bVar.m23169c(a2, a3);
        m23160a(a);
        Drawable current = getCurrent();
        if (current instanceof AnimationDrawable) {
            fVar = new C0582d((AnimationDrawable) current, bVar.m23170b(a2, a3), c);
        } else if (current instanceof AnimatedVectorDrawableCompat) {
            fVar = new C0581c((AnimatedVectorDrawableCompat) current);
        } else if (!(current instanceof Animatable)) {
            return false;
        } else {
            fVar = new C0579a((Animatable) current);
        }
        fVar.mo23165a();
        this.f2955c = fVar;
        this.f2957e = i2;
        this.f2956d = i;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AnimatedStateListDrawableCompat.java */
    /* renamed from: android.support.v7.d.a.a$f */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0584f {
        /* renamed from: a */
        public abstract void mo23165a();

        /* renamed from: b */
        public abstract void mo23164b();

        /* renamed from: c */
        public boolean mo23163c() {
            return false;
        }

        /* renamed from: d */
        public void mo23162d() {
        }

        private AbstractC0584f() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AnimatedStateListDrawableCompat.java */
    /* renamed from: android.support.v7.d.a.a$a */
    /* loaded from: classes.dex */
    public static class C0579a extends AbstractC0584f {

        /* renamed from: a */
        private final Animatable f2959a;

        C0579a(Animatable animatable) {
            super();
            this.f2959a = animatable;
        }

        @Override // android.support.p036v7.p041d.p042a.AnimatedStateListDrawableCompat.AbstractC0584f
        /* renamed from: a */
        public void mo23165a() {
            this.f2959a.start();
        }

        @Override // android.support.p036v7.p041d.p042a.AnimatedStateListDrawableCompat.AbstractC0584f
        /* renamed from: b */
        public void mo23164b() {
            this.f2959a.stop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AnimatedStateListDrawableCompat.java */
    /* renamed from: android.support.v7.d.a.a$d */
    /* loaded from: classes.dex */
    public static class C0582d extends AbstractC0584f {

        /* renamed from: a */
        private final ObjectAnimator f2963a;

        /* renamed from: b */
        private final boolean f2964b;

        C0582d(AnimationDrawable animationDrawable, boolean z, boolean z2) {
            super();
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i = z ? numberOfFrames - 1 : 0;
            int i2 = z ? 0 : numberOfFrames - 1;
            C0583e eVar = new C0583e(animationDrawable, z);
            ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i, i2);
            if (Build.VERSION.SDK_INT >= 18) {
                ofInt.setAutoCancel(true);
            }
            ofInt.setDuration(eVar.m23167a());
            ofInt.setInterpolator(eVar);
            this.f2964b = z2;
            this.f2963a = ofInt;
        }

        @Override // android.support.p036v7.p041d.p042a.AnimatedStateListDrawableCompat.AbstractC0584f
        /* renamed from: c */
        public boolean mo23163c() {
            return this.f2964b;
        }

        @Override // android.support.p036v7.p041d.p042a.AnimatedStateListDrawableCompat.AbstractC0584f
        /* renamed from: a */
        public void mo23165a() {
            this.f2963a.start();
        }

        @Override // android.support.p036v7.p041d.p042a.AnimatedStateListDrawableCompat.AbstractC0584f
        /* renamed from: d */
        public void mo23162d() {
            this.f2963a.reverse();
        }

        @Override // android.support.p036v7.p041d.p042a.AnimatedStateListDrawableCompat.AbstractC0584f
        /* renamed from: b */
        public void mo23164b() {
            this.f2963a.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AnimatedStateListDrawableCompat.java */
    /* renamed from: android.support.v7.d.a.a$c */
    /* loaded from: classes.dex */
    public static class C0581c extends AbstractC0584f {

        /* renamed from: a */
        private final AnimatedVectorDrawableCompat f2962a;

        C0581c(AnimatedVectorDrawableCompat cVar) {
            super();
            this.f2962a = cVar;
        }

        @Override // android.support.p036v7.p041d.p042a.AnimatedStateListDrawableCompat.AbstractC0584f
        /* renamed from: a */
        public void mo23165a() {
            this.f2962a.start();
        }

        @Override // android.support.p036v7.p041d.p042a.AnimatedStateListDrawableCompat.AbstractC0584f
        /* renamed from: b */
        public void mo23164b() {
            this.f2962a.stop();
        }
    }

    /* renamed from: a */
    private void m23181a(TypedArray typedArray) {
        C0580b bVar = this.f2954b;
        if (Build.VERSION.SDK_INT >= 21) {
            bVar.f2997f |= typedArray.getChangingConfigurations();
        }
        bVar.m23149a(typedArray.getBoolean(C0512a.C0522j.AnimatedStateListDrawableCompat_android_variablePadding, bVar.f3002k));
        bVar.m23145b(typedArray.getBoolean(C0512a.C0522j.AnimatedStateListDrawableCompat_android_constantSize, bVar.f3005n));
        bVar.m23143c(typedArray.getInt(C0512a.C0522j.AnimatedStateListDrawableCompat_android_enterFadeDuration, bVar.f2985C));
        bVar.m23141d(typedArray.getInt(C0512a.C0522j.AnimatedStateListDrawableCompat_android_exitFadeDuration, bVar.f2986D));
        setDither(typedArray.getBoolean(C0512a.C0522j.AnimatedStateListDrawableCompat_android_dither, bVar.f3017z));
    }

    /* renamed from: e */
    private void m23177e() {
        onStateChange(getState());
    }

    /* renamed from: c */
    private void m23179c(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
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
                        m23176e(context, resources, xmlPullParser, attributeSet, theme);
                    } else if (xmlPullParser.getName().equals("transition")) {
                        m23178d(context, resources, xmlPullParser, attributeSet, theme);
                    }
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: d */
    private int m23178d(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray a = TypedArrayUtils.m24416a(resources, theme, attributeSet, C0512a.C0522j.AnimatedStateListDrawableTransition);
        int resourceId = a.getResourceId(C0512a.C0522j.AnimatedStateListDrawableTransition_android_fromId, -1);
        int resourceId2 = a.getResourceId(C0512a.C0522j.AnimatedStateListDrawableTransition_android_toId, -1);
        int resourceId3 = a.getResourceId(C0512a.C0522j.AnimatedStateListDrawableTransition_android_drawable, -1);
        Drawable b = resourceId3 > 0 ? AppCompatResources.m23187b(context, resourceId3) : null;
        boolean z = a.getBoolean(C0512a.C0522j.AnimatedStateListDrawableTransition_android_reversible, false);
        a.recycle();
        if (b == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
            } else if (xmlPullParser.getName().equals("animated-vector")) {
                b = AnimatedVectorDrawableCompat.m26184a(context, resources, xmlPullParser, attributeSet, theme);
            } else if (Build.VERSION.SDK_INT >= 21) {
                b = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
            } else {
                b = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet);
            }
        }
        if (b == null) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
        } else if (resourceId != -1 && resourceId2 != -1) {
            return this.f2954b.m23173a(resourceId, resourceId2, b, z);
        } else {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires 'fromId' & 'toId' attributes");
        }
    }

    /* renamed from: e */
    private int m23176e(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray a = TypedArrayUtils.m24416a(resources, theme, attributeSet, C0512a.C0522j.AnimatedStateListDrawableItem);
        int resourceId = a.getResourceId(C0512a.C0522j.AnimatedStateListDrawableItem_android_id, 0);
        int resourceId2 = a.getResourceId(C0512a.C0522j.AnimatedStateListDrawableItem_android_drawable, -1);
        Drawable b = resourceId2 > 0 ? AppCompatResources.m23187b(context, resourceId2) : null;
        a.recycle();
        int[] a2 = m23120a(attributeSet);
        if (b == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
            } else if (xmlPullParser.getName().equals("vector")) {
                b = VectorDrawableCompat.m26150a(resources, xmlPullParser, attributeSet, theme);
            } else if (Build.VERSION.SDK_INT >= 21) {
                b = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
            } else {
                b = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet);
            }
        }
        if (b != null) {
            return this.f2954b.m23171a(a2, b, resourceId);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
    }

    @Override // android.support.p036v7.p041d.p042a.StateListDrawable, android.support.p036v7.p041d.p042a.DrawableContainer, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f2958f && super.mutate() == this) {
            this.f2954b.mo23116a();
            this.f2958f = true;
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C0580b mo23117c() {
        return new C0580b(this.f2954b, this, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnimatedStateListDrawableCompat.java */
    /* renamed from: android.support.v7.d.a.a$b */
    /* loaded from: classes.dex */
    public static class C0580b extends StateListDrawable.C0588a {

        /* renamed from: a */
        LongSparseArray<Long> f2960a;

        /* renamed from: b */
        SparseArrayCompat<Integer> f2961b;

        /* renamed from: f */
        private static long m23168f(int i, int i2) {
            return i2 | (i << 32);
        }

        C0580b(C0580b bVar, AnimatedStateListDrawableCompat aVar, Resources resources) {
            super(bVar, aVar, resources);
            if (bVar != null) {
                this.f2960a = bVar.f2960a;
                this.f2961b = bVar.f2961b;
                return;
            }
            this.f2960a = new LongSparseArray<>();
            this.f2961b = new SparseArrayCompat<>();
        }

        @Override // android.support.p036v7.p041d.p042a.StateListDrawable.C0588a, android.support.p036v7.p041d.p042a.DrawableContainer.AbstractC0587b
        /* renamed from: a */
        void mo23116a() {
            this.f2960a = this.f2960a.clone();
            this.f2961b = this.f2961b.clone();
        }

        /* renamed from: a */
        int m23173a(int i, int i2, Drawable drawable, boolean z) {
            int a = super.m23150a(drawable);
            long f = m23168f(i, i2);
            long j = z ? 8589934592L : 0L;
            long j2 = a;
            this.f2960a.m24298c(f, Long.valueOf(j2 | j));
            if (z) {
                this.f2960a.m24298c(m23168f(i2, i), Long.valueOf(4294967296L | j2 | j));
            }
            return a;
        }

        /* renamed from: a */
        int m23171a(int[] iArr, Drawable drawable, int i) {
            int a = super.m23115a(iArr, drawable);
            this.f2961b.m24248b(a, Integer.valueOf(i));
            return a;
        }

        /* renamed from: a */
        int m23172a(int[] iArr) {
            int b = super.m23114b(iArr);
            return b >= 0 ? b : super.m23114b(StateSet.WILD_CARD);
        }

        /* renamed from: a */
        int m23175a(int i) {
            if (i < 0) {
                return 0;
            }
            return this.f2961b.m24251a(i, 0).intValue();
        }

        /* renamed from: a */
        int m23174a(int i, int i2) {
            return (int) this.f2960a.m24306a(m23168f(i, i2), -1L).longValue();
        }

        /* renamed from: b */
        boolean m23170b(int i, int i2) {
            return (this.f2960a.m24306a(m23168f(i, i2), -1L).longValue() & 4294967296L) != 0;
        }

        /* renamed from: c */
        boolean m23169c(int i, int i2) {
            return (this.f2960a.m24306a(m23168f(i, i2), -1L).longValue() & 8589934592L) != 0;
        }

        @Override // android.support.p036v7.p041d.p042a.StateListDrawable.C0588a, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new AnimatedStateListDrawableCompat(this, null);
        }

        @Override // android.support.p036v7.p041d.p042a.StateListDrawable.C0588a, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new AnimatedStateListDrawableCompat(this, resources);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p036v7.p041d.p042a.StateListDrawable, android.support.p036v7.p041d.p042a.DrawableContainer
    /* renamed from: a */
    public void mo23121a(DrawableContainer.AbstractC0587b bVar) {
        super.mo23121a(bVar);
        if (bVar instanceof C0580b) {
            this.f2954b = (C0580b) bVar;
        }
    }

    /* compiled from: AnimatedStateListDrawableCompat.java */
    /* renamed from: android.support.v7.d.a.a$e */
    /* loaded from: classes.dex */
    private static class C0583e implements TimeInterpolator {

        /* renamed from: a */
        private int[] f2965a;

        /* renamed from: b */
        private int f2966b;

        /* renamed from: c */
        private int f2967c;

        C0583e(AnimationDrawable animationDrawable, boolean z) {
            m23166a(animationDrawable, z);
        }

        /* renamed from: a */
        int m23166a(AnimationDrawable animationDrawable, boolean z) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.f2966b = numberOfFrames;
            int[] iArr = this.f2965a;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.f2965a = new int[numberOfFrames];
            }
            int[] iArr2 = this.f2965a;
            int i = 0;
            for (int i2 = 0; i2 < numberOfFrames; i2++) {
                int duration = animationDrawable.getDuration(z ? (numberOfFrames - i2) - 1 : i2);
                iArr2[i2] = duration;
                i += duration;
            }
            this.f2967c = i;
            return i;
        }

        /* renamed from: a */
        int m23167a() {
            return this.f2967c;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            int i = (int) ((f * this.f2967c) + 0.5f);
            int i2 = this.f2966b;
            int[] iArr = this.f2965a;
            int i3 = 0;
            while (i3 < i2 && i >= iArr[i3]) {
                i -= iArr[i3];
                i3++;
            }
            return (i3 / i2) + (i3 < i2 ? i / this.f2967c : 0.0f);
        }
    }
}
