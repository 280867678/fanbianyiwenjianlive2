package com.wasai.apk.activity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.tencent.p409mm.opensdk.openapi.IWXAPI;
import com.tencent.p409mm.opensdk.openapi.WXAPIFactory;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseListResponse;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.BalanceBean;
import com.wasai.apk.bean.ChargeListBean;
import com.wasai.apk.bean.PayOptionBean;
import com.wasai.apk.bean.ServiceBean;
import com.wasai.apk.p426a.ChargeRecyclerAdapter;
import com.wasai.apk.p426a.PayOptionRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p429d.PayHelper;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p054c.Request;

/* loaded from: classes2.dex */
public class ChargeActivity extends BaseActivity {
    private static final int SDK_AUTH_FLAG = 2;
    private static final int SDK_PAY_FLAG = 1;
    private ServiceBean bean;
    private ChargeRecyclerAdapter mAdapter;
    @BindView
    RecyclerView mContentRv;
    @BindView
    TextView mGoldNumberTv;
    private C4965a mMyBroadcastReceiver;
    private PayOptionRecyclerAdapter mOptionRecyclerAdapter;
    private List<PayOptionBean> mPayOptionBeans = new ArrayList();
    @BindView
    RecyclerView mPayOptionRv;
    private PayOptionBean mSelectedBean;
    private IWXAPI mWxApi;

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_charge_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        setTitle(R.string.charge_gold);
        setRightText(R.string.service);
        initStart();
        getMyGold();
        getChargeOption();
    }

    private void initStart() {
        this.mWxApi = WXAPIFactory.createWXAPI(this, "wxa54709efb00a052d", true);
        this.mWxApi.registerApp("wxa54709efb00a052d");
        this.mMyBroadcastReceiver = new C4965a();
        registerReceiver(this.mMyBroadcastReceiver, new IntentFilter("com.wasai.apk.chargeclose"));
        this.mOptionRecyclerAdapter = new PayOptionRecyclerAdapter(this);
        this.mPayOptionRv.setAdapter(this.mOptionRecyclerAdapter);
        this.mPayOptionRv.setLayoutManager(new LinearLayoutManager(this));
        this.mPayOptionRv.setNestedScrollingEnabled(false);
        this.mOptionRecyclerAdapter.m4994a(new PayOptionRecyclerAdapter.AbstractC4640b() { // from class: com.wasai.apk.activity.ChargeActivity.1
            @Override // com.wasai.apk.p426a.PayOptionRecyclerAdapter.AbstractC4640b
            /* renamed from: a */
            public void mo4742a(PayOptionBean payOptionBean) {
                if (payOptionBean != null) {
                    ChargeActivity.this.mSelectedBean = payOptionBean;
                    ChargeActivity.this.getChargeList(payOptionBean.payType);
                }
            }
        });
        this.mContentRv.setLayoutManager(new GridLayoutManager(getApplicationContext(), 3));
        this.mAdapter = new ChargeRecyclerAdapter(this);
        this.mContentRv.setAdapter(this.mAdapter);
        this.mContentRv.setNestedScrollingEnabled(false);
    }

    private void getChargeOption() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21923cm).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseListResponse<PayOptionBean>>() { // from class: com.wasai.apk.activity.ChargeActivity.2
            /* renamed from: a */
            public void onResponse(BaseListResponse<PayOptionBean> baseListResponse, int i) {
                List<PayOptionBean> list;
                if (!ChargeActivity.this.isFinishing() && baseListResponse != null && baseListResponse.m_istatus == 1 && (list = baseListResponse.m_object) != null && list.size() > 0) {
                    Iterator<PayOptionBean> it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        PayOptionBean next = it2.next();
                        if (next.isdefault == 1) {
                            ChargeActivity.this.mSelectedBean = next;
                            ChargeActivity.this.mSelectedBean.isSelected = true;
                            break;
                        }
                    }
                    ChargeActivity.this.mPayOptionBeans = list;
                    if (ChargeActivity.this.mSelectedBean == null) {
                        ChargeActivity chargeActivity = ChargeActivity.this;
                        chargeActivity.mSelectedBean = (PayOptionBean) chargeActivity.mPayOptionBeans.get(0);
                        ChargeActivity.this.mSelectedBean.isSelected = true;
                    }
                    ChargeActivity.this.mOptionRecyclerAdapter.m4992a(ChargeActivity.this.mPayOptionBeans);
                }
            }
        });
    }

    private void getMyGold() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21755D).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<BalanceBean>>() { // from class: com.wasai.apk.activity.ChargeActivity.3
            /* renamed from: a */
            public void onResponse(BaseResponse<BalanceBean> baseResponse, int i) {
                BalanceBean balanceBean;
                if (!ChargeActivity.this.isFinishing() && baseResponse != null && baseResponse.m_istatus == 1 && (balanceBean = baseResponse.m_object) != null && ChargeActivity.this.mGoldNumberTv != null) {
                    ChargeActivity.this.mGoldNumberTv.setText(String.valueOf(balanceBean.amount));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getChargeList(int i) {
        this.mAdapter.m4872a();
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("t_end_type", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21956u).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseListResponse<ChargeListBean>>() { // from class: com.wasai.apk.activity.ChargeActivity.4
            /* renamed from: a */
            public void onResponse(BaseListResponse<ChargeListBean> baseListResponse, int i2) {
                List<ChargeListBean> list;
                if (!ChargeActivity.this.isFinishing() && baseListResponse != null && baseListResponse.m_istatus == 1 && (list = baseListResponse.m_object) != null) {
                    ChargeActivity.this.mAdapter.m4868c();
                    if (list.size() > 1) {
                        int i3 = 1;
                        for (int i4 = 0; i4 < list.size(); i4++) {
                            if (!TextUtils.isEmpty(list.get(i4).t_describe)) {
                                i3 = i4;
                            }
                        }
                        list.get(i3).isSelected = true;
                    }
                    ChargeActivity.this.mAdapter.m4870a(list);
                }
            }

            @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onBefore(Request aaVar, int i2) {
                super.onBefore(aaVar, i2);
                ChargeActivity.this.showLoadingDialog();
            }

            @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onAfter(int i2) {
                super.onAfter(i2);
                ChargeActivity.this.dismissLoadingDialog();
            }
        });
    }

    @OnClick
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.account_detail_tv) {
            startActivity(new Intent(getApplicationContext(), AccountBalanceActivity.class));
        } else if (id != R.id.go_pay_tv) {
            if (id == R.id.right_text) {
                startActivity(new Intent(this, KeFuWebViewActivity.class));
            }
        } else if (this.mSelectedBean == null) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.please_choose_pay_way);
        } else {
            ChargeListBean b = this.mAdapter.m4869b();
            if (b == null) {
                ToastUtil.m3822a(this.mContext, (int) R.string.please_choose_money);
            } else {
                PayHelper.m4375a(this.mContext, b.t_id, this.mSelectedBean.payType, this.mSelectedBean.t_id);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C4965a aVar = this.mMyBroadcastReceiver;
        if (aVar != null) {
            unregisterReceiver(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.wasai.apk.activity.ChargeActivity$a */
    /* loaded from: classes2.dex */
    public class C4965a extends BroadcastReceiver {
        C4965a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            ChargeActivity.this.finish();
        }
    }

    private void getAllConversations() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", String.valueOf(AppManager.m4489h().m4491f().t_id));
        hashMap.put("page", String.valueOf(1));
        OkHttpUtils.m387e().m380a(ChatApi.f21849bR).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<List<ServiceBean>>>() { // from class: com.wasai.apk.activity.ChargeActivity.5
            /* renamed from: a */
            public void onResponse(BaseResponse<List<ServiceBean>> baseResponse, int i) {
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(ChargeActivity.this, (int) R.string.system_error);
                } else if (baseResponse.m_object != null) {
                    ChargeActivity.this.bean = baseResponse.m_object.get(0);
                }
            }
        });
    }
}
