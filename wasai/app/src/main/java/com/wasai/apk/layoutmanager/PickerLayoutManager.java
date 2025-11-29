package com.wasai.apk.layoutmanager;

import android.content.Context;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.LinearSnapHelper;
import android.support.p036v7.widget.RecyclerView;
import android.view.View;

/* loaded from: classes2.dex */
public class PickerLayoutManager extends LinearLayoutManager {

    /* renamed from: a */
    private float f23227a;

    /* renamed from: b */
    private boolean f23228b;

    /* renamed from: c */
    private LinearSnapHelper f23229c = new LinearSnapHelper();

    /* renamed from: d */
    private AbstractC6078a f23230d;

    /* renamed from: e */
    private int f23231e;

    /* renamed from: f */
    private int f23232f;

    /* renamed from: g */
    private int f23233g;

    /* renamed from: h */
    private RecyclerView f23234h;

    /* renamed from: i */
    private int f23235i;

    /* renamed from: com.wasai.apk.layoutmanager.PickerLayoutManager$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6078a {
        /* renamed from: a */
        void mo3688a(View view, int i);
    }

    @Override // android.support.p036v7.widget.LinearLayoutManager, android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public boolean isAutoMeasureEnabled() {
        return false;
    }

    public PickerLayoutManager(Context context, RecyclerView recyclerView, int i, boolean z, int i2, float f, boolean z2) {
        super(context, i, z);
        this.f23227a = 0.5f;
        this.f23228b = true;
        this.f23233g = -1;
        this.f23233g = i2;
        this.f23235i = i;
        this.f23234h = recyclerView;
        this.f23228b = z2;
        this.f23227a = f;
        int i3 = this.f23233g;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.f23229c.m22053a(recyclerView);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onMeasure(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar, int i, int i2) {
        if (getItemCount() == 0 || this.f23233g == 0) {
            super.onMeasure(pVar, uVar, i, i2);
            return;
        }
        View c = pVar.m22703c(0);
        measureChildWithMargins(c, i, i2);
        this.f23231e = c.getMeasuredWidth();
        this.f23232f = c.getMeasuredHeight();
        int i3 = this.f23235i;
        if (i3 == 0) {
            int i4 = ((this.f23233g - 1) / 2) * this.f23231e;
            this.f23234h.setClipToPadding(false);
            this.f23234h.setPadding(i4, 0, i4, 0);
            setMeasuredDimension(this.f23231e * this.f23233g, this.f23232f);
        } else if (i3 == 1) {
            int i5 = ((this.f23233g - 1) / 2) * this.f23232f;
            this.f23234h.setClipToPadding(false);
            this.f23234h.setPadding(0, i5, 0, i5);
            setMeasuredDimension(this.f23231e, this.f23232f * this.f23233g);
        }
    }

    @Override // android.support.p036v7.widget.LinearLayoutManager, android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onLayoutChildren(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        super.onLayoutChildren(pVar, uVar);
        if (getItemCount() >= 0 && !uVar.m22658a()) {
            int i = this.f23235i;
            if (i == 0) {
                m3691a();
            } else if (i == 1) {
                m3689b();
            }
        }
    }

    @Override // android.support.p036v7.widget.LinearLayoutManager, android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public int scrollHorizontallyBy(int i, RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        m3691a();
        return super.scrollHorizontallyBy(i, pVar, uVar);
    }

    @Override // android.support.p036v7.widget.LinearLayoutManager, android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public int scrollVerticallyBy(int i, RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        m3689b();
        return super.scrollVerticallyBy(i, pVar, uVar);
    }

    /* renamed from: a */
    private void m3691a() {
        float width = getWidth() / 2.0f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            float min = ((((1.0f - this.f23227a) * (-1.0f)) * Math.min(width, Math.abs(width - ((getDecoratedLeft(childAt) + getDecoratedRight(childAt)) / 2.0f)))) / width) + 1.0f;
            childAt.setScaleX(min);
            childAt.setScaleY(min);
            if (this.f23228b) {
                childAt.setAlpha(min);
            }
        }
    }

    /* renamed from: b */
    private void m3689b() {
        float height = getHeight() / 2.0f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            float min = ((((1.0f - this.f23227a) * (-1.0f)) * Math.min(height, Math.abs(height - ((getDecoratedTop(childAt) + getDecoratedBottom(childAt)) / 2.0f)))) / height) + 1.0f;
            childAt.setScaleX(min);
            childAt.setScaleY(min);
            if (this.f23228b) {
                childAt.setAlpha(min);
            }
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onScrollStateChanged(int i) {
        LinearSnapHelper auVar;
        View a;
        int position;
        super.onScrollStateChanged(i);
        if (i == 0 && this.f23230d != null && (auVar = this.f23229c) != null && (position = getPosition((a = auVar.mo22056a(this)))) >= 0) {
            this.f23230d.mo3688a(a, position);
        }
    }

    /* renamed from: a */
    public void m3690a(AbstractC6078a aVar) {
        this.f23230d = aVar;
    }
}
