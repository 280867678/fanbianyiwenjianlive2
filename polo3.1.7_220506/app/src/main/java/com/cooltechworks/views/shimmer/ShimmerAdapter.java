package com.cooltechworks.views.shimmer;

import android.graphics.drawable.Drawable;
import android.support.p004v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public class ShimmerAdapter extends RecyclerView.Adapter<ShimmerViewHolder> {

    /* renamed from: a */
    public int f1952a;

    /* renamed from: b */
    public int f1953b;

    /* renamed from: c */
    public int f1954c;

    /* renamed from: d */
    public int f1955d;

    /* renamed from: e */
    public int f1956e;

    /* renamed from: f */
    public boolean f1957f;

    /* renamed from: g */
    public Drawable f1958g;

    /* renamed from: a */
    public void onBindViewHolder(ShimmerViewHolder shimmerViewHolder, int i) {
        shimmerViewHolder.m19943a();
    }

    /* renamed from: b */
    public void m19953b(int i) {
        this.f1952a = i;
    }

    /* renamed from: c */
    public void m19952c(int i) {
        this.f1954c = i;
    }

    /* renamed from: d */
    public void m19951d(int i) {
        this.f1955d = i;
    }

    /* renamed from: e */
    public void m19950e(int i) {
        this.f1956e = i;
    }

    @Override // android.support.p004v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f1952a;
    }

    /* renamed from: a */
    public void m19956a(Drawable drawable) {
        this.f1958g = drawable;
    }

    @Override // android.support.p004v7.widget.RecyclerView.Adapter
    public ShimmerViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        ShimmerViewHolder shimmerViewHolder = new ShimmerViewHolder(LayoutInflater.from(viewGroup.getContext()), viewGroup, this.f1953b);
        shimmerViewHolder.m19937c(this.f1955d);
        shimmerViewHolder.m19942a(this.f1954c);
        shimmerViewHolder.m19938b(this.f1958g);
        shimmerViewHolder.m19939b(this.f1956e);
        shimmerViewHolder.m19940a(this.f1957f);
        return shimmerViewHolder;
    }

    /* renamed from: a */
    public void m19957a(int i) {
        this.f1953b = i;
    }

    /* renamed from: a */
    public void m19954a(boolean z) {
        this.f1957f = z;
    }
}
