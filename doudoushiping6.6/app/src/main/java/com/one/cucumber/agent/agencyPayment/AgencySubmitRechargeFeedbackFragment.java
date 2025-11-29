package com.one.cucumber.agent.agencyPayment;

import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.AgentFeedbackBean;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.OrderFeedbackBean;
import com.one.cucumber.entity.VipOrderBean;
import com.one.cucumber.entity.event.AddAgentFeedbackListEvent;
import com.one.cucumber.entity.event.OrderFeedbackRefreshEvent;
import com.one.cucumber.net.CucumberCallbackNoEny;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.net.ResponseObserver;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p292ui.video.AbstractC10556h;
import com.one.cucumber.p292ui.vip.FeedbackOrderActivity;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.utils.C10704j;
import com.one.cucumber.widget.C11080o;
import com.one.cucumber.widget.C11094r;
import com.one.cucumber.widget.NullMenuEditText;
import com.success.wtsecret.base.C11999d;
import com.tbruyelle.rxpermissions2.RxPermissions;
import com.umeng.socialize.net.dplus.C16398a;
import com.zhihu.matisse.C17381b;
import com.zhihu.matisse.C17384c;
import com.zhihu.matisse.MimeType;
import com.zhihu.matisse.internal.entity.C17399a;
import com.zhihu.matisse.internal.p456ui.widget.CropImageView;
import com.zhihu.matisse.p451a.C17380d;
import com.zhihu.matisse.p452b.p453a.C17383a;
import de.greenrobot.event.EventBus;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.jsoup.helper.C21214b;

/* loaded from: classes4.dex */
public class AgencySubmitRechargeFeedbackFragment extends BaseFragment {
    private static final int MSG_FEEDBACK = 10;
    private static final int MSG_WHAT_UPLOAD = 8;
    private static final int REQUEST_CODE_CHOOSE = 23;
    NullMenuEditText et_feedback_detail_des;
    TextView et_payment_account;
    TextView et_payment_name;
    private ImageView img_order_upload;
    private int mFeedBackType;
    private String mImgPath;
    private boolean mIsSubmission;
    private boolean mIsUploadImg;
    private OrderFeedbackBean mOrderFeedbackBean;
    private int mPackageType;
    private String mUrl;
    private View mView;
    public C11094r payPaymentTipShowDialog;
    RelativeLayout rl_agent_nick;
    RelativeLayout rl_choose_order;
    RelativeLayout rl_package_name;
    RelativeLayout rl_payment_account;
    RelativeLayout rl_payment_name;
    RelativeLayout rl_payment_time;
    TextView tv_agent_nick;
    TextView tv_agent_package_name;
    TextView tv_order_num;
    TextView tv_package_name;
    TextView tv_payment_account;
    TextView tv_payment_name;
    TextView tv_payment_time;
    TextView tv_upload_button;

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_agency_recharge_feedback;
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.bt_submit, C8607R.C8610id.img_order_upload, C8607R.C8610id.rl_choose_order, C8607R.C8610id.tv_upload_button);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.rl_agent_nick = (RelativeLayout) findViewById(C8607R.C8610id.rl_agent_nick);
        this.rl_payment_name = (RelativeLayout) findViewById(C8607R.C8610id.rl_payment_name);
        this.rl_payment_account = (RelativeLayout) findViewById(C8607R.C8610id.rl_payment_account);
        this.img_order_upload = (ImageView) findViewById(C8607R.C8610id.img_order_upload);
        this.rl_choose_order = (RelativeLayout) findViewById(C8607R.C8610id.rl_choose_order);
        this.tv_order_num = (TextView) findViewById(C8607R.C8610id.tv_order_num);
        this.tv_package_name = (TextView) findViewById(C8607R.C8610id.tv_package_name);
        this.tv_payment_time = (TextView) findViewById(C8607R.C8610id.tv_payment_time);
        this.tv_upload_button = (TextView) findViewById(C8607R.C8610id.tv_upload_button);
        this.et_feedback_detail_des = (NullMenuEditText) findViewById(C8607R.C8610id.et_feedback_detail_des);
        this.rl_payment_time = (RelativeLayout) findViewById(C8607R.C8610id.rl_payment_time);
        this.rl_package_name = (RelativeLayout) findViewById(C8607R.C8610id.rl_package_name);
        this.tv_agent_package_name = (TextView) findViewById(C8607R.C8610id.tv_agent_package_name);
        this.tv_agent_nick = (TextView) findViewById(C8607R.C8610id.tv_agent_nick);
        this.et_payment_account = (TextView) findViewById(C8607R.C8610id.et_payment_account);
        this.et_payment_name = (TextView) findViewById(C8607R.C8610id.et_payment_name);
        this.et_payment_name.setFilters(new InputFilter[]{new C10704j()});
    }

    @Override // com.one.cucumber.base.BaseFragment, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        int id = view.getId();
        if (id == C8607R.C8610id.tv_upload_button) {
            C8967c.m41225a(C8987b.C8999d.C9000a.C9009e.C9010a.f29699d);
            if (this.mIsSubmission && this.mOrderFeedbackBean != null) {
                String trim = this.et_payment_name.getText().toString().trim();
                if (C17380d.m18554a((CharSequence) trim)) {
                    C10650ay.m36467a("请填写付款实际姓名");
                } else if (trim.length() < 2) {
                    C10650ay.m36467a("付款实际姓名至少为2个字符");
                } else if (this.mOrderFeedbackBean.getPayWay() == 2 && C17380d.m18554a((CharSequence) this.et_payment_account.getText().toString().trim())) {
                    C10650ay.m36467a("请填写充值账号名");
                } else if (this.tv_order_num.equals("")) {
                    C10650ay.m36467a("请选择反馈问题类型");
                } else if (C17380d.m18554a((CharSequence) this.et_feedback_detail_des.getText().toString().trim())) {
                    C10650ay.m36467a("请填写反馈问题描述");
                } else if (this.et_feedback_detail_des.getText().toString().trim().length() < 10) {
                    C10650ay.m36467a("详情描述不能小于10个字");
                } else if (C10680c.m36294f(this.et_feedback_detail_des.getText().toString())) {
                    C10650ay.m36467a("不能输入表情");
                } else if (!this.mIsUploadImg) {
                    C10650ay.m36465b(C8607R.string.pay_txt_upload_img, 1);
                } else if (this.mOrderFeedbackBean.getPayWay() == 2) {
                    requestAgentOrderFeedback();
                } else if (this.mOrderFeedbackBean.getPayWay() == 1) {
                    requestOnlineOrderFeedback(this.mOrderFeedbackBean.getOrderId());
                }
            }
        } else if (id == C8607R.C8610id.rl_choose_order) {
            FeedbackOrderActivity.m36824a(getActivity(), this.mPackageType, this.mFeedBackType);
        } else if (id != C8607R.C8610id.bt_submit && id == C8607R.C8610id.img_order_upload) {
            new RxPermissions(getActivity()).request("android.permission.CAMERA", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new AbstractC17742ag<Boolean>() { // from class: com.one.cucumber.agent.agencyPayment.AgencySubmitRechargeFeedbackFragment.1
                @Override // io.reactivex.AbstractC17742ag
                public void onComplete() {
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onError(Throwable th) {
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onSubscribe(AbstractC17789b bVar) {
                }

                public void onNext(Boolean bool) {
                    if (!bool.booleanValue()) {
                        C10650ay.m36467a("请打开拍照和存储权限");
                        return;
                    }
                    C17384c a = C17381b.m18540a(AgencySubmitRechargeFeedbackFragment.this).m18538a(MimeType.ofImage(), true).m18519a(true).m18517b(true).m18515c(true).m18528a(C8607R.style.Matisse_theme1);
                    a.m18523a(new C17399a(true, C10680c.m36263u() + ".imgProvider")).m18518b(1).m18513d(false).m18521a(CropImageView.Style.CIRCLE).m18511e(false).m18525a(new C17383a()).m18519a(true).m18506j(23);
                }
            });
        }
    }

    private void reseatOrderContent() {
        this.tv_order_num.setText(getResources().getString(C8607R.string.txt_agency_order_feedback_des));
        this.tv_agent_package_name.setText(getResources().getString(C8607R.string.txt_package_name));
        this.tv_package_name.setText("暂无反馈支付套餐");
        this.tv_payment_time.setText("暂无反馈支付时间");
        this.tv_upload_button.setEnabled(false);
        this.mIsSubmission = false;
        this.rl_agent_nick.setVisibility(8);
        this.rl_payment_name.setVisibility(8);
        this.rl_payment_account.setVisibility(8);
    }

    public static AgencySubmitRechargeFeedbackFragment newInstance(int i, int i2) {
        AgencySubmitRechargeFeedbackFragment agencySubmitRechargeFeedbackFragment = new AgencySubmitRechargeFeedbackFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("package_type", i);
        bundle.putInt(AgencyRechargeFeedbackActivity.FEEDBACK_TYPE, i2);
        agencySubmitRechargeFeedbackFragment.setArguments(bundle);
        return agencySubmitRechargeFeedbackFragment;
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.mPackageType = getArguments().getInt("package_type");
            this.mFeedBackType = getArguments().getInt(AgencyRechargeFeedbackActivity.FEEDBACK_TYPE);
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mView = super.onCreateView(layoutInflater, viewGroup, bundle);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        reseatOrderContent();
        return this.mView;
    }

    public void requestImageUpload(String str) {
        showWaitingDialog();
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1003));
        cucumberParams.setMultipart(true);
        cucumberParams.addBodyParameter("file", new File(str), C21214b.f65834d);
        cucumberParams.post(new CucumberCallbackNoEny((ResponseObserver) this, 8, (Class) null, 111111));
    }

    @Override // android.support.p019v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 23 && i2 == -1) {
            this.mImgPath = C17381b.m18536b(intent).get(0);
            requestImageUpload(this.mImgPath);
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        BaseModel baseModel = (BaseModel) message.obj;
        if (baseModel.code == -1) {
            C10650ay.m36467a(baseModel.msg);
        } else {
            C10650ay.m36467a("提交出错");
        }
        hideWaitingDialog();
        return false;
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
        if (i == 8) {
            this.mUrl = baseModel.url;
            C10650ay.m36467a("图片上传成功");
            C8930b.m41332c(this.img_order_upload, this.mImgPath, C8930b.m41352a(5));
            this.mIsUploadImg = true;
        } else if (i == 10) {
            C11080o.m34778a(getActivity(), new AbstractC10556h() { // from class: com.one.cucumber.agent.agencyPayment.AgencySubmitRechargeFeedbackFragment.2
                @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                public void refreshAction(Object obj) {
                    AgencySubmitRechargeFeedbackFragment.this.getActivity().finish();
                }
            }, getResources().getString(C8607R.string.pay_txt_reminder), getResources().getString(C8607R.string.pay_txt_24_feedback_queen), true, new AbstractC10556h() { // from class: com.one.cucumber.agent.agencyPayment.AgencySubmitRechargeFeedbackFragment.3
                @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                public void refreshAction(Object obj) {
                    AgencySubmitRechargeFeedbackFragment.this.getActivity().finish();
                }
            });
            if (this.mOrderFeedbackBean != null) {
                AgentFeedbackBean agentFeedbackBean = new AgentFeedbackBean();
                agentFeedbackBean.setProxyPayAccount(this.et_payment_account.getText().toString().trim());
                agentFeedbackBean.setProxyPayName(this.et_payment_name.getText().toString().trim());
                agentFeedbackBean.setProxyFeedType(this.mOrderFeedbackBean.getState());
                if (this.mOrderFeedbackBean.getPackageName() == null || C11999d.m31839a(this.mOrderFeedbackBean.getPackageName())) {
                    agentFeedbackBean.setpackageName("");
                } else {
                    agentFeedbackBean.setpackageName(this.mOrderFeedbackBean.getPackageName());
                }
                agentFeedbackBean.setorderId(this.mOrderFeedbackBean.getOrderId());
                agentFeedbackBean.setFeedbackTime(new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
                agentFeedbackBean.setrechargeTime(this.mOrderFeedbackBean.getGmtCreate());
                agentFeedbackBean.setFeedbackContent(this.et_feedback_detail_des.getText().toString().trim());
                agentFeedbackBean.setProxyImg(this.mImgPath);
                EventBus.getDefault().post(new AddAgentFeedbackListEvent(agentFeedbackBean));
            }
        }
    }

    public void onEventMainThread(OrderFeedbackRefreshEvent orderFeedbackRefreshEvent) {
        this.mOrderFeedbackBean = orderFeedbackRefreshEvent.orderFeedbackBean;
        OrderFeedbackBean orderFeedbackBean = this.mOrderFeedbackBean;
        if (orderFeedbackBean != null) {
            if (orderFeedbackBean.getPayWay() == 1) {
                this.rl_agent_nick.setVisibility(8);
                this.rl_payment_account.setVisibility(8);
            } else if (this.mOrderFeedbackBean.getPayWay() == 2) {
                this.rl_payment_account.setVisibility(0);
                if (!C11999d.m31839a(this.mOrderFeedbackBean.getAgentNickname())) {
                    this.rl_agent_nick.setVisibility(0);
                    this.tv_agent_nick.setText(this.mOrderFeedbackBean.getAgentNickname());
                } else {
                    this.rl_agent_nick.setVisibility(8);
                }
                this.et_payment_account.setText("");
                this.et_payment_name.setText("");
            }
            this.rl_payment_name.setVisibility(0);
            this.tv_order_num.setText(this.mOrderFeedbackBean.getOrderId());
            this.tv_package_name.setText(this.mOrderFeedbackBean.getPackageName());
            this.tv_payment_time.setText(this.mOrderFeedbackBean.getGmtCreate());
            this.rl_payment_time.setVisibility(0);
            this.rl_package_name.setVisibility(0);
            this.tv_upload_button.setEnabled(true);
            this.mIsSubmission = true;
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    public void requestOnlineOrderFeedback(String str) {
        showWaitingDialog();
        C8940b.m41306a("recharge/feedback", VipOrderBean.class).m41250a("orderId", str).m41250a("imgUrl", this.mUrl).m41250a("context", this.et_feedback_detail_des.getText().toString().trim()).m41250a("payName", this.et_payment_name.getText().toString().trim()).m41253a(new RequestCallback<VipOrderBean>() { // from class: com.one.cucumber.agent.agencyPayment.AgencySubmitRechargeFeedbackFragment.4
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<VipOrderBean> baseModel2, boolean z) {
                AgencySubmitRechargeFeedbackFragment.this.feedbackSuccess();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<VipOrderBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                if (!TextUtils.isEmpty(baseModel2.msg)) {
                    C10650ay.m36464b(baseModel2.msg, 1);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                AgencySubmitRechargeFeedbackFragment.this.hideWaitingDialog();
            }
        });
    }

    public void requestAgentOrderFeedback() {
        showWaitingDialog();
        C8940b.m41306a(C8915i.f29192bH, String.class).m41250a("proxyFeedType", Integer.valueOf(this.mFeedBackType)).m41250a("proxyPayName", this.et_payment_name.getText().toString().trim()).m41250a("proxyPayAccount", this.et_payment_account.getText().toString().trim()).m41250a(C16398a.f51310e, this.et_feedback_detail_des.getText().toString().trim()).m41250a("proxyImg", this.mUrl).m41250a("orderId", this.mOrderFeedbackBean.getOrderId()).m41250a("agentName", this.mFeedBackType == 1 ? this.mOrderFeedbackBean.getAgentNickname() : "").m41250a("agentChannel", (Object) 2).m41245c(2).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.agent.agencyPayment.AgencySubmitRechargeFeedbackFragment.5
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
                AgencySubmitRechargeFeedbackFragment.this.feedbackSuccess();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<String> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                if (!TextUtils.isEmpty(baseModel2.msg)) {
                    C10650ay.m36464b(baseModel2.msg, 1);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                AgencySubmitRechargeFeedbackFragment.this.hideWaitingDialog();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void feedbackSuccess() {
        C11080o.m34778a(getActivity(), new AbstractC10556h() { // from class: com.one.cucumber.agent.agencyPayment.AgencySubmitRechargeFeedbackFragment.6
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                AgencySubmitRechargeFeedbackFragment.this.getActivity().finish();
            }
        }, getResources().getString(C8607R.string.pay_txt_reminder), getResources().getString(C8607R.string.pay_txt_24_feedback_queen), true, new AbstractC10556h() { // from class: com.one.cucumber.agent.agencyPayment.AgencySubmitRechargeFeedbackFragment.7
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                AgencySubmitRechargeFeedbackFragment.this.getActivity().finish();
            }
        });
        if (this.mOrderFeedbackBean != null) {
            AgentFeedbackBean agentFeedbackBean = new AgentFeedbackBean();
            agentFeedbackBean.setProxyPayAccount(this.et_payment_account.getText().toString().trim());
            agentFeedbackBean.setProxyPayName(this.et_payment_name.getText().toString().trim());
            agentFeedbackBean.setProxyFeedType(this.mOrderFeedbackBean.getState());
            if (this.mOrderFeedbackBean.getPackageName() == null || C11999d.m31839a(this.mOrderFeedbackBean.getPackageName())) {
                agentFeedbackBean.setpackageName("");
            } else {
                agentFeedbackBean.setpackageName(this.mOrderFeedbackBean.getPackageName());
            }
            if (this.mOrderFeedbackBean.getPayWay() == 1) {
                agentFeedbackBean.setFeedbackWay(1);
            } else if (this.mOrderFeedbackBean.getPayWay() == 2) {
                agentFeedbackBean.setFeedbackWay(2);
                if (!C11999d.m31839a(this.mOrderFeedbackBean.getAgentNickname())) {
                    agentFeedbackBean.setAgentName(this.mOrderFeedbackBean.getAgentNickname());
                }
                agentFeedbackBean.setProxyPayAccount(this.et_payment_account.getText().toString().trim());
            }
            agentFeedbackBean.setProxyPayName(this.et_payment_name.getText().toString().trim());
            agentFeedbackBean.setorderId(this.mOrderFeedbackBean.getOrderId());
            agentFeedbackBean.setFeedbackTime(new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
            agentFeedbackBean.setrechargeTime(this.mOrderFeedbackBean.getGmtCreate());
            agentFeedbackBean.setFeedbackContent(this.et_feedback_detail_des.getText().toString().trim());
            agentFeedbackBean.setProxyImg(this.mImgPath);
            EventBus.getDefault().post(new AddAgentFeedbackListEvent(agentFeedbackBean));
        }
    }
}
