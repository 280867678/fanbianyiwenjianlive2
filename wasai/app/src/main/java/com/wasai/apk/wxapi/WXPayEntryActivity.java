package com.wasai.apk.wxapi;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.p409mm.opensdk.modelbase.BaseReq;
import com.tencent.p409mm.opensdk.modelbase.BaseResp;
import com.tencent.p409mm.opensdk.openapi.IWXAPI;
import com.tencent.p409mm.opensdk.openapi.IWXAPIEventHandler;
import com.tencent.p409mm.opensdk.openapi.WXAPIFactory;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.ToastUtil;

/* loaded from: classes2.dex */
public class WXPayEntryActivity extends Activity implements IWXAPIEventHandler {

    /* renamed from: a */
    private IWXAPI f23584a;

    @Override // com.tencent.p409mm.opensdk.openapi.IWXAPIEventHandler
    public void onReq(BaseReq baseReq) {
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f23584a = WXAPIFactory.createWXAPI(this, "wxa54709efb00a052d", true);
        this.f23584a.handleIntent(getIntent(), this);
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        this.f23584a.handleIntent(intent, this);
    }

    @Override // com.tencent.p409mm.opensdk.openapi.IWXAPIEventHandler
    public void onResp(BaseResp baseResp) {
        C6047k.m3851a("支付返回,errCode=" + baseResp.errCode + "  原因: " + baseResp.errStr);
        if (baseResp.getType() == 5) {
            int i = baseResp.errCode;
            if (i == -2) {
                C6047k.m3851a("支付已取消");
                ToastUtil.m3821a(getApplicationContext(), "支付已取消");
                finish();
            } else if (i != 0) {
                C6047k.m3851a("支付失败");
                ToastUtil.m3821a(getApplicationContext(), "支付失败");
                finish();
            } else {
                C6047k.m3851a("支付成功");
                ToastUtil.m3822a(getApplicationContext(), (int) R.string.pay_vip_success);
                if (AppManager.m4489h().m4488i()) {
                    C6047k.m3851a("是充值VIP");
                } else {
                    C6047k.m3851a("是充值金币");
                    sendBroadcast(new Intent("com.wasai.apk.chargeclose"));
                }
                finish();
            }
        }
    }
}
