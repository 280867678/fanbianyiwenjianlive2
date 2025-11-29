package com.umeng.p412qq.handler;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.alipay.sdk.p086g.C2773a;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.tomatolive.library.utils.ConstantUtils;
import com.umeng.p412qq.p413a.AbstractC16235d;
import com.umeng.p412qq.p413a.C16241j;
import com.umeng.p412qq.p413a.C16244l;
import com.umeng.socialize.Config;
import com.umeng.socialize.PlatformConfig;
import com.umeng.socialize.ShareContent;
import com.umeng.socialize.UMAuthListener;
import com.umeng.socialize.UMShareListener;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.bean.UmengErrorCode;
import com.umeng.socialize.net.dplus.C16398a;
import com.umeng.socialize.p418c.C16302a;
import com.umeng.socialize.p418c.C16310c;
import com.umeng.socialize.utils.C16504c;
import com.umeng.socialize.utils.C16506e;
import com.umeng.socialize.utils.C16508g;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import master.flame.danmaku.danmaku.model.AbstractC19894d;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Marker;

/* renamed from: com.umeng.qq.handler.UmengQQHandler */
/* loaded from: classes5.dex */
public class UmengQQHandler extends UmengQBaseHandler {

    /* renamed from: S */
    private AbstractC16235d f50588S;

    /* renamed from: T */
    private UmengQQPreferences f50589T;

    /* renamed from: U */
    private final String f50590U = "https://graph.qq.com/oauth2.0/me?access_token=";

    /* renamed from: V */
    private final String f50591V = "&unionid=1";

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: d */
    public boolean mo22440d() {
        return true;
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: e */
    public int mo23128e() {
        return 10103;
    }

    @Override // com.umeng.p412qq.handler.UmengQBaseHandler, com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: a */
    public void mo22464a(Context context, PlatformConfig.Platform platform) {
        super.mo22464a(context, platform);
        if (context != null) {
            this.f50589T = new UmengQQPreferences(m23125k(), SHARE_MEDIA.QQ.toString());
        }
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: a */
    public boolean mo22461a(ShareContent shareContent, final UMShareListener uMShareListener) {
        UmengQQShareContent umengQQShareContent = new UmengQQShareContent(shareContent);
        if (this.f50586e == null) {
            C16302a.m23290a(new Runnable() { // from class: com.umeng.qq.handler.UmengQQHandler.1
                @Override // java.lang.Runnable
                public void run() {
                    UMShareListener b = UmengQQHandler.this.m23129b(uMShareListener);
                    SHARE_MEDIA share_media = SHARE_MEDIA.QQ;
                    b.onError(share_media, new Throwable(UmengErrorCode.ShareFailed.getMessage() + C16508g.m22508a(Config.isUmengQQ.booleanValue())));
                }
            });
            return false;
        }
        this.f50588S = m23460a(uMShareListener);
        if (!mo22444c()) {
            if (Config.isJumptoAppStore) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse("http://log.umsns.com/link/qq/download/"));
                this.f51137Q.get().startActivity(intent);
            }
            C16302a.m23290a(new Runnable() { // from class: com.umeng.qq.handler.UmengQQHandler.2
                @Override // java.lang.Runnable
                public void run() {
                    UmengQQHandler.this.m23129b(uMShareListener).onError(SHARE_MEDIA.QQ, new Throwable(UmengErrorCode.NotInstall.getMessage()));
                }
            });
        }
        Bundle a = umengQQShareContent.m23425a(m23123m().isHideQzoneOnQQFriendList(), m23123m().getAppName());
        final String string = a.getString("error");
        if (!TextUtils.isEmpty(string)) {
            C16302a.m23290a(new Runnable() { // from class: com.umeng.qq.handler.UmengQQHandler.3
                @Override // java.lang.Runnable
                public void run() {
                    UmengQQHandler.this.m23129b(uMShareListener).onError(SHARE_MEDIA.QQ, new Throwable(string));
                }
            });
            return false;
        } else if (this.f51137Q.get() == null || this.f51137Q.get().isFinishing()) {
            return true;
        } else {
            this.f50586e.m23491a(this.f51137Q.get(), a, this.f50588S);
            return true;
        }
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: a */
    public boolean mo22465a() {
        UmengQQPreferences umengQQPreferences = this.f50589T;
        if (umengQQPreferences != null) {
            return umengQQPreferences.m23430d();
        }
        return false;
    }

    /* renamed from: a */
    private AbstractC16235d m23460a(final UMShareListener uMShareListener) {
        return new AbstractC16235d() { // from class: com.umeng.qq.handler.UmengQQHandler.4
            @Override // com.umeng.p412qq.p413a.AbstractC16235d
            /* renamed from: a */
            public void mo23418a(final C16244l lVar) {
                C16302a.m23290a(new Runnable() { // from class: com.umeng.qq.handler.UmengQQHandler.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        UMShareListener b = UmengQQHandler.this.m23129b(uMShareListener);
                        SHARE_MEDIA share_media = SHARE_MEDIA.QQ;
                        StringBuilder sb = new StringBuilder();
                        sb.append(UmengErrorCode.ShareFailed.getMessage());
                        C16244l lVar2 = lVar;
                        sb.append(lVar2 == null ? "" : lVar2.f50551b);
                        b.onError(share_media, new Throwable(sb.toString()));
                    }
                });
            }

            @Override // com.umeng.p412qq.p413a.AbstractC16235d
            /* renamed from: a */
            public void mo23419a() {
                UmengQQHandler.this.m23129b(uMShareListener).onCancel(SHARE_MEDIA.QQ);
            }

            @Override // com.umeng.p412qq.p413a.AbstractC16235d
            /* renamed from: a */
            public void mo23417a(Object obj) {
                UmengQQHandler.this.m23129b(uMShareListener).onResult(SHARE_MEDIA.QQ);
            }
        };
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: a */
    public void mo23132a(int i, int i2, Intent intent) {
        if (i == 10103) {
            C16241j.m23493a(i, i2, intent, this.f50588S);
        }
        if (i == 11101) {
            C16241j.m23493a(i, i2, intent, m23449f(this.f50585d));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.umeng.qq.handler.UmengQQHandler$5 */
    /* loaded from: classes5.dex */
    public class C162525 implements AbstractC16235d {

        /* renamed from: a */
        final /* synthetic */ UMAuthListener f50605a;

        C162525(UMAuthListener uMAuthListener) {
            this.f50605a = uMAuthListener;
        }

        @Override // com.umeng.p412qq.p413a.AbstractC16235d
        /* renamed from: a */
        public void mo23418a(C16244l lVar) {
            UMAuthListener e = UmengQQHandler.this.m23127e(this.f50605a);
            SHARE_MEDIA share_media = SHARE_MEDIA.QQ;
            e.onError(share_media, 0, new Throwable(UmengErrorCode.AuthorizeFailed.getMessage() + "==> errorCode = " + lVar.f50550a + ", errorMsg = " + lVar.f50551b + ", detail = " + lVar.f50552c));
        }

        @Override // com.umeng.p412qq.p413a.AbstractC16235d
        /* renamed from: a */
        public void mo23419a() {
            UmengQQHandler.this.m23127e(this.f50605a).onCancel(SHARE_MEDIA.QQ, 0);
        }

        @Override // com.umeng.p412qq.p413a.AbstractC16235d
        /* renamed from: a */
        public void mo23417a(final Object obj) {
            C16506e.m22543a(UmengQQHandler.this.f50582a);
            final Bundle a = UmengQQHandler.this.m23466a(obj);
            if (UmengQQHandler.this.f50589T == null && UmengQQHandler.this.m23125k() != null) {
                UmengQQHandler umengQQHandler = UmengQQHandler.this;
                umengQQHandler.f50589T = new UmengQQPreferences(umengQQHandler.m23125k(), SHARE_MEDIA.QQ.toString());
            }
            if (UmengQQHandler.this.f50589T != null) {
                UmengQQHandler.this.f50589T.m23436a(a).m23428f();
            }
            C16302a.m23289a(new Runnable() { // from class: com.umeng.qq.handler.UmengQQHandler.5.1
                @Override // java.lang.Runnable
                public void run() {
                    String b = UmengQQHandler.this.m23454b("https://graph.qq.com/oauth2.0/me?access_token=" + UmengQQHandler.this.m23444i() + "&unionid=1");
                    if (!TextUtils.isEmpty(b)) {
                        try {
                            JSONObject jSONObject = new JSONObject(b.replace("callback", "").replace("(", "").replace(")", ""));
                            String optString = jSONObject.optString(C16398a.f51324s);
                            String optString2 = jSONObject.optString("openid");
                            if (UmengQQHandler.this.f50589T != null) {
                                UmengQQHandler.this.f50589T.m23431c(optString2);
                                UmengQQHandler.this.f50589T.m23433b(optString);
                                UmengQQHandler.this.f50589T.m23428f();
                            }
                            String optString3 = jSONObject.optString("error_description");
                            if (!TextUtils.isEmpty(optString3)) {
                                C16504c.m22575c(optString3);
                            }
                        } catch (JSONException e) {
                            C16504c.m22575c(e.getMessage());
                            e.printStackTrace();
                        }
                    }
                    UmengQQHandler.this.m23457a((JSONObject) obj);
                    final Map<String, String> a2 = C16506e.m22539a(a);
                    a2.put(C16398a.f51324s, UmengQQHandler.this.m23443j());
                    C16302a.m23290a(new Runnable() { // from class: com.umeng.qq.handler.UmengQQHandler.5.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            UmengQQHandler.this.m23127e(C162525.this.f50605a).onComplete(SHARE_MEDIA.QQ, 0, a2);
                        }
                    });
                    a2.put("aid", UmengQQHandler.this.f50584c.appId);
                    a2.put(C16398a.f51326u, UmengQQHandler.this.f50584c.appkey);
                }
            }, true);
        }
    }

    /* renamed from: f */
    private AbstractC16235d m23449f(UMAuthListener uMAuthListener) {
        return new C162525(uMAuthListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m23457a(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("access_token");
            String string2 = jSONObject.getString("expires_in");
            String string3 = jSONObject.getString("openid");
            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string3)) {
                this.f50586e.m23486a(string, string2);
                this.f50586e.m23488a(string3);
            }
        } catch (Exception e) {
            C16504c.m22575c(" e:" + e.getMessage());
        }
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: a */
    public void mo22460a(UMAuthListener uMAuthListener) {
        this.f50585d = uMAuthListener;
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: b */
    public boolean mo23130b() {
        return this.f50585d != null;
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: b */
    public void mo22448b(final UMAuthListener uMAuthListener) {
        this.f50585d = uMAuthListener;
        if (this.f50586e == null) {
            C16302a.m23290a(new Runnable() { // from class: com.umeng.qq.handler.UmengQQHandler.6
                @Override // java.lang.Runnable
                public void run() {
                    UMAuthListener e = UmengQQHandler.this.m23127e(uMAuthListener);
                    SHARE_MEDIA share_media = SHARE_MEDIA.QQ;
                    e.onError(share_media, 0, new Throwable(UmengErrorCode.AuthorizeFailed.getMessage() + C16508g.m22508a(Config.isUmengQQ.booleanValue())));
                }
            });
        }
        m23448g();
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: c */
    public boolean mo22444c() {
        return this.f50586e.m23492a(this.f51137Q.get());
    }

    /* renamed from: g */
    private void m23448g() {
        if (!mo22444c()) {
            if (Config.isJumptoAppStore) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(C16310c.f50896j));
                this.f51137Q.get().startActivity(intent);
            }
            C16302a.m23290a(new Runnable() { // from class: com.umeng.qq.handler.UmengQQHandler.7
                @Override // java.lang.Runnable
                public void run() {
                    UmengQQHandler umengQQHandler = UmengQQHandler.this;
                    umengQQHandler.m23127e(umengQQHandler.f50585d).onError(SHARE_MEDIA.QQ, 0, new Throwable(UmengErrorCode.NotInstall.getMessage()));
                }
            });
        } else if (this.f51137Q.get() != null && !this.f51137Q.get().isFinishing()) {
            this.f50586e.m23490a(this.f51137Q.get(), "all", m23449f(this.f50585d));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m23446g(final UMAuthListener uMAuthListener) {
        C16302a.m23289a(new Runnable() { // from class: com.umeng.qq.handler.UmengQQHandler.8
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JSONObject s = UmengQQHandler.this.m23439s();
                    final HashMap hashMap = new HashMap();
                    hashMap.put("screen_name", s.optString("nickname"));
                    hashMap.put("name", s.optString("nickname"));
                    hashMap.put("gender", UmengQQHandler.this.mo22446b((Object) s.optString("gender")));
                    hashMap.put("profile_image_url", s.optString("figureurl_qq_2"));
                    hashMap.put("iconurl", s.optString("figureurl_qq_2"));
                    hashMap.put("is_yellow_year_vip", s.optString("is_yellow_year_vip"));
                    hashMap.put("yellow_vip_level", s.optString("yellow_vip_level"));
                    hashMap.put("msg", s.optString("msg"));
                    hashMap.put(AopConstants.CITY, s.optString(AopConstants.CITY));
                    hashMap.put("vip", s.optString("vip"));
                    hashMap.put("level", s.optString("level"));
                    hashMap.put("ret", s.optString("ret"));
                    hashMap.put(AopConstants.PROVINCE, s.optString(AopConstants.PROVINCE));
                    hashMap.put("is_yellow_vip", s.optString("is_yellow_vip"));
                    hashMap.put("openid", UmengQQHandler.this.m23441q());
                    hashMap.put("uid", UmengQQHandler.this.m23441q());
                    hashMap.put("access_token", UmengQQHandler.this.m23444i());
                    hashMap.put("expires_in", UmengQQHandler.this.m23442p() + "");
                    hashMap.put("accessToken", UmengQQHandler.this.m23444i());
                    hashMap.put("expiration", UmengQQHandler.this.m23442p() + "");
                    hashMap.put(C16398a.f51324s, UmengQQHandler.this.m23443j());
                    final String str = (String) hashMap.get("ret");
                    if (TextUtils.isEmpty(str) || !str.equals("0")) {
                        C16302a.m23290a(new Runnable() { // from class: com.umeng.qq.handler.UmengQQHandler.8.2
                            @Override // java.lang.Runnable
                            public void run() {
                                if (TextUtils.isEmpty(str) || !str.equals("100030")) {
                                    UMAuthListener e = UmengQQHandler.this.m23127e(uMAuthListener);
                                    SHARE_MEDIA share_media = SHARE_MEDIA.QQ;
                                    e.onError(share_media, 2, new Throwable(UmengErrorCode.AuthorizeFailed + ((String) hashMap.get("msg"))));
                                    return;
                                }
                                UmengQQHandler.this.m23440r();
                                UmengQQHandler.this.m23445h(uMAuthListener);
                            }
                        });
                    } else {
                        C16302a.m23290a(new Runnable() { // from class: com.umeng.qq.handler.UmengQQHandler.8.1
                            @Override // java.lang.Runnable
                            public void run() {
                                UmengQQHandler.this.m23127e(uMAuthListener).onComplete(SHARE_MEDIA.QQ, 2, hashMap);
                            }
                        });
                    }
                } catch (JSONException e) {
                    C16302a.m23290a(new Runnable() { // from class: com.umeng.qq.handler.UmengQQHandler.8.3
                        @Override // java.lang.Runnable
                        public void run() {
                            UMAuthListener e2 = UmengQQHandler.this.m23127e(uMAuthListener);
                            SHARE_MEDIA share_media = SHARE_MEDIA.QQ;
                            e2.onError(share_media, 2, new Throwable(UmengErrorCode.RequestForUserProfileFailed.getMessage() + e.getMessage()));
                        }
                    });
                    e.printStackTrace();
                }
            }
        }, false);
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: c */
    public void mo22443c(UMAuthListener uMAuthListener) {
        if (!this.f50589T.m23430d() || m23123m().isNeedAuthOnGetUserInfo()) {
            m23445h(uMAuthListener);
        } else {
            m23446g(uMAuthListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m23445h(final UMAuthListener uMAuthListener) {
        mo22448b(new UMAuthListener() { // from class: com.umeng.qq.handler.UmengQQHandler.9
            @Override // com.umeng.socialize.UMAuthListener
            public void onStart(SHARE_MEDIA share_media) {
            }

            @Override // com.umeng.socialize.UMAuthListener
            public void onComplete(SHARE_MEDIA share_media, int i, Map<String, String> map) {
                UmengQQHandler.this.m23446g(uMAuthListener);
            }

            @Override // com.umeng.socialize.UMAuthListener
            public void onError(SHARE_MEDIA share_media, int i, Throwable th) {
                UmengQQHandler.this.m23127e(uMAuthListener).onError(SHARE_MEDIA.QQ, 2, th);
            }

            @Override // com.umeng.socialize.UMAuthListener
            public void onCancel(SHARE_MEDIA share_media, int i) {
                UmengQQHandler.this.m23127e(uMAuthListener).onCancel(SHARE_MEDIA.QQ, 2);
            }
        });
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: d */
    public void mo22439d(final UMAuthListener uMAuthListener) {
        this.f50586e.m23485b();
        m23440r();
        C16302a.m23290a(new Runnable() { // from class: com.umeng.qq.handler.UmengQQHandler.10
            @Override // java.lang.Runnable
            public void run() {
                UmengQQHandler.this.m23127e(uMAuthListener).onComplete(SHARE_MEDIA.QQ, 1, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public String m23444i() {
        UmengQQPreferences umengQQPreferences = this.f50589T;
        return umengQQPreferences != null ? umengQQPreferences.m23437a() : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public String m23443j() {
        UmengQQPreferences umengQQPreferences = this.f50589T;
        return umengQQPreferences != null ? umengQQPreferences.m23434b() : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public long m23442p() {
        UmengQQPreferences umengQQPreferences = this.f50589T;
        if (umengQQPreferences != null) {
            return umengQQPreferences.m23429e();
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public String m23441q() {
        UmengQQPreferences umengQQPreferences = this.f50589T;
        return umengQQPreferences != null ? umengQQPreferences.m23432c() : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public void m23440r() {
        UmengQQPreferences umengQQPreferences = this.f50589T;
        if (umengQQPreferences != null) {
            umengQQPreferences.m23427g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public JSONObject m23439s() throws JSONException {
        StringBuilder sb = new StringBuilder();
        sb.append("https://openmobile.qq.com/user/get_simple_userinfo?status_os=" + Build.VERSION.RELEASE);
        sb.append(C2773a.f5664b);
        sb.append("access_token=" + m23444i());
        sb.append("&oauth_consumer_key=" + this.f50584c.appId);
        sb.append("&format=json&openid=" + m23441q());
        sb.append("&status_version=" + Build.VERSION.SDK);
        sb.append("&status_machine=" + m23438t());
        sb.append("&pf=openmobile_android&sdkp=a&sdkv=3.1.0.lite");
        return new JSONObject(m23458a(sb.toString()).replace(AbstractC19894d.f60851a, ""));
    }

    /* renamed from: t */
    private String m23438t() {
        try {
            return URLEncoder.encode(Build.MODEL.replace(ConstantUtils.PLACEHOLDER_STR_ONE, Marker.ANY_NON_NULL_MARKER), "UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return "sm801";
        }
    }

    /* renamed from: a */
    private String m23458a(String str) {
        try {
            URLConnection openConnection = new URL(str).openConnection();
            if (openConnection == null) {
                return "";
            }
            openConnection.connect();
            InputStream inputStream = openConnection.getInputStream();
            if (inputStream == null) {
                return "";
            }
            return m23459a(inputStream);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public String m23454b(String str) {
        try {
            URLConnection openConnection = new URL(str).openConnection();
            if (openConnection == null) {
                return "";
            }
            openConnection.connect();
            InputStream inputStream = openConnection.getInputStream();
            if (inputStream == null) {
                return "";
            }
            return m23459a(inputStream);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: a */
    private String m23459a(InputStream inputStream) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                try {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        sb.append(readLine + AbstractC19894d.f60851a);
                    } catch (Throwable th) {
                        try {
                            inputStream.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        throw th;
                    }
                } catch (IOException e2) {
                    e2.printStackTrace();
                    inputStream.close();
                }
            } catch (IOException e3) {
                e3.printStackTrace();
            }
        }
        inputStream.close();
        return sb.toString();
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: f */
    public void mo22434f() {
        if (this.f50586e != null) {
            this.f50586e.m23482d();
        }
        this.f50586e = null;
        this.f50585d = null;
    }
}
