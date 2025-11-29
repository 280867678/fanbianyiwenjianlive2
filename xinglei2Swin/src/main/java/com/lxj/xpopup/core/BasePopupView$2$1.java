package com.lxj.xpopup.core;

import com.lxj.xpopup.enums.PopupStatus;
import com.lxj.xpopup.impl.FullScreenPopupView;
import com.lxj.xpopup.impl.PartShadowPopupView;
import com.lxj.xpopup.util.KeyboardUtils.OnSoftInputChangedListener;
import com.lxj.xpopup.util.XPopupUtils;

class BasePopupView$2$1 implements OnSoftInputChangedListener {
    final /* synthetic */ BasePopupView$2 this$1;

    BasePopupView$2$1(BasePopupView$2 basePopupView$2) {
        this.this$1 = basePopupView$2;
    }

    public void onSoftInputChanged(int i) {
        if (BasePopupView.access$200(this.this$1.this$0)) {
            if (i == 0) {
                XPopupUtils.moveDown(this.this$1.this$0);
                if (BasePopupView.access$300(this.this$1.this$0) != 0) {
                    this.this$1.this$0.onSoftInputHide();
                }
                BasePopupView.access$302(this.this$1.this$0, false);
            } else {
                BasePopupView basePopupView = this.this$1.this$0;
                if (!(basePopupView instanceof FullScreenPopupView) || basePopupView.popupStatus != PopupStatus.Showing) {
                    basePopupView = this.this$1.this$0;
                    if (!(basePopupView instanceof PartShadowPopupView) || basePopupView.popupStatus != PopupStatus.Showing) {
                        XPopupUtils.moveUpToKeyboard(i, this.this$1.this$0);
                        BasePopupView.access$302(this.this$1.this$0, true);
                    }
                }
            }
        }
    }
}
