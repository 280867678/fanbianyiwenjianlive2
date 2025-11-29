package com.tomatolive.library.utils.live;

import android.content.Context;
import com.tomatolive.library.ui.interfaces.RTCCallBack;
import com.tomatolive.library.utils.LogManager;
import com.tomatolive.library.utils.MainThreadUtils;
import com.tomatolive.library.utils.live.RTCController;
import io.agora.rtc.IRtcEngineEventHandler;
import io.agora.rtc.RtcEngine;
import io.agora.rtc.video.VideoCanvas;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public class RTCController {
    private RTCCallBack callBack;
    private Context mContext;
    private RtcEngine mRtcEngine;
    private Disposable mUserDroppedObserver;
    private Disposable mWaitUserJoinObserver;
    private List<Integer> dropUidList = new ArrayList();
    private int curType = -1;
    private IRtcEngineEventHandler mRtcEngineEventHandler = new AnonymousClass1();

    public RTCController(Context context) {
        this.mContext = context;
    }

    public void setCallBack(RTCCallBack rTCCallBack) {
        this.callBack = rTCCallBack;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tomatolive.library.utils.live.RTCController$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 extends IRtcEngineEventHandler {
        AnonymousClass1() {
        }

        @Override // io.agora.rtc.IRtcEngineEventHandler
        public void onError(int i) {
            super.onError(i);
            LogManager.t("rtc  onError ===> err = " + i);
            if (i != 0 && RTCController.this.callBack != null) {
                RTCController.this.callBack.onJoinChannelFail(i);
            }
        }

        @Override // io.agora.rtc.IRtcEngineEventHandler
        public void onWarning(int i) {
            super.onWarning(i);
        }

        @Override // io.agora.rtc.IRtcEngineEventHandler
        public void onJoinChannelSuccess(String str, int i, int i2) {
            super.onJoinChannelSuccess(str, i, i2);
            LogManager.t("自己进入频道 onJoinChannelSuccess ===> channel = " + str + ",uid = " + i);
            if (RTCController.this.callBack != null) {
                RTCController.this.callBack.onJoinSuccess(str);
            }
            if (RTCController.this.curType == 1) {
                RTCController.this.mWaitUserJoinObserver = Observable.timer(60L, TimeUnit.SECONDS, AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.tomatolive.library.utils.live.-$$Lambda$RTCController$1$BNl93Zid386kS_VAJEEj8Kyesx8
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        RTCController.AnonymousClass1.this.lambda$onJoinChannelSuccess$0$RTCController$1((Long) obj);
                    }
                });
            }
        }

        public /* synthetic */ void lambda$onJoinChannelSuccess$0$RTCController$1(Long l) throws Exception {
            if (RTCController.this.mWaitUserJoinObserver != null && RTCController.this.callBack != null) {
                RTCController.this.callBack.onJoinFailure();
            }
        }

        @Override // io.agora.rtc.IRtcEngineEventHandler
        public void onUserJoined(final int i, int i2) {
            super.onUserJoined(i, i2);
            LogManager.t("别人进入频道 onUserJoined ===> uid = " + i);
            if (RTCController.this.curType == 1) {
                RTCController.this.waitUserJoinObserverDispose();
                if (RTCController.this.mUserDroppedObserver == null || ((Integer) RTCController.this.dropUidList.get(0)).intValue() != i) {
                    MainThreadUtils.getInstance().executeOnMainThread(new MainThreadUtils.Action() { // from class: com.tomatolive.library.utils.live.-$$Lambda$RTCController$1$UAzPjYQV2e9J3yNKMgqwArfuEuk
                        @Override // com.tomatolive.library.utils.MainThreadUtils.Action
                        public final void action() {
                            RTCController.AnonymousClass1.this.lambda$onUserJoined$1$RTCController$1(i);
                        }
                    });
                } else {
                    RTCController.this.userDroppedObserverDispose();
                }
            }
        }

        public /* synthetic */ void lambda$onUserJoined$1$RTCController$1(int i) {
            VideoCanvas onRemoteUserJoinSuccess;
            if (RTCController.this.callBack != null && (onRemoteUserJoinSuccess = RTCController.this.callBack.onRemoteUserJoinSuccess(i)) != null && RTCController.this.mRtcEngine != null) {
                RTCController.this.mRtcEngine.setupRemoteVideo(onRemoteUserJoinSuccess);
            }
        }

        @Override // io.agora.rtc.IRtcEngineEventHandler
        public void onUserOffline(final int i, int i2) {
            super.onUserOffline(i, i2);
            LogManager.t("onUserOffline ===> uid = " + i + ",reason = " + i2);
            if (i2 != 0) {
                if (i2 == 1 && RTCController.this.curType == 1) {
                    RTCController.this.dropUidList.add(Integer.valueOf(i));
                    RTCController.this.mUserDroppedObserver = Observable.timer(60L, TimeUnit.SECONDS, AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.tomatolive.library.utils.live.-$$Lambda$RTCController$1$GUHEeGH4QIGMsQVWqk_IV02nd08
                        @Override // io.reactivex.functions.Consumer
                        public final void accept(Object obj) {
                            RTCController.AnonymousClass1.this.lambda$onUserOffline$2$RTCController$1(i, (Long) obj);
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
    }

    public void startRtc(final String str, final int i, final String str2, final String str3, final int i2) {
        Observable.just(true).observeOn(Schedulers.io()).subscribeOn(Schedulers.io()).subscribe(new Consumer() { // from class: com.tomatolive.library.utils.live.-$$Lambda$RTCController$nVyCkds8m_8x5BjV30GHNmzVq6o
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                RTCController.this.lambda$startRtc$0$RTCController(str, i, str2, i2, str3, (Boolean) obj);
            }
        });
    }

    public /* synthetic */ void lambda$startRtc$0$RTCController(String str, int i, String str2, int i2, String str3, Boolean bool) throws Exception {
        LogManager.t("startRtc ===> rtcAppId = " + str + ",uid = " + i + ",rtcRoomId = " + str2 + ",token = ,type = " + i2);
        if (this.mRtcEngine == null) {
            try {
                LogManager.t("RtcEngine.create start...");
                this.mRtcEngine = RtcEngine.create(this.mContext.getApplicationContext(), str, this.mRtcEngineEventHandler);
                LogManager.t("RtcEngine.create end...");
                this.mRtcEngine.setChannelProfile(1);
                this.mRtcEngine.setClientRole(1);
                this.curType = i2;
                if (this.curType == 1) {
                    this.mRtcEngine.enableVideo();
                    this.mRtcEngine.enableLocalVideo(false);
                } else if (this.curType == 2) {
                    this.mRtcEngine.disableVideo();
                }
                LogManager.t("RTC joinChannel start.. ");
                int joinChannel = this.mRtcEngine.joinChannel(str3, str2, "yy", i);
                LogManager.t("RTC joinRes = " + joinChannel);
                if (joinChannel != 0) {
                    this.mRtcEngine.leaveChannel();
                    throw new Exception("ERR_REFUSED");
                }
            } catch (Exception e) {
                e.printStackTrace();
                LogManager.t("rtc e = " + e.getLocalizedMessage());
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
        Observable.just(true).observeOn(Schedulers.io()).subscribeOn(Schedulers.io()).subscribe(new Consumer() { // from class: com.tomatolive.library.utils.live.-$$Lambda$RTCController$BHgenWnj2mM4IC8hx7vib8rTQZ0
            @Override // io.reactivex.functions.Consumer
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
        LogManager.t("rtc onRelease....");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void waitUserJoinObserverDispose() {
        Disposable disposable = this.mWaitUserJoinObserver;
        if (disposable != null) {
            disposable.dispose();
            this.mWaitUserJoinObserver = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void userDroppedObserverDispose() {
        Disposable disposable = this.mUserDroppedObserver;
        if (disposable != null) {
            disposable.dispose();
            this.mUserDroppedObserver = null;
        }
    }
}
