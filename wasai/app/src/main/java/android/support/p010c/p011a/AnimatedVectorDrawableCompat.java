package android.support.p010c.p011a;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.p010c.p011a.Animatable2Compat;
import android.support.p025v4.content.p030a.TypedArrayUtils;
import android.support.p025v4.graphics.drawable.DrawableCompat;
import android.support.p025v4.p033f.ArrayMap;
import android.util.AttributeSet;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: android.support.c.a.c */
/* loaded from: classes.dex */
public class AnimatedVectorDrawableCompat extends VectorDrawableCommon implements Animatable2Compat {

    /* renamed from: a */
    ArrayList<Animatable2Compat.AbstractC0028a> f92a;

    /* renamed from: b */
    final Drawable.Callback f93b;

    /* renamed from: d */
    private C0030a f94d;

    /* renamed from: e */
    private Context f95e;

    /* renamed from: f */
    private ArgbEvaluator f96f;

    /* renamed from: g */
    private Animator.AnimatorListener f97g;

    @Override // android.support.p010c.p011a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // android.support.p010c.p011a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ ColorFilter getColorFilter() {
        return super.getColorFilter();
    }

    @Override // android.support.p010c.p011a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.support.p010c.p011a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // android.support.p010c.p011a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.support.p010c.p011a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // android.support.p010c.p011a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // android.support.p010c.p011a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // android.support.p010c.p011a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.support.p010c.p011a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i) {
        super.setChangingConfigurations(i);
    }

    @Override // android.support.p010c.p011a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i, PorterDuff.Mode mode) {
        super.setColorFilter(i, mode);
    }

    @Override // android.support.p010c.p011a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z) {
        super.setFilterBitmap(z);
    }

    @Override // android.support.p010c.p011a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
        super.setHotspot(f, f2);
    }

    @Override // android.support.p010c.p011a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // android.support.p010c.p011a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    AnimatedVectorDrawableCompat() {
        this(null, null, null);
    }

    private AnimatedVectorDrawableCompat(Context context) {
        this(context, null, null);
    }

    private AnimatedVectorDrawableCompat(Context context, C0030a aVar, Resources resources) {
        this.f96f = null;
        this.f97g = null;
        this.f92a = null;
        this.f93b = new Drawable.Callback() { // from class: android.support.c.a.c.1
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
        this.f95e = context;
        if (aVar != null) {
            this.f94d = aVar;
        } else {
            this.f94d = new C0030a(context, aVar, this.f93b, resources);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (this.f109c != null) {
            this.f109c.mutate();
        }
        return this;
    }

    /* renamed from: a */
    public static AnimatedVectorDrawableCompat m26184a(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        AnimatedVectorDrawableCompat cVar = new AnimatedVectorDrawableCompat(context);
        cVar.inflate(resources, xmlPullParser, attributeSet, theme);
        return cVar;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f109c == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new C0031b(this.f109c.getConstantState());
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        if (this.f109c != null) {
            return this.f109c.getChangingConfigurations();
        }
        return super.getChangingConfigurations() | this.f94d.f99a;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f109c != null) {
            this.f109c.draw(canvas);
            return;
        }
        this.f94d.f100b.draw(canvas);
        if (this.f94d.f101c.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.support.p010c.p011a.VectorDrawableCommon, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        if (this.f109c != null) {
            this.f109c.setBounds(rect);
        } else {
            this.f94d.f100b.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        if (this.f109c != null) {
            return this.f109c.setState(iArr);
        }
        return this.f94d.f100b.setState(iArr);
    }

    @Override // android.support.p010c.p011a.VectorDrawableCommon, android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        if (this.f109c != null) {
            return this.f109c.setLevel(i);
        }
        return this.f94d.f100b.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        if (this.f109c != null) {
            return DrawableCompat.m24192c(this.f109c);
        }
        return this.f94d.f100b.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.f109c != null) {
            this.f109c.setAlpha(i);
        } else {
            this.f94d.f100b.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f109c != null) {
            this.f109c.setColorFilter(colorFilter);
        } else {
            this.f94d.f100b.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable, android.support.p025v4.graphics.drawable.TintAwareDrawable
    public void setTint(int i) {
        if (this.f109c != null) {
            DrawableCompat.m24201a(this.f109c, i);
        } else {
            this.f94d.f100b.setTint(i);
        }
    }

    @Override // android.graphics.drawable.Drawable, android.support.p025v4.graphics.drawable.TintAwareDrawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.f109c != null) {
            DrawableCompat.m24199a(this.f109c, colorStateList);
        } else {
            this.f94d.f100b.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable, android.support.p025v4.graphics.drawable.TintAwareDrawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.f109c != null) {
            DrawableCompat.m24196a(this.f109c, mode);
        } else {
            this.f94d.f100b.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        if (this.f109c != null) {
            return this.f109c.setVisible(z, z2);
        }
        this.f94d.f100b.setVisible(z, z2);
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (this.f109c != null) {
            return this.f109c.isStateful();
        }
        return this.f94d.f100b.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        if (this.f109c != null) {
            return this.f109c.getOpacity();
        }
        return this.f94d.f100b.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f109c != null) {
            return this.f109c.getIntrinsicWidth();
        }
        return this.f94d.f100b.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f109c != null) {
            return this.f109c.getIntrinsicHeight();
        }
        return this.f94d.f100b.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        if (this.f109c != null) {
            return DrawableCompat.m24194b(this.f109c);
        }
        return this.f94d.f100b.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        if (this.f109c != null) {
            DrawableCompat.m24195a(this.f109c, z);
        } else {
            this.f94d.f100b.setAutoMirrored(z);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        if (this.f109c != null) {
            DrawableCompat.m24197a(this.f109c, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray a = TypedArrayUtils.m24416a(resources, theme, attributeSet, AndroidResources.f84e);
                    int resourceId = a.getResourceId(0, 0);
                    if (resourceId != 0) {
                        VectorDrawableCompat a2 = VectorDrawableCompat.m26151a(resources, resourceId, theme);
                        a2.m26146a(false);
                        a2.setCallback(this.f93b);
                        if (this.f94d.f100b != null) {
                            this.f94d.f100b.setCallback(null);
                        }
                        this.f94d.f100b = a2;
                    }
                    a.recycle();
                } else if ("target".equals(name)) {
                    TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, AndroidResources.f85f);
                    String string = obtainAttributes.getString(0);
                    int resourceId2 = obtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f95e;
                        if (context != null) {
                            m26183a(string, AnimatorInflaterCompat.m26175a(context, resourceId2));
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
        this.f94d.m26182a();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }

    @Override // android.support.p010c.p011a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        if (this.f109c != null) {
            DrawableCompat.m24198a(this.f109c, theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        if (this.f109c != null) {
            return DrawableCompat.m24191d(this.f109c);
        }
        return false;
    }

    /* compiled from: AnimatedVectorDrawableCompat.java */
    /* renamed from: android.support.c.a.c$b */
    /* loaded from: classes.dex */
    private static class C0031b extends Drawable.ConstantState {

        /* renamed from: a */
        private final Drawable.ConstantState f104a;

        public C0031b(Drawable.ConstantState constantState) {
            this.f104a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            AnimatedVectorDrawableCompat cVar = new AnimatedVectorDrawableCompat();
            cVar.f109c = this.f104a.newDrawable();
            cVar.f109c.setCallback(cVar.f93b);
            return cVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            AnimatedVectorDrawableCompat cVar = new AnimatedVectorDrawableCompat();
            cVar.f109c = this.f104a.newDrawable(resources);
            cVar.f109c.setCallback(cVar.f93b);
            return cVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            AnimatedVectorDrawableCompat cVar = new AnimatedVectorDrawableCompat();
            cVar.f109c = this.f104a.newDrawable(resources, theme);
            cVar.f109c.setCallback(cVar.f93b);
            return cVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f104a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f104a.getChangingConfigurations();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AnimatedVectorDrawableCompat.java */
    /* renamed from: android.support.c.a.c$a */
    /* loaded from: classes.dex */
    public static class C0030a extends Drawable.ConstantState {

        /* renamed from: a */
        int f99a;

        /* renamed from: b */
        VectorDrawableCompat f100b;

        /* renamed from: c */
        AnimatorSet f101c;

        /* renamed from: d */
        ArrayList<Animator> f102d;

        /* renamed from: e */
        ArrayMap<Animator, String> f103e;

        public C0030a(Context context, C0030a aVar, Drawable.Callback callback, Resources resources) {
            if (aVar != null) {
                this.f99a = aVar.f99a;
                VectorDrawableCompat iVar = aVar.f100b;
                if (iVar != null) {
                    Drawable.ConstantState constantState = iVar.getConstantState();
                    if (resources != null) {
                        this.f100b = (VectorDrawableCompat) constantState.newDrawable(resources);
                    } else {
                        this.f100b = (VectorDrawableCompat) constantState.newDrawable();
                    }
                    this.f100b = (VectorDrawableCompat) this.f100b.mutate();
                    this.f100b.setCallback(callback);
                    this.f100b.setBounds(aVar.f100b.getBounds());
                    this.f100b.m26146a(false);
                }
                ArrayList<Animator> arrayList = aVar.f102d;
                if (arrayList != null) {
                    int size = arrayList.size();
                    this.f102d = new ArrayList<>(size);
                    this.f103e = new ArrayMap<>(size);
                    for (int i = 0; i < size; i++) {
                        Animator animator = aVar.f102d.get(i);
                        Animator clone = animator.clone();
                        String str = aVar.f103e.get(animator);
                        clone.setTarget(this.f100b.m26147a(str));
                        this.f102d.add(clone);
                        this.f103e.put(clone, str);
                    }
                    m26182a();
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
            return this.f99a;
        }

        /* renamed from: a */
        public void m26182a() {
            if (this.f101c == null) {
                this.f101c = new AnimatorSet();
            }
            this.f101c.playTogether(this.f102d);
        }
    }

    /* renamed from: a */
    private void m26185a(Animator animator) {
        ArrayList<Animator> childAnimations;
        if ((animator instanceof AnimatorSet) && (childAnimations = ((AnimatorSet) animator).getChildAnimations()) != null) {
            for (int i = 0; i < childAnimations.size(); i++) {
                m26185a(childAnimations.get(i));
            }
        }
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            String propertyName = objectAnimator.getPropertyName();
            if ("fillColor".equals(propertyName) || "strokeColor".equals(propertyName)) {
                if (this.f96f == null) {
                    this.f96f = new ArgbEvaluator();
                }
                objectAnimator.setEvaluator(this.f96f);
            }
        }
    }

    /* renamed from: a */
    private void m26183a(String str, Animator animator) {
        animator.setTarget(this.f94d.f100b.m26147a(str));
        if (Build.VERSION.SDK_INT < 21) {
            m26185a(animator);
        }
        if (this.f94d.f102d == null) {
            this.f94d.f102d = new ArrayList<>();
            this.f94d.f103e = new ArrayMap<>();
        }
        this.f94d.f102d.add(animator);
        this.f94d.f103e.put(animator, str);
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        if (this.f109c != null) {
            return ((AnimatedVectorDrawable) this.f109c).isRunning();
        }
        return this.f94d.f101c.isRunning();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.f109c != null) {
            ((AnimatedVectorDrawable) this.f109c).start();
        } else if (!this.f94d.f101c.isStarted()) {
            this.f94d.f101c.start();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.f109c != null) {
            ((AnimatedVectorDrawable) this.f109c).stop();
        } else {
            this.f94d.f101c.end();
        }
    }
}
