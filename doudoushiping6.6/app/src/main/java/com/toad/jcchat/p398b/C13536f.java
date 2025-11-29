package com.toad.jcchat.p398b;

import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.SPUtils;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import co.tinode.tinodesdk.model.GroupBean;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.toad.jcchat.view.AbstractC13954i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p477jc.chat.p478a.AbstractC18766a;
import p477jc.chat.p478a.C18767b;

/* renamed from: com.toad.jcchat.b.f */
/* loaded from: classes5.dex */
public class C13536f implements AbstractC13601z {

    /* renamed from: a */
    AbstractC18766a f47189a = new C18767b();

    /* renamed from: b */
    AbstractC13954i f47190b;

    /* renamed from: c */
    List<GroupBean> f47191c;

    public C13536f(AbstractC13954i iVar) {
        this.f47190b = iVar;
        m26007b();
    }

    @Override // com.toad.jcchat.p398b.AbstractC13601z
    /* renamed from: a */
    public List<GroupBean> mo25927a(String str) {
        ArrayList arrayList = new ArrayList();
        if (this.f47191c == null) {
            return arrayList;
        }
        if (JCCoreHttpInterface.isNull(str)) {
            return this.f47191c;
        }
        for (GroupBean groupBean : this.f47191c) {
            if (("" + groupBean.getName()).contains(str)) {
                arrayList.add(groupBean);
            }
        }
        return arrayList;
    }

    @Override // com.toad.jcchat.p398b.AbstractC13601z
    /* renamed from: a */
    public void mo25929a() {
        this.f47189a.mo14692a(new RequestCallback() { // from class: com.toad.jcchat.b.f.1
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                List<GroupBean> list = (List) new Gson().fromJson(responseBean.getData(), new TypeToken<List<GroupBean>>() { // from class: com.toad.jcchat.b.f.1.1
                }.getType());
                Iterator<GroupBean> it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    GroupBean next = it2.next();
                    if (next.getTopic().equals(JCCoreInterface.getInstance().getJcAppConfigData().getTopic())) {
                        list.remove(next);
                        break;
                    }
                }
                C13536f fVar = C13536f.this;
                fVar.f47191c = list;
                fVar.m26006c();
                C13536f.this.f47190b.mo25588b();
            }
        });
    }

    @Override // com.toad.jcchat.p398b.AbstractC13601z
    /* renamed from: a */
    public void mo25928a(GroupBean groupBean) {
        this.f47190b.showWaitDialog();
        this.f47189a.mo14698a(groupBean.getId(), JCCoreInterface.getInstance().getJcCoreUserData().getId(), new RequestCallback() { // from class: com.toad.jcchat.b.f.2
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
                C13536f.this.f47190b.hideWwatDialog();
                JCCoreApplication.showJcToast(str);
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                C13536f.this.f47190b.hideWwatDialog();
                C13536f.this.mo25929a();
            }
        });
    }

    /* renamed from: b */
    public void m26007b() {
        String str = "grouplist_" + JCCoreInterface.getInstance().getJcCoreUserData().getId();
        String str2 = "" + SPUtils.getData(str, "");
        if (!JCCoreHttpInterface.isNull(str2)) {
            this.f47191c = (List) new Gson().fromJson(str2, new TypeToken<List<GroupBean>>() { // from class: com.toad.jcchat.b.f.3
            }.getType());
        }
        List<GroupBean> list = this.f47191c;
        if (list != null) {
            this.f47190b.mo25589a(list);
        }
    }

    /* renamed from: c */
    public void m26006c() {
        if (this.f47191c != null) {
            SPUtils.putData("grouplist_" + JCCoreInterface.getInstance().getJcCoreUserData().getId(), new Gson().toJson(this.f47191c));
        }
    }
}
