package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.api.AbstractC2727k;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.base.HandlerC3051o;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.cp */
/* loaded from: classes.dex */
public final class HandlerC2658cp extends HandlerC3051o {

    /* renamed from: a */
    private final /* synthetic */ C2656cn f19078a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC2658cp(C2656cn cnVar, Looper looper) {
        super(looper);
        this.f19078a = cnVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Object obj;
        C2656cn cnVar;
        C2656cn cnVar2;
        C2656cn cnVar3;
        switch (message.what) {
            case 0:
                AbstractC2727k<?> kVar = (AbstractC2727k) message.obj;
                obj = this.f19078a.f19071e;
                synchronized (obj) {
                    if (kVar == null) {
                        cnVar3 = this.f19078a.f19068b;
                        cnVar3.m19625a(new Status(13, "Transform returned null"));
                    } else if (kVar instanceof C2647ce) {
                        cnVar2 = this.f19078a.f19068b;
                        cnVar2.m19625a(((C2647ce) kVar).m19633b());
                    } else {
                        cnVar = this.f19078a.f19068b;
                        cnVar.m19621a(kVar);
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
