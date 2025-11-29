package com.vivo.push.p420c;

import com.vivo.push.PushClientTask;
import com.vivo.push.PushCommand;
import com.vivo.push.p421d.ClientConfigManagerImpl;
import com.vivo.push.p424g.C4598s;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.vivo.push.c.k */
/* loaded from: classes2.dex */
public final class InitTask extends PushClientTask {
    /* JADX INFO: Access modifiers changed from: package-private */
    public InitTask(PushCommand mVar) {
        super(mVar);
    }

    @Override // com.vivo.push.PushClientTask
    /* renamed from: a */
    protected final void mo5073a(PushCommand mVar) {
        C4598s.m5129a(ClientConfigManagerImpl.m5316a(this.f19297b).m5312e());
    }
}
