package com.umeng.p412qq.handler;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.umeng.p412qq.p413a.C16241j;
import com.umeng.socialize.PlatformConfig;
import com.umeng.socialize.SocializeException;
import com.umeng.socialize.UMAuthListener;
import com.umeng.socialize.UMShareListener;
import com.umeng.socialize.handler.UMSSOHandler;
import com.umeng.socialize.net.dplus.C16398a;
import com.umeng.socialize.utils.C16504c;
import com.umeng.socialize.utils.C16508g;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.qq.handler.UmengQBaseHandler */
/* loaded from: classes5.dex */
public abstract class UmengQBaseHandler extends UMSSOHandler {

    /* renamed from: S */
    private static final String f50572S = "UmengQBaseHandler";

    /* renamed from: g */
    protected static final String f50573g = "nickname";

    /* renamed from: h */
    protected static final String f50574h = "figureurl_qq_2";

    /* renamed from: i */
    protected static final String f50575i = "is_yellow_year_vip";

    /* renamed from: j */
    protected static final String f50576j = "yellow_vip_level";

    /* renamed from: k */
    protected static final String f50577k = "msg";

    /* renamed from: l */
    protected static final String f50578l = "vip";

    /* renamed from: m */
    protected static final String f50579m = "level";

    /* renamed from: n */
    protected static final String f50580n = "ret";

    /* renamed from: o */
    protected static final String f50581o = "is_yellow_vip";

    /* renamed from: a */
    protected ProgressDialog f50582a = null;

    /* renamed from: b */
    protected String f50583b = "6.7.1";

    /* renamed from: c */
    public PlatformConfig.APPIDPlatform f50584c = null;

    /* renamed from: d */
    protected UMAuthListener f50585d;

    /* renamed from: e */
    protected C16241j f50586e;

    /* renamed from: f */
    protected UMShareListener f50587f;

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: a */
    public void mo22464a(Context context, PlatformConfig.Platform platform) {
        super.mo22464a(context, platform);
        C16504c.m22575c("qq simplify version:" + this.f50583b);
        this.f50584c = (PlatformConfig.APPIDPlatform) platform;
        C16504c.m22574c("appid", "appid qq:" + this.f50584c.appId);
        this.f50586e = C16241j.m23487a(this.f50584c.appId, context);
        if (this.f50586e == null) {
            C16504c.m22577b(f50572S, C16508g.f51735C);
            throw new SocializeException(C16508g.f51735C);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public Bundle m23466a(Object obj) {
        Bundle bundle = new Bundle();
        if (obj == null) {
            return bundle;
        }
        String trim = obj.toString().trim();
        if (TextUtils.isEmpty(trim)) {
            return bundle;
        }
        JSONObject jSONObject = null;
        try {
            jSONObject = new JSONObject(trim);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        if (jSONObject == null) {
            return bundle;
        }
        bundle.putString("auth_time", jSONObject.optString("auth_time", ""));
        bundle.putString("pay_token", jSONObject.optString("pay_token", ""));
        bundle.putString(C16398a.f51320o, jSONObject.optString(C16398a.f51320o, ""));
        bundle.putString(f50580n, String.valueOf(jSONObject.optInt(f50580n, -1)));
        bundle.putString("sendinstall", jSONObject.optString("sendinstall", ""));
        bundle.putString("page_type", jSONObject.optString("page_type", ""));
        bundle.putString("appid", jSONObject.optString("appid", ""));
        bundle.putString("openid", jSONObject.optString("openid", ""));
        bundle.putString("uid", jSONObject.optString("openid", ""));
        bundle.putString("expires_in", jSONObject.optString("expires_in", ""));
        bundle.putString("pfkey", jSONObject.optString("pfkey", ""));
        bundle.putString("access_token", jSONObject.optString("access_token", ""));
        bundle.putString("accessToken", jSONObject.optString("access_token", ""));
        return bundle;
    }
}
