package com.seven.movie.content.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.common.view.HEditListView;
import com.seven.movie.common.view.HEditListView.IEditOperation;
import com.seven.movie.content.R;
import com.seven.movie.content.di.component.DaggerVideoCollectComponent;
import com.seven.movie.content.mvp.contract.VideoCollectContract$View;
import com.seven.movie.content.mvp.presenter.VideoCollectPresenter;

@Route(path = "/content/VideoCollectFragment")
public class VideoCollectFragment extends HLWBasePageFragment<VideoCollectPresenter> implements VideoCollectContract$View {
    @BindView(2131427562)
    HEditListView helvEditView;

    public static VideoCollectFragment newInstance() {
        Fragment videoCollectFragment = new VideoCollectFragment();
        videoCollectFragment.setArguments(new Bundle());
        return videoCollectFragment;
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerVideoCollectComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_video_collect, viewGroup, false);
    }

    protected void initRecyclerView() {
        super.initRecyclerView();
        this.ptrRecyclerView.configRecyclerView(new GridLayoutManager(this.mContext, 2) {
            public boolean canScrollVertically() {
                return true;
            }
        });
    }

    public void initWidget() {
        super.initWidget();
    }

    public void setData(@Nullable Object obj) {
        if (obj != null) {
            if (((Boolean) obj).booleanValue() != null) {
                this.helvEditView.showEdit();
            } else {
                this.helvEditView.cancelEdit();
            }
        }
    }

    public void setEditOperation(IEditOperation iEditOperation) {
        if (iEditOperation != null) {
            this.helvEditView.setEditOperation(iEditOperation);
        }
    }

    public void showDeleteSuccess() {
        this.helvEditView.showEdit();
        this.helvEditView.deleteSuccess();
        showMessage("删除成功");
    }

    public void showItemSelectState() {
        this.helvEditView.showSelectView();
    }
}
