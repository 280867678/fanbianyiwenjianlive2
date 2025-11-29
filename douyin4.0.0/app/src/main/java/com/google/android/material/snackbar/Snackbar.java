package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.C4209R;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class Snackbar extends BaseTransientBottomBar<Snackbar> {

    /* renamed from: k */
    public static final int f24593k = -2;

    /* renamed from: l */
    public static final int f24594l = -1;

    /* renamed from: m */
    public static final int f24595m = 0;

    /* renamed from: p */
    private static final int[] f24596p = {C4209R.attr.snackbarButtonStyle};

    /* renamed from: n */
    private final AccessibilityManager f24597n;

    /* renamed from: o */
    private boolean f24598o;
    @Nullable

    /* renamed from: q */
    private BaseTransientBottomBar.BaseCallback<Snackbar> f24599q;

    @IntRange(from = 1)
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public @interface Duration {
    }

    /* renamed from: com.google.android.material.snackbar.Snackbar$a */
    /* loaded from: classes.dex */
    public static class C4333a extends BaseTransientBottomBar.BaseCallback<Snackbar> {

        /* renamed from: f */
        public static final int f24602f = 0;

        /* renamed from: g */
        public static final int f24603g = 1;

        /* renamed from: h */
        public static final int f24604h = 2;

        /* renamed from: i */
        public static final int f24605i = 3;

        /* renamed from: j */
        public static final int f24606j = 4;

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo17143a(Snackbar snackbar) {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo17142a(Snackbar snackbar, int i) {
        }
    }

    private Snackbar(ViewGroup viewGroup, View view, ContentViewCallback aVar) {
        super(viewGroup, view, aVar);
        this.f24597n = (AccessibilityManager) viewGroup.getContext().getSystemService("accessibility");
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    /* renamed from: g */
    public void mo17148g() {
        super.mo17148g();
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    /* renamed from: h */
    public void mo17147h() {
        super.mo17147h();
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    /* renamed from: i */
    public boolean mo17146i() {
        return super.mo17146i();
    }

    @NonNull
    /* renamed from: a */
    public static Snackbar m17155a(@NonNull View view, @NonNull CharSequence charSequence, int i) {
        ViewGroup a = m17157a(view);
        if (a != null) {
            SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) LayoutInflater.from(a.getContext()).inflate(m17159a(a.getContext()) ? C4209R.C4212layout.mtrl_layout_snackbar_include : C4209R.C4212layout.design_layout_snackbar_include, a, false);
            Snackbar snackbar = new Snackbar(a, snackbarContentLayout, snackbarContentLayout);
            snackbar.m17153a(charSequence);
            snackbar.m17195a(i);
            return snackbar;
        }
        throw new IllegalArgumentException("No suitable parent found from the given view. Please provide a valid view.");
    }

    /* renamed from: a */
    protected static boolean m17159a(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(f24596p);
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId != -1;
    }

    @NonNull
    /* renamed from: a */
    public static Snackbar m17156a(@NonNull View view, @StringRes int i, int i2) {
        return m17155a(view, view.getResources().getText(i), i2);
    }

    /* renamed from: a */
    private static ViewGroup m17157a(View view) {
        ViewGroup viewGroup = null;
        while (!(view instanceof CoordinatorLayout)) {
            if (view instanceof FrameLayout) {
                if (view.getId() == 16908290) {
                    return (ViewGroup) view;
                }
                viewGroup = (ViewGroup) view;
            }
            if (view != null) {
                ViewParent parent = view.getParent();
                if (parent instanceof View) {
                    view = (View) parent;
                    continue;
                } else {
                    view = null;
                    continue;
                }
            }
            if (view == null) {
                return viewGroup;
            }
        }
        return (ViewGroup) view;
    }

    @NonNull
    /* renamed from: a */
    public Snackbar m17153a(@NonNull CharSequence charSequence) {
        ((SnackbarContentLayout) this.f24557i.getChildAt(0)).getMessageView().setText(charSequence);
        return this;
    }

    @NonNull
    /* renamed from: e */
    public Snackbar m17150e(@StringRes int i) {
        return m17153a(m17185e().getText(i));
    }

    @NonNull
    /* renamed from: a */
    public Snackbar m17160a(@StringRes int i, View.OnClickListener onClickListener) {
        return m17152a(m17185e().getText(i), onClickListener);
    }

    @NonNull
    /* renamed from: a */
    public Snackbar m17152a(CharSequence charSequence, final View.OnClickListener onClickListener) {
        Button actionView = ((SnackbarContentLayout) this.f24557i.getChildAt(0)).getActionView();
        if (TextUtils.isEmpty(charSequence) || onClickListener == null) {
            actionView.setVisibility(8);
            actionView.setOnClickListener(null);
            this.f24598o = false;
        } else {
            this.f24598o = true;
            actionView.setVisibility(0);
            actionView.setText(charSequence);
            actionView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.snackbar.Snackbar.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    onClickListener.onClick(view);
                    Snackbar.this.m17190b(1);
                }
            });
        }
        return this;
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    /* renamed from: c */
    public int mo17151c() {
        if (!this.f24598o || !this.f24597n.isTouchExplorationEnabled()) {
            return super.mo17151c();
        }
        return -2;
    }

    @NonNull
    /* renamed from: a */
    public Snackbar m17158a(ColorStateList colorStateList) {
        ((SnackbarContentLayout) this.f24557i.getChildAt(0)).getActionView().setTextColor(colorStateList);
        return this;
    }

    @NonNull
    /* renamed from: f */
    public Snackbar m17149f(@ColorInt int i) {
        ((SnackbarContentLayout) this.f24557i.getChildAt(0)).getActionView().setTextColor(i);
        return this;
    }

    @NonNull
    @Deprecated
    /* renamed from: a */
    public Snackbar m17154a(C4333a aVar) {
        BaseTransientBottomBar.BaseCallback<Snackbar> baseCallback = this.f24599q;
        if (baseCallback != null) {
            m17189b(baseCallback);
        }
        if (aVar != null) {
            m17194a((BaseTransientBottomBar.BaseCallback) aVar);
        }
        this.f24599q = aVar;
        return this;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public static final class SnackbarLayout extends BaseTransientBottomBar.SnackbarBaseLayout {
        public SnackbarLayout(Context context) {
            super(context);
        }

        public SnackbarLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // android.widget.FrameLayout, android.view.View
        protected void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            int childCount = getChildCount();
            int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getLayoutParams().width == -1) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getMeasuredHeight(), 1073741824));
                }
            }
        }
    }
}
