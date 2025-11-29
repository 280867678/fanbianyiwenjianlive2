package com.alipay.sdk.widget;

import android.view.View;

/* renamed from: com.alipay.sdk.widget.r */
/* loaded from: classes.dex */
class RunnableC1077r implements Runnable {

    /* renamed from: a */
    final /* synthetic */ View f740a;

    /* renamed from: b */
    final /* synthetic */ View$OnClickListenerC1076q f741b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC1077r(View$OnClickListenerC1076q qVar, View view) {
        this.f741b = qVar;
        this.f740a = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f740a.setEnabled(true);
    }
}
