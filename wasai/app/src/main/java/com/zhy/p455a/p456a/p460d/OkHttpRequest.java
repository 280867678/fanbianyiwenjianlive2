package com.zhy.p455a.p456a.p460d;

import com.zhy.p455a.p456a.p458b.AbstractC6804a;
import com.zhy.p455a.p456a.p461e.Exceptions;
import java.util.Map;
import p054c.Headers;
import p054c.Request;
import p054c.RequestBody;

/* renamed from: com.zhy.a.a.d.c */
/* loaded from: classes2.dex */
public abstract class OkHttpRequest {

    /* renamed from: a */
    protected String f26173a;

    /* renamed from: b */
    protected Object f26174b;

    /* renamed from: c */
    protected Map<String, String> f26175c;

    /* renamed from: d */
    protected Map<String, String> f26176d;

    /* renamed from: e */
    protected int f26177e;

    /* renamed from: f */
    protected Request.C0872a f26178f = new Request.C0872a();

    /* renamed from: a */
    protected abstract Request mo361a(RequestBody abVar);

    /* renamed from: a */
    protected abstract RequestBody mo362a();

    /* renamed from: a */
    protected RequestBody mo360a(RequestBody abVar, AbstractC6804a aVar) {
        return abVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public OkHttpRequest(String str, Object obj, Map<String, String> map, Map<String, String> map2, int i) {
        this.f26173a = str;
        this.f26174b = obj;
        this.f26175c = map;
        this.f26176d = map2;
        this.f26177e = i;
        if (str == null) {
            Exceptions.m347a("url can not be null.", new Object[0]);
        }
        m363e();
    }

    /* renamed from: e */
    private void m363e() {
        this.f26178f.m21181a(this.f26173a).m21182a(this.f26174b);
        m365c();
    }

    /* renamed from: b */
    public RequestCall m366b() {
        return new RequestCall(this);
    }

    /* renamed from: a */
    public Request m367a(AbstractC6804a aVar) {
        return mo361a(mo360a(mo362a(), aVar));
    }

    /* renamed from: c */
    protected void m365c() {
        Headers.C0892a aVar = new Headers.C0892a();
        Map<String, String> map = this.f26176d;
        if (!(map == null || map.isEmpty())) {
            for (String str : this.f26176d.keySet()) {
                aVar.m21037a(str, this.f26176d.get(str));
            }
            this.f26178f.m21184a(aVar.m21039a());
        }
    }

    /* renamed from: d */
    public int m364d() {
        return this.f26177e;
    }
}
