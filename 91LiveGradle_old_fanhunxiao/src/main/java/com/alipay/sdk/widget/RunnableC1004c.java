package com.alipay.sdk.widget;

import com.alipay.sdk.util.C0986c;

/* access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.widget.c */
public class RunnableC1004c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C1001a f1094a;

    RunnableC1004c(C1001a aVar) {
        this.f1094a = aVar;
    }

    public void run() {
        if (this.f1094a.f1087e != null && this.f1094a.f1087e.isShowing()) {
            try {
                this.f1094a.f1091l.removeMessages(1);
                this.f1094a.f1087e.dismiss();
            } catch (Exception e) {
                C0986c.m1317a(e);
            }
        }
    }
}
