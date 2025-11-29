package com.slzhibo.library.ui.fragment;

import android.os.Bundle;
import android.support.annotation.Nullable;
import android.view.View;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.base.BaseFragment;
import p067e.slzhibo.library.ui.presenter.WearCenterPresenter;

/* renamed from: com.slzhibo.library.ui.fragment.WearCenterSpeakBubbleFragment */
/* loaded from: classes2.dex */
public class WearCenterSpeakBubbleFragment extends BaseFragment {
    @Override // com.slzhibo.library.base.BaseFragment
    public WearCenterPresenter createPresenter() {
        return null;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_achieve_fragment_speak_bubble;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public View injectStateView(View view) {
        return view.findViewById(R$id.fl_content_view);
    }
}
