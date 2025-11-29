package com.okdl.movie.download.api;

import com.common.use.util.TimerHandler.ExecTimerListener;
import com.common.use.util.TimerHandler.ExecTimerListener.-CC;

class SDCardSpaceCheck$1 implements ExecTimerListener {
    final /* synthetic */ SDCardSpaceCheck this$0;

    public /* synthetic */ void autoFinish() {
        -CC.$default$autoFinish(this);
    }

    SDCardSpaceCheck$1(SDCardSpaceCheck sDCardSpaceCheck) {
        this.this$0 = sDCardSpaceCheck;
    }

    public void execInterval(int i) {
        new SDCardSpaceCheck$1$1(this).start();
    }
}
