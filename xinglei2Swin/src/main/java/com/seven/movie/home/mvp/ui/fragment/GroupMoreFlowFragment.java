package com.seven.movie.home.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.adapter.multi.MultiTypePoster;
import com.seven.movie.common.adapter.multi.MultiTypePosterHelper;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.common.hview.PosterRecyclerViewScrollListener;
import com.seven.movie.home.R;
import com.seven.movie.home.di.component.DaggerGroupMoreFlowComponent;
import com.seven.movie.home.mvp.contract.GroupMoreFlowContract$View;
import com.seven.movie.home.mvp.presenter.GroupMoreFlowPresenter;
import java.util.List;

@Route(path = "/home/GroupMoreflowFragment")
public class GroupMoreFlowFragment extends HLWBasePageFragment<GroupMoreFlowPresenter> implements GroupMoreFlowContract$View {
    protected boolean asActivity() {
        return true;
    }

    public void setData(@Nullable Object obj) {
    }

    protected boolean useEnterNewPage() {
        return true;
    }

    public static GroupMoreFlowFragment newInstance() {
        Fragment groupMoreFlowFragment = new GroupMoreFlowFragment();
        groupMoreFlowFragment.setArguments(new Bundle());
        return groupMoreFlowFragment;
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerGroupMoreFlowComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_group_moreflow, viewGroup, false);
    }

    protected void initTitleBarView() {
        super.initTitleBarView();
        this.mTitleBarView.hasBackAndTitle("");
        this.mTitleBarView.chooseWhiteTheme();
    }

    public void initWidget() {
        super.initWidget();
    }

    protected void initRecyclerView() {
        super.initRecyclerView();
        final LayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 12);
        gridLayoutManager.setSpanSizeLookup(new SpanSizeLookup() {
            public int getSpanSize(int i) {
                int spanCount = ((GridLayoutManager) gridLayoutManager).getSpanCount();
                if (GroupMoreFlowFragment.this.mAdapter == null) {
                    return spanCount;
                }
                List data = GroupMoreFlowFragment.this.mAdapter.getData();
                if (data != null) {
                    if (data.size() != 0) {
                        MultiTypePoster multiTypePoster = (MultiTypePoster) data.get(i);
                        if (multiTypePoster == null) {
                            return spanCount;
                        }
                        int posterType = multiTypePoster.getPosterType();
                        if (posterType == 4) {
                            return MultiTypePosterHelper.getAvatarArrangement();
                        }
                        if (posterType != 3) {
                            return spanCount;
                        }
                        i = multiTypePoster.getPosterMovie();
                        if (i == 0) {
                            return spanCount;
                        }
                        return MultiTypePosterHelper.getFilmArrangement(MultiTypePosterHelper.convertPosterType(i.getCoverType()));
                    }
                }
                return spanCount;
            }
        });
        this.ptrRecyclerView.configRecyclerView(gridLayoutManager);
        this.ptrRecyclerView.addOnScrollListener(PosterRecyclerViewScrollListener.getInstance());
    }

    public void showTitle(String str) {
        this.mTitleBarView.updateTitle(str);
    }
}
