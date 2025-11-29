package com.wasai.apk.p429d;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.alipay.sdk.app.PayTask;
import com.p168a.p169a.JSON;
import com.p168a.p169a.JSONObject;
import com.tencent.open.SocialConstants;
import com.tencent.p409mm.opensdk.modelbiz.WXLaunchMiniProgram;
import com.tencent.p409mm.opensdk.modelpay.PayReq;
import com.tencent.p409mm.opensdk.openapi.IWXAPI;
import com.tencent.p409mm.opensdk.openapi.WXAPIFactory;
import com.wasai.apk.R;
import com.wasai.apk.activity.PayInnerWebViewActivity;
import com.wasai.apk.activity.PayWebViewActivity;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p434i.PayResult;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import com.zhy.p455a.p456a.p458b.StringCallback;
import java.util.HashMap;
import java.util.Map;
import p054c.Call;

/* renamed from: com.wasai.apk.d.m */
/* loaded from: classes2.dex */
public class PayHelper {

    /* renamed from: a */
    private static Handler f22110a = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    public static void m4375a(Activity activity, int i, int i2, int i3) {
        m4372a(activity, ChatApi.f21815ak, i, i2, i3);
    }

    /* renamed from: b */
    public static void m4369b(Activity activity, int i, int i2, int i3) {
        m4372a(activity, ChatApi.f21814aj, i, i2, i3);
    }

    /* renamed from: a */
    private static void m4372a(final Activity activity, String str, int i, final int i2, int i3) {
        final ProgressDialog a = m4376a(activity);
        HashMap hashMap = new HashMap();
        hashMap.put("userId", Integer.valueOf(AppManager.m4489h().m4491f().t_id));
        hashMap.put("setMealId", String.valueOf(i));
        hashMap.put("payType", String.valueOf(i2));
        hashMap.put("payDeployId", String.valueOf(i3));
        OkHttpUtils.m387e().m380a(str).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new StringCallback() { // from class: com.wasai.apk.d.m.1
            @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i4) {
                if (!activity.isFinishing()) {
                    a.dismiss();
                    ToastUtil.m3823a((int) R.string.system_error);
                }
            }

            /* renamed from: a */
            public void onResponse(String str2, int i4) {
                if (!activity.isFinishing()) {
                    a.dismiss();
                    PayHelper.m4368b(activity, i2, str2);
                }
            }
        });
    }

    /* renamed from: a */
    private static ProgressDialog m4376a(Activity activity) {
        ProgressDialog progressDialog = new ProgressDialog(activity);
        progressDialog.setMessage("请稍候...");
        progressDialog.setCancelable(false);
        progressDialog.show();
        return progressDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m4368b(Activity activity, int i, String str) {
        if (!TextUtils.isEmpty(str)) {
            JSONObject b = JSON.m17434b(str);
            if (!b.containsKey("m_istatus") || b.m16960g("m_istatus") != 1) {
                if (b.containsKey("m_strMessage") && !TextUtils.isEmpty(b.m16959h("m_strMessage"))) {
                    ToastUtil.m3820a(b.m16959h("m_strMessage"));
                }
            } else if (i == -2) {
                m4371a(activity, b.m16963d("m_object"));
            } else if (i == -1) {
                String h = b.m16959h("m_object");
                if (!TextUtils.isEmpty(h)) {
                    m4367b(activity, h);
                } else {
                    ToastUtil.m3823a((int) R.string.pay_vip_fail);
                }
            } else if (i == -3) {
                String h2 = b.m16963d("m_object").m16959h("pay_url");
                Log.d("666", "payObject == " + h2);
                if (!TextUtils.isEmpty(h2)) {
                    Intent intent = new Intent(activity, PayInnerWebViewActivity.class);
                    intent.putExtra("title", activity.getString(R.string.pay));
                    intent.putExtra(SocialConstants.PARAM_URL, h2);
                    activity.startActivity(intent);
                    return;
                }
                ToastUtil.m3823a((int) R.string.pay_vip_fail);
            } else if (i == -5) {
                m4370a(b.m16963d("m_object").m16959h("userName"), b.m16963d("m_object").m16959h("path"));
            } else if (i == -6) {
                m4373a(activity, b.m16963d("m_object").m16959h("path"));
            }
        }
    }

    /* renamed from: b */
    private static void m4367b(final Activity activity, final String str) {
        new Thread(new Runnable() { // from class: com.wasai.apk.d.m.2
            @Override // java.lang.Runnable
            public void run() {
                final Map<String, String> payV2 = new PayTask(activity).payV2(str, true);
                PayHelper.f22110a.post(new Runnable() { // from class: com.wasai.apk.d.m.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!activity.isFinishing()) {
                            PayResult aVar = new PayResult(payV2);
                            aVar.m3975b();
                            if (TextUtils.equals(aVar.m3976a(), "9000")) {
                                ToastUtil.m3823a((int) R.string.pay_vip_success);
                                activity.finish();
                                return;
                            }
                            ToastUtil.m3823a((int) R.string.pay_vip_fail);
                        }
                    }
                });
            }
        }).start();
    }

    /* renamed from: a */
    private static void m4371a(Context context, JSONObject eVar) {
        IWXAPI createWXAPI = WXAPIFactory.createWXAPI(context, "wxa54709efb00a052d", true);
        createWXAPI.registerApp("wxa54709efb00a052d");
        if (createWXAPI.isWXAppInstalled()) {
            try {
                PayReq payReq = new PayReq();
                payReq.appId = eVar.m16959h("appid");
                payReq.partnerId = eVar.m16959h("partnerid");
                payReq.prepayId = eVar.m16959h("prepayid");
                payReq.packageValue = "Sign=WXPay";
                payReq.nonceStr = eVar.m16959h("noncestr");
                payReq.timeStamp = eVar.m16959h("timestamp");
                payReq.sign = eVar.m16959h("sign");
                boolean sendReq = createWXAPI.sendReq(payReq);
                if (sendReq) {
                    AppManager.m4489h().m4500a(false);
                }
                C6047k.m3851a("res : " + sendReq);
            } catch (Exception e) {
                e.printStackTrace();
                ToastUtil.m3823a((int) R.string.pay_vip_fail);
            }
        } else {
            ToastUtil.m3823a((int) R.string.not_install_we_chat);
        }
    }

    /* renamed from: a */
    public static void m4370a(String str, String str2) {
        IWXAPI createWXAPI = WXAPIFactory.createWXAPI(AppManager.m4489h(), "wxa54709efb00a052d");
        WXLaunchMiniProgram.Req req = new WXLaunchMiniProgram.Req();
        req.userName = str;
        req.path = str2;
        req.miniprogramType = 0;
        createWXAPI.sendReq(req);
    }

    /* renamed from: a */
    public static void m4373a(Activity activity, String str) {
        PayWebViewActivity.start(activity, str);
    }
}
