package com.vivo.push.p420c;

import com.vivo.push.PushClientManager;
import com.vivo.push.PushClientTask;
import com.vivo.push.PushCommand;
import com.vivo.push.p418a.CommandBridge;
import com.vivo.push.p419b.BaseAppCommand;
import com.vivo.push.p419b.ConnectConfigUpdateCommand;
import com.vivo.push.p423f.PushPackageInfo;
import com.vivo.push.p424g.OperateUtil;
import com.vivo.push.p424g.PushPackageUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.vivo.push.c.i */
/* loaded from: classes2.dex */
public final class UnbindAppSendCommandTask extends PushClientTask {
    /* JADX INFO: Access modifiers changed from: package-private */
    public UnbindAppSendCommandTask(PushCommand mVar) {
        super(mVar);
    }

    @Override // com.vivo.push.PushClientTask
    /* renamed from: a */
    protected final void mo5073a(PushCommand mVar) {
        BaseAppCommand aVar = (BaseAppCommand) mVar;
        PushPackageInfo a = PushPackageUtils.m5116a(this.f19297b);
        if (a == null) {
            PushClientManager.m5098a().m5092a(aVar.m5394i_(), 1005, new Object[0]);
            return;
        }
        String a2 = a.m5235a();
        if (a.m5228c()) {
            PushClientManager.m5098a().m5092a(aVar.m5394i_(), 1004, new Object[0]);
            mVar = new ConnectConfigUpdateCommand();
        } else {
            int a3 = OperateUtil.m5117a(aVar);
            if (a3 != 0) {
                PushClientManager.m5098a().m5092a(aVar.m5394i_(), a3, new Object[0]);
                return;
            }
        }
        CommandBridge.m5397a(this.f19297b, a2, mVar);
    }
}
