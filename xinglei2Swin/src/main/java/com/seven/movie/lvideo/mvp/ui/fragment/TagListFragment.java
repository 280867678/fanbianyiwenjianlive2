package com.seven.movie.lvideo.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.di.component.DaggerTagListComponent;
import com.seven.movie.lvideo.mvp.contract.TagListContract$View;
import com.seven.movie.lvideo.mvp.presenter.TagListPresenter;
import com.seven.movie.lvideo.mvp.ui.adapter.BaseCardAdapter.VideoGridInset;

public class TagListFragment extends HLWBasePageFragment<TagListPresenter> implements TagListContract$View {
    public void setData(@Nullable Object obj) {
    }

    public static TagListFragment newInstance() {
        Fragment tagListFragment = new TagListFragment();
        tagListFragment.setArguments(new Bundle());
        return tagListFragment;
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerTagListComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_tag_list, viewGroup, false);
    }

    protected void initRecyclerView() {
        this.ptrRecyclerView.configRecyclerView(new GridLayoutManager(this.mContext, 2) {
            public boolean canScrollVertically() {
                return true;
            }
        });
        this.ptrRecyclerView.addItemDecoration(new VideoGridInset(2, 2, this.mContext));
    }

    public void initWidget() {
        super.initWidget();
    }
}
