package com.umeng.weixin.handler;

import com.umeng.weixin.p432a.AbstractC16521b;
import com.umeng.weixin.p432a.AbstractC16522c;
import com.umeng.weixin.p432a.AbstractC16525f;
import com.umeng.weixin.p432a.C16529j;
import com.umeng.weixin.p432a.C16531l;

/* renamed from: com.umeng.weixin.handler.l */
/* loaded from: classes5.dex */
class C16543l implements AbstractC16525f {

    /* renamed from: a */
    final /* synthetic */ UmengWXHandler f51952a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C16543l(UmengWXHandler umengWXHandler) {
        this.f51952a = umengWXHandler;
    }

    @Override // com.umeng.weixin.p432a.AbstractC16525f
    /* renamed from: a */
    public void mo22420a(AbstractC16521b bVar) {
    }

    @Override // com.umeng.weixin.p432a.AbstractC16525f
    /* renamed from: a */
    public void mo22419a(AbstractC16522c cVar) {
        int a = cVar.mo22469a();
        if (a == 1) {
            this.f51952a.m22459a((C16529j) cVar);
        } else if (a == 2) {
            this.f51952a.m22458a((C16531l) cVar);
        }
    }
}
