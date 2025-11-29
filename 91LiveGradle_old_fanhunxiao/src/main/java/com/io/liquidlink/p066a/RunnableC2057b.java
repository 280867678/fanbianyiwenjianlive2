package com.io.liquidlink.p066a;

import android.content.ClipData;
import android.os.Build;

/* renamed from: com.io.liquidlink.a.b */
class RunnableC2057b implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C2056a f1425a;

    RunnableC2057b(C2056a aVar) {
        this.f1425a = aVar;
    }

    public void run() {
        ClipData.Item itemAt;
        ClipData clipData;
        C2056a aVar;
        ClipData a = C2056a.m1724a(this.f1425a);
        if (a != null && a.getItemCount() > 0 && (itemAt = a.getItemAt(0)) != null) {
            if (this.f1425a.mo33350a(Build.VERSION.SDK_INT >= 16 ? itemAt.getHtmlText() : null, itemAt.getText() == null ? null : itemAt.getText().toString()).mo33359c() != 0) {
                if (Build.VERSION.SDK_INT >= 16) {
                    aVar = this.f1425a;
                    clipData = ClipData.newHtmlText(null, null, null);
                } else {
                    aVar = this.f1425a;
                    clipData = ClipData.newPlainText(null, null);
                }
                C2056a.m1727a(aVar, clipData);
            }
        }
    }
}
