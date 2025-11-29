package androidx.vectordrawable.graphics.drawable;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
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
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class AnimatedVectorDrawableCompat extends VectorDrawableCommon implements Animatable2Compat {

    /* renamed from: b */
    public AnimatedVectorDrawableCompatState f6214b;

    /* renamed from: c */
    public Context f6215c;

    /* renamed from: d */
    public ArgbEvaluator f6216d;

    /* renamed from: e */
    public Animator.AnimatorListener f6217e;

    /* renamed from: f */
    public ArrayList<Animatable2Compat.AnimationCallback> f6218f;

    /* renamed from: g */
    public final Drawable.Callback f6219g;

    /* renamed from: androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$2 */
    /* loaded from: classes.dex */
    public class C06962 extends AnimatorListenerAdapter {
        public final /* synthetic */ AnimatedVectorDrawableCompat this$0;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ArrayList arrayList = new ArrayList(this.this$0.f6218f);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((Animatable2Compat.AnimationCallback) arrayList.get(i)).mo20379a(this.this$0);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ArrayList arrayList = new ArrayList(this.this$0.f6218f);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((Animatable2Compat.AnimationCallback) arrayList.get(i)).m36400b(this.this$0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class AnimatedVectorDrawableCompatState extends Drawable.ConstantState {

        /* renamed from: a */
        public int f6220a;

        /* renamed from: b */
        public VectorDrawableCompat f6221b;

        /* renamed from: c */
        public AnimatorSet f6222c;

        /* renamed from: d */
        public ArrayList<Animator> f6223d;

        /* renamed from: e */
        public ArrayMap<Animator, String> f6224e;

        public AnimatedVectorDrawableCompatState(Context context, AnimatedVectorDrawableCompatState animatedVectorDrawableCompatState, Drawable.Callback callback, Resources resources) {
            if (animatedVectorDrawableCompatState != null) {
                this.f6220a = animatedVectorDrawableCompatState.f6220a;
                VectorDrawableCompat vectorDrawableCompat = animatedVectorDrawableCompatState.f6221b;
                if (vectorDrawableCompat != null) {
                    Drawable.ConstantState constantState = vectorDrawableCompat.getConstantState();
                    if (resources != null) {
                        this.f6221b = (VectorDrawableCompat) constantState.newDrawable(resources);
                    } else {
                        this.f6221b = (VectorDrawableCompat) constantState.newDrawable();
                    }
                    this.f6221b = (VectorDrawableCompat) this.f6221b.mutate();
                    this.f6221b.setCallback(callback);
                    this.f6221b.setBounds(animatedVectorDrawableCompatState.f6221b.getBounds());
                    this.f6221b.m36360a(false);
                }
                ArrayList<Animator> arrayList = animatedVectorDrawableCompatState.f6223d;
                if (arrayList != null) {
                    int size = arrayList.size();
                    this.f6223d = new ArrayList<>(size);
                    this.f6224e = new ArrayMap<>(size);
                    for (int i = 0; i < size; i++) {
                        Animator animator = animatedVectorDrawableCompatState.f6223d.get(i);
                        Animator clone = animator.clone();
                        String str = animatedVectorDrawableCompatState.f6224e.get(animator);
                        clone.setTarget(this.f6221b.m36361a(str));
                        this.f6223d.add(clone);
                        this.f6224e.put(clone, str);
                    }
                    m36396a();
                }
            }
        }

        /* renamed from: a */
        public void m36396a() {
            if (this.f6222c == null) {
                this.f6222c = new AnimatorSet();
            }
            this.f6222c.playTogether(this.f6223d);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f6220a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }
    }

    public AnimatedVectorDrawableCompat() {
        this(null, null, null);
    }

    /* renamed from: a */
    public static AnimatedVectorDrawableCompat m36398a(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        AnimatedVectorDrawableCompat animatedVectorDrawableCompat = new AnimatedVectorDrawableCompat(context);
        animatedVectorDrawableCompat.inflate(resources, xmlPullParser, attributeSet, theme);
        return animatedVectorDrawableCompat;
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            DrawableCompat.m39965a(drawable, theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            return DrawableCompat.m39970a(drawable);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        this.f6214b.f6221b.draw(canvas);
        if (this.f6214b.f6222c.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            return DrawableCompat.m39959c(drawable);
        }
        return this.f6214b.f6221b.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return super.getChangingConfigurations() | this.f6214b.f6220a;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            return DrawableCompat.m39958d(drawable);
        }
        return this.f6214b.f6221b.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        Drawable drawable = this.f6230a;
        if (drawable == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new AnimatedVectorDrawableDelegateState(drawable.getConstantState());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return this.f6214b.f6221b.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return this.f6214b.f6221b.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return this.f6214b.f6221b.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            DrawableCompat.m39964a(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray a = TypedArrayUtils.m40068a(resources, theme, attributeSet, AndroidResources.f6206e);
                    int resourceId = a.getResourceId(0, 0);
                    if (resourceId != 0) {
                        VectorDrawableCompat a2 = VectorDrawableCompat.m36365a(resources, resourceId, theme);
                        a2.m36360a(false);
                        a2.setCallback(this.f6219g);
                        VectorDrawableCompat vectorDrawableCompat = this.f6214b.f6221b;
                        if (vectorDrawableCompat != null) {
                            vectorDrawableCompat.setCallback(null);
                        }
                        this.f6214b.f6221b = a2;
                    }
                    a.recycle();
                } else if ("target".equals(name)) {
                    TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, AndroidResources.f6207f);
                    String string = obtainAttributes.getString(0);
                    int resourceId2 = obtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f6215c;
                        if (context != null) {
                            m36397a(string, AnimatorInflaterCompat.m36389a(context, resourceId2));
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
        this.f6214b.m36396a();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            return DrawableCompat.m39956f(drawable);
        }
        return this.f6214b.f6221b.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            return ((AnimatedVectorDrawable) drawable).isRunning();
        }
        return this.f6214b.f6222c.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        return this.f6214b.f6221b.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f6214b.f6221b.setBounds(rect);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            return drawable.setLevel(i);
        }
        return this.f6214b.f6221b.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        return this.f6214b.f6221b.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else {
            this.f6214b.f6221b.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            DrawableCompat.m39962a(drawable, z);
        } else {
            this.f6214b.f6221b.setAutoMirrored(z);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f6214b.f6221b.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTint(int i) {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            DrawableCompat.m39960b(drawable, i);
        } else {
            this.f6214b.f6221b.setTint(i);
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            DrawableCompat.m39966a(drawable, colorStateList);
        } else {
            this.f6214b.f6221b.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            DrawableCompat.m39963a(drawable, mode);
        } else {
            this.f6214b.f6221b.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            return drawable.setVisible(z, z2);
        }
        this.f6214b.f6221b.setVisible(z, z2);
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
        } else if (!this.f6214b.f6222c.isStarted()) {
            this.f6214b.f6222c.start();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f6214b.f6222c.end();
        }
    }

    public AnimatedVectorDrawableCompat(@Nullable Context context) {
        this(context, null, null);
    }

    /* loaded from: classes.dex */
    private static class AnimatedVectorDrawableDelegateState extends Drawable.ConstantState {

        /* renamed from: a */
        public final Drawable.ConstantState f6225a;

        public AnimatedVectorDrawableDelegateState(Drawable.ConstantState constantState) {
            this.f6225a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f6225a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f6225a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            AnimatedVectorDrawableCompat animatedVectorDrawableCompat = new AnimatedVectorDrawableCompat();
            animatedVectorDrawableCompat.f6230a = this.f6225a.newDrawable();
            animatedVectorDrawableCompat.f6230a.setCallback(animatedVectorDrawableCompat.f6219g);
            return animatedVectorDrawableCompat;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            AnimatedVectorDrawableCompat animatedVectorDrawableCompat = new AnimatedVectorDrawableCompat();
            animatedVectorDrawableCompat.f6230a = this.f6225a.newDrawable(resources);
            animatedVectorDrawableCompat.f6230a.setCallback(animatedVectorDrawableCompat.f6219g);
            return animatedVectorDrawableCompat;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            AnimatedVectorDrawableCompat animatedVectorDrawableCompat = new AnimatedVectorDrawableCompat();
            animatedVectorDrawableCompat.f6230a = this.f6225a.newDrawable(resources, theme);
            animatedVectorDrawableCompat.f6230a.setCallback(animatedVectorDrawableCompat.f6219g);
            return animatedVectorDrawableCompat;
        }
    }

    public AnimatedVectorDrawableCompat(@Nullable Context context, @Nullable AnimatedVectorDrawableCompatState animatedVectorDrawableCompatState, @Nullable Resources resources) {
        this.f6216d = null;
        this.f6217e = null;
        this.f6218f = null;
        this.f6219g = new Drawable.Callback() { // from class: androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.1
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
        this.f6215c = context;
        if (animatedVectorDrawableCompatState != null) {
            this.f6214b = animatedVectorDrawableCompatState;
        } else {
            this.f6214b = new AnimatedVectorDrawableCompatState(context, animatedVectorDrawableCompatState, this.f6219g, resources);
        }
    }

    /* renamed from: a */
    public final void m36399a(Animator animator) {
        ArrayList<Animator> childAnimations;
        if ((animator instanceof AnimatorSet) && (childAnimations = ((AnimatorSet) animator).getChildAnimations()) != null) {
            for (int i = 0; i < childAnimations.size(); i++) {
                m36399a(childAnimations.get(i));
            }
        }
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            String propertyName = objectAnimator.getPropertyName();
            if ("fillColor".equals(propertyName) || "strokeColor".equals(propertyName)) {
                if (this.f6216d == null) {
                    this.f6216d = new ArgbEvaluator();
                }
                objectAnimator.setEvaluator(this.f6216d);
            }
        }
    }

    /* renamed from: a */
    public final void m36397a(String str, Animator animator) {
        animator.setTarget(this.f6214b.f6221b.m36361a(str));
        if (Build.VERSION.SDK_INT < 21) {
            m36399a(animator);
        }
        AnimatedVectorDrawableCompatState animatedVectorDrawableCompatState = this.f6214b;
        if (animatedVectorDrawableCompatState.f6223d == null) {
            animatedVectorDrawableCompatState.f6223d = new ArrayList<>();
            this.f6214b.f6224e = new ArrayMap<>();
        }
        this.f6214b.f6223d.add(animator);
        this.f6214b.f6224e.put(animator, str);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
