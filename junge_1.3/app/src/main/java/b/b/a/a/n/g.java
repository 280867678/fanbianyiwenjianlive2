package b.b.a.a.n;

import a.h.i.b;
import android.graphics.Canvas;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;

/* loaded from: classes.dex */
public class g extends RecyclerView.k {

    /* renamed from: a  reason: collision with root package name */
    public final Calendar f2170a = w.d();

    /* renamed from: b  reason: collision with root package name */
    public final Calendar f2171b = w.d();

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ f f2172c;

    public g(f fVar) {
        this.f2172c = fVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.k
    public void d(Canvas canvas, RecyclerView recyclerView, RecyclerView.w wVar) {
        if ((recyclerView.getAdapter() instanceof y) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            y yVar = (y) recyclerView.getAdapter();
            GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
            for (b<Long, Long> bVar : this.f2172c.X.b()) {
                bVar.getClass();
            }
        }
    }
}
