package com.alipay.sdk.widget;

import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import com.alipay.sdk.widget.p;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class q implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ p f428a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public q(p pVar) {
        this.f428a = pVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        p.c cVar;
        Handler handler;
        ImageView imageView;
        ImageView imageView2;
        cVar = this.f428a.i;
        if (cVar != null) {
            view.setEnabled(false);
            handler = p.f;
            handler.postDelayed(new r(this, view), 256L);
            imageView = this.f428a.f426a;
            if (view == imageView) {
                cVar.a(this.f428a);
                return;
            }
            imageView2 = this.f428a.c;
            if (view == imageView2) {
                cVar.b(this.f428a);
            }
        }
    }
}
