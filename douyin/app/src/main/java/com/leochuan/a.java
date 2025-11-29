package com.leochuan;

import android.os.Handler;
import android.os.Looper;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: AutoPlaySnapHelper.java */
/* loaded from: classes2.dex */
class a extends c {
    static final int j = 2000;
    static final int k = 1;
    static final int l = 2;
    private Handler e = new Handler(Looper.getMainLooper());
    private int f;
    private Runnable g;
    private boolean h;
    private int i;

    /* compiled from: AutoPlaySnapHelper.java */
    /* renamed from: com.leochuan.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class RunnableC0257a implements Runnable {
        final /* synthetic */ RecyclerView.m o0;

        RunnableC0257a(RecyclerView.m mVar) {
            this.o0 = mVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            int g = ((ViewPagerLayoutManager) this.o0).g() * (((ViewPagerLayoutManager) this.o0).getReverseLayout() ? -1 : 1);
            a aVar = a.this;
            f.a(aVar.f7795a, (ViewPagerLayoutManager) this.o0, aVar.i == 2 ? g + 1 : g - 1);
            a.this.e.postDelayed(a.this.g, a.this.f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(int i, int i2) {
        d(i);
        c(i2);
        this.f = i;
        this.i = i2;
    }

    @Override // com.leochuan.c
    public void attachToRecyclerView(@Nullable RecyclerView recyclerView) throws IllegalStateException {
        RecyclerView recyclerView2 = this.f7795a;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                destroyCallbacks();
            }
            this.f7795a = recyclerView;
            RecyclerView recyclerView3 = this.f7795a;
            if (recyclerView3 != null) {
                RecyclerView.m layoutManager = recyclerView3.getLayoutManager();
                if (layoutManager instanceof ViewPagerLayoutManager) {
                    setupCallbacks();
                    this.f7796b = new Scroller(this.f7795a.getContext(), new DecelerateInterpolator());
                    ViewPagerLayoutManager viewPagerLayoutManager = (ViewPagerLayoutManager) layoutManager;
                    a(viewPagerLayoutManager, viewPagerLayoutManager.o);
                    viewPagerLayoutManager.c(true);
                    this.g = new RunnableC0257a(layoutManager);
                    this.e.postDelayed(this.g, this.f);
                    this.h = true;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.leochuan.c
    public void destroyCallbacks() {
        super.destroyCallbacks();
        if (this.h) {
            this.e.removeCallbacks(this.g);
            this.h = false;
        }
    }

    private void c(int i) {
        if (i != 1 && i != 2) {
            throw new IllegalArgumentException("direction should be one of left or right");
        }
    }

    private void d(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("time interval should greater than 0");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        if (this.h) {
            this.e.removeCallbacks(this.g);
            this.h = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        if (!this.h) {
            this.e.postDelayed(this.g, this.f);
            this.h = true;
        }
    }

    void a(int i) {
        c(i);
        this.i = i;
    }

    void b(int i) {
        d(i);
        this.f = i;
    }
}
