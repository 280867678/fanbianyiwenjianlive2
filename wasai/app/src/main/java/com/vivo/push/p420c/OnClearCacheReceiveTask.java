package com.vivo.push.p420c;

import com.vivo.push.PushCommand;
import com.vivo.push.p424g.C4598s;
import com.vivo.push.p424g.SystemCache;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.vivo.push.c.o */
/* loaded from: classes2.dex */
public final class OnClearCacheReceiveTask extends OnReceiveTask {
    /* JADX INFO: Access modifiers changed from: package-private */
    public OnClearCacheReceiveTask(PushCommand mVar) {
        super(mVar);
    }

    @Override // com.vivo.push.PushClientTask
    /* renamed from: a */
    protected final void mo5073a(PushCommand mVar) {
        C4598s.m5122d("OnClearCacheTask", "delete push info " + this.f19297b.getPackageName());
        SystemCache.m5218b(this.f19297b).m5219a();
    }
}
