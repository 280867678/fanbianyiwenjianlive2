package com.vivo.push.p420c;

import com.vivo.push.PushClientThread;
import com.vivo.push.PushCommand;
import com.vivo.push.p419b.OnListTagReceiveCommand;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.vivo.push.c.s */
/* loaded from: classes2.dex */
public final class OnListTagReceiveTask extends OnReceiveTask {
    /* JADX INFO: Access modifiers changed from: package-private */
    public OnListTagReceiveTask(PushCommand mVar) {
        super(mVar);
    }

    @Override // com.vivo.push.PushClientTask
    /* renamed from: a */
    protected final void mo5073a(PushCommand mVar) {
        PushClientThread.m5071a(new RunnableC4589t(this, (OnListTagReceiveCommand) mVar));
    }
}
