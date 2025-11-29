package com.wasai.apk.activity;

import android.content.Intent;
import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseListResponse;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.AccountBean;
import com.wasai.apk.bean.ChargeListBean;
import com.wasai.apk.bean.WithDrawBean;
import com.wasai.apk.p426a.WithDrawRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;
import java.util.List;
import p054c.Call;
import p054c.Request;

/* loaded from: classes2.dex */
public class WithDrawActivity extends BaseActivity {
    private WithDrawRecyclerAdapter mAdapter;
    private AccountBean mAlipayData;
    @BindView
    ImageView mAlipayIv;
    @BindView
    View mAlipayV;
    @BindView
    RecyclerView mContentRv;
    @BindView
    TextView mGoldTv;
    private int mMyGold;
    @BindView
    TextView mNeedGoldTv;
    @BindView
    TextView mNickNameTv;
    @BindView
    TextView mNoAccountTv;
    @BindView
    TextView mRealNameTv;
    private AccountBean mWeChatData;
    @BindView
    ImageView mWeChatIv;
    @BindView
    View mWeChatV;
    private final int ALIPAY = -1;
    private final int WECHAT = -2;
    private int mSelectAccountType = 0;
    private String mWeChatNickName = "";
    private String mWeChatRealName = "";
    private String mAlipayAccountNumber = "";
    private String mAlipayRealName = "";

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_with_draw_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        setTitle(R.string.withdraw);
        setView();
        setSelectOption(-1);
        getWithDraw(-1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        getMyGold();
    }

    private void getMyGold() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21817am).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<WithDrawBean<AccountBean>>>() { // from class: com.wasai.apk.activity.WithDrawActivity.1
            /* renamed from: a */
            public void onResponse(BaseResponse<WithDrawBean<AccountBean>> baseResponse, int i) {
                WithDrawBean<AccountBean> withDrawBean;
                if (!WithDrawActivity.this.isFinishing() && baseResponse != null && baseResponse.m_istatus == 1 && (withDrawBean = baseResponse.m_object) != null) {
                    WithDrawActivity.this.mMyGold = withDrawBean.totalMoney;
                    if (WithDrawActivity.this.mMyGold >= 0) {
                        WithDrawActivity.this.mGoldTv.setText(String.valueOf(WithDrawActivity.this.mMyGold));
                    }
                    List<AccountBean> list = withDrawBean.data;
                    if (list != null && list.size() > 0) {
                        boolean z = false;
                        boolean z2 = false;
                        for (AccountBean accountBean : list) {
                            if (accountBean.t_type == 0) {
                                WithDrawActivity.this.mAlipayData = accountBean;
                                WithDrawActivity.this.mAlipayAccountNumber = accountBean.t_account_number;
                                WithDrawActivity.this.mAlipayRealName = accountBean.t_real_name;
                                z = true;
                            } else {
                                WithDrawActivity.this.mWeChatData = accountBean;
                                WithDrawActivity.this.mWeChatNickName = accountBean.t_account_number;
                                WithDrawActivity.this.mWeChatRealName = accountBean.t_real_name;
                                z2 = true;
                            }
                        }
                        if (z) {
                            WithDrawActivity.this.mAlipayIv.setSelected(false);
                            WithDrawActivity.this.mAlipayV.setSelected(false);
                            WithDrawActivity.this.setSelectOption(-1);
                        } else if (z2) {
                            WithDrawActivity.this.mWeChatIv.setSelected(false);
                            WithDrawActivity.this.mWeChatV.setSelected(false);
                            WithDrawActivity.this.setSelectOption(-2);
                        }
                    }
                }
            }
        });
    }

    private void getWithDraw(int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("t_end_type", String.valueOf(i));
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21958w).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseListResponse<ChargeListBean>>() { // from class: com.wasai.apk.activity.WithDrawActivity.2
            /* renamed from: a */
            public void onResponse(BaseListResponse<ChargeListBean> baseListResponse, int i2) {
                List<ChargeListBean> list;
                if (!WithDrawActivity.this.isFinishing() && baseListResponse != null && baseListResponse.m_istatus == 1 && (list = baseListResponse.m_object) != null) {
                    if (list.size() > 1) {
                        list.get(1).isSelected = true;
                    }
                    WithDrawActivity.this.mAdapter.m4902a(list);
                }
            }
        });
    }

    private void setView() {
        setRightText(R.string.with_draw_money);
        this.mRightTv.setTextColor(getResources().getColor(R.color.black_3f3b48));
        this.mContentRv.setLayoutManager(new GridLayoutManager(getApplicationContext(), 3));
        this.mAdapter = new WithDrawRecyclerAdapter(this);
        this.mContentRv.setAdapter(this.mAdapter);
        this.mAdapter.m4904a(new WithDrawRecyclerAdapter.AbstractC4714b() { // from class: com.wasai.apk.activity.WithDrawActivity.3
            @Override // com.wasai.apk.p426a.WithDrawRecyclerAdapter.AbstractC4714b
            /* renamed from: a */
            public void mo4549a(ChargeListBean chargeListBean) {
                if (chargeListBean != null && chargeListBean.isSelected) {
                    WithDrawActivity.this.mNeedGoldTv.setText(String.valueOf(chargeListBean.t_gold));
                }
            }
        });
    }

    @OnClick
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.alipay_ll /* 2131296321 */:
                setSelectOption(-1);
                return;
            case R.id.bind_tv /* 2131296376 */:
                if (this.mSelectAccountType == -1) {
                    startActivity(new Intent(getApplicationContext(), AlipayAccountActivity.class));
                    return;
                } else {
                    startActivity(new Intent(getApplicationContext(), WeChatAccountActivity.class));
                    return;
                }
            case R.id.right_text /* 2131297129 */:
                startActivity(new Intent(getApplicationContext(), WithDrawDetailActivity.class));
                return;
            case R.id.we_chat_ll /* 2131297492 */:
                setSelectOption(-2);
                return;
            case R.id.with_draw_tv /* 2131297512 */:
                ChargeListBean a = this.mAdapter.m4905a();
                if (a == null) {
                    ToastUtil.m3822a(getApplicationContext(), (int) R.string.with_draw_not_select);
                    return;
                } else if (a.t_gold > this.mMyGold) {
                    ToastUtil.m3822a(getApplicationContext(), (int) R.string.gold_not_enough);
                    return;
                } else {
                    int i = this.mSelectAccountType;
                    if (i != -1 && i != -2) {
                        ToastUtil.m3822a(getApplicationContext(), (int) R.string.please_select_with_draw_way);
                        return;
                    } else if (this.mSelectAccountType == -1 && this.mAlipayData == null) {
                        ToastUtil.m3822a(getApplicationContext(), (int) R.string.please_choose_alipay_account);
                        return;
                    } else if (this.mSelectAccountType == -2 && this.mWeChatData == null) {
                        ToastUtil.m3822a(getApplicationContext(), (int) R.string.please_choose_wechat_account);
                        return;
                    } else {
                        applyWithDraw(a.t_id);
                        return;
                    }
                }
            default:
                return;
        }
    }

    private void applyWithDraw(int i) {
        String str;
        if (this.mSelectAccountType == -1) {
            str = String.valueOf(this.mAlipayData.t_id);
        } else {
            str = String.valueOf(this.mWeChatData.t_id);
        }
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("putForwardId", str);
        hashMap.put("dataId", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21959x).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.WithDrawActivity.4
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i2) {
                if (baseResponse != null && baseResponse.m_istatus == 1) {
                    ToastUtil.m3822a(WithDrawActivity.this.getApplicationContext(), (int) R.string.apply_withdraw_success);
                    WithDrawActivity.this.finish();
                } else if (baseResponse == null || TextUtils.isEmpty(baseResponse.m_strMessage)) {
                    ToastUtil.m3822a(WithDrawActivity.this.getApplicationContext(), (int) R.string.withdraw_fail);
                } else {
                    ToastUtil.m3821a(WithDrawActivity.this.getApplicationContext(), baseResponse.m_strMessage);
                }
            }

            @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onBefore(Request aaVar, int i2) {
                super.onBefore(aaVar, i2);
                WithDrawActivity.this.showLoadingDialog();
            }

            @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onAfter(int i2) {
                super.onAfter(i2);
                WithDrawActivity.this.dismissLoadingDialog();
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i2) {
                super.onError(eVar, exc, i2);
                ToastUtil.m3822a(WithDrawActivity.this.getApplicationContext(), (int) R.string.system_error);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSelectOption(int i) {
        switch (i) {
            case -2:
                if (!this.mWeChatV.isSelected()) {
                    this.mWeChatIv.setSelected(true);
                    this.mWeChatV.setSelected(true);
                    this.mWeChatV.setVisibility(0);
                    this.mAlipayIv.setSelected(false);
                    this.mAlipayV.setSelected(false);
                    this.mAlipayV.setVisibility(4);
                    this.mSelectAccountType = -2;
                    if (!TextUtils.isEmpty(this.mWeChatNickName) || !TextUtils.isEmpty(this.mWeChatRealName)) {
                        this.mNoAccountTv.setVisibility(8);
                    } else {
                        this.mNoAccountTv.setVisibility(0);
                    }
                    if (!TextUtils.isEmpty(this.mWeChatNickName)) {
                        this.mNickNameTv.setText(this.mWeChatNickName);
                    } else {
                        this.mNickNameTv.setText((CharSequence) null);
                    }
                    if (!TextUtils.isEmpty(this.mWeChatRealName)) {
                        this.mRealNameTv.setText(this.mWeChatRealName);
                    } else {
                        this.mRealNameTv.setText((CharSequence) null);
                    }
                    getWithDraw(-2);
                    return;
                }
                return;
            case -1:
                if (!this.mAlipayV.isSelected()) {
                    this.mAlipayIv.setSelected(true);
                    this.mAlipayV.setSelected(true);
                    this.mAlipayV.setVisibility(0);
                    this.mWeChatIv.setSelected(false);
                    this.mWeChatV.setSelected(false);
                    this.mWeChatV.setVisibility(4);
                    this.mSelectAccountType = -1;
                    if (!TextUtils.isEmpty(this.mAlipayAccountNumber) || !TextUtils.isEmpty(this.mAlipayRealName)) {
                        this.mNoAccountTv.setVisibility(8);
                    } else {
                        this.mNoAccountTv.setVisibility(0);
                    }
                    if (!TextUtils.isEmpty(this.mAlipayAccountNumber)) {
                        this.mNickNameTv.setText(this.mAlipayAccountNumber);
                    } else {
                        this.mNickNameTv.setText((CharSequence) null);
                    }
                    if (!TextUtils.isEmpty(this.mAlipayRealName)) {
                        this.mRealNameTv.setText(this.mAlipayRealName);
                    } else {
                        this.mRealNameTv.setText((CharSequence) null);
                    }
                    getWithDraw(-1);
                    return;
                }
                return;
            default:
                return;
        }
    }
}
