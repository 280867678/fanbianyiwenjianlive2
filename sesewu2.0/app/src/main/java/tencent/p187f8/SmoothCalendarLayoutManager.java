package tencent.p187f8;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import tencent.p180f1.LinearSmoothScroller;

/* renamed from: tencent.f8.y */
/* loaded from: classes.dex */
public class SmoothCalendarLayoutManager extends LinearLayoutManager {

    /* compiled from: SmoothCalendarLayoutManager.java */
    /* renamed from: tencent.f8.y$a */
    /* loaded from: classes.dex */
    public class C1929a extends LinearSmoothScroller {
        public C1929a(SmoothCalendarLayoutManager yVar, Context context) {
            super(context);
        }

        @Override // tencent.p180f1.LinearSmoothScroller
        public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }
    }

    public SmoothCalendarLayoutManager(Context context, int i, boolean z) {
        super(context, i, z);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.C0149a0 a0Var, int i) {
        C1929a aVar = new C1929a(this, recyclerView.getContext());
        aVar.setTargetPosition(i);
        startSmoothScroll(aVar);
    }
}
