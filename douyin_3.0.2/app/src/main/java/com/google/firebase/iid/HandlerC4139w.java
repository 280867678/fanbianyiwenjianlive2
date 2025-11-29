package com.google.firebase.iid;

import android.os.Looper;
import android.os.Message;
import com.google.android.gms.internal.p198c.HandlerC3057e;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.firebase.iid.w */
/* loaded from: classes.dex */
public final class HandlerC4139w extends HandlerC3057e {

    /* renamed from: a */
    private final /* synthetic */ C4140x f23226a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC4139w(C4140x xVar, Looper looper) {
        super(looper);
        this.f23226a = xVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        this.f23226a.m13917a(message);
    }
}
