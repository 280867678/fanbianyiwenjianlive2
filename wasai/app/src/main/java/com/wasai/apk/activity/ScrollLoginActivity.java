package com.wasai.apk.activity;

import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import butterknife.OnClick;
import com.p168a.p169a.JSON;
import com.p168a.p169a.JSONObject;
import com.tencent.connect.UserInfo;
import com.tencent.connect.common.Constants;
import com.tencent.open.SocialConstants;
import com.tencent.p409mm.opensdk.modelmsg.SendAuth;
import com.tencent.p409mm.opensdk.openapi.IWXAPI;
import com.tencent.p409mm.opensdk.openapi.WXAPIFactory;
import com.tencent.tauth.IUiListener;
import com.tencent.tauth.Tencent;
import com.tencent.tauth.UiError;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.ChatUserInfo;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p429d.SharedPreferenceHelper;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.CodeUtil;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.SystemUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import com.zhy.p455a.p456a.p458b.StringCallback;
import java.util.HashMap;
import p054c.Call;

/* loaded from: classes2.dex */
public class ScrollLoginActivity extends BaseActivity {
    private Dialog mBeenCloseDialog;
    private C5265b mMyBroadcastReceiver;
    private Tencent mTencent;
    private IWXAPI mWxApi;

    @Override // com.wasai.apk.base.BaseActivity
    protected boolean supportFullScreen() {
        return true;
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_scroll_login_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        needHeader(false);
        initStart();
        saveClipShareUserId();
    }

    private void initStart() {
        this.mWxApi = WXAPIFactory.createWXAPI(this, "wxa54709efb00a052d", true);
        this.mWxApi.registerApp("wxa54709efb00a052d");
        this.mTencent = Tencent.createInstance("1110707237", getApplicationContext());
        this.mMyBroadcastReceiver = new C5265b();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.wasai.apk.close");
        intentFilter.addAction("com.wasai.apk.beenclose");
        registerReceiver(this.mMyBroadcastReceiver, intentFilter);
        if (getIntent().getBooleanExtra("been_close", false)) {
            String stringExtra = getIntent().getStringExtra("been_close_des");
            if (!TextUtils.isEmpty(stringExtra)) {
                showBeenCloseDialog(stringExtra);
            } else {
                showBeenCloseDialog(getResources().getString(R.string.been_suspend));
            }
        }
    }

    @OnClick
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.agree_tv) {
            Intent intent = new Intent(getApplicationContext(), CommonWebViewActivity.class);
            intent.putExtra("title", getResources().getString(R.string.agree_detail));
            intent.putExtra(SocialConstants.PARAM_URL, "file:///android_asset/agree.html");
            startActivity(intent);
        } else if (id == R.id.phone_tv) {
            startActivity(new Intent(getApplicationContext(), PhoneLoginActivity.class));
        } else if (id == R.id.qq_tv) {
            loginQQ();
        } else if (id == R.id.we_chat_tv) {
            loginToWeiXin();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loginQQWay(JSONObject eVar, String str) {
        String openId = this.mTencent.getOpenId();
        if (TextUtils.isEmpty(openId)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.qq_fail);
            return;
        }
        showLoadingDialog();
        final String h = eVar.m16959h("nickname");
        final String h2 = eVar.m16959h("figureurl_qq_2");
        if (TextUtils.isEmpty(h2)) {
            h2 = eVar.m16959h("figureurl_2");
        }
        String h3 = eVar.m16959h("city");
        String str2 = "Android " + SystemUtil.m3830a();
        String a = SystemUtil.m3829a(getApplicationContext());
        HashMap hashMap = new HashMap();
        if (TextUtils.isEmpty(openId)) {
            openId = "";
        }
        hashMap.put("openId", openId);
        hashMap.put("nickName", TextUtils.isEmpty(h) ? "" : h);
        hashMap.put("handImg", TextUtils.isEmpty(h2) ? "" : h2);
        if (TextUtils.isEmpty(h3)) {
            h3 = "";
        }
        hashMap.put("city", h3);
        hashMap.put("t_phone_type", "Android");
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        hashMap.put("t_system_version", str2);
        hashMap.put("deviceNumber", a);
        hashMap.put("ip", str);
        String e = AppManager.m4489h().m4492e();
        if (TextUtils.isEmpty(e)) {
            e = CodeUtil.m3880a(getApplicationContext());
        }
        hashMap.put("shareUserId", e);
        OkHttpUtils.m387e().m380a(ChatApi.f21950o).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<ChatUserInfo>>() { // from class: com.wasai.apk.activity.ScrollLoginActivity.1
            /* renamed from: a */
            public void onResponse(BaseResponse<ChatUserInfo> baseResponse, int i) {
                ScrollLoginActivity.this.dismissLoadingDialog();
                if (baseResponse == null) {
                    ToastUtil.m3822a(ScrollLoginActivity.this.getApplicationContext(), (int) R.string.login_fail);
                } else if (baseResponse.m_istatus == 1) {
                    CodeUtil.m3877c(ScrollLoginActivity.this.getApplicationContext());
                    ChatUserInfo chatUserInfo = baseResponse.m_object;
                    if (chatUserInfo != null) {
                        chatUserInfo.nickName = h;
                        chatUserInfo.headUrl = h2;
                        AppManager.m4489h().m4505a(chatUserInfo);
                        SharedPreferenceHelper.m4352a(ScrollLoginActivity.this.getApplicationContext(), chatUserInfo);
                        ToastUtil.m3822a(ScrollLoginActivity.this.getApplicationContext(), (int) R.string.login_success);
                        if (chatUserInfo.t_sex == 2) {
                            Intent intent = new Intent(ScrollLoginActivity.this.getApplicationContext(), ChooseGenderActivity.class);
                            intent.putExtra("nick_name", h);
                            intent.putExtra("mine_head_url", h2);
                            ScrollLoginActivity.this.startActivity(intent);
                        } else {
                            ScrollLoginActivity.this.startActivity(new Intent(ScrollLoginActivity.this.getApplicationContext(), MainActivity.class));
                        }
                        ScrollLoginActivity.this.finish();
                    } else if (!TextUtils.isEmpty(baseResponse.m_strMessage)) {
                        ToastUtil.m3821a(ScrollLoginActivity.this.getApplicationContext(), baseResponse.m_strMessage);
                    } else {
                        ToastUtil.m3822a(ScrollLoginActivity.this.getApplicationContext(), (int) R.string.login_fail);
                    }
                } else if (baseResponse.m_istatus == -1) {
                    String str3 = baseResponse.m_strMessage;
                    if (!TextUtils.isEmpty(str3)) {
                        ScrollLoginActivity.this.showBeenCloseDialog(str3);
                    } else {
                        ToastUtil.m3822a(ScrollLoginActivity.this.getApplicationContext(), (int) R.string.login_fail);
                    }
                } else if (baseResponse.m_istatus == -200) {
                    ToastUtil.m3822a(ScrollLoginActivity.this.getApplicationContext(), (int) R.string.seven_days);
                } else if (!TextUtils.isEmpty(baseResponse.m_strMessage)) {
                    ToastUtil.m3821a(ScrollLoginActivity.this.getApplicationContext(), baseResponse.m_strMessage);
                } else {
                    ToastUtil.m3822a(ScrollLoginActivity.this.getApplicationContext(), (int) R.string.login_fail);
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar2, Exception exc, int i) {
                super.onError(eVar2, exc, i);
                ScrollLoginActivity.this.dismissLoadingDialog();
                ToastUtil.m3822a(ScrollLoginActivity.this.getApplicationContext(), (int) R.string.login_fail);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.wasai.apk.activity.ScrollLoginActivity$b */
    /* loaded from: classes2.dex */
    public class C5265b extends BroadcastReceiver {
        C5265b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (TextUtils.isEmpty(action) || !action.equals("com.wasai.apk.beenclose")) {
                ScrollLoginActivity.this.finish();
                return;
            }
            ScrollLoginActivity.this.showBeenCloseDialog(intent.getStringExtra("been_close"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showBeenCloseDialog(String str) {
        this.mBeenCloseDialog = new Dialog(this.mContext, R.style.DialogStyle_Dark_Background);
        View inflate = LayoutInflater.from(this.mContext).inflate(R.layout.dialog_been_close_layout, (ViewGroup) null);
        setDialogView(inflate, this.mBeenCloseDialog, str);
        this.mBeenCloseDialog.setContentView(inflate);
        Point point = new Point();
        getWindowManager().getDefaultDisplay().getSize(point);
        Window window = this.mBeenCloseDialog.getWindow();
        if (window != null) {
            window.getAttributes().width = point.x;
            window.setGravity(17);
        }
        this.mBeenCloseDialog.setCanceledOnTouchOutside(false);
        if (!isFinishing() && !this.mBeenCloseDialog.isShowing()) {
            this.mBeenCloseDialog.show();
        }
    }

    private void setDialogView(View view, final Dialog dialog, String str) {
        ((TextView) view.findViewById(R.id.des_tv)).setText(str);
        ((TextView) view.findViewById(R.id.cancel_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.ScrollLoginActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                dialog.dismiss();
            }
        });
        ((TextView) view.findViewById(R.id.confirm_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.ScrollLoginActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                Intent intent = new Intent(ScrollLoginActivity.this.getApplicationContext(), CommonWebViewActivity.class);
                intent.putExtra("title", ScrollLoginActivity.this.getResources().getString(R.string.agree_detail));
                intent.putExtra(SocialConstants.PARAM_URL, "file:///android_asset/agree.html");
                ScrollLoginActivity.this.startActivity(intent);
                dialog.dismiss();
            }
        });
    }

    private void loginQQ() {
        if (!this.mTencent.isSessionValid()) {
            this.mTencent.login(this, "all", new C5263a());
            return;
        }
        this.mTencent.logout(this);
        this.mTencent.login(this, "all", new C5263a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.wasai.apk.activity.ScrollLoginActivity$a */
    /* loaded from: classes2.dex */
    public class C5263a implements IUiListener {
        private C5263a() {
        }

        @Override // com.tencent.tauth.IUiListener
        public void onComplete(Object obj) {
            try {
                ScrollLoginActivity.this.mTencent.setOpenId(((org.json.JSONObject) obj).getString("openid"));
                ScrollLoginActivity.this.mTencent.setAccessToken(((org.json.JSONObject) obj).getString(Constants.PARAM_ACCESS_TOKEN), ((org.json.JSONObject) obj).getString(Constants.PARAM_EXPIRES_IN));
            } catch (Exception e) {
                e.printStackTrace();
            }
            new UserInfo(ScrollLoginActivity.this.getApplicationContext(), ScrollLoginActivity.this.mTencent.getQQToken()).getUserInfo(new IUiListener() { // from class: com.wasai.apk.activity.ScrollLoginActivity.a.1
                @Override // com.tencent.tauth.IUiListener
                public void onComplete(Object obj2) {
                    try {
                        if (!TextUtils.isEmpty(obj2.toString())) {
                            ScrollLoginActivity.this.getQQWayRealIp(JSON.m17434b(obj2.toString()));
                        } else {
                            ToastUtil.m3822a(ScrollLoginActivity.this.getApplicationContext(), (int) R.string.login_fail);
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        ToastUtil.m3822a(ScrollLoginActivity.this.getApplicationContext(), (int) R.string.login_fail);
                    }
                }

                @Override // com.tencent.tauth.IUiListener
                public void onError(UiError uiError) {
                    ToastUtil.m3822a(ScrollLoginActivity.this.getApplicationContext(), (int) R.string.login_fail);
                }

                @Override // com.tencent.tauth.IUiListener
                public void onCancel() {
                    ToastUtil.m3822a(ScrollLoginActivity.this.getApplicationContext(), (int) R.string.login_cancel);
                }
            });
        }

        @Override // com.tencent.tauth.IUiListener
        public void onError(UiError uiError) {
            ToastUtil.m3822a(ScrollLoginActivity.this.getApplicationContext(), (int) R.string.qq_login_fail);
        }

        @Override // com.tencent.tauth.IUiListener
        public void onCancel() {
            ToastUtil.m3822a(ScrollLoginActivity.this.getApplicationContext(), (int) R.string.login_cancel);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getQQWayRealIp(final JSONObject eVar) {
        OkHttpUtils.m388d().m380a(ChatApi.f21924cn).m384a().m350b(new StringCallback() { // from class: com.wasai.apk.activity.ScrollLoginActivity.4
            @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar2, Exception exc, int i) {
                ScrollLoginActivity.this.loginQQWay(eVar, "0.0.0.0");
            }

            /* renamed from: a */
            public void onResponse(String str, int i) {
                if (TextUtils.isEmpty(str) || !str.contains("{") || !str.contains("}")) {
                    ScrollLoginActivity.this.loginQQWay(eVar, "0.0.0.0");
                    return;
                }
                try {
                    String h = JSON.m17434b(str.substring(str.indexOf("{"), str.indexOf("}") + 1)).m16959h("cip");
                    if (!TextUtils.isEmpty(h)) {
                        ScrollLoginActivity.this.loginQQWay(eVar, h);
                    } else {
                        ScrollLoginActivity.this.loginQQWay(eVar, "0.0.0.0");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    ScrollLoginActivity.this.loginQQWay(eVar, "0.0.0.0");
                }
            }
        });
    }

    private void loginToWeiXin() {
        IWXAPI iwxapi = this.mWxApi;
        if (iwxapi == null || !iwxapi.isWXAppInstalled()) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.not_install_we_chat);
            return;
        }
        SendAuth.Req req = new SendAuth.Req();
        req.scope = "snsapi_userinfo";
        req.state = "wechat_sdk_微信登录";
        if (this.mWxApi.sendReq(req)) {
            AppManager.m4489h().m4496b(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Tencent.onActivityResultData(i, i2, intent, new C5263a());
        if (i == 10100 && i2 == 11101) {
            Tencent.handleResultData(intent, new C5263a());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Dialog dialog = this.mBeenCloseDialog;
        if (dialog != null) {
            dialog.dismiss();
            this.mBeenCloseDialog = null;
        }
        C5265b bVar = this.mMyBroadcastReceiver;
        if (bVar != null) {
            unregisterReceiver(bVar);
        }
    }

    private void saveClipShareUserId() {
        String b = CodeUtil.m3878b(getApplicationContext());
        C6047k.m3850a("==-", b);
        if (!TextUtils.isEmpty(b) && !b.equals("0")) {
            SharedPreferenceHelper.m4320j(getApplicationContext(), b);
        }
    }
}
