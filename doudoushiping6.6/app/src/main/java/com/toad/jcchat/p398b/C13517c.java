package com.toad.jcchat.p398b;

import android.content.Context;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import co.tinode.tinodesdk.model.GroupMenberBean;
import co.tinode.tinodesdk.model.JCCoreUserData;
import com.toad.jcchat.C13472a;
import com.toad.jcchat.view.AbstractC13950e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p477jc.chat.p478a.AbstractC18766a;
import p477jc.chat.p478a.C18767b;

/* renamed from: com.toad.jcchat.b.c */
/* loaded from: classes5.dex */
public class C13517c implements AbstractC13596u {

    /* renamed from: a */
    AbstractC13950e f47163a;

    /* renamed from: b */
    AbstractC18766a f47164b = new C18767b();

    /* renamed from: c */
    List<JCCoreUserData> f47165c;

    public C13517c(Context context, AbstractC13950e eVar, Topic topic) {
        this.f47163a = eVar;
        if (topic.getMenberCount() > 0) {
            m26010a(topic.getMenberList());
        }
    }

    @Override // com.toad.jcchat.p398b.AbstractC13596u
    /* renamed from: a */
    public List<JCCoreUserData> mo25941a(String str) {
        ArrayList arrayList = new ArrayList();
        if (this.f47165c == null) {
            return arrayList;
        }
        if (JCCoreHttpInterface.isNull(str)) {
            return this.f47165c;
        }
        for (JCCoreUserData jCCoreUserData : this.f47165c) {
            if (!("" + jCCoreUserData.getNickname()).contains(str)) {
                if (("" + jCCoreUserData.getName()).contains(str)) {
                }
            }
            arrayList.add(jCCoreUserData);
        }
        return arrayList;
    }

    @Override // com.toad.jcchat.p398b.AbstractC13596u
    /* renamed from: a */
    public void mo25942a(long j, Long[] lArr) {
        this.f47163a.mo25603c();
        this.f47164b.mo14693a(j, lArr, new RequestCallback() { // from class: com.toad.jcchat.b.c.1
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
                C13517c.this.f47163a.mo25602d();
                JCCoreApplication.showJcToast(str);
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                C13517c.this.f47163a.mo25602d();
                C13517c.this.f47163a.mo25604b();
            }
        });
    }

    /* renamed from: a */
    public void m26010a(List<GroupMenberBean> list) {
        List<JCCoreUserData> j = C13472a.m26100a().m26049j();
        ArrayList arrayList = new ArrayList();
        for (JCCoreUserData jCCoreUserData : j) {
            boolean z = false;
            Iterator<GroupMenberBean> it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (it2.next().getId() == jCCoreUserData.getId()) {
                        z = true;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (!z) {
                arrayList.add(jCCoreUserData);
            }
        }
        this.f47165c = arrayList;
    }
}
