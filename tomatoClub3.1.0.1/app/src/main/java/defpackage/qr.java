package defpackage;

import android.content.Context;
import io.fabric.sdk.android.services.common.CommonUtils;

/* compiled from: TimeBasedFileRollOverRunnable.java */
/* renamed from: qr  reason: default package */
/* loaded from: classes2.dex */
public class qr implements Runnable {
    private final Context a;
    private final mr b;

    public qr(Context context, mr mrVar) {
        this.a = context;
        this.b = mrVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            CommonUtils.c(this.a, "Performing time based file roll over.");
            if (!this.b.b()) {
                this.b.c();
            }
        } catch (Exception e) {
            CommonUtils.a(this.a, "Failed to roll over file", e);
        }
    }
}
