package com.seven.movie.user.mvp.p113ui.fragment;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import butterknife.BindView;
import butterknife.OnClick;
import com.common.use.util.StringUtils;
import com.flyco.roundview.RoundTextView;
import com.jess.arms.base.BaseFragment;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.view.PromotionProgressView;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.contract.PromotionVipContract;
import com.seven.movie.user.mvp.presenter.MypromotionPresenter;
import com.seven.movie.user.mvp.presenter.PromotionVipPresenter;
import com.seven.movie.user.p112di.component.DaggerPromotionVipComponent;

/* renamed from: com.seven.movie.user.mvp.ui.fragment.PromotionVipFragment */
/* loaded from: classes6.dex */
public class PromotionVipFragment extends HLWBaseFragment<PromotionVipPresenter> implements PromotionVipContract.View {
    @BindView(2131427482)
    RoundTextView btnShareVipCopy;
    private boolean isActivity;
    @BindView(2131427776)
    TextView ivCopyLink;
    @BindView(2131427853)
    TextView ivScanCode;
    @BindView(2131427869)
    ImageView ivShareVipQrcode;
    private PopupWindowService mPopupWindowService;
    @BindView(2131428208)
    PromotionProgressView progressView;
    @BindView(2131428585)
    TextView tvDesc4;
    @BindView(2131428586)
    TextView tvDesc5;
    @BindView(2131428617)
    TextView tvGiveDays;
    @BindView(2131428766)
    TextView tvShareVipCode;
    @BindView(2131428767)
    TextView tvShareVipDesc;
    @BindView(2131428768)
    TextView tvShareVipDesc1;
    @BindView(2131428769)
    TextView tvShareVipDesc2;
    @BindView(2131428795)
    TextView tvTodayInvitation;
    private Handler mHandler = new Handler();
    Runnable mRunnable = new Runnable() { // from class: com.seven.movie.user.mvp.ui.fragment.PromotionVipFragment.1
        @Override // java.lang.Runnable
        public void run() {
            ((HLWBaseFragment) PromotionVipFragment.this).contentLayout.setVisibility(0);
            ((PromotionVipPresenter) ((BaseFragment) PromotionVipFragment.this).mPresenter).init(PromotionVipFragment.this.getArguments());
        }
    };

    @Override // com.seven.movie.common.base.HLWBaseFragment
    public boolean asActivity() {
        return true;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean hasCreateAnim() {
        return true;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    @Override // com.seven.movie.user.mvp.contract.PromotionVipContract.View
    public void showGetInvitationInfo(SpannableString spannableString, SpannableString spannableString2) {
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerPromotionVipComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
        if (getArguments() != null && getArguments().containsKey(ApiConstant.IS_ACTIVITY)) {
            this.isActivity = getArguments().getBoolean(ApiConstant.IS_ACTIVITY);
        }
        if (this.isActivity) {
            this.mTitleBarView.hasBackAndTitleAndRTxt("推广送VIP", "我的推广");
        } else {
            this.mTitleBarView.hasTitleAndRTxt("推广送VIP", "我的推广");
        }
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void onRightTitleClick() {
        super.onRightTitleClick();
        MypromotionPresenter.startActivity(getActivity());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void onLeftTitleClick() {
        if (this.isActivity) {
            getActivity().finish();
        } else {
            super.onLeftTitleClick();
        }
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C5753R.C5760layout.activity_promotion_vip, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        LinearLayout linearLayout = (LinearLayout) findViewById(C5753R.C5758id.layout_vip_live);
        linearLayout.setVisibility(8);
        if (ChannelInfoMgr.getChannelInfo().getIsLiveToll() == 1) {
            linearLayout.setVisibility(0);
        }
        showFreeVipView();
    }

    private void showFreeVipView() {
        SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
        if (sessionUser.getPromoteNum3() > 0) {
            this.progressView.setVisibility(0);
            this.progressView.init();
        } else {
            this.progressView.setVisibility(8);
        }
        int promoteNum1 = (sessionUser.getPromoteNum1() * sessionUser.getPromoteNum2()) + sessionUser.getPromoteNum3();
        String format = String.format(getActivity().getString(C5753R.string.promotion_vip_days), Integer.valueOf(sessionUser.getPromoteNum1()));
        String format2 = String.format(getActivity().getString(C5753R.string.promotion_vip_more_days), Integer.valueOf(sessionUser.getPromoteNum2()), Integer.valueOf(promoteNum1));
        this.tvGiveDays.setText(format);
        if (sessionUser.getPromoteNum3() > 0) {
            this.tvDesc4.setText(format2);
            this.tvDesc5.setVisibility(0);
        } else {
            this.tvDesc4.setText("4.无限叠加赠送VIP天数，邀请越多送越多");
            this.tvDesc5.setVisibility(8);
        }
        SpannableString spannableString = new SpannableString("今日推广成功人数：" + sessionUser.getCarryOutPromoteNum() + " 人");
        spannableString.setSpan(new AbsoluteSizeSpan(20, true), 9, Integer.toString(sessionUser.getCarryOutPromoteNum()).length() + 9, 18);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(getActivity(), C5753R.C5756color.text_red)), 9, Integer.toString(sessionUser.getCarryOutPromoteNum()).length() + 9, 33);
        this.tvTodayInvitation.setText(spannableString);
    }

    @Override // com.seven.movie.user.mvp.contract.PromotionVipContract.View
    public void showQrCode(Bitmap bitmap) {
        if (bitmap != null) {
            this.ivShareVipQrcode.setImageBitmap(bitmap);
        }
    }

    @Override // com.seven.movie.user.mvp.contract.PromotionVipContract.View
    public void showInvitationCode(String str) {
        if (!StringUtils.isEmpty(str)) {
            this.tvShareVipCode.setText(str);
        }
    }

    @Override // com.seven.movie.user.mvp.contract.PromotionVipContract.View
    public void showVipInvitationInterest(int i, String str, int i2) {
        if (i != 0) {
            this.tvShareVipDesc1.setText("");
            this.tvShareVipDesc1.append("使用我的邀请码注册送");
            this.tvShareVipDesc1.append(TextStyleUtils.specifyColorStyle(getActivity(), String.valueOf(i), C5753R.C5756color.text_title));
            this.tvShareVipDesc1.append("天VIP");
        } else {
            this.tvShareVipDesc1.setVisibility(8);
        }
        if (i2 != 0) {
            this.tvShareVipDesc2.setText("");
            this.tvShareVipDesc2.append(TextStyleUtils.specifyColorStyle(getActivity(), str, C5753R.C5756color.text_title));
            this.tvShareVipDesc2.append("前注册再送");
            this.tvShareVipDesc2.append(TextStyleUtils.specifyColorStyle(getActivity(), String.valueOf(i2), C5753R.C5756color.text_title));
            this.tvShareVipDesc2.append("天VIP");
            return;
        }
        this.tvShareVipDesc2.setVisibility(8);
    }

    @Override // com.seven.movie.user.mvp.contract.PromotionVipContract.View
    public void showNormalInvitationInterest(int i) {
        this.tvShareVipDesc1.setText("注册时填写我的邀请码");
        this.tvShareVipDesc2.setText("");
        this.tvShareVipDesc2.append("送");
        this.tvShareVipDesc2.append(TextStyleUtils.specifyColorStyle(getActivity(), String.valueOf(i), C5753R.C5756color.text_title));
        this.tvShareVipDesc2.append("天VIP");
    }

    @Override // com.seven.movie.user.mvp.contract.PromotionVipContract.View
    public void showNoInvitationInterest(String str) {
        this.tvShareVipDesc1.setText("官网地址：");
        this.tvShareVipDesc2.setText(str);
    }

    @Override // com.seven.movie.user.mvp.contract.PromotionVipContract.View
    public void showShareInterest(String str) {
        this.tvShareVipDesc.setText(str);
    }

    @OnClick({2131427482, 2131427776, 2131427853})
    public void onViewClicked(View view) {
        int id = view.getId();
        if (id == C5753R.C5758id.btn_share_vip_copy) {
            ((PromotionVipPresenter) this.mPresenter).copyInvitationCode();
        } else if (id == C5753R.C5758id.iv_copy_link) {
            ((PromotionVipPresenter) this.mPresenter).copyShareAdr();
        } else if (id == C5753R.C5758id.iv_scan_code) {
            ((PromotionVipPresenter) this.mPresenter).saveQrcode();
        }
    }

    @Override // com.seven.movie.user.mvp.contract.PromotionVipContract.View
    public void showLoadingDialog() {
        this.mPopupWindowService.showLoading(getActivity());
    }

    @Override // com.seven.movie.user.mvp.contract.PromotionVipContract.View
    public void hiddenDialog() {
        this.mPopupWindowService.hiddenLoading();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void showErrorView() {
        super.showErrorView();
        this.contentLayout.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void onLoadRetry() {
        super.onLoadRetry();
        showLoadingView();
        this.mHandler.postDelayed(this.mRunnable, 1000L);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        Runnable runnable;
        super.onDestroy();
        Handler handler = this.mHandler;
        if (handler != null && (runnable = this.mRunnable) != null) {
            handler.removeCallbacks(runnable);
        }
    }
}
