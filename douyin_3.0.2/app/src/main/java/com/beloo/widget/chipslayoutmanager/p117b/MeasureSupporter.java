package com.beloo.widget.chipslayoutmanager.p117b;

import androidx.annotation.CallSuper;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.v */
/* loaded from: classes.dex */
public class MeasureSupporter extends RecyclerView.AbstractC0807c implements IMeasureSupporter {

    /* renamed from: a */
    private RecyclerView.AbstractC0811g f10330a;

    /* renamed from: b */
    private boolean f10331b;

    /* renamed from: c */
    private int f10332c;

    /* renamed from: d */
    private int f10333d;

    /* renamed from: e */
    private boolean f10334e;

    /* renamed from: f */
    private Integer f10335f = null;

    /* renamed from: g */
    private int f10336g = 0;

    /* renamed from: h */
    private Integer f10337h = null;

    /* renamed from: i */
    private int f10338i = 0;

    public MeasureSupporter(RecyclerView.AbstractC0811g gVar) {
        this.f10330a = gVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IMeasureSupporter
    /* renamed from: d_ */
    public void mo28236d_() {
        this.f10336g = this.f10330a.m32822J();
        this.f10338i = this.f10330a.m32821K();
    }

    /* renamed from: e */
    boolean m28235e() {
        return this.f10331b;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IMeasureSupporter
    /* renamed from: b */
    public int mo28241b() {
        return this.f10332c;
    }

    /* renamed from: a */
    private void m28247a(int i) {
        this.f10332c = i;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IMeasureSupporter
    /* renamed from: c */
    public int mo28239c() {
        return this.f10333d;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IMeasureSupporter
    /* renamed from: d */
    public boolean mo28237d() {
        return this.f10334e;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IMeasureSupporter
    /* renamed from: a */
    public void mo28242a(boolean z) {
        this.f10334e = z;
    }

    /* renamed from: b */
    private void m28240b(int i) {
        this.f10333d = i;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IMeasureSupporter
    @CallSuper
    /* renamed from: a */
    public void mo28246a(int i, int i2) {
        if (m28235e()) {
            m28247a(Math.max(i, this.f10335f.intValue()));
            m28240b(Math.max(i2, this.f10337h.intValue()));
            return;
        }
        m28247a(i);
        m28240b(i2);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.IMeasureSupporter
    /* renamed from: a */
    public void mo28245a(final RecyclerView recyclerView) {
        this.f10330a.m32774a(new Runnable() { // from class: com.beloo.widget.chipslayoutmanager.b.v.1
            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: a */
            public void m28234a() {
                MeasureSupporter.this.f10331b = false;
                MeasureSupporter.this.f10330a.m32717y();
            }

            @Override // java.lang.Runnable
            public void run() {
                if (recyclerView.getItemAnimator() != null) {
                    recyclerView.getItemAnimator().m32874a(new RecyclerView.ItemAnimator.AbstractC0801a() { // from class: com.beloo.widget.chipslayoutmanager.b.v.1.1
                        @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator.AbstractC0801a
                        /* renamed from: a */
                        public void mo28232a() {
                            m28234a();
                        }
                    });
                } else {
                    m28234a();
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0807c
    @CallSuper
    /* renamed from: c */
    public void mo28238c(int i, int i2) {
        super.mo28238c(i, i2);
        this.f10331b = true;
        this.f10335f = Integer.valueOf(this.f10336g);
        this.f10337h = Integer.valueOf(this.f10338i);
    }
}
