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

    /* renamed from: a */
    private static final float f14631a = 200.0f;
    @Nullable

    /* renamed from: b */
    private AbstractC2366a f14632b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FanCardScroller.java */
    /* renamed from: com.cleveroad.fanlayoutmanager.e$a */
    /* loaded from: classes.dex */
    public interface AbstractC2366a {
        /* renamed from: a */
        void mo26774a(int i, int i2);
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    protected int getHorizontalSnapPreference() {
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FanCardScroller(Context context) {
        super(context);
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    public int calculateDxToMakeVisible(View view, int i) {
        RecyclerView.AbstractC0938f layoutManager = getLayoutManager();
        if (layoutManager != null) {
            return (super.calculateDxToMakeVisible(view, i) + (layoutManager.getWidth() / 2)) - (view.getWidth() / 2);
        }
        return super.calculateDxToMakeVisible(view, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    public int calculateTimeForScrolling(int i) {
        int calculateTimeForScrolling = super.calculateTimeForScrolling(i);
        AbstractC2366a aVar = this.f14632b;
        if (aVar != null) {
            aVar.mo26774a(getTargetPosition(), calculateTimeForScrolling);
        }
        return calculateTimeForScrolling;
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
        return f14631a / displayMetrics.densityDpi;
    }

    @Nullable
    /* renamed from: a */
    public AbstractC2366a m26776a() {
        return this.f14632b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m26775a(@Nullable AbstractC2366a aVar) {
        this.f14632b = aVar;
    }
}
