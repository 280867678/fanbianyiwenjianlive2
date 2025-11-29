package com.one.cucumber.recycler;

import android.content.Context;
import android.content.res.Resources;
import android.support.annotation.AbstractC0203aa;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0220ap;
import android.support.annotation.AbstractC0239m;
import android.support.annotation.AbstractC0248v;
import android.support.p019v4.content.ContextCompat;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes4.dex */
public class RecyclerViewHolder extends RecyclerView.ViewHolder {
    public RecyclerViewHolder(View view) {
        super(view);
    }

    public RecyclerViewHolder(@AbstractC0208af ViewGroup viewGroup, @AbstractC0203aa int i, boolean z) {
        this(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, z));
    }

    public RecyclerViewHolder(@AbstractC0208af ViewGroup viewGroup, @AbstractC0203aa int i) {
        this(viewGroup, i, false);
    }

    /* renamed from: d */
    public final <T extends View> T m40604d(@AbstractC0248v int i) {
        return (T) this.itemView.findViewById(i);
    }

    /* renamed from: e */
    public String m40603e(@AbstractC0220ap int i) {
        return m40607a().getString(i);
    }

    /* renamed from: a */
    public String m40606a(@AbstractC0220ap int i, Object... objArr) {
        return m40607a().getString(i, objArr);
    }

    /* renamed from: f */
    public int m40602f(@AbstractC0239m int i) {
        return ContextCompat.getColor(this.itemView.getContext(), i);
    }

    /* renamed from: a */
    public Resources m40607a() {
        return this.itemView.getResources();
    }

    /* renamed from: b */
    public Context m40605b() {
        return this.itemView.getContext();
    }
}
