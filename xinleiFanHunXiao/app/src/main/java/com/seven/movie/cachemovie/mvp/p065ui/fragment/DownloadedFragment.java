package com.seven.movie.cachemovie.mvp.p065ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import com.jess.arms.p047di.component.AppComponent;
import com.okdl.movie.download.M3U8ParallelDloader;
import com.seven.movie.cachemovie.C3861R;
import com.seven.movie.cachemovie.mvp.contract.DownloadedContract;
import com.seven.movie.cachemovie.mvp.presenter.DownloadedPresenter;
import com.seven.movie.cachemovie.p064di.component.DaggerDownloadedComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.common.view.HEditListView;
import com.seven.movie.commonres.recyclerview.PullToRefreshRecyclerView;

/* renamed from: com.seven.movie.cachemovie.mvp.ui.fragment.DownloadedFragment */
/* loaded from: classes9.dex */
public class DownloadedFragment extends HLWBasePageFragment<DownloadedPresenter> implements DownloadedContract.View {
    private int flag = 0;
    @BindView(2131427592)
    HEditListView helvEditView;
    @BindView(2131427952)
    PullToRefreshRecyclerView ptrRecyclerView;
    @BindView(2131427985)
    LinearLayout rlContent;
    Unbinder unbinder;

    public static DownloadedFragment newInstance() {
        DownloadedFragment downloadedFragment = new DownloadedFragment();
        downloadedFragment.setArguments(new Bundle());
        return downloadedFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerDownloadedComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ((DownloadedPresenter) this.mPresenter).notifyWatchPosition();
    }

    public void refreshData() {
        int i = this.flag;
        if (i > 0) {
            ((DownloadedPresenter) this.mPresenter).refreshData();
        } else {
            this.flag = i + 1;
        }
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C3861R.C3868layout.fragment_downloaded, viewGroup, false);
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

    public int getDataSize() {
        return M3U8ParallelDloader.with().parallelQueueHelper().queryAllCompleteTask().size();
    }

    @Override // com.seven.movie.cachemovie.mvp.contract.DownloadedContract.View
    public void setEditOperation(HEditListView.IEditOperation iEditOperation) {
        if (iEditOperation != null) {
            this.helvEditView.setEditOperation(iEditOperation);
        }
    }

    @Override // com.seven.movie.cachemovie.mvp.contract.DownloadedContract.View
    public void showDeleteSuccess() {
        this.helvEditView.showEdit();
    }

    @Override // com.seven.movie.cachemovie.mvp.contract.DownloadedContract.View
    public void showItemSelectState() {
        this.helvEditView.showSelectView();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.unbinder = ButterKnife.bind(this, onCreateView);
        return onCreateView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.unbinder.unbind();
    }
}
