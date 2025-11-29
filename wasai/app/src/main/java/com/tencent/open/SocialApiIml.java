package com.tencent.open;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.CookieSyncManager;
import android.webkit.WebSettings;
import com.tencent.connect.auth.C3999c;
import com.tencent.connect.auth.QQToken;
import com.tencent.connect.common.BaseApi;
import com.tencent.connect.common.Constants;
import com.tencent.connect.common.UIListenerManager;
import com.tencent.open.p413a.C4195f;
import com.tencent.open.p415c.C4222b;
import com.tencent.open.utils.C4234e;
import com.tencent.open.utils.C4235f;
import com.tencent.open.utils.C4237g;
import com.tencent.open.utils.C4238h;
import com.tencent.open.utils.C4244k;
import com.tencent.open.utils.HttpUtils;
import com.tencent.tauth.IUiListener;
import com.tencent.tauth.UiError;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: classes.dex */
public class SocialApiIml extends BaseApi {

    /* renamed from: c */
    private Activity f18826c;

    public SocialApiIml(QQToken qQToken) {
        super(qQToken);
    }

    public SocialApiIml(C3999c cVar, QQToken qQToken) {
        super(cVar, qQToken);
    }

    public void gift(Activity activity, Bundle bundle, IUiListener iUiListener) {
        m5656a(activity, SocialConstants.ACTION_GIFT, bundle, iUiListener);
    }

    public void ask(Activity activity, Bundle bundle, IUiListener iUiListener) {
        m5656a(activity, SocialConstants.ACTION_ASK, bundle, iUiListener);
    }

    /* renamed from: a */
    private void m5656a(Activity activity, String str, Bundle bundle, IUiListener iUiListener) {
        Intent intent;
        this.f18826c = activity;
        Intent c = m5715c(SocialConstants.ACTIVITY_FRIEND_CHOOSER);
        if (c == null) {
            C4195f.m5591c("openSDK_LOG.SocialApiIml", "--askgift--friend chooser not found");
            intent = m5715c(SocialConstants.ACTIVITY_ASK_GIFT);
        } else {
            intent = c;
        }
        bundle.putAll(m5716b());
        if (SocialConstants.ACTION_ASK.equals(str)) {
            bundle.putString("type", SocialConstants.TYPE_REQUEST);
        } else if (SocialConstants.ACTION_GIFT.equals(str)) {
            bundle.putString("type", SocialConstants.TYPE_FREEGIFT);
        }
        m5657a(activity, intent, str, bundle, C4237g.m5486a().m5485a(C4234e.m5503a(), "http://qzs.qq.com/open/mobile/request/sdk_request.html?"), iUiListener, false);
    }

    public void invite(Activity activity, Bundle bundle, IUiListener iUiListener) {
        Intent intent;
        this.f18826c = activity;
        Intent c = m5715c(SocialConstants.ACTIVITY_FRIEND_CHOOSER);
        if (c == null) {
            C4195f.m5591c("openSDK_LOG.SocialApiIml", "--invite--friend chooser not found");
            intent = m5715c(SocialConstants.ACTIVITY_INVITE);
        } else {
            intent = c;
        }
        bundle.putAll(m5716b());
        m5657a(activity, intent, SocialConstants.ACTION_INVITE, bundle, C4237g.m5486a().m5485a(C4234e.m5503a(), "http://qzs.qq.com/open/mobile/invite/sdk_invite.html?"), iUiListener, false);
    }

    public void story(Activity activity, Bundle bundle, IUiListener iUiListener) {
        this.f18826c = activity;
        Intent c = m5715c(SocialConstants.ACTIVITY_STORY);
        bundle.putAll(m5716b());
        m5657a(activity, c, SocialConstants.ACTION_STORY, bundle, C4237g.m5486a().m5485a(C4234e.m5503a(), "http://qzs.qq.com/open/mobile/sendstory/sdk_sendstory_v1.3.html?"), iUiListener, false);
    }

    /* renamed from: a */
    private void m5657a(Activity activity, Intent intent, String str, Bundle bundle, String str2, IUiListener iUiListener, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("-->handleIntent action = ");
        sb.append(str);
        sb.append(", activityIntent = null ? ");
        boolean z2 = true;
        sb.append(intent == null);
        C4195f.m5591c("openSDK_LOG.SocialApiIml", sb.toString());
        if (intent != null) {
            m5658a(activity, intent, str, bundle, iUiListener);
            return;
        }
        C4235f a = C4235f.m5498a(C4234e.m5503a(), this.f18733b.getAppId());
        if (!z && !a.m5490b("C_LoginH5")) {
            z2 = false;
        }
        if (z2) {
            m5655a(activity, str, bundle, str2, iUiListener);
        } else {
            m5720a(activity, bundle, iUiListener);
        }
    }

    /* renamed from: a */
    private void m5658a(Activity activity, Intent intent, String str, Bundle bundle, IUiListener iUiListener) {
        C4195f.m5591c("openSDK_LOG.SocialApiIml", "-->handleIntentWithAgent action = " + str);
        intent.putExtra(Constants.KEY_ACTION, str);
        intent.putExtra(Constants.KEY_PARAMS, bundle);
        UIListenerManager.getInstance().setListenerWithRequestcode(Constants.REQUEST_SOCIAL_API, iUiListener);
        m5721a(activity, intent, Constants.REQUEST_SOCIAL_API);
    }

    /* renamed from: a */
    private void m5655a(Activity activity, String str, Bundle bundle, String str2, IUiListener iUiListener) {
        C4195f.m5591c("openSDK_LOG.SocialApiIml", "-->handleIntentWithH5 action = " + str);
        Intent b = mo5651b("com.tencent.open.agent.AgentActivity");
        IUiListener aVar = new C4181a(activity, iUiListener, str, str2, bundle);
        Intent b2 = mo5651b("com.tencent.open.agent.EncryTokenActivity");
        if (b2 == null || b == null || b.getComponent() == null || b2.getComponent() == null || !b.getComponent().getPackageName().equals(b2.getComponent().getPackageName())) {
            C4195f.m5591c("openSDK_LOG.SocialApiIml", "-->handleIntentWithH5--token activity not found");
            String f = C4244k.m5439f("tencent&sdk&qazxc***14969%%" + this.f18733b.getAccessToken() + this.f18733b.getAppId() + this.f18733b.getOpenId() + "qzone3.4");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(SocialConstants.PARAM_ENCRY_EOKEN, f);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            aVar.onComplete(jSONObject);
            return;
        }
        b2.putExtra("oauth_consumer_key", this.f18733b.getAppId());
        b2.putExtra("openid", this.f18733b.getOpenId());
        b2.putExtra(Constants.PARAM_ACCESS_TOKEN, this.f18733b.getAccessToken());
        b2.putExtra(Constants.KEY_ACTION, SocialConstants.ACTION_CHECK_TOKEN);
        if (m5719a(b2)) {
            C4195f.m5591c("openSDK_LOG.SocialApiIml", "-->handleIntentWithH5--found token activity");
            UIListenerManager.getInstance().setListenerWithRequestcode(Constants.REQUEST_SOCIAL_H5, aVar);
            m5721a(activity, b2, Constants.REQUEST_SOCIAL_H5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m5654a(Context context, String str, Bundle bundle, String str2, IUiListener iUiListener) {
        C4195f.m5597a("openSDK_LOG.SocialApiIml", "OpenUi, showDialog --start");
        CookieSyncManager.createInstance(context);
        bundle.putString("oauth_consumer_key", this.f18733b.getAppId());
        if (this.f18733b.isSessionValid()) {
            bundle.putString(Constants.PARAM_ACCESS_TOKEN, this.f18733b.getAccessToken());
        }
        String openId = this.f18733b.getOpenId();
        if (openId != null) {
            bundle.putString("openid", openId);
        }
        try {
            bundle.putString(Constants.PARAM_PLATFORM_ID, C4234e.m5503a().getSharedPreferences(Constants.PREFERENCE_PF, 0).getString(Constants.PARAM_PLATFORM_ID, Constants.DEFAULT_PF));
        } catch (Exception e) {
            e.printStackTrace();
            bundle.putString(Constants.PARAM_PLATFORM_ID, Constants.DEFAULT_PF);
        }
        String str3 = str2 + HttpUtils.encodeUrl(bundle);
        C4195f.m5594b("openSDK_LOG.SocialApiIml", "OpenUi, showDialog TDialog");
        if (SocialConstants.ACTION_CHALLENGE.equals(str) || SocialConstants.ACTION_BRAG.equals(str)) {
            C4195f.m5594b("openSDK_LOG.SocialApiIml", "OpenUi, showDialog PKDialog");
            new DialogC4214c(this.f18826c, str, str3, iUiListener, this.f18733b).show();
            return;
        }
        new TDialog(this.f18826c, str, str3, iUiListener, this.f18733b).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ProGuard */
    /* renamed from: com.tencent.open.SocialApiIml$a */
    /* loaded from: classes.dex */
    public class C4181a implements IUiListener {

        /* renamed from: b */
        private IUiListener f18828b;

        /* renamed from: c */
        private String f18829c;

        /* renamed from: d */
        private String f18830d;

        /* renamed from: e */
        private Bundle f18831e;

        /* renamed from: f */
        private Activity f18832f;

        C4181a(Activity activity, IUiListener iUiListener, String str, String str2, Bundle bundle) {
            this.f18828b = iUiListener;
            this.f18829c = str;
            this.f18830d = str2;
            this.f18831e = bundle;
        }

        @Override // com.tencent.tauth.IUiListener
        public void onComplete(Object obj) {
            String str;
            try {
                str = ((JSONObject) obj).getString(SocialConstants.PARAM_ENCRY_EOKEN);
            } catch (JSONException e) {
                e.printStackTrace();
                C4195f.m5593b("openSDK_LOG.SocialApiIml", "OpenApi, EncrytokenListener() onComplete error", e);
                str = null;
            }
            this.f18831e.putString("encrytoken", str);
            SocialApiIml socialApiIml = SocialApiIml.this;
            socialApiIml.m5654a((Context) socialApiIml.f18826c, this.f18829c, this.f18831e, this.f18830d, this.f18828b);
            if (TextUtils.isEmpty(str)) {
                C4195f.m5594b("openSDK_LOG.SocialApiIml", "The token get from qq or qzone is empty. Write temp token to localstorage.");
                SocialApiIml.this.writeEncryToken(this.f18832f);
            }
        }

        @Override // com.tencent.tauth.IUiListener
        public void onError(UiError uiError) {
            C4195f.m5594b("openSDK_LOG.SocialApiIml", "OpenApi, EncryptTokenListener() onError" + uiError.errorMessage);
            this.f18828b.onError(uiError);
        }

        @Override // com.tencent.tauth.IUiListener
        public void onCancel() {
            this.f18828b.onCancel();
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public void writeEncryToken(Context context) {
        String str;
        String accessToken = this.f18733b.getAccessToken();
        String appId = this.f18733b.getAppId();
        String openId = this.f18733b.getOpenId();
        if (accessToken == null || accessToken.length() <= 0 || appId == null || appId.length() <= 0 || openId == null || openId.length() <= 0) {
            str = null;
        } else {
            str = C4244k.m5439f("tencent&sdk&qazxc***14969%%" + accessToken + appId + openId + "qzone3.4");
        }
        C4222b bVar = new C4222b(context);
        WebSettings settings = bVar.getSettings();
        settings.setDomStorageEnabled(true);
        settings.setJavaScriptEnabled(true);
        settings.setDatabaseEnabled(true);
        String a = C4237g.m5486a().m5485a(context, "http://qzs.qq.com");
        bVar.loadDataWithBaseURL(a, "<!DOCTYPE HTML><html lang=\"en-US\"><head><meta charset=\"UTF-8\"><title>localStorage Test</title><script type=\"text/javascript\">document.domain = 'qq.com';localStorage[\"" + this.f18733b.getOpenId() + "_" + this.f18733b.getAppId() + "\"]=\"" + str + "\";</script></head><body></body></html>", "text/html", "utf-8", a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.connect.common.BaseApi
    /* renamed from: b */
    public Intent mo5651b(String str) {
        Intent intent = new Intent();
        intent.setClassName(Constants.PACKAGE_QZONE, str);
        Intent intent2 = new Intent();
        intent2.setClassName("com.tencent.mobileqq", str);
        Intent intent3 = new Intent();
        intent3.setClassName(Constants.PACKAGE_QQ_PAD, str);
        if (C4244k.m5447d(C4234e.m5503a()) && C4238h.m5482a(C4234e.m5503a(), intent3)) {
            return intent3;
        }
        if (C4238h.m5482a(C4234e.m5503a(), intent2) && C4238h.m5474c(C4234e.m5503a(), "4.7") >= 0) {
            return intent2;
        }
        if (!C4238h.m5482a(C4234e.m5503a(), intent) || C4238h.m5477a(C4238h.m5481a(C4234e.m5503a(), Constants.PACKAGE_QZONE), "4.2") < 0 || !C4238h.m5480a(C4234e.m5503a(), intent.getComponent().getPackageName(), Constants.SIGNATRUE_QZONE)) {
            return null;
        }
        return intent;
    }
}
