package com.slzhibo.library.utils.live.help;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.NetworkUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.download.GiftDownLoadManager;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.BackpackItemEntity;
import com.slzhibo.library.model.BaseGiftBackpackEntity;
import com.slzhibo.library.model.ChatEntity;
import com.slzhibo.library.model.GiftBatchItemEntity;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.GiftIndexEntity;
import com.slzhibo.library.model.GiftItemEntity;
import com.slzhibo.library.model.GuardItemEntity;
import com.slzhibo.library.model.LiveItemEntity;
import com.slzhibo.library.model.MyAccountEntity;
import com.slzhibo.library.model.PropConfigEntity;
import com.slzhibo.library.model.SocketMessageEvent;
import com.slzhibo.library.model.SocketMessageEvent.ResultData;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.ui.interfaces.impl.SimpleUserCardCallback;
import com.slzhibo.library.ui.view.custom.LiveAnimationView;
import com.slzhibo.library.ui.view.dialog.GiftBackpackDialog;
import com.slzhibo.library.ui.view.dialog.GiftBackpackDialog.SendClickListener;
import com.slzhibo.library.ui.view.dialog.WeekStarRankingDialog;
import com.slzhibo.library.ui.view.dialog.alert.ComposeDialog;
import com.slzhibo.library.ui.view.dialog.alert.ComposeSuccessDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment;
import com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment.DialogDismissListener;
import com.slzhibo.library.ui.view.gift.GiftAnimModel;
import com.slzhibo.library.ui.view.gift.GiftFrameLayout.BarrageEndAnimationListener;
import com.slzhibo.library.ui.view.widget.pop.util.PopupUtils;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.FileUtils;
import com.slzhibo.library.utils.LogEventUtils;
import com.slzhibo.library.utils.MD5Utils;
import com.slzhibo.library.utils.MainThreadUtils;
import com.slzhibo.library.utils.NetUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.websocket.nvwebsocket.ConnectSocketParams;
import com.slzhibo.library.websocket.nvwebsocket.MessageHelper;
import com.slzhibo.library.websocket.nvwebsocket.WsManager;
import com.slzhibo.library.websocket.nvwebsocket.WsStatus;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LiveGiftHelp implements BarrageEndAnimationListener {
    private AnchorEntity anchorDto;
    private CompositeDisposable compositeDisposable;
    private String curBigAnimSendUserId = "";
    private boolean getUserBalanceFail = false;
    private GiftBackpackDialog giftBottomDialog;
    private GuardItemEntity guardDto;
    private boolean isContinueCombo;
    private boolean isExecuteDismissCallback = true;
    private boolean isGiftListUpdating;
    private boolean isVideoCallType = false;
    private LiveAnimationView liveAnimationView;
    private LiveItemEntity liveDto;
    private String liveId;
    private Context mContext;
    private FragmentManager mFragmentManager;
    private WeekStarRankingDialog mWeekStarRankingDialog;
    private Map<String, GiftIndexEntity> myGiftIndexMap = new HashMap(8);
    private double myNobilityPrice = 0.0d;
    private double myPrice = 0.0d;
    private double myPriceBalance = 0.0d;
    private Map<String, GiftIndexEntity> myPropIndexMap = new HashMap(8);
    private double myScoreBalance = 0.0d;
    private UserEntity myUserInfoEntity;
    private OnLiveGiftManagerInterface onLiveGiftManagerInterface;
    private Map<String, Map<String, GiftIndexEntity>> receiveGiftMap = new HashMap(128);
    private Map<String, Map<String, GiftIndexEntity>> receivePropMap = new HashMap(128);
    private WsManager wsManager;

    public interface OnLiveGiftManagerInterface {
        void addToLeftBottomMsgList(ChatEntity chatEntity);

        void dismissCallback();

        void getUserOver();

        void onNeedUpdateGiftList();

        void sendTrumpet();

        void showReceiveMsgOnChatList(ResultData resultData, String str, int i);

        void showUserCard(UserEntity userEntity);

        void startActivityById(String str);

        void updateAnchorContribution(ResultData resultData);

        void updatePartCount(int i);
    }

    public void onStartAnimation(GiftAnimModel giftAnimModel) {
    }

    public LiveGiftHelp(Context context, FragmentManager fragmentManager, LiveAnimationView liveAnimationView, OnLiveGiftManagerInterface onLiveGiftManagerInterface) {
        this.mContext = context;
        this.mFragmentManager = fragmentManager;
        this.liveAnimationView = liveAnimationView;
        this.onLiveGiftManagerInterface = onLiveGiftManagerInterface;
        initGiftDialog();
    }

    public void onEndAnimation(GiftAnimModel giftAnimModel) {
        if (this.myUserInfoEntity != null && TextUtils.equals(giftAnimModel.getSendUserId(), this.myUserInfoEntity.getUserId())) {
            if (giftAnimModel.isProp) {
                ((GiftIndexEntity) this.myPropIndexMap.get(giftAnimModel.getGiftId())).countDownStartTime = System.currentTimeMillis();
                return;
            }
            ((GiftIndexEntity) this.myGiftIndexMap.get(giftAnimModel.getGiftId())).countDownStartTime = System.currentTimeMillis();
        }
    }

    public boolean init(boolean z, String str, WsManager wsManager, LiveItemEntity liveItemEntity, AnchorEntity anchorEntity, UserEntity userEntity, GuardItemEntity guardItemEntity) {
        this.isVideoCallType = z;
        this.wsManager = wsManager;
        this.liveId = str;
        this.liveDto = liveItemEntity;
        this.anchorDto = anchorEntity;
        this.guardDto = guardItemEntity;
        this.myUserInfoEntity = userEntity;
        return isInit();
    }

    public void updateGiftList(List<GiftDownloadItemEntity> list) {
        if (list != null) {
            GiftBackpackDialog giftBackpackDialog = this.giftBottomDialog;
            if (giftBackpackDialog != null) {
                giftBackpackDialog.updateGiftList(list);
                this.isGiftListUpdating = null;
            }
        }
    }

    public void updateScore(String str) {
        if (this.giftBottomDialog != null) {
            this.myScoreBalance = NumberUtils.string2Double(str);
            this.giftBottomDialog.setUserScore(NumberUtils.string2Double(str));
        }
    }

    public void updateBalance(String str) {
        if (this.giftBottomDialog != null) {
            this.getUserBalanceFail = false;
            this.myPriceBalance = NumberUtils.string2Double(str);
            this.giftBottomDialog.setUserBalance(NumberUtils.string2Double(str));
        }
    }

    public void updateBalance(String str, String str2) {
        if (this.giftBottomDialog != null) {
            this.getUserBalanceFail = false;
            this.myPrice = NumberUtils.string2Double(str);
            this.myNobilityPrice = NumberUtils.string2Double(str2);
        }
    }

    public void updateBalanceScore(MyAccountEntity myAccountEntity) {
        if (!TextUtils.isEmpty(myAccountEntity.getAccountBalance())) {
            updateBalance(myAccountEntity.getAccountBalance());
        }
        if (!(TextUtils.isEmpty(myAccountEntity.getPrice()) || TextUtils.isEmpty(myAccountEntity.getNobilityPrice()))) {
            updateBalance(myAccountEntity.getPrice(), myAccountEntity.getNobilityPrice());
        }
        if (!TextUtils.isEmpty(myAccountEntity.score)) {
            updateScore(myAccountEntity.score);
        }
    }

    public void onUserOverFail() {
        this.getUserBalanceFail = true;
        updateBalanceTips(R.string.fq_userover_loading_fail);
    }

    public void updateBalanceTips(@StringRes int i) {
        GiftBackpackDialog giftBackpackDialog = this.giftBottomDialog;
        if (giftBackpackDialog != null) {
            giftBackpackDialog.setUserBalanceTip(i);
        }
    }

    public void sendGift(GiftDownloadItemEntity giftDownloadItemEntity) {
        if (!isInit()) {
            LogUtils.e(new Object[]{"LiveGiftManager 未初始化..."});
        } else if (giftDownloadItemEntity != null) {
            giftDownloadItemEntity = GiftDownLoadManager.getInstance().formatGiftItemEntity(giftDownloadItemEntity);
            if (!NetUtils.isNetworkAvailable()) {
                showToast(R.string.fq_text_no_network_send_gift);
            } else if (this.wsManager == null) {
                showToast(R.string.fq_text_no_network_send_gift);
            } else if (isSocketClose()) {
                showToast(R.string.fq_text_network_error_send_gift);
            } else if (giftDownloadItemEntity == null) {
                showToast(R.string.fq_please_choose_gift);
            } else if (this.getUserBalanceFail) {
                showToast(R.string.fq_userover_loading_fail);
                this.giftBottomDialog.setUserBalanceTip(R.string.fq_userover_loading);
                this.onLiveGiftManagerInterface.getUserOver();
            } else if (!isSendGift(giftDownloadItemEntity)) {
                dismiss();
                if (giftDownloadItemEntity.isScoreGift() == null) {
                    AppUtils.onRechargeListener(this.mContext);
                    if (this.isVideoCallType != null) {
                        showToast(R.string.fq_ml_balance_not_enough);
                    }
                    if (this.isVideoCallType == null) {
                        LogEventUtils.uploadRechargeClick(SLLiveSDK.getSingleton().getApplication().getString(R.string.fq_gift_recharge_entrance));
                    }
                } else if (AppUtils.isEnableScore() != null) {
                    AppUtils.onScoreListener(this.mContext);
                } else {
                    showToast(R.string.fq_score_not_enough_tips);
                }
            } else if (GiftDownLoadManager.getInstance().checkGiftExist(giftDownloadItemEntity)) {
                Fragment fragment = this.giftBottomDialog;
                if (fragment != null && fragment.isResumed()) {
                    this.giftBottomDialog.showDownCountAndFlyAnim(false);
                }
                String iPAddress = NetworkUtils.getIPAddress(true);
                giftDownloadItemEntity.liveId = this.liveId;
                giftDownloadItemEntity.userId = this.myUserInfoEntity.getUserId();
                giftDownloadItemEntity.anchorId = this.anchorDto.userId;
                if (TextUtils.isEmpty(iPAddress)) {
                    iPAddress = "172.19.24.10";
                }
                giftDownloadItemEntity.clientIp = iPAddress;
                if (!this.isVideoCallType) {
                    giftDownloadItemEntity.avatar = UserInfoManager.getInstance().getAvatar();
                    giftDownloadItemEntity.role = this.myUserInfoEntity.getRole();
                    giftDownloadItemEntity.anchorName = this.anchorDto.nickname;
                    giftDownloadItemEntity.expGrade = this.myUserInfoEntity.getExpGrade();
                    giftDownloadItemEntity.liveCount = this.liveDto.liveCount;
                    giftDownloadItemEntity.guardType = NumberUtils.string2int(this.guardDto.userGuardType);
                }
                if (giftDownloadItemEntity.isScoreGift()) {
                    this.myScoreBalance -= NumberUtils.mul((double) this.giftBottomDialog.getGiftNum(), NumberUtils.string2Double(giftDownloadItemEntity.price));
                    if (this.myScoreBalance < 0.0d) {
                        this.myScoreBalance = 0.0d;
                    }
                    this.giftBottomDialog.setUserScore(this.myScoreBalance);
                } else {
                    this.myPriceBalance -= NumberUtils.mul((double) this.giftBottomDialog.getGiftNum(), NumberUtils.string2Double(giftDownloadItemEntity.price));
                    if (this.myPriceBalance < 0.0d) {
                        this.myPriceBalance = 0.0d;
                    }
                    this.giftBottomDialog.setUserBalance(this.myPriceBalance);
                }
                WsManager wsManager = this.wsManager;
                if (wsManager != null) {
                    if (this.isVideoCallType) {
                        wsManager.sendGiftMessageByVideoCall(MessageHelper.convertToGiftMsgByVideoCall(giftDownloadItemEntity));
                    } else {
                        wsManager.sendGiftMessage(MessageHelper.convertToGiftMsg(giftDownloadItemEntity));
                    }
                }
            } else {
                showToast(R.string.fq_gift_res_update);
                if (this.isGiftListUpdating == null) {
                    this.isGiftListUpdating = true;
                    this.onLiveGiftManagerInterface.onNeedUpdateGiftList();
                }
                dismiss();
            }
        }
    }

    public void updateBackPackCount() {
        GiftBackpackDialog giftBackpackDialog = this.giftBottomDialog;
        if (giftBackpackDialog != null) {
            giftBackpackDialog.updateBackPackCount();
        }
    }

    public void playBigAnimMsg(GiftItemEntity giftItemEntity) {
        this.curBigAnimSendUserId = giftItemEntity.id;
        int i = giftItemEntity.bigAnimType;
        if (i == ConstantUtils.BIG_ANIM_GIFT_TYPE) {
            if (giftItemEntity.isSendSingleGift()) {
                Object[] objArr;
                StringBuilder stringBuilder;
                if (!TextUtils.isEmpty(giftItemEntity.giftDirPath)) {
                    if (FileUtils.isFile(AppUtils.getLocalGiftFilePath(giftItemEntity.giftDirPath))) {
                        objArr = new Object[1];
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("单送时播放本地大动画，giftItemEntity = ");
                        stringBuilder.append(giftItemEntity);
                        objArr[0] = stringBuilder.toString();
                        LogUtils.i(objArr);
                        this.liveAnimationView.loadLocalGiftAnim(giftItemEntity);
                        return;
                    }
                }
                objArr = new Object[1];
                stringBuilder = new StringBuilder();
                stringBuilder.append("单送时播放在线大动画，giftItemEntity = ");
                stringBuilder.append(giftItemEntity);
                objArr[0] = stringBuilder.toString();
                LogUtils.i(objArr);
                this.liveAnimationView.loadOnlineGiftAnim(giftItemEntity);
                return;
            }
            this.liveAnimationView.loadPropAnimation(giftItemEntity.animalUrl);
        } else if (i == ConstantUtils.BIG_ANIM_PROP_TYPE) {
            this.liveAnimationView.loadPropAnimation(giftItemEntity.animalUrl);
        }
    }

    public void show() {
        if (this.giftBottomDialog != null) {
            isInit();
            this.isExecuteDismissCallback = true;
            this.giftBottomDialog.show(this.mFragmentManager);
        }
    }

    public void show(boolean z) {
        GiftBackpackDialog giftBackpackDialog = this.giftBottomDialog;
        if (giftBackpackDialog != null) {
            giftBackpackDialog.initTagSelector(z);
            show();
        }
    }

    public void dismiss() {
        if (this.giftBottomDialog != null) {
            handlerMainPost(new -$$Lambda$LiveGiftHelp$NgxRAqmU51SCzFjyv5z6uj2YTac());
        }
    }

    public /* synthetic */ void lambda$dismiss$0$LiveGiftHelp() {
        dismissDialogFragment(this.giftBottomDialog);
    }

    public void dismissAllDialogFragment() {
        dismissDialogFragment(this.giftBottomDialog);
        dismissDialogFragment(this.mWeekStarRankingDialog);
    }

    public void setPropCountDownStartTime(String str, long j) {
        GiftIndexEntity giftIndexEntity = (GiftIndexEntity) this.myPropIndexMap.get(str);
        if (giftIndexEntity != null) {
            giftIndexEntity.countDownStartTime = j;
        }
    }

    public void setGiftCountDownStartTime(String str, long j) {
        GiftIndexEntity giftIndexEntity = (GiftIndexEntity) this.myGiftIndexMap.get(str);
        if (giftIndexEntity != null) {
            giftIndexEntity.countDownStartTime = j;
        }
    }

    public void onBackThreadReceiveMessage(SocketMessageEvent socketMessageEvent) {
        ResultData resultData = socketMessageEvent.resultData;
        if (resultData != null) {
            socketMessageEvent = socketMessageEvent.messageType;
            int i = -1;
            int hashCode = socketMessageEvent.hashCode();
            if (hashCode != -439892407) {
                if (hashCode == -439615364) {
                    if (socketMessageEvent.equals(ConnectSocketParams.MESSAGE_CALL_PROP_SEND_TYPE) != null) {
                        i = 1;
                    }
                }
            } else if (socketMessageEvent.equals(ConnectSocketParams.MESSAGE_CALL_GIFT_TYPE) != null) {
                i = 0;
            }
            if (i == 0) {
                dealGiftMsgFromSocket(resultData);
            } else if (i == 1) {
                dealPropMsgFormSocket(resultData);
            }
        }
    }

    public void setVideoCallMode() {
        this.giftBottomDialog.setVideoCallMode();
    }

    public void clear() {
        clearCompositeDisposable();
        GiftBackpackDialog giftBackpackDialog = this.giftBottomDialog;
        if (giftBackpackDialog != null) {
            giftBackpackDialog.release();
            this.giftBottomDialog = null;
        }
        Map map = this.myGiftIndexMap;
        if (map != null) {
            map.clear();
        }
        map = this.myPropIndexMap;
        if (map != null) {
            map.clear();
        }
        map = this.receivePropMap;
        if (map != null) {
            map.clear();
        }
        map = this.receiveGiftMap;
        if (map != null) {
            map.clear();
        }
        this.mContext = null;
        this.mFragmentManager = null;
        this.liveId = null;
        this.curBigAnimSendUserId = null;
        this.liveAnimationView = null;
        this.liveDto = null;
        this.anchorDto = null;
        this.myUserInfoEntity = null;
        this.guardDto = null;
        this.wsManager = null;
        this.compositeDisposable = null;
        this.myGiftIndexMap = null;
        this.myPropIndexMap = null;
        this.receiveGiftMap = null;
        this.receivePropMap = null;
        this.mWeekStarRankingDialog = null;
        this.onLiveGiftManagerInterface = null;
    }

    private void dealGiftMsgFromSocket(ResultData resultData) {
        if (!resultData.isQMTaskGift() || NumberUtils.string2int(resultData.giftNum) <= 1) {
            dealWithGiftMessage(resultData);
            return;
        }
        int string2int = NumberUtils.string2int(resultData.giftNum);
        resultData.giftNum = "1";
        for (int i = 0; i < string2int; i++) {
            dealWithGiftMessage(resultData);
        }
    }

    private void dealPropMsgFormSocket(ResultData resultData) {
        if (isInit()) {
            if (resultData.isPriceProps()) {
                this.onLiveGiftManagerInterface.updateAnchorContribution(resultData);
            }
            if (TextUtils.equals(this.myUserInfoEntity.getUserId(), resultData.userId)) {
                dealMyPropMsgFormSocket(resultData);
            } else {
                dealReceivePropMsgFromSocket(resultData);
            }
            return;
        }
        LogUtils.e(new Object[]{"LiveGiftManager 未初始化..."});
    }

    private boolean isInit() {
        return this.wsManager != null;
    }

    private void dismissDialogFragment(BaseRxDialogFragment baseRxDialogFragment) {
        if (baseRxDialogFragment != null && baseRxDialogFragment.isAdded()) {
            baseRxDialogFragment.dismiss();
        }
    }

    private void initGiftDialog() {
        if (this.giftBottomDialog == null) {
            List localDownloadListFilterLuckyGift = GiftDownLoadManager.getInstance().getLocalDownloadListFilterLuckyGift();
            if (localDownloadListFilterLuckyGift == null || localDownloadListFilterLuckyGift.isEmpty()) {
                this.onLiveGiftManagerInterface.onNeedUpdateGiftList();
            }
            this.giftBottomDialog = GiftBackpackDialog.create(false, localDownloadListFilterLuckyGift, new SendClickListener() {
                public void onShowLYControlWindowDialog(GiftDownloadItemEntity giftDownloadItemEntity) {
                }

                public void onShowShakeGiftPlayDescDialog() {
                }

                public void onThermometerBombCallback() {
                }

                public void onSendCallback(boolean z, boolean z2, BaseGiftBackpackEntity baseGiftBackpackEntity) {
                    if (z2) {
                        if (baseGiftBackpackEntity instanceof GiftDownloadItemEntity) {
                            LiveGiftHelp.this.sendGift((GiftDownloadItemEntity) baseGiftBackpackEntity);
                        }
                    } else if (baseGiftBackpackEntity instanceof BackpackItemEntity) {
                        BackpackItemEntity backpackItemEntity = (BackpackItemEntity) baseGiftBackpackEntity;
                        if (backpackItemEntity.isNobilityTrumpetBoolean()) {
                            LiveGiftHelp.this.onLiveGiftManagerInterface.sendTrumpet();
                            LiveGiftHelp.this.dismiss();
                        } else if (!backpackItemEntity.isPropFragmentBoolean()) {
                            LiveGiftHelp.this.sendProp(backpackItemEntity, z);
                        } else if (NumberUtils.string2int(backpackItemEntity.count) < true) {
                            ComposeDialog.newInstance(null, false, null).show(LiveGiftHelp.this.mFragmentManager);
                        } else {
                            z = LiveGiftHelp.this;
                            z.getFragmentConfig(z.liveId);
                        }
                    }
                }

                public void onRechargeCallback(View view) {
                    AppUtils.onRechargeListener(LiveGiftHelp.this.mContext);
                    if (LiveGiftHelp.this.isVideoCallType == null) {
                        LogEventUtils.uploadRechargeClick(PopupUtils.getString(R.string.fq_gift_recharge_entrance, new Object[0]));
                    }
                }

                public void onScoreCallback(View view) {
                    AppUtils.onScoreListener(LiveGiftHelp.this.mContext);
                }

                public void onGoToWeekStarList() {
                    if (!LiveGiftHelp.this.isInit()) {
                        LogUtils.e(new Object[]{"LiveGiftManager 未初始化..."});
                    } else if (!LiveGiftHelp.this.isVideoCallType) {
                        LiveGiftHelp.this.isExecuteDismissCallback = false;
                        LiveGiftHelp liveGiftHelp = LiveGiftHelp.this;
                        liveGiftHelp.mWeekStarRankingDialog = WeekStarRankingDialog.newInstance(liveGiftHelp.anchorDto, new SimpleUserCardCallback() {
                            public void onAnchorItemClickListener(AnchorEntity anchorEntity) {
                                super.onAnchorItemClickListener(anchorEntity);
                                LiveGiftHelp liveGiftHelp = LiveGiftHelp.this;
                                liveGiftHelp.dismissDialogFragment(liveGiftHelp.mWeekStarRankingDialog);
                                LiveGiftHelp.this.onLiveGiftManagerInterface.startActivityById(anchorEntity.liveId);
                            }

                            public void onUserItemClickListener(UserEntity userEntity) {
                                super.onUserItemClickListener(userEntity);
                                if (!TextUtils.isEmpty(userEntity.getUserId())) {
                                    LiveGiftHelp.this.onLiveGiftManagerInterface.showUserCard(userEntity);
                                }
                            }
                        });
                        LiveGiftHelp.this.mWeekStarRankingDialog.show(LiveGiftHelp.this.mFragmentManager);
                        if (LiveGiftHelp.this.mWeekStarRankingDialog != null) {
                            LiveGiftHelp.this.mWeekStarRankingDialog.setOnDismissListener(new -$$Lambda$LiveGiftHelp$1$f2D-iecwGWcKQ2gow9w9Gj9uRJI());
                        }
                    }
                }

                public /* synthetic */ void lambda$onGoToWeekStarList$0$LiveGiftHelp$1(BaseRxDialogFragment baseRxDialogFragment) {
                    if (LiveGiftHelp.this.giftBottomDialog != null && LiveGiftHelp.this.giftBottomDialog.isAdded() == null) {
                        LiveGiftHelp.this.giftBottomDialog.show(LiveGiftHelp.this.mFragmentManager);
                    }
                }

                public void onOpenNobilityCallback() {
                    LiveGiftHelp.this.toNobilityOpenActivity();
                }
            });
            this.giftBottomDialog.setOnDismissListener(new DialogDismissListener() {
                public void onDialogDismiss(BaseRxDialogFragment baseRxDialogFragment) {
                    if (LiveGiftHelp.this.onLiveGiftManagerInterface != null && LiveGiftHelp.this.isExecuteDismissCallback != null) {
                        LiveGiftHelp.this.onLiveGiftManagerInterface.dismissCallback();
                    }
                }
            });
        }
    }

    private void toNobilityOpenActivity() {
        if (isInit()) {
            AppUtils.toNobilityOpenActivity(this.mContext, this.anchorDto);
            return;
        }
        LogUtils.e(new Object[]{"LiveGiftManager 未初始化..."});
    }

    private boolean isSendGift(GiftItemEntity giftItemEntity) {
        boolean z = true;
        double giftNum = (double) (this.giftBottomDialog.getGiftNum() == 0 ? 1 : this.giftBottomDialog.getGiftNum());
        boolean isScoreGift = giftItemEntity.isScoreGift();
        giftNum = NumberUtils.mul(giftNum, NumberUtils.string2Double(giftItemEntity.price));
        if (this.isVideoCallType) {
            if ((giftItemEntity.isScoreGift() != null ? this.myScoreBalance : Math.max(this.myPrice, this.myNobilityPrice)) < giftNum) {
                z = false;
            }
            return z;
        }
        if ((giftItemEntity.isScoreGift() != null ? this.myScoreBalance : this.myPriceBalance) < giftNum) {
            z = false;
        }
        return z;
    }

    private boolean isSocketClose() {
        WsManager wsManager = this.wsManager;
        boolean z = true;
        if (wsManager == null) {
            return true;
        }
        if (wsManager.getSocketStatus() != WsStatus.CONNECT_FAIL) {
            if (this.wsManager.getSocketStatus() != WsStatus.CLOSE) {
                z = false;
            }
        }
        return z;
    }

    private void showToast(int i) {
        ToastUtils.showShort(i);
    }

    private void dealWithGiftMessage(ResultData resultData) {
        if (isInit()) {
            if (!resultData.isScoreGift()) {
                this.onLiveGiftManagerInterface.updateAnchorContribution(resultData);
            }
            UserEntity userEntity = this.myUserInfoEntity;
            if (userEntity == null || !TextUtils.equals(userEntity.getUserId(), resultData.userId)) {
                playReceiveAnimOnMainThread(resultData);
            } else {
                playMySelfAnimOnMainThread(resultData);
            }
            return;
        }
        LogUtils.e(new Object[]{"LiveGiftManager 未初始化..."});
    }

    private void playReceiveAnimOnMainThread(ResultData resultData) {
        long currentTimeMillis = System.currentTimeMillis();
        BaseGiftBackpackEntity giftItemEntity = GiftDownLoadManager.getInstance().getGiftItemEntity(resultData.markId);
        if (giftItemEntity == null) {
            showToast(R.string.fq_gift_res_update);
            if (this.isGiftListUpdating == null) {
                this.isGiftListUpdating = true;
                this.onLiveGiftManagerInterface.onNeedUpdateGiftList();
            }
            dismiss();
            return;
        }
        giftItemEntity.onlineDefaultUrl = giftItemEntity.animalUrl;
        Object obj = null;
        int equals = TextUtils.equals(resultData.giftNum, "1") ^ 1;
        if (equals != 0) {
            GiftBatchItemEntity giftBatchByNum = giftItemEntity.getGiftBatchByNum(resultData.giftNum);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(resultData.userId);
            stringBuilder.append(resultData.markId);
            stringBuilder.append(resultData.giftNum);
            giftItemEntity.markId = MD5Utils.getMd5(stringBuilder.toString());
            if (giftBatchByNum != null) {
                giftItemEntity.animalUrl = giftBatchByNum.animalUrl;
                giftItemEntity.active_time = giftBatchByNum.active_time;
                giftItemEntity.duration = giftBatchByNum.duration;
                if (!TextUtils.isEmpty(giftItemEntity.animalUrl)) {
                    obj = 1;
                }
            }
        }
        Map map;
        GiftIndexEntity giftIndexEntity;
        if (this.receiveGiftMap.containsKey(resultData.userId)) {
            map = (Map) this.receiveGiftMap.get(resultData.userId);
            giftIndexEntity = (GiftIndexEntity) map.get(giftItemEntity.markId);
            if (giftIndexEntity == null) {
                giftIndexEntity = new GiftIndexEntity();
                giftIndexEntity.createTime = currentTimeMillis;
                giftIndexEntity.sendIndex = 1;
                map.put(giftItemEntity.markId, giftIndexEntity);
            } else {
                if (currentTimeMillis - giftIndexEntity.createTime < ((long) NumberUtils.formatMillisecond(giftItemEntity.active_time + giftItemEntity.duration))) {
                    giftIndexEntity.sendIndex++;
                } else {
                    giftIndexEntity.sendIndex = 1;
                }
                giftIndexEntity.createTime = currentTimeMillis;
            }
            giftItemEntity.sendIndex = giftIndexEntity.sendIndex;
        } else {
            map = new HashMap(8);
            giftIndexEntity = new GiftIndexEntity();
            giftIndexEntity.createTime = currentTimeMillis;
            giftIndexEntity.sendIndex = 1;
            map.put(giftItemEntity.markId, giftIndexEntity);
            this.receiveGiftMap.put(resultData.userId, map);
            giftItemEntity.sendIndex = giftIndexEntity.sendIndex;
        }
        giftItemEntity.sendUserName = resultData.userName;
        giftItemEntity.userId = resultData.userId;
        giftItemEntity.avatar = resultData.avatar;
        giftItemEntity.role = resultData.role;
        giftItemEntity.userRole = resultData.userRole;
        giftItemEntity.expGrade = AppUtils.formatExpGrade(resultData.expGrade);
        giftItemEntity.sex = resultData.sex;
        giftItemEntity.nobilityType = resultData.nobilityType;
        giftItemEntity.guardType = NumberUtils.string2int(resultData.guardType);
        giftItemEntity.openId = resultData.openId;
        giftItemEntity.appId = resultData.appId;
        giftItemEntity.giftNum = resultData.giftNum;
        if (equals != 0) {
            if (obj != null) {
                setWsManagerPlayReceiveAnim(giftItemEntity);
            }
            if (giftItemEntity.sendIndex == 0) {
                giftItemEntity.sendIndex = 1;
            }
        } else if (giftItemEntity.isBigAnim()) {
            setWsManagerPlayReceiveAnim(giftItemEntity);
            if (giftItemEntity.sendIndex == 0) {
                giftItemEntity.sendIndex = 1;
            }
        }
        if (NumberUtils.string2int(resultData.giftNum) > 1) {
            showReceiveMsgOnChatList(resultData, AppUtils.appendBatchGiftString(giftItemEntity), 1);
        } else if (giftItemEntity.isBigAnim()) {
            showReceiveMsgOnChatList(resultData, AppUtils.appendGiftStringWithIndex(giftItemEntity), 1);
        } else {
            int i = giftItemEntity.sendIndex;
            if (i == 1) {
                showReceiveMsgOnChatList(resultData, AppUtils.appendGiftStringNoIndex(giftItemEntity), 1);
            } else if (i != 0 && i % 10 == 0) {
                showReceiveMsgOnChatList(resultData, AppUtils.appendGiftStringWithIndex(giftItemEntity), 1);
            }
        }
        playReceiveAnimGift(giftItemEntity);
        wsManagerNotifyAnim();
    }

    private void playMySelfAnimOnMainThread(ResultData resultData) {
        if (isInit()) {
            BaseGiftBackpackEntity giftItemEntity = GiftDownLoadManager.getInstance().getGiftItemEntity(resultData.markId);
            if (giftItemEntity == null) {
                showToast(R.string.fq_gift_res_update);
                if (this.isGiftListUpdating == null) {
                    this.isGiftListUpdating = true;
                    this.onLiveGiftManagerInterface.onNeedUpdateGiftList();
                }
                dismiss();
                return;
            }
            Object obj;
            GiftIndexEntity giftIndexEntity;
            int equals = TextUtils.equals(resultData.giftNum, "1") ^ 1;
            giftItemEntity.onlineDefaultUrl = giftItemEntity.animalUrl;
            if (equals != 0) {
                GiftBatchItemEntity giftBatchByNum = giftItemEntity.getGiftBatchByNum(resultData.giftNum);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(resultData.userId);
                stringBuilder.append(resultData.markId);
                stringBuilder.append(resultData.giftNum);
                giftItemEntity.markId = MD5Utils.getMd5(stringBuilder.toString());
                if (giftBatchByNum != null) {
                    giftItemEntity.animalUrl = giftBatchByNum.animalUrl;
                    giftItemEntity.active_time = giftBatchByNum.active_time;
                    giftItemEntity.duration = giftBatchByNum.duration;
                    if (!TextUtils.isEmpty(giftItemEntity.animalUrl)) {
                        obj = 1;
                        giftIndexEntity = (GiftIndexEntity) this.myGiftIndexMap.get(giftItemEntity.markId);
                        if (giftIndexEntity == null) {
                            giftIndexEntity = new GiftIndexEntity();
                            giftIndexEntity.sendIndex++;
                            this.isContinueCombo = false;
                            this.myGiftIndexMap.put(giftItemEntity.markId, giftIndexEntity);
                        } else if (giftIndexEntity.countDownStartTime == 0) {
                            giftIndexEntity.sendIndex++;
                            this.isContinueCombo = false;
                        } else if (System.currentTimeMillis() - giftIndexEntity.countDownStartTime <= ((long) NumberUtils.formatMillisecond(giftItemEntity.active_time))) {
                            giftIndexEntity.sendIndex = 1;
                            giftIndexEntity.countDownStartTime = 0;
                            this.isContinueCombo = false;
                        } else {
                            giftIndexEntity.sendIndex++;
                            this.isContinueCombo = true;
                            giftIndexEntity.countDownStartTime = 0;
                        }
                        giftItemEntity.sendUserName = resultData.userName;
                        giftItemEntity.userId = resultData.userId;
                        giftItemEntity.sendIndex = giftIndexEntity.sendIndex;
                        giftItemEntity.avatar = resultData.avatar;
                        giftItemEntity.role = resultData.role;
                        giftItemEntity.userRole = resultData.userRole;
                        giftItemEntity.sex = resultData.sex;
                        giftItemEntity.expGrade = AppUtils.formatExpGrade(resultData.expGrade);
                        giftItemEntity.guardType = NumberUtils.string2int(resultData.guardType);
                        giftItemEntity.nobilityType = resultData.nobilityType;
                        giftItemEntity.weekStar = resultData.isWeekStar;
                        giftItemEntity.openId = resultData.openId;
                        giftItemEntity.appId = resultData.appId;
                        giftItemEntity.giftNum = resultData.giftNum;
                        giftItemEntity.marks = resultData.markUrls;
                        if (equals == 0) {
                            if (obj != null) {
                                wsManagerPlayLocalAnim(giftItemEntity);
                            }
                        } else if (giftItemEntity.isBigAnim()) {
                            wsManagerPlayLocalAnim(giftItemEntity);
                        }
                        playMySelfAnimGift(giftItemEntity);
                        showSelfGiftMsgOnChatList(giftItemEntity);
                        if (!this.isVideoCallType) {
                            LogEventUtils.uploadSendGift(this.anchorDto, giftItemEntity, resultData.giftNum, this.liveId, this.myUserInfoEntity.expGrade);
                        }
                        return;
                    }
                }
            }
            obj = null;
            giftIndexEntity = (GiftIndexEntity) this.myGiftIndexMap.get(giftItemEntity.markId);
            if (giftIndexEntity == null) {
                giftIndexEntity = new GiftIndexEntity();
                giftIndexEntity.sendIndex++;
                this.isContinueCombo = false;
                this.myGiftIndexMap.put(giftItemEntity.markId, giftIndexEntity);
            } else if (giftIndexEntity.countDownStartTime == 0) {
                giftIndexEntity.sendIndex++;
                this.isContinueCombo = false;
            } else if (System.currentTimeMillis() - giftIndexEntity.countDownStartTime <= ((long) NumberUtils.formatMillisecond(giftItemEntity.active_time))) {
                giftIndexEntity.sendIndex++;
                this.isContinueCombo = true;
                giftIndexEntity.countDownStartTime = 0;
            } else {
                giftIndexEntity.sendIndex = 1;
                giftIndexEntity.countDownStartTime = 0;
                this.isContinueCombo = false;
            }
            giftItemEntity.sendUserName = resultData.userName;
            giftItemEntity.userId = resultData.userId;
            giftItemEntity.sendIndex = giftIndexEntity.sendIndex;
            giftItemEntity.avatar = resultData.avatar;
            giftItemEntity.role = resultData.role;
            giftItemEntity.userRole = resultData.userRole;
            giftItemEntity.sex = resultData.sex;
            giftItemEntity.expGrade = AppUtils.formatExpGrade(resultData.expGrade);
            giftItemEntity.guardType = NumberUtils.string2int(resultData.guardType);
            giftItemEntity.nobilityType = resultData.nobilityType;
            giftItemEntity.weekStar = resultData.isWeekStar;
            giftItemEntity.openId = resultData.openId;
            giftItemEntity.appId = resultData.appId;
            giftItemEntity.giftNum = resultData.giftNum;
            giftItemEntity.marks = resultData.markUrls;
            if (equals == 0) {
                if (giftItemEntity.isBigAnim()) {
                    wsManagerPlayLocalAnim(giftItemEntity);
                }
            } else if (obj != null) {
                wsManagerPlayLocalAnim(giftItemEntity);
            }
            playMySelfAnimGift(giftItemEntity);
            showSelfGiftMsgOnChatList(giftItemEntity);
            if (this.isVideoCallType) {
                LogEventUtils.uploadSendGift(this.anchorDto, giftItemEntity, resultData.giftNum, this.liveId, this.myUserInfoEntity.expGrade);
            }
            return;
        }
        LogUtils.e(new Object[]{"LiveGiftManager 未初始化..."});
    }

    private void showReceiveMsgOnChatList(ResultData resultData, String str, int i) {
        if (isInit()) {
            this.onLiveGiftManagerInterface.showReceiveMsgOnChatList(resultData, str, i);
            return;
        }
        LogUtils.e(new Object[]{"LiveGiftManager 未初始化..."});
    }

    private void showSelfGiftMsgOnChatList(GiftItemEntity giftItemEntity) {
        ChatEntity chatEntity = new ChatEntity();
        chatEntity.setMsgSendName(UserInfoManager.getInstance().getUserNickname());
        chatEntity.setUid(this.myUserInfoEntity.getUserId());
        chatEntity.setMsgType(1);
        chatEntity.setGiftName(giftItemEntity.name);
        chatEntity.setUserAvatar(giftItemEntity.avatar);
        chatEntity.setRole(giftItemEntity.role);
        chatEntity.setUserRole(giftItemEntity.userRole);
        chatEntity.setExpGrade(AppUtils.formatExpGrade(giftItemEntity.expGrade));
        chatEntity.setGuardType(giftItemEntity.guardType);
        chatEntity.setSex(giftItemEntity.sex);
        chatEntity.setNobilityType(giftItemEntity.nobilityType);
        chatEntity.setWeekStar(giftItemEntity.weekStar);
        chatEntity.setGiftNum(giftItemEntity.giftNum);
        chatEntity.setOpenId(giftItemEntity.openId);
        chatEntity.setAppId(giftItemEntity.appId);
        chatEntity.setMarkUrls(giftItemEntity.marks);
        if (!giftItemEntity.isSendSingleGift()) {
            chatEntity.setMsgText(AppUtils.appendBatchGiftString(giftItemEntity));
        } else if (giftItemEntity.isBigAnim()) {
            chatEntity.setMsgText(AppUtils.appendGiftStringWithIndex(giftItemEntity));
        } else {
            int i = giftItemEntity.sendIndex;
            if (i == 1) {
                chatEntity.setMsgText(AppUtils.appendGiftStringNoIndex(giftItemEntity));
            } else if (i != 0 && i % 10 == 0) {
                chatEntity.setMsgText(AppUtils.appendGiftStringWithIndex(giftItemEntity));
            } else {
                return;
            }
        }
        this.onLiveGiftManagerInterface.addToLeftBottomMsgList(chatEntity);
    }

    private void playMySelfAnimGift(GiftItemEntity giftItemEntity) {
        if (!isInit()) {
            LogUtils.e(new Object[]{"LiveGiftManager 未初始化..."});
        } else if (giftItemEntity != null) {
            GiftAnimModel giftAnimModel = new GiftAnimModel();
            giftAnimModel.setGiftId(giftItemEntity.markId).setProp(giftItemEntity.isPropBigAnimType()).setOnLineUrl(giftItemEntity.animalUrl).setOnlineDefaultUrl(giftItemEntity.onlineDefaultUrl).setEffectType(String.valueOf(giftItemEntity.effect_type)).setGiftName(giftItemEntity.name).setGiftCount(1).setGiftPic(giftItemEntity.imgurl).setGiftPrice(giftItemEntity.price).setSendGiftTime(Long.valueOf(System.currentTimeMillis())).setCurrentStart(true).setGiftDirPath(giftItemEntity.giftDirPath).setGiftShowTime(NumberUtils.formatMillisecond(giftItemEntity.duration)).setSendIndex(giftItemEntity.sendIndex).setAnimationListener(this).setGiftNum(giftItemEntity.giftNum).setSendUserId(this.myUserInfoEntity.getUserId()).setSendUserName(UserInfoManager.getInstance().getUserNickname()).setSendUserExpGrade(giftItemEntity.expGrade).setSendUserGuardType(giftItemEntity.guardType).setSendUserNobilityType(giftItemEntity.nobilityType).setSendUserRole(giftItemEntity.userRole).setSendRole(giftItemEntity.role).setSendUserSex(giftItemEntity.sex).setAppId(giftItemEntity.appId).setOpenId(giftItemEntity.openId).setSendUserAvatar(giftItemEntity.avatar);
            if (this.isContinueCombo) {
                giftAnimModel.setJumpCombo(giftItemEntity.sendIndex);
            } else {
                giftAnimModel.setJumpCombo(0);
            }
            handlerMainPost(new -$$Lambda$LiveGiftHelp$aXc4ncwqkcvAcbTOckdZ_JsPlEs(this, giftAnimModel, giftItemEntity));
        }
    }

    public /* synthetic */ void lambda$playMySelfAnimGift$1$LiveGiftHelp(GiftAnimModel giftAnimModel, GiftItemEntity giftItemEntity) {
        this.liveAnimationView.loadGift(giftAnimModel, giftItemEntity);
    }

    private void cancelBigAnim() {
        if (this.liveAnimationView.isGiftAnimating() && !TextUtils.equals(this.myUserInfoEntity.getUserId(), this.curBigAnimSendUserId)) {
            this.liveAnimationView.stopGiftAnimating();
        }
    }

    public void wsManagerNotifyBigAnim() {
        this.liveAnimationView.setGiftAnimViewVisibility(4);
        this.curBigAnimSendUserId = "";
        WsManager wsManager = this.wsManager;
        if (wsManager != null) {
            wsManager.notifyBigAnim();
        }
    }

    private void playReceiveAnimGift(GiftItemEntity giftItemEntity) {
        if (giftItemEntity != null) {
            GiftAnimModel giftAnimModel = new GiftAnimModel();
            giftAnimModel.setGiftId(giftItemEntity.markId).setProp(giftItemEntity.isPropBigAnimType()).setOnLineUrl(giftItemEntity.animalUrl).setOnlineDefaultUrl(giftItemEntity.onlineDefaultUrl).setEffectType(String.valueOf(giftItemEntity.effect_type)).setGiftName(giftItemEntity.name).setGiftCount(1).setGiftPic(giftItemEntity.imgurl).setGiftPrice(giftItemEntity.price).setSendGiftTime(Long.valueOf(System.currentTimeMillis())).setCurrentStart(true).setGiftDirPath(giftItemEntity.giftDirPath).setGiftShowTime(NumberUtils.formatMillisecond(giftItemEntity.duration)).setSendIndex(giftItemEntity.sendIndex).setAnimationListener(this).setGiftNum(giftItemEntity.giftNum).setSendUserId(giftItemEntity.userId).setSendUserName(giftItemEntity.sendUserName).setSendUserExpGrade(giftItemEntity.expGrade).setSendUserGuardType(giftItemEntity.guardType).setSendUserNobilityType(giftItemEntity.nobilityType).setSendUserRole(giftItemEntity.userRole).setSendRole(giftItemEntity.role).setSendUserSex(giftItemEntity.sex).setAppId(giftItemEntity.appId).setOpenId(giftItemEntity.openId).setSendUserAvatar(giftItemEntity.avatar);
            giftAnimModel.setJumpCombo(giftItemEntity.sendIndex);
            handlerMainPost(new -$$Lambda$LiveGiftHelp$FCxrOJ9rH-64c7LPDzbpxfFD7FQ(this, giftAnimModel, giftItemEntity));
        }
    }

    public /* synthetic */ void lambda$playReceiveAnimGift$2$LiveGiftHelp(GiftAnimModel giftAnimModel, GiftItemEntity giftItemEntity) {
        this.liveAnimationView.loadReceiveGift(giftAnimModel, giftItemEntity);
    }

    private void wsManagerNotifyAnim() {
        WsManager wsManager = this.wsManager;
        if (wsManager != null) {
            wsManager.notifyAnim();
        }
    }

    private void sendProp(BackpackItemEntity backpackItemEntity, boolean z) {
        if (isInit()) {
            if (NetUtils.isNetworkAvailable()) {
                if (!isSocketClose()) {
                    if (backpackItemEntity == null) {
                        showToast(R.string.fq_please_choose_prop);
                        return;
                    }
                    Fragment fragment = this.giftBottomDialog;
                    if (fragment != null && fragment.isResumed()) {
                        this.giftBottomDialog.showDownCountAndFlyAnim(z);
                    }
                    z = this.wsManager;
                    if (z) {
                        if (this.isVideoCallType) {
                            z = this.liveId;
                            String userId = this.myUserInfoEntity.getUserId();
                            String str = this.anchorDto.userId;
                            backpackItemEntity = backpackItemEntity.id;
                            String iPAddress = NetworkUtils.getIPAddress(true);
                            if (TextUtils.isEmpty(iPAddress)) {
                                iPAddress = "172.19.24.10";
                            }
                            this.wsManager.sendPropSendMessageByVideoCall(MessageHelper.convertToPropSendByVideoCall(z, userId, str, backpackItemEntity, iPAddress));
                        } else {
                            z.sendPropSendMessage(MessageHelper.convertToPropSend("1", backpackItemEntity.id, this.liveDto.liveCount));
                        }
                    }
                    return;
                }
            }
            showToast(R.string.fq_text_no_network_send_prop);
            return;
        }
        LogUtils.e(new Object[]{"LiveGiftManager 未初始化..."});
    }

    private void dealMyPropMsgFormSocket(ResultData resultData) {
        if (isInit()) {
            BaseGiftBackpackEntity giftItemEntity = new GiftItemEntity();
            giftItemEntity.bigAnimType = ConstantUtils.BIG_ANIM_PROP_TYPE;
            giftItemEntity.duration = NumberUtils.string2int(resultData.duration);
            giftItemEntity.activeTime = NumberUtils.string2int(resultData.activeTime);
            GiftIndexEntity giftIndexEntity = (GiftIndexEntity) this.myPropIndexMap.get(resultData.propId);
            if (giftIndexEntity == null) {
                giftIndexEntity = new GiftIndexEntity();
                giftIndexEntity.sendIndex++;
                this.isContinueCombo = false;
                this.myPropIndexMap.put(resultData.propId, giftIndexEntity);
            } else if (giftIndexEntity.countDownStartTime == 0) {
                giftIndexEntity.sendIndex++;
                this.isContinueCombo = false;
            } else if (System.currentTimeMillis() - giftIndexEntity.countDownStartTime > ((long) NumberUtils.formatMillisecond(giftItemEntity.activeTime))) {
                giftIndexEntity.sendIndex = 1;
                giftIndexEntity.countDownStartTime = 0;
                this.isContinueCombo = false;
            } else {
                giftIndexEntity.sendIndex++;
                this.isContinueCombo = true;
                giftIndexEntity.countDownStartTime = 0;
            }
            giftItemEntity.sendUserName = resultData.userName;
            giftItemEntity.userId = resultData.userId;
            giftItemEntity.avatar = resultData.avatar;
            giftItemEntity.role = resultData.role;
            giftItemEntity.userRole = resultData.userRole;
            giftItemEntity.sex = resultData.sex;
            giftItemEntity.weekStar = resultData.isWeekStar;
            giftItemEntity.expGrade = AppUtils.formatExpGrade(resultData.expGrade);
            giftItemEntity.guardType = NumberUtils.string2int(resultData.guardType);
            giftItemEntity.nobilityType = resultData.nobilityType;
            giftItemEntity.appId = resultData.appId;
            giftItemEntity.openId = resultData.openId;
            giftItemEntity.animalUrl = resultData.animalUrl;
            giftItemEntity.markId = resultData.propId;
            giftItemEntity.name = resultData.propName;
            giftItemEntity.sendIndex = giftIndexEntity.sendIndex;
            giftItemEntity.effect_type = NumberUtils.string2int(resultData.animalType);
            giftItemEntity.animalType = giftItemEntity.effect_type;
            giftItemEntity.imgurl = resultData.coverUrl;
            giftItemEntity.giftNum = "1";
            giftItemEntity.marks = resultData.markUrls;
            if (giftItemEntity.isBigProp()) {
                wsManagerPlayLocalAnim(giftItemEntity);
            }
            playMySelfAnimGift(giftItemEntity);
            showSelfGiftMsgOnChatList(giftItemEntity);
            if (!this.isVideoCallType) {
                LogEventUtils.uploadSendProp(this.anchorDto, giftItemEntity, resultData.giftNum, this.liveId, this.myUserInfoEntity.expGrade);
            }
            return;
        }
        LogUtils.e(new Object[]{"LiveGiftManager 未初始化..."});
    }

    private void dealReceivePropMsgFromSocket(ResultData resultData) {
        long currentTimeMillis = System.currentTimeMillis();
        BaseGiftBackpackEntity giftItemEntity = new GiftItemEntity();
        giftItemEntity.bigAnimType = ConstantUtils.BIG_ANIM_PROP_TYPE;
        giftItemEntity.animalUrl = resultData.animalUrl;
        giftItemEntity.duration = NumberUtils.string2int(resultData.duration);
        giftItemEntity.activeTime = NumberUtils.string2int(resultData.activeTime);
        Map map;
        GiftIndexEntity giftIndexEntity;
        if (this.receivePropMap.containsKey(resultData.userId)) {
            map = (Map) this.receivePropMap.get(resultData.userId);
            giftIndexEntity = (GiftIndexEntity) map.get(resultData.propId);
            if (giftIndexEntity == null) {
                giftIndexEntity = new GiftIndexEntity();
                giftIndexEntity.createTime = currentTimeMillis;
                giftIndexEntity.sendIndex = 1;
                map.put(resultData.propId, giftIndexEntity);
            } else {
                if (currentTimeMillis - giftIndexEntity.createTime < ((long) NumberUtils.formatMillisecond(giftItemEntity.activeTime + giftItemEntity.duration))) {
                    giftIndexEntity.sendIndex++;
                } else {
                    giftIndexEntity.sendIndex = 1;
                }
                giftIndexEntity.createTime = currentTimeMillis;
            }
            giftItemEntity.sendIndex = giftIndexEntity.sendIndex;
        } else {
            map = new HashMap(8);
            giftIndexEntity = new GiftIndexEntity();
            giftIndexEntity.createTime = currentTimeMillis;
            giftIndexEntity.sendIndex = 1;
            map.put(resultData.propId, giftIndexEntity);
            this.receivePropMap.put(resultData.userId, map);
            giftItemEntity.sendIndex = giftIndexEntity.sendIndex;
        }
        giftItemEntity.sendUserName = resultData.userName;
        giftItemEntity.userId = resultData.userId;
        giftItemEntity.role = resultData.role;
        giftItemEntity.userRole = resultData.userRole;
        giftItemEntity.sex = resultData.sex;
        giftItemEntity.guardType = NumberUtils.string2int(resultData.guardType);
        giftItemEntity.nobilityType = resultData.nobilityType;
        giftItemEntity.expGrade = AppUtils.formatExpGrade(resultData.expGrade);
        giftItemEntity.avatar = resultData.avatar;
        giftItemEntity.effect_type = NumberUtils.string2int(resultData.animalType);
        giftItemEntity.animalType = giftItemEntity.effect_type;
        giftItemEntity.imgurl = resultData.coverUrl;
        String str = resultData.propName;
        giftItemEntity.name = str;
        String str2 = resultData.propId;
        giftItemEntity.markId = str2;
        resultData.giftName = str;
        resultData.markId = str2;
        giftItemEntity.giftNum = "1";
        giftItemEntity.marks = resultData.markUrls;
        playReceiveAnimGift(giftItemEntity);
        if (giftItemEntity.isBigProp()) {
            setWsManagerPlayReceiveAnim(giftItemEntity);
            showReceiveMsgOnChatList(resultData, AppUtils.appendGiftStringWithIndex(giftItemEntity), 1);
        } else {
            int i = giftItemEntity.sendIndex;
            if (i == 1) {
                showReceiveMsgOnChatList(resultData, AppUtils.appendGiftStringNoIndex(giftItemEntity), 1);
            } else if (i != 0 && i % 10 == 0) {
                showReceiveMsgOnChatList(resultData, AppUtils.appendGiftStringWithIndex(giftItemEntity), 1);
            }
        }
        wsManagerNotifyAnim();
    }

    private void getFragmentConfig(String str) {
        ApiRetrofit.getInstance().getApiService().getPropFragmentConfigService(new RequestParams().getLiveId(str)).map(new ServerResultFunction<PropConfigEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<PropConfigEntity>(this.mContext) {
            public void onError(Throwable th) {
            }

            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                LiveGiftHelp.this.compositeDisposableAdd(disposable);
            }

            public void accept(PropConfigEntity propConfigEntity) {
                LiveGiftHelp.this.showComposeDialog(propConfigEntity);
            }
        });
    }

    private void showComposeDialog(PropConfigEntity propConfigEntity) {
        ComposeDialog.newInstance(propConfigEntity, true, new -$$Lambda$LiveGiftHelp$oZEOhkh78Hd91hkx-fm5uEhG_gg()).show(this.mFragmentManager);
    }

    public /* synthetic */ void lambda$showComposeDialog$3$LiveGiftHelp(PropConfigEntity propConfigEntity) {
        getUsePropService(propConfigEntity, this.liveId);
    }

    private void getUsePropService(final PropConfigEntity propConfigEntity, String str) {
        ApiRetrofit.getInstance().getApiService().getUsePropService(new RequestParams().getLiveId(str)).map(new ServerResultFunction<Object>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Object>(this.mContext) {
            public void onError(Throwable th) {
            }

            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                LiveGiftHelp.this.compositeDisposableAdd(disposable);
            }

            public void accept(Object obj) {
                LiveGiftHelp.this.onUseFragmentSuccess(propConfigEntity);
            }
        });
    }

    private void onUseFragmentSuccess(PropConfigEntity propConfigEntity) {
        propConfigEntity = ComposeSuccessDialog.newInstance(propConfigEntity.propUrl);
        propConfigEntity.show(this.mFragmentManager);
        propConfigEntity.setOnDismissListener(new -$$Lambda$LiveGiftHelp$dAQw7FtS_FwF4yhjkCx8j3YMuQw());
    }

    public /* synthetic */ void lambda$onUseFragmentSuccess$4$LiveGiftHelp(BaseRxDialogFragment baseRxDialogFragment) {
        updateBackPackCount();
    }

    private void handlerMainPost(Runnable runnable) {
        MainThreadUtils.getInstance().executeOnMainThread(new -$$Lambda$LiveGiftHelp$0kaHzyMaxm0YAf6smtxPVBj2R3w(runnable));
    }

    private void compositeDisposableAdd(Disposable disposable) {
        if (this.compositeDisposable == null) {
            this.compositeDisposable = new CompositeDisposable();
        }
        this.compositeDisposable.add(disposable);
    }

    private void clearCompositeDisposable() {
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
    }

    private void wsManagerPlayLocalAnim(GiftItemEntity giftItemEntity) {
        handlerMainPost(new -$$Lambda$LiveGiftHelp$QorCtzPyulV5bdSmqN5gxJWloh0());
        WsManager wsManager = this.wsManager;
        if (wsManager != null) {
            wsManager.addLocalAnim(giftItemEntity);
        }
    }

    public /* synthetic */ void lambda$wsManagerPlayLocalAnim$6$LiveGiftHelp() {
        cancelBigAnim();
    }

    private void setWsManagerPlayReceiveAnim(GiftItemEntity giftItemEntity) {
        WsManager wsManager = this.wsManager;
        if (wsManager != null) {
            wsManager.addReceiveBigAnim(giftItemEntity);
        }
    }
}
