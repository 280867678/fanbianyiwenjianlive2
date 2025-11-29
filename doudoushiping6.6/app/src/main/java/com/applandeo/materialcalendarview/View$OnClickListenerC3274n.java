package com.applandeo.materialcalendarview;

import android.support.p022v7.app.AlertDialog;
import android.view.View;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.applandeo.materialcalendarview.n */
/* loaded from: classes2.dex */
public final /* synthetic */ class View$OnClickListenerC3274n implements View.OnClickListener {

    /* renamed from: a */
    private final AlertDialog f9781a;

    private View$OnClickListenerC3274n(AlertDialog alertDialog) {
        this.f9781a = alertDialog;
    }

    /* renamed from: a */
    public static View.OnClickListener m61112a(AlertDialog alertDialog) {
        return new View$OnClickListenerC3274n(alertDialog);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f9781a.cancel();
    }
}
