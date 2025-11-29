package com.gg.ssp.a;

import android.annotation.SuppressLint;
import android.widget.TextView;
import android.widget.Toast;
import com.gg.ssp.net.x.a;

/* compiled from: SspToastUtils */
final class i implements Runnable {
    final /* synthetic */ CharSequence a;
    final /* synthetic */ int b;

    i(CharSequence charSequence, int i) {
        this.a = charSequence;
        this.b = i;
    }

    @SuppressLint({"ShowToast"})
    public void run() {
        h.a();
        h.a(Toast.makeText(a.b(), this.a, this.b));
        TextView textView = (TextView) h.b().getView().findViewById(16908299);
        if (h.c() != -16777217) {
            textView.setTextColor(h.c());
        }
        if (h.d() != -1) {
            textView.setTextSize((float) h.d());
        }
        if (!(h.e() == -1 && h.f() == -1 && h.g() == -1)) {
            h.b().setGravity(h.e(), h.f(), h.g());
        }
        h.a(textView);
        h.h();
    }
}
