package com.seven.movie.lvideo.mvp.p093ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.commonres.loading.Gloading;
import com.seven.movie.commonres.loading.LVLoadingAdapter;
import com.seven.movie.lvideo.C4721R;
import com.seven.movie.lvideo.mvp.contract.LVRecommendContract;
import com.seven.movie.lvideo.mvp.presenter.LVRecommendPresenter;
import com.seven.movie.lvideo.p092di.component.DaggerLVRecommendComponent;

/* renamed from: com.seven.movie.lvideo.mvp.ui.fragment.LVRecommendFragment */
/* loaded from: classes14.dex */
public class LVRecommendFragment extends LVideoBaseFragment<LVRecommendPresenter> implements LVRecommendContract.View {
    public static LVRecommendFragment newInstance() {
        LVRecommendFragment lVRecommendFragment = new LVRecommendFragment();
        lVRecommendFragment.setArguments(new Bundle());
        return lVRecommendFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerLVRecommendComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C4721R.C4728layout.fragment_l_v_recommend, viewGroup, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.lvideo.mvp.p093ui.fragment.LVideoBaseFragment, com.seven.movie.common.base.HLWBaseFragment
    public void initLoadingStatusViewIfNeed() {
        if (this.mGloadingHolder == null) {
            this.mGloadingHolder = Gloading.from(new LVLoadingAdapter()).wrap(this.rootView).withRetry(new Runnable() { // from class: com.seven.movie.lvideo.mvp.ui.fragment.LVRecommendFragment.1
                @Override // java.lang.Runnable
                public void run() {
                    LVRecommendFragment.this.onLoadRetry();
                }
            });
        }
    }

    public void onUserInfo() {
        P p = this.mPresenter;
        ((LVRecommendPresenter) p).onUserInfo(((LVRecommendPresenter) p).getCurLVideoPage());
    }
}
