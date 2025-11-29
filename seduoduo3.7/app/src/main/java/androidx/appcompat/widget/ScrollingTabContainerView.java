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
import androidx.annotation.NonNull;
import androidx.appcompat.C0072R;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.view.ActionBarPolicy;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.lody.virtual.remote.InstalledAppInfo;

/* loaded from: classes.dex */
public class ScrollingTabContainerView extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {

    /* renamed from: a */
    public static final Interpolator f1184a = new DecelerateInterpolator();

    /* renamed from: b */
    public Runnable f1185b;

    /* renamed from: c */
    public TabClickListener f1186c;

    /* renamed from: e */
    public Spinner f1188e;

    /* renamed from: f */
    public boolean f1189f;

    /* renamed from: g */
    public int f1190g;

    /* renamed from: h */
    public int f1191h;

    /* renamed from: i */
    public int f1192i;

    /* renamed from: j */
    public int f1193j;

    /* renamed from: k */
    public ViewPropertyAnimator f1194k;

    /* renamed from: l */
    public final VisibilityAnimListener f1195l = new VisibilityAnimListener();

    /* renamed from: d */
    public LinearLayoutCompat f1187d = m41785b();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class TabAdapter extends BaseAdapter {
        public TabAdapter() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return ScrollingTabContainerView.this.f1187d.getChildCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return ((TabView) ScrollingTabContainerView.this.f1187d.getChildAt(i)).m41781a();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                return ScrollingTabContainerView.this.m41786a((ActionBar.Tab) getItem(i), true);
            }
            ((TabView) view).m41780a((ActionBar.Tab) getItem(i));
            return view;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class TabClickListener implements View.OnClickListener {
        public TabClickListener() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((TabView) view).m41781a().mo42481f();
            int childCount = ScrollingTabContainerView.this.f1187d.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = ScrollingTabContainerView.this.f1187d.getChildAt(i);
                childAt.setSelected(childAt == view);
            }
        }
    }

    /* loaded from: classes.dex */
    protected class VisibilityAnimListener extends AnimatorListenerAdapter {

        /* renamed from: a */
        public boolean f1202a = false;

        /* renamed from: b */
        public int f1203b;

        public VisibilityAnimListener() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f1202a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f1202a) {
                ScrollingTabContainerView scrollingTabContainerView = ScrollingTabContainerView.this;
                scrollingTabContainerView.f1194k = null;
                scrollingTabContainerView.setVisibility(this.f1203b);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ScrollingTabContainerView.this.setVisibility(0);
            this.f1202a = false;
        }
    }

    public ScrollingTabContainerView(@NonNull Context context) {
        super(context);
        setHorizontalScrollBarEnabled(false);
        ActionBarPolicy a = ActionBarPolicy.m42401a(context);
        setContentHeight(a.m42397e());
        this.f1191h = a.m42398d();
        addView(this.f1187d, new ViewGroup.LayoutParams(-2, -1));
    }

    /* renamed from: a */
    public final Spinner m41788a() {
        AppCompatSpinner appCompatSpinner = new AppCompatSpinner(getContext(), null, C0072R.attr.actionDropDownStyle);
        appCompatSpinner.setLayoutParams(new LinearLayoutCompat.LayoutParams(-2, -1));
        appCompatSpinner.setOnItemSelectedListener(this);
        return appCompatSpinner;
    }

    /* renamed from: b */
    public final LinearLayoutCompat m41785b() {
        LinearLayoutCompat linearLayoutCompat = new LinearLayoutCompat(getContext(), null, C0072R.attr.actionBarTabBarStyle);
        linearLayoutCompat.setMeasureWithLargestChildEnabled(true);
        linearLayoutCompat.setGravity(17);
        linearLayoutCompat.setLayoutParams(new LinearLayoutCompat.LayoutParams(-2, -1));
        return linearLayoutCompat;
    }

    /* renamed from: c */
    public final boolean m41784c() {
        Spinner spinner = this.f1188e;
        return spinner != null && spinner.getParent() == this;
    }

    /* renamed from: d */
    public final void m41783d() {
        if (!m41784c()) {
            if (this.f1188e == null) {
                this.f1188e = m41788a();
            }
            removeView(this.f1187d);
            addView(this.f1188e, new ViewGroup.LayoutParams(-2, -1));
            if (this.f1188e.getAdapter() == null) {
                this.f1188e.setAdapter((SpinnerAdapter) new TabAdapter());
            }
            Runnable runnable = this.f1185b;
            if (runnable != null) {
                removeCallbacks(runnable);
                this.f1185b = null;
            }
            this.f1188e.setSelection(this.f1193j);
        }
    }

    /* renamed from: e */
    public final boolean m41782e() {
        if (!m41784c()) {
            return false;
        }
        removeView(this.f1188e);
        addView(this.f1187d, new ViewGroup.LayoutParams(-2, -1));
        setTabSelected(this.f1188e.getSelectedItemPosition());
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.f1185b;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ActionBarPolicy a = ActionBarPolicy.m42401a(getContext());
        setContentHeight(a.m42397e());
        this.f1191h = a.m42398d();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f1185b;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
        ((TabView) view).m41781a().mo42481f();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        boolean z = true;
        boolean z2 = mode == 1073741824;
        setFillViewport(z2);
        int childCount = this.f1187d.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            this.f1190g = -1;
        } else {
            if (childCount > 2) {
                this.f1190g = (int) (View.MeasureSpec.getSize(i) * 0.4f);
            } else {
                this.f1190g = View.MeasureSpec.getSize(i) / 2;
            }
            this.f1190g = Math.min(this.f1190g, this.f1191h);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f1192i, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE);
        if (z2 || !this.f1189f) {
            z = false;
        }
        if (z) {
            this.f1187d.measure(0, makeMeasureSpec);
            if (this.f1187d.getMeasuredWidth() > View.MeasureSpec.getSize(i)) {
                m41783d();
            } else {
                m41782e();
            }
        } else {
            m41782e();
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i, makeMeasureSpec);
        int measuredWidth2 = getMeasuredWidth();
        if (z2 && measuredWidth != measuredWidth2) {
            setTabSelected(this.f1193j);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    public void setAllowCollapse(boolean z) {
        this.f1189f = z;
    }

    public void setContentHeight(int i) {
        this.f1192i = i;
        requestLayout();
    }

    public void setTabSelected(int i) {
        this.f1193j = i;
        int childCount = this.f1187d.getChildCount();
        int i2 = 0;
        while (i2 < childCount) {
            View childAt = this.f1187d.getChildAt(i2);
            boolean z = i2 == i;
            childAt.setSelected(z);
            if (z) {
                m41787a(i);
            }
            i2++;
        }
        Spinner spinner = this.f1188e;
        if (spinner != null && i >= 0) {
            spinner.setSelection(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class TabView extends LinearLayout {

        /* renamed from: a */
        public final int[] f1197a = {16842964};

        /* renamed from: b */
        public ActionBar.Tab f1198b;

        /* renamed from: c */
        public TextView f1199c;

        /* renamed from: d */
        public ImageView f1200d;

        /* renamed from: e */
        public View f1201e;

        public TabView(Context context, ActionBar.Tab tab, boolean z) {
            super(context, null, C0072R.attr.actionBarTabStyle);
            this.f1198b = tab;
            TintTypedArray a = TintTypedArray.m41679a(context, null, this.f1197a, C0072R.attr.actionBarTabStyle, 0);
            if (a.m41666g(0)) {
                setBackgroundDrawable(a.m41677b(0));
            }
            a.m41678b();
            if (z) {
                setGravity(8388627);
            }
            m41779b();
        }

        /* renamed from: a */
        public void m41780a(ActionBar.Tab tab) {
            this.f1198b = tab;
            m41779b();
        }

        /* renamed from: b */
        public void m41779b() {
            ActionBar.Tab tab = this.f1198b;
            View b = tab.mo42485b();
            CharSequence charSequence = null;
            if (b != null) {
                ViewParent parent = b.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(b);
                    }
                    addView(b);
                }
                this.f1201e = b;
                TextView textView = this.f1199c;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f1200d;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f1200d.setImageDrawable(null);
                    return;
                }
                return;
            }
            View view = this.f1201e;
            if (view != null) {
                removeView(view);
                this.f1201e = null;
            }
            Drawable c = tab.mo42484c();
            CharSequence e = tab.mo42482e();
            if (c != null) {
                if (this.f1200d == null) {
                    AppCompatImageView appCompatImageView = new AppCompatImageView(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    appCompatImageView.setLayoutParams(layoutParams);
                    addView(appCompatImageView, 0);
                    this.f1200d = appCompatImageView;
                }
                this.f1200d.setImageDrawable(c);
                this.f1200d.setVisibility(0);
            } else {
                ImageView imageView2 = this.f1200d;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    this.f1200d.setImageDrawable(null);
                }
            }
            boolean z = !TextUtils.isEmpty(e);
            if (z) {
                if (this.f1199c == null) {
                    AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null, C0072R.attr.actionBarTabTextStyle);
                    appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    appCompatTextView.setLayoutParams(layoutParams2);
                    addView(appCompatTextView);
                    this.f1199c = appCompatTextView;
                }
                this.f1199c.setText(e);
                this.f1199c.setVisibility(0);
            } else {
                TextView textView2 = this.f1199c;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    this.f1199c.setText((CharSequence) null);
                }
            }
            ImageView imageView3 = this.f1200d;
            if (imageView3 != null) {
                imageView3.setContentDescription(tab.mo42486a());
            }
            if (!z) {
                charSequence = tab.mo42486a();
            }
            TooltipCompat.m41589a(this, charSequence);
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
            if (ScrollingTabContainerView.this.f1190g > 0) {
                int measuredWidth = getMeasuredWidth();
                int i3 = ScrollingTabContainerView.this.f1190g;
                if (measuredWidth > i3) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE), i2);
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

        /* renamed from: a */
        public ActionBar.Tab m41781a() {
            return this.f1198b;
        }
    }

    /* renamed from: a */
    public void m41787a(int i) {
        final View childAt = this.f1187d.getChildAt(i);
        Runnable runnable = this.f1185b;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        this.f1185b = new Runnable() { // from class: androidx.appcompat.widget.ScrollingTabContainerView.1
            @Override // java.lang.Runnable
            public void run() {
                ScrollingTabContainerView.this.smoothScrollTo(childAt.getLeft() - ((ScrollingTabContainerView.this.getWidth() - childAt.getWidth()) / 2), 0);
                ScrollingTabContainerView.this.f1185b = null;
            }
        };
        post(this.f1185b);
    }

    /* renamed from: a */
    public TabView m41786a(ActionBar.Tab tab, boolean z) {
        TabView tabView = new TabView(getContext(), tab, z);
        if (z) {
            tabView.setBackgroundDrawable(null);
            tabView.setLayoutParams(new AbsListView.LayoutParams(-1, this.f1192i));
        } else {
            tabView.setFocusable(true);
            if (this.f1186c == null) {
                this.f1186c = new TabClickListener();
            }
            tabView.setOnClickListener(this.f1186c);
        }
        return tabView;
    }
}
