package b.b.a.a.n;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.junge.algorithmAide.R;
import java.util.Calendar;
import java.util.Locale;

/* loaded from: classes.dex */
public class y extends RecyclerView.d<a> {

    /* renamed from: c  reason: collision with root package name */
    public final f<?> f2205c;

    /* loaded from: classes.dex */
    public static class a extends RecyclerView.z {
        public final TextView t;

        public a(TextView textView) {
            super(textView);
            this.t = textView;
        }
    }

    public y(f<?> fVar) {
        this.f2205c = fVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.d
    public int a() {
        return this.f2205c.Y.f2145f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.d
    public void d(a aVar, int i) {
        a aVar2 = aVar;
        int i2 = this.f2205c.Y.f2141b.f2185e + i;
        String string = aVar2.t.getContext().getString(R.string.mtrl_picker_navigate_to_year_description);
        aVar2.t.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(i2)));
        aVar2.t.setContentDescription(String.format(string, Integer.valueOf(i2)));
        c cVar = this.f2205c.b0;
        Calendar c2 = w.c();
        b bVar = c2.get(1) == i2 ? cVar.f2158f : cVar.f2156d;
        for (Long l : this.f2205c.X.e()) {
            c2.setTimeInMillis(l.longValue());
            if (c2.get(1) == i2) {
                bVar = cVar.f2157e;
            }
        }
        bVar.b(aVar2.t);
        aVar2.t.setOnClickListener(new x(this, i2));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.d
    public a e(ViewGroup viewGroup, int i) {
        return new a((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_year, viewGroup, false));
    }

    public int g(int i) {
        return i - this.f2205c.Y.f2141b.f2185e;
    }
}
