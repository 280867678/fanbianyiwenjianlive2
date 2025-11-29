package com.seven.movie.lvideo.mvp.p093ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.lvideo.C4721R;
import com.seven.movie.lvideo.mvp.contract.LVAttentionContract;
import com.seven.movie.lvideo.mvp.presenter.LVAttentionPresenter;
import com.seven.movie.lvideo.p092di.component.DaggerLVAttentionComponent;

/* renamed from: com.seven.movie.lvideo.mvp.ui.fragment.LVAttentionFragment */
/* loaded from: classes14.dex */
public class LVAttentionFragment extends LVideoBaseFragment<LVAttentionPresenter> implements LVAttentionContract.View {
    public static LVAttentionFragment newInstance() {
        LVAttentionFragment lVAttentionFragment = new LVAttentionFragment();
        lVAttentionFragment.setArguments(new Bundle());
        return lVAttentionFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerLVAttentionComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C4721R.C4728layout.fragment_l_v_attention, viewGroup, false);
    }
}
