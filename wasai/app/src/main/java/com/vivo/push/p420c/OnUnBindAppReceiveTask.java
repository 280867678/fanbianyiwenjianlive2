package com.vivo.push.p420c;

import com.vivo.push.PushClientManager;
import com.vivo.push.PushClientThread;
import com.vivo.push.PushCommand;
import com.vivo.push.p419b.OnAppReceiveCommand;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.vivo.push.c.d */
/* loaded from: classes2.dex */
public final class OnUnBindAppReceiveTask extends OnReceiveTask {
    /* JADX INFO: Access modifiers changed from: package-private */
    public OnUnBindAppReceiveTask(PushCommand mVar) {
        super(mVar);
    }

    @Override // com.vivo.push.PushClientTask
    /* renamed from: a */
    protected final void mo5073a(PushCommand mVar) {
        OnAppReceiveCommand gVar = (OnAppReceiveCommand) mVar;
        PushClientManager.m5098a().m5092a(gVar.m5374d(), gVar.m5373e(), new Object[0]);
        PushClientThread.m5071a(new RunnableC4585e(this, gVar));
    }
}
