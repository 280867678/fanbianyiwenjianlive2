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
import com.google.android.material.C4209R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.floatingactionbutton.FloatingActionButtonImpl;
import com.google.android.material.internal.C4310l;
import com.google.android.material.internal.DescendantOffsetUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.VisibilityAwareImageButton;
import com.google.android.material.p222a.MotionSpec;
import com.google.android.material.p225d.ExpandableTransformationWidget;
import com.google.android.material.p225d.ExpandableWidgetHelper;
import com.google.android.material.p227f.MaterialResources;
import com.google.android.material.p229h.ShadowViewDelegate;
import com.google.android.material.stateful.ExtendableSavedState;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

@CoordinatorLayout.DefaultBehavior(Behavior.class)
/* loaded from: classes.dex */
public class FloatingActionButton extends VisibilityAwareImageButton implements TintableBackgroundView, TintableImageSourceView, ExpandableTransformationWidget {

    /* renamed from: a */
    public static final int f24201a = 1;

    /* renamed from: b */
    public static final int f24202b = 0;

    /* renamed from: c */
    public static final int f24203c = -1;

    /* renamed from: d */
    public static final int f24204d = 0;

    /* renamed from: g */
    private static final String f24205g = "FloatingActionButton";

    /* renamed from: h */
    private static final String f24206h = "expandableWidgetHelper";

    /* renamed from: i */
    private static final int f24207i = 470;

    /* renamed from: e */
    boolean f24208e;

    /* renamed from: f */
    final Rect f24209f;

    /* renamed from: j */
    private ColorStateList f24210j;

    /* renamed from: k */
    private PorterDuff.Mode f24211k;
    @Nullable

    /* renamed from: l */
    private ColorStateList f24212l;
    @Nullable

    /* renamed from: m */
    private PorterDuff.Mode f24213m;

    /* renamed from: n */
    private int f24214n;

    /* renamed from: o */
    private ColorStateList f24215o;

    /* renamed from: p */
    private int f24216p;

    /* renamed from: q */
    private int f24217q;

    /* renamed from: r */
    private int f24218r;

    /* renamed from: s */
    private int f24219s;

    /* renamed from: t */
    private final Rect f24220t;

    /* renamed from: u */
    private final AppCompatImageHelper f24221u;

    /* renamed from: v */
    private final ExpandableWidgetHelper f24222v;

    /* renamed from: w */
    private FloatingActionButtonImpl f24223w;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public @interface Size {
    }

    /* renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC4272a {
        /* renamed from: a */
        public void m17504a(FloatingActionButton floatingActionButton) {
        }

        /* renamed from: b */
        public void m17503b(FloatingActionButton floatingActionButton) {
        }
    }

    public FloatingActionButton(Context context) {
        this(context, null);
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C4209R.attr.floatingActionButtonStyle);
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f24209f = new Rect();
        this.f24220t = new Rect();
        TypedArray a = ThemeEnforcement.m17220a(context, attributeSet, C4209R.styleable.FloatingActionButton, i, C4209R.style.Widget_Design_FloatingActionButton, new int[0]);
        this.f24210j = MaterialResources.m17558a(context, a, C4209R.styleable.FloatingActionButton_backgroundTint);
        this.f24211k = C4310l.m17211a(a.getInt(C4209R.styleable.FloatingActionButton_backgroundTintMode, -1), null);
        this.f24215o = MaterialResources.m17558a(context, a, C4209R.styleable.FloatingActionButton_rippleColor);
        this.f24216p = a.getInt(C4209R.styleable.FloatingActionButton_fabSize, -1);
        this.f24217q = a.getDimensionPixelSize(C4209R.styleable.FloatingActionButton_fabCustomSize, 0);
        this.f24214n = a.getDimensionPixelSize(C4209R.styleable.FloatingActionButton_borderWidth, 0);
        float dimension = a.getDimension(C4209R.styleable.FloatingActionButton_elevation, 0.0f);
        float dimension2 = a.getDimension(C4209R.styleable.FloatingActionButton_hoveredFocusedTranslationZ, 0.0f);
        float dimension3 = a.getDimension(C4209R.styleable.FloatingActionButton_pressedTranslationZ, 0.0f);
        this.f24208e = a.getBoolean(C4209R.styleable.FloatingActionButton_useCompatPadding, false);
        this.f24219s = a.getDimensionPixelSize(C4209R.styleable.FloatingActionButton_maxImageSize, 0);
        MotionSpec a2 = MotionSpec.m18096a(context, a, C4209R.styleable.FloatingActionButton_showMotionSpec);
        MotionSpec a3 = MotionSpec.m18096a(context, a, C4209R.styleable.FloatingActionButton_hideMotionSpec);
        a.recycle();
        this.f24221u = new AppCompatImageHelper(this);
        this.f24221u.m42588a(attributeSet, i);
        this.f24222v = new ExpandableWidgetHelper(this);
        getImpl().mo17459a(this.f24210j, this.f24211k, this.f24215o, this.f24214n);
        getImpl().m17502a(dimension);
        getImpl().m17490b(dimension2);
        getImpl().m17485c(dimension3);
        getImpl().m17500a(this.f24219s);
        getImpl().m17495a(a2);
        getImpl().m17488b(a3);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        int sizeDimension = getSizeDimension();
        this.f24218r = (sizeDimension - this.f24219s) / 2;
        getImpl().m17477j();
        int min = Math.min(m17539a(sizeDimension, i), m17539a(sizeDimension, i2));
        setMeasuredDimension(this.f24209f.left + min + this.f24209f.right, min + this.f24209f.top + this.f24209f.bottom);
    }

    @ColorInt
    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f24215o;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    @Nullable
    public ColorStateList getRippleColorStateList() {
        return this.f24215o;
    }

    public void setRippleColor(@ColorInt int i) {
        setRippleColor(ColorStateList.valueOf(i));
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        if (this.f24215o != colorStateList) {
            this.f24215o = colorStateList;
            getImpl().mo17456b(this.f24215o);
        }
    }

    @Override // android.view.View
    @Nullable
    public ColorStateList getBackgroundTintList() {
        return this.f24210j;
    }

    @Override // android.view.View
    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        if (this.f24210j != colorStateList) {
            this.f24210j = colorStateList;
            getImpl().m17497a(colorStateList);
        }
    }

    @Override // android.view.View
    @Nullable
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f24211k;
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        if (this.f24211k != mode) {
            this.f24211k = mode;
            getImpl().m17496a(mode);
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
        if (this.f24212l != colorStateList) {
            this.f24212l = colorStateList;
            m17518g();
        }
    }

    @Override // androidx.core.widget.TintableImageSourceView
    @Nullable
    public ColorStateList getSupportImageTintList() {
        return this.f24212l;
    }

    @Override // androidx.core.widget.TintableImageSourceView
    public void setSupportImageTintMode(@Nullable PorterDuff.Mode mode) {
        if (this.f24213m != mode) {
            this.f24213m = mode;
            m17518g();
        }
    }

    @Override // androidx.core.widget.TintableImageSourceView
    @Nullable
    public PorterDuff.Mode getSupportImageTintMode() {
        return this.f24213m;
    }

    /* renamed from: g */
    private void m17518g() {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            ColorStateList colorStateList = this.f24212l;
            if (colorStateList == null) {
                DrawableCompat.m39477f(drawable);
                return;
            }
            int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
            PorterDuff.Mode mode = this.f24213m;
            if (mode == null) {
                mode = PorterDuff.Mode.SRC_IN;
            }
            drawable.mutate().setColorFilter(AppCompatDrawableManager.m42611a(colorForState, mode));
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        Log.i(f24205g, "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        Log.i(f24205g, "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Log.i(f24205g, "Setting a custom background is not supported.");
    }

    @Override // android.widget.ImageView
    public void setImageResource(@DrawableRes int i) {
        this.f24221u.m42592a(i);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(@Nullable Drawable drawable) {
        super.setImageDrawable(drawable);
        getImpl().m17483d();
    }

    /* renamed from: b */
    public void m17531b() {
        m17536a((AbstractC4272a) null);
    }

    /* renamed from: a */
    public void m17536a(@Nullable AbstractC4272a aVar) {
        m17535a(aVar, true);
    }

    /* renamed from: a */
    void m17535a(AbstractC4272a aVar, boolean z) {
        getImpl().m17487b(m17523c(aVar), z);
    }

    /* renamed from: a */
    public void m17538a(@NonNull Animator.AnimatorListener animatorListener) {
        getImpl().m17498a(animatorListener);
    }

    /* renamed from: b */
    public void m17530b(@NonNull Animator.AnimatorListener animatorListener) {
        getImpl().m17489b(animatorListener);
    }

    /* renamed from: c */
    public void m17526c() {
        m17528b((AbstractC4272a) null);
    }

    /* renamed from: b */
    public void m17528b(@Nullable AbstractC4272a aVar) {
        m17527b(aVar, true);
    }

    /* renamed from: b */
    void m17527b(@Nullable AbstractC4272a aVar, boolean z) {
        getImpl().m17493a(m17523c(aVar), z);
    }

    /* renamed from: c */
    public void m17525c(@NonNull Animator.AnimatorListener animatorListener) {
        getImpl().m17484c(animatorListener);
    }

    /* renamed from: d */
    public void m17521d(@NonNull Animator.AnimatorListener animatorListener) {
        getImpl().m17481d(animatorListener);
    }

    @Override // com.google.android.material.p225d.ExpandableWidget
    /* renamed from: a */
    public boolean mo17532a(boolean z) {
        return this.f24222v.m17567a(z);
    }

    @Override // com.google.android.material.p225d.ExpandableWidget
    /* renamed from: a */
    public boolean mo17541a() {
        return this.f24222v.m17570a();
    }

    @Override // com.google.android.material.p225d.ExpandableTransformationWidget
    public void setExpandedComponentIdHint(@IdRes int i) {
        this.f24222v.m17569a(i);
    }

    @Override // com.google.android.material.p225d.ExpandableTransformationWidget
    public int getExpandedComponentIdHint() {
        return this.f24222v.m17565c();
    }

    public void setUseCompatPadding(boolean z) {
        if (this.f24208e != z) {
            this.f24208e = z;
            getImpl().mo17453i();
        }
    }

    public boolean getUseCompatPadding() {
        return this.f24208e;
    }

    public void setSize(int i) {
        this.f24217q = 0;
        if (i != this.f24216p) {
            this.f24216p = i;
            requestLayout();
        }
    }

    public int getSize() {
        return this.f24216p;
    }

    @Nullable
    /* renamed from: c */
    private FloatingActionButtonImpl.AbstractC4280d m17523c(@Nullable final AbstractC4272a aVar) {
        if (aVar == null) {
            return null;
        }
        return new FloatingActionButtonImpl.AbstractC4280d() { // from class: com.google.android.material.floatingactionbutton.FloatingActionButton.1
            @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.AbstractC4280d
            /* renamed from: a */
            public void mo17465a() {
                aVar.m17504a(FloatingActionButton.this);
            }

            @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.AbstractC4280d
            /* renamed from: b */
            public void mo17464b() {
                aVar.m17503b(FloatingActionButton.this);
            }
        };
    }

    /* renamed from: d */
    public boolean m17522d() {
        return getImpl().m17471s();
    }

    /* renamed from: e */
    public boolean m17520e() {
        return getImpl().m17472r();
    }

    public void setCustomSize(@AbstractC0059Px int i) {
        if (i >= 0) {
            this.f24217q = i;
            return;
        }
        throw new IllegalArgumentException("Custom size must be non-negative");
    }

    @AbstractC0059Px
    public int getCustomSize() {
        return this.f24217q;
    }

    /* renamed from: f */
    public void m17519f() {
        setCustomSize(0);
    }

    int getSizeDimension() {
        return m17540a(this.f24216p);
    }

    /* renamed from: a */
    private int m17540a(int i) {
        int i2 = this.f24217q;
        if (i2 != 0) {
            return i2;
        }
        Resources resources = getResources();
        if (i != -1) {
            if (i != 1) {
                return resources.getDimensionPixelSize(C4209R.dimen.design_fab_size_normal);
            }
            return resources.getDimensionPixelSize(C4209R.dimen.design_fab_size_mini);
        } else if (Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < f24207i) {
            return m17540a(1);
        } else {
            return m17540a(0);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getImpl().m17476k();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getImpl().m17475l();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().mo17457a(getDrawableState());
    }

    @Override // android.widget.ImageView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().mo17454g();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        ExtendableSavedState extendableSavedState = new ExtendableSavedState(super.onSaveInstanceState());
        extendableSavedState.f24623a.put(f24206h, this.f24222v.m17566b());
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
        this.f24222v.m17568a(extendableSavedState.f24623a.get(f24206h));
    }

    @Deprecated
    /* renamed from: a */
    public boolean m17537a(@NonNull Rect rect) {
        if (!ViewCompat.m39035ag(this)) {
            return false;
        }
        rect.set(0, 0, getWidth(), getHeight());
        m17524c(rect);
        return true;
    }

    /* renamed from: b */
    public void m17529b(@NonNull Rect rect) {
        rect.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
        m17524c(rect);
    }

    /* renamed from: c */
    private void m17524c(@NonNull Rect rect) {
        rect.left += this.f24209f.left;
        rect.top += this.f24209f.top;
        rect.right -= this.f24209f.right;
        rect.bottom -= this.f24209f.bottom;
    }

    @NonNull
    public Drawable getContentBackground() {
        return getImpl().m17478h();
    }

    /* renamed from: a */
    private static int m17539a(int i, int i2) {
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
        if (motionEvent.getAction() != 0 || !m17537a(this.f24220t) || this.f24220t.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    /* loaded from: classes.dex */
    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo16909a(@NonNull CoordinatorLayout.C0437c cVar) {
            super.mo16909a(cVar);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        @VisibleForTesting
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo17507a(AbstractC4272a aVar) {
            super.mo17507a(aVar);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo17506a(boolean z) {
            super.mo17506a(z);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo17510a(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, int i) {
            return super.mo6088a(coordinatorLayout, floatingActionButton, i);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo17509a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton, @NonNull Rect rect) {
            return super.mo17515a(coordinatorLayout, floatingActionButton, rect);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo17508a(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
            return super.mo6079b(coordinatorLayout, floatingActionButton, view);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* renamed from: b */
        public /* bridge */ /* synthetic */ boolean mo17505b() {
            return super.mo17505b();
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
        private static final boolean f24226a = true;

        /* renamed from: b */
        private Rect f24227b;

        /* renamed from: c */
        private AbstractC4272a f24228c;

        /* renamed from: d */
        private boolean f24229d;

        public BaseBehavior() {
            this.f24229d = true;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4209R.styleable.FloatingActionButton_Behavior_Layout);
            this.f24229d = obtainStyledAttributes.getBoolean(C4209R.styleable.FloatingActionButton_Behavior_Layout_behavior_autoHide, true);
            obtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        public void mo17506a(boolean z) {
            this.f24229d = z;
        }

        /* renamed from: b */
        public boolean mo17505b() {
            return this.f24229d;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public void mo16909a(@NonNull CoordinatorLayout.C0437c cVar) {
            if (cVar.f4038h == 0) {
                cVar.f4038h = 80;
            }
        }

        /* renamed from: a */
        public boolean mo6079b(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                m17514a(coordinatorLayout, (AppBarLayout) view, floatingActionButton);
                return false;
            } else if (!m17512b(view)) {
                return false;
            } else {
                m17511b(view, floatingActionButton);
                return false;
            }
        }

        /* renamed from: b */
        private static boolean m17512b(@NonNull View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C0437c) {
                return ((CoordinatorLayout.C0437c) layoutParams).m40373b() instanceof BottomSheetBehavior;
            }
            return false;
        }

        @VisibleForTesting
        /* renamed from: a */
        public void mo17507a(AbstractC4272a aVar) {
            this.f24228c = aVar;
        }

        /* renamed from: a */
        private boolean m17516a(View view, FloatingActionButton floatingActionButton) {
            return this.f24229d && ((CoordinatorLayout.C0437c) floatingActionButton.getLayoutParams()).m40383a() == view.getId() && floatingActionButton.getUserSetVisibility() == 0;
        }

        /* renamed from: a */
        private boolean m17514a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, FloatingActionButton floatingActionButton) {
            if (!m17516a((View) appBarLayout, floatingActionButton)) {
                return false;
            }
            if (this.f24227b == null) {
                this.f24227b = new Rect();
            }
            Rect rect = this.f24227b;
            DescendantOffsetUtils.m17282b(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.m17527b(this.f24228c, false);
                return true;
            }
            floatingActionButton.m17535a(this.f24228c, false);
            return true;
        }

        /* renamed from: b */
        private boolean m17511b(View view, FloatingActionButton floatingActionButton) {
            if (!m17516a(view, floatingActionButton)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((CoordinatorLayout.C0437c) floatingActionButton.getLayoutParams()).topMargin) {
                floatingActionButton.m17527b(this.f24228c, false);
                return true;
            }
            floatingActionButton.m17535a(this.f24228c, false);
            return true;
        }

        /* renamed from: a */
        public boolean mo6088a(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, int i) {
            List<View> c = coordinatorLayout.m40410c(floatingActionButton);
            int size = c.size();
            for (int i2 = 0; i2 < size; i2++) {
                View view = c.get(i2);
                if (!(view instanceof AppBarLayout)) {
                    if (m17512b(view) && m17511b(view, floatingActionButton)) {
                        break;
                    }
                } else if (m17514a(coordinatorLayout, (AppBarLayout) view, floatingActionButton)) {
                    break;
                }
            }
            coordinatorLayout.m40415b(floatingActionButton, i);
            m17513a(coordinatorLayout, floatingActionButton);
            return true;
        }

        /* renamed from: a */
        public boolean mo17515a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton, @NonNull Rect rect) {
            Rect rect2 = floatingActionButton.f24209f;
            rect.set(floatingActionButton.getLeft() + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        /* renamed from: a */
        private void m17513a(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton) {
            int i;
            Rect rect = floatingActionButton.f24209f;
            if (rect != null && rect.centerX() > 0 && rect.centerY() > 0) {
                CoordinatorLayout.C0437c cVar = (CoordinatorLayout.C0437c) floatingActionButton.getLayoutParams();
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
                    ViewCompat.m38957n((View) floatingActionButton, i2);
                }
                if (i != 0) {
                    ViewCompat.m38954o((View) floatingActionButton, i);
                }
            }
        }
    }

    public float getCompatElevation() {
        return getImpl().mo17462a();
    }

    public void setCompatElevation(float f) {
        getImpl().m17502a(f);
    }

    public void setCompatElevationResource(@DimenRes int i) {
        setCompatElevation(getResources().getDimension(i));
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().m17491b();
    }

    public void setCompatHoveredFocusedTranslationZ(float f) {
        getImpl().m17490b(f);
    }

    public void setCompatHoveredFocusedTranslationZResource(@DimenRes int i) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i));
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().m17486c();
    }

    public void setCompatPressedTranslationZ(float f) {
        getImpl().m17485c(f);
    }

    public void setCompatPressedTranslationZResource(@DimenRes int i) {
        setCompatPressedTranslationZ(getResources().getDimension(i));
    }

    public MotionSpec getShowMotionSpec() {
        return getImpl().m17480e();
    }

    public void setShowMotionSpec(MotionSpec hVar) {
        getImpl().m17495a(hVar);
    }

    public void setShowMotionSpecResource(@AnimatorRes int i) {
        setShowMotionSpec(MotionSpec.m18097a(getContext(), i));
    }

    public MotionSpec getHideMotionSpec() {
        return getImpl().m17479f();
    }

    public void setHideMotionSpec(MotionSpec hVar) {
        getImpl().m17488b(hVar);
    }

    public void setHideMotionSpecResource(@AnimatorRes int i) {
        setHideMotionSpec(MotionSpec.m18097a(getContext(), i));
    }

    private FloatingActionButtonImpl getImpl() {
        if (this.f24223w == null) {
            this.f24223w = m17517h();
        }
        return this.f24223w;
    }

    /* renamed from: h */
    private FloatingActionButtonImpl m17517h() {
        if (Build.VERSION.SDK_INT >= 21) {
            return new FloatingActionButtonImplLollipop(this, new C4273b());
        }
        return new FloatingActionButtonImpl(this, new C4273b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$b */
    /* loaded from: classes.dex */
    public class C4273b implements ShadowViewDelegate {
        C4273b() {
        }

        @Override // com.google.android.material.p229h.ShadowViewDelegate
        /* renamed from: a */
        public float mo17429a() {
            return FloatingActionButton.this.getSizeDimension() / 2.0f;
        }

        @Override // com.google.android.material.p229h.ShadowViewDelegate
        /* renamed from: a */
        public void mo17428a(int i, int i2, int i3, int i4) {
            FloatingActionButton.this.f24209f.set(i, i2, i3, i4);
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            floatingActionButton.setPadding(i + floatingActionButton.f24218r, i2 + FloatingActionButton.this.f24218r, i3 + FloatingActionButton.this.f24218r, i4 + FloatingActionButton.this.f24218r);
        }

        @Override // com.google.android.material.p229h.ShadowViewDelegate
        /* renamed from: a */
        public void mo17427a(Drawable drawable) {
            FloatingActionButton.super.setBackgroundDrawable(drawable);
        }

        @Override // com.google.android.material.p229h.ShadowViewDelegate
        /* renamed from: b */
        public boolean mo17426b() {
            return FloatingActionButton.this.f24208e;
        }
    }
}
