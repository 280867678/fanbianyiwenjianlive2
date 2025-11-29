package com.seven.movie.lvideo.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.di.component.DaggerLVAttentionComponent;
import com.seven.movie.lvideo.mvp.contract.LVAttentionContract$View;
import com.seven.movie.lvideo.mvp.presenter.LVAttentionPresenter;

public class LVAttentionFragment extends LVideoBaseFragment<LVAttentionPresenter> implements LVAttentionContract$View {
    public static LVAttentionFragment newInstance() {
        Fragment lVAttentionFragment = new LVAttentionFragment();
        lVAttentionFragment.setArguments(new Bundle());
        return lVAttentionFragment;
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerLVAttentionComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_l_v_attention, viewGroup, false);
    }
}
