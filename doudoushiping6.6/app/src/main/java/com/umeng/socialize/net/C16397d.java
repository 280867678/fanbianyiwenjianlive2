package com.umeng.socialize.net;

import com.umeng.socialize.net.utils.URequest;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.umeng.socialize.net.d */
/* loaded from: classes5.dex */
public class C16397d extends AbstractC16431f {
    public C16397d(String str, String str2, String str3) {
        super("https://api.weibo.com/oauth2/revokeoauth2");
        this.f51455j = URequest.RequestMethod.POST;
        this.f51453h = C16430e.class;
        this.f51456k = URequest.PostStyle.APPLICATION;
        m22831a("oauth_sign", m22835a(str3, m22834e(), str2, str));
        m22831a("oauth_timestamp", m22834e());
        m22831a("aid", str3);
        m22831a("access_token", str2);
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
