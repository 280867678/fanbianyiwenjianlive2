package com.seven.movie.lvideo.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.common.view.HEditListView;
import com.seven.movie.common.view.HEditListView.IEditOperation;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.di.component.DaggerUploadVideoComponent;
import com.seven.movie.lvideo.di.module.UploadVideoModule;
import com.seven.movie.lvideo.mvp.contract.UploadVideoContract$View;
import com.seven.movie.lvideo.mvp.presenter.UploadVideoPresenter;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0006J$\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0012\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0010H\u0016J\b\u0010\u001b\u001a\u00020\u0010H\u0016¨\u0006\u001c"}, d2 = {"Lcom/seven/movie/lvideo/mvp/ui/fragment/UploadVideoFragment;", "Lcom/seven/movie/common/base/HLWBasePageFragment;", "Lcom/seven/movie/lvideo/mvp/presenter/UploadVideoPresenter;", "Lcom/seven/movie/lvideo/mvp/contract/UploadVideoContract$View;", "()V", "getDataSize", "", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initWidget", "", "setData", "data", "", "setEditOperation", "editOperation", "Lcom/seven/movie/common/view/HEditListView$IEditOperation;", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showDeleteSuccess", "showItemSelectState", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class UploadVideoFragment extends HLWBasePageFragment<UploadVideoPresenter> implements UploadVideoContract$View {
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

    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerUploadVideoComponent.builder().appComponent(appComponent).uploadVideoModule(new UploadVideoModule(this)).build().inject(this);
    }

    @NotNull
    public View initView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        layoutInflater = layoutInflater.inflate(R.layout.fragment_upload_video, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "inflater.inflate(R.layou…_video, container, false)");
        return layoutInflater;
    }

    public void initWidget() {
        super.initWidget();
        ((TextView) _$_findCachedViewById(R.id.tv_updata)).setOnClickListener(new UploadVideoFragment$initWidget$1(this));
        this.ptrRecyclerView.clipPaddingTop(8);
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

    public final int getDataSize() {
        BaseQuickAdapter baseQuickAdapter = this.mAdapter;
        Intrinsics.checkNotNullExpressionValue(baseQuickAdapter, "mAdapter");
        return baseQuickAdapter.getData().size();
    }

    public void setEditOperation(@NotNull IEditOperation iEditOperation) {
        Intrinsics.checkNotNullParameter(iEditOperation, "editOperation");
        ((HEditListView) _$_findCachedViewById(R.id.helv_edit_view)).setEditOperation(iEditOperation);
    }

    public void showDeleteSuccess() {
        ((HEditListView) _$_findCachedViewById(R.id.helv_edit_view)).showEdit();
    }

    public void showItemSelectState() {
        ((HEditListView) _$_findCachedViewById(R.id.helv_edit_view)).showSelectView();
    }
}
