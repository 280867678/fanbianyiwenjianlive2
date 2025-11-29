package com.toad.jcchat.p398b;

import android.content.Context;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import com.toad.jcchat.view.AbstractC13948c;
import p477jc.chat.p478a.AbstractC18766a;
import p477jc.chat.p478a.C18767b;

/* renamed from: com.toad.jcchat.b.a */
/* loaded from: classes5.dex */
public class C13501a implements AbstractC13594s {

    /* renamed from: a */
    AbstractC13948c f47142a;

    /* renamed from: b */
    AbstractC18766a f47143b = new C18767b();

    /* renamed from: c */
    Topic f47144c;

    public C13501a(Context context, AbstractC13948c cVar, Topic topic) {
        this.f47142a = cVar;
        this.f47144c = topic;
    }

    @Override // com.toad.jcchat.p398b.AbstractC13594s
    /* renamed from: a */
    public void mo25947a(final String str) {
        if (this.f47144c != null) {
            this.f47142a.mo25618a();
            this.f47143b.mo14686b(this.f47144c.getGroupId(), null, str, new RequestCallback() { // from class: com.toad.jcchat.b.a.1
                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onFailure(int i, String str2, ResponseBean responseBean) {
                    C13501a.this.f47142a.mo25617b();
                    JCCoreApplication.showJcToast(str2);
                }

                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onSuccess(ResponseBean responseBean) {
                    C13501a aVar = C13501a.this;
                    if (aVar.f47144c != null) {
                        aVar.f47142a.mo25617b();
                        C13501a.this.f47144c.updateVCard(null, str, null);
                        C13501a.this.f47142a.mo25616c();
                        JCCoreApplication.showJcToast("修改成功");
                    }
                }
            });
        }
    }
}
