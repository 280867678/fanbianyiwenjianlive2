package com.seven.movie.svideo.mvp.p109ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.common.view.HEditListView;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.svideo.C5614R;
import com.seven.movie.svideo.mvp.contract.SVideoCollectContract;
import com.seven.movie.svideo.mvp.presenter.SVideoCollectPresenter;
import com.seven.movie.svideo.p108di.component.DaggerSVideoCollectComponent;
import com.seven.movie.svideo.p108di.module.SVideoCollectModule;

@Route(path = RouterHub.SVIDEO_COLLECT_FRAGMENT)
/* renamed from: com.seven.movie.svideo.mvp.ui.fragment.SVideoCollectFragment */
/* loaded from: classes4.dex */
public class SVideoCollectFragment extends HLWBasePageFragment<SVideoCollectPresenter> implements SVideoCollectContract.View {
    @BindView(2131427592)
    HEditListView helvEditView;

    public static SVideoCollectFragment newInstance() {
        return new SVideoCollectFragment();
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerSVideoCollectComponent.builder().appComponent(appComponent).sVideoCollectModule(new SVideoCollectModule(this)).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C5614R.C5621layout.fragment_svideo_collect, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBasePageFragment, com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
        if (obj != null) {
            if (((Boolean) obj).booleanValue()) {
                this.helvEditView.showEdit();
            } else {
                this.helvEditView.cancelEdit();
            }
        }
    }

    @Override // com.seven.movie.svideo.mvp.contract.SVideoCollectContract.View
    public void setEditOperation(HEditListView.IEditOperation iEditOperation) {
        if (iEditOperation != null) {
            this.helvEditView.setEditOperation(iEditOperation);
        }
    }

    @Override // com.seven.movie.svideo.mvp.contract.SVideoCollectContract.View
    public void showDeleteSuccess() {
        this.helvEditView.showEdit();
        this.helvEditView.deleteSuccess();
        showMessage("删除成功");
    }

    @Override // com.seven.movie.svideo.mvp.contract.SVideoCollectContract.View
    public void showItemSelectState() {
        this.helvEditView.showSelectView();
    }
}
