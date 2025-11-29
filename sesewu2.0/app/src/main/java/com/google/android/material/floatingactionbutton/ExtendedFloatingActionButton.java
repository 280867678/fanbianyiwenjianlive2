package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import com.qq.ssw6.R;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p311j8.AnimatorTracker;
import tencent.p311j8.BaseMotionStrategy;
import tencent.p311j8.MotionStrategy;
import tencent.p342k8.DescendantOffsetUtils;
import tencent.p342k8.ThemeEnforcement;
import tencent.p458o0.ViewCompat;
import tencent.p559r8.ShapeAppearanceModel;
import tencent.p651u7.C5582a;
import tencent.p682v7.MotionSpec;
import tencent.p745x8.MaterialThemeOverlay;

/* loaded from: classes.dex */
public class ExtendedFloatingActionButton extends MaterialButton implements CoordinatorLayout.AbstractC0107b {

    /* renamed from: P */
    public static final Property<View, Float> f2189P = new C0386c(Float.class, "width");

    /* renamed from: Q */
    public static final Property<View, Float> f2190Q = new C0387d(Float.class, "height");

    /* renamed from: R */
    public static final Property<View, Float> f2191R = new C0388e(Float.class, "paddingStart");

    /* renamed from: S */
    public static final Property<View, Float> f2192S = new C0389f(Float.class, "paddingEnd");

    /* renamed from: A */
    public final CoordinatorLayout.AbstractC0108c<ExtendedFloatingActionButton> f2193A;

    /* renamed from: B */
    public boolean f2194B;

    /* renamed from: C */
    public boolean f2195C;

    /* renamed from: D */
    public boolean f2196D;

    /* renamed from: O */
    public ColorStateList f2197O;

    /* renamed from: r */
    public int f2198r;

    /* renamed from: s */
    public final AnimatorTracker f2199s;

    /* renamed from: t */
    public final MotionStrategy f2200t;

    /* renamed from: u */
    public final MotionStrategy f2201u;

    /* renamed from: v */
    public final MotionStrategy f2202v;

    /* renamed from: w */
    public final MotionStrategy f2203w;

    /* renamed from: x */
    public final int f2204x;

    /* renamed from: y */
    public int f2205y;

    /* renamed from: z */
    public int f2206z;

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$a */
    /* loaded from: classes.dex */
    public class C0384a implements AbstractC0394k {
        public C0384a() {
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC0394k
        /* renamed from: a */
        public int mo11780a() {
            return ExtendedFloatingActionButton.this.getMeasuredHeight();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC0394k
        /* renamed from: b */
        public int mo11779b() {
            return ExtendedFloatingActionButton.this.f2206z;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC0394k
        /* renamed from: c */
        public int mo11778c() {
            return ExtendedFloatingActionButton.this.f2205y;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC0394k
        /* renamed from: d */
        public int mo11777d() {
            int measuredWidth = ExtendedFloatingActionButton.this.getMeasuredWidth() - (ExtendedFloatingActionButton.this.getCollapsedPadding() * 2);
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            return measuredWidth + extendedFloatingActionButton.f2205y + extendedFloatingActionButton.f2206z;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC0394k
        /* renamed from: e */
        public ViewGroup.LayoutParams mo11776e() {
            return new ViewGroup.LayoutParams(-2, -2);
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$b */
    /* loaded from: classes.dex */
    public class C0385b implements AbstractC0394k {
        public C0385b() {
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC0394k
        /* renamed from: a */
        public int mo11780a() {
            return ExtendedFloatingActionButton.this.getCollapsedSize();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC0394k
        /* renamed from: b */
        public int mo11779b() {
            return ExtendedFloatingActionButton.this.getCollapsedPadding();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC0394k
        /* renamed from: c */
        public int mo11778c() {
            return ExtendedFloatingActionButton.this.getCollapsedPadding();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC0394k
        /* renamed from: d */
        public int mo11777d() {
            return ExtendedFloatingActionButton.this.getCollapsedSize();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC0394k
        /* renamed from: e */
        public ViewGroup.LayoutParams mo11776e() {
            return new ViewGroup.LayoutParams(ExtendedFloatingActionButton.this.getCollapsedSize(), ExtendedFloatingActionButton.this.getCollapsedSize());
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$c */
    /* loaded from: classes.dex */
    public static class C0386c extends Property<View, Float> {
        public C0386c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Float get(View view) {
            return Float.valueOf(view.getLayoutParams().width);
        }

        @Override // android.util.Property
        public void set(View view, Float f) {
            View view2 = view;
            view2.getLayoutParams().width = f.intValue();
            view2.requestLayout();
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$d */
    /* loaded from: classes.dex */
    public static class C0387d extends Property<View, Float> {
        public C0387d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Float get(View view) {
            return Float.valueOf(view.getLayoutParams().height);
        }

        @Override // android.util.Property
        public void set(View view, Float f) {
            View view2 = view;
            view2.getLayoutParams().height = f.intValue();
            view2.requestLayout();
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$e */
    /* loaded from: classes.dex */
    public static class C0388e extends Property<View, Float> {
        public C0388e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Float get(View view) {
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            return Float.valueOf(view.getPaddingStart());
        }

        @Override // android.util.Property
        public void set(View view, Float f) {
            View view2 = view;
            int intValue = f.intValue();
            int paddingTop = view2.getPaddingTop();
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            view2.setPaddingRelative(intValue, paddingTop, view2.getPaddingEnd(), view2.getPaddingBottom());
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$f */
    /* loaded from: classes.dex */
    public static class C0389f extends Property<View, Float> {
        public C0389f(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Float get(View view) {
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            return Float.valueOf(view.getPaddingEnd());
        }

        @Override // android.util.Property
        public void set(View view, Float f) {
            View view2 = view;
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            view2.setPaddingRelative(view2.getPaddingStart(), view2.getPaddingTop(), f.intValue(), view2.getPaddingBottom());
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$g */
    /* loaded from: classes.dex */
    public class C0390g extends BaseMotionStrategy {

        /* renamed from: g */
        public final AbstractC0394k f2210g;

        /* renamed from: h */
        public final boolean f2211h;

        public C0390g(AnimatorTracker aVar, AbstractC0394k kVar, boolean z) {
            super(ExtendedFloatingActionButton.this, aVar);
            this.f2210g = kVar;
            this.f2211h = z;
        }

        @Override // tencent.p311j8.BaseMotionStrategy, tencent.p311j8.MotionStrategy
        /* renamed from: a */
        public void mo7768a() {
            super.mo7768a();
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.f2195C = false;
            extendedFloatingActionButton.setHorizontallyScrolling(false);
            ViewGroup.LayoutParams layoutParams = ExtendedFloatingActionButton.this.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = this.f2210g.mo11776e().width;
                layoutParams.height = this.f2210g.mo11776e().height;
            }
        }

        @Override // tencent.p311j8.MotionStrategy
        /* renamed from: c */
        public int mo7766c() {
            return this.f2211h ? R.animator.mtrl_extended_fab_change_size_expand_motion_spec : R.animator.mtrl_extended_fab_change_size_collapse_motion_spec;
        }

        @Override // tencent.p311j8.MotionStrategy
        /* renamed from: d */
        public void mo7765d() {
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.f2194B = this.f2211h;
            ViewGroup.LayoutParams layoutParams = extendedFloatingActionButton.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = this.f2210g.mo11776e().width;
                layoutParams.height = this.f2210g.mo11776e().height;
                ExtendedFloatingActionButton extendedFloatingActionButton2 = ExtendedFloatingActionButton.this;
                int c = this.f2210g.mo11778c();
                int paddingTop = ExtendedFloatingActionButton.this.getPaddingTop();
                int b = this.f2210g.mo11779b();
                int paddingBottom = ExtendedFloatingActionButton.this.getPaddingBottom();
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                extendedFloatingActionButton2.setPaddingRelative(c, paddingTop, b, paddingBottom);
                ExtendedFloatingActionButton.this.requestLayout();
            }
        }

        @Override // tencent.p311j8.BaseMotionStrategy, tencent.p311j8.MotionStrategy
        /* renamed from: e */
        public AnimatorSet mo7764e() {
            MotionSpec i = m7799i();
            if (i.m2296g("width")) {
                PropertyValuesHolder[] e = i.m2298e("width");
                e[0].setFloatValues(ExtendedFloatingActionButton.this.getWidth(), this.f2210g.mo11777d());
                i.f22494b.put("width", e);
            }
            if (i.m2296g("height")) {
                PropertyValuesHolder[] e2 = i.m2298e("height");
                e2[0].setFloatValues(ExtendedFloatingActionButton.this.getHeight(), this.f2210g.mo11780a());
                i.f22494b.put("height", e2);
            }
            if (i.m2296g("paddingStart")) {
                PropertyValuesHolder[] e3 = i.m2298e("paddingStart");
                PropertyValuesHolder propertyValuesHolder = e3[0];
                ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                propertyValuesHolder.setFloatValues(extendedFloatingActionButton.getPaddingStart(), this.f2210g.mo11778c());
                i.f22494b.put("paddingStart", e3);
            }
            if (i.m2296g("paddingEnd")) {
                PropertyValuesHolder[] e4 = i.m2298e("paddingEnd");
                PropertyValuesHolder propertyValuesHolder2 = e4[0];
                ExtendedFloatingActionButton extendedFloatingActionButton2 = ExtendedFloatingActionButton.this;
                AtomicInteger atomicInteger2 = ViewCompat.f15283a;
                propertyValuesHolder2.setFloatValues(extendedFloatingActionButton2.getPaddingEnd(), this.f2210g.mo11779b());
                i.f22494b.put("paddingEnd", e4);
            }
            if (i.m2296g("labelOpacity")) {
                PropertyValuesHolder[] e5 = i.m2298e("labelOpacity");
                boolean z = this.f2211h;
                float f = 0.0f;
                float f2 = z ? 0.0f : 1.0f;
                if (z) {
                    f = 1.0f;
                }
                e5[0].setFloatValues(f2, f);
                i.f22494b.put("labelOpacity", e5);
            }
            return m7800h(i);
        }

        @Override // tencent.p311j8.MotionStrategy
        /* renamed from: f */
        public void mo7763f(AbstractC0392i iVar) {
            if (iVar != null) {
                if (this.f2211h) {
                    throw null;
                }
                throw null;
            }
        }

        @Override // tencent.p311j8.MotionStrategy
        /* renamed from: g */
        public boolean mo7762g() {
            boolean z = this.f2211h;
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            return z == extendedFloatingActionButton.f2194B || extendedFloatingActionButton.getIcon() == null || TextUtils.isEmpty(ExtendedFloatingActionButton.this.getText());
        }

        @Override // tencent.p311j8.BaseMotionStrategy, tencent.p311j8.MotionStrategy
        public void onAnimationStart(Animator animator) {
            AnimatorTracker aVar = this.f11603d;
            Animator animator2 = aVar.f11599a;
            if (animator2 != null) {
                animator2.cancel();
            }
            aVar.f11599a = animator;
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.f2194B = this.f2211h;
            extendedFloatingActionButton.f2195C = true;
            extendedFloatingActionButton.setHorizontallyScrolling(true);
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$h */
    /* loaded from: classes.dex */
    public class C0391h extends BaseMotionStrategy {

        /* renamed from: g */
        public boolean f2212g;

        public C0391h(AnimatorTracker aVar) {
            super(ExtendedFloatingActionButton.this, aVar);
        }

        @Override // tencent.p311j8.BaseMotionStrategy, tencent.p311j8.MotionStrategy
        /* renamed from: a */
        public void mo7768a() {
            super.mo7768a();
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.f2198r = 0;
            if (!this.f2212g) {
                extendedFloatingActionButton.setVisibility(8);
            }
        }

        @Override // tencent.p311j8.BaseMotionStrategy, tencent.p311j8.MotionStrategy
        /* renamed from: b */
        public void mo7767b() {
            this.f11603d.f11599a = null;
            this.f2212g = true;
        }

        @Override // tencent.p311j8.MotionStrategy
        /* renamed from: c */
        public int mo7766c() {
            return R.animator.mtrl_extended_fab_hide_motion_spec;
        }

        @Override // tencent.p311j8.MotionStrategy
        /* renamed from: d */
        public void mo7765d() {
            ExtendedFloatingActionButton.this.setVisibility(8);
        }

        @Override // tencent.p311j8.MotionStrategy
        /* renamed from: f */
        public void mo7763f(AbstractC0392i iVar) {
            if (iVar != null) {
                throw null;
            }
        }

        @Override // tencent.p311j8.MotionStrategy
        /* renamed from: g */
        public boolean mo7762g() {
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            Property<View, Float> property = ExtendedFloatingActionButton.f2189P;
            if (extendedFloatingActionButton.getVisibility() == 0) {
                if (extendedFloatingActionButton.f2198r != 1) {
                    return false;
                }
            } else if (extendedFloatingActionButton.f2198r == 2) {
                return false;
            }
            return true;
        }

        @Override // tencent.p311j8.BaseMotionStrategy, tencent.p311j8.MotionStrategy
        public void onAnimationStart(Animator animator) {
            AnimatorTracker aVar = this.f11603d;
            Animator animator2 = aVar.f11599a;
            if (animator2 != null) {
                animator2.cancel();
            }
            aVar.f11599a = animator;
            this.f2212g = false;
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.f2198r = 1;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$i */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0392i {
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$j */
    /* loaded from: classes.dex */
    public class C0393j extends BaseMotionStrategy {
        public C0393j(AnimatorTracker aVar) {
            super(ExtendedFloatingActionButton.this, aVar);
        }

        @Override // tencent.p311j8.BaseMotionStrategy, tencent.p311j8.MotionStrategy
        /* renamed from: a */
        public void mo7768a() {
            super.mo7768a();
            ExtendedFloatingActionButton.this.f2198r = 0;
        }

        @Override // tencent.p311j8.MotionStrategy
        /* renamed from: c */
        public int mo7766c() {
            return R.animator.mtrl_extended_fab_show_motion_spec;
        }

        @Override // tencent.p311j8.MotionStrategy
        /* renamed from: d */
        public void mo7765d() {
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.setAlpha(1.0f);
            ExtendedFloatingActionButton.this.setScaleY(1.0f);
            ExtendedFloatingActionButton.this.setScaleX(1.0f);
        }

        @Override // tencent.p311j8.MotionStrategy
        /* renamed from: f */
        public void mo7763f(AbstractC0392i iVar) {
            if (iVar != null) {
                throw null;
            }
        }

        @Override // tencent.p311j8.MotionStrategy
        /* renamed from: g */
        public boolean mo7762g() {
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            Property<View, Float> property = ExtendedFloatingActionButton.f2189P;
            return extendedFloatingActionButton.m11786j();
        }

        @Override // tencent.p311j8.BaseMotionStrategy, tencent.p311j8.MotionStrategy
        public void onAnimationStart(Animator animator) {
            AnimatorTracker aVar = this.f11603d;
            Animator animator2 = aVar.f11599a;
            if (animator2 != null) {
                animator2.cancel();
            }
            aVar.f11599a = animator;
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.f2198r = 2;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$k */
    /* loaded from: classes.dex */
    public interface AbstractC0394k {
        /* renamed from: a */
        int mo11780a();

        /* renamed from: b */
        int mo11779b();

        /* renamed from: c */
        int mo11778c();

        /* renamed from: d */
        int mo11777d();

        /* renamed from: e */
        ViewGroup.LayoutParams mo11776e();
    }

    public ExtendedFloatingActionButton(Context context) {
        this(context, null);
    }

    /* renamed from: i */
    public static void m11787i(ExtendedFloatingActionButton extendedFloatingActionButton, MotionStrategy lVar) {
        Objects.requireNonNull(extendedFloatingActionButton);
        if (!lVar.mo7762g()) {
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            if (!((extendedFloatingActionButton.isLaidOut() || (!extendedFloatingActionButton.m11786j() && extendedFloatingActionButton.f2196D)) && !extendedFloatingActionButton.isInEditMode())) {
                lVar.mo7765d();
                lVar.mo7763f(null);
                return;
            }
            extendedFloatingActionButton.measure(0, 0);
            AnimatorSet e = lVar.mo7764e();
            e.addListener(new tencent.p311j8.ExtendedFloatingActionButton(extendedFloatingActionButton, lVar));
            for (Animator.AnimatorListener animatorListener : ((BaseMotionStrategy) lVar).f11602c) {
                e.addListener(animatorListener);
            }
            e.start();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0107b
    public CoordinatorLayout.AbstractC0108c<ExtendedFloatingActionButton> getBehavior() {
        return this.f2193A;
    }

    public int getCollapsedPadding() {
        return (getCollapsedSize() - getIconSize()) / 2;
    }

    public int getCollapsedSize() {
        int i = this.f2204x;
        if (i >= 0) {
            return i;
        }
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        return (Math.min(getPaddingStart(), getPaddingEnd()) * 2) + getIconSize();
    }

    public MotionSpec getExtendMotionSpec() {
        return ((BaseMotionStrategy) this.f2201u).f11605f;
    }

    public MotionSpec getHideMotionSpec() {
        return ((BaseMotionStrategy) this.f2203w).f11605f;
    }

    public MotionSpec getShowMotionSpec() {
        return ((BaseMotionStrategy) this.f2202v).f11605f;
    }

    public MotionSpec getShrinkMotionSpec() {
        return ((BaseMotionStrategy) this.f2200t).f11605f;
    }

    /* renamed from: j */
    public final boolean m11786j() {
        return getVisibility() != 0 ? this.f2198r == 2 : this.f2198r != 1;
    }

    /* renamed from: k */
    public final void m11785k() {
        this.f2197O = getTextColors();
    }

    /* renamed from: l */
    public void m11784l(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
    }

    @Override // com.google.android.material.button.MaterialButton, android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f2194B && TextUtils.isEmpty(getText()) && getIcon() != null) {
            this.f2194B = false;
            this.f2200t.mo7765d();
        }
    }

    public void setAnimateShowBeforeLayout(boolean z) {
        this.f2196D = z;
    }

    public void setExtendMotionSpec(MotionSpec hVar) {
        ((BaseMotionStrategy) this.f2201u).f11605f = hVar;
    }

    public void setExtendMotionSpecResource(int i) {
        setExtendMotionSpec(MotionSpec.m2301b(getContext(), i));
    }

    public void setExtended(boolean z) {
        if (this.f2194B != z) {
            MotionStrategy lVar = z ? this.f2201u : this.f2200t;
            if (!lVar.mo7762g()) {
                lVar.mo7765d();
            }
        }
    }

    public void setHideMotionSpec(MotionSpec hVar) {
        ((BaseMotionStrategy) this.f2203w).f11605f = hVar;
    }

    public void setHideMotionSpecResource(int i) {
        setHideMotionSpec(MotionSpec.m2301b(getContext(), i));
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
        if (this.f2194B && !this.f2195C) {
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            this.f2205y = getPaddingStart();
            this.f2206z = getPaddingEnd();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
        super.setPaddingRelative(i, i2, i3, i4);
        if (this.f2194B && !this.f2195C) {
            this.f2205y = i;
            this.f2206z = i3;
        }
    }

    public void setShowMotionSpec(MotionSpec hVar) {
        ((BaseMotionStrategy) this.f2202v).f11605f = hVar;
    }

    public void setShowMotionSpecResource(int i) {
        setShowMotionSpec(MotionSpec.m2301b(getContext(), i));
    }

    public void setShrinkMotionSpec(MotionSpec hVar) {
        ((BaseMotionStrategy) this.f2200t).f11605f = hVar;
    }

    public void setShrinkMotionSpecResource(int i) {
        setShrinkMotionSpec(MotionSpec.m2301b(getContext(), i));
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        super.setTextColor(i);
        m11785k();
    }

    public ExtendedFloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.extendedFloatingActionButtonStyle);
    }

    /* loaded from: classes.dex */
    public static class ExtendedFloatingActionButtonBehavior<T extends ExtendedFloatingActionButton> extends CoordinatorLayout.AbstractC0108c<T> {

        /* renamed from: a */
        public Rect f2207a;

        /* renamed from: b */
        public boolean f2208b;

        /* renamed from: c */
        public boolean f2209c;

        public ExtendedFloatingActionButtonBehavior() {
            this.f2208b = false;
            this.f2209c = true;
        }

        /* renamed from: B */
        public final boolean m11783B(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            return (this.f2208b || this.f2209c) && ((CoordinatorLayout.C0111f) extendedFloatingActionButton.getLayoutParams()).f824f == view.getId();
        }

        /* renamed from: C */
        public final boolean m11782C(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, ExtendedFloatingActionButton extendedFloatingActionButton) {
            MotionStrategy lVar;
            MotionStrategy lVar2;
            if (!m11783B(appBarLayout, extendedFloatingActionButton)) {
                return false;
            }
            if (this.f2207a == null) {
                this.f2207a = new Rect();
            }
            Rect rect = this.f2207a;
            DescendantOffsetUtils.m7417a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                if (this.f2209c) {
                    lVar2 = extendedFloatingActionButton.f2200t;
                } else {
                    lVar2 = extendedFloatingActionButton.f2203w;
                }
                ExtendedFloatingActionButton.m11787i(extendedFloatingActionButton, lVar2);
                return true;
            }
            if (this.f2209c) {
                lVar = extendedFloatingActionButton.f2201u;
            } else {
                lVar = extendedFloatingActionButton.f2202v;
            }
            ExtendedFloatingActionButton.m11787i(extendedFloatingActionButton, lVar);
            return true;
        }

        /* renamed from: D */
        public final boolean m11781D(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            MotionStrategy lVar;
            MotionStrategy lVar2;
            if (!m11783B(view, extendedFloatingActionButton)) {
                return false;
            }
            if (view.getTop() < (extendedFloatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C0111f) extendedFloatingActionButton.getLayoutParams())).topMargin) {
                if (this.f2209c) {
                    lVar2 = extendedFloatingActionButton.f2200t;
                } else {
                    lVar2 = extendedFloatingActionButton.f2203w;
                }
                ExtendedFloatingActionButton.m11787i(extendedFloatingActionButton, lVar2);
                return true;
            }
            if (this.f2209c) {
                lVar = extendedFloatingActionButton.f2201u;
            } else {
                lVar = extendedFloatingActionButton.f2202v;
            }
            ExtendedFloatingActionButton.m11787i(extendedFloatingActionButton, lVar);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo11758a(CoordinatorLayout coordinatorLayout, View view, Rect rect) {
            ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) view;
            return false;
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
            ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) view;
            if (view2 instanceof AppBarLayout) {
                m11782C(coordinatorLayout, (AppBarLayout) view2, extendedFloatingActionButton);
            } else {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof CoordinatorLayout.C0111f ? ((CoordinatorLayout.C0111f) layoutParams).f819a instanceof BottomSheetBehavior : false) {
                    m11781D(view2, extendedFloatingActionButton);
                }
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
        /* renamed from: k */
        public boolean mo1832k(CoordinatorLayout coordinatorLayout, View view, int i) {
            ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) view;
            List<View> l = coordinatorLayout.m12351l(extendedFloatingActionButton);
            int size = l.size();
            for (int i2 = 0; i2 < size; i2++) {
                View view2 = l.get(i2);
                if (!(view2 instanceof AppBarLayout)) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if ((layoutParams instanceof CoordinatorLayout.C0111f ? ((CoordinatorLayout.C0111f) layoutParams).f819a instanceof BottomSheetBehavior : false) && m11781D(view2, extendedFloatingActionButton)) {
                        break;
                    }
                } else if (m11782C(coordinatorLayout, (AppBarLayout) view2, extendedFloatingActionButton)) {
                    break;
                }
            }
            coordinatorLayout.m12343w(extendedFloatingActionButton, i);
            return true;
        }

        public ExtendedFloatingActionButtonBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5582a.f21255q);
            this.f2208b = obtainStyledAttributes.getBoolean(0, false);
            this.f2209c = obtainStyledAttributes.getBoolean(1, true);
            obtainStyledAttributes.recycle();
        }
    }

    public ExtendedFloatingActionButton(Context context, AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m1260a(context, attributeSet, i, 2131755773), attributeSet, i);
        this.f2198r = 0;
        AnimatorTracker aVar = new AnimatorTracker();
        this.f2199s = aVar;
        C0393j jVar = new C0393j(aVar);
        this.f2202v = jVar;
        C0391h hVar = new C0391h(aVar);
        this.f2203w = hVar;
        this.f2194B = true;
        this.f2195C = false;
        this.f2196D = false;
        Context context2 = getContext();
        this.f2193A = new ExtendedFloatingActionButtonBehavior(context2, attributeSet);
        TypedArray d = ThemeEnforcement.m7401d(context2, attributeSet, C5582a.f21254p, i, 2131755773, new int[0]);
        MotionSpec a = MotionSpec.m2302a(context2, d, 4);
        MotionSpec a2 = MotionSpec.m2302a(context2, d, 3);
        MotionSpec a3 = MotionSpec.m2302a(context2, d, 2);
        MotionSpec a4 = MotionSpec.m2302a(context2, d, 5);
        this.f2204x = d.getDimensionPixelSize(0, -1);
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        this.f2205y = getPaddingStart();
        this.f2206z = getPaddingEnd();
        AnimatorTracker aVar2 = new AnimatorTracker();
        C0390g gVar = new C0390g(aVar2, new C0384a(), true);
        this.f2201u = gVar;
        C0390g gVar2 = new C0390g(aVar2, new C0385b(), false);
        this.f2200t = gVar2;
        jVar.f11605f = a;
        hVar.f11605f = a2;
        gVar.f11605f = a3;
        gVar2.f11605f = a4;
        d.recycle();
        setShapeAppearanceModel(ShapeAppearanceModel.m3848b(context2, attributeSet, i, 2131755773, ShapeAppearanceModel.f19662m).m3844a());
        m11785k();
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
        m11785k();
    }
}
