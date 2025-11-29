package android.support.graphics.drawable;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0213ak;
import android.support.annotation.AbstractC0242p;
import android.support.graphics.drawable.AbstractC0491b;
import android.support.p019v4.content.res.ResourcesCompat;
import android.support.p019v4.content.res.TypedArrayUtils;
import android.support.p019v4.graphics.drawable.DrawableCompat;
import android.support.p019v4.util.ArrayMap;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes3.dex */
public class AnimatedVectorDrawableCompat extends AbstractC0499g implements AbstractC0491b {

    /* renamed from: e */
    private static final String f2077e = "AnimatedVDCompat";

    /* renamed from: f */
    private static final String f2078f = "animated-vector";

    /* renamed from: g */
    private static final String f2079g = "target";

    /* renamed from: h */
    private static final boolean f2080h = false;

    /* renamed from: a */
    C0476b f2081a;

    /* renamed from: b */
    ArrayList<AbstractC0491b.AbstractC0492a> f2082b;

    /* renamed from: c */
    final Drawable.Callback f2083c;

    /* renamed from: i */
    private C0475a f2084i;

    /* renamed from: j */
    private Context f2085j;

    /* renamed from: k */
    private ArgbEvaluator f2086k;

    /* renamed from: l */
    private Animator.AnimatorListener f2087l;

    @Override // android.support.graphics.drawable.AbstractC0499g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // android.support.graphics.drawable.AbstractC0499g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ ColorFilter getColorFilter() {
        return super.getColorFilter();
    }

    @Override // android.support.graphics.drawable.AbstractC0499g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.support.graphics.drawable.AbstractC0499g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // android.support.graphics.drawable.AbstractC0499g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.support.graphics.drawable.AbstractC0499g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // android.support.graphics.drawable.AbstractC0499g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // android.support.graphics.drawable.AbstractC0499g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // android.support.graphics.drawable.AbstractC0499g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.support.graphics.drawable.AbstractC0499g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i) {
        super.setChangingConfigurations(i);
    }

    @Override // android.support.graphics.drawable.AbstractC0499g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i, PorterDuff.Mode mode) {
        super.setColorFilter(i, mode);
    }

    @Override // android.support.graphics.drawable.AbstractC0499g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z) {
        super.setFilterBitmap(z);
    }

    @Override // android.support.graphics.drawable.AbstractC0499g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
        super.setHotspot(f, f2);
    }

    @Override // android.support.graphics.drawable.AbstractC0499g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // android.support.graphics.drawable.AbstractC0499g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    AnimatedVectorDrawableCompat() {
        this(null, null, null);
    }

    private AnimatedVectorDrawableCompat(@AbstractC0209ag Context context) {
        this(context, null, null);
    }

    private AnimatedVectorDrawableCompat(@AbstractC0209ag Context context, @AbstractC0209ag C0475a aVar, @AbstractC0209ag Resources resources) {
        this.f2086k = null;
        this.f2087l = null;
        this.f2082b = null;
        this.f2083c = new Drawable.Callback() { // from class: android.support.graphics.drawable.AnimatedVectorDrawableCompat.1
            @Override // android.graphics.drawable.Drawable.Callback
            public void invalidateDrawable(Drawable drawable) {
                AnimatedVectorDrawableCompat.this.invalidateSelf();
            }

            @Override // android.graphics.drawable.Drawable.Callback
            public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
                AnimatedVectorDrawableCompat.this.scheduleSelf(runnable, j);
            }

            @Override // android.graphics.drawable.Drawable.Callback
            public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
                AnimatedVectorDrawableCompat.this.unscheduleSelf(runnable);
            }
        };
        this.f2085j = context;
        if (aVar != null) {
            this.f2084i = aVar;
        } else {
            this.f2084i = new C0475a(context, aVar, this.f2083c, resources);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (this.f2275d != null) {
            this.f2275d.mutate();
        }
        return this;
    }

    @AbstractC0209ag
    /* renamed from: a */
    public static AnimatedVectorDrawableCompat m71027a(@AbstractC0208af Context context, @AbstractC0242p int i) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            AnimatedVectorDrawableCompat animatedVectorDrawableCompat = new AnimatedVectorDrawableCompat(context);
            animatedVectorDrawableCompat.f2275d = ResourcesCompat.getDrawable(context.getResources(), i, context.getTheme());
            animatedVectorDrawableCompat.f2275d.setCallback(animatedVectorDrawableCompat.f2083c);
            animatedVectorDrawableCompat.f2081a = new C0476b(animatedVectorDrawableCompat.f2275d.getConstantState());
            return animatedVectorDrawableCompat;
        }
        try {
            XmlResourceParser xml = context.getResources().getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            while (true) {
                next = xml.next();
                if (next == 2 || next == 1) {
                    break;
                }
            }
            if (next == 2) {
                return m71026a(context, context.getResources(), xml, asAttributeSet, context.getTheme());
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e) {
            Log.e(f2077e, "parser error", e);
            return null;
        } catch (XmlPullParserException e2) {
            Log.e(f2077e, "parser error", e2);
            return null;
        }
    }

    /* renamed from: a */
    public static AnimatedVectorDrawableCompat m71026a(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        AnimatedVectorDrawableCompat animatedVectorDrawableCompat = new AnimatedVectorDrawableCompat(context);
        animatedVectorDrawableCompat.inflate(resources, xmlPullParser, attributeSet, theme);
        return animatedVectorDrawableCompat;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f2275d == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new C0476b(this.f2275d.getConstantState());
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        if (this.f2275d != null) {
            return this.f2275d.getChangingConfigurations();
        }
        return super.getChangingConfigurations() | this.f2084i.f2090a;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f2275d != null) {
            this.f2275d.draw(canvas);
            return;
        }
        this.f2084i.f2091b.draw(canvas);
        if (this.f2084i.f2092c.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.support.graphics.drawable.AbstractC0499g, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        if (this.f2275d != null) {
            this.f2275d.setBounds(rect);
        } else {
            this.f2084i.f2091b.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        if (this.f2275d != null) {
            return this.f2275d.setState(iArr);
        }
        return this.f2084i.f2091b.setState(iArr);
    }

    @Override // android.support.graphics.drawable.AbstractC0499g, android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        if (this.f2275d != null) {
            return this.f2275d.setLevel(i);
        }
        return this.f2084i.f2091b.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        if (this.f2275d != null) {
            return DrawableCompat.getAlpha(this.f2275d);
        }
        return this.f2084i.f2091b.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.f2275d != null) {
            this.f2275d.setAlpha(i);
        } else {
            this.f2084i.f2091b.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f2275d != null) {
            this.f2275d.setColorFilter(colorFilter);
        } else {
            this.f2084i.f2091b.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable, android.support.p019v4.graphics.drawable.TintAwareDrawable
    public void setTint(int i) {
        if (this.f2275d != null) {
            DrawableCompat.setTint(this.f2275d, i);
        } else {
            this.f2084i.f2091b.setTint(i);
        }
    }

    @Override // android.graphics.drawable.Drawable, android.support.p019v4.graphics.drawable.TintAwareDrawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.f2275d != null) {
            DrawableCompat.setTintList(this.f2275d, colorStateList);
        } else {
            this.f2084i.f2091b.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable, android.support.p019v4.graphics.drawable.TintAwareDrawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.f2275d != null) {
            DrawableCompat.setTintMode(this.f2275d, mode);
        } else {
            this.f2084i.f2091b.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        if (this.f2275d != null) {
            return this.f2275d.setVisible(z, z2);
        }
        this.f2084i.f2091b.setVisible(z, z2);
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (this.f2275d != null) {
            return this.f2275d.isStateful();
        }
        return this.f2084i.f2091b.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        if (this.f2275d != null) {
            return this.f2275d.getOpacity();
        }
        return this.f2084i.f2091b.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f2275d != null) {
            return this.f2275d.getIntrinsicWidth();
        }
        return this.f2084i.f2091b.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f2275d != null) {
            return this.f2275d.getIntrinsicHeight();
        }
        return this.f2084i.f2091b.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        if (this.f2275d != null) {
            return DrawableCompat.isAutoMirrored(this.f2275d);
        }
        return this.f2084i.f2091b.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        if (this.f2275d != null) {
            DrawableCompat.setAutoMirrored(this.f2275d, z);
        } else {
            this.f2084i.f2091b.setAutoMirrored(z);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        if (this.f2275d != null) {
            DrawableCompat.inflate(this.f2275d, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (f2078f.equals(name)) {
                    TypedArray obtainAttributes = TypedArrayUtils.obtainAttributes(resources, theme, attributeSet, C0490a.f2191L);
                    int resourceId = obtainAttributes.getResourceId(0, 0);
                    if (resourceId != 0) {
                        VectorDrawableCompat a = VectorDrawableCompat.m71015a(resources, resourceId, theme);
                        a.m71009a(false);
                        a.setCallback(this.f2083c);
                        if (this.f2084i.f2091b != null) {
                            this.f2084i.f2091b.setCallback(null);
                        }
                        this.f2084i.f2091b = a;
                    }
                    obtainAttributes.recycle();
                } else if (f2079g.equals(name)) {
                    TypedArray obtainAttributes2 = resources.obtainAttributes(attributeSet, C0490a.f2193N);
                    String string = obtainAttributes2.getString(0);
                    int resourceId2 = obtainAttributes2.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f2085j;
                        if (context != null) {
                            m71022a(string, C0495d.m70963a(context, resourceId2));
                        } else {
                            obtainAttributes2.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                    }
                    obtainAttributes2.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        this.f2084i.m71019a();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }

    @Override // android.support.graphics.drawable.AbstractC0499g, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        if (this.f2275d != null) {
            DrawableCompat.applyTheme(this.f2275d, theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        if (this.f2275d != null) {
            return DrawableCompat.canApplyTheme(this.f2275d);
        }
        return false;
    }

    @AbstractC0213ak(m72229a = 24)
    /* renamed from: android.support.graphics.drawable.AnimatedVectorDrawableCompat$b */
    /* loaded from: classes3.dex */
    private static class C0476b extends Drawable.ConstantState {

        /* renamed from: a */
        private final Drawable.ConstantState f2095a;

        public C0476b(Drawable.ConstantState constantState) {
            this.f2095a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            AnimatedVectorDrawableCompat animatedVectorDrawableCompat = new AnimatedVectorDrawableCompat();
            animatedVectorDrawableCompat.f2275d = this.f2095a.newDrawable();
            animatedVectorDrawableCompat.f2275d.setCallback(animatedVectorDrawableCompat.f2083c);
            return animatedVectorDrawableCompat;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            AnimatedVectorDrawableCompat animatedVectorDrawableCompat = new AnimatedVectorDrawableCompat();
            animatedVectorDrawableCompat.f2275d = this.f2095a.newDrawable(resources);
            animatedVectorDrawableCompat.f2275d.setCallback(animatedVectorDrawableCompat.f2083c);
            return animatedVectorDrawableCompat;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            AnimatedVectorDrawableCompat animatedVectorDrawableCompat = new AnimatedVectorDrawableCompat();
            animatedVectorDrawableCompat.f2275d = this.f2095a.newDrawable(resources, theme);
            animatedVectorDrawableCompat.f2275d.setCallback(animatedVectorDrawableCompat.f2083c);
            return animatedVectorDrawableCompat;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f2095a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f2095a.getChangingConfigurations();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.graphics.drawable.AnimatedVectorDrawableCompat$a */
    /* loaded from: classes3.dex */
    public static class C0475a extends Drawable.ConstantState {

        /* renamed from: a */
        int f2090a;

        /* renamed from: b */
        VectorDrawableCompat f2091b;

        /* renamed from: c */
        AnimatorSet f2092c;

        /* renamed from: d */
        ArrayList<Animator> f2093d;

        /* renamed from: e */
        ArrayMap<Animator, String> f2094e;

        public C0475a(Context context, C0475a aVar, Drawable.Callback callback, Resources resources) {
            if (aVar != null) {
                this.f2090a = aVar.f2090a;
                VectorDrawableCompat vectorDrawableCompat = aVar.f2091b;
                if (vectorDrawableCompat != null) {
                    Drawable.ConstantState constantState = vectorDrawableCompat.getConstantState();
                    if (resources != null) {
                        this.f2091b = (VectorDrawableCompat) constantState.newDrawable(resources);
                    } else {
                        this.f2091b = (VectorDrawableCompat) constantState.newDrawable();
                    }
                    this.f2091b = (VectorDrawableCompat) this.f2091b.mutate();
                    this.f2091b.setCallback(callback);
                    this.f2091b.setBounds(aVar.f2091b.getBounds());
                    this.f2091b.m71009a(false);
                }
                ArrayList<Animator> arrayList = aVar.f2093d;
                if (arrayList != null) {
                    int size = arrayList.size();
                    this.f2093d = new ArrayList<>(size);
                    this.f2094e = new ArrayMap<>(size);
                    for (int i = 0; i < size; i++) {
                        Animator animator = aVar.f2093d.get(i);
                        Animator clone = animator.clone();
                        String str = aVar.f2094e.get(animator);
                        clone.setTarget(this.f2091b.m71010a(str));
                        this.f2093d.add(clone);
                        this.f2094e.put(clone, str);
                    }
                    m71019a();
                }
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f2090a;
        }

        /* renamed from: a */
        public void m71019a() {
            if (this.f2092c == null) {
                this.f2092c = new AnimatorSet();
            }
            this.f2092c.playTogether(this.f2093d);
        }
    }

    /* renamed from: a */
    private void m71028a(Animator animator) {
        ArrayList<Animator> childAnimations;
        if ((animator instanceof AnimatorSet) && (childAnimations = ((AnimatorSet) animator).getChildAnimations()) != null) {
            for (int i = 0; i < childAnimations.size(); i++) {
                m71028a(childAnimations.get(i));
            }
        }
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            String propertyName = objectAnimator.getPropertyName();
            if ("fillColor".equals(propertyName) || "strokeColor".equals(propertyName)) {
                if (this.f2086k == null) {
                    this.f2086k = new ArgbEvaluator();
                }
                objectAnimator.setEvaluator(this.f2086k);
            }
        }
    }

    /* renamed from: a */
    private void m71022a(String str, Animator animator) {
        animator.setTarget(this.f2084i.f2091b.m71010a(str));
        if (Build.VERSION.SDK_INT < 21) {
            m71028a(animator);
        }
        if (this.f2084i.f2093d == null) {
            this.f2084i.f2093d = new ArrayList<>();
            this.f2084i.f2094e = new ArrayMap<>();
        }
        this.f2084i.f2093d.add(animator);
        this.f2084i.f2094e.put(animator, str);
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        if (this.f2275d != null) {
            return ((AnimatedVectorDrawable) this.f2275d).isRunning();
        }
        return this.f2084i.f2092c.isRunning();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.f2275d != null) {
            ((AnimatedVectorDrawable) this.f2275d).start();
        } else if (!this.f2084i.f2092c.isStarted()) {
            this.f2084i.f2092c.start();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.f2275d != null) {
            ((AnimatedVectorDrawable) this.f2275d).stop();
        } else {
            this.f2084i.f2092c.end();
        }
    }

    @AbstractC0213ak(m72229a = 23)
    /* renamed from: a */
    private static boolean m71025a(AnimatedVectorDrawable animatedVectorDrawable, AbstractC0491b.AbstractC0492a aVar) {
        return animatedVectorDrawable.unregisterAnimationCallback(aVar.m70972a());
    }

    @Override // android.support.graphics.drawable.AbstractC0491b
    public void registerAnimationCallback(@AbstractC0208af AbstractC0491b.AbstractC0492a aVar) {
        if (this.f2275d != null) {
            m71021b((AnimatedVectorDrawable) this.f2275d, aVar);
        } else if (aVar != null) {
            if (this.f2082b == null) {
                this.f2082b = new ArrayList<>();
            }
            if (!this.f2082b.contains(aVar)) {
                this.f2082b.add(aVar);
                if (this.f2087l == null) {
                    this.f2087l = new AnimatorListenerAdapter() { // from class: android.support.graphics.drawable.AnimatedVectorDrawableCompat.2
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationStart(Animator animator) {
                            ArrayList arrayList = new ArrayList(AnimatedVectorDrawableCompat.this.f2082b);
                            int size = arrayList.size();
                            for (int i = 0; i < size; i++) {
                                ((AbstractC0491b.AbstractC0492a) arrayList.get(i)).m70971a(AnimatedVectorDrawableCompat.this);
                            }
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator) {
                            ArrayList arrayList = new ArrayList(AnimatedVectorDrawableCompat.this.f2082b);
                            int size = arrayList.size();
                            for (int i = 0; i < size; i++) {
                                ((AbstractC0491b.AbstractC0492a) arrayList.get(i)).m70970b(AnimatedVectorDrawableCompat.this);
                            }
                        }
                    };
                }
                this.f2084i.f2092c.addListener(this.f2087l);
            }
        }
    }

    @AbstractC0213ak(m72229a = 23)
    /* renamed from: b */
    private static void m71021b(@AbstractC0208af AnimatedVectorDrawable animatedVectorDrawable, @AbstractC0208af AbstractC0491b.AbstractC0492a aVar) {
        animatedVectorDrawable.registerAnimationCallback(aVar.m70972a());
    }

    /* renamed from: a */
    private void m71029a() {
        if (this.f2087l != null) {
            this.f2084i.f2092c.removeListener(this.f2087l);
            this.f2087l = null;
        }
    }

    @Override // android.support.graphics.drawable.AbstractC0491b
    public boolean unregisterAnimationCallback(@AbstractC0208af AbstractC0491b.AbstractC0492a aVar) {
        if (this.f2275d != null) {
            m71025a((AnimatedVectorDrawable) this.f2275d, aVar);
        }
        ArrayList<AbstractC0491b.AbstractC0492a> arrayList = this.f2082b;
        if (arrayList == null || aVar == null) {
            return false;
        }
        boolean remove = arrayList.remove(aVar);
        if (this.f2082b.size() == 0) {
            m71029a();
        }
        return remove;
    }

    @Override // android.support.graphics.drawable.AbstractC0491b
    public void clearAnimationCallbacks() {
        if (this.f2275d != null) {
            ((AnimatedVectorDrawable) this.f2275d).clearAnimationCallbacks();
            return;
        }
        m71029a();
        ArrayList<AbstractC0491b.AbstractC0492a> arrayList = this.f2082b;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    /* renamed from: a */
    public static void m71023a(Drawable drawable, AbstractC0491b.AbstractC0492a aVar) {
        if (drawable != null && aVar != null && (drawable instanceof Animatable)) {
            if (Build.VERSION.SDK_INT >= 24) {
                m71021b((AnimatedVectorDrawable) drawable, aVar);
            } else {
                ((AnimatedVectorDrawableCompat) drawable).registerAnimationCallback(aVar);
            }
        }
    }

    /* renamed from: b */
    public static boolean m71020b(Drawable drawable, AbstractC0491b.AbstractC0492a aVar) {
        if (drawable == null || aVar == null || !(drawable instanceof Animatable)) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            return m71025a((AnimatedVectorDrawable) drawable, aVar);
        }
        return ((AnimatedVectorDrawableCompat) drawable).unregisterAnimationCallback(aVar);
    }

    /* renamed from: a */
    public static void m71024a(Drawable drawable) {
        if (drawable != null && (drawable instanceof Animatable)) {
            if (Build.VERSION.SDK_INT >= 24) {
                ((AnimatedVectorDrawable) drawable).clearAnimationCallbacks();
            } else {
                ((AnimatedVectorDrawableCompat) drawable).clearAnimationCallbacks();
            }
        }
    }
}
