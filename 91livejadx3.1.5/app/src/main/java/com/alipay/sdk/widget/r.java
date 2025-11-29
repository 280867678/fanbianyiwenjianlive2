package com.alipay.sdk.widget;

import android.view.View;

/* loaded from: classes2.dex */
class r implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ View f413a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r(q qVar, View view) {
        this.f413a = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f413a.setEnabled(true);
    }
}
