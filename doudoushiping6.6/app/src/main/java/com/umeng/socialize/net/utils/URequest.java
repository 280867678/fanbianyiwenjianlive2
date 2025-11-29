package com.umeng.socialize.net.utils;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.p086g.C2773a;
import com.umeng.socialize.net.base.C16395b;
import com.umeng.socialize.utils.C16504c;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public abstract class URequest {

    /* renamed from: l */
    protected static String f51446l = "POST";

    /* renamed from: m */
    protected static String f51447m = "GET";

    /* renamed from: n */
    protected static String f51448n = "multipart/form-data";

    /* renamed from: o */
    protected static String f51449o = "application/x-www-form-urlencoded";

    /* renamed from: e */
    protected MIME f51450e;

    /* renamed from: f */
    public Map<String, String> f51451f;

    /* renamed from: h */
    public Class<? extends C16395b> f51453h;

    /* renamed from: i */
    public Context f51454i;

    /* renamed from: j */
    public RequestMethod f51455j;

    /* renamed from: p */
    protected String f51457p;

    /* renamed from: g */
    public Map<String, String> f51452g = new HashMap();

    /* renamed from: k */
    public PostStyle f51456k = PostStyle.MULTIPART;

    /* loaded from: classes5.dex */
    public enum PostStyle {
        MULTIPART { // from class: com.umeng.socialize.net.utils.URequest.PostStyle.1
            @Override // java.lang.Enum
            public String toString() {
                return URequest.f51448n;
            }
        },
        APPLICATION { // from class: com.umeng.socialize.net.utils.URequest.PostStyle.2
            @Override // java.lang.Enum
            public String toString() {
                return URequest.f51449o;
            }
        }
    }

    /* loaded from: classes5.dex */
    public enum RequestMethod {
        GET { // from class: com.umeng.socialize.net.utils.URequest.RequestMethod.1
            @Override // java.lang.Enum
            public String toString() {
                return URequest.f51447m;
            }
        },
        POST { // from class: com.umeng.socialize.net.utils.URequest.RequestMethod.2
            @Override // java.lang.Enum
            public String toString() {
                return URequest.f51446l;
            }
        }
    }

    /* renamed from: a */
    public abstract Map<String, Object> mo22832a();

    /* renamed from: b */
    public abstract JSONObject mo22828b();

    /* renamed from: c */
    public abstract String mo22826c();

    /* renamed from: d */
    public void mo22825d() {
    }

    /* renamed from: f */
    public Map<String, Object> mo22824f() {
        return null;
    }

    /* renamed from: g */
    public String mo22821g(String str) {
        return str;
    }

    /* renamed from: g */
    public Map<String, C16441a> mo22822g() {
        return null;
    }

    /* renamed from: h */
    public String mo22819h(String str) {
        return str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: h */
    public String mo22820h() {
        return this.f51455j.toString();
    }

    public URequest(String str) {
        this.f51457p = str;
    }

    /* renamed from: f */
    public void mo22823f(String str) {
        this.f51457p = str;
    }

    /* renamed from: i */
    public String m22818i() {
        return this.f51457p;
    }

    /* renamed from: com.umeng.socialize.net.utils.URequest$a */
    /* loaded from: classes5.dex */
    public static class C16441a {

        /* renamed from: a */
        String f51461a;

        /* renamed from: b */
        byte[] f51462b;

        public C16441a(String str, byte[] bArr) {
            this.f51461a = str;
            this.f51462b = bArr;
        }
    }

    /* loaded from: classes5.dex */
    protected enum MIME {
        DEFAULT("application/x-www-form-urlencoded;charset=utf-8"),
        JSON("application/json;charset=utf-8");
        
        private String mimeType;

        MIME(String str) {
            this.mimeType = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.mimeType;
        }
    }

    /* renamed from: a */
    public String m22830a(String str, Map<String, Object> map) {
        return m22827b(str, map);
    }

    /* renamed from: b */
    public String m22827b(String str, Map<String, Object> map) {
        if (TextUtils.isEmpty(str) || map == null || map.size() == 0) {
            return str;
        }
        if (!str.endsWith("?")) {
            str = str + "?";
        }
        String a = m22829a(map);
        C16504c.m22562i("urlPath=" + str + "  SocializeNetUtils url=" + a);
        try {
            a = mo22821g(a);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return str + a;
    }

    /* renamed from: a */
    public static String m22829a(Map<String, Object> map) {
        StringBuilder sb = new StringBuilder();
        for (String str : map.keySet()) {
            if (map.get(str) != null) {
                sb.append(str + "=" + URLEncoder.encode(map.get(str).toString()) + C2773a.f5664b);
            }
        }
        return sb.substring(0, sb.length() - 1).toString();
    }

    /* renamed from: a */
    public void m22831a(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            this.f51452g.put(str, str2);
        }
    }
}
