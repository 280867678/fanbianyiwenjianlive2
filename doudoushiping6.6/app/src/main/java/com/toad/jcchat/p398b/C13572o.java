package com.toad.jcchat.p398b;

import android.content.Context;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import co.tinode.tinodesdk.model.GroupBean;
import co.tinode.tinodesdk.model.JCCoreUserData;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.toad.jcchat.bean.SearchFriendGroupBean;
import com.toad.jcchat.view.AbstractC13960o;
import java.util.ArrayList;
import okhttp3.AbstractC19999e;
import p477jc.chat.p478a.C18767b;

/* renamed from: com.toad.jcchat.b.o */
/* loaded from: classes5.dex */
public class C13572o implements AbstractC13510ah {

    /* renamed from: a */
    AbstractC13960o f47264a;

    /* renamed from: b */
    AbstractC19999e f47265b;

    /* renamed from: c */
    String f47266c;

    public C13572o(Context context, AbstractC13960o oVar) {
        this.f47264a = oVar;
    }

    @Override // com.toad.jcchat.p398b.AbstractC13510ah
    /* renamed from: a */
    public void mo25961a() {
        AbstractC19999e eVar = this.f47265b;
        if (eVar != null) {
            eVar.mo8428c();
        }
    }

    @Override // com.toad.jcchat.p398b.AbstractC13510ah
    /* renamed from: a */
    public void mo25960a(GroupBean groupBean) {
        C18767b bVar = new C18767b();
        this.f47264a.mo25563a();
        bVar.mo14696a(groupBean.getId(), groupBean.getName(), groupBean.getOwner(), new RequestCallback() { // from class: com.toad.jcchat.b.o.4
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
                C13572o.this.f47264a.mo25559b();
                C13572o.this.f47264a.mo25558b(-1);
                JCCoreApplication.showJcToast(str);
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                C13572o.this.f47264a.mo25559b();
                C13572o.this.f47264a.mo25558b(1);
            }
        });
    }

    @Override // com.toad.jcchat.p398b.AbstractC13510ah
    /* renamed from: a */
    public void mo25959a(JCCoreUserData jCCoreUserData) {
        if (jCCoreUserData != null) {
            C18767b bVar = new C18767b();
            this.f47264a.mo25563a();
            bVar.mo14697a(jCCoreUserData.getId(), new RequestCallback() { // from class: com.toad.jcchat.b.o.2
                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onFailure(int i, String str, ResponseBean responseBean) {
                    JCCoreApplication.showJcToast(str);
                    C13572o.this.f47264a.mo25559b();
                }

                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onSuccess(ResponseBean responseBean) {
                    C13572o.this.f47264a.mo25559b();
                    C13572o.this.f47264a.mo25561a((JCCoreUserData) new Gson().fromJson(responseBean.getData(), new TypeToken<JCCoreUserData>() { // from class: com.toad.jcchat.b.o.2.1
                    }.getType()));
                }
            });
        }
    }

    @Override // com.toad.jcchat.p398b.AbstractC13510ah
    /* renamed from: a */
    public void mo25958a(final String str) {
        mo25961a();
        this.f47265b = new C18767b().mo14690a(str, new RequestCallback() { // from class: com.toad.jcchat.b.o.1
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str2, ResponseBean responseBean) {
                super.onFailure(i, str2, responseBean);
                C13572o.this.f47265b = null;
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                C13572o oVar = C13572o.this;
                oVar.f47265b = null;
                oVar.f47266c = str;
                SearchFriendGroupBean searchFriendGroupBean = (SearchFriendGroupBean) new Gson().fromJson(responseBean.getSource().toString(), new TypeToken<SearchFriendGroupBean>() { // from class: com.toad.jcchat.b.o.1.1
                }.getType());
                ArrayList arrayList = new ArrayList();
                if (!(searchFriendGroupBean.getAppUser() == null || searchFriendGroupBean.getAppUser().getId() == JCCoreInterface.getInstance().getJcCoreUserData().getId())) {
                    arrayList.add(searchFriendGroupBean.getAppUser());
                }
                if (JCCoreInterface.getInstance().getJcAppConfigData().getOpenFriend() == 1 && searchFriendGroupBean.getGroup() != null && !searchFriendGroupBean.getGroup().getTopic().equals(JCCoreInterface.getInstance().getJcAppConfigData().getTopic())) {
                    arrayList.add(searchFriendGroupBean.getGroup());
                }
                C13572o.this.f47264a.mo25560a(arrayList);
            }
        });
    }

    @Override // com.toad.jcchat.p398b.AbstractC13510ah
    /* renamed from: b */
    public void mo25957b() {
        if (!JCCoreHttpInterface.isNull(this.f47266c)) {
            mo25958a(this.f47266c);
        }
    }

    @Override // com.toad.jcchat.p398b.AbstractC13510ah
    /* renamed from: b */
    public void mo25956b(JCCoreUserData jCCoreUserData) {
        C18767b bVar = new C18767b();
        this.f47264a.mo25563a();
        bVar.mo14695a(jCCoreUserData.getId(), jCCoreUserData.getName(), jCCoreUserData.getTinodeIdEncode(), new RequestCallback() { // from class: com.toad.jcchat.b.o.3
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
                C13572o.this.f47264a.mo25559b();
                if (i == 100301 || i == 100306) {
                    C13572o.this.f47264a.mo25562a(i);
                } else {
                    C13572o.this.f47264a.mo25562a(-1);
                }
                JCCoreApplication.showJcToast(str);
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                C13572o.this.f47264a.mo25559b();
                C13572o.this.f47264a.mo25562a(1);
            }
        });
    }
}
