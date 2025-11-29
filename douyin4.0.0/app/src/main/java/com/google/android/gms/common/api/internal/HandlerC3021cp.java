package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.api.AbstractC3090k;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.base.HandlerC3414o;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.cp */
/* loaded from: classes.dex */
public final class HandlerC3021cp extends HandlerC3414o {

    /* renamed from: a */
    private final /* synthetic */ C3019cn f21104a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC3021cp(C3019cn cnVar, Looper looper) {
        super(looper);
        this.f21104a = cnVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Object obj;
        C3019cn cnVar;
        C3019cn cnVar2;
        C3019cn cnVar3;
        switch (message.what) {
            case 0:
                AbstractC3090k<?> kVar = (AbstractC3090k) message.obj;
                obj = this.f21104a.f21097e;
                synchronized (obj) {
                    if (kVar == null) {
                        cnVar3 = this.f21104a.f21094b;
                        cnVar3.m22210a(new Status(13, "Transform returned null"));
                    } else if (kVar instanceof C3010ce) {
                        cnVar2 = this.f21104a.f21094b;
                        cnVar2.m22210a(((C3010ce) kVar).m22218b());
                    } else {
                        cnVar = this.f21104a.f21094b;
                        cnVar.m22206a(kVar);
                    }
                }
                return;
            case 1:
                RuntimeException runtimeException = (RuntimeException) message.obj;
                String valueOf = String.valueOf(runtimeException.getMessage());
                Log.e("TransformedResultImpl", valueOf.length() != 0 ? "Runtime exception on the transformation worker thread: ".concat(valueOf) : new String("Runtime exception on the transformation worker thread: "));
                throw runtimeException;
            default:
                int i = message.what;
                StringBuilder sb = new StringBuilder(70);
                sb.append("TransformationResultHandler received unknown message type: ");
                sb.append(i);
                Log.e("TransformedResultImpl", sb.toString());
                return;
        }
    }
}
