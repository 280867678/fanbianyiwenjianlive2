package com.seven.movie.lvideo.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.commonres.loading.Gloading;
import com.seven.movie.commonres.loading.LVLoadingAdapter;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.di.component.DaggerLVRecommendComponent;
import com.seven.movie.lvideo.mvp.contract.LVRecommendContract$View;
import com.seven.movie.lvideo.mvp.presenter.LVRecommendPresenter;

public class LVRecommendFragment extends LVideoBaseFragment<LVRecommendPresenter> implements LVRecommendContract$View {
    public static LVRecommendFragment newInstance() {
        Fragment lVRecommendFragment = new LVRecommendFragment();
        lVRecommendFragment.setArguments(new Bundle());
        return lVRecommendFragment;
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerLVRecommendComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_l_v_recommend, viewGroup, false);
    }

    protected void initLoadingStatusViewIfNeed() {
        if (this.mGloadingHolder == null) {
            this.mGloadingHolder = Gloading.from(new LVLoadingAdapter()).wrap(this.rootView).withRetry(new LVRecommendFragment$1(this));
        }
    }

    public void onUserInfo() {
        IPresenter iPresenter = this.mPresenter;
        ((LVRecommendPresenter) iPresenter).onUserInfo(((LVRecommendPresenter) iPresenter).getCurLVideoPage());
    }
}
