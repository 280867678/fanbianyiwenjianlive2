package android.support.design.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0220ap;
import android.support.annotation.AbstractC0237k;
import android.support.annotation.RestrictTo;
import android.support.design.C0318R;
import android.support.design.internal.SnackbarContentLayout;
import android.support.design.widget.BaseTransientBottomBar;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.FrameLayout;

/* loaded from: classes3.dex */
public final class Snackbar extends BaseTransientBottomBar<Snackbar> {

    /* renamed from: k */
    public static final int f1345k = -2;

    /* renamed from: l */
    public static final int f1346l = -1;

    /* renamed from: m */
    public static final int f1347m = 0;
    @AbstractC0209ag

    /* renamed from: n */
    private BaseTransientBottomBar.AbstractC0361a<Snackbar> f1348n;

    /* renamed from: android.support.design.widget.Snackbar$a */
    /* loaded from: classes3.dex */
    public static class C0405a extends BaseTransientBottomBar.AbstractC0361a<Snackbar> {

        /* renamed from: f */
        public static final int f1351f = 0;

        /* renamed from: g */
        public static final int f1352g = 1;

        /* renamed from: h */
        public static final int f1353h = 2;

        /* renamed from: i */
        public static final int f1354i = 3;

        /* renamed from: j */
        public static final int f1355j = 4;

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo71349a(Snackbar snackbar) {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo71348a(Snackbar snackbar, int i) {
        }
    }

    private Snackbar(ViewGroup viewGroup, View view, BaseTransientBottomBar.AbstractC0364c cVar) {
        super(viewGroup, view, cVar);
    }

    @AbstractC0208af
    /* renamed from: a */
    public static Snackbar m71356a(@AbstractC0208af View view, @AbstractC0208af CharSequence charSequence, int i) {
        ViewGroup a = m71358a(view);
        if (a != null) {
            SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) LayoutInflater.from(a.getContext()).inflate(C0318R.C0322layout.design_layout_snackbar_include, a, false);
            Snackbar snackbar = new Snackbar(a, snackbarContentLayout, snackbarContentLayout);
            snackbar.m71355a(charSequence);
            snackbar.m71583a(i);
            return snackbar;
        }
        throw new IllegalArgumentException("No suitable parent found from the given view. Please provide a valid view.");
    }

    @AbstractC0208af
    /* renamed from: a */
    public static Snackbar m71357a(@AbstractC0208af View view, @AbstractC0220ap int i, int i2) {
        return m71356a(view, view.getResources().getText(i), i2);
    }

    /* renamed from: a */
    private static ViewGroup m71358a(View view) {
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

    @AbstractC0208af
    /* renamed from: a */
    public Snackbar m71355a(@AbstractC0208af CharSequence charSequence) {
        ((SnackbarContentLayout) this.f1115i.getChildAt(0)).getMessageView().setText(charSequence);
        return this;
    }

    @AbstractC0208af
    /* renamed from: e */
    public Snackbar m71353e(@AbstractC0220ap int i) {
        return m71355a(m71580b().getText(i));
    }

    @AbstractC0208af
    /* renamed from: a */
    public Snackbar m71361a(@AbstractC0220ap int i, View.OnClickListener onClickListener) {
        return m71354a(m71580b().getText(i), onClickListener);
    }

    @AbstractC0208af
    /* renamed from: a */
    public Snackbar m71354a(CharSequence charSequence, final View.OnClickListener onClickListener) {
        Button actionView = ((SnackbarContentLayout) this.f1115i.getChildAt(0)).getActionView();
        if (TextUtils.isEmpty(charSequence) || onClickListener == null) {
            actionView.setVisibility(8);
            actionView.setOnClickListener(null);
        } else {
            actionView.setVisibility(0);
            actionView.setText(charSequence);
            actionView.setOnClickListener(new View.OnClickListener() { // from class: android.support.design.widget.Snackbar.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    onClickListener.onClick(view);
                    Snackbar.this.m71579b(1);
                }
            });
        }
        return this;
    }

    @AbstractC0208af
    /* renamed from: a */
    public Snackbar m71360a(ColorStateList colorStateList) {
        ((SnackbarContentLayout) this.f1115i.getChildAt(0)).getActionView().setTextColor(colorStateList);
        return this;
    }

    @AbstractC0208af
    /* renamed from: f */
    public Snackbar m71352f(@AbstractC0237k int i) {
        ((SnackbarContentLayout) this.f1115i.getChildAt(0)).getActionView().setTextColor(i);
        return this;
    }

    @AbstractC0208af
    @Deprecated
    /* renamed from: a */
    public Snackbar m71359a(C0405a aVar) {
        BaseTransientBottomBar.AbstractC0361a<Snackbar> aVar2 = this.f1348n;
        if (aVar2 != null) {
            m71578b(aVar2);
        }
        if (aVar != null) {
            m71582a((BaseTransientBottomBar.AbstractC0361a) aVar);
        }
        this.f1348n = aVar;
        return this;
    }

    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes3.dex */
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
