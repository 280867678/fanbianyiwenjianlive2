package com.slzhibo.library.utils.live;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewParent;
import android.widget.ImageView;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.interfaces.RTCCallBack;
import com.slzhibo.library.utils.ClipUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.LogManager;
import com.slzhibo.library.utils.MainThreadUtils;
import com.slzhibo.library.utils.MainThreadUtils.Action;
import io.agora.rtc.IRtcEngineEventHandler;
import io.agora.rtc.RtcEngine;
import io.agora.rtc.video.VideoCanvas;
import io.agora.rtc.video.VideoEncoderConfiguration;
import io.agora.rtc.video.VideoEncoderConfiguration.FRAME_RATE;
import io.agora.rtc.video.VideoEncoderConfiguration.ORIENTATION_MODE;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class RTCController {
    public String anchorAvatarUrl;
    private View bigCloseView;
    private ViewGroup bigViewGroup;
    private RTCCallBack callBack;
    private int curType;
    private List<Integer> dropUidList;
    boolean localViewInSmallWindow;
    private Context mContext;
    private VideoCanvas mLocalVideo;
    private VideoCanvas mRemoteVideo;
    private RtcEngine mRtcEngine;
    private IRtcEngineEventHandler mRtcEngineEventHandler;
    private int mUid;
    private Disposable mUserDroppedObserver;
    private Disposable mWaitUserJoinObserver;
    private View smallCloseView;
    private ViewGroup smallViewGroup;
    public String userAvatarUrl;

    private static class SingletonHolder {
        private static RTCController INSTANCE = new RTCController();

        private SingletonHolder() {
        }
    }

    private void initializeEngine(java.lang.String r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.slzhibo.library.utils.live.RTCController.initializeEngine(java.lang.String):void
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = r2.mContext;
        r1 = r2.mRtcEngineEventHandler;
        r3 = io.agora.rtc.RtcEngine.create(r0, r3, r1);
        r2.mRtcEngine = r3;
        goto L_0x0013;
        r3 = r2.callBack;
        if (r3 == 0) goto L_0x0013;
        r3.onRtcInitError();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.live.RTCController.initializeEngine(java.lang.String):void");
    }

    private void joinChannel(java.lang.String r1, java.lang.String r2, int r3) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.slzhibo.library.utils.live.RTCController.joinChannel(java.lang.String, java.lang.String, int):void
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = 0;
        r1 = r3.curType;
        r2 = 1;
        if (r1 == r2) goto L_0x000d;
        r2 = 2;
        if (r1 == r2) goto L_0x000d;
        r2 = 4;
        if (r1 == r2) goto L_0x000d;
        goto L_0x0029;
        r0 = r3.mRtcEngine;
        r1 = "yy";
        r0 = r0.joinChannel(r4, r5, r1, r6);
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r5 = "joinRes = ";
        r4.append(r5);
        r4.append(r0);
        r4 = r4.toString();
        com.slzhibo.library.utils.LogManager.t(r4);
        if (r0 != 0) goto L_0x002c;
        goto L_0x0041;
        r4 = r3.mRtcEngine;
        r4.leaveChannel();
        r4 = new java.lang.Exception;
        r5 = "ERR_REFUSED";
        r4.<init>(r5);
        throw r4;
        r4 = r3.callBack;
        if (r4 == 0) goto L_0x0041;
        r4.onRtcInitError();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.live.RTCController.joinChannel(java.lang.String, java.lang.String, int):void");
    }

    private RTCController() {
        this.dropUidList = new ArrayList();
        this.curType = -1;
        this.localViewInSmallWindow = true;
        this.mRtcEngineEventHandler = new IRtcEngineEventHandler() {
            public void onUserMuteVideo(int i, boolean z) {
                super.onUserMuteVideo(i, z);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("rtc  onUserMuteVideo ===> uid = ");
                stringBuilder.append(i);
                stringBuilder.append("----muted=");
                stringBuilder.append(z);
                LogManager.s(stringBuilder.toString());
                if (RTCController.this.isVideoCallType() != 0) {
                    RTCController.this.enableRemoteVideo(z ^ 1);
                }
            }

            public void onError(int i) {
                super.onError(i);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("rtc  onError ===> err = ");
                stringBuilder.append(i);
                LogManager.t(stringBuilder.toString());
                if (!(i == 0 || RTCController.this.callBack == null)) {
                    RTCController.this.callBack.onJoinChannelFail(i);
                }
            }

            public void onWarning(int i) {
                super.onWarning(i);
            }

            public void onRemoteVideoStateChanged(int i, int i2, int i3, int i4) {
                i4 = new StringBuilder();
                i4.append("onRemoteVideoStateChanged ===> uid = ");
                i4.append(i);
                i4.append(",state = ");
                i4.append(i2);
                i4.append(",resaon = ");
                i4.append(i3);
                i4.append(",currentThread = ");
                i4.append(Thread.currentThread().getName());
                LogManager.t(i4.toString());
            }

            public void onJoinChannelSuccess(String str, int i, int i2) {
                super.onJoinChannelSuccess(str, i, i2);
                RTCController.this.mUid = i;
                i2 = new StringBuilder();
                i2.append("自己进入频道 onJoinChannelSuccess ===> channel = ");
                i2.append(str);
                i2.append(",uid = ");
                i2.append(i);
                LogManager.t(i2.toString());
                MainThreadUtils.getInstance().executeOnMainThread(new -$$Lambda$RTCController$1$VPznCpizUd4gHsygNeBOlyjPkho(this, str));
                if (RTCController.this.curType == 1) {
                    RTCController.this.mWaitUserJoinObserver = Observable.timer(60, TimeUnit.SECONDS, AndroidSchedulers.mainThread()).subscribe(new -$$Lambda$RTCController$1$Vr3WnIA_BRva2zjYBfB4ITI4xUA());
                }
                if (RTCController.this.curType == 4) {
                    RTCController.this.mWaitUserJoinObserver = Observable.timer(20, TimeUnit.SECONDS, AndroidSchedulers.mainThread()).subscribe(new -$$Lambda$RTCController$1$8KHB3eGDxzrZ-WK0uWs_cOgqZr4());
                }
            }

            public /* synthetic */ void lambda$onJoinChannelSuccess$0$RTCController$1(String str) {
                if (RTCController.this.callBack != null) {
                    RTCController.this.callBack.onJoinSuccess(str);
                }
            }

            public /* synthetic */ void lambda$onJoinChannelSuccess$1$RTCController$1(Long l) throws Exception {
                if (RTCController.this.mWaitUserJoinObserver != null && RTCController.this.callBack != null) {
                    RTCController.this.callBack.onJoinFailure();
                }
            }

            public /* synthetic */ void lambda$onJoinChannelSuccess$2$RTCController$1(Long l) throws Exception {
                if (RTCController.this.mWaitUserJoinObserver != null && RTCController.this.callBack != null) {
                    RTCController.this.callBack.onJoinFailure();
                }
            }

            public void onUserJoined(int i, int i2) {
                super.onUserJoined(i, i2);
                i2 = new StringBuilder();
                i2.append("主播进入频道 onUserJoined ===> uid = ");
                i2.append(i);
                LogManager.t(i2.toString());
                i2 = RTCController.this.curType;
                if (i2 == 1) {
                    RTCController.this.waitUserJoinObserverDispose();
                    if (RTCController.this.isUserDroppedObserverDispose(i) != 0) {
                        RTCController.this.userDroppedObserverDispose();
                        return;
                    }
                    MainThreadUtils.getInstance().executeOnMainThread(new -$$Lambda$RTCController$1$jMNTnB1EeWcwQoYxAqwdOslJIX8(this, i));
                } else if (i2 == 4) {
                    RTCController.this.waitUserJoinObserverDispose();
                    if (RTCController.this.isUserDroppedObserverDispose(i) != 0) {
                        RTCController.this.userDroppedObserverDispose();
                        return;
                    }
                    MainThreadUtils.getInstance().executeOnMainThread(new -$$Lambda$RTCController$1$Qm77S8VoK9kYD4wFSZ3XJ2ofK_Y(this, i));
                }
            }

            public /* synthetic */ void lambda$onUserJoined$3$RTCController$1(int i) {
                if (RTCController.this.callBack != null) {
                    i = RTCController.this.callBack.onRemoteUserJoinSuccess(i);
                    if (i != 0 && RTCController.this.mRtcEngine != null) {
                        RTCController.this.mRtcEngine.setupRemoteVideo(i);
                    }
                }
            }

            public /* synthetic */ void lambda$onUserJoined$4$RTCController$1(int i) {
                if (RTCController.this.callBack != null) {
                    RTCController.this.callBack.onRemoteUserJoinSuccess(i);
                    RTCController.this.setupRemoteVideo(i);
                }
            }

            public void onUserOffline(final int i, final int i2) {
                super.onUserOffline(i, i2);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("onUserOffline ===> uid = ");
                stringBuilder.append(i);
                stringBuilder.append(",reason = ");
                stringBuilder.append(i2);
                LogManager.t(stringBuilder.toString());
                MainThreadUtils.getInstance().executeOnMainThread(new Action() {
                    public void action() {
                        int i = i2;
                        if (i != 0) {
                            if (i == 1) {
                                if (RTCController.this.curType == 1) {
                                    RTCController.this.dropUidList.add(Integer.valueOf(i));
                                    RTCController.this.mUserDroppedObserver = Observable.timer(60, TimeUnit.SECONDS, AndroidSchedulers.mainThread()).subscribe(new -$$Lambda$RTCController$1$1$16cF4peNidDvvIJuAWfNepHGL9c(this, i));
                                }
                                if (RTCController.this.isVideoCallType() && RTCController.this.callBack != null && RTCController.this.mUid != i) {
                                    RTCController.this.callBack.onUserDropped(i);
                                }
                            }
                        } else if (RTCController.this.callBack != null && RTCController.this.mUid != i) {
                            RTCController.this.callBack.onUserQuit(i);
                        }
                    }

                    public /* synthetic */ void lambda$action$0$RTCController$1$1(int i, Long l) throws Exception {
                        if (RTCController.this.mUserDroppedObserver != null && RTCController.this.callBack != null) {
                            RTCController.this.callBack.onUserDropped(i);
                        }
                    }
                });
            }
        };
    }

    public static RTCController getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public RTCController(Context context) {
        this.dropUidList = new ArrayList();
        this.curType = -1;
        this.localViewInSmallWindow = true;
        this.mRtcEngineEventHandler = /* anonymous class already generated */;
        this.mContext = context;
    }

    public void setCallBack(RTCCallBack rTCCallBack) {
        this.callBack = rTCCallBack;
    }

    public void startRtc(RTCConfig rTCConfig) {
        this.smallCloseView = rTCConfig.smallCloseView;
        this.bigCloseView = rTCConfig.bigCloseView;
        this.curType = rTCConfig.type;
        this.mContext = rTCConfig.mContext;
        this.callBack = rTCConfig.callBack;
        this.smallViewGroup = rTCConfig.localViewContainer;
        this.bigViewGroup = rTCConfig.remoteViewContainer;
        this.anchorAvatarUrl = rTCConfig.anchorAvatarUrl;
        this.userAvatarUrl = rTCConfig.userAvatarUrl;
        initGroup(this.smallViewGroup, this.smallCloseView);
        initGroup(this.bigViewGroup, this.bigCloseView);
        initializeEngine(rTCConfig.rtcAppId);
        setLocalVideo();
        setupVideoConfig();
        joinChannel(rTCConfig.token, rTCConfig.rtcRoomId, rTCConfig.uid);
    }

    private void initGroup(ViewGroup viewGroup, View view) {
        if (viewGroup.indexOfChild(view) < 0) {
            viewGroup.addView(view, new LayoutParams(-1, -1));
            view.setVisibility(8);
        }
    }

    private void setupVideoConfig() {
        int i = this.curType;
        if (i == 1) {
            this.mRtcEngine.enableVideo();
            this.mRtcEngine.enableLocalVideo(false);
            this.mRtcEngine.setChannelProfile(1);
            this.mRtcEngine.setClientRole(1);
        } else if (i == 2) {
            this.mRtcEngine.disableVideo();
            this.mRtcEngine.setChannelProfile(1);
            this.mRtcEngine.setClientRole(1);
        } else if (i == 4) {
            this.mRtcEngine.setChannelProfile(1);
            this.mRtcEngine.setClientRole(1);
            this.mRtcEngine.setClientRole(0);
            this.mRtcEngine.setVideoEncoderConfiguration(new VideoEncoderConfiguration(VideoEncoderConfiguration.VD_1280x720, FRAME_RATE.FRAME_RATE_FPS_15, 0, ORIENTATION_MODE.ORIENTATION_MODE_FIXED_PORTRAIT));
            this.mRtcEngine.enableVideo();
        }
    }

    public void switchWindow() {
        this.localViewInSmallWindow ^= 1;
        switchView(this.mLocalVideo);
        switchView(this.mRemoteVideo);
    }

    private ViewGroup removeFromParent(VideoCanvas videoCanvas) {
        if (videoCanvas != null) {
            ViewParent parent = videoCanvas.view.getParent();
            if (parent != null) {
                ViewGroup viewGroup = (ViewGroup) parent;
                viewGroup.removeView(videoCanvas.view);
                return viewGroup;
            }
        }
        return null;
    }

    private void switchView(VideoCanvas videoCanvas) {
        ViewGroup removeFromParent = removeFromParent(videoCanvas);
        ViewGroup viewGroup = this.smallViewGroup;
        int i = 0;
        View view;
        if (removeFromParent == viewGroup) {
            this.bigViewGroup.addView(videoCanvas.view);
            ClipUtils.cancelClip(videoCanvas.view);
            view = this.bigCloseView;
            if (videoCanvas.view.getVisibility() == null) {
                i = 4;
            }
            view.setVisibility(i);
        } else if (removeFromParent == this.bigViewGroup) {
            viewGroup.addView(videoCanvas.view);
            ClipUtils.clipWithDefaultRadius(videoCanvas.view);
            view = this.smallCloseView;
            if (videoCanvas.view.getVisibility() == null) {
                i = 4;
            }
            view.setVisibility(i);
        }
    }

    @SuppressLint({"CheckResult"})
    @Deprecated
    public void startRtc(String str, int i, String str2, String str3, int i2) {
        Observable.just(Boolean.valueOf(true)).observeOn(Schedulers.io()).subscribeOn(Schedulers.io()).subscribe(new -$$Lambda$RTCController$w1qcYJ8mmfM8LS6RTgwp_9_M5z4(this, str, i, str2, i2, str3));
    }

    public /* synthetic */ void lambda$startRtc$0$RTCController(String str, int i, String str2, int i2, String str3, Boolean bool) throws Exception {
        bool = new StringBuilder();
        bool.append("startRtc ===> rtcAppId = ");
        bool.append(str);
        bool.append(",uid = ");
        bool.append(i);
        bool.append(",rtcRoomId = ");
        bool.append(str2);
        bool.append(",token = ,type = ");
        bool.append(i2);
        LogManager.t(bool.toString());
        if (this.mRtcEngine == null) {
            try {
                this.mRtcEngine = RtcEngine.create(this.mContext.getApplicationContext(), str, this.mRtcEngineEventHandler);
                this.mRtcEngine.setChannelProfile(1);
                this.mRtcEngine.setClientRole(1);
                this.curType = i2;
                str = this.curType;
                i2 = "yy";
                boolean z = false;
                if (str == 1) {
                    this.mRtcEngine.enableVideo();
                    this.mRtcEngine.enableLocalVideo(false);
                    z = this.mRtcEngine.joinChannel(str3, str2, i2, i);
                } else if (str == 2) {
                    this.mRtcEngine.disableVideo();
                    z = this.mRtcEngine.joinChannel(str3, str2, i2, i);
                }
                if (z) {
                    this.mRtcEngine.leaveChannel();
                    throw new Exception("ERR_REFUSED");
                }
            } catch (String str4) {
                str4.printStackTrace();
                i = new StringBuilder();
                i.append("rtc init e = ");
                i.append(str4.getLocalizedMessage());
                LogManager.t(i.toString());
                str4 = this.callBack;
                if (str4 != null) {
                    str4.onRtcInitError();
                }
            }
        }
    }

    public void setLocalVideo() {
        if (isVideoCallType()) {
            View CreateTextureView = RtcEngine.CreateTextureView(this.mContext);
            ClipUtils.clipWithDefaultRadius(CreateTextureView);
            this.smallViewGroup.addView(CreateTextureView);
            this.mLocalVideo = new VideoCanvas(CreateTextureView, 1, 0);
            this.mRtcEngine.setupLocalVideo(this.mLocalVideo);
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
        VideoCanvas videoCanvas = this.mLocalVideo;
        if (videoCanvas != null) {
            removeFromParent(videoCanvas);
            this.mLocalVideo = null;
        }
        videoCanvas = this.mRemoteVideo;
        if (videoCanvas != null) {
            removeFromParent(videoCanvas);
            this.mRemoteVideo = null;
        }
        Observable.just(Boolean.valueOf(true)).observeOn(Schedulers.io()).subscribeOn(Schedulers.io()).subscribe(new -$$Lambda$RTCController$NIBazDL6lFbMYYWi6Do_r49zns0());
    }

    public /* synthetic */ void lambda$onRelease$1$RTCController(Boolean bool) throws Exception {
        bool = this.mRtcEngine;
        if (bool != null) {
            bool.leaveChannel();
        }
        RtcEngine.destroy();
        this.mRtcEngine = null;
        this.callBack = null;
    }

    private void waitUserJoinObserverDispose() {
        Disposable disposable = this.mWaitUserJoinObserver;
        if (disposable != null) {
            disposable.dispose();
            this.mWaitUserJoinObserver = null;
        }
    }

    private void userDroppedObserverDispose() {
        Disposable disposable = this.mUserDroppedObserver;
        if (disposable != null) {
            disposable.dispose();
            this.mUserDroppedObserver = null;
        }
    }

    private boolean isUserDroppedObserverDispose(int i) {
        boolean z = false;
        if (this.mUserDroppedObserver == null) {
            return false;
        }
        List list = this.dropUidList;
        if (list != null) {
            if (!list.isEmpty()) {
                if (((Integer) this.dropUidList.get(0)).intValue() == i) {
                    z = true;
                }
            }
        }
        return z;
    }

    public void enableLocalVideo(boolean z) {
        RtcEngine rtcEngine = this.mRtcEngine;
        if (rtcEngine != null) {
            rtcEngine.muteLocalVideoStream(z);
        }
        int i = 0;
        this.mLocalVideo.view.setVisibility(!z ? 0 : 4);
        View view = this.localViewInSmallWindow ? this.smallCloseView : this.bigCloseView;
        if (!z) {
            i = 4;
        }
        view.setVisibility(i);
        if (view == this.bigCloseView) {
            loadBigViewCover(this.userAvatarUrl);
        }
    }

    public void enableRemoteVideo(boolean z) {
        MainThreadUtils.getInstance().executeOnMainThread(new -$$Lambda$RTCController$7ljzsdiI1vpSxn2Lrw5eh724snk(this, z));
    }

    public /* synthetic */ void lambda$enableRemoteVideo$2$RTCController(boolean z) {
        if (isVideoCallType()) {
            int i = 0;
            this.mRemoteVideo.view.setVisibility(z ? 0 : 4);
            View view = this.localViewInSmallWindow ? this.bigCloseView : this.smallCloseView;
            if (z) {
                i = 4;
            }
            view.setVisibility(i);
            if (this.localViewInSmallWindow && !z) {
                loadBigViewCover(this.anchorAvatarUrl);
            }
        }
    }

    public void switchCamera() {
        RtcEngine rtcEngine = this.mRtcEngine;
        if (rtcEngine != null) {
            rtcEngine.switchCamera();
        }
    }

    private void setupRemoteVideo(int i) {
        ViewGroup viewGroup = this.bigViewGroup;
        if (viewGroup.indexOfChild(this.mLocalVideo.view) > -1) {
            viewGroup = this.smallViewGroup;
        }
        if (this.mRemoteVideo == null) {
            View CreateTextureView = RtcEngine.CreateTextureView(this.mContext);
            viewGroup.addView(CreateTextureView);
            if (viewGroup == this.smallViewGroup) {
                ClipUtils.clipWithDefaultRadius(CreateTextureView);
            }
            this.mRemoteVideo = new VideoCanvas(CreateTextureView, 1, i);
            this.mRtcEngine.setupRemoteVideo(this.mRemoteVideo);
        }
    }

    private void loadBigViewCover(String str) {
        GlideUtils.loadImageBlur(this.mContext, (ImageView) this.bigCloseView.findViewById(R.id.iv_user_avatar), str, R.drawable.fq_ic_placeholder_corners);
    }

    private boolean isVideoCallType() {
        return this.curType == 4;
    }
}
