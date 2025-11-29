package com.wasai.apk.activity;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Point;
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
import android.view.KeyEvent;
import android.view.LayoutInflater;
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
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseListResponse;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.BalanceBean;
import com.wasai.apk.bean.ChatMessageBean;
import com.wasai.apk.bean.CustomMessageBean;
import com.wasai.apk.bean.GiftBean;
import com.wasai.apk.bean.GoldBean;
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
import com.wasai.apk.socket.domain.Mid;
import com.wasai.apk.ttt.QiNiuChecker;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.lang.Thread;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p054c.Call;

/* loaded from: classes2.dex */
public class VideoChatOneActivity extends BaseActivity implements TIMMessageListener {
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
    private int mMyGoldNumber;
    @BindView
    TextView mNameTv;
    protected int mOtherId;
    @BindView
    ConstraintLayout mRemoteFl;
    private SurfaceView mRemoteSurfaceView;
    protected int mRoomId;
    @BindView
    View mSmallCoverBlackV;
    @BindView
    RecyclerView mTextListRv;
    private VideoChatTextRecyclerAdapter mTextRecyclerAdapter;
    protected SoundRing soundRing;
    private List<GiftBean> mGiftBeans = new ArrayList();
    private Handler mHandler = new Handler(Looper.getMainLooper());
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
    private int retryCount = 10;
    private Runnable mTimeRunnable = new Runnable() { // from class: com.wasai.apk.activity.VideoChatOneActivity.26
        @Override // java.lang.Runnable
        public void run() {
            if (!VideoChatOneActivity.this.isFinishing()) {
                VideoChatOneActivity.this.mCurrentSecond += 1000;
                VideoChatOneActivity.this.mDesTv.setText(TimeUtil.m3825b(VideoChatOneActivity.this.mCurrentSecond));
                VideoChatOneActivity.this.mHandler.postDelayed(this, 1000L);
                if ((VideoChatOneActivity.this.mCurrentSecond / 1000) % 30 == 0) {
                    VideoChatOneActivity.this.getChatState();
                }
                QiNiuChecker.m3683a().m3682a(((int) VideoChatOneActivity.this.mCurrentSecond) / AidConstants.EVENT_REQUEST_STARTED, VideoChatOneActivity.this.isOtherIsActor(), VideoChatOneActivity.this.mOtherId, VideoChatOneActivity.this.mRoomId);
            }
        }
    };
    private Runnable mGiftRunnable = new Runnable() { // from class: com.wasai.apk.activity.VideoChatOneActivity.15
        @Override // java.lang.Runnable
        public void run() {
            VideoChatOneActivity.this.mSingleTimeSendGiftCount = 0;
            VideoChatOneActivity.this.startGiftOutAnim();
        }
    };

    private void toComment() {
    }

    protected int getBreakParam() {
        return 0;
    }

    protected void userJoined() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.support.p025v4.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        overridePendingTransition(0, 0);
        super.onCreate(bundle);
        switchCamera(SharedPreferenceHelper.m4332e(this));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        overridePendingTransition(0, 0);
        super.onPause();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        hangUp(101, AppManager.m4489h().m4491f().t_id);
        stopPlay();
        cancelAutoTimer();
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.mHandler = null;
        }
        SVGAImageView sVGAImageView = this.mGifSv;
        if (sVGAImageView != null) {
            sVGAImageView.m7007b();
            this.mGifSv = null;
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity
    public void onContentAdded() {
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
        if (this.mOtherId != 0) {
            initViewShow();
            getActorInfo(this.mOtherId);
            initIm(false);
            this.handler.post(new Runnable() { // from class: com.wasai.apk.activity.VideoChatOneActivity.1
                @Override // java.lang.Runnable
                public void run() {
                }
            });
        }
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void invalidChat(final String str, int i) {
        if (i == this.mRoomId && !isFinishing()) {
            runOnUiThread(new Runnable() { // from class: com.wasai.apk.activity.VideoChatOneActivity.12
                @Override // java.lang.Runnable
                public void run() {
                    new InvalidChatDialog(VideoChatOneActivity.this, str).show();
                }
            });
        }
    }

    private void initViewShow() {
        int i = this.mFromType;
        if (i == 0) {
            initAutoCountTimer();
            this.mHeadLl.setVisibility(0);
            this.mDesTv.setText(getResources().getString(R.string.apply_chat));
            this.mCameraLl.setVisibility(0);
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
        } else if (i == 2) {
            this.mHeadLl.setVisibility(0);
            this.mDesTv.setText(getResources().getString(R.string.apply_chat));
            this.mCloseVideoIv.setVisibility(8);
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
                    IMHelper.m4418a(new OnCommonListener<Boolean>() { // from class: com.wasai.apk.activity.VideoChatOneActivity.23
                        /* renamed from: a  reason: avoid collision after fix types in other method */
                        public void mo3663a(Boolean bool) {
                            if (bool.booleanValue()) {
                                VideoChatOneActivity.this.initIm(false);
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
        this.mInputEt.setOnKeyListener(new View.OnKeyListener() { // from class: com.wasai.apk.activity.VideoChatOneActivity.24
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (i != 66 || keyEvent.getAction() != 0) {
                    return false;
                }
                VideoChatOneActivity.this.sendTextMessage();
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
            this.mAutoHangUpTimer = new CountDownTimer(BaseConstants.DEFAULT_MSG_TIMEOUT, 1000L) { // from class: com.wasai.apk.activity.VideoChatOneActivity.25
                @Override // android.os.CountDownTimer
                public void onTick(long j) {
                }

                @Override // android.os.CountDownTimer
                public void onFinish() {
                    VideoChatOneActivity.this.countDownFinish();
                }
            };
            this.mAutoHangUpTimer.start();
        }
    }

    protected void countDownFinish() {
        ToastUtil.m3822a(getApplication(), (int) R.string.no_response);
        hangUp(102, AppManager.m4489h().m4491f().t_id);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void cancelAutoTimer() {
        CountDownTimer countDownTimer = this.mAutoHangUpTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.mAutoHangUpTimer = null;
        }
    }

    private void closeView() {
        this.mHeadLl.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void playMusic() {
        SoundRing qVar = this.soundRing;
        if (qVar != null) {
            qVar.m3832a();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void stopPlay() {
        SoundRing qVar = this.soundRing;
        if (qVar != null) {
            qVar.m3831b();
        }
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

    private void switchBigAndSmall(boolean z) {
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

    private void startCountTime() {
        if (!getIntent().getBooleanExtra("start_timer", true)) {
            this.isStartBilling = true;
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("anthorId", String.valueOf(this.mOtherId));
        hashMap.put("userId", getUserId());
        hashMap.put("chatType", 1);
        hashMap.put("roomId", String.valueOf(this.mRoomId));
        OkHttpUtils.m387e().m380a(ChatApi.f21776Y).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.VideoChatOneActivity.27
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                if (!(baseResponse != null && baseResponse.m_istatus == 1)) {
                    if (baseResponse == null) {
                        ToastUtil.m3822a(VideoChatOneActivity.this.getApplicationContext(), (int) R.string.please_retry);
                    } else if (baseResponse.m_istatus == -7) {
                        VipAlertActivity.start(VideoChatOneActivity.this);
                    } else if (!TextUtils.isEmpty(baseResponse.m_strMessage)) {
                        ToastUtil.m3821a(VideoChatOneActivity.this.getApplicationContext(), baseResponse.m_strMessage);
                    }
                    VideoChatOneActivity.this.cancelAutoTimer();
                    VideoChatOneActivity.this.hangUp(105, AppManager.m4489h().m4491f().t_id);
                    return;
                }
                VideoChatOneActivity.this.isStartBilling = true;
                C6047k.m3851a("开始计时成功");
            }
        });
    }

    private void getActorInfo(int i) {
        if (!isFinishing()) {
            HashMap hashMap = new HashMap();
            hashMap.put("userId", String.valueOf(i));
            OkHttpUtils.m387e().m380a(ChatApi.f21946k).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<PersonBean>>() { // from class: com.wasai.apk.activity.VideoChatOneActivity.28
                /* renamed from: a */
                public void onResponse(BaseResponse<PersonBean> baseResponse, int i2) {
                    PersonBean personBean;
                    if (baseResponse != null && baseResponse.m_istatus == 1 && (personBean = baseResponse.m_object) != null && !VideoChatOneActivity.this.isFinishing()) {
                        VideoChatOneActivity.this.updateUser(personBean);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void updateUser(PersonBean personBean) {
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

    @OnClick
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_send /* 2131296415 */:
                sendTextMessage();
                return;
            case R.id.camera_ll /* 2131296432 */:
                switchCamera(!SharedPreferenceHelper.m4332e(this));
                return;
            case R.id.change_iv /* 2131296449 */:
            default:
                return;
            case R.id.close_micro_iv /* 2131296496 */:
                clickMicro();
                return;
            case R.id.close_video_iv /* 2131296501 */:
                clickCamera();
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
                hangUp(106, AppManager.m4489h().m4491f().t_id);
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
        }
    }

    private void clickMicro() {
        if (this.mCloseMicroIv.isSelected()) {
            this.mCloseMicroIv.setSelected(false);
        } else {
            this.mCloseMicroIv.setSelected(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void switchCamera(boolean z) {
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
                return;
            }
            this.mBigCoverBlackV.setVisibility(0);
            this.mSmallCoverBlackV.setVisibility(8);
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
                return;
            }
            return;
        }
        this.mBigCoverBlackV.setVisibility(8);
        this.mSmallCoverBlackV.setVisibility(8);
        this.mHaveOffCameraTv.setVisibility(8);
        SurfaceView surfaceView3 = this.mLocalSurfaceView;
        if (surfaceView3 != null) {
            surfaceView3.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void hangUp(int i, int i2) {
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
            OkHttpUtils.m387e().m380a(ChatApi.f21768Q).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.VideoChatOneActivity.29
                /* renamed from: a */
                public void onResponse(BaseResponse baseResponse, int i3) {
                    if (baseResponse != null && baseResponse.m_istatus == 1) {
                        C6047k.m3851a("hangUp Ok: type=" + i + " roomId=" + i2 + " otherId=" + VideoChatOneActivity.this.mOtherId);
                    }
                }
            });
        }
    }

    private void getGiftList() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21808ad).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseListResponse<GiftBean>>() { // from class: com.wasai.apk.activity.VideoChatOneActivity.2
            /* renamed from: a */
            public void onResponse(BaseListResponse<GiftBean> baseListResponse, int i) {
                List<GiftBean> list;
                if (baseListResponse != null && baseListResponse.m_istatus == 1 && (list = baseListResponse.m_object) != null && list.size() > 0) {
                    VideoChatOneActivity.this.mGiftBeans = list;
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
        viewPagerLayoutManager.m3686a(new OnViewPagerListener() { // from class: com.wasai.apk.activity.VideoChatOneActivity.3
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
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.VideoChatOneActivity.4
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
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.VideoChatOneActivity.5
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
        textView4.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.VideoChatOneActivity.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                VideoChatOneActivity.this.startActivity(new Intent(VideoChatOneActivity.this.getApplicationContext(), ChargeActivity.class));
                dialog.dismiss();
            }
        });
        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.wasai.apk.activity.VideoChatOneActivity.7
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                if (VideoChatOneActivity.this.mGiftBeans != null && VideoChatOneActivity.this.mGiftBeans.size() > 0) {
                    for (GiftBean giftBean : VideoChatOneActivity.this.mGiftBeans) {
                        giftBean.isSelected = false;
                    }
                }
            }
        });
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.VideoChatOneActivity.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (textView2.isSelected()) {
                    GiftBean a = sVar.m4827a();
                    if (a == null) {
                        ToastUtil.m3822a(VideoChatOneActivity.this.getApplicationContext(), (int) R.string.please_select_gift);
                        return;
                    } else if (a.t_gift_gold > VideoChatOneActivity.this.mMyGoldNumber) {
                        ToastUtil.m3822a(VideoChatOneActivity.this.getApplicationContext(), (int) R.string.gold_not_enough);
                        return;
                    } else {
                        VideoChatOneActivity.this.reWardGift(a);
                    }
                } else {
                    GoldBean a2 = tVar.m4823a();
                    if (a2 == null) {
                        ToastUtil.m3822a(VideoChatOneActivity.this.getApplicationContext(), (int) R.string.please_select_gold);
                        return;
                    } else if (a2.goldNumber > VideoChatOneActivity.this.mMyGoldNumber) {
                        ToastUtil.m3822a(VideoChatOneActivity.this.getApplicationContext(), (int) R.string.gold_not_enough);
                        return;
                    } else {
                        VideoChatOneActivity.this.reWardGold(a2.goldNumber);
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
        OkHttpUtils.m387e().m380a(ChatApi.f21809ae).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.VideoChatOneActivity.9
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                if (baseResponse == null) {
                    ToastUtil.m3822a(VideoChatOneActivity.this.getApplicationContext(), (int) R.string.pay_fail);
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
                        tIMCustomElem.setDesc(VideoChatOneActivity.this.getString(R.string.get_a_gift));
                        VideoChatOneActivity.this.sendMessage(tIMCustomElem);
                    } else {
                        ToastUtil.m3822a(VideoChatOneActivity.this.getApplicationContext(), (int) R.string.element_custom_send_fail);
                    }
                    VideoChatOneActivity.this.startGif(giftBean.t_gift_gif_url);
                    VideoChatOneActivity.this.startGiftInAnim(customMessageBean, true, false);
                } else if (baseResponse.m_istatus == -1) {
                    ToastUtil.m3822a(VideoChatOneActivity.this.getApplicationContext(), (int) R.string.gold_not_enough);
                } else {
                    ToastUtil.m3822a(VideoChatOneActivity.this.getApplicationContext(), (int) R.string.pay_fail);
                }
            }
        });
    }

    private void getMyGold(final TextView textView) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21755D).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<BalanceBean>>() { // from class: com.wasai.apk.activity.VideoChatOneActivity.10
            /* renamed from: a */
            public void onResponse(BaseResponse<BalanceBean> baseResponse, int i) {
                BalanceBean balanceBean;
                if (baseResponse != null && baseResponse.m_istatus == 1 && (balanceBean = baseResponse.m_object) != null) {
                    VideoChatOneActivity.this.mMyGoldNumber = balanceBean.amount;
                    textView.setText(VideoChatOneActivity.this.getResources().getString(R.string.can_use_gold) + VideoChatOneActivity.this.mMyGoldNumber);
                    textView.setVisibility(0);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reWardGold(final int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("coverConsumeUserId", String.valueOf(this.mOtherId));
        hashMap.put("gold", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21807ac).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.VideoChatOneActivity.11
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i2) {
                if (baseResponse == null) {
                    ToastUtil.m3822a(VideoChatOneActivity.this.getApplicationContext(), (int) R.string.pay_fail);
                } else if (baseResponse.m_istatus == 1) {
                    CustomMessageBean customMessageBean = new CustomMessageBean();
                    customMessageBean.type = "0";
                    customMessageBean.gold_number = i;
                    customMessageBean.gift_name = VideoChatOneActivity.this.getResources().getString(R.string.gold);
                    String a = JSON.m17447a(customMessageBean);
                    if (!TextUtils.isEmpty(a)) {
                        TIMCustomElem tIMCustomElem = new TIMCustomElem();
                        tIMCustomElem.setData(a.getBytes());
                        tIMCustomElem.setDesc(VideoChatOneActivity.this.getString(R.string.get_a_gift));
                        VideoChatOneActivity.this.sendMessage(tIMCustomElem);
                    } else {
                        ToastUtil.m3822a(VideoChatOneActivity.this.getApplicationContext(), (int) R.string.element_custom_send_fail);
                    }
                    VideoChatOneActivity.this.startGiftInAnim(customMessageBean, true, true);
                } else if (baseResponse.m_istatus == -1) {
                    ToastUtil.m3822a(VideoChatOneActivity.this.getApplicationContext(), (int) R.string.gold_not_enough);
                } else {
                    ToastUtil.m3822a(VideoChatOneActivity.this.getApplicationContext(), (int) R.string.system_error);
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i2) {
                super.onError(eVar, exc, i2);
                ToastUtil.m3822a(VideoChatOneActivity.this.getApplicationContext(), (int) R.string.system_error);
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
            this.mHandler.removeCallbacks(this.mGiftRunnable);
            translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.wasai.apk.activity.VideoChatOneActivity.13
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    VideoChatOneActivity.this.mHandler.postDelayed(VideoChatOneActivity.this.mGiftRunnable, 3000L);
                }
            });
        } else if (!z2) {
            this.mGiftNumberTv.setText(getResources().getString(R.string.multi) + this.mSingleTimeSendGiftCount);
            this.mHandler.removeCallbacks(this.mGiftRunnable);
            this.mHandler.postDelayed(this.mGiftRunnable, 3000L);
            startComboAnim(this.mGiftNumberTv);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startGiftOutAnim() {
        this.mGiftLl.clearAnimation();
        Animation loadAnimation = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.lp_gift_out);
        this.mGiftLl.setAnimation(loadAnimation);
        loadAnimation.start();
        loadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.wasai.apk.activity.VideoChatOneActivity.14
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                if (VideoChatOneActivity.this.mSingleTimeSendGiftCount != 1) {
                    VideoChatOneActivity.this.mGiftLl.setVisibility(8);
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
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.wasai.apk.activity.VideoChatOneActivity.16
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
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("videoUserId", isActor() ? Integer.valueOf(this.mOtherId) : getUserId());
        hashMap.put("videoCoverUserId", isActor() ? getUserId() : Integer.valueOf(this.mOtherId));
        hashMap.put("roomId", Integer.valueOf(this.mRoomId));
        OkHttpUtils.m387e().m380a(ChatApi.f21894cJ).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<Integer>>() { // from class: com.wasai.apk.activity.VideoChatOneActivity.17
            /* renamed from: a */
            public void onResponse(BaseResponse<Integer> baseResponse, int i) {
                if (baseResponse != null && baseResponse.m_istatus == 1 && baseResponse.m_object != null && baseResponse.m_object.intValue() != 1) {
                    ToastUtil.m3820a("视频已挂断");
                    VideoChatOneActivity.this.hangUp(104, AppManager.m4489h().m4491f().t_id);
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
        ((TextView) view.findViewById(R.id.ignore_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.VideoChatOneActivity.18
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                dialog.dismiss();
            }
        });
        ((TextView) view.findViewById(R.id.charge_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.VideoChatOneActivity.19
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                VideoChatOneActivity.this.startActivity(new Intent(VideoChatOneActivity.this.getApplicationContext(), ChargeActivity.class));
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
        getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.wasai.apk.activity.VideoChatOneActivity.20
            @Override // java.lang.Runnable
            public void run() {
                InputMethodManager inputMethodManager;
                if (VideoChatOneActivity.this.mInputEt.requestFocus() && (inputMethodManager = (InputMethodManager) VideoChatOneActivity.this.getApplicationContext().getSystemService("input_method")) != null) {
                    inputMethodManager.showSoftInput(VideoChatOneActivity.this.mInputEt, 1);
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
            tIMConversation.sendMessage(tIMMessage, new TIMValueCallBack<TIMMessage>() { // from class: com.wasai.apk.activity.VideoChatOneActivity.21
                @Override // com.tencent.imsdk.TIMValueCallBack
                public void onError(int i, String str) {
                    String str2 = "TIM send message failed. code: " + i + " errmsg: " + str;
                    C6047k.m3851a(str2);
                    ToastUtil.m3821a(VideoChatOneActivity.this.getApplicationContext(), str2);
                    IMHelper.m4425a(i);
                }

                /* renamed from: a */
                public void onSuccess(TIMMessage tIMMessage2) {
                    C6047k.m3851a("TIM SendMsg bitmap");
                    VideoChatOneActivity.this.addNewMessage(tIMMessage2, false);
                    VideoChatOneActivity.this.mTextListRv.setVisibility(0);
                    VideoChatOneActivity.this.mTextListRv.scrollToPosition(VideoChatOneActivity.this.mTextRecyclerAdapter.getItemCount() - 1);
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
                new SVGAParser(this).m6861a(new URL(str), new SVGAParser.AbstractC3699b() { // from class: com.wasai.apk.activity.VideoChatOneActivity.22
                    @Override // com.opensource.svgaplayer.SVGAParser.AbstractC3699b
                    /* renamed from: a */
                    public void mo4581a() {
                    }

                    @Override // com.opensource.svgaplayer.SVGAParser.AbstractC3699b
                    /* renamed from: a */
                    public void mo4580a(SVGAVideoEntity nVar) {
                        if (!VideoChatOneActivity.this.isFinishing()) {
                            VideoChatOneActivity.this.mGifSv.setImageDrawable(new C3696f(nVar));
                            VideoChatOneActivity.this.mGifSv.m7011a();
                        }
                    }
                });
            } catch (MalformedURLException e) {
                e.printStackTrace();
            }
        }
    }
}
