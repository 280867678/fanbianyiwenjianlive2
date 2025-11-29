package com.cooltechworks.views.shimmer;

import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import io.supercharge.shimmerlayout.ShimmerLayout;

/* loaded from: classes.dex */
public class ShimmerViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public ShimmerLayout f1225a = (ShimmerLayout) this.itemView;

    public ShimmerViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup, int i2) {
        super(layoutInflater.inflate(R$layout.viewholder_shimmer, viewGroup, false));
        layoutInflater.inflate(i2, (ViewGroup) this.f1225a, true);
    }

    public void a(int i2) {
        this.f1225a.setShimmerAngle(i2);
    }

    public void b(Drawable drawable) {
        if (drawable != null) {
            a(drawable);
        }
    }

    public void c(int i2) {
        this.f1225a.setShimmerColor(i2);
    }

    public void a(boolean z) {
        this.f1225a.setAnimationReversed(z);
    }

    public void b(int i2) {
        this.f1225a.setShimmerAnimationDuration(i2);
    }

    public void a() {
        this.f1225a.g();
    }

    public final void a(Drawable drawable) {
        if (Build.VERSION.SDK_INT > 16) {
            this.f1225a.setBackground(drawable);
        } else {
            this.f1225a.setBackgroundDrawable(drawable);
        }
    }
}
