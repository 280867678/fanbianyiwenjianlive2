package com.beloo.widget.chipslayoutmanager.p124b;

import androidx.annotation.CallSuper;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.v */
/* loaded from: classes.dex */
public class MeasureSupporter extends RecyclerView.AbstractC0934b implements IMeasureSupporter {

    /* renamed from: a */
    private RecyclerView.AbstractC0938f f11860a;

    /* renamed from: b */
    private boolean f11861b;

    /* renamed from: c */
    private int f11862c;

    /* renamed from: d */
    private int f11863d;

    /* renamed from: e */
    private boolean f11864e;

    /* renamed from: f */
    private Integer f11865f = null;

    /* renamed from: g */
    private int f11866g = 0;

    /* renamed from: h */
    private Integer f11867h = null;

    /* renamed from: i */
    private int f11868i = 0;

    public MeasureSupporter(RecyclerView.AbstractC0938f fVar) {
        this.f11860a = fVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IMeasureSupporter
    /* renamed from: a */
    public void mo32095a() {
        this.f11866g = this.f11860a.getWidth();
        this.f11868i = this.f11860a.getHeight();
    }

    /* renamed from: e */
    boolean m32084e() {
        return this.f11861b;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IMeasureSupporter
    /* renamed from: b */
    public int mo32088b() {
        return this.f11862c;
    }

    /* renamed from: a */
    private void m32094a(int i) {
        this.f11862c = i;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IMeasureSupporter
    /* renamed from: c */
    public int mo32086c() {
        return this.f11863d;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IMeasureSupporter
    /* renamed from: d */
    public boolean mo32085d() {
        return this.f11864e;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IMeasureSupporter
    /* renamed from: a */
    public void mo32089a(boolean z) {
        this.f11864e = z;
    }

    /* renamed from: b */
    private void m32087b(int i) {
        this.f11863d = i;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IMeasureSupporter
    @CallSuper
    /* renamed from: a */
    public void mo32093a(int i, int i2) {
        if (m32084e()) {
            m32094a(Math.max(i, this.f11865f.intValue()));
            m32087b(Math.max(i2, this.f11867h.intValue()));
            return;
        }
        m32094a(i);
        m32087b(i2);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.IMeasureSupporter
    /* renamed from: a */
    public void mo32092a(final RecyclerView recyclerView) {
        this.f11860a.postOnAnimation(new Runnable() { // from class: com.beloo.widget.chipslayoutmanager.b.v.1
            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: a */
            public void m32083a() {
                MeasureSupporter.this.f11861b = false;
                MeasureSupporter.this.f11860a.requestLayout();
            }

            @Override // java.lang.Runnable
            public void run() {
                if (recyclerView.getItemAnimator() != null) {
                    recyclerView.getItemAnimator().m36753a(new RecyclerView.ItemAnimator.AbstractC0929a() { // from class: com.beloo.widget.chipslayoutmanager.b.v.1.1
                        @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator.AbstractC0929a
                        /* renamed from: a */
                        public void mo32081a() {
                            m32083a();
                        }
                    });
                } else {
                    m32083a();
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0934b
    @CallSuper
    public void onItemRangeRemoved(int i, int i2) {
        super.onItemRangeRemoved(i, i2);
        this.f11861b = true;
        this.f11865f = Integer.valueOf(this.f11866g);
        this.f11867h = Integer.valueOf(this.f11868i);
    }
}
