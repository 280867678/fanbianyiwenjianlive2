package com.slzhibo.library.ui.activity.home;

import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.LiveHelperAppConfigEntity;
import com.slzhibo.library.model.LiveHelperAppConfigEntity.ChannelConfigEntity;
import com.slzhibo.library.ui.presenter.AnchorAuthResultPresenter;
import com.slzhibo.library.ui.view.dialog.CommonRuleTipsDialog;
import com.slzhibo.library.ui.view.iview.IAnchorAuthResultView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class AnchorAuthResultActivity extends BaseActivity<AnchorAuthResultPresenter> implements IAnchorAuthResultView {
    private final int TYPE_POTATO_INDEX = 2;
    private final int TYPE_QQ_INDEX = 0;
    private final int TYPE_WECHAT_INDEX = 1;
    private String androidPackageName;
    private List<ChannelConfigEntity> configChannelEntityList;
    private ImageView ivAuthLogo;
    private ImageView ivContactLogo;
    private ImageView ivContactLogo2;
    private ImageView ivContactLogo3;
    private LinearLayout llContactBg;
    private LinearLayout llContactItemBg1;
    private LinearLayout llContactItemBg2;
    private LinearLayout llContactItemBg3;
    private String startLiveAppDownloadUrl;
    private TextView tvContactTitle;
    private TextView tvContactTitle2;
    private TextView tvContactTitle3;
    private TextView tvDownloadTips;
    private TextView tvReAuth;
    private TextView tvResultInfo;
    private TextView tvResultTips;
    private TextView tvStartLive;
    private int type;

    public void onCustomerServiceFail() {
    }

    public void onResultError(int i) {
    }

    protected AnchorAuthResultPresenter createPresenter() {
        return new AnchorAuthResultPresenter(this.mContext, this);
    }

    protected int getLayoutId() {
        return R.layout.fq_activity_identy_result;
    }

    public void initView(Bundle bundle) {
        setActivityTitle(R.string.fq_anchor_identy);
        this.ivAuthLogo = (ImageView) findViewById(R.id.iv_auth_logo);
        this.tvResultInfo = (TextView) findViewById(R.id.tv_result_info);
        this.tvResultTips = (TextView) findViewById(R.id.tv_fail_info);
        this.tvStartLive = (TextView) findViewById(R.id.tv_start_live);
        this.tvReAuth = (TextView) findViewById(R.id.tv_re_auth);
        this.llContactBg = (LinearLayout) findViewById(R.id.ll_contact_bg);
        this.tvDownloadTips = (TextView) findViewById(R.id.tv_download_tips);
        this.llContactItemBg1 = (LinearLayout) findViewById(R.id.ll_contact_item_bg_1);
        this.ivContactLogo = (ImageView) findViewById(R.id.iv_contact_logo);
        this.tvContactTitle = (TextView) findViewById(R.id.tv_contact_title);
        this.llContactItemBg2 = (LinearLayout) findViewById(R.id.ll_contact_item_bg_2);
        this.ivContactLogo2 = (ImageView) findViewById(R.id.iv_contact_logo_2);
        this.tvContactTitle2 = (TextView) findViewById(R.id.tv_contact_title_2);
        this.llContactItemBg3 = (LinearLayout) findViewById(R.id.ll_contact_item_bg_3);
        this.ivContactLogo3 = (ImageView) findViewById(R.id.iv_contact_logo_3);
        this.tvContactTitle3 = (TextView) findViewById(R.id.tv_contact_title_3);
        this.type = getIntent().getIntExtra(ConstantUtils.AUTH_TYPE, 0);
        showCheckResult();
        if (this.type == null) {
            ((AnchorAuthResultPresenter) this.mPresenter).onAnchorAuth();
        }
        if (this.type != 1) {
            ((AnchorAuthResultPresenter) this.mPresenter).onCustomerService();
            CommonRuleTipsDialog.newInstance(ConstantUtils.APP_PARAM_AUTH_PROMPT, getString(R.string.fq_contact_warm_tips), true, 0.32d).show(getSupportFragmentManager());
        }
        this.tvStartLive.setOnClickListener(new -$$Lambda$AnchorAuthResultActivity$1eHpTgxrxE7M3NKGV5QBYfgygao());
        this.tvReAuth.setOnClickListener(new -$$Lambda$AnchorAuthResultActivity$EKrVaR9UAhZ-2IGSzsVpkfgTf8g());
        this.llContactItemBg1.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                AnchorAuthResultActivity.this.toJumpContactUrl(0);
            }
        });
        this.llContactItemBg2.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                AnchorAuthResultActivity.this.toJumpContactUrl(1);
            }
        });
        this.llContactItemBg3.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                AnchorAuthResultActivity.this.toJumpContactUrl(2);
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$AnchorAuthResultActivity(View view) {
        AppUtils.toLiveHelperApp(this.mContext, this.androidPackageName, this.startLiveAppDownloadUrl, getSupportFragmentManager());
    }

    public /* synthetic */ void lambda$initView$1$AnchorAuthResultActivity(View view) {
        startActivity(AnchorAuthActivity.class);
        finish();
    }

    private void showCheckResult() {
        int i = this.type;
        int i2 = 4;
        if (i == -1) {
            this.ivAuthLogo.setImageResource(R.drawable.fq_identy_failure);
            this.tvResultInfo.setText(R.string.fq_complete_identy);
            this.tvResultTips.setVisibility(0);
            this.tvResultTips.setText(R.string.fq_identity_information_does_not_match);
            this.tvReAuth.setVisibility(0);
            this.llContactBg.setVisibility(0);
            this.tvStartLive.setVisibility(4);
            this.tvDownloadTips.setVisibility(4);
        } else if (i == 0) {
            this.ivAuthLogo.setImageResource(R.drawable.fq_anchor_identy);
            this.tvResultInfo.setText(R.string.fq_complete_identy);
            this.tvResultTips.setVisibility(0);
            this.tvResultTips.setText(R.string.fq_wait_identy);
            this.tvReAuth.setVisibility(4);
            this.llContactBg.setVisibility(0);
            this.tvStartLive.setVisibility(4);
            this.tvDownloadTips.setVisibility(4);
        } else if (i == 1) {
            this.ivAuthLogo.setImageResource(R.drawable.fq_identy_succ);
            this.tvResultInfo.setText(R.string.fq_already_identy);
            this.tvResultTips.setVisibility(0);
            this.tvResultTips.setText(R.string.fq_anchor_auth_success_tips);
            this.tvReAuth.setVisibility(4);
            this.llContactBg.setVisibility(4);
            this.tvStartLive.setVisibility(0);
            TextView textView = this.tvDownloadTips;
            if (AppUtils.isEnableLiveHelperJump()) {
                i2 = 0;
            }
            textView.setVisibility(i2);
        }
    }

    public void onAnchorAuthSuccess(AnchorEntity anchorEntity) {
        this.type = anchorEntity.isChecked;
        showCheckResult();
        anchorEntity = this.type;
        if (anchorEntity == 1) {
            return;
        }
        if (anchorEntity != -1) {
            starTimer();
        }
    }

    private void starTimer() {
        Observable.timer(5, TimeUnit.SECONDS).compose(bindToLifecycle()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Long>() {
            public void onComplete() {
            }

            public void onError(@NonNull Throwable th) {
            }

            public void onSubscribe(@NonNull Disposable disposable) {
            }

            public void onNext(@NonNull Long l) {
                ((AnchorAuthResultPresenter) AnchorAuthResultActivity.this.mPresenter).onAnchorAuth();
            }
        });
    }

    public void onLiveListFail() {
        starTimer();
    }

    public void onCustomerServiceSuccess(LiveHelperAppConfigEntity liveHelperAppConfigEntity) {
        if (liveHelperAppConfigEntity == null) {
            this.llContactBg.setVisibility(4);
            return;
        }
        this.startLiveAppDownloadUrl = liveHelperAppConfigEntity.startLiveAppDownloadUrl;
        this.androidPackageName = liveHelperAppConfigEntity.androidPackageName;
        this.configChannelEntityList = liveHelperAppConfigEntity.customerChannelConfigs;
        liveHelperAppConfigEntity = this.configChannelEntityList;
        if (liveHelperAppConfigEntity != null) {
            if (liveHelperAppConfigEntity.isEmpty() == null) {
                this.llContactBg.setVisibility(0);
                if (this.configChannelEntityList.size() >= 3) {
                    this.llContactItemBg1.setVisibility(0);
                    this.tvContactTitle.setText(getChannelName(0));
                    this.ivContactLogo.setImageResource(getLogoResId(0));
                    this.llContactItemBg2.setVisibility(0);
                    this.tvContactTitle2.setText(getChannelName(1));
                    this.ivContactLogo2.setImageResource(getLogoResId(1));
                    this.llContactItemBg3.setVisibility(0);
                    this.tvContactTitle3.setText(getChannelName(2));
                    this.ivContactLogo3.setImageResource(getLogoResId(2));
                    return;
                } else if (this.configChannelEntityList.size() >= 2) {
                    this.llContactItemBg1.setVisibility(0);
                    this.tvContactTitle.setText(getChannelName(0));
                    this.ivContactLogo.setImageResource(getLogoResId(0));
                    this.llContactItemBg2.setVisibility(0);
                    this.tvContactTitle2.setText(getChannelName(1));
                    this.ivContactLogo2.setImageResource(getLogoResId(1));
                    this.llContactItemBg3.setVisibility(8);
                    return;
                } else {
                    this.llContactItemBg1.setVisibility(0);
                    this.tvContactTitle.setText(getChannelName(0));
                    this.ivContactLogo.setImageResource(getLogoResId(0));
                    this.llContactItemBg2.setVisibility(8);
                    this.llContactItemBg3.setVisibility(8);
                    return;
                }
            }
        }
        this.llContactBg.setVisibility(4);
    }

    private ChannelConfigEntity getChannelConfigEntity(int i) {
        List list = this.configChannelEntityList;
        if (list != null) {
            if (!list.isEmpty()) {
                return (ChannelConfigEntity) this.configChannelEntityList.get(i);
            }
        }
        return 0;
    }

    private String getChannelName(int i) {
        i = getChannelConfigEntity(i);
        if (i == 0) {
            return "";
        }
        return i.channelName;
    }

    @DrawableRes
    private int getLogoResId(int i) {
        i = getChannelConfigEntity(i);
        if (i == 0) {
            return R.drawable.fq_ic_placeholder_avatar;
        }
        i = i.channelType;
        int i2 = -1;
        int hashCode = i.hashCode();
        if (hashCode != -982438873) {
            if (hashCode != -792723642) {
                if (hashCode == 3616) {
                    if (i.equals("qq") != 0) {
                        i2 = 1;
                    }
                }
            } else if (i.equals("weChat") != 0) {
                i2 = 0;
            }
        } else if (i.equals("potato") != 0) {
            i2 = 2;
        }
        if (i2 == 0) {
            return R.drawable.fq_ic_contact_logo_wechat;
        }
        if (i2 == 1) {
            return R.drawable.fq_ic_contact_logo_qq;
        }
        if (i2 != 2) {
            return R.drawable.fq_ic_placeholder_avatar;
        }
        return R.drawable.fq_ic_contact_logo_potato;
    }

    private void toJumpContactUrl(int i) {
        i = getChannelConfigEntity(i);
        if (i != 0) {
            AppUtils.onSysWebView(this.mContext, i.channelUrl);
        }
    }
}
