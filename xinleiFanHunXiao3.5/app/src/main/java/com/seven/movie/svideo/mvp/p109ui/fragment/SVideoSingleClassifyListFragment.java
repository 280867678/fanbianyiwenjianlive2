package com.seven.movie.svideo.mvp.p109ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.svideo.C5614R;
import com.seven.movie.svideo.mvp.contract.SVideoSingleClassifyListContract;
import com.seven.movie.svideo.mvp.presenter.SVideoSingleClassifyListPresenter;
import com.seven.movie.svideo.p108di.component.DaggerSVideoSingleClassifyListComponent;
import com.seven.movie.svideo.p108di.module.SVideoSingleClassifyListModule;

/* renamed from: com.seven.movie.svideo.mvp.ui.fragment.SVideoSingleClassifyListFragment */
/* loaded from: classes4.dex */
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
        return layoutInflater.inflate(C5614R.C5621layout.fragment_svideo_single_classify_list, viewGroup, false);
    }
}
