package com.wasai.apk.activity;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Point;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import android.support.constraint.ConstraintLayout;
import android.support.p025v4.app.ActivityCompat;
import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.OvershootInterpolator;
import android.view.animation.TranslateAnimation;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import cn.jiguang.internal.JConstants;
import cn.tillusory.sdk.TiSDKManager;
import cn.tillusory.tiui.NasiSDKManager;
import cn.tillusory.tiui.custom.TiSharePreferences;
import com.autonavi.amap.mapcore.tools.GLMapStaticValue;
import com.opensource.svgaplayer.C3696f;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAParser;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.p168a.p169a.JSON;
import com.p416ut.device.AidConstants;
import com.tencent.imsdk.BaseConstants;
import com.tencent.imsdk.TIMConversation;
import com.tencent.imsdk.TIMConversationType;
import com.tencent.imsdk.TIMCustomElem;
import com.tencent.imsdk.TIMElem;
import com.tencent.imsdk.TIMElemType;
import com.tencent.imsdk.TIMManager;
import com.tencent.imsdk.TIMMessage;
import com.tencent.imsdk.TIMMessageListener;
import com.tencent.imsdk.TIMTextElem;
import com.tencent.imsdk.TIMValueCallBack;
import com.tencent.openqq.protocol.imsdk.im_common;
import com.tencent.qcloud.tim.uikit.utils.NetWorkUtils;
import com.wasai.agora.p425a.RtcVideoConsumer;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseListResponse;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.ActorInfoBean;
import com.wasai.apk.bean.AgoraVideoSignBean;
import com.wasai.apk.bean.BalanceBean;
import com.wasai.apk.bean.ChargeBean;
import com.wasai.apk.bean.ChatMessageBean;
import com.wasai.apk.bean.CoverUrlBean;
import com.wasai.apk.bean.CustomMessageBean;
import com.wasai.apk.bean.GiftBean;
import com.wasai.apk.bean.GoldBean;
import com.wasai.apk.bean.InfoRoomBean;
import com.wasai.apk.bean.LabelBean;
import com.wasai.apk.bean.PersonBean;
import com.wasai.apk.dialog.InvalidChatDialog;
import com.wasai.apk.layoutmanager.ViewPagerLayoutManager;
import com.wasai.apk.p426a.GiftViewPagerRecyclerAdapter;
import com.wasai.apk.p426a.GoldGridRecyclerAdapter;
import com.wasai.apk.p426a.VideoChatTextRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p429d.AutoCallManager;
import com.wasai.apk.p429d.IMFilterHelper;
import com.wasai.apk.p429d.IMHelper;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p429d.NasiBugly;
import com.wasai.apk.p429d.SharedPreferenceHelper;
import com.wasai.apk.p431f.OnCommonListener;
import com.wasai.apk.p431f.OnViewPagerListener;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.DevicesUtil;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.SoundRing;
import com.wasai.apk.p436j.TimeUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.wasai.apk.socket.ConnectHelper;
import com.wasai.apk.socket.domain.Mid;
import com.wasai.apk.ttt.QiNiuChecker;
import com.wasai.openlive.activities.RtcBaseActivity;
import com.wasai.openlive.p442b.LocalStatsData;
import com.wasai.openlive.p442b.RemoteStatsData;
import com.wasai.openlive.p442b.StatsData;
import com.zhy.p455a.p456a.OkHttpUtils;
import io.agora.capture.video.camera.CameraVideoManager;
import io.agora.capture.video.camera.VideoCapture;
import io.agora.rtc.IRtcEngineEventHandler;
import io.agora.rtc.RtcEngine;
import io.agora.rtc.video.VideoCanvas;
import io.agora.rtc.video.VideoEncoderConfiguration;
import java.lang.Thread;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import p054c.Call;

/* loaded from: classes2.dex */
public class VideoChatOneActivity2 extends RtcBaseActivity implements SensorEventListener, TIMMessageListener {
    private static final int CAPTURE_FRAME_RATE = 24;
    private static final int CAPTURE_HEIGHT = 720;
    private static final int CAPTURE_WIDTH = 1280;

    /* renamed from: G */
    private static final long f21470G = -100000;
    private static final String TAG = "VideoChatOneActivity2";
    public static boolean isChatting;
    public static String videoHint;
    private Handler handler;
    private HandlerThread handlerThread;
    boolean isAddVideoHint;
    protected boolean isBreak;
    private boolean isDisable;
    private boolean isStartBilling;
    private CountDownTimer mAutoHangUpTimer;
    @BindView
    View mBigCoverBlackV;
    @BindView
    ImageView mCameraIv;
    @BindView
    LinearLayout mCameraLl;
    @BindView
    TextView mCameraTv;
    @BindView
    ImageView mCloseMicroIv;
    @BindView
    ImageView mCloseVideoIv;
    @BindView
    ConstraintLayout mContentFl;
    protected TIMConversation mConversation;
    @BindView
    TextView mDesTv;
    private boolean mFinished;
    protected int mFromType;
    @BindView
    SVGAImageView mGifSv;
    @BindView
    TextView mGiftDesTv;
    @BindView
    ImageView mGiftHeadIv;
    @BindView
    ImageView mGiftIv;
    @BindView
    LinearLayout mGiftLl;
    @BindView
    TextView mGiftNumberTv;
    @BindView
    TextView mHangUpTv;
    @BindView
    TextView mHaveOffCameraTv;
    @BindView
    ImageView mHeadIv;
    @BindView
    View mHeadLl;
    @BindView
    TextView mInfoAgeTv;
    @BindView
    ImageView mInfoHeadIv;
    @BindView
    LinearLayout mInfoLl;
    @BindView
    TextView mInfoNickTv;
    @BindView
    EditText mInputEt;
    @BindView
    LinearLayout mInputLl;
    @BindView
    TextView mLeftGoldTv;
    @BindView
    LinearLayout mLittleLl;
    private SurfaceView mLocalSurfaceView;
    private long mMyGoldNumber;
    @BindView
    TextView mNameTv;
    protected int mOtherId;
    @BindView
    ConstraintLayout mRemoteFl;
    private SurfaceView mRemoteSurfaceView;
    protected int mRoomId;
    private SensorManager mSensorManager;
    @BindView
    View mSmallCoverBlackV;
    @BindView
    RecyclerView mTextListRv;
    private VideoChatTextRecyclerAdapter mTextRecyclerAdapter;
    private CameraVideoManager mVideoManager;
    protected SoundRing soundRing;
    private List<GiftBean> mGiftBeans = new ArrayList();
    private Handler tHandler = new Handler(Looper.getMainLooper());
    private long mCurrentSecond = 0;
    private int mSingleTimeSendGiftCount = 0;
    protected boolean mHaveUserJoin = false;
    protected boolean mHaveSwitchBigToSmall = false;
    private boolean mUserSelfMute = false;
    private boolean mUserHaveMute = false;
    protected final int HANGUP_SYSTEM = 100;
    protected final int HANGUP_DESTROY = 101;
    protected final int HANGUP_TIME_OUT = 102;
    protected final int HANGUP_TTT = 103;
    protected final int HANGUP_LOOP_BREAK = 104;
    protected final int HANGUP_BILLING = 105;
    protected final int HANGUP_CLICK_BREAK = 106;
    protected final int HANGUP_BREAK = 30005;
    protected final int HANGUP_BEAN_SUSPEND = 30006;
    protected final int HANGUP_AUDIO_BREAK = Mid.brokenVoiceLineRes;
    protected final int HANGUP_USER_BREAK = Mid.brokenVIPLineRes;
    protected final int HANGUP_ACTOR_BREAK = Mid.brokenUserLineRes;
    private long startTime = System.currentTimeMillis();
    private long videoGold = 100;
    private long userGold = f21470G;
    private int retryCount = 10;
    private Runnable mTimeRunnable = new Runnable() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.41
        @Override // java.lang.Runnable
        public void run() {
            if (!VideoChatOneActivity2.this.isFinishing()) {
                VideoChatOneActivity2.this.checkGold();
                VideoChatOneActivity2.this.mCurrentSecond += 1000;
                VideoChatOneActivity2.this.mDesTv.setText(TimeUtil.m3825b(VideoChatOneActivity2.this.mCurrentSecond));
                VideoChatOneActivity2.this.tHandler.postDelayed(this, 1000L);
                if ((VideoChatOneActivity2.this.mCurrentSecond / 1000) % 10 == 0) {
                    VideoChatOneActivity2.this.getChatState();
                }
                if ((VideoChatOneActivity2.this.mCurrentSecond / 1000) % 20 == 0) {
                    VideoChatOneActivity2.this.getMyGold1();
                }
                QiNiuChecker.m3683a().m3682a(((int) VideoChatOneActivity2.this.mCurrentSecond) / AidConstants.EVENT_REQUEST_STARTED, VideoChatOneActivity2.this.isOtherIsActor(), VideoChatOneActivity2.this.mOtherId, VideoChatOneActivity2.this.mRoomId);
            }
        }
    };
    private Runnable mGiftRunnable = new Runnable() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.21
        @Override // java.lang.Runnable
        public void run() {
            VideoChatOneActivity2.this.mSingleTimeSendGiftCount = 0;
            VideoChatOneActivity2.this.startGiftOutAnim();
        }
    };

    private void toComment() {
    }

    protected int getBreakParam() {
        return 0;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // com.wasai.apk.base.BaseActivity, com.wasai.openlive.p441a.EventHandler
    public void onLocalVideoStats(IRtcEngineEventHandler.LocalVideoStats localVideoStats) {
    }

    protected void userJoined() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkGold() {
        if (!AppManager.m4489h().m4491f().isWomenActor() && this.userGold != f21470G) {
            long currentTimeMillis = ((System.currentTimeMillis() - this.startTime) / JConstants.MIN) * this.videoGold;
            if (this.userGold <= currentTimeMillis) {
                StringBuffer stringBuffer = new StringBuffer();
                try {
                    stringBuffer.append("用户");
                    stringBuffer.append(AppManager.m4489h().m4491f().t_id);
                    stringBuffer.append("女神");
                    stringBuffer.append(this.mOtherId);
                    stringBuffer.append("从");
                    stringBuffer.append(new SimpleDateFormat("HH:mm:ss").format(new Date(this.startTime)));
                    stringBuffer.append("到");
                    stringBuffer.append(new SimpleDateFormat("HH:mm:ss").format(new Date(System.currentTimeMillis())));
                    stringBuffer.append("通话");
                    stringBuffer.append(((float) ((System.currentTimeMillis() - this.startTime) / 60)) / 1000.0f);
                    stringBuffer.append("分钟,消费");
                    stringBuffer.append(currentTimeMillis);
                    stringBuffer.append(",因金币");
                    stringBuffer.append(this.userGold);
                    stringBuffer.append("不足");
                    stringBuffer.append(this.videoGold);
                    stringBuffer.append("被挂断。");
                } catch (Exception unused) {
                }
                NasiBugly.m4378a(new Throwable(stringBuffer.toString()));
                hangUp(106, AppManager.m4489h().m4491f().t_id);
            }
        }
    }

    @Override // com.wasai.openlive.activities.RtcBaseActivity, com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.support.p025v4.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        overridePendingTransition(0, 0);
        super.onCreate(bundle);
        TiSharePreferences.getInstance().init(this, TiSDKManager.getInstance());
        TiSharePreferences.getInstance().initCacheValue();
        if (AppManager.m4489h().m4491f().isSexMan()) {
            switchCamera(SharedPreferenceHelper.m4332e(this));
        } else {
            switchCamera(false);
        }
    }

    private void initRoom() {
        initVideoModule();
        rtcEngine().setVideoSource(new RtcVideoConsumer());
    }

    private void initVideoModule() {
        this.mVideoManager = videoManager();
        this.mVideoManager.setCameraStateListener(new VideoCapture.VideoCaptureStateListener() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.1
            @Override // io.agora.capture.video.camera.VideoCapture.VideoCaptureStateListener
            public void onFirstCapturedFrame(int i, int i2) {
                String str = VideoChatOneActivity2.TAG;
                Log.i(str, "onFirstCapturedFrame: " + i + "x" + i2);
            }

            @Override // io.agora.capture.video.camera.VideoCapture.VideoCaptureStateListener
            public void onCameraCaptureError(int i, String str) {
                String str2 = VideoChatOneActivity2.TAG;
                Log.i(str2, "onCameraCaptureError: error:" + i + " " + str);
                if (VideoChatOneActivity2.this.mVideoManager != null) {
                    VideoChatOneActivity2.this.mVideoManager.stopCapture();
                }
            }
        });
        this.mVideoManager.setPictureSize(CAPTURE_WIDTH, 720);
        this.mVideoManager.setFrameRate(24);
        this.mVideoManager.setFacing(0);
        this.mVideoManager.setLocalPreviewMirror(0);
        this.mLocalSurfaceView = new SurfaceView(this);
        this.mVideoManager.setLocalPreview(this.mLocalSurfaceView);
    }

    @Override // android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        this.mSensorManager.registerListener(this, this.mSensorManager.getDefaultSensor(1), 3);
        this.mVideoManager.startCapture();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        overridePendingTransition(0, 0);
        super.onPause();
    }

    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        if (!this.mFinished) {
            this.mVideoManager.stopCapture();
        }
        this.mSensorManager.unregisterListener(this);
    }

    @Override // com.wasai.openlive.activities.RtcBaseActivity, com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        hangUp(101, AppManager.m4489h().m4491f().t_id);
        stopPlay();
        cancelAutoTimer();
        Handler handler = this.tHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.tHandler = null;
        }
        SVGAImageView sVGAImageView = this.mGifSv;
        if (sVGAImageView != null) {
            sVGAImageView.m7007b();
            this.mGifSv = null;
        }
        try {
            NasiSDKManager.destroy();
        } catch (Exception e) {
            e.printStackTrace();
        }
        removeRtcEventHandler(this);
        if (rtcEngine() != null) {
            rtcEngine().leaveChannel();
        }
        HandlerThread handlerThread = this.handlerThread;
        if (handlerThread != null) {
            handlerThread.quit();
            this.handlerThread = null;
        }
        IMHelper.m4418a((OnCommonListener<Boolean>) null);
        TIMManager.getInstance().removeMessageListener(this);
        SharedPreferenceHelper.m4348a(getApplicationContext(), false);
        toComment();
        super.onDestroy();
        isChatting = false;
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_video_chat_one_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected boolean supportFullScreen() {
        getWindow().addFlags(8192);
        return true;
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        isChatting = true;
        AutoCallManager.m4450e().m4446g();
        QiNiuChecker.m3683a().m3673b();
        this.handlerThread = new HandlerThread("chat");
        this.handlerThread.start();
        this.handler = new Handler(this.handlerThread.getLooper());
        this.soundRing = getSoundRing();
        checkPermission();
        needHeader(false);
        dealCrash();
        getGiftList();
        initTextChat();
        initData(getIntent());
        TIMManager.getInstance().addMessageListener(this);
    }

    protected SoundRing getSoundRing() {
        return new SoundRing();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        initData(intent);
    }

    protected void initData(Intent intent) {
        this.mFromType = intent.getIntExtra("from_type", 0);
        this.mRoomId = intent.getIntExtra("room_id", 0);
        this.mOtherId = intent.getIntExtra("actor_id", -1);
        if (rtcEngine() != null) {
            this.handler.post(new Runnable() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.12
                @Override // java.lang.Runnable
                public void run() {
                    if (VideoChatOneActivity2.this.rtcEngine() != null) {
                        VideoChatOneActivity2.this.rtcEngine().leaveChannel();
                    }
                }
            });
        }
        if (this.mOtherId != 0) {
            initViewShow();
            initRoom();
            this.mSensorManager = (SensorManager) getSystemService("sensor");
            getActorInfo(this.mOtherId);
            initIm(false);
            this.handler.post(new Runnable() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.23
                @Override // java.lang.Runnable
                public void run() {
                    VideoChatOneActivity2.this.initHelper();
                }
            });
        }
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void invalidChat(final String str, int i) {
        if (i == this.mRoomId && !isFinishing()) {
            runOnUiThread(new Runnable() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.34
                @Override // java.lang.Runnable
                public void run() {
                    new InvalidChatDialog(VideoChatOneActivity2.this, str).show();
                }
            });
        }
    }

    private void initViewShow() {
        int i = this.mFromType;
        int i2 = 8;
        if (i == 0) {
            initAutoCountTimer();
            this.mHeadLl.setVisibility(0);
            this.mDesTv.setText(getResources().getString(R.string.apply_chat));
            LinearLayout linearLayout = this.mCameraLl;
            if (AppManager.m4489h().m4491f().isSexMan()) {
                i2 = 0;
            }
            linearLayout.setVisibility(i2);
            this.mUserSelfMute = SharedPreferenceHelper.m4332e(getApplicationContext());
            if (this.mUserSelfMute) {
                this.mCameraIv.setSelected(false);
                this.mCameraTv.setText(getResources().getString(R.string.off_camera));
                this.mCloseVideoIv.setSelected(false);
                return;
            }
            this.mCameraIv.setSelected(true);
            this.mCameraTv.setText(getResources().getString(R.string.open_camera));
            this.mCloseVideoIv.setSelected(true);
        } else if (i == 1) {
            closeView();
            this.mHangUpTv.setVisibility(8);
            this.mLittleLl.setVisibility(0);
            this.mCloseVideoIv.setVisibility(8);
            this.mCameraLl.setVisibility(8);
        } else if (i == 2) {
            this.mHeadLl.setVisibility(0);
            this.mDesTv.setText(getResources().getString(R.string.apply_chat));
            this.mCloseVideoIv.setVisibility(8);
            LinearLayout linearLayout2 = this.mCameraLl;
            if (AppManager.m4489h().m4491f().isSexMan()) {
                i2 = 0;
            }
            linearLayout2.setVisibility(i2);
            initAutoCountTimer();
        } else if (i == 3) {
            closeView();
            this.mCameraLl.setVisibility(8);
            this.mLittleLl.setVisibility(0);
            this.mHangUpTv.setVisibility(8);
            this.mUserSelfMute = SharedPreferenceHelper.m4332e(getApplicationContext());
            if (this.mUserSelfMute) {
                this.mCloseVideoIv.setSelected(false);
            } else {
                this.mCloseVideoIv.setSelected(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initIm(boolean z) {
        if (!isFinishing()) {
            if (z || !IMHelper.m4426a()) {
                int i = this.retryCount;
                if (i != 0) {
                    this.retryCount = i - 1;
                    IMHelper.m4411c();
                    IMHelper.m4418a(new OnCommonListener<Boolean>() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.37
                        /* renamed from: a  reason: avoid collision after fix types in other method */
                        public void mo3663a(Boolean bool) {
                            if (bool.booleanValue()) {
                                VideoChatOneActivity2.this.initIm(false);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            this.mConversation = TIMManager.getInstance().getConversation(TIMConversationType.C2C, String.valueOf(this.mOtherId));
            if (this.mConversation == null) {
                initIm(true);
            } else {
                TIMManager.getInstance().addMessageListener(this);
            }
        }
    }

    private void initTextChat() {
        this.mTextRecyclerAdapter = new VideoChatTextRecyclerAdapter(this);
        this.mTextListRv.setLayoutManager(new LinearLayoutManager(this));
        this.mTextListRv.setAdapter(this.mTextRecyclerAdapter);
        this.mInputEt.setOnKeyListener(new View.OnKeyListener() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.38
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (i != 66 || keyEvent.getAction() != 0) {
                    return false;
                }
                VideoChatOneActivity2.this.sendTextMessage();
                return true;
            }
        });
        this.mCloseMicroIv.setSelected(false);
        if (!TextUtils.isEmpty(videoHint)) {
            onVideoStartSocketHint(videoHint);
        }
    }

    private void initAutoCountTimer() {
        cancelAutoTimer();
        if (this.mAutoHangUpTimer == null) {
            this.mAutoHangUpTimer = new CountDownTimer(BaseConstants.DEFAULT_MSG_TIMEOUT, 1000L) { // from class: com.wasai.apk.activity.VideoChatOneActivity2.39
                @Override // android.os.CountDownTimer
                public void onTick(long j) {
                }

                @Override // android.os.CountDownTimer
                public void onFinish() {
                    VideoChatOneActivity2.this.countDownFinish();
                }
            };
            this.mAutoHangUpTimer.start();
        }
    }

    protected void countDownFinish() {
        ToastUtil.m3822a(getApplication(), (int) R.string.no_response);
        hangUp(102, AppManager.m4489h().m4491f().t_id);
    }

    protected void cancelAutoTimer() {
        CountDownTimer countDownTimer = this.mAutoHangUpTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.mAutoHangUpTimer = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeView() {
        this.mHeadLl.setVisibility(8);
    }

    protected void playMusic() {
        SoundRing qVar = this.soundRing;
        if (qVar != null) {
            qVar.m3832a();
        }
    }

    protected void stopPlay() {
        SoundRing qVar = this.soundRing;
        if (qVar != null) {
            qVar.m3831b();
        }
    }

    protected void initHelper() {
        if (!isFinishing() && rtcEngine() != null) {
            rtcEngine().setChannelProfile(1);
            rtcEngine().enableVideo();
            rtcEngine().setVideoEncoderConfiguration(new VideoEncoderConfiguration(VideoEncoderConfiguration.VD_640x360, VideoEncoderConfiguration.FRAME_RATE.FRAME_RATE_FPS_24, 0, VideoEncoderConfiguration.ORIENTATION_MODE.ORIENTATION_MODE_FIXED_PORTRAIT));
            rtcEngine().setClientRole(1);
            getAgoraToken(this.mRoomId);
        }
    }

    private void getAgoraToken(final int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("channel", Integer.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21766O).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<AgoraVideoSignBean>>() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.40
            /* renamed from: a */
            public void onResponse(BaseResponse<AgoraVideoSignBean> baseResponse, int i2) {
                if (!VideoChatOneActivity2.this.isFinishing()) {
                    boolean z = false;
                    if (baseResponse != null) {
                        if (baseResponse.m_istatus == 1) {
                            final AgoraVideoSignBean agoraVideoSignBean = baseResponse.m_object;
                            if (agoraVideoSignBean != null) {
                                VideoChatOneActivity2.this.runOnUiThread(new Runnable() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.40.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        int joinChannel = VideoChatOneActivity2.this.rtcEngine().joinChannel(agoraVideoSignBean.token, String.valueOf(i), "", Integer.parseInt(VideoChatOneActivity2.this.getUserId()));
                                        if (joinChannel != 0) {
                                            ToastUtil.m3820a(RtcEngine.getErrorDescription(Math.abs(joinChannel)));
                                        }
                                    }
                                });
                                z = true;
                            } else {
                                ToastUtil.m3823a((int) R.string.system_error);
                            }
                        } else if (baseResponse.m_istatus != -7) {
                            if (baseResponse.m_istatus == -10) {
                                ConnectHelper.get().checkLogin();
                            }
                            ToastUtil.m3820a(baseResponse.m_strMessage);
                        }
                        if (!z) {
                            VideoChatOneActivity2.this.dismissLoadingDialog();
                        }
                    }
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i2) {
                if (!VideoChatOneActivity2.this.isFinishing()) {
                    super.onError(eVar, exc, i2);
                    VideoChatOneActivity2.this.dismissLoadingDialog();
                    ToastUtil.m3823a((int) R.string.system_error);
                }
            }
        });
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void brokenVIPLineRes(int i, int i2, int i3) {
        if (i == this.mRoomId) {
            ToastUtil.m3823a((int) R.string.have_hang_up_one);
            hangUp(i3, AppManager.m4489h().m4491f().t_id);
        }
    }

    protected ViewGroup getSurfaceViewFl() {
        return this.mContentFl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void switchBigAndSmall(boolean z) {
        try {
            try {
                this.mContentFl.removeAllViews();
                this.mRemoteFl.removeAllViews();
                if (z) {
                    this.mHaveSwitchBigToSmall = true;
                    this.mRemoteFl.addView(this.mLocalSurfaceView);
                    this.mContentFl.addView(this.mRemoteSurfaceView);
                    this.mLocalSurfaceView.setZOrderMediaOverlay(true);
                    this.mLocalSurfaceView.setZOrderOnTop(true);
                    this.mRemoteSurfaceView.setZOrderMediaOverlay(false);
                    this.mRemoteSurfaceView.setZOrderOnTop(false);
                    if (!(this.mFromType == 0 || this.mFromType == 3)) {
                        if ((this.mFromType == 1 || this.mFromType == 2) && this.mUserHaveMute) {
                            this.mBigCoverBlackV.setVisibility(0);
                            this.mSmallCoverBlackV.setVisibility(8);
                            this.mHaveOffCameraTv.setVisibility(0);
                        }
                    }
                    if (this.mUserSelfMute) {
                        this.mLocalSurfaceView.setVisibility(4);
                        this.mSmallCoverBlackV.setVisibility(0);
                        this.mBigCoverBlackV.setVisibility(8);
                    }
                } else {
                    this.mHaveSwitchBigToSmall = false;
                    this.mRemoteFl.addView(this.mRemoteSurfaceView);
                    this.mContentFl.addView(this.mLocalSurfaceView);
                    this.mLocalSurfaceView.setZOrderMediaOverlay(false);
                    this.mLocalSurfaceView.setZOrderOnTop(false);
                    this.mRemoteSurfaceView.setZOrderMediaOverlay(true);
                    this.mRemoteSurfaceView.setZOrderOnTop(true);
                    if (!(this.mFromType == 0 || this.mFromType == 3)) {
                        if ((this.mFromType == 1 || this.mFromType == 2) && this.mUserHaveMute) {
                            this.mRemoteSurfaceView.setVisibility(4);
                            this.mSmallCoverBlackV.setVisibility(0);
                            this.mBigCoverBlackV.setVisibility(8);
                            this.mHaveOffCameraTv.setVisibility(8);
                        }
                    }
                    if (this.mUserSelfMute) {
                        this.mBigCoverBlackV.setVisibility(0);
                        this.mSmallCoverBlackV.setVisibility(8);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            this.mRemoteFl.setEnabled(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isOtherIsActor() {
        int i = this.mFromType;
        return i == 0 || i == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startCountTime() {
        if (!getIntent().getBooleanExtra("start_timer", true)) {
            this.isStartBilling = true;
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("anthorId", String.valueOf(this.mOtherId));
        hashMap.put("userId", getUserId());
        hashMap.put("chatType", 1);
        hashMap.put("roomId", String.valueOf(this.mRoomId));
        OkHttpUtils.m387e().m380a(ChatApi.f21776Y).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.2
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                if (!(baseResponse != null && baseResponse.m_istatus == 1)) {
                    if (baseResponse == null) {
                        ToastUtil.m3822a(VideoChatOneActivity2.this.getApplicationContext(), (int) R.string.please_retry);
                    } else if (baseResponse.m_istatus == -7) {
                        VipAlertActivity.start(VideoChatOneActivity2.this);
                    } else if (!TextUtils.isEmpty(baseResponse.m_strMessage)) {
                        ToastUtil.m3821a(VideoChatOneActivity2.this.getApplicationContext(), baseResponse.m_strMessage);
                    }
                    VideoChatOneActivity2.this.cancelAutoTimer();
                    return;
                }
                VideoChatOneActivity2.this.isStartBilling = true;
                C6047k.m3851a("开始计时成功");
            }
        });
    }

    private void getActorInfo(int i) {
        if (!isFinishing()) {
            HashMap hashMap = new HashMap();
            hashMap.put("userId", String.valueOf(i));
            OkHttpUtils.m387e().m380a(ChatApi.f21946k).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<PersonBean>>() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.3
                /* renamed from: a */
                public void onResponse(BaseResponse<PersonBean> baseResponse, int i2) {
                    PersonBean personBean;
                    if (baseResponse != null && baseResponse.m_istatus == 1 && (personBean = baseResponse.m_object) != null && !VideoChatOneActivity2.this.isFinishing()) {
                        VideoChatOneActivity2.this.updateUser(personBean);
                    }
                }
            });
            getActorInfo1(i + "");
        }
    }

    protected void updateUser(PersonBean personBean) {
        this.mNameTv.setText(personBean.t_nickName);
        this.mInfoNickTv.setText(personBean.t_nickName);
        this.mInfoAgeTv.setText(String.valueOf(personBean.t_age));
        String str = personBean.t_handImg;
        if (!TextUtils.isEmpty(str)) {
            ImageLoadHelper.m4394a(this, str, this.mHeadIv, 5, DevicesUtil.m3873a(this, 50.0f), DevicesUtil.m3873a(this, 50.0f));
            ImageLoadHelper.m4390c(this, str, this.mGiftHeadIv);
            ImageLoadHelper.m4390c(this, str, this.mInfoHeadIv);
        } else {
            this.mHeadIv.setImageResource(R.drawable.default_head_img);
            this.mGiftHeadIv.setImageResource(R.drawable.default_head_img);
            this.mInfoHeadIv.setImageResource(R.drawable.default_head_img);
        }
        int i = this.mFromType;
        if ((i == 1 || i == 2) && !TextUtils.isEmpty(personBean.balance)) {
            this.mLeftGoldTv.setText(getString(R.string.left_gold_one) + personBean.balance);
            this.mLeftGoldTv.setVisibility(0);
        }
    }

    private void getActorInfo1(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", Integer.valueOf(AppManager.m4489h().m4491f().t_id));
        hashMap.put("coverUserId", str);
        OkHttpUtils.m387e().m380a(ChatApi.f21951p).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<ActorInfoBean<CoverUrlBean, LabelBean, ChargeBean, InfoRoomBean>>>() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.4
            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
            }

            /* renamed from: a */
            public void onResponse(BaseResponse<ActorInfoBean<CoverUrlBean, LabelBean, ChargeBean, InfoRoomBean>> baseResponse, int i) {
                if (!VideoChatOneActivity2.this.isFinishing() && baseResponse != null) {
                    try {
                        if (baseResponse.m_istatus == 1) {
                            VideoChatOneActivity2.this.videoGold = baseResponse.m_object.anchorSetup.get(0).t_video_gold;
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        });
    }

    @OnClick
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_send /* 2131296415 */:
                sendTextMessage();
                return;
            case R.id.camera_ll /* 2131296432 */:
                if (AppManager.m4489h().m4491f().isSexMan()) {
                    switchCamera(!SharedPreferenceHelper.m4332e(this));
                    return;
                } else {
                    switchCamera(false);
                    return;
                }
            case R.id.change_iv /* 2131296449 */:
                if (rtcEngine() != null) {
                    onCameraChangeRequested();
                    return;
                }
                return;
            case R.id.close_micro_iv /* 2131296496 */:
                clickMicro();
                return;
            case R.id.close_video_iv /* 2131296501 */:
                if (AppManager.m4489h().m4491f().isSexMan()) {
                    clickCamera();
                    return;
                }
                return;
            case R.id.content_fl /* 2131296541 */:
            case R.id.text_cover_v /* 2131297286 */:
                if (this.mHeadLl.getVisibility() != 0) {
                    if (this.mLittleLl.getVisibility() == 0) {
                        this.mLittleLl.setVisibility(4);
                        this.mTextListRv.setVisibility(8);
                        this.mInputLl.setVisibility(8);
                        return;
                    }
                    this.mLittleLl.setVisibility(0);
                    this.mTextListRv.setVisibility(0);
                    return;
                }
                return;
            case R.id.hang_up_iv /* 2131296752 */:
            case R.id.hang_up_tv /* 2131296753 */:
                new AlertDialog.Builder(this.mContext).setMessage("你确定退出聊天吗？").setNegativeButton("再聊一会", (DialogInterface.OnClickListener) null).setPositiveButton("狠心挂断", new DialogInterface.OnClickListener() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.5
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        VideoChatOneActivity2.this.hangUp(106, AppManager.m4489h().m4491f().t_id);
                    }
                }).create().show();
                return;
            case R.id.message_iv /* 2131296931 */:
                if (this.mInputLl.getVisibility() != 0) {
                    this.mInputLl.setVisibility(0);
                    showSpan();
                    return;
                }
                this.mInputLl.setVisibility(8);
                return;
            case R.id.remote_fl /* 2131297113 */:
                this.mRemoteFl.setEnabled(false);
                switchBigAndSmall(!this.mHaveSwitchBigToSmall);
                return;
            case R.id.reward_iv /* 2131297120 */:
                showRewardDialog();
                return;
            default:
                return;
        }
    }

    private void onCameraChangeRequested() {
        this.mVideoManager.switchCamera();
    }

    private void clickMicro() {
        if (this.mCloseMicroIv.isSelected()) {
            this.mCloseMicroIv.setSelected(false);
            if (rtcEngine() != null) {
                rtcEngine().muteLocalAudioStream(false);
                return;
            }
            return;
        }
        this.mCloseMicroIv.setSelected(true);
        if (rtcEngine() != null) {
            rtcEngine().muteLocalAudioStream(true);
        }
    }

    protected void switchCamera(boolean z) {
        if (z) {
            this.mCameraIv.setSelected(false);
            this.mCameraTv.setText(getResources().getString(R.string.off_camera));
            this.mCloseVideoIv.setSelected(false);
            SharedPreferenceHelper.m4348a(getApplicationContext(), true);
            if (this.mHaveSwitchBigToSmall) {
                SurfaceView surfaceView = this.mLocalSurfaceView;
                if (surfaceView != null) {
                    surfaceView.setVisibility(4);
                }
                this.mSmallCoverBlackV.setVisibility(0);
                this.mBigCoverBlackV.setVisibility(8);
            } else {
                this.mBigCoverBlackV.setVisibility(0);
                this.mSmallCoverBlackV.setVisibility(8);
            }
            this.mUserSelfMute = true;
            return;
        }
        this.mCameraIv.setSelected(true);
        this.mCameraTv.setText(getResources().getString(R.string.open_camera));
        this.mCloseVideoIv.setSelected(true);
        SharedPreferenceHelper.m4348a(getApplicationContext(), false);
        if (this.mHaveSwitchBigToSmall) {
            this.mBigCoverBlackV.setVisibility(8);
            this.mSmallCoverBlackV.setVisibility(8);
            this.mHaveOffCameraTv.setVisibility(8);
            SurfaceView surfaceView2 = this.mLocalSurfaceView;
            if (surfaceView2 != null) {
                surfaceView2.setVisibility(0);
            }
        } else {
            this.mBigCoverBlackV.setVisibility(8);
            this.mSmallCoverBlackV.setVisibility(8);
            this.mHaveOffCameraTv.setVisibility(8);
            SurfaceView surfaceView3 = this.mLocalSurfaceView;
            if (surfaceView3 != null) {
                surfaceView3.setVisibility(0);
            }
        }
        this.mUserSelfMute = false;
    }

    private void clickCamera() {
        if (this.mCloseVideoIv.isSelected()) {
            this.mCloseVideoIv.setSelected(false);
            SharedPreferenceHelper.m4348a(getApplicationContext(), true);
            if (this.mHaveSwitchBigToSmall) {
                SurfaceView surfaceView = this.mLocalSurfaceView;
                if (surfaceView != null) {
                    surfaceView.setVisibility(4);
                }
                this.mSmallCoverBlackV.setVisibility(0);
                this.mBigCoverBlackV.setVisibility(8);
            } else {
                this.mBigCoverBlackV.setVisibility(0);
                this.mSmallCoverBlackV.setVisibility(8);
            }
            if (rtcEngine() != null) {
                rtcEngine().enableLocalVideo(false);
                this.mUserSelfMute = true;
                return;
            }
            return;
        }
        this.mCloseVideoIv.setSelected(true);
        SharedPreferenceHelper.m4348a(getApplicationContext(), false);
        if (this.mHaveSwitchBigToSmall) {
            this.mBigCoverBlackV.setVisibility(8);
            this.mSmallCoverBlackV.setVisibility(8);
            this.mHaveOffCameraTv.setVisibility(8);
            SurfaceView surfaceView2 = this.mLocalSurfaceView;
            if (surfaceView2 != null) {
                surfaceView2.setVisibility(0);
            }
        } else {
            this.mBigCoverBlackV.setVisibility(8);
            this.mSmallCoverBlackV.setVisibility(8);
            this.mHaveOffCameraTv.setVisibility(8);
            SurfaceView surfaceView3 = this.mLocalSurfaceView;
            if (surfaceView3 != null) {
                surfaceView3.setVisibility(0);
            }
        }
        if (rtcEngine() != null) {
            rtcEngine().enableLocalVideo(true);
            this.mUserSelfMute = false;
        }
    }

    protected void hangUp(int i, int i2) {
        C6047k.m3851a("hangUp: type=" + i + " id=" + i2);
        if (i == 100 || i2 == AppManager.m4489h().m4491f().t_id || i2 == this.mOtherId) {
            finish();
            if (i == 30019 || i == 30020) {
                this.isBreak = true;
            }
            if (!this.isBreak) {
                this.isBreak = true;
                requestBreak(i, this.mRoomId);
            }
        }
    }

    protected void requestBreak(final int i, final int i2) {
        if (i2 != 0 && i != 30019 && i != 30020 && i != 30005) {
            HashMap hashMap = new HashMap();
            hashMap.put("userId", getUserId());
            hashMap.put("roomId", String.valueOf(i2));
            if (getBreakParam() != 0) {
                hashMap.put("breakType", Integer.valueOf(getBreakParam()));
            }
            OkHttpUtils.m387e().m380a(ChatApi.f21768Q).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.6
                /* renamed from: a */
                public void onResponse(BaseResponse baseResponse, int i3) {
                    if (baseResponse != null && baseResponse.m_istatus == 1) {
                        C6047k.m3851a("hangUp Ok: type=" + i + " roomId=" + i2 + " otherId=" + VideoChatOneActivity2.this.mOtherId);
                    }
                }
            });
        }
    }

    private void getGiftList() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21808ad).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseListResponse<GiftBean>>() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.7
            /* renamed from: a */
            public void onResponse(BaseListResponse<GiftBean> baseListResponse, int i) {
                List<GiftBean> list;
                if (baseListResponse != null && baseListResponse.m_istatus == 1 && (list = baseListResponse.m_object) != null && list.size() > 0) {
                    VideoChatOneActivity2.this.mGiftBeans = list;
                }
            }
        });
    }

    private void showRewardDialog() {
        Dialog dialog = new Dialog(this, R.style.DialogStyle);
        View inflate = LayoutInflater.from(this).inflate(R.layout.dialog_gift_layout, (ViewGroup) null);
        setGiftDialogView(inflate, dialog);
        dialog.setContentView(inflate);
        Point point = new Point();
        getWindowManager().getDefaultDisplay().getSize(point);
        Window window = dialog.getWindow();
        if (window != null) {
            window.getAttributes().width = point.x;
            window.setGravity(80);
            window.setWindowAnimations(R.style.BottomPopupAnimation);
        }
        dialog.setCanceledOnTouchOutside(true);
        if (!isFinishing()) {
            dialog.show();
        }
    }

    private void setGiftDialogView(View view, final Dialog dialog) {
        TextView textView;
        final RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.gift_rv);
        final RecyclerView recyclerView2 = (RecyclerView) view.findViewById(R.id.red_rv);
        final LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.indicator_ll);
        final TextView textView2 = (TextView) view.findViewById(R.id.gift_tv);
        final TextView textView3 = (TextView) view.findViewById(R.id.red_tv);
        TextView textView4 = (TextView) view.findViewById(R.id.charge_tv);
        TextView textView5 = (TextView) view.findViewById(R.id.reward_tv);
        int i = 1;
        textView2.setSelected(true);
        int i2 = 0;
        textView3.setSelected(false);
        recyclerView.setVisibility(0);
        recyclerView2.setVisibility(8);
        linearLayout.setVisibility(0);
        getMyGold((TextView) view.findViewById(R.id.gold_tv));
        ArrayList arrayList = new ArrayList();
        List<GiftBean> list = this.mGiftBeans;
        if (list == null || list.size() <= 0) {
            textView = textView5;
        } else {
            int size = this.mGiftBeans.size() / 8;
            int size2 = this.mGiftBeans.size() % 8;
            if (size > 0) {
                while (i <= size) {
                    int i3 = i - 1;
                    arrayList.add(i3, this.mGiftBeans.subList(i3 * 8, i * 8));
                    i++;
                    textView5 = textView5;
                }
                textView = textView5;
                if (size2 != 0) {
                    List<GiftBean> list2 = this.mGiftBeans;
                    arrayList.add(size, list2.subList(size * 8, list2.size()));
                    i2 = 0;
                } else {
                    i2 = 0;
                }
            } else {
                textView = textView5;
                i2 = 0;
                arrayList.add(0, this.mGiftBeans);
            }
        }
        final ArrayList arrayList2 = new ArrayList();
        ViewPagerLayoutManager viewPagerLayoutManager = new ViewPagerLayoutManager(this, i2);
        recyclerView.setLayoutManager(viewPagerLayoutManager);
        final GiftViewPagerRecyclerAdapter sVar = new GiftViewPagerRecyclerAdapter(this);
        recyclerView.setAdapter(sVar);
        if (arrayList.size() > 0) {
            sVar.m4825a(arrayList);
            while (i2 < arrayList.size()) {
                ImageView imageView = new ImageView(getApplicationContext());
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(DevicesUtil.m3873a(getApplicationContext(), 6.0f), DevicesUtil.m3873a(getApplicationContext(), 6.0f));
                layoutParams.leftMargin = 10;
                imageView.setLayoutParams(layoutParams);
                if (i2 == 0) {
                    imageView.setImageResource(R.drawable.shape_gift_indicator_white_back);
                } else {
                    imageView.setImageResource(R.drawable.shape_gift_indicator_gray_back);
                }
                arrayList2.add(imageView);
                linearLayout.addView(imageView);
                i2++;
                arrayList = arrayList;
            }
        }
        viewPagerLayoutManager.m3686a(new OnViewPagerListener() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.8
            @Override // com.wasai.apk.p431f.OnViewPagerListener
            /* renamed from: a */
            public void mo4111a() {
            }

            @Override // com.wasai.apk.p431f.OnViewPagerListener
            /* renamed from: a */
            public void mo4109a(boolean z, int i4) {
            }

            @Override // com.wasai.apk.p431f.OnViewPagerListener
            /* renamed from: a */
            public void mo4110a(int i4, boolean z) {
                if (arrayList2.size() > 0) {
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        if (i5 == i4) {
                            ((ImageView) arrayList2.get(i5)).setImageResource(R.drawable.shape_gift_indicator_white_back);
                        } else {
                            ((ImageView) arrayList2.get(i5)).setImageResource(R.drawable.shape_gift_indicator_gray_back);
                        }
                    }
                }
            }
        });
        recyclerView2.setLayoutManager(new GridLayoutManager(getApplicationContext(), 3));
        final GoldGridRecyclerAdapter tVar = new GoldGridRecyclerAdapter(this);
        recyclerView2.setAdapter(tVar);
        tVar.m4821a(getLocalRedList());
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (!textView2.isSelected()) {
                    textView2.setSelected(true);
                    textView3.setSelected(false);
                    recyclerView.setVisibility(0);
                    recyclerView2.setVisibility(8);
                    linearLayout.setVisibility(0);
                }
            }
        });
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (!textView3.isSelected()) {
                    textView3.setSelected(true);
                    textView2.setSelected(false);
                    recyclerView2.setVisibility(0);
                    recyclerView.setVisibility(8);
                    linearLayout.setVisibility(4);
                }
            }
        });
        textView4.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.11
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                VideoChatOneActivity2.this.startActivity(new Intent(VideoChatOneActivity2.this.getApplicationContext(), ChargeActivity.class));
                dialog.dismiss();
            }
        });
        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.13
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                if (VideoChatOneActivity2.this.mGiftBeans != null && VideoChatOneActivity2.this.mGiftBeans.size() > 0) {
                    for (GiftBean giftBean : VideoChatOneActivity2.this.mGiftBeans) {
                        giftBean.isSelected = false;
                    }
                }
            }
        });
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.14
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (textView2.isSelected()) {
                    GiftBean a = sVar.m4827a();
                    if (a == null) {
                        ToastUtil.m3822a(VideoChatOneActivity2.this.getApplicationContext(), (int) R.string.please_select_gift);
                        return;
                    } else if (a.t_gift_gold > VideoChatOneActivity2.this.mMyGoldNumber) {
                        ToastUtil.m3822a(VideoChatOneActivity2.this.getApplicationContext(), (int) R.string.gold_not_enough);
                        return;
                    } else {
                        VideoChatOneActivity2.this.reWardGift(a);
                    }
                } else {
                    GoldBean a2 = tVar.m4823a();
                    if (a2 == null) {
                        ToastUtil.m3822a(VideoChatOneActivity2.this.getApplicationContext(), (int) R.string.please_select_gold);
                        return;
                    } else if (a2.goldNumber > VideoChatOneActivity2.this.mMyGoldNumber) {
                        ToastUtil.m3822a(VideoChatOneActivity2.this.getApplicationContext(), (int) R.string.gold_not_enough);
                        return;
                    } else {
                        VideoChatOneActivity2.this.reWardGold(a2.goldNumber);
                    }
                }
                dialog.dismiss();
            }
        });
    }

    private List<GoldBean> getLocalRedList() {
        ArrayList arrayList = new ArrayList();
        GoldBean goldBean = new GoldBean();
        goldBean.resourceId = R.drawable.reward_gold_one;
        goldBean.goldNumber = 99;
        GoldBean goldBean2 = new GoldBean();
        goldBean2.resourceId = R.drawable.reward_gold_two;
        goldBean2.goldNumber = 188;
        GoldBean goldBean3 = new GoldBean();
        goldBean3.resourceId = R.drawable.reward_gold_three;
        goldBean3.goldNumber = im_common.BU_FRIEND;
        GoldBean goldBean4 = new GoldBean();
        goldBean4.resourceId = R.drawable.reward_gold_four;
        goldBean4.goldNumber = GLMapStaticValue.MAPRENDER_CAN_STOP_AND_FULLSCREEN_RENDEROVER;
        GoldBean goldBean5 = new GoldBean();
        goldBean5.resourceId = R.drawable.reward_gold_five;
        goldBean5.goldNumber = 1314;
        GoldBean goldBean6 = new GoldBean();
        goldBean6.resourceId = R.drawable.reward_gold_six;
        goldBean6.goldNumber = 8888;
        arrayList.add(0, goldBean);
        arrayList.add(1, goldBean2);
        arrayList.add(2, goldBean3);
        arrayList.add(3, goldBean4);
        arrayList.add(4, goldBean5);
        arrayList.add(5, goldBean6);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reWardGift(final GiftBean giftBean) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("coverConsumeUserId", String.valueOf(this.mOtherId));
        hashMap.put("giftId", String.valueOf(giftBean.t_gift_id));
        hashMap.put("giftNum", "1");
        OkHttpUtils.m387e().m380a(ChatApi.f21809ae).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.15
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                if (baseResponse == null) {
                    ToastUtil.m3822a(VideoChatOneActivity2.this.getApplicationContext(), (int) R.string.pay_fail);
                } else if (baseResponse.m_istatus == 1) {
                    CustomMessageBean customMessageBean = new CustomMessageBean();
                    customMessageBean.type = "1";
                    customMessageBean.gift_id = giftBean.t_gift_id;
                    customMessageBean.gift_name = giftBean.t_gift_name;
                    customMessageBean.gift_still_url = giftBean.t_gift_still_url;
                    customMessageBean.gift_gif_url = giftBean.t_gift_gif_url;
                    customMessageBean.gold_number = giftBean.t_gift_gold;
                    String a = JSON.m17447a(customMessageBean);
                    if (!TextUtils.isEmpty(a)) {
                        TIMCustomElem tIMCustomElem = new TIMCustomElem();
                        tIMCustomElem.setData(a.getBytes());
                        tIMCustomElem.setDesc(VideoChatOneActivity2.this.getString(R.string.get_a_gift));
                        VideoChatOneActivity2.this.sendMessage(tIMCustomElem);
                    } else {
                        ToastUtil.m3822a(VideoChatOneActivity2.this.getApplicationContext(), (int) R.string.element_custom_send_fail);
                    }
                    VideoChatOneActivity2.this.startGif(giftBean.t_gift_gif_url);
                    VideoChatOneActivity2.this.startGiftInAnim(customMessageBean, true, false);
                } else if (baseResponse.m_istatus == -1) {
                    ToastUtil.m3822a(VideoChatOneActivity2.this.getApplicationContext(), (int) R.string.gold_not_enough);
                } else {
                    ToastUtil.m3822a(VideoChatOneActivity2.this.getApplicationContext(), (int) R.string.pay_fail);
                }
            }
        });
    }

    private void getMyGold(final TextView textView) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21755D).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<BalanceBean>>() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.16
            /* renamed from: a */
            public void onResponse(BaseResponse<BalanceBean> baseResponse, int i) {
                BalanceBean balanceBean;
                if (baseResponse != null && baseResponse.m_istatus == 1 && (balanceBean = baseResponse.m_object) != null) {
                    VideoChatOneActivity2.this.mMyGoldNumber = balanceBean.amount;
                    VideoChatOneActivity2.this.userGold = balanceBean.amount;
                    textView.setText(VideoChatOneActivity2.this.getResources().getString(R.string.can_use_gold) + VideoChatOneActivity2.this.mMyGoldNumber);
                    textView.setVisibility(0);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getMyGold1() {
        if (!AppManager.m4489h().m4491f().isWomenActor()) {
            HashMap hashMap = new HashMap();
            hashMap.put("userId", getUserId());
            OkHttpUtils.m387e().m380a(ChatApi.f21755D).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<BalanceBean>>() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.17
                /* renamed from: a */
                public void onResponse(BaseResponse<BalanceBean> baseResponse, int i) {
                    BalanceBean balanceBean;
                    if (baseResponse != null && baseResponse.m_istatus == 1 && (balanceBean = baseResponse.m_object) != null) {
                        VideoChatOneActivity2.this.mMyGoldNumber = balanceBean.amount;
                        VideoChatOneActivity2.this.userGold = balanceBean.amount;
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reWardGold(final int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("coverConsumeUserId", String.valueOf(this.mOtherId));
        hashMap.put("gold", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21807ac).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.18
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i2) {
                if (baseResponse == null) {
                    ToastUtil.m3822a(VideoChatOneActivity2.this.getApplicationContext(), (int) R.string.pay_fail);
                } else if (baseResponse.m_istatus == 1) {
                    CustomMessageBean customMessageBean = new CustomMessageBean();
                    customMessageBean.type = "0";
                    customMessageBean.gold_number = i;
                    customMessageBean.gift_name = VideoChatOneActivity2.this.getResources().getString(R.string.gold);
                    String a = JSON.m17447a(customMessageBean);
                    if (!TextUtils.isEmpty(a)) {
                        TIMCustomElem tIMCustomElem = new TIMCustomElem();
                        tIMCustomElem.setData(a.getBytes());
                        tIMCustomElem.setDesc(VideoChatOneActivity2.this.getString(R.string.get_a_gift));
                        VideoChatOneActivity2.this.sendMessage(tIMCustomElem);
                    } else {
                        ToastUtil.m3822a(VideoChatOneActivity2.this.getApplicationContext(), (int) R.string.element_custom_send_fail);
                    }
                    VideoChatOneActivity2.this.startGiftInAnim(customMessageBean, true, true);
                } else if (baseResponse.m_istatus == -1) {
                    ToastUtil.m3822a(VideoChatOneActivity2.this.getApplicationContext(), (int) R.string.gold_not_enough);
                } else {
                    ToastUtil.m3822a(VideoChatOneActivity2.this.getApplicationContext(), (int) R.string.system_error);
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i2) {
                super.onError(eVar, exc, i2);
                ToastUtil.m3822a(VideoChatOneActivity2.this.getApplicationContext(), (int) R.string.system_error);
            }
        });
    }

    protected void checkPermission() {
        if (Build.VERSION.SDK_INT >= 23) {
            ArrayList arrayList = new ArrayList();
            if (ActivityCompat.m24400b(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
            }
            if (ActivityCompat.m24400b(this, "android.permission.CAMERA") != 0) {
                arrayList.add("android.permission.CAMERA");
            }
            if (ActivityCompat.m24400b(this, "android.permission.RECORD_AUDIO") != 0) {
                arrayList.add("android.permission.RECORD_AUDIO");
            }
            if (ActivityCompat.m24400b(this, "android.permission.READ_PHONE_STATE") != 0) {
                arrayList.add("android.permission.READ_PHONE_STATE");
            }
            if (ActivityCompat.m24400b(this, "android.permission.READ_EXTERNAL_STORAGE") != 0) {
                arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
            }
            if (arrayList.size() != 0) {
                ActivityCompat.m24857a(this, (String[]) arrayList.toArray(new String[0]), 100);
            }
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return i == 4 || super.onKeyDown(i, keyEvent);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onHangUp(int i, int i2) {
        if (i == this.mRoomId) {
            int i3 = 30005;
            if (i2 == 0) {
                i3 = 100;
            }
            hangUp(i3, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startGiftInAnim(CustomMessageBean customMessageBean, boolean z, boolean z2) {
        String str;
        String trim = this.mGiftDesTv.getText().toString().trim();
        if ((!TextUtils.isEmpty(trim) && !trim.contains(customMessageBean.gift_name)) || z2) {
            this.mSingleTimeSendGiftCount = 0;
        }
        this.mSingleTimeSendGiftCount++;
        if (this.mSingleTimeSendGiftCount == 1) {
            if (z) {
                str = getResources().getString(R.string.send_to) + customMessageBean.gift_name;
            } else {
                str = getResources().getString(R.string.send_you) + customMessageBean.gift_name;
            }
            this.mGiftDesTv.setText(str);
            if (z2) {
                this.mGiftIv.setImageResource(R.drawable.ic_gold);
                this.mGiftNumberTv.setText(getResources().getString(R.string.multi) + customMessageBean.gold_number);
            } else {
                ImageLoadHelper.m4396a(this, customMessageBean.gift_still_url, this.mGiftIv);
                this.mGiftNumberTv.setText(getResources().getString(R.string.multi) + this.mSingleTimeSendGiftCount);
            }
            this.mGiftLl.setVisibility(0);
            this.mGiftLl.clearAnimation();
            TranslateAnimation translateAnimation = (TranslateAnimation) AnimationUtils.loadAnimation(getApplicationContext(), R.anim.lp_gift_in);
            this.mGiftLl.setAnimation(translateAnimation);
            translateAnimation.start();
            this.tHandler.removeCallbacks(this.mGiftRunnable);
            translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.19
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    VideoChatOneActivity2.this.tHandler.postDelayed(VideoChatOneActivity2.this.mGiftRunnable, 3000L);
                }
            });
        } else if (!z2) {
            this.mGiftNumberTv.setText(getResources().getString(R.string.multi) + this.mSingleTimeSendGiftCount);
            this.tHandler.removeCallbacks(this.mGiftRunnable);
            this.tHandler.postDelayed(this.mGiftRunnable, 3000L);
            startComboAnim(this.mGiftNumberTv);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startGiftOutAnim() {
        this.mGiftLl.clearAnimation();
        Animation loadAnimation = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.lp_gift_out);
        this.mGiftLl.setAnimation(loadAnimation);
        loadAnimation.start();
        loadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.20
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                if (VideoChatOneActivity2.this.mSingleTimeSendGiftCount != 1) {
                    VideoChatOneActivity2.this.mGiftLl.setVisibility(8);
                }
            }
        });
    }

    private void startComboAnim(TextView textView) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, "scaleX", 1.8f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, "scaleY", 1.8f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new OvershootInterpolator());
        animatorSet.playTogether(ofFloat, ofFloat2);
        animatorSet.start();
    }

    private void dealCrash() {
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.22
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                Process.killProcess(Process.myPid());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity
    public void beenShutDown() {
        this.isStartBilling = false;
        this.isDisable = true;
        hangUp(30006, AppManager.m4489h().m4491f().t_id);
    }

    private boolean isActor() {
        int i = this.mFromType;
        return i == 1 || i == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getChatState() {
        if (!NetWorkUtils.IsNetWorkEnable(this)) {
            exit(true, -1);
        }
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("videoUserId", isActor() ? Integer.valueOf(this.mOtherId) : getUserId());
        hashMap.put("videoCoverUserId", isActor() ? getUserId() : Integer.valueOf(this.mOtherId));
        hashMap.put("roomId", Integer.valueOf(this.mRoomId));
        OkHttpUtils.m387e().m380a(ChatApi.f21894cJ).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<Integer>>() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.24
            /* renamed from: a */
            public void onResponse(BaseResponse<Integer> baseResponse, int i) {
                if (baseResponse == null || baseResponse.m_istatus != 1 || baseResponse.m_object == null) {
                    VideoChatOneActivity2.this.exit(true, -2);
                } else if (baseResponse.m_object.intValue() != 1) {
                    ToastUtil.m3820a("视频已挂断");
                    VideoChatOneActivity2.this.hangUp(104, AppManager.m4489h().m4491f().t_id);
                }
            }
        });
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void moneyNotEnough() {
        int i = this.mFromType;
        if ((i == 0 || i == 3) && !isFinishing()) {
            showGoldJustEnoughDialog();
        }
    }

    private void showGoldJustEnoughDialog() {
        Dialog dialog = new Dialog(this, R.style.DialogStyle);
        View inflate = LayoutInflater.from(this).inflate(R.layout.dialog_money_not_enough_layout, (ViewGroup) null);
        setGoldDialogView(inflate, dialog);
        dialog.setContentView(inflate);
        Point point = new Point();
        getWindowManager().getDefaultDisplay().getSize(point);
        Window window = dialog.getWindow();
        if (window != null) {
            window.getAttributes().width = point.x;
            window.setGravity(17);
        }
        dialog.setCanceledOnTouchOutside(true);
        if (!isFinishing()) {
            dialog.show();
        }
    }

    private void setGoldDialogView(View view, final Dialog dialog) {
        ((TextView) view.findViewById(R.id.ignore_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.25
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                dialog.dismiss();
            }
        });
        ((TextView) view.findViewById(R.id.charge_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.26
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                VideoChatOneActivity2.this.startActivity(new Intent(VideoChatOneActivity2.this.getApplicationContext(), ChargeActivity.class));
                dialog.dismiss();
            }
        });
    }

    private void closeSoft() {
        InputMethodManager inputMethodManager;
        try {
            if (this.mInputEt != null && this.mInputEt.hasFocus() && (inputMethodManager = (InputMethodManager) getApplicationContext().getSystemService("input_method")) != null && inputMethodManager.isActive()) {
                inputMethodManager.hideSoftInputFromWindow(this.mInputEt.getWindowToken(), 0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showSpan() {
        getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.27
            @Override // java.lang.Runnable
            public void run() {
                InputMethodManager inputMethodManager;
                if (VideoChatOneActivity2.this.mInputEt.requestFocus() && (inputMethodManager = (InputMethodManager) VideoChatOneActivity2.this.getApplicationContext().getSystemService("input_method")) != null) {
                    inputMethodManager.showSoftInput(VideoChatOneActivity2.this.mInputEt, 1);
                }
            }
        }, 200L);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onVideoStartSocketHint(String str) {
        if (!this.isAddVideoHint && !TextUtils.isEmpty(str)) {
            this.isAddVideoHint = true;
            this.mTextRecyclerAdapter.m4929a(str);
            RecyclerView recyclerView = this.mTextListRv;
            if (recyclerView != null) {
                if (recyclerView.getVisibility() != 0) {
                    this.mTextListRv.setVisibility(0);
                }
                this.mTextListRv.scrollToPosition(this.mTextRecyclerAdapter.m4931a());
            }
        }
    }

    @Override // com.tencent.imsdk.TIMMessageListener
    public boolean onNewMessages(List<TIMMessage> list) {
        C6047k.m3851a("单人聊天页面新消息来了");
        String valueOf = String.valueOf(this.mOtherId);
        for (TIMMessage tIMMessage : list) {
            TIMConversation conversation = tIMMessage.getConversation();
            if (conversation != null && conversation.getType() == TIMConversationType.C2C && !TextUtils.isEmpty(conversation.getPeer()) && TextUtils.equals(conversation.getPeer(), valueOf)) {
                addNewMessage(tIMMessage, true);
            }
        }
        this.mTextListRv.setVisibility(0);
        this.mTextListRv.scrollToPosition(this.mTextRecyclerAdapter.getItemCount() - 1);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addNewMessage(TIMMessage tIMMessage, boolean z) {
        for (int i = 0; i < tIMMessage.getElementCount(); i++) {
            ChatMessageBean chatMessageBean = new ChatMessageBean();
            chatMessageBean.isSelf = tIMMessage.isSelf();
            chatMessageBean.time = tIMMessage.timestamp();
            TIMElem element = tIMMessage.getElement(i);
            if (element.getType() == TIMElemType.Text) {
                chatMessageBean.type = 0;
                chatMessageBean.textContent = ((TIMTextElem) element).getText();
                this.mTextRecyclerAdapter.m4930a(chatMessageBean);
            } else if (element.getType() == TIMElemType.Custom) {
                String str = new String(((TIMCustomElem) element).getData());
                if (z) {
                    parseCustomMessage(str);
                }
            }
        }
    }

    private void parseCustomMessage(String str) {
        try {
            CustomMessageBean customMessageBean = (CustomMessageBean) JSON.m17440a(str, CustomMessageBean.class);
            if (customMessageBean != null) {
                if (customMessageBean.type.equals("1")) {
                    C6047k.m3851a("接收到的礼物: " + customMessageBean.gift_name);
                    startGif(customMessageBean.gift_gif_url);
                    startGiftInAnim(customMessageBean, false, false);
                } else if (customMessageBean.type.equals("0")) {
                    customMessageBean.gift_name = getResources().getString(R.string.gold);
                    C6047k.m3851a("接收到的礼物: " + customMessageBean.gift_name);
                    startGiftInAnim(customMessageBean, false, true);
                }
            }
            getActorInfo(this.mOtherId);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendTextMessage() {
        String trim = this.mInputEt.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.please_input_text_message);
            return;
        }
        String b = IMFilterHelper.m4432a().m4428b(getApplicationContext(), trim);
        TIMTextElem tIMTextElem = new TIMTextElem();
        tIMTextElem.setText(b);
        sendMessage(tIMTextElem);
        this.mInputEt.setText((CharSequence) null);
        closeSoft();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendMessage(TIMElem tIMElem) {
        TIMMessage tIMMessage = new TIMMessage();
        if (tIMMessage.addElement(tIMElem) != 0) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.element_send_fail);
            return;
        }
        TIMConversation tIMConversation = this.mConversation;
        if (tIMConversation == null) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.tim_send_fail);
            this.retryCount = 10;
            initIm(true);
        } else if (tIMElem != null) {
            tIMConversation.sendMessage(tIMMessage, new TIMValueCallBack<TIMMessage>() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.28
                @Override // com.tencent.imsdk.TIMValueCallBack
                public void onError(int i, String str) {
                    String str2 = "TIM send message failed. code: " + i + " errmsg: " + str;
                    C6047k.m3851a(str2);
                    ToastUtil.m3821a(VideoChatOneActivity2.this.getApplicationContext(), str2);
                    IMHelper.m4425a(i);
                }

                /* renamed from: a */
                public void onSuccess(TIMMessage tIMMessage2) {
                    C6047k.m3851a("TIM SendMsg bitmap");
                    VideoChatOneActivity2.this.addNewMessage(tIMMessage2, false);
                    VideoChatOneActivity2.this.mTextListRv.setVisibility(0);
                    VideoChatOneActivity2.this.mTextListRv.scrollToPosition(VideoChatOneActivity2.this.mTextRecyclerAdapter.getItemCount() - 1);
                }
            });
        } else {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.element_send_fail);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startGif(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                new SVGAParser(this).m6861a(new URL(str), new SVGAParser.AbstractC3699b() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.29
                    @Override // com.opensource.svgaplayer.SVGAParser.AbstractC3699b
                    /* renamed from: a */
                    public void mo4581a() {
                    }

                    @Override // com.opensource.svgaplayer.SVGAParser.AbstractC3699b
                    /* renamed from: a */
                    public void mo4580a(SVGAVideoEntity nVar) {
                        if (!VideoChatOneActivity2.this.isFinishing()) {
                            VideoChatOneActivity2.this.mGifSv.setImageDrawable(new C3696f(nVar));
                            VideoChatOneActivity2.this.mGifSv.m7011a();
                        }
                    }
                });
            } catch (MalformedURLException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.wasai.apk.base.BaseActivity, com.wasai.openlive.p441a.EventHandler
    public void onJoinChannelSuccess(String str, int i, int i2) {
        super.onJoinChannelSuccess(str, i, i2);
        runOnUiThread(new Runnable() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.30
            @Override // java.lang.Runnable
            public void run() {
                if (VideoChatOneActivity2.this.mFromType == 0 || VideoChatOneActivity2.this.mFromType == 2) {
                    VideoChatOneActivity2.this.playMusic();
                }
                VideoChatOneActivity2.this.uploadSelfVideo();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadSelfVideo() {
        try {
            getSurfaceViewFl().removeAllViews();
            getSurfaceViewFl().addView(this.mLocalSurfaceView);
            this.mLocalSurfaceView.getHolder().addCallback(new SurfaceHolder.Callback() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.31
                @Override // android.view.SurfaceHolder.Callback
                public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
                }

                @Override // android.view.SurfaceHolder.Callback
                public void surfaceCreated(SurfaceHolder surfaceHolder) {
                }

                @Override // android.view.SurfaceHolder.Callback
                public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        getMyGold1();
    }

    @Override // com.wasai.apk.base.BaseActivity, com.wasai.openlive.p441a.EventHandler
    public void onUserJoined(final int i, int i2) {
        super.onUserJoined(i, i2);
        if (!this.mHaveUserJoin) {
            this.mHaveUserJoin = true;
            this.startTime = System.currentTimeMillis();
            getMyGold1();
            this.tHandler.postDelayed(this.mTimeRunnable, 1000L);
            runOnUiThread(new Runnable() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.32
                @Override // java.lang.Runnable
                public void run() {
                    if (VideoChatOneActivity2.this.mFromType == 0 || VideoChatOneActivity2.this.mFromType == 3) {
                        VideoChatOneActivity2.this.startCountTime();
                        if (VideoChatOneActivity2.this.mUserSelfMute) {
                            VideoChatOneActivity2.this.mBigCoverBlackV.setVisibility(0);
                            VideoChatOneActivity2.this.rtcEngine().enableLocalVideo(false);
                        }
                    }
                    VideoChatOneActivity2.this.userJoined();
                    VideoChatOneActivity2.this.mInfoLl.setVisibility(0);
                    VideoChatOneActivity2.this.mLittleLl.setVisibility(0);
                    VideoChatOneActivity2.this.mCameraLl.setVisibility(8);
                    VideoChatOneActivity2.this.mHangUpTv.setVisibility(8);
                    VideoChatOneActivity2 videoChatOneActivity2 = VideoChatOneActivity2.this;
                    videoChatOneActivity2.rtcEngine();
                    videoChatOneActivity2.mRemoteSurfaceView = RtcEngine.CreateRendererView(VideoChatOneActivity2.this.getApplicationContext());
                    VideoChatOneActivity2.this.rtcEngine().setupRemoteVideo(new VideoCanvas(VideoChatOneActivity2.this.mRemoteSurfaceView, 1, i));
                    VideoChatOneActivity2 videoChatOneActivity22 = VideoChatOneActivity2.this;
                    videoChatOneActivity22.switchBigAndSmall(!videoChatOneActivity22.mHaveSwitchBigToSmall);
                    VideoChatOneActivity2.this.cancelAutoTimer();
                    VideoChatOneActivity2.this.stopPlay();
                    VideoChatOneActivity2.this.closeView();
                }
            });
        }
    }

    @Override // com.wasai.apk.base.BaseActivity, com.wasai.openlive.p441a.EventHandler
    public void onUserEnableVideo(final int i, final boolean z) {
        super.onUserEnableVideo(i, z);
        runOnUiThread(new Runnable() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.33
            @Override // java.lang.Runnable
            public void run() {
                if ((VideoChatOneActivity2.this.mFromType == 1 || VideoChatOneActivity2.this.mFromType == 2) && i != Long.parseLong(VideoChatOneActivity2.this.getUserId())) {
                    VideoChatOneActivity2.this.mUserHaveMute = true ^ z;
                    if (VideoChatOneActivity2.this.mHaveSwitchBigToSmall) {
                        if (!z) {
                            VideoChatOneActivity2.this.mBigCoverBlackV.setVisibility(0);
                            VideoChatOneActivity2.this.mSmallCoverBlackV.setVisibility(8);
                            VideoChatOneActivity2.this.mHaveOffCameraTv.setVisibility(0);
                            return;
                        }
                        VideoChatOneActivity2.this.mRemoteSurfaceView.setVisibility(0);
                        VideoChatOneActivity2.this.mBigCoverBlackV.setVisibility(8);
                        VideoChatOneActivity2.this.mSmallCoverBlackV.setVisibility(8);
                        VideoChatOneActivity2.this.mHaveOffCameraTv.setVisibility(8);
                    } else if (!z) {
                        VideoChatOneActivity2.this.mRemoteSurfaceView.setVisibility(4);
                        VideoChatOneActivity2.this.mSmallCoverBlackV.setVisibility(0);
                        VideoChatOneActivity2.this.mBigCoverBlackV.setVisibility(8);
                        VideoChatOneActivity2.this.mHaveOffCameraTv.setVisibility(8);
                    } else {
                        VideoChatOneActivity2.this.mRemoteSurfaceView.setVisibility(0);
                        VideoChatOneActivity2.this.mBigCoverBlackV.setVisibility(8);
                        VideoChatOneActivity2.this.mSmallCoverBlackV.setVisibility(8);
                        VideoChatOneActivity2.this.mHaveOffCameraTv.setVisibility(8);
                    }
                }
            }
        });
    }

    @Override // com.wasai.apk.base.BaseActivity, com.wasai.openlive.p441a.EventHandler
    public void onError(int i) {
        super.onError(i);
        exit(true, i);
    }

    @Override // com.wasai.apk.base.BaseActivity, com.wasai.openlive.p441a.EventHandler
    public void onUserOffline(int i, int i2) {
        super.onUserOffline(i, i2);
        exit(false, 0);
    }

    @Override // com.wasai.apk.base.BaseActivity, com.wasai.openlive.p441a.EventHandler
    public void onLeaveChannel(IRtcEngineEventHandler.RtcStats rtcStats) {
        C6047k.m3851a("onLeaveChannel");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void exit(boolean z, final int i) {
        C6047k.m3851a("exit：" + i);
        runOnUiThread(new Runnable() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.35
            @Override // java.lang.Runnable
            public void run() {
                if (!VideoChatOneActivity2.this.isFinishing() && i != 18) {
                    VideoChatOneActivity2.this.hangUp(103, AppManager.m4489h().m4491f().t_id);
                }
            }
        });
    }

    @Override // com.wasai.apk.base.BaseActivity, com.wasai.openlive.p441a.EventHandler
    public void onFirstRemoteVideoDecoded(int i, int i2, int i3, int i4) {
        super.onFirstRemoteVideoDecoded(i, i2, i3, i4);
        runOnUiThread(new Runnable() { // from class: com.wasai.apk.activity.VideoChatOneActivity2.36
            @Override // java.lang.Runnable
            public void run() {
                if ((VideoChatOneActivity2.this.mFromType == 0 || VideoChatOneActivity2.this.mFromType == 3) && VideoChatOneActivity2.this.mUserSelfMute) {
                    VideoChatOneActivity2.this.rtcEngine().enableLocalVideo(false);
                }
            }
        });
    }

    @Override // com.wasai.apk.base.BaseActivity, com.wasai.openlive.p441a.EventHandler
    public void onRtcStats(IRtcEngineEventHandler.RtcStats rtcStats) {
        LocalStatsData aVar;
        if (statsManager().m3279a() && (aVar = (LocalStatsData) statsManager().m3274b(0)) != null) {
            aVar.m3317a(rtcStats.lastmileDelay);
            aVar.m3314b(rtcStats.txVideoKBitRate);
            aVar.m3312c(rtcStats.rxVideoKBitRate);
            aVar.m3310d(rtcStats.txAudioKBitRate);
            aVar.m3308e(rtcStats.rxAudioKBitRate);
            aVar.m3318a(rtcStats.cpuAppUsage);
            aVar.m3315b(rtcStats.cpuAppUsage);
            aVar.m3306f(rtcStats.txPacketLossRate);
            aVar.m3304g(rtcStats.rxPacketLossRate);
        }
    }

    @Override // com.wasai.apk.base.BaseActivity, com.wasai.openlive.p441a.EventHandler
    public void onNetworkQuality(int i, int i2, int i3) {
        StatsData b;
        if (statsManager().m3279a() && (b = statsManager().m3274b(i)) != null) {
            b.m3289c(statsManager().m3273c(i2));
            b.m3290b(statsManager().m3273c(i3));
        }
    }

    @Override // com.wasai.apk.base.BaseActivity, com.wasai.openlive.p441a.EventHandler
    public void onRemoteVideoStats(IRtcEngineEventHandler.RemoteVideoStats remoteVideoStats) {
        RemoteStatsData bVar;
        if (statsManager().m3279a() && (bVar = (RemoteStatsData) statsManager().m3274b(remoteVideoStats.uid)) != null) {
            bVar.m3288h(remoteVideoStats.width);
            bVar.m3287i(remoteVideoStats.height);
            bVar.m3285j(remoteVideoStats.rendererOutputFrameRate);
            bVar.m3300a(remoteVideoStats.delay);
        }
    }

    @Override // com.wasai.apk.base.BaseActivity, com.wasai.openlive.p441a.EventHandler
    public void onRemoteAudioStats(IRtcEngineEventHandler.RemoteAudioStats remoteAudioStats) {
        RemoteStatsData bVar;
        if (statsManager().m3279a() && (bVar = (RemoteStatsData) statsManager().m3274b(remoteAudioStats.uid)) != null) {
            bVar.m3297b(remoteAudioStats.networkTransportDelay);
            bVar.m3295c(remoteAudioStats.jitterBufferDelay);
            bVar.m3293d(remoteAudioStats.audioLossRate);
            bVar.m3299a(statsManager().m3273c(remoteAudioStats.quality));
        }
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        statsManager().m3275b();
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 1) {
            float f = sensorEvent.values[0];
            float f2 = sensorEvent.values[1];
            float f3 = sensorEvent.values[2];
            if (Math.abs(f) > 3.0f || Math.abs(f2) > 3.0f) {
                Math.abs(f);
                Math.abs(f2);
            }
        }
    }
}
