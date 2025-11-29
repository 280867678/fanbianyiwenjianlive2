package com.seven.movie.player.mvp.presenter;

import com.dlna.upnp.IDeviceListener;
import com.dlna.upnp.UpnpControl;
import com.dlna.upnp.entity.ClingDevice;
import com.dlna.upnp.service.manager.ClingManager;
import com.seven.movie.player.mvp.ui.widget.TVCastView;
import com.seven.movie.player.mvp.ui.widget.dialog.ClingCastConnectView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.fourthline.cling.model.meta.Device;
import org.fourthline.cling.model.meta.DeviceDetails;
import org.fourthline.cling.support.model.PositionInfo;
import org.jetbrains.annotations.Nullable;
import timber.log.Timber;
import timber.log.Timber.Tree;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u001a\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016J\b\u0010\f\u001a\u00020\u0003H\u0016J\b\u0010\r\u001a\u00020\u0003H\u0016J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\bH\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016J\b\u0010\u0011\u001a\u00020\u0003H\u0016J\b\u0010\u0012\u001a\u00020\u0003H\u0016J\u0012\u0010\u0013\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016¨\u0006\u0017"}, d2 = {"com/seven/movie/player/mvp/presenter/ClingDeviceCtl$initData$1", "Lcom/dlna/upnp/IDeviceListener;", "addDevice", "", "device", "Lcom/dlna/upnp/entity/ClingDevice;", "onDeviceError", "errorCode", "", "errorMsg", "", "onPause", "onPlay", "onPlaying", "onStop", "stopType", "playError", "playLoading", "playSuccess", "removeDevice", "videoInfo", "positionInfo", "Lorg/fourthline/cling/support/model/PositionInfo;", "module_player_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ClingDeviceCtl$initData$1 implements IDeviceListener {
    final /* synthetic */ ClingDeviceCtl this$0;

    ClingDeviceCtl$initData$1(ClingDeviceCtl clingDeviceCtl) {
        this.this$0 = clingDeviceCtl;
    }

    public void addDevice(@Nullable ClingDevice clingDevice) {
        String friendlyName;
        ClingDevice selectDevice;
        Device device;
        DeviceDetails details;
        Object baseURL;
        Device device2;
        DeviceDetails details2;
        ClingCastConnectView access$getClingCastConnectView$p;
        Tree tag = Timber.tag("Cast");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("addDevice: ");
        Object obj = null;
        if (clingDevice != null) {
            Device device3 = clingDevice.getDevice();
            if (device3 != null) {
                DeviceDetails details3 = device3.getDetails();
                if (details3 != null) {
                    friendlyName = details3.getFriendlyName();
                    stringBuilder.append(friendlyName);
                    stringBuilder.append(' ');
                    stringBuilder.append(clingDevice == null ? Boolean.valueOf(clingDevice.isSelected()) : null);
                    tag.i(stringBuilder.toString(), new Object[0]);
                    this.this$0.setScanDevice(false);
                    this.this$0.removeScanDeviceTimer();
                    if (this.this$0.getSelectDevice() != null) {
                        selectDevice = this.this$0.getSelectDevice();
                        if (selectDevice != null) {
                            device = selectDevice.getDevice();
                            if (device != null) {
                                details = device.getDetails();
                                if (details != null) {
                                    baseURL = details.getBaseURL();
                                    if (clingDevice != null) {
                                        device2 = clingDevice.getDevice();
                                        if (device2 != null) {
                                            details2 = device2.getDetails();
                                            if (details2 != null) {
                                                obj = details2.getBaseURL();
                                            }
                                        }
                                    }
                                    if (Intrinsics.areEqual(baseURL, obj) && clingDevice != null) {
                                        clingDevice.setSelected(true);
                                    }
                                }
                            }
                        }
                        baseURL = null;
                        if (clingDevice != null) {
                            device2 = clingDevice.getDevice();
                            if (device2 != null) {
                                details2 = device2.getDetails();
                                if (details2 != null) {
                                    obj = details2.getBaseURL();
                                }
                            }
                        }
                        clingDevice.setSelected(true);
                    }
                    access$getClingCastConnectView$p = this.this$0.clingCastConnectView;
                    if (access$getClingCastConnectView$p != null) {
                        access$getClingCastConnectView$p.addDevice(clingDevice);
                    }
                }
            }
        }
        friendlyName = null;
        stringBuilder.append(friendlyName);
        stringBuilder.append(' ');
        if (clingDevice == null) {
        }
        stringBuilder.append(clingDevice == null ? Boolean.valueOf(clingDevice.isSelected()) : null);
        tag.i(stringBuilder.toString(), new Object[0]);
        this.this$0.setScanDevice(false);
        this.this$0.removeScanDeviceTimer();
        if (this.this$0.getSelectDevice() != null) {
            selectDevice = this.this$0.getSelectDevice();
            if (selectDevice != null) {
                device = selectDevice.getDevice();
                if (device != null) {
                    details = device.getDetails();
                    if (details != null) {
                        baseURL = details.getBaseURL();
                        if (clingDevice != null) {
                            device2 = clingDevice.getDevice();
                            if (device2 != null) {
                                details2 = device2.getDetails();
                                if (details2 != null) {
                                    obj = details2.getBaseURL();
                                }
                            }
                        }
                        clingDevice.setSelected(true);
                    }
                }
            }
            baseURL = null;
            if (clingDevice != null) {
                device2 = clingDevice.getDevice();
                if (device2 != null) {
                    details2 = device2.getDetails();
                    if (details2 != null) {
                        obj = details2.getBaseURL();
                    }
                }
            }
            clingDevice.setSelected(true);
        }
        access$getClingCastConnectView$p = this.this$0.clingCastConnectView;
        if (access$getClingCastConnectView$p != null) {
            access$getClingCastConnectView$p.addDevice(clingDevice);
        }
    }

    public void removeDevice(@Nullable ClingDevice clingDevice) {
        Timber.tag("Cast").i("removeDevice", new Object[0]);
    }

    public void onPause() {
        Timber.tag("Cast").i("onPause", new Object[0]);
        TVCastView tvCastView = this.this$0.getTvCastView();
        if (tvCastView != null) {
            tvCastView.pauseVideo();
        }
    }

    public void onPlaying() {
        Timber.tag("Cast").i("onPlaying", new Object[0]);
        TVCastView tvCastView = this.this$0.getTvCastView();
        if (tvCastView != null) {
            tvCastView.playVideo();
        }
    }

    public void onPlay() {
        Timber.tag("Cast").i("onPlay", new Object[0]);
        TVCastView tvCastView = this.this$0.getTvCastView();
        if (tvCastView != null) {
            tvCastView.playVideo();
        }
    }

    public void onStop(int i) {
        Tree tag = Timber.tag("Cast");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onStop stopType: ");
        stringBuilder.append(i);
        stringBuilder.append(" currentPlayTime: ");
        stringBuilder.append(this.this$0.getCurrentPlayTime());
        stringBuilder.append("， isPhoneReplay: ");
        stringBuilder.append(this.this$0.isPhoneReplay());
        stringBuilder.append(" isChangeDevice: ");
        stringBuilder.append(this.this$0.isChangeDevice());
        tag.i(stringBuilder.toString(), new Object[0]);
        ClingManager.getInstance().cleanSelectedDevice();
        this.this$0.setConnectDevice(false);
        if (this.this$0.isChangeDevice()) {
            this.this$0.getMainHandler().post(new ClingDeviceCtl$initData$1$onStop$1(this));
            return;
        }
        this.this$0.setSelectDevice(null);
        this.this$0.release();
        if (this.this$0.isPhoneReplay() || i == 11) {
            this.this$0.setPhoneReplay(false);
            this.this$0.getMainHandler().post(new ClingDeviceCtl$initData$1$onStop$2(this, i));
        }
    }

    public void videoInfo(@Nullable PositionInfo positionInfo) {
        Tree tag = Timber.tag("Cast");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("videoInfo:");
        stringBuilder.append(positionInfo);
        int i = 0;
        tag.i(stringBuilder.toString(), new Object[0]);
        if (positionInfo != null) {
            i = positionInfo.getElapsedPercent();
        }
        long j = 0;
        long trackElapsedSeconds = positionInfo != null ? positionInfo.getTrackElapsedSeconds() : 0;
        if (positionInfo != null) {
            j = positionInfo.getTrackDurationSeconds();
        }
        this.this$0.setCurrentPlayTime(trackElapsedSeconds);
        positionInfo = this.this$0.getTvCastView();
        if (positionInfo != null) {
            positionInfo.setVideoProgress(i, (int) trackElapsedSeconds, (int) j);
        }
    }

    public void playError() {
        Timber.tag("Cast").i("playError", new Object[0]);
        this.this$0.setConnectDevice(false);
    }

    public void playSuccess() {
        Tree tag = Timber.tag("Cast");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("playSuccess currentPlayTime: ");
        stringBuilder.append(this.this$0.getCurrentPlayTime());
        stringBuilder.append(" , totalTime: ");
        stringBuilder.append(this.this$0.getTotalTime());
        tag.i(stringBuilder.toString(), new Object[0]);
        if (!this.this$0.isConnectDevice()) {
            this.this$0.showCastView();
        }
        this.this$0.setConnectDevice(true);
        long currentPlayTime = (this.this$0.getCurrentPlayTime() / ((long) this.this$0.getTotalTime())) * ((long) 100);
        TVCastView tvCastView = this.this$0.getTvCastView();
        if (tvCastView != null) {
            tvCastView.setVideoProgress((int) currentPlayTime, (int) this.this$0.getCurrentPlayTime(), this.this$0.getTotalTime());
        }
        if (this.this$0.getCurrentPlayTime() > ((long) 2)) {
            UpnpControl access$getMUpnpControl$p = this.this$0.mUpnpControl;
            if (access$getMUpnpControl$p != null) {
                access$getMUpnpControl$p.seekTo(((int) this.this$0.getCurrentPlayTime()) * 1000);
            }
        }
    }

    public void onDeviceError(int i, @Nullable String str) {
        Timber.tag("Cast").i("onDeviceError", new Object[0]);
        this.this$0.setConnectDevice(false);
    }

    public void playLoading() {
        Timber.tag("Cast").i("playLoading", new Object[0]);
    }
}
