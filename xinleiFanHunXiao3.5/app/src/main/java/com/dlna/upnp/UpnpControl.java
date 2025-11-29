package com.dlna.upnp;

import android.content.Context;
import android.os.CountDownTimer;
import android.util.Log;
import com.dlna.upnp.control.ClingPlayControl;
import com.dlna.upnp.control.callback.ControlCallback;
import com.dlna.upnp.control.callback.ControlReceiveCallback;
import com.dlna.upnp.entity.ClingDevice;
import com.dlna.upnp.entity.ClingDeviceList;
import com.dlna.upnp.entity.IResponse;
import com.dlna.upnp.service.PlayStatusService;
import com.dlna.upnp.service.UpnpService;
import com.dlna.upnp.service.manager.ClingManager;
import com.dlna.upnp.util.Utils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.fourthline.cling.support.model.PositionInfo;

/* loaded from: classes7.dex */
public class UpnpControl {
    private IDeviceListener deviceListener;
    private ClingPlayControl mClingPlayControl = new ClingPlayControl();
    private Context mContext;
    private PlayCountDownTime mPlayCountDownTime;
    private PlayStatusService playStatusService;
    private UpnpService upnpService;

    public UpnpControl(Context context) {
        this.mContext = context;
    }

    public void init() {
        this.upnpService = new UpnpService(this.mContext);
        this.playStatusService = new PlayStatusService(this.mContext);
        this.mPlayCountDownTime = new PlayCountDownTime(Long.MAX_VALUE, 1000L);
    }

    public void searchDevice() {
        this.upnpService.startSearchService();
    }

    public void connectDevice(ClingDevice clingDevice) {
        if (Utils.isNull(clingDevice)) {
            IDeviceListener iDeviceListener = this.deviceListener;
            if (iDeviceListener != null) {
                iDeviceListener.onDeviceError(10, "connect device error!");
                return;
            }
            return;
        }
        ClingManager.getInstance().setSelectedDevice(clingDevice);
    }

    public void play(String str, String str2) {
        this.mClingPlayControl.playNew(str, str2, new ControlCallback() { // from class: com.dlna.upnp.UpnpControl.1
            @Override // com.dlna.upnp.control.callback.ControlCallback
            public void success(IResponse iResponse) {
                ClingManager.getInstance().registerAVTransport(UpnpControl.this.mContext);
                ClingManager.getInstance().registerRenderingControl(UpnpControl.this.mContext);
                if (UpnpControl.this.deviceListener != null) {
                    UpnpControl.this.deviceListener.playSuccess();
                    UpnpControl.this.onStartPlay();
                }
                UpnpControl.this.getVideoInfo();
            }

            @Override // com.dlna.upnp.control.callback.ControlCallback
            public void fail(IResponse iResponse) {
                if (UpnpControl.this.deviceListener != null) {
                    UpnpControl.this.deviceListener.playError();
                }
            }
        });
    }

    public void getVideoInfo() {
        this.mClingPlayControl.getPositionInfo(new ControlReceiveCallback() { // from class: com.dlna.upnp.UpnpControl.2
            @Override // com.dlna.upnp.control.callback.ControlCallback
            public void success(IResponse iResponse) {
            }

            @Override // com.dlna.upnp.control.callback.ControlReceiveCallback
            public void receive(IResponse iResponse) {
                PositionInfo positionInfo = (PositionInfo) iResponse.getResponse();
                if (UpnpControl.this.deviceListener != null) {
                    UpnpControl.this.deviceListener.videoInfo(positionInfo);
                }
            }

            @Override // com.dlna.upnp.control.callback.ControlCallback
            public void fail(IResponse iResponse) {
                Log.i("TTT", "response:" + iResponse);
            }
        });
    }

    public void onPause() {
        this.mClingPlayControl.pause(new ControlCallback() { // from class: com.dlna.upnp.UpnpControl.3
            @Override // com.dlna.upnp.control.callback.ControlCallback
            public void success(IResponse iResponse) {
                if (UpnpControl.this.deviceListener != null) {
                    UpnpControl.this.deviceListener.onPause();
                }
            }

            @Override // com.dlna.upnp.control.callback.ControlCallback
            public void fail(IResponse iResponse) {
                if (UpnpControl.this.deviceListener != null) {
                    UpnpControl.this.deviceListener.onDeviceError(11, "play pause error");
                }
            }
        });
    }

    public void onPlay() {
        this.mClingPlayControl.play(new ControlCallback() { // from class: com.dlna.upnp.UpnpControl.4
            @Override // com.dlna.upnp.control.callback.ControlCallback
            public void success(IResponse iResponse) {
                if (UpnpControl.this.deviceListener != null) {
                    UpnpControl.this.deviceListener.onPlay();
                }
            }

            @Override // com.dlna.upnp.control.callback.ControlCallback
            public void fail(IResponse iResponse) {
                if (UpnpControl.this.deviceListener != null) {
                    UpnpControl.this.deviceListener.onDeviceError(12, "play play error");
                }
            }
        });
    }

    public void onStop() {
        this.mClingPlayControl.stop(new ControlCallback() { // from class: com.dlna.upnp.UpnpControl.5
            @Override // com.dlna.upnp.control.callback.ControlCallback
            public void fail(IResponse iResponse) {
            }

            @Override // com.dlna.upnp.control.callback.ControlCallback
            public void success(IResponse iResponse) {
                if (UpnpControl.this.deviceListener != null) {
                    UpnpControl.this.deviceListener.onStop(12);
                }
            }
        });
    }

    public void seekTo(int i) {
        this.mClingPlayControl.seek(i, new ControlCallback() { // from class: com.dlna.upnp.UpnpControl.6
            @Override // com.dlna.upnp.control.callback.ControlCallback
            public void success(IResponse iResponse) {
                Log.e("seekTo", "seek success");
            }

            @Override // com.dlna.upnp.control.callback.ControlCallback
            public void fail(IResponse iResponse) {
                Log.e("seekTo", "seek fail");
            }
        });
    }

    public void setVolume(final boolean z) {
        this.mClingPlayControl.getVolume(new ControlReceiveCallback() { // from class: com.dlna.upnp.UpnpControl.7
            @Override // com.dlna.upnp.control.callback.ControlCallback
            public void fail(IResponse iResponse) {
            }

            @Override // com.dlna.upnp.control.callback.ControlCallback
            public void success(IResponse iResponse) {
            }

            @Override // com.dlna.upnp.control.callback.ControlReceiveCallback
            public void receive(IResponse iResponse) {
                int intValue = ((Integer) iResponse.getResponse()).intValue();
                int i = z ? intValue + 1 : intValue - 1;
                if (i <= 100 && i >= 0) {
                    Log.i("TTT", "setVolume currentVolume:" + i);
                    UpnpControl.this.mClingPlayControl.setVolume(i, new ControlReceiveCallback() { // from class: com.dlna.upnp.UpnpControl.7.1
                        @Override // com.dlna.upnp.control.callback.ControlCallback
                        public void success(IResponse iResponse2) {
                            Log.i("TTT", "setVolume success response:" + iResponse2);
                        }

                        @Override // com.dlna.upnp.control.callback.ControlCallback
                        public void fail(IResponse iResponse2) {
                            Log.i("TTT", "setVolume fail response:" + iResponse2);
                        }

                        @Override // com.dlna.upnp.control.callback.ControlReceiveCallback
                        public void receive(IResponse iResponse2) {
                            Log.i("TTT", "setVolume receive response:" + z);
                        }
                    });
                }
            }
        });
    }

    public void addVolume() {
        setVolume(true);
    }

    public void minusVolume() {
        setVolume(false);
    }

    public List<ClingDevice> refreshDevice() {
        Collection<ClingDevice> dmrDevices = ClingManager.getInstance().getDmrDevices();
        if (dmrDevices == null || dmrDevices.isEmpty() || dmrDevices.size() == 0) {
            return new ArrayList();
        }
        ClingDeviceList.getInstance().setClingDeviceList(dmrDevices);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(dmrDevices);
        return arrayList;
    }

    public void onDestroy() {
        this.upnpService.unbindService();
        ClingManager.getInstance().destroy();
        ClingDeviceList.getInstance().destroy();
        onReleasePlay();
    }

    public void onStartPlay() {
        this.mPlayCountDownTime.start();
        this.playStatusService.registerReceivers();
    }

    public void onReleasePlay() {
        try {
            this.mPlayCountDownTime.cancel();
            this.playStatusService.unregister();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* loaded from: classes7.dex */
    public class PlayCountDownTime extends CountDownTimer {
        @Override // android.os.CountDownTimer
        public void onFinish() {
        }

        public PlayCountDownTime(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            Log.i("TTT", "onTick:" + j);
            UpnpControl.this.getVideoInfo();
        }
    }

    public void setDeviceListener(IDeviceListener iDeviceListener) {
        this.deviceListener = iDeviceListener;
        this.upnpService.setDeviceListener(iDeviceListener);
        this.playStatusService.setDeviceListener(iDeviceListener);
    }
}
