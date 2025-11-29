package com.cleveroad.fanlayoutmanager;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.cleveroad.fanlayoutmanager.e */
/* loaded from: classes.dex */
public class FanCardScroller extends BaseSmoothScroller {

    /* renamed from: i */
    private static final float f12693i = 200.0f;
    @Nullable

    /* renamed from: j */
    private AbstractC2018a f12694j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FanCardScroller.java */
    /* renamed from: com.cleveroad.fanlayoutmanager.e$a */
    /* loaded from: classes.dex */
    public interface AbstractC2018a {
        /* renamed from: a */
        void mo24094a(int i, int i2);
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    /* renamed from: c */
    protected int mo24073c() {
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FanCardScroller(Context context) {
        super(context);
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    /* renamed from: b */
    public int mo24074b(View view, int i) {
        RecyclerView.AbstractC0811g e = m32647e();
        if (e != null) {
            return (super.mo24074b(view, i) + (e.m32822J() / 2)) - (view.getWidth() / 2);
        }
        return super.mo24074b(view, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    /* renamed from: b */
    public int mo24096b(int i) {
        int b = super.mo24096b(i);
        AbstractC2018a aVar = this.f12694j;
        if (aVar != null) {
            aVar.mo24094a(m32641i(), b);
        }
        return b;
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    /* renamed from: a */
    protected float mo24075a(DisplayMetrics displayMetrics) {
        return f12693i / displayMetrics.densityDpi;
    }

    @Nullable
    /* renamed from: k */
    public AbstractC2018a m24095k() {
        return this.f12694j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m24097a(@Nullable AbstractC2018a aVar) {
        this.f12694j = aVar;
    }
}
