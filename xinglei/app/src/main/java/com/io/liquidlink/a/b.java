package com.io.liquidlink.a;

import android.content.ClipData;
import android.os.Build;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public class b implements Runnable {
    final /* synthetic */ a a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(a aVar) {
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ClipData c;
        ClipData.Item itemAt;
        ClipData clipData;
        a aVar;
        c = this.a.c();
        if (c != null && c.getItemCount() > 0 && (itemAt = c.getItemAt(0)) != null) {
            if (this.a.a(Build.VERSION.SDK_INT >= 16 ? itemAt.getHtmlText() : null, itemAt.getText() == null ? null : itemAt.getText().toString()).c() != 0) {
                if (Build.VERSION.SDK_INT >= 16) {
                    aVar = this.a;
                    clipData = ClipData.newHtmlText(null, null, null);
                } else {
                    aVar = this.a;
                    clipData = ClipData.newPlainText(null, null);
                }
                aVar.a(clipData);
            }
        }
    }
}
