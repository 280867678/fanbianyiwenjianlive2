package com.seven.movie.dialog.view;

class BottomSexChooseView$1 implements Runnable {
    final /* synthetic */ BottomSexChooseView this$0;

    BottomSexChooseView$1(BottomSexChooseView bottomSexChooseView) {
        this.this$0 = bottomSexChooseView;
    }

    public void run() {
        if (this.this$0.popupInfo.autoDismiss.booleanValue()) {
            this.this$0.dismiss();
        }
    }
}
