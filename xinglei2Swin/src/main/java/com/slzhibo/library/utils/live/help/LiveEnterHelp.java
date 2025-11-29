package com.slzhibo.library.utils.live.help;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.StringRes;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.StringUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.model.ChatEntity;
import com.slzhibo.library.model.SocketMessageEvent;
import com.slzhibo.library.model.SocketMessageEvent.ResultData;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.ui.view.custom.LiveAnimationView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.websocket.nvwebsocket.ConnectSocketParams;
import com.zzz.ipfssdk.CodeState;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

public class LiveEnterHelp {
    private static final long DURATION_GET_MESSAGE = 1000;
    private AtomicBoolean canShowEnterMsg = new AtomicBoolean(true);
    private AtomicBoolean canShowGuardEnterMsg = new AtomicBoolean(true);
    private AtomicBoolean carFullAnimFinish = new AtomicBoolean(true);
    private ConcurrentLinkedQueue<ResultData> enterMsgQueue = new ConcurrentLinkedQueue();
    private ConcurrentLinkedQueue<ResultData> guardEnterMsgQueue = new ConcurrentLinkedQueue();
    private LiveAnimationView liveAnimationView;
    private Context mContext;
    private UserEntity myUserInfoEntity;
    private OnLiveEnterHelpCallback onLiveEnterHelpCallback;

    public interface OnLiveEnterHelpCallback {
        void addMsgToLiveChatMsgView(ChatEntity chatEntity);

        void handlerMainPost(Runnable runnable);

        void sendWorkHandlerEmptyMessage(int i);

        void sendWorkHandlerEmptyMessage(int i, long j);

        void setConnectingChatService(boolean z);

        void setUserGradeInfo(String str, String str2);

        void updateMyNobilityType(int i);

        void updateMyWeekStar(String str);

        void updateUserList(ResultData resultData);
    }

    public LiveEnterHelp(Context context, LiveAnimationView liveAnimationView, OnLiveEnterHelpCallback onLiveEnterHelpCallback) {
        this.onLiveEnterHelpCallback = onLiveEnterHelpCallback;
        this.liveAnimationView = liveAnimationView;
        this.mContext = context;
    }

    public boolean init(UserEntity userEntity) {
        this.myUserInfoEntity = userEntity;
        return isInit();
    }

    private boolean isInit() {
        return this.myUserInfoEntity != null;
    }

    private void dealGuardEnterMsg() {
        if (this.onLiveEnterHelpCallback != null) {
            if (this.canShowGuardEnterMsg.get() && this.carFullAnimFinish.get()) {
                ResultData resultData = (ResultData) this.guardEnterMsgQueue.poll();
                if (resultData != null) {
                    this.canShowGuardEnterMsg.set(false);
                    this.onLiveEnterHelpCallback.handlerMainPost(new -$$Lambda$LiveEnterHelp$9fifY4Blp_ZsrwepkTxMvAvWG2U(this, resultData, AppUtils.formatExpGrade(resultData.expGrade)));
                }
            }
            ConcurrentLinkedQueue concurrentLinkedQueue = this.guardEnterMsgQueue;
            if (!(concurrentLinkedQueue == null || concurrentLinkedQueue.isEmpty())) {
                this.onLiveEnterHelpCallback.sendWorkHandlerEmptyMessage(10003);
            }
        }
    }

    public /* synthetic */ void lambda$dealGuardEnterMsg$0$LiveEnterHelp(ResultData resultData, String str) {
        if (resultData.isEnterGuardType() && AppUtils.hasCar(resultData.carId)) {
            if (TextUtils.equals(this.myUserInfoEntity.getUserId(), resultData.userId)) {
                this.liveAnimationView.loadLiveEnterAnimation(resultData.guardType, GlideUtils.getGuardSVGADynamicEntity(this.mContext, resultData.avatar, resultData.userName, str, resultData.guardType));
                this.liveAnimationView.loadCarJoinAnimation(resultData, false);
                this.carFullAnimFinish.set(false);
                return;
            }
            this.liveAnimationView.loadLiveEnterAnimation(resultData.guardType, GlideUtils.getGuardSVGADynamicEntity(this.mContext, resultData.avatar, resultData.userName, str, resultData.guardType));
            if (resultData.isOnPlayCarAnim() != null) {
                this.carFullAnimFinish.set(false);
                this.liveAnimationView.loadCarJoinAnimation(resultData, false);
            }
        } else if (resultData.isEnterGuardType()) {
            this.liveAnimationView.loadLiveEnterAnimation(resultData.guardType, GlideUtils.getGuardSVGADynamicEntity(this.mContext, resultData.avatar, resultData.userName, str, resultData.guardType));
        } else if (TextUtils.equals(this.myUserInfoEntity.getUserId(), resultData.userId) != null) {
            this.carFullAnimFinish.set(false);
            this.liveAnimationView.loadCarJoinAnimation(resultData, true);
        } else if (resultData.isOnPlayCarAnim() != null) {
            this.carFullAnimFinish.set(false);
            this.liveAnimationView.loadCarJoinAnimation(resultData, true);
        } else {
            this.canShowGuardEnterMsg.set(true);
        }
    }

    private void dealEnterMsgFromSocket(ResultData resultData) {
        Class cls = LiveEnterHelp.class;
        if (isInit()) {
            OnLiveEnterHelpCallback onLiveEnterHelpCallback = this.onLiveEnterHelpCallback;
            if (onLiveEnterHelpCallback != null) {
                onLiveEnterHelpCallback.setConnectingChatService(false);
            }
            if (resultData.isEnterHideBoolean()) {
                if (TextUtils.equals(resultData.userId, this.myUserInfoEntity.getUserId())) {
                    showToast(R.string.fq_hide_enter_live);
                    resultData = resultData.nobilityType;
                    UserInfoManager.getInstance().setNobilityType(resultData);
                    OnLiveEnterHelpCallback onLiveEnterHelpCallback2 = this.onLiveEnterHelpCallback;
                    if (onLiveEnterHelpCallback2 != null) {
                        onLiveEnterHelpCallback2.updateMyNobilityType(resultData);
                    }
                }
                return;
            }
            synchronized (cls) {
                if (this.enterMsgQueue == null) {
                    this.enterMsgQueue = new ConcurrentLinkedQueue();
                }
                if (this.enterMsgQueue.size() == CodeState.IPFSSDKCodeTimeout) {
                    this.enterMsgQueue.poll();
                }
                this.enterMsgQueue.offer(resultData);
                if (this.onLiveEnterHelpCallback != null) {
                    this.onLiveEnterHelpCallback.sendWorkHandlerEmptyMessage(10002);
                }
            }
            if (resultData.isEnterGuardType() || AppUtils.hasCar(resultData.carId)) {
                synchronized (cls) {
                    if (this.guardEnterMsgQueue == null) {
                        this.guardEnterMsgQueue = new ConcurrentLinkedQueue();
                    }
                    if (this.guardEnterMsgQueue.size() == CodeState.IPFSSDKCodeTimeout) {
                        this.guardEnterMsgQueue.poll();
                    }
                    this.guardEnterMsgQueue.offer(resultData);
                    if (this.onLiveEnterHelpCallback != null) {
                        this.onLiveEnterHelpCallback.sendWorkHandlerEmptyMessage(10003);
                    }
                }
            }
            if (resultData.isHighNobility() && (TextUtils.equals(this.myUserInfoEntity.getUserId(), resultData.userId) || resultData.isPlayNobilityEnterAnim())) {
                this.liveAnimationView.loadNobilityEnterAnimation(resultData);
            }
            return;
        }
        LogUtils.e(new Object[]{"LiveEnterHelp 未初始化..."});
    }

    public void showToast(@StringRes int i) {
        ToastUtils.showShort(StringUtils.getString(i));
    }

    public void onBackThreadReceiveMessage(SocketMessageEvent socketMessageEvent) {
        ResultData resultData = socketMessageEvent.resultData;
        if (resultData != null) {
            socketMessageEvent = socketMessageEvent.messageType;
            Object obj = -1;
            if (socketMessageEvent.hashCode() == 96667762) {
                if (socketMessageEvent.equals(ConnectSocketParams.MESSAGE_ENTER_TYPE) != null) {
                    obj = null;
                }
            }
            if (obj == null) {
                dealEnterMsgFromSocket(resultData);
            }
        }
    }

    public void dealWorkCallBackMsg(int i) {
        if (i == 10002) {
            dealEnterMsg();
        } else if (i == 10003) {
            dealGuardEnterMsg();
        }
    }

    private void dealEnterMsg() {
        if (this.onLiveEnterHelpCallback == null && this.canShowEnterMsg.get()) {
            ResultData resultData = (ResultData) this.enterMsgQueue.poll();
            if (resultData != null) {
                this.canShowEnterMsg.set(false);
                if (TextUtils.equals(this.myUserInfoEntity.getUserId(), resultData.userId)) {
                    int i = resultData.nobilityType;
                    UserInfoManager.getInstance().setNobilityType(i);
                    this.onLiveEnterHelpCallback.updateMyNobilityType(i);
                    this.onLiveEnterHelpCallback.updateMyWeekStar(resultData.isWeekStar);
                } else if (AppUtils.isNobilityUser(resultData.nobilityType) && !resultData.isPlayNobilityEnterAnim()) {
                    this.canShowEnterMsg.set(true);
                    ConcurrentLinkedQueue concurrentLinkedQueue = this.enterMsgQueue;
                    if (!(concurrentLinkedQueue == null || concurrentLinkedQueue.isEmpty())) {
                        sendWorkHandlerEmptyMessageDelayed(10002, 1000);
                    }
                    return;
                }
                Object formatExpGrade = AppUtils.formatExpGrade(resultData.expGrade);
                if (!TextUtils.isEmpty(formatExpGrade)) {
                    this.onLiveEnterHelpCallback.handlerMainPost(new -$$Lambda$LiveEnterHelp$54iDizjiZhqe0ID9TfR0AJygG4o(this, resultData, formatExpGrade));
                }
            }
        }
    }

    public /* synthetic */ void lambda$dealEnterMsg$1$LiveEnterHelp(ResultData resultData, String str) {
        if (TextUtils.isEmpty(resultData.userId)) {
            if (!AppUtils.isChatEnterMsg(resultData.role, resultData.guardType, resultData.carId, resultData.nobilityType)) {
                this.onLiveEnterHelpCallback.setUserGradeInfo(str, resultData.userName);
                this.canShowEnterMsg.set(true);
                resultData = this.enterMsgQueue;
                if (resultData != null && resultData.isEmpty() == null) {
                    sendWorkHandlerEmptyMessageDelayed(10002, 1000);
                    return;
                }
            }
        }
        this.onLiveEnterHelpCallback.updateUserList(resultData);
        ChatEntity chatEntity = new ChatEntity();
        chatEntity.setMsgType(0);
        chatEntity.setMsgSendName(resultData.userName);
        chatEntity.setExpGrade(str);
        chatEntity.setRole(resultData.role);
        chatEntity.setUserRole(resultData.userRole);
        chatEntity.setGuardType(NumberUtils.string2int(resultData.guardType));
        chatEntity.setMsgText(StringUtils.getString(R.string.fq_live_join_notify_nobility));
        chatEntity.setUserAvatar(resultData.avatar);
        chatEntity.setUid(resultData.userId);
        chatEntity.setSex(resultData.sex);
        chatEntity.setCarIcon(resultData.carIcon);
        chatEntity.setNobilityType(resultData.nobilityType);
        chatEntity.setWeekStar(resultData.isWeekStar);
        chatEntity.setOpenId(resultData.openId);
        chatEntity.setAppId(resultData.appId);
        chatEntity.setMarkUrls(resultData.markUrls);
        this.onLiveEnterHelpCallback.addMsgToLiveChatMsgView(chatEntity);
        this.canShowEnterMsg.set(true);
        resultData = this.enterMsgQueue;
        if (resultData != null) {
        }
    }

    private void sendWorkHandlerEmptyMessageDelayed(int i, long j) {
        OnLiveEnterHelpCallback onLiveEnterHelpCallback = this.onLiveEnterHelpCallback;
        if (onLiveEnterHelpCallback != null) {
            onLiveEnterHelpCallback.sendWorkHandlerEmptyMessage(i, j);
        }
    }

    public void updateCanShowGuardEnterMsg(boolean z) {
        this.canShowGuardEnterMsg.set(z);
    }

    public void updateCarFullAnimFinish(boolean z) {
        this.carFullAnimFinish.set(z);
    }

    public void clear() {
        ConcurrentLinkedQueue concurrentLinkedQueue = this.enterMsgQueue;
        if (concurrentLinkedQueue != null) {
            concurrentLinkedQueue.clear();
        }
        concurrentLinkedQueue = this.guardEnterMsgQueue;
        if (concurrentLinkedQueue != null) {
            concurrentLinkedQueue.clear();
        }
        AtomicBoolean atomicBoolean = this.canShowEnterMsg;
        if (atomicBoolean != null) {
            atomicBoolean.set(true);
        }
        atomicBoolean = this.canShowGuardEnterMsg;
        if (atomicBoolean != null) {
            atomicBoolean.set(true);
        }
        atomicBoolean = this.carFullAnimFinish;
        if (atomicBoolean != null) {
            atomicBoolean.set(true);
        }
        this.onLiveEnterHelpCallback = null;
        this.myUserInfoEntity = null;
        this.mContext = null;
        this.liveAnimationView = null;
    }
}
