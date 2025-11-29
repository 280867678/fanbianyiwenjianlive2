package com.wasai.apk.wxapi;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.Point;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.p168a.p169a.JSON;
import com.p168a.p169a.JSONObject;
import com.tencent.connect.common.Constants;
import com.tencent.p409mm.opensdk.modelbase.BaseReq;
import com.tencent.p409mm.opensdk.modelbase.BaseResp;
import com.tencent.p409mm.opensdk.modelmsg.SendAuth;
import com.tencent.p409mm.opensdk.openapi.IWXAPI;
import com.tencent.p409mm.opensdk.openapi.IWXAPIEventHandler;
import com.tencent.p409mm.opensdk.openapi.WXAPIFactory;
import com.wasai.apk.R;
import com.wasai.apk.activity.ApplyVerifyHandActivity;
import com.wasai.apk.activity.ChooseGenderActivity;
import com.wasai.apk.activity.MainActivity;
import com.wasai.apk.base.AppManager;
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
public class WXEntryActivity extends Activity implements IWXAPIEventHandler {

    /* renamed from: a */
    private IWXAPI f23572a;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f23572a = WXAPIFactory.createWXAPI(getApplicationContext(), "wxa54709efb00a052d", true);
        this.f23572a.registerApp("wxa54709efb00a052d");
        this.f23572a.handleIntent(getIntent(), this);
        C6047k.m3851a("wxonCreate: ");
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        this.f23572a.handleIntent(intent, this);
        C6047k.m3851a("wxonActivityResult: ");
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        this.f23572a.handleIntent(intent, this);
        finish();
    }

    @Override // com.tencent.p409mm.opensdk.openapi.IWXAPIEventHandler
    public void onReq(BaseReq baseReq) {
        C6047k.m3851a("baseReq:" + JSON.m17447a(baseReq));
    }

    @Override // com.tencent.p409mm.opensdk.openapi.IWXAPIEventHandler
    public void onResp(BaseResp baseResp) {
        C6047k.m3851a("baseResp:" + JSON.m17447a(baseResp));
        C6047k.m3851a("baseResp:" + baseResp.errStr + "," + baseResp.openId + "," + baseResp.transaction + "," + baseResp.errCode);
        int i = baseResp.errCode;
        if (i == -4) {
            finish();
        } else if (i != -2) {
            if (i != 0) {
                finish();
            } else if (baseResp.getType() == 1) {
                SendAuth.Resp resp = (SendAuth.Resp) baseResp;
                if (!TextUtils.isEmpty(resp.code)) {
                    m3340a(resp.code);
                    return;
                }
                ToastUtil.m3822a(getApplicationContext(), (int) R.string.login_fail);
                finish();
            } else if (baseResp.getType() == 2) {
                C6047k.m3851a("微信分享成功");
                if (AppManager.m4489h().m4486k()) {
                    m3349a();
                    return;
                }
                ToastUtil.m3822a(getApplicationContext(), (int) R.string.share_success);
                finish();
            }
        } else if (baseResp.getType() == 1) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.login_cancel);
            finish();
        } else if (baseResp.getType() == 2) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.share_cancel);
            finish();
        }
    }

    /* renamed from: a */
    private void m3340a(String str) {
        OkHttpUtils.m388d().m380a(ChatApi.f21947l).m383a("appid", "wxa54709efb00a052d").m383a("secret", "e60c108859e40ad37bb727f22fea2073").m383a(JThirdPlatFormInterface.KEY_CODE, str).m383a("grant_type", "authorization_code").m384a().m350b(new StringCallback() { // from class: com.wasai.apk.wxapi.WXEntryActivity.1
            @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                ToastUtil.m3822a(WXEntryActivity.this.getApplicationContext(), (int) R.string.login_fail);
                WXEntryActivity.this.finish();
            }

            /* renamed from: a */
            public void onResponse(String str2, int i) {
                if (!TextUtils.isEmpty(str2)) {
                    JSONObject b = JSON.m17434b(str2);
                    String h = b.m16959h(Constants.PARAM_ACCESS_TOKEN);
                    String h2 = b.m16959h("openid");
                    if (TextUtils.isEmpty(h) || TextUtils.isEmpty(h2)) {
                        ToastUtil.m3822a(WXEntryActivity.this.getApplicationContext(), (int) R.string.login_fail);
                    } else {
                        WXEntryActivity.this.m3339a(h, h2);
                    }
                } else {
                    ToastUtil.m3822a(WXEntryActivity.this.getApplicationContext(), (int) R.string.login_fail);
                    WXEntryActivity.this.finish();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3339a(String str, String str2) {
        OkHttpUtils.m388d().m380a(ChatApi.f21948m).m383a(Constants.PARAM_ACCESS_TOKEN, str).m383a("openid", str2).m384a().m350b(new StringCallback() { // from class: com.wasai.apk.wxapi.WXEntryActivity.2
            @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                ToastUtil.m3822a(WXEntryActivity.this.getApplicationContext(), (int) R.string.login_fail);
                WXEntryActivity.this.finish();
            }

            /* renamed from: a */
            public void onResponse(String str3, int i) {
                if (!TextUtils.isEmpty(str3)) {
                    JSONObject b = JSON.m17434b(str3);
                    if (b == null) {
                        ToastUtil.m3822a(WXEntryActivity.this.getApplicationContext(), (int) R.string.login_fail);
                        WXEntryActivity.this.finish();
                    } else if (!AppManager.m4489h().m4487j()) {
                        WXEntryActivity.this.m3346a(b);
                    } else {
                        C6047k.m3851a("绑定微信号 提现");
                        String h = b.m16959h("nickname");
                        String h2 = b.m16959h("headimgurl");
                        String h3 = b.m16959h("openid");
                        Intent intent = new Intent("com.wasai.apk.account");
                        intent.putExtra("wechat_nick_info", h);
                        intent.putExtra("wechat_head_url", h2);
                        intent.putExtra("wechat_open_id", h3);
                        WXEntryActivity.this.sendBroadcast(intent);
                        WXEntryActivity.this.finish();
                    }
                } else {
                    ToastUtil.m3822a(WXEntryActivity.this.getApplicationContext(), (int) R.string.login_fail);
                    WXEntryActivity.this.finish();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3346a(final JSONObject eVar) {
        OkHttpUtils.m388d().m380a(ChatApi.f21924cn).m384a().m350b(new StringCallback() { // from class: com.wasai.apk.wxapi.WXEntryActivity.3
            @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar2, Exception exc, int i) {
                WXEntryActivity.this.m3345a(eVar, "0.0.0.0");
            }

            /* renamed from: a */
            public void onResponse(String str, int i) {
                C6047k.m3851a("WX真实IP: " + str);
                if (TextUtils.isEmpty(str) || !str.contains("{") || !str.contains("}")) {
                    WXEntryActivity.this.m3345a(eVar, "0.0.0.0");
                    return;
                }
                try {
                    String substring = str.substring(str.indexOf("{"), str.indexOf("}") + 1);
                    C6047k.m3851a("截取的: " + substring);
                    String h = JSON.m17434b(substring).m16959h("cip");
                    if (!TextUtils.isEmpty(h)) {
                        WXEntryActivity.this.m3345a(eVar, h);
                    } else {
                        WXEntryActivity.this.m3345a(eVar, "0.0.0.0");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    WXEntryActivity.this.m3345a(eVar, "0.0.0.0");
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3345a(JSONObject eVar, String str) {
        String h = eVar.m16959h("openid");
        if (TextUtils.isEmpty(h)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.we_chat_fail);
            finish();
            return;
        }
        final String h2 = eVar.m16959h("nickname");
        final String h3 = eVar.m16959h("headimgurl");
        String h4 = eVar.m16959h("city");
        String str2 = "Android " + SystemUtil.m3830a();
        String a = SystemUtil.m3829a(getApplicationContext());
        HashMap hashMap = new HashMap();
        if (TextUtils.isEmpty(h)) {
            h = "";
        }
        hashMap.put("openId", h);
        hashMap.put("nickName", TextUtils.isEmpty(h2) ? "" : h2);
        hashMap.put("handImg", TextUtils.isEmpty(h3) ? "" : h3);
        if (TextUtils.isEmpty(h4)) {
            h4 = "";
        }
        hashMap.put("city", h4);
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
        OkHttpUtils.m387e().m380a(ChatApi.f21949n).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<ChatUserInfo>>() { // from class: com.wasai.apk.wxapi.WXEntryActivity.4
            /* renamed from: a */
            public void onResponse(BaseResponse<ChatUserInfo> baseResponse, int i) {
                if (baseResponse == null) {
                    ToastUtil.m3822a(WXEntryActivity.this.getApplicationContext(), (int) R.string.login_fail);
                    WXEntryActivity.this.finish();
                } else if (baseResponse.m_istatus == 1) {
                    CodeUtil.m3877c(WXEntryActivity.this.getApplicationContext());
                    ChatUserInfo chatUserInfo = baseResponse.m_object;
                    if (chatUserInfo != null) {
                        chatUserInfo.nickName = h2;
                        chatUserInfo.headUrl = h3;
                        AppManager.m4489h().m4505a(chatUserInfo);
                        SharedPreferenceHelper.m4352a(WXEntryActivity.this.getApplicationContext(), chatUserInfo);
                        ToastUtil.m3822a(WXEntryActivity.this.getApplicationContext(), (int) R.string.login_success);
                        if (chatUserInfo.t_sex == 2) {
                            Intent intent = new Intent(WXEntryActivity.this.getApplicationContext(), ChooseGenderActivity.class);
                            intent.putExtra("nick_name", h2);
                            intent.putExtra("mine_head_url", h3);
                            WXEntryActivity.this.startActivity(intent);
                        } else {
                            WXEntryActivity.this.startActivity(new Intent(WXEntryActivity.this.getApplicationContext(), MainActivity.class));
                        }
                        WXEntryActivity.this.sendBroadcast(new Intent("com.wasai.apk.close"));
                        WXEntryActivity.this.finish();
                        return;
                    }
                    if (!TextUtils.isEmpty(baseResponse.m_strMessage)) {
                        ToastUtil.m3821a(WXEntryActivity.this.getApplicationContext(), baseResponse.m_strMessage);
                    } else {
                        ToastUtil.m3822a(WXEntryActivity.this.getApplicationContext(), (int) R.string.login_fail);
                    }
                    WXEntryActivity.this.finish();
                } else if (baseResponse.m_istatus == -1) {
                    String str3 = baseResponse.m_strMessage;
                    Intent intent2 = new Intent("com.wasai.apk.beenclose");
                    intent2.putExtra("been_close", str3);
                    WXEntryActivity.this.sendBroadcast(intent2);
                    WXEntryActivity.this.finish();
                } else if (baseResponse.m_istatus == -200) {
                    ToastUtil.m3822a(WXEntryActivity.this.getApplicationContext(), (int) R.string.seven_days);
                    WXEntryActivity.this.finish();
                } else {
                    ToastUtil.m3822a(WXEntryActivity.this.getApplicationContext(), (int) R.string.login_fail);
                    WXEntryActivity.this.finish();
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar2, Exception exc, int i) {
                super.onError(eVar2, exc, i);
                ToastUtil.m3822a(WXEntryActivity.this.getApplicationContext(), (int) R.string.login_fail);
                WXEntryActivity.this.finish();
            }
        });
    }

    /* renamed from: a */
    private void m3349a() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", m3338b());
        OkHttpUtils.m387e().m380a(ChatApi.f21804aZ).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<Integer>>() { // from class: com.wasai.apk.wxapi.WXEntryActivity.5
            /* renamed from: a */
            public void onResponse(BaseResponse<Integer> baseResponse, int i) {
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    WXEntryActivity.this.finish();
                } else {
                    WXEntryActivity.this.m3348a(baseResponse.m_object.intValue());
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                WXEntryActivity.this.finish();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3348a(int i) {
        Dialog dialog = new Dialog(this, R.style.DialogStyle_Dark_Background);
        View inflate = LayoutInflater.from(this).inflate(R.layout.dialog_share_qun_success_layout, (ViewGroup) null);
        m3347a(inflate, dialog, i);
        dialog.setContentView(inflate);
        Point point = new Point();
        getWindowManager().getDefaultDisplay().getSize(point);
        Window window = dialog.getWindow();
        if (window != null) {
            window.getAttributes().width = point.x;
            window.setGravity(17);
        }
        dialog.setCanceledOnTouchOutside(false);
        dialog.setCancelable(false);
        if (!isFinishing()) {
            dialog.show();
        }
    }

    /* renamed from: a */
    private void m3347a(View view, final Dialog dialog, int i) {
        TextView textView = (TextView) view.findViewById(R.id.des_tv);
        TextView textView2 = (TextView) view.findViewById(R.id.confirm_tv);
        final int i2 = 3 - i;
        if (i2 > 0) {
            textView.setText(getResources().getString(R.string.need_one) + i2 + getResources().getString(R.string.need_two));
            textView2.setText(getResources().getString(R.string.continue_share));
        } else {
            textView.setText(getResources().getString(R.string.back_app));
            textView2.setText(getResources().getString(R.string.back_and_verify));
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.wxapi.WXEntryActivity.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                dialog.dismiss();
                if (i2 > 0) {
                    WXEntryActivity.this.finish();
                    return;
                }
                WXEntryActivity.this.sendBroadcast(new Intent("com.wasai.apk.qunclose"));
                WXEntryActivity.this.startActivity(new Intent(WXEntryActivity.this.getApplicationContext(), ApplyVerifyHandActivity.class));
                WXEntryActivity.this.finish();
            }
        });
    }

    /* renamed from: b */
    private String m3338b() {
        if (AppManager.m4489h() == null) {
            return "";
        }
        ChatUserInfo f = AppManager.m4489h().m4491f();
        if (f == null) {
            return String.valueOf(SharedPreferenceHelper.m4355a(getApplicationContext()).t_id);
        }
        int i = f.t_id;
        if (i >= 0) {
            return String.valueOf(i);
        }
        return "";
    }
}
