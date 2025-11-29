package com.seven.movie.lvideo.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.commonres.loading.Gloading.Holder;
import com.seven.movie.commonres.loading.LoadEntity;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.di.component.DaggerLVideoInfoListComponent;
import com.seven.movie.lvideo.mvp.contract.LVideoInfoListContract$View;
import com.seven.movie.lvideo.mvp.presenter.LVideoInfoListPresenter;
import com.seven.movie.lvideo.mvp.ui.adapter.BaseCardAdapter.VideoGridInset;

@Route(path = "/little_video/LVideoInfoListFragment")
public class LVideoInfoListFragment extends HLWBasePageFragment<LVideoInfoListPresenter> implements LVideoInfoListContract$View {
    public void setData(@Nullable Object obj) {
    }

    protected boolean useEnterNewPage() {
        return true;
    }

    public static LVideoInfoListFragment newInstance() {
        Fragment lVideoInfoListFragment = new LVideoInfoListFragment();
        lVideoInfoListFragment.setArguments(new Bundle());
        return lVideoInfoListFragment;
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerLVideoInfoListComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_lvideo_info_list, viewGroup, false);
    }

    protected void initRecyclerView() {
        this.ptrRecyclerView.configRecyclerView(new GridLayoutManager(this.mContext, ((LVideoInfoListPresenter) this.mPresenter).getShowType()) {
            public boolean canScrollVertically() {
                return true;
            }
        });
        this.ptrRecyclerView.addItemDecoration(new VideoGridInset(2, ((LVideoInfoListPresenter) this.mPresenter).getShowType(), getActivity()));
    }

    public void refreshUpState(ShortAuthorRep shortAuthorRep) {
        ((LVideoInfoListPresenter) this.mPresenter).refreshUpState(shortAuthorRep);
    }

    public void initWidget() {
        super.initWidget();
    }

    protected void initLoadingStatusViewIfNeed() {
        super.initLoadingStatusViewIfNeed();
        Holder holder = this.mGloadingHolder;
        if (holder != null) {
            holder.withData(new LoadEntity("这里空空的，什么都没有～"));
        }
    }
}
