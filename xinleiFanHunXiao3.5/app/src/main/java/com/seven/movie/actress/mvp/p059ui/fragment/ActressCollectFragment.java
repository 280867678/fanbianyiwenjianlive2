package com.seven.movie.actress.mvp.p059ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.actress.C3623R;
import com.seven.movie.actress.mvp.contract.ActressCollectContract;
import com.seven.movie.actress.mvp.presenter.ActressCollectPresenter;
import com.seven.movie.actress.p058di.component.DaggerActressCollectComponent;
import com.seven.movie.actress.p058di.module.ActressCollectModule;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.common.view.HEditListView;
import com.seven.movie.commonsdk.core.RouterHub;

@Route(path = RouterHub.ACTRESS_COLLECT_FRAGMENT)
/* renamed from: com.seven.movie.actress.mvp.ui.fragment.ActressCollectFragment */
/* loaded from: classes8.dex */
public class ActressCollectFragment extends HLWBasePageFragment<ActressCollectPresenter> implements ActressCollectContract.View {
    HEditListView helvEditView;

    public static ActressCollectFragment newInstance() {
        return new ActressCollectFragment();
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerActressCollectComponent.builder().appComponent(appComponent).actressCollectModule(new ActressCollectModule(this)).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C3623R.C3630layout.fragment_actress_collect, viewGroup, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePageFragment
    public void initRecyclerView() {
        this.ptrRecyclerView.configRecyclerView(new GridLayoutManager(this.mContext, 4) { // from class: com.seven.movie.actress.mvp.ui.fragment.ActressCollectFragment.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return true;
            }
        });
    }

    @Override // com.seven.movie.common.base.HLWBasePageFragment, com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        this.helvEditView = (HEditListView) findViewById(C3623R.C3628id.helv_view);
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

    @Override // com.seven.movie.actress.mvp.contract.ActressCollectContract.View
    public void setEditOperation(HEditListView.IEditOperation iEditOperation) {
        if (iEditOperation != null) {
            this.helvEditView.setEditOperation(iEditOperation);
        }
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressCollectContract.View
    public void showDeleteSuccess() {
        this.helvEditView.showEdit();
        this.helvEditView.deleteSuccess();
        showMessage("删除成功");
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressCollectContract.View
    public void showItemSelectState() {
        this.helvEditView.showSelectView();
    }
}
