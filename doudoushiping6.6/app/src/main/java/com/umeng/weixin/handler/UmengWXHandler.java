package com.umeng.weixin.handler;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.one.cucumber.constants.C8899c;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.umeng.socialize.Config;
import com.umeng.socialize.PlatformConfig;
import com.umeng.socialize.ShareContent;
import com.umeng.socialize.UMAuthListener;
import com.umeng.socialize.UMShareListener;
import com.umeng.socialize.bean.C16301d;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.bean.UmengErrorCode;
import com.umeng.socialize.handler.UMSSOHandler;
import com.umeng.socialize.media.C16383h;
import com.umeng.socialize.media.C16385j;
import com.umeng.socialize.net.dplus.C16398a;
import com.umeng.socialize.p418c.C16302a;
import com.umeng.socialize.p418c.C16310c;
import com.umeng.socialize.utils.C16504c;
import com.umeng.socialize.utils.C16506e;
import com.umeng.socialize.utils.C16508g;
import com.umeng.socialize.utils.C16509h;
import com.umeng.weixin.p432a.AbstractC16525f;
import com.umeng.weixin.p432a.C16520a;
import com.umeng.weixin.p432a.C16528i;
import com.umeng.weixin.p432a.C16529j;
import com.umeng.weixin.p432a.C16531l;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.fourthline.cling.support.messagebox.parser.MessageElement;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class UmengWXHandler extends UMSSOHandler {

    /* renamed from: S */
    private static final String f51900S = "refresh_token_expires";

    /* renamed from: T */
    private static final String f51901T = "nickname";

    /* renamed from: U */
    private static final String f51902U = "language";

    /* renamed from: V */
    private static final String f51903V = "headimgurl";

    /* renamed from: W */
    private static final String f51904W = "sex";

    /* renamed from: X */
    private static final String f51905X = "privilege";

    /* renamed from: Y */
    private static final String f51906Y = "errcode";

    /* renamed from: Z */
    private static final String f51907Z = "errmsg";

    /* renamed from: aa */
    private static final String f51908aa = "40001";

    /* renamed from: ab */
    private static final String f51909ab = "40030";

    /* renamed from: ac */
    private static final String f51910ac = "42002";

    /* renamed from: b */
    private static final int f51911b = 0;

    /* renamed from: c */
    private static final int f51912c = 1;

    /* renamed from: d */
    private static final int f51913d = 2;

    /* renamed from: k */
    private static final int f51914k = 604800;

    /* renamed from: l */
    private static final int f51915l = 1;

    /* renamed from: m */
    private static final int f51916m = 2;

    /* renamed from: o */
    private static String f51917o = "snsapi_userinfo,snsapi_friend,snsapi_message";

    /* renamed from: a */
    private C16548q f51918a;

    /* renamed from: e */
    private C16520a f51920e;

    /* renamed from: g */
    private C16550s f51922g;

    /* renamed from: h */
    private PlatformConfig.APPIDPlatform f51923h;

    /* renamed from: j */
    private UMAuthListener f51925j;

    /* renamed from: n */
    private UMShareListener f51926n;

    /* renamed from: f */
    private String f51921f = "6.7.1";

    /* renamed from: i */
    private SHARE_MEDIA f51924i = SHARE_MEDIA.WEIXIN;

    /* renamed from: ad */
    private AbstractC16525f f51919ad = new C16543l(this);

    /* renamed from: a */
    private ShareContent m22462a(ShareContent shareContent) {
        if (shareContent.getShareType() == 128 && m22430j() < 620756993) {
            C16383h hVar = (C16383h) shareContent.mMedia;
            C16385j jVar = new C16385j(hVar.mo23075b());
            jVar.mo23077a(hVar.mo23018c());
            jVar.m23076a(hVar.m23078a());
            jVar.m23074b(hVar.m23072e());
            shareContent.mMedia = jVar;
        }
        return shareContent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m22463a(Bundle bundle) {
        C16548q qVar = this.f51918a;
        if (qVar != null) {
            qVar.m22417a(bundle).m22407k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m22459a(C16529j jVar) {
        if (jVar.f51871a == 0) {
            m22449a(jVar.f51895e, this.f51925j);
        } else if (jVar.f51871a == -2) {
            m23127e(this.f51925j).onCancel(SHARE_MEDIA.WEIXIN, 0);
        } else if (jVar.f51871a == -6) {
            UMAuthListener e = m23127e(this.f51925j);
            SHARE_MEDIA share_media = SHARE_MEDIA.WEIXIN;
            e.onError(share_media, 0, new Throwable(UmengErrorCode.AuthorizeFailed.getMessage() + C16508g.m22510a(C16508g.f51784q, C16509h.f51796C)));
        } else {
            CharSequence concat = TextUtils.concat("weixin auth error (", String.valueOf(jVar.f51871a), "):", jVar.f51872b);
            UMAuthListener e2 = m23127e(this.f51925j);
            SHARE_MEDIA share_media2 = SHARE_MEDIA.WEIXIN;
            e2.onError(share_media2, 0, new Throwable(UmengErrorCode.AuthorizeFailed.getMessage() + concat.toString()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m22458a(C16531l lVar) {
        UMShareListener uMShareListener;
        Throwable th;
        SHARE_MEDIA share_media;
        UMShareListener b;
        SHARE_MEDIA share_media2;
        Throwable th2;
        int i = lVar.f51871a;
        if (i == -6) {
            uMShareListener = m23129b(this.f51926n);
            share_media = this.f51924i;
            th = new Throwable(UmengErrorCode.ShareFailed.getMessage() + C16508g.m22510a(C16508g.f51784q, C16509h.f51796C));
        } else if (i != -5) {
            if (i != -3) {
                if (i == -2) {
                    m23129b(this.f51926n).onCancel(this.f51924i);
                    return;
                } else if (i != -1) {
                    if (i != 0) {
                        b = m23129b(this.f51926n);
                        share_media2 = this.f51924i;
                        th2 = new Throwable(UmengErrorCode.ShareFailed.getMessage() + lVar.f51872b);
                        b.onError(share_media2, th2);
                        return;
                    }
                    m23129b(this.f51926n).onResult(this.f51924i);
                    return;
                }
            }
            b = m23129b(this.f51926n);
            share_media2 = this.f51924i;
            th2 = new Throwable(UmengErrorCode.ShareFailed.getMessage() + lVar.f51872b);
            b.onError(share_media2, th2);
            return;
        } else {
            uMShareListener = m23129b(this.f51926n);
            share_media = this.f51924i;
            th = new Throwable(UmengErrorCode.ShareFailed.getMessage() + C16508g.f51785r);
        }
        uMShareListener.onError(share_media, th);
    }

    /* renamed from: a */
    private void m22450a(String str) {
        m22463a(m22437d(C16549r.m22405a(str)));
    }

    /* renamed from: a */
    private void m22449a(String str, UMAuthListener uMAuthListener) {
        StringBuilder sb = new StringBuilder();
        sb.append("https://api.weixin.qq.com/sns/oauth2/access_token?");
        sb.append("appid=");
        sb.append(this.f51923h.appId);
        sb.append("&secret=");
        sb.append(this.f51923h.appkey);
        sb.append("&code=");
        sb.append(str);
        sb.append("&grant_type=authorization_code");
        C16302a.m23289a(new RunnableC16544m(this, sb, uMAuthListener), true);
    }

    /* renamed from: a */
    private boolean m22451a(C16550s sVar) {
        Bundle a = sVar.m22404a();
        a.putString("_wxapi_basereq_transaction", m22441c(this.f51922g.m23049l()));
        int i = 0;
        if (!TextUtils.isEmpty(a.getString("error"))) {
            C16302a.m23290a(new RunnableC16539h(this, a));
            return false;
        }
        int i2 = C16537f.f51941a[this.f51924i.ordinal()];
        if (i2 != 1) {
            i = 2;
            if (i2 == 2) {
                a.putInt("_wxapi_sendmessagetowx_req_scene", 1);
                this.f51920e.m22482a(a);
                return true;
            }
        }
        a.putInt("_wxapi_sendmessagetowx_req_scene", i);
        this.f51920e.m22482a(a);
        return true;
    }

    /* renamed from: b */
    private Map m22445b(String str) {
        try {
            Map<String, String> d = C16506e.m22526d(C16549r.m22405a("https://api.weixin.qq.com/sns/oauth2/refresh_token?appid=" + this.f51923h.appId + "&grant_type=refresh_token&refresh_token=" + str));
            try {
                d.put(C16398a.f51324s, m22423v());
                return d;
            } catch (Exception unused) {
                return d;
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    /* renamed from: c */
    private String m22441c(String str) {
        if (str == null) {
            return String.valueOf(System.currentTimeMillis());
        }
        return str + System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public Bundle m22437d(String str) {
        Bundle bundle = new Bundle();
        if (TextUtils.isEmpty(str)) {
            return bundle;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                bundle.putString(next, jSONObject.optString(next));
            }
            bundle.putLong(f51900S, 604800L);
            bundle.putString("accessToken", bundle.getString("access_token"));
            bundle.putString("expiration", bundle.getString("expires_in"));
            bundle.putString("refreshToken", bundle.getString("refresh_token"));
            bundle.putString("uid", bundle.getString(C16398a.f51324s));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return bundle;
    }

    /* renamed from: e */
    private Map m22435e(String str) {
        HashMap hashMap = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has(f51906Y)) {
                hashMap.put(f51906Y, jSONObject.getString(f51906Y));
                hashMap.put(f51907Z, jSONObject.getString(f51907Z));
                return hashMap;
            }
            hashMap.put("openid", jSONObject.optString("openid"));
            hashMap.put("screen_name", jSONObject.optString(f51901T));
            hashMap.put("name", jSONObject.optString(f51901T));
            hashMap.put("language", jSONObject.optString("language"));
            hashMap.put(AopConstants.CITY, jSONObject.optString(AopConstants.CITY));
            hashMap.put(AopConstants.PROVINCE, jSONObject.optString(AopConstants.PROVINCE));
            hashMap.put("country", jSONObject.optString("country"));
            hashMap.put("profile_image_url", jSONObject.optString(f51903V));
            hashMap.put("iconurl", jSONObject.optString(f51903V));
            hashMap.put(C16398a.f51324s, jSONObject.optString(C16398a.f51324s));
            hashMap.put("uid", jSONObject.optString(C16398a.f51324s));
            hashMap.put("gender", mo22446b((Object) jSONObject.optString("sex")));
            JSONArray jSONArray = jSONObject.getJSONArray(f51905X);
            int length = jSONArray.length();
            if (length > 0) {
                String[] strArr = new String[length];
                for (int i = 0; i < length; i++) {
                    strArr[i] = jSONArray.get(i).toString();
                }
                hashMap.put(f51905X, strArr.toString());
            }
            hashMap.put("access_token", m22422w());
            hashMap.put("refreshToken", m22426s());
            hashMap.put("expires_in", String.valueOf(m22421x()));
            hashMap.put("accessToken", m22422w());
            hashMap.put("refreshToken", m22426s());
            hashMap.put("expiration", String.valueOf(m22421x()));
            return hashMap;
        } catch (JSONException e) {
            e.printStackTrace();
            return Collections.emptyMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m22433f(UMAuthListener uMAuthListener) {
        Runnable runnable;
        String u = m22424u();
        String w = m22422w();
        String a = C16549r.m22405a("https://api.weixin.qq.com/sns/userinfo?access_token=" + w + "&openid=" + u + "&lang=zh_CN");
        if (TextUtils.isEmpty(a) || a.startsWith("##")) {
            C16302a.m23290a(new RunnableC16533b(this, uMAuthListener, a));
            return;
        }
        Map e = m22435e(a);
        if (e == null) {
            C16302a.m23290a(new RunnableC16534c(this, uMAuthListener, a));
            return;
        }
        if (!e.containsKey(f51906Y)) {
            runnable = new RunnableC16536e(this, uMAuthListener, e);
        } else if (((String) e.get(f51906Y)).equals(f51908aa)) {
            m22427r();
            mo22448b(uMAuthListener);
            return;
        } else {
            runnable = new RunnableC16535d(this, uMAuthListener, e);
        }
        C16302a.m23290a(runnable);
    }

    /* renamed from: j */
    private int m22430j() {
        if (!mo22444c()) {
            return 0;
        }
        try {
            return m23125k().getPackageManager().getApplicationInfo("com.tencent.mm", 128).metaData.getInt("com.tencent.mm.BuildInfo.OPEN_SDK_VERSION", 0);
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: p */
    private boolean m22429p() {
        C16548q qVar = this.f51918a;
        if (qVar != null) {
            return qVar.m22410h();
        }
        return false;
    }

    /* renamed from: q */
    private boolean m22428q() {
        C16548q qVar = this.f51918a;
        if (qVar != null) {
            return qVar.m22413e();
        }
        return false;
    }

    /* renamed from: r */
    private void m22427r() {
        C16548q qVar = this.f51918a;
        if (qVar != null) {
            qVar.m22408j();
        }
    }

    /* renamed from: s */
    private String m22426s() {
        C16548q qVar = this.f51918a;
        return qVar != null ? qVar.m22415c() : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public Map m22425t() {
        C16548q qVar = this.f51918a;
        if (qVar != null) {
            return qVar.m22414d();
        }
        return null;
    }

    /* renamed from: u */
    private String m22424u() {
        C16548q qVar = this.f51918a;
        return qVar != null ? qVar.m22416b() : "";
    }

    /* renamed from: v */
    private String m22423v() {
        C16548q qVar = this.f51918a;
        return qVar != null ? qVar.m22418a() : "";
    }

    /* renamed from: w */
    private String m22422w() {
        C16548q qVar = this.f51918a;
        return qVar != null ? qVar.m22412f() : "";
    }

    /* renamed from: x */
    private long m22421x() {
        C16548q qVar = this.f51918a;
        if (qVar != null) {
            return qVar.m22411g();
        }
        return 0L;
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: a */
    public void mo22464a(Context context, PlatformConfig.Platform platform) {
        super.mo22464a(context, platform);
        super.mo22464a(context, platform);
        this.f51918a = new C16548q(context.getApplicationContext(), "weixin");
        this.f51923h = (PlatformConfig.APPIDPlatform) platform;
        this.f51920e = new C16520a(context.getApplicationContext(), this.f51923h.appId);
        this.f51920e.m22480a(this.f51923h.appId);
        C16504c.m22575c("wechat simplify:" + this.f51921f);
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: a */
    public void mo22460a(UMAuthListener uMAuthListener) {
        super.mo22460a(uMAuthListener);
        this.f51925j = uMAuthListener;
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: a */
    public boolean mo22465a() {
        C16548q qVar = this.f51918a;
        if (qVar != null) {
            return qVar.m22409i();
        }
        return false;
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: a */
    public boolean mo22461a(ShareContent shareContent, UMShareListener uMShareListener) {
        Runnable gVar;
        this.f51924i = this.f51923h.getName();
        if (!mo22444c()) {
            if (Config.isJumptoAppStore) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(C16310c.f50897k));
                this.f51137Q.get().startActivity(intent);
            }
            gVar = new RunnableC16532a(this, uMShareListener);
        } else {
            this.f51922g = new C16550s(m22462a(shareContent));
            if (this.f51922g.m23048m() == 64 && (this.f51924i == SHARE_MEDIA.WEIXIN_CIRCLE || this.f51924i == SHARE_MEDIA.WEIXIN_FAVORITE)) {
                gVar = new RunnableC16538g(this, uMShareListener);
            } else {
                this.f51926n = uMShareListener;
                return m22451a(new C16550s(shareContent));
            }
        }
        C16302a.m23290a(gVar);
        return false;
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: b */
    public String mo22446b(Object obj) {
        String str = C16301d.f50859b;
        String str2 = C16301d.f50858a;
        if (obj == null) {
            return "";
        }
        if (obj instanceof String) {
            return (obj.equals(MessageElement.XPATH_PREFIX) || obj.equals("1") || obj.equals(C16508g.f51745M)) ? str : (obj.equals(C8899c.C8901b.f28961f) || obj.equals("2") || obj.equals(C16508g.f51746N)) ? str2 : obj.toString();
        }
        if (!(obj instanceof Integer)) {
            return obj.toString();
        }
        Integer num = (Integer) obj;
        return num.intValue() == 1 ? str : num.intValue() == 2 ? str2 : obj.toString();
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: b */
    public void mo22448b(UMAuthListener uMAuthListener) {
        this.f51925j = uMAuthListener;
        this.f51924i = this.f51923h.getName();
        if (!mo22444c()) {
            if (Config.isJumptoAppStore) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(C16310c.f50897k));
                this.f51137Q.get().startActivity(intent);
            }
            C16302a.m23290a(new RunnableC16541j(this, uMAuthListener));
        } else if (m22429p()) {
            if (!m22428q()) {
                String s = m22426s();
                m22450a("https://api.weixin.qq.com/sns/oauth2/refresh_token?appid=" + this.f51923h.appId + "&grant_type=refresh_token&refresh_token=" + s);
            }
            Map b = m22445b(m22426s());
            if (!b.containsKey(f51906Y) || (!((String) b.get(f51906Y)).equals(f51909ab) && !((String) b.get(f51906Y)).equals(f51910ac))) {
                C16302a.m23290a(new RunnableC16542k(this, b));
                return;
            }
            m22427r();
            mo22448b(uMAuthListener);
        } else {
            C16528i iVar = new C16528i();
            iVar.f51891c = f51917o;
            iVar.f51892d = "123";
            this.f51920e.m22481a(iVar);
        }
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: c */
    public void mo22443c(UMAuthListener uMAuthListener) {
        if (m23123m().isNeedAuthOnGetUserInfo()) {
            m22427r();
        }
        mo22448b((UMAuthListener) new C16546o(this, uMAuthListener));
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: c */
    public boolean mo22444c() {
        return this.f51920e.m22484a();
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: d */
    public void mo22439d(UMAuthListener uMAuthListener) {
        m22427r();
        C16302a.m23290a(new RunnableC16540i(this, uMAuthListener));
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: d */
    public boolean mo22440d() {
        return true;
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: f */
    public void mo22434f() {
        super.mo22434f();
        this.f51925j = null;
    }

    /* renamed from: g */
    public AbstractC16525f m22432g() {
        return this.f51919ad;
    }

    /* renamed from: i */
    public C16520a m22431i() {
        return this.f51920e;
    }
}
