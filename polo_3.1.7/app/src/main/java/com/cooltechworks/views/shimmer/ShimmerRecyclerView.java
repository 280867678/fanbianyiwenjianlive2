package com.cooltechworks.views.shimmer;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.annotation.Nullable;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;

/* loaded from: classes.dex */
public class ShimmerRecyclerView extends RecyclerView {

    /* renamed from: b  reason: collision with root package name */
    public RecyclerView.Adapter f1213b;

    /* renamed from: c  reason: collision with root package name */
    public ShimmerAdapter f1214c;

    /* renamed from: d  reason: collision with root package name */
    public RecyclerView.LayoutManager f1215d;

    /* renamed from: e  reason: collision with root package name */
    public RecyclerView.LayoutManager f1216e;

    /* renamed from: f  reason: collision with root package name */
    public LayoutMangerType f1217f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f1218g;

    /* renamed from: h  reason: collision with root package name */
    public int f1219h;

    /* renamed from: i  reason: collision with root package name */
    public int f1220i;

    /* loaded from: classes.dex */
    public enum LayoutMangerType {
        LINEAR_VERTICAL,
        LINEAR_HORIZONTAL,
        GRID
    }

    /* loaded from: classes.dex */
    public class a extends LinearLayoutManager {
        public a(Context context) {
            super(context);
        }

        @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
        public boolean canScrollVertically() {
            return ShimmerRecyclerView.this.f1218g;
        }
    }

    /* loaded from: classes.dex */
    public class b extends LinearLayoutManager {
        public b(Context context, int i2, boolean z) {
            super(context, i2, z);
        }

        @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
        public boolean canScrollHorizontally() {
            return ShimmerRecyclerView.this.f1218g;
        }
    }

    /* loaded from: classes.dex */
    public class c extends GridLayoutManager {
        public c(Context context, int i2) {
            super(context, i2);
        }

        @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
        public boolean canScrollVertically() {
            return ShimmerRecyclerView.this.f1218g;
        }
    }

    /* loaded from: classes.dex */
    public static /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f1224a = new int[LayoutMangerType.values().length];

        static {
            try {
                f1224a[LayoutMangerType.LINEAR_VERTICAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1224a[LayoutMangerType.LINEAR_HORIZONTAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1224a[LayoutMangerType.GRID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public ShimmerRecyclerView(Context context) {
        super(context);
        a(context, null);
    }

    public final void b() {
        int i2 = d.f1224a[this.f1217f.ordinal()];
        if (i2 == 1) {
            this.f1215d = new a(getContext());
        } else if (i2 == 2) {
            this.f1215d = new b(getContext(), 0, false);
        } else if (i2 == 3) {
            this.f1215d = new c(getContext(), this.f1220i);
        }
    }

    public void c() {
        this.f1218g = false;
        if (this.f1215d == null) {
            b();
        }
        setLayoutManager(this.f1215d);
        setAdapter(this.f1214c);
    }

    public RecyclerView.Adapter getActualAdapter() {
        return this.f1213b;
    }

    public int getLayoutReference() {
        return this.f1219h;
    }

    @Override // android.support.v7.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter adapter) {
        if (adapter == null) {
            this.f1213b = null;
        } else if (adapter != this.f1214c) {
            this.f1213b = adapter;
        }
        super.setAdapter(adapter);
    }

    public void setDemoChildCount(int i2) {
        this.f1214c.b(i2);
    }

    public void setDemoLayoutManager(LayoutMangerType layoutMangerType) {
        this.f1217f = layoutMangerType;
    }

    public void setDemoLayoutReference(int i2) {
        this.f1219h = i2;
        this.f1214c.a(getLayoutReference());
    }

    public void setDemoShimmerDuration(int i2) {
        this.f1214c.e(i2);
    }

    public void setGridChildCount(int i2) {
        this.f1220i = i2;
    }

    @Override // android.support.v7.widget.RecyclerView
    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager == null) {
            this.f1216e = null;
        } else if (layoutManager != this.f1215d) {
            this.f1216e = layoutManager;
        }
        super.setLayoutManager(layoutManager);
    }

    /* JADX WARN: Finally extract failed */
    public final void a(Context context, AttributeSet attributeSet) {
        this.f1214c = new ShimmerAdapter();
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
            int color = obtainStyledAttributes.getColor(R$styleable.ShimmerRecyclerView_shimmer_demo_shimmer_color, a(R$color.default_shimmer_color));
            Drawable drawable = obtainStyledAttributes.getDrawable(R$styleable.ShimmerRecyclerView_shimmer_demo_view_holder_item_background);
            int integer3 = obtainStyledAttributes.getInteger(R$styleable.ShimmerRecyclerView_shimmer_demo_duration, 1500);
            boolean z = obtainStyledAttributes.getBoolean(R$styleable.ShimmerRecyclerView_shimmer_demo_reverse_animation, false);
            obtainStyledAttributes.recycle();
            this.f1214c.c(integer2);
            this.f1214c.d(color);
            this.f1214c.a(drawable);
            this.f1214c.e(integer3);
            this.f1214c.a(z);
            c();
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public ShimmerRecyclerView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet);
    }

    public ShimmerRecyclerView(Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a(context, attributeSet);
    }

    public void a() {
        this.f1218g = true;
        setLayoutManager(this.f1216e);
        setAdapter(this.f1213b);
    }

    public final int a(int i2) {
        if (Build.VERSION.SDK_INT >= 23) {
            return getContext().getColor(i2);
        }
        return getResources().getColor(i2);
    }
}
