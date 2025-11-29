package com.app.hubert.guide.core;

import com.app.hubert.guide.lifecycle.FragmentLifecycleAdapter;
import com.app.hubert.guide.util.LogUtil;

class Controller$4 extends FragmentLifecycleAdapter {
    final /* synthetic */ Controller this$0;

    Controller$4(Controller controller) {
        this.this$0 = controller;
    }

    public void onDestroyView() {
        LogUtil.i("ListenerFragment.onDestroyView");
        this.this$0.remove();
    }
}
