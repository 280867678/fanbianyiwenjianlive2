package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.AbstractC0059Px;
import androidx.annotation.AnimatorRes;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.widget.AppCompatDrawableManager;
import androidx.appcompat.widget.AppCompatImageHelper;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.TintableBackgroundView;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TintableImageSourceView;
import com.google.android.material.C3846R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.floatingactionbutton.FloatingActionButtonImpl;
import com.google.android.material.internal.C3947l;
import com.google.android.material.internal.DescendantOffsetUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.VisibilityAwareImageButton;
import com.google.android.material.p202a.MotionSpec;
import com.google.android.material.p205d.ExpandableTransformationWidget;
import com.google.android.material.p205d.ExpandableWidgetHelper;
import com.google.android.material.p207f.MaterialResources;
import com.google.android.material.p209h.ShadowViewDelegate;
import com.google.android.material.stateful.ExtendableSavedState;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

@CoordinatorLayout.DefaultBehavior(Behavior.class)
/* loaded from: classes.dex */
public class FloatingActionButton extends VisibilityAwareImageButton implements TintableBackgroundView, TintableImageSourceView, ExpandableTransformationWidget {

    /* renamed from: a */
    public static final int f22175a = 1;

    /* renamed from: b */
    public static final int f22176b = 0;

    /* renamed from: c */
    public static final int f22177c = -1;

    /* renamed from: d */
    public static final int f22178d = 0;

    /* renamed from: g */
    private static final String f22179g = "FloatingActionButton";

    /* renamed from: h */
    private static final String f22180h = "expandableWidgetHelper";

    /* renamed from: i */
    private static final int f22181i = 470;

    /* renamed from: e */
    boolean f22182e;

    /* renamed from: f */
    final Rect f22183f;

    /* renamed from: j */
    private ColorStateList f22184j;

    /* renamed from: k */
    private PorterDuff.Mode f22185k;
    @Nullable

    /* renamed from: l */
    private ColorStateList f22186l;
    @Nullable

    /* renamed from: m */
    private PorterDuff.Mode f22187m;

    /* renamed from: n */
    private int f22188n;

    /* renamed from: o */
    private ColorStateList f22189o;

    /* renamed from: p */
    private int f22190p;

    /* renamed from: q */
    private int f22191q;

    /* renamed from: r */
    private int f22192r;

    /* renamed from: s */
    private int f22193s;

    /* renamed from: t */
    private final Rect f22194t;

    /* renamed from: u */
    private final AppCompatImageHelper f22195u;

    /* renamed from: v */
    private final ExpandableWidgetHelper f22196v;

    /* renamed from: w */
    private FloatingActionButtonImpl f22197w;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public @interface Size {
    }

    /* renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC3909a {
        /* renamed from: a */
        public void m14919a(FloatingActionButton floatingActionButton) {
        }

        /* renamed from: b */
        public void m14918b(FloatingActionButton floatingActionButton) {
        }
    }

    public FloatingActionButton(Context context) {
        this(context, null);
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C3846R.attr.floatingActionButtonStyle);
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f22183f = new Rect();
        this.f22194t = new Rect();
        TypedArray a = ThemeEnforcement.m14635a(context, attributeSet, C3846R.styleable.FloatingActionButton, i, C3846R.style.Widget_Design_FloatingActionButton, new int[0]);
        this.f22184j = MaterialResources.m14973a(context, a, C3846R.styleable.FloatingActionButton_backgroundTint);
        this.f22185k = C3947l.m14626a(a.getInt(C3846R.styleable.FloatingActionButton_backgroundTintMode, -1), null);
        this.f22189o = MaterialResources.m14973a(context, a, C3846R.styleable.FloatingActionButton_rippleColor);
        this.f22190p = a.getInt(C3846R.styleable.FloatingActionButton_fabSize, -1);
        this.f22191q = a.getDimensionPixelSize(C3846R.styleable.FloatingActionButton_fabCustomSize, 0);
        this.f22188n = a.getDimensionPixelSize(C3846R.styleable.FloatingActionButton_borderWidth, 0);
        float dimension = a.getDimension(C3846R.styleable.FloatingActionButton_elevation, 0.0f);
        float dimension2 = a.getDimension(C3846R.styleable.FloatingActionButton_hoveredFocusedTranslationZ, 0.0f);
        float dimension3 = a.getDimension(C3846R.styleable.FloatingActionButton_pressedTranslationZ, 0.0f);
        this.f22182e = a.getBoolean(C3846R.styleable.FloatingActionButton_useCompatPadding, false);
        this.f22193s = a.getDimensionPixelSize(C3846R.styleable.FloatingActionButton_maxImageSize, 0);
        MotionSpec a2 = MotionSpec.m15511a(context, a, C3846R.styleable.FloatingActionButton_showMotionSpec);
        MotionSpec a3 = MotionSpec.m15511a(context, a, C3846R.styleable.FloatingActionButton_hideMotionSpec);
        a.recycle();
        this.f22195u = new AppCompatImageHelper(this);
        this.f22195u.m37667a(attributeSet, i);
        this.f22196v = new ExpandableWidgetHelper(this);
        getImpl().mo14874a(this.f22184j, this.f22185k, this.f22189o, this.f22188n);
        getImpl().m14917a(dimension);
        getImpl().m14905b(dimension2);
        getImpl().m14900c(dimension3);
        getImpl().m14915a(this.f22193s);
        getImpl().m14910a(a2);
        getImpl().m14903b(a3);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        int sizeDimension = getSizeDimension();
        this.f22192r = (sizeDimension - this.f22193s) / 2;
        getImpl().m14892j();
        int min = Math.min(m14954a(sizeDimension, i), m14954a(sizeDimension, i2));
        setMeasuredDimension(this.f22183f.left + min + this.f22183f.right, min + this.f22183f.top + this.f22183f.bottom);
    }

    @ColorInt
    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f22189o;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    @Nullable
    public ColorStateList getRippleColorStateList() {
        return this.f22189o;
    }

    public void setRippleColor(@ColorInt int i) {
        setRippleColor(ColorStateList.valueOf(i));
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        if (this.f22189o != colorStateList) {
            this.f22189o = colorStateList;
            getImpl().mo14871b(this.f22189o);
        }
    }

    @Override // android.view.View
    @Nullable
    public ColorStateList getBackgroundTintList() {
        return this.f22184j;
    }

    @Override // android.view.View
    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        if (this.f22184j != colorStateList) {
            this.f22184j = colorStateList;
            getImpl().m14912a(colorStateList);
        }
    }

    @Override // android.view.View
    @Nullable
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f22185k;
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        if (this.f22185k != mode) {
            this.f22185k = mode;
            getImpl().m14911a(mode);
        }
    }

    @Override // androidx.core.view.TintableBackgroundView
    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    @Override // androidx.core.view.TintableBackgroundView
    @Nullable
    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    @Override // androidx.core.view.TintableBackgroundView
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    @Override // androidx.core.view.TintableBackgroundView
    @Nullable
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    @Override // androidx.core.widget.TintableImageSourceView
    public void setSupportImageTintList(@Nullable ColorStateList colorStateList) {
        if (this.f22186l != colorStateList) {
            this.f22186l = colorStateList;
            m14933g();
        }
    }

    @Override // androidx.core.widget.TintableImageSourceView
    @Nullable
    public ColorStateList getSupportImageTintList() {
        return this.f22186l;
    }

    @Override // androidx.core.widget.TintableImageSourceView
    public void setSupportImageTintMode(@Nullable PorterDuff.Mode mode) {
        if (this.f22187m != mode) {
            this.f22187m = mode;
            m14933g();
        }
    }

    @Override // androidx.core.widget.TintableImageSourceView
    @Nullable
    public PorterDuff.Mode getSupportImageTintMode() {
        return this.f22187m;
    }

    /* renamed from: g */
    private void m14933g() {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            ColorStateList colorStateList = this.f22186l;
            if (colorStateList == null) {
                DrawableCompat.m35678f(drawable);
                return;
            }
            int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
            PorterDuff.Mode mode = this.f22187m;
            if (mode == null) {
                mode = PorterDuff.Mode.SRC_IN;
            }
            drawable.mutate().setColorFilter(AppCompatDrawableManager.m37690a(colorForState, mode));
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        Log.i(f22179g, "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        Log.i(f22179g, "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Log.i(f22179g, "Setting a custom background is not supported.");
    }

    @Override // android.widget.ImageView
    public void setImageResource(@DrawableRes int i) {
        this.f22195u.m37671a(i);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(@Nullable Drawable drawable) {
        super.setImageDrawable(drawable);
        getImpl().m14898d();
    }

    /* renamed from: b */
    public void m14946b() {
        m14951a((AbstractC3909a) null);
    }

    /* renamed from: a */
    public void m14951a(@Nullable AbstractC3909a aVar) {
        m14950a(aVar, true);
    }

    /* renamed from: a */
    void m14950a(AbstractC3909a aVar, boolean z) {
        getImpl().m14902b(m14938c(aVar), z);
    }

    /* renamed from: a */
    public void m14953a(@NonNull Animator.AnimatorListener animatorListener) {
        getImpl().m14913a(animatorListener);
    }

    /* renamed from: b */
    public void m14945b(@NonNull Animator.AnimatorListener animatorListener) {
        getImpl().m14904b(animatorListener);
    }

    /* renamed from: c */
    public void m14941c() {
        m14943b((AbstractC3909a) null);
    }

    /* renamed from: b */
    public void m14943b(@Nullable AbstractC3909a aVar) {
        m14942b(aVar, true);
    }

    /* renamed from: b */
    void m14942b(@Nullable AbstractC3909a aVar, boolean z) {
        getImpl().m14908a(m14938c(aVar), z);
    }

    /* renamed from: c */
    public void m14940c(@NonNull Animator.AnimatorListener animatorListener) {
        getImpl().m14899c(animatorListener);
    }

    /* renamed from: d */
    public void m14936d(@NonNull Animator.AnimatorListener animatorListener) {
        getImpl().m14896d(animatorListener);
    }

    @Override // com.google.android.material.p205d.ExpandableWidget
    /* renamed from: a */
    public boolean mo14947a(boolean z) {
        return this.f22196v.m14982a(z);
    }

    @Override // com.google.android.material.p205d.ExpandableWidget
    /* renamed from: a */
    public boolean mo14956a() {
        return this.f22196v.m14985a();
    }

    @Override // com.google.android.material.p205d.ExpandableTransformationWidget
    public void setExpandedComponentIdHint(@IdRes int i) {
        this.f22196v.m14984a(i);
    }

    @Override // com.google.android.material.p205d.ExpandableTransformationWidget
    public int getExpandedComponentIdHint() {
        return this.f22196v.m14980c();
    }

    public void setUseCompatPadding(boolean z) {
        if (this.f22182e != z) {
            this.f22182e = z;
            getImpl().mo14868i();
        }
    }

    public boolean getUseCompatPadding() {
        return this.f22182e;
    }

    public void setSize(int i) {
        this.f22191q = 0;
        if (i != this.f22190p) {
            this.f22190p = i;
            requestLayout();
        }
    }

    public int getSize() {
        return this.f22190p;
    }

    @Nullable
    /* renamed from: c */
    private FloatingActionButtonImpl.AbstractC3917d m14938c(@Nullable final AbstractC3909a aVar) {
        if (aVar == null) {
            return null;
        }
        return new FloatingActionButtonImpl.AbstractC3917d() { // from class: com.google.android.material.floatingactionbutton.FloatingActionButton.1
            @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.AbstractC3917d
            /* renamed from: a */
            public void mo14880a() {
                aVar.m14919a(FloatingActionButton.this);
            }

            @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.AbstractC3917d
            /* renamed from: b */
            public void mo14879b() {
                aVar.m14918b(FloatingActionButton.this);
            }
        };
    }

    /* renamed from: d */
    public boolean m14937d() {
        return getImpl().m14886s();
    }

    /* renamed from: e */
    public boolean m14935e() {
        return getImpl().m14887r();
    }

    public void setCustomSize(@AbstractC0059Px int i) {
        if (i >= 0) {
            this.f22191q = i;
            return;
        }
        throw new IllegalArgumentException("Custom size must be non-negative");
    }

    @AbstractC0059Px
    public int getCustomSize() {
        return this.f22191q;
    }

    /* renamed from: f */
    public void m14934f() {
        setCustomSize(0);
    }

    int getSizeDimension() {
        return m14955a(this.f22190p);
    }

    /* renamed from: a */
    private int m14955a(int i) {
        int i2 = this.f22191q;
        if (i2 != 0) {
            return i2;
        }
        Resources resources = getResources();
        if (i != -1) {
            if (i != 1) {
                return resources.getDimensionPixelSize(C3846R.dimen.design_fab_size_normal);
            }
            return resources.getDimensionPixelSize(C3846R.dimen.design_fab_size_mini);
        } else if (Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < f22181i) {
            return m14955a(1);
        } else {
            return m14955a(0);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getImpl().m14891k();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getImpl().m14890l();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().mo14872a(getDrawableState());
    }

    @Override // android.widget.ImageView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().mo14869g();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        ExtendableSavedState extendableSavedState = new ExtendableSavedState(super.onSaveInstanceState());
        extendableSavedState.f22597a.put(f22180h, this.f22196v.m14981b());
        return extendableSavedState;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ExtendableSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ExtendableSavedState extendableSavedState = (ExtendableSavedState) parcelable;
        super.onRestoreInstanceState(extendableSavedState.getSuperState());
        this.f22196v.m14983a(extendableSavedState.f22597a.get(f22180h));
    }

    @Deprecated
    /* renamed from: a */
    public boolean m14952a(@NonNull Rect rect) {
        if (!ViewCompat.m35274ae(this)) {
            return false;
        }
        rect.set(0, 0, getWidth(), getHeight());
        m14939c(rect);
        return true;
    }

    /* renamed from: b */
    public void m14944b(@NonNull Rect rect) {
        rect.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
        m14939c(rect);
    }

    /* renamed from: c */
    private void m14939c(@NonNull Rect rect) {
        rect.left += this.f22183f.left;
        rect.top += this.f22183f.top;
        rect.right -= this.f22183f.right;
        rect.bottom -= this.f22183f.bottom;
    }

    @NonNull
    public Drawable getContentBackground() {
        return getImpl().m14893h();
    }

    /* renamed from: a */
    private static int m14954a(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == Integer.MIN_VALUE) {
            return Math.min(i, size);
        }
        if (mode == 0) {
            return i;
        }
        if (mode == 1073741824) {
            return size;
        }
        throw new IllegalArgumentException();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || !m14952a(this.f22194t) || this.f22194t.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    /* loaded from: classes.dex */
    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo14324a(@NonNull CoordinatorLayout.C0324c cVar) {
            super.mo14324a(cVar);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        @VisibleForTesting
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo14922a(AbstractC3909a aVar) {
            super.mo14922a(aVar);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo14921a(boolean z) {
            super.mo14921a(z);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo14925a(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, int i) {
            return super.mo6159a(coordinatorLayout, floatingActionButton, i);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo14924a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton, @NonNull Rect rect) {
            return super.mo14930a(coordinatorLayout, floatingActionButton, rect);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo14923a(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
            return super.mo6150b(coordinatorLayout, floatingActionButton, view);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* renamed from: b */
        public /* bridge */ /* synthetic */ boolean mo14920b() {
            return super.mo14920b();
        }

        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* loaded from: classes.dex */
    protected static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.Behavior<T> {

        /* renamed from: a */
        private static final boolean f22200a = true;

        /* renamed from: b */
        private Rect f22201b;

        /* renamed from: c */
        private AbstractC3909a f22202c;

        /* renamed from: d */
        private boolean f22203d;

        public BaseBehavior() {
            this.f22203d = true;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3846R.styleable.FloatingActionButton_Behavior_Layout);
            this.f22203d = obtainStyledAttributes.getBoolean(C3846R.styleable.FloatingActionButton_Behavior_Layout_behavior_autoHide, true);
            obtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        public void mo14921a(boolean z) {
            this.f22203d = z;
        }

        /* renamed from: b */
        public boolean mo14920b() {
            return this.f22203d;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public void mo14324a(@NonNull CoordinatorLayout.C0324c cVar) {
            if (cVar.f2710h == 0) {
                cVar.f2710h = 80;
            }
        }

        /* renamed from: a */
        public boolean mo6150b(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                m14929a(coordinatorLayout, (AppBarLayout) view, floatingActionButton);
                return false;
            } else if (!m14927b(view)) {
                return false;
            } else {
                m14926b(view, floatingActionButton);
                return false;
            }
        }

        /* renamed from: b */
        private static boolean m14927b(@NonNull View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C0324c) {
                return ((CoordinatorLayout.C0324c) layoutParams).m36538b() instanceof BottomSheetBehavior;
            }
            return false;
        }

        @VisibleForTesting
        /* renamed from: a */
        public void mo14922a(AbstractC3909a aVar) {
            this.f22202c = aVar;
        }

        /* renamed from: a */
        private boolean m14931a(View view, FloatingActionButton floatingActionButton) {
            return this.f22203d && ((CoordinatorLayout.C0324c) floatingActionButton.getLayoutParams()).m36548a() == view.getId() && floatingActionButton.getUserSetVisibility() == 0;
        }

        /* renamed from: a */
        private boolean m14929a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, FloatingActionButton floatingActionButton) {
            if (!m14931a((View) appBarLayout, floatingActionButton)) {
                return false;
            }
            if (this.f22201b == null) {
                this.f22201b = new Rect();
            }
            Rect rect = this.f22201b;
            DescendantOffsetUtils.m14697b(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.m14942b(this.f22202c, false);
                return true;
            }
            floatingActionButton.m14950a(this.f22202c, false);
            return true;
        }

        /* renamed from: b */
        private boolean m14926b(View view, FloatingActionButton floatingActionButton) {
            if (!m14931a(view, floatingActionButton)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((CoordinatorLayout.C0324c) floatingActionButton.getLayoutParams()).topMargin) {
                floatingActionButton.m14942b(this.f22202c, false);
                return true;
            }
            floatingActionButton.m14950a(this.f22202c, false);
            return true;
        }

        /* renamed from: a */
        public boolean mo6159a(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, int i) {
            List<View> c = coordinatorLayout.m36575c(floatingActionButton);
            int size = c.size();
            for (int i2 = 0; i2 < size; i2++) {
                View view = c.get(i2);
                if (!(view instanceof AppBarLayout)) {
                    if (m14927b(view) && m14926b(view, floatingActionButton)) {
                        break;
                    }
                } else if (m14929a(coordinatorLayout, (AppBarLayout) view, floatingActionButton)) {
                    break;
                }
            }
            coordinatorLayout.m36580b(floatingActionButton, i);
            m14928a(coordinatorLayout, floatingActionButton);
            return true;
        }

        /* renamed from: a */
        public boolean mo14930a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton, @NonNull Rect rect) {
            Rect rect2 = floatingActionButton.f22183f;
            rect.set(floatingActionButton.getLeft() + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        /* renamed from: a */
        private void m14928a(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton) {
            int i;
            Rect rect = floatingActionButton.f22183f;
            if (rect != null && rect.centerX() > 0 && rect.centerY() > 0) {
                CoordinatorLayout.C0324c cVar = (CoordinatorLayout.C0324c) floatingActionButton.getLayoutParams();
                int i2 = 0;
                if (floatingActionButton.getRight() >= coordinatorLayout.getWidth() - cVar.rightMargin) {
                    i = rect.right;
                } else {
                    i = floatingActionButton.getLeft() <= cVar.leftMargin ? -rect.left : 0;
                }
                if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - cVar.bottomMargin) {
                    i2 = rect.bottom;
                } else if (floatingActionButton.getTop() <= cVar.topMargin) {
                    i2 = -rect.top;
                }
                if (i2 != 0) {
                    ViewCompat.m35195n((View) floatingActionButton, i2);
                }
                if (i != 0) {
                    ViewCompat.m35192o((View) floatingActionButton, i);
                }
            }
        }
    }

    public float getCompatElevation() {
        return getImpl().mo14877a();
    }

    public void setCompatElevation(float f) {
        getImpl().m14917a(f);
    }

    public void setCompatElevationResource(@DimenRes int i) {
        setCompatElevation(getResources().getDimension(i));
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().m14906b();
    }

    public void setCompatHoveredFocusedTranslationZ(float f) {
        getImpl().m14905b(f);
    }

    public void setCompatHoveredFocusedTranslationZResource(@DimenRes int i) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i));
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().m14901c();
    }

    public void setCompatPressedTranslationZ(float f) {
        getImpl().m14900c(f);
    }

    public void setCompatPressedTranslationZResource(@DimenRes int i) {
        setCompatPressedTranslationZ(getResources().getDimension(i));
    }

    public MotionSpec getShowMotionSpec() {
        return getImpl().m14895e();
    }

    public void setShowMotionSpec(MotionSpec hVar) {
        getImpl().m14910a(hVar);
    }

    public void setShowMotionSpecResource(@AnimatorRes int i) {
        setShowMotionSpec(MotionSpec.m15512a(getContext(), i));
    }

    public MotionSpec getHideMotionSpec() {
        return getImpl().m14894f();
    }

    public void setHideMotionSpec(MotionSpec hVar) {
        getImpl().m14903b(hVar);
    }

    public void setHideMotionSpecResource(@AnimatorRes int i) {
        setHideMotionSpec(MotionSpec.m15512a(getContext(), i));
    }

    private FloatingActionButtonImpl getImpl() {
        if (this.f22197w == null) {
            this.f22197w = m14932h();
        }
        return this.f22197w;
    }

    /* renamed from: h */
    private FloatingActionButtonImpl m14932h() {
        if (Build.VERSION.SDK_INT >= 21) {
            return new FloatingActionButtonImplLollipop(this, new C3910b());
        }
        return new FloatingActionButtonImpl(this, new C3910b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$b */
    /* loaded from: classes.dex */
    public class C3910b implements ShadowViewDelegate {
        C3910b() {
        }

        @Override // com.google.android.material.p209h.ShadowViewDelegate
        /* renamed from: a */
        public float mo14844a() {
            return FloatingActionButton.this.getSizeDimension() / 2.0f;
        }

        @Override // com.google.android.material.p209h.ShadowViewDelegate
        /* renamed from: a */
        public void mo14843a(int i, int i2, int i3, int i4) {
            FloatingActionButton.this.f22183f.set(i, i2, i3, i4);
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            floatingActionButton.setPadding(i + floatingActionButton.f22192r, i2 + FloatingActionButton.this.f22192r, i3 + FloatingActionButton.this.f22192r, i4 + FloatingActionButton.this.f22192r);
        }

        @Override // com.google.android.material.p209h.ShadowViewDelegate
        /* renamed from: a */
        public void mo14842a(Drawable drawable) {
            FloatingActionButton.super.setBackgroundDrawable(drawable);
        }

        @Override // com.google.android.material.p209h.ShadowViewDelegate
        /* renamed from: b */
        public boolean mo14841b() {
            return FloatingActionButton.this.f22182e;
        }
    }
}
