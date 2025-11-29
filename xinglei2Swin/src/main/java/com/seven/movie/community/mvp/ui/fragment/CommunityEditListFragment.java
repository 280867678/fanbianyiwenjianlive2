package com.seven.movie.community.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.flyco.roundview.RoundTextView;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.view.HEditListView;
import com.seven.movie.commonres.listener.RefreshTotalNumListener;
import com.seven.movie.commonres.recyclerview.PullToRefreshRecyclerView;
import com.seven.movie.commonres.utils.GridLayoutDecoration;
import com.seven.movie.commonsdk.core.RouterHub.CommunityComponent;
import com.seven.movie.community.R;
import com.seven.movie.community.di.component.DaggerCommunityEditListComponent;
import com.seven.movie.community.di.module.CommunityEditListModule;
import com.seven.movie.community.mvp.contract.CommunityEditListContract$View;
import com.seven.movie.community.mvp.presenter.CommunityEditListPresenter;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/community/CommunityEditListFragment")
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001#B\u0005¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\bJ\n\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0016J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0006\u0010\u0014\u001a\u00020\u0013J\u0012\u0010\u0015\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\bH\u0016J\u0016\u0010\u001a\u001a\u00020\u00132\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\u001cH\u0016J\u000e\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020\u0013H\u0016J\b\u0010\"\u001a\u00020\u0013H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/seven/movie/community/mvp/ui/fragment/CommunityEditListFragment;", "Lcom/seven/movie/common/base/HLWBasePageFragment;", "Lcom/seven/movie/community/mvp/presenter/CommunityEditListPresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityEditListContract$View;", "()V", "refreshListener", "Lcom/seven/movie/commonres/listener/RefreshTotalNumListener;", "getDataSize", "", "getRefreshTotalNumListener", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initWidget", "", "refreshList", "setData", "data", "", "setDataCount", "totalNum", "setEditOperation", "hEditHelper", "Lcom/seven/movie/common/helper/HEditHelper;", "setRefreshListener", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showDeleteSuccess", "showItemSelectState", "Companion", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityEditListFragment extends HLWBasePageFragment<CommunityEditListPresenter> implements CommunityEditListContract$View {
    public static final CommunityEditListFragment$Companion Companion = new CommunityEditListFragment$Companion(null);
    private HashMap _$_findViewCache;
    private RefreshTotalNumListener refreshListener;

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

    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerCommunityEditListComponent.builder().appComponent(appComponent).communityEditListModule(new CommunityEditListModule(this)).build().inject(this);
    }

    @NotNull
    public View initView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        layoutInflater = layoutInflater.inflate(R.layout.fragment_community_edit_list, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "inflater.inflate(R.layou…t_list, container, false)");
        return layoutInflater;
    }

    public void initWidget() {
        super.initWidget();
        PullToRefreshRecyclerView pullToRefreshRecyclerView = this.ptrRecyclerView;
        if (pullToRefreshRecyclerView != null) {
            pullToRefreshRecyclerView.addItemDecoration(new GridLayoutDecoration(0, 1, (int) DeviceUtils.dpToPixel(getContext(), 8.0f)));
        }
        ((RoundTextView) _$_findCachedViewById(R.id.tv_updata)).setOnClickListener(new CommunityEditListFragment$initWidget$1(this));
    }

    public void setEditOperation(@NotNull HEditHelper<Object> hEditHelper) {
        Intrinsics.checkNotNullParameter(hEditHelper, "hEditHelper");
        ((HEditListView) _$_findCachedViewById(R.id.helv_edit_view)).setEditOperation(hEditHelper);
    }

    public void showItemSelectState() {
        ((HEditListView) _$_findCachedViewById(R.id.helv_edit_view)).showSelectView();
    }

    @Nullable
    public RefreshTotalNumListener getRefreshTotalNumListener() {
        return this.refreshListener;
    }

    public void setDataCount(int i) {
        if (getArguments() == null) {
            setArguments(new Bundle());
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.putInt(CommunityComponent.ARGS_COMMUNITY_DATA_SIZE, i);
        }
    }

    public void showDeleteSuccess() {
        ((HEditListView) _$_findCachedViewById(R.id.helv_edit_view)).showEdit();
    }

    public final void setRefreshListener(@NotNull RefreshTotalNumListener refreshTotalNumListener) {
        Intrinsics.checkNotNullParameter(refreshTotalNumListener, "refreshListener");
        this.refreshListener = refreshTotalNumListener;
    }

    public final void refreshList() {
        CommunityEditListPresenter communityEditListPresenter = (CommunityEditListPresenter) this.mPresenter;
        if (communityEditListPresenter != null) {
            communityEditListPresenter.refreshList();
        }
    }

    public final int getDataSize() {
        BaseQuickAdapter baseQuickAdapter = this.mAdapter;
        Intrinsics.checkNotNullExpressionValue(baseQuickAdapter, "mAdapter");
        return baseQuickAdapter.getData().size();
    }

    public void setData(@Nullable Object obj) {
        if (obj != null) {
            obj = ((Boolean) obj).booleanValue();
            if (obj != null) {
                ((HEditListView) _$_findCachedViewById(R.id.helv_edit_view)).showEdit();
            } else {
                ((HEditListView) _$_findCachedViewById(R.id.helv_edit_view)).cancelEdit();
            }
            RoundTextView roundTextView = (RoundTextView) _$_findCachedViewById(R.id.tv_updata);
            Intrinsics.checkNotNullExpressionValue(roundTextView, "tv_updata");
            roundTextView.setVisibility(obj != null ? 8 : null);
        }
    }
}
