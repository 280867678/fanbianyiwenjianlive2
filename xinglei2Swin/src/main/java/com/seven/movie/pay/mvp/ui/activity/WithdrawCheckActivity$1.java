package com.seven.movie.pay.mvp.ui.activity;

import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnTouchListener;

class WithdrawCheckActivity$1 implements OnTouchListener {
    final /* synthetic */ WithdrawCheckActivity this$0;

    WithdrawCheckActivity$1(WithdrawCheckActivity withdrawCheckActivity) {
        this.this$0 = withdrawCheckActivity;
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        return 2 == motionEvent.getAction() ? true : null;
    }
}
