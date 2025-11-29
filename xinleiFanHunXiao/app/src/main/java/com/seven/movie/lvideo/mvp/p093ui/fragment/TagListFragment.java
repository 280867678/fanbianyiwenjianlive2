package com.seven.movie.lvideo.mvp.p093ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.lvideo.C4721R;
import com.seven.movie.lvideo.mvp.contract.TagListContract;
import com.seven.movie.lvideo.mvp.p093ui.adapter.BaseCardAdapter;
import com.seven.movie.lvideo.mvp.presenter.TagListPresenter;
import com.seven.movie.lvideo.p092di.component.DaggerTagListComponent;

/* renamed from: com.seven.movie.lvideo.mvp.ui.fragment.TagListFragment */
/* loaded from: classes14.dex */
public class TagListFragment extends HLWBasePageFragment<TagListPresenter> implements TagListContract.View {
    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public static TagListFragment newInstance() {
        TagListFragment tagListFragment = new TagListFragment();
        tagListFragment.setArguments(new Bundle());
        return tagListFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerTagListComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C4721R.C4728layout.fragment_tag_list, viewGroup, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePageFragment
    public void initRecyclerView() {
        this.ptrRecyclerView.configRecyclerView(new GridLayoutManager(this.mContext, 2) { // from class: com.seven.movie.lvideo.mvp.ui.fragment.TagListFragment.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return true;
            }
        });
        this.ptrRecyclerView.addItemDecoration(new BaseCardAdapter.VideoGridInset(2, 2, this.mContext));
    }

    @Override // com.seven.movie.common.base.HLWBasePageFragment, com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
    }
}
