package com.seven.movie.content.mvp.p075ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.common.view.HEditListView;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.content.C4386R;
import com.seven.movie.content.mvp.contract.VideoCollectContract;
import com.seven.movie.content.mvp.presenter.VideoCollectPresenter;
import com.seven.movie.content.p074di.component.DaggerVideoCollectComponent;

@Route(path = RouterHub.ContentComponent.CONTENT_VIDEO_COLLECT)
/* renamed from: com.seven.movie.content.mvp.ui.fragment.VideoCollectFragment */
/* loaded from: classes11.dex */
public class VideoCollectFragment extends HLWBasePageFragment<VideoCollectPresenter> implements VideoCollectContract.View {
    @BindView(2131427562)
    HEditListView helvEditView;

    public static VideoCollectFragment newInstance() {
        VideoCollectFragment videoCollectFragment = new VideoCollectFragment();
        videoCollectFragment.setArguments(new Bundle());
        return videoCollectFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerVideoCollectComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C4386R.C4393layout.fragment_video_collect, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBasePageFragment
    protected void initRecyclerView() {
        super.initRecyclerView();
        this.ptrRecyclerView.configRecyclerView(new GridLayoutManager(this.mContext, 2) { // from class: com.seven.movie.content.mvp.ui.fragment.VideoCollectFragment.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return true;
            }
        });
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

    @Override // com.seven.movie.content.mvp.contract.VideoCollectContract.View
    public void setEditOperation(HEditListView.IEditOperation iEditOperation) {
        if (iEditOperation != null) {
            this.helvEditView.setEditOperation(iEditOperation);
        }
    }

    @Override // com.seven.movie.content.mvp.contract.VideoCollectContract.View
    public void showDeleteSuccess() {
        this.helvEditView.showEdit();
        this.helvEditView.deleteSuccess();
        showMessage("删除成功");
    }

    @Override // com.seven.movie.content.mvp.contract.VideoCollectContract.View
    public void showItemSelectState() {
        this.helvEditView.showSelectView();
    }
}
