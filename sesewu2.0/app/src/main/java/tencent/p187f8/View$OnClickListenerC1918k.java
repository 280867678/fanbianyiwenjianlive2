package tencent.p187f8;

import android.view.View;
import tencent.p187f8.MaterialCalendar;

/* compiled from: MaterialCalendar.java */
/* renamed from: tencent.f8.k */
/* loaded from: classes.dex */
public class View$OnClickListenerC1918k implements View.OnClickListener {
    public final /* synthetic */ MaterialCalendar this$0;

    public View$OnClickListenerC1918k(MaterialCalendar gVar) {
        this.this$0 = gVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        MaterialCalendar gVar = this.this$0;
        MaterialCalendar.EnumC1913e eVar = MaterialCalendar.EnumC1913e.DAY;
        MaterialCalendar.EnumC1913e eVar2 = gVar.f9078j0;
        MaterialCalendar.EnumC1913e eVar3 = MaterialCalendar.EnumC1913e.YEAR;
        if (eVar2 == eVar3) {
            gVar.m8633c1(eVar);
        } else if (eVar2 == eVar) {
            gVar.m8633c1(eVar3);
        }
    }
}
