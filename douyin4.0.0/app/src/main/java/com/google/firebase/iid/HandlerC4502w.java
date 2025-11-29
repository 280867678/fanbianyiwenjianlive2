package com.google.firebase.iid;

import android.os.Looper;
import android.os.Message;
import com.google.android.gms.internal.p218c.HandlerC3420e;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.firebase.iid.w */
/* loaded from: classes2.dex */
public final class HandlerC4502w extends HandlerC3420e {

    /* renamed from: a */
    private final /* synthetic */ C4503x f25252a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC4502w(C4503x xVar, Looper looper) {
        super(looper);
        this.f25252a = xVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        this.f25252a.m16502a(message);
    }
}
