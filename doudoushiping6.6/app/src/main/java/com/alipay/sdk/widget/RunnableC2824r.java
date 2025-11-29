package com.alipay.sdk.widget;

import android.view.View;

/* renamed from: com.alipay.sdk.widget.r */
/* loaded from: classes2.dex */
class RunnableC2824r implements Runnable {

    /* renamed from: a */
    final /* synthetic */ View f5855a;

    /* renamed from: b */
    final /* synthetic */ View$OnClickListenerC2823q f5856b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC2824r(View$OnClickListenerC2823q qVar, View view) {
        this.f5856b = qVar;
        this.f5855a = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f5855a.setEnabled(true);
    }
}
