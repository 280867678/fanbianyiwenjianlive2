package com.slzhibo.library.p115ui.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.p115ui.presenter.WearCenterPresenter;

/* renamed from: com.slzhibo.library.ui.fragment.WearCenterSpeakBubbleFragment */
/* loaded from: classes10.dex */
public class WearCenterSpeakBubbleFragment extends BaseFragment {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseFragment
    public WearCenterPresenter createPresenter() {
        return null;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
    }

    public static WearCenterSpeakBubbleFragment newInstance() {
        Bundle bundle = new Bundle();
        WearCenterSpeakBubbleFragment wearCenterSpeakBubbleFragment = new WearCenterSpeakBubbleFragment();
        wearCenterSpeakBubbleFragment.setArguments(bundle);
        return wearCenterSpeakBubbleFragment;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return C6128R.C6135layout.fq_achieve_fragment_speak_bubble;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    protected View injectStateView(View view) {
        return view.findViewById(C6128R.C6133id.fl_content_view);
    }
}
