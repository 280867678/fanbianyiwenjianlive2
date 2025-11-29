package com.google.firebase.iid;

import android.os.Looper;
import android.os.Message;
import c.c.a.a.d.c.e;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class x extends e {

    /* renamed from: b  reason: collision with root package name */
    private final /* synthetic */ y f7155b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(y yVar, Looper looper) {
        super(looper);
        this.f7155b = yVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        this.f7155b.a(message);
    }
}
