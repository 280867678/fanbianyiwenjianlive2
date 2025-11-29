package com.seven.movie.player.mvp.presenter;

import com.seven.movie.player.mvp.presenter.ClingDeviceCtl.IDeviceCtlListener;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
final class ClingDeviceCtl$initData$1$onStop$2 implements Runnable {
    final /* synthetic */ int $stopType;
    final /* synthetic */ ClingDeviceCtl$initData$1 this$0;

    ClingDeviceCtl$initData$1$onStop$2(ClingDeviceCtl$initData$1 clingDeviceCtl$initData$1, int i) {
        this.this$0 = clingDeviceCtl$initData$1;
        this.$stopType = i;
    }

    public final void run() {
        IDeviceCtlListener deviceCtlListener;
        if (this.$stopType == 11) {
            deviceCtlListener = this.this$0.this$0.getDeviceCtlListener();
            if (deviceCtlListener != null) {
                deviceCtlListener.rePlay(0);
                return;
            }
            return;
        }
        deviceCtlListener = this.this$0.this$0.getDeviceCtlListener();
        if (deviceCtlListener != null) {
            deviceCtlListener.rePlay((int) this.this$0.this$0.getCurrentPlayTime());
        }
    }
}
