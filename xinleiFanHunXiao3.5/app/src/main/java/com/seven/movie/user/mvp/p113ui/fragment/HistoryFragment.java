package com.seven.movie.user.mvp.p113ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import butterknife.BindView;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.common.view.HEditListView;
import com.seven.movie.commonres.loading.Gloading;
import com.seven.movie.commonres.loading.LoadEntity;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.contract.HistoryContract;
import com.seven.movie.user.mvp.presenter.HistoryPresenter;
import com.seven.movie.user.p112di.component.DaggerHistoryFragmentComponent;

/* renamed from: com.seven.movie.user.mvp.ui.fragment.HistoryFragment */
/* loaded from: classes6.dex */
public class HistoryFragment extends HLWBasePageFragment<HistoryPresenter> implements HistoryContract.View {
    @BindView(2131427701)
    HEditListView helvEditView;

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public static HistoryFragment newInstance() {
        HistoryFragment historyFragment = new HistoryFragment();
        historyFragment.setArguments(new Bundle());
        return historyFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerHistoryFragmentComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C5753R.C5760layout.fragment_history, viewGroup, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePageFragment
    public void initRecyclerView() {
        super.initRecyclerView();
        this.ptrRecyclerView.configRecyclerView(new GridLayoutManager(this.mContext, ((HistoryPresenter) this.mPresenter).spanCount) { // from class: com.seven.movie.user.mvp.ui.fragment.HistoryFragment.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return true;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initLoadingStatusViewIfNeed() {
        super.initLoadingStatusViewIfNeed();
        Gloading.C4088Holder holder = this.mGloadingHolder;
        if (holder != null) {
            holder.withData(new LoadEntity().providerEmptyHistory());
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePageFragment, com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
    }

    public int getDataSize() {
        return ((HistoryPresenter) this.mPresenter).getListSize();
    }

    public int getType() {
        return ((HistoryPresenter) this.mPresenter).getHistoryType();
    }

    @Override // com.seven.movie.user.mvp.contract.HistoryContract.View
    public void setEditOperation(HEditListView.IEditOperation iEditOperation) {
        if (iEditOperation != null) {
            this.helvEditView.setEditOperation(iEditOperation);
        }
    }

    @Override // com.seven.movie.user.mvp.contract.HistoryContract.View
    public void showDeleteSuccess() {
        this.helvEditView.showEdit();
        this.helvEditView.deleteSuccess();
    }

    @Override // com.seven.movie.user.mvp.contract.HistoryContract.View
    public void showItemSelectState() {
        this.helvEditView.showSelectView();
    }

    public void setHelvEditView(boolean z) {
        if (z) {
            this.helvEditView.showEdit();
        } else {
            this.helvEditView.cancelEdit();
        }
    }
}
