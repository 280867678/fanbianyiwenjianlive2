package com.alipay.sdk.widget;

import android.view.View;
import android.view.View.OnClickListener;
import com.alipay.sdk.widget.p.c;

class q implements OnClickListener {
    final /* synthetic */ p a;

    q(p pVar) {
        this.a = pVar;
    }

    public void onClick(View view) {
        c a = this.a.i;
        if (a != null) {
            view.setEnabled(false);
            p.f.postDelayed(new r(this, view), 256);
            if (view == this.a.a) {
                a.a(this.a);
            } else if (view == this.a.c) {
                a.b(this.a);
            }
        }
    }
}
