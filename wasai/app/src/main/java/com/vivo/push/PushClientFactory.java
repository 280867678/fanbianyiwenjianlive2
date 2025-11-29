package com.vivo.push;

import com.vivo.push.p420c.PushClientTaskFactory;

/* renamed from: com.vivo.push.g */
/* loaded from: classes2.dex */
public final class PushClientFactory implements IPushClientFactory {

    /* renamed from: a */
    private PushClientTaskFactory f19193a = new PushClientTaskFactory();

    @Override // com.vivo.push.IPushClientFactory
    /* renamed from: a */
    public final PushClientTask mo5226a(PushCommand mVar) {
        return PushClientTaskFactory.m5354a(mVar);
    }
}
