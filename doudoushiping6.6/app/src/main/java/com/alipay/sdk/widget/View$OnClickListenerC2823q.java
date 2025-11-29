package com.alipay.sdk.widget;

import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import com.alipay.sdk.widget.C2819p;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.widget.q */
/* loaded from: classes2.dex */
public class View$OnClickListenerC2823q implements View.OnClickListener {

    /* renamed from: a */
    final /* synthetic */ C2819p f5854a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public View$OnClickListenerC2823q(C2819p pVar) {
        this.f5854a = pVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C2819p.AbstractC2822c cVar;
        Handler handler;
        ImageView imageView;
        ImageView imageView2;
        cVar = this.f5854a.f5850i;
        if (cVar != null) {
            view.setEnabled(false);
            handler = C2819p.f5842f;
            handler.postDelayed(new RunnableC2824r(this, view), 256L);
            imageView = this.f5854a.f5843a;
            if (view == imageView) {
                cVar.mo66447a(this.f5854a);
                return;
            }
            imageView2 = this.f5854a.f5845c;
            if (view == imageView2) {
                cVar.mo66446b(this.f5854a);
            }
        }
    }
}
