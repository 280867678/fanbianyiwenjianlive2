package com.seven.movie.lvideo.mvp.p093ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.contract.LVHotRankContract;
import com.seven.movie.lvideo.mvp.presenter.LVHotRankPresenter;
import com.seven.movie.lvideo.p092di.component.DaggerLVHotRankComponent;

@Route(path = RouterHub.LVideo.LVIDEO_HOTRANK_FRAGMENT)
/* renamed from: com.seven.movie.lvideo.mvp.ui.fragment.LVHotRankFragment */
/* loaded from: classes14.dex */
public class LVHotRankFragment extends HLWBasePageFragment<LVHotRankPresenter> implements LVHotRankContract.View {
    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean asActivity() {
        return true;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerLVHotRankComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("");
        this.mTitleBarView.chooseWhiteTheme();
    }

    @Override // com.seven.movie.lvideo.mvp.contract.LVHotRankContract.View
    public void setTitle(String str) {
        this.mTitleBarView.updateTitle(str);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C4717R.C4724layout.activity_lvhot_rank, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBasePageFragment, com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
    }
}
