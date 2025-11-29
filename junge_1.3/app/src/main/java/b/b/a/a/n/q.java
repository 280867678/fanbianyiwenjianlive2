package b.b.a.a.n;

import android.view.View;
import android.widget.AdapterView;
import androidx.recyclerview.widget.RecyclerView;
import b.b.a.a.n.f;
import com.google.android.material.datepicker.MaterialCalendarGridView;
import java.util.Iterator;

/* loaded from: classes.dex */
public class q implements AdapterView.OnItemClickListener {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MaterialCalendarGridView f2193b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ r f2194c;

    public q(r rVar, MaterialCalendarGridView materialCalendarGridView) {
        this.f2194c = rVar;
        this.f2193b = materialCalendarGridView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        p a2 = this.f2193b.getAdapter2();
        if (i >= a2.a() && i <= a2.c()) {
            f.AbstractC0043f fVar = this.f2194c.f2197e;
            long longValue = this.f2193b.getAdapter2().getItem(i).longValue();
            f.d dVar = (f.d) fVar;
            if (f.this.Y.f2144e.c(longValue)) {
                f.this.X.d(longValue);
                Iterator it = f.this.V.iterator();
                while (it.hasNext()) {
                    ((s) it.next()).a(f.this.X.a());
                }
                f.this.d0.getAdapter().f1834a.b();
                RecyclerView recyclerView = f.this.c0;
                if (recyclerView != null) {
                    recyclerView.getAdapter().f1834a.b();
                }
            }
        }
    }
}
