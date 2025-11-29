package com.seven.movie.lvideo.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.di.component.DaggerLVHotRankComponent;
import com.seven.movie.lvideo.mvp.contract.LVHotRankContract$View;
import com.seven.movie.lvideo.mvp.presenter.LVHotRankPresenter;

@Route(path = "/little_video/LVHotRankFragment")
public class LVHotRankFragment extends HLWBasePageFragment<LVHotRankPresenter> implements LVHotRankContract$View {
    protected boolean asActivity() {
        return true;
    }

    public void setData(@Nullable Object obj) {
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerLVHotRankComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("");
        this.mTitleBarView.chooseWhiteTheme();
    }

    public void setTitle(String str) {
        this.mTitleBarView.updateTitle(str);
    }

    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.activity_lvhot_rank, viewGroup, false);
    }

    public void initWidget() {
        super.initWidget();
    }
}
