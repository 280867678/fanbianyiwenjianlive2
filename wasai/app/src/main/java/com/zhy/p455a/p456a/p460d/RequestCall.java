package com.zhy.p455a.p456a.p460d;

import com.zhy.p455a.p456a.OkHttpUtils;
import com.zhy.p455a.p456a.p458b.AbstractC6804a;
import java.util.concurrent.TimeUnit;
import p054c.Call;
import p054c.OkHttpClient;
import p054c.Request;

/* renamed from: com.zhy.a.a.d.e */
/* loaded from: classes2.dex */
public class RequestCall {

    /* renamed from: a */
    private OkHttpRequest f26185a;

    /* renamed from: b */
    private Request f26186b;

    /* renamed from: c */
    private Call f26187c;

    /* renamed from: d */
    private long f26188d;

    /* renamed from: e */
    private long f26189e;

    /* renamed from: f */
    private long f26190f;

    /* renamed from: g */
    private OkHttpClient f26191g;

    public RequestCall(OkHttpRequest cVar) {
        this.f26185a = cVar;
    }

    /* renamed from: a */
    public RequestCall m354a(long j) {
        this.f26188d = j;
        return this;
    }

    /* renamed from: b */
    public RequestCall m351b(long j) {
        this.f26189e = j;
        return this;
    }

    /* renamed from: c */
    public RequestCall m349c(long j) {
        this.f26190f = j;
        return this;
    }

    /* renamed from: a */
    public Call m353a(AbstractC6804a aVar) {
        this.f26186b = m348c(aVar);
        if (this.f26188d > 0 || this.f26189e > 0 || this.f26190f > 0) {
            long j = this.f26188d;
            if (j <= 0) {
                j = 10000;
            }
            this.f26188d = j;
            long j2 = this.f26189e;
            if (j2 <= 0) {
                j2 = 10000;
            }
            this.f26189e = j2;
            long j3 = this.f26190f;
            if (j3 <= 0) {
                j3 = 10000;
            }
            this.f26190f = j3;
            this.f26191g = OkHttpUtils.m396a().m389c().m20929y().m20910b(this.f26188d, TimeUnit.MILLISECONDS).m20908c(this.f26189e, TimeUnit.MILLISECONDS).m20916a(this.f26190f, TimeUnit.MILLISECONDS).m20917a();
            this.f26187c = this.f26191g.m20954a(this.f26186b);
        } else {
            this.f26187c = OkHttpUtils.m396a().m389c().m20954a(this.f26186b);
        }
        return this.f26187c;
    }

    /* renamed from: c */
    private Request m348c(AbstractC6804a aVar) {
        return this.f26185a.m367a(aVar);
    }

    /* renamed from: b */
    public void m350b(AbstractC6804a aVar) {
        m353a(aVar);
        if (aVar != null) {
            aVar.onBefore(this.f26186b, m352b().m364d());
        }
        OkHttpUtils.m396a().m393a(this, aVar);
    }

    /* renamed from: a */
    public Call m355a() {
        return this.f26187c;
    }

    /* renamed from: b */
    public OkHttpRequest m352b() {
        return this.f26185a;
    }
}
