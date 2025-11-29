package com.zhy.p455a.p456a.p460d;

import java.util.Map;
import p054c.Request;
import p054c.RequestBody;

/* renamed from: com.zhy.a.a.d.b */
/* loaded from: classes2.dex */
public class GetRequest extends OkHttpRequest {
    @Override // com.zhy.p455a.p456a.p460d.OkHttpRequest
    /* renamed from: a */
    protected RequestBody mo362a() {
        return null;
    }

    public GetRequest(String str, Object obj, Map<String, String> map, Map<String, String> map2, int i) {
        super(str, obj, map, map2, i);
    }

    @Override // com.zhy.p455a.p456a.p460d.OkHttpRequest
    /* renamed from: a */
    protected Request mo361a(RequestBody abVar) {
        return this.f26178f.m21187a().m21178b();
    }
}
