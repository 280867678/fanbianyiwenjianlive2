package com.vivo.push.p420c;

import android.text.TextUtils;
import com.vivo.push.PushClientManager;
import com.vivo.push.PushClientThread;
import com.vivo.push.PushCommand;
import com.vivo.push.p419b.MsgArriveCommand;
import com.vivo.push.p419b.OnMessageReceiveCommand;
import com.vivo.push.p419b.ReporterCommand;
import com.vivo.push.p421d.ClientConfigManagerImpl;
import com.vivo.push.p423f.UnvarnishedMessage;
import com.vivo.push.p424g.C4596ad;
import com.vivo.push.p424g.C4598s;
import java.util.HashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.vivo.push.c.w */
/* loaded from: classes2.dex */
public final class OnMessageReceiveTask extends OnReceiveTask {
    /* JADX INFO: Access modifiers changed from: package-private */
    public OnMessageReceiveTask(PushCommand mVar) {
        super(mVar);
    }

    @Override // com.vivo.push.PushClientTask
    /* renamed from: a */
    protected final void mo5073a(PushCommand mVar) {
        OnMessageReceiveCommand kVar = (OnMessageReceiveCommand) mVar;
        PushClientManager.m5098a().m5095a(new MsgArriveCommand(String.valueOf(kVar.m5368c())));
        if (!ClientConfigManagerImpl.m5316a(this.f19297b).m5318a()) {
            C4598s.m5122d("OnMessageTask", "command  " + mVar + " is ignore by disable push ");
            ReporterCommand tVar = new ReporterCommand(1020L);
            HashMap<String, String> hashMap = new HashMap<>();
            hashMap.put("messageID", String.valueOf(kVar.m5368c()));
            String b = C4596ad.m5211b(this.f19297b, this.f19297b.getPackageName());
            if (!TextUtils.isEmpty(b)) {
                hashMap.put("remoteAppId", b);
            }
            tVar.m5364a(hashMap);
            PushClientManager.m5098a().m5095a(tVar);
        } else if (!PushClientManager.m5098a().m5082e() || m5358a(C4596ad.m5208c(this.f19297b), kVar.m5381a(), kVar.m5367f())) {
            UnvarnishedMessage m_ = kVar.m5380m_();
            if (m_ != null) {
                int b2 = m_.m5239b();
                String a = m_.m5240a();
                C4598s.m5122d("OnMessageTask", "tragetType is " + b2 + " ; target is " + a);
                PushClientThread.m5071a(new RunnableC4591x(this, m_));
                return;
            }
            C4598s.m5133a("OnMessageTask", " message is null");
        } else {
            ReporterCommand tVar2 = new ReporterCommand(1021L);
            HashMap<String, String> hashMap2 = new HashMap<>();
            hashMap2.put("messageID", String.valueOf(kVar.m5368c()));
            String b3 = C4596ad.m5211b(this.f19297b, this.f19297b.getPackageName());
            if (!TextUtils.isEmpty(b3)) {
                hashMap2.put("remoteAppId", b3);
            }
            tVar2.m5364a(hashMap2);
            PushClientManager.m5098a().m5095a(tVar2);
        }
    }
}
