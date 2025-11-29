package com.seven.movie.player.mvp.presenter;

import com.dlna.upnp.UpnpControl;
import com.dlna.upnp.entity.ClingDevice;
import com.dlna.upnp.entity.ClingDeviceList;
import com.dlna.upnp.entity.IDevice;
import com.dlna.upnp.service.manager.ClingManager;
import com.seven.movie.player.mvp.ui.widget.dialog.ClingCastConnectView;
import com.seven.movie.player.mvp.ui.widget.dialog.ClingCastConnectView.ICastConnectListener;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"com/seven/movie/player/mvp/presenter/ClingDeviceCtl$showConnectView$1", "Lcom/seven/movie/player/mvp/ui/widget/dialog/ClingCastConnectView$ICastConnectListener;", "onClose", "", "researchDevice", "searchDevice", "selectDevice", "device", "Lcom/dlna/upnp/entity/ClingDevice;", "module_player_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ClingDeviceCtl$showConnectView$1 implements ICastConnectListener {
    final /* synthetic */ ObjectRef $deviceList;
    final /* synthetic */ ClingDeviceCtl this$0;

    public void onClose() {
    }

    ClingDeviceCtl$showConnectView$1(ClingDeviceCtl clingDeviceCtl, ObjectRef objectRef) {
        this.this$0 = clingDeviceCtl;
        this.$deviceList = objectRef;
    }

    public void searchDevice() {
        Collection collection = (Collection) this.$deviceList.element;
        if ((collection != null ? Boolean.valueOf(collection.isEmpty()) : null).booleanValue()) {
            this.this$0.setScanDevice(true);
            this.this$0.getMainHandler().postDelayed(this.this$0.getCancelScanDevice(), 30000);
        }
        UpnpControl access$getMUpnpControl$p = this.this$0.mUpnpControl;
        if (access$getMUpnpControl$p != null) {
            access$getMUpnpControl$p.searchDevice();
        }
    }

    public void researchDevice() {
        if (this.this$0.isConnectDevice()) {
            ClingDeviceList instance = ClingDeviceList.getInstance();
            Intrinsics.checkNotNullExpressionValue(instance, "ClingDeviceList.getInstance()");
            Collection clingDeviceList = instance.getClingDeviceList();
            if (clingDeviceList == null) {
                clingDeviceList = new ArrayList();
            }
            if ((clingDeviceList != null ? Boolean.valueOf(clingDeviceList.isEmpty() ^ 1) : null).booleanValue()) {
                this.this$0.setScanDevice(false);
                ClingCastConnectView access$getClingCastConnectView$p = this.this$0.clingCastConnectView;
                if (access$getClingCastConnectView$p != null) {
                    access$getClingCastConnectView$p.addDeviceList(CollectionsKt___CollectionsKt.toMutableList(clingDeviceList));
                }
            }
            return;
        }
        UpnpControl access$getMUpnpControl$p;
        ClingManager instance2 = ClingManager.getInstance();
        Intrinsics.checkNotNullExpressionValue(instance2, "ClingManager.getInstance()");
        IDevice selectedDevice = instance2.getSelectedDevice();
        if (selectedDevice != null) {
            this.this$0.setSelectDevice((ClingDevice) selectedDevice);
        }
        try {
            access$getMUpnpControl$p = this.this$0.mUpnpControl;
            if (access$getMUpnpControl$p != null) {
                access$getMUpnpControl$p.onDestroy();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        access$getMUpnpControl$p = this.this$0.mUpnpControl;
        if (access$getMUpnpControl$p != null) {
            access$getMUpnpControl$p.searchDevice();
        }
    }

    public void selectDevice(@NotNull ClingDevice clingDevice) {
        Intrinsics.checkNotNullParameter(clingDevice, "device");
        if (this.this$0.getSelectDevice() == null || !this.this$0.isConnectDevice()) {
            this.this$0.connectDevice(clingDevice);
            return;
        }
        this.this$0.setSelectDevice(clingDevice);
        this.this$0.setChangeDevice(true);
        clingDevice = this.this$0.mUpnpControl;
        if (clingDevice != null) {
            clingDevice.onStop();
        }
    }
}
