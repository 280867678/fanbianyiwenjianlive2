package com.toad.jcchat.p398b;

import android.content.Context;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.toad.jcchat.C13472a;
import com.toad.jcchat.bean.FriendRequestBean;
import com.toad.jcchat.view.AbstractC13949d;
import java.util.List;
import p477jc.chat.p478a.AbstractC18766a;
import p477jc.chat.p478a.C18767b;

/* renamed from: com.toad.jcchat.b.b */
/* loaded from: classes5.dex */
public class C13513b implements AbstractC13595t {

    /* renamed from: a */
    AbstractC13949d f47152a;

    /* renamed from: b */
    int f47153b = 1;

    /* renamed from: c */
    int f47154c = 20;

    /* renamed from: d */
    boolean f47155d = false;

    /* renamed from: f */
    boolean f47157f = false;

    /* renamed from: e */
    AbstractC18766a f47156e = new C18767b();

    public C13513b(Context context, AbstractC13949d dVar) {
        this.f47152a = dVar;
    }

    /* renamed from: a */
    public void m26011a() {
        this.f47157f = true;
        this.f47156e.mo14701a(this.f47153b, this.f47154c, new RequestCallback() { // from class: com.toad.jcchat.b.b.1
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
                C13513b bVar = C13513b.this;
                bVar.f47157f = false;
                bVar.f47152a.mo25607f();
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                C13513b.this.f47157f = false;
                List<FriendRequestBean> list = (List) new Gson().fromJson(responseBean.getData(), new TypeToken<List<FriendRequestBean>>() { // from class: com.toad.jcchat.b.b.1.1
                }.getType());
                C13513b.this.f47155d = list.size() >= C13513b.this.f47153b;
                C13513b bVar = C13513b.this;
                if (bVar.f47153b == 1) {
                    bVar.f47152a.mo25615a();
                }
                C13513b.this.f47152a.mo25612a(list);
                C13513b bVar2 = C13513b.this;
                boolean z = bVar2.f47155d;
                if (z) {
                    if (z) {
                        bVar2.f47152a.mo25614a(-1);
                    } else if (z || !bVar2.f47152a.mo25606g()) {
                        bVar2 = C13513b.this;
                    } else {
                        C13513b.this.f47152a.mo25614a(0);
                    }
                    C13513b.this.f47152a.mo25608e();
                    if (C13513b.this.f47153b == 1 && list.size() > 0) {
                        C13472a.m26100a().m26097a(list.get(0).getId());
                        return;
                    }
                }
                bVar2.f47152a.mo25614a(2);
                C13513b.this.f47152a.mo25608e();
                if (C13513b.this.f47153b == 1) {
                }
            }
        });
    }

    @Override // com.toad.jcchat.p398b.AbstractC13595t
    /* renamed from: a */
    public void mo25946a(final int i, final FriendRequestBean friendRequestBean) {
        this.f47152a.mo25611b();
        this.f47156e.mo14699a(friendRequestBean.getId(), friendRequestBean.getApplicantId(), friendRequestBean.getGroupsId(), i, friendRequestBean.getType(), new RequestCallback() { // from class: com.toad.jcchat.b.b.2
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i2, String str, ResponseBean responseBean) {
                C13513b.this.f47152a.mo25610c();
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                C13513b.this.f47152a.mo25610c();
                C13513b.this.f47152a.mo25613a(i, friendRequestBean);
                C13472a.m26100a().m26039t();
            }
        });
    }

    @Override // com.toad.jcchat.p398b.AbstractC13595t
    /* renamed from: b */
    public void mo25945b() {
        if (this.f47157f) {
            this.f47152a.mo25614a(2);
            return;
        }
        this.f47153b = 1;
        this.f47152a.mo25609d();
        m26011a();
    }

    @Override // com.toad.jcchat.p398b.AbstractC13595t
    /* renamed from: c */
    public void mo25944c() {
        if (this.f47157f) {
            this.f47152a.mo25614a(2);
            return;
        }
        this.f47153b++;
        m26011a();
    }

    @Override // com.toad.jcchat.p398b.AbstractC13595t
    /* renamed from: d */
    public boolean mo25943d() {
        return this.f47155d;
    }
}
