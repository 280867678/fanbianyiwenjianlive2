package com.seven.movie.community.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonsdk.core.EventBusHub.Community;
import com.seven.movie.community.R;
import com.seven.movie.community.di.component.DaggerCommunityQueryPostsComponent;
import com.seven.movie.community.di.module.CommunityQueryPostsModule;
import com.seven.movie.community.mvp.contract.CommunityQueryPostsContract$View;
import com.seven.movie.community.mvp.presenter.CommunityQueryPostsPresenter;
import com.seven.movie.community.mvp.ui.widget.CommunityPageView;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import me.jessyan.autosize.internal.CancelAdapt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/community/CommunityQueryPostsFragment")
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001\u0019B\u0005¢\u0006\u0002\u0010\u0005J$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\u0012\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0014¨\u0006\u001a"}, d2 = {"Lcom/seven/movie/community/mvp/ui/fragment/CommunityQueryPostsFragment;", "Lcom/seven/movie/common/base/HLWBaseFragment;", "Lcom/seven/movie/community/mvp/presenter/CommunityQueryPostsPresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityQueryPostsContract$View;", "Lme/jessyan/autosize/internal/CancelAdapt;", "()V", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initWidget", "", "refreshData", "setData", "data", "", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "useEnterNewPage", "", "Companion", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityQueryPostsFragment extends HLWBaseFragment<CommunityQueryPostsPresenter> implements CommunityQueryPostsContract$View, CancelAdapt {
    public static final CommunityQueryPostsFragment$Companion Companion = new CommunityQueryPostsFragment$Companion(null);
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

    public void setData(@Nullable Object obj) {
    }

    protected boolean useEnterNewPage() {
        return true;
    }

    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerCommunityQueryPostsComponent.builder().appComponent(appComponent).communityQueryPostsModule(new CommunityQueryPostsModule(this)).build().inject(this);
    }

    @NotNull
    public View initView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        layoutInflater = layoutInflater.inflate(R.layout.fragment_community_query_posts, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "inflater.inflate(R.layou…_posts, container, false)");
        return layoutInflater;
    }

    public void initWidget() {
        super.initWidget();
        Bundle arguments = getArguments();
        if (arguments != null) {
            String str = "it";
            CommunityPageView communityPageView;
            if (arguments.getInt(Community.QUERY_TYPE, 0) == 1) {
                ((CommunityPageView) _$_findCachedViewById(R.id.cpv_community_page_view)).showUserInfo(false);
                communityPageView = (CommunityPageView) _$_findCachedViewById(R.id.cpv_community_page_view);
                Intrinsics.checkNotNullExpressionValue(arguments, str);
                communityPageView.initData(arguments, 3);
                return;
            }
            communityPageView = (CommunityPageView) _$_findCachedViewById(R.id.cpv_community_page_view);
            Intrinsics.checkNotNullExpressionValue(arguments, str);
            communityPageView.initData(arguments, 4);
        }
    }

    public void refreshData() {
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getInt(Community.QUERY_TYPE, 0) == 2) {
            CommunityPageView communityPageView = (CommunityPageView) _$_findCachedViewById(R.id.cpv_community_page_view);
            Intrinsics.checkNotNullExpressionValue(arguments, "bundle");
            communityPageView.refreshData(arguments);
        }
    }
}
