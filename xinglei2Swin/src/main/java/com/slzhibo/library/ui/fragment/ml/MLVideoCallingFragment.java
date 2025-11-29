package com.slzhibo.library.ui.fragment.ml;

import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.blankj.utilcode.util.SPUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.BaseUserEntity;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.GiftItemEntity;
import com.slzhibo.library.model.GuardItemEntity;
import com.slzhibo.library.model.LiveItemEntity;
import com.slzhibo.library.model.MLCallAnchorEntity;
import com.slzhibo.library.model.MLCallingAllEntity;
import com.slzhibo.library.model.MLInviteInfoEntity;
import com.slzhibo.library.model.MLRTCEntity;
import com.slzhibo.library.model.MyAccountEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.MLCallSocketCallbackEvent;
import com.slzhibo.library.model.event.MLCallSocketEvent;
import com.slzhibo.library.model.event.UpdateBalanceEvent;
import com.slzhibo.library.ui.activity.ml.MLVideoMainActivity;
import com.slzhibo.library.ui.interfaces.RTCCallBack;
import com.slzhibo.library.ui.interfaces.impl.SimpleMLCommonCallback;
import com.slzhibo.library.ui.interfaces.impl.SimpleSVGACallBack;
import com.slzhibo.library.ui.presenter.SLVideoCallingPresenter;
import com.slzhibo.library.ui.view.custom.BluetoothVerticalSeekBar;
import com.slzhibo.library.ui.view.custom.LiveAnimationView;
import com.slzhibo.library.ui.view.custom.MLBalanceDeficiencyView;
import com.slzhibo.library.ui.view.custom.MLMLVideoCallBottomView;
import com.slzhibo.library.ui.view.custom.MLMLVideoCallBottomView.OnClickListener;
import com.slzhibo.library.ui.view.custom.MLMLVideoCallBottomView.OnTimeEndListener;
import com.slzhibo.library.ui.view.custom.MLVideoCallTopView;
import com.slzhibo.library.ui.view.custom.VerticalSeekBar.onSeekSizeChangeListener;
import com.slzhibo.library.ui.view.custom.VideoSmallWindowView;
import com.slzhibo.library.ui.view.dialog.confirm.BluetoothUnlockingDialog;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.iview.ISLVideoCallingView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.CountDownUtils;
import com.slzhibo.library.utils.CountDownUtils.OnCountDownListener;
import com.slzhibo.library.utils.DBUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.LiveEventBus;
import com.slzhibo.library.utils.LogManager;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.RxViewUtils;
import com.slzhibo.library.utils.SwipeAnimationController;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.ViewCreator;
import com.slzhibo.library.utils.live.RTCConfig.Builder;
import com.slzhibo.library.utils.live.RTCController;
import com.slzhibo.library.utils.live.help.LiveGiftHelp;
import com.slzhibo.library.utils.live.help.SimpleOnLiveGiftListener;
import com.slzhibo.library.utils.rxlifecycle2.android.FragmentEvent;
import com.slzhibo.library.websocket.WSFactory;
import com.slzhibo.library.websocket.interfaces.BackgroundSocketCallBack;
import com.slzhibo.library.websocket.interfaces.OnWebSocketStatusListener;
import com.slzhibo.library.websocket.nvwebsocket.MessageHelper;
import com.slzhibo.library.websocket.nvwebsocket.WsManager;
import io.agora.rtc.video.VideoCanvas;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.greenrobot.eventbus.EventBus;

public class MLVideoCallingFragment extends BaseFragment<SLVideoCallingPresenter> implements ISLVideoCallingView, BackgroundSocketCallBack, OnWebSocketStatusListener {
    private final long SIMPLE_TIME = 500;
    private String appId;
    private boolean bluetoothConnectState;
    private String callSign;
    private int currentCallStatus = 2;
    private MLCallAnchorEntity inviteInfoEntity;
    private AtomicBoolean isEndCallRequest = new AtomicBoolean(false);
    private boolean isGiftListUpdating;
    private ImageView ivAvatarCover;
    private ImageView ivCloseCall;
    private long lastSeekTime;
    private LiveGiftHelp liveGiftHelp;
    private MLBalanceDeficiencyView mBdView;
    private FrameLayout mBigWindowView;
    private BluetoothVerticalSeekBar mBluetoothSeekBar;
    private LiveAnimationView mLiveAnimView;
    private boolean mLocalAudioEnabled = false;
    private boolean mLocalVideoEnabled = false;
    private RelativeLayout mRlControllerView;
    private RTCCallBack mRtcCallBack = new RTCCallBack() {
        public void onJoinSuccess(String str) {
            ((SLVideoCallingPresenter) MLVideoCallingFragment.this.mPresenter).enterMLRTCSuccess(MLVideoCallingFragment.this.videoCallNo, MLVideoCallingFragment.this.callSign);
            MLVideoCallingFragment.this.setRTCMediaState();
            LogManager.t("Join RTC Success...");
        }

        public VideoCanvas onRemoteUserJoinSuccess(int i) {
            LogManager.t("remote Join RTC Success...");
            MLVideoCallingFragment.this.ivAvatarCover.setVisibility(8);
            return 0;
        }

        public void onJoinFailure() {
            LogManager.t(" Join RTC fail...");
            MLVideoCallingFragment.this.sendEndVideoCallRequest();
        }

        public void onUserQuit(int i) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(" onUserQuit = ");
            stringBuilder.append(i);
            LogManager.t(stringBuilder.toString());
            MLVideoCallingFragment.this.sendEndVideoCallRequest();
        }

        public void onUserDropped(int i) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(" onUserDropped = ");
            stringBuilder.append(i);
            LogManager.t(stringBuilder.toString());
            MLVideoCallingFragment.this.sendEndVideoCallRequest();
        }

        public void onRtcInitError() {
            LogManager.t(" onRtcInitError .. ");
        }

        public void onJoinChannelFail(int i) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(" onJoinChannelFail = ");
            stringBuilder.append(i);
            LogManager.t(stringBuilder.toString());
            MLVideoCallingFragment.this.sendEndVideoCallRequest();
        }
    };
    private int mSeconds;
    private FrameLayout mSmallWindowView;
    private MLMLVideoCallBottomView mViewBottom;
    private MLVideoCallTopView mViewTop;
    private int minTimes = 0;
    private MLRTCEntity mlRTCEntity;
    private String roomId;
    private Disposable socketIntervalDisposable;
    private SwipeAnimationController swipeAnimationController;
    private String token;
    private TextView tvWarningTips;
    private int uid;
    private boolean unLockBluetooth;
    private String userId;
    private Disposable userTimeCountDisposable;
    private String videoCallAnchorId;
    private String videoCallNo;
    private String videoCallUnitPrice;
    private WsManager webSocket;

    public void onError(boolean z, String str) {
    }

    public void onUserOverFail() {
    }

    public static MLVideoCallingFragment newInstance(int i, MLCallingAllEntity mLCallingAllEntity) {
        Bundle bundle = new Bundle();
        Fragment mLVideoCallingFragment = new MLVideoCallingFragment();
        bundle.putInt(ConstantUtils.RESULT_FLAG, i);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, mLCallingAllEntity);
        mLVideoCallingFragment.setArguments(bundle);
        return mLVideoCallingFragment;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        MLCallingAllEntity mLCallingAllEntity = (MLCallingAllEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        this.inviteInfoEntity = ((MLCallingAllEntity) Objects.requireNonNull(mLCallingAllEntity)).getMlCallAnchorEntity();
        MLInviteInfoEntity mLInviteInfoEntity = this.inviteInfoEntity;
        String str = "";
        this.videoCallNo = mLInviteInfoEntity == null ? str : mLInviteInfoEntity.videoCallNo;
        this.currentCallStatus = bundle.getInt(ConstantUtils.RESULT_FLAG);
        bundle = this.inviteInfoEntity;
        this.callSign = bundle == null ? str : bundle.callSign;
        this.mlRTCEntity = ((MLCallingAllEntity) Objects.requireNonNull(mLCallingAllEntity)).getMlrtcEntity();
        bundle = this.mlRTCEntity;
        this.appId = bundle == null ? str : bundle.getRtcAppId();
        bundle = this.mlRTCEntity;
        this.token = bundle == null ? str : bundle.getRtcToken();
        bundle = this.mlRTCEntity;
        this.roomId = bundle == null ? str : bundle.getRtcRoomId();
        bundle = this.mlRTCEntity;
        this.uid = bundle == null ? -1 : NumberUtils.string2int(bundle.getRtcUid());
        this.userId = this.currentCallStatus == 2 ? this.inviteInfoEntity.inviterId : this.inviteInfoEntity.inviteeId;
        this.videoCallAnchorId = this.currentCallStatus == 2 ? this.inviteInfoEntity.inviteeId : this.inviteInfoEntity.inviterId;
        bundle = this.inviteInfoEntity;
        if (bundle != null) {
            str = bundle.videoCallUnitPrice;
        }
        this.videoCallUnitPrice = str;
        this.isEndCallRequest.set(false);
    }

    protected SLVideoCallingPresenter createPresenter() {
        return new SLVideoCallingPresenter(this.mContext, this);
    }

    public int getLayoutId() {
        return R.layout.fq_ml_activity_s_l_live_one_to_one;
    }

    public void initView(View view, @Nullable Bundle bundle) {
        initWs();
        setView(view);
        initEngineAndJoinChannel();
        observeActivityEvent();
        this.mViewBottom.setUserBluetoothViewStatus(null);
        this.mBluetoothSeekBar.setVisibility(8);
        this.mViewTop.initData(this.inviteInfoEntity, this.currentCallStatus, true);
        view = this.inviteInfoEntity;
        bundle = view.inviterAvatar;
        if (this.currentCallStatus == 2) {
            bundle = view.inviteeAvatar;
        }
        GlideUtils.loadImageBlur(this.mContext, this.ivAvatarCover, bundle, R.drawable.fq_ic_placeholder_corners);
        Observable.timer(5, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindUntilEvent(FragmentEvent.DESTROY_VIEW)).subscribe(new Consumer<Long>() {
            public void accept(Long l) throws Exception {
                MLVideoCallingFragment.this.tvWarningTips.setVisibility(4);
            }
        });
    }

    private void initWs() {
        this.webSocket = WSFactory.getInstanceWebSocket(ConstantUtils.SOCKET_CONN_TYPE_TL_WS);
        WSFactory.changeCallback(this.webSocket, this, this);
    }

    public void initListener(View view) {
        super.initListener(view);
        this.mBigWindowView.setOnTouchListener(new -$$Lambda$MLVideoCallingFragment$_hm-enV7e-WBwi02Bhtsn_o7CHM());
        this.mSmallWindowView.setOnClickListener(-$$Lambda$MLVideoCallingFragment$90j88uYry8vzfo_-kRhE-9Cu6n4.INSTANCE);
        this.mViewTop.setCommonCallback(new SimpleMLCommonCallback() {
            public void onAttentionAnchorCallback(final String str, final View view) {
                super.onAttentionAnchorCallback(str, view);
                ((SLVideoCallingPresenter) MLVideoCallingFragment.this.mPresenter).sendAttentionAnchorRequest(str, true, new ResultCallBack<Boolean>() {
                    public void onError(int i, String str) {
                    }

                    public void onSuccess(Boolean bool) {
                        view.setVisibility(4);
                        MLVideoCallingFragment.this.showToast(bool.booleanValue() ? R.string.fq_text_attention_success : R.string.fq_text_attention_cancel_success);
                        DBUtils.attentionAnchor(str, bool.booleanValue());
                    }
                });
            }
        });
        this.mViewBottom.setOnTimeEndListener(new OnTimeEndListener() {
            public void onTimeEnd() {
                MLVideoCallingFragment.this.unLockBluetooth = false;
                MLVideoCallingFragment.this.mBluetoothSeekBar.resetSeekBar();
            }
        });
        this.mViewBottom.setClickListener(new OnClickListener() {
            public void clickTurnTheCameraOffOrOn(View view) {
                MLVideoCallingFragment mLVideoCallingFragment = MLVideoCallingFragment.this;
                mLVideoCallingFragment.mLocalVideoEnabled = mLVideoCallingFragment.mLocalVideoEnabled ^ 1;
                RTCController.getInstance().enableLocalVideo(MLVideoCallingFragment.this.mLocalVideoEnabled);
                ((ImageView) view).setImageResource(!MLVideoCallingFragment.this.mLocalVideoEnabled ? R.drawable.fq_ic_ml_secret_camera_default : R.drawable.fq_ic_ml_secret_camera_selected);
                view = MLVideoCallingFragment.this;
                view.showToast(!view.mLocalVideoEnabled ? R.string.fq_ml_webcam_open_tips : R.string.fq_ml_webcam_close_tips);
                SPUtils.getInstance().put(ConstantUtils.ML_VIDEO_KEY, MLVideoCallingFragment.this.mLocalVideoEnabled);
            }

            public void clickTurnVoiceOnOrOff(View view) {
                MLVideoCallingFragment mLVideoCallingFragment = MLVideoCallingFragment.this;
                mLVideoCallingFragment.mLocalAudioEnabled = mLVideoCallingFragment.mLocalAudioEnabled ^ 1;
                RTCController.getInstance().muteLocalAudio(MLVideoCallingFragment.this.mLocalAudioEnabled);
                ((ImageView) view).setImageResource(!MLVideoCallingFragment.this.mLocalAudioEnabled ? R.drawable.fq_ic_ml_set_voice_default : R.drawable.fq_ic_ml_secret_voice_selected);
                view = MLVideoCallingFragment.this;
                view.showToast(!view.mLocalAudioEnabled ? R.string.fq_ml_microphone_open_tips : R.string.fq_ml_microphone_close_tips);
                SPUtils.getInstance().put(ConstantUtils.ML_AUDIO_KEY, MLVideoCallingFragment.this.mLocalAudioEnabled);
            }

            public void clickSwitchCameras(View view) {
                RTCController.getInstance().switchCamera();
            }

            public void clickBluetoothByUser(View view) {
                if (MLVideoCallingFragment.this.unLockBluetooth != null) {
                    MLVideoCallingFragment.this.mBluetoothSeekBar.setVisibility(MLVideoCallingFragment.this.mBluetoothSeekBar.getVisibility() == 0 ? 4 : 0);
                } else {
                    MLVideoCallingFragment.this.clickBluetooth();
                }
            }

            public void clickSendGift(View view) {
                MLVideoCallingFragment.this.liveGiftHelp.show();
            }
        });
        this.mBluetoothSeekBar.setListener(new onSeekSizeChangeListener() {
            public void onSeekSizeChangeEnd(int i) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("onSeekSizeChangeEnd >>>>> progress = ");
                stringBuilder.append(i);
                LogManager.t(stringBuilder.toString());
                MLVideoCallingFragment.this.sendBlueToothMsg(i);
            }

            public void onSeekProgress(int i) {
                if (System.currentTimeMillis() - MLVideoCallingFragment.this.lastSeekTime > 500) {
                    MLVideoCallingFragment.this.lastSeekTime = System.currentTimeMillis();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("onSeekProgress >>>>> progress = ");
                    stringBuilder.append(i);
                    LogManager.t(stringBuilder.toString());
                    MLVideoCallingFragment.this.sendBlueToothMsg(i);
                }
            }

            public void onSeekSizeChangeStar(int i) {
                MLVideoCallingFragment.this.lastSeekTime = System.currentTimeMillis();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("onSeekSizeChangeStar >>>>> progress = ");
                stringBuilder.append(i);
                LogManager.t(stringBuilder.toString());
                MLVideoCallingFragment.this.sendBlueToothMsg(i);
            }
        });
        this.mBdView.setCommonCallback(new SimpleMLCommonCallback() {
            public void onToRechargeCallback() {
                super.onToRechargeCallback();
                AppUtils.onRechargeListener(MLVideoCallingFragment.this.mContext);
            }

            public void onBalanceCountdownEndCallback() {
                super.onBalanceCountdownEndCallback();
            }
        });
        this.mLiveAnimView.setAnimationCallback(new SimpleSVGACallBack() {
            public void onFinished() {
                super.onFinished();
                if (MLVideoCallingFragment.this.liveGiftHelp != null) {
                    MLVideoCallingFragment.this.liveGiftHelp.wsManagerNotifyBigAnim();
                }
            }
        }, null, null, null);
        RxViewUtils.getInstance().throttleFirst(this.ivCloseCall, 500, new -$$Lambda$MLVideoCallingFragment$drPDrnxFgQI0LEAVmirNvMrBSZ0());
    }

    public /* synthetic */ boolean lambda$initListener$0$MLVideoCallingFragment(View view, MotionEvent motionEvent) {
        this.swipeAnimationController.processEvent(motionEvent);
        return true;
    }

    public /* synthetic */ void lambda$initListener$2$MLVideoCallingFragment(Object obj) {
        hangUpVideoTelephone();
    }

    private void sendBlueToothMsg(int i) {
        String str;
        if (this.currentCallStatus == 2) {
            str = this.inviteInfoEntity.inviteeId;
        } else {
            str = this.inviteInfoEntity.inviterId;
        }
        this.webSocket.sendBluetoothGearMessageByVideoCall(MessageHelper.convertToBlueToothGearByVideoCall(this.videoCallNo, this.userId, str, String.valueOf(i)));
    }

    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if ((baseEvent instanceof UpdateBalanceEvent) != null) {
            ((SLVideoCallingPresenter) this.mPresenter).sendUserOverRequest();
        }
    }

    private void setView(View view) {
        this.mLiveAnimView = (LiveAnimationView) view.findViewById(R.id.live_anim_view);
        this.mRlControllerView = (RelativeLayout) view.findViewById(R.id.rl_control_layout);
        this.mBigWindowView = (FrameLayout) view.findViewById(R.id.root_big);
        this.mSmallWindowView = ((VideoSmallWindowView) view.findViewById(R.id.vs_video_small_window_view)).getContainer();
        this.mBdView = (MLBalanceDeficiencyView) view.findViewById(R.id.bd_view);
        this.swipeAnimationController = new SwipeAnimationController(this.mContext, this.mRlControllerView);
        this.mViewBottom = (MLMLVideoCallBottomView) view.findViewById(R.id.view_bottom);
        this.mViewTop = (MLVideoCallTopView) view.findViewById(R.id.view_top);
        this.mBluetoothSeekBar = (BluetoothVerticalSeekBar) view.findViewById(R.id.bvsb);
        this.ivCloseCall = (ImageView) view.findViewById(R.id.iv_close_call);
        this.ivAvatarCover = (ImageView) view.findViewById(R.id.iv_avatar_cover);
        this.tvWarningTips = (TextView) view.findViewById(R.id.tv_warning_tips);
        initGiftHelp();
    }

    private void hangUpVideoTelephone() {
        SureCancelDialog.newInstance(getString(R.string.fq_ml_hang_up_title), getString(R.string.fq_ml_hang_up_tips), getString(R.string.fq_matisse_button_sure_default), new -$$Lambda$MLVideoCallingFragment$GrQDw94PVzapcBh9RZ2rckfaQUk()).show(getChildFragmentManager());
    }

    public /* synthetic */ void lambda$hangUpVideoTelephone$3$MLVideoCallingFragment(View view) {
        sendEndVideoCallRequest();
    }

    private void clickBluetooth() {
        BluetoothUnlockingDialog.newInstance(new -$$Lambda$MLVideoCallingFragment$P7ZdWlRZKfxtRvXVnubdOWJTV-Y()).show(getChildFragmentManager());
    }

    public /* synthetic */ void lambda$clickBluetooth$4$MLVideoCallingFragment(View view) {
        this.liveGiftHelp.show();
    }

    private void setRTCMediaState() {
        ImageView imageView = (ImageView) this.mViewBottom.findViewById(R.id.iv_close_or_open_camera);
        ImageView imageView2 = (ImageView) this.mViewBottom.findViewById(R.id.iv_close_or_open_audio);
        SPUtils instance = SPUtils.getInstance();
        String str = ConstantUtils.ML_AUDIO_KEY;
        boolean z = instance.getBoolean(str);
        this.mLocalAudioEnabled = z;
        SPUtils instance2 = SPUtils.getInstance();
        String str2 = ConstantUtils.ML_VIDEO_KEY;
        boolean z2 = instance2.getBoolean(str2);
        this.mLocalVideoEnabled = z2;
        RTCController.getInstance().muteLocalAudio(SPUtils.getInstance().getBoolean(str));
        imageView2.setImageResource(!z ? R.drawable.fq_ic_ml_set_voice_default : R.drawable.fq_ic_ml_secret_voice_selected);
        RTCController.getInstance().enableLocalVideo(SPUtils.getInstance().getBoolean(str2));
        imageView.setImageResource(!z2 ? R.drawable.fq_ic_ml_secret_camera_default : R.drawable.fq_ic_ml_secret_camera_selected);
    }

    private void initEngineAndJoinChannel() {
        String str;
        String str2;
        MLInviteInfoEntity mLInviteInfoEntity;
        if (this.currentCallStatus == 1) {
            mLInviteInfoEntity = this.inviteInfoEntity;
            str = mLInviteInfoEntity.inviterAvatar;
            str2 = mLInviteInfoEntity.inviteeAvatar;
        } else {
            mLInviteInfoEntity = this.inviteInfoEntity;
            str = mLInviteInfoEntity.inviteeAvatar;
            str2 = mLInviteInfoEntity.inviterAvatar;
        }
        RTCController.getInstance().startRtc(new Builder().setContext(this.mContext).setRtcAppId(this.appId).setRtcRoomId(this.roomId).setCallBack(this.mRtcCallBack).setLocalViewContainer(this.mSmallWindowView).setRemoteViewContainer(this.mBigWindowView).setSmallCloseView(ViewCreator.createCloseSmallView(this.mContext)).setBigCloseView(ViewCreator.createCloseBigView(this.mContext, str2)).setToken(this.token).setUid(this.uid).setType(4).setAnchorAvatarUrl(str).setUserAvatarUrl(str2).build());
    }

    private void sendEndVideoCallRequest() {
        if (!this.isEndCallRequest.get()) {
            ((SLVideoCallingPresenter) this.mPresenter).sendCallKickRequest(this.videoCallNo, this.callSign);
        }
    }

    private void endVideoCall() {
        this.isEndCallRequest.set(true);
        releaseData();
        EventBus.getDefault().post(new MLCallSocketCallbackEvent());
        if (this.minTimes > 60) {
            MLInviteInfoEntity mLCallAnchorEntity = new MLCallAnchorEntity();
            mLCallAnchorEntity.videoCallNo = this.videoCallNo;
            mLCallAnchorEntity.inviterId = this.videoCallAnchorId;
            LiveEventBus.get().with(MLVideoMainActivity.FRAGMENT_ACTION_KEY_EVALUATE, MLCallAnchorEntity.class).postValue(mLCallAnchorEntity);
            return;
        }
        LiveEventBus.get().with(MLVideoMainActivity.FRAGMENT_ACTION_KEY, String.class).postValue(MLVideoMainActivity.ACTION_FINISH);
    }

    private void initGiftHelp() {
        this.liveGiftHelp = new LiveGiftHelp(this.mContext, getChildFragmentManager(), this.mLiveAnimView, new SimpleOnLiveGiftListener() {
            public void onNeedUpdateGiftList() {
                ((SLVideoCallingPresenter) MLVideoCallingFragment.this.mPresenter).getGiftList();
            }

            public void getUserOver() {
                MLVideoCallingFragment.this.dealUserOver();
            }
        });
        this.liveGiftHelp.setVideoCallMode();
        this.liveGiftHelp.init(true, this.videoCallNo, this.webSocket, getLiveDto(), getAnchorDto(), getMyUserInfoEntity(), new GuardItemEntity());
        dealUserOver();
    }

    public void onDestroyView() {
        super.onDestroyView();
        SwipeAnimationController swipeAnimationController = this.swipeAnimationController;
        if (swipeAnimationController != null) {
            swipeAnimationController.onDestroy();
        }
        releaseData();
    }

    private void releaseData() {
        this.unLockBluetooth = false;
        RTCController.getInstance().onRelease();
        this.mBdView.revokeBalanceStatusView();
        this.mBluetoothSeekBar.resetSeekBar();
        CountDownUtils.stopCountDown(new Disposable[]{this.userTimeCountDisposable});
        socketIntervalDispose();
    }

    private void observeActivityEvent() {
        LiveEventBus.get().with(MLVideoMainActivity.ACTIVITY_ACTION_KEY, String.class).observe(this, new -$$Lambda$MLVideoCallingFragment$gaJVO4j2yMhAnyJ8yJvvoKA0t8g());
    }

    public /* synthetic */ void lambda$observeActivityEvent$5$MLVideoCallingFragment(String str) {
        if (str.hashCode() == -454194907) {
            if (str.equals(MLVideoMainActivity.ACTION_BACK_PRESSED) != null) {
                str = null;
                if (str != null) {
                    hangUpVideoTelephone();
                }
            }
        }
        str = -1;
        if (str != null) {
            hangUpVideoTelephone();
        }
    }

    public void onGiftListSuccess(List<GiftDownloadItemEntity> list) {
        this.isGiftListUpdating = false;
        this.liveGiftHelp.updateGiftList(list);
    }

    public void onGiftListFail() {
        this.isGiftListUpdating = false;
        showToast(R.string.fq_gift_fail);
    }

    public void onEndVideoCallSuccess() {
        endVideoCall();
    }

    public void onEndVideoCallFail() {
        endVideoCall();
    }

    public void onUserOverSuccess(MyAccountEntity myAccountEntity) {
        onBalanceUpdate(myAccountEntity);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBackThreadReceiveMessage(com.slzhibo.library.model.SocketMessageEvent r9) {
        /*
        r8 = this;
        r0 = r9.code;
        r0 = com.slzhibo.library.utils.AppUtils.isSocketEventSuc(r0);
        r1 = 0;
        r2 = -1;
        r3 = 1;
        if (r0 != 0) goto L_0x003c;
    L_0x000b:
        r0 = r9.message;
        r8.showToast(r0);
        r9 = r9.code;
        r0 = r9.hashCode();
        r4 = 1477268995; // 0x580d5603 float:6.2160223E14 double:7.2986786E-315;
        if (r0 == r4) goto L_0x001c;
    L_0x001b:
        goto L_0x0025;
    L_0x001c:
        r0 = "200500";
        r9 = r9.equals(r0);
        if (r9 == 0) goto L_0x0025;
    L_0x0024:
        goto L_0x0026;
    L_0x0025:
        r1 = -1;
    L_0x0026:
        if (r1 == 0) goto L_0x0029;
    L_0x0028:
        goto L_0x003b;
    L_0x0029:
        r9 = r8.isGiftListUpdating;
        if (r9 != 0) goto L_0x0036;
    L_0x002d:
        r8.isGiftListUpdating = r3;
        r9 = r8.mPresenter;
        r9 = (com.slzhibo.library.ui.presenter.SLVideoCallingPresenter) r9;
        r9.getGiftList();
    L_0x0036:
        r9 = r8.liveGiftHelp;
        r9.dismiss();
    L_0x003b:
        return;
    L_0x003c:
        r0 = r9.resultData;
        if (r0 == 0) goto L_0x00f2;
    L_0x0040:
        r4 = r8.mActivity;
        r4 = r4.isFinishing();
        if (r4 == 0) goto L_0x004a;
    L_0x0048:
        goto L_0x00f2;
    L_0x004a:
        r4 = r8.liveGiftHelp;
        if (r4 == 0) goto L_0x0051;
    L_0x004e:
        r4.onBackThreadReceiveMessage(r9);
    L_0x0051:
        r9 = r9.messageType;
        r4 = r9.hashCode();
        r5 = 4;
        r6 = 3;
        r7 = 2;
        switch(r4) {
            case -1727355613: goto L_0x0086;
            case -339185956: goto L_0x007c;
            case -311633820: goto L_0x0072;
            case -311242334: goto L_0x0068;
            case 1571122199: goto L_0x005e;
            default: goto L_0x005d;
        };
    L_0x005d:
        goto L_0x008f;
    L_0x005e:
        r1 = "videoCallBluetoothStatusChange";
        r9 = r9.equals(r1);
        if (r9 == 0) goto L_0x008f;
    L_0x0066:
        r1 = 2;
        goto L_0x0090;
    L_0x0068:
        r1 = "videoCallBluetoothTime";
        r9 = r9.equals(r1);
        if (r9 == 0) goto L_0x008f;
    L_0x0070:
        r1 = 1;
        goto L_0x0090;
    L_0x0072:
        r1 = "videoCallBluetoothGear";
        r9 = r9.equals(r1);
        if (r9 == 0) goto L_0x008f;
    L_0x007a:
        r1 = 3;
        goto L_0x0090;
    L_0x007c:
        r1 = "balance";
        r9 = r9.equals(r1);
        if (r9 == 0) goto L_0x008f;
    L_0x0084:
        r1 = 4;
        goto L_0x0090;
    L_0x0086:
        r4 = "callTimeout";
        r9 = r9.equals(r4);
        if (r9 == 0) goto L_0x008f;
    L_0x008e:
        goto L_0x0090;
    L_0x008f:
        r1 = -1;
    L_0x0090:
        if (r1 == 0) goto L_0x00dd;
    L_0x0092:
        if (r1 == r3) goto L_0x00c4;
    L_0x0094:
        if (r1 == r7) goto L_0x00b9;
    L_0x0096:
        if (r1 == r6) goto L_0x00f2;
    L_0x0098:
        if (r1 == r5) goto L_0x009b;
    L_0x009a:
        goto L_0x00f2;
    L_0x009b:
        r9 = new com.slzhibo.library.model.MyAccountEntity;
        r9.<init>();
        r1 = r0.score;
        r9.score = r1;
        r1 = r0.nobilityGoldFrozenStatus;
        r9.nobilityGoldFrozenStatus = r1;
        r1 = r0.price;
        r9.price = r1;
        r0 = r0.nobilityPrice;
        r9.nobilityPrice = r0;
        r8.onBalanceUpdate(r9);
        r9 = r8.mContext;
        com.slzhibo.library.utils.AppUtils.onBalanceUpdateCallback(r9);
        goto L_0x00f2;
    L_0x00b9:
        r9 = r8.mActivity;
        r1 = new com.slzhibo.library.ui.fragment.ml.MLVideoCallingFragment$11;
        r1.<init>(r0);
        r9.runOnUiThread(r1);
        goto L_0x00f2;
    L_0x00c4:
        r9 = r0.remainTime;
        r9 = android.text.TextUtils.isEmpty(r9);
        if (r9 != 0) goto L_0x00f2;
    L_0x00cc:
        r9 = r8.bluetoothConnectState;
        if (r9 == 0) goto L_0x00f2;
    L_0x00d0:
        r9 = r8.mActivity;
        r1 = new com.slzhibo.library.ui.fragment.ml.MLVideoCallingFragment$10;
        r1.<init>(r0);
        r9.runOnUiThread(r1);
        r8.unLockBluetooth = r3;
        goto L_0x00f2;
    L_0x00dd:
        r9 = r8.videoCallNo;
        r0 = r0.videoCallNo;
        r9 = android.text.TextUtils.equals(r9, r0);
        if (r9 != 0) goto L_0x00e8;
    L_0x00e7:
        return;
    L_0x00e8:
        r9 = r8.mActivity;
        r0 = new com.slzhibo.library.ui.fragment.ml.-$$Lambda$MLVideoCallingFragment$dQIGtnFQgtR2M5v6Yc9XeA-JD0I;
        r0.<init>(r8);
        r9.runOnUiThread(r0);
    L_0x00f2:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.fragment.ml.MLVideoCallingFragment.onBackThreadReceiveMessage(com.slzhibo.library.model.SocketMessageEvent):void");
    }

    public /* synthetic */ void lambda$onBackThreadReceiveMessage$6$MLVideoCallingFragment() {
        showToast(R.string.fq_ml_video_call_cancel_tips_2);
        releaseData();
        LiveEventBus.get().with(MLVideoMainActivity.FRAGMENT_ACTION_KEY, String.class).postValue(MLVideoMainActivity.ACTION_FINISH);
    }

    public void onBackThreadReceiveBigAnimMsg(GiftItemEntity giftItemEntity) {
        this.liveGiftHelp.playBigAnimMsg(giftItemEntity);
    }

    public void onOpen(boolean z) {
        socketIntervalDispose();
    }

    public void onClose() {
        socketIntervalDispose();
    }

    public void reConnecting() {
        EventBus.getDefault().post(new MLCallSocketEvent());
    }

    public void reConnectCountOver() {
        enableSocketIntervalDisposable();
    }

    private void starCountDownTimer(String str, String str2) {
        double floor = Math.floor((double) (Float.parseFloat(str) / Float.parseFloat(this.videoCallUnitPrice))) * 60.0d;
        str = str2.equals("0") == null ? Math.floor((double) (Float.parseFloat(str2) / Float.parseFloat(this.videoCallUnitPrice))) * 4633641066610819072 : 0;
        double d = (double) this.mSeconds;
        Double.isNaN(d);
        str = Double.valueOf((floor + d) + str).longValue();
        CountDownUtils.stopCountDown(new Disposable[]{this.userTimeCountDisposable});
        this.userTimeCountDisposable = CountDownUtils.startCountDown(str, new OnCountDownListener() {
            public void onStart() {
                if (MLVideoCallingFragment.this.mBdView != null) {
                    if (!MLVideoCallingFragment.this.mBdView.isClear()) {
                        MLVideoCallingFragment.this.mBdView.turnOnCountdown(str);
                    } else if (str < 180) {
                        MLVideoCallingFragment.this.mActivity.runOnUiThread(new Runnable() {
                            public void run() {
                                MLVideoCallingFragment.this.mBdView.showBalanceDeficiencyView(str);
                            }
                        });
                    }
                }
            }

            public void onTick(Long l) {
                MLVideoCallingFragment.this.minTimes = MLVideoCallingFragment.this.minTimes + 1;
                MLVideoCallingFragment.this.mSeconds = (int) ((l.longValue() - 1) % 60);
                if (MLVideoCallingFragment.this.mBdView != null && l.longValue() == 180) {
                    MLVideoCallingFragment.this.mBdView.showBalanceDeficiencyView(l.longValue());
                }
            }

            public void onFinish() {
                if (MLVideoCallingFragment.this.mBdView != null) {
                    MLVideoCallingFragment.this.mBdView.revokeBalanceStatusView();
                }
            }
        });
    }

    private AnchorEntity getAnchorDto() {
        BaseUserEntity anchorEntity = new AnchorEntity();
        MLInviteInfoEntity mLInviteInfoEntity = this.inviteInfoEntity;
        if (mLInviteInfoEntity != null) {
            if (this.currentCallStatus == 2) {
                anchorEntity.userId = mLInviteInfoEntity.inviteeId;
                anchorEntity.nickname = mLInviteInfoEntity.inviteeNickname;
            } else {
                anchorEntity.userId = mLInviteInfoEntity.inviterId;
                anchorEntity.nickname = mLInviteInfoEntity.inviterNickname;
            }
        }
        return anchorEntity;
    }

    private UserEntity getMyUserInfoEntity() {
        UserEntity userEntity = new UserEntity();
        userEntity.setUserId(UserInfoManager.getInstance().getUserId());
        return userEntity;
    }

    private LiveItemEntity getLiveDto() {
        LiveItemEntity liveItemEntity = new LiveItemEntity();
        liveItemEntity.liveCount = this.videoCallNo;
        return liveItemEntity;
    }

    private void dealUserOver() {
        if (this.inviteInfoEntity != null) {
            MyAccountEntity myAccountEntity = new MyAccountEntity();
            MLCallAnchorEntity mLCallAnchorEntity = this.inviteInfoEntity;
            myAccountEntity.score = mLCallAnchorEntity.score;
            myAccountEntity.nobilityGoldFrozenStatus = mLCallAnchorEntity.nobilityGoldFrozenStatus;
            myAccountEntity.price = mLCallAnchorEntity.price;
            myAccountEntity.nobilityPrice = mLCallAnchorEntity.nobilityPrice;
            LiveGiftHelp liveGiftHelp = this.liveGiftHelp;
            if (liveGiftHelp != null) {
                liveGiftHelp.updateBalanceScore(myAccountEntity);
            }
        }
    }

    private void socketIntervalDispose() {
        Disposable disposable = this.socketIntervalDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            this.socketIntervalDisposable.dispose();
        }
    }

    private void enableSocketIntervalDisposable() {
        socketIntervalDispose();
        this.socketIntervalDisposable = Observable.interval(0, 5, TimeUnit.SECONDS).observeOn(Schedulers.io()).subscribeOn(Schedulers.io()).subscribe(new Consumer<Long>() {
            public void accept(Long l) throws Exception {
                EventBus.getDefault().post(new MLCallSocketEvent());
            }
        });
    }

    private void onBalanceUpdate(final MyAccountEntity myAccountEntity) {
        if (myAccountEntity != null) {
            this.mActivity.runOnUiThread(new Runnable() {
                public void run() {
                    if (MLVideoCallingFragment.this.liveGiftHelp != null) {
                        MLVideoCallingFragment.this.liveGiftHelp.updateBalanceScore(myAccountEntity);
                    }
                    if (myAccountEntity.isFrozen()) {
                        myAccountEntity.nobilityPrice = "0";
                    }
                    MLVideoCallingFragment mLVideoCallingFragment = MLVideoCallingFragment.this;
                    MyAccountEntity myAccountEntity = myAccountEntity;
                    mLVideoCallingFragment.starCountDownTimer(myAccountEntity.price, myAccountEntity.nobilityPrice);
                }
            });
        }
    }
}
