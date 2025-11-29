package com.vivo.push.p420c;

import android.text.TextUtils;
import com.vivo.push.PushClientManager;
import com.vivo.push.PushClientThread;
import com.vivo.push.PushCommand;
import com.vivo.push.p419b.OnAppReceiveCommand;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.vivo.push.c.l */
/* loaded from: classes2.dex */
public final class OnBindAppReceiveTask extends OnReceiveTask {
    /* JADX INFO: Access modifiers changed from: package-private */
    public OnBindAppReceiveTask(PushCommand mVar) {
        super(mVar);
    }

    @Override // com.vivo.push.PushClientTask
    /* renamed from: a */
    protected final void mo5073a(PushCommand mVar) {
        OnAppReceiveCommand gVar = (OnAppReceiveCommand) mVar;
        String j_ = gVar.m5391j_();
        PushClientManager.m5098a().m5092a(gVar.m5374d(), gVar.m5373e(), j_);
        if (TextUtils.isEmpty(gVar.m5374d()) && !TextUtils.isEmpty(j_)) {
            PushClientManager.m5098a().m5094a(j_);
        }
        PushClientThread.m5071a(new RunnableC4586m(this, j_, gVar));
    }
}
