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
import com.google.android.material.C3846R;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class Snackbar extends BaseTransientBottomBar<Snackbar> {

    /* renamed from: k */
    public static final int f22567k = -2;

    /* renamed from: l */
    public static final int f22568l = -1;

    /* renamed from: m */
    public static final int f22569m = 0;

    /* renamed from: p */
    private static final int[] f22570p = {C3846R.attr.snackbarButtonStyle};

    /* renamed from: n */
    private final AccessibilityManager f22571n;

    /* renamed from: o */
    private boolean f22572o;
    @Nullable

    /* renamed from: q */
    private BaseTransientBottomBar.BaseCallback<Snackbar> f22573q;

    @IntRange(from = 1)
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public @interface Duration {
    }

    /* renamed from: com.google.android.material.snackbar.Snackbar$a */
    /* loaded from: classes.dex */
    public static class C3970a extends BaseTransientBottomBar.BaseCallback<Snackbar> {

        /* renamed from: f */
        public static final int f22576f = 0;

        /* renamed from: g */
        public static final int f22577g = 1;

        /* renamed from: h */
        public static final int f22578h = 2;

        /* renamed from: i */
        public static final int f22579i = 3;

        /* renamed from: j */
        public static final int f22580j = 4;

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo14558a(Snackbar snackbar) {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo14557a(Snackbar snackbar, int i) {
        }
    }

    private Snackbar(ViewGroup viewGroup, View view, ContentViewCallback aVar) {
        super(viewGroup, view, aVar);
        this.f22571n = (AccessibilityManager) viewGroup.getContext().getSystemService("accessibility");
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    /* renamed from: g */
    public void mo14563g() {
        super.mo14563g();
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    /* renamed from: h */
    public void mo14562h() {
        super.mo14562h();
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    /* renamed from: i */
    public boolean mo14561i() {
        return super.mo14561i();
    }

    @NonNull
    /* renamed from: a */
    public static Snackbar m14570a(@NonNull View view, @NonNull CharSequence charSequence, int i) {
        ViewGroup a = m14572a(view);
        if (a != null) {
            SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) LayoutInflater.from(a.getContext()).inflate(m14574a(a.getContext()) ? C3846R.C3849layout.mtrl_layout_snackbar_include : C3846R.C3849layout.design_layout_snackbar_include, a, false);
            Snackbar snackbar = new Snackbar(a, snackbarContentLayout, snackbarContentLayout);
            snackbar.m14568a(charSequence);
            snackbar.m14610a(i);
            return snackbar;
        }
        throw new IllegalArgumentException("No suitable parent found from the given view. Please provide a valid view.");
    }

    /* renamed from: a */
    protected static boolean m14574a(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(f22570p);
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId != -1;
    }

    @NonNull
    /* renamed from: a */
    public static Snackbar m14571a(@NonNull View view, @StringRes int i, int i2) {
        return m14570a(view, view.getResources().getText(i), i2);
    }

    /* renamed from: a */
    private static ViewGroup m14572a(View view) {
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
    public Snackbar m14568a(@NonNull CharSequence charSequence) {
        ((SnackbarContentLayout) this.f22531i.getChildAt(0)).getMessageView().setText(charSequence);
        return this;
    }

    @NonNull
    /* renamed from: e */
    public Snackbar m14565e(@StringRes int i) {
        return m14568a(m14600e().getText(i));
    }

    @NonNull
    /* renamed from: a */
    public Snackbar m14575a(@StringRes int i, View.OnClickListener onClickListener) {
        return m14567a(m14600e().getText(i), onClickListener);
    }

    @NonNull
    /* renamed from: a */
    public Snackbar m14567a(CharSequence charSequence, final View.OnClickListener onClickListener) {
        Button actionView = ((SnackbarContentLayout) this.f22531i.getChildAt(0)).getActionView();
        if (TextUtils.isEmpty(charSequence) || onClickListener == null) {
            actionView.setVisibility(8);
            actionView.setOnClickListener(null);
            this.f22572o = false;
        } else {
            this.f22572o = true;
            actionView.setVisibility(0);
            actionView.setText(charSequence);
            actionView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.snackbar.Snackbar.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    onClickListener.onClick(view);
                    Snackbar.this.m14605b(1);
                }
            });
        }
        return this;
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    /* renamed from: c */
    public int mo14566c() {
        if (!this.f22572o || !this.f22571n.isTouchExplorationEnabled()) {
            return super.mo14566c();
        }
        return -2;
    }

    @NonNull
    /* renamed from: a */
    public Snackbar m14573a(ColorStateList colorStateList) {
        ((SnackbarContentLayout) this.f22531i.getChildAt(0)).getActionView().setTextColor(colorStateList);
        return this;
    }

    @NonNull
    /* renamed from: f */
    public Snackbar m14564f(@ColorInt int i) {
        ((SnackbarContentLayout) this.f22531i.getChildAt(0)).getActionView().setTextColor(i);
        return this;
    }

    @NonNull
    @Deprecated
    /* renamed from: a */
    public Snackbar m14569a(C3970a aVar) {
        BaseTransientBottomBar.BaseCallback<Snackbar> baseCallback = this.f22573q;
        if (baseCallback != null) {
            m14604b(baseCallback);
        }
        if (aVar != null) {
            m14609a((BaseTransientBottomBar.BaseCallback) aVar);
        }
        this.f22573q = aVar;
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
