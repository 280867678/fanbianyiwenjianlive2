package com.seven.movie.lvideo.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.commonres.loading.Gloading.Holder;
import com.seven.movie.commonres.loading.LoadEntity;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.di.component.DaggerUpLongVideoComponent;
import com.seven.movie.lvideo.di.module.UpLongVideoModule;
import com.seven.movie.lvideo.mvp.contract.UpLongVideoContract$View;
import com.seven.movie.lvideo.mvp.presenter.UpLongVideoPresenter;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014J$\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0012\u0010\u000f\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0014¨\u0006\u0017"}, d2 = {"Lcom/seven/movie/lvideo/mvp/ui/fragment/UpLongVideoFragment;", "Lcom/seven/movie/common/base/HLWBasePageFragment;", "Lcom/seven/movie/lvideo/mvp/presenter/UpLongVideoPresenter;", "Lcom/seven/movie/lvideo/mvp/contract/UpLongVideoContract$View;", "()V", "initLoadingStatusViewIfNeed", "", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "setData", "data", "", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "useEnterNewPage", "", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(path = "/little_video/UpLongVideoFragment")
public final class UpLongVideoFragment extends HLWBasePageFragment<UpLongVideoPresenter> implements UpLongVideoContract$View {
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
        DaggerUpLongVideoComponent.builder().appComponent(appComponent).upLongVideoModule(new UpLongVideoModule(this)).build().inject(this);
    }

    @NotNull
    public View initView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        layoutInflater = layoutInflater.inflate(R.layout.fragment_up_long_video, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "inflater.inflate(R.layou…_video, container, false)");
        return layoutInflater;
    }

    protected void initLoadingStatusViewIfNeed() {
        super.initLoadingStatusViewIfNeed();
        Holder holder = this.mGloadingHolder;
        if (holder != null) {
            holder.withData(new LoadEntity("这里空空的，什么都没有～"));
        }
    }
}
