package com.seven.movie.svideo.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.svideo.R;
import com.seven.movie.svideo.di.component.DaggerSVideoSingleClassifyListComponent;
import com.seven.movie.svideo.di.module.SVideoSingleClassifyListModule;
import com.seven.movie.svideo.mvp.contract.SVideoSingleClassifyListContract;
import com.seven.movie.svideo.mvp.presenter.SVideoSingleClassifyListPresenter;

/* loaded from: classes5.dex */
public class SVideoSingleClassifyListFragment extends HLWBaseFragment<SVideoSingleClassifyListPresenter> implements SVideoSingleClassifyListContract.View {
    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public static SVideoSingleClassifyListFragment newInstance() {
        return new SVideoSingleClassifyListFragment();
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerSVideoSingleClassifyListComponent.builder().appComponent(appComponent).sVideoSingleClassifyListModule(new SVideoSingleClassifyListModule(this)).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_svideo_single_classify_list, viewGroup, false);
    }
}
