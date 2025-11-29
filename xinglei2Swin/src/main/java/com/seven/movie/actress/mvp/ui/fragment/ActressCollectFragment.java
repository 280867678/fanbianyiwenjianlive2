package com.seven.movie.actress.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.actress.R;
import com.seven.movie.actress.di.component.DaggerActressCollectComponent;
import com.seven.movie.actress.di.module.ActressCollectModule;
import com.seven.movie.actress.mvp.contract.ActressCollectContract$View;
import com.seven.movie.actress.mvp.presenter.ActressCollectPresenter;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.common.view.HEditListView;
import com.seven.movie.common.view.HEditListView.IEditOperation;

@Route(path = "/actress/ActressCollectFragment")
public class ActressCollectFragment extends HLWBasePageFragment<ActressCollectPresenter> implements ActressCollectContract$View {
    HEditListView helvEditView;

    public static ActressCollectFragment newInstance() {
        return new ActressCollectFragment();
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerActressCollectComponent.builder().appComponent(appComponent).actressCollectModule(new ActressCollectModule(this)).build().inject(this);
    }

    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_actress_collect, viewGroup, false);
    }

    protected void initRecyclerView() {
        this.ptrRecyclerView.configRecyclerView(new GridLayoutManager(this.mContext, 4) {
            public boolean canScrollVertically() {
                return true;
            }
        });
    }

    public void initWidget() {
        super.initWidget();
        this.helvEditView = (HEditListView) findViewById(R.id.helv_view);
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
