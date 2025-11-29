package com.slzhibo.library.ui.view.widget.pop.basepopup;

import android.view.View;
import android.view.View.OnAttachStateChangeListener;

class QuickPopupBuilder$1 implements OnAttachStateChangeListener {
    final /* synthetic */ QuickPopupBuilder this$0;

    public void onViewAttachedToWindow(View view) {
    }

    QuickPopupBuilder$1(QuickPopupBuilder quickPopupBuilder) {
        this.this$0 = quickPopupBuilder;
    }

    public void onViewDetachedFromWindow(View view) {
        view.removeOnAttachStateChangeListener(this);
        this.this$0.onDestroy();
    }
}
