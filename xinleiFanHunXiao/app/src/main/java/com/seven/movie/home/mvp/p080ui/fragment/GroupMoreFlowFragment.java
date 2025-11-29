package com.seven.movie.home.mvp.p080ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.adapter.multi.MultiTypePoster;
import com.seven.movie.common.adapter.multi.MultiTypePosterHelper;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.common.hview.PosterRecyclerViewScrollListener;
import com.seven.movie.commondata.entity.rep.PosterInfo;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.home.C4540R;
import com.seven.movie.home.mvp.contract.GroupMoreFlowContract;
import com.seven.movie.home.mvp.presenter.GroupMoreFlowPresenter;
import com.seven.movie.home.p079di.component.DaggerGroupMoreFlowComponent;
import java.util.List;

@Route(path = RouterHub.HomeComponent.HOME_GROUP_MOREFLOW_FRAGMENT)
/* renamed from: com.seven.movie.home.mvp.ui.fragment.GroupMoreFlowFragment */
/* loaded from: classes12.dex */
public class GroupMoreFlowFragment extends HLWBasePageFragment<GroupMoreFlowPresenter> implements GroupMoreFlowContract.View {
    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean asActivity() {
        return true;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean useEnterNewPage() {
        return true;
    }

    public static GroupMoreFlowFragment newInstance() {
        GroupMoreFlowFragment groupMoreFlowFragment = new GroupMoreFlowFragment();
        groupMoreFlowFragment.setArguments(new Bundle());
        return groupMoreFlowFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerGroupMoreFlowComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C4540R.C4547layout.fragment_group_moreflow, viewGroup, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
        super.initTitleBarView();
        this.mTitleBarView.hasBackAndTitle("");
        this.mTitleBarView.chooseWhiteTheme();
    }

    @Override // com.seven.movie.common.base.HLWBasePageFragment, com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePageFragment
    public void initRecyclerView() {
        super.initRecyclerView();
        final GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 12);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.seven.movie.home.mvp.ui.fragment.GroupMoreFlowFragment.1
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int i) {
                List data;
                MultiTypePoster multiTypePoster;
                PosterInfo posterMovie;
                int spanCount = ((GridLayoutManager) gridLayoutManager).getSpanCount();
                if (((HLWBasePageFragment) GroupMoreFlowFragment.this).mAdapter == null || (data = ((HLWBasePageFragment) GroupMoreFlowFragment.this).mAdapter.getData()) == null || data.size() == 0 || (multiTypePoster = (MultiTypePoster) data.get(i)) == null) {
                    return spanCount;
                }
                int posterType = multiTypePoster.getPosterType();
                if (posterType == 4) {
                    return MultiTypePosterHelper.getAvatarArrangement();
                }
                return (posterType == 3 && (posterMovie = multiTypePoster.getPosterMovie()) != null) ? MultiTypePosterHelper.getFilmArrangement(MultiTypePosterHelper.convertPosterType(posterMovie.getCoverType())) : spanCount;
            }
        });
        this.ptrRecyclerView.configRecyclerView(gridLayoutManager);
        this.ptrRecyclerView.addOnScrollListener(PosterRecyclerViewScrollListener.getInstance());
    }

    @Override // com.seven.movie.home.mvp.contract.GroupMoreFlowContract.View
    public void showTitle(String str) {
        this.mTitleBarView.updateTitle(str);
    }
}
