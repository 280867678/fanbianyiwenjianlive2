package tencent.p187f8;

import android.view.View;
import tencent.p187f8.MaterialCalendar;

/* renamed from: tencent.f8.b0 */
/* loaded from: classes.dex */
public class YearGridAdapter implements View.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ int f9058a;
    public final /* synthetic */ C1906c0 this$0;

    public YearGridAdapter(C1906c0 c0Var, int i) {
        this.this$0 = c0Var;
        this.f9058a = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Month b = Month.m8624b(this.f9058a, this.this$0.f9067a.f9077i0.f9117b);
        CalendarConstraints aVar = this.this$0.f9067a.f9076h0;
        if (b.compareTo(aVar.f9039a) < 0) {
            b = aVar.f9039a;
        } else if (b.compareTo(aVar.f9040b) > 0) {
            b = aVar.f9040b;
        }
        this.this$0.f9067a.m8634b1(b);
        this.this$0.f9067a.m8633c1(MaterialCalendar.EnumC1913e.DAY);
    }
}
