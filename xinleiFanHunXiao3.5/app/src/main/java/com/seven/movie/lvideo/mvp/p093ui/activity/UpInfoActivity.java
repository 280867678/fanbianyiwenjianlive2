package com.seven.movie.lvideo.mvp.p093ui.activity;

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
import butterknife.BindView;
import com.airbnb.lottie.LottieAnimationView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.flyco.roundview.RoundTextView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.imageview.ShapeableImageView;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.base.BaseActivity;
import com.jess.arms.integration.AppManager;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.adapter.UpInfoFragmentAdapter;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonres.widget.StatusBar;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.community.listener.AppBarStateChangeListener;
import com.seven.movie.commonservice.live.bean.LiveActor;
import com.seven.movie.commonservice.lvideo.bean.UpUserStat;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.contract.UpInfoFragmentContract;
import com.seven.movie.lvideo.mvp.p093ui.fragment.LVideoInfoListFragment;
import com.seven.movie.lvideo.mvp.presenter.UpInfoFragmentPresenter;
import com.seven.movie.lvideo.p092di.component.DaggerUpInfoFragmentComponent;
import com.slzhibo.library.utils.ConstantUtils;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.List;
import me.jessyan.autosize.internal.CancelAdapt;

@Route(path = RouterHub.LVideo.LVIDEO_UPINFO_ACTIVITY)
/* renamed from: com.seven.movie.lvideo.mvp.ui.activity.UpInfoActivity */
/* loaded from: classes14.dex */
public class UpInfoActivity extends HLWBaseActivity<UpInfoFragmentPresenter> implements UpInfoFragmentContract.View, CancelAdapt {
    @BindView(2131427355)
    AppBarLayout ablActress;
    @BindView(2131427476)
    CircleImageView civHead;
    private GestureDetector gestureDetector;
    HImageConfig hImageConfig;
    ImmersionBar immersionBar;
    @BindView(2131427788)
    ImageView ivSign;
    @BindView(2131427796)
    ShapeableImageView ivVerify;
    @BindView(2131427803)
    ImageView ivVip;
    @BindView(2131427866)
    LinearLayout llBottomView;
    @BindView(2131427951)
    LinearLayout llUpInfo;
    @BindView(2131427954)
    LinearLayout llVerify;
    @BindView(2131427970)
    LottieAnimationView lvAnimation;
    private UpInfoFragmentAdapter mAdapter;
    private List<Fragment> mFragmentList;
    int nowPagePos;
    @BindView(2131427596)
    RelativeLayout rlBg;
    @BindView(2131428158)
    RelativeLayout rlReward;
    @BindView(2131428208)
    StatusBar sbTitle;
    @BindView(2131428238)
    SmartTabLayout smActress;
    @BindView(2131428426)
    TextView tvAttention;
    @BindView(2131428440)
    TextView tvChat;
    @BindView(2131428466)
    RoundTextView tvEditor;
    @BindView(2131428494)
    TextView tvInvitation;
    @BindView(2131428523)
    TextView tvLikeNum;
    @BindView(2131428548)
    TextView tvName;
    @BindView(2131428557)
    TextView tvNoticeNum;
    @BindView(2131428609)
    TextView tvRateNum;
    @BindView(2131428625)
    TextView tvSignature;
    @BindView(2131428705)
    View vVerifyLine;
    @BindView(2131428744)
    ViewPager vpActress;

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerUpInfoFragmentComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        initLoading();
        initGesture();
        this.hImageConfig = new HImageConfig(this);
        initTitle();
        ((UpInfoFragmentPresenter) this.mPresenter).initData(getIntent());
        this.ablActress.addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) new AppBarStateChangeListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.UpInfoActivity.1
            @Override // com.seven.movie.commonservice.community.listener.AppBarStateChangeListener
            public void onStateChanged(AppBarLayout appBarLayout, AppBarStateChangeListener.State state) {
                if (C487710.f2408x3c7e93c3[state.ordinal()] != 1) {
                    UpInfoActivity.this.changeTitle(false);
                } else {
                    UpInfoActivity.this.changeTitle(true);
                }
            }
        });
        this.tvAttention.setOnClickListener(new HOnClickListener(3000) { // from class: com.seven.movie.lvideo.mvp.ui.activity.UpInfoActivity.2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                UpInfoActivity.this.clickSubscribe();
            }
        });
        this.rlReward.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.UpInfoActivity.3
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                ((UpInfoFragmentPresenter) ((BaseActivity) UpInfoActivity.this).mPresenter).pay();
            }
        });
        this.tvChat.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.UpInfoActivity.4
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                StartActivityUtils.startChatSession(((UpInfoFragmentPresenter) ((BaseActivity) UpInfoActivity.this).mPresenter).getAuthor().getUpUid());
            }
        });
        this.lvAnimation.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.UpInfoActivity.5
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                ((UpInfoFragmentPresenter) ((BaseActivity) UpInfoActivity.this).mPresenter).openLiveHouse();
            }
        });
    }

    /* renamed from: com.seven.movie.lvideo.mvp.ui.activity.UpInfoActivity$10 */
    /* loaded from: classes14.dex */
    static /* synthetic */ class C487710 {

        /* renamed from: $SwitchMap$com$seven$movie$commonservice$community$listener$AppBarStateChangeListener$State */
        static final /* synthetic */ int[] f2408x3c7e93c3 = new int[AppBarStateChangeListener.State.values().length];

        static {
            try {
                f2408x3c7e93c3[AppBarStateChangeListener.State.COLLAPSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C4717R.C4724layout.fragment_up_info;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        initWidget();
    }

    public void initGesture() {
        this.gestureDetector = new GestureDetector(this, new GestureDetector.SimpleOnGestureListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.UpInfoActivity.6
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                float x = motionEvent.getX() - motionEvent2.getX();
                if (UpInfoActivity.this.nowPagePos != 0 || motionEvent.getX() - motionEvent2.getX() >= -200.0f || Math.abs(x) <= Math.abs(motionEvent.getY() - motionEvent2.getY())) {
                    return false;
                }
                UpInfoActivity.this.onLeftTitleClick();
                return true;
            }
        });
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.gestureDetector.onTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.UpInfoFragmentContract.View
    public void updateUpinfo(final ShortAuthorRep shortAuthorRep) {
        this.tvName.setText(shortAuthorRep.getUpName());
        if (StringUtils.isNotEmpty(shortAuthorRep.getUpAvatar())) {
            this.hImageConfig.loadSelfPlaceholderImg(this.civHead, shortAuthorRep.getUpAvatar(), true);
        } else {
            this.civHead.setImageResource(C4717R.mipmap.my_profile_nor);
        }
        checkSubscribe();
        if (!TextUtils.isEmpty(shortAuthorRep.getInvitationCode())) {
            TextView textView = this.tvInvitation;
            textView.setText("邀请码：" + shortAuthorRep.getInvitationCode());
            this.tvInvitation.setVisibility(0);
        } else {
            this.tvInvitation.setVisibility(8);
        }
        if (shortAuthorRep.getUpUid() == SessionManager.getDefault().getSessionUser().getUserId()) {
            this.llBottomView.setVisibility(8);
        } else {
            this.llBottomView.setVisibility(0);
        }
        this.sbTitle.setRightOnClickListener(new HOnClickListener(10000) { // from class: com.seven.movie.lvideo.mvp.ui.activity.UpInfoActivity.7
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                Bundle bundle = new Bundle();
                bundle.putInt(ApiConstant.DATA, shortAuthorRep.getUpUid());
                bundle.putString("title", shortAuthorRep.getUpName());
                bundle.putBoolean(ApiConstant.IS_JUMP_ACTIVITY, false);
                bundle.putBoolean(ApiConstant.IS_VIDEO, false);
                Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.LVideo.LVIDEO_REPORT_ACTIVITY, bundle);
            }
        });
    }

    @Override // com.seven.movie.lvideo.mvp.contract.UpInfoFragmentContract.View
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
        int intValue = num.intValue();
        if (intValue == 0) {
            this.ivVip.setVisibility(4);
        } else if (intValue == 1) {
            this.ivVip.setVisibility(0);
            this.ivVip.setImageResource(C4717R.mipmap.common_tag_vip);
        } else if (intValue == 2) {
            this.ivVip.setVisibility(0);
            this.ivVip.setImageResource(C4717R.mipmap.common_tag_svip);
        } else if (intValue == 3) {
            this.ivVip.setVisibility(0);
            this.ivVip.setImageResource(C4717R.mipmap.common_tag_ssvip);
        }
    }

    public void showVerify(final UpUserStat upUserStat) {
        int upUid = ((UpInfoFragmentPresenter) this.mPresenter).getAuthor().getUpUid();
        int i = 8;
        if (upUserStat.showEditor()) {
            this.tvEditor.setVisibility(0);
            this.tvEditor.getDelegate().setGradient(C4717R.C4726style.gradient_commu_user_type_2);
            this.tvEditor.setText("官方小编");
        } else if (upUserStat.showVerify() && upUid != SessionManager.getDefault().getUserId()) {
            this.tvEditor.setVisibility(0);
            this.tvEditor.getDelegate().setGradient(C4717R.C4726style.gradient_commu_user_type_1);
            this.tvEditor.setText("认证女神");
        } else if (upUserStat.showLouFeng()) {
            this.tvEditor.setVisibility(0);
            this.tvEditor.getDelegate().setGradient(C4717R.C4726style.gradient_commu_user_type_3);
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
        this.llVerify.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.UpInfoActivity.8
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view2) {
                ((UpInfoFragmentPresenter) ((BaseActivity) UpInfoActivity.this).mPresenter).playerVerify(upUserStat.getAttestVid());
            }
        });
    }

    public void setGender(String str) {
        Drawable drawable;
        if (!TextUtils.isEmpty(str)) {
            char c = 65535;
            int hashCode = str.hashCode();
            if (hashCode != 49) {
                if (hashCode == 50 && str.equals("2")) {
                    c = 1;
                }
            } else if (str.equals("1")) {
                c = 0;
            }
            if (c != 0) {
                drawable = c != 1 ? null : ContextCompat.getDrawable(this, C4717R.mipmap.commu_info_female);
            } else {
                drawable = ContextCompat.getDrawable(this, C4717R.mipmap.commu_info_male);
            }
            this.tvName.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
        }
    }

    public void initTitle() {
        this.sbTitle.setTitle(ConstantUtils.PLACEHOLDER_STR_ONE);
        this.sbTitle.setLeftOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.-$$Lambda$UpInfoActivity$_MnWSU_ghP6ltgL3unJPz-34SjQ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpInfoActivity.this.lambda$initTitle$0$UpInfoActivity(view);
            }
        });
        this.sbTitle.setTitleColor(C4717R.C4720color.text_title);
        this.sbTitle.setRightText("举报");
        this.sbTitle.setRightTextColor(C4717R.C4720color.white);
        this.immersionBar = ImmersionBar.with(this);
        this.immersionBar.statusBarDarkFont(false, 0.2f).init();
    }

    public /* synthetic */ void lambda$initTitle$0$UpInfoActivity(View view) {
        onLeftTitleClick();
    }

    @Override // com.seven.movie.lvideo.mvp.contract.UpInfoFragmentContract.View
    public void checkSubscribe() {
        ShortAuthorRep author = ((UpInfoFragmentPresenter) this.mPresenter).getAuthor();
        List<Fragment> list = this.mFragmentList;
        if (list != null && list.size() > 2 && (this.mFragmentList.get(1) instanceof LVideoInfoListFragment)) {
            ((LVideoInfoListFragment) this.mFragmentList.get(1)).refreshUpState(author);
        }
        if (author.isNotice()) {
            this.tvAttention.setText("已关注");
            this.tvAttention.setTextColor(ContextCompat.getColor(this, C4717R.C4720color.text_99));
            return;
        }
        this.tvAttention.setText("关注");
        this.tvAttention.setTextColor(ContextCompat.getColor(this, C4717R.C4720color.color_main));
    }

    public void changeTitle(boolean z) {
        if (z) {
            this.sbTitle.setTitle(this.tvName.getText().toString());
            this.sbTitle.setBackgroundColor(-1);
            this.sbTitle.setImageResId(C4717R.mipmap.common_nav_back_black);
            this.sbTitle.setRightTextColor(C4717R.C4720color.text_33);
            this.immersionBar.statusBarDarkFont(true, 0.2f).init();
            return;
        }
        this.sbTitle.setTitle(ConstantUtils.PLACEHOLDER_STR_ONE);
        this.sbTitle.setBackgroundColor(0);
        this.sbTitle.setImageResId(C4717R.mipmap.common_nav_back_white);
        this.sbTitle.setRightTextColor(C4717R.C4720color.public_white);
        this.immersionBar.statusBarDarkFont(false, 0.2f).init();
    }

    @Override // com.seven.movie.lvideo.mvp.contract.UpInfoFragmentContract.View
    public void initInfoData(List<Fragment> list, String[] strArr) {
        this.mFragmentList = list;
        this.mAdapter = new UpInfoFragmentAdapter(getSupportFragmentManager(), list, strArr, ((UpInfoFragmentPresenter) this.mPresenter).getAuthor().getUpUid());
        this.vpActress.setAdapter(this.mAdapter);
        this.smActress.setViewPager(this.vpActress);
        this.smActress.setOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.UpInfoActivity.9
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                UpInfoActivity.this.nowPagePos = i;
            }
        });
    }

    @Override // com.seven.movie.lvideo.mvp.contract.UpInfoFragmentContract.View
    public void showDialog() {
        this.mLoadingDialog.showDialog();
    }

    @Override // com.seven.movie.lvideo.mvp.contract.UpInfoFragmentContract.View
    public void hiddenDialog() {
        this.mLoadingDialog.hiddenDialog();
    }

    @Override // com.seven.movie.lvideo.mvp.contract.UpInfoFragmentContract.View
    public void setLiveActor(LiveActor liveActor) {
        if (!TextUtils.isEmpty(liveActor.liveId)) {
            this.lvAnimation.setVisibility(0);
            this.lvAnimation.setImageAssetsFolder("images");
            this.lvAnimation.setAnimation("1".equals(StringUtils.emptyString(liveActor.liveStatus)) ? "start_data.json" : "no_data.json");
            this.lvAnimation.playAnimation();
        }
    }

    public void clickSubscribe() {
        ((UpInfoFragmentPresenter) this.mPresenter).subscribeUser();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        finish();
    }
}
