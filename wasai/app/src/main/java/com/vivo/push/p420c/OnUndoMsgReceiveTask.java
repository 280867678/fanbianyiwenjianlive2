package com.vivo.push.p420c;

import android.content.Context;
import android.text.TextUtils;
import com.vivo.push.PushClientManager;
import com.vivo.push.PushCommand;
import com.vivo.push.p419b.OnUndoMsgReceiveCommand;
import com.vivo.push.p419b.ReporterCommand;
import com.vivo.push.p424g.C4596ad;
import com.vivo.push.p424g.C4598s;
import com.vivo.push.p424g.ClientReportUtil;
import com.vivo.push.p424g.NotifyAdapterUtil;
import java.util.HashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.vivo.push.c.f */
/* loaded from: classes2.dex */
public final class OnUndoMsgReceiveTask extends OnReceiveTask {
    /* JADX INFO: Access modifiers changed from: package-private */
    public OnUndoMsgReceiveTask(PushCommand mVar) {
        super(mVar);
    }

    @Override // com.vivo.push.PushClientTask
    /* renamed from: a */
    protected final void mo5073a(PushCommand mVar) {
        OnUndoMsgReceiveCommand qVar = (OnUndoMsgReceiveCommand) mVar;
        if (!PushClientManager.m5098a().m5082e() || m5358a(C4596ad.m5208c(this.f19297b), qVar.m5369q_(), qVar.m5367f())) {
            boolean a = NotifyAdapterUtil.m5199a(this.f19297b, qVar.m5370a());
            C4598s.m5122d("OnUndoMsgTask", "undo message " + qVar.m5370a() + ", " + a);
            if (a) {
                Context context = this.f19297b;
                C4598s.m5127b(context, "回收client通知成功, 上报埋点 1031, messageId = " + qVar.m5370a());
                ClientReportUtil.m5170a(this.f19297b, qVar.m5370a(), 1031L);
                return;
            }
            C4598s.m5122d("OnUndoMsgTask", "undo message fail，messageId = " + qVar.m5370a());
            Context context2 = this.f19297b;
            C4598s.m5124c(context2, "回收client通知失败，messageId = " + qVar.m5370a());
            return;
        }
        C4598s.m5122d("OnUndoMsgTask", " vertify msg is error ");
        ReporterCommand tVar = new ReporterCommand(1021L);
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("messageID", String.valueOf(qVar.m5368c()));
        String b = C4596ad.m5211b(this.f19297b, this.f19297b.getPackageName());
        if (!TextUtils.isEmpty(b)) {
            hashMap.put("remoteAppId", b);
        }
        tVar.m5364a(hashMap);
        PushClientManager.m5098a().m5095a(tVar);
    }
}
