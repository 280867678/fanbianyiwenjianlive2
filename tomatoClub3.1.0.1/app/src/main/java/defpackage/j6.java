package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.os.Build;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: j6  reason: default package */
/* loaded from: classes.dex */
public class j6 implements Runnable {
    final /* synthetic */ i6 a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j6(i6 i6Var) {
        this.a = i6Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ClipboardManager clipboardManager;
        ClipData.Item itemAt;
        ClipData clipData;
        ClipboardManager clipboardManager2;
        clipboardManager = this.a.a;
        ClipData primaryClip = clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0 && (itemAt = primaryClip.getItemAt(0)) != null) {
            if (this.a.a(Build.VERSION.SDK_INT >= 16 ? itemAt.getHtmlText() : null, itemAt.getText() == null ? null : itemAt.getText().toString()).c() != 0) {
                if (Build.VERSION.SDK_INT >= 16) {
                    clipboardManager2 = this.a.a;
                    clipData = ClipData.newHtmlText(null, null, null);
                } else {
                    clipboardManager2 = this.a.a;
                    clipData = ClipData.newPlainText(null, null);
                }
                clipboardManager2.setPrimaryClip(clipData);
            }
        }
    }
}
