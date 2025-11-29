package com.cooltechworks.views.shimmer;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.annotation.Nullable;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.util.AttributeSet;

/* loaded from: classes.dex */
public class ShimmerRecyclerView extends RecyclerView {

    /* renamed from: b */
    public RecyclerView.Adapter f1959b;

    /* renamed from: c */
    public ShimmerAdapter f1960c;

    /* renamed from: d */
    public RecyclerView.LayoutManager f1961d;

    /* renamed from: e */
    public RecyclerView.LayoutManager f1962e;

    /* renamed from: f */
    public LayoutMangerType f1963f;

    /* renamed from: g */
    public boolean f1964g;

    /* renamed from: h */
    public int f1965h;

    /* renamed from: i */
    public int f1966i;

    /* loaded from: classes.dex */
    public enum LayoutMangerType {
        LINEAR_VERTICAL,
        LINEAR_HORIZONTAL,
        GRID
    }

    /* renamed from: com.cooltechworks.views.shimmer.ShimmerRecyclerView$a */
    /* loaded from: classes.dex */
    public class C0924a extends LinearLayoutManager {
        public C0924a(Context context) {
            super(context);
        }

        @Override // android.support.p004v7.widget.LinearLayoutManager, android.support.p004v7.widget.RecyclerView.LayoutManager
        public boolean canScrollVertically() {
            return ShimmerRecyclerView.this.f1964g;
        }
    }

    /* renamed from: com.cooltechworks.views.shimmer.ShimmerRecyclerView$b */
    /* loaded from: classes.dex */
    public class C0925b extends LinearLayoutManager {
        public C0925b(Context context, int i, boolean z) {
            super(context, i, z);
        }

        @Override // android.support.p004v7.widget.LinearLayoutManager, android.support.p004v7.widget.RecyclerView.LayoutManager
        public boolean canScrollHorizontally() {
            return ShimmerRecyclerView.this.f1964g;
        }
    }

    /* renamed from: com.cooltechworks.views.shimmer.ShimmerRecyclerView$c */
    /* loaded from: classes.dex */
    public class C0926c extends GridLayoutManager {
        public C0926c(Context context, int i) {
            super(context, i);
        }

        @Override // android.support.p004v7.widget.LinearLayoutManager, android.support.p004v7.widget.RecyclerView.LayoutManager
        public boolean canScrollVertically() {
            return ShimmerRecyclerView.this.f1964g;
        }
    }

    /* renamed from: com.cooltechworks.views.shimmer.ShimmerRecyclerView$d */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C0927d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f1970a = new int[LayoutMangerType.values().length];

        static {
            try {
                f1970a[LayoutMangerType.LINEAR_VERTICAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1970a[LayoutMangerType.LINEAR_HORIZONTAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1970a[LayoutMangerType.GRID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public ShimmerRecyclerView(Context context) {
        super(context);
        m19947a(context, null);
    }

    /* renamed from: b */
    public final void m19945b() {
        int i = C0927d.f1970a[this.f1963f.ordinal()];
        if (i == 1) {
            this.f1961d = new C0924a(getContext());
        } else if (i == 2) {
            this.f1961d = new C0925b(getContext(), 0, false);
        } else if (i == 3) {
            this.f1961d = new C0926c(getContext(), this.f1966i);
        }
    }

    /* renamed from: c */
    public void m19944c() {
        this.f1964g = false;
        if (this.f1961d == null) {
            m19945b();
        }
        setLayoutManager(this.f1961d);
        setAdapter(this.f1960c);
    }

    public RecyclerView.Adapter getActualAdapter() {
        return this.f1959b;
    }

    public int getLayoutReference() {
        return this.f1965h;
    }

    @Override // android.support.p004v7.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter adapter) {
        if (adapter == null) {
            this.f1959b = null;
        } else if (adapter != this.f1960c) {
            this.f1959b = adapter;
        }
        super.setAdapter(adapter);
    }

    public void setDemoChildCount(int i) {
        this.f1960c.m19953b(i);
    }

    public void setDemoLayoutManager(LayoutMangerType layoutMangerType) {
        this.f1963f = layoutMangerType;
    }

    public void setDemoLayoutReference(int i) {
        this.f1965h = i;
        this.f1960c.m19957a(getLayoutReference());
    }

    public void setDemoShimmerDuration(int i) {
        this.f1960c.m19950e(i);
    }

    public void setGridChildCount(int i) {
        this.f1966i = i;
    }

    @Override // android.support.p004v7.widget.RecyclerView
    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager == null) {
            this.f1962e = null;
        } else if (layoutManager != this.f1961d) {
            this.f1962e = layoutManager;
        }
        super.setLayoutManager(layoutManager);
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public final void m19947a(Context context, AttributeSet attributeSet) {
        this.f1960c = new ShimmerAdapter();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ShimmerRecyclerView, 0, 0);
        try {
            setDemoLayoutReference(obtainStyledAttributes.getResourceId(R$styleable.ShimmerRecyclerView_shimmer_demo_layout, R$layout.layout_sample_view));
            setDemoChildCount(obtainStyledAttributes.getInteger(R$styleable.ShimmerRecyclerView_shimmer_demo_child_count, 10));
            setGridChildCount(obtainStyledAttributes.getInteger(R$styleable.ShimmerRecyclerView_shimmer_demo_grid_child_count, 2));
            int integer = obtainStyledAttributes.getInteger(R$styleable.ShimmerRecyclerView_shimmer_demo_layout_manager_type, 0);
            if (integer == 0) {
                setDemoLayoutManager(LayoutMangerType.LINEAR_VERTICAL);
            } else if (integer == 1) {
                setDemoLayoutManager(LayoutMangerType.LINEAR_HORIZONTAL);
            } else if (integer == 2) {
                setDemoLayoutManager(LayoutMangerType.GRID);
            } else {
                throw new IllegalArgumentException("This value for layout manager is not valid!");
            }
            int integer2 = obtainStyledAttributes.getInteger(R$styleable.ShimmerRecyclerView_shimmer_demo_angle, 0);
            int color = obtainStyledAttributes.getColor(R$styleable.ShimmerRecyclerView_shimmer_demo_shimmer_color, m19948a(R$color.default_shimmer_color));
            Drawable drawable = obtainStyledAttributes.getDrawable(R$styleable.ShimmerRecyclerView_shimmer_demo_view_holder_item_background);
            int integer3 = obtainStyledAttributes.getInteger(R$styleable.ShimmerRecyclerView_shimmer_demo_duration, 1500);
            boolean z = obtainStyledAttributes.getBoolean(R$styleable.ShimmerRecyclerView_shimmer_demo_reverse_animation, false);
            obtainStyledAttributes.recycle();
            this.f1960c.m19952c(integer2);
            this.f1960c.m19951d(color);
            this.f1960c.m19956a(drawable);
            this.f1960c.m19950e(integer3);
            this.f1960c.m19954a(z);
            m19944c();
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public ShimmerRecyclerView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m19947a(context, attributeSet);
    }

    public ShimmerRecyclerView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m19947a(context, attributeSet);
    }

    /* renamed from: a */
    public void m19949a() {
        this.f1964g = true;
        setLayoutManager(this.f1962e);
        setAdapter(this.f1959b);
    }

    /* renamed from: a */
    public final int m19948a(int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            return getContext().getColor(i);
        }
        return getResources().getColor(i);
    }
}
