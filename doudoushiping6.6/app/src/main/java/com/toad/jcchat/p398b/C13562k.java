package com.toad.jcchat.p398b;

import android.content.Context;
import android.os.Handler;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import co.tinode.tinodesdk.model.GroupMenberBean;
import com.toad.jcchat.view.AbstractC13957l;
import java.util.ArrayList;
import java.util.List;
import p477jc.chat.p478a.AbstractC18766a;
import p477jc.chat.p478a.C18767b;

/* renamed from: com.toad.jcchat.b.k */
/* loaded from: classes5.dex */
public class C13562k implements AbstractC13507ae {

    /* renamed from: a */
    AbstractC13957l f47244a;

    /* renamed from: b */
    AbstractC18766a f47245b = new C18767b();

    /* renamed from: c */
    Topic f47246c;

    public C13562k(Context context, AbstractC13957l lVar, Topic topic) {
        this.f47246c = topic;
        this.f47244a = lVar;
    }

    @Override // com.toad.jcchat.p398b.AbstractC13507ae
    /* renamed from: a */
    public List<GroupMenberBean> mo25969a() {
        Topic topic = this.f47246c;
        return topic == null ? new ArrayList() : topic.getMenberMgr();
    }

    @Override // com.toad.jcchat.p398b.AbstractC13507ae
    /* renamed from: a */
    public void mo25968a(long j, final GroupMenberBean groupMenberBean) {
        this.f47244a.mo25571b();
        this.f47245b.mo14694a(j, new Long[]{Long.valueOf(groupMenberBean.getId())}, 3, new RequestCallback() { // from class: com.toad.jcchat.b.k.1
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
                C13562k.this.f47244a.mo25570c();
                JCCoreApplication.showJcToast(str);
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                C13562k.this.f47244a.mo25570c();
                Topic topic = C13562k.this.f47246c;
                if (topic != null) {
                    topic.setMenberMgr(groupMenberBean.getId(), 3);
                    C13562k.this.f47244a.mo25572a();
                    new Handler().postDelayed(new Runnable() { // from class: com.toad.jcchat.b.k.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Topic topic2 = C13562k.this.f47246c;
                            if (topic2 != null) {
                                topic2.noteRead();
                            }
                        }
                    }, 500L);
                }
            }
        });
    }
}
