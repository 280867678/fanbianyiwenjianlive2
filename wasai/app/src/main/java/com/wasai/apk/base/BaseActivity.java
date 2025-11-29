package com.wasai.apk.base;

import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.support.p025v4.app.FragmentActivity;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import com.gyf.barlibrary.ImmersionBar;
import com.p168a.p169a.JSON;
import com.tencent.imsdk.TIMConversation;
import com.tencent.imsdk.TIMConversationType;
import com.tencent.imsdk.TIMManager;
import com.tencent.imsdk.TIMMessage;
import com.tencent.imsdk.TIMTextElem;
import com.tencent.imsdk.TIMValueCallBack;
import com.wasai.apk.R;
import com.wasai.apk.activity.VideoChatOneActivity2;
import com.wasai.apk.dialog.AllDialog;
import com.wasai.apk.p436j.ActivityManager;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.DialogUtil;
import com.wasai.apk.p436j.FloatingManagerOne;
import com.wasai.apk.socket.ConnectManager;
import com.wasai.apk.socket.domain.ReceiveFloatingBean;
import com.wasai.apk.socket.domain.SocketResponse;
import com.wasai.openlive.p441a.EngineConfig;
import com.wasai.openlive.p441a.EventHandler;
import com.wasai.openlive.p442b.StatsManager;
import com.wasai.openlive.p443c.WindowUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import io.agora.capture.video.camera.CameraVideoManager;
import io.agora.rtc.IRtcEngineEventHandler;
import io.agora.rtc.RtcEngine;

/* loaded from: classes2.dex */
public abstract class BaseActivity extends FragmentActivity implements EventHandler {
    protected FrameLayout mBaseContent;
    protected RelativeLayout mBaseLayout;
    protected BaseActivity mContext;
    private Dialog mDialogLoading;
    protected View mHeadLayout;
    protected View mHeadLineV;
    protected ImmersionBar mImmersionBar;
    protected View mLeftFl;
    protected ImageView mLeftIv;
    private C5589a mMyBroadcastReceiver;
    protected TextView mRightTv;
    protected int mStatusBarHeight;
    protected TextView mTvTitle;
    private Unbinder mUnbinder;
    private boolean mIsActivityFront = false;
    protected DisplayMetrics mDisplayMetrics = new DisplayMetrics();

    protected boolean attachMergeLayout() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void beenShutDown() {
    }

    protected void brokenVIPLineRes(int i, int i2, int i3) {
    }

    protected abstract View getContentView();

    protected int getStatusBarColorResId() {
        return R.color.white;
    }

    protected void initSubView() {
    }

    protected void invalidChat(String str, int i) {
    }

    protected boolean isImmersionBarEnabled() {
        return false;
    }

    protected void moneyNotEnough() {
    }

    protected boolean needDestroyBroadcastOnStop() {
        return true;
    }

    protected void onActiveNewComment() {
    }

    protected void onAudio(int i) {
    }

    protected void onBigRoomCountChange(int i, String str) {
    }

    protected abstract void onContentAdded();

    public void onError(int i) {
    }

    public void onFirstRemoteVideoDecoded(int i, int i2, int i3, int i4) {
    }

    protected void onGlobalLayoutCompleted() {
    }

    protected void onHangUp(int i, int i2) {
    }

    public void onJoinChannelSuccess(String str, int i, int i2) {
    }

    public void onLastmileProbeResult(IRtcEngineEventHandler.LastmileProbeResult lastmileProbeResult) {
    }

    public void onLastmileQuality(int i) {
    }

    public void onLeaveChannel(IRtcEngineEventHandler.RtcStats rtcStats) {
    }

    public void onLocalVideoStats(IRtcEngineEventHandler.LocalVideoStats localVideoStats) {
    }

    public void onNetworkQuality(int i, int i2, int i3) {
    }

    protected void onQuickStartSocketHintAnchor(String str) {
    }

    public void onRemoteAudioStats(IRtcEngineEventHandler.RemoteAudioStats remoteAudioStats) {
    }

    public void onRemoteVideoStats(IRtcEngineEventHandler.RemoteVideoStats remoteVideoStats) {
    }

    public void onRtcStats(IRtcEngineEventHandler.RtcStats rtcStats) {
    }

    public void onUserEnableVideo(int i, boolean z) {
    }

    public void onUserJoined(int i, int i2) {
    }

    protected void onUserLinkAnchor() {
    }

    public void onUserOffline(int i, int i2) {
    }

    protected void onVideoStartSocketHint(String str) {
    }

    protected boolean supportFullScreen() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p025v4.app.FragmentActivity, android.support.p025v4.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityManager.m3927a().m3926a(this);
        this.mContext = this;
        boolean supportFullScreen = supportFullScreen();
        if (supportFullScreen) {
            requestWindowFeature(1);
            getWindow().setFlags(1024, 1024);
        }
        setContentView(R.layout.base_activity_base);
        if (!supportFullScreen) {
            setStatusBarStyle();
        }
        getWindow().addFlags(128);
        initView();
        addIntoContent(getContentView());
        initSubView();
        onContentAdded();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final CameraVideoManager videoManager() {
        return application().m4493d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        try {
            this.mIsActivityFront = true;
            IntentFilter intentFilter = new IntentFilter(ConnectManager.BROADCAST_ACTION);
            if (this.mMyBroadcastReceiver == null) {
                this.mMyBroadcastReceiver = new C5589a();
            }
            registerReceiver(this.mMyBroadcastReceiver, intentFilter);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        this.mIsActivityFront = false;
        if (needDestroyBroadcastOnStop()) {
            destroyBroadcast();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void destroyBroadcast() {
        try {
            if (this.mMyBroadcastReceiver != null) {
                unregisterReceiver(this.mMyBroadcastReceiver);
                this.mMyBroadcastReceiver = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        ImmersionBar eVar = this.mImmersionBar;
        if (eVar != null) {
            eVar.m9679b();
        }
        Unbinder unbinder = this.mUnbinder;
        if (unbinder != null) {
            unbinder.mo4074a();
        }
        OkHttpUtils.m396a().m392a(this);
        ActivityManager.m3927a().m3925b(this);
        dismissLoadingDialog();
        super.onDestroy();
    }

    private void initView() {
        this.mDialogLoading = DialogUtil.m3871a(this);
        this.mBaseLayout = (RelativeLayout) findViewById(R.id.base_layout);
        this.mBaseContent = (FrameLayout) findViewById(R.id.base_content);
        this.mHeadLayout = findViewById(R.id.head);
        this.mLeftFl = findViewById(R.id.left_fl);
        this.mLeftIv = (ImageView) findViewById(R.id.left_image);
        this.mTvTitle = (TextView) findViewById(R.id.middle_title);
        this.mRightTv = (TextView) findViewById(R.id.right_text);
        this.mHeadLineV = findViewById(R.id.head_line_v);
        this.mLeftFl.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.base.BaseActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BaseActivity.this.finish();
            }
        });
    }

    private void addIntoContent(View view) {
        if (view != null) {
            if (!attachMergeLayout()) {
                this.mBaseContent.removeAllViews();
                this.mBaseContent.addView(view);
            }
            this.mUnbinder = ButterKnife.m21584a(this);
            return;
        }
        try {
            throw new Exception("content view can not be null");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public View inflate(int i) {
        return LayoutInflater.from(this).inflate(i, (ViewGroup) null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public View inflate(int i, ViewGroup viewGroup) {
        return LayoutInflater.from(this).inflate(i, viewGroup);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void needHeader(boolean z) {
        if (z) {
            this.mHeadLayout.setVisibility(0);
        } else {
            this.mHeadLayout.setVisibility(8);
        }
    }

    @Override // android.app.Activity
    public final void setTitle(int i) {
        if (i > 0) {
            setTitle(getResources().getText(i));
        } else {
            this.mTvTitle.setVisibility(4);
        }
    }

    @Override // android.app.Activity
    public void setTitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            this.mTvTitle.setText(charSequence);
            this.mTvTitle.setVisibility(0);
            return;
        }
        this.mTvTitle.setVisibility(4);
    }

    public void setBackVisibility(int i) {
        this.mLeftFl.setVisibility(i);
    }

    protected void setStatusBarStyle() {
        if (isImmersionBarEnabled()) {
            this.mImmersionBar = ImmersionBar.m9685a(this);
            this.mImmersionBar.m9681a(true).m9686a(R.color.black).m9687a();
        } else if (Build.VERSION.SDK_INT >= 23) {
            getWindow().getDecorView().setSystemUiVisibility(8192);
        }
    }

    protected int getStatusBarColor() {
        if (Build.VERSION.SDK_INT > 22) {
            return getColor(getStatusBarColorResId());
        }
        return getResources().getColor(getStatusBarColorResId());
    }

    public void showLoadingDialog() {
        try {
            if (!isFinishing() && this.mDialogLoading != null && !this.mDialogLoading.isShowing()) {
                runOnUiThread(new Runnable() { // from class: com.wasai.apk.base.BaseActivity.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            BaseActivity.this.mDialogLoading.show();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void dismissLoadingDialog() {
        try {
            if (this.mDialogLoading != null && this.mDialogLoading.isShowing()) {
                runOnUiThread(new Runnable() { // from class: com.wasai.apk.base.BaseActivity.3
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            BaseActivity.this.mDialogLoading.dismiss();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setRightText(int i) {
        if (i > 0) {
            this.mRightTv.setVisibility(0);
            this.mRightTv.setText(i);
        }
    }

    public String getUserId() {
        return String.valueOf(AppManager.m4489h().m4491f().t_id);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.wasai.apk.base.BaseActivity$a */
    /* loaded from: classes2.dex */
    public class C5589a extends BroadcastReceiver {
        C5589a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String stringExtra = intent.getStringExtra(ConnectManager.MESSAGE);
            if (!TextUtils.isEmpty(stringExtra)) {
                try {
                    SocketResponse socketResponse = (SocketResponse) JSON.m17440a(stringExtra, SocketResponse.class);
                    if (socketResponse != null) {
                        if (socketResponse.mid == 30005) {
                            BaseActivity.this.onHangUp(socketResponse.roomId, socketResponse.breakUserId);
                        } else if (socketResponse.mid == 30006) {
                            BaseActivity.this.beenShutDown();
                            AppManager.m4489h().m4501a(null, true);
                        } else if (socketResponse.mid == 30003) {
                            String str = socketResponse.msgContent;
                            int i = socketResponse.activeUserId;
                            if (!TextUtils.isEmpty(str) && i > 0) {
                                BaseActivity.this.sendMessage(str, i);
                            }
                        } else if (socketResponse.mid == 30010) {
                            BaseActivity.this.moneyNotEnough();
                        } else if (socketResponse.mid == 30009) {
                            BaseActivity.this.onActiveNewComment();
                        } else if (socketResponse.mid == 30004) {
                            BaseActivity.this.onUserLinkAnchor();
                        } else if (socketResponse.mid == 30013) {
                            String str2 = socketResponse.msgContent;
                            if (!TextUtils.isEmpty(str2)) {
                                BaseActivity.this.onQuickStartSocketHintAnchor(str2);
                            }
                        } else if (socketResponse.mid == 30012) {
                            String str3 = socketResponse.msgContent;
                            if (!TextUtils.isEmpty(str3)) {
                                BaseActivity.this.onVideoStartSocketHint(str3);
                                VideoChatOneActivity2.videoHint = str3;
                            }
                        } else if (socketResponse.mid == 30014) {
                            BaseActivity.this.onBigRoomCountChange(socketResponse.userCount, socketResponse.sendUserName);
                        } else {
                            if (!(socketResponse.mid == 30015 || socketResponse.mid == 30016 || socketResponse.mid == 30018)) {
                                if (!(socketResponse.mid == 30019 || socketResponse.mid == 30020)) {
                                    if (socketResponse.mid == 30017) {
                                        try {
                                            if (BaseActivity.this.mIsActivityFront) {
                                                BaseActivity baseActivity = BaseActivity.this.mContext;
                                                C6047k.m3851a("当前显示了动画activity: " + baseActivity.getClass().getName());
                                                FloatingManagerOne.m3857a(BaseActivity.this, (ReceiveFloatingBean) JSON.m17440a(stringExtra, ReceiveFloatingBean.class));
                                            }
                                        } catch (Exception e) {
                                            e.printStackTrace();
                                        }
                                    } else if (socketResponse.mid == 30021) {
                                        BaseActivity.this.invalidChat(socketResponse.content, socketResponse.roomId);
                                    } else if (socketResponse.mid == 30022) {
                                        BaseActivity.this.allChat(socketResponse.content);
                                    }
                                }
                                BaseActivity.this.brokenVIPLineRes(socketResponse.roomId, socketResponse.breakUserId, socketResponse.mid);
                            }
                            BaseActivity.this.onAudio(socketResponse.mid);
                        }
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    protected void allChat(final String str) {
        runOnUiThread(new Runnable() { // from class: com.wasai.apk.base.BaseActivity.4
            @Override // java.lang.Runnable
            public void run() {
                new AllDialog(BaseActivity.this, str).show();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendMessage(String str, int i) {
        TIMConversation conversation;
        String valueOf = String.valueOf(i);
        TIMTextElem tIMTextElem = new TIMTextElem();
        tIMTextElem.setText(str);
        TIMMessage tIMMessage = new TIMMessage();
        if (tIMMessage.addElement(tIMTextElem) == 0 && (conversation = TIMManager.getInstance().getConversation(TIMConversationType.C2C, valueOf)) != null) {
            conversation.sendMessage(tIMMessage, new TIMValueCallBack<TIMMessage>() { // from class: com.wasai.apk.base.BaseActivity.5
                @Override // com.tencent.imsdk.TIMValueCallBack
                public void onError(int i2, String str2) {
                    C6047k.m3851a("TIM 发送模拟消息e failed. code: " + i2 + " errmsg: " + str2);
                }

                /* renamed from: a */
                public void onSuccess(TIMMessage tIMMessage2) {
                    C6047k.m3851a("TIM 发送模拟消息 bitmap");
                }
            });
        }
    }

    private void setGlobalLayoutListener() {
        final View findViewById = findViewById(16908290);
        findViewById.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.wasai.apk.base.BaseActivity.6
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                findViewById.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                BaseActivity.this.onGlobalLayoutCompleted();
            }
        });
    }

    private void getDisplayMetrics() {
        getWindowManager().getDefaultDisplay().getMetrics(this.mDisplayMetrics);
    }

    private void initStatusBarHeight() {
        this.mStatusBarHeight = WindowUtil.m3266a(this);
    }

    protected AppManager application() {
        return (AppManager) getApplication();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public RtcEngine rtcEngine() {
        return application().m4499b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public EngineConfig config() {
        return application().m4506a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public StatsManager statsManager() {
        return application().m4495c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void registerRtcEventHandler(EventHandler cVar) {
        application().m4503a(cVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void removeRtcEventHandler(EventHandler cVar) {
        application().m4497b(cVar);
    }
}
