package com.seven.movie.actress.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.actress.R;
import com.seven.movie.actress.di.component.DaggerActressListComponent;
import com.seven.movie.actress.mvp.contract.ActressListContract;
import com.seven.movie.actress.mvp.presenter.ActressListPresenter;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.player.mvp.model.entity.req.AvQueryBean;

/* loaded from: classes8.dex */
public class ActressListFragment extends HLWBasePageFragment<ActressListPresenter> implements ActressListContract.View {
    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public static ActressListFragment newInstance() {
        ActressListFragment actressListFragment = new ActressListFragment();
        actressListFragment.setArguments(new Bundle());
        return actressListFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerActressListComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_actress_list, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBasePageFragment, com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePageFragment
    public void initRecyclerView() {
        this.ptrRecyclerView.configRecyclerView(new GridLayoutManager(this.mContext, 3) { // from class: com.seven.movie.actress.mvp.ui.fragment.ActressListFragment.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return true;
            }
        });
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressListContract.View
    public void setQuery(AvQueryBean avQueryBean) {
        ((ActressListPresenter) this.mPresenter).setQuery(avQueryBean);
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressListContract.View
    public void setQueryType(Integer num) {
        ((ActressListPresenter) this.mPresenter).setQueryType(num);
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressListContract.View
    public void setAgeRange(Integer num) {
        ((ActressListPresenter) this.mPresenter).setAgeRange(num);
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressListContract.View
    public void setCup(String str) {
        ((ActressListPresenter) this.mPresenter).setCup(str);
    }
}
