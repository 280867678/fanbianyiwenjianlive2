package com.uuzuche.lib_zxing.decoding;

import android.app.Activity;
import android.content.DialogInterface;

/* renamed from: com.uuzuche.lib_zxing.decoding.d */
/* loaded from: classes5.dex */
public final class DialogInterface$OnCancelListenerC16576d implements DialogInterface.OnCancelListener, DialogInterface.OnClickListener, Runnable {

    /* renamed from: a */
    private final Activity f52079a;

    public DialogInterface$OnCancelListenerC16576d(Activity activity) {
        this.f52079a = activity;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        run();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        run();
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f52079a.finish();
    }
}
