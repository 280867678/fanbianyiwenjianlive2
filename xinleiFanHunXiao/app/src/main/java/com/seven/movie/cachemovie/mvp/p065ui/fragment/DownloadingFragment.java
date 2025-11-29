package com.seven.movie.cachemovie.mvp.p065ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import butterknife.BindView;
import com.jess.arms.p047di.component.AppComponent;
import com.okdl.movie.download.M3U8ParallelDloader;
import com.seven.movie.cachemovie.C3861R;
import com.seven.movie.cachemovie.mvp.contract.DownloadingContract;
import com.seven.movie.cachemovie.mvp.presenter.DownloadingPresenter;
import com.seven.movie.cachemovie.p064di.component.DaggerDownloadingComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.common.view.HEditListView;

/* renamed from: com.seven.movie.cachemovie.mvp.ui.fragment.DownloadingFragment */
/* loaded from: classes9.dex */
public class DownloadingFragment extends HLWBasePageFragment<DownloadingPresenter> implements DownloadingContract.View {
    @BindView(2131427592)
    HEditListView helvEditView;
    @BindView(2131427985)
    LinearLayout rlContent;

    public static DownloadingFragment newInstance() {
        DownloadingFragment downloadingFragment = new DownloadingFragment();
        downloadingFragment.setArguments(new Bundle());
        return downloadingFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerDownloadingComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C3861R.C3868layout.fragment_downloading, viewGroup, false);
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

    @Override // com.seven.movie.common.base.HLWBaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        M3U8ParallelDloader.with().processCallToPlaying();
    }

    public int getDataSize() {
        return M3U8ParallelDloader.with().parallelQueueHelper().queryNotCompleteTask().size();
    }

    @Override // com.seven.movie.cachemovie.mvp.contract.DownloadingContract.View
    public void setEditOperation(HEditListView.IEditOperation iEditOperation) {
        if (iEditOperation != null) {
            this.helvEditView.setEditOperation(iEditOperation);
        }
    }

    @Override // com.seven.movie.cachemovie.mvp.contract.DownloadingContract.View
    public void showDeleteSuccess() {
        this.helvEditView.showEdit();
    }

    @Override // com.seven.movie.cachemovie.mvp.contract.DownloadingContract.View
    public void showItemSelectState() {
        this.helvEditView.showSelectView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }
}
