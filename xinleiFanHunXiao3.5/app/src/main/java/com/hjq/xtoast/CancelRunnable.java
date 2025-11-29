package com.hjq.xtoast;

import java.lang.ref.SoftReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes7.dex */
public final class CancelRunnable extends SoftReference<XToast<?>> implements Runnable {
    /* JADX INFO: Access modifiers changed from: package-private */
    public CancelRunnable(XToast xToast) {
        super(xToast);
    }

    @Override // java.lang.Runnable
    public void run() {
        XToast<?> xToast = get();
        if (xToast != null && xToast.isShow()) {
            xToast.cancel();
        }
    }
}
