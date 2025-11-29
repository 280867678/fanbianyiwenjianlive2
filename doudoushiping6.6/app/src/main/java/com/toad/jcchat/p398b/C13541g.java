package com.toad.jcchat.p398b;

import android.content.Context;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import co.tinode.tinodesdk.model.GroupMenberBean;
import com.toad.jcchat.view.AbstractC13955j;
import java.util.ArrayList;
import java.util.List;
import p477jc.chat.p478a.AbstractC18766a;
import p477jc.chat.p478a.C18767b;

/* renamed from: com.toad.jcchat.b.g */
/* loaded from: classes5.dex */
public class C13541g implements AbstractC13503aa {

    /* renamed from: a */
    AbstractC13955j f47196a;

    /* renamed from: b */
    AbstractC18766a f47197b = new C18767b();

    /* renamed from: c */
    Topic f47198c;

    public C13541g(Context context, AbstractC13955j jVar, Topic topic) {
        this.f47196a = jVar;
        this.f47198c = topic;
    }

    @Override // com.toad.jcchat.p398b.AbstractC13503aa
    /* renamed from: a */
    public List<GroupMenberBean> mo26004a(String str) {
        Topic topic = this.f47198c;
        if (topic == null) {
            return new ArrayList();
        }
        List<GroupMenberBean> menberNormal = topic.getMenberNormal();
        if (JCCoreHttpInterface.isNull(str)) {
            return menberNormal;
        }
        ArrayList arrayList = new ArrayList();
        for (GroupMenberBean groupMenberBean : menberNormal) {
            if (("" + groupMenberBean.getName()).contains(str)) {
                arrayList.add(groupMenberBean);
            }
        }
        return arrayList;
    }

    @Override // com.toad.jcchat.p398b.AbstractC13503aa
    /* renamed from: a */
    public void mo26005a(long j, final Long[] lArr) {
        this.f47196a.mo25585c();
        this.f47197b.mo14694a(j, lArr, 2, new RequestCallback() { // from class: com.toad.jcchat.b.g.1
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
                C13541g.this.f47196a.mo25584d();
                JCCoreApplication.showJcToast(str);
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                if (C13541g.this.f47198c != null) {
                    for (Long l : lArr) {
                        C13541g.this.f47198c.setMenberMgr(l.longValue(), 2);
                    }
                    C13541g.this.f47198c.noteRead();
                }
                C13541g.this.f47196a.mo25584d();
                C13541g.this.f47196a.mo25586b();
            }
        });
    }
}
