package com.seven.movie.actress.mvp.p059ui.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import butterknife.OnClick;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.launcher.ARouter;
import com.common.use.util.StringUtils;
import com.google.android.material.appbar.AppBarLayout;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.actress.C3623R;
import com.seven.movie.actress.mvp.contract.ActressDetailContract;
import com.seven.movie.actress.mvp.presenter.ActressDetailPresenter;
import com.seven.movie.actress.mvp.presenter.MostPlayPresenter;
import com.seven.movie.actress.p058di.component.DaggerActressDetailComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.adapter.FragmentAdapter;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.value.Values;
import com.seven.movie.commonres.widget.StatusBar;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.actress.bean.PActress;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.McnInfoDetailInfop;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.ArrayList;
import java.util.List;

@Route(path = RouterHub.ACTRESS_CLASSIFY_DETAIL_ACTIVITY)
/* renamed from: com.seven.movie.actress.mvp.ui.activity.ActressDetailActivity */
/* loaded from: classes8.dex */
public class ActressDetailActivity extends HLWBaseActivity<ActressDetailPresenter> implements ActressDetailContract.View {
    AppBarLayout ablActress;
    CircleImageView civHead;
    private HImageConfig hImageConfig;
    ImageView ivCollection;
    ImageView ivVip;
    LinearLayout llLine;
    private FragmentAdapter mAdapter;
    private List<Fragment> mFragmentList;
    RelativeLayout rlActress;
    RelativeLayout rlCollection;
    StatusBar sbTitle;
    SmartTabLayout smActress;
    private String[] titles;
    Toolbar toolbarTitle;
    TextView tvAge;
    TextView tvCollection;
    TextView tvMore;
    TextView tvName;
    TextView tvSearch;
    TextView tvWorks;
    ViewPager2 vpActress;

    @Override // com.seven.movie.actress.mvp.contract.ActressDetailContract.View
    public Activity getActivity() {
        return this;
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressDetailContract.View
    public void showAVIntro(ShortAuthorRep shortAuthorRep) {
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerActressDetailComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        this.sbTitle = (StatusBar) findViewById(C3623R.C3628id.sb_title);
        this.llLine = (LinearLayout) findViewById(C3623R.C3628id.ll_line);
        this.civHead = (CircleImageView) findViewById(C3623R.C3628id.civ_head);
        this.tvName = (TextView) findViewById(C3623R.C3628id.tv_name);
        this.tvAge = (TextView) findViewById(C3623R.C3628id.tv_age);
        this.tvWorks = (TextView) findViewById(C3623R.C3628id.tv_works);
        this.ivCollection = (ImageView) findViewById(C3623R.C3628id.iv_collection);
        this.tvCollection = (TextView) findViewById(C3623R.C3628id.tv_collection);
        this.toolbarTitle = (Toolbar) findViewById(C3623R.C3628id.toolbar_title);
        this.smActress = (SmartTabLayout) findViewById(C3623R.C3628id.sm_actress);
        this.ablActress = (AppBarLayout) findViewById(C3623R.C3628id.abl_actress);
        this.vpActress = (ViewPager2) findViewById(C3623R.C3628id.vp_actress);
        this.rlActress = (RelativeLayout) findViewById(C3623R.C3628id.rl_actress);
        this.tvMore = (TextView) findViewById(C3623R.C3628id.tv_more);
        this.rlCollection = (RelativeLayout) findViewById(C3623R.C3628id.rl_collection);
        this.ivVip = (ImageView) findViewById(C3623R.C3628id.iv_vip);
        this.tvSearch = (TextView) findViewById(C3623R.C3628id.tv_search);
        initTitle();
        this.hImageConfig = new HImageConfig(this);
        onScrollChangerListener();
        this.sbTitle.setTvRightDrawable(C3623R.mipmap.common_nav_search_black, "");
        this.sbTitle.showRight(false);
        this.sbTitle.setRightOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.actress.mvp.ui.activity.-$$Lambda$ActressDetailActivity$iKcg7talmo8e6K4Ku9m4me68FQM
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActressDetailActivity.this.lambda$initWidget$0$ActressDetailActivity(view);
            }
        });
    }

    public /* synthetic */ void lambda$initWidget$0$ActressDetailActivity(View view) {
        ((ActressDetailPresenter) this.mPresenter).startMcn();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C3623R.C3630layout.fragment_actress_detail;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        ((ActressDetailPresenter) this.mPresenter).init(intent);
    }

    public void initTitle() {
        this.sbTitle.setTitle(Values.getInstance().getActressInfo());
        this.sbTitle.setImageResId(C3623R.mipmap.actress_nav_back);
        this.sbTitle.setLeftOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.actress.mvp.ui.activity.-$$Lambda$ActressDetailActivity$o5fDCzMKUsu6UjWNBqS1TnFbOuU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActressDetailActivity.this.lambda$initTitle$1$ActressDetailActivity(view);
            }
        });
        this.sbTitle.setTitleColor(C3623R.C3626color.text_button_change);
        ImmersionBar.with(this).statusBarDarkFont(true, 0.2f).init();
    }

    public /* synthetic */ void lambda$initTitle$1$ActressDetailActivity(View view) {
        onLeftTitleClick();
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressDetailContract.View
    public void showAVIntro(PActress pActress) {
        if (pActress != null) {
            this.rlCollection.setVisibility(0);
            this.tvCollection.setText("已收藏");
            this.ivCollection.setVisibility(0);
            this.tvMore.setVisibility(8);
            this.hImageConfig.providerPlaceholderAvatar();
            this.hImageConfig.loadSelfPlaceholderImg(this.civHead, pActress.getHeadImg(), true);
            TextView textView = this.tvWorks;
            textView.setText(pActress.getVodNum() + "部作品");
            this.tvName.setText(StringUtils.valueOrEmpty(pActress.getName()));
            TextView textView2 = this.tvAge;
            textView2.setText(StringUtils.valueOrEmpty(pActress.getYearBirth()) + "年出生/" + StringUtils.valueOrEmpty(pActress.getCup()) + "罩杯");
            ((ActressDetailPresenter) this.mPresenter).showCollectStatus(pActress.isIsLike());
            initFragment(pActress.getId(), 3);
            this.ivVip.setVisibility(8);
            this.sbTitle.setTitle(Values.getInstance().getActressInfo());
        }
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressDetailContract.View
    public void showMCNIntro(McnInfoDetailInfop mcnInfoDetailInfop) {
        if (mcnInfoDetailInfop != null) {
            this.rlCollection.setVisibility(8);
            this.tvMore.setVisibility(8);
            this.hImageConfig.providerMCNAvatar();
            this.hImageConfig.loadSelfPlaceholderImg(this.civHead, mcnInfoDetailInfop.getHeadImgPath(), true);
            this.tvWorks.setVisibility(8);
            this.tvName.setText(StringUtils.valueOrEmpty(mcnInfoDetailInfop.getObjName()));
            TextView textView = this.tvAge;
            textView.setText(StringUtils.valueOrEmpty(mcnInfoDetailInfop.getWorkNum() + "部作品"));
            this.ivVip.setVisibility(8);
            this.sbTitle.setTitle("机构介绍");
            this.ivVip.setVisibility(8);
            initFragment(mcnInfoDetailInfop.getObjId(), 1);
        }
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressDetailContract.View
    public void showUpIntro(McnInfoDetailInfop mcnInfoDetailInfop) {
        if (mcnInfoDetailInfop != null) {
            this.rlCollection.setVisibility(0);
            this.tvCollection.setText(((ActressDetailPresenter) this.mPresenter).getCollectText(mcnInfoDetailInfop.isLike()));
            this.ivCollection.setVisibility(0);
            this.tvMore.setVisibility(0);
            this.hImageConfig.providerMCNAvatar();
            this.hImageConfig.loadSelfPlaceholderImg(this.civHead, mcnInfoDetailInfop.getHeadImgPath(), true);
            TextView textView = this.tvWorks;
            textView.setText(mcnInfoDetailInfop.getWorkNum() + "部长视频");
            this.tvName.setText(StringUtils.valueOrEmpty(mcnInfoDetailInfop.getObjName()));
            TextView textView2 = this.tvAge;
            textView2.setText(mcnInfoDetailInfop.getFansNewNum() + "个粉丝");
            ((ActressDetailPresenter) this.mPresenter).showCollectStatus(mcnInfoDetailInfop.isLike());
            this.sbTitle.setTitle("UP主介绍");
            setUserType(Integer.valueOf(SessionManager.getDefault().getVipType(Integer.valueOf(mcnInfoDetailInfop.getVipType()))));
            initFragment(mcnInfoDetailInfop.getObjId(), 2);
        }
    }

    public void setUserType(Integer num) {
        int intValue = num.intValue();
        if (intValue == 0) {
            this.ivVip.setVisibility(4);
        } else if (intValue == 1) {
            this.ivVip.setVisibility(0);
            this.ivVip.setImageResource(C3623R.mipmap.common_tag_vip);
        } else if (intValue == 2) {
            this.ivVip.setVisibility(0);
            this.ivVip.setImageResource(C3623R.mipmap.common_tag_svip);
        } else if (intValue == 3) {
            this.ivVip.setVisibility(0);
            this.ivVip.setImageResource(C3623R.mipmap.common_tag_ssvip);
        }
    }

    public /* synthetic */ void lambda$onScrollChangerListener$2$ActressDetailActivity(AppBarLayout appBarLayout, int i) {
        ((ActressDetailPresenter) this.mPresenter).setScrollChange(appBarLayout, i, C3623R.mipmap.actress_nav_bg_1);
    }

    public void onScrollChangerListener() {
        this.ablActress.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: com.seven.movie.actress.mvp.ui.activity.-$$Lambda$ActressDetailActivity$u78WMiOnpKIsz-s1PpadwmpvKLs
            @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
            public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
                ActressDetailActivity.this.lambda$onScrollChangerListener$2$ActressDetailActivity(appBarLayout, i);
            }
        });
    }

    @OnClick({2131428038, 2131428362, 2131428065})
    public void onClick(View view) {
        int id = view.getId();
        if (id == C3623R.C3628id.rl_collection) {
            ((ActressDetailPresenter) this.mPresenter).setCollectionOnClick();
        } else if (id == C3623R.C3628id.tv_more) {
            ((ActressDetailPresenter) this.mPresenter).startUpInfo();
        } else if (id == C3623R.C3628id.rl_search) {
            ((ActressDetailPresenter) this.mPresenter).startMcn();
        }
    }

    public void initFragment(int i, int i2) {
        this.mFragmentList = new ArrayList();
        Fragment fragment = (Fragment) ARouter.getInstance().build(RouterHub.ACTRESS_MOST_PLAY).navigation();
        Fragment fragment2 = (Fragment) ARouter.getInstance().build(RouterHub.ACTRESS_MOST_PLAY).navigation();
        Bundle bundle = new Bundle();
        bundle.putInt(MostPlayPresenter.ARGS_ACTRESS_FEMALE_ID, i);
        bundle.putInt(MostPlayPresenter.ARGS_ACTRESS_QUERY_TYPE, 2);
        bundle.putInt(MostPlayPresenter.ARGS_ACTRESS_TYPE, i2);
        fragment.setArguments(bundle);
        Bundle bundle2 = new Bundle();
        bundle2.putInt(MostPlayPresenter.ARGS_ACTRESS_FEMALE_ID, i);
        bundle2.putInt(MostPlayPresenter.ARGS_ACTRESS_QUERY_TYPE, 1);
        bundle2.putInt(MostPlayPresenter.ARGS_ACTRESS_TYPE, i2);
        fragment2.setArguments(bundle2);
        this.mFragmentList.add(fragment);
        this.mFragmentList.add(fragment2);
        this.titles = getResources().getStringArray(C3623R.array.actress_list);
        this.mAdapter = new FragmentAdapter(getSupportFragmentManager(), getLifecycle());
        this.mAdapter.setFragmentData(this.titles, this.mFragmentList);
        this.vpActress.setOffscreenPageLimit(-1);
        this.vpActress.setAdapter(this.mAdapter);
        this.smActress.setViewPager(this.vpActress);
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressDetailContract.View
    public void collected(String str) {
        this.tvCollection.setText(str);
        this.tvCollection.setTextColor(ContextCompat.getColor(getActivity(), C3623R.C3626color.color_ccc));
        this.ivCollection.setImageResource(C3623R.mipmap.common_btn_ic_hook);
        this.rlCollection.setBackgroundResource(C3623R.C3627drawable.btn_jump_no_enable);
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressDetailContract.View
    public void cancelCollect(String str) {
        this.tvCollection.setText(str);
        this.tvCollection.setTextColor(ContextCompat.getColor(getActivity(), C3623R.C3626color.theme));
        this.ivCollection.setImageResource(C3623R.mipmap.common_btn_ic_add);
        this.rlCollection.setBackgroundResource(C3623R.C3627drawable.btn_jump_nomal);
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressDetailContract.View
    public void setTitleBackgroundColor(int i) {
        this.sbTitle.setBackgroundColor(i);
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressDetailContract.View
    public void setTitleBackgroundResource(int i) {
        this.sbTitle.setBackgroundResource(i);
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressDetailContract.View
    public void setTitleAlpha(float f) {
        this.sbTitle.setAlpha(f);
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressDetailContract.View
    public void setTitleText(String str) {
        this.sbTitle.setTitle(str);
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressDetailContract.View
    public void showLine(boolean z) {
        this.llLine.setVisibility(z ? 0 : 8);
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressDetailContract.View
    public void setActressBackgroundColor(int i) {
        this.rlActress.setBackgroundColor(i);
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressDetailContract.View
    public void setTitleBlackColor() {
        this.sbTitle.setTitleColor(C3623R.C3626color.text_title);
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressDetailContract.View
    public void setBackBlackIcon() {
        this.sbTitle.setImageResId(C3623R.mipmap.common_nav_back_black);
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressDetailContract.View
    public void setTitleWhiteColor() {
        this.sbTitle.setTitleColor(C3623R.C3626color.text_button_change);
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressDetailContract.View
    public void setBackWhiteIcon() {
        this.sbTitle.setImageResId(C3623R.mipmap.actress_nav_back);
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressDetailContract.View
    public void setSearchHit(String str) {
        this.tvSearch.setText(str);
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressDetailContract.View
    public void showSearchBtn(boolean z) {
        this.sbTitle.showRight(z);
    }
}
