package com.slzhibo.library.utils.live;

import android.content.Context;
import com.slzhibo.library.p095ui.interfaces.RTCCallBack;
import com.slzhibo.library.utils.LogManager;
import com.slzhibo.library.utils.MainThreadUtils;
import com.slzhibo.library.utils.live.RTCController;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p114io.agora.rtc.IRtcEngineEventHandler;
import p114io.agora.rtc.RtcEngine;
import p114io.agora.rtc.video.VideoCanvas;
import p114io.reactivex.Observable;
import p114io.reactivex.android.schedulers.AndroidSchedulers;
import p114io.reactivex.disposables.Disposable;
import p114io.reactivex.functions.Consumer;
import p114io.reactivex.schedulers.Schedulers;

public class RTCController {
    private RTCCallBack callBack;
    private int curType = -1;
    private List<Integer> dropUidList = new ArrayList();
    private Context mContext;
    private RtcEngine mRtcEngine;
    private IRtcEngineEventHandler mRtcEngineEventHandler = new IRtcEngineEventHandler() {
        /* class com.slzhibo.library.utils.live.RTCController.C44391 */

        @Override // p114io.agora.rtc.IRtcEngineEventHandler
        public void onError(int i) {
            super.onError(i);
            LogManager.m2175t("rtc  onError ===> err = " + i);
            if (i != 0 && RTCController.this.callBack != null) {
                RTCController.this.callBack.onJoinChannelFail(i);
            }
        }

        @Override // p114io.agora.rtc.IRtcEngineEventHandler
        public void onWarning(int i) {
            super.onWarning(i);
        }

        @Override // p114io.agora.rtc.IRtcEngineEventHandler
        public void onJoinChannelSuccess(String str, int i, int i2) {
            super.onJoinChannelSuccess(str, i, i2);
            if (RTCController.this.callBack != null) {
                RTCController.this.callBack.onJoinSuccess(str);
            }
            if (RTCController.this.curType == 1) {
                RTCController.this.mWaitUserJoinObserver = Observable.timer(60, TimeUnit.SECONDS, AndroidSchedulers.mainThread()).subscribe(new Consumer() {
                    /* class com.slzhibo.library.utils.live.$$Lambda$RTCController$1$pCYxLSZgzWoL9skkDuOjDrz0xLA */

                    @Override // p114io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        RTCController.C44391.this.lambda$onJoinChannelSuccess$0$RTCController$1((Long) obj);
                    }
                });
            }
        }

        public /* synthetic */ void lambda$onJoinChannelSuccess$0$RTCController$1(Long l) throws Exception {
            if (RTCController.this.mWaitUserJoinObserver != null && RTCController.this.callBack != null) {
                RTCController.this.callBack.onJoinFailure();
            }
        }

        @Override // p114io.agora.rtc.IRtcEngineEventHandler
        public void onUserJoined(int i, int i2) {
            super.onUserJoined(i, i2);
            if (RTCController.this.curType == 1) {
                RTCController.this.waitUserJoinObserverDispose();
                if (RTCController.this.isUserDroppedObserverDispose(i)) {
                    RTCController.this.userDroppedObserverDispose();
                } else {
                    MainThreadUtils.getInstance().executeOnMainThread(new MainThreadUtils.Action(i) {
                        /* class com.slzhibo.library.utils.live.$$Lambda$RTCController$1$aVxoaAlKrjrmBPCyJOtyWugjxs */
                        private final /* synthetic */ int f$1;

                        {
                            this.f$1 = r2;
                        }

                        @Override // com.slzhibo.library.utils.MainThreadUtils.Action
                        public final void action() {
                            RTCController.C44391.this.lambda$onUserJoined$1$RTCController$1(this.f$1);
                        }
                    });
                }
            }
        }

        public /* synthetic */ void lambda$onUserJoined$1$RTCController$1(int i) {
            VideoCanvas onRemoteUserJoinSuccess;
            if (RTCController.this.callBack != null && (onRemoteUserJoinSuccess = RTCController.this.callBack.onRemoteUserJoinSuccess(i)) != null && RTCController.this.mRtcEngine != null) {
                RTCController.this.mRtcEngine.setupRemoteVideo(onRemoteUserJoinSuccess);
            }
        }

        @Override // p114io.agora.rtc.IRtcEngineEventHandler
        public void onUserOffline(int i, int i2) {
            super.onUserOffline(i, i2);
            if (i2 != 0) {
                if (i2 == 1 && RTCController.this.curType == 1) {
                    RTCController.this.dropUidList.add(Integer.valueOf(i));
                    RTCController.this.mUserDroppedObserver = Observable.timer(60, TimeUnit.SECONDS, AndroidSchedulers.mainThread()).subscribe(new Consumer(i) {
                        /* class com.slzhibo.library.utils.live.$$Lambda$RTCController$1$nr_XGnJnW1Kq1RIsRfj8qJ3DyOY */
                        private final /* synthetic */ int f$1;

                        {
                            this.f$1 = r2;
                        }

                        @Override // p114io.reactivex.functions.Consumer
                        public final void accept(Object obj) {
                            RTCController.C44391.this.lambda$onUserOffline$2$RTCController$1(this.f$1, (Long) obj);
                        }
                    });
                }
            } else if (RTCController.this.callBack != null) {
                RTCController.this.callBack.onUserQuit(i);
            }
        }

        public /* synthetic */ void lambda$onUserOffline$2$RTCController$1(int i, Long l) throws Exception {
            if (RTCController.this.mUserDroppedObserver != null && RTCController.this.callBack != null) {
                RTCController.this.callBack.onUserDropped(i);
            }
        }
    };
    private Disposable mUserDroppedObserver;
    private Disposable mWaitUserJoinObserver;

    public RTCController(Context context) {
        this.mContext = context;
    }

    public void setCallBack(RTCCallBack rTCCallBack) {
        this.callBack = rTCCallBack;
    }

    public void startRtc(String str, int i, String str2, String str3, int i2) {
        Observable.just(true).observeOn(Schedulers.m3306io()).subscribeOn(Schedulers.m3306io()).subscribe(new Consumer(str, i2, str3, str2, i) {
            /* class com.slzhibo.library.utils.live.$$Lambda$RTCController$pDleNNoH33UL5FE5gXQSFa6nB68 */
            private final /* synthetic */ String f$1;
            private final /* synthetic */ int f$2;
            private final /* synthetic */ String f$3;
            private final /* synthetic */ String f$4;
            private final /* synthetic */ int f$5;

            {
                this.f$1 = r2;
                this.f$2 = r3;
                this.f$3 = r4;
                this.f$4 = r5;
                this.f$5 = r6;
            }

            @Override // p114io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                RTCController.this.lambda$startRtc$0$RTCController(this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, (Boolean) obj);
            }
        });
    }

    public /* synthetic */ void lambda$startRtc$0$RTCController(String str, int i, String str2, String str3, int i2, Boolean bool) throws Exception {
        if (this.mRtcEngine == null) {
            try {
                this.mRtcEngine = RtcEngine.create(this.mContext.getApplicationContext(), str, this.mRtcEngineEventHandler);
                this.mRtcEngine.setChannelProfile(1);
                this.mRtcEngine.setClientRole(1);
                this.curType = i;
                if (this.curType == 1) {
                    this.mRtcEngine.enableVideo();
                    this.mRtcEngine.enableLocalVideo(false);
                } else if (this.curType == 2) {
                    this.mRtcEngine.disableVideo();
                }
                if (this.mRtcEngine.joinChannel(str2, str3, "yy", i2) != 0) {
                    this.mRtcEngine.leaveChannel();
                    throw new Exception("ERR_REFUSED");
                }
            } catch (Exception e) {
                e.printStackTrace();
                RTCCallBack rTCCallBack = this.callBack;
                if (rTCCallBack != null) {
                    rTCCallBack.onRtcInitError();
                }
            }
        }
    }

    public void muteLocalAudio(boolean z) {
        RtcEngine rtcEngine = this.mRtcEngine;
        if (rtcEngine != null) {
            rtcEngine.muteLocalAudioStream(z);
        }
    }

    public void muteAllRemoteVideoAudioStreams(boolean z) {
        RtcEngine rtcEngine = this.mRtcEngine;
        if (rtcEngine != null) {
            rtcEngine.muteAllRemoteAudioStreams(z);
            this.mRtcEngine.muteAllRemoteVideoStreams(z);
        }
    }

    public void onRelease() {
        Observable.just(true).observeOn(Schedulers.m3306io()).subscribeOn(Schedulers.m3306io()).subscribe(new Consumer() {
            /* class com.slzhibo.library.utils.live.$$Lambda$RTCController$NIBazDL6lFbMYYWi6Do_r49zns0 */

            @Override // p114io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                RTCController.this.lambda$onRelease$1$RTCController((Boolean) obj);
            }
        });
    }

    public /* synthetic */ void lambda$onRelease$1$RTCController(Boolean bool) throws Exception {
        RtcEngine rtcEngine = this.mRtcEngine;
        if (rtcEngine != null) {
            rtcEngine.leaveChannel();
        }
        RtcEngine.destroy();
        this.mRtcEngine = null;
        this.callBack = null;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void waitUserJoinObserverDispose() {
        Disposable disposable = this.mWaitUserJoinObserver;
        if (disposable != null) {
            disposable.dispose();
            this.mWaitUserJoinObserver = null;
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void userDroppedObserverDispose() {
        Disposable disposable = this.mUserDroppedObserver;
        if (disposable != null) {
            disposable.dispose();
            this.mUserDroppedObserver = null;
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private boolean isUserDroppedObserverDispose(int i) {
        List<Integer> list;
        if (this.mUserDroppedObserver != null && (list = this.dropUidList) != null && !list.isEmpty() && this.dropUidList.get(0).intValue() == i) {
            return true;
        }
        return false;
    }
}
