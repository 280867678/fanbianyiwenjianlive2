package com.seven.movie.smallweb.mvp.ui.fragment;

import android.view.View;
import android.view.View.OnClickListener;
import com.jess.arms.utils.DeviceUtils;

class BaseWebFragment$3 implements OnClickListener {
    final /* synthetic */ BaseWebFragment this$0;

    BaseWebFragment$3(BaseWebFragment baseWebFragment) {
        this.this$0 = baseWebFragment;
    }

    public void onClick(View view) {
        DeviceUtils.startAppSetting(this.this$0.getActivity());
    }
}
