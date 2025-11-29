package com.seven.movie.lvideo.mvp.ui.activity;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import butterknife.BindView;
import com.airbnb.lottie.LottieAnimationView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.flyco.roundview.RoundTextView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.imageview.ShapeableImageView;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.adapter.UpInfoFragmentAdapter;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonres.widget.StatusBar;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonsdk.core.RouterHub.LVideo;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.community.listener.AppBarStateChangeListener;
import com.seven.movie.commonservice.community.listener.AppBarStateChangeListener.State;
import com.seven.movie.commonservice.live.bean.LiveActor;
import com.seven.movie.commonservice.lvideo.bean.UpUserStat;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.di.component.DaggerUpInfoFragmentComponent;
import com.seven.movie.lvideo.mvp.contract.UpInfoFragmentContract$View;
import com.seven.movie.lvideo.mvp.presenter.UpInfoFragmentPresenter;
import com.seven.movie.lvideo.mvp.ui.fragment.LVideoInfoListFragment;
import com.slzhibo.library.utils.ConstantUtils;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.List;
import me.jessyan.autosize.internal.CancelAdapt;

@Route(path = "/little_video/UpInfoActivity")
public class UpInfoActivity extends HLWBaseActivity<UpInfoFragmentPresenter> implements UpInfoFragmentContract$View, CancelAdapt {
    @BindView(2131427355)
    AppBarLayout ablActress;
    @BindView(2131427476)
    CircleImageView civHead;
    private GestureDetector gestureDetector;
    HImageConfig hImageConfig;
    ImmersionBar immersionBar;
    @BindView(2131427785)
    ImageView ivSign;
    @BindView(2131427792)
    ShapeableImageView ivVerify;
    @BindView(2131427799)
    ImageView ivVip;
    @BindView(2131427861)
    LinearLayout llBottomView;
    @BindView(2131427946)
    LinearLayout llUpInfo;
    @BindView(2131427949)
    LinearLayout llVerify;
    @BindView(2131427965)
    LottieAnimationView lvAnimation;
    private UpInfoFragmentAdapter mAdapter;
    private List<Fragment> mFragmentList;
    int nowPagePos;
    @BindView(2131427596)
    RelativeLayout rlBg;
    @BindView(2131428153)
    RelativeLayout rlReward;
    @BindView(2131428202)
    StatusBar sbTitle;
    @BindView(2131428232)
    SmartTabLayout smActress;
    @BindView(2131428420)
    TextView tvAttention;
    @BindView(2131428434)
    TextView tvChat;
    @BindView(2131428460)
    RoundTextView tvEditor;
    @BindView(2131428488)
    TextView tvInvitation;
    @BindView(2131428517)
    TextView tvLikeNum;
    @BindView(2131428542)
    TextView tvName;
    @BindView(2131428551)
    TextView tvNoticeNum;
    @BindView(2131428603)
    TextView tvRateNum;
    @BindView(2131428619)
    TextView tvSignature;
    @BindView(2131428698)
    View vVerifyLine;
    @BindView(2131428737)
    ViewPager vpActress;

    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerUpInfoFragmentComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    public void initWidget() {
        super.initWidget();
        initLoading();
        initGesture();
        this.hImageConfig = new HImageConfig(this);
        initTitle();
        ((UpInfoFragmentPresenter) this.mPresenter).initData(getIntent());
        this.ablActress.addOnOffsetChangedListener(new AppBarStateChangeListener() {
            public void onStateChanged(AppBarLayout appBarLayout, State state) {
                if (UpInfoActivity$10.$SwitchMap$com$seven$movie$commonservice$community$listener$AppBarStateChangeListener$State[state.ordinal()] != 1) {
                    UpInfoActivity.this.changeTitle(null);
                } else {
                    UpInfoActivity.this.changeTitle(true);
                }
            }
        });
        this.tvAttention.setOnClickListener(new HOnClickListener(3000) {
            public void onMultiClick(View view) {
                UpInfoActivity.this.clickSubscribe();
            }
        });
        this.rlReward.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                ((UpInfoFragmentPresenter) UpInfoActivity.this.mPresenter).rewardUp();
            }
        });
        this.tvChat.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                StartActivityUtils.startChatSession(((UpInfoFragmentPresenter) UpInfoActivity.this.mPresenter).getAuthor().getUpUid());
            }
        });
        this.lvAnimation.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                ((UpInfoFragmentPresenter) UpInfoActivity.this.mPresenter).openLiveHouse();
            }
        });
    }

    protected int getLayoutId() {
        return R.layout.fragment_up_info;
    }

    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        initWidget();
    }

    public void initGesture() {
        this.gestureDetector = new GestureDetector(this, new UpInfoActivity$6(this));
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.gestureDetector.onTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public void updateUpinfo(final ShortAuthorRep shortAuthorRep) {
        this.tvName.setText(shortAuthorRep.getUpName());
        if (StringUtils.isNotEmpty(shortAuthorRep.getUpAvatar())) {
            this.hImageConfig.loadSelfPlaceholderImg(this.civHead, shortAuthorRep.getUpAvatar(), true);
        } else {
            this.civHead.setImageResource(R.mipmap.my_profile_nor);
        }
        checkSubscribe();
        if (TextUtils.isEmpty(shortAuthorRep.getInvitationCode())) {
            this.tvInvitation.setVisibility(8);
        } else {
            TextView textView = this.tvInvitation;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("邀请码：");
            stringBuilder.append(shortAuthorRep.getInvitationCode());
            textView.setText(stringBuilder.toString());
            this.tvInvitation.setVisibility(0);
        }
        if (shortAuthorRep.getUpUid() == SessionManager.getDefault().getSessionUser().getUserId()) {
            this.llBottomView.setVisibility(8);
        } else {
            this.llBottomView.setVisibility(0);
        }
        this.sbTitle.setRightOnClickListener(new HOnClickListener(10000) {
            public void onMultiClick(View view) {
                view = new Bundle();
                view.putInt(ApiConstant.DATA, shortAuthorRep.getUpUid());
                view.putString("title", shortAuthorRep.getUpName());
                Utils.navigation(AppManager.getAppManager().getTopActivity(), LVideo.LVIDEO_REPORT_ACTIVITY, view);
            }
        });
    }

    public void UpdateUpUserStat(UpUserStat upUserStat, boolean z) {
        this.tvRateNum.setText(NumberUtils.formatNumberToW(upUserStat.getTotalLikeCount()));
        this.tvNoticeNum.setText(NumberUtils.formatNumberToW(upUserStat.getFollowerCount()));
        this.tvLikeNum.setText(NumberUtils.formatNumberToW(upUserStat.getFansCount()));
        this.ivSign.setVisibility(upUserStat.isCreateFlag() ? 0 : 8);
        this.ivVip.setVisibility(upUserStat.isShowVip() ? 0 : 8);
        showVerify(upUserStat);
        if (TextUtils.isEmpty(upUserStat.getSignature())) {
            this.tvSignature.setVisibility(8);
        } else {
            this.tvSignature.setVisibility(0);
            this.tvSignature.setText(StringUtils.emptyString(upUserStat.getSignature()));
        }
        setUserType(Integer.valueOf(SessionManager.getDefault().getVipType(Integer.valueOf(upUserStat.isVipType()))));
        setGender(upUserStat.getGender());
        if (!z) {
            ((UpInfoFragmentPresenter) this.mPresenter).showInfo();
        }
    }

    public void setUserType(Integer num) {
        num = num.intValue();
        if (num == null) {
            this.ivVip.setVisibility(4);
        } else if (num == 1) {
            this.ivVip.setVisibility(0);
            this.ivVip.setImageResource(R.mipmap.common_tag_vip);
        } else if (num == 2) {
            this.ivVip.setVisibility(0);
            this.ivVip.setImageResource(R.mipmap.common_tag_svip);
        } else if (num == 3) {
            this.ivVip.setVisibility(0);
            this.ivVip.setImageResource(R.mipmap.common_tag_ssvip);
        }
    }

    public void showVerify(final UpUserStat upUserStat) {
        int upUid = ((UpInfoFragmentPresenter) this.mPresenter).getAuthor().getUpUid();
        int i = 8;
        if (upUserStat.showEditor()) {
            this.tvEditor.setVisibility(0);
            this.tvEditor.getDelegate().setGradient(R.style.gradient_commu_user_type_2);
            this.tvEditor.setText("官方小编");
        } else if (upUserStat.showVerify() && upUid != SessionManager.getDefault().getUserId()) {
            this.tvEditor.setVisibility(0);
            this.tvEditor.getDelegate().setGradient(R.style.gradient_commu_user_type_1);
            this.tvEditor.setText("认证女神");
        } else if (upUserStat.showLouFeng()) {
            this.tvEditor.setVisibility(0);
            this.tvEditor.getDelegate().setGradient(R.style.gradient_commu_user_type_3);
            this.tvEditor.setText("楼凤商家");
        } else {
            this.tvEditor.setVisibility(8);
        }
        this.llVerify.setVisibility(upUserStat.showVerify() ? 0 : 8);
        View view = this.vVerifyLine;
        if (upUserStat.showVerify()) {
            i = 0;
        }
        view.setVisibility(i);
        if (upUserStat.showVerify()) {
            this.llUpInfo.setPadding(0, 0, 0, 0);
            if (!TextUtils.isEmpty(upUserStat.getCoverAddr())) {
                new HImageConfig(this).loadImg(this.ivVerify, upUserStat.getCoverAddr());
            }
        } else {
            this.llUpInfo.setPadding((int) DeviceUtils.dpToPixel(this, 64.0f), 0, (int) DeviceUtils.dpToPixel(this, 64.0f), 0);
        }
        this.llVerify.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                ((UpInfoFragmentPresenter) UpInfoActivity.this.mPresenter).playerVerify(upUserStat.getAttestVid());
            }
        });
    }

    public void setGender(String str) {
        if (!TextUtils.isEmpty(str)) {
            Drawable drawable;
            int i = -1;
            int hashCode = str.hashCode();
            if (hashCode != 49) {
                if (hashCode == 50) {
                    if (str.equals("2") != null) {
                        i = 1;
                    }
                }
            } else if (str.equals("1") != null) {
                i = 0;
            }
            if (i == 0) {
                drawable = ContextCompat.getDrawable(this, R.mipmap.commu_info_male);
            } else if (i != 1) {
                drawable = null;
            } else {
                drawable = ContextCompat.getDrawable(this, R.mipmap.commu_info_female);
            }
            this.tvName.setCompoundDrawablesWithIntrinsicBounds(null, null, drawable, null);
        }
    }

    public void initTitle() {
        this.sbTitle.setTitle(ConstantUtils.PLACEHOLDER_STR_ONE);
        this.sbTitle.setLeftOnClickListener(new -$$Lambda$UpInfoActivity$_MnWSU_ghP6ltgL3unJPz-34SjQ(this));
        this.sbTitle.setTitleColor(R.color.text_title);
        this.sbTitle.setRightText("举报");
        this.sbTitle.setRightTextColor(R.color.white);
        this.immersionBar = ImmersionBar.with(this);
        this.immersionBar.statusBarDarkFont(false, 0.2f).init();
    }

    public /* synthetic */ void lambda$initTitle$0$UpInfoActivity(View view) {
        onLeftTitleClick();
    }

    public void checkSubscribe() {
        ShortAuthorRep author = ((UpInfoFragmentPresenter) this.mPresenter).getAuthor();
        List list = this.mFragmentList;
        if (list != null && list.size() > 2 && (this.mFragmentList.get(1) instanceof LVideoInfoListFragment)) {
            ((LVideoInfoListFragment) this.mFragmentList.get(1)).refreshUpState(author);
        }
        if (author.isNotice()) {
            this.tvAttention.setText("已关注");
            this.tvAttention.setTextColor(ContextCompat.getColor(this, R.color.text_99));
            return;
        }
        this.tvAttention.setText("关注");
        this.tvAttention.setTextColor(ContextCompat.getColor(this, R.color.color_main));
    }

    public void changeTitle(boolean z) {
        if (z) {
            this.sbTitle.setTitle(this.tvName.getText().toString());
            this.sbTitle.setBackgroundColor(-1);
            this.sbTitle.setImageResId(R.mipmap.common_nav_back_black);
            this.sbTitle.setRightTextColor(R.color.text_33);
            this.immersionBar.statusBarDarkFont(true, 0.2f).init();
            return;
        }
        this.sbTitle.setTitle(ConstantUtils.PLACEHOLDER_STR_ONE);
        this.sbTitle.setBackgroundColor(0);
        this.sbTitle.setImageResId(R.mipmap.common_nav_back_white);
        this.sbTitle.setRightTextColor(R.color.public_white);
        this.immersionBar.statusBarDarkFont(false, 0.2f).init();
    }

    public void initInfoData(List<Fragment> list, String[] strArr) {
        this.mFragmentList = list;
        this.mAdapter = new UpInfoFragmentAdapter(getSupportFragmentManager(), list, strArr, ((UpInfoFragmentPresenter) this.mPresenter).getAuthor().getUpUid());
        this.vpActress.setAdapter(this.mAdapter);
        this.smActress.setViewPager(this.vpActress);
        this.smActress.setOnPageChangeListener(new OnPageChangeListener() {
            public void onPageScrollStateChanged(int i) {
            }

            public void onPageScrolled(int i, float f, int i2) {
            }

            public void onPageSelected(int i) {
                UpInfoActivity.this.nowPagePos = i;
            }
        });
    }

    public void showDialog() {
        this.mLoadingDialog.showDialog();
    }

    public void hiddenDialog() {
        this.mLoadingDialog.hiddenDialog();
    }

    public void setLiveActor(LiveActor liveActor) {
        if (!TextUtils.isEmpty(liveActor.liveId)) {
            this.lvAnimation.setVisibility(0);
            this.lvAnimation.setImageAssetsFolder("images");
            this.lvAnimation.setAnimation("1".equals(StringUtils.emptyString(liveActor.liveStatus)) != null ? "start_data.json" : "no_data.json");
            this.lvAnimation.playAnimation();
        }
    }

    public void clickSubscribe() {
        ((UpInfoFragmentPresenter) this.mPresenter).subscribeUser();
    }

    public void killMyself() {
        finish();
    }
}
