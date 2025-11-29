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
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2537h;

/* loaded from: classes.dex */
public class Snackbar extends BaseTransientBottomBar<Snackbar> {

    /* renamed from: y */
    private static final int[] f19197y;

    /* renamed from: z */
    private static final int[] f19198z;

    /* renamed from: A */
    private final AccessibilityManager f19199A;

    /* renamed from: B */
    private boolean f19200B;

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
    public class View$OnClickListenerC4945a implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ View.OnClickListener f19201a;

        View$OnClickListenerC4945a(View.OnClickListener onClickListener) {
            this.f19201a = onClickListener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f19201a.onClick(view);
            Snackbar.this.mo17881w(1);
        }
    }

    static {
        int i = C2531b.f10874M;
        f19197y = new int[]{i};
        f19198z = new int[]{i, C2531b.f10876O};
    }

    private Snackbar(Context context, ViewGroup viewGroup, View view, AbstractC4946a abstractC4946a) {
        super(context, viewGroup, view, abstractC4946a);
        this.f19199A = (AccessibilityManager) viewGroup.getContext().getSystemService("accessibility");
    }

    /* renamed from: Y */
    private static ViewGroup m22097Y(View view) {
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
    private static boolean m22098Z(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(f19198z);
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        int resourceId2 = obtainStyledAttributes.getResourceId(1, -1);
        obtainStyledAttributes.recycle();
        return (resourceId == -1 || resourceId2 == -1) ? false : true;
    }

    /* renamed from: a0 */
    public static Snackbar m22099a0(View view, int i, int i2) {
        return m22100b0(view, view.getResources().getText(i), i2);
    }

    /* renamed from: b0 */
    public static Snackbar m22100b0(View view, CharSequence charSequence, int i) {
        return m22101c0(null, view, charSequence, i);
    }

    /* renamed from: c0 */
    private static Snackbar m22101c0(Context context, View view, CharSequence charSequence, int i) {
        ViewGroup m22097Y = m22097Y(view);
        if (m22097Y != null) {
            if (context == null) {
                context = m22097Y.getContext();
            }
            SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) LayoutInflater.from(context).inflate(m22098Z(context) ? C2537h.f11075C : C2537h.f11081d, m22097Y, false);
            Snackbar snackbar = new Snackbar(context, m22097Y, snackbarContentLayout, snackbarContentLayout);
            snackbar.mo17926f0(charSequence);
            snackbar.mo17875M(i);
            return snackbar;
        }
        throw new IllegalArgumentException("No suitable parent found from the given view. Please provide a valid view.");
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    /* renamed from: Q */
    public void mo17877Q() {
        super.mo17877Q();
    }

    /* renamed from: d0 */
    public Snackbar mo17924d0(CharSequence charSequence, View.OnClickListener onClickListener) {
        Button actionView = ((SnackbarContentLayout) this.f19146g.getChildAt(0)).getActionView();
        if (TextUtils.isEmpty(charSequence) || onClickListener == null) {
            actionView.setVisibility(8);
            actionView.setOnClickListener(null);
            this.f19200B = false;
        } else {
            this.f19200B = true;
            actionView.setVisibility(0);
            actionView.setText(charSequence);
            actionView.setOnClickListener(new View$OnClickListenerC4945a(onClickListener));
        }
        return this;
    }

    /* renamed from: e0 */
    public Snackbar mo17925e0(int i) {
        ((SnackbarContentLayout) this.f19146g.getChildAt(0)).getActionView().setTextColor(i);
        return this;
    }

    /* renamed from: f0 */
    public Snackbar mo17926f0(CharSequence charSequence) {
        ((SnackbarContentLayout) this.f19146g.getChildAt(0)).getMessageView().setText(charSequence);
        return this;
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    /* renamed from: v */
    public void mo17880v() {
        super.mo17880v();
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    /* renamed from: y */
    public int mo17882y() {
        int mo17882y = super.mo17882y();
        if (mo17882y == -2) {
            return -2;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            return this.f19199A.getRecommendedTimeoutMillis(mo17882y, (this.f19200B ? 4 : 0) | 1 | 2);
        } else if (this.f19200B && this.f19199A.isTouchExplorationEnabled()) {
            return -2;
        } else {
            return mo17882y;
        }
    }
}
