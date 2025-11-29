package com.hjq.toast;

import android.app.Application;

/* loaded from: classes2.dex */
public final class SupportToast extends BaseToast {

    /* renamed from: b */
    public final ToastHelper f32463b;

    public SupportToast(Application application) {
        super(application);
        this.f32463b = new ToastHelper(this, application);
    }

    @Override // android.widget.Toast
    public void cancel() {
        this.f32463b.m8734a();
    }

    @Override // android.widget.Toast
    public void show() {
        this.f32463b.m8733b();
    }
}
