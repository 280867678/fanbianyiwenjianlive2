package tencent.p187f8;

import android.view.View;
import android.widget.AdapterView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.MaterialCalendarGridView;
import java.util.Iterator;
import tencent.p187f8.MaterialCalendar;

/* renamed from: tencent.f8.u */
/* loaded from: classes.dex */
public class MonthsPagerAdapter implements AdapterView.OnItemClickListener {

    /* renamed from: a */
    public final /* synthetic */ MaterialCalendarGridView f9129a;
    public final /* synthetic */ C1927v this$0;

    public MonthsPagerAdapter(C1927v vVar, MaterialCalendarGridView materialCalendarGridView) {
        this.this$0 = vVar;
        this.f9129a = materialCalendarGridView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        MonthAdapter a = this.f9129a.getAdapter2();
        if (i >= a.m8617b() && i <= a.m8615d()) {
            MaterialCalendar.AbstractC1914f fVar = this.this$0.f9133d;
            long longValue = this.f9129a.getAdapter2().getItem(i).longValue();
            MaterialCalendar.C1912d dVar = (MaterialCalendar.C1912d) fVar;
            if (MaterialCalendar.this.f9076h0.f9041c.mo8637j(longValue)) {
                MaterialCalendar.this.f9075g0.m8639s(longValue);
                Iterator it = MaterialCalendar.this.f9137e0.iterator();
                while (it.hasNext()) {
                    ((OnSelectionChangedListener) it.next()).mo8610a(MaterialCalendar.this.f9075g0.m8640p());
                }
                MaterialCalendar.this.f9081m0.getAdapter().notifyDataSetChanged();
                RecyclerView recyclerView = MaterialCalendar.this.f9080l0;
                if (recyclerView != null) {
                    recyclerView.getAdapter().notifyDataSetChanged();
                }
            }
        }
    }
}
