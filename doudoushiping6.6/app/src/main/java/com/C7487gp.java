package com;

import android.os.Handler;
import android.os.Message;

/* compiled from: ۢۢۢۢۖۢۢۢۢۢۖۖۢۖۢۢۖۖۖۖۢۖۢۢۖۖۖۖۢۢ */
/* renamed from: com.gp */
/* loaded from: classes6.dex */
public final class C7487gp implements Handler.Callback {
    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            return false;
        }
        ((AbstractC2394aN) message.obj).mo67800e();
        return true;
    }
}
