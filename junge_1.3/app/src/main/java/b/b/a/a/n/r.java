package b.b.a.a.n;

import a.h.j.m;
import a.h.j.p;
import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import b.b.a.a.n.f;
import com.google.android.material.datepicker.MaterialCalendarGridView;
import com.junge.algorithmAide.R;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class r extends RecyclerView.d<a> {

    /* renamed from: c  reason: collision with root package name */
    public final b.b.a.a.n.a f2195c;

    /* renamed from: d  reason: collision with root package name */
    public final d<?> f2196d;

    /* renamed from: e  reason: collision with root package name */
    public final f.AbstractC0043f f2197e;

    /* renamed from: f  reason: collision with root package name */
    public final int f2198f;

    /* loaded from: classes.dex */
    public static class a extends RecyclerView.z {
        public final TextView t;
        public final MaterialCalendarGridView u;

        public a(LinearLayout linearLayout, boolean z) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(R.id.month_title);
            this.t = textView;
            WeakHashMap<View, String> weakHashMap = m.f910a;
            p pVar = new p(R.id.tag_accessibility_heading, Boolean.class, 28);
            Boolean bool = Boolean.TRUE;
            int i = Build.VERSION.SDK_INT;
            boolean z2 = true;
            if (i >= 28) {
                pVar.d(textView, bool);
            } else {
                if ((i < 19 ? false : z2) && pVar.e(pVar.c(textView), bool)) {
                    a.h.j.a f2 = m.f(textView);
                    m.v(textView, f2 == null ? new a.h.j.a() : f2);
                    textView.setTag(pVar.f916a, bool);
                    m.n(textView, 0);
                }
            }
            this.u = (MaterialCalendarGridView) linearLayout.findViewById(R.id.month_grid);
            if (!z) {
                textView.setVisibility(8);
            }
        }
    }

    public r(Context context, d<?> dVar, b.b.a.a.n.a aVar, f.AbstractC0043f fVar) {
        o oVar = aVar.f2141b;
        o oVar2 = aVar.f2142c;
        o oVar3 = aVar.f2143d;
        if (oVar.compareTo(oVar3) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        } else if (oVar3.compareTo(oVar2) <= 0) {
            int i = p.f2188f;
            int i2 = f.g0;
            this.f2198f = (i * context.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height)) + (n.d0(context) ? context.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) : 0);
            this.f2195c = aVar;
            this.f2196d = dVar;
            this.f2197e = fVar;
            if (!this.f1834a.a()) {
                this.f1835b = true;
                return;
            }
            throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        } else {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.d
    public int a() {
        return this.f2195c.f2146g;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.d
    public long b(int i) {
        return this.f2195c.f2141b.h(i).f2182b.getTimeInMillis();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.d
    public void d(a aVar, int i) {
        a aVar2 = aVar;
        o h = this.f2195c.f2141b.h(i);
        aVar2.t.setText(h.f2183c);
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) aVar2.u.findViewById(R.id.month_grid);
        if (materialCalendarGridView.getAdapter2() == null || !h.equals(materialCalendarGridView.getAdapter2().f2189b)) {
            p pVar = new p(h, this.f2196d, this.f2195c);
            materialCalendarGridView.setNumColumns(h.f2186f);
            materialCalendarGridView.setAdapter((ListAdapter) pVar);
        } else {
            materialCalendarGridView.getAdapter2().notifyDataSetChanged();
        }
        materialCalendarGridView.setOnItemClickListener(new q(this, materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.d
    public a e(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (!n.d0(viewGroup.getContext())) {
            return new a(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.m(-1, this.f2198f));
        return new a(linearLayout, true);
    }

    public o g(int i) {
        return this.f2195c.f2141b.h(i);
    }

    public int h(o oVar) {
        return this.f2195c.f2141b.i(oVar);
    }
}
