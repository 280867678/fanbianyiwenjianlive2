package com.seven.movie.community.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.common.helper.HEditNewHelper;
import com.seven.movie.common.view.HEditListView;
import com.seven.movie.common.view.HEditListView.IEditOperation;
import com.seven.movie.commonres.loading.Gloading.Holder;
import com.seven.movie.commonres.loading.LoadEntity;
import com.seven.movie.commonres.recyclerview.PullToRefreshRecyclerView;
import com.seven.movie.commonres.utils.GridLayoutDecoration;
import com.seven.movie.commonservice.cache.entity.ISessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.community.R;
import com.seven.movie.community.di.component.DaggerCommunityApplyMovieEditItemComponent;
import com.seven.movie.community.di.module.CommunityApplyMovieEditItemModule;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieEditItemContract$View;
import com.seven.movie.community.mvp.presenter.CommunityApplyMovieEditItemPresenter;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0006\u0010\u000b\u001a\u00020\u0006J\b\u0010\f\u001a\u00020\rH\u0014J\b\u0010\u000e\u001a\u00020\rH\u0014J$\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0017\u001a\u00020\rH\u0016J\u0006\u0010\u0018\u001a\u00020\rJ\u0012\u0010\u0019\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u0012\u0010\u001c\u001a\u00020\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0010\u0010\u001c\u001a\u00020\r2\b\u0010\u001f\u001a\u0004\u0018\u00010 J\u0010\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\rH\u0016J\b\u0010%\u001a\u00020\rH\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006&"}, d2 = {"Lcom/seven/movie/community/mvp/ui/fragment/CommunityApplyMovieEditItemFragment;", "Lcom/seven/movie/common/base/HLWBasePageFragment;", "Lcom/seven/movie/community/mvp/presenter/CommunityApplyMovieEditItemPresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieEditItemContract$View;", "()V", "type", "", "getType", "()I", "setType", "(I)V", "getDataSize", "initLoadingStatusViewIfNeed", "", "initTitleBarView", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initWidget", "refreshList", "setData", "data", "", "setEditOperation", "hEditHelper", "Lcom/seven/movie/common/helper/HEditNewHelper;", "editOperation", "Lcom/seven/movie/common/view/HEditListView$IEditOperation;", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showDeleteSuccess", "showItemSelectState", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityApplyMovieEditItemFragment extends HLWBasePageFragment<CommunityApplyMovieEditItemPresenter> implements CommunityApplyMovieEditItemContract$View {
    private HashMap _$_findViewCache;
    private int type;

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

    protected void initTitleBarView() {
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final int getType() {
        return this.type;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerCommunityApplyMovieEditItemComponent.builder().appComponent(appComponent).communityApplyMovieEditItemModule(new CommunityApplyMovieEditItemModule(this)).build().inject(this);
    }

    @NotNull
    public View initView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        layoutInflater = layoutInflater.inflate(R.layout.activity_community_apply_movie_edit_item, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "inflater.inflate(R.layou…t_item, container, false)");
        return layoutInflater;
    }

    public void setData(@Nullable Object obj) {
        if (obj != null) {
            obj = ((Boolean) obj).booleanValue();
            if (obj != null) {
                ((HEditListView) _$_findCachedViewById(R.id.helv_edit_view)).showEdit();
            } else {
                ((HEditListView) _$_findCachedViewById(R.id.helv_edit_view)).cancelEdit();
            }
            TextView textView = (TextView) _$_findCachedViewById(R.id.tv_updata);
            Intrinsics.checkNotNullExpressionValue(textView, "tv_updata");
            textView.setVisibility(obj != null ? 8 : null);
        }
    }

    public void initWidget() {
        super.initWidget();
        ((TextView) _$_findCachedViewById(R.id.tv_updata)).setOnClickListener(new CommunityApplyMovieEditItemFragment$initWidget$1(this, 1000));
        PullToRefreshRecyclerView pullToRefreshRecyclerView = this.ptrRecyclerView;
        int i = 0;
        if (pullToRefreshRecyclerView != null) {
            pullToRefreshRecyclerView.addItemDecoration(new GridLayoutDecoration(0, 1, (int) DeviceUtils.dpToPixel(getContext(), 8.0f)));
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_updata);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_updata");
        ISessionBrand iSessionBrand = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionBrand, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = iSessionBrand.getSessionBrand();
        Intrinsics.checkNotNull(sessionBrand);
        Intrinsics.checkNotNullExpressionValue(sessionBrand, "MMKVSessionManager.getDefault().sessionBrand!!");
        if (!sessionBrand.isVideoUpFlag()) {
            i = 8;
        }
        textView.setVisibility(i);
    }

    public final int getDataSize() {
        BaseQuickAdapter baseQuickAdapter = this.mAdapter;
        Intrinsics.checkNotNullExpressionValue(baseQuickAdapter, "mAdapter");
        return baseQuickAdapter.getData().size();
    }

    public final void refreshList() {
        CommunityApplyMovieEditItemPresenter communityApplyMovieEditItemPresenter = (CommunityApplyMovieEditItemPresenter) this.mPresenter;
        if (communityApplyMovieEditItemPresenter != null) {
            communityApplyMovieEditItemPresenter.refreshList();
        }
    }

    public final void setEditOperation(@Nullable IEditOperation iEditOperation) {
        if (iEditOperation != null) {
            ((HEditListView) _$_findCachedViewById(R.id.helv_edit_view)).setEditOperation(iEditOperation);
        }
    }

    public void showDeleteSuccess() {
        ((HEditListView) _$_findCachedViewById(R.id.helv_edit_view)).showEdit();
    }

    public void setEditOperation(@Nullable HEditNewHelper hEditNewHelper) {
        ((HEditListView) _$_findCachedViewById(R.id.helv_edit_view)).setEditOperation(hEditNewHelper);
    }

    public void showItemSelectState() {
        ((HEditListView) _$_findCachedViewById(R.id.helv_edit_view)).showSelectView();
    }

    protected void initLoadingStatusViewIfNeed() {
        super.initLoadingStatusViewIfNeed();
        int i = this.type;
        Holder holder;
        if (i == 0) {
            holder = this.mGloadingHolder;
            if (holder != null) {
                holder.withData(new LoadEntity("您还没有尚未结束片子"));
            }
        } else if (i == 1) {
            holder = this.mGloadingHolder;
            if (holder != null) {
                holder.withData(new LoadEntity("您还没有已结束片子"));
            }
        }
    }
}
