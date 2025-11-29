package com.alipay.sdk.widget;

import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import com.alipay.sdk.widget.p;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class q implements View.OnClickListener {
    final /* synthetic */ p a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public q(p pVar) {
        this.a = pVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        p.c cVar;
        Handler handler;
        ImageView imageView;
        ImageView imageView2;
        cVar = this.a.i;
        if (cVar != null) {
            view.setEnabled(false);
            handler = p.f;
            handler.postDelayed(new r(this, view), 256L);
            imageView = this.a.a;
            if (view == imageView) {
                cVar.a(this.a);
                return;
            }
            imageView2 = this.a.c;
            if (view == imageView2) {
                cVar.b(this.a);
            }
        }
    }
}
