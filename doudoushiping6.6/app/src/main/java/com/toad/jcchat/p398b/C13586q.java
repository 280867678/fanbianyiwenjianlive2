package com.toad.jcchat.p398b;

import android.app.Activity;
import android.content.Intent;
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
import com.toad.jcchat.view.AbstractC13962q;
import com.toad.jcchat.view.FriendRequestListActivity;
import com.toad.jcchat.view.MessageActivity;
import p477jc.chat.p478a.AbstractC18766a;
import p477jc.chat.p478a.C18767b;

/* renamed from: com.toad.jcchat.b.q */
/* loaded from: classes5.dex */
public class C13586q implements AbstractC13512aj {

    /* renamed from: a */
    AbstractC13962q f47287a;

    /* renamed from: b */
    Activity f47288b;

    /* renamed from: c */
    AbstractC18766a f47289c = new C18767b();

    /* renamed from: d */
    JCCoreUserData f47290d;

    public C13586q(Activity activity, AbstractC13962q qVar) {
        this.f47288b = activity;
        this.f47287a = qVar;
    }

    @Override // com.toad.jcchat.p398b.AbstractC13512aj
    /* renamed from: a */
    public void mo25951a() {
        if (this.f47290d != null) {
            this.f47287a.mo25553a();
            this.f47289c.mo14687b(this.f47290d.getId(), new RequestCallback() { // from class: com.toad.jcchat.b.q.2
                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onFailure(int i, String str, ResponseBean responseBean) {
                    C13586q.this.f47287a.mo25552b();
                    JCCoreApplication.showJcToast(str);
                }

                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onSuccess(ResponseBean responseBean) {
                    C13586q.this.f47287a.mo25552b();
                    JCCoreApplication.showJcToast("删除成功");
                    C13472a.m26100a().m26039t();
                    Topic topic = Cache.getTinode().getTopic(TopicData.user2Object(C13586q.this.f47290d));
                    if (topic != null) {
                        Cache.getTinode().unregisterTopic(topic);
                    }
                    AppManager.getInst().releaseAcitivitiesByClass(MessageActivity.class);
                    Activity activity = C13586q.this.f47288b;
                    if (activity != null) {
                        activity.finish();
                    }
                }
            });
        }
    }

    @Override // com.toad.jcchat.p398b.AbstractC13512aj
    /* renamed from: a */
    public void mo25950a(long j) {
        this.f47289c.mo14697a(j, new RequestCallback() { // from class: com.toad.jcchat.b.q.1
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                C13586q.this.f47290d = (JCCoreUserData) new Gson().fromJson(responseBean.getData(), new TypeToken<JCCoreUserData>() { // from class: com.toad.jcchat.b.q.1.1
                }.getType());
                C13472a.m26100a().m26080a(C13586q.this.f47290d);
                C13472a.m26100a().m26062b(C13586q.this.f47290d);
                C13586q qVar = C13586q.this;
                qVar.f47287a.mo25551b(qVar.f47290d);
            }
        });
    }

    @Override // com.toad.jcchat.p398b.AbstractC13512aj
    /* renamed from: a */
    public void mo25949a(final View.OnClickListener onClickListener) {
        JCCoreUserData jCCoreUserData = this.f47290d;
        if (jCCoreUserData != null) {
            this.f47289c.mo14697a(jCCoreUserData.getId(), new RequestCallback() { // from class: com.toad.jcchat.b.q.4
                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onFailure(int i, String str, ResponseBean responseBean) {
                    JCCoreApplication.showJcToast(str);
                }

                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onSuccess(ResponseBean responseBean) {
                    C13586q.this.f47290d = (JCCoreUserData) new Gson().fromJson(responseBean.getData(), new TypeToken<JCCoreUserData>() { // from class: com.toad.jcchat.b.q.4.1
                    }.getType());
                    C13472a.m26100a().m26080a(C13586q.this.f47290d);
                    C13586q qVar = C13586q.this;
                    qVar.f47287a.mo25551b(qVar.f47290d);
                    View.OnClickListener onClickListener2 = onClickListener;
                    if (onClickListener2 != null) {
                        onClickListener2.onClick(null);
                    }
                }
            });
        }
    }

    @Override // com.toad.jcchat.p398b.AbstractC13512aj
    /* renamed from: b */
    public void mo25948b() {
        if (this.f47290d != null) {
            this.f47287a.mo25553a();
            this.f47289c.mo14695a(this.f47290d.getId(), this.f47290d.getName(), this.f47290d.getTinodeIdEncode(), new RequestCallback() { // from class: com.toad.jcchat.b.q.3
                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onFailure(int i, String str, ResponseBean responseBean) {
                    Activity activity;
                    C13586q.this.f47287a.mo25552b();
                    JCCoreApplication.showJcToast(str);
                    if (i == 100306 && (activity = C13586q.this.f47288b) != null && !activity.isFinishing() && !C13586q.this.f47288b.isDestroyed()) {
                        C13586q.this.f47288b.startActivity(new Intent(C13586q.this.f47288b, FriendRequestListActivity.class));
                        C13586q.this.f47288b.finish();
                    }
                }

                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onSuccess(ResponseBean responseBean) {
                    C13586q.this.f47287a.mo25552b();
                    C13586q.this.f47290d.setApplyCount(1);
                    C13586q qVar = C13586q.this;
                    qVar.f47287a.mo25551b(qVar.f47290d);
                    JCCoreApplication.showJcToast("已发送请求");
                }
            });
        }
    }
}
