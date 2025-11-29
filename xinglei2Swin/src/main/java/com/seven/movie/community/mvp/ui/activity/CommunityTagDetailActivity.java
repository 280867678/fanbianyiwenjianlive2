package com.seven.movie.community.mvp.ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.viewpager2.widget.ViewPager2;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.flyco.roundview.RoundTextView;
import com.google.android.material.appbar.AppBarLayout;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonservice.community.bean.rep.TagDto;
import com.seven.movie.commonservice.search.bean.RankDataHelper;
import com.seven.movie.community.R;
import com.seven.movie.community.di.component.DaggerCommunityTagDetailComponent;
import com.seven.movie.community.di.module.CommunityTagDetailModule;
import com.seven.movie.community.mvp.contract.CommunityTagDetailContract$View;
import com.seven.movie.community.mvp.model.entity.CommunityTagPageEntity;
import com.seven.movie.community.mvp.model.entity.rep.TagDetailRep;
import com.seven.movie.community.mvp.presenter.CommunityTagDetailPresenter;
import com.seven.movie.community.mvp.ui.adapter.CommunityTagPageAdapter;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import me.jessyan.autosize.internal.CancelAdapt;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0014J\b\u0010\u0011\u001a\u00020\rH\u0014J\b\u0010\u0012\u001a\u00020\rH\u0002J\u0016\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\b\u0010\u0018\u001a\u00020\rH\u0014J\u0018\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J(\u0010 \u001a\u00020\r2\u0016\u0010!\u001a\u0012\u0012\u0004\u0012\u00020#0\"j\b\u0012\u0004\u0012\u00020#`$2\u0006\u0010%\u001a\u00020&H\u0016J\u0010\u0010'\u001a\u00020\r2\u0006\u0010(\u001a\u00020)H\u0016J\u0010\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020,H\u0016R\u001a\u0010\u0006\u001a\u00020\u0007X.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006-"}, d2 = {"Lcom/seven/movie/community/mvp/ui/activity/CommunityTagDetailActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/community/mvp/presenter/CommunityTagDetailPresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityTagDetailContract$View;", "Lme/jessyan/autosize/internal/CancelAdapt;", "()V", "vpAdapter", "Lcom/seven/movie/community/mvp/ui/adapter/CommunityTagPageAdapter;", "getVpAdapter", "()Lcom/seven/movie/community/mvp/ui/adapter/CommunityTagPageAdapter;", "setVpAdapter", "(Lcom/seven/movie/community/mvp/ui/adapter/CommunityTagPageAdapter;)V", "changeViewVisible", "", "visible", "", "getLayoutId", "initTitleBarView", "initView", "initViewPager", "manager", "Landroidx/fragment/app/FragmentManager;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "initWidget", "onActivityReenter", "resultCode", "data", "Landroid/content/Intent;", "setMTitle", "title", "", "setPageData", "dataList", "Ljava/util/ArrayList;", "Lcom/seven/movie/community/mvp/model/entity/CommunityTagPageEntity;", "Lkotlin/collections/ArrayList;", "tagDto", "Lcom/seven/movie/commonservice/community/bean/rep/TagDto;", "setTagData", "tagData", "Lcom/seven/movie/community/mvp/model/entity/rep/TagDetailRep;", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(path = "/community/CommunityTagDetailActivity")
public final class CommunityTagDetailActivity extends HLWBaseActivity<CommunityTagDetailPresenter> implements CommunityTagDetailContract$View, CancelAdapt {
    private HashMap _$_findViewCache;
    @NotNull
    public CommunityTagPageAdapter vpAdapter;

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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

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

    protected int getLayoutId() {
        return R.layout.activity_community_tag_detail;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    protected void initWidget() {
        super.initWidget();
        initView();
        ((AppBarLayout) _$_findCachedViewById(R.id.abl_layout)).addOnOffsetChangedListener(new CommunityTagDetailActivity$initWidget$1(this));
    }

    private final void initView() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "supportFragmentManager");
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "lifecycle");
        initViewPager(supportFragmentManager, lifecycle);
        ((ImageView) _$_findCachedViewById(R.id.iv_back)).setOnClickListener(new CommunityTagDetailActivity$initView$1(this));
        ((RoundTextView) _$_findCachedViewById(R.id.tv_post)).setOnClickListener(new CommunityTagDetailActivity$initView$2(this));
        ((RoundTextView) _$_findCachedViewById(R.id.tv_right)).setOnClickListener(new CommunityTagDetailActivity$initView$3(this));
    }

    public final void initViewPager(@NotNull FragmentManager fragmentManager, @NotNull Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(fragmentManager, ConstantUtils.BUNDLE_VALUE_MANAGER);
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.vpAdapter = new CommunityTagPageAdapter(fragmentManager, lifecycle);
    }

    public void onActivityReenter(int i, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "data");
        super.onActivityReenter(i, intent);
        RankDataHelper.INSTANCE.putBundle(new Bundle(intent.getExtras()));
    }

    public void setPageData(@NotNull ArrayList<CommunityTagPageEntity> arrayList, @NotNull TagDto tagDto) {
        Intrinsics.checkNotNullParameter(arrayList, "dataList");
        Intrinsics.checkNotNullParameter(tagDto, "tagDto");
        ViewPager2 viewPager2 = (ViewPager2) _$_findCachedViewById(R.id.vp_community);
        Intrinsics.checkNotNullExpressionValue(viewPager2, "vp_community");
        Adapter adapter = this.vpAdapter;
        String str = "vpAdapter";
        if (adapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        viewPager2.setAdapter(adapter);
        CommunityTagPageAdapter communityTagPageAdapter = this.vpAdapter;
        if (communityTagPageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        communityTagPageAdapter.initData(arrayList);
        SmartTabLayout smartTabLayout = (SmartTabLayout) _$_findCachedViewById(R.id.stl_community_tab);
        if (smartTabLayout != null) {
            smartTabLayout.setViewPager((ViewPager2) _$_findCachedViewById(R.id.vp_community));
        }
        arrayList = tagDto.getTagName();
        if (StringsKt.startsWith$default(arrayList, "#", null, 2, null) == null) {
            tagDto = new StringBuilder();
            tagDto.append('#');
            tagDto.append(arrayList);
            arrayList = tagDto.toString();
        }
        setMTitle(arrayList);
    }

    public void setTagData(@NotNull TagDetailRep tagDetailRep) {
        Object obj;
        String str;
        TextView textView;
        String str2;
        Intrinsics.checkNotNullParameter(tagDetailRep, "tagData");
        CharSequence tagContent = tagDetailRep.getTagContent();
        Object obj2 = 1;
        if (tagContent != null) {
            if (tagContent.length() != 0) {
                obj = null;
                str = "tv_tag_sub_title";
                if (obj == null) {
                    textView = (TextView) _$_findCachedViewById(R.id.tv_tag_sub_title);
                    Intrinsics.checkNotNullExpressionValue(textView, str);
                    textView.setVisibility(8);
                } else {
                    textView = (TextView) _$_findCachedViewById(R.id.tv_tag_sub_title);
                    Intrinsics.checkNotNullExpressionValue(textView, str);
                    textView.setVisibility(0);
                    textView = (TextView) _$_findCachedViewById(R.id.tv_tag_sub_title);
                    Intrinsics.checkNotNullExpressionValue(textView, str);
                    textView.setText(tagDetailRep.getTagContent());
                }
                tagContent = tagDetailRep.getInsidePath();
                if (tagContent != null) {
                    if (tagContent.length() == 0) {
                        obj2 = null;
                    }
                }
                if (obj2 == null) {
                    HImageConfig hImageConfig = new HImageConfig(this);
                    ImageView imageView = (ImageView) _$_findCachedViewById(R.id.iv_tag_image);
                    str = tagDetailRep.getInsidePath();
                    Intrinsics.checkNotNull(str);
                    hImageConfig.loadImg(imageView, str);
                }
                tagDetailRep = tagDetailRep.getTagName();
                str2 = "";
                if (StringsKt.startsWith$default(tagDetailRep == null ? tagDetailRep : str2, "#", false, 2, null)) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append('#');
                    stringBuilder.append(tagDetailRep);
                    tagDetailRep = stringBuilder.toString();
                } else if (tagDetailRep != null) {
                    tagDetailRep = str2;
                }
                setMTitle(tagDetailRep);
            }
        }
        obj = 1;
        str = "tv_tag_sub_title";
        if (obj == null) {
            textView = (TextView) _$_findCachedViewById(R.id.tv_tag_sub_title);
            Intrinsics.checkNotNullExpressionValue(textView, str);
            textView.setVisibility(0);
            textView = (TextView) _$_findCachedViewById(R.id.tv_tag_sub_title);
            Intrinsics.checkNotNullExpressionValue(textView, str);
            textView.setText(tagDetailRep.getTagContent());
        } else {
            textView = (TextView) _$_findCachedViewById(R.id.tv_tag_sub_title);
            Intrinsics.checkNotNullExpressionValue(textView, str);
            textView.setVisibility(8);
        }
        tagContent = tagDetailRep.getInsidePath();
        if (tagContent != null) {
            if (tagContent.length() == 0) {
                obj2 = null;
            }
        }
        if (obj2 == null) {
            HImageConfig hImageConfig2 = new HImageConfig(this);
            ImageView imageView2 = (ImageView) _$_findCachedViewById(R.id.iv_tag_image);
            str = tagDetailRep.getInsidePath();
            Intrinsics.checkNotNull(str);
            hImageConfig2.loadImg(imageView2, str);
        }
        tagDetailRep = tagDetailRep.getTagName();
        str2 = "";
        if (tagDetailRep == null) {
        }
        if (StringsKt.startsWith$default(tagDetailRep == null ? tagDetailRep : str2, "#", false, 2, null)) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append('#');
            stringBuilder2.append(tagDetailRep);
            tagDetailRep = stringBuilder2.toString();
        } else if (tagDetailRep != null) {
            tagDetailRep = str2;
        }
        setMTitle(tagDetailRep);
    }

    private final void changeViewVisible(int i) {
        RoundTextView roundTextView = (RoundTextView) _$_findCachedViewById(R.id.tv_right);
        Intrinsics.checkNotNullExpressionValue(roundTextView, "tv_right");
        roundTextView.setVisibility(i);
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_title");
        textView.setVisibility(i);
        View _$_findCachedViewById = _$_findCachedViewById(R.id.tv_div);
        Intrinsics.checkNotNullExpressionValue(_$_findCachedViewById, "tv_div");
        _$_findCachedViewById.setVisibility(i);
    }

    private final void setMTitle(String str) {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_tag_title);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_tag_title");
        textView.setText(str);
        textView = (TextView) _$_findCachedViewById(R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_title");
        textView.setText(str);
    }
}
