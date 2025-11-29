package com.seven.movie.actress.mvp.ui.activity;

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
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.actress.R;
import com.seven.movie.actress.di.component.DaggerActressDetailComponent;
import com.seven.movie.actress.mvp.contract.ActressDetailContract$View;
import com.seven.movie.actress.mvp.presenter.ActressDetailPresenter;
import com.seven.movie.actress.mvp.presenter.MostPlayPresenter;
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

@Route(path = "/actress/ActressDetailActivity")
public class ActressDetailActivity extends HLWBaseActivity<ActressDetailPresenter> implements ActressDetailContract$View {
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

    public Activity getActivity() {
        return this;
    }

    public void showAVIntro(ShortAuthorRep shortAuthorRep) {
    }

    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerActressDetailComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public void initWidget() {
        super.initWidget();
        this.sbTitle = (StatusBar) findViewById(R.id.sb_title);
        this.llLine = (LinearLayout) findViewById(R.id.ll_line);
        this.civHead = (CircleImageView) findViewById(R.id.civ_head);
        this.tvName = (TextView) findViewById(R.id.tv_name);
        this.tvAge = (TextView) findViewById(R.id.tv_age);
        this.tvWorks = (TextView) findViewById(R.id.tv_works);
        this.ivCollection = (ImageView) findViewById(R.id.iv_collection);
        this.tvCollection = (TextView) findViewById(R.id.tv_collection);
        this.toolbarTitle = (Toolbar) findViewById(R.id.toolbar_title);
        this.smActress = (SmartTabLayout) findViewById(R.id.sm_actress);
        this.ablActress = (AppBarLayout) findViewById(R.id.abl_actress);
        this.vpActress = (ViewPager2) findViewById(R.id.vp_actress);
        this.rlActress = (RelativeLayout) findViewById(R.id.rl_actress);
        this.tvMore = (TextView) findViewById(R.id.tv_more);
        this.rlCollection = (RelativeLayout) findViewById(R.id.rl_collection);
        this.ivVip = (ImageView) findViewById(R.id.iv_vip);
        this.tvSearch = (TextView) findViewById(R.id.tv_search);
        initTitle();
        this.hImageConfig = new HImageConfig(this);
        onScrollChangerListener();
        this.sbTitle.setTvRightDrawable(R.mipmap.common_nav_search_black, "");
        this.sbTitle.showRight(false);
        this.sbTitle.setRightOnClickListener(new -$$Lambda$ActressDetailActivity$iKcg7talmo8e6K4Ku9m4me68FQM(this));
    }

    public /* synthetic */ void lambda$initWidget$0$ActressDetailActivity(View view) {
        ((ActressDetailPresenter) this.mPresenter).startMcn();
    }

    protected int getLayoutId() {
        return R.layout.fragment_actress_detail;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        ((ActressDetailPresenter) this.mPresenter).init(intent);
    }

    public void initTitle() {
        this.sbTitle.setTitle(Values.getInstance().getActressInfo());
        this.sbTitle.setImageResId(R.mipmap.actress_nav_back);
        this.sbTitle.setLeftOnClickListener(new -$$Lambda$ActressDetailActivity$o5fDCzMKUsu6UjWNBqS1TnFbOuU(this));
        this.sbTitle.setTitleColor(R.color.text_button_change);
        ImmersionBar.with(this).statusBarDarkFont(true, 0.2f).init();
    }

    public /* synthetic */ void lambda$initTitle$1$ActressDetailActivity(View view) {
        onLeftTitleClick();
    }

    public void showAVIntro(PActress pActress) {
        if (pActress != null) {
            this.rlCollection.setVisibility(0);
            this.tvCollection.setText("已收藏");
            this.ivCollection.setVisibility(0);
            this.tvMore.setVisibility(8);
            this.hImageConfig.providerPlaceholderAvatar();
            this.hImageConfig.loadSelfPlaceholderImg(this.civHead, pActress.getHeadImg(), true);
            TextView textView = this.tvWorks;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(pActress.getVodNum());
            stringBuilder.append("部作品");
            textView.setText(stringBuilder.toString());
            this.tvName.setText(StringUtils.valueOrEmpty(pActress.getName()));
            textView = this.tvAge;
            stringBuilder = new StringBuilder();
            stringBuilder.append(StringUtils.valueOrEmpty(pActress.getYearBirth()));
            stringBuilder.append("年出生/");
            stringBuilder.append(StringUtils.valueOrEmpty(pActress.getCup()));
            stringBuilder.append("罩杯");
            textView.setText(stringBuilder.toString());
            ((ActressDetailPresenter) this.mPresenter).showCollectStatus(pActress.isIsLike());
            initFragment(pActress.getId(), 3);
            this.ivVip.setVisibility(8);
            this.sbTitle.setTitle(Values.getInstance().getActressInfo());
        }
    }

    public void showMCNIntro(McnInfoDetailInfop mcnInfoDetailInfop) {
        if (mcnInfoDetailInfop != null) {
            this.rlCollection.setVisibility(8);
            this.tvMore.setVisibility(8);
            this.hImageConfig.providerMCNAvatar();
            this.hImageConfig.loadSelfPlaceholderImg(this.civHead, mcnInfoDetailInfop.getHeadImgPath(), true);
            this.tvWorks.setVisibility(8);
            this.tvName.setText(StringUtils.valueOrEmpty(mcnInfoDetailInfop.getObjName()));
            TextView textView = this.tvAge;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(mcnInfoDetailInfop.getWorkNum());
            stringBuilder.append("部作品");
            textView.setText(StringUtils.valueOrEmpty(stringBuilder.toString()));
            this.ivVip.setVisibility(8);
            this.sbTitle.setTitle("机构介绍");
            this.ivVip.setVisibility(8);
            initFragment(mcnInfoDetailInfop.getObjId(), 1);
        }
    }

    public void showUpIntro(McnInfoDetailInfop mcnInfoDetailInfop) {
        if (mcnInfoDetailInfop != null) {
            this.rlCollection.setVisibility(0);
            this.tvCollection.setText(((ActressDetailPresenter) this.mPresenter).getCollectText(mcnInfoDetailInfop.isLike()));
            this.ivCollection.setVisibility(0);
            this.tvMore.setVisibility(0);
            this.hImageConfig.providerMCNAvatar();
            this.hImageConfig.loadSelfPlaceholderImg(this.civHead, mcnInfoDetailInfop.getHeadImgPath(), true);
            TextView textView = this.tvWorks;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(mcnInfoDetailInfop.getWorkNum());
            stringBuilder.append("部长视频");
            textView.setText(stringBuilder.toString());
            this.tvName.setText(StringUtils.valueOrEmpty(mcnInfoDetailInfop.getObjName()));
            textView = this.tvAge;
            stringBuilder = new StringBuilder();
            stringBuilder.append(mcnInfoDetailInfop.getFansNewNum());
            stringBuilder.append("个粉丝");
            textView.setText(stringBuilder.toString());
            ((ActressDetailPresenter) this.mPresenter).showCollectStatus(mcnInfoDetailInfop.isLike());
            this.sbTitle.setTitle("UP主介绍");
            setUserType(Integer.valueOf(SessionManager.getDefault().getVipType(Integer.valueOf(mcnInfoDetailInfop.getVipType()))));
            initFragment(mcnInfoDetailInfop.getObjId(), 2);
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

    public /* synthetic */ void lambda$onScrollChangerListener$2$ActressDetailActivity(AppBarLayout appBarLayout, int i) {
        ((ActressDetailPresenter) this.mPresenter).setScrollChange(appBarLayout, i, R.mipmap.actress_nav_bg_1);
    }

    public void onScrollChangerListener() {
        this.ablActress.addOnOffsetChangedListener(new -$$Lambda$ActressDetailActivity$u78WMiOnpKIsz-s1PpadwmpvKLs());
    }

    @OnClick({2131428034, 2131428357, 2131428061})
    public void onClick(View view) {
        view = view.getId();
        if (view == R.id.rl_collection) {
            ((ActressDetailPresenter) this.mPresenter).setCollectionOnClick();
        } else if (view == R.id.tv_more) {
            ((ActressDetailPresenter) this.mPresenter).startUpInfo();
        } else if (view == R.id.rl_search) {
            ((ActressDetailPresenter) this.mPresenter).startMcn();
        }
    }

    public void initFragment(int i, int i2) {
        this.mFragmentList = new ArrayList();
        ARouter instance = ARouter.getInstance();
        String str = RouterHub.ACTRESS_MOST_PLAY;
        Fragment fragment = (Fragment) instance.build(str).navigation();
        Fragment fragment2 = (Fragment) ARouter.getInstance().build(str).navigation();
        Bundle bundle = new Bundle();
        String str2 = MostPlayPresenter.ARGS_ACTRESS_FEMALE_ID;
        bundle.putInt(str2, i);
        String str3 = MostPlayPresenter.ARGS_ACTRESS_QUERY_TYPE;
        bundle.putInt(str3, 2);
        String str4 = MostPlayPresenter.ARGS_ACTRESS_TYPE;
        bundle.putInt(str4, i2);
        fragment.setArguments(bundle);
        bundle = new Bundle();
        bundle.putInt(str2, i);
        bundle.putInt(str3, 1);
        bundle.putInt(str4, i2);
        fragment2.setArguments(bundle);
        this.mFragmentList.add(fragment);
        this.mFragmentList.add(fragment2);
        this.titles = getResources().getStringArray(R.array.actress_list);
        this.mAdapter = new FragmentAdapter(getSupportFragmentManager(), getLifecycle());
        this.mAdapter.setFragmentData(this.titles, this.mFragmentList);
        this.vpActress.setOffscreenPageLimit(-1);
        this.vpActress.setAdapter(this.mAdapter);
        this.smActress.setViewPager(this.vpActress);
    }

    public void collected(String str) {
        this.tvCollection.setText(str);
        this.tvCollection.setTextColor(ContextCompat.getColor(getActivity(), R.color.color_ccc));
        this.ivCollection.setImageResource(R.mipmap.common_btn_ic_hook);
        this.rlCollection.setBackgroundResource(R.drawable.btn_jump_no_enable);
    }

    public void cancelCollect(String str) {
        this.tvCollection.setText(str);
        this.tvCollection.setTextColor(ContextCompat.getColor(getActivity(), R.color.theme));
        this.ivCollection.setImageResource(R.mipmap.common_btn_ic_add);
        this.rlCollection.setBackgroundResource(R.drawable.btn_jump_nomal);
    }

    public void setTitleBackgroundColor(int i) {
        this.sbTitle.setBackgroundColor(i);
    }

    public void setTitleBackgroundResource(int i) {
        this.sbTitle.setBackgroundResource(i);
    }

    public void setTitleAlpha(float f) {
        this.sbTitle.setAlpha(f);
    }

    public void setTitleText(String str) {
        this.sbTitle.setTitle(str);
    }

    public void showLine(boolean z) {
        this.llLine.setVisibility(z ? false : true);
    }

    public void setActressBackgroundColor(int i) {
        this.rlActress.setBackgroundColor(i);
    }

    public void setTitleBlackColor() {
        this.sbTitle.setTitleColor(R.color.text_title);
    }

    public void setBackBlackIcon() {
        this.sbTitle.setImageResId(R.mipmap.common_nav_back_black);
    }

    public void setTitleWhiteColor() {
        this.sbTitle.setTitleColor(R.color.text_button_change);
    }

    public void setBackWhiteIcon() {
        this.sbTitle.setImageResId(R.mipmap.actress_nav_back);
    }

    public void setSearchHit(String str) {
        this.tvSearch.setText(str);
    }

    public void showSearchBtn(boolean z) {
        this.sbTitle.showRight(z);
    }
}
