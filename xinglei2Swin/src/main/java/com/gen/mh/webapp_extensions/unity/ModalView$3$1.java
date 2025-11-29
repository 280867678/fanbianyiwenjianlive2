package com.gen.mh.webapp_extensions.unity;

import com.gen.mh.webapp_extensions.views.dialog.ModalDialog$ModalCallBack;

class ModalView$3$1 implements ModalDialog$ModalCallBack {
    final /* synthetic */ ModalView$3 this$1;

    ModalView$3$1(ModalView$3 modalView$3) {
        this.this$1 = modalView$3;
    }

    public void onEvent(String str, Object obj) {
        this.this$1.this$0.event(str, null, new Object[]{obj});
    }
}
