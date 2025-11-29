package com.toad.jcchat.p398b;

import android.content.Context;
import android.util.Log;
import co.tinode.tinodesdk.AppManager;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.PromisedReply;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import co.tinode.tinodesdk.model.GroupBean;
import co.tinode.tinodesdk.model.GroupMenberBean;
import co.tinode.tinodesdk.model.JCCoreUserData;
import co.tinode.tinodesdk.model.PromisedMessage;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.toad.jcchat.C13472a;
import com.toad.jcchat.view.AbstractC13953h;
import com.toad.jcchat.view.GroupDetailActivity;
import com.toad.jcchat.view.MessageActivity;
import java.util.ArrayList;
import java.util.List;
import p477jc.chat.p478a.AbstractC18766a;
import p477jc.chat.p478a.C18767b;

/* renamed from: com.toad.jcchat.b.e */
/* loaded from: classes5.dex */
public class C13523e implements AbstractC13600y {

    /* renamed from: a */
    AbstractC13953h f47173a;

    /* renamed from: b */
    Topic f47174b;

    /* renamed from: c */
    AbstractC18766a f47175c = new C18767b();

    public C13523e(Context context, AbstractC13953h hVar, Topic topic) {
        this.f47173a = hVar;
        this.f47174b = topic;
        this.f47174b.loadCacheGroupMeta();
    }

    @Override // com.toad.jcchat.p398b.AbstractC13600y
    /* renamed from: a */
    public void mo25936a() {
        Topic topic = this.f47174b;
        if (topic != null) {
            this.f47175c.mo14684b(topic.getName(), new RequestCallback() { // from class: com.toad.jcchat.b.e.1
                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onFailure(int i, String str, ResponseBean responseBean) {
                }

                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onSuccess(ResponseBean responseBean) {
                    GroupBean groupBean = (GroupBean) new Gson().fromJson(responseBean.getData(), new TypeToken<GroupBean>() { // from class: com.toad.jcchat.b.e.1.1
                    }.getType());
                    C13523e.this.f47174b.setGroupDetail(groupBean);
                    Topic topic2 = C13523e.this.f47174b;
                    topic2.updateVCard("" + groupBean.getId(), groupBean.getName(), groupBean.getLogo());
                    C13523e.this.f47173a.mo25593c();
                    C13523e.this.mo25932b();
                }
            });
        }
    }

    @Override // com.toad.jcchat.p398b.AbstractC13600y
    /* renamed from: a */
    public void mo25935a(long j) {
        this.f47173a.mo25591e();
        this.f47175c.mo14697a(j, new RequestCallback() { // from class: com.toad.jcchat.b.e.8
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
                JCCoreApplication.showJcToast(str);
                C13523e.this.f47173a.mo25590f();
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                JCCoreUserData jCCoreUserData = (JCCoreUserData) new Gson().fromJson(responseBean.getData(), new TypeToken<JCCoreUserData>() { // from class: com.toad.jcchat.b.e.8.1
                }.getType());
                C13472a.m26100a().m26080a(jCCoreUserData);
                C13523e.this.f47173a.mo25594a(jCCoreUserData);
            }
        });
    }

    @Override // com.toad.jcchat.p398b.AbstractC13600y
    /* renamed from: a */
    public void mo25934a(GroupMenberBean groupMenberBean) {
        if (this.f47174b != null) {
            this.f47173a.mo25591e();
            this.f47175c.mo14698a(this.f47174b.getGroupId(), groupMenberBean.getId(), new RequestCallback() { // from class: com.toad.jcchat.b.e.7
                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onFailure(int i, String str, ResponseBean responseBean) {
                    C13523e.this.f47173a.mo25590f();
                }

                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onSuccess(ResponseBean responseBean) {
                    C13523e.this.mo25932b();
                    Topic topic = C13523e.this.f47174b;
                    if (topic != null) {
                        topic.noteRead();
                    }
                }
            });
        }
    }

    @Override // com.toad.jcchat.p398b.AbstractC13600y
    /* renamed from: a */
    public void mo25933a(String str) {
        this.f47173a.mo25591e();
        this.f47175c.uploadFile(str, new RequestCallback() { // from class: com.toad.jcchat.b.e.6
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str2, ResponseBean responseBean) {
                C13523e.this.f47173a.mo25590f();
                JCCoreApplication.showJcToast(str2);
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(final ResponseBean responseBean) {
                C13523e eVar = C13523e.this;
                Topic topic = eVar.f47174b;
                if (topic != null) {
                    eVar.f47175c.mo14686b(topic.getGroupId(), responseBean.getData(), null, new RequestCallback() { // from class: com.toad.jcchat.b.e.6.1
                        @Override // co.tinode.tinodesdk.http.RequestCallback
                        public void onFailure(int i, String str2, ResponseBean responseBean2) {
                            C13523e.this.f47173a.mo25590f();
                            JCCoreApplication.showJcToast(str2);
                        }

                        @Override // co.tinode.tinodesdk.http.RequestCallback
                        public void onSuccess(ResponseBean responseBean2) {
                            C13523e.this.f47173a.mo25590f();
                            Topic topic2 = C13523e.this.f47174b;
                            if (topic2 != null) {
                                topic2.updateVCard(null, null, responseBean.getData());
                                C13523e.this.f47173a.mo25593c();
                                JCCoreApplication.showJcToast("修改成功");
                            }
                        }
                    });
                }
            }
        });
    }

    @Override // com.toad.jcchat.p398b.AbstractC13600y
    /* renamed from: b */
    public void mo25932b() {
        Topic topic = this.f47174b;
        if (topic == null) {
            this.f47173a.mo25590f();
        } else {
            this.f47175c.mo14700a(topic.getGroupId(), 0, new RequestCallback() { // from class: com.toad.jcchat.b.e.2
                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onFailure(int i, String str, ResponseBean responseBean) {
                    C13523e.this.f47173a.mo25590f();
                }

                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onSuccess(ResponseBean responseBean) {
                    C13523e.this.f47173a.mo25590f();
                    List<GroupMenberBean> list = (List) new Gson().fromJson(responseBean.getData(), new TypeToken<List<GroupMenberBean>>() { // from class: com.toad.jcchat.b.e.2.1
                    }.getType());
                    Topic topic2 = C13523e.this.f47174b;
                    if (topic2 != null) {
                        topic2.setMenberList(list);
                    }
                    C13523e.this.f47173a.mo25592d();
                }
            });
        }
    }

    @Override // com.toad.jcchat.p398b.AbstractC13600y
    /* renamed from: c */
    public void mo25931c() {
        if (this.f47174b != null) {
            this.f47173a.mo25591e();
            this.f47174b.del().thenApply(new PromisedReply.SuccessListener<PromisedMessage>() { // from class: com.toad.jcchat.b.e.3
                /* renamed from: a */
                public PromisedReply<PromisedMessage> onSuccess(PromisedMessage promisedMessage) {
                    Log.e("删除群组结果", "成功");
                    C13523e.this.m26009d();
                    return null;
                }
            }, new PromisedReply.FailureListener<PromisedMessage>() { // from class: com.toad.jcchat.b.e.4
                @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
                public <E extends Exception> PromisedReply<PromisedMessage> onFailure(E e) {
                    Log.e("删除群组结果", "失败" + e.getMessage());
                    C13523e.this.m26009d();
                    C13523e.this.f47173a.mo25590f();
                    return null;
                }
            });
        }
    }

    /* renamed from: d */
    public void m26009d() {
        Topic topic = this.f47174b;
        if (topic != null) {
            this.f47175c.mo14698a(topic.getGroupId(), JCCoreInterface.getInstance().getJcCoreUserData().getId(), new RequestCallback() { // from class: com.toad.jcchat.b.e.5
                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onFailure(int i, String str, ResponseBean responseBean) {
                    C13523e.this.f47173a.mo25590f();
                    JCCoreApplication.showJcToast(str);
                }

                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onSuccess(ResponseBean responseBean) {
                    C13523e.this.f47173a.mo25590f();
                    C13472a.m26100a().m26099a(1);
                    AppManager.getInst().releaseAcitivitiesByClass(MessageActivity.class);
                    AppManager.getInst().releaseAcitivitiesByClass(GroupDetailActivity.class);
                }
            });
        }
    }

    @Override // com.toad.jcchat.p398b.AbstractC13600y
    /* renamed from: e */
    public List<GroupMenberBean> mo25930e() {
        Topic topic = this.f47174b;
        return (topic == null || topic.getMenberCount() < 1) ? new ArrayList() : this.f47174b.getMenberList();
    }
}
