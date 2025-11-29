package com.one.cucumber.agent.agencyPayment;

import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bumptech.glide.request.RequestOptions;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.entity.AgentFeedbackBean;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p292ui.vip.PayImageScanActivity;
import com.one.cucumber.utils.C10650ay;
import com.success.wtsecret.base.C11999d;

/* loaded from: classes4.dex */
public class AgencyRechargeFeedbackDetailActivity extends BaseActivity {
    static String AGENT_FEEDBACK = "AGENT_FEEDBACK";
    private ImageView img_order_upload;
    ImageView img_state;
    private AgentFeedbackBean mAgentFeedbackBean;
    private String mImgPath;
    private String mUrl;
    RelativeLayout rl_agent_nick;
    RelativeLayout rl_choose_order;
    RelativeLayout rl_package_name;
    RelativeLayout rl_payment_account;
    RelativeLayout rl_payment_name;
    RelativeLayout rl_payment_time;
    TextView tv_agent_nick;
    TextView tv_feedback_detail_des;
    TextView tv_feedback_type;
    TextView tv_official_order_feedback;
    TextView tv_order_num;
    TextView tv_order_state;
    TextView tv_package_name;
    TextView tv_payment_account;
    TextView tv_payment_name;
    TextView tv_payment_time;

    private void resetLayout() {
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_agency_recharge_feedback_detail;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_back, C8607R.C8610id.img_order_upload);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.rl_payment_account = (RelativeLayout) findViewById(C8607R.C8610id.rl_payment_account);
        this.rl_payment_name = (RelativeLayout) findViewById(C8607R.C8610id.rl_payment_name);
        this.rl_agent_nick = (RelativeLayout) findViewById(C8607R.C8610id.rl_agent_nick);
        this.tv_agent_nick = (TextView) findViewById(C8607R.C8610id.tv_agent_nick);
        this.tv_official_order_feedback = (TextView) findViewById(C8607R.C8610id.tv_official_order_feedback);
        this.tv_order_state = (TextView) findViewById(C8607R.C8610id.tv_order_state);
        this.img_state = (ImageView) findViewById(C8607R.C8610id.img_state);
        this.img_order_upload = (ImageView) findViewById(C8607R.C8610id.img_order_upload);
        this.rl_choose_order = (RelativeLayout) findViewById(C8607R.C8610id.rl_choose_order);
        this.tv_order_num = (TextView) findViewById(C8607R.C8610id.tv_order_num);
        this.tv_payment_name = (TextView) findViewById(C8607R.C8610id.tv_payment_name);
        this.tv_payment_account = (TextView) findViewById(C8607R.C8610id.tv_payment_account);
        this.tv_feedback_detail_des = (TextView) findViewById(C8607R.C8610id.tv_feedback_detail_des);
        this.tv_payment_time = (TextView) findViewById(C8607R.C8610id.tv_payment_time);
        this.tv_package_name = (TextView) findViewById(C8607R.C8610id.tv_package_name);
        this.tv_feedback_type = (TextView) findViewById(C8607R.C8610id.tv_feedback_type);
        this.rl_package_name = (RelativeLayout) findViewById(C8607R.C8610id.rl_package_name);
        this.rl_payment_time = (RelativeLayout) findViewById(C8607R.C8610id.rl_payment_time);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        int id = view.getId();
        if (id == C8607R.C8610id.img_order_upload) {
            AgentFeedbackBean agentFeedbackBean = this.mAgentFeedbackBean;
            if (agentFeedbackBean != null) {
                if (C11999d.m31839a(agentFeedbackBean.getProxyImg())) {
                    C10650ay.m36464b("没有反馈图片", 2);
                } else {
                    PayImageScanActivity.m36819a(this.mContext, this.mAgentFeedbackBean.getProxyImg());
                }
            }
        } else if (id == C8607R.C8610id.iv_back) {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        this.mAgentFeedbackBean = (AgentFeedbackBean) getIntent().getSerializableExtra("feedbackDetail");
        AgentFeedbackBean agentFeedbackBean = this.mAgentFeedbackBean;
        if (agentFeedbackBean != null) {
            if (!C11999d.m31839a(agentFeedbackBean.getRemark())) {
                this.tv_official_order_feedback.setText(this.mAgentFeedbackBean.getRemark());
                this.tv_official_order_feedback.setVisibility(0);
            }
            if (!C11999d.m31839a(this.mAgentFeedbackBean.getState())) {
                String state = this.mAgentFeedbackBean.getState();
                char c = 65535;
                int hashCode = state.hashCode();
                if (hashCode != 22840043) {
                    if (hashCode != 24227234) {
                        if (hashCode == 802570435 && state.equals("无效反馈")) {
                            c = 2;
                        }
                    } else if (state.equals("已解决")) {
                        c = 0;
                    }
                } else if (state.equals("处理中")) {
                    c = 1;
                }
                if (c == 0) {
                    this.tv_order_state.setTextColor(getResources().getColor(C8607R.color.color_57C476));
                    this.img_state.setImageDrawable(getResources().getDrawable(C8607R.C8609drawable.icon_agent_state_succeed));
                } else if (c == 1) {
                    this.img_state.setImageDrawable(getResources().getDrawable(C8607R.C8609drawable.icon_agent_state_processing));
                    this.tv_order_state.setTextColor(getResources().getColor(C8607R.color.remind));
                } else if (c != 2) {
                    this.img_state.setImageDrawable(getResources().getDrawable(C8607R.C8609drawable.icon_agent_state_processing));
                    this.tv_order_state.setTextColor(getResources().getColor(C8607R.color.remind));
                } else {
                    this.img_state.setImageDrawable(getResources().getDrawable(C8607R.C8609drawable.icon_agent_state_invalid));
                    this.tv_order_state.setTextColor(getResources().getColor(C8607R.color.desc));
                }
                this.tv_order_state.setText(this.mAgentFeedbackBean.getState());
            }
            this.tv_order_num.setText(this.mAgentFeedbackBean.getOrderId());
            this.tv_feedback_detail_des.setText(this.mAgentFeedbackBean.getFeedbackContent());
            if (this.mAgentFeedbackBean.getpackageName() != null && !C11999d.m31839a(this.mAgentFeedbackBean.getpackageName())) {
                this.tv_package_name.setText(this.mAgentFeedbackBean.getpackageName());
                this.rl_package_name.setVisibility(0);
            }
            if (this.mAgentFeedbackBean.getrechargeTime() != null && !C11999d.m31839a(this.mAgentFeedbackBean.getrechargeTime())) {
                this.tv_payment_time.setText(this.mAgentFeedbackBean.getrechargeTime());
                this.rl_payment_time.setVisibility(0);
            }
            this.tv_feedback_type.setText(this.mAgentFeedbackBean.getProxyFeedType());
            this.rl_agent_nick = (RelativeLayout) findViewById(C8607R.C8610id.rl_agent_nick);
            this.tv_agent_nick = (TextView) findViewById(C8607R.C8610id.tv_agent_nick);
            if (this.mAgentFeedbackBean.getFeedbackWay() == 1) {
                this.rl_agent_nick.setVisibility(8);
                this.rl_payment_account.setVisibility(8);
                if (this.mAgentFeedbackBean.getOnlineUserPayName() == null || C11999d.m31839a(this.mAgentFeedbackBean.getOnlineUserPayName())) {
                    this.rl_payment_name.setVisibility(8);
                } else {
                    this.tv_payment_name.setText(this.mAgentFeedbackBean.getOnlineUserPayName());
                    this.rl_payment_name.setVisibility(0);
                }
            } else if (this.mAgentFeedbackBean.getFeedbackWay() == 2) {
                this.rl_payment_account.setVisibility(0);
                if (this.mAgentFeedbackBean.getAgentName() == null || C11999d.m31839a(this.mAgentFeedbackBean.getAgentName())) {
                    this.rl_agent_nick.setVisibility(8);
                } else {
                    this.tv_agent_nick.setText(this.mAgentFeedbackBean.getAgentName());
                    this.rl_agent_nick.setVisibility(0);
                }
                if (this.mAgentFeedbackBean.getProxyPayName() == null || C11999d.m31839a(this.mAgentFeedbackBean.getProxyPayName())) {
                    this.rl_payment_name.setVisibility(8);
                } else {
                    this.tv_payment_name.setText(this.mAgentFeedbackBean.getProxyPayName());
                    this.rl_payment_name.setVisibility(0);
                }
                if (!TextUtils.isEmpty(this.mAgentFeedbackBean.getProxyPayAccount())) {
                    this.tv_payment_account.setText(this.mAgentFeedbackBean.getProxyPayAccount());
                }
            }
            if (this.mAgentFeedbackBean.getProxyImg().startsWith("http") || this.mAgentFeedbackBean.getProxyImg().startsWith("/storage")) {
                C8930b.m41332c(this.img_order_upload, this.mAgentFeedbackBean.getProxyImg(), (RequestOptions) null);
            } else {
                C8930b.m41340a(this.img_order_upload, this.mAgentFeedbackBean.getProxyImg(), C8930b.m41351a(ImageView.ScaleType.CENTER_CROP, C8607R.C8609drawable.add_picture));
            }
        }
    }
}
