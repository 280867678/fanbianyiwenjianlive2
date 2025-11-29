package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2579h;

/* loaded from: classes.dex */
public class Snackbar extends BaseTransientBottomBar<Snackbar> {

    /* renamed from: y */
    private static final int[] f19383y;

    /* renamed from: z */
    private static final int[] f19384z;

    /* renamed from: A */
    private final AccessibilityManager f19385A;

    /* renamed from: B */
    private boolean f19386B;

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

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.view.View
        public /* bridge */ /* synthetic */ void setBackground(Drawable drawable) {
            super.setBackground(drawable);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundDrawable(Drawable drawable) {
            super.setBackgroundDrawable(drawable);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundTintList(ColorStateList colorStateList) {
            super.setBackgroundTintList(colorStateList);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundTintMode(PorterDuff.Mode mode) {
            super.setBackgroundTintMode(mode);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.view.View
        public /* bridge */ /* synthetic */ void setOnClickListener(View.OnClickListener onClickListener) {
            super.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.snackbar.Snackbar$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC5042a implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ View.OnClickListener f19387a;

        View$OnClickListenerC5042a(View.OnClickListener onClickListener) {
            this.f19387a = onClickListener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f19387a.onClick(view);
            Snackbar.this.m9911w(1);
        }
    }

    static {
        int i = C2573b.f10908M;
        f19383y = new int[]{i};
        f19384z = new int[]{i, C2573b.f10910O};
    }

    private Snackbar(Context context, ViewGroup viewGroup, View view, AbstractC5043a abstractC5043a) {
        super(context, viewGroup, view, abstractC5043a);
        this.f19385A = (AccessibilityManager) viewGroup.getContext().getSystemService("accessibility");
    }

    /* renamed from: Y */
    private static ViewGroup m9892Y(View view) {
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

    /* renamed from: Z */
    private static boolean m9891Z(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(f19384z);
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        int resourceId2 = obtainStyledAttributes.getResourceId(1, -1);
        obtainStyledAttributes.recycle();
        return (resourceId == -1 || resourceId2 == -1) ? false : true;
    }

    /* renamed from: a0 */
    public static Snackbar m9890a0(View view, int i, int i2) {
        return m9889b0(view, view.getResources().getText(i), i2);
    }

    /* renamed from: b0 */
    public static Snackbar m9889b0(View view, CharSequence charSequence, int i) {
        return m9888c0(null, view, charSequence, i);
    }

    /* renamed from: c0 */
    private static Snackbar m9888c0(Context context, View view, CharSequence charSequence, int i) {
        ViewGroup m9892Y = m9892Y(view);
        if (m9892Y != null) {
            if (context == null) {
                context = m9892Y.getContext();
            }
            SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) LayoutInflater.from(context).inflate(m9891Z(context) ? C2579h.f11109C : C2579h.f11115d, m9892Y, false);
            Snackbar snackbar = new Snackbar(context, m9892Y, snackbarContentLayout, snackbarContentLayout);
            snackbar.m9885f0(charSequence);
            snackbar.m9943M(i);
            return snackbar;
        }
        throw new IllegalArgumentException("No suitable parent found from the given view. Please provide a valid view.");
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    /* renamed from: Q */
    public void mo9893Q() {
        super.mo9893Q();
    }

    /* renamed from: d0 */
    public Snackbar m9887d0(CharSequence charSequence, View.OnClickListener onClickListener) {
        Button actionView = ((SnackbarContentLayout) this.f19332g.getChildAt(0)).getActionView();
        if (TextUtils.isEmpty(charSequence) || onClickListener == null) {
            actionView.setVisibility(8);
            actionView.setOnClickListener(null);
            this.f19386B = false;
        } else {
            this.f19386B = true;
            actionView.setVisibility(0);
            actionView.setText(charSequence);
            actionView.setOnClickListener(new View$OnClickListenerC5042a(onClickListener));
        }
        return this;
    }

    /* renamed from: e0 */
    public Snackbar m9886e0(int i) {
        ((SnackbarContentLayout) this.f19332g.getChildAt(0)).getActionView().setTextColor(i);
        return this;
    }

    /* renamed from: f0 */
    public Snackbar m9885f0(CharSequence charSequence) {
        ((SnackbarContentLayout) this.f19332g.getChildAt(0)).getMessageView().setText(charSequence);
        return this;
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    /* renamed from: v */
    public void mo9884v() {
        super.mo9884v();
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    /* renamed from: y */
    public int mo9883y() {
        int mo9883y = super.mo9883y();
        if (mo9883y == -2) {
            return -2;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            return this.f19385A.getRecommendedTimeoutMillis(mo9883y, (this.f19386B ? 4 : 0) | 1 | 2);
        } else if (this.f19386B && this.f19385A.isTouchExplorationEnabled()) {
            return -2;
        } else {
            return mo9883y;
        }
    }
}
