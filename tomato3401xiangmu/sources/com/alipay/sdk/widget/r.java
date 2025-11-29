package com.alipay.sdk.widget;

import android.view.View;

/* loaded from: classes2.dex */
class r implements Runnable {

    /* renamed from: a */
    final /* synthetic */ View f429a;

    public r(q qVar, View view) {
        this.f429a = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f429a.setEnabled(true);
    }
}
