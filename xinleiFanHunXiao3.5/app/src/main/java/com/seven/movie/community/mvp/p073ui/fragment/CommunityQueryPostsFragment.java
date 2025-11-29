package com.seven.movie.community.mvp.p073ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.community.C4334R;
import com.seven.movie.community.mvp.contract.CommunityQueryPostsContract;
import com.seven.movie.community.mvp.p073ui.widget.CommunityPageView;
import com.seven.movie.community.mvp.presenter.CommunityQueryPostsPresenter;
import com.seven.movie.community.p072di.component.DaggerCommunityQueryPostsComponent;
import com.seven.movie.community.p072di.module.CommunityQueryPostsModule;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import me.jessyan.autosize.internal.CancelAdapt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = RouterHub.CommunityComponent.COMMUNITY_QUERY_POSTS)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001\u0019B\u0005¢\u0006\u0002\u0010\u0005J$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\u0012\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0014¨\u0006\u001a"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/fragment/CommunityQueryPostsFragment;", "Lcom/seven/movie/common/base/HLWBaseFragment;", "Lcom/seven/movie/community/mvp/presenter/CommunityQueryPostsPresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityQueryPostsContract$View;", "Lme/jessyan/autosize/internal/CancelAdapt;", "()V", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initWidget", "", "refreshData", "setData", "data", "", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "useEnterNewPage", "", "Companion", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.fragment.CommunityQueryPostsFragment */
/* loaded from: classes11.dex */
public final class CommunityQueryPostsFragment extends HLWBaseFragment<CommunityQueryPostsPresenter> implements CommunityQueryPostsContract.View, CancelAdapt {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;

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

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean useEnterNewPage() {
        return true;
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/fragment/CommunityQueryPostsFragment$Companion;", "", "()V", "newInstance", "Lcom/seven/movie/community/mvp/ui/fragment/CommunityQueryPostsFragment;", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.community.mvp.ui.fragment.CommunityQueryPostsFragment$Companion */
    /* loaded from: classes11.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CommunityQueryPostsFragment newInstance() {
            return new CommunityQueryPostsFragment();
        }
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerCommunityQueryPostsComponent.builder().appComponent(appComponent).communityQueryPostsModule(new CommunityQueryPostsModule(this)).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    @NotNull
    public View initView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View inflate = inflater.inflate(C4334R.C4341layout.fragment_community_query_posts, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflater.inflate(R.layou…_posts, container, false)");
        return inflate;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        Bundle it2 = getArguments();
        if (it2 == null) {
            return;
        }
        if (it2.getInt(EventBusHub.Community.QUERY_TYPE, 0) == 1) {
            ((CommunityPageView) _$_findCachedViewById(C4334R.C4339id.cpv_community_page_view)).showUserInfo(false);
            Intrinsics.checkNotNullExpressionValue(it2, "it");
            ((CommunityPageView) _$_findCachedViewById(C4334R.C4339id.cpv_community_page_view)).initData(it2, 3);
            return;
        }
        Intrinsics.checkNotNullExpressionValue(it2, "it");
        ((CommunityPageView) _$_findCachedViewById(C4334R.C4339id.cpv_community_page_view)).initData(it2, 4);
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityQueryPostsContract.View
    public void refreshData() {
        Bundle bundle = getArguments();
        if (bundle != null && bundle.getInt(EventBusHub.Community.QUERY_TYPE, 0) == 2) {
            Intrinsics.checkNotNullExpressionValue(bundle, "bundle");
            ((CommunityPageView) _$_findCachedViewById(C4334R.C4339id.cpv_community_page_view)).refreshData(bundle);
        }
    }
}
