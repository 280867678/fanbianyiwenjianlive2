package com.alipay.sdk.widget;

import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import com.alipay.sdk.widget.C1072p;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.widget.q */
/* loaded from: classes.dex */
public class View$OnClickListenerC1076q implements View.OnClickListener {

    /* renamed from: a */
    final /* synthetic */ C1072p f739a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public View$OnClickListenerC1076q(C1072p pVar) {
        this.f739a = pVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C1072p.AbstractC1075c cVar;
        Handler handler;
        ImageView imageView;
        ImageView imageView2;
        cVar = this.f739a.f735i;
        if (cVar != null) {
            view.setEnabled(false);
            handler = C1072p.f727f;
            handler.postDelayed(new RunnableC1077r(this, view), 256L);
            imageView = this.f739a.f728a;
            if (view == imageView) {
                cVar.mo1898a(this.f739a);
                return;
            }
            imageView2 = this.f739a.f730c;
            if (view == imageView2) {
                cVar.mo1897b(this.f739a);
            }
        }
    }
}
