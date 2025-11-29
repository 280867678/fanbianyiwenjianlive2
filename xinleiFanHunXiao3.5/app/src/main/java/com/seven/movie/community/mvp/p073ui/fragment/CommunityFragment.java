package com.seven.movie.community.mvp.p073ui.fragment;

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
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.android.material.appbar.AppBarLayout;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.community.listener.AppBarStateChangeListener;
import com.seven.movie.commonservice.dialog.service.NormalListener;
import com.seven.movie.commonservice.p069ad.service.NoticePopManager;
import com.seven.movie.commonservice.p071im.service.IMBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.community.C4334R;
import com.seven.movie.community.mvp.contract.CommunityContract;
import com.seven.movie.community.mvp.model.entity.rep.CmtActivityArea;
import com.seven.movie.community.mvp.p073ui.adapter.CommunityPageAdapter;
import com.seven.movie.community.mvp.p073ui.adapter.CommunityTagAdapter;
import com.seven.movie.community.mvp.p073ui.fragment.CommunityFragment;
import com.seven.movie.community.mvp.p073ui.widget.listener.ICommunity;
import com.seven.movie.community.mvp.presenter.CommunityPresenter;
import com.seven.movie.community.p072di.component.DaggerCommunityComponent;
import com.seven.movie.community.p072di.module.CommunityModule;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@Route(path = RouterHub.CommunityComponent.COMMUNITY_FRAGMENT)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 D2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002DEB\u0005¢\u0006\u0002\u0010\u0004J\u0006\u0010\u001a\u001a\u00020\u001bJ\b\u0010\u001c\u001a\u00020\u001bH\u0016J\u0016\u0010\u001d\u001a\u00020\u001b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002J\b\u0010!\u001a\u00020\u001bH\u0002J\u0018\u0010\"\u001a\u00020\u001b2\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u001fH\u0002J\b\u0010%\u001a\u00020\u001bH\u0014J\b\u0010&\u001a\u00020\u001bH\u0002J$\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\u0018\u0010.\u001a\u00020\u001b2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202H\u0002J\b\u00103\u001a\u00020\u001bH\u0016J&\u00104\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\b\u00105\u001a\u00020\u001bH\u0014J\b\u00106\u001a\u00020\u001bH\u0016J\b\u00107\u001a\u00020\rH\u0014J\u0010\u00108\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\rH\u0007J&\u00109\u001a\u00020\u001b2\u000e\u0010:\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u001f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0016J\u0012\u0010;\u001a\u00020\u001b2\b\u0010<\u001a\u0004\u0018\u00010=H\u0016J\u000e\u0010>\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010?\u001a\u00020\u001b2\u0006\u0010@\u001a\u00020AH\u0016J\u0010\u0010B\u001a\u00020\u001b2\u0006\u0010C\u001a\u00020\rH\u0014R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006F"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/fragment/CommunityFragment;", "Lcom/seven/movie/common/base/HLWBaseFragment;", "Lcom/seven/movie/community/mvp/presenter/CommunityPresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityContract$View;", "()V", "expendCallBack", "Lcom/seven/movie/community/mvp/ui/fragment/CommunityFragment$ExpendCallBack;", "isExpend", "", "()Z", "setExpend", "(Z)V", "position", "", "tagAdapter", "Lcom/seven/movie/community/mvp/ui/adapter/CommunityTagAdapter;", "getTagAdapter", "()Lcom/seven/movie/community/mvp/ui/adapter/CommunityTagAdapter;", "setTagAdapter", "(Lcom/seven/movie/community/mvp/ui/adapter/CommunityTagAdapter;)V", "vpAdapter", "Lcom/seven/movie/community/mvp/ui/adapter/CommunityPageAdapter;", "getVpAdapter", "()Lcom/seven/movie/community/mvp/ui/adapter/CommunityPageAdapter;", "setVpAdapter", "(Lcom/seven/movie/community/mvp/ui/adapter/CommunityPageAdapter;)V", "configStatus", "", "initImmersionBar", "initPageData", "pages", "", "", "initRecyclerView", "initTagData", "tags", "Lcom/seven/movie/community/mvp/model/entity/rep/CmtActivityArea;", "initTitleBarView", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initViewPager", ConstantUtils.BUNDLE_VALUE_MANAGER, "Landroidx/fragment/app/FragmentManager;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "initWidget", "onCreateView", "onLoadRetry", "onPageResume", "providerPageId", "scrollTopCommunity", "setActivityAreaData", "list", "setData", "data", "", "setExpendCallBack", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showNoticePop", "pageId", "Companion", "ExpendCallBack", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.fragment.CommunityFragment */
/* loaded from: classes.dex */
public final class CommunityFragment extends HLWBaseFragment<CommunityPresenter> implements CommunityContract.View {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;
    private ExpendCallBack expendCallBack;
    private boolean isExpend = true;
    private int position;
    @NotNull
    public CommunityTagAdapter tagAdapter;
    @NotNull
    public CommunityPageAdapter vpAdapter;

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/fragment/CommunityFragment$ExpendCallBack;", "", "callExpend", "", "isExpend", "", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.community.mvp.ui.fragment.CommunityFragment$ExpendCallBack */
    /* loaded from: classes11.dex */
    public interface ExpendCallBack {
        void callExpend(boolean z);
    }

    @Metadata(m106bv = {1, 0, 3}, m103k = 3, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.community.mvp.ui.fragment.CommunityFragment$WhenMappings */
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
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public int providerPageId() {
        return 24;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/fragment/CommunityFragment$Companion;", "", "()V", "newInstance", "Lcom/seven/movie/community/mvp/ui/fragment/CommunityFragment;", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.community.mvp.ui.fragment.CommunityFragment$Companion */
    /* loaded from: classes11.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CommunityFragment newInstance() {
            return new CommunityFragment();
        }
    }

    public static final /* synthetic */ CommunityPresenter access$getMPresenter$p(CommunityFragment communityFragment) {
        return (CommunityPresenter) communityFragment.mPresenter;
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

    public final void setExpendCallBack(@NotNull ExpendCallBack expendCallBack) {
        Intrinsics.checkNotNullParameter(expendCallBack, "expendCallBack");
        View v_status = _$_findCachedViewById(C4334R.C4339id.v_status);
        Intrinsics.checkNotNullExpressionValue(v_status, "v_status");
        v_status.setVisibility(8);
        this.expendCallBack = expendCallBack;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerCommunityComponent.builder().appComponent(appComponent).communityModule(new CommunityModule(this)).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    @NotNull
    public View initView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View inflate = inflater.inflate(C4334R.C4341layout.fragment_community, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflater.inflate(R.layou…munity, container, false)");
        return inflate;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View onCreateView = super.onCreateView(inflater, viewGroup, bundle);
        View view = this.contentLayout;
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        view.setBackgroundColor(ContextCompat.getColor(context, C4334R.C4337color.white));
        return onCreateView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
        super.initTitleBarView();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        initView();
        ((ImageView) _$_findCachedViewById(C4334R.C4339id.iv_community_post)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.community.mvp.ui.fragment.CommunityFragment$initWidget$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i;
                i = CommunityFragment.this.position;
                if (i == 4) {
                    StartActivityUtils.communitySendPost(CommunityFragment.this.getActivity(), null, "成为【SVIP】即可发布求片帖子", 1);
                } else {
                    StartActivityUtils.communitySendPost(CommunityFragment.this.getActivity());
                }
            }
        });
        ((AppBarLayout) _$_findCachedViewById(C4334R.C4339id.abl_layout_root)).addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) new AppBarStateChangeListener() { // from class: com.seven.movie.community.mvp.ui.fragment.CommunityFragment$initWidget$2
            @Override // com.seven.movie.commonservice.community.listener.AppBarStateChangeListener
            public void onStateChanged(@NotNull AppBarLayout appBarLayout, @NotNull AppBarStateChangeListener.State state) {
                Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
                Intrinsics.checkNotNullParameter(state, "state");
                Toolbar toolbar_title = (Toolbar) CommunityFragment.this._$_findCachedViewById(C4334R.C4339id.toolbar_title);
                Intrinsics.checkNotNullExpressionValue(toolbar_title, "toolbar_title");
                if (toolbar_title.getVisibility() != 0) {
                    return;
                }
                if (CommunityFragment.WhenMappings.$EnumSwitchMapping$0[state.ordinal()] != 1) {
                    CommunityFragment.this.setExpend(true);
                    CommunityFragment.this.configStatus();
                    return;
                }
                CommunityFragment.this.setExpend(false);
                CommunityFragment.this.configStatus();
            }
        });
    }

    public final void configStatus() {
        if (this.isExpend) {
            View _$_findCachedViewById = _$_findCachedViewById(C4334R.C4339id.v_status);
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            _$_findCachedViewById.setBackgroundColor(ContextCompat.getColor(context, C4334R.C4337color.color_bg_dark_2));
        } else {
            View _$_findCachedViewById2 = _$_findCachedViewById(C4334R.C4339id.v_status);
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2);
            _$_findCachedViewById2.setBackgroundColor(ContextCompat.getColor(context2, C4334R.C4337color.white));
        }
        initImmersionBar();
        ExpendCallBack expendCallBack = this.expendCallBack;
        if (expendCallBack != null) {
            expendCallBack.callExpend(this.isExpend);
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
        RecyclerView rv_community_tag = (RecyclerView) _$_findCachedViewById(C4334R.C4339id.rv_community_tag);
        Intrinsics.checkNotNullExpressionValue(rv_community_tag, "rv_community_tag");
        rv_community_tag.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.tagAdapter = new CommunityTagAdapter();
        CommunityTagAdapter communityTagAdapter = this.tagAdapter;
        if (communityTagAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
        }
        communityTagAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.seven.movie.community.mvp.ui.fragment.CommunityFragment$initRecyclerView$1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
                CommunityPresenter access$getMPresenter$p = CommunityFragment.access$getMPresenter$p(CommunityFragment.this);
                if (access$getMPresenter$p == null) {
                    return;
                }
                if (baseQuickAdapter != null) {
                    access$getMPresenter$p.onItemClickListener(baseQuickAdapter, i);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.chad.library.adapter.base.BaseQuickAdapter<com.seven.movie.community.mvp.model.entity.rep.CmtActivityArea, com.chad.library.adapter.base.BaseViewHolder>");
            }
        });
        RecyclerView rv_community_tag2 = (RecyclerView) _$_findCachedViewById(C4334R.C4339id.rv_community_tag);
        Intrinsics.checkNotNullExpressionValue(rv_community_tag2, "rv_community_tag");
        CommunityTagAdapter communityTagAdapter2 = this.tagAdapter;
        if (communityTagAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
        }
        rv_community_tag2.setAdapter(communityTagAdapter2);
    }

    private final void initViewPager(FragmentManager fragmentManager, Lifecycle lifecycle) {
        this.vpAdapter = new CommunityPageAdapter(fragmentManager, lifecycle);
    }

    private final void initTagData(List<CmtActivityArea> list) {
        Toolbar toolbar_title = (Toolbar) _$_findCachedViewById(C4334R.C4339id.toolbar_title);
        Intrinsics.checkNotNullExpressionValue(toolbar_title, "toolbar_title");
        int i = 0;
        if (list == null || list.isEmpty()) {
            this.isExpend = false;
            i = 8;
        } else {
            this.isExpend = true;
            CommunityTagAdapter communityTagAdapter = this.tagAdapter;
            if (communityTagAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
            }
            communityTagAdapter.setNewData(list);
        }
        toolbar_title.setVisibility(i);
        configStatus();
    }

    private final void initPageData(List<String> list) {
        ViewPager2 vp_community = (ViewPager2) _$_findCachedViewById(C4334R.C4339id.vp_community);
        Intrinsics.checkNotNullExpressionValue(vp_community, "vp_community");
        CommunityPageAdapter communityPageAdapter = this.vpAdapter;
        if (communityPageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpAdapter");
        }
        vp_community.setAdapter(communityPageAdapter);
        CommunityPageAdapter communityPageAdapter2 = this.vpAdapter;
        if (communityPageAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpAdapter");
        }
        communityPageAdapter2.initData(list);
        SmartTabLayout smartTabLayout = (SmartTabLayout) _$_findCachedViewById(C4334R.C4339id.stl_community_tab);
        if (smartTabLayout != null) {
            smartTabLayout.setViewPager((ViewPager2) _$_findCachedViewById(C4334R.C4339id.vp_community));
        }
        ViewPager2 vp_community2 = (ViewPager2) _$_findCachedViewById(C4334R.C4339id.vp_community);
        Intrinsics.checkNotNullExpressionValue(vp_community2, "vp_community");
        vp_community2.setCurrentItem(1);
        ((SmartTabLayout) _$_findCachedViewById(C4334R.C4339id.stl_community_tab)).setOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.seven.movie.community.mvp.ui.fragment.CommunityFragment$initPageData$1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                CommunityFragment.this.position = i;
            }
        });
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.seven.movie.common.base.ImmersionOwner
    public void initImmersionBar() {
        super.initImmersionBar();
        if (this.isExpend) {
            this.mImmersionProxy.statusBarWhiteFont();
        } else {
            this.mImmersionProxy.statusBarDarkFont();
        }
    }

    @Subscriber(tag = EventBusHub.MAIN.SCROLL_TOP_COMMNITY)
    public final void scrollTopCommunity(int i) {
        CommunityPageAdapter communityPageAdapter = this.vpAdapter;
        if (communityPageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpAdapter");
        }
        Map<Integer, ICommunity> fragmentMap = communityPageAdapter.getFragmentMap();
        ViewPager2 vp_community = (ViewPager2) _$_findCachedViewById(C4334R.C4339id.vp_community);
        Intrinsics.checkNotNullExpressionValue(vp_community, "vp_community");
        ICommunity iCommunity = fragmentMap.get(Integer.valueOf(vp_community.getCurrentItem()));
        if (iCommunity != null) {
            iCommunity.fullScroll();
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.seven.movie.common.base.ImmersionOwner
    public void onPageResume() {
        super.onPageResume();
        initImmersionBar();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void onLoadRetry() {
        super.onLoadRetry();
        CommunityPresenter communityPresenter = (CommunityPresenter) this.mPresenter;
        if (communityPresenter != null) {
            communityPresenter.initQueryActivityArea();
        }
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityContract.View
    public void setActivityAreaData(@Nullable List<CmtActivityArea> list, @NotNull List<String> pages) {
        Intrinsics.checkNotNullParameter(pages, "pages");
        initTagData(list);
        initPageData(pages);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, com.seven.movie.commonservice.im.service.IMBizService] */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void showNoticePop(int i) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(RouterHub.ChatComponent.CHAT_BIZ_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…mponent.CHAT_BIZ_SERVICE)");
        objectRef.element = (IMBizService) convertServiceForUri;
        NoticePopManager.getInstance().pushPop(new NormalListener() { // from class: com.seven.movie.community.mvp.ui.fragment.CommunityFragment$showNoticePop$sayHelloListener$1
            @Override // com.seven.movie.commonservice.dialog.service.NormalListener
            public final void onClick() {
                ((IMBizService) Ref.ObjectRef.this.element).sayHello();
            }
        });
        super.showNoticePop(i);
    }
}
