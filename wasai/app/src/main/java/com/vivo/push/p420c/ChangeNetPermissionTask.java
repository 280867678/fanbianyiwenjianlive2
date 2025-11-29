package com.vivo.push.p420c;

import com.vivo.push.PushClientTask;
import com.vivo.push.PushCommand;
import com.vivo.push.p418a.CommandBridge;
import com.vivo.push.p419b.ChangeNetPermissionCommand;
import com.vivo.push.p419b.DefaultCommand;
import com.vivo.push.p419b.StopServiceCommand;
import com.vivo.push.p423f.PushPackageInfo;
import com.vivo.push.p424g.PushPackageUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.vivo.push.c.j */
/* loaded from: classes2.dex */
public final class ChangeNetPermissionTask extends PushClientTask {
    /* JADX INFO: Access modifiers changed from: package-private */
    public ChangeNetPermissionTask(PushCommand mVar) {
        super(mVar);
    }

    @Override // com.vivo.push.PushClientTask
    /* renamed from: a */
    protected final void mo5073a(PushCommand mVar) {
        boolean z;
        PushPackageInfo a = PushPackageUtils.m5116a(this.f19297b);
        try {
            if (((ChangeNetPermissionCommand) mVar).m5393a()) {
                z = OnChangePushStatusReceiveTask.m5351a(this.f19297b);
            } else {
                z = OnChangePushStatusReceiveTask.m5350b(this.f19297b);
            }
            if (z) {
                PushPackageInfo a2 = PushPackageUtils.m5116a(this.f19297b);
                if (a == null || a2 == null || a2.m5235a() == null || !a2.m5235a().equals(a.m5235a())) {
                    if (!(a == null || a.m5235a() == null)) {
                        CommandBridge.m5397a(this.f19297b, a.m5235a(), new StopServiceCommand(a.m5235a()));
                    }
                    if (a2 != null && a2.m5235a() != null) {
                        CommandBridge.m5397a(this.f19297b, a2.m5235a(), new DefaultCommand());
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
