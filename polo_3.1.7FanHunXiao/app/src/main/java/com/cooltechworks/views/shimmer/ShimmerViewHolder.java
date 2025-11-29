package com.cooltechworks.views.shimmer;

import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.p004v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import io.supercharge.shimmerlayout.ShimmerLayout;

/* loaded from: classes.dex */
public class ShimmerViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: a */
    public ShimmerLayout f1971a = (ShimmerLayout) this.itemView;

    public ShimmerViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        super(layoutInflater.inflate(R$layout.viewholder_shimmer, viewGroup, false));
        layoutInflater.inflate(i, (ViewGroup) this.f1971a, true);
    }

    /* renamed from: a */
    public void m19942a(int i) {
        this.f1971a.setShimmerAngle(i);
    }

    /* renamed from: b */
    public void m19938b(Drawable drawable) {
        if (drawable != null) {
            m19941a(drawable);
        }
    }

    /* renamed from: c */
    public void m19937c(int i) {
        this.f1971a.setShimmerColor(i);
    }

    /* renamed from: a */
    public void m19940a(boolean z) {
        this.f1971a.setAnimationReversed(z);
    }

    /* renamed from: b */
    public void m19939b(int i) {
        this.f1971a.setShimmerAnimationDuration(i);
    }

    /* renamed from: a */
    public void m19943a() {
        this.f1971a.m84g();
    }

    /* renamed from: a */
    public final void m19941a(Drawable drawable) {
        if (Build.VERSION.SDK_INT > 16) {
            this.f1971a.setBackground(drawable);
        } else {
            this.f1971a.setBackgroundDrawable(drawable);
        }
    }
}
