package com.seven.movie.community.mvp.p073ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.widget.ViewPager2;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.flyco.roundview.RoundTextView;
import com.google.android.material.appbar.AppBarLayout;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.community.bean.rep.TagDto;
import com.seven.movie.commonservice.community.listener.AppBarStateChangeListener;
import com.seven.movie.commonservice.search.bean.RankDataHelper;
import com.seven.movie.community.C4334R;
import com.seven.movie.community.mvp.contract.CommunityTagDetailContract;
import com.seven.movie.community.mvp.model.entity.CommunityTagPageEntity;
import com.seven.movie.community.mvp.model.entity.rep.TagDetailRep;
import com.seven.movie.community.mvp.p073ui.activity.CommunityTagDetailActivity;
import com.seven.movie.community.mvp.p073ui.adapter.CommunityTagPageAdapter;
import com.seven.movie.community.mvp.presenter.CommunityTagDetailPresenter;
import com.seven.movie.community.p072di.component.DaggerCommunityTagDetailComponent;
import com.seven.movie.community.p072di.module.CommunityTagDetailModule;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import me.jessyan.autosize.internal.CancelAdapt;
import org.jetbrains.annotations.NotNull;

@Route(path = RouterHub.CommunityComponent.COMMUNITY_TAG_DETAIL_ACTIVITY)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0014J\b\u0010\u0011\u001a\u00020\rH\u0014J\b\u0010\u0012\u001a\u00020\rH\u0002J\u0016\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\b\u0010\u0018\u001a\u00020\rH\u0014J\u0018\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J(\u0010 \u001a\u00020\r2\u0016\u0010!\u001a\u0012\u0012\u0004\u0012\u00020#0\"j\b\u0012\u0004\u0012\u00020#`$2\u0006\u0010%\u001a\u00020&H\u0016J\u0010\u0010'\u001a\u00020\r2\u0006\u0010(\u001a\u00020)H\u0016J\u0010\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020,H\u0016R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006-"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/activity/CommunityTagDetailActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/community/mvp/presenter/CommunityTagDetailPresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityTagDetailContract$View;", "Lme/jessyan/autosize/internal/CancelAdapt;", "()V", "vpAdapter", "Lcom/seven/movie/community/mvp/ui/adapter/CommunityTagPageAdapter;", "getVpAdapter", "()Lcom/seven/movie/community/mvp/ui/adapter/CommunityTagPageAdapter;", "setVpAdapter", "(Lcom/seven/movie/community/mvp/ui/adapter/CommunityTagPageAdapter;)V", "changeViewVisible", "", "visible", "", "getLayoutId", "initTitleBarView", "initView", "initViewPager", ConstantUtils.BUNDLE_VALUE_MANAGER, "Landroidx/fragment/app/FragmentManager;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "initWidget", "onActivityReenter", "resultCode", "data", "Landroid/content/Intent;", "setMTitle", "title", "", "setPageData", "dataList", "Ljava/util/ArrayList;", "Lcom/seven/movie/community/mvp/model/entity/CommunityTagPageEntity;", "Lkotlin/collections/ArrayList;", "tagDto", "Lcom/seven/movie/commonservice/community/bean/rep/TagDto;", "setTagData", "tagData", "Lcom/seven/movie/community/mvp/model/entity/rep/TagDetailRep;", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.activity.CommunityTagDetailActivity */
/* loaded from: classes11.dex */
public final class CommunityTagDetailActivity extends HLWBaseActivity<CommunityTagDetailPresenter> implements CommunityTagDetailContract.View, CancelAdapt {
    private HashMap _$_findViewCache;
    @NotNull
    public CommunityTagPageAdapter vpAdapter;

    @Metadata(m106bv = {1, 0, 3}, m103k = 3, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.community.mvp.ui.activity.CommunityTagDetailActivity$WhenMappings */
    /* loaded from: classes11.dex */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = new int[AppBarStateChangeListener.State.values().length];

        static {
            $EnumSwitchMapping$0[AppBarStateChangeListener.State.COLLAPSED.ordinal()] = 1;
        }
    }

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public static final /* synthetic */ CommunityTagDetailPresenter access$getMPresenter$p(CommunityTagDetailActivity communityTagDetailActivity) {
        return (CommunityTagDetailPresenter) communityTagDetailActivity.mPresenter;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerCommunityTagDetailComponent.builder().appComponent(appComponent).communityTagDetailModule(new CommunityTagDetailModule(this)).build().inject(this);
    }

    @NotNull
    public final CommunityTagPageAdapter getVpAdapter() {
        CommunityTagPageAdapter communityTagPageAdapter = this.vpAdapter;
        if (communityTagPageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpAdapter");
        }
        return communityTagPageAdapter;
    }

    public final void setVpAdapter(@NotNull CommunityTagPageAdapter communityTagPageAdapter) {
        Intrinsics.checkNotNullParameter(communityTagPageAdapter, "<set-?>");
        this.vpAdapter = communityTagPageAdapter;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C4334R.C4341layout.activity_community_tag_detail;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        initView();
        ((AppBarLayout) _$_findCachedViewById(C4334R.C4339id.abl_layout)).addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) new AppBarStateChangeListener() { // from class: com.seven.movie.community.mvp.ui.activity.CommunityTagDetailActivity$initWidget$1
            @Override // com.seven.movie.commonservice.community.listener.AppBarStateChangeListener
            public void onStateChanged(@NotNull AppBarLayout appBarLayout, @NotNull AppBarStateChangeListener.State state) {
                Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
                Intrinsics.checkNotNullParameter(state, "state");
                if (CommunityTagDetailActivity.WhenMappings.$EnumSwitchMapping$0[state.ordinal()] != 1) {
                    ((ImageView) CommunityTagDetailActivity.this._$_findCachedViewById(C4334R.C4339id.iv_back)).setImageResource(C4053R.mipmap.common_nav_back_white);
                    CommunityTagDetailActivity.this.changeViewVisible(8);
                    ImmersionBar.with(CommunityTagDetailActivity.this).statusBarDarkFont(false).init();
                    return;
                }
                ((ImageView) CommunityTagDetailActivity.this._$_findCachedViewById(C4334R.C4339id.iv_back)).setImageResource(C4053R.mipmap.common_nav_back_black);
                CommunityTagDetailActivity.this.changeViewVisible(0);
                ImmersionBar.with(CommunityTagDetailActivity.this).statusBarDarkFont(true, 0.2f).init();
            }
        });
    }

    private final void initView() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "supportFragmentManager");
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "lifecycle");
        initViewPager(supportFragmentManager, lifecycle);
        ((ImageView) _$_findCachedViewById(C4334R.C4339id.iv_back)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.community.mvp.ui.activity.CommunityTagDetailActivity$initView$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommunityTagDetailActivity.this.onBackPressed();
            }
        });
        ((RoundTextView) _$_findCachedViewById(C4334R.C4339id.tv_post)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.community.mvp.ui.activity.CommunityTagDetailActivity$initView$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommunityTagDetailActivity communityTagDetailActivity = CommunityTagDetailActivity.this;
                CommunityTagDetailPresenter access$getMPresenter$p = CommunityTagDetailActivity.access$getMPresenter$p(communityTagDetailActivity);
                StartActivityUtils.communitySendPost(communityTagDetailActivity, access$getMPresenter$p != null ? access$getMPresenter$p.getTagList() : null);
            }
        });
        ((RoundTextView) _$_findCachedViewById(C4334R.C4339id.tv_right)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.community.mvp.ui.activity.CommunityTagDetailActivity$initView$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommunityTagDetailActivity communityTagDetailActivity = CommunityTagDetailActivity.this;
                CommunityTagDetailPresenter access$getMPresenter$p = CommunityTagDetailActivity.access$getMPresenter$p(communityTagDetailActivity);
                StartActivityUtils.communitySendPost(communityTagDetailActivity, access$getMPresenter$p != null ? access$getMPresenter$p.getTagList() : null);
            }
        });
    }

    public final void initViewPager(@NotNull FragmentManager manager, @NotNull Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.vpAdapter = new CommunityTagPageAdapter(manager, lifecycle);
    }

    @Override // android.app.Activity
    public void onActivityReenter(int i, @NotNull Intent data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.onActivityReenter(i, data);
        RankDataHelper.INSTANCE.putBundle(new Bundle(data.getExtras()));
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityTagDetailContract.View
    public void setPageData(@NotNull ArrayList<CommunityTagPageEntity> dataList, @NotNull TagDto tagDto) {
        boolean startsWith$default;
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(tagDto, "tagDto");
        ViewPager2 vp_community = (ViewPager2) _$_findCachedViewById(C4334R.C4339id.vp_community);
        Intrinsics.checkNotNullExpressionValue(vp_community, "vp_community");
        CommunityTagPageAdapter communityTagPageAdapter = this.vpAdapter;
        if (communityTagPageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpAdapter");
        }
        vp_community.setAdapter(communityTagPageAdapter);
        CommunityTagPageAdapter communityTagPageAdapter2 = this.vpAdapter;
        if (communityTagPageAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpAdapter");
        }
        communityTagPageAdapter2.initData(dataList);
        SmartTabLayout smartTabLayout = (SmartTabLayout) _$_findCachedViewById(C4334R.C4339id.stl_community_tab);
        if (smartTabLayout != null) {
            smartTabLayout.setViewPager((ViewPager2) _$_findCachedViewById(C4334R.C4339id.vp_community));
        }
        String tagName = tagDto.getTagName();
        startsWith$default = StringsKt__StringsJVMKt.startsWith$default(tagName, "#", false, 2, null);
        if (!startsWith$default) {
            tagName = '#' + tagName;
        }
        setMTitle(tagName);
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityTagDetailContract.View
    public void setTagData(@NotNull TagDetailRep tagData) {
        boolean startsWith$default;
        Intrinsics.checkNotNullParameter(tagData, "tagData");
        String tagContent = tagData.getTagContent();
        boolean z = true;
        if (tagContent == null || tagContent.length() == 0) {
            TextView tv_tag_sub_title = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_tag_sub_title);
            Intrinsics.checkNotNullExpressionValue(tv_tag_sub_title, "tv_tag_sub_title");
            tv_tag_sub_title.setVisibility(8);
        } else {
            TextView tv_tag_sub_title2 = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_tag_sub_title);
            Intrinsics.checkNotNullExpressionValue(tv_tag_sub_title2, "tv_tag_sub_title");
            tv_tag_sub_title2.setVisibility(0);
            TextView tv_tag_sub_title3 = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_tag_sub_title);
            Intrinsics.checkNotNullExpressionValue(tv_tag_sub_title3, "tv_tag_sub_title");
            tv_tag_sub_title3.setText(tagData.getTagContent());
        }
        String insidePath = tagData.getInsidePath();
        if (!(insidePath == null || insidePath.length() == 0)) {
            z = false;
        }
        if (!z) {
            String insidePath2 = tagData.getInsidePath();
            Intrinsics.checkNotNull(insidePath2);
            new HImageConfig(this).loadImg((ImageView) _$_findCachedViewById(C4334R.C4339id.iv_tag_image), insidePath2);
        }
        String tagName = tagData.getTagName();
        startsWith$default = StringsKt__StringsJVMKt.startsWith$default(tagName != null ? tagName : "", "#", false, 2, null);
        if (!startsWith$default) {
            tagName = '#' + tagName;
        } else if (tagName == null) {
            tagName = "";
        }
        setMTitle(tagName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void changeViewVisible(int i) {
        RoundTextView tv_right = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.tv_right);
        Intrinsics.checkNotNullExpressionValue(tv_right, "tv_right");
        tv_right.setVisibility(i);
        TextView tv_title = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_title);
        Intrinsics.checkNotNullExpressionValue(tv_title, "tv_title");
        tv_title.setVisibility(i);
        View tv_div = _$_findCachedViewById(C4334R.C4339id.tv_div);
        Intrinsics.checkNotNullExpressionValue(tv_div, "tv_div");
        tv_div.setVisibility(i);
    }

    private final void setMTitle(String str) {
        TextView tv_tag_title = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_tag_title);
        Intrinsics.checkNotNullExpressionValue(tv_tag_title, "tv_tag_title");
        tv_tag_title.setText(str);
        TextView tv_title = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_title);
        Intrinsics.checkNotNullExpressionValue(tv_title, "tv_title");
        tv_title.setText(str);
    }
}
