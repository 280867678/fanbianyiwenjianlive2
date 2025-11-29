package com.beloo.widget.chipslayoutmanager.p;

import androidx.annotation.CallSuper;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: MeasureSupporter.java */
/* loaded from: classes.dex */
public class v extends RecyclerView.i implements k {

    /* renamed from: a  reason: collision with root package name */
    private RecyclerView.m f3326a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f3327b;

    /* renamed from: c  reason: collision with root package name */
    private int f3328c;

    /* renamed from: d  reason: collision with root package name */
    private int f3329d;
    private boolean e;
    private Integer f = null;
    private int g = 0;
    private Integer h = null;
    private int i = 0;

    /* compiled from: MeasureSupporter.java */
    /* loaded from: classes.dex */
    class a implements Runnable {
        final /* synthetic */ RecyclerView o0;

        /* compiled from: MeasureSupporter.java */
        /* renamed from: com.beloo.widget.chipslayoutmanager.p.v$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0123a implements RecyclerView.ItemAnimator.a {
            C0123a() {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator.a
            public void a() {
                a.this.a();
            }
        }

        a(RecyclerView recyclerView) {
            this.o0 = recyclerView;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.o0.getItemAnimator() != null) {
                this.o0.getItemAnimator().a(new C0123a());
            } else {
                a();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            v.this.f3327b = false;
            v.this.f3326a.requestLayout();
        }
    }

    public v(RecyclerView.m mVar) {
        this.f3326a = mVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.k
    public void b() {
        this.g = this.f3326a.getWidth();
        this.i = this.f3326a.getHeight();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.k
    public boolean c() {
        return this.e;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.k
    public int d() {
        return this.f3328c;
    }

    boolean e() {
        return this.f3327b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    @CallSuper
    public void onItemRangeRemoved(int i, int i2) {
        super.onItemRangeRemoved(i, i2);
        this.f3327b = true;
        this.f = Integer.valueOf(this.g);
        this.h = Integer.valueOf(this.i);
    }

    private void b(int i) {
        this.f3328c = i;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.k
    public int a() {
        return this.f3329d;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.k
    public void a(boolean z) {
        this.e = z;
    }

    private void a(int i) {
        this.f3329d = i;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.k
    @CallSuper
    public void a(int i, int i2) {
        if (e()) {
            b(Math.max(i, this.f.intValue()));
            a(Math.max(i2, this.h.intValue()));
            return;
        }
        b(i);
        a(i2);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.k
    public void a(RecyclerView recyclerView) {
        this.f3326a.postOnAnimation(new a(recyclerView));
    }
}
