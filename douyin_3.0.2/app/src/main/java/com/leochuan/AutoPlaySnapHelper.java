package com.leochuan;

import android.os.Handler;
import android.os.Looper;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.leochuan.a */
/* loaded from: classes.dex */
class AutoPlaySnapHelper extends CenterSnapHelper {

    /* renamed from: a */
    static final int f24819a = 2000;

    /* renamed from: b */
    static final int f24820b = 1;

    /* renamed from: c */
    static final int f24821c = 2;

    /* renamed from: f */
    private Handler f24822f = new Handler(Looper.getMainLooper());

    /* renamed from: g */
    private int f24823g;

    /* renamed from: h */
    private Runnable f24824h;

    /* renamed from: i */
    private boolean f24825i;

    /* renamed from: j */
    private int f24826j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoPlaySnapHelper(int i, int i2) {
        m11832d(i);
        m11834c(i2);
        this.f24823g = i;
        this.f24826j = i2;
    }

    @Override // com.leochuan.CenterSnapHelper
    /* renamed from: a */
    public void mo11829a(@Nullable RecyclerView recyclerView) throws IllegalStateException {
        if (this.f24837d != recyclerView) {
            if (this.f24837d != null) {
                mo11830a();
            }
            this.f24837d = recyclerView;
            if (this.f24837d != null) {
                final RecyclerView.AbstractC0811g layoutManager = this.f24837d.getLayoutManager();
                if (layoutManager instanceof ViewPagerLayoutManager) {
                    m11825d();
                    this.f24838e = new Scroller(this.f24837d.getContext(), new DecelerateInterpolator());
                    ViewPagerLayoutManager viewPagerLayoutManager = (ViewPagerLayoutManager) layoutManager;
                    m11828a(viewPagerLayoutManager, viewPagerLayoutManager.f24800O);
                    viewPagerLayoutManager.m11855j(true);
                    this.f24824h = new Runnable() { // from class: com.leochuan.a.1
                        @Override // java.lang.Runnable
                        public void run() {
                            int ar = ((ViewPagerLayoutManager) layoutManager).m11884ar() * (((ViewPagerLayoutManager) layoutManager).mo11852l() ? -1 : 1);
                            ScrollHelper.m11803a(AutoPlaySnapHelper.this.f24837d, (ViewPagerLayoutManager) layoutManager, AutoPlaySnapHelper.this.f24826j == 2 ? ar + 1 : ar - 1);
                            AutoPlaySnapHelper.this.f24822f.postDelayed(AutoPlaySnapHelper.this.f24824h, AutoPlaySnapHelper.this.f24823g);
                        }
                    };
                    this.f24822f.postDelayed(this.f24824h, this.f24823g);
                    this.f24825i = true;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.leochuan.CenterSnapHelper
    /* renamed from: a */
    public void mo11830a() {
        super.mo11830a();
        if (this.f24825i) {
            this.f24822f.removeCallbacks(this.f24824h);
            this.f24825i = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m11838b() {
        if (this.f24825i) {
            this.f24822f.removeCallbacks(this.f24824h);
            this.f24825i = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m11835c() {
        if (!this.f24825i) {
            this.f24822f.postDelayed(this.f24824h, this.f24823g);
            this.f24825i = true;
        }
    }

    /* renamed from: a */
    void m11840a(int i) {
        m11832d(i);
        this.f24823g = i;
    }

    /* renamed from: b */
    void m11837b(int i) {
        m11834c(i);
        this.f24826j = i;
    }

    /* renamed from: c */
    private void m11834c(int i) {
        if (i != 1 && i != 2) {
            throw new IllegalArgumentException("direction should be one of left or right");
        }
    }

    /* renamed from: d */
    private void m11832d(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("time interval should greater than 0");
        }
    }
}
