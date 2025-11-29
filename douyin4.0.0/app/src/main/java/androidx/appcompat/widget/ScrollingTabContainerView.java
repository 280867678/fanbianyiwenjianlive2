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
import androidx.annotation.RestrictTo;
import androidx.appcompat.C0060R;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.view.ActionBarPolicy;
import androidx.appcompat.widget.LinearLayoutCompat;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class ScrollingTabContainerView extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {

    /* renamed from: g */
    private static final String f1217g = "ScrollingTabContainerView";

    /* renamed from: m */
    private static final Interpolator f1218m = new DecelerateInterpolator();

    /* renamed from: n */
    private static final int f1219n = 200;

    /* renamed from: a */
    Runnable f1220a;

    /* renamed from: c */
    int f1222c;

    /* renamed from: d */
    int f1223d;

    /* renamed from: e */
    protected ViewPropertyAnimator f1224e;

    /* renamed from: h */
    private View$OnClickListenerC0212b f1226h;

    /* renamed from: i */
    private Spinner f1227i;

    /* renamed from: j */
    private boolean f1228j;

    /* renamed from: k */
    private int f1229k;

    /* renamed from: l */
    private int f1230l;

    /* renamed from: f */
    protected final C0214d f1225f = new C0214d();

    /* renamed from: b */
    LinearLayoutCompat f1221b = m42880e();

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    public ScrollingTabContainerView(@NonNull Context context) {
        super(context);
        setHorizontalScrollBarEnabled(false);
        ActionBarPolicy a = ActionBarPolicy.m43340a(context);
        setContentHeight(a.m43336e());
        this.f1223d = a.m43334g();
        addView(this.f1221b, new ViewGroup.LayoutParams(-2, -1));
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        boolean z = true;
        boolean z2 = mode == 1073741824;
        setFillViewport(z2);
        int childCount = this.f1221b.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            this.f1222c = -1;
        } else {
            if (childCount > 2) {
                this.f1222c = (int) (View.MeasureSpec.getSize(i) * 0.4f);
            } else {
                this.f1222c = View.MeasureSpec.getSize(i) / 2;
            }
            this.f1222c = Math.min(this.f1222c, this.f1223d);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f1229k, 1073741824);
        if (z2 || !this.f1228j) {
            z = false;
        }
        if (z) {
            this.f1221b.measure(0, makeMeasureSpec);
            if (this.f1221b.getMeasuredWidth() > View.MeasureSpec.getSize(i)) {
                m42884c();
            } else {
                m42882d();
            }
        } else {
            m42882d();
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i, makeMeasureSpec);
        int measuredWidth2 = getMeasuredWidth();
        if (z2 && measuredWidth != measuredWidth2) {
            setTabSelected(this.f1230l);
        }
    }

    /* renamed from: b */
    private boolean m42887b() {
        Spinner spinner = this.f1227i;
        return spinner != null && spinner.getParent() == this;
    }

    public void setAllowCollapse(boolean z) {
        this.f1228j = z;
    }

    /* renamed from: c */
    private void m42884c() {
        if (!m42887b()) {
            if (this.f1227i == null) {
                this.f1227i = m42879f();
            }
            removeView(this.f1221b);
            addView(this.f1227i, new ViewGroup.LayoutParams(-2, -1));
            if (this.f1227i.getAdapter() == null) {
                this.f1227i.setAdapter((SpinnerAdapter) new C0211a());
            }
            Runnable runnable = this.f1220a;
            if (runnable != null) {
                removeCallbacks(runnable);
                this.f1220a = null;
            }
            this.f1227i.setSelection(this.f1230l);
        }
    }

    /* renamed from: d */
    private boolean m42882d() {
        if (!m42887b()) {
            return false;
        }
        removeView(this.f1227i);
        addView(this.f1221b, new ViewGroup.LayoutParams(-2, -1));
        setTabSelected(this.f1227i.getSelectedItemPosition());
        return false;
    }

    public void setTabSelected(int i) {
        this.f1230l = i;
        int childCount = this.f1221b.getChildCount();
        int i2 = 0;
        while (i2 < childCount) {
            View childAt = this.f1221b.getChildAt(i2);
            boolean z = i2 == i;
            childAt.setSelected(z);
            if (z) {
                m42886b(i);
            }
            i2++;
        }
        Spinner spinner = this.f1227i;
        if (spinner != null && i >= 0) {
            spinner.setSelection(i);
        }
    }

    public void setContentHeight(int i) {
        this.f1229k = i;
        requestLayout();
    }

    /* renamed from: e */
    private LinearLayoutCompat m42880e() {
        LinearLayoutCompat linearLayoutCompat = new LinearLayoutCompat(getContext(), null, C0060R.attr.actionBarTabBarStyle);
        linearLayoutCompat.setMeasureWithLargestChildEnabled(true);
        linearLayoutCompat.setGravity(17);
        linearLayoutCompat.setLayoutParams(new LinearLayoutCompat.LayoutParams(-2, -1));
        return linearLayoutCompat;
    }

    /* renamed from: f */
    private Spinner m42879f() {
        AppCompatSpinner appCompatSpinner = new AppCompatSpinner(getContext(), null, C0060R.attr.actionDropDownStyle);
        appCompatSpinner.setLayoutParams(new LinearLayoutCompat.LayoutParams(-2, -1));
        appCompatSpinner.setOnItemSelectedListener(this);
        return appCompatSpinner;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ActionBarPolicy a = ActionBarPolicy.m43340a(getContext());
        setContentHeight(a.m43336e());
        this.f1223d = a.m43334g();
    }

    /* renamed from: a */
    public void m42890a(int i) {
        ViewPropertyAnimator viewPropertyAnimator = this.f1224e;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        if (i == 0) {
            if (getVisibility() != 0) {
                setAlpha(0.0f);
            }
            ViewPropertyAnimator alpha = animate().alpha(1.0f);
            alpha.setDuration(200L);
            alpha.setInterpolator(f1218m);
            alpha.setListener(this.f1225f.m42875a(alpha, i));
            alpha.start();
            return;
        }
        ViewPropertyAnimator alpha2 = animate().alpha(0.0f);
        alpha2.setDuration(200L);
        alpha2.setInterpolator(f1218m);
        alpha2.setListener(this.f1225f.m42875a(alpha2, i));
        alpha2.start();
    }

    /* renamed from: b */
    public void m42886b(int i) {
        final View childAt = this.f1221b.getChildAt(i);
        Runnable runnable = this.f1220a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        this.f1220a = new Runnable() { // from class: androidx.appcompat.widget.ScrollingTabContainerView.1
            @Override // java.lang.Runnable
            public void run() {
                ScrollingTabContainerView.this.smoothScrollTo(childAt.getLeft() - ((ScrollingTabContainerView.this.getWidth() - childAt.getWidth()) / 2), 0);
                ScrollingTabContainerView.this.f1220a = null;
            }
        };
        post(this.f1220a);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.f1220a;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f1220a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    /* renamed from: a */
    C0213c m42888a(ActionBar.AbstractC0067c cVar, boolean z) {
        C0213c cVar2 = new C0213c(getContext(), cVar, z);
        if (z) {
            cVar2.setBackgroundDrawable(null);
            cVar2.setLayoutParams(new AbsListView.LayoutParams(-1, this.f1229k));
        } else {
            cVar2.setFocusable(true);
            if (this.f1226h == null) {
                this.f1226h = new View$OnClickListenerC0212b();
            }
            cVar2.setOnClickListener(this.f1226h);
        }
        return cVar2;
    }

    /* renamed from: b */
    public void m42885b(ActionBar.AbstractC0067c cVar, boolean z) {
        C0213c a = m42888a(cVar, false);
        this.f1221b.addView(a, new LinearLayoutCompat.LayoutParams(0, -1, 1.0f));
        Spinner spinner = this.f1227i;
        if (spinner != null) {
            ((C0211a) spinner.getAdapter()).notifyDataSetChanged();
        }
        if (z) {
            a.setSelected(true);
        }
        if (this.f1228j) {
            requestLayout();
        }
    }

    /* renamed from: a */
    public void m42889a(ActionBar.AbstractC0067c cVar, int i, boolean z) {
        C0213c a = m42888a(cVar, false);
        this.f1221b.addView(a, i, new LinearLayoutCompat.LayoutParams(0, -1, 1.0f));
        Spinner spinner = this.f1227i;
        if (spinner != null) {
            ((C0211a) spinner.getAdapter()).notifyDataSetChanged();
        }
        if (z) {
            a.setSelected(true);
        }
        if (this.f1228j) {
            requestLayout();
        }
    }

    /* renamed from: c */
    public void m42883c(int i) {
        ((C0213c) this.f1221b.getChildAt(i)).m42878a();
        Spinner spinner = this.f1227i;
        if (spinner != null) {
            ((C0211a) spinner.getAdapter()).notifyDataSetChanged();
        }
        if (this.f1228j) {
            requestLayout();
        }
    }

    /* renamed from: d */
    public void m42881d(int i) {
        this.f1221b.removeViewAt(i);
        Spinner spinner = this.f1227i;
        if (spinner != null) {
            ((C0211a) spinner.getAdapter()).notifyDataSetChanged();
        }
        if (this.f1228j) {
            requestLayout();
        }
    }

    /* renamed from: a */
    public void m42891a() {
        this.f1221b.removeAllViews();
        Spinner spinner = this.f1227i;
        if (spinner != null) {
            ((C0211a) spinner.getAdapter()).notifyDataSetChanged();
        }
        if (this.f1228j) {
            requestLayout();
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
        ((C0213c) view).m42876b().mo43449f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.ScrollingTabContainerView$c */
    /* loaded from: classes.dex */
    public class C0213c extends LinearLayout {

        /* renamed from: g */
        private static final String f1235g = "androidx.appcompat.app.ActionBar$Tab";

        /* renamed from: b */
        private final int[] f1237b = {16842964};

        /* renamed from: c */
        private ActionBar.AbstractC0067c f1238c;

        /* renamed from: d */
        private TextView f1239d;

        /* renamed from: e */
        private ImageView f1240e;

        /* renamed from: f */
        private View f1241f;

        public C0213c(Context context, ActionBar.AbstractC0067c cVar, boolean z) {
            super(context, null, C0060R.attr.actionBarTabStyle);
            this.f1238c = cVar;
            TintTypedArray a = TintTypedArray.m42708a(context, null, this.f1237b, C0060R.attr.actionBarTabStyle, 0);
            if (a.m42686j(0)) {
                setBackgroundDrawable(a.m42718a(0));
            }
            a.m42694f();
            if (z) {
                setGravity(8388627);
            }
            m42878a();
        }

        /* renamed from: a */
        public void m42877a(ActionBar.AbstractC0067c cVar) {
            this.f1238c = cVar;
            m42878a();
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
            accessibilityEvent.setClassName(f1235g);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName(f1235g);
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            if (ScrollingTabContainerView.this.f1222c > 0 && getMeasuredWidth() > ScrollingTabContainerView.this.f1222c) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(ScrollingTabContainerView.this.f1222c, 1073741824), i2);
            }
        }

        /* renamed from: a */
        public void m42878a() {
            ActionBar.AbstractC0067c cVar = this.f1238c;
            View d = cVar.mo43453d();
            CharSequence charSequence = null;
            if (d != null) {
                ViewParent parent = d.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(d);
                    }
                    addView(d);
                }
                this.f1241f = d;
                TextView textView = this.f1239d;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f1240e;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f1240e.setImageDrawable(null);
                    return;
                }
                return;
            }
            View view = this.f1241f;
            if (view != null) {
                removeView(view);
                this.f1241f = null;
            }
            Drawable b = cVar.mo43458b();
            CharSequence c = cVar.mo43455c();
            if (b != null) {
                if (this.f1240e == null) {
                    AppCompatImageView appCompatImageView = new AppCompatImageView(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    appCompatImageView.setLayoutParams(layoutParams);
                    addView(appCompatImageView, 0);
                    this.f1240e = appCompatImageView;
                }
                this.f1240e.setImageDrawable(b);
                this.f1240e.setVisibility(0);
            } else {
                ImageView imageView2 = this.f1240e;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    this.f1240e.setImageDrawable(null);
                }
            }
            boolean z = !TextUtils.isEmpty(c);
            if (z) {
                if (this.f1239d == null) {
                    AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null, C0060R.attr.actionBarTabTextStyle);
                    appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    appCompatTextView.setLayoutParams(layoutParams2);
                    addView(appCompatTextView);
                    this.f1239d = appCompatTextView;
                }
                this.f1239d.setText(c);
                this.f1239d.setVisibility(0);
            } else {
                TextView textView2 = this.f1239d;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    this.f1239d.setText((CharSequence) null);
                }
            }
            ImageView imageView3 = this.f1240e;
            if (imageView3 != null) {
                imageView3.setContentDescription(cVar.mo43448g());
            }
            if (!z) {
                charSequence = cVar.mo43448g();
            }
            TooltipCompat.m42678a(this, charSequence);
        }

        /* renamed from: b */
        public ActionBar.AbstractC0067c m42876b() {
            return this.f1238c;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.ScrollingTabContainerView$a */
    /* loaded from: classes.dex */
    public class C0211a extends BaseAdapter {
        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        C0211a() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return ScrollingTabContainerView.this.f1221b.getChildCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return ((C0213c) ScrollingTabContainerView.this.f1221b.getChildAt(i)).m42876b();
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                return ScrollingTabContainerView.this.m42888a((ActionBar.AbstractC0067c) getItem(i), true);
            }
            ((C0213c) view).m42877a((ActionBar.AbstractC0067c) getItem(i));
            return view;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.ScrollingTabContainerView$b */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0212b implements View.OnClickListener {
        View$OnClickListenerC0212b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((C0213c) view).m42876b().mo43449f();
            int childCount = ScrollingTabContainerView.this.f1221b.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = ScrollingTabContainerView.this.f1221b.getChildAt(i);
                childAt.setSelected(childAt == view);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.ScrollingTabContainerView$d */
    /* loaded from: classes.dex */
    protected class C0214d extends AnimatorListenerAdapter {

        /* renamed from: b */
        private boolean f1243b = false;

        /* renamed from: c */
        private int f1244c;

        protected C0214d() {
        }

        /* renamed from: a */
        public C0214d m42875a(ViewPropertyAnimator viewPropertyAnimator, int i) {
            this.f1244c = i;
            ScrollingTabContainerView.this.f1224e = viewPropertyAnimator;
            return this;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ScrollingTabContainerView.this.setVisibility(0);
            this.f1243b = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f1243b) {
                ScrollingTabContainerView scrollingTabContainerView = ScrollingTabContainerView.this;
                scrollingTabContainerView.f1224e = null;
                scrollingTabContainerView.setVisibility(this.f1244c);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f1243b = true;
        }
    }
}
