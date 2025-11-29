package com.seven.movie.player.mvp.presenter;

import com.dlna.upnp.IDeviceListener;
import com.dlna.upnp.entity.ClingDevice;
import com.dlna.upnp.service.manager.ClingManager;
import com.seven.movie.player.mvp.presenter.ClingDeviceCtl;
import com.seven.movie.player.mvp.ui.widget.TVCastView;
import com.seven.movie.player.mvp.ui.widget.dialog.ClingCastConnectView;
import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.fourthline.cling.model.meta.Device;
import org.fourthline.cling.model.meta.DeviceDetails;
import org.fourthline.cling.support.model.PositionInfo;
import org.jetbrains.annotations.Nullable;
import timber.log.Timber;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u001a\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016J\b\u0010\f\u001a\u00020\u0003H\u0016J\b\u0010\r\u001a\u00020\u0003H\u0016J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\bH\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016J\b\u0010\u0011\u001a\u00020\u0003H\u0016J\b\u0010\u0012\u001a\u00020\u0003H\u0016J\u0012\u0010\u0013\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016¨\u0006\u0017"}, d2 = {"com/seven/movie/player/mvp/presenter/ClingDeviceCtl$initData$1", "Lcom/dlna/upnp/IDeviceListener;", "addDevice", "", "device", "Lcom/dlna/upnp/entity/ClingDevice;", "onDeviceError", "errorCode", "", "errorMsg", "", "onPause", "onPlay", "onPlaying", "onStop", "stopType", "playError", "playLoading", "playSuccess", "removeDevice", "videoInfo", "positionInfo", "Lorg/fourthline/cling/support/model/PositionInfo;", "module_player_hlwRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class ClingDeviceCtl$initData$1 implements IDeviceListener {
    final /* synthetic */ ClingDeviceCtl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ClingDeviceCtl$initData$1(ClingDeviceCtl clingDeviceCtl) {
        this.this$0 = clingDeviceCtl;
    }

    @Override // com.dlna.upnp.IDeviceListener
    public void addDevice(@Nullable ClingDevice clingDevice) {
        Device device;
        DeviceDetails details;
        Device device2;
        DeviceDetails details2;
        Device device3;
        DeviceDetails details3;
        Timber.Tree tag = Timber.tag("Cast");
        StringBuilder sb = new StringBuilder();
        sb.append("addDevice: ");
        URL url = null;
        sb.append((clingDevice == null || (device3 = clingDevice.getDevice()) == null || (details3 = device3.getDetails()) == null) ? null : details3.getFriendlyName());
        sb.append(' ');
        sb.append(clingDevice != null ? Boolean.valueOf(clingDevice.isSelected()) : null);
        tag.i(sb.toString(), new Object[0]);
        this.this$0.setScanDevice(false);
        this.this$0.removeScanDeviceTimer();
        if (this.this$0.getSelectDevice() != null) {
            ClingDevice selectDevice = this.this$0.getSelectDevice();
            URL baseURL = (selectDevice == null || (device2 = selectDevice.getDevice()) == null || (details2 = device2.getDetails()) == null) ? null : details2.getBaseURL();
            if (!(clingDevice == null || (device = clingDevice.getDevice()) == null || (details = device.getDetails()) == null)) {
                url = details.getBaseURL();
            }
            if (Intrinsics.areEqual(baseURL, url) && clingDevice != null) {
                clingDevice.setSelected(true);
            }
        }
        ClingCastConnectView clingCastConnectView = this.this$0.clingCastConnectView;
        if (clingCastConnectView != null) {
            clingCastConnectView.addDevice(clingDevice);
        }
    }

    @Override // com.dlna.upnp.IDeviceListener
    public void removeDevice(@Nullable ClingDevice clingDevice) {
        Timber.tag("Cast").i("removeDevice", new Object[0]);
    }

    @Override // com.dlna.upnp.IDeviceListener
    public void onPause() {
        Timber.tag("Cast").i("onPause", new Object[0]);
        TVCastView tvCastView = this.this$0.getTvCastView();
        if (tvCastView != null) {
            tvCastView.pauseVideo();
        }
    }

    @Override // com.dlna.upnp.IDeviceListener
    public void onPlaying() {
        Timber.tag("Cast").i("onPlaying", new Object[0]);
        TVCastView tvCastView = this.this$0.getTvCastView();
        if (tvCastView != null) {
            tvCastView.playVideo();
        }
    }

    @Override // com.dlna.upnp.IDeviceListener
    public void onPlay() {
        Timber.tag("Cast").i("onPlay", new Object[0]);
        TVCastView tvCastView = this.this$0.getTvCastView();
        if (tvCastView != null) {
            tvCastView.playVideo();
        }
    }

    @Override // com.dlna.upnp.IDeviceListener
    public void onStop(final int i) {
        Timber.Tree tag = Timber.tag("Cast");
        tag.i("onStop stopType: " + i + " currentPlayTime: " + this.this$0.getCurrentPlayTime() + "， isPhoneReplay: " + this.this$0.isPhoneReplay() + " isChangeDevice: " + this.this$0.isChangeDevice(), new Object[0]);
        ClingManager.getInstance().cleanSelectedDevice();
        this.this$0.setConnectDevice(false);
        if (this.this$0.isChangeDevice()) {
            this.this$0.getMainHandler().post(new Runnable() { // from class: com.seven.movie.player.mvp.presenter.ClingDeviceCtl$initData$1$onStop$1
                @Override // java.lang.Runnable
                public final void run() {
                    ClingDeviceCtl$initData$1.this.this$0.setChangeDevice(false);
                    ClingDeviceCtl$initData$1.this.this$0.clearTVCastView();
                    ClingDeviceCtl clingDeviceCtl = ClingDeviceCtl$initData$1.this.this$0;
                    clingDeviceCtl.connectDevice(clingDeviceCtl.getSelectDevice());
                }
            });
            return;
        }
        this.this$0.setSelectDevice(null);
        this.this$0.release();
        if (this.this$0.isPhoneReplay() || i == 11) {
            this.this$0.setPhoneReplay(false);
            this.this$0.getMainHandler().post(new Runnable() { // from class: com.seven.movie.player.mvp.presenter.ClingDeviceCtl$initData$1$onStop$2
                @Override // java.lang.Runnable
                public final void run() {
                    if (i == 11) {
                        ClingDeviceCtl.IDeviceCtlListener deviceCtlListener = ClingDeviceCtl$initData$1.this.this$0.getDeviceCtlListener();
                        if (deviceCtlListener != null) {
                            deviceCtlListener.rePlay(0);
                            return;
                        }
                        return;
                    }
                    ClingDeviceCtl.IDeviceCtlListener deviceCtlListener2 = ClingDeviceCtl$initData$1.this.this$0.getDeviceCtlListener();
                    if (deviceCtlListener2 != null) {
                        deviceCtlListener2.rePlay((int) ClingDeviceCtl$initData$1.this.this$0.getCurrentPlayTime());
                    }
                }
            });
        }
    }

    @Override // com.dlna.upnp.IDeviceListener
    public void videoInfo(@Nullable PositionInfo positionInfo) {
        Timber.Tree tag = Timber.tag("Cast");
        int i = 0;
        tag.i("videoInfo:" + positionInfo, new Object[0]);
        if (positionInfo != null) {
            i = positionInfo.getElapsedPercent();
        }
        long j = 0;
        long trackElapsedSeconds = positionInfo != null ? positionInfo.getTrackElapsedSeconds() : 0L;
        if (positionInfo != null) {
            j = positionInfo.getTrackDurationSeconds();
        }
        this.this$0.setCurrentPlayTime(trackElapsedSeconds);
        TVCastView tvCastView = this.this$0.getTvCastView();
        if (tvCastView != null) {
            tvCastView.setVideoProgress(i, (int) trackElapsedSeconds, (int) j);
        }
    }

    @Override // com.dlna.upnp.IDeviceListener
    public void playError() {
        Timber.tag("Cast").i("playError", new Object[0]);
        this.this$0.setConnectDevice(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x007c, code lost:
        r0 = r5.this$0.mUpnpControl;
     */
    @Override // com.dlna.upnp.IDeviceListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void playSuccess() {
        /*
            r5 = this;
            java.lang.String r0 = "Cast"
            timber.log.Timber$Tree r0 = timber.log.Timber.tag(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "playSuccess currentPlayTime: "
            r1.append(r2)
            com.seven.movie.player.mvp.presenter.ClingDeviceCtl r2 = r5.this$0
            long r2 = r2.getCurrentPlayTime()
            r1.append(r2)
            java.lang.String r2 = " , totalTime: "
            r1.append(r2)
            com.seven.movie.player.mvp.presenter.ClingDeviceCtl r2 = r5.this$0
            int r2 = r2.getTotalTime()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r0.i(r1, r2)
            com.seven.movie.player.mvp.presenter.ClingDeviceCtl r0 = r5.this$0
            boolean r0 = r0.isConnectDevice()
            if (r0 != 0) goto L_0x003e
            com.seven.movie.player.mvp.presenter.ClingDeviceCtl r0 = r5.this$0
            r0.showCastView()
        L_0x003e:
            com.seven.movie.player.mvp.presenter.ClingDeviceCtl r0 = r5.this$0
            r1 = 1
            r0.setConnectDevice(r1)
            com.seven.movie.player.mvp.presenter.ClingDeviceCtl r0 = r5.this$0
            long r0 = r0.getCurrentPlayTime()
            com.seven.movie.player.mvp.presenter.ClingDeviceCtl r2 = r5.this$0
            int r2 = r2.getTotalTime()
            long r2 = (long) r2
            long r0 = r0 / r2
            r2 = 100
            long r2 = (long) r2
            long r0 = r0 * r2
            com.seven.movie.player.mvp.presenter.ClingDeviceCtl r2 = r5.this$0
            com.seven.movie.player.mvp.ui.widget.TVCastView r2 = r2.getTvCastView()
            if (r2 == 0) goto L_0x0070
            int r1 = (int) r0
            com.seven.movie.player.mvp.presenter.ClingDeviceCtl r0 = r5.this$0
            long r3 = r0.getCurrentPlayTime()
            int r0 = (int) r3
            com.seven.movie.player.mvp.presenter.ClingDeviceCtl r3 = r5.this$0
            int r3 = r3.getTotalTime()
            r2.setVideoProgress(r1, r0, r3)
        L_0x0070:
            com.seven.movie.player.mvp.presenter.ClingDeviceCtl r0 = r5.this$0
            long r0 = r0.getCurrentPlayTime()
            r2 = 2
            long r2 = (long) r2
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L_0x0090
            com.seven.movie.player.mvp.presenter.ClingDeviceCtl r0 = r5.this$0
            com.dlna.upnp.UpnpControl r0 = com.seven.movie.player.mvp.presenter.ClingDeviceCtl.access$getMUpnpControl$p(r0)
            if (r0 == 0) goto L_0x0090
            com.seven.movie.player.mvp.presenter.ClingDeviceCtl r1 = r5.this$0
            long r1 = r1.getCurrentPlayTime()
            int r2 = (int) r1
            int r2 = r2 * 1000
            r0.seekTo(r2)
        L_0x0090:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.player.mvp.presenter.ClingDeviceCtl$initData$1.playSuccess():void");
    }

    @Override // com.dlna.upnp.IDeviceListener
    public void onDeviceError(int i, @Nullable String str) {
        Timber.tag("Cast").i("onDeviceError", new Object[0]);
        this.this$0.setConnectDevice(false);
    }

    @Override // com.dlna.upnp.IDeviceListener
    public void playLoading() {
        Timber.tag("Cast").i("playLoading", new Object[0]);
    }
}
