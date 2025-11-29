package com.seven.movie.pay.mvp.ui.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.utils.data.MoneyDataHelper;
import com.seven.movie.commonservice.pay.bean.rep.LouFengInfop;
import com.seven.movie.commonservice.pay.bean.rep.VIPInfop;
import com.seven.movie.pay.R;
import com.seven.movie.pay.mvp.model.entity.rep.ExchangeCodep;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigResponse.AmountListBean;
import com.seven.movie.pay.mvp.model.entity.rep.WalletPayNewp;
import com.seven.movie.pay.mvp.ui.adapter.SesameCoinAdapter;
import com.seven.movie.pay.mvp.ui.adapter.VipBuyAdapter;
import com.seven.movie.pay.mvp.ui.adapter.VipCodeBuyAdapter;
import com.seven.movie.pay.mvp.ui.adapter.WalletPayAdapter;
import java.util.List;

public class VipModelView extends LinearLayout {
    private ImageView ivMoney;
    private ImageView ivMyCode;
    private ImageView ivhelp;
    private LoufengPayView lfView;
    private LinearLayout llAccount;
    private LinearLayout llData;
    private LinearLayout llLine;
    private LinearLayout llTips;
    private LinearLayout mLayout;
    private RecyclerView mRvList;
    private SesameCoinAdapter mSesameCoinAdapter;
    private LayoutManager mSeseamCoinManager;
    private VipBuyAdapter mVipBuyAdapter;
    private VipCodeBuyAdapter mVipCodeBuyAdapter;
    private LayoutManager mVipLayoutManager;
    private WalletPayAdapter mWalletPayAdapter;
    private OnVipListener onVipListener;
    private RelativeLayout rlHelp;
    private RelativeLayout rlMyCode;
    private RelativeLayout rlNoData;
    private RelativeLayout rlNoHelp;
    private TextView tvMyCode;
    private TextView tvRechargeMoney;
    private TextView tvTips;
    private TextView tvTitle;
    private TextView tvUserName;
    private TextView tvhelp;
    private View vHelp;

    public interface OnVipListener {
        void onCodeSelectData(ExchangeCodep exchangeCodep);

        void onSesameCoinSelectData(AmountListBean amountListBean);

        void onVipSelectData(VIPInfop vIPInfop);

        void onWalletPayData(WalletPayNewp walletPayNewp);
    }

    public VipModelView(Context context) {
        this(context, null);
    }

    public VipModelView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VipModelView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }

    public void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.widget_vip_new_view, null, false);
        inflate.setLayoutParams(new LayoutParams(-1, -1));
        addView(inflate);
        this.mLayout = (LinearLayout) inflate.findViewById(R.id.ll_account);
        this.tvTitle = (TextView) inflate.findViewById(R.id.tv_title);
        this.tvUserName = (TextView) inflate.findViewById(R.id.tv_user_name);
        this.ivMoney = (ImageView) inflate.findViewById(R.id.iv_money);
        this.llAccount = (LinearLayout) inflate.findViewById(R.id.ll_account);
        this.mRvList = (RecyclerView) inflate.findViewById(R.id.rv_list);
        this.llLine = (LinearLayout) inflate.findViewById(R.id.ll_line);
        this.llTips = (LinearLayout) inflate.findViewById(R.id.ll_tips);
        this.rlMyCode = (RelativeLayout) inflate.findViewById(R.id.rl_my_code);
        this.ivMyCode = (ImageView) inflate.findViewById(R.id.iv_my_code);
        this.tvMyCode = (TextView) inflate.findViewById(R.id.tv_my_code);
        this.rlHelp = (RelativeLayout) inflate.findViewById(R.id.rl_help);
        this.ivhelp = (ImageView) inflate.findViewById(R.id.iv_help);
        this.tvhelp = (TextView) inflate.findViewById(R.id.tv_help);
        this.llData = (LinearLayout) inflate.findViewById(R.id.ll_data);
        this.rlNoData = (RelativeLayout) inflate.findViewById(R.id.rl_nodata);
        this.rlNoHelp = (RelativeLayout) inflate.findViewById(R.id.rl_noda_help);
        this.vHelp = inflate.findViewById(R.id.v_help);
        this.tvTips = (TextView) inflate.findViewById(R.id.tv_tips);
        this.tvRechargeMoney = (TextView) inflate.findViewById(R.id.tv_recharge_money);
        this.lfView = (LoufengPayView) inflate.findViewById(R.id.lf_view);
    }

    public void initVipStatus() {
        initVipRecyclerView();
        this.llData.setVisibility(0);
        this.lfView.setVisibility(8);
        this.llAccount.setVisibility(8);
        this.llTips.setVisibility(0);
        this.tvRechargeMoney.setVisibility(8);
        this.tvMyCode.setText("特权介绍");
        this.tvhelp.setText("充值帮助");
        this.rlMyCode.setOnClickListener(-$$Lambda$VipModelView$C7HGRwAStC2xlyotP1142TPMFsk.INSTANCE);
        this.rlHelp.setOnClickListener(-$$Lambda$VipModelView$rvvZZwEhqV10iHV62Dhoj1eEU-8.INSTANCE);
        this.rlNoHelp.setOnClickListener(-$$Lambda$VipModelView$u8fFVCJMXTgwkl1EpwC9-Dhvz94.INSTANCE);
    }

    public void initCodeStatus() {
        initCodeRecyclerView();
        this.llData.setVisibility(0);
        this.lfView.setVisibility(8);
        this.llAccount.setVisibility(8);
        this.ivMoney.setVisibility(8);
        this.tvMyCode.setText("我的兑换码");
        this.tvhelp.setText("充值帮助");
        this.tvRechargeMoney.setVisibility(8);
        this.rlMyCode.setOnClickListener(-$$Lambda$VipModelView$GDIolgLA_TXtrRDpSBM2yjgm650.INSTANCE);
        this.rlHelp.setOnClickListener(-$$Lambda$VipModelView$Rcb-DrXCN5E2mBfZSMUlLxOgfHw.INSTANCE);
        this.rlNoHelp.setOnClickListener(-$$Lambda$VipModelView$JUfDxAnljG0irRGFIjEt4MgYQF4.INSTANCE);
    }

    public void initSeseamStatus() {
        initSesameCoinRecyclerView();
        this.llData.setVisibility(0);
        this.lfView.setVisibility(8);
        this.llAccount.setVisibility(0);
        this.llTips.setVisibility(8);
        this.llLine.setVisibility(8);
        this.tvRechargeMoney.setVisibility(8);
        this.tvTitle.setText("账户余额:");
        this.tvTitle.setTypeface(Typeface.DEFAULT_BOLD);
        this.tvTitle.setTextSize(2, 16.0f);
        this.tvUserName.setTextColor(ContextCompat.getColor(getContext(), R.color.public_color_e3ad4c));
        this.tvUserName.setTextSize(2, 20.0f);
        this.ivMoney.setVisibility(0);
    }

    public void initWalletPayStatus() {
        initWalletPayRecyclerView();
        this.llData.setVisibility(0);
        this.lfView.setVisibility(8);
        this.tvUserName.setText(TextStyleUtils.setTwoDifferentBoldTextStyle(getContext(), MoneyDataHelper.getTwoDecimalBalance()));
        this.llAccount.setVisibility(0);
        this.llTips.setVisibility(0);
        this.ivMoney.setVisibility(8);
        this.llLine.setVisibility(8);
        this.tvRechargeMoney.setVisibility(8);
        this.tvTitle.setTypeface(Typeface.DEFAULT_BOLD);
        this.tvTitle.setText("钱包余额：");
        this.tvhelp.setText("充值帮助");
        this.rlHelp.setGravity(5);
        this.rlHelp.setPadding(0, 0, (int) DeviceUtils.dpToPixel(getContext(), 16.0f), 0);
        this.llAccount.setPadding(0, (int) DeviceUtils.dpToPixel(getContext(), 16.0f), 0, (int) DeviceUtils.dpToPixel(getContext(), 6.0f));
        this.vHelp.setVisibility(8);
        this.rlMyCode.setVisibility(8);
        this.rlHelp.setOnClickListener(-$$Lambda$VipModelView$dr7QdkN3e0zKL-tlNovX2pUO9qo.INSTANCE);
    }

    public void initLouFengView(LouFengInfop louFengInfop) {
        this.llData.setVisibility(8);
        this.lfView.setVisibility(0);
        this.rlNoData.setVisibility(8);
        this.lfView.setTvMoney(louFengInfop.getPrice());
        this.lfView.setTvName(louFengInfop.getOrderName());
        this.lfView.setTvRemark(louFengInfop.getOrderInfo());
    }

    public void setAccountBalance(String str) {
        this.tvUserName.setText(str);
    }

    private void initVipRecyclerView() {
        this.mVipLayoutManager = new LinearLayoutManager(getContext(), 0, false) {
            public boolean canScrollVertically() {
                return false;
            }
        };
        this.mVipBuyAdapter = new VipBuyAdapter();
        this.mRvList.setLayoutManager(this.mVipLayoutManager);
        this.mRvList.setAdapter(this.mVipBuyAdapter);
        this.mVipBuyAdapter.setOnItemClickListener(new -$$Lambda$VipModelView$rywOdm8aHldKXqAvlKEelpgDmyU());
    }

    public /* synthetic */ void lambda$initVipRecyclerView$7$VipModelView(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        setSelectVipBuyData(i);
        this.mVipBuyAdapter.notifyDataSetChanged();
        baseQuickAdapter = this.onVipListener;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.onVipSelectData((VIPInfop) this.mVipBuyAdapter.getData().get(i));
        }
    }

    public void setSelectVipBuyData(int i) {
        for (int i2 = 0; i2 < this.mVipBuyAdapter.getData().size(); i2++) {
            if (i == i2) {
                ((VIPInfop) this.mVipBuyAdapter.getData().get(i2)).setSelect(true);
            } else {
                ((VIPInfop) this.mVipBuyAdapter.getData().get(i2)).setSelect(false);
            }
        }
    }

    private void initCodeRecyclerView() {
        this.mVipLayoutManager = new LinearLayoutManager(getContext(), 0, false) {
            public boolean canScrollVertically() {
                return false;
            }
        };
        this.mVipCodeBuyAdapter = new VipCodeBuyAdapter();
        this.mRvList.setLayoutManager(this.mVipLayoutManager);
        this.mRvList.setAdapter(this.mVipCodeBuyAdapter);
        this.mVipCodeBuyAdapter.setOnItemClickListener(new -$$Lambda$VipModelView$NMAOFujILQ0uzJkVuiLJF9uUY9U());
    }

    public /* synthetic */ void lambda$initCodeRecyclerView$8$VipModelView(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        setSelectCodeBuyData(i);
        this.mVipCodeBuyAdapter.notifyDataSetChanged();
        baseQuickAdapter = this.onVipListener;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.onCodeSelectData((ExchangeCodep) this.mVipCodeBuyAdapter.getData().get(i));
        }
    }

    public void setSelectCodeBuyData(int i) {
        for (int i2 = 0; i2 < this.mVipCodeBuyAdapter.getData().size(); i2++) {
            if (i == i2) {
                ((ExchangeCodep) this.mVipCodeBuyAdapter.getData().get(i2)).setSelect(true);
            } else {
                ((ExchangeCodep) this.mVipCodeBuyAdapter.getData().get(i2)).setSelect(false);
            }
        }
    }

    private void initSesameCoinRecyclerView() {
        int dpToPixel = (int) DeviceUtils.dpToPixel(getContext(), 6.0f);
        this.mRvList.setPadding(dpToPixel, 0, dpToPixel, dpToPixel);
        this.mSeseamCoinManager = new GridLayoutManager(getContext(), 3) {
            public boolean canScrollHorizontally() {
                return false;
            }

            public boolean canScrollVertically() {
                return false;
            }
        };
        this.mSesameCoinAdapter = new SesameCoinAdapter();
        this.mRvList.setLayoutManager(this.mSeseamCoinManager);
        this.mRvList.setAdapter(this.mSesameCoinAdapter);
        this.mSesameCoinAdapter.bindToRecyclerView(this.mRvList);
        this.mSesameCoinAdapter.setOnItemClickListener(new -$$Lambda$VipModelView$kWF4j_o2S0dn1K9fhGEaFgwxuJY());
    }

    public /* synthetic */ void lambda$initSesameCoinRecyclerView$9$VipModelView(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        setSelectSesameCoinData(i);
        this.mSesameCoinAdapter.notifyDataSetChanged();
        baseQuickAdapter = this.onVipListener;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.onSesameCoinSelectData((AmountListBean) this.mSesameCoinAdapter.getData().get(i));
        }
    }

    private void initWalletPayRecyclerView() {
        int dpToPixel = (int) DeviceUtils.dpToPixel(getContext(), 6.0f);
        this.mRvList.setPadding(dpToPixel, 0, dpToPixel, dpToPixel);
        this.mSeseamCoinManager = new GridLayoutManager(getContext(), 3) {
            public boolean canScrollHorizontally() {
                return false;
            }

            public boolean canScrollVertically() {
                return false;
            }
        };
        this.mWalletPayAdapter = new WalletPayAdapter();
        this.mRvList.setLayoutManager(this.mSeseamCoinManager);
        this.mRvList.setAdapter(this.mWalletPayAdapter);
        this.mWalletPayAdapter.bindToRecyclerView(this.mRvList);
        this.mWalletPayAdapter.setOnItemClickListener(new -$$Lambda$VipModelView$womE2C83nTsYnAjZM-BUuEU8a4Q());
    }

    public /* synthetic */ void lambda$initWalletPayRecyclerView$10$VipModelView(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        setWalletPayData(i);
        this.mWalletPayAdapter.notifyDataSetChanged();
        baseQuickAdapter = this.onVipListener;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.onWalletPayData((WalletPayNewp) this.mWalletPayAdapter.getData().get(i));
        }
    }

    public void setSelectSesameCoinData(int i) {
        for (int i2 = 0; i2 < this.mSesameCoinAdapter.getData().size(); i2++) {
            if (i == i2) {
                ((AmountListBean) this.mSesameCoinAdapter.getData().get(i2)).setSelect(true);
            } else {
                ((AmountListBean) this.mSesameCoinAdapter.getData().get(i2)).setSelect(false);
            }
        }
    }

    public void setWalletPayData(int i) {
        for (int i2 = 0; i2 < this.mWalletPayAdapter.getData().size(); i2++) {
            if (i == i2) {
                ((WalletPayNewp) this.mWalletPayAdapter.getData().get(i2)).setSelect(true);
            } else {
                ((WalletPayNewp) this.mWalletPayAdapter.getData().get(i2)).setSelect(false);
            }
        }
    }

    public void showData(boolean z) {
        int i = 0;
        this.llData.setVisibility(z ? 0 : 8);
        RelativeLayout relativeLayout = this.rlNoData;
        if (z) {
            i = 8;
        }
        relativeLayout.setVisibility(i);
    }

    public void setVipData(List<VIPInfop> list) {
        if (list != null) {
            if (list.size() != 0) {
                showData(true);
                ((VIPInfop) list.get(0)).setSelect(true);
                this.mVipBuyAdapter.setNewData(list);
                this.onVipListener.onVipSelectData((VIPInfop) this.mVipBuyAdapter.getData().get(0));
                return;
            }
        }
        showData(false);
    }

    public void setCodeData(List<ExchangeCodep> list) {
        if (list != null) {
            if (list.size() != 0) {
                showData(true);
                ((ExchangeCodep) list.get(0)).setSelect(true);
                this.mVipCodeBuyAdapter.setNewData(list);
                this.onVipListener.onCodeSelectData((ExchangeCodep) this.mVipCodeBuyAdapter.getData().get(0));
                return;
            }
        }
        showData(false);
    }

    public void setSesameData(List<AmountListBean> list) {
        if (list != null) {
            if (list.size() != 0) {
                showData(true);
                ((AmountListBean) list.get(0)).setSelect(true);
                this.mSesameCoinAdapter.setNewData(list);
                this.onVipListener.onSesameCoinSelectData((AmountListBean) this.mSesameCoinAdapter.getData().get(0));
                return;
            }
        }
        showData(false);
        this.rlNoHelp.setVisibility(8);
    }

    public void setTvMinMoney(int i) {
        this.tvRechargeMoney.setVisibility(0);
        TextView textView = this.tvRechargeMoney;
        Context context = getContext();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("（首充活动最低充值为");
        stringBuilder.append(i);
        stringBuilder.append("元）");
        textView.setText(TextStyleUtils.setStyleRechargeMoneyText(context, "请选择充值金额", stringBuilder.toString()));
    }

    public void setWalletData(List<WalletPayNewp> list) {
        if (list != null) {
            if (list.size() != 0) {
                showData(true);
                ((WalletPayNewp) list.get(0)).setSelect(true);
                this.mWalletPayAdapter.setNewData(list);
                this.onVipListener.onWalletPayData((WalletPayNewp) this.mWalletPayAdapter.getData().get(0));
                return;
            }
        }
        showData(false);
        this.tvTips.setText("目前暂时无法进行钱包充值");
    }

    public VIPInfop getSelectVipData() {
        if (this.mVipBuyAdapter != null) {
            for (int i = 0; i < this.mVipBuyAdapter.getData().size(); i++) {
                if (((VIPInfop) this.mVipBuyAdapter.getData().get(i)).isSelect()) {
                    return (VIPInfop) this.mVipBuyAdapter.getData().get(i);
                }
            }
        }
        return new VIPInfop();
    }

    public ExchangeCodep getSelectCodeData() {
        if (this.mVipCodeBuyAdapter != null) {
            for (int i = 0; i < this.mVipCodeBuyAdapter.getData().size(); i++) {
                if (((ExchangeCodep) this.mVipCodeBuyAdapter.getData().get(i)).isSelect()) {
                    return (ExchangeCodep) this.mVipCodeBuyAdapter.getData().get(i);
                }
            }
        }
        return new ExchangeCodep();
    }

    public AmountListBean getSelectSesameData() {
        if (this.mSesameCoinAdapter != null) {
            for (int i = 0; i < this.mSesameCoinAdapter.getData().size(); i++) {
                if (((AmountListBean) this.mSesameCoinAdapter.getData().get(i)).isSelect()) {
                    return (AmountListBean) this.mSesameCoinAdapter.getData().get(i);
                }
            }
        }
        return new AmountListBean();
    }

    public void setListener(OnVipListener onVipListener) {
        this.onVipListener = onVipListener;
    }
}
