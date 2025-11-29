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
import androidx.appcompat.resources.C0137R;
import androidx.appcompat.widget.ResourceManagerInternal;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.graphics.drawable.TintAwareDrawable;
import androidx.p013b.LongSparseArray;
import androidx.p013b.SparseArrayCompat;
import androidx.vectordrawable.p060a.p061a.AnimatedVectorDrawableCompat;
import androidx.vectordrawable.p060a.p061a.VectorDrawableCompat;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

@SuppressLint({"RestrictedAPI"})
/* renamed from: androidx.appcompat.graphics.drawable.a */
/* loaded from: classes.dex */
public class AnimatedStateListDrawableCompat extends StateListDrawable implements TintAwareDrawable {

    /* renamed from: a */
    private static final String f471a = "a";

    /* renamed from: b */
    private static final String f472b = "transition";

    /* renamed from: c */
    private static final String f473c = "item";

    /* renamed from: d */
    private static final String f474d = ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable";

    /* renamed from: e */
    private static final String f475e = ": <transition> tag requires 'fromId' & 'toId' attributes";

    /* renamed from: f */
    private static final String f476f = ": <item> tag requires a 'drawable' attribute or child tag defining a drawable";

    /* renamed from: g */
    private C0128b f477g;

    /* renamed from: h */
    private AbstractC0132f f478h;

    /* renamed from: i */
    private int f479i;

    /* renamed from: j */
    private int f480j;

    /* renamed from: k */
    private boolean f481k;

    @Override // androidx.appcompat.graphics.drawable.StateListDrawable, androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo43399a(int i) {
        super.mo43399a(i);
    }

    @Override // androidx.appcompat.graphics.drawable.StateListDrawable
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo43354a(int[] iArr, Drawable drawable) {
        super.mo43354a(iArr, drawable);
    }

    @Override // androidx.appcompat.graphics.drawable.StateListDrawable, androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    @RequiresApi(21)
    public /* bridge */ /* synthetic */ void applyTheme(@NonNull Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer
    /* renamed from: b */
    public /* bridge */ /* synthetic */ void mo43394b(int i) {
        super.mo43394b(i);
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

    AnimatedStateListDrawableCompat(@Nullable C0128b bVar, @Nullable Resources resources) {
        super(null);
        this.f479i = -1;
        this.f480j = -1;
        mo43356a(new C0128b(bVar, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }

    @Nullable
    /* renamed from: a */
    public static AnimatedStateListDrawableCompat m43423a(@NonNull Context context, @DrawableRes int i, @Nullable Resources.Theme theme) {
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
                return m43422a(context, resources, (XmlPullParser) xml, asAttributeSet, theme);
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e) {
            Log.e(f471a, "parser error", e);
            return null;
        } catch (XmlPullParserException e2) {
            Log.e(f471a, "parser error", e2);
            return null;
        }
    }

    /* renamed from: a */
    public static AnimatedStateListDrawableCompat m43422a(@NonNull Context context, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws IOException, XmlPullParserException {
        String name = xmlPullParser.getName();
        if (name.equals("animated-selector")) {
            AnimatedStateListDrawableCompat aVar = new AnimatedStateListDrawableCompat();
            aVar.mo43352b(context, resources, xmlPullParser, attributeSet, theme);
            return aVar;
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid animated-selector tag " + name);
    }

    @Override // androidx.appcompat.graphics.drawable.StateListDrawable
    /* renamed from: b */
    public void mo43352b(@NonNull Context context, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        TypedArray a = TypedArrayUtils.m39592a(resources, theme, attributeSet, C0137R.styleable.AnimatedStateListDrawableCompat);
        setVisible(a.getBoolean(C0137R.styleable.AnimatedStateListDrawableCompat_android_visible, true), true);
        m43421a(a);
        m43398a(resources);
        a.recycle();
        m43419c(context, resources, xmlPullParser, attributeSet, theme);
        m43415h();
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (this.f478h != null && (visible || z2)) {
            if (z) {
                this.f478h.mo43404a();
            } else {
                jumpToCurrentState();
            }
        }
        return visible;
    }

    /* renamed from: a */
    public void m43420a(@NonNull int[] iArr, @NonNull Drawable drawable, int i) {
        if (drawable != null) {
            this.f477g.m43410a(iArr, drawable, i);
            onStateChange(getState());
            return;
        }
        throw new IllegalArgumentException("Drawable must not be null");
    }

    /* renamed from: a */
    public <T extends Drawable & Animatable> void m43424a(int i, int i2, @NonNull T t, boolean z) {
        if (t != null) {
            this.f477g.m43412a(i, i2, t, z);
            return;
        }
        throw new IllegalArgumentException("Transition drawable must not be null");
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        AbstractC0132f fVar = this.f478h;
        if (fVar != null) {
            fVar.mo43403b();
            this.f478h = null;
            m43392d(this.f479i);
            this.f479i = -1;
            this.f480j = -1;
        }
    }

    @Override // androidx.appcompat.graphics.drawable.StateListDrawable, androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int a = this.f477g.m43411a(iArr);
        boolean z = a != m43391e() && (m43416g(a) || m43392d(a));
        Drawable current = getCurrent();
        return current != null ? z | current.setState(iArr) : z;
    }

    /* renamed from: g */
    private boolean m43416g(int i) {
        int i2;
        int a;
        AbstractC0132f fVar;
        AbstractC0132f fVar2 = this.f478h;
        if (fVar2 == null) {
            i2 = m43391e();
        } else if (i == this.f479i) {
            return true;
        } else {
            if (i != this.f480j || !fVar2.mo43402c()) {
                i2 = this.f479i;
                fVar2.mo43403b();
            } else {
                fVar2.mo43401d();
                this.f479i = this.f480j;
                this.f480j = i;
                return true;
            }
        }
        this.f478h = null;
        this.f480j = -1;
        this.f479i = -1;
        C0128b bVar = this.f477g;
        int a2 = bVar.m43414a(i2);
        int a3 = bVar.m43414a(i);
        if (a3 == 0 || a2 == 0 || (a = bVar.m43413a(a2, a3)) < 0) {
            return false;
        }
        boolean c = bVar.m43408c(a2, a3);
        m43392d(a);
        Drawable current = getCurrent();
        if (current instanceof AnimationDrawable) {
            fVar = new C0130d((AnimationDrawable) current, bVar.m43409b(a2, a3), c);
        } else if (current instanceof AnimatedVectorDrawableCompat) {
            fVar = new C0129c((AnimatedVectorDrawableCompat) current);
        } else if (!(current instanceof Animatable)) {
            return false;
        } else {
            fVar = new C0127a((Animatable) current);
        }
        fVar.mo43404a();
        this.f478h = fVar;
        this.f480j = i2;
        this.f479i = i;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AnimatedStateListDrawableCompat.java */
    /* renamed from: androidx.appcompat.graphics.drawable.a$f */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0132f {
        /* renamed from: a */
        public abstract void mo43404a();

        /* renamed from: b */
        public abstract void mo43403b();

        /* renamed from: c */
        public boolean mo43402c() {
            return false;
        }

        /* renamed from: d */
        public void mo43401d() {
        }

        private AbstractC0132f() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AnimatedStateListDrawableCompat.java */
    /* renamed from: androidx.appcompat.graphics.drawable.a$a */
    /* loaded from: classes.dex */
    public static class C0127a extends AbstractC0132f {

        /* renamed from: a */
        private final Animatable f482a;

        C0127a(Animatable animatable) {
            super();
            this.f482a = animatable;
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.AbstractC0132f
        /* renamed from: a */
        public void mo43404a() {
            this.f482a.start();
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.AbstractC0132f
        /* renamed from: b */
        public void mo43403b() {
            this.f482a.stop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AnimatedStateListDrawableCompat.java */
    /* renamed from: androidx.appcompat.graphics.drawable.a$d */
    /* loaded from: classes.dex */
    public static class C0130d extends AbstractC0132f {

        /* renamed from: a */
        private final ObjectAnimator f488a;

        /* renamed from: b */
        private final boolean f489b;

        C0130d(AnimationDrawable animationDrawable, boolean z, boolean z2) {
            super();
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i = z ? numberOfFrames - 1 : 0;
            int i2 = z ? 0 : numberOfFrames - 1;
            C0131e eVar = new C0131e(animationDrawable, z);
            ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i, i2);
            if (Build.VERSION.SDK_INT >= 18) {
                ofInt.setAutoCancel(true);
            }
            ofInt.setDuration(eVar.m43406a());
            ofInt.setInterpolator(eVar);
            this.f489b = z2;
            this.f488a = ofInt;
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.AbstractC0132f
        /* renamed from: c */
        public boolean mo43402c() {
            return this.f489b;
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.AbstractC0132f
        /* renamed from: a */
        public void mo43404a() {
            this.f488a.start();
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.AbstractC0132f
        /* renamed from: d */
        public void mo43401d() {
            this.f488a.reverse();
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.AbstractC0132f
        /* renamed from: b */
        public void mo43403b() {
            this.f488a.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AnimatedStateListDrawableCompat.java */
    /* renamed from: androidx.appcompat.graphics.drawable.a$c */
    /* loaded from: classes.dex */
    public static class C0129c extends AbstractC0132f {

        /* renamed from: a */
        private final AnimatedVectorDrawableCompat f487a;

        C0129c(AnimatedVectorDrawableCompat cVar) {
            super();
            this.f487a = cVar;
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.AbstractC0132f
        /* renamed from: a */
        public void mo43404a() {
            this.f487a.start();
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.AbstractC0132f
        /* renamed from: b */
        public void mo43403b() {
            this.f487a.stop();
        }
    }

    /* renamed from: a */
    private void m43421a(TypedArray typedArray) {
        C0128b bVar = this.f477g;
        if (Build.VERSION.SDK_INT >= 21) {
            bVar.f524f |= typedArray.getChangingConfigurations();
        }
        bVar.m43385a(typedArray.getBoolean(C0137R.styleable.AnimatedStateListDrawableCompat_android_variablePadding, bVar.f529k));
        bVar.m43381b(typedArray.getBoolean(C0137R.styleable.AnimatedStateListDrawableCompat_android_constantSize, bVar.f532n));
        bVar.m43379c(typedArray.getInt(C0137R.styleable.AnimatedStateListDrawableCompat_android_enterFadeDuration, bVar.f512C));
        bVar.m43377d(typedArray.getInt(C0137R.styleable.AnimatedStateListDrawableCompat_android_exitFadeDuration, bVar.f513D));
        setDither(typedArray.getBoolean(C0137R.styleable.AnimatedStateListDrawableCompat_android_dither, bVar.f544z));
    }

    /* renamed from: h */
    private void m43415h() {
        onStateChange(getState());
    }

    /* renamed from: c */
    private void m43419c(@NonNull Context context, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next != 1) {
                int depth2 = xmlPullParser.getDepth();
                if (depth2 < depth && next == 3) {
                    return;
                }
                if (next == 2 && depth2 <= depth) {
                    if (xmlPullParser.getName().equals(f473c)) {
                        m43417e(context, resources, xmlPullParser, attributeSet, theme);
                    } else if (xmlPullParser.getName().equals(f472b)) {
                        m43418d(context, resources, xmlPullParser, attributeSet, theme);
                    }
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: d */
    private int m43418d(@NonNull Context context, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray a = TypedArrayUtils.m39592a(resources, theme, attributeSet, C0137R.styleable.AnimatedStateListDrawableTransition);
        int resourceId = a.getResourceId(C0137R.styleable.AnimatedStateListDrawableTransition_android_fromId, -1);
        int resourceId2 = a.getResourceId(C0137R.styleable.AnimatedStateListDrawableTransition_android_toId, -1);
        int resourceId3 = a.getResourceId(C0137R.styleable.AnimatedStateListDrawableTransition_android_drawable, -1);
        Drawable a2 = resourceId3 > 0 ? ResourceManagerInternal.m42388a().m42384a(context, resourceId3) : null;
        boolean z = a.getBoolean(C0137R.styleable.AnimatedStateListDrawableTransition_android_reversible, false);
        a.recycle();
        if (a2 == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + f474d);
            } else if (xmlPullParser.getName().equals("animated-vector")) {
                a2 = AnimatedVectorDrawableCompat.m35369a(context, resources, xmlPullParser, attributeSet, theme);
            } else if (Build.VERSION.SDK_INT >= 21) {
                a2 = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
            } else {
                a2 = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet);
            }
        }
        if (a2 == null) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + f474d);
        } else if (resourceId != -1 && resourceId2 != -1) {
            return this.f477g.m43412a(resourceId, resourceId2, a2, z);
        } else {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + f475e);
        }
    }

    /* renamed from: e */
    private int m43417e(@NonNull Context context, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray a = TypedArrayUtils.m39592a(resources, theme, attributeSet, C0137R.styleable.AnimatedStateListDrawableItem);
        int resourceId = a.getResourceId(C0137R.styleable.AnimatedStateListDrawableItem_android_id, 0);
        int resourceId2 = a.getResourceId(C0137R.styleable.AnimatedStateListDrawableItem_android_drawable, -1);
        Drawable a2 = resourceId2 > 0 ? ResourceManagerInternal.m42388a().m42384a(context, resourceId2) : null;
        a.recycle();
        int[] a3 = m43357a(attributeSet);
        if (a2 == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + f476f);
            } else if (xmlPullParser.getName().equals("vector")) {
                a2 = VectorDrawableCompat.m35328a(resources, xmlPullParser, attributeSet, theme);
            } else if (Build.VERSION.SDK_INT >= 21) {
                a2 = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
            } else {
                a2 = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet);
            }
        }
        if (a2 != null) {
            return this.f477g.m43410a(a3, a2, resourceId);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + f476f);
    }

    @Override // androidx.appcompat.graphics.drawable.StateListDrawable, androidx.appcompat.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f481k && super.mutate() == this) {
            this.f477g.mo43345a();
            this.f481k = true;
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C0128b mo43350d() {
        return new C0128b(this.f477g, this, null);
    }

    @Override // androidx.appcompat.graphics.drawable.StateListDrawable, androidx.appcompat.graphics.drawable.DrawableContainer
    /* renamed from: b */
    void mo43353b() {
        super.mo43353b();
        this.f481k = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnimatedStateListDrawableCompat.java */
    /* renamed from: androidx.appcompat.graphics.drawable.a$b */
    /* loaded from: classes.dex */
    public static class C0128b extends StateListDrawable.C0136a {

        /* renamed from: M */
        private static final long f483M = 4294967296L;

        /* renamed from: N */
        private static final long f484N = 8589934592L;

        /* renamed from: a */
        LongSparseArray<Long> f485a;

        /* renamed from: b */
        SparseArrayCompat<Integer> f486b;

        /* renamed from: f */
        private static long m43407f(int i, int i2) {
            return i2 | (i << 32);
        }

        C0128b(@Nullable C0128b bVar, @NonNull AnimatedStateListDrawableCompat aVar, @Nullable Resources resources) {
            super(bVar, aVar, resources);
            if (bVar != null) {
                this.f485a = bVar.f485a;
                this.f486b = bVar.f486b;
                return;
            }
            this.f485a = new LongSparseArray<>();
            this.f486b = new SparseArrayCompat<>();
        }

        @Override // androidx.appcompat.graphics.drawable.StateListDrawable.C0136a, androidx.appcompat.graphics.drawable.DrawableContainer.AbstractC0135b
        /* renamed from: a */
        void mo43345a() {
            this.f485a = this.f485a.clone();
            this.f486b = this.f486b.clone();
        }

        /* renamed from: a */
        int m43412a(int i, int i2, @NonNull Drawable drawable, boolean z) {
            int a = super.m43386a(drawable);
            long f = m43407f(i, i2);
            long j = z ? 8589934592L : 0L;
            long j2 = a;
            this.f485a.m42244f(f, Long.valueOf(j2 | j));
            if (z) {
                this.f485a.m42244f(m43407f(i2, i), Long.valueOf(4294967296L | j2 | j));
            }
            return a;
        }

        /* renamed from: a */
        int m43410a(@NonNull int[] iArr, @NonNull Drawable drawable, int i) {
            int a = super.m43344a(iArr, drawable);
            this.f486b.m42181d(a, Integer.valueOf(i));
            return a;
        }

        /* renamed from: a */
        int m43411a(@NonNull int[] iArr) {
            int b = super.m43343b(iArr);
            return b >= 0 ? b : super.m43343b(StateSet.WILD_CARD);
        }

        /* renamed from: a */
        int m43414a(int i) {
            if (i < 0) {
                return 0;
            }
            return this.f486b.m42194a(i, 0).intValue();
        }

        /* renamed from: a */
        int m43413a(int i, int i2) {
            return (int) this.f485a.m42263a(m43407f(i, i2), -1L).longValue();
        }

        /* renamed from: b */
        boolean m43409b(int i, int i2) {
            return (this.f485a.m42263a(m43407f(i, i2), -1L).longValue() & 4294967296L) != 0;
        }

        /* renamed from: c */
        boolean m43408c(int i, int i2) {
            return (this.f485a.m42263a(m43407f(i, i2), -1L).longValue() & 8589934592L) != 0;
        }

        @Override // androidx.appcompat.graphics.drawable.StateListDrawable.C0136a, android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return new AnimatedStateListDrawableCompat(this, null);
        }

        @Override // androidx.appcompat.graphics.drawable.StateListDrawable.C0136a, android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(Resources resources) {
            return new AnimatedStateListDrawableCompat(this, resources);
        }
    }

    @Override // androidx.appcompat.graphics.drawable.StateListDrawable, androidx.appcompat.graphics.drawable.DrawableContainer
    /* renamed from: a */
    void mo43356a(@NonNull DrawableContainer.AbstractC0135b bVar) {
        super.mo43356a(bVar);
        if (bVar instanceof C0128b) {
            this.f477g = (C0128b) bVar;
        }
    }

    /* compiled from: AnimatedStateListDrawableCompat.java */
    /* renamed from: androidx.appcompat.graphics.drawable.a$e */
    /* loaded from: classes.dex */
    private static class C0131e implements TimeInterpolator {

        /* renamed from: a */
        private int[] f490a;

        /* renamed from: b */
        private int f491b;

        /* renamed from: c */
        private int f492c;

        C0131e(AnimationDrawable animationDrawable, boolean z) {
            m43405a(animationDrawable, z);
        }

        /* renamed from: a */
        int m43405a(AnimationDrawable animationDrawable, boolean z) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.f491b = numberOfFrames;
            int[] iArr = this.f490a;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.f490a = new int[numberOfFrames];
            }
            int[] iArr2 = this.f490a;
            int i = 0;
            for (int i2 = 0; i2 < numberOfFrames; i2++) {
                int duration = animationDrawable.getDuration(z ? (numberOfFrames - i2) - 1 : i2);
                iArr2[i2] = duration;
                i += duration;
            }
            this.f492c = i;
            return i;
        }

        /* renamed from: a */
        int m43406a() {
            return this.f492c;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            int i = (int) ((f * this.f492c) + 0.5f);
            int i2 = this.f491b;
            int[] iArr = this.f490a;
            int i3 = 0;
            while (i3 < i2 && i >= iArr[i3]) {
                i -= iArr[i3];
                i3++;
            }
            return (i3 / i2) + (i3 < i2 ? i / this.f492c : 0.0f);
        }
    }
}
