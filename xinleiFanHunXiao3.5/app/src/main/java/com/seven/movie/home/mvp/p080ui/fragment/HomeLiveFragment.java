package com.seven.movie.home.mvp.p080ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.utils.GridLayoutDecoration;
import com.seven.movie.home.C4541R;
import com.seven.movie.home.mvp.contract.HomeLiveContract;
import com.seven.movie.home.mvp.p080ui.adapter.live.LiveMultiTypeAdapter;
import com.seven.movie.home.mvp.p080ui.view.DispatchEventRecyclerView;
import com.seven.movie.home.mvp.p080ui.view.IDispatch;
import com.seven.movie.home.mvp.presenter.HomeLivePresenter;
import com.seven.movie.home.p079di.component.DaggerHomeLiveComponent;
import com.seven.movie.home.p079di.module.HomeLiveModule;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001,B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010\u0014\u001a\u00020\u0015H\u0016J$\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0015H\u0016J&\u0010\u001f\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010 \u001a\u00020!H\u0016J\u0012\u0010\"\u001a\u00020\u00152\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\u0016\u0010%\u001a\u00020\u00152\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0016J\u0010\u0010)\u001a\u00020\u00152\u0006\u0010*\u001a\u00020+H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006-"}, m104d2 = {"Lcom/seven/movie/home/mvp/ui/fragment/HomeLiveFragment;", "Lcom/seven/movie/common/base/HLWBaseFragment;", "Lcom/seven/movie/home/mvp/presenter/HomeLivePresenter;", "Lcom/seven/movie/home/mvp/contract/HomeLiveContract$View;", "Lcom/seven/movie/home/mvp/ui/view/IDispatch;", "()V", "dataReady", "", "decoration", "Lcom/seven/movie/commonres/utils/GridLayoutDecoration;", "getDecoration", "()Lcom/seven/movie/commonres/utils/GridLayoutDecoration;", "setDecoration", "(Lcom/seven/movie/commonres/utils/GridLayoutDecoration;)V", "homeLiveAdapter", "Lcom/seven/movie/home/mvp/ui/adapter/live/LiveMultiTypeAdapter;", "getHomeLiveAdapter", "()Lcom/seven/movie/home/mvp/ui/adapter/live/LiveMultiTypeAdapter;", "setHomeLiveAdapter", "(Lcom/seven/movie/home/mvp/ui/adapter/live/LiveMultiTypeAdapter;)V", "initPosition", "", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initWidget", "onCreateView", "provideFragment", "Landroidx/fragment/app/Fragment;", "setData", "data", "", "setLiveList", "it", "", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "Companion", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.home.mvp.ui.fragment.HomeLiveFragment */
/* loaded from: classes12.dex */
public final class HomeLiveFragment extends HLWBaseFragment<HomeLivePresenter> implements HomeLiveContract.View, IDispatch {
    public static final Companion Companion = new Companion(null);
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

    @Override // com.seven.movie.home.mvp.p080ui.view.IDispatch
    @NotNull
    public Fragment provideFragment() {
        return this;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m104d2 = {"Lcom/seven/movie/home/mvp/ui/fragment/HomeLiveFragment$Companion;", "", "()V", "newInstance", "Lcom/seven/movie/home/mvp/ui/fragment/HomeLiveFragment;", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.home.mvp.ui.fragment.HomeLiveFragment$Companion */
    /* loaded from: classes12.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final HomeLiveFragment newInstance() {
            return new HomeLiveFragment();
        }
    }

    public static final /* synthetic */ HomeLivePresenter access$getMPresenter$p(HomeLiveFragment homeLiveFragment) {
        return (HomeLivePresenter) homeLiveFragment.mPresenter;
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

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerHomeLiveComponent.builder().appComponent(appComponent).homeLiveModule(new HomeLiveModule(this)).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    @NotNull
    public View initView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View inflate = inflater.inflate(C4541R.C4548layout.fragment_home_live, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflater.inflate(R.layou…e_live, container, false)");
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
        view.setBackgroundColor(ContextCompat.getColor(context, C4541R.C4544color.white));
        return onCreateView;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        DispatchEventRecyclerView recycler_view = (DispatchEventRecyclerView) _$_findCachedViewById(C4541R.C4546id.recycler_view);
        Intrinsics.checkNotNullExpressionValue(recycler_view, "recycler_view");
        recycler_view.setLayoutManager(new GridLayoutManager(getContext(), 12));
        int dpToPixel = (int) DeviceUtils.dpToPixel(getContext(), 8.0f);
        this.decoration = new GridLayoutDecoration(dpToPixel, 12, dpToPixel);
        GridLayoutDecoration gridLayoutDecoration = this.decoration;
        if (gridLayoutDecoration != null) {
            gridLayoutDecoration.setLog(true);
        }
        GridLayoutDecoration gridLayoutDecoration2 = this.decoration;
        if (gridLayoutDecoration2 != null) {
            DispatchEventRecyclerView recycler_view2 = (DispatchEventRecyclerView) _$_findCachedViewById(C4541R.C4546id.recycler_view);
            Intrinsics.checkNotNullExpressionValue(recycler_view2, "recycler_view");
            if (recycler_view2.getItemDecorationCount() == 0) {
                ((DispatchEventRecyclerView) _$_findCachedViewById(C4541R.C4546id.recycler_view)).addItemDecoration(gridLayoutDecoration2);
            }
        }
        this.homeLiveAdapter = new LiveMultiTypeAdapter();
        LiveMultiTypeAdapter liveMultiTypeAdapter = this.homeLiveAdapter;
        if (liveMultiTypeAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("homeLiveAdapter");
        }
        liveMultiTypeAdapter.bindToRecyclerView((DispatchEventRecyclerView) _$_findCachedViewById(C4541R.C4546id.recycler_view));
        LiveMultiTypeAdapter liveMultiTypeAdapter2 = this.homeLiveAdapter;
        if (liveMultiTypeAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("homeLiveAdapter");
        }
        liveMultiTypeAdapter2.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.seven.movie.home.mvp.ui.fragment.HomeLiveFragment$initWidget$2
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
                HomeLivePresenter access$getMPresenter$p = HomeLiveFragment.access$getMPresenter$p(HomeLiveFragment.this);
                if (access$getMPresenter$p == null) {
                    return;
                }
                if (baseQuickAdapter != null) {
                    Intrinsics.checkNotNullExpressionValue(view, "view");
                    access$getMPresenter$p.onItemClick(baseQuickAdapter, view, i);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.chad.library.adapter.base.BaseQuickAdapter<com.seven.movie.commonres.adapter.multihelper.MultiTypeItem, com.chad.library.adapter.base.BaseViewHolder>");
            }
        });
    }

    @Override // com.seven.movie.home.mvp.contract.HomeLiveContract.View
    public void setLiveList(@NotNull List<MultiTypeItem> it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        GridLayoutDecoration gridLayoutDecoration = this.decoration;
        if (gridLayoutDecoration != null) {
            gridLayoutDecoration.reset();
        }
        LiveMultiTypeAdapter liveMultiTypeAdapter = this.homeLiveAdapter;
        if (liveMultiTypeAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("homeLiveAdapter");
        }
        liveMultiTypeAdapter.setNewData(it2);
        this.dataReady = true;
    }

    @Override // com.seven.movie.home.mvp.p080ui.view.IDispatch
    public void initPosition() {
        DispatchEventRecyclerView dispatchEventRecyclerView;
        if (this.dataReady && (dispatchEventRecyclerView = (DispatchEventRecyclerView) _$_findCachedViewById(C4541R.C4546id.recycler_view)) != null) {
            dispatchEventRecyclerView.scrollToPosition(0);
        }
    }
}
