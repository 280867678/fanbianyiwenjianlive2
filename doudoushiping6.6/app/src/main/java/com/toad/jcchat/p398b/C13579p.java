package com.toad.jcchat.p398b;

import android.app.Activity;
import android.view.View;
import co.tinode.tinodesdk.AppManager;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import co.tinode.tinodesdk.model.JCCoreUserData;
import co.tinode.tinodesdk.model.TopicData;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.toad.jcchat.C13472a;
import com.toad.jcchat.bean.FriendRequestBean;
import com.toad.jcchat.view.AbstractC13961p;
import com.toad.jcchat.view.MessageActivity;
import p477jc.chat.p478a.AbstractC18766a;
import p477jc.chat.p478a.C18767b;

/* renamed from: com.toad.jcchat.b.p */
/* loaded from: classes5.dex */
public class C13579p implements AbstractC13511ai {

    /* renamed from: a */
    AbstractC13961p f47274a;

    /* renamed from: b */
    Activity f47275b;

    /* renamed from: c */
    AbstractC18766a f47276c = new C18767b();

    /* renamed from: d */
    JCCoreUserData f47277d;

    public C13579p(Activity activity, AbstractC13961p pVar) {
        this.f47275b = activity;
        this.f47274a = pVar;
    }

    @Override // com.toad.jcchat.p398b.AbstractC13511ai
    /* renamed from: a */
    public void mo25955a() {
        if (this.f47277d != null) {
            this.f47274a.mo25557a();
            this.f47276c.mo14687b(this.f47277d.getId(), new RequestCallback() { // from class: com.toad.jcchat.b.p.3
                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onFailure(int i, String str, ResponseBean responseBean) {
                    C13579p.this.f47274a.mo25555b();
                    JCCoreApplication.showJcToast(str);
                }

                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onSuccess(ResponseBean responseBean) {
                    C13579p.this.f47274a.mo25555b();
                    JCCoreApplication.showJcToast("删除成功");
                    C13472a.m26100a().m26039t();
                    Topic topic = Cache.getTinode().getTopic(TopicData.user2Object(C13579p.this.f47277d));
                    if (topic != null) {
                        Cache.getTinode().unregisterTopic(topic);
                    }
                    AppManager.getInst().releaseAcitivitiesByClass(MessageActivity.class);
                    Activity activity = C13579p.this.f47275b;
                    if (activity != null) {
                        activity.finish();
                    }
                }
            });
        }
    }

    @Override // com.toad.jcchat.p398b.AbstractC13511ai
    /* renamed from: a */
    public void mo25954a(final int i, final FriendRequestBean friendRequestBean) {
        this.f47274a.mo25557a();
        this.f47276c.mo14699a(friendRequestBean.getId(), friendRequestBean.getApplicantId(), friendRequestBean.getGroupsId(), i, friendRequestBean.getType(), new RequestCallback() { // from class: com.toad.jcchat.b.p.2
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i2, String str, ResponseBean responseBean) {
                C13579p.this.f47274a.mo25555b();
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                C13579p.this.f47274a.mo25555b();
                int i2 = i;
                if (i2 == 2) {
                    friendRequestBean.setStatus(2);
                    C13579p.this.f47274a.mo25556a(friendRequestBean);
                    C13472a.m26100a().m26039t();
                } else if (i2 == 3) {
                    friendRequestBean.setStatus(3);
                    C13579p.this.f47274a.mo25556a(friendRequestBean);
                }
            }
        });
    }

    @Override // com.toad.jcchat.p398b.AbstractC13511ai
    /* renamed from: a */
    public void mo25953a(final View.OnClickListener onClickListener) {
        JCCoreUserData jCCoreUserData = this.f47277d;
        if (jCCoreUserData != null) {
            this.f47276c.mo14697a(jCCoreUserData.getId(), new RequestCallback() { // from class: com.toad.jcchat.b.p.4
                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onFailure(int i, String str, ResponseBean responseBean) {
                    JCCoreApplication.showJcToast(str);
                }

                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onSuccess(ResponseBean responseBean) {
                    C13579p.this.f47277d = (JCCoreUserData) new Gson().fromJson(responseBean.getData(), new TypeToken<JCCoreUserData>() { // from class: com.toad.jcchat.b.p.4.1
                    }.getType());
                    C13472a.m26100a().m26080a(C13579p.this.f47277d);
                    C13579p pVar = C13579p.this;
                    pVar.f47274a.mo25554b(pVar.f47277d);
                    View.OnClickListener onClickListener2 = onClickListener;
                    if (onClickListener2 != null) {
                        onClickListener2.onClick(null);
                    }
                }
            });
        }
    }

    @Override // com.toad.jcchat.p398b.AbstractC13511ai
    /* renamed from: a */
    public void mo25952a(String str) {
        this.f47276c.mo14681c(str, new RequestCallback() { // from class: com.toad.jcchat.b.p.1
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str2, ResponseBean responseBean) {
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                C13579p.this.f47277d = (JCCoreUserData) new Gson().fromJson(responseBean.getData(), new TypeToken<JCCoreUserData>() { // from class: com.toad.jcchat.b.p.1.1
                }.getType());
                C13472a.m26100a().m26080a(C13579p.this.f47277d);
                C13472a.m26100a().m26062b(C13579p.this.f47277d);
                C13579p pVar = C13579p.this;
                pVar.f47274a.mo25554b(pVar.f47277d);
            }
        });
    }
}
