package android.support.p036v7.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.support.p036v7.app.ActionBar;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.view.ActionBarPolicy;
import android.support.p036v7.widget.LinearLayoutCompat;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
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
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* renamed from: android.support.v7.widget.bh */
/* loaded from: classes.dex */
public class ScrollingTabContainerView extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {

    /* renamed from: j */
    private static final Interpolator f4065j = new DecelerateInterpolator();

    /* renamed from: a */
    Runnable f4066a;

    /* renamed from: b */
    LinearLayoutCompat f4067b;

    /* renamed from: c */
    int f4068c;

    /* renamed from: d */
    int f4069d;

    /* renamed from: e */
    private View$OnClickListenerC0763b f4070e;

    /* renamed from: f */
    private Spinner f4071f;

    /* renamed from: g */
    private boolean f4072g;

    /* renamed from: h */
    private int f4073h;

    /* renamed from: i */
    private int f4074i;

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        boolean z = true;
        boolean z2 = mode == 1073741824;
        setFillViewport(z2);
        int childCount = this.f4067b.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            this.f4068c = -1;
        } else {
            if (childCount > 2) {
                this.f4068c = (int) (View.MeasureSpec.getSize(i) * 0.4f);
            } else {
                this.f4068c = View.MeasureSpec.getSize(i) / 2;
            }
            this.f4068c = Math.min(this.f4068c, this.f4069d);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f4073h, NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE);
        if (z2 || !this.f4072g) {
            z = false;
        }
        if (z) {
            this.f4067b.measure(0, makeMeasureSpec);
            if (this.f4067b.getMeasuredWidth() > View.MeasureSpec.getSize(i)) {
                m22084b();
            } else {
                m22083c();
            }
        } else {
            m22083c();
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i, makeMeasureSpec);
        int measuredWidth2 = getMeasuredWidth();
        if (z2 && measuredWidth != measuredWidth2) {
            setTabSelected(this.f4074i);
        }
    }

    /* renamed from: a */
    private boolean m22087a() {
        Spinner spinner = this.f4071f;
        return spinner != null && spinner.getParent() == this;
    }

    public void setAllowCollapse(boolean z) {
        this.f4072g = z;
    }

    /* renamed from: b */
    private void m22084b() {
        if (!m22087a()) {
            if (this.f4071f == null) {
                this.f4071f = m22082d();
            }
            removeView(this.f4067b);
            addView(this.f4071f, new ViewGroup.LayoutParams(-2, -1));
            if (this.f4071f.getAdapter() == null) {
                this.f4071f.setAdapter((SpinnerAdapter) new C0762a());
            }
            Runnable runnable = this.f4066a;
            if (runnable != null) {
                removeCallbacks(runnable);
                this.f4066a = null;
            }
            this.f4071f.setSelection(this.f4074i);
        }
    }

    /* renamed from: c */
    private boolean m22083c() {
        if (!m22087a()) {
            return false;
        }
        removeView(this.f4071f);
        addView(this.f4067b, new ViewGroup.LayoutParams(-2, -1));
        setTabSelected(this.f4071f.getSelectedItemPosition());
        return false;
    }

    public void setTabSelected(int i) {
        this.f4074i = i;
        int childCount = this.f4067b.getChildCount();
        int i2 = 0;
        while (i2 < childCount) {
            View childAt = this.f4067b.getChildAt(i2);
            boolean z = i2 == i;
            childAt.setSelected(z);
            if (z) {
                m22086a(i);
            }
            i2++;
        }
        Spinner spinner = this.f4071f;
        if (spinner != null && i >= 0) {
            spinner.setSelection(i);
        }
    }

    public void setContentHeight(int i) {
        this.f4073h = i;
        requestLayout();
    }

    /* renamed from: d */
    private Spinner m22082d() {
        AppCompatSpinner yVar = new AppCompatSpinner(getContext(), null, C0512a.C0513a.actionDropDownStyle);
        yVar.setLayoutParams(new LinearLayoutCompat.C0745a(-2, -1));
        yVar.setOnItemSelectedListener(this);
        return yVar;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ActionBarPolicy a = ActionBarPolicy.m23111a(getContext());
        setContentHeight(a.m23107e());
        this.f4069d = a.m23105g();
    }

    /* renamed from: a */
    public void m22086a(int i) {
        final View childAt = this.f4067b.getChildAt(i);
        Runnable runnable = this.f4066a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        this.f4066a = new Runnable() { // from class: android.support.v7.widget.bh.1
            @Override // java.lang.Runnable
            public void run() {
                ScrollingTabContainerView.this.smoothScrollTo(childAt.getLeft() - ((ScrollingTabContainerView.this.getWidth() - childAt.getWidth()) / 2), 0);
                ScrollingTabContainerView.this.f4066a = null;
            }
        };
        post(this.f4066a);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.f4066a;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f4066a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    /* renamed from: a */
    C0764c m22085a(ActionBar.AbstractC0539c cVar, boolean z) {
        C0764c cVar2 = new C0764c(getContext(), cVar, z);
        if (z) {
            cVar2.setBackgroundDrawable(null);
            cVar2.setLayoutParams(new AbsListView.LayoutParams(-1, this.f4073h));
        } else {
            cVar2.setFocusable(true);
            if (this.f4070e == null) {
                this.f4070e = new View$OnClickListenerC0763b();
            }
            cVar2.setOnClickListener(this.f4070e);
        }
        return cVar2;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
        ((C0764c) view).m22079b().m23354d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ScrollingTabContainerView.java */
    /* renamed from: android.support.v7.widget.bh$c */
    /* loaded from: classes.dex */
    public class C0764c extends LinearLayout {

        /* renamed from: b */
        private final int[] f4080b = {16842964};

        /* renamed from: c */
        private ActionBar.AbstractC0539c f4081c;

        /* renamed from: d */
        private TextView f4082d;

        /* renamed from: e */
        private ImageView f4083e;

        /* renamed from: f */
        private View f4084f;

        public C0764c(Context context, ActionBar.AbstractC0539c cVar, boolean z) {
            super(context, null, C0512a.C0513a.actionBarTabStyle);
            this.f4081c = cVar;
            TintTypedArray a = TintTypedArray.m22005a(context, null, this.f4080b, C0512a.C0513a.actionBarTabStyle, 0);
            if (a.m21994g(0)) {
                setBackgroundDrawable(a.m22012a(0));
            }
            a.m22013a();
            if (z) {
                setGravity(8388627);
            }
            m22081a();
        }

        /* renamed from: a */
        public void m22080a(ActionBar.AbstractC0539c cVar) {
            this.f4081c = cVar;
            m22081a();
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
            accessibilityEvent.setClassName(ActionBar.AbstractC0539c.class.getName());
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName(ActionBar.AbstractC0539c.class.getName());
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            if (ScrollingTabContainerView.this.f4068c > 0 && getMeasuredWidth() > ScrollingTabContainerView.this.f4068c) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(ScrollingTabContainerView.this.f4068c, NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE), i2);
            }
        }

        /* renamed from: a */
        public void m22081a() {
            ActionBar.AbstractC0539c cVar = this.f4081c;
            View c = cVar.m23355c();
            CharSequence charSequence = null;
            if (c != null) {
                ViewParent parent = c.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(c);
                    }
                    addView(c);
                }
                this.f4084f = c;
                TextView textView = this.f4082d;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f4083e;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f4083e.setImageDrawable(null);
                    return;
                }
                return;
            }
            View view = this.f4084f;
            if (view != null) {
                removeView(view);
                this.f4084f = null;
            }
            Drawable a = cVar.m23357a();
            CharSequence b = cVar.m23356b();
            if (a != null) {
                if (this.f4083e == null) {
                    AppCompatImageView qVar = new AppCompatImageView(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    qVar.setLayoutParams(layoutParams);
                    addView(qVar, 0);
                    this.f4083e = qVar;
                }
                this.f4083e.setImageDrawable(a);
                this.f4083e.setVisibility(0);
            } else {
                ImageView imageView2 = this.f4083e;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    this.f4083e.setImageDrawable(null);
                }
            }
            boolean z = !TextUtils.isEmpty(b);
            if (z) {
                if (this.f4082d == null) {
                    AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null, C0512a.C0513a.actionBarTabTextStyle);
                    appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    appCompatTextView.setLayoutParams(layoutParams2);
                    addView(appCompatTextView);
                    this.f4082d = appCompatTextView;
                }
                this.f4082d.setText(b);
                this.f4082d.setVisibility(0);
            } else {
                TextView textView2 = this.f4082d;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    this.f4082d.setText((CharSequence) null);
                }
            }
            ImageView imageView3 = this.f4083e;
            if (imageView3 != null) {
                imageView3.setContentDescription(cVar.m23353e());
            }
            if (!z) {
                charSequence = cVar.m23353e();
            }
            TooltipCompat.m21946a(this, charSequence);
        }

        /* renamed from: b */
        public ActionBar.AbstractC0539c m22079b() {
            return this.f4081c;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ScrollingTabContainerView.java */
    /* renamed from: android.support.v7.widget.bh$a */
    /* loaded from: classes.dex */
    public class C0762a extends BaseAdapter {
        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        C0762a() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return ScrollingTabContainerView.this.f4067b.getChildCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return ((C0764c) ScrollingTabContainerView.this.f4067b.getChildAt(i)).m22079b();
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                return ScrollingTabContainerView.this.m22085a((ActionBar.AbstractC0539c) getItem(i), true);
            }
            ((C0764c) view).m22080a((ActionBar.AbstractC0539c) getItem(i));
            return view;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ScrollingTabContainerView.java */
    /* renamed from: android.support.v7.widget.bh$b */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0763b implements View.OnClickListener {
        View$OnClickListenerC0763b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((C0764c) view).m22079b().m23354d();
            int childCount = ScrollingTabContainerView.this.f4067b.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = ScrollingTabContainerView.this.f4067b.getChildAt(i);
                childAt.setSelected(childAt == view);
            }
        }
    }
}
