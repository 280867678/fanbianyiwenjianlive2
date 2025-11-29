package com.cooltechworks.views.shimmer;

import android.graphics.drawable.Drawable;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public class ShimmerAdapter extends RecyclerView.Adapter<ShimmerViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public int f1206a;

    /* renamed from: b  reason: collision with root package name */
    public int f1207b;

    /* renamed from: c  reason: collision with root package name */
    public int f1208c;

    /* renamed from: d  reason: collision with root package name */
    public int f1209d;

    /* renamed from: e  reason: collision with root package name */
    public int f1210e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f1211f;

    /* renamed from: g  reason: collision with root package name */
    public Drawable f1212g;

    /* renamed from: a */
    public void onBindViewHolder(ShimmerViewHolder shimmerViewHolder, int i2) {
        shimmerViewHolder.a();
    }

    public void b(int i2) {
        this.f1206a = i2;
    }

    public void c(int i2) {
        this.f1208c = i2;
    }

    public void d(int i2) {
        this.f1209d = i2;
    }

    public void e(int i2) {
        this.f1210e = i2;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f1206a;
    }

    public void a(Drawable drawable) {
        this.f1212g = drawable;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public ShimmerViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
        ShimmerViewHolder shimmerViewHolder = new ShimmerViewHolder(LayoutInflater.from(viewGroup.getContext()), viewGroup, this.f1207b);
        shimmerViewHolder.c(this.f1209d);
        shimmerViewHolder.a(this.f1208c);
        shimmerViewHolder.b(this.f1212g);
        shimmerViewHolder.b(this.f1210e);
        shimmerViewHolder.a(this.f1211f);
        return shimmerViewHolder;
    }

    public void a(int i2) {
        this.f1207b = i2;
    }

    public void a(boolean z) {
        this.f1211f = z;
    }
}
