package tencent.p187f8;

import android.graphics.Canvas;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;
import java.util.Objects;
import tencent.p427n0.C3329b;

/* compiled from: MaterialCalendar.java */
/* renamed from: tencent.f8.h */
/* loaded from: classes.dex */
public class C1915h extends RecyclerView.AbstractC0168n {

    /* renamed from: a */
    public final Calendar f9089a = UtcDates.m8650e();

    /* renamed from: b */
    public final Calendar f9090b = UtcDates.m8650e();
    public final /* synthetic */ MaterialCalendar this$0;

    public C1915h(MaterialCalendar gVar) {
        this.this$0 = gVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0168n
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0149a0 a0Var) {
        if ((recyclerView.getAdapter() instanceof C1906c0) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            C1906c0 c0Var = (C1906c0) recyclerView.getAdapter();
            GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
            for (C3329b<Long, Long> bVar : this.this$0.f9075g0.m8643i()) {
                Objects.requireNonNull(bVar);
            }
        }
    }
}
