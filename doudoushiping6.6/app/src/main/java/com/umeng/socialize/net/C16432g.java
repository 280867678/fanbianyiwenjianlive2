package com.umeng.socialize.net;

import com.umeng.socialize.net.utils.URequest;
import com.umeng.socialize.p421e.p425d.C16323b;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.umeng.socialize.net.g */
/* loaded from: classes5.dex */
public class C16432g extends AbstractC16431f {
    public C16432g(String str, String str2, String str3) {
        super(C16323b.f50950j);
        this.f51455j = URequest.RequestMethod.POST;
        this.f51453h = C16433h.class;
        this.f51456k = URequest.PostStyle.APPLICATION;
        m22831a("aid", str);
        m22831a("oauth_sign", m22835a(str, m22834e(), str2, str3));
        m22831a("oauth_timestamp", m22834e());
    }

    @Override // com.umeng.socialize.net.utils.URequest
    /* renamed from: a */
    public Map<String, Object> mo22832a() {
        return null;
    }

    @Override // com.umeng.socialize.net.utils.URequest
    /* renamed from: b */
    public JSONObject mo22828b() {
        return null;
    }

    @Override // com.umeng.socialize.net.utils.URequest
    /* renamed from: c */
    public String mo22826c() {
        return null;
    }

    @Override // com.umeng.socialize.net.utils.URequest
    /* renamed from: f */
    public Map<String, Object> mo22824f() {
        HashMap hashMap = new HashMap();
        hashMap.putAll(this.f51452g);
        return hashMap;
    }
}
