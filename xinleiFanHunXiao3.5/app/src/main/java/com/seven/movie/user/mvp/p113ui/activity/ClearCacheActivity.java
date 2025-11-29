package com.seven.movie.user.mvp.p113ui.activity;

import android.app.Activity;
import android.app.ProgressDialog;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import butterknife.BindView;
import butterknife.OnClick;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.StringUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.jess.arms.utils.CacheUtils;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.hview.PosterRecyclerViewScrollListener;
import com.seven.movie.common.utils.EditUitls;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commondata.redpoint.BadgeManager;
import com.seven.movie.commonres.utils.VideoBuyTipsManager;
import com.seven.movie.commonres.value.Values;
import com.seven.movie.commonres.widget.SwitchButton;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Singleton;
import com.seven.movie.commonservice.api.ClientIdentity;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.hotfix.service.HotfixBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.contract.ClearCacheContract;
import com.seven.movie.user.mvp.presenter.ClearCachePresenter;
import com.seven.movie.user.mvp.presenter.SetIconPresenter;
import com.seven.movie.user.p112di.component.DaggerClearCacheComponent;
import com.seven.movie.user.p112di.module.ClearCacheModule;

@Route(path = RouterHub.UserComponent.USER_SETTING)
/* renamed from: com.seven.movie.user.mvp.ui.activity.ClearCacheActivity */
/* loaded from: classes6.dex */
public class ClearCacheActivity extends HLWBaseActivity<ClearCachePresenter> implements ClearCacheContract.View {
    private boolean isForceUpdate;
    @BindView(2131427967)
    LinearLayout llIdentifyCardLogin;
    @BindView(2131427983)
    LinearLayout llLine;
    @BindView(2131427986)
    LinearLayout llLoutMobile;
    @BindView(2131428022)
    LinearLayout llQuality;
    @BindView(2131428025)
    LinearLayout llResetIdentifyCard;
    @BindView(2131427985)
    LinearLayout mLlLoginInfo;
    @BindView(2131428080)
    LinearLayout mLlWifiCover;
    private SessionUser mSessionUser;
    @BindView(2131428776)
    TextView mTvSubmit;
    @BindView(2131428904)
    View mVRedPoint;
    @BindView(2131428357)
    SwitchButton sbIdentifyCardLogin;
    @BindView(2131428361)
    SwitchButton sbUserAutoClear;
    @BindView(2131428362)
    SwitchButton sbUserBuy;
    @BindView(2131428364)
    SwitchButton sbWifi;
    @BindView(2131428365)
    SwitchButton sbYellowState;
    @BindView(2131428628)
    TextView tvInvitationCode;
    @BindView(2131428652)
    TextView tvLine;
    @BindView(2131428737)
    TextView tvQuality;
    @BindView(2131428750)
    TextView tvResolution;
    @BindView(2131428813)
    TextView tvUserBuy;
    @BindView(2131428829)
    TextView tvUserId;
    @BindView(2131428836)
    TextView tvUserMobile;
    @BindView(2131428852)
    TextView tvUserSettingCache;
    @BindView(2131428865)
    TextView tvUserVersion;

    @Override // com.seven.movie.user.mvp.contract.ClearCacheContract.View
    public Activity getActivity() {
        return this;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerClearCacheComponent.builder().appComponent(appComponent).clearCacheModule(new ClearCacheModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5753R.C5760layout.activity_clear_cache;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle(ArmsUtils.getString(getBaseContext(), C5753R.string.user_setting));
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        initLoading();
        initClearCheck();
        int i = 0;
        this.mLlWifiCover.setVisibility(Values.getInstance().isShowWifiCoverPreview() ? 0 : 8);
        this.mSessionUser = SessionManager.getDefault().getSessionUser();
        this.tvUserVersion.setText(showAppVersionName());
        this.tvInvitationCode.setText(StringUtils.emptyString(this.mSessionUser.getInvitationCode()));
        LinearLayout linearLayout = this.llIdentifyCardLogin;
        if (!SessionManager.getDefault().getSessionUser().isGlobalCanIdentifyCard()) {
            i = 8;
        }
        linearLayout.setVisibility(i);
    }

    private String showAppVersionName() {
        String packageId = ClientIdentity.getDefault().getPackageId();
        String versioinId = ClientIdentity.getDefault().getVersioinId();
        int checkUpdatePatch = ((HotfixBizService) ARouterUtils.convertServiceForUri(RouterHub.HotfixComponent.BIZ_SERVICE)).checkUpdatePatch();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(packageId);
        stringBuffer.append("_");
        stringBuffer.append(versioinId);
        if (checkUpdatePatch > 0) {
            stringBuffer.append("(");
            stringBuffer.append(checkUpdatePatch);
            stringBuffer.append(")");
        }
        return stringBuffer.toString();
    }

    @Override // com.seven.movie.user.mvp.contract.ClearCacheContract.View
    public void initSettingRed() {
        showRedPoint(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(203).getCount() > 0);
    }

    @Override // com.seven.movie.user.mvp.contract.ClearCacheContract.View
    public void setUserBuyTips(boolean z) {
        this.sbUserBuy.setChecked(!z);
    }

    @Override // com.seven.movie.user.mvp.contract.ClearCacheContract.View
    public void setUserBuyTipsClick() {
        SwitchButton switchButton = this.sbUserBuy;
        switchButton.setChecked(!switchButton.isChecked());
    }

    @OnClick({2131428852, 2131428776, 2131428361, 2131428073, 2131428030, 2131428003, 2131428813, 2131428623, 2131428886, 2131428076, 2131428022, 2131427983, 2131427986, 2131428025})
    public void onClick(View view) {
        int id = view.getId();
        if (id == C5753R.C5758id.tv_user_setting_cache) {
            setDialog();
        } else if (id == C5753R.C5758id.tv_submit) {
            ((ClearCachePresenter) this.mPresenter).logout();
        } else if (id == C5753R.C5758id.ll_user_version) {
            ((ClearCachePresenter) this.mPresenter).getBrandInfo();
        } else if (id == C5753R.C5758id.ll_set_icon) {
            SetIconPresenter.startActivity(this);
        } else if (id == C5753R.C5758id.ll_personal_info) {
            if (StartActivityUtils.isLogin()) {
                StartActivityUtils.accountManager();
            }
        } else if (id == C5753R.C5758id.tv_user_buy) {
            if (this.sbUserBuy.isChecked()) {
                ((ClearCachePresenter) this.mPresenter).showBuyVideoTips();
                return;
            }
            SwitchButton switchButton = this.sbUserBuy;
            switchButton.setChecked(!switchButton.isChecked());
        } else if (id == C5753R.C5758id.tv_identify_card_login) {
            ((ClearCachePresenter) this.mPresenter).identifyCardSwitch(!this.sbIdentifyCardLogin.isChecked());
        } else if (id == C5753R.C5758id.tv_yellow_state) {
            ((ClearCachePresenter) this.mPresenter).yellowStateSwith(!this.sbYellowState.isChecked());
        } else if (id == C5753R.C5758id.ll_video_resolution) {
            ((ClearCachePresenter) this.mPresenter).showResolutionView();
        } else if (id == C5753R.C5758id.ll_quality) {
            ((ClearCachePresenter) this.mPresenter).showQualityDialog();
        } else if (id == C5753R.C5758id.ll_line) {
            ((ClearCachePresenter) this.mPresenter).showLineDialog();
        } else if (id == C5753R.C5758id.ll_logout_mobile) {
            ((ClearCachePresenter) this.mPresenter).showIdentifyCardDialog(9);
        } else if (id == C5753R.C5758id.ll_reset_identify_card && StartActivityUtils.isLogin()) {
            ((ClearCachePresenter) this.mPresenter).showIdentifyCardDialog(8);
        }
    }

    public void setDialog() {
        final ProgressDialog progressDialog = new ProgressDialog(this, 3);
        progressDialog.setMessage("正在清除中...");
        progressDialog.setCancelable(false);
        progressDialog.show();
        new Handler().postDelayed(new Runnable() { // from class: com.seven.movie.user.mvp.ui.activity.-$$Lambda$ClearCacheActivity$fGoedU9nlrgk_Os1VIZR1QZ5rHM
            @Override // java.lang.Runnable
            public final void run() {
                ClearCacheActivity.this.lambda$setDialog$0$ClearCacheActivity(progressDialog);
            }
        }, 2000L);
    }

    public /* synthetic */ void lambda$setDialog$0$ClearCacheActivity(ProgressDialog progressDialog) {
        CacheUtils.clearImageCache(this);
        SessionManager.getDefault().clearApiCache();
        this.tvUserSettingCache.setText("0M");
        progressDialog.dismiss();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void onLeftTitleClick() {
        if ((!((ClearCachePresenter) this.mPresenter).isSbYellowSwithDefualt() || !this.sbYellowState.isChecked()) && (((ClearCachePresenter) this.mPresenter).isSbYellowSwithDefualt() || this.sbYellowState.isChecked())) {
            ((ClearCachePresenter) this.mPresenter).reEnterApp(5);
        } else {
            finish();
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void showLoadingView() {
        this.mLoadingDialog.showDialog();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void hiddenLoading() {
        this.mLoadingDialog.hiddenDialog();
    }

    @Override // com.seven.movie.user.mvp.contract.ClearCacheContract.View
    public void setForceUpdate(boolean z) {
        this.isForceUpdate = z;
    }

    @Override // com.seven.movie.user.mvp.contract.ClearCacheContract.View
    public void closeApp() {
        AppManager.getAppManager().appExit();
    }

    @Override // com.seven.movie.user.mvp.contract.ClearCacheContract.View
    public void showSubmitBtn(boolean z) {
        int i = 0;
        this.mTvSubmit.setVisibility(z ? 0 : 8);
        this.mLlLoginInfo.setVisibility(z ? 0 : 8);
        LinearLayout linearLayout = this.llLoutMobile;
        if (!z) {
            i = 8;
        }
        linearLayout.setVisibility(i);
        if (z) {
            TextView textView = this.tvUserId;
            textView.setText(this.mSessionUser.getUserId() + "");
            this.tvUserMobile.setText(EditUitls.phoneNumber(this.mSessionUser.getCellphone(), this.mSessionUser.getCountryCode()));
        }
    }

    @Override // com.seven.movie.user.mvp.contract.ClearCacheContract.View
    public void setUserAutoClear(boolean z) {
        this.sbUserAutoClear.setChecked(z);
    }

    @Override // com.seven.movie.user.mvp.contract.ClearCacheContract.View
    public void setUserSettingCacheText(String str) {
        this.tvUserSettingCache.setText(str);
    }

    @Override // com.seven.movie.user.mvp.contract.ClearCacheContract.View
    public void showRedPoint(boolean z) {
        this.mVRedPoint.setVisibility(z ? 0 : 8);
    }

    @Override // com.seven.movie.user.mvp.contract.ClearCacheContract.View
    public void setWifiWatch(boolean z) {
        this.sbWifi.setChecked(z);
    }

    @Override // com.seven.movie.user.mvp.contract.ClearCacheContract.View
    public void setIdentifySwitch(boolean z) {
        this.sbIdentifyCardLogin.setChecked(z);
    }

    @Override // com.seven.movie.user.mvp.contract.ClearCacheContract.View
    public void setYellowStateSwitch(boolean z) {
        this.sbYellowState.setChecked(z);
    }

    @Override // com.seven.movie.user.mvp.contract.ClearCacheContract.View
    public void setResolutionText(String str) {
        this.tvResolution.setText(str);
    }

    @Override // com.seven.movie.user.mvp.contract.ClearCacheContract.View
    public void setLineText(String str) {
        this.tvLine.setText(str);
    }

    @Override // com.seven.movie.user.mvp.contract.ClearCacheContract.View
    public void setQualityText(String str) {
        this.tvQuality.setText(str);
    }

    public void initClearCheck() {
        this.sbUserAutoClear.setOnCheckedChangeListener(new SwitchButton.OnCheckedChangeListener() { // from class: com.seven.movie.user.mvp.ui.activity.ClearCacheActivity.1
            @Override // com.seven.movie.commonres.widget.SwitchButton.OnCheckedChangeListener
            public void onCheckedChanged(SwitchButton switchButton, boolean z) {
                SessionManager.getDefault().setClearCache(ClearCacheActivity.this.sbUserAutoClear.isChecked());
            }
        });
        this.sbUserBuy.setOnCheckedChangeListener(new SwitchButton.OnCheckedChangeListener() { // from class: com.seven.movie.user.mvp.ui.activity.ClearCacheActivity.2
            @Override // com.seven.movie.commonres.widget.SwitchButton.OnCheckedChangeListener
            public void onCheckedChanged(SwitchButton switchButton, boolean z) {
                VideoBuyTipsManager.INSTANCE.setVideoBuyTips(!ClearCacheActivity.this.sbUserBuy.isChecked());
            }
        });
        this.sbWifi.setOnCheckedChangeListener(new SwitchButton.OnCheckedChangeListener() { // from class: com.seven.movie.user.mvp.ui.activity.ClearCacheActivity.3
            @Override // com.seven.movie.commonres.widget.SwitchButton.OnCheckedChangeListener
            public void onCheckedChanged(SwitchButton switchButton, boolean z) {
                if (z) {
                    PosterRecyclerViewScrollListener.getInstance().enableWifiPlay();
                } else {
                    PosterRecyclerViewScrollListener.getInstance().disableWifiPlay();
                }
            }
        });
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        if (this.isForceUpdate) {
            return false;
        }
        onLeftTitleClick();
        return false;
    }
}
