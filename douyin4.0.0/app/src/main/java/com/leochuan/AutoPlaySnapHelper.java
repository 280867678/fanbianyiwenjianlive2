package com.leochuan;

import android.os.Handler;
import android.os.Looper;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.leochuan.a */
/* loaded from: classes2.dex */
class AutoPlaySnapHelper extends CenterSnapHelper {

    /* renamed from: a */
    static final int f27003a = 2000;

    /* renamed from: b */
    static final int f27004b = 1;

    /* renamed from: c */
    static final int f27005c = 2;

    /* renamed from: f */
    private Handler f27006f = new Handler(Looper.getMainLooper());

    /* renamed from: g */
    private int f27007g;

    /* renamed from: h */
    private Runnable f27008h;

    /* renamed from: i */
    private boolean f27009i;

    /* renamed from: j */
    private int f27010j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoPlaySnapHelper(int i, int i2) {
        m14233d(i);
        m14235c(i2);
        this.f27007g = i;
        this.f27010j = i2;
    }

    @Override // com.leochuan.CenterSnapHelper
    /* renamed from: a */
    public void mo14230a(@Nullable RecyclerView recyclerView) throws IllegalStateException {
        if (this.f27021d != recyclerView) {
            if (this.f27021d != null) {
                mo14231a();
            }
            this.f27021d = recyclerView;
            if (this.f27021d != null) {
                final RecyclerView.AbstractC0938f layoutManager = this.f27021d.getLayoutManager();
                if (layoutManager instanceof ViewPagerLayoutManager) {
                    m14226d();
                    this.f27022e = new Scroller(this.f27021d.getContext(), new DecelerateInterpolator());
                    ViewPagerLayoutManager viewPagerLayoutManager = (ViewPagerLayoutManager) layoutManager;
                    m14229a(viewPagerLayoutManager, viewPagerLayoutManager.f26993t);
                    viewPagerLayoutManager.m14270c(true);
                    this.f27008h = new Runnable() { // from class: com.leochuan.a.1
                        @Override // java.lang.Runnable
                        public void run() {
                            int s = ((ViewPagerLayoutManager) layoutManager).m14251s() * (((ViewPagerLayoutManager) layoutManager).getReverseLayout() ? -1 : 1);
                            ScrollHelper.m14205a(AutoPlaySnapHelper.this.f27021d, (ViewPagerLayoutManager) layoutManager, AutoPlaySnapHelper.this.f27010j == 2 ? s + 1 : s - 1);
                            AutoPlaySnapHelper.this.f27006f.postDelayed(AutoPlaySnapHelper.this.f27008h, AutoPlaySnapHelper.this.f27007g);
                        }
                    };
                    this.f27006f.postDelayed(this.f27008h, this.f27007g);
                    this.f27009i = true;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.leochuan.CenterSnapHelper
    /* renamed from: a */
    public void mo14231a() {
        super.mo14231a();
        if (this.f27009i) {
            this.f27006f.removeCallbacks(this.f27008h);
            this.f27009i = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m14239b() {
        if (this.f27009i) {
            this.f27006f.removeCallbacks(this.f27008h);
            this.f27009i = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m14236c() {
        if (!this.f27009i) {
            this.f27006f.postDelayed(this.f27008h, this.f27007g);
            this.f27009i = true;
        }
    }

    /* renamed from: a */
    void m14241a(int i) {
        m14233d(i);
        this.f27007g = i;
    }

    /* renamed from: b */
    void m14238b(int i) {
        m14235c(i);
        this.f27010j = i;
    }

    /* renamed from: c */
    private void m14235c(int i) {
        if (i != 1 && i != 2) {
            throw new IllegalArgumentException("direction should be one of left or right");
        }
    }

    /* renamed from: d */
    private void m14233d(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("time interval should greater than 0");
        }
    }
}
