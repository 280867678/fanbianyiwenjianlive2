package me.majiajie.pagerbottomtabstrip;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import com.google.android.exoplayer2.util.k40;
import com.google.android.exoplayer2.util.m40;
import com.google.android.exoplayer2.util.n40;
import com.google.android.exoplayer2.util.o40;
import com.google.android.exoplayer2.util.p40;
import com.google.android.exoplayer2.util.r40;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class PageNavigationView extends ViewGroup {
    public r40 OooO;
    public int OooO0Oo;
    public m40 OooO0o;
    public int OooO0o0;
    public ViewPager OooO0oO;
    public boolean OooO0oo;

    /* loaded from: classes5.dex */
    public class OooO00o implements r40 {
        public OooO00o() {
        }

        @Override // com.google.android.exoplayer2.util.r40
        public void OooO00o(int i, int i2) {
            if (PageNavigationView.this.OooO0oO != null) {
                PageNavigationView.this.OooO0oO.setCurrentItem(i, false);
            }
        }

        @Override // com.google.android.exoplayer2.util.r40
        public void OooO0O0(int i) {
        }
    }

    /* loaded from: classes5.dex */
    public class OooO0O0 implements k40 {
        public OooO0O0() {
        }

        public /* synthetic */ OooO0O0(PageNavigationView pageNavigationView, OooO00o oooO00o) {
            this();
        }
    }

    /* loaded from: classes5.dex */
    public class OooO0OO {
        public boolean OooO0O0 = false;
        public boolean OooO0OO = false;
        public List<p40> OooO00o = new ArrayList();

        public OooO0OO() {
        }

        public OooO0OO OooO00o(p40 p40Var) {
            this.OooO00o.add(p40Var);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public m40 OooO0O0() {
            n40 n40Var;
            PageNavigationView.this.OooO0oo = this.OooO0O0;
            if (this.OooO00o.size() != 0) {
                if (this.OooO0O0) {
                    o40 o40Var = new o40(PageNavigationView.this.getContext());
                    o40Var.OooO0Oo(this.OooO00o, this.OooO0OO);
                    o40Var.setPadding(0, PageNavigationView.this.OooO0Oo, 0, PageNavigationView.this.OooO0o0);
                    PageNavigationView.this.removeAllViews();
                    PageNavigationView.this.addView(o40Var);
                    n40Var = o40Var;
                } else {
                    n40 n40Var2 = new n40(PageNavigationView.this.getContext());
                    n40Var2.OooO0Oo(this.OooO00o, this.OooO0OO);
                    n40Var2.setPadding(0, PageNavigationView.this.OooO0Oo, 0, PageNavigationView.this.OooO0o0);
                    PageNavigationView.this.removeAllViews();
                    PageNavigationView.this.addView(n40Var2);
                    n40Var = n40Var2;
                }
                PageNavigationView pageNavigationView = PageNavigationView.this;
                pageNavigationView.OooO0o = new m40(new OooO0O0(pageNavigationView, null), n40Var);
                PageNavigationView.this.OooO0o.OooO00o(PageNavigationView.this.OooO);
                return PageNavigationView.this.OooO0o;
            }
            throw new RuntimeException("must add a navigation item");
        }
    }

    public PageNavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public OooO0OO OooO0oo() {
        return new OooO0OO();
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return PageNavigationView.class.getName();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int i5 = i3 - i;
        int i6 = i4 - i2;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                childAt.layout(0, 0, i5, i6);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                measureChild(childAt, i, i2);
                size = Math.max(size, childAt.getMeasuredWidth());
                size2 = Math.max(size2, childAt.getMeasuredHeight());
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        m40 m40Var;
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            int i = bundle.getInt("STATUS_SELECTED", 0);
            super.onRestoreInstanceState(bundle.getParcelable("INSTANCE_STATUS"));
            if (i != 0 && (m40Var = this.OooO0o) != null) {
                m40Var.setSelect(i);
                return;
            }
            return;
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        if (this.OooO0o == null) {
            return super.onSaveInstanceState();
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("INSTANCE_STATUS", super.onSaveInstanceState());
        bundle.putInt("STATUS_SELECTED", this.OooO0o.getSelected());
        return bundle;
    }

    public PageNavigationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooO = new OooO00o();
        setPadding(0, 0, 0, 0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.PageNavigationView);
        if (obtainStyledAttributes.hasValue(R$styleable.PageNavigationView_NavigationPaddingTop)) {
            this.OooO0Oo = obtainStyledAttributes.getDimensionPixelSize(R$styleable.PageNavigationView_NavigationPaddingTop, 0);
        }
        if (obtainStyledAttributes.hasValue(R$styleable.PageNavigationView_NavigationPaddingBottom)) {
            this.OooO0o0 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.PageNavigationView_NavigationPaddingBottom, 0);
        }
        obtainStyledAttributes.recycle();
    }
}
