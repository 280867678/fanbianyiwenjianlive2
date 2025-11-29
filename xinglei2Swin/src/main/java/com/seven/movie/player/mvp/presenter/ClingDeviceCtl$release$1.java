package com.seven.movie.player.mvp.presenter;

import com.dlna.upnp.UpnpControl;
import com.lxj.xpopup.core.BasePopupView;
import com.seven.movie.player.mvp.ui.widget.dialog.ClingCastConnectView;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
final class ClingDeviceCtl$release$1 implements Runnable {
    final /* synthetic */ ClingDeviceCtl this$0;

    ClingDeviceCtl$release$1(ClingDeviceCtl clingDeviceCtl) {
        this.this$0 = clingDeviceCtl;
    }

    public final void run() {
        this.this$0.clearTVCastView();
        BasePopupView access$getClingCastConnectView$p = this.this$0.clingCastConnectView;
        if (access$getClingCastConnectView$p != null && access$getClingCastConnectView$p.isShow()) {
            ClingCastConnectView access$getClingCastConnectView$p2 = this.this$0.clingCastConnectView;
            if (access$getClingCastConnectView$p2 != null) {
                access$getClingCastConnectView$p2.dismiss();
            }
        }
        try {
            UpnpControl access$getMUpnpControl$p = this.this$0.mUpnpControl;
            if (access$getMUpnpControl$p != null) {
                access$getMUpnpControl$p.onDestroy();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.this$0.setConnectDevice(false);
    }
}
