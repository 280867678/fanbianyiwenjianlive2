package androidx.appcompat.graphics.drawable;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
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
import android.util.AttributeSet;
import android.util.Log;
import android.util.StateSet;
import android.util.Xml;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.graphics.drawable.DrawableContainer;
import androidx.appcompat.graphics.drawable.StateListDrawable;
import androidx.appcompat.resources.C0133R;
import androidx.appcompat.widget.ResourceManagerInternal;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.graphics.drawable.TintAwareDrawable;
import androidx.p013b.LongSparseArray;
import androidx.p013b.SparseArrayCompat;
import androidx.vectordrawable.p058a.p059a.AnimatedVectorDrawableCompat;
import androidx.vectordrawable.p058a.p059a.VectorDrawableCompat;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

@SuppressLint({"RestrictedAPI"})
/* renamed from: androidx.appcompat.graphics.drawable.a */
/* loaded from: classes.dex */
public class AnimatedStateListDrawableCompat extends StateListDrawable implements TintAwareDrawable {

    /* renamed from: a */
    private static final String f472a = "a";

    /* renamed from: b */
    private static final String f473b = "transition";

    /* renamed from: c */
    private static final String f474c = "item";

    /* renamed from: d */
    private static final String f475d = ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable";

    /* renamed from: e */
    private static final String f476e = ": <transition> tag requires 'fromId' & 'toId' attributes";

    /* renamed from: f */
    private static final String f477f = ": <item> tag requires a 'drawable' attribute or child tag defining a drawable";

    /* renamed from: g */
    private C0124b f478g;

    /* renamed from: h */
    private AbstractC0128f f479h;

    /* renamed from: i */
    private int f480i;

    /* renamed from: j */
    private int f481j;

    /* renamed from: k */
    private boolean f482k;

    @Override // androidx.appcompat.graphics.drawable.StateListDrawable, androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo38475a(int i) {
        super.mo38475a(i);
    }

    @Override // androidx.appcompat.graphics.drawable.StateListDrawable
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo38430a(int[] iArr, Drawable drawable) {
        super.mo38430a(iArr, drawable);
    }

    @Override // androidx.appcompat.graphics.drawable.StateListDrawable, androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    @RequiresApi(21)
    public /* bridge */ /* synthetic */ void applyTheme(@NonNull Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer
    /* renamed from: b */
    public /* bridge */ /* synthetic */ void mo38470b(int i) {
        super.mo38470b(i);
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    @RequiresApi(21)
    public /* bridge */ /* synthetic */ boolean canApplyTheme() {
        return super.canApplyTheme();
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getChangingConfigurations() {
        return super.getChangingConfigurations();
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    @NonNull
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void getHotspotBounds(@NonNull Rect rect) {
        super.getHotspotBounds(rect);
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getIntrinsicHeight() {
        return super.getIntrinsicHeight();
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getIntrinsicWidth() {
        return super.getIntrinsicWidth();
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    @RequiresApi(21)
    public /* bridge */ /* synthetic */ void getOutline(@NonNull Outline outline) {
        super.getOutline(outline);
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(@NonNull Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void invalidateDrawable(@NonNull Drawable drawable) {
        super.invalidateDrawable(drawable);
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean isAutoMirrored() {
        return super.isAutoMirrored();
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean onLayoutDirectionChanged(int i) {
        return super.onLayoutDirectionChanged(i);
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j) {
        super.scheduleDrawable(drawable, runnable, j);
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i) {
        super.setAlpha(i);
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAutoMirrored(boolean z) {
        super.setAutoMirrored(z);
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setDither(boolean z) {
        super.setDither(z);
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
        super.setHotspot(f, f2);
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public /* bridge */ /* synthetic */ void setTintList(ColorStateList colorStateList) {
        super.setTintList(colorStateList);
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public /* bridge */ /* synthetic */ void setTintMode(@NonNull PorterDuff.Mode mode) {
        super.setTintMode(mode);
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        super.unscheduleDrawable(drawable, runnable);
    }

    public AnimatedStateListDrawableCompat() {
        this(null, null);
    }

    AnimatedStateListDrawableCompat(@Nullable C0124b bVar, @Nullable Resources resources) {
        super(null);
        this.f480i = -1;
        this.f481j = -1;
        mo38432a(new C0124b(bVar, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }

    @Nullable
    /* renamed from: a */
    public static AnimatedStateListDrawableCompat m38499a(@NonNull Context context, @DrawableRes int i, @Nullable Resources.Theme theme) {
        int next;
        try {
            Resources resources = context.getResources();
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            while (true) {
                next = xml.next();
                if (next == 2 || next == 1) {
                    break;
                }
            }
            if (next == 2) {
                return m38498a(context, resources, (XmlPullParser) xml, asAttributeSet, theme);
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e) {
            Log.e(f472a, "parser error", e);
            return null;
        } catch (XmlPullParserException e2) {
            Log.e(f472a, "parser error", e2);
            return null;
        }
    }

    /* renamed from: a */
    public static AnimatedStateListDrawableCompat m38498a(@NonNull Context context, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws IOException, XmlPullParserException {
        String name = xmlPullParser.getName();
        if (name.equals("animated-selector")) {
            AnimatedStateListDrawableCompat aVar = new AnimatedStateListDrawableCompat();
            aVar.mo38428b(context, resources, xmlPullParser, attributeSet, theme);
            return aVar;
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid animated-selector tag " + name);
    }

    @Override // androidx.appcompat.graphics.drawable.StateListDrawable
    /* renamed from: b */
    public void mo38428b(@NonNull Context context, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        TypedArray a = TypedArrayUtils.m35802a(resources, theme, attributeSet, C0133R.styleable.AnimatedStateListDrawableCompat);
        setVisible(a.getBoolean(C0133R.styleable.AnimatedStateListDrawableCompat_android_visible, true), true);
        m38497a(a);
        m38474a(resources);
        a.recycle();
        m38495c(context, resources, xmlPullParser, attributeSet, theme);
        m38491h();
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (this.f479h != null && (visible || z2)) {
            if (z) {
                this.f479h.mo38480a();
            } else {
                jumpToCurrentState();
            }
        }
        return visible;
    }

    /* renamed from: a */
    public void m38496a(@NonNull int[] iArr, @NonNull Drawable drawable, int i) {
        if (drawable != null) {
            this.f478g.m38486a(iArr, drawable, i);
            onStateChange(getState());
            return;
        }
        throw new IllegalArgumentException("Drawable must not be null");
    }

    /* renamed from: a */
    public <T extends Drawable & Animatable> void m38500a(int i, int i2, @NonNull T t, boolean z) {
        if (t != null) {
            this.f478g.m38488a(i, i2, t, z);
            return;
        }
        throw new IllegalArgumentException("Transition drawable must not be null");
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        AbstractC0128f fVar = this.f479h;
        if (fVar != null) {
            fVar.mo38479b();
            this.f479h = null;
            m38468d(this.f480i);
            this.f480i = -1;
            this.f481j = -1;
        }
    }

    @Override // androidx.appcompat.graphics.drawable.StateListDrawable, androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int a = this.f478g.m38487a(iArr);
        boolean z = a != m38467e() && (m38492g(a) || m38468d(a));
        Drawable current = getCurrent();
        return current != null ? z | current.setState(iArr) : z;
    }

    /* renamed from: g */
    private boolean m38492g(int i) {
        int i2;
        int a;
        AbstractC0128f fVar;
        AbstractC0128f fVar2 = this.f479h;
        if (fVar2 == null) {
            i2 = m38467e();
        } else if (i == this.f480i) {
            return true;
        } else {
            if (i != this.f481j || !fVar2.mo38478c()) {
                i2 = this.f480i;
                fVar2.mo38479b();
            } else {
                fVar2.mo38477d();
                this.f480i = this.f481j;
                this.f481j = i;
                return true;
            }
        }
        this.f479h = null;
        this.f481j = -1;
        this.f480i = -1;
        C0124b bVar = this.f478g;
        int a2 = bVar.m38490a(i2);
        int a3 = bVar.m38490a(i);
        if (a3 == 0 || a2 == 0 || (a = bVar.m38489a(a2, a3)) < 0) {
            return false;
        }
        boolean c = bVar.m38484c(a2, a3);
        m38468d(a);
        Drawable current = getCurrent();
        if (current instanceof AnimationDrawable) {
            fVar = new C0126d((AnimationDrawable) current, bVar.m38485b(a2, a3), c);
        } else if (current instanceof AnimatedVectorDrawableCompat) {
            fVar = new C0125c((AnimatedVectorDrawableCompat) current);
        } else if (!(current instanceof Animatable)) {
            return false;
        } else {
            fVar = new C0123a((Animatable) current);
        }
        fVar.mo38480a();
        this.f479h = fVar;
        this.f481j = i2;
        this.f480i = i;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AnimatedStateListDrawableCompat.java */
    /* renamed from: androidx.appcompat.graphics.drawable.a$f */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0128f {
        /* renamed from: a */
        public abstract void mo38480a();

        /* renamed from: b */
        public abstract void mo38479b();

        /* renamed from: c */
        public boolean mo38478c() {
            return false;
        }

        /* renamed from: d */
        public void mo38477d() {
        }

        private AbstractC0128f() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AnimatedStateListDrawableCompat.java */
    /* renamed from: androidx.appcompat.graphics.drawable.a$a */
    /* loaded from: classes.dex */
    public static class C0123a extends AbstractC0128f {

        /* renamed from: a */
        private final Animatable f483a;

        C0123a(Animatable animatable) {
            super();
            this.f483a = animatable;
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.AbstractC0128f
        /* renamed from: a */
        public void mo38480a() {
            this.f483a.start();
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.AbstractC0128f
        /* renamed from: b */
        public void mo38479b() {
            this.f483a.stop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AnimatedStateListDrawableCompat.java */
    /* renamed from: androidx.appcompat.graphics.drawable.a$d */
    /* loaded from: classes.dex */
    public static class C0126d extends AbstractC0128f {

        /* renamed from: a */
        private final ObjectAnimator f489a;

        /* renamed from: b */
        private final boolean f490b;

        C0126d(AnimationDrawable animationDrawable, boolean z, boolean z2) {
            super();
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i = z ? numberOfFrames - 1 : 0;
            int i2 = z ? 0 : numberOfFrames - 1;
            C0127e eVar = new C0127e(animationDrawable, z);
            ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i, i2);
            if (Build.VERSION.SDK_INT >= 18) {
                ofInt.setAutoCancel(true);
            }
            ofInt.setDuration(eVar.m38482a());
            ofInt.setInterpolator(eVar);
            this.f490b = z2;
            this.f489a = ofInt;
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.AbstractC0128f
        /* renamed from: c */
        public boolean mo38478c() {
            return this.f490b;
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.AbstractC0128f
        /* renamed from: a */
        public void mo38480a() {
            this.f489a.start();
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.AbstractC0128f
        /* renamed from: d */
        public void mo38477d() {
            this.f489a.reverse();
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.AbstractC0128f
        /* renamed from: b */
        public void mo38479b() {
            this.f489a.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AnimatedStateListDrawableCompat.java */
    /* renamed from: androidx.appcompat.graphics.drawable.a$c */
    /* loaded from: classes.dex */
    public static class C0125c extends AbstractC0128f {

        /* renamed from: a */
        private final AnimatedVectorDrawableCompat f488a;

        C0125c(AnimatedVectorDrawableCompat cVar) {
            super();
            this.f488a = cVar;
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.AbstractC0128f
        /* renamed from: a */
        public void mo38480a() {
            this.f488a.start();
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.AbstractC0128f
        /* renamed from: b */
        public void mo38479b() {
            this.f488a.stop();
        }
    }

    /* renamed from: a */
    private void m38497a(TypedArray typedArray) {
        C0124b bVar = this.f478g;
        if (Build.VERSION.SDK_INT >= 21) {
            bVar.f526f |= typedArray.getChangingConfigurations();
        }
        bVar.m38461a(typedArray.getBoolean(C0133R.styleable.AnimatedStateListDrawableCompat_android_variablePadding, bVar.f531k));
        bVar.m38457b(typedArray.getBoolean(C0133R.styleable.AnimatedStateListDrawableCompat_android_constantSize, bVar.f534n));
        bVar.m38455c(typedArray.getInt(C0133R.styleable.AnimatedStateListDrawableCompat_android_enterFadeDuration, bVar.f514C));
        bVar.m38453d(typedArray.getInt(C0133R.styleable.AnimatedStateListDrawableCompat_android_exitFadeDuration, bVar.f515D));
        setDither(typedArray.getBoolean(C0133R.styleable.AnimatedStateListDrawableCompat_android_dither, bVar.f546z));
    }

    /* renamed from: h */
    private void m38491h() {
        onStateChange(getState());
    }

    /* renamed from: c */
    private void m38495c(@NonNull Context context, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next != 1) {
                int depth2 = xmlPullParser.getDepth();
                if (depth2 < depth && next == 3) {
                    return;
                }
                if (next == 2 && depth2 <= depth) {
                    if (xmlPullParser.getName().equals(f474c)) {
                        m38493e(context, resources, xmlPullParser, attributeSet, theme);
                    } else if (xmlPullParser.getName().equals(f473b)) {
                        m38494d(context, resources, xmlPullParser, attributeSet, theme);
                    }
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: d */
    private int m38494d(@NonNull Context context, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray a = TypedArrayUtils.m35802a(resources, theme, attributeSet, C0133R.styleable.AnimatedStateListDrawableTransition);
        int resourceId = a.getResourceId(C0133R.styleable.AnimatedStateListDrawableTransition_android_fromId, -1);
        int resourceId2 = a.getResourceId(C0133R.styleable.AnimatedStateListDrawableTransition_android_toId, -1);
        int resourceId3 = a.getResourceId(C0133R.styleable.AnimatedStateListDrawableTransition_android_drawable, -1);
        Drawable a2 = resourceId3 > 0 ? ResourceManagerInternal.m37468a().m37464a(context, resourceId3) : null;
        boolean z = a.getBoolean(C0133R.styleable.AnimatedStateListDrawableTransition_android_reversible, false);
        a.recycle();
        if (a2 == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + f475d);
            } else if (xmlPullParser.getName().equals("animated-vector")) {
                a2 = AnimatedVectorDrawableCompat.m31383a(context, resources, xmlPullParser, attributeSet, theme);
            } else if (Build.VERSION.SDK_INT >= 21) {
                a2 = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
            } else {
                a2 = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet);
            }
        }
        if (a2 == null) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + f475d);
        } else if (resourceId != -1 && resourceId2 != -1) {
            return this.f478g.m38488a(resourceId, resourceId2, a2, z);
        } else {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + f476e);
        }
    }

    /* renamed from: e */
    private int m38493e(@NonNull Context context, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray a = TypedArrayUtils.m35802a(resources, theme, attributeSet, C0133R.styleable.AnimatedStateListDrawableItem);
        int resourceId = a.getResourceId(C0133R.styleable.AnimatedStateListDrawableItem_android_id, 0);
        int resourceId2 = a.getResourceId(C0133R.styleable.AnimatedStateListDrawableItem_android_drawable, -1);
        Drawable a2 = resourceId2 > 0 ? ResourceManagerInternal.m37468a().m37464a(context, resourceId2) : null;
        a.recycle();
        int[] a3 = m38433a(attributeSet);
        if (a2 == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + f477f);
            } else if (xmlPullParser.getName().equals("vector")) {
                a2 = VectorDrawableCompat.m31342a(resources, xmlPullParser, attributeSet, theme);
            } else if (Build.VERSION.SDK_INT >= 21) {
                a2 = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
            } else {
                a2 = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet);
            }
        }
        if (a2 != null) {
            return this.f478g.m38486a(a3, a2, resourceId);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + f477f);
    }

    @Override // androidx.appcompat.graphics.drawable.StateListDrawable, androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f482k && super.mutate() == this) {
            this.f478g.mo38421a();
            this.f482k = true;
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C0124b mo38426d() {
        return new C0124b(this.f478g, this, null);
    }

    @Override // androidx.appcompat.graphics.drawable.StateListDrawable, androidx.appcompat.graphics.drawable.DrawableContainer
    /* renamed from: b */
    void mo38429b() {
        super.mo38429b();
        this.f482k = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnimatedStateListDrawableCompat.java */
    /* renamed from: androidx.appcompat.graphics.drawable.a$b */
    /* loaded from: classes.dex */
    public static class C0124b extends StateListDrawable.C0132a {

        /* renamed from: M */
        private static final long f484M = 4294967296L;

        /* renamed from: N */
        private static final long f485N = 8589934592L;

        /* renamed from: a */
        LongSparseArray<Long> f486a;

        /* renamed from: b */
        SparseArrayCompat<Integer> f487b;

        /* renamed from: f */
        private static long m38483f(int i, int i2) {
            return i2 | (i << 32);
        }

        C0124b(@Nullable C0124b bVar, @NonNull AnimatedStateListDrawableCompat aVar, @Nullable Resources resources) {
            super(bVar, aVar, resources);
            if (bVar != null) {
                this.f486a = bVar.f486a;
                this.f487b = bVar.f487b;
                return;
            }
            this.f486a = new LongSparseArray<>();
            this.f487b = new SparseArrayCompat<>();
        }

        @Override // androidx.appcompat.graphics.drawable.StateListDrawable.C0132a, androidx.appcompat.graphics.drawable.DrawableContainer.AbstractC0131b
        /* renamed from: a */
        void mo38421a() {
            this.f486a = this.f486a.clone();
            this.f487b = this.f487b.clone();
        }

        /* renamed from: a */
        int m38488a(int i, int i2, @NonNull Drawable drawable, boolean z) {
            int a = super.m38462a(drawable);
            long f = m38483f(i, i2);
            long j = z ? 8589934592L : 0L;
            long j2 = a;
            this.f486a.m37322f(f, Long.valueOf(j2 | j));
            if (z) {
                this.f486a.m37322f(m38483f(i2, i), Long.valueOf(4294967296L | j2 | j));
            }
            return a;
        }

        /* renamed from: a */
        int m38486a(@NonNull int[] iArr, @NonNull Drawable drawable, int i) {
            int a = super.m38420a(iArr, drawable);
            this.f487b.m37259d(a, Integer.valueOf(i));
            return a;
        }

        /* renamed from: a */
        int m38487a(@NonNull int[] iArr) {
            int b = super.m38419b(iArr);
            return b >= 0 ? b : super.m38419b(StateSet.WILD_CARD);
        }

        /* renamed from: a */
        int m38490a(int i) {
            if (i < 0) {
                return 0;
            }
            return this.f487b.m37272a(i, 0).intValue();
        }

        /* renamed from: a */
        int m38489a(int i, int i2) {
            return (int) this.f486a.m37341a(m38483f(i, i2), -1L).longValue();
        }

        /* renamed from: b */
        boolean m38485b(int i, int i2) {
            return (this.f486a.m37341a(m38483f(i, i2), -1L).longValue() & 4294967296L) != 0;
        }

        /* renamed from: c */
        boolean m38484c(int i, int i2) {
            return (this.f486a.m37341a(m38483f(i, i2), -1L).longValue() & 8589934592L) != 0;
        }

        @Override // androidx.appcompat.graphics.drawable.StateListDrawable.C0132a, android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return new AnimatedStateListDrawableCompat(this, null);
        }

        @Override // androidx.appcompat.graphics.drawable.StateListDrawable.C0132a, android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(Resources resources) {
            return new AnimatedStateListDrawableCompat(this, resources);
        }
    }

    @Override // androidx.appcompat.graphics.drawable.StateListDrawable, androidx.appcompat.graphics.drawable.DrawableContainer
    /* renamed from: a */
    void mo38432a(@NonNull DrawableContainer.AbstractC0131b bVar) {
        super.mo38432a(bVar);
        if (bVar instanceof C0124b) {
            this.f478g = (C0124b) bVar;
        }
    }

    /* compiled from: AnimatedStateListDrawableCompat.java */
    /* renamed from: androidx.appcompat.graphics.drawable.a$e */
    /* loaded from: classes.dex */
    private static class C0127e implements TimeInterpolator {

        /* renamed from: a */
        private int[] f491a;

        /* renamed from: b */
        private int f492b;

        /* renamed from: c */
        private int f493c;

        C0127e(AnimationDrawable animationDrawable, boolean z) {
            m38481a(animationDrawable, z);
        }

        /* renamed from: a */
        int m38481a(AnimationDrawable animationDrawable, boolean z) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.f492b = numberOfFrames;
            int[] iArr = this.f491a;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.f491a = new int[numberOfFrames];
            }
            int[] iArr2 = this.f491a;
            int i = 0;
            for (int i2 = 0; i2 < numberOfFrames; i2++) {
                int duration = animationDrawable.getDuration(z ? (numberOfFrames - i2) - 1 : i2);
                iArr2[i2] = duration;
                i += duration;
            }
            this.f493c = i;
            return i;
        }

        /* renamed from: a */
        int m38482a() {
            return this.f493c;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            int i = (int) ((f * this.f493c) + 0.5f);
            int i2 = this.f492b;
            int[] iArr = this.f491a;
            int i3 = 0;
            while (i3 < i2 && i >= iArr[i3]) {
                i -= iArr[i3];
                i3++;
            }
            return (i3 / i2) + (i3 < i2 ? i / this.f493c : 0.0f);
        }
    }
}
