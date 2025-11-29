package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.internal.VisibilityAwareImageButton;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p280i8.ExpandableWidget;
import tencent.p280i8.ExpandableWidgetHelper;
import tencent.p311j8.BorderDrawable;
import tencent.p311j8.C2605g;
import tencent.p311j8.C2606h;
import tencent.p311j8.FloatingActionButtonImpl;
import tencent.p311j8.FloatingActionButtonImplLollipop;
import tencent.p311j8.ViewTreeObserver$OnPreDrawListenerC2616j;
import tencent.p342k8.DescendantOffsetUtils;
import tencent.p342k8.ThemeEnforcement;
import tencent.p458o0.ViewCompat;
import tencent.p488p.AppCompatDrawableManager;
import tencent.p488p.AppCompatImageHelper;
import tencent.p528q8.ShadowViewDelegate;
import tencent.p559r8.MaterialShapeDrawable;
import tencent.p559r8.ShapeAppearanceModel;
import tencent.p559r8.Shapeable;
import tencent.p643u.SimpleArrayMap;
import tencent.p651u7.C5582a;
import tencent.p652u8.ExtendableSavedState;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p682v7.MotionSpec;
import tencent.p682v7.TransformationCallback;
import tencent.p745x8.MaterialThemeOverlay;

/* loaded from: classes.dex */
public class FloatingActionButton extends VisibilityAwareImageButton implements ExpandableWidget, Shapeable, CoordinatorLayout.AbstractC0107b {

    /* renamed from: b */
    public ColorStateList f2213b;

    /* renamed from: c */
    public PorterDuff.Mode f2214c;

    /* renamed from: d */
    public ColorStateList f2215d;

    /* renamed from: e */
    public PorterDuff.Mode f2216e;

    /* renamed from: f */
    public ColorStateList f2217f;

    /* renamed from: g */
    public int f2218g;

    /* renamed from: h */
    public int f2219h;

    /* renamed from: i */
    public int f2220i;

    /* renamed from: j */
    public int f2221j;

    /* renamed from: k */
    public int f2222k;

    /* renamed from: l */
    public boolean f2223l;

    /* renamed from: m */
    public final Rect f2224m;

    /* renamed from: n */
    public final Rect f2225n;

    /* renamed from: o */
    public final AppCompatImageHelper f2226o;

    /* renamed from: p */
    public final ExpandableWidgetHelper f2227p;

    /* renamed from: q */
    public C2606h f2228q;

    /* loaded from: classes.dex */
    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0395a {
        /* renamed from: a */
        public void mo118a(FloatingActionButton floatingActionButton) {
        }

        /* renamed from: b */
        public void mo117b(FloatingActionButton floatingActionButton) {
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$b */
    /* loaded from: classes.dex */
    public class C0396b implements ShadowViewDelegate {
        public C0396b() {
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$c */
    /* loaded from: classes.dex */
    public class C0397c<T extends FloatingActionButton> implements C2606h.AbstractC2611e {

        /* renamed from: a */
        public final TransformationCallback<T> f2231a;

        public C0397c(TransformationCallback<T> kVar) {
            this.f2231a = kVar;
        }

        @Override // tencent.p311j8.C2606h.AbstractC2611e
        /* renamed from: a */
        public void mo7783a() {
            TransformationCallback<T> kVar = this.f2231a;
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            BottomAppBar.C0352b bVar = (BottomAppBar.C0352b) kVar;
            Objects.requireNonNull(bVar);
            float translationX = floatingActionButton.getTranslationX();
            if (BottomAppBar.m11865B(BottomAppBar.this).f27395e != translationX) {
                BottomAppBar.m11865B(BottomAppBar.this).f27395e = translationX;
                BottomAppBar.this.f2016d0.invalidateSelf();
            }
            float f = 0.0f;
            float max = Math.max(0.0f, -floatingActionButton.getTranslationY());
            if (BottomAppBar.m11865B(BottomAppBar.this).f27394d != max) {
                BottomAppBar.m11865B(BottomAppBar.this).m115c(max);
                BottomAppBar.this.f2016d0.invalidateSelf();
            }
            MaterialShapeDrawable hVar = BottomAppBar.this.f2016d0;
            if (floatingActionButton.getVisibility() == 0) {
                f = floatingActionButton.getScaleY();
            }
            hVar.m3861r(f);
        }

        @Override // tencent.p311j8.C2606h.AbstractC2611e
        /* renamed from: b */
        public void mo7782b() {
            TransformationCallback<T> kVar = this.f2231a;
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            BottomAppBar.C0352b bVar = (BottomAppBar.C0352b) kVar;
            Objects.requireNonNull(bVar);
            BottomAppBar.this.f2016d0.m3861r(floatingActionButton.getVisibility() == 0 ? floatingActionButton.getScaleY() : 0.0f);
        }

        public boolean equals(Object obj) {
            return (obj instanceof C0397c) && ((C0397c) obj).f2231a.equals(this.f2231a);
        }

        public int hashCode() {
            return this.f2231a.hashCode();
        }
    }

    public FloatingActionButton(Context context) {
        this(context, null);
    }

    private C2606h getImpl() {
        if (this.f2228q == null) {
            this.f2228q = new FloatingActionButtonImplLollipop(this, new C0396b());
        }
        return this.f2228q;
    }

    /* renamed from: n */
    public static int m11764n(int i, int i2) {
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

    @Override // tencent.p280i8.ExpandableWidget
    /* renamed from: a */
    public boolean mo8128a() {
        return this.f2227p.f10805b;
    }

    /* renamed from: d */
    public void m11774d(Animator.AnimatorListener animatorListener) {
        C2606h impl = getImpl();
        if (impl.f11664w == null) {
            impl.f11664w = new ArrayList<>();
        }
        impl.f11664w.add(animatorListener);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().mo7775k(getDrawableState());
    }

    /* renamed from: e */
    public void m11773e(Animator.AnimatorListener animatorListener) {
        C2606h impl = getImpl();
        if (impl.f11663v == null) {
            impl.f11663v = new ArrayList<>();
        }
        impl.f11663v.add(animatorListener);
    }

    /* renamed from: f */
    public void m11772f(TransformationCallback<? extends FloatingActionButton> kVar) {
        C2606h impl = getImpl();
        C0397c cVar = new C0397c(kVar);
        if (impl.f11665x == null) {
            impl.f11665x = new ArrayList<>();
        }
        impl.f11665x.add(cVar);
    }

    @Deprecated
    /* renamed from: g */
    public boolean m11771g(Rect rect) {
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        if (!isLaidOut()) {
            return false;
        }
        rect.set(0, 0, getWidth(), getHeight());
        m11766l(rect);
        return true;
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return this.f2213b;
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f2214c;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0107b
    public CoordinatorLayout.AbstractC0108c<FloatingActionButton> getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().mo7780d();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().f11650i;
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().f11651j;
    }

    public Drawable getContentBackground() {
        return getImpl().f11646e;
    }

    public int getCustomSize() {
        return this.f2220i;
    }

    public int getExpandedComponentIdHint() {
        return this.f2227p.f10806c;
    }

    public MotionSpec getHideMotionSpec() {
        return getImpl().f11658q;
    }

    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f2217f;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    public ColorStateList getRippleColorStateList() {
        return this.f2217f;
    }

    public ShapeAppearanceModel getShapeAppearanceModel() {
        ShapeAppearanceModel lVar = getImpl().f11642a;
        Objects.requireNonNull(lVar);
        return lVar;
    }

    public MotionSpec getShowMotionSpec() {
        return getImpl().f11657p;
    }

    public int getSize() {
        return this.f2219h;
    }

    public int getSizeDimension() {
        return m11770h(this.f2219h);
    }

    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    public ColorStateList getSupportImageTintList() {
        return this.f2215d;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        return this.f2216e;
    }

    public boolean getUseCompatPadding() {
        return this.f2223l;
    }

    /* renamed from: h */
    public final int m11770h(int i) {
        int i2 = this.f2220i;
        if (i2 != 0) {
            return i2;
        }
        Resources resources = getResources();
        if (i != -1) {
            if (i != 1) {
                return resources.getDimensionPixelSize(R.dimen.design_fab_size_normal);
            }
            return resources.getDimensionPixelSize(R.dimen.design_fab_size_mini);
        } else if (Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470) {
            return m11770h(1);
        } else {
            return m11770h(0);
        }
    }

    /* renamed from: i */
    public void m11769i(AbstractC0395a aVar, boolean z) {
        C2606h impl = getImpl();
        tencent.p311j8.FloatingActionButton eVar = aVar == null ? null : new tencent.p311j8.FloatingActionButton(this, aVar);
        if (!impl.m7793g()) {
            Animator animator = impl.f11656o;
            if (animator != null) {
                animator.cancel();
            }
            if (impl.m7787t()) {
                MotionSpec hVar = impl.f11658q;
                if (hVar == null) {
                    if (impl.f11655n == null) {
                        impl.f11655n = MotionSpec.m2301b(impl.f11666y.getContext(), R.animator.design_fab_hide_motion_spec);
                    }
                    hVar = impl.f11655n;
                    Objects.requireNonNull(hVar);
                }
                AnimatorSet b = impl.m7795b(hVar, 0.0f, 0.0f, 0.0f);
                b.addListener(new FloatingActionButtonImpl(impl, z, eVar));
                ArrayList<Animator.AnimatorListener> arrayList = impl.f11664w;
                if (arrayList != null) {
                    Iterator<Animator.AnimatorListener> it = arrayList.iterator();
                    while (it.hasNext()) {
                        b.addListener(it.next());
                    }
                }
                b.start();
                return;
            }
            impl.f11666y.m11753b(z ? 8 : 4, z);
            if (eVar != null) {
                eVar.f11624a.mo118a(eVar.this$0);
            }
        }
    }

    /* renamed from: j */
    public boolean m11768j() {
        return getImpl().m7793g();
    }

    @Override // android.widget.ImageView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().mo7777i();
    }

    /* renamed from: k */
    public boolean m11767k() {
        return getImpl().m7792h();
    }

    /* renamed from: l */
    public final void m11766l(Rect rect) {
        int i = rect.left;
        Rect rect2 = this.f2224m;
        rect.left = i + rect2.left;
        rect.top += rect2.top;
        rect.right -= rect2.right;
        rect.bottom -= rect2.bottom;
    }

    /* renamed from: m */
    public final void m11765m() {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            ColorStateList colorStateList = this.f2215d;
            if (colorStateList == null) {
                drawable.clearColorFilter();
                return;
            }
            int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
            PorterDuff.Mode mode = this.f2216e;
            if (mode == null) {
                mode = PorterDuff.Mode.SRC_IN;
            }
            drawable.mutate().setColorFilter(AppCompatDrawableManager.m5191c(colorForState, mode));
        }
    }

    /* renamed from: o */
    public void m11763o(AbstractC0395a aVar, boolean z) {
        C2606h impl = getImpl();
        tencent.p311j8.FloatingActionButton eVar = aVar == null ? null : new tencent.p311j8.FloatingActionButton(this, aVar);
        if (!impl.m7792h()) {
            Animator animator = impl.f11656o;
            if (animator != null) {
                animator.cancel();
            }
            if (impl.m7787t()) {
                if (impl.f11666y.getVisibility() != 0) {
                    impl.f11666y.setAlpha(0.0f);
                    impl.f11666y.setScaleY(0.0f);
                    impl.f11666y.setScaleX(0.0f);
                    impl.m7789p(0.0f);
                }
                MotionSpec hVar = impl.f11657p;
                if (hVar == null) {
                    if (impl.f11654m == null) {
                        impl.f11654m = MotionSpec.m2301b(impl.f11666y.getContext(), R.animator.design_fab_show_motion_spec);
                    }
                    hVar = impl.f11654m;
                    Objects.requireNonNull(hVar);
                }
                AnimatorSet b = impl.m7795b(hVar, 1.0f, 1.0f, 1.0f);
                b.addListener(new C2605g(impl, z, eVar));
                ArrayList<Animator.AnimatorListener> arrayList = impl.f11663v;
                if (arrayList != null) {
                    Iterator<Animator.AnimatorListener> it = arrayList.iterator();
                    while (it.hasNext()) {
                        b.addListener(it.next());
                    }
                }
                b.start();
                return;
            }
            impl.f11666y.m11753b(0, z);
            impl.f11666y.setAlpha(1.0f);
            impl.f11666y.setScaleY(1.0f);
            impl.f11666y.setScaleX(1.0f);
            impl.m7789p(1.0f);
            if (eVar != null) {
                eVar.f11624a.mo117b(eVar.this$0);
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2606h impl = getImpl();
        MaterialShapeDrawable hVar = impl.f11643b;
        if (hVar != null) {
            AnimatorSetCompat.m2321q0(impl.f11666y, hVar);
        }
        if (impl.mo7773o()) {
            ViewTreeObserver viewTreeObserver = impl.f11666y.getViewTreeObserver();
            if (impl.f11641E == null) {
                impl.f11641E = new ViewTreeObserver$OnPreDrawListenerC2616j(impl);
            }
            viewTreeObserver.addOnPreDrawListener(impl.f11641E);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C2606h impl = getImpl();
        ViewTreeObserver viewTreeObserver = impl.f11666y.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = impl.f11641E;
        if (onPreDrawListener != null) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            impl.f11641E = null;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        int sizeDimension = getSizeDimension();
        this.f2221j = (sizeDimension - this.f2222k) / 2;
        getImpl().m7785w();
        int min = Math.min(m11764n(sizeDimension, i), m11764n(sizeDimension, i2));
        Rect rect = this.f2224m;
        setMeasuredDimension(rect.left + min + rect.right, min + rect.top + rect.bottom);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ExtendableSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ExtendableSavedState aVar = (ExtendableSavedState) parcelable;
        super.onRestoreInstanceState(aVar.f20428a);
        ExpandableWidgetHelper bVar = this.f2227p;
        Bundle orDefault = aVar.f21265c.getOrDefault("expandableWidgetHelper", null);
        Objects.requireNonNull(orDefault);
        Bundle bundle = orDefault;
        Objects.requireNonNull(bVar);
        bVar.f10805b = bundle.getBoolean("expanded", false);
        bVar.f10806c = bundle.getInt("expandedComponentIdHint", 0);
        if (bVar.f10805b) {
            ViewParent parent = bVar.f10804a.getParent();
            if (parent instanceof CoordinatorLayout) {
                ((CoordinatorLayout) parent).m12353h(bVar.f10804a);
            }
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable onSaveInstanceState = super.onSaveInstanceState();
        if (onSaveInstanceState == null) {
            onSaveInstanceState = new Bundle();
        }
        ExtendableSavedState aVar = new ExtendableSavedState(onSaveInstanceState);
        SimpleArrayMap<String, Bundle> hVar = aVar.f21265c;
        ExpandableWidgetHelper bVar = this.f2227p;
        Objects.requireNonNull(bVar);
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", bVar.f10805b);
        bundle.putInt("expandedComponentIdHint", bVar.f10806c);
        hVar.put("expandableWidgetHelper", bundle);
        return aVar;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || !m11771g(this.f2225n) || this.f2225n.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.f2213b != colorStateList) {
            this.f2213b = colorStateList;
            C2606h impl = getImpl();
            MaterialShapeDrawable hVar = impl.f11643b;
            if (hVar != null) {
                hVar.setTintList(colorStateList);
            }
            BorderDrawable cVar = impl.f11645d;
            if (cVar != null) {
                cVar.m7797b(colorStateList);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.f2214c != mode) {
            this.f2214c = mode;
            MaterialShapeDrawable hVar = getImpl().f11643b;
            if (hVar != null) {
                hVar.setTintMode(mode);
            }
        }
    }

    public void setCompatElevation(float f) {
        C2606h impl = getImpl();
        if (impl.f11649h != f) {
            impl.f11649h = f;
            impl.mo7774l(f, impl.f11650i, impl.f11651j);
        }
    }

    public void setCompatElevationResource(int i) {
        setCompatElevation(getResources().getDimension(i));
    }

    public void setCompatHoveredFocusedTranslationZ(float f) {
        C2606h impl = getImpl();
        if (impl.f11650i != f) {
            impl.f11650i = f;
            impl.mo7774l(impl.f11649h, f, impl.f11651j);
        }
    }

    public void setCompatHoveredFocusedTranslationZResource(int i) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i));
    }

    public void setCompatPressedTranslationZ(float f) {
        C2606h impl = getImpl();
        if (impl.f11651j != f) {
            impl.f11651j = f;
            impl.mo7774l(impl.f11649h, impl.f11650i, f);
        }
    }

    public void setCompatPressedTranslationZResource(int i) {
        setCompatPressedTranslationZ(getResources().getDimension(i));
    }

    public void setCustomSize(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("Custom size must be non-negative");
        } else if (i != this.f2220i) {
            this.f2220i = i;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        getImpl().m7784x(f);
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        if (z != getImpl().f11647f) {
            getImpl().f11647f = z;
            requestLayout();
        }
    }

    public void setExpandedComponentIdHint(int i) {
        this.f2227p.f10806c = i;
    }

    public void setHideMotionSpec(MotionSpec hVar) {
        getImpl().f11658q = hVar;
    }

    public void setHideMotionSpecResource(int i) {
        setHideMotionSpec(MotionSpec.m2301b(getContext(), i));
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            C2606h impl = getImpl();
            impl.m7789p(impl.f11660s);
            if (this.f2215d != null) {
                m11765m();
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        this.f2226o.m5180c(i);
        m11765m();
    }

    public void setRippleColor(int i) {
        setRippleColor(ColorStateList.valueOf(i));
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
        getImpl().m7791m();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
        getImpl().m7791m();
    }

    public void setShadowPaddingEnabled(boolean z) {
        C2606h impl = getImpl();
        impl.f11648g = z;
        impl.m7785w();
    }

    @Override // tencent.p559r8.Shapeable
    public void setShapeAppearanceModel(ShapeAppearanceModel lVar) {
        getImpl().m7788r(lVar);
    }

    public void setShowMotionSpec(MotionSpec hVar) {
        getImpl().f11657p = hVar;
    }

    public void setShowMotionSpecResource(int i) {
        setShowMotionSpec(MotionSpec.m2301b(getContext(), i));
    }

    public void setSize(int i) {
        this.f2220i = 0;
        if (i != this.f2219h) {
            this.f2219h = i;
            requestLayout();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        if (this.f2215d != colorStateList) {
            this.f2215d = colorStateList;
            m11765m();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        if (this.f2216e != mode) {
            this.f2216e = mode;
            m11765m();
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        getImpl().m7790n();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        getImpl().m7790n();
    }

    @Override // android.view.View
    public void setTranslationZ(float f) {
        super.setTranslationZ(f);
        getImpl().m7790n();
    }

    public void setUseCompatPadding(boolean z) {
        if (this.f2223l != z) {
            this.f2223l = z;
            getImpl().mo7776j();
        }
    }

    @Override // com.google.android.material.internal.VisibilityAwareImageButton, android.widget.ImageView, android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }

    /* loaded from: classes.dex */
    public static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.AbstractC0108c<T> {

        /* renamed from: a */
        public Rect f2229a;

        /* renamed from: b */
        public boolean f2230b;

        public BaseBehavior() {
            this.f2230b = true;
        }

        /* renamed from: B */
        public boolean m11762B(FloatingActionButton floatingActionButton, Rect rect) {
            Rect rect2 = floatingActionButton.f2224m;
            rect.set(floatingActionButton.getLeft() + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        /* renamed from: C */
        public final boolean m11761C(View view, FloatingActionButton floatingActionButton) {
            return this.f2230b && ((CoordinatorLayout.C0111f) floatingActionButton.getLayoutParams()).f824f == view.getId() && floatingActionButton.getUserSetVisibility() == 0;
        }

        /* renamed from: D */
        public final boolean m11760D(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, FloatingActionButton floatingActionButton) {
            if (!m11761C(appBarLayout, floatingActionButton)) {
                return false;
            }
            if (this.f2229a == null) {
                this.f2229a = new Rect();
            }
            Rect rect = this.f2229a;
            DescendantOffsetUtils.m7417a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.m11769i(null, false);
                return true;
            }
            floatingActionButton.m11763o(null, false);
            return true;
        }

        /* renamed from: E */
        public final boolean m11759E(View view, FloatingActionButton floatingActionButton) {
            if (!m11761C(view, floatingActionButton)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C0111f) floatingActionButton.getLayoutParams())).topMargin) {
                floatingActionButton.m11769i(null, false);
                return true;
            }
            floatingActionButton.m11763o(null, false);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo11758a(CoordinatorLayout coordinatorLayout, View view, Rect rect) {
            return m11762B((FloatingActionButton) view, rect);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
        /* renamed from: f */
        public void mo11640f(CoordinatorLayout.C0111f fVar) {
            if (fVar.f826h == 0) {
                fVar.f826h = 80;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
        /* renamed from: g */
        public boolean mo11651g(CoordinatorLayout coordinatorLayout, View view, View view2) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            if (view2 instanceof AppBarLayout) {
                m11760D(coordinatorLayout, (AppBarLayout) view2, floatingActionButton);
            } else {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof CoordinatorLayout.C0111f ? ((CoordinatorLayout.C0111f) layoutParams).f819a instanceof BottomSheetBehavior : false) {
                    m11759E(view2, floatingActionButton);
                }
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
        /* renamed from: k */
        public boolean mo1832k(CoordinatorLayout coordinatorLayout, View view, int i) {
            int i2;
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            List<View> l = coordinatorLayout.m12351l(floatingActionButton);
            int size = l.size();
            int i3 = 0;
            for (int i4 = 0; i4 < size; i4++) {
                View view2 = l.get(i4);
                if (!(view2 instanceof AppBarLayout)) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if ((layoutParams instanceof CoordinatorLayout.C0111f ? ((CoordinatorLayout.C0111f) layoutParams).f819a instanceof BottomSheetBehavior : false) && m11759E(view2, floatingActionButton)) {
                        break;
                    }
                } else if (m11760D(coordinatorLayout, (AppBarLayout) view2, floatingActionButton)) {
                    break;
                }
            }
            coordinatorLayout.m12343w(floatingActionButton, i);
            Rect rect = floatingActionButton.f2224m;
            if (rect == null || rect.centerX() <= 0 || rect.centerY() <= 0) {
                return true;
            }
            CoordinatorLayout.C0111f fVar = (CoordinatorLayout.C0111f) floatingActionButton.getLayoutParams();
            if (floatingActionButton.getRight() >= coordinatorLayout.getWidth() - ((ViewGroup.MarginLayoutParams) fVar).rightMargin) {
                i2 = rect.right;
            } else {
                i2 = floatingActionButton.getLeft() <= ((ViewGroup.MarginLayoutParams) fVar).leftMargin ? -rect.left : 0;
            }
            if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin) {
                i3 = rect.bottom;
            } else if (floatingActionButton.getTop() <= ((ViewGroup.MarginLayoutParams) fVar).topMargin) {
                i3 = -rect.top;
            }
            if (i3 != 0) {
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                floatingActionButton.offsetTopAndBottom(i3);
            }
            if (i2 == 0) {
                return true;
            }
            AtomicInteger atomicInteger2 = ViewCompat.f15283a;
            floatingActionButton.offsetLeftAndRight(i2);
            return true;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5582a.f21257s);
            this.f2230b = obtainStyledAttributes.getBoolean(0, true);
            obtainStyledAttributes.recycle();
        }
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.floatingActionButtonStyle);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (this.f2217f != colorStateList) {
            this.f2217f = colorStateList;
            getImpl().mo7772q(this.f2217f);
        }
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m1260a(context, attributeSet, i, 2131755718), attributeSet, i);
        this.f2224m = new Rect();
        this.f2225n = new Rect();
        Context context2 = getContext();
        TypedArray d = ThemeEnforcement.m7401d(context2, attributeSet, C5582a.f21256r, i, 2131755718, new int[0]);
        this.f2213b = AnimatorSetCompat.m2368M(context2, d, 1);
        this.f2214c = AnimatorSetCompat.m2335j0(d.getInt(2, -1), null);
        this.f2217f = AnimatorSetCompat.m2368M(context2, d, 12);
        this.f2219h = d.getInt(7, -1);
        this.f2220i = d.getDimensionPixelSize(6, 0);
        this.f2218g = d.getDimensionPixelSize(3, 0);
        float dimension = d.getDimension(4, 0.0f);
        float dimension2 = d.getDimension(9, 0.0f);
        float dimension3 = d.getDimension(11, 0.0f);
        this.f2223l = d.getBoolean(16, false);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.mtrl_fab_min_touch_target);
        this.f2222k = d.getDimensionPixelSize(10, 0);
        MotionSpec a = MotionSpec.m2302a(context2, d, 15);
        MotionSpec a2 = MotionSpec.m2302a(context2, d, 8);
        ShapeAppearanceModel a3 = ShapeAppearanceModel.m3848b(context2, attributeSet, i, 2131755718, ShapeAppearanceModel.f19662m).m3844a();
        boolean z = d.getBoolean(5, false);
        setEnabled(d.getBoolean(0, true));
        d.recycle();
        AppCompatImageHelper hVar = new AppCompatImageHelper(this);
        this.f2226o = hVar;
        hVar.m5181b(attributeSet, i);
        this.f2227p = new ExpandableWidgetHelper(this);
        getImpl().m7788r(a3);
        getImpl().mo7778f(this.f2213b, this.f2214c, this.f2217f, this.f2218g);
        getImpl().f11652k = dimensionPixelSize;
        C2606h impl = getImpl();
        if (impl.f11649h != dimension) {
            impl.f11649h = dimension;
            impl.mo7774l(dimension, impl.f11650i, impl.f11651j);
        }
        C2606h impl2 = getImpl();
        if (impl2.f11650i != dimension2) {
            impl2.f11650i = dimension2;
            impl2.mo7774l(impl2.f11649h, dimension2, impl2.f11651j);
        }
        C2606h impl3 = getImpl();
        if (impl3.f11651j != dimension3) {
            impl3.f11651j = dimension3;
            impl3.mo7774l(impl3.f11649h, impl3.f11650i, dimension3);
        }
        C2606h impl4 = getImpl();
        int i2 = this.f2222k;
        if (impl4.f11661t != i2) {
            impl4.f11661t = i2;
            impl4.m7789p(impl4.f11660s);
        }
        getImpl().f11657p = a;
        getImpl().f11658q = a2;
        getImpl().f11647f = z;
        setScaleType(ImageView.ScaleType.MATRIX);
    }
}
