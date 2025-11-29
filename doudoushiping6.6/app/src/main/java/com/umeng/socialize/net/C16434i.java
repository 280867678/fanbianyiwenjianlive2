package com.umeng.socialize.net;

import com.umeng.socialize.net.utils.URequest;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.umeng.socialize.net.i */
/* loaded from: classes5.dex */
public class C16434i extends AbstractC16431f {

    /* renamed from: a */
    private static final String f51444a = "https://api.weibo.com/2/users/show.json";

    public C16434i(String str, String str2, String str3, String str4) {
        super(f51444a);
        this.f51455j = URequest.RequestMethod.GET;
        this.f51453h = C16435j.class;
        m22831a("uid", str);
        m22831a("appkey", str3);
        m22831a("access_token", str2);
        m22831a("oauth_sign", m22835a(str4, m22834e(), str2, str3));
        m22831a("oauth_timestamp", m22834e());
    }

    @Override // com.umeng.socialize.net.utils.URequest
    /* renamed from: a */
    public Map<String, Object> mo22832a() {
        HashMap hashMap = new HashMap();
        hashMap.putAll(this.f51452g);
        return hashMap;
    }

    @Override // com.umeng.socialize.net.utils.URequest
    /* renamed from: b */
    public JSONObject mo22828b() {
        return null;
    }

    @Override // com.umeng.socialize.net.utils.URequest
    /* renamed from: c */
    public String mo22826c() {
        return m22830a(m22818i(), mo22832a());
    }
}
