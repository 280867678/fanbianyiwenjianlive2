package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.k;
import com.google.android.gms.internal.base.o;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class p2 extends o {

    /* renamed from: b  reason: collision with root package name */
    private final /* synthetic */ n2 f5868b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(n2 n2Var, Looper looper) {
        super(looper);
        this.f5868b = n2Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Object obj;
        n2 n2Var;
        n2 n2Var2;
        n2 n2Var3;
        int i = message.what;
        if (i == 0) {
            k<?> kVar = (k) message.obj;
            obj = this.f5868b.e;
            synchronized (obj) {
                if (kVar == null) {
                    n2Var3 = this.f5868b.f5857b;
                    n2Var3.a(new Status(13, "Transform returned null"));
                } else if (kVar instanceof e2) {
                    n2Var2 = this.f5868b.f5857b;
                    n2Var2.a(((e2) kVar).e());
                } else {
                    n2Var = this.f5868b.f5857b;
                    n2Var.a(kVar);
                }
            }
        } else if (i != 1) {
            StringBuilder sb = new StringBuilder(70);
            sb.append("TransformationResultHandler received unknown message type: ");
            sb.append(i);
            Log.e("TransformedResultImpl", sb.toString());
        } else {
            RuntimeException runtimeException = (RuntimeException) message.obj;
            String valueOf = String.valueOf(runtimeException.getMessage());
            Log.e("TransformedResultImpl", valueOf.length() != 0 ? "Runtime exception on the transformation worker thread: ".concat(valueOf) : new String("Runtime exception on the transformation worker thread: "));
            throw runtimeException;
        }
    }
}
