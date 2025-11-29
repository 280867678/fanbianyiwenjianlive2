package com.zhy.p455a.p456a.p457a;

import android.net.Uri;
import com.zhy.p455a.p456a.p460d.GetRequest;
import com.zhy.p455a.p456a.p460d.RequestCall;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.zhy.a.a.a.a */
/* loaded from: classes2.dex */
public class GetBuilder extends OkHttpRequestBuilder<GetBuilder> {
    /* renamed from: a */
    public RequestCall m384a() {
        if (this.f26152d != null) {
            this.f26149a = m382a(this.f26149a, this.f26152d);
        }
        return new GetRequest(this.f26149a, this.f26150b, this.f26152d, this.f26151c, this.f26153e).m366b();
    }

    /* renamed from: a */
    protected String m382a(String str, Map<String, String> map) {
        if (str == null || map == null || map.isEmpty()) {
            return str;
        }
        Uri.Builder buildUpon = Uri.parse(str).buildUpon();
        for (String str2 : map.keySet()) {
            buildUpon.appendQueryParameter(str2, map.get(str2));
        }
        return buildUpon.build().toString();
    }

    /* renamed from: a */
    public GetBuilder m383a(String str, String str2) {
        if (this.f26152d == null) {
            this.f26152d = new LinkedHashMap();
        }
        this.f26152d.put(str, str2);
        return this;
    }
}
