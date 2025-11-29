package com.slzhibo.library.ui.view.widget.pop.basepopup;

import android.view.View;
import android.view.View.OnAttachStateChangeListener;

class BasePopupWindow$1 implements OnAttachStateChangeListener {
    final /* synthetic */ BasePopupWindow this$0;

    public void onViewAttachedToWindow(View view) {
    }

    BasePopupWindow$1(BasePopupWindow basePopupWindow) {
        this.this$0 = basePopupWindow;
    }

    public void onViewDetachedFromWindow(View view) {
        view.removeOnAttachStateChangeListener(this);
        this.this$0.onDestroy();
    }
}
