package com.slzhibo.library.ui.view.widget.pop.basepopup;

import android.view.View;
import android.view.View.OnAttachStateChangeListener;

class BasePopupWindow$2 implements OnAttachStateChangeListener {
    final /* synthetic */ BasePopupWindow this$0;
    final /* synthetic */ View val$anchorView;
    final /* synthetic */ boolean val$positionMode;

    public void onViewDetachedFromWindow(View view) {
    }

    BasePopupWindow$2(BasePopupWindow basePopupWindow, View view, boolean z) {
        this.this$0 = basePopupWindow;
        this.val$anchorView = view;
        this.val$positionMode = z;
    }

    public void onViewAttachedToWindow(View view) {
        this.this$0.pendingPopupWindow = false;
        view.removeOnAttachStateChangeListener(this);
        view.post(new Runnable() {
            public void run() {
                BasePopupWindow$2 basePopupWindow$2 = BasePopupWindow$2.this;
                basePopupWindow$2.this$0.tryToShowPopup(basePopupWindow$2.val$anchorView, basePopupWindow$2.val$positionMode);
            }
        });
    }
}
