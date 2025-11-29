package com.seven.movie.pay.mvp.p097ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import butterknife.BindView;
import butterknife.OnClick;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.base.BaseFragment;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.utils.WebViewUtils;
import com.seven.movie.commonres.widget.dialog.BuyDialog;
import com.seven.movie.commonres.widget.dialog.LoginDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.pay.bean.rep.LouFengInfop;
import com.seven.movie.commonservice.pay.bean.rep.PayResultp;
import com.seven.movie.commonservice.pay.bean.rep.Payp;
import com.seven.movie.commonservice.pay.bean.rep.VIPInfop;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.contract.VipPayContract;
import com.seven.movie.pay.mvp.model.entity.rep.ExchangeCodep;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigResponse;
import com.seven.movie.pay.mvp.model.entity.rep.WalletPayNewp;
import com.seven.movie.pay.mvp.p097ui.widget.SelectPayView;
import com.seven.movie.pay.mvp.p097ui.widget.VipModelView;
import com.seven.movie.pay.mvp.presenter.VipPayPresenter;
import com.seven.movie.pay.p096di.component.DaggerVipPayComponent;
import java.util.List;
import org.simple.eventbus.EventBus;

/* renamed from: com.seven.movie.pay.mvp.ui.fragment.VipPayFragment */
/* loaded from: classes3.dex */
public class VipPayFragment extends HLWBaseFragment<VipPayPresenter> implements VipPayContract.View, VipModelView.OnVipListener, SelectPayView.OnSelectListener {
    private String buyName;
    private int level;
    private BuyDialog mBuyDialog;
    private LoginDialog mLoginDialog;
    @BindView(2131427837)
    NestedScrollView mScrollView;
    private int money;
    private int payId;
    private Payp payp;
    @BindView(2131427900)
    RelativeLayout rlDedicatedService;
    @BindView(2131427912)
    RelativeLayout rlMarquee;
    @BindView(2131427914)
    RelativeLayout rlMoney;
    @BindView(2131427923)
    RelativeLayout rlQuestion;
    @BindView(2131427993)
    SelectPayView spvPay;
    @BindView(2131428144)
    TextView tvFirstChargeMoney;
    @BindView(2131428178)
    TextView tvMarquee;
    @BindView(2131428183)
    TextView tvMoney;
    private String type;
    @BindView(2131428359)
    VipModelView vmvVip;
    private boolean isPay = false;
    private String payType = "alipay";
    private int miniMoney = 0;

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean providerTabPage() {
        return true;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public static VipPayFragment newInstance() {
        VipPayFragment vipPayFragment = new VipPayFragment();
        vipPayFragment.setArguments(new Bundle());
        return vipPayFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerVipPayComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C5080R.C5087layout.fragment_vip_pay, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        this.mScrollView.setNestedScrollingEnabled(false);
        this.vmvVip.setListener(this);
        this.spvPay.setListener(this);
        showDedicatedService();
    }

    public void showDedicatedService() {
        if (ChannelInfoMgr.getChannelInfo().isShowDedicatedService()) {
            this.rlDedicatedService.setVisibility(0);
            this.rlQuestion.setVisibility(8);
            return;
        }
        this.rlDedicatedService.setVisibility(8);
        this.rlQuestion.setVisibility(0);
    }

    @OnClick({2131427914, 2131427569})
    public void onClick(View view) {
        int id = view.getId();
        if (id == C5080R.C5085id.rl_money) {
            if (((((VipPayPresenter) this.mPresenter).isVip() && this.level == 900) || ((VipPayPresenter) this.mPresenter).isLive()) && !SessionManager.getDefault().isLogin()) {
                showDialog();
                return;
            } else if (!SessionManager.getDefault().isLogin()) {
                showLoginDialog();
                return;
            } else {
                ((VipPayPresenter) this.mPresenter).getPayResultInfo(this.spvPay.getSelectPay(), this.money, this.payId, this.buyName);
            }
        }
        if (id == C5080R.C5085id.fl_service) {
            ((VipPayPresenter) this.mPresenter).setDedicatedService();
        }
    }

    public void showDialog() {
        this.mLoginDialog = new LoginDialog(getActivity());
        this.mLoginDialog.show();
        if (((VipPayPresenter) this.mPresenter).isLive()) {
            this.mLoginDialog.setText("为防您的权益丢失，购买芝麻币前请先登录正式用户");
        } else if (((VipPayPresenter) this.mPresenter).isVip() && this.level == 900) {
            this.mLoginDialog.setText("为防您的权益丢失，购买代理员前请先登录正式用户");
        }
        this.mLoginDialog.setRightOnClickListener($$Lambda$VipPayFragment$TogthiCqAcMC0sf99Z8Yk8Qct28.INSTANCE);
    }

    public void showLoginDialog() {
        this.mLoginDialog = new LoginDialog(getActivity());
        this.mLoginDialog.show();
        this.mLoginDialog.setText("为防止您的权益丢失，充值前建议先进行登录或注册");
        this.mLoginDialog.setLeftText("继续充值");
        this.mLoginDialog.setRightOnClickListener($$Lambda$VipPayFragment$r54ROQimWrKCNT0Xq8swLiHLxBw.INSTANCE);
        this.mLoginDialog.setLeftOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.fragment.VipPayFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ((VipPayPresenter) ((BaseFragment) VipPayFragment.this).mPresenter).getPayResultInfo(VipPayFragment.this.spvPay.getSelectPay(), VipPayFragment.this.money, VipPayFragment.this.payId, VipPayFragment.this.buyName);
            }
        });
    }

    @Override // com.seven.movie.pay.mvp.contract.VipPayContract.View
    public void setGoodsInit() {
        this.vmvVip.initCodeStatus();
        ((VipPayPresenter) this.mPresenter).queryAgentGoodsList();
    }

    @Override // com.seven.movie.pay.mvp.contract.VipPayContract.View
    public void setVIPInit() {
        this.vmvVip.initVipStatus();
        ((VipPayPresenter) this.mPresenter).getVIPInfo();
    }

    @Override // com.seven.movie.pay.mvp.contract.VipPayContract.View
    public void setLiveInit() {
        this.vmvVip.initSeseamStatus();
        ((VipPayPresenter) this.mPresenter).queryLivePayList();
    }

    @Override // com.seven.movie.pay.mvp.contract.VipPayContract.View
    public void setWalletPayInit() {
        this.vmvVip.initWalletPayStatus();
        ((VipPayPresenter) this.mPresenter).queryWalletGoodsList();
    }

    @Override // com.seven.movie.pay.mvp.contract.VipPayContract.View
    public void setLoufengPayInit(LouFengInfop louFengInfop) {
        this.vmvVip.initLouFengView(louFengInfop);
    }

    @Override // com.seven.movie.pay.mvp.contract.VipPayContract.View
    public void setGoodsList(List<ExchangeCodep> list) {
        this.vmvVip.setCodeData(list);
    }

    @Override // com.seven.movie.pay.mvp.contract.VipPayContract.View
    public void setVIPList(List<VIPInfop> list) {
        this.vmvVip.setVipData(list);
    }

    @Override // com.seven.movie.pay.mvp.contract.VipPayContract.View
    public void setLiveList(List<LiveConfigResponse.AmountListBean> list) {
        this.vmvVip.setSesameData(list);
    }

    @Override // com.seven.movie.pay.mvp.contract.VipPayContract.View
    public void setWalletPayList(List<WalletPayNewp> list) {
        this.vmvVip.setWalletData(list);
    }

    @Override // com.seven.movie.pay.mvp.contract.VipPayContract.View
    public void setMoney(String str) {
        this.vmvVip.setAccountBalance(str);
    }

    @Override // com.seven.movie.pay.mvp.contract.VipPayContract.View
    public void setPayMentData(List<Payp> list) {
        setEnableBtn(((VipPayPresenter) this.mPresenter).isSelectPayment(list));
        this.spvPay.setData(list);
    }

    @Override // com.seven.movie.pay.mvp.contract.VipPayContract.View
    public void setDefualtPrice(int i, int i2, boolean z, boolean z2) {
        StringBuilder sb;
        String str;
        TextView textView = this.tvMoney;
        textView.setText("确认充值：¥" + i);
        this.tvFirstChargeMoney.setVisibility((z || i2 <= 0 || i < this.miniMoney) ? 8 : 0);
        if (!z && i2 > 0 && i >= this.miniMoney) {
            TextView textView2 = this.tvFirstChargeMoney;
            if (z2) {
                sb = new StringBuilder();
                sb.append("首次充值加赠芝麻币");
                sb.append(i2);
                str = "个";
            } else {
                sb = new StringBuilder();
                sb.append("首次充值加赠余额");
                sb.append(i2 / 100);
                str = "元";
            }
            sb.append(str);
            textView2.setText(sb.toString());
        }
    }

    @Override // com.seven.movie.pay.mvp.contract.VipPayContract.View
    public void otherPay(PayResultp payResultp) {
        this.type = payResultp.getPayType();
        this.isPay = true;
        if (payResultp.isHtml()) {
            Bundle bundle = new Bundle();
            bundle.putString(ApiConstant.WEB_URL, payResultp.getPayUrl());
            bundle.putString("title", "支付");
            bundle.putBoolean(ApiConstant.HTML_TEXT, true);
            bundle.putBoolean(ApiConstant.SHOW_TITLE, false);
            StartActivityUtils.normalWebviewActivity(bundle);
            return;
        }
        WebViewUtils.startNoParamsWebViewActivity(getActivity(), payResultp.getPayUrl(), "");
    }

    @Override // com.seven.movie.pay.mvp.contract.VipPayContract.View
    public void setDefualtId(int i, int i2) {
        this.payId = i;
        this.level = i2;
    }

    @Override // com.seven.movie.pay.mvp.p097ui.widget.VipModelView.OnVipListener
    public void onVipSelectData(VIPInfop vIPInfop) {
        this.payId = vIPInfop.getId();
        this.money = vIPInfop.getBuyPrice();
        this.level = vIPInfop.getLevel();
        this.buyName = vIPInfop.getName();
        setDefualtPrice(vIPInfop.getBuyPrice(), vIPInfop.getGiveAwayQuantity(), vIPInfop.isHasFirstPay(), vIPInfop.isMoney());
        ((VipPayPresenter) this.mPresenter).setVipGiveAwayDays(vIPInfop.getVipGiveAwayDays());
        setPayMentData(((VipPayPresenter) this.mPresenter).getPayment(vIPInfop.getBuyPrice()));
    }

    @Override // com.seven.movie.pay.mvp.p097ui.widget.VipModelView.OnVipListener
    public void onCodeSelectData(ExchangeCodep exchangeCodep) {
        this.payId = exchangeCodep.getId();
        this.money = exchangeCodep.getDiscountPrice() * exchangeCodep.getAgentNumber();
        this.buyName = "兑换码x" + exchangeCodep.getAgentNumber();
        setDefualtPrice(exchangeCodep.getDiscountPrice() * exchangeCodep.getAgentNumber(), exchangeCodep.getGiveAwayQuantity(), exchangeCodep.isHasFirstPay(), exchangeCodep.isMoney());
        setPayMentData(((VipPayPresenter) this.mPresenter).getPayment(exchangeCodep.getDiscountPrice() * exchangeCodep.getAgentNumber()));
    }

    @Override // com.seven.movie.pay.mvp.p097ui.widget.VipModelView.OnVipListener
    public void onSesameCoinSelectData(LiveConfigResponse.AmountListBean amountListBean) {
        this.payId = amountListBean.getId();
        this.money = amountListBean.getRealAmount();
        this.buyName = amountListBean.getCoin() + "芝麻币";
        setDefualtPrice(amountListBean.getRealAmount(), amountListBean.getGiveAwayQuantity(), amountListBean.isHasFirstPay(), amountListBean.isMoney());
        setPayMentData(((VipPayPresenter) this.mPresenter).getPayment(amountListBean.getRealAmount()));
    }

    @Override // com.seven.movie.pay.mvp.p097ui.widget.VipModelView.OnVipListener
    public void onWalletPayData(WalletPayNewp walletPayNewp) {
        this.payId = walletPayNewp.getGoodsId();
        this.money = walletPayNewp.getPrices().intValue();
        this.buyName = StringUtils.emptyString(walletPayNewp.getGoodsName());
        ((VipPayPresenter) this.mPresenter).setWalletPrice(this.money);
        setDefualtPrice(walletPayNewp.getPrices().intValue(), walletPayNewp.getGiftCounts(), walletPayNewp.isHasFirstPay(), walletPayNewp.isMoney());
        setPayMentData(((VipPayPresenter) this.mPresenter).getPayment(walletPayNewp.getPrices().intValue()));
    }

    @Override // com.seven.movie.pay.mvp.p097ui.widget.SelectPayView.OnSelectListener
    public void onPayment(Payp payp) {
        this.payType = payp.getType();
        this.payp = payp;
    }

    @Override // com.seven.movie.pay.mvp.p097ui.widget.SelectPayView.OnSelectListener
    public void onRecordListOnClick() {
        StartActivityUtils.JCOrder();
    }

    @Override // com.seven.movie.pay.mvp.contract.VipPayContract.View
    public void setEnableBtn(boolean z) {
        this.rlMoney.setBackgroundResource(z ? C5080R.C5084drawable.recharge_comfirm_bg : C5080R.C5084drawable.btn_vip_bottom_normal_bg);
        this.tvMoney.setTextColor(z ? ContextCompat.getColor(getContext(), C5080R.C5083color.public_color_644601) : ContextCompat.getColor(getContext(), C5080R.C5083color.public_white));
        this.tvFirstChargeMoney.setTextColor(z ? ContextCompat.getColor(getContext(), C5080R.C5083color.public_color_644601) : ContextCompat.getColor(getContext(), C5080R.C5083color.public_white));
        this.rlMoney.setEnabled(z);
    }

    @Override // com.seven.movie.pay.mvp.contract.VipPayContract.View
    public void paySuccess() {
        BuyDialog buyDialog = this.mBuyDialog;
        if (buyDialog != null) {
            buyDialog.setFinish(1);
        }
        showMessage("充值成功");
        if (!this.type.equals("1")) {
            if (((VipPayPresenter) this.mPresenter).isInvatationCode()) {
                StartActivityUtils.redemptionCodeToMyCode();
            }
            EventBus.getDefault().post(5, EventBusHub.REFRESH_USERINFO);
            EventBus.getDefault().post(true, EventBusHub.REFRESH_LF_DATA);
        }
        killMyself();
    }

    @Override // com.seven.movie.pay.mvp.contract.VipPayContract.View
    public void payFailure() {
        BuyDialog buyDialog = this.mBuyDialog;
        if (buyDialog != null) {
            buyDialog.setFinish(2);
        }
        showLongMessage("订单处理中，稍后请在我的充值中查看");
    }

    @Override // com.seven.movie.pay.mvp.contract.VipPayContract.View
    public void showResultDialog() {
        this.mBuyDialog = new BuyDialog(getActivity());
        this.mBuyDialog.showDialog();
        this.mBuyDialog.startTimer();
    }

    @Override // com.seven.movie.pay.mvp.contract.VipPayContract.View
    public void showRed(boolean z) {
        this.spvPay.showRed(z);
    }

    @Override // com.seven.movie.pay.mvp.contract.VipPayContract.View
    public void showPamentRecord(boolean z) {
        this.spvPay.showRedView(z);
    }

    @Override // com.seven.movie.pay.mvp.contract.VipPayContract.View
    public String getPayType() {
        return this.payType;
    }

    @Override // com.seven.movie.pay.mvp.contract.VipPayContract.View
    public void setMinMoney(int i) {
        this.miniMoney = i;
        this.vmvVip.setTvMinMoney(i);
    }

    @Override // com.seven.movie.pay.mvp.contract.VipPayContract.View
    public void setLoufengInfo(LouFengInfop louFengInfop) {
        this.buyName = StringUtils.emptyString(louFengInfop.getOrderName());
        this.money = louFengInfop.getPrice() / 100;
    }

    public void showLongMessage(@NonNull String str) {
        ToastUtils.showLong(str);
    }

    @Override // com.seven.movie.pay.mvp.contract.VipPayContract.View
    public void setVipMarquee() {
        this.rlMarquee.setVisibility(0);
        this.tvMarquee.setText(TextStyleUtils.setVipStyleText(getActivity(), getResources().getString(C5080R.string.vip_marquee_text), "VIP", C5080R.C5083color.theme));
    }

    @Override // com.seven.movie.pay.mvp.contract.VipPayContract.View
    public boolean isFragmentVisiable() {
        return getUserVisibleHint();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.isPay) {
            this.isPay = false;
            ((VipPayPresenter) this.mPresenter).buyResult();
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void killMyself() {
        getActivity().finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public int providerPageId() {
        if (((VipPayPresenter) this.mPresenter).isVip()) {
            return 2;
        }
        if (((VipPayPresenter) this.mPresenter).isWalletPay()) {
            return 3;
        }
        return super.providerPageId();
    }
}
