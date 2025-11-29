package com.alipay.sdk.widget;

import android.view.View;
import com.alipay.sdk.widget.C1018p;

/* access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.widget.q */
public class View$OnClickListenerC1022q implements View.OnClickListener {

    /* renamed from: a */
    final /* synthetic */ C1018p f1127a;

    View$OnClickListenerC1022q(C1018p pVar) {
        this.f1127a = pVar;
    }

    public void onClick(View view) {
        C1018p.AbstractC1021c cVar = this.f1127a.f1123i;
        if (cVar != null) {
            view.setEnabled(false);
            C1018p.f1115f.postDelayed(new RunnableC1023r(this, view), 256);
            if (view == this.f1127a.f1116a) {
                cVar.mo12756a(this.f1127a);
            } else if (view == this.f1127a.f1118c) {
                cVar.mo12762b(this.f1127a);
            }
        }
    }
}
