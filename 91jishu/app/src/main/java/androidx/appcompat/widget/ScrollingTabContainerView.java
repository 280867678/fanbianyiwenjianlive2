package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AbstractC0061a;
import androidx.appcompat.widget.LinearLayoutCompat;
import p006b.p007a.C0863a;
import p006b.p007a.p014o.C0893a;

/* loaded from: classes.dex */
public class ScrollingTabContainerView extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {

    /* renamed from: a */
    private static final Interpolator f855a = new DecelerateInterpolator();

    /* renamed from: b */
    Runnable f856b;

    /* renamed from: c */
    private View$OnClickListenerC0186c f857c;

    /* renamed from: d */
    LinearLayoutCompat f858d;

    /* renamed from: e */
    private Spinner f859e;

    /* renamed from: f */
    private boolean f860f;

    /* renamed from: g */
    int f861g;

    /* renamed from: h */
    int f862h;

    /* renamed from: i */
    private int f863i;

    /* renamed from: j */
    private int f864j;

    /* renamed from: k */
    protected ViewPropertyAnimator f865k;

    /* renamed from: l */
    protected final C0188e f866l = new C0188e();

    /* renamed from: androidx.appcompat.widget.ScrollingTabContainerView$a */
    /* loaded from: classes.dex */
    public class RunnableC0184a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ View f867a;

        RunnableC0184a(View view) {
            ScrollingTabContainerView.this = r1;
            this.f867a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            ScrollingTabContainerView.this.smoothScrollTo(this.f867a.getLeft() - ((ScrollingTabContainerView.this.getWidth() - this.f867a.getWidth()) / 2), 0);
            ScrollingTabContainerView.this.f856b = null;
        }
    }

    /* renamed from: androidx.appcompat.widget.ScrollingTabContainerView$b */
    /* loaded from: classes.dex */
    public class C0185b extends BaseAdapter {
        C0185b() {
            ScrollingTabContainerView.this = r1;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return ScrollingTabContainerView.this.f858d.getChildCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return ((C0187d) ScrollingTabContainerView.this.f858d.getChildAt(i)).m25945b();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                return ScrollingTabContainerView.this.m25950d((AbstractC0061a.AbstractC0064c) getItem(i), true);
            }
            ((C0187d) view).m25946a((AbstractC0061a.AbstractC0064c) getItem(i));
            return view;
        }
    }

    /* renamed from: androidx.appcompat.widget.ScrollingTabContainerView$c */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0186c implements View.OnClickListener {
        View$OnClickListenerC0186c() {
            ScrollingTabContainerView.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((C0187d) view).m25945b().m26433e();
            int childCount = ScrollingTabContainerView.this.f858d.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = ScrollingTabContainerView.this.f858d.getChildAt(i);
                childAt.setSelected(childAt == view);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.ScrollingTabContainerView$d */
    /* loaded from: classes.dex */
    public class C0187d extends LinearLayout {

        /* renamed from: a */
        private final int[] f871a;

        /* renamed from: b */
        private AbstractC0061a.AbstractC0064c f872b;

        /* renamed from: c */
        private TextView f873c;

        /* renamed from: d */
        private ImageView f874d;

        /* renamed from: e */
        private View f875e;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C0187d(Context context, AbstractC0061a.AbstractC0064c abstractC0064c, boolean z) {
            super(context, null, r5);
            ScrollingTabContainerView.this = r5;
            int i = C0863a.f4235e;
            int[] iArr = {16842964};
            this.f871a = iArr;
            this.f872b = abstractC0064c;
            C0242g0 m25700v = C0242g0.m25700v(context, null, iArr, i, 0);
            if (m25700v.m25703s(0)) {
                setBackgroundDrawable(m25700v.m25715g(0));
            }
            m25700v.m25699w();
            if (z) {
                setGravity(8388627);
            }
            m25944c();
        }

        /* renamed from: a */
        public void m25946a(AbstractC0061a.AbstractC0064c abstractC0064c) {
            this.f872b = abstractC0064c;
            m25944c();
        }

        /* renamed from: b */
        public AbstractC0061a.AbstractC0064c m25945b() {
            return this.f872b;
        }

        /* renamed from: c */
        public void m25944c() {
            AbstractC0061a.AbstractC0064c abstractC0064c = this.f872b;
            View m26436b = abstractC0064c.m26436b();
            CharSequence charSequence = null;
            if (m26436b != null) {
                ViewParent parent = m26436b.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(m26436b);
                    }
                    addView(m26436b);
                }
                this.f875e = m26436b;
                TextView textView = this.f873c;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f874d;
                if (imageView == null) {
                    return;
                }
                imageView.setVisibility(8);
                this.f874d.setImageDrawable(null);
                return;
            }
            View view = this.f875e;
            if (view != null) {
                removeView(view);
                this.f875e = null;
            }
            Drawable m26435c = abstractC0064c.m26435c();
            CharSequence m26434d = abstractC0064c.m26434d();
            if (m26435c != null) {
                if (this.f874d == null) {
                    AppCompatImageView appCompatImageView = new AppCompatImageView(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    appCompatImageView.setLayoutParams(layoutParams);
                    addView(appCompatImageView, 0);
                    this.f874d = appCompatImageView;
                }
                this.f874d.setImageDrawable(m26435c);
                this.f874d.setVisibility(0);
            } else {
                ImageView imageView2 = this.f874d;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    this.f874d.setImageDrawable(null);
                }
            }
            boolean z = !TextUtils.isEmpty(m26434d);
            if (z) {
                if (this.f873c == null) {
                    AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null, C0863a.f4236f);
                    appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    appCompatTextView.setLayoutParams(layoutParams2);
                    addView(appCompatTextView);
                    this.f873c = appCompatTextView;
                }
                this.f873c.setText(m26434d);
                this.f873c.setVisibility(0);
            } else {
                TextView textView2 = this.f873c;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    this.f873c.setText((CharSequence) null);
                }
            }
            ImageView imageView3 = this.f874d;
            if (imageView3 != null) {
                imageView3.setContentDescription(abstractC0064c.m26437a());
            }
            if (!z) {
                charSequence = abstractC0064c.m26437a();
            }
            C0248i0.m25674a(this, charSequence);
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
            if (ScrollingTabContainerView.this.f861g > 0) {
                int measuredWidth = getMeasuredWidth();
                int i3 = ScrollingTabContainerView.this.f861g;
                if (measuredWidth <= i3) {
                    return;
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), i2);
            }
        }

        @Override // android.view.View
        public void setSelected(boolean z) {
            boolean z2 = isSelected() != z;
            super.setSelected(z);
            if (!z2 || !z) {
                return;
            }
            sendAccessibilityEvent(4);
        }
    }

    /* renamed from: androidx.appcompat.widget.ScrollingTabContainerView$e */
    /* loaded from: classes.dex */
    protected class C0188e extends AnimatorListenerAdapter {

        /* renamed from: a */
        private boolean f877a = false;

        /* renamed from: b */
        private int f878b;

        protected C0188e() {
            ScrollingTabContainerView.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f877a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f877a) {
                return;
            }
            ScrollingTabContainerView scrollingTabContainerView = ScrollingTabContainerView.this;
            scrollingTabContainerView.f865k = null;
            scrollingTabContainerView.setVisibility(this.f878b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ScrollingTabContainerView.this.setVisibility(0);
            this.f877a = false;
        }
    }

    public ScrollingTabContainerView(Context context) {
        super(context);
        setHorizontalScrollBarEnabled(false);
        C0893a m22670b = C0893a.m22670b(context);
        setContentHeight(m22670b.m22666f());
        this.f862h = m22670b.m22667e();
        LinearLayoutCompat m25951c = m25951c();
        this.f858d = m25951c;
        addView(m25951c, new ViewGroup.LayoutParams(-2, -1));
    }

    /* renamed from: b */
    private Spinner m25952b() {
        AppCompatSpinner appCompatSpinner = new AppCompatSpinner(getContext(), null, C0863a.f4239i);
        appCompatSpinner.setLayoutParams(new LinearLayoutCompat.C0183a(-2, -1));
        appCompatSpinner.setOnItemSelectedListener(this);
        return appCompatSpinner;
    }

    /* renamed from: c */
    private LinearLayoutCompat m25951c() {
        LinearLayoutCompat linearLayoutCompat = new LinearLayoutCompat(getContext(), null, C0863a.f4234d);
        linearLayoutCompat.m25965x9c1b269f(true);
        linearLayoutCompat.setGravity(17);
        linearLayoutCompat.setLayoutParams(new LinearLayoutCompat.C0183a(-2, -1));
        return linearLayoutCompat;
    }

    /* renamed from: e */
    private boolean m25949e() {
        Spinner spinner = this.f859e;
        return spinner != null && spinner.getParent() == this;
    }

    /* renamed from: f */
    private void m25948f() {
        if (m25949e()) {
            return;
        }
        if (this.f859e == null) {
            this.f859e = m25952b();
        }
        removeView(this.f858d);
        addView(this.f859e, new ViewGroup.LayoutParams(-2, -1));
        if (this.f859e.getAdapter() == null) {
            this.f859e.setAdapter((SpinnerAdapter) new C0185b());
        }
        Runnable runnable = this.f856b;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.f856b = null;
        }
        this.f859e.setSelection(this.f864j);
    }

    /* renamed from: g */
    private boolean m25947g() {
        if (!m25949e()) {
            return false;
        }
        removeView(this.f859e);
        addView(this.f858d, new ViewGroup.LayoutParams(-2, -1));
        setTabSelected(this.f859e.getSelectedItemPosition());
        return false;
    }

    /* renamed from: a */
    public void m25953a(int i) {
        View childAt = this.f858d.getChildAt(i);
        Runnable runnable = this.f856b;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        RunnableC0184a runnableC0184a = new RunnableC0184a(childAt);
        this.f856b = runnableC0184a;
        post(runnableC0184a);
    }

    /* renamed from: d */
    C0187d m25950d(AbstractC0061a.AbstractC0064c abstractC0064c, boolean z) {
        C0187d c0187d = new C0187d(getContext(), abstractC0064c, z);
        if (z) {
            c0187d.setBackgroundDrawable(null);
            c0187d.setLayoutParams(new AbsListView.LayoutParams(-1, this.f863i));
        } else {
            c0187d.setFocusable(true);
            if (this.f857c == null) {
                this.f857c = new View$OnClickListenerC0186c();
            }
            c0187d.setOnClickListener(this.f857c);
        }
        return c0187d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.f856b;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C0893a m22670b = C0893a.m22670b(getContext());
        setContentHeight(m22670b.m22666f());
        this.f862h = m22670b.m22667e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f856b;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
        ((C0187d) view).m25945b().m26433e();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int mode = View.MeasureSpec.getMode(i);
        boolean z = true;
        boolean z2 = mode == 1073741824;
        setFillViewport(z2);
        int childCount = this.f858d.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            i3 = -1;
        } else {
            if (childCount > 2) {
                this.f861g = (int) (View.MeasureSpec.getSize(i) * 0.4f);
            } else {
                this.f861g = View.MeasureSpec.getSize(i) / 2;
            }
            i3 = Math.min(this.f861g, this.f862h);
        }
        this.f861g = i3;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f863i, 1073741824);
        if (z2 || !this.f860f) {
            z = false;
        }
        if (z) {
            this.f858d.measure(0, makeMeasureSpec);
            if (this.f858d.getMeasuredWidth() > View.MeasureSpec.getSize(i)) {
                m25948f();
                int measuredWidth = getMeasuredWidth();
                super.onMeasure(i, makeMeasureSpec);
                int measuredWidth2 = getMeasuredWidth();
                if (z2 || measuredWidth == measuredWidth2) {
                }
                setTabSelected(this.f864j);
                return;
            }
        }
        m25947g();
        int measuredWidth3 = getMeasuredWidth();
        super.onMeasure(i, makeMeasureSpec);
        int measuredWidth22 = getMeasuredWidth();
        if (z2) {
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    public void setAllowCollapse(boolean z) {
        this.f860f = z;
    }

    public void setContentHeight(int i) {
        this.f863i = i;
        requestLayout();
    }

    public void setTabSelected(int i) {
        this.f864j = i;
        int childCount = this.f858d.getChildCount();
        int i2 = 0;
        while (i2 < childCount) {
            View childAt = this.f858d.getChildAt(i2);
            boolean z = i2 == i;
            childAt.setSelected(z);
            if (z) {
                m25953a(i);
            }
            i2++;
        }
        Spinner spinner = this.f859e;
        if (spinner == null || i < 0) {
            return;
        }
        spinner.setSelection(i);
    }
}
