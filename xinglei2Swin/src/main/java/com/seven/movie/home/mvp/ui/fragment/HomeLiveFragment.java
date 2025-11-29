package com.seven.movie.home.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.utils.GridLayoutDecoration;
import com.seven.movie.home.R;
import com.seven.movie.home.di.component.DaggerHomeLiveComponent;
import com.seven.movie.home.di.module.HomeLiveModule;
import com.seven.movie.home.mvp.contract.HomeLiveContract$View;
import com.seven.movie.home.mvp.presenter.HomeLivePresenter;
import com.seven.movie.home.mvp.ui.adapter.live.LiveMultiTypeAdapter;
import com.seven.movie.home.mvp.ui.view.DispatchEventRecyclerView;
import com.seven.movie.home.mvp.ui.view.IDispatch;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001,B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010\u0014\u001a\u00020\u0015H\u0016J$\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0015H\u0016J&\u0010\u001f\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010 \u001a\u00020!H\u0016J\u0012\u0010\"\u001a\u00020\u00152\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\u0016\u0010%\u001a\u00020\u00152\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0016J\u0010\u0010)\u001a\u00020\u00152\u0006\u0010*\u001a\u00020+H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006-"}, d2 = {"Lcom/seven/movie/home/mvp/ui/fragment/HomeLiveFragment;", "Lcom/seven/movie/common/base/HLWBaseFragment;", "Lcom/seven/movie/home/mvp/presenter/HomeLivePresenter;", "Lcom/seven/movie/home/mvp/contract/HomeLiveContract$View;", "Lcom/seven/movie/home/mvp/ui/view/IDispatch;", "()V", "dataReady", "", "decoration", "Lcom/seven/movie/commonres/utils/GridLayoutDecoration;", "getDecoration", "()Lcom/seven/movie/commonres/utils/GridLayoutDecoration;", "setDecoration", "(Lcom/seven/movie/commonres/utils/GridLayoutDecoration;)V", "homeLiveAdapter", "Lcom/seven/movie/home/mvp/ui/adapter/live/LiveMultiTypeAdapter;", "getHomeLiveAdapter", "()Lcom/seven/movie/home/mvp/ui/adapter/live/LiveMultiTypeAdapter;", "setHomeLiveAdapter", "(Lcom/seven/movie/home/mvp/ui/adapter/live/LiveMultiTypeAdapter;)V", "initPosition", "", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initWidget", "onCreateView", "provideFragment", "Landroidx/fragment/app/Fragment;", "setData", "data", "", "setLiveList", "it", "", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "Companion", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class HomeLiveFragment extends HLWBaseFragment<HomeLivePresenter> implements HomeLiveContract$View, IDispatch {
    public static final HomeLiveFragment$Companion Companion = new HomeLiveFragment$Companion(null);
    private HashMap _$_findViewCache;
    private boolean dataReady;
    @Nullable
    private GridLayoutDecoration decoration;
    @NotNull
    public LiveMultiTypeAdapter homeLiveAdapter;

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

    @NotNull
    public Fragment provideFragment() {
        return this;
    }

    public void setData(@Nullable Object obj) {
    }

    @NotNull
    public final LiveMultiTypeAdapter getHomeLiveAdapter() {
        LiveMultiTypeAdapter liveMultiTypeAdapter = this.homeLiveAdapter;
        if (liveMultiTypeAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("homeLiveAdapter");
        }
        return liveMultiTypeAdapter;
    }

    public final void setHomeLiveAdapter(@NotNull LiveMultiTypeAdapter liveMultiTypeAdapter) {
        Intrinsics.checkNotNullParameter(liveMultiTypeAdapter, "<set-?>");
        this.homeLiveAdapter = liveMultiTypeAdapter;
    }

    @Nullable
    public final GridLayoutDecoration getDecoration() {
        return this.decoration;
    }

    public final void setDecoration(@Nullable GridLayoutDecoration gridLayoutDecoration) {
        this.decoration = gridLayoutDecoration;
    }

    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerHomeLiveComponent.builder().appComponent(appComponent).homeLiveModule(new HomeLiveModule(this)).build().inject(this);
    }

    @NotNull
    public View initView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        layoutInflater = layoutInflater.inflate(R.layout.fragment_home_live, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "inflater.inflate(R.layou…e_live, container, false)");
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

    public void initWidget() {
        super.initWidget();
        DispatchEventRecyclerView dispatchEventRecyclerView = (DispatchEventRecyclerView) _$_findCachedViewById(R.id.recycler_view);
        String str = "recycler_view";
        Intrinsics.checkNotNullExpressionValue(dispatchEventRecyclerView, str);
        dispatchEventRecyclerView.setLayoutManager(new GridLayoutManager(getContext(), 12));
        int dpToPixel = (int) DeviceUtils.dpToPixel(getContext(), 8.0f);
        this.decoration = new GridLayoutDecoration(dpToPixel, 12, dpToPixel);
        GridLayoutDecoration gridLayoutDecoration = this.decoration;
        if (gridLayoutDecoration != null) {
            gridLayoutDecoration.setLog(true);
        }
        ItemDecoration itemDecoration = this.decoration;
        if (itemDecoration != null) {
            DispatchEventRecyclerView dispatchEventRecyclerView2 = (DispatchEventRecyclerView) _$_findCachedViewById(R.id.recycler_view);
            Intrinsics.checkNotNullExpressionValue(dispatchEventRecyclerView2, str);
            if (dispatchEventRecyclerView2.getItemDecorationCount() == 0) {
                ((DispatchEventRecyclerView) _$_findCachedViewById(R.id.recycler_view)).addItemDecoration(itemDecoration);
            }
        }
        this.homeLiveAdapter = new LiveMultiTypeAdapter();
        BaseQuickAdapter baseQuickAdapter = this.homeLiveAdapter;
        str = "homeLiveAdapter";
        if (baseQuickAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        baseQuickAdapter.bindToRecyclerView((DispatchEventRecyclerView) _$_findCachedViewById(R.id.recycler_view));
        baseQuickAdapter = this.homeLiveAdapter;
        if (baseQuickAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        baseQuickAdapter.setOnItemChildClickListener(new HomeLiveFragment$initWidget$2(this));
    }

    public void setLiveList(@NotNull List<MultiTypeItem> list) {
        Intrinsics.checkNotNullParameter(list, "it");
        GridLayoutDecoration gridLayoutDecoration = this.decoration;
        if (gridLayoutDecoration != null) {
            gridLayoutDecoration.reset();
        }
        BaseQuickAdapter baseQuickAdapter = this.homeLiveAdapter;
        if (baseQuickAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("homeLiveAdapter");
        }
        baseQuickAdapter.setNewData(list);
        this.dataReady = true;
    }

    public void initPosition() {
        if (this.dataReady) {
            DispatchEventRecyclerView dispatchEventRecyclerView = (DispatchEventRecyclerView) _$_findCachedViewById(R.id.recycler_view);
            if (dispatchEventRecyclerView != null) {
                dispatchEventRecyclerView.scrollToPosition(0);
            }
        }
    }
}
