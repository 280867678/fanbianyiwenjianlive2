package com.p037io.liquidlink.p038a;

import android.content.ClipData;
import android.os.Build;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.io.liquidlink.a.b */
/* loaded from: classes6.dex */
public class RunnableC3041b implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C3040a f1247a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3041b(C3040a aVar) {
        this.f1247a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ClipData c;
        ClipData.Item itemAt;
        ClipData clipData;
        C3040a aVar;
        c = this.f1247a.m1640c();
        if (c != null && c.getItemCount() > 0 && (itemAt = c.getItemAt(0)) != null) {
            if (this.f1247a.m1642a(Build.VERSION.SDK_INT >= 16 ? itemAt.getHtmlText() : null, itemAt.getText() == null ? null : itemAt.getText().toString()).m1632c() != 0) {
                if (Build.VERSION.SDK_INT >= 16) {
                    aVar = this.f1247a;
                    clipData = ClipData.newHtmlText(null, null, null);
                } else {
                    aVar = this.f1247a;
                    clipData = ClipData.newPlainText(null, null);
                }
                aVar.m1646a(clipData);
            }
        }
    }
}
