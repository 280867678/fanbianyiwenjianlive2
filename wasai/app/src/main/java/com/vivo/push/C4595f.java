package com.vivo.push;

import android.os.Handler;
import android.os.Message;
import com.vivo.push.p424g.C4598s;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: IPCManager.java */
/* renamed from: com.vivo.push.f */
/* loaded from: classes2.dex */
public final class C4595f implements Handler.Callback {

    /* renamed from: a */
    final /* synthetic */ IPCManager f19158a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4595f(IPCManager eVar) {
        this.f19158a = eVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        AtomicInteger atomicInteger;
        AtomicInteger atomicInteger2;
        if (message == null) {
            C4598s.m5133a("AidlManager", "handleMessage error : msg is null");
            return false;
        }
        switch (message.what) {
            case 1:
                C4598s.m5133a("AidlManager", "In connect, bind core service time out");
                atomicInteger = this.f19158a.f19150f;
                if (atomicInteger.get() != 2) {
                    return true;
                }
                this.f19158a.m5291a(1);
                return true;
            case 2:
                atomicInteger2 = this.f19158a.f19150f;
                if (atomicInteger2.get() == 4) {
                    this.f19158a.m5281f();
                }
                this.f19158a.m5291a(1);
                return true;
            default:
                C4598s.m5126b("AidlManager", "unknow msg what [" + message.what + "]");
                return true;
        }
    }
}
