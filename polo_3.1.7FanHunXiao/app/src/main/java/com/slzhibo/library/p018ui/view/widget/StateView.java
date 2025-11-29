package com.slzhibo.library.p018ui.view.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.support.annotation.LayoutRes;
import android.support.annotation.NonNull;
import android.support.p001v4.view.NestedScrollingChild;
import android.support.p001v4.view.NestedScrollingParent;
import android.support.p001v4.view.ScrollingView;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import com.slzhibo.library.R$attr;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$styleable;
import p067e.p304t.p305a.p316h.p328f.p352k.AnimatorProvider;

/* renamed from: com.slzhibo.library.ui.view.widget.StateView */
/* loaded from: classes2.dex */
public class StateView extends View {

    /* renamed from: b */
    public int f8191b;

    /* renamed from: c */
    public int f8192c;

    /* renamed from: d */
    public int f8193d;

    /* renamed from: e */
    public View f8194e;

    /* renamed from: f */
    public View f8195f;

    /* renamed from: g */
    public View f8196g;

    /* renamed from: h */
    public LoadingView f8197h;

    /* renamed from: i */
    public LayoutInflater f8198i;

    /* renamed from: j */
    public AbstractC2856e f8199j;

    /* renamed from: k */
    public AbstractC2855d f8200k;

    /* renamed from: l */
    public RelativeLayout.LayoutParams f8201l;

    /* renamed from: m */
    public AnimatorProvider f8202m;

    /* renamed from: com.slzhibo.library.ui.view.widget.StateView$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2850a implements View.OnClickListener {

        /* renamed from: b */
        public final /* synthetic */ View f8203b;

        /* renamed from: com.slzhibo.library.ui.view.widget.StateView$a$a */
        /* loaded from: classes2.dex */
        public class RunnableC2851a implements Runnable {
            public RunnableC2851a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                StateView.this.f8199j.mo3390a();
            }
        }

        public View$OnClickListenerC2850a(View view) {
            this.f8203b = view;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (StateView.this.f8199j != null) {
                StateView.this.m14289c();
                this.f8203b.postDelayed(new RunnableC2851a(), 400L);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.StateView$b */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2852b implements View.OnClickListener {

        /* renamed from: com.slzhibo.library.ui.view.widget.StateView$b$a */
        /* loaded from: classes2.dex */
        public class RunnableC2853a implements Runnable {
            public RunnableC2853a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                StateView.this.f8199j.mo3390a();
            }
        }

        public View$OnClickListenerC2852b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (StateView.this.f8199j != null) {
                StateView.this.m14289c();
                StateView.this.f8195f.postDelayed(new RunnableC2853a(), 400L);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.StateView$c */
    /* loaded from: classes2.dex */
    public class C2854c extends AnimatorListenerAdapter {

        /* renamed from: b */
        public final /* synthetic */ boolean f8208b;

        /* renamed from: c */
        public final /* synthetic */ View f8209c;

        public C2854c(StateView stateView, boolean z, View view) {
            this.f8208b = z;
            this.f8209c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (!this.f8208b) {
                this.f8209c.setVisibility(8);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            if (this.f8208b) {
                this.f8209c.setVisibility(0);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.StateView$d */
    /* loaded from: classes2.dex */
    public interface AbstractC2855d {
        /* renamed from: a */
        void m14284a(int i, View view);
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.StateView$e */
    /* loaded from: classes2.dex */
    public interface AbstractC2856e {
        /* renamed from: a */
        void mo3390a();
    }

    public StateView(Context context) {
        this(context, null);
    }

    /* renamed from: e */
    public static StateView m14285e(@NonNull View view) {
        return m14296a(view, false);
    }

    private int getActionBarHeight() {
        TypedValue typedValue = new TypedValue();
        if (getContext().getTheme().resolveAttribute(R$attr.actionBarSize, typedValue, true)) {
            return TypedValue.complexToDimensionPixelSize(typedValue.data, getResources().getDisplayMetrics());
        }
        return 0;
    }

    /* renamed from: c */
    public View m14289c() {
        if (this.f8196g == null) {
            this.f8196g = m14301a(this.f8193d, 2);
            this.f8197h = (LoadingView) this.f8196g.findViewById(R$id.iv_loading);
        }
        m14288c(this.f8196g);
        LoadingView loadingView = this.f8197h;
        if (loadingView != null) {
            loadingView.m14360b();
        }
        return this.f8196g;
    }

    /* renamed from: d */
    public View m14287d() {
        if (this.f8195f == null) {
            this.f8195f = m14301a(this.f8192c, 1);
            View findViewById = this.f8195f.findViewById(R$id.tv_btn_reload);
            if (findViewById != null) {
                findViewById.setOnClickListener(new View$OnClickListenerC2850a(findViewById));
            } else {
                this.f8195f.setOnClickListener(new View$OnClickListenerC2852b());
            }
        }
        LoadingView loadingView = this.f8197h;
        if (loadingView != null) {
            loadingView.m14359c();
        }
        m14288c(this.f8195f);
        return this.f8195f;
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
    }

    public LayoutInflater getInflater() {
        return this.f8198i;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public void setAnimatorProvider(AnimatorProvider jVar) {
        this.f8202m = jVar;
        m14291b(this.f8194e);
        m14291b(this.f8196g);
        m14291b(this.f8195f);
    }

    public void setEmptyResource(@LayoutRes int i) {
        this.f8191b = i;
    }

    public void setInflater(LayoutInflater layoutInflater) {
        this.f8198i = layoutInflater;
    }

    public void setLoadingResource(@LayoutRes int i) {
        this.f8193d = i;
    }

    public void setOnInflateListener(AbstractC2855d dVar) {
        this.f8200k = dVar;
    }

    public void setOnRetryClickListener(AbstractC2856e eVar) {
        this.f8199j = eVar;
    }

    public void setRetryResource(@LayoutRes int i) {
        this.f8192c = i;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        m14297a(this.f8194e, i);
        m14297a(this.f8195f, i);
        m14297a(this.f8196g, i);
    }

    public StateView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public static StateView m14300a(@NonNull Activity activity) {
        return m14299a(activity, false);
    }

    /* renamed from: b */
    public void m14292b() {
        LoadingView loadingView = this.f8197h;
        if (loadingView != null) {
            loadingView.m14359c();
        }
        setVisibility(8);
    }

    public StateView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f8202m = null;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.StateView);
        this.f8191b = obtainStyledAttributes.getResourceId(R$styleable.StateView_emptyResource, 0);
        this.f8192c = obtainStyledAttributes.getResourceId(R$styleable.StateView_retryResource, 0);
        this.f8193d = obtainStyledAttributes.getResourceId(R$styleable.StateView_loadingResource, 0);
        obtainStyledAttributes.recycle();
        if (this.f8191b == 0) {
            this.f8191b = R$layout.fq_base_empty;
        }
        if (this.f8192c == 0) {
            this.f8192c = R$layout.fq_base_retry;
        }
        if (this.f8193d == 0) {
            this.f8193d = R$layout.fq_base_loading;
        }
        if (attributeSet == null) {
            this.f8201l = new RelativeLayout.LayoutParams(-1, -1);
        } else {
            this.f8201l = new RelativeLayout.LayoutParams(context, attributeSet);
        }
        setVisibility(8);
        setWillNotDraw(true);
    }

    /* renamed from: a */
    public static StateView m14299a(@NonNull Activity activity, boolean z) {
        return m14294a((ViewGroup) activity.getWindow().getDecorView().findViewById(16908290), z);
    }

    /* renamed from: a */
    public static StateView m14295a(@NonNull ViewGroup viewGroup) {
        return m14294a(viewGroup, false);
    }

    /* renamed from: b */
    public final void m14291b(View view) {
        if (view != null) {
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
            view.setAlpha(1.0f);
            view.setRotation(0.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
    }

    /* renamed from: a */
    public static StateView m14294a(@NonNull ViewGroup viewGroup, boolean z) {
        boolean z2 = viewGroup instanceof LinearLayout;
        int i = 0;
        if (z2 || (viewGroup instanceof ScrollView) || (viewGroup instanceof AdapterView) || (((viewGroup instanceof ScrollingView) && (viewGroup instanceof NestedScrollingChild)) || ((viewGroup instanceof NestedScrollingParent) && (viewGroup instanceof NestedScrollingChild)))) {
            ViewParent parent = viewGroup.getParent();
            if (parent == null) {
                FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
                frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                if (z2) {
                    LinearLayout linearLayout = new LinearLayout(viewGroup.getContext());
                    linearLayout.setLayoutParams(viewGroup.getLayoutParams());
                    linearLayout.setOrientation(((LinearLayout) viewGroup).getOrientation());
                    int childCount = viewGroup.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = viewGroup.getChildAt(0);
                        viewGroup.removeView(childAt);
                        linearLayout.addView(childAt);
                    }
                    frameLayout.addView(linearLayout);
                } else if ((viewGroup instanceof ScrollView) || (viewGroup instanceof ScrollingView)) {
                    if (viewGroup.getChildCount() == 1) {
                        View childAt2 = viewGroup.getChildAt(0);
                        viewGroup.removeView(childAt2);
                        frameLayout.addView(childAt2);
                        DisplayMetrics displayMetrics = new DisplayMetrics();
                        ((WindowManager) viewGroup.getContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
                        i = displayMetrics.heightPixels;
                    } else {
                        throw new IllegalStateException("the ScrollView does not have one direct child");
                    }
                } else if (!(viewGroup instanceof NestedScrollingParent) || !(viewGroup instanceof NestedScrollingChild)) {
                    throw new IllegalStateException("the view does not have parent, view = " + viewGroup.toString());
                } else if (viewGroup.getChildCount() == 2) {
                    View childAt3 = viewGroup.getChildAt(1);
                    viewGroup.removeView(childAt3);
                    frameLayout.addView(childAt3);
                } else if (viewGroup.getChildCount() > 2) {
                    throw new IllegalStateException("the view is not refresh layout? view = " + viewGroup.toString());
                }
                viewGroup.addView(frameLayout);
                viewGroup = frameLayout;
            } else {
                FrameLayout frameLayout2 = new FrameLayout(viewGroup.getContext());
                frameLayout2.setLayoutParams(viewGroup.getLayoutParams());
                viewGroup.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup2 = (ViewGroup) parent;
                    viewGroup2.removeView(viewGroup);
                    viewGroup2.addView(frameLayout2);
                }
                frameLayout2.addView(viewGroup);
                viewGroup = frameLayout2;
            }
        }
        StateView stateView = new StateView(viewGroup.getContext());
        if (i > 0) {
            if (z) {
                i -= stateView.getActionBarHeight();
            }
            viewGroup.addView(stateView, new ViewGroup.LayoutParams(-1, i));
        } else {
            viewGroup.addView(stateView);
        }
        if (z) {
            stateView.m14302a();
        }
        stateView.getLayoutParams().width = -1;
        stateView.getLayoutParams().height = -1;
        return stateView;
    }

    /* renamed from: c */
    public final void m14288c(View view) {
        m14297a(view, 0);
        m14298a(view);
    }

    /* renamed from: d */
    public final void m14286d(View view) {
        int i = 0;
        boolean z = view.getVisibility() == 8;
        AnimatorProvider jVar = this.f8202m;
        Animator b = z ? jVar.m2725b(view) : jVar.m2726a(view);
        if (b == null) {
            if (!z) {
                i = 8;
            }
            view.setVisibility(i);
            return;
        }
        b.addListener(new C2854c(this, z, view));
        b.start();
    }

    /* renamed from: a */
    public static StateView m14296a(@NonNull View view, boolean z) {
        if (view instanceof ViewGroup) {
            return m14294a((ViewGroup) view, z);
        }
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            return m14294a((ViewGroup) parent, z);
        }
        throw new ClassCastException("view or view.getParent() must be ViewGroup");
    }

    /* renamed from: a */
    public final void m14297a(View view, int i) {
        if (view != null && i != view.getVisibility()) {
            if (this.f8202m != null) {
                m14286d(view);
            } else {
                view.setVisibility(i);
            }
        }
    }

    /* renamed from: a */
    public final void m14298a(View view) {
        View view2 = this.f8194e;
        if (view2 == view) {
            m14297a(this.f8196g, 8);
            m14297a(this.f8195f, 8);
        } else if (this.f8196g == view) {
            m14297a(view2, 8);
            m14297a(this.f8195f, 8);
        } else {
            m14297a(view2, 8);
            m14297a(this.f8196g, 8);
        }
    }

    /* renamed from: a */
    public final View m14301a(@LayoutRes int i, int i2) {
        ViewParent parent = getParent();
        if (!(parent instanceof ViewGroup)) {
            throw new IllegalStateException("StateView must have a non-null ViewGroup viewParent");
        } else if (i != 0) {
            ViewGroup viewGroup = (ViewGroup) parent;
            LayoutInflater layoutInflater = this.f8198i;
            if (layoutInflater == null) {
                layoutInflater = LayoutInflater.from(getContext());
            }
            View inflate = layoutInflater.inflate(i, viewGroup, false);
            int indexOfChild = viewGroup.indexOfChild(this);
            inflate.setClickable(true);
            inflate.setVisibility(8);
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams == null) {
                viewGroup.addView(inflate, indexOfChild);
            } else if (viewGroup instanceof RelativeLayout) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                this.f8201l.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                viewGroup.addView(inflate, indexOfChild, this.f8201l);
            } else {
                viewGroup.addView(inflate, indexOfChild, layoutParams);
            }
            if (!(this.f8196g == null || this.f8195f == null || this.f8194e == null)) {
                viewGroup.removeViewInLayout(this);
            }
            AbstractC2855d dVar = this.f8200k;
            if (dVar != null) {
                dVar.m14284a(i2, inflate);
            }
            return inflate;
        } else {
            throw new IllegalArgumentException("StateView must have a valid layoutResource");
        }
    }

    /* renamed from: a */
    public final void m14302a() {
        ((ViewGroup.MarginLayoutParams) getLayoutParams()).topMargin = getActionBarHeight();
    }
}
