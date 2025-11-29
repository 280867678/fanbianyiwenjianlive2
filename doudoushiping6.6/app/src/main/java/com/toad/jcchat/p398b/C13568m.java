package com.toad.jcchat.p398b;

import android.content.Context;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import com.toad.jcchat.view.AbstractC13959n;
import java.util.HashMap;
import p477jc.chat.p478a.AbstractC18766a;
import p477jc.chat.p478a.C18767b;

/* renamed from: com.toad.jcchat.b.m */
/* loaded from: classes5.dex */
public class C13568m implements AbstractC13509ag {

    /* renamed from: a */
    AbstractC18766a f47256a = new C18767b();

    /* renamed from: b */
    AbstractC13959n f47257b;

    public C13568m(Context context, AbstractC13959n nVar) {
        this.f47257b = nVar;
    }

    @Override // com.toad.jcchat.p398b.AbstractC13509ag
    /* renamed from: a */
    public void mo25963a(final int i) {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("allowStranger", Integer.valueOf(i));
        this.f47257b.mo25565b();
        this.f47256a.mo14688a(hashMap, new RequestCallback() { // from class: com.toad.jcchat.b.m.1
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i2, String str, ResponseBean responseBean) {
                C13568m.this.f47257b.mo25564c();
                C13568m.this.f47257b.mo25566a();
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                C13568m.this.f47257b.mo25564c();
                JCCoreInterface.getInstance().getJcCoreUserData().setAllowStranger(i);
            }
        });
    }

    @Override // com.toad.jcchat.p398b.AbstractC13509ag
    /* renamed from: b */
    public void mo25962b(final int i) {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("allowFriend", Integer.valueOf(i));
        this.f47257b.mo25565b();
        this.f47256a.mo14688a(hashMap, new RequestCallback() { // from class: com.toad.jcchat.b.m.2
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i2, String str, ResponseBean responseBean) {
                C13568m.this.f47257b.mo25564c();
                C13568m.this.f47257b.mo25566a();
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                C13568m.this.f47257b.mo25564c();
                JCCoreInterface.getInstance().getJcCoreUserData().setAllowFriend(i);
            }
        });
    }
}
