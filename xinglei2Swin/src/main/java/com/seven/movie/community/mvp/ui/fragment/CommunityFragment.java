package com.seven.movie.community.mvp.ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.viewpager2.widget.ViewPager2;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.appbar.AppBarLayout;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonsdk.core.RouterHub.ChatComponent;
import com.seven.movie.commonservice.ad.service.NoticePopManager;
import com.seven.movie.commonservice.im.service.IMBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.community.R;
import com.seven.movie.community.di.component.DaggerCommunityComponent;
import com.seven.movie.community.di.module.CommunityModule;
import com.seven.movie.community.mvp.contract.CommunityContract$View;
import com.seven.movie.community.mvp.model.entity.rep.CmtActivityArea;
import com.seven.movie.community.mvp.presenter.CommunityPresenter;
import com.seven.movie.community.mvp.ui.adapter.CommunityPageAdapter;
import com.seven.movie.community.mvp.ui.adapter.CommunityTagAdapter;
import com.seven.movie.community.mvp.ui.widget.listener.ICommunity;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@Route(path = "/community/CommunityFragment")
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 D2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002DEB\u0005¢\u0006\u0002\u0010\u0004J\u0006\u0010\u001a\u001a\u00020\u001bJ\b\u0010\u001c\u001a\u00020\u001bH\u0016J\u0016\u0010\u001d\u001a\u00020\u001b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002J\b\u0010!\u001a\u00020\u001bH\u0002J\u0018\u0010\"\u001a\u00020\u001b2\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u001fH\u0002J\b\u0010%\u001a\u00020\u001bH\u0014J\b\u0010&\u001a\u00020\u001bH\u0002J$\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\u0018\u0010.\u001a\u00020\u001b2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202H\u0002J\b\u00103\u001a\u00020\u001bH\u0016J&\u00104\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\b\u00105\u001a\u00020\u001bH\u0014J\b\u00106\u001a\u00020\u001bH\u0016J\b\u00107\u001a\u00020\rH\u0014J\u0010\u00108\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\rH\u0007J&\u00109\u001a\u00020\u001b2\u000e\u0010:\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u001f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0016J\u0012\u0010;\u001a\u00020\u001b2\b\u0010<\u001a\u0004\u0018\u00010=H\u0016J\u000e\u0010>\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010?\u001a\u00020\u001b2\u0006\u0010@\u001a\u00020AH\u0016J\u0010\u0010B\u001a\u00020\u001b2\u0006\u0010C\u001a\u00020\rH\u0014R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006F"}, d2 = {"Lcom/seven/movie/community/mvp/ui/fragment/CommunityFragment;", "Lcom/seven/movie/common/base/HLWBaseFragment;", "Lcom/seven/movie/community/mvp/presenter/CommunityPresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityContract$View;", "()V", "expendCallBack", "Lcom/seven/movie/community/mvp/ui/fragment/CommunityFragment$ExpendCallBack;", "isExpend", "", "()Z", "setExpend", "(Z)V", "position", "", "tagAdapter", "Lcom/seven/movie/community/mvp/ui/adapter/CommunityTagAdapter;", "getTagAdapter", "()Lcom/seven/movie/community/mvp/ui/adapter/CommunityTagAdapter;", "setTagAdapter", "(Lcom/seven/movie/community/mvp/ui/adapter/CommunityTagAdapter;)V", "vpAdapter", "Lcom/seven/movie/community/mvp/ui/adapter/CommunityPageAdapter;", "getVpAdapter", "()Lcom/seven/movie/community/mvp/ui/adapter/CommunityPageAdapter;", "setVpAdapter", "(Lcom/seven/movie/community/mvp/ui/adapter/CommunityPageAdapter;)V", "configStatus", "", "initImmersionBar", "initPageData", "pages", "", "", "initRecyclerView", "initTagData", "tags", "Lcom/seven/movie/community/mvp/model/entity/rep/CmtActivityArea;", "initTitleBarView", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initViewPager", "manager", "Landroidx/fragment/app/FragmentManager;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "initWidget", "onCreateView", "onLoadRetry", "onPageResume", "providerPageId", "scrollTopCommunity", "setActivityAreaData", "list", "setData", "data", "", "setExpendCallBack", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showNoticePop", "pageId", "Companion", "ExpendCallBack", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityFragment extends HLWBaseFragment<CommunityPresenter> implements CommunityContract$View {
    public static final CommunityFragment$Companion Companion = new CommunityFragment$Companion(null);
    private HashMap _$_findViewCache;
    private CommunityFragment$ExpendCallBack expendCallBack;
    private boolean isExpend = true;
    private int position;
    @NotNull
    public CommunityTagAdapter tagAdapter;
    @NotNull
    public CommunityPageAdapter vpAdapter;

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
        if (view == null) {
            view = getView();
            if (view == null) {
                return null;
            }
            view = view.findViewById(i);
            this._$_findViewCache.put(Integer.valueOf(i), view);
        }
        return view;
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    protected int providerPageId() {
        return 24;
    }

    public void setData(@Nullable Object obj) {
    }

    public final boolean isExpend() {
        return this.isExpend;
    }

    public final void setExpend(boolean z) {
        this.isExpend = z;
    }

    @NotNull
    public final CommunityTagAdapter getTagAdapter() {
        CommunityTagAdapter communityTagAdapter = this.tagAdapter;
        if (communityTagAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
        }
        return communityTagAdapter;
    }

    public final void setTagAdapter(@NotNull CommunityTagAdapter communityTagAdapter) {
        Intrinsics.checkNotNullParameter(communityTagAdapter, "<set-?>");
        this.tagAdapter = communityTagAdapter;
    }

    @NotNull
    public final CommunityPageAdapter getVpAdapter() {
        CommunityPageAdapter communityPageAdapter = this.vpAdapter;
        if (communityPageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpAdapter");
        }
        return communityPageAdapter;
    }

    public final void setVpAdapter(@NotNull CommunityPageAdapter communityPageAdapter) {
        Intrinsics.checkNotNullParameter(communityPageAdapter, "<set-?>");
        this.vpAdapter = communityPageAdapter;
    }

    public final void setExpendCallBack(@NotNull CommunityFragment$ExpendCallBack communityFragment$ExpendCallBack) {
        Intrinsics.checkNotNullParameter(communityFragment$ExpendCallBack, "expendCallBack");
        View _$_findCachedViewById = _$_findCachedViewById(R.id.v_status);
        Intrinsics.checkNotNullExpressionValue(_$_findCachedViewById, "v_status");
        _$_findCachedViewById.setVisibility(8);
        this.expendCallBack = communityFragment$ExpendCallBack;
    }

    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerCommunityComponent.builder().appComponent(appComponent).communityModule(new CommunityModule(this)).build().inject(this);
    }

    @NotNull
    public View initView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        layoutInflater = layoutInflater.inflate(R.layout.fragment_community, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "inflater.inflate(R.layou…munity, container, false)");
        return layoutInflater;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        layoutInflater = super.onCreateView(layoutInflater, viewGroup, bundle);
        viewGroup = this.contentLayout;
        bundle = getContext();
        Intrinsics.checkNotNull(bundle);
        viewGroup.setBackgroundColor(ContextCompat.getColor(bundle, R.color.white));
        return layoutInflater;
    }

    protected void initTitleBarView() {
        super.initTitleBarView();
    }

    public void initWidget() {
        super.initWidget();
        initView();
        ((ImageView) _$_findCachedViewById(R.id.iv_community_post)).setOnClickListener(new CommunityFragment$initWidget$1(this));
        ((AppBarLayout) _$_findCachedViewById(R.id.abl_layout_root)).addOnOffsetChangedListener(new CommunityFragment$initWidget$2(this));
    }

    public final void configStatus() {
        View _$_findCachedViewById;
        Context context;
        if (this.isExpend) {
            _$_findCachedViewById = _$_findCachedViewById(R.id.v_status);
            context = getContext();
            Intrinsics.checkNotNull(context);
            _$_findCachedViewById.setBackgroundColor(ContextCompat.getColor(context, R.color.color_bg_dark_2));
        } else {
            _$_findCachedViewById = _$_findCachedViewById(R.id.v_status);
            context = getContext();
            Intrinsics.checkNotNull(context);
            _$_findCachedViewById.setBackgroundColor(ContextCompat.getColor(context, R.color.white));
        }
        initImmersionBar();
        CommunityFragment$ExpendCallBack communityFragment$ExpendCallBack = this.expendCallBack;
        if (communityFragment$ExpendCallBack != null) {
            communityFragment$ExpendCallBack.callExpend(this.isExpend);
        }
    }

    private final void initView() {
        initRecyclerView();
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "lifecycle");
        initViewPager(childFragmentManager, lifecycle);
    }

    private final void initRecyclerView() {
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rv_community_tag);
        String str = "rv_community_tag";
        Intrinsics.checkNotNullExpressionValue(recyclerView, str);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.tagAdapter = new CommunityTagAdapter();
        BaseQuickAdapter baseQuickAdapter = this.tagAdapter;
        String str2 = "tagAdapter";
        if (baseQuickAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str2);
        }
        baseQuickAdapter.setOnItemChildClickListener(new CommunityFragment$initRecyclerView$1(this));
        recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rv_community_tag);
        Intrinsics.checkNotNullExpressionValue(recyclerView, str);
        Adapter adapter = this.tagAdapter;
        if (adapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str2);
        }
        recyclerView.setAdapter(adapter);
    }

    private final void initViewPager(FragmentManager fragmentManager, Lifecycle lifecycle) {
        this.vpAdapter = new CommunityPageAdapter(fragmentManager, lifecycle);
    }

    private final void initTagData(List<CmtActivityArea> list) {
        Object obj;
        BaseQuickAdapter baseQuickAdapter;
        Toolbar toolbar = (Toolbar) _$_findCachedViewById(R.id.toolbar_title);
        Intrinsics.checkNotNullExpressionValue(toolbar, "toolbar_title");
        int i = 0;
        if (list != null) {
            if (!list.isEmpty()) {
                obj = null;
                if (obj == null) {
                    this.isExpend = false;
                    i = 8;
                } else {
                    this.isExpend = true;
                    baseQuickAdapter = this.tagAdapter;
                    if (baseQuickAdapter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
                    }
                    baseQuickAdapter.setNewData(list);
                }
                toolbar.setVisibility(i);
                configStatus();
            }
        }
        obj = 1;
        if (obj == null) {
            this.isExpend = true;
            baseQuickAdapter = this.tagAdapter;
            if (baseQuickAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
            }
            baseQuickAdapter.setNewData(list);
        } else {
            this.isExpend = false;
            i = 8;
        }
        toolbar.setVisibility(i);
        configStatus();
    }

    private final void initPageData(List<String> list) {
        ViewPager2 viewPager2 = (ViewPager2) _$_findCachedViewById(R.id.vp_community);
        String str = "vp_community";
        Intrinsics.checkNotNullExpressionValue(viewPager2, str);
        Adapter adapter = this.vpAdapter;
        String str2 = "vpAdapter";
        if (adapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str2);
        }
        viewPager2.setAdapter(adapter);
        CommunityPageAdapter communityPageAdapter = this.vpAdapter;
        if (communityPageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str2);
        }
        communityPageAdapter.initData(list);
        SmartTabLayout smartTabLayout = (SmartTabLayout) _$_findCachedViewById(R.id.stl_community_tab);
        if (smartTabLayout != null) {
            smartTabLayout.setViewPager((ViewPager2) _$_findCachedViewById(R.id.vp_community));
        }
        ViewPager2 viewPager22 = (ViewPager2) _$_findCachedViewById(R.id.vp_community);
        Intrinsics.checkNotNullExpressionValue(viewPager22, str);
        viewPager22.setCurrentItem(1);
        ((SmartTabLayout) _$_findCachedViewById(R.id.stl_community_tab)).setOnPageChangeListener(new CommunityFragment$initPageData$1(this));
    }

    public void initImmersionBar() {
        super.initImmersionBar();
        if (this.isExpend) {
            this.mImmersionProxy.statusBarWhiteFont();
        } else {
            this.mImmersionProxy.statusBarDarkFont();
        }
    }

    @Subscriber(tag = "scroll_top_commnity")
    public final void scrollTopCommunity(int i) {
        i = this.vpAdapter;
        if (i == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("vpAdapter");
        }
        i = i.getFragmentMap();
        ViewPager2 viewPager2 = (ViewPager2) _$_findCachedViewById(R.id.vp_community);
        Intrinsics.checkNotNullExpressionValue(viewPager2, "vp_community");
        ICommunity iCommunity = (ICommunity) i.get(Integer.valueOf(viewPager2.getCurrentItem()));
        if (iCommunity != null) {
            iCommunity.fullScroll();
        }
    }

    public void onPageResume() {
        super.onPageResume();
        initImmersionBar();
    }

    protected void onLoadRetry() {
        super.onLoadRetry();
        CommunityPresenter communityPresenter = (CommunityPresenter) this.mPresenter;
        if (communityPresenter != null) {
            communityPresenter.initQueryActivityArea();
        }
    }

    public void setActivityAreaData(@Nullable List<CmtActivityArea> list, @NotNull List<String> list2) {
        Intrinsics.checkNotNullParameter(list2, "pages");
        initTagData(list);
        initPageData(list2);
    }

    protected void showNoticePop(int i) {
        ObjectRef objectRef = new ObjectRef();
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(ChatComponent.CHAT_BIZ_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…mponent.CHAT_BIZ_SERVICE)");
        objectRef.element = (IMBizService) convertServiceForUri;
        NoticePopManager.getInstance().pushPop(new CommunityFragment$showNoticePop$sayHelloListener$1(objectRef));
        super.showNoticePop(i);
    }
}
