package com.seven.movie.commonres.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonservice.utils.MoneyUtils;

/* loaded from: classes10.dex */
public class WalletView extends LinearLayout {
    View linePersonalPromotionIncome;
    View linePromotionIncome;
    LinearLayout llBalance;
    LinearLayout llOnlyBalance;
    LinearLayout llPersonalPromotionIncome;
    LinearLayout llPromotionIncome;
    private OnWalletListener onMakeMoneyClickListener;
    RelativeLayout rlLayout;
    TextView tvBalance;
    TextView tvBalanceTitle;
    TextView tvOnlyBalance;
    TextView tvPersonalPromotionIncome;
    TextView tvPersonalPromotionIncomeTitle;
    TextView tvPromotionIncome;
    TextView tvPromotionIncomeTitle;

    /* loaded from: classes10.dex */
    public interface OnWalletListener {
        void onBalance();

        void onUniversalPromotion();

        void onWallet();
    }

    public WalletView(Context context) {
        this(context, null);
    }

    public WalletView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public WalletView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }

    public void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(C4053R.C4060layout.widget_wallet_view, (ViewGroup) null, false);
        inflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        addView(inflate);
        this.llBalance = (LinearLayout) inflate.findViewById(C4053R.C4058id.ll_balance);
        this.tvBalance = (TextView) inflate.findViewById(C4053R.C4058id.tv_balance);
        this.tvBalanceTitle = (TextView) inflate.findViewById(C4053R.C4058id.tv_balance_title);
        this.llPersonalPromotionIncome = (LinearLayout) inflate.findViewById(C4053R.C4058id.ll_personal_promotion_income);
        this.tvPersonalPromotionIncome = (TextView) inflate.findViewById(C4053R.C4058id.tv_personal_promotion_income);
        this.tvPersonalPromotionIncomeTitle = (TextView) inflate.findViewById(C4053R.C4058id.tv_personal_promotion_income_title);
        this.llPromotionIncome = (LinearLayout) inflate.findViewById(C4053R.C4058id.ll_promotion_income);
        this.tvPromotionIncome = (TextView) inflate.findViewById(C4053R.C4058id.tv_promotion_income);
        this.tvPromotionIncomeTitle = (TextView) inflate.findViewById(C4053R.C4058id.tv_promotion_income_title);
        this.llOnlyBalance = (LinearLayout) inflate.findViewById(C4053R.C4058id.ll_only_balance);
        this.tvOnlyBalance = (TextView) inflate.findViewById(C4053R.C4058id.tv_only_balance);
        this.linePromotionIncome = inflate.findViewById(C4053R.C4058id.line_promotion_income);
        this.linePersonalPromotionIncome = inflate.findViewById(C4053R.C4058id.line_personal_promotion_income);
        this.rlLayout = (RelativeLayout) inflate.findViewById(C4053R.C4058id.rl_layout);
        this.llBalance.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.widget.WalletView.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (WalletView.this.onMakeMoneyClickListener != null) {
                    WalletView.this.onMakeMoneyClickListener.onBalance();
                }
            }
        });
        this.llPersonalPromotionIncome.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.widget.WalletView.2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (WalletView.this.onMakeMoneyClickListener != null) {
                    WalletView.this.onMakeMoneyClickListener.onUniversalPromotion();
                }
            }
        });
        this.llPromotionIncome.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.widget.WalletView.3
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (WalletView.this.onMakeMoneyClickListener != null) {
                    WalletView.this.onMakeMoneyClickListener.onWallet();
                }
            }
        });
        this.llOnlyBalance.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.widget.WalletView.4
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (WalletView.this.onMakeMoneyClickListener != null) {
                    WalletView.this.onMakeMoneyClickListener.onBalance();
                }
            }
        });
    }

    public void setOnMakeMoneyClickListener(OnWalletListener onWalletListener) {
        this.onMakeMoneyClickListener = onWalletListener;
    }

    public void setBalance(String str) {
        this.tvBalance.setText(str);
    }

    public String getBalance() {
        return this.tvBalance.getText().toString().trim();
    }

    public void showAll() {
        this.rlLayout.setVisibility(0);
        this.llBalance.setVisibility(0);
        this.llPersonalPromotionIncome.setVisibility(0);
        this.llPromotionIncome.setVisibility(0);
        this.llOnlyBalance.setVisibility(8);
        this.linePromotionIncome.setVisibility(0);
        this.linePersonalPromotionIncome.setVisibility(0);
    }

    public void showBalanceAndUniversal() {
        this.rlLayout.setVisibility(0);
        this.llBalance.setVisibility(0);
        this.llPersonalPromotionIncome.setVisibility(0);
        this.llPromotionIncome.setVisibility(8);
        this.llOnlyBalance.setVisibility(8);
        this.linePersonalPromotionIncome.setVisibility(0);
        this.linePromotionIncome.setVisibility(8);
    }

    public void showBalanceAndPromotion() {
        this.rlLayout.setVisibility(0);
        this.llBalance.setVisibility(0);
        this.llPersonalPromotionIncome.setVisibility(8);
        this.llPromotionIncome.setVisibility(0);
        this.llOnlyBalance.setVisibility(8);
        this.linePersonalPromotionIncome.setVisibility(8);
        this.linePromotionIncome.setVisibility(0);
    }

    public void showOnlyBalance() {
        this.rlLayout.setVisibility(0);
        this.llBalance.setVisibility(8);
        this.llPersonalPromotionIncome.setVisibility(8);
        this.llPromotionIncome.setVisibility(8);
        this.llOnlyBalance.setVisibility(0);
        this.linePersonalPromotionIncome.setVisibility(8);
        this.linePromotionIncome.setVisibility(8);
    }

    public void setAllStatus(double d, double d2) {
        showAll();
        setNormalBalance(MoneyUtils.getRealMoneyCent(d));
        setUniversalStatus(d2);
    }

    public void setAllStatus(double d) {
        showAll();
        setPromotionStatus(d);
    }

    public void setBalanceAndUniversalStatus(double d, double d2) {
        showBalanceAndUniversal();
        setNormalBalance(MoneyUtils.getRealMoneyCent(d));
        setUniversalStatus(d2);
    }

    public void setBalanceAndPromotionB(double d) {
        showBalanceAndPromotion();
        setNormalBalance(MoneyUtils.getRealMoneyCent(d));
    }

    public void setBalanceAndPromotionP(double d) {
        showBalanceAndPromotion();
        setPromotionStatus(d);
    }

    public void setOnlyBalance(double d) {
        showOnlyBalance();
        setOnlyBalance(MoneyUtils.getRealMoneyCent(d));
    }

    public void setUniversalStatus(double d) {
        if (d == 0.0d || d == 0.0d) {
            setUniversalNoMoney();
        } else {
            setUniversalMoney(MoneyUtils.getRealMoneyCent(d));
        }
    }

    public void setPromotionStatus(double d) {
        if (d == 0.0d || d == 0.0d) {
            setPromotionNoMoney();
        } else {
            setPromotionMoney(MoneyUtils.getRealMoney(d));
        }
    }

    public void setNormalBalance(String str) {
        this.tvBalance.setText(TextStyleUtils.setMyMoneyStyleText(getContext(), str));
        ((LinearLayout.LayoutParams) this.tvBalanceTitle.getLayoutParams()).setMargins(0, (int) DeviceUtils.dpToPixel(getContext(), 4.0f), 0, 0);
    }

    public void setUniversalMoney(String str) {
        this.tvPersonalPromotionIncome.setText(TextStyleUtils.setMyMoneyStyleText(getContext(), str));
        this.tvPersonalPromotionIncomeTitle.setText("全民推广收益");
        ((LinearLayout.LayoutParams) this.tvPromotionIncomeTitle.getLayoutParams()).setMargins(0, (int) DeviceUtils.dpToPixel(getContext(), 4.0f), 0, 0);
    }

    public void setUniversalNoMoney() {
        this.tvPersonalPromotionIncome.setTextSize(2, 14.0f);
        this.tvPersonalPromotionIncome.setText("全民推广");
        this.tvPersonalPromotionIncomeTitle.setText("拿分红");
        ((LinearLayout.LayoutParams) this.tvPersonalPromotionIncomeTitle.getLayoutParams()).setMargins(0, (int) DeviceUtils.dpToPixel(getContext(), 6.0f), 0, 0);
    }

    public void setPromotionMoney(String str) {
        this.tvPromotionIncome.setText(TextStyleUtils.setMyMoneyStyleText(getContext(), str));
        this.tvPromotionIncomeTitle.setText("代理收益");
        ((LinearLayout.LayoutParams) this.tvPromotionIncomeTitle.getLayoutParams()).setMargins(0, (int) DeviceUtils.dpToPixel(getContext(), 4.0f), 0, 0);
    }

    public void setPromotionNoMoney() {
        this.tvPromotionIncome.setTextSize(2, 14.0f);
        this.tvPromotionIncome.setText("专属代理");
        this.tvPromotionIncomeTitle.setText("赚佣金");
        ((LinearLayout.LayoutParams) this.tvPromotionIncomeTitle.getLayoutParams()).setMargins(0, (int) DeviceUtils.dpToPixel(getContext(), 6.0f), 0, 0);
    }

    public void setOnlyBalance(String str) {
        this.tvOnlyBalance.setText(TextStyleUtils.setMyMoneyStyleText(getContext(), str));
    }

    public void setDrawable(int i, TextView textView) {
        Drawable drawable = ContextCompat.getDrawable(getContext(), i);
        int dpToPixel = (int) DeviceUtils.dpToPixel(getContext(), 16.0f);
        drawable.setBounds(0, 0, dpToPixel, dpToPixel);
        textView.setCompoundDrawables(drawable, null, null, null);
        textView.setCompoundDrawablePadding(2);
    }
}
