package com.one.cucumber.p292ui.pay.core;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import com.alipay.sdk.app.PayTask;
import com.one.cucumber.C8607R;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.HtmlConfig;
import com.one.cucumber.entity.PayRechargeUrlBean;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p277b.DialogC8835a;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p282e.C8949d;
import com.one.cucumber.p292ui.PayShowPaymentHtmlActivity;
import com.one.cucumber.p292ui.pay.core.C10001a;
import com.one.cucumber.utils.C10680c;
import com.security.sdk.open.RSAEncrypt;
import com.security.sdk.open.Security;
import com.success.wtsecret.base.C11999d;
import com.tomatolive.library.utils.ConstantUtils;
import io.fabric.sdk.android.services.common.CommonUtils;
import java.util.Map;

/* renamed from: com.one.cucumber.ui.pay.core.b */
/* loaded from: classes4.dex */
public class C10016b {

    /* renamed from: a */
    public static final int f33673a = -1;

    /* renamed from: b */
    public static final int f33674b = -2;

    /* renamed from: c */
    private AbstractC10021a f33675c;

    /* renamed from: d */
    private PaymentInfo f33676d;

    /* renamed from: e */
    private Activity f33677e;

    /* renamed from: f */
    private Handler f33678f;

    /* renamed from: com.one.cucumber.ui.pay.core.b$a */
    /* loaded from: classes4.dex */
    public interface AbstractC10021a {
        /* renamed from: a */
        void mo38221a(PaymentInfo paymentInfo);

        /* renamed from: a */
        void mo38220a(PaymentInfo paymentInfo, int i, String str);
    }

    public C10016b(Activity activity, AbstractC10021a aVar) {
        this.f33677e = activity;
        this.f33675c = aVar;
    }

    /* renamed from: a */
    public void m38441a(PaymentInfo paymentInfo) {
        if (this.f33676d == null) {
            this.f33676d = paymentInfo;
            if (this.f33676d.getPayChannel() == PayChannel.KFPAY) {
                m38445a();
            } else {
                m38434b();
            }
        } else {
            throw new IllegalStateException("please new PayEngine when pay");
        }
    }

    /* renamed from: a */
    private void m38445a() {
        C10001a a = C10001a.m38465a();
        Activity activity = this.f33677e;
        int i = 1;
        if (this.f33676d.getPackageType() == 1) {
            i = 2;
        }
        a.m38462a(activity, i, this.f33676d.getJcSkuId(), new C10001a.AbstractC10012a() { // from class: com.one.cucumber.ui.pay.core.b.1
            @Override // com.one.cucumber.p292ui.pay.core.C10001a.AbstractC10012a
            /* renamed from: a */
            public void mo38223a() {
                C10016b.this.m38430d();
            }

            @Override // com.one.cucumber.p292ui.pay.core.C10001a.AbstractC10012a
            /* renamed from: a */
            public void mo38222a(String str) {
                C10016b.this.m38444a(-1, str);
            }
        });
    }

    /* renamed from: b */
    private void m38434b() {
        C8949d a = C8940b.m41302c(C8915i.f29256cS, PayRechargeUrlBean.class).m41250a("payType", this.f33676d.getPayChannel().lowerCaseName()).m41250a("pkgId", this.f33676d.getPackageId()).m41250a("sdkMetadata", Security.getInstance().getSec()).m41250a("packageType", Integer.valueOf(this.f33676d.getPackageType())).m41250a(CommonUtils.f55853d, this.f33676d.isFixPayChannel() ? this.f33676d.getPayChannel().lowerCaseName() : "").m41250a("channelId", this.f33676d.getPayChannelId());
        a.m41250a("ptpayRedirectUrl", "scheme://retest/themzro?" + C10680c.m36263u()).m41253a(new RequestCallback<PayRechargeUrlBean>() { // from class: com.one.cucumber.ui.pay.core.b.2
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<PayRechargeUrlBean> baseModel2, boolean z) {
                if (baseModel2 == null || baseModel2.dataList == null || baseModel2.dataList.isEmpty()) {
                    onFail(baseModel2, null);
                } else {
                    C10016b.this.m38443a(baseModel2.dataList.get(0));
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<PayRechargeUrlBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                C10016b.this.m38444a(-1, baseModel2 != null ? baseModel2.msg : th.getMessage());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m38443a(final PayRechargeUrlBean payRechargeUrlBean) {
        this.f33676d.setOrderId(payRechargeUrlBean.getOrderId());
        if (!C11999d.m31839a(payRechargeUrlBean.getSdk())) {
            m38437a(payRechargeUrlBean.getSdk());
        } else if (this.f33676d.getPayChannel() != PayChannel.ALIPAY || C11999d.m31839a(payRechargeUrlBean.getPayeeName())) {
            m38433b(payRechargeUrlBean.getChargeUrl());
        } else {
            new DialogC8835a(this.f33677e).m41574a(C8607R.string.pay_txt_reminder).m41564b(Html.fromHtml(String.format("<font color=#999999>%s</font>\n姓名：%s", this.f33677e.getString(C8607R.string.pay_txt_payment_name), payRechargeUrlBean.getPayeeName()))).m41573a(C8607R.string.pay_txt_confirm, new View.OnClickListener() { // from class: com.one.cucumber.ui.pay.core.-$$Lambda$b$U6nKKACWJmY2Y-ed-ZpPp1AevGw
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C10016b.this.m38442a(payRechargeUrlBean, view);
                }
            }).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m38442a(PayRechargeUrlBean payRechargeUrlBean, View view) {
        m38433b(payRechargeUrlBean.getChargeUrl());
    }

    /* renamed from: a */
    private void m38437a(final String str) {
        m38432c();
        new Thread(new Runnable() { // from class: com.one.cucumber.ui.pay.core.-$$Lambda$b$MI-HKsHwzWbizFjLnM5Za2d6vdY
            @Override // java.lang.Runnable
            public final void run() {
                C10016b.this.m38431c(str);
            }
        }).start();
        m38430d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m38431c(String str) {
        Map<String, String> payV2 = new PayTask(this.f33677e).payV2(str, true);
        Message message = new Message();
        message.what = 100;
        message.obj = payV2;
        this.f33678f.sendMessage(message);
    }

    @SuppressLint({"HandlerLeak"})
    /* renamed from: c */
    private void m38432c() {
        if (this.f33678f == null) {
            this.f33678f = new Handler() { // from class: com.one.cucumber.ui.pay.core.b.3
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    if (message.what == 100) {
                        C10022c cVar = new C10022c((Map) message.obj);
                        String c = cVar.m38427c();
                        if (TextUtils.equals(cVar.m38429a(), ConstantUtils.DEFAULT_GIFT_INTERVAL_MILLISECOND)) {
                            C10016b.this.m38430d();
                        } else {
                            C10016b.this.m38444a(-1, c);
                        }
                    }
                }
            };
        }
    }

    /* renamed from: b */
    private void m38433b(String str) {
        try {
            if (this.f33676d.getPayChannel() != PayChannel.PTPAY) {
                str = RSAEncrypt.decrypt(str);
            }
            if (this.f33676d.getPayChannelJumpType() == 1) {
                this.f33677e.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            } else {
                HtmlConfig htmlConfig = new HtmlConfig();
                htmlConfig.setTitle(this.f33676d.getPayChannelName());
                htmlConfig.setUrl(str);
                PayShowPaymentHtmlActivity.m40350a(this.f33677e, htmlConfig);
            }
            m38430d();
        } catch (Exception e) {
            e.printStackTrace();
            int i = C100204.f33682a[this.f33676d.getPayChannel().ordinal()];
            if (i == 1) {
                m38435a("Pt客户端", "https://www.potato.im/changelog#mAndroid");
            } else if (i == 2) {
                m38435a("微信客户端", "https://weixin.qq.com/m");
            } else if (i != 3) {
                m38444a(-1, (String) null);
            } else {
                m38435a("支付宝客户端", "https://d.alipay.com");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.pay.core.b$4 */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class C100204 {

        /* renamed from: a */
        static final /* synthetic */ int[] f33682a = new int[PayChannel.values().length];

        static {
            try {
                f33682a[PayChannel.PTPAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f33682a[PayChannel.WX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f33682a[PayChannel.ALIPAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: a */
    private void m38435a(String str, final String str2) {
        String format = String.format("未检测到%s，请安装后重试。", str);
        m38444a(-2, format);
        new DialogC8835a(this.f33677e).m41574a(C8607R.string.pay_txt_reminder).m41564b(format).m41559c("立即安装", new View.OnClickListener() { // from class: com.one.cucumber.ui.pay.core.-$$Lambda$b$RjbRHhYlNvdhbwgmGmiTp1fEihE
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C10016b.this.m38436a(str2, view);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m38436a(String str, View view) {
        this.f33677e.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m38430d() {
        AbstractC10021a aVar = this.f33675c;
        if (aVar != null) {
            aVar.mo38221a(this.f33676d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m38444a(int i, String str) {
        AbstractC10021a aVar = this.f33675c;
        if (aVar != null) {
            PaymentInfo paymentInfo = this.f33676d;
            if (C11999d.m31839a(str)) {
                str = "支付失败，请稍后重试";
            }
            aVar.mo38220a(paymentInfo, i, str);
        }
    }
}
