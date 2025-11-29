package com.slzhibo.library.ui.fragment.ml;

import android.content.IntentFilter;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.media.MediaPlayer.OnPreparedListener;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.download.ResHotLoadManager;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.GiftItemEntity;
import com.slzhibo.library.model.MLCallAnchorEntity;
import com.slzhibo.library.model.MLIMEntity;
import com.slzhibo.library.model.MLInviteInfoEntity;
import com.slzhibo.library.model.MLPlayEntity;
import com.slzhibo.library.model.MLRTCEntity;
import com.slzhibo.library.model.SocketMessageEvent;
import com.slzhibo.library.service.AudioManagerReceiver;
import com.slzhibo.library.service.AudioManagerReceiver.OnSystemAudioRingModeListener;
import com.slzhibo.library.ui.activity.ml.MLVideoMainActivity;
import com.slzhibo.library.ui.presenter.SLVideoCallInOutPresenter;
import com.slzhibo.library.ui.view.custom.MLVideoCallTopView;
import com.slzhibo.library.ui.view.iview.ISLVideoCallInOutView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.LiveEventBus;
import com.slzhibo.library.utils.LogManager;
import com.slzhibo.library.utils.MediaManager;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.RxViewUtils;
import com.slzhibo.library.utils.live.PlayManager;
import com.slzhibo.library.utils.permission.PermissionX;
import com.slzhibo.library.utils.permission.callback.RequestCallback;
import com.slzhibo.library.websocket.WSFactory;
import com.slzhibo.library.websocket.WSFactory.Options;
import com.slzhibo.library.websocket.interfaces.BackgroundSocketCallBack;
import com.slzhibo.library.websocket.interfaces.OnWebSocketStatusListener;
import com.slzhibo.library.websocket.nvwebsocket.ConnectSocketParams;
import com.slzhibo.library.websocket.nvwebsocket.WsManager;
import com.yanzhenjie.permission.Permission;
import java.util.List;

public class MLVideoCallInOutFragment extends BaseFragment<SLVideoCallInOutPresenter> implements ISLVideoCallInOutView, BackgroundSocketCallBack, OnWebSocketStatusListener {
    private boolean audioIsOpen;
    private AudioManagerReceiver audioManagerReceiver;
    private String callSign;
    private int currentCallStatus = 2;
    private MLCallAnchorEntity inviteInfoEntity;
    private String inviteeId;
    private String inviterId;
    private boolean isClickConnect = false;
    private boolean isClickHangUp = false;
    private AppCompatImageView ivAvatarCover;
    private AppCompatImageView ivConnect;
    private AppCompatImageView ivHangUp;
    private View ll_connect_bg;
    private MLVideoCallTopView mViewTop;
    private MediaPlayer mediaManagerPlayer;
    private PlayManager playManager;
    private RelativeLayout rlCallRateBg;
    private RelativeLayout rootView;
    private TextView tvCallRate;
    private String videoCallNo;
    private String videoCallUnitPrice;
    private String videoId = "";
    private WsManager webSocket;

    static /* synthetic */ void lambda$initMediaAudio$3(MediaPlayer mediaPlayer) {
    }

    public void onBackThreadReceiveBigAnimMsg(GiftItemEntity giftItemEntity) {
    }

    public void onVideoUrlFail() {
    }

    public static MLVideoCallInOutFragment newInstance(int i, MLCallAnchorEntity mLCallAnchorEntity) {
        Bundle bundle = new Bundle();
        Fragment mLVideoCallInOutFragment = new MLVideoCallInOutFragment();
        bundle.putInt(ConstantUtils.RESULT_FLAG, i);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, mLCallAnchorEntity);
        mLVideoCallInOutFragment.setArguments(bundle);
        return mLVideoCallInOutFragment;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.inviteInfoEntity = (MLCallAnchorEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        this.currentCallStatus = bundle.getInt(ConstantUtils.RESULT_FLAG);
        bundle = this.inviteInfoEntity;
        String str = "";
        this.inviterId = bundle == null ? str : bundle.inviterId;
        bundle = this.inviteInfoEntity;
        this.inviteeId = bundle == null ? str : bundle.inviteeId;
        bundle = this.inviteInfoEntity;
        this.callSign = bundle == null ? str : bundle.callSign;
        bundle = this.inviteInfoEntity;
        this.videoCallNo = bundle == null ? str : bundle.videoCallNo;
        bundle = this.inviteInfoEntity;
        this.videoId = bundle == null ? str : bundle.videoId;
        bundle = this.inviteInfoEntity;
        if (bundle != null) {
            str = bundle.videoCallUnitPrice;
        }
        this.videoCallUnitPrice = str;
    }

    protected SLVideoCallInOutPresenter createPresenter() {
        return new SLVideoCallInOutPresenter(this.mContext, this);
    }

    public int getLayoutId() {
        return R.layout.fq_ml_activity_s_l_video_call_out;
    }

    public void initView(View view, @Nullable Bundle bundle) {
        this.rootView = (RelativeLayout) view.findViewById(R.id.cl_root);
        this.ll_connect_bg = view.findViewById(R.id.ll_connect_bg);
        this.ivConnect = (AppCompatImageView) view.findViewById(R.id.iv_connect);
        this.ivHangUp = (AppCompatImageView) view.findViewById(R.id.iv_hang_up);
        this.mViewTop = (MLVideoCallTopView) view.findViewById(R.id.view_top);
        this.ivAvatarCover = (AppCompatImageView) view.findViewById(R.id.iv_avatar_cover);
        this.tvCallRate = (TextView) view.findViewById(R.id.tv_call_rate);
        this.rlCallRateBg = (RelativeLayout) view.findViewById(R.id.rl_call_rate_bg);
        this.currentCallStatus = getArguments().getInt(ConstantUtils.RESULT_FLAG);
        initAudioMangerReceiver();
        initMediaAudio();
        initData();
    }

    public void initListener(View view) {
        super.initListener(view);
        RxViewUtils.getInstance().throttleFirst(this.ivHangUp, 500, new -$$Lambda$MLVideoCallInOutFragment$YxDMmeR5ZEId_lVvdJmPKo0goKA());
        RxViewUtils.getInstance().throttleFirst(this.ivConnect, 500, new -$$Lambda$MLVideoCallInOutFragment$AWN_U7yMLmCHFQADHJejm0mAXvc());
        this.audioManagerReceiver.setSystemAudioRingModeListener(new OnSystemAudioRingModeListener() {
            public void onSystemAudioNormalListener() {
                if (MLVideoCallInOutFragment.this.mediaManagerPlayer != null) {
                    MLVideoCallInOutFragment.this.mediaManagerPlayer.start();
                }
            }

            public void onSystemAudioSilentlListener() {
                if (MLVideoCallInOutFragment.this.mediaManagerPlayer != null && MLVideoCallInOutFragment.this.mediaManagerPlayer.isPlaying()) {
                    MLVideoCallInOutFragment.this.mediaManagerPlayer.pause();
                }
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$MLVideoCallInOutFragment(Object obj) {
        this.isClickHangUp = true;
        if (isCallInStatus() != null) {
            ((SLVideoCallInOutPresenter) this.mPresenter).dealCall(this.videoCallNo, this.inviterId, this.inviteeId, false, this.callSign);
        } else {
            ((SLVideoCallInOutPresenter) this.mPresenter).callKick(this.videoCallNo, this.callSign, false);
        }
        showHangUpMedia();
    }

    public /* synthetic */ void lambda$initListener$1$MLVideoCallInOutFragment(Object obj) {
        checkPermission(new ResultCallBack<Boolean>() {
            public void onSuccess(Boolean bool) {
                MLVideoCallInOutFragment.this.ivConnect.setEnabled(false);
                MLVideoCallInOutFragment.this.isClickConnect = true;
                if (MLVideoCallInOutFragment.this.isBalanceEnough() == null) {
                    ((SLVideoCallInOutPresenter) MLVideoCallInOutFragment.this.mPresenter).callKick(MLVideoCallInOutFragment.this.videoCallNo, MLVideoCallInOutFragment.this.callSign, true);
                } else {
                    ((SLVideoCallInOutPresenter) MLVideoCallInOutFragment.this.mPresenter).dealCall(MLVideoCallInOutFragment.this.videoCallNo, MLVideoCallInOutFragment.this.inviterId, MLVideoCallInOutFragment.this.inviteeId, true, MLVideoCallInOutFragment.this.callSign);
                }
            }

            public void onError(int i, String str) {
                ((SLVideoCallInOutPresenter) MLVideoCallInOutFragment.this.mPresenter).dealCall(MLVideoCallInOutFragment.this.videoCallNo, MLVideoCallInOutFragment.this.inviterId, MLVideoCallInOutFragment.this.inviteeId, false, MLVideoCallInOutFragment.this.callSign);
            }
        });
    }

    private void initAudioMangerReceiver() {
        this.audioManagerReceiver = new AudioManagerReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.media.RINGER_MODE_CHANGED");
        this.mActivity.registerReceiver(this.audioManagerReceiver, intentFilter);
        this.audioIsOpen = ((AudioManager) this.mActivity.getSystemService("audio")).getRingerMode() == 2;
    }

    private void initMediaAudio() {
        if (this.mediaManagerPlayer != null) {
            MediaManager.getInstance().closeMedia(this.mediaManagerPlayer);
            this.mediaManagerPlayer = null;
        }
        this.mediaManagerPlayer = MediaManager.getInstance().createMediaByAsset(this.mContext, ResHotLoadManager.AUDIO_RES);
        MediaManager.getInstance().prepareMedia(this.mediaManagerPlayer, new OnPreparedListener() {
            public void onPrepared(MediaPlayer mediaPlayer) {
                MediaManager.getInstance().play(mediaPlayer);
                if (!MLVideoCallInOutFragment.this.audioIsOpen) {
                    MediaManager.getInstance().pause(mediaPlayer);
                }
            }
        }, -$$Lambda$MLVideoCallInOutFragment$DQdjmpq84pzda6p0opJctiuHw3I.INSTANCE, -$$Lambda$MLVideoCallInOutFragment$R5XIHLLjBBxJnw_COcl3pd5OBRg.INSTANCE);
    }

    private void initData() {
        MLInviteInfoEntity mLInviteInfoEntity = this.inviteInfoEntity;
        String str = "";
        this.videoId = mLInviteInfoEntity == null ? str : mLInviteInfoEntity.videoId;
        mLInviteInfoEntity = this.inviteInfoEntity;
        if (mLInviteInfoEntity != null) {
            str = mLInviteInfoEntity.inviterAvatar;
        }
        GlideUtils.loadImage(this.mContext, this.ivAvatarCover, str, R.drawable.fq_ic_placeholder_corners);
        initCallStatusView();
        ((SLVideoCallInOutPresenter) this.mPresenter).sendVideoUrlRequest(this.videoId);
        getSocketAddress(false);
    }

    public void checkPermission(final ResultCallBack<Boolean> resultCallBack) {
        PermissionX.init((FragmentActivity) this.mContext).permissions(new String[]{Permission.RECORD_AUDIO, Permission.CAMERA}).request(new RequestCallback() {
            public void onResult(boolean z, List<String> list, List<String> list2) {
                list = resultCallBack;
                if (list == null) {
                    return;
                }
                if (z) {
                    list.onSuccess(Boolean.valueOf(true));
                } else {
                    list.onError(false, "");
                }
            }
        });
    }

    private boolean isCallInStatus() {
        return this.currentCallStatus == 1;
    }

    private void initCallStatusView() {
        if (isCallInStatus()) {
            this.ll_connect_bg.setVisibility(0);
            this.rlCallRateBg.setVisibility(0);
            this.tvCallRate.setText(getContext().getString(R.string.fq_ml_call_rate, new Object[]{AppUtils.formatDisplayPrice(this.videoCallUnitPrice, false)}));
        } else {
            this.ll_connect_bg.setVisibility(8);
            this.rlCallRateBg.setVisibility(4);
        }
        this.mViewTop.initData(this.inviteInfoEntity, this.currentCallStatus);
    }

    private void getSocketAddress(boolean z) {
        MLInviteInfoEntity mLInviteInfoEntity = this.inviteInfoEntity;
        String str = "";
        String str2 = mLInviteInfoEntity == null ? str : mLInviteInfoEntity.inviterAvatar;
        mLInviteInfoEntity = this.inviteInfoEntity;
        String str3 = mLInviteInfoEntity == null ? str : mLInviteInfoEntity.inviterNickname;
        if (isCallInStatus()) {
            ((SLVideoCallInOutPresenter) this.mPresenter).getMLBeInviterAddress(z, this.videoCallNo, this.inviterId, this.inviteeId, str2, str3, this.callSign);
            return;
        }
        mLInviteInfoEntity = this.inviteInfoEntity;
        str2 = mLInviteInfoEntity == null ? str : mLInviteInfoEntity.inviteeAvatar;
        mLInviteInfoEntity = this.inviteInfoEntity;
        if (mLInviteInfoEntity != null) {
            str = mLInviteInfoEntity.inviteeNickname;
        }
        ((SLVideoCallInOutPresenter) this.mPresenter).getMLInviterAddress(z, this.videoCallNo, this.inviterId, this.inviteeId, str2, str, this.callSign);
    }

    public void onDestroyView() {
        AudioManagerReceiver audioManagerReceiver = this.audioManagerReceiver;
        if (audioManagerReceiver != null) {
            audioManagerReceiver.closeListener();
            this.mActivity.unregisterReceiver(this.audioManagerReceiver);
        }
        PlayManager playManager = this.playManager;
        if (playManager != null) {
            playManager.onDestroyPlay();
            this.playManager = null;
        }
        WSFactory.destroyWebSocket(this.webSocket);
        MediaManager.getInstance().closeMedia(this.mediaManagerPlayer);
        super.onDestroyView();
    }

    public void dealCallDone(boolean z, MLRTCEntity mLRTCEntity) {
        if (z) {
            LiveEventBus.get().with(MLVideoMainActivity.FRAGMENT_RTC_KEY, MLRTCEntity.class).postValue(mLRTCEntity);
            return;
        }
        cancelVideoCall();
    }

    public void dealCallFail(int i) {
        cancelVideoCall(getString(R.string.fq_ml_video_action_fail_tips));
    }

    public void onVideoUrlSuccess(List<MLPlayEntity> list) {
        if (list == null) {
            return;
        }
        if (!list.isEmpty()) {
            this.ivAvatarCover.setVisibility(4);
            this.playManager = new PlayManager(this.mContext);
            this.playManager.playVideoCallOut(this.rootView, ((MLPlayEntity) list.get(0)).addr);
        }
    }

    public void onInviterAddressSuccess(boolean z, MLIMEntity mLIMEntity) {
        initSocket(z, mLIMEntity);
    }

    public void onBeInviterAddressSuccess(boolean z, MLIMEntity mLIMEntity) {
        initSocket(z, mLIMEntity);
    }

    public void onInviterAddressFail() {
        finishFragment();
    }

    public void onBeInviterAddressFail() {
        finishFragment();
    }

    public void callOutSuccess(boolean z) {
        if (z) {
            sendBalanceEvent();
        } else {
            cancelVideoCall();
        }
    }

    public void callOutFail(boolean z) {
        if (z) {
            sendBalanceEvent();
        } else {
            cancelVideoCall();
        }
    }

    private void initSocket(boolean z, MLIMEntity mLIMEntity) {
        mLIMEntity = AppUtils.formatMLVideoCallSocketUrl(mLIMEntity.address, mLIMEntity.k);
        if (z) {
            WSFactory.reconnectWithNewAddress(this.webSocket, mLIMEntity);
        } else {
            bindSocket(mLIMEntity);
        }
    }

    private void bindSocket(String str) {
        Options options = new Options();
        options.callBack = this;
        options.listener = this;
        options.url = str;
        options.heartTime = 30000;
        this.webSocket = WSFactory.createInstanceWebSocket(options, ConstantUtils.SOCKET_CONN_TYPE_ML_WS);
    }

    public void onBackThreadReceiveMessage(SocketMessageEvent socketMessageEvent) {
        if (AppUtils.isSocketEventSuc(socketMessageEvent.code)) {
            if (socketMessageEvent.resultData != null) {
                if (getActivity() != null) {
                    String str = socketMessageEvent.messageType;
                    int i = -1;
                    int hashCode = str.hashCode();
                    if (hashCode != -1981624901) {
                        if (hashCode != -1072153030) {
                            if (hashCode == 420055190) {
                                if (str.equals(ConnectSocketParams.MESSAGE_CALL_RTC_TOKEN)) {
                                    i = 2;
                                }
                            }
                        } else if (str.equals(ConnectSocketParams.MESSAGE_CALL_CLOSE)) {
                            i = 0;
                        }
                    } else if (str.equals(ConnectSocketParams.MESSAGE_REFUSE_CALL)) {
                        i = 1;
                    }
                    if (i == 0 || i == 1) {
                        if (this.isClickHangUp != null) {
                            cancelVideoCall();
                        } else {
                            showHangUpMedia();
                            if (this.isClickConnect == null || isCallInStatus() == null || isBalanceEnough() != null) {
                                cancelVideoCall(getString(R.string.fq_ml_video_call_cancel_tips_2));
                            } else {
                                sendBalanceEvent();
                                return;
                            }
                        }
                    } else if (i == 2) {
                        MLRTCEntity mLRTCEntity = new MLRTCEntity();
                        mLRTCEntity.setRtcAppId(socketMessageEvent.resultData.rtcAppId);
                        mLRTCEntity.setRtcRoomId(socketMessageEvent.resultData.rtcRoomId);
                        mLRTCEntity.setRtcToken(socketMessageEvent.resultData.rtcToken);
                        mLRTCEntity.setRtcUid(socketMessageEvent.resultData.rtcUid);
                        mLRTCEntity.setUserId(socketMessageEvent.resultData.userId);
                        LiveEventBus.get().with(MLVideoMainActivity.FRAGMENT_RTC_KEY, MLRTCEntity.class).postValue(mLRTCEntity);
                    }
                }
            }
            return;
        }
        showToast(socketMessageEvent.message);
    }

    public void onOpen(boolean z) {
        LogManager.t("MLVideoCallInOutFragment onOpen");
    }

    public void onClose() {
        LogManager.t("MLVideoCallInOutFragment onClose");
    }

    public void onError(boolean z, String str) {
        z = new StringBuilder();
        z.append("MLVideoCallInOutFragment onError:");
        z.append(str);
        LogManager.t(z.toString());
    }

    public void reConnecting() {
        getSocketAddress(true);
    }

    public void reConnectCountOver() {
        WSFactory.executeReconnect(this.webSocket);
    }

    private void cancelVideoCall() {
        cancelVideoCall(getString(R.string.fq_ml_video_call_cancel_tips));
    }

    private void cancelVideoCall(String str) {
        showToast(str);
        finishFragment();
    }

    private void finishFragment() {
        this.mActivity.finish();
    }

    private boolean isBalanceEnough() {
        MLCallAnchorEntity mLCallAnchorEntity = this.inviteInfoEntity;
        boolean z = false;
        if (mLCallAnchorEntity == null) {
            return false;
        }
        long string2long = NumberUtils.string2long(mLCallAnchorEntity.getAccountBalance());
        if (string2long <= 0) {
            return false;
        }
        if (string2long >= new Double(NumberUtils.mul(NumberUtils.string2Double(this.videoCallUnitPrice), 5.0d)).longValue()) {
            z = true;
        }
        return z;
    }

    private void sendBalanceEvent() {
        LiveEventBus.get().with(ConstantUtils.LIVE_EVENT_BASE_KEY, String.class).postValue(ConstantUtils.LIVE_EVENT_VALUE_BALANCE);
        finishFragment();
    }

    private void showHangUpMedia() {
        MediaManager.getInstance().switchAudioByAsset(this.mContext, this.mediaManagerPlayer, ResHotLoadManager.AUDIO_OUT_RES);
    }
}
