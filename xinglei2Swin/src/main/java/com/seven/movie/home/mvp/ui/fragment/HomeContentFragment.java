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
import com.seven.movie.home.di.component.DaggerHomeContentComponent;
import com.seven.movie.home.di.module.HomeContentModule;
import com.seven.movie.home.mvp.contract.HomeContentContract$View;
import com.seven.movie.home.mvp.presenter.HomeContentPresenter;
import com.seven.movie.home.mvp.ui.adapter.content.ContentMultiTypeAdapter;
import com.seven.movie.home.mvp.ui.view.DispatchEventRecyclerView;
import com.seven.movie.home.mvp.ui.view.IDispatch;
import java.util.HashMap;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001$B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0016J$\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0016\u001a\u00020\rH\u0016J&\u0010\u0017\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0016\u0010\u001a\u001a\u00020\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0016J\u0012\u0010\u001e\u001a\u00020\r2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\u0010\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020#H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/seven/movie/home/mvp/ui/fragment/HomeContentFragment;", "Lcom/seven/movie/common/base/HLWBaseFragment;", "Lcom/seven/movie/home/mvp/presenter/HomeContentPresenter;", "Lcom/seven/movie/home/mvp/contract/HomeContentContract$View;", "Lcom/seven/movie/home/mvp/ui/view/IDispatch;", "()V", "contentTypeAdapter", "Lcom/seven/movie/home/mvp/ui/adapter/content/ContentMultiTypeAdapter;", "dataReady", "", "decoration", "Lcom/seven/movie/commonres/utils/GridLayoutDecoration;", "initPosition", "", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initWidget", "onCreateView", "provideFragment", "Landroidx/fragment/app/Fragment;", "setContentData", "contentTypeItemLinkedList", "Ljava/util/LinkedList;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "setData", "data", "", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "Companion", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class HomeContentFragment extends HLWBaseFragment<HomeContentPresenter> implements HomeContentContract$View, IDispatch {
    public static final HomeContentFragment$Companion Companion = new HomeContentFragment$Companion(null);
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

    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerHomeContentComponent.builder().appComponent(appComponent).homeContentModule(new HomeContentModule(this)).build().inject(this);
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

    @NotNull
    public View initView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        layoutInflater = layoutInflater.inflate(R.layout.fragment_home_content, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "inflater.inflate(R.layou…ontent, container, false)");
        return layoutInflater;
    }

    public void initWidget() {
        super.initWidget();
        DispatchEventRecyclerView dispatchEventRecyclerView = (DispatchEventRecyclerView) _$_findCachedViewById(R.id.recycler_view);
        String str = "recycler_view";
        Intrinsics.checkNotNullExpressionValue(dispatchEventRecyclerView, str);
        dispatchEventRecyclerView.setLayoutManager(new GridLayoutManager(getContext(), 12));
        int dpToPixel = (int) DeviceUtils.dpToPixel(getContext(), 3.0f);
        this.decoration = new GridLayoutDecoration(dpToPixel, 12, dpToPixel);
        ItemDecoration itemDecoration = this.decoration;
        if (itemDecoration != null) {
            DispatchEventRecyclerView dispatchEventRecyclerView2 = (DispatchEventRecyclerView) _$_findCachedViewById(R.id.recycler_view);
            Intrinsics.checkNotNullExpressionValue(dispatchEventRecyclerView2, str);
            if (dispatchEventRecyclerView2.getItemDecorationCount() == 0) {
                ((DispatchEventRecyclerView) _$_findCachedViewById(R.id.recycler_view)).addItemDecoration(itemDecoration);
            }
        }
        this.contentTypeAdapter = new ContentMultiTypeAdapter();
        BaseQuickAdapter baseQuickAdapter = this.contentTypeAdapter;
        str = "contentTypeAdapter";
        if (baseQuickAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        baseQuickAdapter.bindToRecyclerView((DispatchEventRecyclerView) _$_findCachedViewById(R.id.recycler_view));
        baseQuickAdapter = this.contentTypeAdapter;
        if (baseQuickAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        baseQuickAdapter.setOnItemChildClickListener(new HomeContentFragment$initWidget$2(this));
    }

    public void setContentData(@NotNull LinkedList<MultiTypeItem> linkedList) {
        Intrinsics.checkNotNullParameter(linkedList, "contentTypeItemLinkedList");
        GridLayoutDecoration gridLayoutDecoration = this.decoration;
        if (gridLayoutDecoration != null) {
            gridLayoutDecoration.reset();
        }
        BaseQuickAdapter baseQuickAdapter = this.contentTypeAdapter;
        if (baseQuickAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentTypeAdapter");
        }
        baseQuickAdapter.setNewData(linkedList);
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
