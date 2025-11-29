package com.toad.jcchat.p398b;

import android.content.Context;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import co.tinode.tinodesdk.model.GroupBean;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.toad.jcchat.C13472a;
import com.toad.jcchat.view.AbstractC13952g;
import p477jc.chat.p478a.AbstractC18766a;
import p477jc.chat.p478a.C18767b;

/* renamed from: com.toad.jcchat.b.d */
/* loaded from: classes5.dex */
public class C13519d implements AbstractC13597v {

    /* renamed from: a */
    AbstractC13952g f47167a;

    /* renamed from: b */
    AbstractC18766a f47168b = new C18767b();

    /* renamed from: c */
    String f47169c;

    public C13519d(Context context, AbstractC13952g gVar) {
        this.f47167a = gVar;
    }

    @Override // com.toad.jcchat.p398b.AbstractC13597v
    /* renamed from: a */
    public String mo25940a() {
        return this.f47169c;
    }

    @Override // com.toad.jcchat.p398b.AbstractC13597v
    /* renamed from: a */
    public void mo25939a(String str) {
        this.f47167a.mo25596f();
        this.f47168b.uploadFile(str, new RequestCallback() { // from class: com.toad.jcchat.b.d.2
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str2, ResponseBean responseBean) {
                C13519d.this.f47167a.mo25595g();
                JCCoreApplication.showJcToast(str2);
                C13519d.this.f47167a.mo25595g();
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                AbstractC13952g gVar = C13519d.this.f47167a;
                if (gVar != null) {
                    gVar.mo25595g();
                    C13519d.this.f47169c = responseBean.getData();
                    C13519d.this.f47167a.mo25597e();
                }
            }
        });
    }

    @Override // com.toad.jcchat.p398b.AbstractC13597v
    /* renamed from: a */
    public void mo25938a(String str, String str2, long[] jArr) {
        this.f47167a.mo25599b();
        this.f47168b.mo14689a(str, str2, jArr, new RequestCallback() { // from class: com.toad.jcchat.b.d.1
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str3, ResponseBean responseBean) {
                JCCoreApplication.showJcToast("" + str3);
                C13519d.this.f47167a.mo25598c();
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                C13519d.this.f47167a.mo25598c();
                C13472a.m26100a().m26042q();
                C13519d.this.f47167a.mo25600a((GroupBean) new Gson().fromJson(responseBean.getData(), new TypeToken<GroupBean>() { // from class: com.toad.jcchat.b.d.1.1
                }.getType()));
            }
        });
    }
}
