package com.one.cucumber.p278c.p279a;

import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.StsTokenBean;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.utils.C10722v;

/* renamed from: com.one.cucumber.c.a.f */
/* loaded from: classes4.dex */
public class RunnableC8878f implements Runnable {

    /* renamed from: a */
    private AbstractC8881a f28840a;

    /* renamed from: com.one.cucumber.c.a.f$a */
    /* loaded from: classes4.dex */
    interface AbstractC8881a {
        /* renamed from: a */
        void mo41420a(String str, String str2);

        /* renamed from: a */
        void mo41419a(Throwable th);
    }

    public RunnableC8878f(AbstractC8881a aVar) {
        this.f28840a = aVar == null ? new AbstractC8881a() { // from class: com.one.cucumber.c.a.f.1
            @Override // com.one.cucumber.p278c.p279a.RunnableC8878f.AbstractC8881a
            /* renamed from: a */
            public void mo41420a(String str, String str2) {
            }

            @Override // com.one.cucumber.p278c.p279a.RunnableC8878f.AbstractC8881a
            /* renamed from: a */
            public void mo41419a(Throwable th) {
            }
        } : aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        C10722v.m36055a("准备获取密钥对");
        m41461a();
    }

    /* renamed from: a */
    private void m41461a() {
        C8940b.m41304b(C8915i.f29310dT, StsTokenBean.class).m41253a(new RequestCallback<StsTokenBean>() { // from class: com.one.cucumber.c.a.f.2
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<StsTokenBean> baseModel2, boolean z) {
                if (baseModel2.dataList.size() <= 0) {
                    RunnableC8878f.this.f28840a.mo41419a(new NullPointerException("密钥获取错误"));
                    return;
                }
                StsTokenBean stsTokenBean = baseModel2.dataList.get(0);
                RunnableC8878f.this.f28840a.mo41420a(stsTokenBean.getAccessKey(), stsTokenBean.getSecretKey());
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<StsTokenBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                RunnableC8878f.this.f28840a.mo41419a(th);
            }
        });
    }
}
