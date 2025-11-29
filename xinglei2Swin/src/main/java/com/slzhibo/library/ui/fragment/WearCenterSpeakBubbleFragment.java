package com.slzhibo.library.ui.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.ui.presenter.WearCenterPresenter;

public class WearCenterSpeakBubbleFragment extends BaseFragment {
    protected WearCenterPresenter createPresenter() {
        return null;
    }

    public void initView(View view, @Nullable Bundle bundle) {
    }

    public static WearCenterSpeakBubbleFragment newInstance() {
        Bundle bundle = new Bundle();
        Fragment wearCenterSpeakBubbleFragment = new WearCenterSpeakBubbleFragment();
        wearCenterSpeakBubbleFragment.setArguments(bundle);
        return wearCenterSpeakBubbleFragment;
    }

    public int getLayoutId() {
        return R.layout.fq_achieve_fragment_speak_bubble;
    }

    protected View injectStateView(View view) {
        return view.findViewById(R.id.fl_content_view);
    }
}
