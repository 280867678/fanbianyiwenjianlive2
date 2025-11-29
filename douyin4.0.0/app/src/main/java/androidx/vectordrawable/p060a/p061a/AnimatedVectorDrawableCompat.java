package androidx.vectordrawable.p060a.p061a;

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
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.p013b.ArrayMap;
import androidx.vectordrawable.p060a.p061a.Animatable2Compat;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: androidx.vectordrawable.a.a.c */
/* loaded from: classes.dex */
public class AnimatedVectorDrawableCompat extends VectorDrawableCommon implements Animatable2Compat {

    /* renamed from: e */
    private static final String f8981e = "AnimatedVDCompat";

    /* renamed from: f */
    private static final String f8982f = "animated-vector";

    /* renamed from: g */
    private static final String f8983g = "target";

    /* renamed from: h */
    private static final boolean f8984h = false;

    /* renamed from: a */
    C1209b f8985a;

    /* renamed from: b */
    ArrayList<Animatable2Compat.AbstractC1204a> f8986b;

    /* renamed from: c */
    final Drawable.Callback f8987c;

    /* renamed from: i */
    private C1208a f8988i;

    /* renamed from: j */
    private Context f8989j;

    /* renamed from: k */
    private ArgbEvaluator f8990k;

    /* renamed from: l */
    private Animator.AnimatorListener f8991l;

    @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i) {
        super.setChangingConfigurations(i);
    }

    @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i, PorterDuff.Mode mode) {
        super.setColorFilter(i, mode);
    }

    @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z) {
        super.setFilterBitmap(z);
    }

    @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
        super.setHotspot(f, f2);
    }

    @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    AnimatedVectorDrawableCompat() {
        this(null, null, null);
    }

    private AnimatedVectorDrawableCompat(@Nullable Context context) {
        this(context, null, null);
    }

    private AnimatedVectorDrawableCompat(@Nullable Context context, @Nullable C1208a aVar, @Nullable Resources resources) {
        this.f8990k = null;
        this.f8991l = null;
        this.f8986b = null;
        this.f8987c = new Drawable.Callback() { // from class: androidx.vectordrawable.a.a.c.1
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
        this.f8989j = context;
        if (aVar != null) {
            this.f8988i = aVar;
        } else {
            this.f8988i = new C1208a(context, aVar, this.f8987c, resources);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (this.f9016d != null) {
            this.f9016d.mutate();
        }
        return this;
    }

    @Nullable
    /* renamed from: a */
    public static AnimatedVectorDrawableCompat m35370a(@NonNull Context context, @DrawableRes int i) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            AnimatedVectorDrawableCompat cVar = new AnimatedVectorDrawableCompat(context);
            cVar.f9016d = ResourcesCompat.m39601a(context.getResources(), i, context.getTheme());
            cVar.f9016d.setCallback(cVar.f8987c);
            cVar.f8985a = new C1209b(cVar.f9016d.getConstantState());
            return cVar;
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
                return m35369a(context, context.getResources(), xml, asAttributeSet, context.getTheme());
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e) {
            Log.e(f8981e, "parser error", e);
            return null;
        } catch (XmlPullParserException e2) {
            Log.e(f8981e, "parser error", e2);
            return null;
        }
    }

    /* renamed from: a */
    public static AnimatedVectorDrawableCompat m35369a(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        AnimatedVectorDrawableCompat cVar = new AnimatedVectorDrawableCompat(context);
        cVar.inflate(resources, xmlPullParser, attributeSet, theme);
        return cVar;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f9016d == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new C1209b(this.f9016d.getConstantState());
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        if (this.f9016d != null) {
            return this.f9016d.getChangingConfigurations();
        }
        return super.getChangingConfigurations() | this.f8988i.f8994a;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f9016d != null) {
            this.f9016d.draw(canvas);
            return;
        }
        this.f8988i.f8995b.draw(canvas);
        if (this.f8988i.f8996c.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCommon, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        if (this.f9016d != null) {
            this.f9016d.setBounds(rect);
        } else {
            this.f8988i.f8995b.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        if (this.f9016d != null) {
            return this.f9016d.setState(iArr);
        }
        return this.f8988i.f8995b.setState(iArr);
    }

    @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCommon, android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        if (this.f9016d != null) {
            return this.f9016d.setLevel(i);
        }
        return this.f8988i.f8995b.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        if (this.f9016d != null) {
            return DrawableCompat.m39480c(this.f9016d);
        }
        return this.f8988i.f8995b.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.f9016d != null) {
            this.f9016d.setAlpha(i);
        } else {
            this.f8988i.f8995b.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f9016d != null) {
            this.f9016d.setColorFilter(colorFilter);
        } else {
            this.f8988i.f8995b.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        if (this.f9016d != null) {
            return DrawableCompat.m39478e(this.f9016d);
        }
        return this.f8988i.f8995b.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTint(int i) {
        if (this.f9016d != null) {
            DrawableCompat.m39489a(this.f9016d, i);
        } else {
            this.f8988i.f8995b.setTint(i);
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.f9016d != null) {
            DrawableCompat.m39487a(this.f9016d, colorStateList);
        } else {
            this.f8988i.f8995b.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.f9016d != null) {
            DrawableCompat.m39484a(this.f9016d, mode);
        } else {
            this.f8988i.f8995b.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        if (this.f9016d != null) {
            return this.f9016d.setVisible(z, z2);
        }
        this.f8988i.f8995b.setVisible(z, z2);
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (this.f9016d != null) {
            return this.f9016d.isStateful();
        }
        return this.f8988i.f8995b.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        if (this.f9016d != null) {
            return this.f9016d.getOpacity();
        }
        return this.f8988i.f8995b.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f9016d != null) {
            return this.f9016d.getIntrinsicWidth();
        }
        return this.f8988i.f8995b.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f9016d != null) {
            return this.f9016d.getIntrinsicHeight();
        }
        return this.f8988i.f8995b.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        if (this.f9016d != null) {
            return DrawableCompat.m39482b(this.f9016d);
        }
        return this.f8988i.f8995b.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        if (this.f9016d != null) {
            DrawableCompat.m39483a(this.f9016d, z);
        } else {
            this.f8988i.f8995b.setAutoMirrored(z);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        if (this.f9016d != null) {
            DrawableCompat.m39485a(this.f9016d, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (f8982f.equals(name)) {
                    TypedArray a = TypedArrayUtils.m39592a(resources, theme, attributeSet, AndroidResources.f8913M);
                    int resourceId = a.getResourceId(0, 0);
                    if (resourceId != 0) {
                        VectorDrawableCompat a2 = VectorDrawableCompat.m35329a(resources, resourceId, theme);
                        a2.m35323a(false);
                        a2.setCallback(this.f8987c);
                        if (this.f8988i.f8995b != null) {
                            this.f8988i.f8995b.setCallback(null);
                        }
                        this.f8988i.f8995b = a2;
                    }
                    a.recycle();
                } else if (f8983g.equals(name)) {
                    TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, AndroidResources.f8915O);
                    String string = obtainAttributes.getString(0);
                    int resourceId2 = obtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f8989j;
                        if (context != null) {
                            m35365a(string, AnimatorInflaterCompat.m35354a(context, resourceId2));
                        } else {
                            obtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                    }
                    obtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        this.f8988i.m35361a();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }

    @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        if (this.f9016d != null) {
            DrawableCompat.m39486a(this.f9016d, theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        if (this.f9016d != null) {
            return DrawableCompat.m39479d(this.f9016d);
        }
        return false;
    }

    /* compiled from: AnimatedVectorDrawableCompat.java */
    @RequiresApi(24)
    /* renamed from: androidx.vectordrawable.a.a.c$b */
    /* loaded from: classes.dex */
    private static class C1209b extends Drawable.ConstantState {

        /* renamed from: a */
        private final Drawable.ConstantState f8999a;

        public C1209b(Drawable.ConstantState constantState) {
            this.f8999a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            AnimatedVectorDrawableCompat cVar = new AnimatedVectorDrawableCompat();
            cVar.f9016d = this.f8999a.newDrawable();
            cVar.f9016d.setCallback(cVar.f8987c);
            return cVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            AnimatedVectorDrawableCompat cVar = new AnimatedVectorDrawableCompat();
            cVar.f9016d = this.f8999a.newDrawable(resources);
            cVar.f9016d.setCallback(cVar.f8987c);
            return cVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            AnimatedVectorDrawableCompat cVar = new AnimatedVectorDrawableCompat();
            cVar.f9016d = this.f8999a.newDrawable(resources, theme);
            cVar.f9016d.setCallback(cVar.f8987c);
            return cVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f8999a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f8999a.getChangingConfigurations();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AnimatedVectorDrawableCompat.java */
    /* renamed from: androidx.vectordrawable.a.a.c$a */
    /* loaded from: classes.dex */
    public static class C1208a extends Drawable.ConstantState {

        /* renamed from: a */
        int f8994a;

        /* renamed from: b */
        VectorDrawableCompat f8995b;

        /* renamed from: c */
        AnimatorSet f8996c;

        /* renamed from: d */
        ArrayList<Animator> f8997d;

        /* renamed from: e */
        ArrayMap<Animator, String> f8998e;

        public C1208a(Context context, C1208a aVar, Drawable.Callback callback, Resources resources) {
            if (aVar != null) {
                this.f8994a = aVar.f8994a;
                VectorDrawableCompat iVar = aVar.f8995b;
                if (iVar != null) {
                    Drawable.ConstantState constantState = iVar.getConstantState();
                    if (resources != null) {
                        this.f8995b = (VectorDrawableCompat) constantState.newDrawable(resources);
                    } else {
                        this.f8995b = (VectorDrawableCompat) constantState.newDrawable();
                    }
                    this.f8995b = (VectorDrawableCompat) this.f8995b.mutate();
                    this.f8995b.setCallback(callback);
                    this.f8995b.setBounds(aVar.f8995b.getBounds());
                    this.f8995b.m35323a(false);
                }
                ArrayList<Animator> arrayList = aVar.f8997d;
                if (arrayList != null) {
                    int size = arrayList.size();
                    this.f8997d = new ArrayList<>(size);
                    this.f8998e = new ArrayMap<>(size);
                    for (int i = 0; i < size; i++) {
                        Animator animator = aVar.f8997d.get(i);
                        Animator clone = animator.clone();
                        String str = aVar.f8998e.get(animator);
                        clone.setTarget(this.f8995b.m35324a(str));
                        this.f8997d.add(clone);
                        this.f8998e.put(clone, str);
                    }
                    m35361a();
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
            return this.f8994a;
        }

        /* renamed from: a */
        public void m35361a() {
            if (this.f8996c == null) {
                this.f8996c = new AnimatorSet();
            }
            this.f8996c.playTogether(this.f8997d);
        }
    }

    /* renamed from: a */
    private void m35371a(Animator animator) {
        ArrayList<Animator> childAnimations;
        if ((animator instanceof AnimatorSet) && (childAnimations = ((AnimatorSet) animator).getChildAnimations()) != null) {
            for (int i = 0; i < childAnimations.size(); i++) {
                m35371a(childAnimations.get(i));
            }
        }
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            String propertyName = objectAnimator.getPropertyName();
            if ("fillColor".equals(propertyName) || "strokeColor".equals(propertyName)) {
                if (this.f8990k == null) {
                    this.f8990k = new ArgbEvaluator();
                }
                objectAnimator.setEvaluator(this.f8990k);
            }
        }
    }

    /* renamed from: a */
    private void m35365a(String str, Animator animator) {
        animator.setTarget(this.f8988i.f8995b.m35324a(str));
        if (Build.VERSION.SDK_INT < 21) {
            m35371a(animator);
        }
        if (this.f8988i.f8997d == null) {
            this.f8988i.f8997d = new ArrayList<>();
            this.f8988i.f8998e = new ArrayMap<>();
        }
        this.f8988i.f8997d.add(animator);
        this.f8988i.f8998e.put(animator, str);
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        if (this.f9016d != null) {
            return ((AnimatedVectorDrawable) this.f9016d).isRunning();
        }
        return this.f8988i.f8996c.isRunning();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.f9016d != null) {
            ((AnimatedVectorDrawable) this.f9016d).start();
        } else if (!this.f8988i.f8996c.isStarted()) {
            this.f8988i.f8996c.start();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.f9016d != null) {
            ((AnimatedVectorDrawable) this.f9016d).stop();
        } else {
            this.f8988i.f8996c.end();
        }
    }

    @RequiresApi(23)
    /* renamed from: a */
    private static boolean m35368a(AnimatedVectorDrawable animatedVectorDrawable, Animatable2Compat.AbstractC1204a aVar) {
        return animatedVectorDrawable.unregisterAnimationCallback(aVar.m35374a());
    }

    @Override // androidx.vectordrawable.p060a.p061a.Animatable2Compat
    /* renamed from: a */
    public void mo27725a(@NonNull Animatable2Compat.AbstractC1204a aVar) {
        if (this.f9016d != null) {
            m35363b((AnimatedVectorDrawable) this.f9016d, aVar);
        } else if (aVar != null) {
            if (this.f8986b == null) {
                this.f8986b = new ArrayList<>();
            }
            if (!this.f8986b.contains(aVar)) {
                this.f8986b.add(aVar);
                if (this.f8991l == null) {
                    this.f8991l = new AnimatorListenerAdapter() { // from class: androidx.vectordrawable.a.a.c.2
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationStart(Animator animator) {
                            ArrayList arrayList = new ArrayList(AnimatedVectorDrawableCompat.this.f8986b);
                            int size = arrayList.size();
                            for (int i = 0; i < size; i++) {
                                ((Animatable2Compat.AbstractC1204a) arrayList.get(i)).m35373a(AnimatedVectorDrawableCompat.this);
                            }
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator) {
                            ArrayList arrayList = new ArrayList(AnimatedVectorDrawableCompat.this.f8986b);
                            int size = arrayList.size();
                            for (int i = 0; i < size; i++) {
                                ((Animatable2Compat.AbstractC1204a) arrayList.get(i)).m35372b(AnimatedVectorDrawableCompat.this);
                            }
                        }
                    };
                }
                this.f8988i.f8996c.addListener(this.f8991l);
            }
        }
    }

    @RequiresApi(23)
    /* renamed from: b */
    private static void m35363b(@NonNull AnimatedVectorDrawable animatedVectorDrawable, @NonNull Animatable2Compat.AbstractC1204a aVar) {
        animatedVectorDrawable.registerAnimationCallback(aVar.m35374a());
    }

    /* renamed from: b */
    private void m35364b() {
        if (this.f8991l != null) {
            this.f8988i.f8996c.removeListener(this.f8991l);
            this.f8991l = null;
        }
    }

    @Override // androidx.vectordrawable.p060a.p061a.Animatable2Compat
    /* renamed from: b */
    public boolean mo27721b(@NonNull Animatable2Compat.AbstractC1204a aVar) {
        if (this.f9016d != null) {
            m35368a((AnimatedVectorDrawable) this.f9016d, aVar);
        }
        ArrayList<Animatable2Compat.AbstractC1204a> arrayList = this.f8986b;
        if (arrayList == null || aVar == null) {
            return false;
        }
        boolean remove = arrayList.remove(aVar);
        if (this.f8986b.size() == 0) {
            m35364b();
        }
        return remove;
    }

    @Override // androidx.vectordrawable.p060a.p061a.Animatable2Compat
    /* renamed from: a */
    public void mo27727a() {
        if (this.f9016d != null) {
            ((AnimatedVectorDrawable) this.f9016d).clearAnimationCallbacks();
            return;
        }
        m35364b();
        ArrayList<Animatable2Compat.AbstractC1204a> arrayList = this.f8986b;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    /* renamed from: a */
    public static void m35366a(Drawable drawable, Animatable2Compat.AbstractC1204a aVar) {
        if (drawable != null && aVar != null && (drawable instanceof Animatable)) {
            if (Build.VERSION.SDK_INT >= 24) {
                m35363b((AnimatedVectorDrawable) drawable, aVar);
            } else {
                ((AnimatedVectorDrawableCompat) drawable).mo27725a(aVar);
            }
        }
    }

    /* renamed from: b */
    public static boolean m35362b(Drawable drawable, Animatable2Compat.AbstractC1204a aVar) {
        if (drawable == null || aVar == null || !(drawable instanceof Animatable)) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            return m35368a((AnimatedVectorDrawable) drawable, aVar);
        }
        return ((AnimatedVectorDrawableCompat) drawable).mo27721b(aVar);
    }

    /* renamed from: a */
    public static void m35367a(Drawable drawable) {
        if (drawable instanceof Animatable) {
            if (Build.VERSION.SDK_INT >= 24) {
                ((AnimatedVectorDrawable) drawable).clearAnimationCallbacks();
            } else {
                ((AnimatedVectorDrawableCompat) drawable).mo27727a();
            }
        }
    }
}
