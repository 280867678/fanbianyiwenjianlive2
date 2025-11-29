package com.beloo.widget.chipslayoutmanager.p128c;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.beloo.widget.chipslayoutmanager.c.b */
/* loaded from: classes.dex */
public class LayoutManagerUtil {
    /* renamed from: a */
    public static void m32021a(final RecyclerView.AbstractC0938f fVar) {
        fVar.postOnAnimation(new Runnable() { // from class: com.beloo.widget.chipslayoutmanager.c.b.1
            @Override // java.lang.Runnable
            public void run() {
                RecyclerView.AbstractC0938f.this.requestLayout();
                RecyclerView.AbstractC0938f.this.requestSimpleAnimationsInNextLayout();
            }
        });
    }
}
