package com.wasai.apk.activity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Handler;
import android.os.Message;
import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.alipay.sdk.app.PayTask;
import com.p168a.p169a.JSON;
import com.p168a.p169a.JSONObject;
import com.tencent.open.SocialConstants;
import com.tencent.p409mm.opensdk.modelpay.PayReq;
import com.tencent.p409mm.opensdk.openapi.IWXAPI;
import com.tencent.p409mm.opensdk.openapi.WXAPIFactory;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseListResponse;
import com.wasai.apk.bean.ChargeListBean;
import com.wasai.apk.bean.PayOptionBean;
import com.wasai.apk.p426a.GoldItemRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p429d.PayHelper;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p434i.PayResult;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import com.zhy.p455a.p456a.p458b.StringCallback;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p054c.Call;

/* loaded from: classes2.dex */
public class GoldNotEnoughActivity extends BaseActivity {
    private static final int SDK_AUTH_FLAG = 2;
    private static final int SDK_PAY_FLAG = 1;
    private PayOptionBean mDefaultBean;
    @BindView
    ImageView mDefaultCheckIv;
    @BindView
    ImageView mDefaultIv;
    @BindView
    TextView mDefaultNameTv;
    @BindView
    RelativeLayout mDefaultRl;
    @SuppressLint({"HandlerLeak"})
    private Handler mHandler = new Handler() { // from class: com.wasai.apk.activity.GoldNotEnoughActivity.5
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    PayResult aVar = new PayResult((Map) message.obj);
                    aVar.m3975b();
                    if (TextUtils.equals(aVar.m3976a(), "9000")) {
                        ToastUtil.m3822a(GoldNotEnoughActivity.this.getApplicationContext(), (int) R.string.pay_vip_success);
                        GoldNotEnoughActivity.this.finish();
                        return;
                    }
                    ToastUtil.m3822a(GoldNotEnoughActivity.this.getApplicationContext(), (int) R.string.pay_vip_fail);
                    return;
                case 2:
                default:
                    return;
            }
        }
    };
    private GoldItemRecyclerAdapter mVipMoneyRecyclerAdapter;
    private IWXAPI mWxApi;

    @Override // com.wasai.apk.base.BaseActivity
    protected boolean supportFullScreen() {
        return true;
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_gold_not_anouth_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        this.mWxApi = WXAPIFactory.createWXAPI(this.mContext, "wxa54709efb00a052d", true);
        this.mWxApi.registerApp("wxa54709efb00a052d");
        needHeader(false);
        initStart();
        getChargeOption();
    }

    private void initStart() {
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.content_rv);
        recyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.mVipMoneyRecyclerAdapter = new GoldItemRecyclerAdapter(this.mContext);
        recyclerView.setAdapter(this.mVipMoneyRecyclerAdapter);
    }

    private void getChargeOption() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21923cm).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseListResponse<PayOptionBean>>() { // from class: com.wasai.apk.activity.GoldNotEnoughActivity.1
            /* renamed from: a */
            public void onResponse(BaseListResponse<PayOptionBean> baseListResponse, int i) {
                List<PayOptionBean> list;
                if (!GoldNotEnoughActivity.this.isFinishing() && baseListResponse != null && baseListResponse.m_istatus == 1 && (list = baseListResponse.m_object) != null && list.size() > 0) {
                    Iterator<PayOptionBean> it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        PayOptionBean next = it2.next();
                        if (next.isdefault == 1) {
                            GoldNotEnoughActivity.this.mDefaultBean = next;
                            list.remove(next);
                            break;
                        }
                    }
                    if (GoldNotEnoughActivity.this.mDefaultBean == null) {
                        GoldNotEnoughActivity.this.mDefaultBean = list.get(0);
                    }
                    if (GoldNotEnoughActivity.this.mDefaultBean != null) {
                        GoldNotEnoughActivity goldNotEnoughActivity = GoldNotEnoughActivity.this;
                        ImageLoadHelper.m4396a(goldNotEnoughActivity, goldNotEnoughActivity.mDefaultBean.payIcon, GoldNotEnoughActivity.this.mDefaultIv);
                        GoldNotEnoughActivity.this.mDefaultNameTv.setText(GoldNotEnoughActivity.this.mDefaultBean.payName);
                        GoldNotEnoughActivity.this.mDefaultRl.setVisibility(0);
                        GoldNotEnoughActivity.this.mDefaultCheckIv.setSelected(true);
                        GoldNotEnoughActivity goldNotEnoughActivity2 = GoldNotEnoughActivity.this;
                        goldNotEnoughActivity2.getChargeList(goldNotEnoughActivity2.mDefaultBean.payType);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getChargeList(int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("t_end_type", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21956u).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseListResponse<ChargeListBean>>() { // from class: com.wasai.apk.activity.GoldNotEnoughActivity.2
            /* renamed from: a */
            public void onResponse(BaseListResponse<ChargeListBean> baseListResponse, int i2) {
                List<ChargeListBean> list;
                if (!GoldNotEnoughActivity.this.isFinishing() && baseListResponse != null && baseListResponse.m_istatus == 1 && (list = baseListResponse.m_object) != null && list.size() > 0) {
                    GoldNotEnoughActivity.this.dealBean(list);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dealBean(List<ChargeListBean> list) {
        int i;
        if (list == null || list.size() <= 0) {
            i = 0;
        } else {
            i = 0;
            for (int i2 = 0; i2 < list.size(); i2++) {
                if (!TextUtils.isEmpty(list.get(i2).t_describe)) {
                    i = i2;
                }
            }
            list.get(i).isSelected = true;
        }
        ArrayList arrayList = new ArrayList();
        if (i == 0) {
            i = list.size() / 2;
        }
        if (i > 1) {
            arrayList.add(list.get(1));
        } else {
            arrayList.add(list.get(0));
        }
        if (i > 0) {
            arrayList.add(list.get(i));
        }
        this.mVipMoneyRecyclerAdapter.m4818a(arrayList);
    }

    @OnClick
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.charge_tv /* 2131296455 */:
                if (this.mDefaultBean == null) {
                    ToastUtil.m3822a(this.mContext, (int) R.string.please_choose_pay_way_one);
                    return;
                }
                ChargeListBean a = this.mVipMoneyRecyclerAdapter.m4820a();
                if (a == null) {
                    ToastUtil.m3822a(this.mContext, (int) R.string.please_choose_money);
                    return;
                } else {
                    payForGold(a.t_id, this.mDefaultBean.payType, this.mDefaultBean.t_id);
                    return;
                }
            case R.id.get_gold_tv /* 2131296690 */:
                startActivity(new Intent(getApplicationContext(), InviteEarnActivity.class));
                return;
            case R.id.more_tv /* 2131296958 */:
                startActivity(new Intent(getApplicationContext(), ChargeActivity.class));
                return;
            case R.id.top_v /* 2131297365 */:
                finish();
                return;
            case R.id.upgrade_tv /* 2131297416 */:
                startActivity(new Intent(getApplicationContext(), VipCenterActivity.class));
                return;
            default:
                return;
        }
    }

    private void payForGold(int i, final int i2, int i3) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("setMealId", String.valueOf(i));
        hashMap.put("payType", String.valueOf(i2));
        hashMap.put("payDeployId", String.valueOf(i3));
        OkHttpUtils.m387e().m380a(ChatApi.f21815ak).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new StringCallback() { // from class: com.wasai.apk.activity.GoldNotEnoughActivity.3
            @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i4) {
                ToastUtil.m3822a(GoldNotEnoughActivity.this.getApplicationContext(), (int) R.string.system_error);
            }

            /* renamed from: a */
            public void onResponse(String str, int i4) {
                C6047k.m3851a("金币支付: " + str);
                if (!TextUtils.isEmpty(str)) {
                    JSONObject b = JSON.m17434b(str);
                    if (b.containsKey("m_istatus") && b.m16960g("m_istatus") == 1) {
                        int i5 = i2;
                        if (i5 == -2) {
                            GoldNotEnoughActivity.this.payWithWeChat(b.m16963d("m_object"));
                        } else if (i5 == -1) {
                            String h = b.m16959h("m_object");
                            if (!TextUtils.isEmpty(h)) {
                                GoldNotEnoughActivity.this.payWithAlipay(h);
                            } else {
                                ToastUtil.m3822a(GoldNotEnoughActivity.this.getApplicationContext(), (int) R.string.pay_vip_fail);
                            }
                        } else if (i5 == -3) {
                            String h2 = b.m16963d("m_object").m16959h("return_msg");
                            if (!TextUtils.isEmpty(h2)) {
                                Intent intent = new Intent(GoldNotEnoughActivity.this.getApplicationContext(), PayInnerWebViewActivity.class);
                                intent.putExtra("title", GoldNotEnoughActivity.this.getString(R.string.pay));
                                intent.putExtra(SocialConstants.PARAM_URL, h2);
                                GoldNotEnoughActivity.this.startActivity(intent);
                                return;
                            }
                            ToastUtil.m3822a(GoldNotEnoughActivity.this.getApplicationContext(), (int) R.string.pay_vip_fail);
                        } else if (i5 == -5) {
                            PayHelper.m4370a(b.m16963d("m_object").m16959h("userName"), b.m16963d("m_object").m16959h("path"));
                        } else if (i5 == -6) {
                            PayHelper.m4373a(GoldNotEnoughActivity.this, b.m16963d("m_object").m16959h("path"));
                        }
                    } else if (b.containsKey("m_strMessage") && !TextUtils.isEmpty(b.m16959h("m_strMessage"))) {
                        ToastUtil.m3821a(GoldNotEnoughActivity.this.getApplicationContext(), b.m16959h("m_strMessage"));
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void payWithWeChat(JSONObject eVar) {
        IWXAPI iwxapi = this.mWxApi;
        if (iwxapi == null || !iwxapi.isWXAppInstalled()) {
            ToastUtil.m3822a(this.mContext, (int) R.string.not_install_we_chat);
            return;
        }
        try {
            PayReq payReq = new PayReq();
            payReq.appId = eVar.m16959h("appid");
            payReq.partnerId = eVar.m16959h("partnerid");
            payReq.prepayId = eVar.m16959h("prepayid");
            payReq.packageValue = "Sign=WXPay";
            payReq.nonceStr = eVar.m16959h("noncestr");
            payReq.timeStamp = eVar.m16959h("timestamp");
            payReq.sign = eVar.m16959h("sign");
            boolean sendReq = this.mWxApi.sendReq(payReq);
            if (sendReq) {
                AppManager.m4489h().m4500a(false);
                finish();
            }
            C6047k.m3851a("res : " + sendReq);
        } catch (Exception e) {
            e.printStackTrace();
            ToastUtil.m3822a(this.mContext, (int) R.string.pay_vip_fail);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void payWithAlipay(final String str) {
        new Thread(new Runnable() { // from class: com.wasai.apk.activity.GoldNotEnoughActivity.4
            @Override // java.lang.Runnable
            public void run() {
                Map<String, String> payV2 = new PayTask(GoldNotEnoughActivity.this).payV2(str, true);
                Message message = new Message();
                message.what = 1;
                message.obj = payV2;
                GoldNotEnoughActivity.this.mHandler.sendMessage(message);
            }
        }).start();
    }
}
