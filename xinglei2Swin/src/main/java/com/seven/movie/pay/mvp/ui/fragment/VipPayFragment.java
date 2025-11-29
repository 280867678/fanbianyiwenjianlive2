package com.seven.movie.pay.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import butterknife.BindView;
import butterknife.OnClick;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.di.component.AppComponent;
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
import com.seven.movie.pay.R;
import com.seven.movie.pay.di.component.DaggerVipPayComponent;
import com.seven.movie.pay.mvp.contract.VipPayContract.View;
import com.seven.movie.pay.mvp.model.entity.rep.ExchangeCodep;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigResponse.AmountListBean;
import com.seven.movie.pay.mvp.model.entity.rep.WalletPayNewp;
import com.seven.movie.pay.mvp.presenter.VipPayPresenter;
import com.seven.movie.pay.mvp.ui.widget.SelectPayView;
import com.seven.movie.pay.mvp.ui.widget.SelectPayView.OnSelectListener;
import com.seven.movie.pay.mvp.ui.widget.VipModelView;
import com.seven.movie.pay.mvp.ui.widget.VipModelView.OnVipListener;
import java.util.List;
import org.simple.eventbus.EventBus;

public class VipPayFragment extends HLWBaseFragment<VipPayPresenter> implements View, OnVipListener, OnSelectListener {
    private String buyName;
    private boolean isPay = false;
    private int level;
    private BuyDialog mBuyDialog;
    private LoginDialog mLoginDialog;
    @BindView(2131427837)
    NestedScrollView mScrollView;
    private int miniMoney = 0;
    private int money;
    private int payId;
    private String payType = "alipay";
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

    protected boolean providerTabPage() {
        return true;
    }

    public void setData(@Nullable Object obj) {
    }

    public static VipPayFragment newInstance() {
        Fragment vipPayFragment = new VipPayFragment();
        vipPayFragment.setArguments(new Bundle());
        return vipPayFragment;
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerVipPayComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public android.view.View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_vip_pay, viewGroup, false);
    }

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
    public void onClick(android.view.View view) {
        view = view.getId();
        if (view == R.id.rl_money) {
            if (((((VipPayPresenter) this.mPresenter).isVip() && this.level == 900) || ((VipPayPresenter) this.mPresenter).isLive()) && !SessionManager.getDefault().isLogin()) {
                showDialog();
                return;
            } else if (SessionManager.getDefault().isLogin()) {
                ((VipPayPresenter) this.mPresenter).getPayResultInfo(this.spvPay.getSelectPay(), this.money, this.payId, this.buyName);
            } else {
                showLoginDialog();
                return;
            }
        }
        if (view == R.id.fl_service) {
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
        this.mLoginDialog.setRightOnClickListener(-$$Lambda$VipPayFragment$TogthiCqAcMC0sf99Z8Yk8Qct28.INSTANCE);
    }

    public void showLoginDialog() {
        this.mLoginDialog = new LoginDialog(getActivity());
        this.mLoginDialog.show();
        this.mLoginDialog.setText("为防止您的权益丢失，充值前建议先进行登录或注册");
        this.mLoginDialog.setLeftText("继续充值");
        this.mLoginDialog.setRightOnClickListener(-$$Lambda$VipPayFragment$r54ROQimWrKCNT0Xq8swLiHLxBw.INSTANCE);
        this.mLoginDialog.setLeftOnClickListener(new VipPayFragment$1(this));
    }

    public void setGoodsInit() {
        this.vmvVip.initCodeStatus();
        ((VipPayPresenter) this.mPresenter).queryAgentGoodsList();
    }

    public void setVIPInit() {
        this.vmvVip.initVipStatus();
        ((VipPayPresenter) this.mPresenter).getVIPInfo();
    }

    public void setLiveInit() {
        this.vmvVip.initSeseamStatus();
        ((VipPayPresenter) this.mPresenter).queryLivePayList();
    }

    public void setWalletPayInit() {
        this.vmvVip.initWalletPayStatus();
        ((VipPayPresenter) this.mPresenter).queryWalletGoodsList();
    }

    public void setLoufengPayInit(LouFengInfop louFengInfop) {
        this.vmvVip.initLouFengView(louFengInfop);
    }

    public void setGoodsList(List<ExchangeCodep> list) {
        this.vmvVip.setCodeData(list);
    }

    public void setVIPList(List<VIPInfop> list) {
        this.vmvVip.setVipData(list);
    }

    public void setLiveList(List<AmountListBean> list) {
        this.vmvVip.setSesameData(list);
    }

    public void setWalletPayList(List<WalletPayNewp> list) {
        this.vmvVip.setWalletData(list);
    }

    public void setMoney(String str) {
        this.vmvVip.setAccountBalance(str);
    }

    public void setPayMentData(List<Payp> list) {
        setEnableBtn(((VipPayPresenter) this.mPresenter).isSelectPayment(list));
        this.spvPay.setData(list);
    }

    public void setDefualtPrice(int i, int i2, boolean z, boolean z2) {
        TextView textView = this.tvMoney;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("确认充值：¥");
        stringBuilder.append(i);
        textView.setText(stringBuilder.toString());
        textView = this.tvFirstChargeMoney;
        int i3 = (z || i2 <= 0 || i < this.miniMoney) ? 8 : 0;
        textView.setVisibility(i3);
        if (!z && i2 > 0 && i >= this.miniMoney) {
            i = this.tvFirstChargeMoney;
            if (z2) {
                z = new StringBuilder();
                z.append("首次充值加赠芝麻币");
                z.append(i2);
                i2 = "个";
            } else {
                z = new StringBuilder();
                z.append("首次充值加赠余额");
                z.append(i2 / 100);
                i2 = "元";
            }
            z.append(i2);
            i.setText(z.toString());
        }
    }

    public void otherPay(PayResultp payResultp) {
        this.type = payResultp.getPayType();
        this.isPay = true;
        if (payResultp.isHtml()) {
            Bundle bundle = new Bundle();
            bundle.putString(ApiConstant.WEB_URL, payResultp.getPayUrl());
            bundle.putString("title", "支付");
            bundle.putBoolean(ApiConstant.HTML_TEXT, true);
            bundle.putBoolean(ApiConstant.SHOW_TITLE, null);
            StartActivityUtils.normalWebviewActivity(bundle);
            return;
        }
        WebViewUtils.startNoParamsWebViewActivity(getActivity(), payResultp.getPayUrl(), "");
    }

    public void setDefualtId(int i, int i2) {
        this.payId = i;
        this.level = i2;
    }

    public void onVipSelectData(VIPInfop vIPInfop) {
        this.payId = vIPInfop.getId();
        this.money = vIPInfop.getBuyPrice();
        this.level = vIPInfop.getLevel();
        this.buyName = vIPInfop.getName();
        setDefualtPrice(vIPInfop.getBuyPrice(), vIPInfop.getGiveAwayQuantity(), vIPInfop.isHasFirstPay(), vIPInfop.isMoney());
        ((VipPayPresenter) this.mPresenter).setVipGiveAwayDays(vIPInfop.getVipGiveAwayDays());
        setPayMentData(((VipPayPresenter) this.mPresenter).getPayment(vIPInfop.getBuyPrice()));
    }

    public void onCodeSelectData(ExchangeCodep exchangeCodep) {
        this.payId = exchangeCodep.getId();
        this.money = exchangeCodep.getDiscountPrice() * exchangeCodep.getAgentNumber();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("兑换码x");
        stringBuilder.append(exchangeCodep.getAgentNumber());
        this.buyName = stringBuilder.toString();
        setDefualtPrice(exchangeCodep.getDiscountPrice() * exchangeCodep.getAgentNumber(), exchangeCodep.getGiveAwayQuantity(), exchangeCodep.isHasFirstPay(), exchangeCodep.isMoney());
        setPayMentData(((VipPayPresenter) this.mPresenter).getPayment(exchangeCodep.getDiscountPrice() * exchangeCodep.getAgentNumber()));
    }

    public void onSesameCoinSelectData(AmountListBean amountListBean) {
        this.payId = amountListBean.getId();
        this.money = amountListBean.getRealAmount();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(amountListBean.getCoin());
        stringBuilder.append("芝麻币");
        this.buyName = stringBuilder.toString();
        setDefualtPrice(amountListBean.getRealAmount(), amountListBean.getGiveAwayQuantity(), amountListBean.isHasFirstPay(), amountListBean.isMoney());
        setPayMentData(((VipPayPresenter) this.mPresenter).getPayment(amountListBean.getRealAmount()));
    }

    public void onWalletPayData(WalletPayNewp walletPayNewp) {
        this.payId = walletPayNewp.getGoodsId();
        this.money = walletPayNewp.getPrices().intValue();
        this.buyName = StringUtils.emptyString(walletPayNewp.getGoodsName());
        ((VipPayPresenter) this.mPresenter).setWalletPrice(this.money);
        setDefualtPrice(walletPayNewp.getPrices().intValue(), walletPayNewp.getGiftCounts(), walletPayNewp.isHasFirstPay(), walletPayNewp.isMoney());
        setPayMentData(((VipPayPresenter) this.mPresenter).getPayment(walletPayNewp.getPrices().intValue()));
    }

    public void onPayment(Payp payp) {
        this.payType = payp.getType();
        this.payp = payp;
    }

    public void onRecordListOnClick() {
        StartActivityUtils.JCOrder();
    }

    public void setEnableBtn(boolean z) {
        int color;
        this.rlMoney.setBackgroundResource(z ? R.drawable.recharge_comfirm_bg : R.drawable.btn_vip_bottom_normal_bg);
        TextView textView = this.tvMoney;
        if (z) {
            color = ContextCompat.getColor(getContext(), R.color.public_color_644601);
        } else {
            color = ContextCompat.getColor(getContext(), R.color.public_white);
        }
        textView.setTextColor(color);
        textView = this.tvFirstChargeMoney;
        if (z) {
            color = ContextCompat.getColor(getContext(), R.color.public_color_644601);
        } else {
            color = ContextCompat.getColor(getContext(), R.color.public_white);
        }
        textView.setTextColor(color);
        this.rlMoney.setEnabled(z);
    }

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
            EventBus.getDefault().post(Integer.valueOf(5), EventBusHub.REFRESH_USERINFO);
            EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.REFRESH_LF_DATA);
        }
        killMyself();
    }

    public void payFailure() {
        BuyDialog buyDialog = this.mBuyDialog;
        if (buyDialog != null) {
            buyDialog.setFinish(2);
        }
        showLongMessage("订单处理中，稍后请在我的充值中查看");
    }

    public void showResultDialog() {
        this.mBuyDialog = new BuyDialog(getActivity());
        this.mBuyDialog.showDialog();
        this.mBuyDialog.startTimer();
    }

    public void showRed(boolean z) {
        this.spvPay.showRed(z);
    }

    public void showPamentRecord(boolean z) {
        this.spvPay.showRedView(z);
    }

    public String getPayType() {
        return this.payType;
    }

    public void setMinMoney(int i) {
        this.miniMoney = i;
        this.vmvVip.setTvMinMoney(i);
    }

    public void setLoufengInfo(LouFengInfop louFengInfop) {
        this.buyName = StringUtils.emptyString(louFengInfop.getOrderName());
        this.money = louFengInfop.getPrice() / 100;
    }

    public void showLongMessage(@NonNull String str) {
        ToastUtils.showLong(str);
    }

    public void setVipMarquee() {
        this.rlMarquee.setVisibility(0);
        this.tvMarquee.setText(TextStyleUtils.setVipStyleText(getActivity(), getResources().getString(R.string.vip_marquee_text), "VIP", R.color.theme));
    }

    public boolean isFragmentVisiable() {
        return getUserVisibleHint();
    }

    public void onResume() {
        super.onResume();
        if (this.isPay) {
            this.isPay = false;
            ((VipPayPresenter) this.mPresenter).buyResult();
        }
    }

    public void killMyself() {
        getActivity().finish();
    }

    protected int providerPageId() {
        if (((VipPayPresenter) this.mPresenter).isVip()) {
            return 2;
        }
        if (((VipPayPresenter) this.mPresenter).isWalletPay()) {
            return 3;
        }
        return super.providerPageId();
    }
}
