package com.one.cucumber.widget;

import android.content.Context;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.RecyclerView;
import android.util.AttributeSet;

/* loaded from: classes4.dex */
public class CustomBottomListenerRecyclerView extends RecyclerView {

    /* renamed from: a */
    private AbstractC10884a f37086a;

    /* renamed from: com.one.cucumber.widget.CustomBottomListenerRecyclerView$a */
    /* loaded from: classes4.dex */
    public interface AbstractC10884a {
        /* renamed from: a */
        boolean m35497a(boolean z);
    }

    public void setOnBottomCallback(AbstractC10884a aVar) {
        this.f37086a = aVar;
    }

    public CustomBottomListenerRecyclerView(Context context) {
        this(context, null);
    }

    public CustomBottomListenerRecyclerView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CustomBottomListenerRecyclerView(Context context, @AbstractC0209ag AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.support.p022v7.widget.RecyclerView
    public void onScrolled(int i, int i2) {
        AbstractC10884a aVar;
        if (m35498a() && (aVar = this.f37086a) != null) {
            aVar.m35497a(true);
        }
    }

    /* renamed from: a */
    public boolean m35498a() {
        return computeVerticalScrollExtent() + computeVerticalScrollOffset() >= computeVerticalScrollRange();
    }
}
