package com.seven.movie.player.mvp.presenter;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
final class ClingDeviceCtl$initData$1$onStop$1 implements Runnable {
    final /* synthetic */ ClingDeviceCtl$initData$1 this$0;

    ClingDeviceCtl$initData$1$onStop$1(ClingDeviceCtl$initData$1 clingDeviceCtl$initData$1) {
        this.this$0 = clingDeviceCtl$initData$1;
    }

    public final void run() {
        this.this$0.this$0.setChangeDevice(false);
        this.this$0.this$0.clearTVCastView();
        ClingDeviceCtl clingDeviceCtl = this.this$0.this$0;
        clingDeviceCtl.connectDevice(clingDeviceCtl.getSelectDevice());
    }
}
