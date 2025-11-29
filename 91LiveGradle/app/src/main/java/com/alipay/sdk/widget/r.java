package com.alipay.sdk.widget;

import android.view.View;

/* loaded from: classes2.dex */
class r implements Runnable {

    /* renamed from: a */
    final /* synthetic */ View f413a;

    public r(q qVar, View view) {
        this.f413a = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f413a.setEnabled(true);
    }
}
