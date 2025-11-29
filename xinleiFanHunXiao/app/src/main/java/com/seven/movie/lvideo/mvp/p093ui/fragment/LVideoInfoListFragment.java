package com.seven.movie.lvideo.mvp.p093ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.commonres.loading.Gloading;
import com.seven.movie.commonres.loading.LoadEntity;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.lvideo.C4721R;
import com.seven.movie.lvideo.mvp.contract.LVideoInfoListContract;
import com.seven.movie.lvideo.mvp.p093ui.adapter.BaseCardAdapter;
import com.seven.movie.lvideo.mvp.presenter.LVideoInfoListPresenter;
import com.seven.movie.lvideo.p092di.component.DaggerLVideoInfoListComponent;

@Route(path = RouterHub.LVideo.LVIDEO_LISTINFO_FRAGMENT)
/* renamed from: com.seven.movie.lvideo.mvp.ui.fragment.LVideoInfoListFragment */
/* loaded from: classes14.dex */
public class LVideoInfoListFragment extends HLWBasePageFragment<LVideoInfoListPresenter> implements LVideoInfoListContract.View {
    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean useEnterNewPage() {
        return true;
    }

    public static LVideoInfoListFragment newInstance() {
        LVideoInfoListFragment lVideoInfoListFragment = new LVideoInfoListFragment();
        lVideoInfoListFragment.setArguments(new Bundle());
        return lVideoInfoListFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerLVideoInfoListComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C4721R.C4728layout.fragment_lvideo_info_list, viewGroup, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePageFragment
    public void initRecyclerView() {
        this.ptrRecyclerView.configRecyclerView(new GridLayoutManager(this.mContext, ((LVideoInfoListPresenter) this.mPresenter).getShowType()) { // from class: com.seven.movie.lvideo.mvp.ui.fragment.LVideoInfoListFragment.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return true;
            }
        });
        this.ptrRecyclerView.addItemDecoration(new BaseCardAdapter.VideoGridInset(2, ((LVideoInfoListPresenter) this.mPresenter).getShowType(), getActivity()));
    }

    public void refreshUpState(ShortAuthorRep shortAuthorRep) {
        ((LVideoInfoListPresenter) this.mPresenter).refreshUpState(shortAuthorRep);
    }

    @Override // com.seven.movie.common.base.HLWBasePageFragment, com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initLoadingStatusViewIfNeed() {
        super.initLoadingStatusViewIfNeed();
        Gloading.C4089Holder holder = this.mGloadingHolder;
        if (holder != null) {
            holder.withData(new LoadEntity("这里空空的，什么都没有～"));
        }
    }
}
