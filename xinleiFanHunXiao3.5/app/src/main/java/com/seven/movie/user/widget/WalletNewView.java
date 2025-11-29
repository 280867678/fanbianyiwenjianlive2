package com.seven.movie.user.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.user.C5753R;

/* loaded from: classes6.dex */
public class WalletNewView extends LinearLayout {
    public static final String EYE_KEY = "eye_key";
    private double balance;
    private boolean isCheck;
    ImageView ivEyes;
    OnRechargeListener onRechargeListener;
    RelativeLayout rlBalance;
    RelativeLayout rlEyes;
    RelativeLayout rlNewQuota;
    RelativeLayout rlNewRecharge;
    RelativeLayout rlNewVip;
    RelativeLayout rlNewWithdraw;
    RelativeLayout rlShare;
    TextView tvNewBalance;
    TextView tvShareName;

    /* loaded from: classes.dex */
    public interface OnRechargeListener {
        void onQuota();

        void onVip();

        void onWallet();

        void onWithdraw();
    }

    public WalletNewView(@NonNull Context context) {
        this(context, null);
    }

    public WalletNewView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public WalletNewView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }

    public void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(C5753R.C5760layout.view_wallet_new, (ViewGroup) null, false);
        inflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        addView(inflate);
        this.tvNewBalance = (TextView) inflate.findViewById(C5753R.C5758id.tv_new_balance);
        this.ivEyes = (ImageView) inflate.findViewById(C5753R.C5758id.iv_eyes);
        this.rlEyes = (RelativeLayout) inflate.findViewById(C5753R.C5758id.rl_eyes);
        this.rlNewRecharge = (RelativeLayout) inflate.findViewById(C5753R.C5758id.rl_new_recharge);
        this.rlNewWithdraw = (RelativeLayout) inflate.findViewById(C5753R.C5758id.rl_new_withdraw);
        this.rlNewQuota = (RelativeLayout) inflate.findViewById(C5753R.C5758id.rl_new_quota);
        this.rlNewVip = (RelativeLayout) inflate.findViewById(C5753R.C5758id.rl_new_vip);
        this.rlBalance = (RelativeLayout) inflate.findViewById(C5753R.C5758id.rl_balance);
        this.rlShare = (RelativeLayout) inflate.findViewById(C5753R.C5758id.rl_share);
        this.tvShareName = (TextView) inflate.findViewById(C5753R.C5758id.tv_share_name);
        this.isCheck = SessionManager.getDefault().getCommonBoolCache(EYE_KEY, true);
        this.ivEyes.setImageResource(this.isCheck ? C5753R.mipmap.my_money_num_display : C5753R.mipmap.my_money_num_hide);
        this.tvNewBalance.setText(this.isCheck ? MoneyUtils.getRealMoneyCent(this.balance) : "****");
        initOnClick();
    }

    public void initOnClick() {
        this.rlNewVip.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.user.widget.WalletNewView.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                OnRechargeListener onRechargeListener = WalletNewView.this.onRechargeListener;
                if (onRechargeListener != null) {
                    onRechargeListener.onVip();
                }
            }
        });
        this.rlNewRecharge.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.user.widget.WalletNewView.2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                OnRechargeListener onRechargeListener = WalletNewView.this.onRechargeListener;
                if (onRechargeListener != null) {
                    onRechargeListener.onWallet();
                }
            }
        });
        this.rlNewWithdraw.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.user.widget.WalletNewView.3
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                OnRechargeListener onRechargeListener = WalletNewView.this.onRechargeListener;
                if (onRechargeListener != null) {
                    onRechargeListener.onWithdraw();
                }
            }
        });
        this.rlNewQuota.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.user.widget.WalletNewView.4
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                OnRechargeListener onRechargeListener = WalletNewView.this.onRechargeListener;
                if (onRechargeListener != null) {
                    onRechargeListener.onQuota();
                }
            }
        });
        this.rlEyes.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.user.widget.WalletNewView.5
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                WalletNewView walletNewView = WalletNewView.this;
                walletNewView.isCheck = !walletNewView.isCheck;
                SessionManager.getDefault().putCommonCache(WalletNewView.EYE_KEY, WalletNewView.this.isCheck);
                WalletNewView walletNewView2 = WalletNewView.this;
                walletNewView2.ivEyes.setImageResource(walletNewView2.isCheck ? C5753R.mipmap.my_money_num_display : C5753R.mipmap.my_money_num_hide);
                WalletNewView walletNewView3 = WalletNewView.this;
                walletNewView3.tvNewBalance.setText(walletNewView3.isCheck ? MoneyUtils.getRealMoneyCent(WalletNewView.this.balance) : "****");
            }
        });
        this.rlBalance.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.user.widget.WalletNewView.6
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                StartActivityUtils.accountDetail();
            }
        });
        this.rlShare.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.user.widget.WalletNewView.7
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                StartActivityUtils.userPromotion();
            }
        });
    }

    public void initSharePromotion(SessionUser sessionUser) {
        TextView textView = this.tvShareName;
        textView.setText("推广1人送" + sessionUser.getPromoteNum1() + "天VIP");
    }

    public void setBalance(double d) {
        this.balance = d;
        this.tvNewBalance.setText(MoneyUtils.getRealMoneyCent(d));
        this.tvNewBalance.setText(this.isCheck ? MoneyUtils.getRealMoneyCent(d) : "****");
    }

    public void setOnRechargeListener(OnRechargeListener onRechargeListener) {
        this.onRechargeListener = onRechargeListener;
    }
}
