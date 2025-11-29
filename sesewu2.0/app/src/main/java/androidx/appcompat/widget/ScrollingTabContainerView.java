package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;

import com.qq.ssw6.R;
import java.util.Objects;
import tencent.p271i.C2348b;
import tencent.p302j.ActionBar;
import tencent.p333k.AppCompatResources;

/* loaded from: classes.dex */
public class ScrollingTabContainerView extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {

    /* renamed from: a */
    public Runnable f331a;

    /* renamed from: b */
    public LinearLayoutCompat f332b;

    /* renamed from: c */
    public Spinner f333c;

    /* renamed from: d */
    public boolean f334d;

    /* renamed from: e */
    public int f335e;

    /* renamed from: f */
    public int f336f;

    /* renamed from: g */
    public int f337g;

    /* renamed from: h */
    public int f338h;

    /* renamed from: androidx.appcompat.widget.ScrollingTabContainerView$a */
    /* loaded from: classes.dex */
    public class C0056a extends BaseAdapter {
        public C0056a() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return ScrollingTabContainerView.this.f332b.getChildCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return ((C0057b) ScrollingTabContainerView.this.f332b.getChildAt(i)).f340b;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                ScrollingTabContainerView scrollingTabContainerView = ScrollingTabContainerView.this;
                ActionBar.AbstractC2498c cVar = ((C0057b) scrollingTabContainerView.f332b.getChildAt(i)).f340b;
                Objects.requireNonNull(scrollingTabContainerView);
                C0057b bVar = new C0057b(scrollingTabContainerView.getContext(), cVar, true);
                bVar.setBackgroundDrawable(null);
                bVar.setLayoutParams(new AbsListView.LayoutParams(-1, scrollingTabContainerView.f337g));
                return bVar;
            }
            C0057b bVar2 = (C0057b) view;
            bVar2.f340b = ((C0057b) ScrollingTabContainerView.this.f332b.getChildAt(i)).f340b;
            bVar2.m12490a();
            return view;
        }
    }

    /* renamed from: androidx.appcompat.widget.ScrollingTabContainerView$b */
    /* loaded from: classes.dex */
    public class C0057b extends LinearLayout {

        /* renamed from: a */
        public final int[] f339a;

        /* renamed from: b */
        public ActionBar.AbstractC2498c f340b;

        /* renamed from: c */
        public TextView f341c;

        /* renamed from: d */
        public ImageView f342d;

        /* renamed from: e */
        public View f343e;

        public C0057b(Context context, ActionBar.AbstractC2498c cVar, boolean z) {
            super(context, null, R.attr.actionBarTabStyle);
            Drawable drawable;
            int resourceId;
            int[] iArr = {16842964};
            this.f339a = iArr;
            this.f340b = cVar;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, iArr, R.attr.actionBarTabStyle, 0);
            if (obtainStyledAttributes.hasValue(0)) {
                if (!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0) {
                    drawable = obtainStyledAttributes.getDrawable(0);
                } else {
                    drawable = AppCompatResources.m7561a(context, resourceId);
                }
                setBackgroundDrawable(drawable);
            }
            obtainStyledAttributes.recycle();
            if (z) {
                setGravity(8388627);
            }
            m12490a();
        }

        /* renamed from: a */
        public void m12490a() {
            ActionBar.AbstractC2498c cVar = this.f340b;
            View b = cVar.m8063b();
            CharSequence charSequence = null;
            if (b != null) {
                ViewParent parent = b.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(b);
                    }
                    addView(b);
                }
                this.f343e = b;
                TextView textView = this.f341c;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f342d;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f342d.setImageDrawable(null);
                    return;
                }
                return;
            }
            View view = this.f343e;
            if (view != null) {
                removeView(view);
                this.f343e = null;
            }
            Drawable c = cVar.m8062c();
            CharSequence d = cVar.m8061d();
            if (c != null) {
                if (this.f342d == null) {
                    AppCompatImageView appCompatImageView = new AppCompatImageView(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    appCompatImageView.setLayoutParams(layoutParams);
                    addView(appCompatImageView, 0);
                    this.f342d = appCompatImageView;
                }
                this.f342d.setImageDrawable(c);
                this.f342d.setVisibility(0);
            } else {
                ImageView imageView2 = this.f342d;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    this.f342d.setImageDrawable(null);
                }
            }
            boolean z = !TextUtils.isEmpty(d);
            if (z) {
                if (this.f341c == null) {
                    AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null, R.attr.actionBarTabTextStyle);
                    appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    appCompatTextView.setLayoutParams(layoutParams2);
                    addView(appCompatTextView);
                    this.f341c = appCompatTextView;
                }
                this.f341c.setText(d);
                this.f341c.setVisibility(0);
            } else {
                TextView textView2 = this.f341c;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    this.f341c.setText((CharSequence) null);
                }
            }
            ImageView imageView3 = this.f342d;
            if (imageView3 != null) {
                imageView3.setContentDescription(cVar.m8064a());
            }
            if (!z) {
                charSequence = cVar.m8064a();
            }
            setTooltipText(charSequence);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            if (ScrollingTabContainerView.this.f335e > 0) {
                int measuredWidth = getMeasuredWidth();
                int i3 = ScrollingTabContainerView.this.f335e;
                if (measuredWidth > i3) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), i2);
                }
            }
        }

        @Override // android.view.View
        public void setSelected(boolean z) {
            boolean z2 = isSelected() != z;
            super.setSelected(z);
            if (z2 && z) {
                sendAccessibilityEvent(4);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.ScrollingTabContainerView$c */
    /* loaded from: classes.dex */
    public class C0058c extends AnimatorListenerAdapter {

        /* renamed from: a */
        public boolean f344a = false;

        public C0058c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f344a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f344a) {
                Objects.requireNonNull(ScrollingTabContainerView.this);
                ScrollingTabContainerView.this.setVisibility(0);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ScrollingTabContainerView.this.setVisibility(0);
            this.f344a = false;
        }
    }

    static {
        new DecelerateInterpolator();
    }

    public ScrollingTabContainerView(Context context) {
        super(context);
        new C0058c();
        setHorizontalScrollBarEnabled(false);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, C2348b.f10440a, R.attr.actionBarStyle, 0);
        int layoutDimension = obtainStyledAttributes.getLayoutDimension(13, 0);
        layoutDimension = !context.getResources().getBoolean(R.bool.abc_action_bar_embed_tabs) ? Math.min(layoutDimension, context.getResources().getDimensionPixelSize(R.dimen.abc_action_bar_stacked_max_height)) : layoutDimension;
        obtainStyledAttributes.recycle();
        setContentHeight(layoutDimension);
        this.f336f = context.getResources().getDimensionPixelSize(R.dimen.abc_action_bar_stacked_tab_max_width);
        LinearLayoutCompat linearLayoutCompat = new LinearLayoutCompat(getContext(), null, R.attr.actionBarTabBarStyle);
        linearLayoutCompat.setMeasureWithLargestChildEnabled(true);
        linearLayoutCompat.setGravity(17);
        linearLayoutCompat.setLayoutParams(new LinearLayoutCompat.C0055a(-2, -1));
        this.f332b = linearLayoutCompat;
        addView(linearLayoutCompat, new ViewGroup.LayoutParams(-2, -1));
    }

    /* renamed from: a */
    public final boolean m12491a() {
        Spinner spinner = this.f333c;
        if (!(spinner != null && spinner.getParent() == this)) {
            return false;
        }
        removeView(this.f333c);
        addView(this.f332b, new ViewGroup.LayoutParams(-2, -1));
        setTabSelected(this.f333c.getSelectedItemPosition());
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.f331a;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Context context = getContext();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, C2348b.f10440a, R.attr.actionBarStyle, 0);
        int layoutDimension = obtainStyledAttributes.getLayoutDimension(13, 0);
        Resources resources = context.getResources();
        if (!context.getResources().getBoolean(R.bool.abc_action_bar_embed_tabs)) {
            layoutDimension = Math.min(layoutDimension, resources.getDimensionPixelSize(R.dimen.abc_action_bar_stacked_max_height));
        }
        obtainStyledAttributes.recycle();
        setContentHeight(layoutDimension);
        this.f336f = context.getResources().getDimensionPixelSize(R.dimen.abc_action_bar_stacked_tab_max_width);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f331a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
        ((C0057b) view).f340b.m8060e();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        boolean z = true;
        boolean z2 = mode == 1073741824;
        setFillViewport(z2);
        int childCount = this.f332b.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            this.f335e = -1;
        } else {
            if (childCount > 2) {
                this.f335e = (int) (View.MeasureSpec.getSize(i) * 0.4f);
            } else {
                this.f335e = View.MeasureSpec.getSize(i) / 2;
            }
            this.f335e = Math.min(this.f335e, this.f336f);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f337g, 1073741824);
        if (!z2 && this.f334d) {
            this.f332b.measure(0, makeMeasureSpec);
            if (this.f332b.getMeasuredWidth() > View.MeasureSpec.getSize(i)) {
                Spinner spinner = this.f333c;
                if (spinner == null || spinner.getParent() != this) {
                    z = false;
                }
                if (!z) {
                    if (this.f333c == null) {
                        AppCompatSpinner appCompatSpinner = new AppCompatSpinner(getContext(), null, R.attr.actionDropDownStyle);
                        appCompatSpinner.setLayoutParams(new LinearLayoutCompat.C0055a(-2, -1));
                        appCompatSpinner.setOnItemSelectedListener(this);
                        this.f333c = appCompatSpinner;
                    }
                    removeView(this.f332b);
                    addView(this.f333c, new ViewGroup.LayoutParams(-2, -1));
                    if (this.f333c.getAdapter() == null) {
                        this.f333c.setAdapter((SpinnerAdapter) new C0056a());
                    }
                    Runnable runnable = this.f331a;
                    if (runnable != null) {
                        removeCallbacks(runnable);
                        this.f331a = null;
                    }
                    this.f333c.setSelection(this.f338h);
                }
            } else {
                m12491a();
            }
        } else {
            m12491a();
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i, makeMeasureSpec);
        int measuredWidth2 = getMeasuredWidth();
        if (z2 && measuredWidth != measuredWidth2) {
            setTabSelected(this.f338h);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    public void setAllowCollapse(boolean z) {
        this.f334d = z;
    }

    public void setContentHeight(int i) {
        this.f337g = i;
        requestLayout();
    }

    public void setTabSelected(int i) {
        this.f338h = i;
        int childCount = this.f332b.getChildCount();
        int i2 = 0;
        while (i2 < childCount) {
            View childAt = this.f332b.getChildAt(i2);
            boolean z = i2 == i;
            childAt.setSelected(z);
            if (z) {
                View childAt2 = this.f332b.getChildAt(i);
                Runnable runnable = this.f331a;
                if (runnable != null) {
                    removeCallbacks(runnable);
                }
                tencent.p488p.ScrollingTabContainerView d0Var = new tencent.p488p.ScrollingTabContainerView(this, childAt2);
                this.f331a = d0Var;
                post(d0Var);
            }
            i2++;
        }
        Spinner spinner = this.f333c;
        if (spinner != null && i >= 0) {
            spinner.setSelection(i);
        }
    }
}
