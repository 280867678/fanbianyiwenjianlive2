package com.tomatolive.library.p400ui.fragment;

import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.view.View;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.base.BaseFragment;
import com.tomatolive.library.p400ui.presenter.WearCenterPresenter;

/* renamed from: com.tomatolive.library.ui.fragment.WearCenterSpeakBubbleFragment */
/* loaded from: classes5.dex */
public class WearCenterSpeakBubbleFragment extends BaseFragment {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tomatolive.library.base.BaseFragment
    public WearCenterPresenter createPresenter() {
        return null;
    }

    @Override // com.tomatolive.library.base.BaseFragment
    public void initView(View view, @AbstractC0209ag Bundle bundle) {
    }

    public static WearCenterSpeakBubbleFragment newInstance() {
        Bundle bundle = new Bundle();
        WearCenterSpeakBubbleFragment wearCenterSpeakBubbleFragment = new WearCenterSpeakBubbleFragment();
        wearCenterSpeakBubbleFragment.setArguments(bundle);
        return wearCenterSpeakBubbleFragment;
    }

    @Override // com.tomatolive.library.base.BaseFragment
    public int getLayoutId() {
        return C14375R.C14379layout.fq_achieve_fragment_speak_bubble;
    }

    @Override // com.tomatolive.library.base.BaseFragment
    protected View injectStateView(View view) {
        return view.findViewById(C14375R.C14378id.fl_content_view);
    }
}
