package com.wasai.apk.activity;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Point;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.OvershootInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.Chronometer;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.autonavi.amap.mapcore.tools.GLMapStaticValue;
import com.opensource.svgaplayer.C3696f;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAParser;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.p168a.p169a.JSON;
import com.tencent.imsdk.BaseConstants;
import com.tencent.imsdk.TIMConversation;
import com.tencent.imsdk.TIMConversationType;
import com.tencent.imsdk.TIMCustomElem;
import com.tencent.imsdk.TIMElem;
import com.tencent.imsdk.TIMElemType;
import com.tencent.imsdk.TIMManager;
import com.tencent.imsdk.TIMMessage;
import com.tencent.imsdk.TIMMessageListener;
import com.tencent.imsdk.TIMValueCallBack;
import com.tencent.openqq.protocol.imsdk.im_common;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseListResponse;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.AudioUserBean;
import com.wasai.apk.bean.BalanceBean;
import com.wasai.apk.bean.ChatMessageBean;
import com.wasai.apk.bean.CustomMessageBean;
import com.wasai.apk.bean.GiftBean;
import com.wasai.apk.bean.GoldBean;
import com.wasai.apk.dialog.MoneyNotEnoughDialog;
import com.wasai.apk.dialog.VipDialog;
import com.wasai.apk.layoutmanager.ViewPagerLayoutManager;
import com.wasai.apk.p426a.GiftViewPagerRecyclerAdapter;
import com.wasai.apk.p426a.GoldGridRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p429d.AutoCallManager;
import com.wasai.apk.p429d.ChargeHelper;
import com.wasai.apk.p429d.IMHelper;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p431f.OnCommonListener;
import com.wasai.apk.p431f.OnViewPagerListener;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.DevicesUtil;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.SoundRing;
import com.wasai.apk.p436j.ToastUtil;
import com.wasai.apk.socket.domain.Mid;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p054c.Call;

/* loaded from: classes2.dex */
public class AudioChatActivity extends BaseActivity implements TIMMessageListener {
    protected static final int StateCall = 0;
    protected static final int StateChatting = 1;
    protected static final int StateReceive = 2;
    public static boolean isChatting;
    private CountDownTimer countDownTimer;
    @BindView
    ImageView headIv;
    protected boolean isStarted;
    private int mActorId;
    @BindView
    TextView mAnswerTv;
    @BindView
    TextView mCallingDesTv;
    protected TIMConversation mConversation;
    @BindView
    TextView mFocusTv;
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
    TextView mLeftHangUpTv;
    @BindView
    LinearLayout mMiddleActionLl;
    @BindView
    TextView mMiddleHangUpTv;
    private int mMyGoldNumber;
    protected int mRoomId;
    @BindView
    TextView mSignTv;
    @BindView
    TextView muteTv;
    @BindView
    TextView nameTv;
    protected SoundRing soundRing;
    @BindView
    TextView speakerTv;
    private int state;
    @BindView
    Chronometer timeCh;
    private List<GiftBean> mGiftBeans = new ArrayList();
    private int mSingleTimeSendGiftCount = 0;
    private Handler mHandler = new Handler(Looper.getMainLooper());
    private int retryCount = 10;
    private Runnable mGiftRunnable = new Runnable() { // from class: com.wasai.apk.activity.AudioChatActivity.15
        @Override // java.lang.Runnable
        public void run() {
            AudioChatActivity.this.mSingleTimeSendGiftCount = 0;
            AudioChatActivity.this.startGiftOutAnim();
        }
    };

    @Override // com.wasai.apk.base.BaseActivity
    protected boolean needDestroyBroadcastOnStop() {
        return false;
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected boolean supportFullScreen() {
        return true;
    }

    protected void updateUser(AudioUserBean audioUserBean) {
    }

    public static void startCall(Context context, int i, int i2, boolean z) {
        starter(context, i, i2, 0, z, false);
    }

    public static void startReceive(Context context, int i, int i2, boolean z) {
        Intent intent = new Intent(context, AudioChatActivity.class);
        intent.putExtra("state", 2);
        intent.putExtra("roomId", i2);
        intent.putExtra("actorId", i);
        intent.putExtra("isUser", z);
        intent.putExtra("isAutoCall", false);
        try {
            PendingIntent.getActivity(context, 0, intent, 134217728).send();
        } catch (PendingIntent.CanceledException e) {
            e.printStackTrace();
        }
    }

    private static void starter(Context context, int i, int i2, int i3, boolean z, boolean z2) {
        Intent intent = new Intent(context, AudioChatActivity.class);
        intent.putExtra("state", i3);
        intent.putExtra("roomId", i2);
        intent.putExtra("actorId", i);
        intent.putExtra("isUser", z);
        intent.putExtra("isAutoCall", z2);
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.support.p025v4.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ButterKnife.m21584a(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void stopTime() {
        Chronometer chronometer = this.timeCh;
        if (chronometer != null) {
            chronometer.setOnChronometerTickListener(null);
            this.timeCh.stop();
        }
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_audio_chat);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity
    public void onContentAdded() {
        isChatting = true;
        AutoCallManager.m4450e().m4446g();
        needHeader(false);
        this.soundRing = getSoundRing();
        initData(getIntent());
        initIm(false);
    }

    protected SoundRing getSoundRing() {
        return new SoundRing();
    }

    private void initData(Intent intent) {
        this.state = intent.getIntExtra("state", 0);
        this.mRoomId = intent.getIntExtra("roomId", 0);
        this.mActorId = intent.getIntExtra("actorId", 0);
        if (this.mActorId != 0) {
            getUserInfo();
            updateState(this.state);
            getGiftList();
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
                    IMHelper.m4418a(new OnCommonListener<Boolean>() { // from class: com.wasai.apk.activity.AudioChatActivity.1
                        /* renamed from: a  reason: avoid collision after fix types in other method */
                        public void mo3663a(Boolean bool) {
                            if (bool.booleanValue()) {
                                AudioChatActivity.this.initIm(false);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            this.mConversation = TIMManager.getInstance().getConversation(TIMConversationType.C2C, String.valueOf(this.mActorId));
            if (this.mConversation == null) {
                initIm(true);
            } else {
                TIMManager.getInstance().addMessageListener(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        initData(intent);
    }

    @OnClick
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.answer_tv /* 2131296334 */:
                startTimer();
                return;
            case R.id.charge_tv /* 2131296455 */:
                startActivity(new Intent(getApplicationContext(), ChargeActivity.class));
                return;
            case R.id.focus_tv /* 2131296677 */:
                if (this.mActorId <= 0) {
                    return;
                }
                if (this.mFocusTv.getText().toString().trim().equals(getString(R.string.focus))) {
                    saveFollow(this.mActorId);
                    return;
                } else {
                    cancelFollow(this.mActorId);
                    return;
                }
            case R.id.gift_tv /* 2131296706 */:
                showRewardDialog();
                return;
            case R.id.left_hang_up_tv /* 2131296860 */:
            case R.id.middle_hang_up_tv /* 2131296940 */:
                finish();
                return;
            case R.id.mute_tv /* 2131296967 */:
                view.setSelected(!view.isSelected());
                return;
            case R.id.report_tv /* 2131297116 */:
                Intent intent = new Intent(getApplicationContext(), ReportActivity.class);
                intent.putExtra("actor_id", this.mActorId);
                startActivity(intent);
                return;
            case R.id.speaker_tv /* 2131297227 */:
            default:
                return;
        }
    }

    private void saveFollow(int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("coverFollowUserId", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21952q).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.AudioChatActivity.12
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i2) {
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(AudioChatActivity.this.getApplicationContext(), (int) R.string.system_error);
                    return;
                }
                String str = baseResponse.m_strMessage;
                if (!TextUtils.isEmpty(str) && str.contains(AudioChatActivity.this.getResources().getString(R.string.success_str))) {
                    ToastUtil.m3821a(AudioChatActivity.this.getApplicationContext(), str);
                    AudioChatActivity.this.mFocusTv.setSelected(true);
                    AudioChatActivity.this.mFocusTv.setText(AudioChatActivity.this.getString(R.string.have_focus));
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i2) {
                super.onError(eVar, exc, i2);
                ToastUtil.m3822a(AudioChatActivity.this.getApplicationContext(), (int) R.string.system_error);
            }
        });
    }

    private void cancelFollow(int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("coverFollow", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21953r).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.AudioChatActivity.16
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i2) {
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(AudioChatActivity.this.getApplicationContext(), (int) R.string.system_error);
                    return;
                }
                String str = baseResponse.m_strMessage;
                if (!TextUtils.isEmpty(str) && str.contains(AudioChatActivity.this.getResources().getString(R.string.success_str))) {
                    ToastUtil.m3821a(AudioChatActivity.this.getApplicationContext(), str);
                    AudioChatActivity.this.mFocusTv.setSelected(false);
                    AudioChatActivity.this.mFocusTv.setText(AudioChatActivity.this.getString(R.string.focus));
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i2) {
                super.onError(eVar, exc, i2);
                ToastUtil.m3822a(AudioChatActivity.this.getApplicationContext(), (int) R.string.system_error);
            }
        });
    }

    private boolean isUser() {
        return getIntent().getBooleanExtra("isUser", false);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onAudio(int i) {
        switch (i) {
            case Mid.onLineToVoiceRes /* 30015 */:
            case Mid.anchorLinkUserToVoiceRes /* 30016 */:
            case Mid.RECEIVE_GIFT /* 30017 */:
            default:
                return;
            case Mid.brokenVoiceLineRes /* 30018 */:
                otherBroken();
                return;
        }
    }

    protected void otherBroken() {
        if (!isFinishing()) {
            finish();
        }
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void moneyNotEnough() {
        new MoneyNotEnoughDialog(this).show();
    }

    @Override // android.app.Activity
    public void finish() {
        if (!isFinishing()) {
            hangUp();
            super.finish();
        }
    }

    private void updateState(int i) {
        this.state = i;
        switch (i) {
            case 0:
                this.mCallingDesTv.setVisibility(0);
                startTimeCounter(false);
                this.soundRing.m3832a();
                return;
            case 1:
                this.soundRing.m3831b();
                this.timeCh.setVisibility(0);
                this.timeCh.setOnChronometerTickListener(null);
                this.timeCh.setFormat("%s");
                this.timeCh.setBase(SystemClock.elapsedRealtime());
                this.timeCh.start();
                this.mSignTv.setVisibility(0);
                this.mMiddleActionLl.setVisibility(0);
                this.mMiddleHangUpTv.setVisibility(0);
                this.mCallingDesTv.setVisibility(8);
                this.mLeftHangUpTv.setVisibility(8);
                this.mAnswerTv.setVisibility(8);
                return;
            case 2:
                this.mMiddleHangUpTv.setVisibility(8);
                this.mLeftHangUpTv.setVisibility(0);
                this.mAnswerTv.setVisibility(0);
                startTimeCounter(true);
                this.soundRing.m3832a();
                return;
            default:
                return;
        }
    }

    private void startTimeCounter(final boolean z) {
        stopCounter();
        this.countDownTimer = new CountDownTimer(BaseConstants.DEFAULT_MSG_TIMEOUT, 1000L) { // from class: com.wasai.apk.activity.AudioChatActivity.17
            @Override // android.os.CountDownTimer
            public void onTick(long j) {
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                AudioChatActivity.this.timeFinish(z);
            }
        };
        this.countDownTimer.start();
    }

    private void stopCounter() {
        CountDownTimer countDownTimer = this.countDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.countDownTimer = null;
        }
    }

    protected void timeFinish(boolean z) {
        if (!z) {
            ToastUtil.m3822a(getApplication(), (int) R.string.no_response);
        }
        finish();
    }

    private void startTimer() {
        HashMap hashMap = new HashMap();
        if (isUser()) {
            hashMap.put("anthorId", String.valueOf(this.mActorId));
            hashMap.put("userId", getUserId());
        } else {
            hashMap.put("anthorId", getUserId());
            hashMap.put("userId", String.valueOf(this.mActorId));
        }
        hashMap.put("chatType", 2);
        hashMap.put("roomId", String.valueOf(this.mRoomId));
        OkHttpUtils.m387e().m380a(ChatApi.f21776Y).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.AudioChatActivity.18
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                if (!AudioChatActivity.this.isFinishing()) {
                    if (baseResponse == null) {
                        ToastUtil.m3822a(AudioChatActivity.this.getApplicationContext(), (int) R.string.please_retry);
                        AudioChatActivity.this.finish();
                    } else if (baseResponse.m_istatus != 1) {
                        if (baseResponse.m_istatus == -7) {
                            new VipDialog(AudioChatActivity.this, "音视频功能只有VIP用户可使用").show();
                        } else if (baseResponse.m_istatus == -1) {
                            ChargeHelper.m4438a(AudioChatActivity.this);
                        } else {
                            if (!TextUtils.isEmpty(baseResponse.m_strMessage)) {
                                ToastUtil.m3821a(AudioChatActivity.this.getApplicationContext(), baseResponse.m_strMessage);
                            } else {
                                ToastUtil.m3822a(AudioChatActivity.this.getApplicationContext(), (int) R.string.please_retry);
                            }
                            AudioChatActivity.this.finish();
                        }
                    }
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                ToastUtil.m3822a(AudioChatActivity.this.getApplicationContext(), (int) R.string.please_retry);
                AudioChatActivity.this.finish();
            }
        });
    }

    private void getUserInfo() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", String.valueOf(this.mActorId));
        OkHttpUtils.m387e().m380a(ChatApi.f21929cs).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<AudioUserBean>>() { // from class: com.wasai.apk.activity.AudioChatActivity.19
            /* renamed from: a */
            public void onResponse(BaseResponse<AudioUserBean> baseResponse, int i) {
                if (!AudioChatActivity.this.isFinishing() && baseResponse != null && baseResponse.m_istatus == 1) {
                    AudioUserBean audioUserBean = baseResponse.m_object;
                    AudioChatActivity.this.nameTv.setText(audioUserBean.t_nickName);
                    if (TextUtils.isEmpty(audioUserBean.t_handImg)) {
                        AudioChatActivity.this.headIv.setImageResource(R.drawable.default_head_img);
                    } else {
                        ImageLoadHelper.m4390c(AudioChatActivity.this, audioUserBean.t_handImg, AudioChatActivity.this.headIv);
                        ImageLoadHelper.m4390c(AudioChatActivity.this, audioUserBean.t_handImg, AudioChatActivity.this.mGiftHeadIv);
                    }
                    AudioChatActivity.this.mSignTv.setText(audioUserBean.t_autograph);
                    if (audioUserBean.isFollow == 0) {
                        AudioChatActivity.this.mFocusTv.setSelected(false);
                        AudioChatActivity.this.mFocusTv.setText(AudioChatActivity.this.getString(R.string.focus));
                    } else {
                        AudioChatActivity.this.mFocusTv.setSelected(true);
                        AudioChatActivity.this.mFocusTv.setText(AudioChatActivity.this.getString(R.string.have_focus));
                    }
                    AudioChatActivity.this.updateUser(audioUserBean);
                }
            }
        });
    }

    private void hangUp() {
        hangUp(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void hangUp(boolean z) {
        if (this.mRoomId != 0) {
            HashMap hashMap = new HashMap();
            hashMap.put("userId", getUserId());
            if (z) {
                hashMap.put("breakType", 7);
            }
            hashMap.put("roomId", String.valueOf(this.mRoomId));
            OkHttpUtils.m387e().m380a(ChatApi.f21768Q).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.AudioChatActivity.20
                /* renamed from: a */
                public void onResponse(BaseResponse baseResponse, int i) {
                }

                @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
                public void onError(Call eVar, Exception exc, int i) {
                    super.onError(eVar, exc, i);
                    ToastUtil.m3822a(AudioChatActivity.this.getApplicationContext(), (int) R.string.system_error);
                }
            });
        }
    }

    private void getGiftList() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21808ad).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseListResponse<GiftBean>>() { // from class: com.wasai.apk.activity.AudioChatActivity.21
            /* renamed from: a */
            public void onResponse(BaseListResponse<GiftBean> baseListResponse, int i) {
                List<GiftBean> list;
                if (baseListResponse != null && baseListResponse.m_istatus == 1 && (list = baseListResponse.m_object) != null && list.size() > 0) {
                    AudioChatActivity.this.mGiftBeans = list;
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
        viewPagerLayoutManager.m3686a(new OnViewPagerListener() { // from class: com.wasai.apk.activity.AudioChatActivity.22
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
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.AudioChatActivity.2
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
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.AudioChatActivity.3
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
        textView4.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.AudioChatActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                AudioChatActivity.this.startActivity(new Intent(AudioChatActivity.this.getApplicationContext(), ChargeActivity.class));
                dialog.dismiss();
            }
        });
        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.wasai.apk.activity.AudioChatActivity.5
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                if (AudioChatActivity.this.mGiftBeans != null && AudioChatActivity.this.mGiftBeans.size() > 0) {
                    for (GiftBean giftBean : AudioChatActivity.this.mGiftBeans) {
                        giftBean.isSelected = false;
                    }
                }
            }
        });
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.AudioChatActivity.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (textView2.isSelected()) {
                    GiftBean a = sVar.m4827a();
                    if (a == null) {
                        ToastUtil.m3822a(AudioChatActivity.this.getApplicationContext(), (int) R.string.please_select_gift);
                        return;
                    } else if (a.t_gift_gold > AudioChatActivity.this.mMyGoldNumber) {
                        ToastUtil.m3822a(AudioChatActivity.this.getApplicationContext(), (int) R.string.gold_not_enough);
                        return;
                    } else {
                        AudioChatActivity.this.reWardGift(a);
                    }
                } else {
                    GoldBean a2 = tVar.m4823a();
                    if (a2 == null) {
                        ToastUtil.m3822a(AudioChatActivity.this.getApplicationContext(), (int) R.string.please_select_gold);
                        return;
                    } else if (a2.goldNumber > AudioChatActivity.this.mMyGoldNumber) {
                        ToastUtil.m3822a(AudioChatActivity.this.getApplicationContext(), (int) R.string.gold_not_enough);
                        return;
                    } else {
                        AudioChatActivity.this.reWardGold(a2.goldNumber);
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
        hashMap.put("coverConsumeUserId", String.valueOf(this.mActorId));
        hashMap.put("giftId", String.valueOf(giftBean.t_gift_id));
        hashMap.put("giftNum", "1");
        OkHttpUtils.m387e().m380a(ChatApi.f21809ae).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.AudioChatActivity.7
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                if (baseResponse == null) {
                    ToastUtil.m3822a(AudioChatActivity.this.getApplicationContext(), (int) R.string.pay_fail);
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
                        AudioChatActivity.this.sendMessage(tIMCustomElem);
                    } else {
                        ToastUtil.m3822a(AudioChatActivity.this.getApplicationContext(), (int) R.string.element_custom_send_fail);
                    }
                    AudioChatActivity.this.startGif(giftBean.t_gift_gif_url);
                    AudioChatActivity.this.startGiftInAnim(customMessageBean, true, false);
                } else if (baseResponse.m_istatus == -1) {
                    ToastUtil.m3822a(AudioChatActivity.this.getApplicationContext(), (int) R.string.gold_not_enough);
                } else {
                    ToastUtil.m3822a(AudioChatActivity.this.getApplicationContext(), (int) R.string.pay_fail);
                }
            }
        });
    }

    private void getMyGold(final TextView textView) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21755D).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<BalanceBean>>() { // from class: com.wasai.apk.activity.AudioChatActivity.8
            /* renamed from: a */
            public void onResponse(BaseResponse<BalanceBean> baseResponse, int i) {
                BalanceBean balanceBean;
                if (baseResponse != null && baseResponse.m_istatus == 1 && (balanceBean = baseResponse.m_object) != null) {
                    AudioChatActivity.this.mMyGoldNumber = balanceBean.amount;
                    textView.setText(AudioChatActivity.this.getResources().getString(R.string.can_use_gold) + AudioChatActivity.this.mMyGoldNumber);
                    textView.setVisibility(0);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reWardGold(final int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("coverConsumeUserId", String.valueOf(this.mActorId));
        hashMap.put("gold", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21807ac).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.AudioChatActivity.9
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i2) {
                if (baseResponse == null) {
                    ToastUtil.m3822a(AudioChatActivity.this.getApplicationContext(), (int) R.string.pay_fail);
                } else if (baseResponse.m_istatus == 1) {
                    CustomMessageBean customMessageBean = new CustomMessageBean();
                    customMessageBean.type = "0";
                    customMessageBean.gold_number = i;
                    customMessageBean.gift_name = AudioChatActivity.this.getResources().getString(R.string.gold);
                    String a = JSON.m17447a(customMessageBean);
                    if (!TextUtils.isEmpty(a)) {
                        TIMCustomElem tIMCustomElem = new TIMCustomElem();
                        tIMCustomElem.setData(a.getBytes());
                        AudioChatActivity.this.sendMessage(tIMCustomElem);
                    } else {
                        ToastUtil.m3822a(AudioChatActivity.this.getApplicationContext(), (int) R.string.element_custom_send_fail);
                    }
                    AudioChatActivity.this.startGiftInAnim(customMessageBean, true, true);
                } else if (baseResponse.m_istatus == -1) {
                    ToastUtil.m3822a(AudioChatActivity.this.getApplicationContext(), (int) R.string.gold_not_enough);
                } else {
                    ToastUtil.m3822a(AudioChatActivity.this.getApplicationContext(), (int) R.string.system_error);
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i2) {
                super.onError(eVar, exc, i2);
                ToastUtil.m3822a(AudioChatActivity.this.getApplicationContext(), (int) R.string.system_error);
            }
        });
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
            tIMConversation.sendMessage(tIMMessage, new TIMValueCallBack<TIMMessage>() { // from class: com.wasai.apk.activity.AudioChatActivity.10
                @Override // com.tencent.imsdk.TIMValueCallBack
                public void onError(int i, String str) {
                    String str2 = "TIM send message failed. code: " + i + " errmsg: " + str;
                    C6047k.m3851a(str2);
                    ToastUtil.m3821a(AudioChatActivity.this.getApplicationContext(), str2);
                    IMHelper.m4425a(i);
                }

                /* renamed from: a */
                public void onSuccess(TIMMessage tIMMessage2) {
                    C6047k.m3851a("TIM SendMsg bitmap");
                    AudioChatActivity.this.addNewMessage(tIMMessage2, false);
                }
            });
        } else {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.element_send_fail);
        }
    }

    @Override // com.tencent.imsdk.TIMMessageListener
    public boolean onNewMessages(List<TIMMessage> list) {
        C6047k.m3851a("语音聊天页面新消息来了");
        String valueOf = String.valueOf(this.mActorId);
        for (TIMMessage tIMMessage : list) {
            TIMConversation conversation = tIMMessage.getConversation();
            if (conversation != null && conversation.getType() == TIMConversationType.C2C && !TextUtils.isEmpty(conversation.getPeer()) && TextUtils.equals(conversation.getPeer(), valueOf)) {
                addNewMessage(tIMMessage, true);
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addNewMessage(TIMMessage tIMMessage, boolean z) {
        for (int i = 0; i < tIMMessage.getElementCount(); i++) {
            ChatMessageBean chatMessageBean = new ChatMessageBean();
            chatMessageBean.isSelf = tIMMessage.isSelf();
            chatMessageBean.time = tIMMessage.timestamp();
            TIMElem element = tIMMessage.getElement(i);
            if (element.getType() == TIMElemType.Custom) {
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
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startGif(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                new SVGAParser(this).m6861a(new URL(str), new SVGAParser.AbstractC3699b() { // from class: com.wasai.apk.activity.AudioChatActivity.11
                    @Override // com.opensource.svgaplayer.SVGAParser.AbstractC3699b
                    /* renamed from: a */
                    public void mo4581a() {
                    }

                    @Override // com.opensource.svgaplayer.SVGAParser.AbstractC3699b
                    /* renamed from: a */
                    public void mo4580a(SVGAVideoEntity nVar) {
                        AudioChatActivity.this.mGifSv.setImageDrawable(new C3696f(nVar));
                        AudioChatActivity.this.mGifSv.m7011a();
                    }
                });
            } catch (MalformedURLException e) {
                e.printStackTrace();
            }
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
            translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.wasai.apk.activity.AudioChatActivity.13
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    AudioChatActivity.this.mHandler.postDelayed(AudioChatActivity.this.mGiftRunnable, 3000L);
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
        loadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.wasai.apk.activity.AudioChatActivity.14
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                if (AudioChatActivity.this.mSingleTimeSendGiftCount != 1) {
                    AudioChatActivity.this.mGiftLl.setVisibility(8);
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        try {
            if (this.mHandler != null) {
                this.mHandler.removeCallbacksAndMessages(null);
                this.mHandler = null;
            }
            if (this.mGifSv != null) {
                this.mGifSv.m7007b();
                this.mGifSv = null;
            }
            TIMManager.getInstance().removeMessageListener(this);
            this.soundRing.m3831b();
            destroyBroadcast();
            stopTime();
            isChatting = false;
            stopCounter();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
