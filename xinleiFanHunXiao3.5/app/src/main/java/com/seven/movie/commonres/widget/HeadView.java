package com.seven.movie.commonres.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.utils.data.PromotionConfigHelper;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.pay.bean.rep.AgentConfigp;

/* loaded from: classes10.dex */
public class HeadView extends LinearLayout {
    public static final int STATUS_LOGIN = 1;
    public static final int STATUS_NORMAL = 2;
    public static final int STATUS_PROMOTION = 4;
    public static final int STATUS_VIP = 3;
    private ImageView civUserHeader;
    private ImageView ivVip;
    private LinearLayout llLogin;
    private OnHeadOnClickListener mOnHeadOnClickListener;
    private RelativeLayout rlPromotionLayout;
    private TextView tvIncome;
    private TextView tvInvitation;
    private TextView tvLogin;
    private TextView tvName;
    private TextView tvRegister;
    private TextView tvTotalIncome;
    private TextView tvVipTime;

    /* loaded from: classes.dex */
    public interface OnHeadOnClickListener {
        void onHeadClickListener();

        void onLoginClickListener();
    }

    public void setLoginTextStyle(boolean z) {
    }

    public HeadView(Context context) {
        this(context, null);
    }

    public HeadView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HeadView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }

    public void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(C4053R.C4060layout.widget_personal_head_view, (ViewGroup) null, false);
        inflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        addView(inflate);
        this.civUserHeader = (ImageView) inflate.findViewById(C4053R.C4058id.civ_user_header);
        this.tvName = (TextView) inflate.findViewById(C4053R.C4058id.tv_name);
        this.tvVipTime = (TextView) inflate.findViewById(C4053R.C4058id.tv_vip_time);
        this.llLogin = (LinearLayout) inflate.findViewById(C4053R.C4058id.ll_login);
        this.tvLogin = (TextView) inflate.findViewById(C4053R.C4058id.tv_login);
        this.tvRegister = (TextView) inflate.findViewById(C4053R.C4058id.tv_register);
        this.ivVip = (ImageView) inflate.findViewById(C4053R.C4058id.iv_vip);
        this.rlPromotionLayout = (RelativeLayout) inflate.findViewById(C4053R.C4058id.rl_promotion_layout);
        this.tvIncome = (TextView) inflate.findViewById(C4053R.C4058id.tv_income);
        this.tvTotalIncome = (TextView) inflate.findViewById(C4053R.C4058id.tv_income_name);
        this.tvInvitation = (TextView) inflate.findViewById(C4053R.C4058id.tv_new_invitation);
        setTouristStatus(0, false);
    }

    public void setOnHeadOnClickListener(OnHeadOnClickListener onHeadOnClickListener) {
        this.mOnHeadOnClickListener = onHeadOnClickListener;
    }

    public void setTouristStatus(int i, boolean z) {
        setInvitation();
        showLoginView(true);
        setLoginTextStyle(true);
        this.tvVipTime.setVisibility(8);
        this.ivVip.setVisibility(8);
        initTouristListener();
    }

    public void setTouristVIPStatus(String str) {
        setInvitation();
        showLoginView(true);
        setLoginTextStyle(true);
        this.tvVipTime.setVisibility(0);
        this.tvVipTime.setText(StringUtils.emptyString(str));
        this.ivVip.setVisibility(0);
        this.ivVip.setImageResource(C4053R.mipmap.common_tag_vip);
        initTouristListener();
    }

    public void setTouristSVIPStatus(String str) {
        setTouristVIPStatus(str);
        this.ivVip.setImageResource(C4053R.mipmap.common_tag_svip);
    }

    public void setTouristSSVIPStatus(String str) {
        setTouristVIPStatus(str);
        this.ivVip.setImageResource(C4053R.mipmap.common_tag_ssvip);
    }

    public void initTouristListener() {
        this.tvLogin.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.widget.HeadView.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (HeadView.this.mOnHeadOnClickListener != null) {
                    HeadView.this.mOnHeadOnClickListener.onLoginClickListener();
                }
            }
        });
        this.civUserHeader.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.widget.HeadView.2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (HeadView.this.mOnHeadOnClickListener != null) {
                    HeadView.this.mOnHeadOnClickListener.onHeadClickListener();
                }
            }
        });
        this.tvRegister.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.widget.HeadView.3
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (HeadView.this.mOnHeadOnClickListener != null) {
                    HeadView.this.mOnHeadOnClickListener.onLoginClickListener();
                }
            }
        });
        this.rlPromotionLayout.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.widget.HeadView.4
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.PAY_PROMOTION_MAKE_MONEY);
            }
        });
    }

    public void showLoginView(boolean z) {
        int i = 0;
        this.llLogin.setVisibility(z ? 0 : 8);
        TextView textView = this.tvName;
        if (z) {
            i = 8;
        }
        textView.setVisibility(i);
    }

    public void showPromotionIncome() {
        setInvitation();
        AgentConfigp promotionConfig = PromotionConfigHelper.INSTANCE.getPromotionConfig();
        if (promotionConfig.getOpenAgent()) {
            this.rlPromotionLayout.setVisibility(0);
        } else {
            this.rlPromotionLayout.setVisibility(8);
        }
        String totalIncome = promotionConfig.getTotalIncome();
        if (StringUtils.emptyString(totalIncome).equals("0.00")) {
            this.tvIncome.setText("代理赚钱");
            TextView textView = this.tvTotalIncome;
            textView.setText("返佣" + promotionConfig.getMaxRate());
            return;
        }
        this.tvIncome.setText(totalIncome);
        this.tvTotalIncome.setText("总收益(元)");
    }

    public void setNormalUserStatus(String str, int i, boolean z) {
        setInvitation();
        showLoginView(false);
        this.tvName.setText(StringUtils.emptyString(str));
        setLoginTextStyle(false);
        this.tvVipTime.setVisibility(8);
        this.ivVip.setVisibility(8);
        initHeadListener();
        initNameListener();
    }

    public void setVipStatus(String str, String str2) {
        setInvitation();
        showLoginView(false);
        this.tvName.setText(StringUtils.emptyString(str));
        setLoginTextStyle(false);
        this.tvVipTime.setVisibility(0);
        this.tvVipTime.setText(StringUtils.emptyString(str2));
        this.ivVip.setVisibility(0);
        this.ivVip.setImageResource(C4053R.mipmap.common_tag_vip);
        initHeadListener();
        initNameListener();
    }

    public void setSVipStatus(String str, String str2) {
        setVipStatus(str, str2);
        this.ivVip.setImageResource(C4053R.mipmap.common_tag_svip);
    }

    public void setSSVipStatus(String str, String str2) {
        setVipStatus(str, str2);
        this.ivVip.setImageResource(C4053R.mipmap.common_tag_ssvip);
    }

    public void setPromotionStatus(String str) {
        setInvitation();
        showLoginView(false);
        this.tvName.setText(StringUtils.emptyString(str));
        setLoginTextStyle(false);
        this.tvVipTime.setVisibility(8);
        this.ivVip.setVisibility(0);
        this.ivVip.setImageResource(C4053R.mipmap.common_tag_vip);
        initHeadListener();
        initNameListener();
    }

    public void setShutPromotionStatus(String str) {
        setInvitation();
        showLoginView(false);
        this.tvName.setText(StringUtils.emptyString(str));
        setLoginTextStyle(false);
        this.tvVipTime.setVisibility(8);
        this.ivVip.setVisibility(0);
        this.ivVip.setImageResource(C4053R.mipmap.common_tag_vip);
        initHeadListener();
        initNameListener();
    }

    public void initHeadListener() {
        this.civUserHeader.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.widget.HeadView.5
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (HeadView.this.mOnHeadOnClickListener != null) {
                    HeadView.this.mOnHeadOnClickListener.onHeadClickListener();
                }
            }
        });
    }

    public void initNameListener() {
        this.tvName.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.widget.HeadView.6
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
            }
        });
    }

    public void setHeadUrl(SessionUser sessionUser) {
        if (!TextUtils.isEmpty(sessionUser.getAvatarPath())) {
            new HImageConfig(getContext()).loadImg(this.civUserHeader, StringUtils.emptyString(sessionUser.getAvatarPath()), C4053R.C4057drawable.head_grey_bg, true);
        } else {
            this.civUserHeader.setImageResource(C4053R.mipmap.my_profile_nor);
        }
    }

    public void setInvitation() {
        TextView textView = this.tvInvitation;
        textView.setText("邀请码：" + SessionManager.getDefault().getInvitationCode());
    }
}
