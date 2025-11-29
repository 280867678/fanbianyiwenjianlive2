package tencent.p187f8;

import android.view.View;

/* compiled from: MaterialCalendar.java */
/* renamed from: tencent.f8.l */
/* loaded from: classes.dex */
public class View$OnClickListenerC1919l implements View.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ C1927v f9093a;
    public final /* synthetic */ MaterialCalendar this$0;

    public View$OnClickListenerC1919l(MaterialCalendar gVar, C1927v vVar) {
        this.this$0 = gVar;
        this.f9093a = vVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int findFirstVisibleItemPosition = this.this$0.m8636Z0().findFirstVisibleItemPosition() + 1;
        if (findFirstVisibleItemPosition < this.this$0.f9081m0.getAdapter().getItemCount()) {
            this.this$0.m8634b1(this.f9093a.m8612a(findFirstVisibleItemPosition));
        }
    }
}
