package com.beloo.widget.chipslayoutmanager.q;

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: LayoutManagerUtil.java */
/* loaded from: classes.dex */
public class b {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LayoutManagerUtil.java */
    /* loaded from: classes.dex */
    public static class a implements Runnable {
        final /* synthetic */ RecyclerView.m o0;

        a(RecyclerView.m mVar) {
            this.o0 = mVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.o0.requestLayout();
            this.o0.requestSimpleAnimationsInNextLayout();
        }
    }

    public static void a(RecyclerView.m mVar) {
        mVar.postOnAnimation(new a(mVar));
    }
}
