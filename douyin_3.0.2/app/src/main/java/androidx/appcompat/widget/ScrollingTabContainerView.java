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
import androidx.annotation.RestrictTo;
import androidx.appcompat.C0060R;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.view.ActionBarPolicy;
import androidx.appcompat.widget.LinearLayoutCompat;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class ScrollingTabContainerView extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {

    /* renamed from: g */
    private static final String f1224g = "ScrollingTabContainerView";

    /* renamed from: m */
    private static final Interpolator f1225m = new DecelerateInterpolator();

    /* renamed from: n */
    private static final int f1226n = 200;

    /* renamed from: a */
    Runnable f1227a;

    /* renamed from: c */
    int f1229c;

    /* renamed from: d */
    int f1230d;

    /* renamed from: e */
    protected ViewPropertyAnimator f1231e;

    /* renamed from: h */
    private View$OnClickListenerC0208b f1233h;

    /* renamed from: i */
    private Spinner f1234i;

    /* renamed from: j */
    private boolean f1235j;

    /* renamed from: k */
    private int f1236k;

    /* renamed from: l */
    private int f1237l;

    /* renamed from: f */
    protected final C0210d f1232f = new C0210d();

    /* renamed from: b */
    LinearLayoutCompat f1228b = m37957e();

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    public ScrollingTabContainerView(Context context) {
        super(context);
        setHorizontalScrollBarEnabled(false);
        ActionBarPolicy a = ActionBarPolicy.m38416a(context);
        setContentHeight(a.m38412e());
        this.f1230d = a.m38410g();
        addView(this.f1228b, new ViewGroup.LayoutParams(-2, -1));
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        boolean z = true;
        boolean z2 = mode == 1073741824;
        setFillViewport(z2);
        int childCount = this.f1228b.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            this.f1229c = -1;
        } else {
            if (childCount > 2) {
                this.f1229c = (int) (View.MeasureSpec.getSize(i) * 0.4f);
            } else {
                this.f1229c = View.MeasureSpec.getSize(i) / 2;
            }
            this.f1229c = Math.min(this.f1229c, this.f1230d);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f1236k, 1073741824);
        if (z2 || !this.f1235j) {
            z = false;
        }
        if (z) {
            this.f1228b.measure(0, makeMeasureSpec);
            if (this.f1228b.getMeasuredWidth() > View.MeasureSpec.getSize(i)) {
                m37961c();
            } else {
                m37959d();
            }
        } else {
            m37959d();
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i, makeMeasureSpec);
        int measuredWidth2 = getMeasuredWidth();
        if (z2 && measuredWidth != measuredWidth2) {
            setTabSelected(this.f1237l);
        }
    }

    /* renamed from: b */
    private boolean m37964b() {
        Spinner spinner = this.f1234i;
        return spinner != null && spinner.getParent() == this;
    }

    public void setAllowCollapse(boolean z) {
        this.f1235j = z;
    }

    /* renamed from: c */
    private void m37961c() {
        if (!m37964b()) {
            if (this.f1234i == null) {
                this.f1234i = m37956f();
            }
            removeView(this.f1228b);
            addView(this.f1234i, new ViewGroup.LayoutParams(-2, -1));
            if (this.f1234i.getAdapter() == null) {
                this.f1234i.setAdapter((SpinnerAdapter) new C0207a());
            }
            Runnable runnable = this.f1227a;
            if (runnable != null) {
                removeCallbacks(runnable);
                this.f1227a = null;
            }
            this.f1234i.setSelection(this.f1237l);
        }
    }

    /* renamed from: d */
    private boolean m37959d() {
        if (!m37964b()) {
            return false;
        }
        removeView(this.f1234i);
        addView(this.f1228b, new ViewGroup.LayoutParams(-2, -1));
        setTabSelected(this.f1234i.getSelectedItemPosition());
        return false;
    }

    public void setTabSelected(int i) {
        this.f1237l = i;
        int childCount = this.f1228b.getChildCount();
        int i2 = 0;
        while (i2 < childCount) {
            View childAt = this.f1228b.getChildAt(i2);
            boolean z = i2 == i;
            childAt.setSelected(z);
            if (z) {
                m37963b(i);
            }
            i2++;
        }
        Spinner spinner = this.f1234i;
        if (spinner != null && i >= 0) {
            spinner.setSelection(i);
        }
    }

    public void setContentHeight(int i) {
        this.f1236k = i;
        requestLayout();
    }

    /* renamed from: e */
    private LinearLayoutCompat m37957e() {
        LinearLayoutCompat linearLayoutCompat = new LinearLayoutCompat(getContext(), null, C0060R.attr.actionBarTabBarStyle);
        linearLayoutCompat.setMeasureWithLargestChildEnabled(true);
        linearLayoutCompat.setGravity(17);
        linearLayoutCompat.setLayoutParams(new LinearLayoutCompat.LayoutParams(-2, -1));
        return linearLayoutCompat;
    }

    /* renamed from: f */
    private Spinner m37956f() {
        AppCompatSpinner appCompatSpinner = new AppCompatSpinner(getContext(), null, C0060R.attr.actionDropDownStyle);
        appCompatSpinner.setLayoutParams(new LinearLayoutCompat.LayoutParams(-2, -1));
        appCompatSpinner.setOnItemSelectedListener(this);
        return appCompatSpinner;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ActionBarPolicy a = ActionBarPolicy.m38416a(getContext());
        setContentHeight(a.m38412e());
        this.f1230d = a.m38410g();
    }

    /* renamed from: a */
    public void m37967a(int i) {
        ViewPropertyAnimator viewPropertyAnimator = this.f1231e;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        if (i == 0) {
            if (getVisibility() != 0) {
                setAlpha(0.0f);
            }
            ViewPropertyAnimator alpha = animate().alpha(1.0f);
            alpha.setDuration(200L);
            alpha.setInterpolator(f1225m);
            alpha.setListener(this.f1232f.m37952a(alpha, i));
            alpha.start();
            return;
        }
        ViewPropertyAnimator alpha2 = animate().alpha(0.0f);
        alpha2.setDuration(200L);
        alpha2.setInterpolator(f1225m);
        alpha2.setListener(this.f1232f.m37952a(alpha2, i));
        alpha2.start();
    }

    /* renamed from: b */
    public void m37963b(int i) {
        final View childAt = this.f1228b.getChildAt(i);
        Runnable runnable = this.f1227a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        this.f1227a = new Runnable() { // from class: androidx.appcompat.widget.ScrollingTabContainerView.1
            @Override // java.lang.Runnable
            public void run() {
                ScrollingTabContainerView.this.smoothScrollTo(childAt.getLeft() - ((ScrollingTabContainerView.this.getWidth() - childAt.getWidth()) / 2), 0);
                ScrollingTabContainerView.this.f1227a = null;
            }
        };
        post(this.f1227a);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.f1227a;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f1227a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    /* renamed from: a */
    C0209c m37965a(ActionBar.AbstractC0067c cVar, boolean z) {
        C0209c cVar2 = new C0209c(getContext(), cVar, z);
        if (z) {
            cVar2.setBackgroundDrawable(null);
            cVar2.setLayoutParams(new AbsListView.LayoutParams(-1, this.f1236k));
        } else {
            cVar2.setFocusable(true);
            if (this.f1233h == null) {
                this.f1233h = new View$OnClickListenerC0208b();
            }
            cVar2.setOnClickListener(this.f1233h);
        }
        return cVar2;
    }

    /* renamed from: b */
    public void m37962b(ActionBar.AbstractC0067c cVar, boolean z) {
        C0209c a = m37965a(cVar, false);
        this.f1228b.addView(a, new LinearLayoutCompat.LayoutParams(0, -1, 1.0f));
        Spinner spinner = this.f1234i;
        if (spinner != null) {
            ((C0207a) spinner.getAdapter()).notifyDataSetChanged();
        }
        if (z) {
            a.setSelected(true);
        }
        if (this.f1235j) {
            requestLayout();
        }
    }

    /* renamed from: a */
    public void m37966a(ActionBar.AbstractC0067c cVar, int i, boolean z) {
        C0209c a = m37965a(cVar, false);
        this.f1228b.addView(a, i, new LinearLayoutCompat.LayoutParams(0, -1, 1.0f));
        Spinner spinner = this.f1234i;
        if (spinner != null) {
            ((C0207a) spinner.getAdapter()).notifyDataSetChanged();
        }
        if (z) {
            a.setSelected(true);
        }
        if (this.f1235j) {
            requestLayout();
        }
    }

    /* renamed from: c */
    public void m37960c(int i) {
        ((C0209c) this.f1228b.getChildAt(i)).m37955a();
        Spinner spinner = this.f1234i;
        if (spinner != null) {
            ((C0207a) spinner.getAdapter()).notifyDataSetChanged();
        }
        if (this.f1235j) {
            requestLayout();
        }
    }

    /* renamed from: d */
    public void m37958d(int i) {
        this.f1228b.removeViewAt(i);
        Spinner spinner = this.f1234i;
        if (spinner != null) {
            ((C0207a) spinner.getAdapter()).notifyDataSetChanged();
        }
        if (this.f1235j) {
            requestLayout();
        }
    }

    /* renamed from: a */
    public void m37968a() {
        this.f1228b.removeAllViews();
        Spinner spinner = this.f1234i;
        if (spinner != null) {
            ((C0207a) spinner.getAdapter()).notifyDataSetChanged();
        }
        if (this.f1235j) {
            requestLayout();
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
        ((C0209c) view).m37953b().mo38525f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.ScrollingTabContainerView$c */
    /* loaded from: classes.dex */
    public class C0209c extends LinearLayout {

        /* renamed from: g */
        private static final String f1242g = "androidx.appcompat.app.ActionBar$Tab";

        /* renamed from: b */
        private final int[] f1244b = {16842964};

        /* renamed from: c */
        private ActionBar.AbstractC0067c f1245c;

        /* renamed from: d */
        private TextView f1246d;

        /* renamed from: e */
        private ImageView f1247e;

        /* renamed from: f */
        private View f1248f;

        public C0209c(Context context, ActionBar.AbstractC0067c cVar, boolean z) {
            super(context, null, C0060R.attr.actionBarTabStyle);
            this.f1245c = cVar;
            TintTypedArray a = TintTypedArray.m37787a(context, null, this.f1244b, C0060R.attr.actionBarTabStyle, 0);
            if (a.m37766j(0)) {
                setBackgroundDrawable(a.m37797a(0));
            }
            a.m37776e();
            if (z) {
                setGravity(8388627);
            }
            m37955a();
        }

        /* renamed from: a */
        public void m37954a(ActionBar.AbstractC0067c cVar) {
            this.f1245c = cVar;
            m37955a();
        }

        @Override // android.view.View
        public void setSelected(boolean z) {
            boolean z2 = isSelected() != z;
            super.setSelected(z);
            if (z2 && z) {
                sendAccessibilityEvent(4);
            }
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName(f1242g);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName(f1242g);
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            if (ScrollingTabContainerView.this.f1229c > 0 && getMeasuredWidth() > ScrollingTabContainerView.this.f1229c) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(ScrollingTabContainerView.this.f1229c, 1073741824), i2);
            }
        }

        /* renamed from: a */
        public void m37955a() {
            ActionBar.AbstractC0067c cVar = this.f1245c;
            View d = cVar.mo38529d();
            CharSequence charSequence = null;
            if (d != null) {
                ViewParent parent = d.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(d);
                    }
                    addView(d);
                }
                this.f1248f = d;
                TextView textView = this.f1246d;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f1247e;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f1247e.setImageDrawable(null);
                    return;
                }
                return;
            }
            View view = this.f1248f;
            if (view != null) {
                removeView(view);
                this.f1248f = null;
            }
            Drawable b = cVar.mo38534b();
            CharSequence c = cVar.mo38531c();
            if (b != null) {
                if (this.f1247e == null) {
                    AppCompatImageView appCompatImageView = new AppCompatImageView(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    appCompatImageView.setLayoutParams(layoutParams);
                    addView(appCompatImageView, 0);
                    this.f1247e = appCompatImageView;
                }
                this.f1247e.setImageDrawable(b);
                this.f1247e.setVisibility(0);
            } else {
                ImageView imageView2 = this.f1247e;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    this.f1247e.setImageDrawable(null);
                }
            }
            boolean z = !TextUtils.isEmpty(c);
            if (z) {
                if (this.f1246d == null) {
                    AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null, C0060R.attr.actionBarTabTextStyle);
                    appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    appCompatTextView.setLayoutParams(layoutParams2);
                    addView(appCompatTextView);
                    this.f1246d = appCompatTextView;
                }
                this.f1246d.setText(c);
                this.f1246d.setVisibility(0);
            } else {
                TextView textView2 = this.f1246d;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    this.f1246d.setText((CharSequence) null);
                }
            }
            ImageView imageView3 = this.f1247e;
            if (imageView3 != null) {
                imageView3.setContentDescription(cVar.mo38524g());
            }
            if (!z) {
                charSequence = cVar.mo38524g();
            }
            TooltipCompat.m37758a(this, charSequence);
        }

        /* renamed from: b */
        public ActionBar.AbstractC0067c m37953b() {
            return this.f1245c;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.ScrollingTabContainerView$a */
    /* loaded from: classes.dex */
    public class C0207a extends BaseAdapter {
        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        C0207a() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return ScrollingTabContainerView.this.f1228b.getChildCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return ((C0209c) ScrollingTabContainerView.this.f1228b.getChildAt(i)).m37953b();
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                return ScrollingTabContainerView.this.m37965a((ActionBar.AbstractC0067c) getItem(i), true);
            }
            ((C0209c) view).m37954a((ActionBar.AbstractC0067c) getItem(i));
            return view;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.ScrollingTabContainerView$b */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0208b implements View.OnClickListener {
        View$OnClickListenerC0208b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((C0209c) view).m37953b().mo38525f();
            int childCount = ScrollingTabContainerView.this.f1228b.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = ScrollingTabContainerView.this.f1228b.getChildAt(i);
                childAt.setSelected(childAt == view);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.ScrollingTabContainerView$d */
    /* loaded from: classes.dex */
    protected class C0210d extends AnimatorListenerAdapter {

        /* renamed from: b */
        private boolean f1250b = false;

        /* renamed from: c */
        private int f1251c;

        protected C0210d() {
        }

        /* renamed from: a */
        public C0210d m37952a(ViewPropertyAnimator viewPropertyAnimator, int i) {
            this.f1251c = i;
            ScrollingTabContainerView.this.f1231e = viewPropertyAnimator;
            return this;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ScrollingTabContainerView.this.setVisibility(0);
            this.f1250b = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f1250b) {
                ScrollingTabContainerView scrollingTabContainerView = ScrollingTabContainerView.this;
                scrollingTabContainerView.f1231e = null;
                scrollingTabContainerView.setVisibility(this.f1251c);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f1250b = true;
        }
    }
}
