package com.seven.movie.svideo.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.svideo.R;
import com.seven.movie.svideo.di.component.DaggerSVideoColumnComponent;
import com.seven.movie.svideo.mvp.contract.SVideoColumnContract$View;
import com.seven.movie.svideo.mvp.presenter.SVideoColumnPresenter;
import org.simple.eventbus.Subscriber;

public class SVideoColumnFragment extends HLWBasePageFragment<SVideoColumnPresenter> implements SVideoColumnContract$View {
    public void setData(@Nullable Object obj) {
    }

    public static SVideoColumnFragment newInstance() {
        Fragment sVideoColumnFragment = new SVideoColumnFragment();
        sVideoColumnFragment.setArguments(new Bundle());
        return sVideoColumnFragment;
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerSVideoColumnComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_svideo_column, viewGroup, false);
    }

    public void initWidget() {
        super.initWidget();
    }

    protected void initRecyclerView() {
        super.initRecyclerView();
        LayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 12);
        gridLayoutManager.setSpanSizeLookup(new SVideoColumnFragment$1(this, gridLayoutManager));
        this.ptrRecyclerView.configRecyclerView(gridLayoutManager);
        this.ptrRecyclerView.clipPaddingTop(16);
    }

    @Subscriber(tag = "scroll_top_svideo")
    public void scrollTop(int i) {
        if (this.sUserVisibleHint) {
            this.ptrRecyclerView.scrollToPosition(i);
        }
    }
}
