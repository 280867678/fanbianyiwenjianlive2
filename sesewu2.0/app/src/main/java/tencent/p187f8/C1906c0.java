package tencent.p187f8;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.Calendar;
import java.util.Locale;

/* compiled from: YearGridAdapter.java */
/* renamed from: tencent.f8.c0 */
/* loaded from: classes.dex */
public class C1906c0 extends RecyclerView.AbstractC0158g<C1907a> {

    /* renamed from: a */
    public final MaterialCalendar<?> f9067a;

    /* compiled from: YearGridAdapter.java */
    /* renamed from: tencent.f8.c0$a */
    /* loaded from: classes.dex */
    public static class C1907a extends RecyclerView.AbstractC0155d0 {

        /* renamed from: a */
        public final TextView f9068a;

        public C1907a(TextView textView) {
            super(textView);
            this.f9068a = textView;
        }
    }

    public C1906c0(MaterialCalendar<?> gVar) {
        this.f9067a = gVar;
    }

    /* renamed from: a */
    public int m8646a(int i) {
        return i - this.f9067a.f9076h0.f9039a.f9118c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.f9067a.f9076h0.f9043e;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public void onBindViewHolder(C1907a aVar, int i) {
        C1907a aVar2 = aVar;
        int i2 = this.f9067a.f9076h0.f9039a.f9118c + i;
        String string = aVar2.f9068a.getContext().getString(R.string.mtrl_picker_navigate_to_year_description);
        aVar2.f9068a.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(i2)));
        aVar2.f9068a.setContentDescription(String.format(string, Integer.valueOf(i2)));
        CalendarStyle cVar = this.f9067a.f9079k0;
        Calendar d = UtcDates.m8651d();
        CalendarItemStyle bVar = d.get(1) == i2 ? cVar.f9064f : cVar.f9062d;
        for (Long l : this.f9067a.f9075g0.m8641o()) {
            d.setTimeInMillis(l.longValue());
            if (d.get(1) == i2) {
                bVar = cVar.f9063e;
            }
        }
        bVar.m8647b(aVar2.f9068a);
        aVar2.f9068a.setOnClickListener(new YearGridAdapter(this, i2));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public C1907a onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C1907a((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_year, viewGroup, false));
    }
}
