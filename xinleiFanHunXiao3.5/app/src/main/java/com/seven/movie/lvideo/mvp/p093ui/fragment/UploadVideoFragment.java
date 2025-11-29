package com.seven.movie.lvideo.mvp.p093ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.common.view.HEditListView;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.contract.UploadVideoContract;
import com.seven.movie.lvideo.mvp.presenter.UploadVideoPresenter;
import com.seven.movie.lvideo.p092di.component.DaggerUploadVideoComponent;
import com.seven.movie.lvideo.p092di.module.UploadVideoModule;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0006J$\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0012\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0010H\u0016J\b\u0010\u001b\u001a\u00020\u0010H\u0016¨\u0006\u001c"}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/ui/fragment/UploadVideoFragment;", "Lcom/seven/movie/common/base/HLWBasePageFragment;", "Lcom/seven/movie/lvideo/mvp/presenter/UploadVideoPresenter;", "Lcom/seven/movie/lvideo/mvp/contract/UploadVideoContract$View;", "()V", "getDataSize", "", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initWidget", "", "setData", "data", "", "setEditOperation", "editOperation", "Lcom/seven/movie/common/view/HEditListView$IEditOperation;", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showDeleteSuccess", "showItemSelectState", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.lvideo.mvp.ui.fragment.UploadVideoFragment */
/* loaded from: classes14.dex */
public final class UploadVideoFragment extends HLWBasePageFragment<UploadVideoPresenter> implements UploadVideoContract.View {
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

    public static final /* synthetic */ UploadVideoPresenter access$getMPresenter$p(UploadVideoFragment uploadVideoFragment) {
        return (UploadVideoPresenter) uploadVideoFragment.mPresenter;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerUploadVideoComponent.builder().appComponent(appComponent).uploadVideoModule(new UploadVideoModule(this)).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    @NotNull
    public View initView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View inflate = inflater.inflate(C4717R.C4724layout.fragment_upload_video, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflater.inflate(R.layou…_video, container, false)");
        return inflate;
    }

    @Override // com.seven.movie.common.base.HLWBasePageFragment, com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        ((TextView) _$_findCachedViewById(C4717R.C4722id.tv_updata)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.fragment.UploadVideoFragment$initWidget$1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@NotNull View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                if (StartActivityUtils.isLogin()) {
                    UploadVideoPresenter access$getMPresenter$p = UploadVideoFragment.access$getMPresenter$p(UploadVideoFragment.this);
                    Intrinsics.checkNotNull(access$getMPresenter$p);
                    access$getMPresenter$p.uploadConfig();
                }
            }
        });
        this.ptrRecyclerView.clipPaddingTop(8);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
        if (obj != null) {
            boolean booleanValue = ((Boolean) obj).booleanValue();
            if (booleanValue) {
                ((HEditListView) _$_findCachedViewById(C4717R.C4722id.helv_edit_view)).showEdit();
            } else {
                ((HEditListView) _$_findCachedViewById(C4717R.C4722id.helv_edit_view)).cancelEdit();
            }
            TextView tv_updata = (TextView) _$_findCachedViewById(C4717R.C4722id.tv_updata);
            Intrinsics.checkNotNullExpressionValue(tv_updata, "tv_updata");
            tv_updata.setVisibility(booleanValue ? 8 : 0);
        }
    }

    public final int getDataSize() {
        BaseQuickAdapter mAdapter = this.mAdapter;
        Intrinsics.checkNotNullExpressionValue(mAdapter, "mAdapter");
        return mAdapter.getData().size();
    }

    @Override // com.seven.movie.lvideo.mvp.contract.UploadVideoContract.View
    public void setEditOperation(@NotNull HEditListView.IEditOperation editOperation) {
        Intrinsics.checkNotNullParameter(editOperation, "editOperation");
        ((HEditListView) _$_findCachedViewById(C4717R.C4722id.helv_edit_view)).setEditOperation(editOperation);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.UploadVideoContract.View
    public void showDeleteSuccess() {
        ((HEditListView) _$_findCachedViewById(C4717R.C4722id.helv_edit_view)).showEdit();
    }

    @Override // com.seven.movie.lvideo.mvp.contract.UploadVideoContract.View
    public void showItemSelectState() {
        ((HEditListView) _$_findCachedViewById(C4717R.C4722id.helv_edit_view)).showSelectView();
    }
}
