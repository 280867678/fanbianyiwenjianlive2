package p063c.p104h.p105a;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import io.supercharge.shimmerlayout.ShimmerLayout;

/* renamed from: c.h.a.f */
/* loaded from: classes.dex */
public class C1556f extends RecyclerView.AbstractC0679h<RecyclerView.AbstractC0675d0> {

    /* renamed from: a */
    private int f7006a;

    /* renamed from: b */
    private int f7007b;

    /* renamed from: c */
    private int f7008c;

    /* renamed from: d */
    private boolean f7009d;

    /* renamed from: e */
    private int f7010e;

    /* renamed from: f */
    private int f7011f;

    /* renamed from: c.h.a.f$a */
    /* loaded from: classes.dex */
    class C1557a extends RecyclerView.AbstractC0675d0 {
        C1557a(View view) {
            super(view);
        }
    }

    /* renamed from: a */
    public void m21459a(int i) {
        this.f7006a = i;
    }

    /* renamed from: b */
    public void m21458b(int i) {
        this.f7007b = i;
    }

    /* renamed from: c */
    public void m21457c(int i) {
        this.f7011f = i;
    }

    /* renamed from: d */
    public void m21456d(int i) {
        this.f7008c = i;
    }

    /* renamed from: e */
    public void m21455e(int i) {
        this.f7010e = i;
    }

    /* renamed from: f */
    public void m21454f(boolean z) {
        this.f7009d = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public int getItemCount() {
        return this.f7006a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public void onBindViewHolder(RecyclerView.AbstractC0675d0 abstractC0675d0, int i) {
        if (this.f7009d) {
            ShimmerLayout shimmerLayout = (ShimmerLayout) abstractC0675d0.itemView;
            shimmerLayout.setShimmerAnimationDuration(this.f7010e);
            shimmerLayout.setShimmerAngle(this.f7011f);
            shimmerLayout.setShimmerColor(this.f7008c);
            shimmerLayout.m502n();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    /* renamed from: onCreateViewHolder */
    public RecyclerView.AbstractC0675d0 mo27673onCreateViewHolder(ViewGroup viewGroup, int i) {
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        return this.f7009d ? new C1554d(from, viewGroup, this.f7007b) : new C1557a(from.inflate(this.f7007b, viewGroup, false));
    }
}
