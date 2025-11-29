package com.io.liquidlink.a;

import android.content.ClipData;
import android.os.Build;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ a f511a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(a aVar) {
        this.f511a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ClipData c;
        ClipData.Item itemAt;
        ClipData clipData;
        a aVar;
        c = this.f511a.c();
        if (c != null && c.getItemCount() > 0 && (itemAt = c.getItemAt(0)) != null) {
            if (this.f511a.a(Build.VERSION.SDK_INT >= 16 ? itemAt.getHtmlText() : null, itemAt.getText() == null ? null : itemAt.getText().toString()).c() != 0) {
                if (Build.VERSION.SDK_INT >= 16) {
                    aVar = this.f511a;
                    clipData = ClipData.newHtmlText(null, null, null);
                } else {
                    aVar = this.f511a;
                    clipData = ClipData.newPlainText(null, null);
                }
                aVar.a(clipData);
            }
        }
    }
}
