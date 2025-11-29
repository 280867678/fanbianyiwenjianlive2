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
import com.seven.movie.home.mvp.contract.HomeContentContract;
import com.seven.movie.home.mvp.model.entity.rep.HomePageTabRep;
import com.seven.movie.home.mvp.p080ui.adapter.content.ContentMultiTypeAdapter;
import com.seven.movie.home.mvp.p080ui.view.DispatchEventRecyclerView;
import com.seven.movie.home.mvp.p080ui.view.IDispatch;
import com.seven.movie.home.mvp.presenter.HomeContentPresenter;
import com.seven.movie.home.p079di.component.DaggerHomeContentComponent;
import com.seven.movie.home.p079di.module.HomeContentModule;
import java.util.HashMap;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001$B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0016J$\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0016\u001a\u00020\rH\u0016J&\u0010\u0017\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0016\u0010\u001a\u001a\u00020\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0016J\u0012\u0010\u001e\u001a\u00020\r2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\u0010\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020#H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, m104d2 = {"Lcom/seven/movie/home/mvp/ui/fragment/HomeContentFragment;", "Lcom/seven/movie/common/base/HLWBaseFragment;", "Lcom/seven/movie/home/mvp/presenter/HomeContentPresenter;", "Lcom/seven/movie/home/mvp/contract/HomeContentContract$View;", "Lcom/seven/movie/home/mvp/ui/view/IDispatch;", "()V", "contentTypeAdapter", "Lcom/seven/movie/home/mvp/ui/adapter/content/ContentMultiTypeAdapter;", "dataReady", "", "decoration", "Lcom/seven/movie/commonres/utils/GridLayoutDecoration;", "initPosition", "", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initWidget", "onCreateView", "provideFragment", "Landroidx/fragment/app/Fragment;", "setContentData", "contentTypeItemLinkedList", "Ljava/util/LinkedList;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "setData", "data", "", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "Companion", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.home.mvp.ui.fragment.HomeContentFragment */
/* loaded from: classes12.dex */
public final class HomeContentFragment extends HLWBaseFragment<HomeContentPresenter> implements HomeContentContract.View, IDispatch {
    public static final Companion Companion = new Companion(null);
    @NotNull
    public static final String DATA_LIST = "data_list";
    private HashMap _$_findViewCache;
    private ContentMultiTypeAdapter contentTypeAdapter;
    private boolean dataReady;
    private GridLayoutDecoration decoration;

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

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, m104d2 = {"Lcom/seven/movie/home/mvp/ui/fragment/HomeContentFragment$Companion;", "", "()V", "DATA_LIST", "", "newInstance", "Lcom/seven/movie/home/mvp/ui/fragment/HomeContentFragment;", "data", "Lcom/seven/movie/home/mvp/model/entity/rep/HomePageTabRep;", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.home.mvp.ui.fragment.HomeContentFragment$Companion */
    /* loaded from: classes12.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final HomeContentFragment newInstance(@NotNull HomePageTabRep data) {
            Intrinsics.checkNotNullParameter(data, "data");
            HomeContentFragment homeContentFragment = new HomeContentFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(HomeContentFragment.DATA_LIST, data);
            homeContentFragment.setArguments(bundle);
            return homeContentFragment;
        }
    }

    public static final /* synthetic */ HomeContentPresenter access$getMPresenter$p(HomeContentFragment homeContentFragment) {
        return (HomeContentPresenter) homeContentFragment.mPresenter;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerHomeContentComponent.builder().appComponent(appComponent).homeContentModule(new HomeContentModule(this)).build().inject(this);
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

    @Override // com.jess.arms.base.delegate.IFragment
    @NotNull
    public View initView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View inflate = inflater.inflate(C4541R.C4548layout.fragment_home_content, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflater.inflate(R.layou…ontent, container, false)");
        return inflate;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        DispatchEventRecyclerView recycler_view = (DispatchEventRecyclerView) _$_findCachedViewById(C4541R.C4546id.recycler_view);
        Intrinsics.checkNotNullExpressionValue(recycler_view, "recycler_view");
        recycler_view.setLayoutManager(new GridLayoutManager(getContext(), 12));
        int dpToPixel = (int) DeviceUtils.dpToPixel(getContext(), 3.0f);
        this.decoration = new GridLayoutDecoration(dpToPixel, 12, dpToPixel);
        GridLayoutDecoration gridLayoutDecoration = this.decoration;
        if (gridLayoutDecoration != null) {
            DispatchEventRecyclerView recycler_view2 = (DispatchEventRecyclerView) _$_findCachedViewById(C4541R.C4546id.recycler_view);
            Intrinsics.checkNotNullExpressionValue(recycler_view2, "recycler_view");
            if (recycler_view2.getItemDecorationCount() == 0) {
                ((DispatchEventRecyclerView) _$_findCachedViewById(C4541R.C4546id.recycler_view)).addItemDecoration(gridLayoutDecoration);
            }
        }
        this.contentTypeAdapter = new ContentMultiTypeAdapter();
        ContentMultiTypeAdapter contentMultiTypeAdapter = this.contentTypeAdapter;
        if (contentMultiTypeAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentTypeAdapter");
        }
        contentMultiTypeAdapter.bindToRecyclerView((DispatchEventRecyclerView) _$_findCachedViewById(C4541R.C4546id.recycler_view));
        ContentMultiTypeAdapter contentMultiTypeAdapter2 = this.contentTypeAdapter;
        if (contentMultiTypeAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentTypeAdapter");
        }
        contentMultiTypeAdapter2.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.seven.movie.home.mvp.ui.fragment.HomeContentFragment$initWidget$2
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
                HomeContentPresenter access$getMPresenter$p = HomeContentFragment.access$getMPresenter$p(HomeContentFragment.this);
                if (access$getMPresenter$p == null) {
                    return;
                }
                if (baseQuickAdapter != null) {
                    access$getMPresenter$p.onItemClick(baseQuickAdapter, i);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.chad.library.adapter.base.BaseQuickAdapter<com.seven.movie.commonres.adapter.multihelper.MultiTypeItem, com.chad.library.adapter.base.BaseViewHolder>");
            }
        });
    }

    @Override // com.seven.movie.home.mvp.contract.HomeContentContract.View
    public void setContentData(@NotNull LinkedList<MultiTypeItem> contentTypeItemLinkedList) {
        Intrinsics.checkNotNullParameter(contentTypeItemLinkedList, "contentTypeItemLinkedList");
        GridLayoutDecoration gridLayoutDecoration = this.decoration;
        if (gridLayoutDecoration != null) {
            gridLayoutDecoration.reset();
        }
        ContentMultiTypeAdapter contentMultiTypeAdapter = this.contentTypeAdapter;
        if (contentMultiTypeAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentTypeAdapter");
        }
        contentMultiTypeAdapter.setNewData(contentTypeItemLinkedList);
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
