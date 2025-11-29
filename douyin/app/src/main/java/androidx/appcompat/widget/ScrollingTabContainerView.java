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
import androidx.appcompat.R;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.LinearLayoutCompat;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class ScrollingTabContainerView extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {
    private static final Interpolator A0 = new DecelerateInterpolator();
    private static final int B0 = 200;
    private static final String z0 = "ScrollingTabContainerView";
    Runnable o0;
    private c p0;
    private Spinner r0;
    private boolean s0;
    int t0;
    int u0;
    private int v0;
    private int w0;
    protected ViewPropertyAnimator x0;
    protected final e y0 = new e();
    LinearLayoutCompat q0 = c();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        final /* synthetic */ View o0;

        a(View view) {
            this.o0 = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            ScrollingTabContainerView.this.smoothScrollTo(this.o0.getLeft() - ((ScrollingTabContainerView.this.getWidth() - this.o0.getWidth()) / 2), 0);
            ScrollingTabContainerView.this.o0 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class b extends BaseAdapter {
        b() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return ScrollingTabContainerView.this.q0.getChildCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return ((d) ScrollingTabContainerView.this.q0.getChildAt(i)).a();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                return ScrollingTabContainerView.this.b((ActionBar.c) getItem(i), true);
            }
            ((d) view).a((ActionBar.c) getItem(i));
            return view;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((d) view).a().g();
            int childCount = ScrollingTabContainerView.this.q0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = ScrollingTabContainerView.this.q0.getChildAt(i);
                childAt.setSelected(childAt == view);
            }
        }
    }

    /* loaded from: classes.dex */
    protected class e extends AnimatorListenerAdapter {
        private boolean o0 = false;
        private int p0;

        protected e() {
        }

        public e a(ViewPropertyAnimator viewPropertyAnimator, int i) {
            this.p0 = i;
            ScrollingTabContainerView.this.x0 = viewPropertyAnimator;
            return this;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.o0 = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.o0) {
                ScrollingTabContainerView scrollingTabContainerView = ScrollingTabContainerView.this;
                scrollingTabContainerView.x0 = null;
                scrollingTabContainerView.setVisibility(this.p0);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ScrollingTabContainerView.this.setVisibility(0);
            this.o0 = false;
        }
    }

    public ScrollingTabContainerView(@NonNull Context context) {
        super(context);
        setHorizontalScrollBarEnabled(false);
        androidx.appcompat.c.a a2 = androidx.appcompat.c.a.a(context);
        setContentHeight(a2.e());
        this.u0 = a2.d();
        addView(this.q0, new ViewGroup.LayoutParams(-2, -1));
    }

    private Spinner b() {
        AppCompatSpinner appCompatSpinner = new AppCompatSpinner(getContext(), null, R.attr.actionDropDownStyle);
        appCompatSpinner.setLayoutParams(new LinearLayoutCompat.LayoutParams(-2, -1));
        appCompatSpinner.setOnItemSelectedListener(this);
        return appCompatSpinner;
    }

    private LinearLayoutCompat c() {
        LinearLayoutCompat linearLayoutCompat = new LinearLayoutCompat(getContext(), null, R.attr.actionBarTabBarStyle);
        linearLayoutCompat.setMeasureWithLargestChildEnabled(true);
        linearLayoutCompat.setGravity(17);
        linearLayoutCompat.setLayoutParams(new LinearLayoutCompat.LayoutParams(-2, -1));
        return linearLayoutCompat;
    }

    private boolean d() {
        Spinner spinner = this.r0;
        return spinner != null && spinner.getParent() == this;
    }

    private void e() {
        if (!d()) {
            if (this.r0 == null) {
                this.r0 = b();
            }
            removeView(this.q0);
            addView(this.r0, new ViewGroup.LayoutParams(-2, -1));
            if (this.r0.getAdapter() == null) {
                this.r0.setAdapter((SpinnerAdapter) new b());
            }
            Runnable runnable = this.o0;
            if (runnable != null) {
                removeCallbacks(runnable);
                this.o0 = null;
            }
            this.r0.setSelection(this.w0);
        }
    }

    private boolean f() {
        if (!d()) {
            return false;
        }
        removeView(this.r0);
        addView(this.q0, new ViewGroup.LayoutParams(-2, -1));
        setTabSelected(this.r0.getSelectedItemPosition());
        return false;
    }

    public void a(int i) {
        View childAt = this.q0.getChildAt(i);
        Runnable runnable = this.o0;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        this.o0 = new a(childAt);
        post(this.o0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.o0;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        androidx.appcompat.c.a a2 = androidx.appcompat.c.a.a(getContext());
        setContentHeight(a2.e());
        this.u0 = a2.d();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.o0;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
        ((d) view).a().g();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        boolean z = true;
        boolean z2 = mode == 1073741824;
        setFillViewport(z2);
        int childCount = this.q0.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            this.t0 = -1;
        } else {
            if (childCount > 2) {
                this.t0 = (int) (View.MeasureSpec.getSize(i) * 0.4f);
            } else {
                this.t0 = View.MeasureSpec.getSize(i) / 2;
            }
            this.t0 = Math.min(this.t0, this.u0);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.v0, 1073741824);
        if (z2 || !this.s0) {
            z = false;
        }
        if (z) {
            this.q0.measure(0, makeMeasureSpec);
            if (this.q0.getMeasuredWidth() > View.MeasureSpec.getSize(i)) {
                e();
            } else {
                f();
            }
        } else {
            f();
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i, makeMeasureSpec);
        int measuredWidth2 = getMeasuredWidth();
        if (z2 && measuredWidth != measuredWidth2) {
            setTabSelected(this.w0);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    public void setAllowCollapse(boolean z) {
        this.s0 = z;
    }

    public void setContentHeight(int i) {
        this.v0 = i;
        requestLayout();
    }

    public void setTabSelected(int i) {
        this.w0 = i;
        int childCount = this.q0.getChildCount();
        int i2 = 0;
        while (i2 < childCount) {
            View childAt = this.q0.getChildAt(i2);
            boolean z = i2 == i;
            childAt.setSelected(z);
            if (z) {
                a(i);
            }
            i2++;
        }
        Spinner spinner = this.r0;
        if (spinner != null && i >= 0) {
            spinner.setSelection(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class d extends LinearLayout {
        private static final String u0 = "androidx.appcompat.app.ActionBar$Tab";
        private final int[] o0 = {16842964};
        private ActionBar.c p0;
        private TextView q0;
        private ImageView r0;
        private View s0;

        public d(Context context, ActionBar.c cVar, boolean z) {
            super(context, null, R.attr.actionBarTabStyle);
            this.p0 = cVar;
            f0 a2 = f0.a(context, null, this.o0, R.attr.actionBarTabStyle, 0);
            if (a2.j(0)) {
                setBackgroundDrawable(a2.b(0));
            }
            a2.g();
            if (z) {
                setGravity(8388627);
            }
            b();
        }

        public void a(ActionBar.c cVar) {
            this.p0 = cVar;
            b();
        }

        public void b() {
            ActionBar.c cVar = this.p0;
            View b2 = cVar.b();
            CharSequence charSequence = null;
            if (b2 != null) {
                ViewParent parent = b2.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(b2);
                    }
                    addView(b2);
                }
                this.s0 = b2;
                TextView textView = this.q0;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.r0;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.r0.setImageDrawable(null);
                    return;
                }
                return;
            }
            View view = this.s0;
            if (view != null) {
                removeView(view);
                this.s0 = null;
            }
            Drawable c2 = cVar.c();
            CharSequence f = cVar.f();
            if (c2 != null) {
                if (this.r0 == null) {
                    AppCompatImageView appCompatImageView = new AppCompatImageView(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    appCompatImageView.setLayoutParams(layoutParams);
                    addView(appCompatImageView, 0);
                    this.r0 = appCompatImageView;
                }
                this.r0.setImageDrawable(c2);
                this.r0.setVisibility(0);
            } else {
                ImageView imageView2 = this.r0;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    this.r0.setImageDrawable(null);
                }
            }
            boolean z = !TextUtils.isEmpty(f);
            if (z) {
                if (this.q0 == null) {
                    AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null, R.attr.actionBarTabTextStyle);
                    appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    appCompatTextView.setLayoutParams(layoutParams2);
                    addView(appCompatTextView);
                    this.q0 = appCompatTextView;
                }
                this.q0.setText(f);
                this.q0.setVisibility(0);
            } else {
                TextView textView2 = this.q0;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    this.q0.setText((CharSequence) null);
                }
            }
            ImageView imageView3 = this.r0;
            if (imageView3 != null) {
                imageView3.setContentDescription(cVar.a());
            }
            if (!z) {
                charSequence = cVar.a();
            }
            h0.a(this, charSequence);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName(u0);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName(u0);
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            if (ScrollingTabContainerView.this.t0 > 0) {
                int measuredWidth = getMeasuredWidth();
                int i3 = ScrollingTabContainerView.this.t0;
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

        public ActionBar.c a() {
            return this.p0;
        }
    }

    public void d(int i) {
        ((d) this.q0.getChildAt(i)).b();
        Spinner spinner = this.r0;
        if (spinner != null) {
            ((b) spinner.getAdapter()).notifyDataSetChanged();
        }
        if (this.s0) {
            requestLayout();
        }
    }

    public void b(int i) {
        ViewPropertyAnimator viewPropertyAnimator = this.x0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        if (i == 0) {
            if (getVisibility() != 0) {
                setAlpha(0.0f);
            }
            ViewPropertyAnimator alpha = animate().alpha(1.0f);
            alpha.setDuration(200L);
            alpha.setInterpolator(A0);
            alpha.setListener(this.y0.a(alpha, i));
            alpha.start();
            return;
        }
        ViewPropertyAnimator alpha2 = animate().alpha(0.0f);
        alpha2.setDuration(200L);
        alpha2.setInterpolator(A0);
        alpha2.setListener(this.y0.a(alpha2, i));
        alpha2.start();
    }

    public void c(int i) {
        this.q0.removeViewAt(i);
        Spinner spinner = this.r0;
        if (spinner != null) {
            ((b) spinner.getAdapter()).notifyDataSetChanged();
        }
        if (this.s0) {
            requestLayout();
        }
    }

    public void a(ActionBar.c cVar, boolean z) {
        d b2 = b(cVar, false);
        this.q0.addView(b2, new LinearLayoutCompat.LayoutParams(0, -1, 1.0f));
        Spinner spinner = this.r0;
        if (spinner != null) {
            ((b) spinner.getAdapter()).notifyDataSetChanged();
        }
        if (z) {
            b2.setSelected(true);
        }
        if (this.s0) {
            requestLayout();
        }
    }

    public void a(ActionBar.c cVar, int i, boolean z) {
        d b2 = b(cVar, false);
        this.q0.addView(b2, i, new LinearLayoutCompat.LayoutParams(0, -1, 1.0f));
        Spinner spinner = this.r0;
        if (spinner != null) {
            ((b) spinner.getAdapter()).notifyDataSetChanged();
        }
        if (z) {
            b2.setSelected(true);
        }
        if (this.s0) {
            requestLayout();
        }
    }

    d b(ActionBar.c cVar, boolean z) {
        d dVar = new d(getContext(), cVar, z);
        if (z) {
            dVar.setBackgroundDrawable(null);
            dVar.setLayoutParams(new AbsListView.LayoutParams(-1, this.v0));
        } else {
            dVar.setFocusable(true);
            if (this.p0 == null) {
                this.p0 = new c();
            }
            dVar.setOnClickListener(this.p0);
        }
        return dVar;
    }

    public void a() {
        this.q0.removeAllViews();
        Spinner spinner = this.r0;
        if (spinner != null) {
            ((b) spinner.getAdapter()).notifyDataSetChanged();
        }
        if (this.s0) {
            requestLayout();
        }
    }
}
