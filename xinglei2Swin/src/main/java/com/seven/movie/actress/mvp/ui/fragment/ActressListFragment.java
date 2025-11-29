package com.seven.movie.actress.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.actress.R;
import com.seven.movie.actress.di.component.DaggerActressListComponent;
import com.seven.movie.actress.mvp.contract.ActressListContract$View;
import com.seven.movie.actress.mvp.presenter.ActressListPresenter;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.player.mvp.model.entity.req.AvQueryBean;

public class ActressListFragment extends HLWBasePageFragment<ActressListPresenter> implements ActressListContract$View {
    public void setData(@Nullable Object obj) {
    }

    public static ActressListFragment newInstance() {
        Fragment actressListFragment = new ActressListFragment();
        actressListFragment.setArguments(new Bundle());
        return actressListFragment;
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerActressListComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_actress_list, viewGroup, false);
    }

    public void initWidget() {
        super.initWidget();
    }

    protected void initRecyclerView() {
        this.ptrRecyclerView.configRecyclerView(new GridLayoutManager(this.mContext, 3) {
            public boolean canScrollVertically() {
                return true;
            }
        });
    }

    public void setQuery(AvQueryBean avQueryBean) {
        ((ActressListPresenter) this.mPresenter).setQuery(avQueryBean);
    }

    public void setQueryType(Integer num) {
        ((ActressListPresenter) this.mPresenter).setQueryType(num);
    }

    public void setAgeRange(Integer num) {
        ((ActressListPresenter) this.mPresenter).setAgeRange(num);
    }

    public void setCup(String str) {
        ((ActressListPresenter) this.mPresenter).setCup(str);
    }
}
