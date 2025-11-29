package com.vivo.push.p420c;

import com.vivo.push.PushClientManager;
import com.vivo.push.PushClientThread;
import com.vivo.push.PushCommand;
import com.vivo.push.p419b.OnTagsReceiveCommand;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.vivo.push.c.ag */
/* loaded from: classes2.dex */
final class OnSetTagsReceiveTask extends OnReceiveTask {
    /* JADX INFO: Access modifiers changed from: package-private */
    public OnSetTagsReceiveTask(PushCommand mVar) {
        super(mVar);
    }

    @Override // com.vivo.push.PushClientTask
    /* renamed from: a */
    protected final void mo5073a(PushCommand mVar) {
        OnTagsReceiveCommand pVar = (OnTagsReceiveCommand) mVar;
        ArrayList<String> a = pVar.m5372a();
        List<String> p_ = pVar.m5371p_();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int e = pVar.m5373e();
        String d = pVar.m5374d();
        if (a != null) {
            for (String str : a) {
                if (str.startsWith("ali/")) {
                    arrayList2.add(str.replace("ali/", ""));
                } else if (str.startsWith("tag/")) {
                    arrayList.add(str.replace("tag/", ""));
                }
            }
        }
        if (p_ != null) {
            for (String str2 : p_) {
                if (str2.startsWith("ali/")) {
                    arrayList4.add(str2.replace("ali/", ""));
                } else if (str2.startsWith("tag/")) {
                    arrayList3.add(str2.replace("tag/", ""));
                }
            }
        }
        if (arrayList.size() > 0 || arrayList3.size() > 0) {
            if (arrayList.size() > 0) {
                PushClientManager.m5098a().m5091a(arrayList);
            }
            PushClientManager.m5098a().m5093a(pVar.m5374d(), arrayList3.size() > 0 ? 10000 : e);
            PushClientThread.m5071a(new RunnableC4583b(this, e, arrayList, arrayList3, d));
        }
        if (arrayList2.size() > 0 || arrayList4.size() > 0) {
            if (arrayList2.size() > 0) {
                PushClientManager.m5098a().m5089b((String) arrayList2.get(0));
            }
            PushClientManager.m5098a().m5093a(pVar.m5374d(), e);
            PushClientThread.m5071a(new RunnableC4584c(this, e, arrayList2, arrayList4, d));
        }
    }
}
