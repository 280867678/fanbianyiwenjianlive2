package tencent.p187f8;

import android.view.View;

/* compiled from: MaterialCalendar.java */
/* renamed from: tencent.f8.m */
/* loaded from: classes.dex */
public class View$OnClickListenerC1920m implements View.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ C1927v f9094a;
    public final /* synthetic */ MaterialCalendar this$0;

    public View$OnClickListenerC1920m(MaterialCalendar gVar, C1927v vVar) {
        this.this$0 = gVar;
        this.f9094a = vVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int findLastVisibleItemPosition = this.this$0.m8636Z0().findLastVisibleItemPosition() - 1;
        if (findLastVisibleItemPosition >= 0) {
            this.this$0.m8634b1(this.f9094a.m8612a(findLastVisibleItemPosition));
        }
    }
}
