package com.tomatolive.library.ui.activity.live;

import android.animation.Animator;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.Nullable;
import android.support.annotation.StringRes;
import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ImageUtils;
import com.blankj.utilcode.util.NetworkUtils;
import com.blankj.utilcode.util.PermissionUtils;
import com.blankj.utilcode.util.SPUtils;
import com.blankj.utilcode.util.ScreenUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.gyf.barlibrary.ImmersionBar;
import com.tomatolive.library.R$color;
import com.tomatolive.library.R$drawable;
import com.tomatolive.library.R$id;
import com.tomatolive.library.R$layout;
import com.tomatolive.library.R$string;
import com.tomatolive.library.R$style;
import com.tomatolive.library.TomatoLiveSDK;
import com.tomatolive.library.base.BaseFragment;
import com.tomatolive.library.download.GiftDownLoadManager;
import com.tomatolive.library.http.ResultCallBack;
import com.tomatolive.library.model.ActivityListEntity;
import com.tomatolive.library.model.AnchorEntity;
import com.tomatolive.library.model.BackpackItemEntity;
import com.tomatolive.library.model.BannerEntity;
import com.tomatolive.library.model.BaseGiftBackpackEntity;
import com.tomatolive.library.model.BoomStatusEntity;
import com.tomatolive.library.model.ChatEntity;
import com.tomatolive.library.model.CheckTicketEntity;
import com.tomatolive.library.model.ComponentsEntity;
import com.tomatolive.library.model.GiftBatchItemEntity;
import com.tomatolive.library.model.GiftDownloadItemEntity;
import com.tomatolive.library.model.GiftIndexEntity;
import com.tomatolive.library.model.GiftItemEntity;
import com.tomatolive.library.model.GuardItemEntity;
import com.tomatolive.library.model.LiveEndEntity;
import com.tomatolive.library.model.LiveEntity;
import com.tomatolive.library.model.LiveInitInfoEntity;
import com.tomatolive.library.model.LiveItemEntity;
import com.tomatolive.library.model.LotteryBoomDetailEntity;
import com.tomatolive.library.model.MenuEntity;
import com.tomatolive.library.model.MyAccountEntity;
import com.tomatolive.library.model.OnLineUsersEntity;
import com.tomatolive.library.model.PKRecordEntity;
import com.tomatolive.library.model.PropConfigEntity;
import com.tomatolive.library.model.QMInteractTaskEntity;
import com.tomatolive.library.model.SocketMessageEvent;
import com.tomatolive.library.model.TaskBoxEntity;
import com.tomatolive.library.model.TrumpetStatusEntity;
import com.tomatolive.library.model.UserEntity;
import com.tomatolive.library.model.UserPrivateMessageEntity;
import com.tomatolive.library.model.WatermarkConfigEntity;
import com.tomatolive.library.model.YYLinkApplyEntity;
import com.tomatolive.library.model.YYNoticeEntity;
import com.tomatolive.library.model.YYRTCEntity;
import com.tomatolive.library.model.db.ActivityDBEntity;
import com.tomatolive.library.model.db.GiftBoxEntity;
import com.tomatolive.library.model.db.LiveDataEntity;
import com.tomatolive.library.model.db.MsgDetailListEntity;
import com.tomatolive.library.model.db.MsgListEntity;
import com.tomatolive.library.model.db.MsgStatusEntity;
import com.tomatolive.library.model.db.WatchRecordEntity;
import com.tomatolive.library.model.event.AttentionEvent;
import com.tomatolive.library.model.event.BaseEvent;
import com.tomatolive.library.model.event.ListDataUpdateEvent;
import com.tomatolive.library.model.event.LiveTopAttentionEvent;
import com.tomatolive.library.model.event.LoginEvent;
import com.tomatolive.library.model.event.NobilityOpenEvent;
import com.tomatolive.library.model.event.UpdateBalanceEvent;
import com.tomatolive.library.service.KickDialogService;
import com.tomatolive.library.service.TokenDialogService;
import com.tomatolive.library.ui.activity.live.TomatoLiveFragment;
import com.tomatolive.library.ui.adapter.ChatMsgListAdapter;
import com.tomatolive.library.ui.interfaces.OnLiveAdBannerClickListener;
import com.tomatolive.library.ui.interfaces.OnLotteryBoomCallback;
import com.tomatolive.library.ui.interfaces.OnPkViewListener;
import com.tomatolive.library.ui.interfaces.RTCCallBack;
import com.tomatolive.library.ui.interfaces.WebViewJSCallback;
import com.tomatolive.library.ui.interfaces.impl.SimpleAnimatorListener;
import com.tomatolive.library.ui.interfaces.impl.SimpleHdLotteryCallback;
import com.tomatolive.library.ui.interfaces.impl.SimpleLivePusherInfoCallback;
import com.tomatolive.library.ui.interfaces.impl.SimplePayLiveCallback;
import com.tomatolive.library.ui.interfaces.impl.SimpleQMInteractCallback;
import com.tomatolive.library.ui.interfaces.impl.SimpleSVGACallBack;
import com.tomatolive.library.ui.interfaces.impl.SimpleUserCardCallback;
import com.tomatolive.library.ui.interfaces.impl.SimpleYYLinkCallback;
import com.tomatolive.library.ui.presenter.TomatoLivePresenter;
import com.tomatolive.library.ui.view.custom.ComponentsView;
import com.tomatolive.library.ui.view.custom.GiftBoxView;
import com.tomatolive.library.ui.view.custom.HdLotteryWindowView;
import com.tomatolive.library.ui.view.custom.LiveAdBannerBottomView;
import com.tomatolive.library.ui.view.custom.LiveAnimationView;
import com.tomatolive.library.ui.view.custom.LiveChatMsgView;
import com.tomatolive.library.ui.view.custom.LiveEndInfoView;
import com.tomatolive.library.ui.view.custom.LiveLoadingView;
import com.tomatolive.library.ui.view.custom.LivePayEnterView;
import com.tomatolive.library.ui.view.custom.LivePusherInfoView;
import com.tomatolive.library.ui.view.custom.PKInfoView;
import com.tomatolive.library.ui.view.custom.TaskBoxView;
import com.tomatolive.library.ui.view.custom.YYLikeSeatView;
import com.tomatolive.library.ui.view.custom.YYLinkSeatListView;
import com.tomatolive.library.ui.view.dialog.BottomDialogUtils;
import com.tomatolive.library.ui.view.dialog.ComponentsDialog;
import com.tomatolive.library.ui.view.dialog.ComponentsWebViewDialog;
import com.tomatolive.library.ui.view.dialog.GiftBackpackDialog;
import com.tomatolive.library.ui.view.dialog.GiftBagWebViewDialog;
import com.tomatolive.library.ui.view.dialog.GiftBoxPresenterDialog;
import com.tomatolive.library.ui.view.dialog.GiftWallDialog;
import com.tomatolive.library.ui.view.dialog.GuardListDialog;
import com.tomatolive.library.ui.view.dialog.GuardOpenContentDialog;
import com.tomatolive.library.ui.view.dialog.GuardOpenTipsDialog;
import com.tomatolive.library.ui.view.dialog.HdLotteryDrawingDialog;
import com.tomatolive.library.ui.view.dialog.InputTextMsgForAudienceDialog;
import com.tomatolive.library.ui.view.dialog.LiveActionBottomDialog;
import com.tomatolive.library.ui.view.dialog.LiveEndEvaluationDialog;
import com.tomatolive.library.ui.view.dialog.LiveMoreDialog;
import com.tomatolive.library.ui.view.dialog.LoadingDialog;
import com.tomatolive.library.ui.view.dialog.LotteryDialog;
import com.tomatolive.library.ui.view.dialog.NobilityOpenTipsDialog;
import com.tomatolive.library.ui.view.dialog.PKRankDialog;
import com.tomatolive.library.ui.view.dialog.PayLiveTipsDialog;
import com.tomatolive.library.ui.view.dialog.PrivateMsgDialog;
import com.tomatolive.library.ui.view.dialog.QMInteractUserDialog;
import com.tomatolive.library.ui.view.dialog.QMTaskListUserDialog;
import com.tomatolive.library.ui.view.dialog.TaskBottomDialog;
import com.tomatolive.library.ui.view.dialog.UserAchieveDialog;
import com.tomatolive.library.ui.view.dialog.UserGuardAvatarDialog;
import com.tomatolive.library.ui.view.dialog.UserNobilityAvatarDialog;
import com.tomatolive.library.ui.view.dialog.UserNormalAvatarDialog;
import com.tomatolive.library.ui.view.dialog.UserSuperAvatarDialog;
import com.tomatolive.library.ui.view.dialog.WebViewDialog;
import com.tomatolive.library.ui.view.dialog.WeekStarRankingDialog;
import com.tomatolive.library.ui.view.dialog.YYLinkActionMenuDialog;
import com.tomatolive.library.ui.view.dialog.YYLinkAnchorInviteDialog;
import com.tomatolive.library.ui.view.dialog.YYLinkSendApplyDialog;
import com.tomatolive.library.ui.view.dialog.YYNoticeManageDialog;
import com.tomatolive.library.ui.view.dialog.alert.ChatTipDialog;
import com.tomatolive.library.ui.view.dialog.alert.ComposeDialog;
import com.tomatolive.library.ui.view.dialog.alert.ComposeSuccessDialog;
import com.tomatolive.library.ui.view.dialog.alert.WarnDialog;
import com.tomatolive.library.ui.view.dialog.base.BaseRxDialogFragment;
import com.tomatolive.library.ui.view.dialog.confirm.NetworkPromptDialog;
import com.tomatolive.library.ui.view.dialog.confirm.PermissionDialog;
import com.tomatolive.library.ui.view.dialog.confirm.SureCancelDialog;
import com.tomatolive.library.ui.view.dialog.confirm.TransDialog;
import com.tomatolive.library.ui.view.gift.GiftAnimModel;
import com.tomatolive.library.ui.view.gift.GiftFrameLayout;
import com.tomatolive.library.ui.view.iview.ITomatoLiveView;
import com.tomatolive.library.ui.view.task.TaskBoxUtils;
import com.tomatolive.library.ui.view.widget.QMNoticeAnimView;
import com.tomatolive.library.ui.view.widget.QMNoticeWindow;
import com.tomatolive.library.ui.view.widget.badgeView.QBadgeView;
import com.tomatolive.library.ui.view.widget.bgabanner.TopBannerUtils;
import com.tomatolive.library.utils.AnimUtils;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.CacheUtils;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.DBUtils;
import com.tomatolive.library.utils.DateUtils;
import com.tomatolive.library.utils.FileUtils;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.HandlerUtils;
import com.tomatolive.library.utils.LogConstants;
import com.tomatolive.library.utils.LogEventUtils;
import com.tomatolive.library.utils.LogManager;
import com.tomatolive.library.utils.MD5Utils;
import com.tomatolive.library.utils.NetUtils;
import com.tomatolive.library.utils.NumberUtils;
import com.tomatolive.library.utils.ReSizeUtils;
import com.tomatolive.library.utils.RxTimerUtils;
import com.tomatolive.library.utils.RxViewUtils;
import com.tomatolive.library.utils.SwipeAnimationController;
import com.tomatolive.library.utils.SysConfigInfoManager;
import com.tomatolive.library.utils.SystemUtils;
import com.tomatolive.library.utils.TranslationUtils;
import com.tomatolive.library.utils.UserInfoManager;
import com.tomatolive.library.utils.live.PlayManager;
import com.tomatolive.library.utils.live.RTCController;
import com.tomatolive.library.utils.live.SimpleRxObserver;
import com.tomatolive.library.websocket.interfaces.BackgroundSocketCallBack;
import com.tomatolive.library.websocket.interfaces.OnWebSocketStatusListener;
import com.tomatolive.library.websocket.nvwebsocket.ConnectSocketParams;
import com.tomatolive.library.websocket.nvwebsocket.MessageHelper;
import com.tomatolive.library.websocket.nvwebsocket.WsManager;
import com.tomatolive.library.websocket.nvwebsocket.WsStatus;
import com.trello.rxlifecycle2.android.FragmentEvent;
import io.agora.rtc.RtcEngine;
import io.agora.rtc.video.VideoCanvas;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes3.dex */
public class TomatoLiveFragment extends BaseFragment<TomatoLivePresenter> implements ITomatoLiveView, BackgroundSocketCallBack, InputTextMsgForAudienceDialog.OnTextSendListener, GiftFrameLayout.BarrageEndAnimationListener, GuardOpenContentDialog.OnOpenGuardCallbackListener, PrivateMsgDialog.SendPrivateMsgListener {
    private static final long DURATION_GET_MESSAGE = 1000;
    private static final String LIVE_ITEM = "LIVE_ITEM";
    private static final int MAX_GET_ITEM_NUM_ONCE = 5;
    private static final int POST_INTERVAL_BASE = 3;
    private String anchorAppId;
    private UserNormalAvatarDialog anchorAvatarDialog;
    private String anchorId;
    private AnchorEntity anchorItemEntity;
    private UserNobilityAvatarDialog anchorNobilityAvatarDialog;
    private String banPostTimeLeft;
    private Bundle bundleArgs;
    private ComponentsEntity cacheRecommendComponents;
    private Disposable cdDisposable;
    private String chatContent;
    private ComponentsDialog componentsDialog;
    private ComponentsWebViewDialog componentsWebViewDialog;
    private SocketMessageEvent.ResultData curAnchorInfoNoticeEntity;
    private String curBigAnimSendUserId;
    private SocketMessageEvent.ResultData curGameNoticeEntity;
    private volatile boolean getUserBalanceFail;
    private GiftBackpackDialog giftBottomDialog;
    private View giftButton;
    private GiftWallDialog giftWallDialog;
    private GuardItemEntity guardItemEntity;
    private GuardListDialog guardListDialog;
    private GuardOpenContentDialog guardOpenContentDialog;
    private HdLotteryDrawingDialog hdLotteryDrawingDialog;
    private volatile boolean isAllBan;
    private boolean isContinueCombo;
    private volatile boolean isGetGiftListFail;
    private boolean isGiftListUpdating;
    private boolean isLastVoiceStatusOpen;
    private boolean isNetNone;
    private volatile boolean isNormalBan;
    private boolean isPausing;
    private boolean isRTCStream;
    private boolean isShowRetryRoomInfo;
    private volatile boolean isSocketReConn;
    private boolean isStartGetAnchorInfo;
    private volatile boolean isStartGetRoomInfo;
    private volatile boolean isSuperBan;
    private boolean isTranOpen;
    private ImageView ivClosed;
    private ComponentsView ivComponentsView;
    private ImageView ivMore;
    private ComponentsView ivRecommendComponents;
    private ImageView ivWatermarkLogo;
    private ImageView ivYYLink;
    private ImageView ivYYLinkBgCover;
    private LiveEndEntity lastLiveEndEntity;
    private String lastMsg;
    private YYLinkActionMenuDialog linkActionMenuDialog;
    private YYLinkAnchorInviteDialog linkAnchorInviteDialog;
    private YYLinkSendApplyDialog linkSendApplyDialog;
    private SureCancelDialog linkUserDisconnectLinkDialog;
    private LiveAnimationView liveAnimationView;
    private String liveCount;
    private LiveEndEvaluationDialog liveEndEvaluationDialog;
    private String liveId;
    private LiveItemEntity liveItemEntity;
    private LiveEntity liveListItemEntity;
    private LiveMoreDialog liveMoreDialog;
    private LivePayEnterView livePayEnterView;
    private String liveRecommendGameId;
    private LoadingDialog loadingDialog;
    private String luckNoticeLiveId;
    private ImageView mAnchorCoverImg;
    private GiftBoxView mGiftBoxView;
    private InputTextMsgForAudienceDialog mInputTextMsgDialog;
    private LiveAdBannerBottomView mLiveAdBannerBottomView;
    private RelativeLayout mLiveBgView;
    private LiveChatMsgView mLiveChatMsgView;
    private LiveEndInfoView mLiveEndInfoView;
    private View mLiveGuideView;
    private ViewStub mLiveGuideViewVs;
    private LiveLoadingView mLiveLoadingView;
    private LivePusherInfoView mLivePusherInfoView;
    private LotteryDialog mLotteryDialog;
    private PKInfoView mPKInfoView;
    private Disposable mPKTimerDisposable;
    private RelativeLayout mRlControllerView;
    private TaskBottomDialog mTaskBottomDialog;
    private WeekStarRankingDialog mWeekStarRankingDialog;
    private Handler mainHandler;
    private int myNobilityType;
    private UserEntity myUserInfoEntity;
    private String myWeekStar;
    private SocketMessageEvent myselfEnterMessageEvent;
    private YYNoticeManageDialog noticeManageDialog;
    private SureCancelDialog offlinePrivateMsgDialog;
    private OnFragmentInteractionListener onFragmentInteractionListener;
    private UserCardCallback onUserCardCallback;
    private PayLiveTipsDialog payLiveTipsDialog;
    private PKRankDialog pkRankDialog;
    private PlayManager playManager;
    private PrivateMsgDialog privateMsgDialog;
    private String pullStreamUrl;
    private Disposable pullTimeOutTimer;
    private QBadgeView qBadgeView;
    private QMInteractUserDialog qmInteractUserDialog;
    private SureCancelDialog qmInviteSureDialog;
    private QMNoticeAnimView qmNoticeAnimView;
    private QMTaskListUserDialog qmTaskListUserDialog;
    private volatile boolean reConnectCountOver;
    private TextureView remoteRTCView;
    private RelativeLayout rlWatermarkShadowBg;
    private FrameLayout rootView;
    private RTCController rtcController;
    private String socketEncryptionKey;
    private String socketUrl;
    private boolean startGetGiftListInfo;
    private SwipeAnimationController swipeAnimationController;
    private SocketMessageEvent.ResultData tempSysNoticeResultData;
    private View titleTopView;
    private TransDialog transDialog;
    private boolean trumpetStatus;
    private TextView tvInput;
    private TextView tvWatermarkTitle;
    private TextView tvWatermarkUrl;
    private String uploadDataEnterSource;
    private UserAchieveDialog userAchieveDialog;
    private UserNormalAvatarDialog userAvatarDialog;
    private UserGuardAvatarDialog userGuardAvatarDialog;
    private UserNobilityAvatarDialog userNobilityAvatarDialog;
    private UserSuperAvatarDialog userSuperAvatarDialog;
    private WebViewDialog webViewDialog;
    private Handler workHandler;
    private WsManager wsManager;
    private YYLikeSeatView yyLikeCountView;
    private YYLinkSeatListView yyLinkSeatListView;
    private final int CONTENT_TYPE_LIVE = 256;
    private final int CONTENT_TYPE_LIVE_END = 257;
    private final int CONTENT_TYPE_LIVE_RESET = 258;
    private final int CONTENT_TYPE_LIVE_PAY = 259;
    private volatile boolean isTaskSocket = false;
    private volatile boolean isFirstLoadTask = true;
    private volatile boolean isConnectingChatService = true;
    private volatile boolean isSocketClose = true;
    private volatile boolean isSocketError = true;
    private int postIntervalTimes = 1;
    private AtomicInteger clickCount = new AtomicInteger(0);
    private volatile long countDownTime = this.postIntervalTimes * 3;
    private double myPriceBalance = 0.0d;
    private double myScoreBalance = 0.0d;
    private AtomicLong onLineCount = new AtomicLong(0);
    private String speakLevel = "1";
    private boolean isLiveEnd = false;
    private volatile boolean isFirstGetMyBalanceGift = true;
    private volatile boolean isFirstGetMyBalanceLottery = true;
    private boolean isEnablePK = false;
    private boolean liveStatus = false;
    private long nobilityPlayPeriod = 6000;
    private long trumpetPlayPeriod = 5000;
    private int nobilityTypeThresholdForHasPreventBanned = 7;
    private volatile boolean asleep = true;
    private volatile boolean isLotteryBoomStatus = false;
    private volatile boolean isBanGroup = false;
    private boolean isLotteryDialogFlag = false;
    private boolean isAutoGiftDialogFromWeekStar = true;
    private Map<String, GiftIndexEntity> myGiftIndexMap = new HashMap(8);
    private Map<String, GiftIndexEntity> myPropIndexMap = new HashMap(8);
    private Map<String, Map<String, GiftIndexEntity>> receiveGiftMap = new HashMap(128);
    private Map<String, Map<String, GiftIndexEntity>> receivePropMap = new HashMap(128);
    private ConcurrentLinkedQueue<ChatEntity> receiveMsgQueue = new ConcurrentLinkedQueue<>();
    private ConcurrentLinkedQueue<SocketMessageEvent.ResultData> enterMsgQueue = new ConcurrentLinkedQueue<>();
    private ConcurrentLinkedQueue<SocketMessageEvent.ResultData> guardEnterMsgQueue = new ConcurrentLinkedQueue<>();
    private List<String> pullStreamUrlList = new ArrayList(3);
    private volatile List<String> shieldedList = new ArrayList();
    private ConcurrentLinkedQueue<SocketMessageEvent.ResultData> giftNoticeQueue = new ConcurrentLinkedQueue<>();
    private ConcurrentLinkedQueue<SocketMessageEvent.ResultData> anchorInfoNoticeQueue = new ConcurrentLinkedQueue<>();
    private ConcurrentLinkedQueue<SocketMessageEvent.ResultData> sysNoticeQueue = new ConcurrentLinkedQueue<>();
    private ConcurrentLinkedQueue<SocketMessageEvent.ResultData> luckNoticeQueue = new ConcurrentLinkedQueue<>();
    private ConcurrentLinkedQueue<SocketMessageEvent.ResultData> gameNoticeQueue = new ConcurrentLinkedQueue<>();
    private ConcurrentLinkedQueue<SocketMessageEvent.ResultData> privateMsgQueue = new ConcurrentLinkedQueue<>();
    private ConcurrentLinkedQueue<SocketMessageEvent.ResultData> intimateTaskQueue = new ConcurrentLinkedQueue<>();
    private AtomicBoolean canShowGiftNotice = new AtomicBoolean(true);
    private AtomicBoolean canShowEnterMsg = new AtomicBoolean(true);
    private AtomicBoolean canShowSysNotice = new AtomicBoolean(true);
    private AtomicBoolean canShowGuardEnterMsg = new AtomicBoolean(true);
    private AtomicBoolean carFullAnimFinish = new AtomicBoolean(true);
    private AtomicBoolean canShowPrivateMsg = new AtomicBoolean(true);
    private AtomicBoolean canShowLuckNotice = new AtomicBoolean(true);
    private AtomicBoolean canShowAnchorInfoNotice = new AtomicBoolean(true);
    private AtomicBoolean canShowGameNotice = new AtomicBoolean(true);
    private AtomicBoolean canShowIntimateNotice = new AtomicBoolean(true);
    private AtomicInteger curTrumpetCount = new AtomicInteger(0);
    private long livingStartTime = 0;
    private long livingEndTime = 0;
    private AtomicLong speakTotalCount = new AtomicLong(0);
    private String chargeType = "0";
    private String ticketPrice = "0";
    private String liveEnterWay = "2";
    private volatile boolean isPayLive = false;
    private volatile boolean isBuyTicket = false;
    private volatile boolean isPayLiveTipsDialog = false;
    private volatile boolean showGuideRating = true;
    private volatile boolean isLoginRequest = false;
    private String giftNoticeLiveId = "";
    private AtomicInteger linkMicPKType = new AtomicInteger(288);
    private boolean isFirstInitPlayManager = false;
    private int liveType = 1;
    private AtomicInteger voiceRoomLikeCount = new AtomicInteger(0);
    private AtomicBoolean isOperationActivityAdDialog = new AtomicBoolean(false);
    private Handler.Callback workCallBack = new Handler.Callback() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$fDTU3XglQ_igqVIMmCBwGX3JsLs
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            return TomatoLiveFragment.this.lambda$new$65$TomatoLiveFragment(message);
        }
    };
    Object synchronizedObj = new Object();

    /* loaded from: classes3.dex */
    public interface OnFragmentInteractionListener {
        void setViewPagerScroll(boolean z);

        void updateLiveRoomInfo();
    }

    @Override // com.tomatolive.library.ui.view.dialog.GuardOpenContentDialog.OnOpenGuardCallbackListener
    public void OnOpenGuardFail() {
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onLiveAdListFail(String str) {
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onPKLiveRoomFail() {
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onPersonalGuardInfoFail() {
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onQMInteractShowTaskFail() {
    }

    @Override // com.tomatolive.library.base.BaseView
    public void onResultError(int i) {
    }

    @Override // com.tomatolive.library.ui.view.gift.GiftFrameLayout.BarrageEndAnimationListener
    public void onStartAnimation(GiftAnimModel giftAnimModel) {
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onTaskChangeFail(TaskBoxEntity taskBoxEntity) {
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onTaskTakeFail() {
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onTrumpetStatusFail() {
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onUserCardInfoFail(int i, String str) {
    }

    public static TomatoLiveFragment newInstance(LiveEntity liveEntity, String str) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(LIVE_ITEM, liveEntity);
        bundle.putString(ConstantUtils.RESULT_FLAG, str);
        TomatoLiveFragment tomatoLiveFragment = new TomatoLiveFragment();
        tomatoLiveFragment.setArguments(bundle);
        return tomatoLiveFragment;
    }

    @Override // com.tomatolive.library.base.BaseFragment
    public void onAttachToContext(Context context) {
        super.onAttachToContext(context);
        if (context instanceof OnFragmentInteractionListener) {
            this.onFragmentInteractionListener = (OnFragmentInteractionListener) context;
        }
    }

    @Override // com.tomatolive.library.base.BaseFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.liveListItemEntity = (LiveEntity) getArguments().getParcelable(LIVE_ITEM);
        this.liveEnterWay = bundle.getString(ConstantUtils.RESULT_FLAG, "2");
        this.uploadDataEnterSource = bundle.getString(ConstantUtils.RESULT_ENTER_SOURCE, getString(R$string.fq_hot_list));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tomatolive.library.base.BaseFragment
    public TomatoLivePresenter createPresenter() {
        return new TomatoLivePresenter(this.mContext, this);
    }

    @Override // com.tomatolive.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_fragment_tomato_live;
    }

    @Override // com.tomatolive.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.workHandler = HandlerUtils.getInstance().startIOThread(TomatoLiveFragment.class.getName(), this.workCallBack);
        this.mainHandler = new MainHandler(Looper.getMainLooper());
        this.playManager = new PlayManager(this.mContext);
        this.shieldedList = DBUtils.getShieldList();
        ((TomatoLivePresenter) this.mPresenter).initLocalComponentsCache();
        CacheUtils.updateCacheVersion();
        initControlView(view);
        initGiftDownloadData();
        if (this.liveListItemEntity != null) {
            this.isFirstInitPlayManager = true;
            initSendLiveInitInfoRequest();
        }
        SPUtils.getInstance().put(ConstantUtils.MUTE_KEY, false);
    }

    public void resetLiveRoom(LiveEntity liveEntity, String str) {
        this.uploadDataEnterSource = getString(R$string.fq_hot_list);
        releasePlay();
        onReleaseViewData();
        initGiftDownloadData();
        this.workHandler = HandlerUtils.getInstance().startIOThread(TomatoLiveFragment.class.getName(), this.workCallBack);
        this.mainHandler = new MainHandler(Looper.getMainLooper());
        this.liveEnterWay = str;
        this.liveListItemEntity = liveEntity;
        if (this.liveListItemEntity != null) {
            this.isFirstInitPlayManager = false;
            initSendLiveInitInfoRequest();
        }
        initListener(this.mFragmentRootView);
    }

    private void initSendLiveInitInfoRequest() {
        SPUtils.getInstance().put(ConstantUtils.IS_CLOSE_QM_WINDOW, false);
        this.isStartGetRoomInfo = true;
        LiveEntity liveEntity = this.liveListItemEntity;
        this.liveId = liveEntity.liveId;
        this.liveCount = liveEntity.liveCount;
        this.liveStatus = liveEntity.isOnLiving();
        this.anchorItemEntity = getAnchorEntityInfo(this.liveListItemEntity);
        setAnchorCoverImg();
        if (this.isFirstInitPlayManager) {
            updatePullStreamUrl();
            this.playManager.initRoomPlayManager(this.rootView, this.pullStreamUrl);
        }
        if (TextUtils.equals("2", this.liveEnterWay)) {
            ((TomatoLivePresenter) this.mPresenter).onUserCheckTicket(this.liveId, true);
        } else if (this.liveListItemEntity.isTimePayLive()) {
            showToast(R$string.fq_pay_time_live_toast);
            onFinishActivity();
        } else if (this.liveListItemEntity.isRelationBoolean()) {
            ((TomatoLivePresenter) this.mPresenter).onUserCheckTicket(this.liveId, false);
        } else if (!isPayLiveNeedBuyTicket()) {
            if (this.liveListItemEntity.isPayLiveTicket()) {
                this.isPayLive = isPayLiveTicket();
                this.isBuyTicket = false;
                this.chargeType = this.liveListItemEntity.chargeType;
            }
            sendLiveInitInfoRequest();
        } else if (DBUtils.isPayLiveValidState(this.liveId, this.liveCount)) {
            sendLiveInitInfoRequest(false, true, false);
        } else {
            ((TomatoLivePresenter) this.mPresenter).onUserCheckTicket(this.liveId, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendLiveInitInfoRequest() {
        sendLiveInitInfoRequest(false, this.isPayLive, this.isBuyTicket);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendLiveInitInfoRequest(boolean z, boolean z2, boolean z3) {
        this.isPayLive = z2;
        this.isBuyTicket = z3;
        ((TomatoLivePresenter) this.mPresenter).getLiveInitInfo(this.liveId, this.liveEnterWay, z, z2, z3, this.isLoginRequest);
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onLiveInitInfoSuccess(String str, String str2, LiveInitInfoEntity liveInitInfoEntity, boolean z, boolean z2) {
        String str3;
        if (liveInitInfoEntity != null && TextUtils.equals(this.liveId, str)) {
            this.isStartGetRoomInfo = false;
            this.socketEncryptionKey = liveInitInfoEntity.k;
            this.liveItemEntity = liveInitInfoEntity.liveDto;
            this.myUserInfoEntity = liveInitInfoEntity.myUserDto;
            this.myUserInfoEntity.setUserId(UserInfoManager.getInstance().getUserId());
            if (TextUtils.equals(str2, "2")) {
                AnchorEntity anchorEntity = liveInitInfoEntity.anchorDto;
                AnchorEntity anchorEntity2 = this.anchorItemEntity;
                anchorEntity2.userId = anchorEntity.userId;
                anchorEntity2.appId = anchorEntity.appId;
                anchorEntity2.openId = anchorEntity.openId;
                anchorEntity2.tag = anchorEntity.tag;
                anchorEntity2.avatar = anchorEntity.avatar;
                anchorEntity2.sex = anchorEntity.sex;
                anchorEntity2.nickname = anchorEntity.nickname;
                anchorEntity2.expGrade = anchorEntity.expGrade;
                this.anchorId = anchorEntity2.userId;
                this.anchorAppId = anchorEntity2.appId;
            }
            this.liveStatus = liveInitInfoEntity.isLiving();
            LiveItemEntity liveItemEntity = this.liveItemEntity;
            this.liveCount = liveItemEntity.liveCount;
            AnchorEntity anchorEntity3 = this.anchorItemEntity;
            anchorEntity3.liveCount = this.liveCount;
            anchorEntity3.topic = liveItemEntity.topic;
            this.ticketPrice = liveItemEntity.ticketPrice;
            this.liveType = NumberUtils.string2int(liveItemEntity.liveType);
            LiveItemEntity liveItemEntity2 = this.liveItemEntity;
            this.liveRecommendGameId = liveItemEntity2.gameId;
            this.speakLevel = liveItemEntity2.speakLevel;
            this.isBanGroup = UserInfoManager.getInstance().isInBanGroup();
            if (TextUtils.equals(this.myUserInfoEntity.getUserId(), this.anchorItemEntity.userId)) {
                this.myUserInfoEntity.setRole("1");
            }
            this.isAllBan = this.liveItemEntity.isBanAll();
            this.isSuperBan = this.myUserInfoEntity.isSuperBanPost();
            lambda$onBackThreadReceiveMessage$26$TomatoLiveFragment();
            this.nobilityTypeThresholdForHasPreventBanned = AppUtils.getNobilityTypeThresholdForHasPreventBanned();
            this.guardItemEntity = formatAnchorGuardInfo(liveInitInfoEntity.guardDto);
            this.myselfEnterMessageEvent = liveInitInfoEntity.formatMyselfEnterMessageEvent();
            int string2int = NumberUtils.string2int(this.liveItemEntity.postIntervalTimes);
            if (string2int >= 0) {
                this.postIntervalTimes = string2int;
            }
            startHideTitleTimer(this.liveItemEntity.topic);
            this.onLineCount.set(NumberUtils.string2long(this.liveItemEntity.onlineUserCount));
            InputTextMsgForAudienceDialog inputTextMsgForAudienceDialog = this.mInputTextMsgDialog;
            if (inputTextMsgForAudienceDialog != null) {
                inputTextMsgForAudienceDialog.setMyGuardType(NumberUtils.string2int(this.guardItemEntity.userGuardType));
                this.mInputTextMsgDialog.setSpeakWordLimit(AppUtils.getGradeSet10CharacterLimit());
                this.mInputTextMsgDialog.setMyRole(this.myUserInfoEntity.getRole());
                this.mInputTextMsgDialog.setMyUserGrade(this.myUserInfoEntity.getExpGrade());
            }
            if (AppUtils.isNobilityUser()) {
                ((TomatoLivePresenter) this.mPresenter).getTrumpetStatus();
            }
            if (this.liveItemEntity.isEnableHdLottery()) {
                LiveItemEntity liveItemEntity3 = this.liveItemEntity;
                str3 = "2";
                loadHdLotteryDrawInfo(liveItemEntity3.liveDrawRecordId, liveItemEntity3.prizeName, liveItemEntity3.prizeNum, liveItemEntity3.liveDrawScope, liveItemEntity3.giftMarkId, liveItemEntity3.joinNum, liveItemEntity3.giftName, liveItemEntity3.giftPrice, liveItemEntity3.giftImg, NumberUtils.string2long(liveItemEntity3.liveDrawTimeRemain), this.liveItemEntity.drawStatus);
            } else {
                str3 = "2";
            }
            if (!this.isFirstInitPlayManager || TextUtils.equals(str3, this.liveEnterWay) || z2) {
                this.pullStreamUrl = this.liveItemEntity.getDefPullStreamUrlStr();
                switchStream();
            }
            this.liveListItemEntity.pullStreamUrl = this.liveItemEntity.getDefPullStreamUrlStr();
            updatePullStreamUrl();
            showContentView(256, true);
            if (isPayLiveNeedBuyTicket() && !DBUtils.isPayLiveValidState(str, this.liveCount)) {
                long string2long = NumberUtils.string2long(this.liveItemEntity.anchorContribution) + new Double(AppUtils.getFormatVirtualGold(this.ticketPrice)).longValue();
                this.liveItemEntity.anchorContribution = String.valueOf(string2long);
            }
            this.mLivePusherInfoView.initData(this.liveItemEntity, this.anchorItemEntity, this.guardItemEntity);
            this.mLivePusherInfoView.setFollowed(AppUtils.isAttentionAnchor(this.anchorId));
            showPayLiveTips();
            if (z && isLiving()) {
                payLiveTipsDialogOnRelease();
                this.livePayEnterView.onRelease();
                if (this.isBuyTicket) {
                    DBUtils.savePayLiveInfo(str, this.liveCount, String.valueOf(System.currentTimeMillis()));
                }
                showToast(R$string.fq_pay_live_ticket_verification_toast);
            }
            if (z2) {
                stopSocket();
                this.socketUrl = AppUtils.formatLiveSocketUrl(this.liveItemEntity.wsAddress, str, this.myUserInfoEntity.getUserId(), str3, this.socketEncryptionKey);
                initSocket();
            } else if (!this.isSocketReConn) {
                initRoomInfo(liveInitInfoEntity);
            }
        }
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onLiveInitInfoFail(int i, String str) {
        if (!AppUtils.isTokenInvalidErrorCode(i)) {
            if (AppUtils.isNoEnterLivePermissionErrorCode(i)) {
                onNoEnterLivePermission(str);
            } else if (i == 200164 || i == 300004 || i == 200157 || i == 200171 || i == 200169 || i == 200165) {
                onFinishActivity();
            } else if (AppUtils.isKickOutErrorCode(i)) {
                startKickDialogService();
                onFinishActivity();
            } else {
                this.isStartGetRoomInfo = false;
                if (i == 300006) {
                    if (isPayLiveNeedBuyTicket()) {
                        this.livePayEnterView.onReset();
                    }
                    AppUtils.onRechargeListener(this.mContext);
                } else if (i == 200166) {
                    this.liveCount = "";
                    ((TomatoLivePresenter) this.mPresenter).onUserCheckTicket(this.liveId, true);
                } else {
                    this.isLiveEnd = true;
                    showContentView(258, true);
                    stopPlay();
                    showToast(R$string.fq_live_room_loading_fail_tips);
                    showRoomInfoReload();
                }
            }
        }
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onUserCheckTicketSuccess(CheckTicketEntity checkTicketEntity) {
        if (checkTicketEntity == null) {
            showToast(R$string.fq_room_info_fail);
            onFinishActivity();
            return;
        }
        this.chargeType = checkTicketEntity.chargeType;
        this.ticketPrice = checkTicketEntity.getPayLivePrice();
        LiveEntity liveEntity = this.liveListItemEntity;
        liveEntity.chargeType = this.chargeType;
        liveEntity.ticketPrice = this.ticketPrice;
        liveEntity.isPrivateAnchor = checkTicketEntity.isPrivateAnchor;
        liveEntity.privateAnchorPrice = checkTicketEntity.privateAnchorPrice;
        liveEntity.appId = checkTicketEntity.anchorAppId;
        liveEntity.pullStreamUrl = checkTicketEntity.pullStreamUrl;
        liveEntity.liveStatus = checkTicketEntity.liveStatus;
        liveEntity.avatar = checkTicketEntity.avatar;
        liveEntity.liveCoverUrl = checkTicketEntity.getLiveCoverUrl();
        if (TextUtils.equals("2", this.liveEnterWay)) {
            setAnchorCoverImg();
            updatePullStreamUrl();
        }
        if (!checkTicketEntity.isNeedBuyTicket()) {
            if (this.liveListItemEntity.isPayLiveTicket()) {
                this.isPayLive = isPayLiveTicket();
                this.isBuyTicket = false;
                this.chargeType = this.liveListItemEntity.chargeType;
            }
            sendLiveInitInfoRequest();
        } else if (this.liveListItemEntity.isTimePayLive()) {
            showToast(R$string.fq_pay_time_live_toast);
            onFinishActivity();
        } else if (DBUtils.isPayLiveValidState(this.liveId, this.liveCount)) {
            sendLiveInitInfoRequest(false, true, false);
        } else {
            showContentView(259, false);
            this.livePayEnterView.initData(this.chargeType, this.ticketPrice, checkTicketEntity.startTotalTime, checkTicketEntity.historyLiveEvaluation, checkTicketEntity.payLiveCount);
        }
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onUserCheckTicketFail(int i, String str) {
        if (!AppUtils.isTokenInvalidErrorCode(i)) {
            if (AppUtils.isNoEnterLivePermissionErrorCode(i)) {
                onNoEnterLivePermission(str);
            } else if (AppUtils.isKickOutErrorCode(i)) {
                startKickDialogService();
                onFinishActivity();
            } else {
                onFinishActivity();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: initBan */
    public void lambda$onBackThreadReceiveMessage$26$TomatoLiveFragment() {
        UserEntity userEntity;
        if (this.isAllBan && (userEntity = this.myUserInfoEntity) != null && AppUtils.isAudience(userEntity.getRole())) {
            InputTextMsgForAudienceDialog inputTextMsgForAudienceDialog = this.mInputTextMsgDialog;
            if (inputTextMsgForAudienceDialog != null) {
                inputTextMsgForAudienceDialog.setBanedAllPost();
                showReceiveMsgOnChatList(new SocketMessageEvent.ResultData(), getString(R$string.fq_anchor_start_banned), 5);
            }
        } else if (this.isSuperBan) {
            InputTextMsgForAudienceDialog inputTextMsgForAudienceDialog2 = this.mInputTextMsgDialog;
            if (inputTextMsgForAudienceDialog2 != null) {
                inputTextMsgForAudienceDialog2.setBandPostBySuperManager();
            }
        } else if (this.isNormalBan) {
            InputTextMsgForAudienceDialog inputTextMsgForAudienceDialog3 = this.mInputTextMsgDialog;
            if (inputTextMsgForAudienceDialog3 != null) {
                inputTextMsgForAudienceDialog3.setBandOnePost(DateUtils.getClearTime(this.banPostTimeLeft));
            }
        } else {
            InputTextMsgForAudienceDialog inputTextMsgForAudienceDialog4 = this.mInputTextMsgDialog;
            if (inputTextMsgForAudienceDialog4 != null) {
                inputTextMsgForAudienceDialog4.cancelBandPost();
            }
        }
    }

    private void initRoomInfo(LiveInitInfoEntity liveInitInfoEntity) {
        loadOperationActivityAdDialog();
        if (isLiving() || this.isSocketReConn) {
            this.livingStartTime = System.currentTimeMillis();
            LogEventUtils.startLiveDataTimerTask(LogConstants.LEAVE_ROOM_EVENT_NAME, new Runnable() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.1
                @Override // java.lang.Runnable
                public void run() {
                    TomatoLiveFragment.this.saveLiveUploadData();
                }
            }, DateUtils.ONE_MINUTE_MILLIONS, 10000L);
            if (isLiving() && !TextUtils.equals(this.myUserInfoEntity.getUserId(), this.anchorItemEntity.userId) && this.isFirstLoadTask) {
                this.isFirstLoadTask = false;
                initTaskDialog();
            }
            goToLive();
        } else {
            LiveEndEntity liveEndEntity = liveInitInfoEntity.lastLiveData;
            if (liveEndEntity == null) {
                liveEndEntity = new LiveEndEntity();
            }
            this.lastLiveEndEntity = liveEndEntity;
            LiveEndEntity liveEndEntity2 = this.lastLiveEndEntity;
            AnchorEntity anchorEntity = this.anchorItemEntity;
            liveEndEntity2.liveId = anchorEntity.liveId;
            liveEndEntity2.userId = anchorEntity.userId;
            liveEndEntity2.avatar = anchorEntity.avatar;
            liveEndEntity2.sex = anchorEntity.sex;
            liveEndEntity2.nickname = anchorEntity.nickname;
            liveEndEntity2.expGrade = anchorEntity.expGrade;
            goToEnd();
        }
        LogEventUtils.uploadInRoom(this.anchorItemEntity, this.liveId, this.myUserInfoEntity.expGrade, this.uploadDataEnterSource);
        WatchRecordEntity watchRecordEntity = new WatchRecordEntity();
        watchRecordEntity.userId = this.myUserInfoEntity.getUserId();
        AnchorEntity anchorEntity2 = this.anchorItemEntity;
        watchRecordEntity.liveId = anchorEntity2.liveId;
        watchRecordEntity.coverUrl = anchorEntity2.liveCoverUrl;
        watchRecordEntity.label = anchorEntity2.tag;
        watchRecordEntity.title = this.liveItemEntity.topic;
        watchRecordEntity.anchorNickname = anchorEntity2.nickname;
        watchRecordEntity.liveTime = System.currentTimeMillis();
        DBUtils.saveOrUpdateWatchRecord(watchRecordEntity);
    }

    private void initControlView(View view) {
        int i = 0;
        try {
            this.mImmersionBar = ImmersionBar.with(this.mActivity);
            ImmersionBar immersionBar = this.mImmersionBar;
            immersionBar.transparentStatusBar();
            immersionBar.statusBarView(view.findViewById(R$id.title_top_view));
            immersionBar.statusBarDarkFont(false);
            immersionBar.init();
        } catch (Exception unused) {
        }
        this.rootView = (FrameLayout) view.findViewById(R$id.rl_play_root);
        this.mLiveBgView = (RelativeLayout) view.findViewById(R$id.rl_live_bg);
        this.ivMore = (ImageView) view.findViewById(R$id.iv_private_message);
        this.tvInput = (TextView) view.findViewById(R$id.iv_input);
        this.mLivePusherInfoView = (LivePusherInfoView) view.findViewById(R$id.ll_pusher_info);
        this.mRlControllerView = (RelativeLayout) view.findViewById(R$id.rl_control_layout);
        this.mAnchorCoverImg = (ImageView) view.findViewById(R$id.iv_anchor_cover);
        this.mLiveLoadingView = (LiveLoadingView) view.findViewById(R$id.live_loading_view);
        this.mLiveEndInfoView = (LiveEndInfoView) view.findViewById(R$id.live_end_view);
        this.liveAnimationView = (LiveAnimationView) view.findViewById(R$id.live_anim_view);
        this.mLiveChatMsgView = (LiveChatMsgView) view.findViewById(R$id.live_chat_msg_view);
        this.giftButton = view.findViewById(R$id.iv_gift);
        this.ivClosed = (ImageView) view.findViewById(R$id.iv_closed);
        this.mLiveGuideViewVs = (ViewStub) view.findViewById(R$id.live_guide_view);
        this.ivComponentsView = (ComponentsView) view.findViewById(R$id.iv_components);
        this.mLiveAdBannerBottomView = (LiveAdBannerBottomView) view.findViewById(R$id.live_bottom_banner_view);
        this.ivRecommendComponents = (ComponentsView) view.findViewById(R$id.iv_recommend_components);
        this.mGiftBoxView = (GiftBoxView) this.mLivePusherInfoView.findViewById(R$id.gift_box_view);
        this.livePayEnterView = (LivePayEnterView) view.findViewById(R$id.pay_enter_view);
        this.mPKInfoView = (PKInfoView) view.findViewById(R$id.fq_pk_info_view);
        this.titleTopView = view.findViewById(R$id.title_top_view);
        this.rlWatermarkShadowBg = (RelativeLayout) view.findViewById(R$id.rl_watermark_shadow_bg);
        this.tvWatermarkTitle = (TextView) view.findViewById(R$id.tv_watermark_title);
        this.tvWatermarkUrl = (TextView) view.findViewById(R$id.tv_watermark_url);
        this.ivWatermarkLogo = (ImageView) view.findViewById(R$id.iv_watermark_logo);
        this.ivYYLink = (ImageView) view.findViewById(R$id.iv_yy_link);
        this.ivYYLinkBgCover = (ImageView) view.findViewById(R$id.iv_link_cover);
        this.yyLinkSeatListView = (YYLinkSeatListView) this.mLivePusherInfoView.findViewById(R$id.seat_list_view);
        this.swipeAnimationController = new SwipeAnimationController(this.mContext, this.mRlControllerView);
        this.loadingDialog = new LoadingDialog(this.mContext);
        ComponentsView componentsView = this.ivComponentsView;
        if (!AppUtils.isEnableComponents()) {
            i = 8;
        }
        componentsView.setVisibility(i);
        this.ivComponentsView.initCoverDrawableRes(R$drawable.fq_ic_live_game);
        if (AppUtils.isEnablePrivateMsg() || AppUtils.isEnableQMInteract()) {
            this.qBadgeView = new QBadgeView(this.mContext);
            this.qBadgeView.bindTarget(this.ivMore).setBadgeTextColor(-1).setBadgePadding(1.0f, true).isNoNumber(true).setBadgeGravity(8388661).setBadgeBackgroundColor(ContextCompat.getColor(this.mContext, R$color.fq_colorRed)).stroke(-1, 1.0f, true);
            updateMoreRedDot();
        }
        this.mInputTextMsgDialog = new InputTextMsgForAudienceDialog(this.mActivity, this);
        this.transDialog = TransDialog.newInstance(new View.OnClickListener() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$774B5zHs2rEfrI9koc022hfXoGM
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TomatoLiveFragment.this.lambda$initControlView$0$TomatoLiveFragment(view2);
            }
        });
        this.componentsWebViewDialog = new ComponentsWebViewDialog(this.mContext, new WebViewJSCallback() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.2
            @Override // com.tomatolive.library.ui.interfaces.WebViewJSCallback
            public void onLiveBalanceUpdate() {
                ((TomatoLivePresenter) ((BaseFragment) TomatoLiveFragment.this).mPresenter).getUserOver();
            }
        });
        this.hdLotteryDrawingDialog = new HdLotteryDrawingDialog(this.mContext, R$style.fq_GeneralDialogStyle, new SimpleHdLotteryCallback() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.3
            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleHdLotteryCallback, com.tomatolive.library.ui.interfaces.OnHdLotteryCallback
            public void onJoinLotteryListener(final GiftDownloadItemEntity giftDownloadItemEntity, final String str) {
                super.onJoinLotteryListener(giftDownloadItemEntity, str);
                if (!TomatoLiveFragment.this.isConsumptionPermissionUserToLogin() || !TomatoLiveFragment.this.isCanSendGift()) {
                    return;
                }
                if (TomatoLiveFragment.this.isFirstGetMyBalanceGift) {
                    TomatoLiveFragment.this.isFirstGetMyBalanceGift = false;
                    ((TomatoLivePresenter) ((BaseFragment) TomatoLiveFragment.this).mPresenter).getUserOver(true, new ResultCallBack<MyAccountEntity>() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.3.1
                        public void onSuccess(MyAccountEntity myAccountEntity) {
                            TomatoLiveFragment.this.sendHdLotteryGift(giftDownloadItemEntity, str);
                        }

                        @Override // com.tomatolive.library.http.ResultCallBack
                        public void onError(int i2, String str2) {
                            TomatoLiveFragment.this.showToast(R$string.fq_userover_loading_fail);
                        }
                    });
                    return;
                }
                TomatoLiveFragment.this.sendHdLotteryGift(giftDownloadItemEntity, str);
            }

            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleHdLotteryCallback, com.tomatolive.library.ui.interfaces.OnHdLotteryCallback
            public void onFloatingWindowCloseListener() {
                super.onFloatingWindowCloseListener();
                TomatoLiveFragment.this.mLiveAdBannerBottomView.onReleaseHdLotteryWindowView();
            }
        });
    }

    public /* synthetic */ void lambda$initControlView$0$TomatoLiveFragment(View view) {
        this.isTranOpen = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tomatolive.library.ui.activity.live.TomatoLiveFragment$4  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass4 implements PlayManager.OnPlayListener {
        AnonymousClass4() {
        }

        @Override // com.tomatolive.library.utils.live.PlayManager.OnPlayListener
        public void onStartBuffering() {
            if (TomatoLiveFragment.this.isVideoRoomType()) {
                TomatoLiveFragment.this.showLoadingAnim();
            }
            TomatoLiveFragment.this.startPullTimeOut();
        }

        @Override // com.tomatolive.library.utils.live.PlayManager.OnPlayListener
        public void onEndBuffering() {
            TomatoLiveFragment.this.showLiveLoadingView(4);
        }

        @Override // com.tomatolive.library.utils.live.PlayManager.OnPlayListener
        public void onPlaySuccess() {
            LogManager.p("onPlaySuccess()");
            TomatoLiveFragment.this.showLiveLoadingView(4);
            AnimUtils.playHideAnimation(TomatoLiveFragment.this.mAnchorCoverImg);
        }

        @Override // com.tomatolive.library.utils.live.PlayManager.OnPlayListener
        public void onPlayError() {
            TomatoLiveFragment.this.dealPlayError();
        }

        @Override // com.tomatolive.library.utils.live.PlayManager.OnPlayListener
        public void onNetError() {
            TomatoLiveFragment.this.dealPlayError();
        }

        @Override // com.tomatolive.library.utils.live.PlayManager.OnPlayListener
        public void onScreenshot(final Bitmap bitmap) {
            Observable.just(AppUtils.getViewBitmap(((BaseFragment) TomatoLiveFragment.this).mActivity, TomatoLiveFragment.this.mLiveBgView)).flatMap(new Function() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$4$oOilKAmBlxC8PCQJvJWL315JH7k
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return TomatoLiveFragment.AnonymousClass4.lambda$onScreenshot$0(bitmap, (Bitmap) obj);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(TomatoLiveFragment.this.bindUntilEvent(FragmentEvent.DESTROY)).subscribe(new SimpleRxObserver<Bitmap>() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.4.1
                @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.Observer
                public void onSubscribe(Disposable disposable) {
                    super.onSubscribe(disposable);
                    ((TomatoLivePresenter) ((BaseFragment) TomatoLiveFragment.this).mPresenter).compositeDisposableAdd(disposable);
                    if (TomatoLiveFragment.this.loadingDialog != null) {
                        TomatoLiveFragment.this.loadingDialog.show();
                    }
                }

                public void accept(Bitmap bitmap2) {
                    ImageUtils.save(bitmap2, AppUtils.getScreenshotPath(), Bitmap.CompressFormat.PNG, true);
                }

                @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.Observer
                public void onComplete() {
                    super.onComplete();
                    if (TomatoLiveFragment.this.loadingDialog != null && TomatoLiveFragment.this.loadingDialog.isShowing()) {
                        TomatoLiveFragment.this.loadingDialog.dismiss();
                    }
                    Intent intent = new Intent(((BaseFragment) TomatoLiveFragment.this).mContext, ReportLiveActivity.class);
                    intent.putExtra(ConstantUtils.RESULT_ITEM, TomatoLiveFragment.this.anchorItemEntity);
                    TomatoLiveFragment.this.startActivity(intent);
                }

                @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.Observer
                public void onError(Throwable th) {
                    super.onError(th);
                    if (TomatoLiveFragment.this.loadingDialog != null && TomatoLiveFragment.this.loadingDialog.isShowing()) {
                        TomatoLiveFragment.this.loadingDialog.dismiss();
                    }
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ ObservableSource lambda$onScreenshot$0(Bitmap bitmap, Bitmap bitmap2) throws Exception {
            if (bitmap == null) {
                return Observable.just(bitmap2);
            }
            ImageUtils.save(bitmap2, AppUtils.getScreenshotPath(), Bitmap.CompressFormat.PNG, true);
            return Observable.just(AppUtils.toConformBitmap(bitmap, ImageUtils.getBitmap(AppUtils.getScreenshotPath())));
        }

        @Override // com.tomatolive.library.utils.live.PlayManager.OnPlayListener
        public void resetPlay() {
            TomatoLiveFragment.this.switchStream();
        }
    }

    @Override // com.tomatolive.library.base.BaseFragment
    public void initListener(View view) {
        this.playManager.setOnPlayListener(new AnonymousClass4());
        this.mLivePusherInfoView.setRootView(this.rootView, this.swipeAnimationController);
        this.mLivePusherInfoView.setGiftAnimListener(new SimpleAnimatorListener() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.5
            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                TomatoLiveFragment.this.canShowGiftNotice.set(false);
            }

            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                TomatoLiveFragment.this.canShowGiftNotice.set(true);
                if (TomatoLiveFragment.this.giftNoticeQueue == null) {
                    return;
                }
                if (TomatoLiveFragment.this.giftNoticeQueue.isEmpty()) {
                    TomatoLiveFragment.this.mLivePusherInfoView.hideGiftNoticeView();
                } else {
                    TomatoLiveFragment.this.sendWorkHandlerEmptyMessage(10004);
                }
            }

            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                TomatoLiveFragment.this.canShowGiftNotice.set(true);
                if (TomatoLiveFragment.this.giftNoticeQueue == null) {
                    return;
                }
                if (TomatoLiveFragment.this.giftNoticeQueue.isEmpty()) {
                    TomatoLiveFragment.this.mLivePusherInfoView.hideGiftNoticeView();
                } else {
                    TomatoLiveFragment.this.sendWorkHandlerEmptyMessage(10004);
                }
            }
        });
        this.mLivePusherInfoView.setCharmAnimListener(new SimpleAnimatorListener() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.6
            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                TomatoLiveFragment.this.canShowAnchorInfoNotice.set(false);
            }

            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                TomatoLiveFragment.this.canShowAnchorInfoNotice.set(true);
                if (TomatoLiveFragment.this.anchorInfoNoticeQueue == null) {
                    return;
                }
                if (TomatoLiveFragment.this.anchorInfoNoticeQueue.isEmpty()) {
                    TomatoLiveFragment.this.mLivePusherInfoView.hideCharmNoticeView();
                } else {
                    TomatoLiveFragment.this.sendWorkHandlerEmptyMessage(10011);
                }
            }

            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                TomatoLiveFragment.this.canShowAnchorInfoNotice.set(true);
                if (TomatoLiveFragment.this.anchorInfoNoticeQueue == null) {
                    return;
                }
                if (TomatoLiveFragment.this.anchorInfoNoticeQueue.isEmpty()) {
                    TomatoLiveFragment.this.mLivePusherInfoView.hideCharmNoticeView();
                } else {
                    TomatoLiveFragment.this.sendWorkHandlerEmptyMessage(10011);
                }
            }
        });
        this.mLivePusherInfoView.setSysNoticeAnimListener(new SimpleAnimatorListener() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.7
            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                TomatoLiveFragment.this.canShowSysNotice.set(false);
            }

            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                TomatoLiveFragment.this.canShowSysNotice.set(true);
                if (TomatoLiveFragment.this.sysNoticeQueue == null) {
                    return;
                }
                if (TomatoLiveFragment.this.sysNoticeQueue.isEmpty()) {
                    TomatoLiveFragment.this.mLivePusherInfoView.hideSysNoticeView();
                } else {
                    TomatoLiveFragment.this.sendWorkHandlerEmptyMessage(10005);
                }
            }

            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                TomatoLiveFragment.this.canShowSysNotice.set(true);
                if (TomatoLiveFragment.this.sysNoticeQueue == null) {
                    return;
                }
                if (TomatoLiveFragment.this.sysNoticeQueue.isEmpty()) {
                    TomatoLiveFragment.this.mLivePusherInfoView.hideSysNoticeView();
                } else {
                    TomatoLiveFragment.this.sendWorkHandlerEmptyMessage(10005);
                }
            }
        });
        this.mLivePusherInfoView.setLuckNoticeAnimListener(new SimpleAnimatorListener() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.8
            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                TomatoLiveFragment.this.canShowLuckNotice.set(false);
            }

            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                TomatoLiveFragment.this.canShowLuckNotice.set(true);
                if (TomatoLiveFragment.this.luckNoticeQueue == null) {
                    return;
                }
                if (TomatoLiveFragment.this.luckNoticeQueue.isEmpty()) {
                    TomatoLiveFragment.this.mLivePusherInfoView.hideLuckNoticeView();
                } else {
                    TomatoLiveFragment.this.sendWorkHandlerEmptyMessage(ConstantUtils.SYS_LUCK_HIT);
                }
            }

            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                TomatoLiveFragment.this.canShowLuckNotice.set(true);
                if (TomatoLiveFragment.this.luckNoticeQueue == null) {
                    return;
                }
                if (TomatoLiveFragment.this.luckNoticeQueue.isEmpty()) {
                    TomatoLiveFragment.this.mLivePusherInfoView.hideLuckNoticeView();
                } else {
                    TomatoLiveFragment.this.sendWorkHandlerEmptyMessage(ConstantUtils.SYS_LUCK_HIT);
                }
            }
        });
        this.mLivePusherInfoView.setGameNoticeAnimListener(new SimpleAnimatorListener() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.9
            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                TomatoLiveFragment.this.canShowGameNotice.set(false);
            }

            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                TomatoLiveFragment.this.canShowGameNotice.set(true);
                if (TomatoLiveFragment.this.gameNoticeQueue == null) {
                    return;
                }
                if (TomatoLiveFragment.this.gameNoticeQueue.isEmpty()) {
                    TomatoLiveFragment.this.mLivePusherInfoView.hideGameNoticeView();
                } else {
                    TomatoLiveFragment.this.sendWorkHandlerEmptyMessage(ConstantUtils.GAME_NOTICE);
                }
            }

            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                TomatoLiveFragment.this.canShowGameNotice.set(true);
                if (TomatoLiveFragment.this.gameNoticeQueue == null) {
                    return;
                }
                if (TomatoLiveFragment.this.gameNoticeQueue.isEmpty()) {
                    TomatoLiveFragment.this.mLivePusherInfoView.hideGameNoticeView();
                } else {
                    TomatoLiveFragment.this.sendWorkHandlerEmptyMessage(ConstantUtils.GAME_NOTICE);
                }
            }
        });
        this.mLivePusherInfoView.initLivePusherInfoCallback(2, getChildFragmentManager(), new SimpleLivePusherInfoCallback() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.10
            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleLivePusherInfoCallback, com.tomatolive.library.ui.interfaces.OnLivePusherInfoCallback
            public void onClickAnchorAvatarListener(View view2) {
                if (!TomatoLiveFragment.this.isStartGetAnchorInfo) {
                    ((TomatoLivePresenter) ((BaseFragment) TomatoLiveFragment.this).mPresenter).getAnchorInfo(TomatoLiveFragment.this.anchorId);
                    TomatoLiveFragment.this.isStartGetAnchorInfo = true;
                }
            }

            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleLivePusherInfoCallback, com.tomatolive.library.ui.interfaces.OnLivePusherInfoCallback
            public void onClickGiftNoticeListener(View view2) {
                TomatoLiveFragment tomatoLiveFragment = TomatoLiveFragment.this;
                tomatoLiveFragment.startActivityById(tomatoLiveFragment.giftNoticeLiveId);
            }

            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleLivePusherInfoCallback, com.tomatolive.library.ui.interfaces.OnLivePusherInfoCallback
            public void onClickAnchorInfoNoticeListener(View view2) {
                if (TomatoLiveFragment.this.curAnchorInfoNoticeEntity != null) {
                    if (TextUtils.equals(TomatoLiveFragment.this.curAnchorInfoNoticeEntity.type, ConnectSocketParams.RESULT_DATA_ANCHOR_OPEN)) {
                        ((TomatoLivePresenter) ((BaseFragment) TomatoLiveFragment.this).mPresenter).updateStartLiveNoticeCount(TomatoLiveFragment.this.curAnchorInfoNoticeEntity.forwardLiveId);
                    }
                    TomatoLiveFragment tomatoLiveFragment = TomatoLiveFragment.this;
                    tomatoLiveFragment.startActivityById(tomatoLiveFragment.curAnchorInfoNoticeEntity.forwardLiveId);
                }
            }

            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleLivePusherInfoCallback, com.tomatolive.library.ui.interfaces.OnLivePusherInfoCallback
            public void onClickSysNoticeListener(View view2) {
                if (TomatoLiveFragment.this.tempSysNoticeResultData != null) {
                    String str = TomatoLiveFragment.this.tempSysNoticeResultData.sysNoticeType;
                    char c = 65535;
                    switch (str.hashCode()) {
                        case -1603387347:
                            if (str.equals(ConnectSocketParams.MESSAGE_OPEN_NOBILITY_BROADCAST_TYPE)) {
                                c = 2;
                                break;
                            }
                            break;
                        case -941691210:
                            if (str.equals(ConnectSocketParams.MESSAGE_UNIVERSAL_BROADCAST_TYPE)) {
                                c = 1;
                                break;
                            }
                            break;
                        case -370196576:
                            if (str.equals(ConnectSocketParams.MESSAGE_GENERAL_FLUTTERSCREEN_BROADCAST_TYPE)) {
                                c = 3;
                                break;
                            }
                            break;
                        case 395254178:
                            if (str.equals(ConnectSocketParams.MESSAGE_NOBILITY_TRUMPET_BROADCAST_TYPE)) {
                                c = 0;
                                break;
                            }
                            break;
                    }
                    if (c == 0) {
                        TomatoLiveFragment.this.trumpetNoticeClick();
                    } else if (c == 1) {
                        TomatoLiveFragment.this.sysNoticeClick();
                    } else if (c == 2) {
                        TomatoLiveFragment.this.nobilityNoticeClick();
                    } else if (c == 3) {
                        TomatoLiveFragment.this.generalNoticeClick();
                    }
                }
            }

            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleLivePusherInfoCallback, com.tomatolive.library.ui.interfaces.OnLivePusherInfoCallback
            public void onClickLuckNoticeListener(View view2) {
                TomatoLiveFragment tomatoLiveFragment = TomatoLiveFragment.this;
                tomatoLiveFragment.startActivityById(tomatoLiveFragment.luckNoticeLiveId);
            }

            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleLivePusherInfoCallback, com.tomatolive.library.ui.interfaces.OnLivePusherInfoCallback
            public void onClickGameNoticeListener(View view2) {
                ComponentsEntity localCacheComponentsByGameId;
                if (TomatoLiveFragment.this.curGameNoticeEntity != null && (localCacheComponentsByGameId = CacheUtils.getLocalCacheComponentsByGameId(TomatoLiveFragment.this.curGameNoticeEntity.gameId)) != null) {
                    TomatoLiveFragment.this.showComponentsWebViewDialog(true, localCacheComponentsByGameId);
                }
            }

            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleLivePusherInfoCallback, com.tomatolive.library.ui.interfaces.OnLivePusherInfoCallback
            public void onFollowAnchorListener(View view2) {
                TomatoLiveFragment tomatoLiveFragment = TomatoLiveFragment.this;
                tomatoLiveFragment.attentionAnchorAction(view2, tomatoLiveFragment.anchorId);
            }

            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleLivePusherInfoCallback, com.tomatolive.library.ui.interfaces.OnLivePusherInfoCallback
            public void onClickUserAvatarListener(UserEntity userEntity) {
                TomatoLiveFragment.this.showUserCard(userEntity);
            }

            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleLivePusherInfoCallback, com.tomatolive.library.ui.interfaces.OnLivePusherInfoCallback
            public void onClickAdBannerListener(BannerEntity bannerEntity) {
                TomatoLiveFragment.this.onAdBannerClick(bannerEntity);
            }

            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleLivePusherInfoCallback, com.tomatolive.library.ui.interfaces.OnLivePusherInfoCallback
            public void onNobilityOpenListener() {
                TomatoLiveFragment.this.toNobilityOpenActivity();
            }

            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleLivePusherInfoCallback, com.tomatolive.library.ui.interfaces.OnLivePusherInfoCallback
            public void onClickGuardListener(GuardItemEntity guardItemEntity) {
                super.onClickGuardListener(guardItemEntity);
                TomatoLiveFragment.this.showGuardListDialog(guardItemEntity);
            }

            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleLivePusherInfoCallback, com.tomatolive.library.ui.interfaces.OnLivePusherInfoCallback
            public void onClickAudienceListener(View view2) {
                super.onClickAudienceListener(view2);
                TomatoLiveFragment.this.showPayLiveEvaluationDialog();
            }

            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleLivePusherInfoCallback, com.tomatolive.library.ui.interfaces.OnLivePusherInfoCallback
            public void onClickNoticeListener(View view2) {
                super.onClickNoticeListener(view2);
                TomatoLiveFragment.this.showLinkNoticeManageDialog();
            }
        });
        RxViewUtils.getInstance().throttleFirst(this.ivMore, 500, new RxViewUtils.RxViewAction() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$bfVqRPtF-fv6_8fBtIyA8KMCpYE
            @Override // com.tomatolive.library.utils.RxViewUtils.RxViewAction
            public final void action(Object obj) {
                TomatoLiveFragment.this.lambda$initListener$1$TomatoLiveFragment(obj);
            }
        });
        RxViewUtils.getInstance().throttleFirst(this.giftButton, 500, new RxViewUtils.RxViewAction() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$hCEW14henNP7gGJw28rO3QhboAE
            @Override // com.tomatolive.library.utils.RxViewUtils.RxViewAction
            public final void action(Object obj) {
                TomatoLiveFragment.this.lambda$initListener$2$TomatoLiveFragment(obj);
            }
        });
        RxViewUtils.getInstance().throttleFirst(this.ivClosed, 500, new RxViewUtils.RxViewAction() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$5MaLqCGJZmamXWp004hacnE8PPQ
            @Override // com.tomatolive.library.utils.RxViewUtils.RxViewAction
            public final void action(Object obj) {
                TomatoLiveFragment.this.lambda$initListener$3$TomatoLiveFragment(obj);
            }
        });
        RxViewUtils.getInstance().throttleFirst(this.ivRecommendComponents, 500, new RxViewUtils.RxViewAction() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$93c9oSRzIx6IVSC-zFl0jxQpEck
            @Override // com.tomatolive.library.utils.RxViewUtils.RxViewAction
            public final void action(Object obj) {
                TomatoLiveFragment.this.lambda$initListener$4$TomatoLiveFragment(obj);
            }
        });
        RxViewUtils.getInstance().throttleFirst(this.ivComponentsView, 500, new RxViewUtils.RxViewAction() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$ZnXUyTmxO2qhXotB8j37IOH3nFs
            @Override // com.tomatolive.library.utils.RxViewUtils.RxViewAction
            public final void action(Object obj) {
                TomatoLiveFragment.this.lambda$initListener$5$TomatoLiveFragment(obj);
            }
        });
        RxViewUtils.getInstance().throttleFirst(this.tvInput, 500, new RxViewUtils.RxViewAction() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$kL-YvYsfsODIKMOkPpiCWrfS69s
            @Override // com.tomatolive.library.utils.RxViewUtils.RxViewAction
            public final void action(Object obj) {
                TomatoLiveFragment.this.lambda$initListener$6$TomatoLiveFragment(obj);
            }
        });
        this.mInputTextMsgDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$Rmys28pvkmpzh9tSCWrKjgCxeEI
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                TomatoLiveFragment.this.lambda$initListener$7$TomatoLiveFragment(dialogInterface);
            }
        });
        this.mLiveLoadingView.setOnLiveLoadingListener(new LiveLoadingView.OnLiveLoadingListener() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.12
            @Override // com.tomatolive.library.ui.view.custom.LiveLoadingView.OnLiveLoadingListener
            public void onReloadClickListener(int i) {
                if (i != 1) {
                    if (i == 2) {
                        TomatoLiveFragment.this.changeLineReloadLoading(0);
                    }
                } else if (NetUtils.getNetWorkState() == -1) {
                    TomatoLiveFragment tomatoLiveFragment = TomatoLiveFragment.this;
                    tomatoLiveFragment.showToast(tomatoLiveFragment.getResources().getString(R$string.fq_text_no_network));
                } else {
                    if (TomatoLiveFragment.this.isVideoRoomType()) {
                        TomatoLiveFragment.this.showLoadingAnim();
                    }
                    TomatoLiveFragment.this.isStartGetRoomInfo = true;
                    TomatoLiveFragment.this.pullStreamUrl = "";
                    TomatoLiveFragment.this.sendLiveInitInfoRequest();
                }
            }

            @Override // com.tomatolive.library.ui.view.custom.LiveLoadingView.OnLiveLoadingListener
            public void onChangeLineClickListener(int i) {
                if (i == 1) {
                    TomatoLiveFragment.this.changeLineReloadLoading(0);
                } else if (i == 2) {
                    TomatoLiveFragment.this.changeLineReloadLoading(1);
                } else if (i == 3) {
                    TomatoLiveFragment.this.changeLineReloadLoading(2);
                }
            }
        });
        this.liveAnimationView.setAnimationCallback(new SimpleSVGACallBack() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.13
            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleSVGACallBack, com.opensource.svgaplayer.SVGACallback
            public void onFinished() {
                super.onFinished();
                TomatoLiveFragment.this.liveAnimationView.setGiftAnimViewVisibility(4);
                TomatoLiveFragment.this.wsManagerNotifyBigAnim();
            }
        }, new SimpleSVGACallBack() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.14
            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleSVGACallBack, com.opensource.svgaplayer.SVGACallback
            public void onFinished() {
                super.onFinished();
                TomatoLiveFragment.this.liveAnimationView.setGuardEnterAnimViewVisibility(4);
                TomatoLiveFragment.this.canShowGuardEnterMsg.set(true);
            }
        }, new LiveAnimationView.OnLeftGiftCallback() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.15
            @Override // com.tomatolive.library.ui.view.custom.LiveAnimationView.OnLeftGiftCallback
            public void onLeftGiftDeleteListener(GiftAnimModel giftAnimModel) {
                if (!TextUtils.equals(giftAnimModel.getSendUserId(), TomatoLiveFragment.this.myUserInfoEntity.getUserId())) {
                    return;
                }
                if (giftAnimModel.isProp) {
                    ((GiftIndexEntity) TomatoLiveFragment.this.myPropIndexMap.get(giftAnimModel.getGiftId())).countDownStartTime = System.currentTimeMillis();
                    return;
                }
                ((GiftIndexEntity) TomatoLiveFragment.this.myGiftIndexMap.get(giftAnimModel.getGiftId())).countDownStartTime = System.currentTimeMillis();
            }

            @Override // com.tomatolive.library.ui.view.custom.LiveAnimationView.OnLeftGiftCallback
            public void onLeftGiftClickListener(GiftAnimModel giftAnimModel) {
                TomatoLiveFragment.this.showUserCard(AppUtils.formatUserEntity(giftAnimModel));
            }
        }, new SimpleSVGACallBack() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.16
            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleSVGACallBack, com.opensource.svgaplayer.SVGACallback
            public void onFinished() {
                super.onFinished();
                TomatoLiveFragment.this.carFullAnimFinish.set(true);
            }
        });
        this.mLiveChatMsgView.setOnChatMsgItemClickListener(new ChatMsgListAdapter.OnItemClickListener() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.17
            @Override // com.tomatolive.library.ui.adapter.ChatMsgListAdapter.OnItemClickListener
            public void onItemTextClick(Object obj) {
            }

            @Override // com.tomatolive.library.ui.adapter.ChatMsgListAdapter.OnItemClickListener
            public void onItemClick(ChatEntity chatEntity) {
                if (AppUtils.isShowUserAvatarDialog(chatEntity)) {
                    TomatoLiveFragment.this.showUserCard(AppUtils.formatUserEntity(chatEntity));
                    return;
                }
                switch (chatEntity.getMsgType()) {
                    case 16:
                        TomatoLiveFragment.this.showComponentsWebViewDialog(true, CacheUtils.getLocalCacheComponentsByGameId(chatEntity.getPropId()));
                        return;
                    case 17:
                        TomatoLiveFragment.this.toNobilityOpenActivity();
                        return;
                    case 18:
                        if (!AppUtils.isAttentionAnchor(TomatoLiveFragment.this.anchorId)) {
                            TomatoLiveFragment tomatoLiveFragment = TomatoLiveFragment.this;
                            tomatoLiveFragment.attentionAnchorAction(true, tomatoLiveFragment.anchorId);
                            return;
                        }
                        return;
                    case 19:
                        TomatoLiveFragment.this.showLotteryDialog();
                        return;
                    case 20:
                        TomatoLiveFragment.this.trumpetNoticeClick();
                        return;
                    case 21:
                        TomatoLiveFragment.this.sysNoticeClick();
                        return;
                    default:
                        return;
                }
            }
        });
        this.mLiveEndInfoView.setLiveEndClickListener(new LiveEndInfoView.LiveEndClickListener() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.18
            @Override // com.tomatolive.library.ui.view.custom.LiveEndInfoView.LiveEndClickListener
            public void onAttentionClick(View view2) {
                TomatoLiveFragment tomatoLiveFragment = TomatoLiveFragment.this;
                tomatoLiveFragment.attentionAnchorAction(view2, tomatoLiveFragment.anchorId);
            }

            @Override // com.tomatolive.library.ui.view.custom.LiveEndInfoView.LiveEndClickListener
            public void onGoHomeClick() {
                TomatoLiveFragment.this.onFinishActivity();
            }

            @Override // com.tomatolive.library.ui.view.custom.LiveEndInfoView.LiveEndClickListener
            public void onNavBackClick() {
                TomatoLiveFragment.this.setViewPagerScrollEnable(true);
                TomatoLiveFragment.this.mPKInfoView.onRelease();
                TomatoLiveFragment.this.showContentView(256, true);
                if (!TomatoLiveFragment.this.isLiving() && TomatoLiveFragment.this.liveListItemEntity != null) {
                    TomatoLiveFragment.this.goToLive();
                }
            }
        });
        this.mGiftBoxView.setOnSendGiftBoxMsgListener(new GiftBoxView.OnSendGiftBoxMsgListener() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.19
            @Override // com.tomatolive.library.ui.view.custom.GiftBoxView.OnSendGiftBoxMsgListener
            public void onSendGiftBoxMsg(GiftBoxEntity giftBoxEntity) {
                if (TomatoLiveFragment.this.wsManager != null && TomatoLiveFragment.this.wsManager.getSocketStatus() == WsStatus.CONNECT_SUCCESS) {
                    TomatoLiveFragment.this.wsManager.sendGrabGiftBoxMessage(MessageHelper.convertToGrabGiftBoxMsg(giftBoxEntity.giftBoxUniqueCode));
                }
            }

            @Override // com.tomatolive.library.ui.view.custom.GiftBoxView.OnSendGiftBoxMsgListener
            public void onShowDialog(GiftBoxEntity giftBoxEntity) {
                GiftBoxPresenterDialog.newInstance(giftBoxEntity.presenterAvatar, giftBoxEntity.presenterName).show(TomatoLiveFragment.this.getChildFragmentManager());
            }
        });
        this.mLiveAdBannerBottomView.setOnRefreshTaskListener(new TaskBoxView.OnRefreshTaskListener() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.20
            @Override // com.tomatolive.library.ui.view.custom.TaskBoxView.OnRefreshTaskListener
            public void onRefreshTask(TaskBoxEntity taskBoxEntity) {
                TomatoLiveFragment.this.mTaskBottomDialog.updateSingleData(taskBoxEntity);
            }

            @Override // com.tomatolive.library.ui.view.custom.TaskBoxView.OnRefreshTaskListener
            public void onShowDialog() {
                if (TomatoLiveFragment.this.isConsumptionPermissionUserToLogin() && TomatoLiveFragment.this.mTaskBottomDialog != null && !TomatoLiveFragment.this.mTaskBottomDialog.isAdded()) {
                    TomatoLiveFragment.this.mTaskBottomDialog.show(TomatoLiveFragment.this.getChildFragmentManager());
                }
            }

            @Override // com.tomatolive.library.ui.view.custom.TaskBoxView.OnRefreshTaskListener
            public void onTaskComplete(TaskBoxEntity taskBoxEntity) {
                if (TomatoLiveFragment.this.isSocketError) {
                    TomatoLiveFragment.this.mLiveAdBannerBottomView.releaseForTaskBox();
                    TomatoLiveFragment.this.isTaskSocket = true;
                    return;
                }
                TomatoLiveFragment.this.isTaskSocket = false;
                if (TomatoLiveFragment.this.isLiving()) {
                    ((TomatoLivePresenter) ((BaseFragment) TomatoLiveFragment.this).mPresenter).changeTaskState(taskBoxEntity);
                }
            }
        });
        GiftBackpackDialog giftBackpackDialog = this.giftBottomDialog;
        if (giftBackpackDialog != null) {
            giftBackpackDialog.setOnDismissListener(new BaseRxDialogFragment.DialogDismissListener() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$_V5TXXya2RaStIuFKDPSOR87G4o
                @Override // com.tomatolive.library.ui.view.dialog.base.BaseRxDialogFragment.DialogDismissListener
                public final void onDialogDismiss(BaseRxDialogFragment baseRxDialogFragment) {
                    TomatoLiveFragment.this.lambda$initListener$8$TomatoLiveFragment(baseRxDialogFragment);
                }
            });
        }
        this.ivComponentsView.setOnLotteryBoomEndCallback(new OnLotteryBoomCallback() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$9p8zNY6UAgO9EpAkopq6zc8RDp0
            @Override // com.tomatolive.library.ui.interfaces.OnLotteryBoomCallback
            public final void onBoomCountDownEnd() {
                TomatoLiveFragment.this.lambda$initListener$9$TomatoLiveFragment();
            }
        });
        this.ivRecommendComponents.setOnLotteryBoomEndCallback(new OnLotteryBoomCallback() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$vKa5jggIKiLiu-4oejVTQGd7QPo
            @Override // com.tomatolive.library.ui.interfaces.OnLotteryBoomCallback
            public final void onBoomCountDownEnd() {
                TomatoLiveFragment.this.lambda$initListener$10$TomatoLiveFragment();
            }
        });
        this.mLiveAdBannerBottomView.setOnAdBannerClickListener(new OnLiveAdBannerClickListener() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.21
            @Override // com.tomatolive.library.ui.interfaces.OnLiveAdBannerClickListener
            public void onAdBannerClickListener(BannerEntity bannerEntity) {
                TomatoLiveFragment.this.onAdBannerClick(bannerEntity);
            }

            @Override // com.tomatolive.library.ui.interfaces.OnLiveAdBannerClickListener
            public void onYYLinkWindowClickListener(YYLinkApplyEntity yYLinkApplyEntity) {
                if (yYLinkApplyEntity != null && AppUtils.isCurrentLoginUser(yYLinkApplyEntity.userId)) {
                    TomatoLiveFragment.this.showLinkVoiceApplyDetailDialog(false);
                }
            }
        });
        this.livePayEnterView.setOnPayLiveEnterCallback(new SimplePayLiveCallback() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.22
            @Override // com.tomatolive.library.ui.interfaces.impl.SimplePayLiveCallback, com.tomatolive.library.ui.interfaces.OnPayLiveCallback
            public void onPayExitClickListener() {
                TomatoLiveFragment.this.onFinishActivity();
            }

            @Override // com.tomatolive.library.ui.interfaces.impl.SimplePayLiveCallback, com.tomatolive.library.ui.interfaces.OnPayLiveCallback
            public void onPayEnterClickListener(View view2) {
                if (TomatoLiveFragment.this.isConsumptionPermissionUser()) {
                    TomatoLiveFragment.this.livePayEnterView.onRelease();
                    TomatoLiveFragment.this.sendLiveInitInfoRequest(true, true, true);
                    return;
                }
                AppUtils.onLoginListener(((BaseFragment) TomatoLiveFragment.this).mContext);
            }
        });
        this.mPKInfoView.setOnPkViewListener(new OnPkViewListener() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.23
            @Override // com.tomatolive.library.ui.interfaces.OnPkViewListener
            public void onReadyPK(View view2) {
            }

            @Override // com.tomatolive.library.ui.interfaces.OnPkViewListener
            public void onAttentionAnchor(String str, View view2) {
                if (TomatoLiveFragment.this.isConsumptionPermissionUserToLogin()) {
                    ((TomatoLivePresenter) ((BaseFragment) TomatoLiveFragment.this).mPresenter).attentionAnchor(str, 1);
                    TomatoLiveFragment.this.showToast(R$string.fq_text_attention_success);
                    DBUtils.attentionAnchor(str, true);
                    view2.setVisibility(4);
                }
            }

            @Override // com.tomatolive.library.ui.interfaces.OnPkViewListener
            public void onEnterLiveRoom(String str) {
                TomatoLiveFragment.this.startActivityById(str);
            }

            @Override // com.tomatolive.library.ui.interfaces.OnPkViewListener
            public void onShowPKRanking() {
                TomatoLiveFragment.this.showPKRankDialog();
            }

            @Override // com.tomatolive.library.ui.interfaces.OnPkViewListener
            public void onPkCountDownComplete() {
                TomatoLiveFragment.this.mPKTimerDisposable = Observable.timer(30L, TimeUnit.SECONDS, AndroidSchedulers.mainThread()).subscribe(new Consumer<Long>() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.23.1
                    public void accept(Long l) throws Exception {
                        if (TomatoLiveFragment.this.linkMicPKType.get() != 281 || TomatoLiveFragment.this.linkMicPKType.get() != 288) {
                            ((TomatoLivePresenter) ((BaseFragment) TomatoLiveFragment.this).mPresenter).onGetFP(TomatoLiveFragment.this.liveId, TomatoLiveFragment.this.liveItemEntity.isPKEnd(), true);
                        }
                    }
                });
                ((TomatoLivePresenter) ((BaseFragment) TomatoLiveFragment.this).mPresenter).compositeDisposableAdd(TomatoLiveFragment.this.mPKTimerDisposable);
            }
        });
        this.mLiveAdBannerBottomView.setOnInteractWindowClickListener(new TopBannerUtils.InteractWindowListener() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.24
            @Override // com.tomatolive.library.ui.view.widget.bgabanner.TopBannerUtils.InteractWindowListener
            public void onClick(View view2) {
                if (view2 instanceof HdLotteryWindowView) {
                    TomatoLiveFragment.this.showHdLotteryDrawDialog();
                }
                if (view2 instanceof QMNoticeWindow) {
                    TomatoLiveFragment.this.mLiveAdBannerBottomView.hideRedPoint();
                    TomatoLiveFragment.this.showQMInteractTaskListDialog(null);
                }
            }

            @Override // com.tomatolive.library.ui.view.widget.bgabanner.TopBannerUtils.InteractWindowListener
            public void onDelete(View view2) {
                if (view2 instanceof HdLotteryWindowView) {
                    if (TomatoLiveFragment.this.hdLotteryDrawingDialog != null) {
                        TomatoLiveFragment.this.hdLotteryDrawingDialog.onReleaseData();
                    }
                    TomatoLiveFragment.this.mLiveAdBannerBottomView.onDeleteHdLotteryWindowView();
                }
            }
        });
        RxViewUtils.getInstance().throttleFirst(this.ivYYLink, 500, new RxViewUtils.RxViewAction() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$Bmv7nUKBbL0pc79VPR5u5XqZZIg
            @Override // com.tomatolive.library.utils.RxViewUtils.RxViewAction
            public final void action(Object obj) {
                TomatoLiveFragment.this.lambda$initListener$11$TomatoLiveFragment(obj);
            }
        });
        this.yyLinkSeatListView.setLinkCallback(new SimpleYYLinkCallback() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.25
            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleYYLinkCallback, com.tomatolive.library.ui.interfaces.YYLinkCallback
            public void onClickLinkRTCUserListener(int i, YYLinkApplyEntity yYLinkApplyEntity) {
                super.onClickLinkRTCUserListener(i, yYLinkApplyEntity);
                if (i != 4) {
                    TomatoLiveFragment.this.showLinkActionMenuDialog(yYLinkApplyEntity);
                }
            }
        });
    }

    public /* synthetic */ void lambda$initListener$1$TomatoLiveFragment(Object obj) {
        showLiveMoreDialog();
    }

    public /* synthetic */ void lambda$initListener$2$TomatoLiveFragment(Object obj) {
        showGiftPanel();
    }

    public /* synthetic */ void lambda$initListener$3$TomatoLiveFragment(Object obj) {
        if (this.isRTCStream) {
            showLinkUserDisconnectLinkDialog(new View.OnClickListener() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.11
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ((TomatoLivePresenter) ((BaseFragment) TomatoLiveFragment.this).mPresenter).onSendUserDisconnectLinkRequest(TomatoLiveFragment.this.isVoiceRoomType(), TomatoLiveFragment.this.liveId, TomatoLiveFragment.this.liveCount, null);
                    TomatoLiveFragment.this.onFinishActivity();
                }
            });
        } else {
            onFinishActivity();
        }
    }

    public /* synthetic */ void lambda$initListener$4$TomatoLiveFragment(Object obj) {
        ComponentsEntity componentsEntity = this.cacheRecommendComponents;
        if (componentsEntity == null) {
            return;
        }
        if (componentsEntity.isCacheLotteryComponents()) {
            showLotteryDialog();
        } else {
            showComponentsWebViewDialog(true, this.cacheRecommendComponents);
        }
    }

    public /* synthetic */ void lambda$initListener$5$TomatoLiveFragment(Object obj) {
        showComponentsDialog();
    }

    public /* synthetic */ void lambda$initListener$6$TomatoLiveFragment(Object obj) {
        showChatFrames();
    }

    public /* synthetic */ void lambda$initListener$7$TomatoLiveFragment(DialogInterface dialogInterface) {
        moveUpViews(false);
    }

    public /* synthetic */ void lambda$initListener$8$TomatoLiveFragment(BaseRxDialogFragment baseRxDialogFragment) {
        if (this.isLotteryDialogFlag) {
            showDialogFragment(this.mLotteryDialog);
        }
    }

    public /* synthetic */ void lambda$initListener$9$TomatoLiveFragment() {
        if (AppUtils.isEnableTurntable()) {
            ((TomatoLivePresenter) this.mPresenter).getBoomStatus(this.liveId);
        }
    }

    public /* synthetic */ void lambda$initListener$10$TomatoLiveFragment() {
        if (AppUtils.isEnableTurntable()) {
            ((TomatoLivePresenter) this.mPresenter).getBoomStatus(this.liveId);
        }
    }

    public /* synthetic */ void lambda$initListener$11$TomatoLiveFragment(Object obj) {
        showLinkVoiceApplyDetailDialog(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void generalNoticeClick() {
        if (TextUtils.equals("recommend", this.tempSysNoticeResultData.type) && TextUtils.equals(this.tempSysNoticeResultData.clickEvent, ConstantUtils.SOCKET_MSG_CLICK_EVENT_LIVE)) {
            noticeClickToActivity(this.tempSysNoticeResultData.forwardLiveId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nobilityNoticeClick() {
        if (AppUtils.highThanBoJue(this.tempSysNoticeResultData.nobilityType) && TextUtils.equals(this.tempSysNoticeResultData.clickEvent, ConstantUtils.SOCKET_MSG_CLICK_EVENT_LIVE)) {
            noticeClickToActivity(this.tempSysNoticeResultData.forwardLiveId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trumpetNoticeClick() {
        SocketMessageEvent.ResultData resultData = this.tempSysNoticeResultData;
        if (resultData != null) {
            ((TomatoLivePresenter) this.mPresenter).updateTrumpetClickCount(resultData.trumpetId);
            noticeClickToActivity(this.tempSysNoticeResultData.liveId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sysNoticeClick() {
        SocketMessageEvent.ResultData resultData = this.tempSysNoticeResultData;
        if (resultData != null) {
            String str = resultData.id;
            String str2 = resultData.clickEvent;
            String str3 = resultData.forwardText;
            char c = 65535;
            int hashCode = str2.hashCode();
            if (hashCode != -370076372) {
                if (hashCode == -289024721 && str2.equals(ConstantUtils.SOCKET_MSG_CLICK_EVENT_URL)) {
                    c = 1;
                }
            } else if (str2.equals(ConstantUtils.SOCKET_MSG_CLICK_EVENT_LIVE)) {
                c = 0;
            }
            if (c != 0) {
                if (c == 1) {
                    try {
                        WebViewDialog.newInstance("    ", str3).show(getChildFragmentManager());
                        ((TomatoLivePresenter) this.mPresenter).getBroadcastClick(str);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
            }
            ((TomatoLivePresenter) this.mPresenter).getBroadcastClick(str);
            noticeClickToActivity(str3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void goToLive() {
        if (SysConfigInfoManager.getInstance().isEnableLiveGuide()) {
            this.showGuideRating = false;
            setViewPagerScrollEnable(false);
            if (this.mLiveGuideView == null) {
                this.mLiveGuideView = this.mLiveGuideViewVs.inflate();
            }
            this.mLiveGuideView.findViewById(R$id.iv_know).setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$vGJR1cDoW9mad7Km8vCUFpgiQY0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TomatoLiveFragment.this.lambda$goToLive$12$TomatoLiveFragment(view);
                }
            });
        } else {
            setViewPagerScrollEnable(true);
        }
        initWatermarkConfig();
        if (this.liveItemEntity.isVoiceRoomType()) {
            this.ivYYLinkBgCover.setVisibility(0);
            GlideUtils.loadImage(this.mContext, this.ivYYLinkBgCover, this.liveItemEntity.backgroundUrl, R$drawable.fq_ic_yy_link_live_bg);
            setViewPagerScrollEnable(false);
            this.ivYYLink.setVisibility(0);
            this.mLivePusherInfoView.setLiveAdBannerViewVisibility(false);
            initSeatData();
            ((TomatoLivePresenter) this.mPresenter).onSendLinkNoticeRequest(1L, this.liveId, new ResultCallBack<YYNoticeEntity>() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.26
                @Override // com.tomatolive.library.http.ResultCallBack
                public void onError(int i, String str) {
                }

                public void onSuccess(YYNoticeEntity yYNoticeEntity) {
                    TomatoLiveFragment.this.mLivePusherInfoView.setLinkNoticeContent(true, yYNoticeEntity == null ? null : yYNoticeEntity.content);
                }
            });
        } else {
            this.ivYYLink.setVisibility(8);
            this.ivYYLinkBgCover.setVisibility(4);
            this.yyLinkSeatListView.setVisibility(4);
            setViewPagerScrollEnable(true);
            this.mLivePusherInfoView.setLiveAdBannerViewVisibility(true);
            ((TomatoLivePresenter) this.mPresenter).onSendVideoLinkDetailRequest(3L, this.liveId, this.liveCount, new ResultCallBack<YYLinkApplyEntity>() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.27
                @Override // com.tomatolive.library.http.ResultCallBack
                public void onError(int i, String str) {
                }

                public void onSuccess(YYLinkApplyEntity yYLinkApplyEntity) {
                    if (yYLinkApplyEntity != null && !TextUtils.isEmpty(yYLinkApplyEntity.userId)) {
                        yYLinkApplyEntity.status = "1";
                        TomatoLiveFragment.this.mLiveAdBannerBottomView.showYYSmallWindow(yYLinkApplyEntity);
                    }
                }
            });
        }
        if (this.liveItemEntity.isPKLiveRoom()) {
            this.mLivePusherInfoView.setLiveAdBannerViewVisibility(false);
            GlideUtils.loadImage(this.mContext, this.mAnchorCoverImg, R$drawable.fq_ic_pk_main_bottom_bg);
            adjustPkInfoViewLayout();
            PKInfoView pKInfoView = this.mPKInfoView;
            String str = this.liveId;
            AnchorEntity anchorEntity = this.anchorItemEntity;
            String str2 = anchorEntity.nickname;
            String str3 = anchorEntity.avatar;
            LiveItemEntity liveItemEntity = this.liveItemEntity;
            pKInfoView.showLMSuccessView(str, str2, str3, liveItemEntity.lianmaiTargetAnchorId, liveItemEntity.lianmaiTargetLiveId, liveItemEntity.lianmaiTargetAnchorAvatar, liveItemEntity.lianmaiTargetAnchorName, NumberUtils.string2long(liveItemEntity.pkTimeRemain), NumberUtils.string2long(this.liveItemEntity.pkPunishTime), this.liveItemEntity.isPKStart());
            if (this.liveItemEntity.isPKStart()) {
                ((TomatoLivePresenter) this.mPresenter).onGetFP(this.liveId, this.liveItemEntity.isPKEnd(), false);
            }
        }
        showRecommendComponentsView();
        this.socketUrl = AppUtils.formatLiveSocketUrl(this.liveItemEntity.wsAddress, this.liveId, this.myUserInfoEntity.getUserId(), "2", this.socketEncryptionKey);
        initSocket();
        ((TomatoLivePresenter) this.mPresenter).getCurrentOnlineUserList(this.liveId, AppUtils.getOnlineCountSynInterval());
        ((TomatoLivePresenter) this.mPresenter).getLivePopularity(this.liveId, this.anchorAppId);
        ((TomatoLivePresenter) this.mPresenter).getGiftBoxList(5L, this.liveId);
        sendAdImageRequest();
        ((TomatoLivePresenter) this.mPresenter).setEnterOrLeaveLiveRoomMsg(ConstantUtils.ENTER_TYPE);
        ((TomatoLivePresenter) this.mPresenter).sendUserShowTaskListRequest(5L, this.liveId);
        if (AppUtils.isEnableTurntable()) {
            ((TomatoLivePresenter) this.mPresenter).getBoomStatus(this.liveId);
        }
        ((TomatoLivePresenter) this.mPresenter).onAttentionMsgNotice(new ResultCallBack<Object>() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.28
            @Override // com.tomatolive.library.http.ResultCallBack
            public void onError(int i, String str4) {
            }

            @Override // com.tomatolive.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                if (!AppUtils.isAttentionAnchor(TomatoLiveFragment.this.anchorId)) {
                    ChatEntity chatEntity = new ChatEntity();
                    chatEntity.setUid(UserInfoManager.getInstance().getUserId());
                    chatEntity.setMsgText(TomatoLiveFragment.this.getString(R$string.fq_msg_attention_tips));
                    chatEntity.setMsgType(18);
                    TomatoLiveFragment.this.mLiveChatMsgView.addChatMsg(chatEntity);
                }
            }
        });
        ((TomatoLivePresenter) this.mPresenter).onOpenNobilityMsgNotice(new ResultCallBack<Object>() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.29
            @Override // com.tomatolive.library.http.ResultCallBack
            public void onError(int i, String str4) {
            }

            @Override // com.tomatolive.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                ChatEntity chatEntity = new ChatEntity();
                chatEntity.setMsgText(TomatoLiveFragment.this.getString(AppUtils.isNobilityUser() ? R$string.fq_msg_renew_nobility_tips : R$string.fq_msg_open_nobility_tips));
                chatEntity.setMsgType(17);
                TomatoLiveFragment.this.mLiveChatMsgView.addChatMsg(chatEntity);
            }
        });
    }

    public /* synthetic */ void lambda$goToLive$12$TomatoLiveFragment(View view) {
        this.mLiveGuideView.setVisibility(8);
        SysConfigInfoManager.getInstance().setEnableLiveGuide(false);
        setViewPagerScrollEnable(true);
        this.showGuideRating = true;
        if (SysConfigInfoManager.getInstance().isEnableRatingGuide() && this.isPayLive) {
            this.mLivePusherInfoView.showGuideRating(this.mActivity);
        }
    }

    private void initSeatData() {
        ((TomatoLivePresenter) this.mPresenter).sendSeatListRequest(1L, this.liveId, this.liveCount, new ResultCallBack<List<YYLinkApplyEntity>>() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.30
            public void onSuccess(List<YYLinkApplyEntity> list) {
                TomatoLiveFragment.this.yyLinkSeatListView.setVisibility(0);
                TomatoLiveFragment.this.yyLinkSeatListView.initAudienceSeatData(list);
                TomatoLiveFragment.this.mLivePusherInfoView.updateDanMuMarginTop(ConvertUtils.dp2px(240.0f));
            }

            @Override // com.tomatolive.library.http.ResultCallBack
            public void onError(int i, String str) {
                TomatoLiveFragment.this.yyLinkSeatListView.setVisibility(4);
            }
        });
    }

    private void goToEnd() {
        disconnectVideoLink(false);
        if (isVoiceRoomType()) {
            updateYYLinkIconView(null);
            YYLinkSeatListView yYLinkSeatListView = this.yyLinkSeatListView;
            if (yYLinkSeatListView != null) {
                yYLinkSeatListView.clearSeatInfo();
            }
            YYLikeSeatView yYLikeSeatView = this.yyLikeCountView;
            if (yYLikeSeatView != null) {
                yYLikeSeatView.setVisibility(8);
                this.yyLikeCountView.onRelease();
            }
        }
        dismissDialogs();
        stopPlay();
        this.isLiveEnd = true;
        this.liveStatus = false;
        setAnchorCoverImg();
        showContentView(257, false);
        showLiveLoadingView(4);
        setViewPagerScrollEnable(false);
        this.mLiveEndInfoView.initData(this.lastLiveEndEntity);
    }

    private void startHideTitleTimer(String str) {
        this.mLiveChatMsgView.setLiveTitle(str);
    }

    private void startKickDialogService() {
        AppUtils.startDialogService(this.mContext, KickDialogService.class);
    }

    private void startKickDialogService(String str) {
        AppUtils.startDialogService(this.mContext, KickDialogService.class, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startTokenDialogService() {
        AppUtils.startDialogService(this.mContext, TokenDialogService.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startActivityById(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (TextUtils.equals(str, this.liveId)) {
                showToast(R$string.fq_already_in_room);
                return;
            }
            LiveEntity liveEntity = new LiveEntity();
            liveEntity.liveId = str;
            resetLiveRoom(liveEntity, "2");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showLoadingAnim() {
        showLiveLoadingView(0);
        this.mLiveLoadingView.showLoadingView();
    }

    private void showReloadButton() {
        showLiveLoadingView(0);
        this.mLiveLoadingView.showReloadView(2);
        dismissDialogs();
    }

    private void showRoomInfoReload() {
        this.isShowRetryRoomInfo = true;
        showLiveLoadingView(0);
        this.mLiveLoadingView.showReloadView(1);
    }

    private void hideLoadingAnim() {
        this.mLiveLoadingView.stopLoadingViewAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showLiveLoadingView(int i) {
        this.mLiveLoadingView.setVisibility(i);
        if (i == 4 || i == 8) {
            hideLoadingAnim();
            cancelPullTimeOut();
        }
    }

    private void setAnchorCoverImg() {
        if (this.mAnchorCoverImg.getVisibility() != 0) {
            this.mAnchorCoverImg.setVisibility(0);
        }
        GlideUtils.loadImageBlur(this.mContext, this.mAnchorCoverImg, this.anchorItemEntity.liveCoverUrl, R$drawable.fq_shape_default_cover_bg);
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onGiftListSuccess(List<GiftDownloadItemEntity> list) {
        LiveItemEntity liveItemEntity;
        HdLotteryDrawingDialog hdLotteryDrawingDialog;
        if (this.isGiftListUpdating && (liveItemEntity = this.liveItemEntity) != null && liveItemEntity.isEnableHdLottery() && (hdLotteryDrawingDialog = this.hdLotteryDrawingDialog) != null) {
            hdLotteryDrawingDialog.updateGiftInfo();
        }
        this.isGiftListUpdating = false;
        this.isGetGiftListFail = false;
        this.startGetGiftListInfo = false;
        initGiftDialog(list);
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onGiftListFail() {
        showToast(R$string.fq_gift_fail);
        this.isGetGiftListFail = true;
        this.isGiftListUpdating = false;
        this.startGetGiftListInfo = false;
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onAttentionSuccess() {
        EventBus.getDefault().postSticky(new AttentionEvent());
        EventBus.getDefault().postSticky(new LiveTopAttentionEvent());
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onAnchorInfoSuccess(AnchorEntity anchorEntity) {
        if (anchorEntity != null) {
            anchorEntity.userRole = "1";
            anchorEntity.role = "1";
            if (AppUtils.isNobilityUser(anchorEntity.nobilityType)) {
                this.onUserCardCallback = new UserCardCallback(anchorEntity.userId, true);
                if (this.anchorNobilityAvatarDialog == null) {
                    this.anchorNobilityAvatarDialog = UserNobilityAvatarDialog.newInstance(anchorEntity, this.onUserCardCallback);
                    this.anchorNobilityAvatarDialog.show(getChildFragmentManager());
                } else {
                    this.bundleArgs = new Bundle();
                    this.bundleArgs.putBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, true);
                    this.bundleArgs.putBoolean(ConstantUtils.BUNDLE_VALUE_IMPRESSION, true);
                    this.bundleArgs.putBoolean(ConstantUtils.BUNDLE_VALUE_REPORT, true);
                    this.bundleArgs.putInt("liveType", 2);
                    this.bundleArgs.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
                    this.anchorNobilityAvatarDialog.setArguments(this.bundleArgs);
                    this.anchorNobilityAvatarDialog.setOnUserCardCallback(this.onUserCardCallback);
                    showDialogFragment(this.anchorNobilityAvatarDialog);
                }
                this.isStartGetAnchorInfo = false;
                return;
            }
            this.onUserCardCallback = new UserCardCallback(anchorEntity.userId, true);
            if (this.anchorAvatarDialog == null) {
                this.anchorAvatarDialog = UserNormalAvatarDialog.newInstance(anchorEntity, this.onUserCardCallback);
                this.anchorAvatarDialog.show(getChildFragmentManager());
            } else {
                this.bundleArgs = new Bundle();
                this.bundleArgs.putBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, true);
                this.bundleArgs.putBoolean(ConstantUtils.BUNDLE_VALUE_IMPRESSION, true);
                this.bundleArgs.putBoolean(ConstantUtils.BUNDLE_VALUE_REPORT, true);
                this.bundleArgs.putInt("liveType", 2);
                this.bundleArgs.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
                this.anchorAvatarDialog.setArguments(this.bundleArgs);
                this.anchorAvatarDialog.setOnUserCardCallback(this.onUserCardCallback);
                showDialogFragment(this.anchorAvatarDialog);
            }
            this.isStartGetAnchorInfo = false;
        }
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onAnchorInfoFail() {
        this.isStartGetAnchorInfo = false;
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onUserCardInfoSuccess(UserEntity userEntity) {
        showUserCard(userEntity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getUserBalance(int i) {
        if (!AppUtils.isConsumptionPermissionUser()) {
            this.isFirstGetMyBalanceGift = false;
            this.isFirstGetMyBalanceLottery = false;
            this.myPriceBalance = 0.0d;
            this.myScoreBalance = 0.0d;
            GiftBackpackDialog giftBackpackDialog = this.giftBottomDialog;
            if (giftBackpackDialog != null) {
                giftBackpackDialog.setUserBalance(this.myPriceBalance);
                this.giftBottomDialog.setUserScore(this.myScoreBalance);
            }
            LotteryDialog lotteryDialog = this.mLotteryDialog;
            if (lotteryDialog != null) {
                lotteryDialog.setUserBalance(this.myPriceBalance);
            }
        } else if (i == 0) {
            if (this.isFirstGetMyBalanceGift) {
                this.isFirstGetMyBalanceGift = false;
                this.giftBottomDialog.setUserBalanceTip(R$string.fq_userover_loading);
                ((TomatoLivePresenter) this.mPresenter).getUserOver();
            } else if (this.getUserBalanceFail) {
                this.giftBottomDialog.setUserBalanceTip(R$string.fq_userover_loading);
                ((TomatoLivePresenter) this.mPresenter).getUserOver();
            }
        } else if (i != 1) {
        } else {
            if (this.isFirstGetMyBalanceLottery) {
                this.isFirstGetMyBalanceLottery = false;
                this.mLotteryDialog.setUserBalanceTip(R$string.fq_userover_loading);
                ((TomatoLivePresenter) this.mPresenter).getUserOver();
            } else if (this.getUserBalanceFail) {
                this.mLotteryDialog.setUserBalanceTip(R$string.fq_userover_loading);
                ((TomatoLivePresenter) this.mPresenter).getUserOver();
            }
        }
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onUserOverSuccess(MyAccountEntity myAccountEntity) {
        if (myAccountEntity == null) {
            this.getUserBalanceFail = true;
            return;
        }
        this.getUserBalanceFail = false;
        if (!TextUtils.isEmpty(myAccountEntity.getAccountBalance())) {
            if (this.giftBottomDialog != null) {
                this.myPriceBalance = NumberUtils.string2Double(myAccountEntity.getAccountBalance());
                this.giftBottomDialog.setUserBalance(this.myPriceBalance);
            }
            if (this.mLotteryDialog != null) {
                this.myPriceBalance = NumberUtils.string2Double(myAccountEntity.getAccountBalance());
                this.mLotteryDialog.setUserBalance(this.myPriceBalance);
            }
        }
        if (!TextUtils.isEmpty(myAccountEntity.score) && this.giftBottomDialog != null) {
            this.myScoreBalance = NumberUtils.string2Double(myAccountEntity.score);
            this.giftBottomDialog.setUserScore(NumberUtils.string2Double(myAccountEntity.score));
        }
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onUserOverFail() {
        this.getUserBalanceFail = true;
        GiftBackpackDialog giftBackpackDialog = this.giftBottomDialog;
        if (giftBackpackDialog != null) {
            giftBackpackDialog.setUserBalanceTip(R$string.fq_userover_loading_fail);
        }
        LotteryDialog lotteryDialog = this.mLotteryDialog;
        if (lotteryDialog != null) {
            lotteryDialog.setUserBalanceTip(R$string.fq_userover_loading_fail);
        }
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onLiveAudiencesSuccess(OnLineUsersEntity onLineUsersEntity) {
        if (!(onLineUsersEntity == null || onLineUsersEntity.getUserEntityList() == null)) {
            this.mLivePusherInfoView.replaceData(onLineUsersEntity.getUserEntityList());
        }
        this.mLivePusherInfoView.updateVipCount(onLineUsersEntity.vipCount);
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onPersonalGuardInfoSuccess(GuardItemEntity guardItemEntity) {
        LivePusherInfoView livePusherInfoView = this.mLivePusherInfoView;
        if (livePusherInfoView != null) {
            livePusherInfoView.updateOpenGuardInfo(guardItemEntity);
        }
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onLivePopularitySuccess(long j) {
        this.onLineCount.set(j);
        this.mLivePusherInfoView.setLivePopularityCount(this.onLineCount.get());
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onTaskListSuccess(List<TaskBoxEntity> list, boolean z) {
        this.mLiveAdBannerBottomView.setTaskBoxVisibility((list == null || list.isEmpty()) ? 4 : 0);
        TaskBoxUtils.getInstance().clearList();
        TaskBoxUtils.getInstance().setData(list);
        this.mTaskBottomDialog.setmData(list);
        this.mLiveAdBannerBottomView.refreshTaskButtonForTaskBox();
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onTaskListFail() {
        this.mLiveAdBannerBottomView.setTaskBoxVisibility(4);
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onTaskTakeSuccess(TaskBoxEntity taskBoxEntity) {
        taskBoxEntity.setStatus(2);
        this.mLiveAdBannerBottomView.changeRedCountForTaskBox(false);
        this.mLiveAdBannerBottomView.checkToCountdownForTaskBox();
        this.mTaskBottomDialog.updateSingleData(taskBoxEntity);
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onTaskChangeSuccess(TaskBoxEntity taskBoxEntity) {
        this.mLiveAdBannerBottomView.changeRedCountForTaskBox(true);
        taskBoxEntity.setStatus(1);
        this.mTaskBottomDialog.updateSingleData(taskBoxEntity);
        List<TaskBoxEntity> data = TaskBoxUtils.getInstance().getData();
        int indexOf = data.indexOf(taskBoxEntity);
        int i = indexOf + 1;
        if (i < data.size()) {
            data.get(i).setStatus(0);
            this.mTaskBottomDialog.updateSingleData(data.get(indexOf));
        }
        this.mLiveAdBannerBottomView.checkToCountdownForTaskBox();
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onTrumpetStatusSuccess(TrumpetStatusEntity trumpetStatusEntity) {
        this.trumpetStatus = trumpetStatusEntity.isEnable();
        this.curTrumpetCount.set(trumpetStatusEntity.count);
        InputTextMsgForAudienceDialog inputTextMsgForAudienceDialog = this.mInputTextMsgDialog;
        if (inputTextMsgForAudienceDialog != null) {
            inputTextMsgForAudienceDialog.setTrumpetCount(trumpetStatusEntity.isEnable(), trumpetStatusEntity.count);
        }
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onTrumpetSendSuccess() {
        showToast(R$string.fq_send_trumpet_suc);
        this.curTrumpetCount.decrementAndGet();
        if (this.curTrumpetCount.get() == 0) {
            this.curTrumpetCount.set(0);
        }
        this.mInputTextMsgDialog.setTrumpetCount(this.trumpetStatus, this.curTrumpetCount.get());
        GiftBackpackDialog giftBackpackDialog = this.giftBottomDialog;
        if (giftBackpackDialog != null) {
            giftBackpackDialog.updateBackPackCount();
        }
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onTrumpetSendFail(int i) {
        if (i != 200107) {
            switch (i) {
                case 200099:
                    this.myNobilityType = -1;
                    UserInfoManager.getInstance().setNobilityType(this.myNobilityType);
                    if (this.mInputTextMsgDialog != null) {
                        this.trumpetStatus = false;
                        this.curTrumpetCount.set(0);
                        this.mInputTextMsgDialog.setTrumpetCount(false, 0);
                        return;
                    }
                    return;
                case 200100:
                    showToast(R$string.fq_nobility_expire);
                    this.myNobilityType = -1;
                    UserInfoManager.getInstance().setNobilityType(this.myNobilityType);
                    InputTextMsgForAudienceDialog inputTextMsgForAudienceDialog = this.mInputTextMsgDialog;
                    if (inputTextMsgForAudienceDialog != null) {
                        this.trumpetStatus = false;
                        inputTextMsgForAudienceDialog.setTrumpetCount(false, this.curTrumpetCount.get());
                        return;
                    }
                    return;
                case 200101:
                    showToast(R$string.fq_trumpet_freezen);
                    InputTextMsgForAudienceDialog inputTextMsgForAudienceDialog2 = this.mInputTextMsgDialog;
                    if (inputTextMsgForAudienceDialog2 != null) {
                        this.trumpetStatus = false;
                        inputTextMsgForAudienceDialog2.setTrumpetCount(false, this.curTrumpetCount.get());
                        return;
                    }
                    return;
                case 200102:
                    showToast(R$string.fq_trumpet_count_not_enough);
                    if (this.mInputTextMsgDialog != null) {
                        this.trumpetStatus = true;
                        this.curTrumpetCount.set(0);
                        this.mInputTextMsgDialog.setTrumpetCount(true, 0);
                        return;
                    }
                    return;
                default:
                    return;
            }
        } else {
            InputTextMsgForAudienceDialog inputTextMsgForAudienceDialog3 = this.mInputTextMsgDialog;
            if (inputTextMsgForAudienceDialog3 != null) {
                this.trumpetStatus = false;
                inputTextMsgForAudienceDialog3.setTrumpetCount(false, this.curTrumpetCount.get());
            }
        }
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onFragmentConfigSuccess(PropConfigEntity propConfigEntity) {
        ComposeDialog.newInstance(propConfigEntity, true, new ComposeDialog.ComposeListener() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$jYpUVLpVEqjZhgLA6iwqrn-VFH4
            @Override // com.tomatolive.library.ui.view.dialog.alert.ComposeDialog.ComposeListener
            public final void onClick(PropConfigEntity propConfigEntity2) {
                TomatoLiveFragment.this.lambda$onFragmentConfigSuccess$13$TomatoLiveFragment(propConfigEntity2);
            }
        }).show(getChildFragmentManager());
    }

    public /* synthetic */ void lambda$onFragmentConfigSuccess$13$TomatoLiveFragment(PropConfigEntity propConfigEntity) {
        ((TomatoLivePresenter) this.mPresenter).getUsePropService(propConfigEntity, this.liveId);
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onUseFragmentSuccess(PropConfigEntity propConfigEntity) {
        ComposeSuccessDialog newInstance = ComposeSuccessDialog.newInstance(propConfigEntity.propUrl);
        newInstance.show(getChildFragmentManager());
        newInstance.setOnDismissListener(new BaseRxDialogFragment.DialogDismissListener() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$JqbiTbgvSw79V8RSny6RsnZyebo
            @Override // com.tomatolive.library.ui.view.dialog.base.BaseRxDialogFragment.DialogDismissListener
            public final void onDialogDismiss(BaseRxDialogFragment baseRxDialogFragment) {
                TomatoLiveFragment.this.lambda$onUseFragmentSuccess$14$TomatoLiveFragment(baseRxDialogFragment);
            }
        });
    }

    public /* synthetic */ void lambda$onUseFragmentSuccess$14$TomatoLiveFragment(BaseRxDialogFragment baseRxDialogFragment) {
        GiftBackpackDialog giftBackpackDialog = this.giftBottomDialog;
        if (giftBackpackDialog != null) {
            giftBackpackDialog.updateBackPackCount();
        }
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onBoomStatusSuccess(BoomStatusEntity boomStatusEntity) {
        LotteryBoomDetailEntity lotteryBoomDetailEntity = boomStatusEntity.rich;
        LotteryBoomDetailEntity lotteryBoomDetailEntity2 = boomStatusEntity.normal;
        if (lotteryBoomDetailEntity != null && lotteryBoomDetailEntity.boomStatus > -1) {
            onLotteryBoomOpen(lotteryBoomDetailEntity.boomPropUrl, lotteryBoomDetailEntity.boomMultiple, lotteryBoomDetailEntity.boomRemainTime, lotteryBoomDetailEntity.boomTotalTime, 20);
        } else if (lotteryBoomDetailEntity2 == null || lotteryBoomDetailEntity2.boomStatus <= -1) {
            onLotteryBoomClosed();
        } else {
            onLotteryBoomOpen(lotteryBoomDetailEntity2.boomPropUrl, lotteryBoomDetailEntity2.boomMultiple, lotteryBoomDetailEntity2.boomRemainTime, lotteryBoomDetailEntity2.boomTotalTime, 1);
        }
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onBoomStatusFail() {
        onLotteryBoomClosed();
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onPKLiveRoomFPSuccess(boolean z, boolean z2, PKRecordEntity pKRecordEntity) {
        if (z) {
            this.linkMicPKType.set(ConstantUtils.PK_TYPE_PK_ENDING);
            this.mPKInfoView.onPKEnd(pKRecordEntity.anchorALiveId, pKRecordEntity.anchorAFP, pKRecordEntity.anchorAPopularity, pKRecordEntity.anchorAAssists, pKRecordEntity.anchorBLiveId, pKRecordEntity.anchorBFP, pKRecordEntity.anchorBPopularity, pKRecordEntity.anchorBAssists, z2);
            return;
        }
        this.mPKInfoView.initAssistData(pKRecordEntity.anchorALiveId, pKRecordEntity.anchorAFP, pKRecordEntity.anchorAPopularity, pKRecordEntity.anchorAAssists, pKRecordEntity.anchorBLiveId, pKRecordEntity.anchorBFP, pKRecordEntity.anchorBPopularity, pKRecordEntity.anchorBAssists);
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onQMInteractShowTaskSuccess(List<QMInteractTaskEntity> list) {
        this.mLiveAdBannerBottomView.initIntimateTaskList(false, list);
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onGiftBoxListSuccess(List<GiftBoxEntity> list) {
        GiftBoxView giftBoxView = this.mGiftBoxView;
        if (giftBoxView != null) {
            giftBoxView.showBoxList(list, this.liveId);
        }
    }

    @Override // com.tomatolive.library.ui.view.dialog.GuardOpenContentDialog.OnOpenGuardCallbackListener
    public void OnOpenGuardSuccess(GuardItemEntity guardItemEntity) {
        this.myPriceBalance = NumberUtils.string2Double(guardItemEntity.getAccountBalance());
        GiftBackpackDialog giftBackpackDialog = this.giftBottomDialog;
        if (giftBackpackDialog != null) {
            giftBackpackDialog.setUserBalance(this.myPriceBalance);
        }
        ((TomatoLivePresenter) this.mPresenter).getPersonalGuardInfo(this.anchorId);
    }

    private void sendAdImageRequest() {
        ((TomatoLivePresenter) this.mPresenter).getAdImageList("2");
        ((TomatoLivePresenter) this.mPresenter).getAdImageList("7");
        ((TomatoLivePresenter) this.mPresenter).getAdImageList("3");
        ((TomatoLivePresenter) this.mPresenter).getLiveAdNoticeList();
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onLiveAdListSuccess(String str, List<BannerEntity> list) {
        LivePusherInfoView livePusherInfoView;
        LiveAdBannerBottomView liveAdBannerBottomView;
        LivePusherInfoView livePusherInfoView2;
        AnchorEntity anchorEntity = this.anchorItemEntity;
        String str2 = anchorEntity == null ? "" : anchorEntity.openId;
        if (TextUtils.equals(str, "2") && (livePusherInfoView2 = this.mLivePusherInfoView) != null) {
            livePusherInfoView2.initAdBannerImages(this.anchorAppId, str2, list);
        }
        if (TextUtils.equals(str, "7") && (liveAdBannerBottomView = this.mLiveAdBannerBottomView) != null) {
            liveAdBannerBottomView.initAdBannerImages(this.anchorAppId, str2, list);
        }
        if (TextUtils.equals(str, "3") && (livePusherInfoView = this.mLivePusherInfoView) != null) {
            livePusherInfoView.initVerticalAdImage(this.anchorAppId, str2, list);
        }
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onLiveAdNoticeSuccess(BannerEntity bannerEntity) {
        if (!TextUtils.isEmpty(bannerEntity.content)) {
            ChatEntity chatEntity = new ChatEntity();
            chatEntity.setMsgType(10);
            chatEntity.setMsgText(bannerEntity.content);
            this.mLiveChatMsgView.addChatMsg(chatEntity);
        }
    }

    @Override // com.tomatolive.library.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        resumePlay();
        LivePusherInfoView livePusherInfoView = this.mLivePusherInfoView;
        if (livePusherInfoView != null) {
            livePusherInfoView.onResume();
        }
        LivePayEnterView livePayEnterView = this.livePayEnterView;
        if (livePayEnterView != null) {
            livePayEnterView.onResume();
        }
        if (TaskBoxUtils.getInstance().isPushInBackground() && this.mTaskBottomDialog != null) {
            this.mLiveAdBannerBottomView.checkToCountdownForTaskBox();
            TaskBoxUtils.getInstance().setPushInBackground(false);
        }
        if (this.isPayLiveTipsDialog && isPayLiveNeedBuyTicket()) {
            showDialogFragment(this.payLiveTipsDialog);
        }
    }

    @Override // com.tomatolive.library.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        pausePlay();
        LivePusherInfoView livePusherInfoView = this.mLivePusherInfoView;
        if (livePusherInfoView != null) {
            livePusherInfoView.onPause();
        }
        LivePayEnterView livePayEnterView = this.livePayEnterView;
        if (livePayEnterView != null) {
            livePayEnterView.onPause();
        }
        if (SystemUtils.isApplicationInBackground(this.mContext)) {
            TaskBoxUtils.getInstance().setPushInBackground(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeLineReloadLoading(int i) {
        if (i != -1) {
            String pullStreamUrl = getPullStreamUrl(i);
            if (!TextUtils.isEmpty(pullStreamUrl)) {
                this.pullStreamUrl = pullStreamUrl;
            }
        }
        if (NetUtils.getNetWorkState() == -1) {
            showToast(getResources().getString(R$string.fq_text_no_network));
        } else {
            switchStream();
        }
    }

    private String getPullStreamUrl(int i) {
        try {
            return this.pullStreamUrlList.get(i);
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void switchStream() {
        if (!isLiving()) {
            return;
        }
        if (this.isRTCStream) {
            if (isVoiceRoomType()) {
                stopRTC();
                initSeatData();
                updateYYLinkIconView(null);
            }
            showLiveLoadingView(4);
            return;
        }
        startPullTimeOut();
        if (isVideoRoomType()) {
            showLoadingAnim();
        }
        PlayManager playManager = this.playManager;
        if (playManager != null) {
            playManager.switchStream(this.pullStreamUrl);
        }
    }

    private void resumePlay() {
        PlayManager playManager;
        boolean z = !isEnableBackgroundPlay();
        RTCController rTCController = this.rtcController;
        if (rTCController != null && this.isRTCStream) {
            if (this.isLastVoiceStatusOpen) {
                rTCController.muteLocalAudio(false);
                ((TomatoLivePresenter) this.mPresenter).onSendQuietOptionRequest(isVoiceRoomType(), this.liveId, String.valueOf(this.liveCount), 0);
            }
            if (z) {
                this.rtcController.muteAllRemoteVideoAudioStreams(false);
            }
        }
        if (!this.isRTCStream && !isLiveEnd() && (playManager = this.playManager) != null) {
            if (z) {
                playManager.resumePlay(this.isPausing);
            }
            this.isPausing = false;
        }
    }

    private void pausePlay() {
        PlayManager playManager;
        boolean z = !isEnableBackgroundPlay();
        if (this.rtcController != null && this.isRTCStream) {
            this.isLastVoiceStatusOpen = !SPUtils.getInstance().getBoolean(ConstantUtils.MUTE_KEY);
            if (this.isLastVoiceStatusOpen) {
                this.rtcController.muteLocalAudio(true);
                ((TomatoLivePresenter) this.mPresenter).onSendQuietOptionRequest(isVoiceRoomType(), this.liveId, String.valueOf(this.liveCount), 1);
            }
            if (z) {
                this.rtcController.muteAllRemoteVideoAudioStreams(true);
            }
        }
        if (!this.isRTCStream && !isLiveEnd() && (playManager = this.playManager) != null) {
            if (z) {
                playManager.pausePlay();
            }
            this.isPausing = true;
        }
    }

    private void stopPlay() {
        PlayManager playManager = this.playManager;
        if (playManager != null) {
            playManager.stopLastPlay();
        }
    }

    private void releasePlay() {
        PlayManager playManager = this.playManager;
        if (playManager != null) {
            playManager.releaseLivePlay();
        }
    }

    private void onDestroyPlay() {
        PlayManager playManager = this.playManager;
        if (playManager != null) {
            playManager.onDestroyPlay();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startPullTimeOut() {
        cancelPullTimeOut();
        this.pullTimeOutTimer = Observable.timer(10L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindUntilEvent(FragmentEvent.DESTROY)).subscribe(new Consumer() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$beUUYshjfO1zvzMvhSIQSAad_bA
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                TomatoLiveFragment.this.lambda$startPullTimeOut$15$TomatoLiveFragment((Long) obj);
            }
        });
    }

    public /* synthetic */ void lambda$startPullTimeOut$15$TomatoLiveFragment(Long l) throws Exception {
        if (this.pullTimeOutTimer != null && this.playManager.getListener() != null) {
            this.playManager.getListener().onNetError();
        }
    }

    private void cancelPullTimeOut() {
        Disposable disposable = this.pullTimeOutTimer;
        if (disposable != null && !disposable.isDisposed()) {
            this.pullTimeOutTimer.dispose();
            this.pullTimeOutTimer = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dealPlayError() {
        cancelPullTimeOut();
        if (!isLiveEnd()) {
            this.isAutoGiftDialogFromWeekStar = false;
            showReloadButton();
        }
    }

    @Override // com.tomatolive.library.ui.view.gift.GiftFrameLayout.BarrageEndAnimationListener
    public void onEndAnimation(GiftAnimModel giftAnimModel) {
        if (this.myUserInfoEntity != null && TextUtils.equals(giftAnimModel.getSendUserId(), this.myUserInfoEntity.getUserId())) {
            if (giftAnimModel.isProp) {
                this.myPropIndexMap.get(giftAnimModel.getGiftId()).countDownStartTime = System.currentTimeMillis();
                return;
            }
            this.myGiftIndexMap.get(giftAnimModel.getGiftId()).countDownStartTime = System.currentTimeMillis();
        }
    }

    private void playBigAnim(GiftItemEntity giftItemEntity) {
        switch (giftItemEntity.bigAnimType) {
            case ConstantUtils.BIG_ANIM_GIFT_TYPE /* 2304 */:
                if (!giftItemEntity.isSendSingleGift()) {
                    this.liveAnimationView.loadPropAnimation(giftItemEntity.animalUrl);
                    return;
                } else if (TextUtils.isEmpty(giftItemEntity.giftDirPath) || !FileUtils.isFile(AppUtils.getLocalGiftFilePath(giftItemEntity.giftDirPath))) {
                    this.liveAnimationView.loadOnlineGiftAnim(giftItemEntity);
                    return;
                } else {
                    this.liveAnimationView.loadLocalGiftAnim(giftItemEntity);
                    return;
                }
            case ConstantUtils.BIG_ANIM_PROP_TYPE /* 2305 */:
                this.liveAnimationView.loadPropAnimation(giftItemEntity.animalUrl);
                return;
            case ConstantUtils.BIG_ANIM_OPEN_NOBILITY_TYPE /* 2306 */:
                this.liveAnimationView.loadNobilityOpenBigAnimation(giftItemEntity);
                return;
            case ConstantUtils.BIG_ANIM_OPEN_GUARD_TYPE /* 2307 */:
                this.liveAnimationView.loadGuardOpenBigAnim(giftItemEntity.guardType);
                return;
            default:
                return;
        }
    }

    @Override // com.tomatolive.library.websocket.interfaces.BackgroundSocketCallBack
    public void onBackThreadReceiveBigAnimMsg(GiftItemEntity giftItemEntity) {
        this.curBigAnimSendUserId = giftItemEntity.userId;
        playBigAnim(giftItemEntity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wsManagerNotifyBigAnim() {
        this.curBigAnimSendUserId = "";
        WsManager wsManager = this.wsManager;
        if (wsManager != null) {
            wsManager.notifyBigAnim();
        }
    }

    private void wsManagerNotifyAnim() {
        WsManager wsManager = this.wsManager;
        if (wsManager != null) {
            wsManager.notifyAnim();
        }
    }

    private void initGiftDownloadData() {
        List<GiftDownloadItemEntity> localDownloadListFilterLuckyGift = GiftDownLoadManager.getInstance().getLocalDownloadListFilterLuckyGift();
        if (localDownloadListFilterLuckyGift == null || localDownloadListFilterLuckyGift.size() == 0) {
            this.isGetGiftListFail = true;
            return;
        }
        this.isGetGiftListFail = false;
        initGiftDialog(localDownloadListFilterLuckyGift);
    }

    private void initGiftDialog(List<GiftDownloadItemEntity> list) {
        GiftBackpackDialog giftBackpackDialog = this.giftBottomDialog;
        if (giftBackpackDialog == null) {
            this.giftBottomDialog = GiftBackpackDialog.create(getChildFragmentManager(), formatGiftList(list), new AnonymousClass31());
        } else {
            giftBackpackDialog.updateGiftList(formatGiftList(list));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tomatolive.library.ui.activity.live.TomatoLiveFragment$31  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass31 implements GiftBackpackDialog.SendClickListener {
        AnonymousClass31() {
        }

        @Override // com.tomatolive.library.ui.view.dialog.GiftBackpackDialog.SendClickListener
        public void onSendCallback(boolean z, boolean z2, BaseGiftBackpackEntity baseGiftBackpackEntity) {
            if (z2) {
                if (baseGiftBackpackEntity instanceof GiftDownloadItemEntity) {
                    TomatoLiveFragment.this.sendGift((GiftDownloadItemEntity) baseGiftBackpackEntity);
                }
            } else if (baseGiftBackpackEntity instanceof BackpackItemEntity) {
                BackpackItemEntity backpackItemEntity = (BackpackItemEntity) baseGiftBackpackEntity;
                if (backpackItemEntity.isNobilityTrumpetBoolean()) {
                    TomatoLiveFragment.this.isLotteryDialogFlag = false;
                    TomatoLiveFragment tomatoLiveFragment = TomatoLiveFragment.this;
                    tomatoLiveFragment.dismissDialogFragment(tomatoLiveFragment.giftBottomDialog);
                    TomatoLiveFragment.this.showInputMsgDialog(true);
                } else if (!backpackItemEntity.isPropFragmentBoolean()) {
                    TomatoLiveFragment.this.sendProp(backpackItemEntity, z);
                } else if (NumberUtils.string2int(backpackItemEntity.count) < 50) {
                    ComposeDialog.newInstance(null, false, null).show(TomatoLiveFragment.this.getChildFragmentManager());
                } else {
                    ((TomatoLivePresenter) ((BaseFragment) TomatoLiveFragment.this).mPresenter).getFragmentConfig(TomatoLiveFragment.this.liveId);
                }
            }
        }

        @Override // com.tomatolive.library.ui.view.dialog.GiftBackpackDialog.SendClickListener
        public void onRechargeCallback(View view) {
            AppUtils.onRechargeListener(((BaseFragment) TomatoLiveFragment.this).mContext);
            LogEventUtils.uploadRechargeClick(TomatoLiveFragment.this.getString(R$string.fq_gift_recharge_entrance));
        }

        @Override // com.tomatolive.library.ui.view.dialog.GiftBackpackDialog.SendClickListener
        public void onScoreCallback(View view) {
            AppUtils.onScoreListener(((BaseFragment) TomatoLiveFragment.this).mContext);
        }

        @Override // com.tomatolive.library.ui.view.dialog.GiftBackpackDialog.SendClickListener
        public void onGoToWeekStarList() {
            TomatoLiveFragment.this.isAutoGiftDialogFromWeekStar = true;
            TomatoLiveFragment tomatoLiveFragment = TomatoLiveFragment.this;
            tomatoLiveFragment.mWeekStarRankingDialog = WeekStarRankingDialog.newInstance(tomatoLiveFragment.anchorItemEntity, new SimpleUserCardCallback() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.31.1
                @Override // com.tomatolive.library.ui.interfaces.impl.SimpleUserCardCallback, com.tomatolive.library.ui.interfaces.OnUserCardCallback
                public void onAnchorItemClickListener(AnchorEntity anchorEntity) {
                    super.onAnchorItemClickListener(anchorEntity);
                    TomatoLiveFragment.this.isAutoGiftDialogFromWeekStar = false;
                    TomatoLiveFragment tomatoLiveFragment2 = TomatoLiveFragment.this;
                    tomatoLiveFragment2.dismissDialogFragment(tomatoLiveFragment2.mWeekStarRankingDialog);
                    TomatoLiveFragment.this.startActivityById(anchorEntity.liveId);
                }

                @Override // com.tomatolive.library.ui.interfaces.impl.SimpleUserCardCallback, com.tomatolive.library.ui.interfaces.OnUserCardCallback
                public void onUserItemClickListener(UserEntity userEntity) {
                    super.onUserItemClickListener(userEntity);
                    if (!TextUtils.isEmpty(userEntity.getUserId())) {
                        TomatoLiveFragment.this.showUserCard(userEntity);
                    }
                }
            });
            TomatoLiveFragment.this.mWeekStarRankingDialog.show(TomatoLiveFragment.this.getChildFragmentManager());
            if (TomatoLiveFragment.this.mWeekStarRankingDialog != null) {
                TomatoLiveFragment.this.mWeekStarRankingDialog.setOnDismissListener(new BaseRxDialogFragment.DialogDismissListener() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$31$ImjIWpfu1JKPQLyOzT2t8iU3Ga4
                    @Override // com.tomatolive.library.ui.view.dialog.base.BaseRxDialogFragment.DialogDismissListener
                    public final void onDialogDismiss(BaseRxDialogFragment baseRxDialogFragment) {
                        TomatoLiveFragment.AnonymousClass31.this.lambda$onGoToWeekStarList$0$TomatoLiveFragment$31(baseRxDialogFragment);
                    }
                });
            }
        }

        public /* synthetic */ void lambda$onGoToWeekStarList$0$TomatoLiveFragment$31(BaseRxDialogFragment baseRxDialogFragment) {
            if (TomatoLiveFragment.this.isAutoGiftDialogFromWeekStar && TomatoLiveFragment.this.giftBottomDialog != null && !TomatoLiveFragment.this.giftBottomDialog.isAdded()) {
                TomatoLiveFragment.this.giftBottomDialog.show(TomatoLiveFragment.this.getChildFragmentManager());
            }
        }

        @Override // com.tomatolive.library.ui.view.dialog.GiftBackpackDialog.SendClickListener
        public void onOpenNobilityCallback() {
            TomatoLiveFragment.this.toNobilityOpenActivity();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendProp(BackpackItemEntity backpackItemEntity, boolean z) {
        if (!NetUtils.isNetworkAvailable() || isSocketClose()) {
            showToast(R$string.fq_text_no_network_send_prop);
        } else if (backpackItemEntity == null) {
            showToast(R$string.fq_please_choose_prop);
        } else {
            GiftBackpackDialog giftBackpackDialog = this.giftBottomDialog;
            if (giftBackpackDialog != null && giftBackpackDialog.isResumed()) {
                this.giftBottomDialog.showDownCountAndFlyAnim(z);
            }
            WsManager wsManager = this.wsManager;
            if (wsManager != null) {
                wsManager.sendPropSendMessage(MessageHelper.convertToPropSend("1", backpackItemEntity.id, this.liveCount));
            }
        }
    }

    private void initTaskDialog() {
        this.mLiveAdBannerBottomView.setTaskBoxVisibility(4);
        if (this.mTaskBottomDialog == null) {
            this.mTaskBottomDialog = TaskBottomDialog.create(new TaskBottomDialog.TaskClickListener() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$ESMhpiRW0Ge971DH8jDBVylXKEk
                @Override // com.tomatolive.library.ui.view.dialog.TaskBottomDialog.TaskClickListener
                public final void onTaskCallback(TaskBoxEntity taskBoxEntity) {
                    TomatoLiveFragment.this.lambda$initTaskDialog$16$TomatoLiveFragment(taskBoxEntity);
                }
            });
        }
        ((TomatoLivePresenter) this.mPresenter).getTaskList(false);
    }

    public /* synthetic */ void lambda$initTaskDialog$16$TomatoLiveFragment(TaskBoxEntity taskBoxEntity) {
        if (taskBoxEntity.getStatus() == 1 && !this.isSocketError) {
            ((TomatoLivePresenter) this.mPresenter).getTaskTake(taskBoxEntity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendGift(GiftDownloadItemEntity giftDownloadItemEntity) {
        if (giftDownloadItemEntity != null) {
            GiftItemEntity formatGiftItemEntity = GiftDownLoadManager.getInstance().formatGiftItemEntity(giftDownloadItemEntity);
            if (!NetUtils.isNetworkAvailable()) {
                showToast(R$string.fq_text_no_network_send_gift);
            } else if (isSocketClose()) {
                showToast(R$string.fq_text_network_error_send_gift);
            } else if (formatGiftItemEntity == null) {
                showToast(R$string.fq_please_choose_gift);
            } else if (this.getUserBalanceFail) {
                showToast(R$string.fq_userover_loading_fail);
                this.giftBottomDialog.setUserBalanceTip(R$string.fq_userover_loading);
                ((TomatoLivePresenter) this.mPresenter).getUserOver();
            } else if (!isSendGift(formatGiftItemEntity)) {
                dismissDialogFragment(this.giftBottomDialog);
                if (!formatGiftItemEntity.isScoreGift()) {
                    AppUtils.onRechargeListener(this.mContext);
                    LogEventUtils.uploadRechargeClick(getString(R$string.fq_gift_recharge_entrance));
                } else if (AppUtils.isEnableScore()) {
                    AppUtils.onScoreListener(this.mContext);
                } else {
                    showToast(R$string.fq_score_not_enough_tips);
                }
            } else if (!GiftDownLoadManager.getInstance().checkGiftExist(formatGiftItemEntity)) {
                showToast(R$string.fq_gift_res_update);
                if (!this.isGiftListUpdating) {
                    this.isGiftListUpdating = true;
                    ((TomatoLivePresenter) this.mPresenter).getGiftList();
                }
                handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$lTaps8mlnajXL7t1dJoZsgV517o
                    @Override // java.lang.Runnable
                    public final void run() {
                        TomatoLiveFragment.this.lambda$sendGift$17$TomatoLiveFragment();
                    }
                });
            } else {
                GiftBackpackDialog giftBackpackDialog = this.giftBottomDialog;
                if (giftBackpackDialog != null && giftBackpackDialog.isResumed()) {
                    this.giftBottomDialog.showDownCountAndFlyAnim(false);
                }
                String iPAddress = NetworkUtils.getIPAddress(true);
                formatGiftItemEntity.userId = this.myUserInfoEntity.getUserId();
                formatGiftItemEntity.avatar = UserInfoManager.getInstance().getAvatar();
                formatGiftItemEntity.role = this.myUserInfoEntity.getRole();
                formatGiftItemEntity.anchorId = this.anchorId;
                formatGiftItemEntity.anchorName = this.anchorItemEntity.nickname;
                formatGiftItemEntity.liveId = this.liveId;
                formatGiftItemEntity.expGrade = this.myUserInfoEntity.getExpGrade();
                formatGiftItemEntity.liveCount = this.liveCount;
                if (TextUtils.isEmpty(iPAddress)) {
                    iPAddress = "172.19.24.10";
                }
                formatGiftItemEntity.clientIp = iPAddress;
                formatGiftItemEntity.guardType = NumberUtils.string2int(this.guardItemEntity.userGuardType);
                if (formatGiftItemEntity.isScoreGift()) {
                    this.myScoreBalance -= NumberUtils.mul(this.giftBottomDialog.getGiftNum(), NumberUtils.string2Double(formatGiftItemEntity.price));
                    if (this.myScoreBalance < 0.0d) {
                        this.myScoreBalance = 0.0d;
                    }
                    this.giftBottomDialog.setUserScore(this.myScoreBalance);
                } else {
                    this.myPriceBalance -= NumberUtils.mul(this.giftBottomDialog.getGiftNum(), NumberUtils.string2Double(formatGiftItemEntity.price));
                    if (this.myPriceBalance < 0.0d) {
                        this.myPriceBalance = 0.0d;
                    }
                    this.giftBottomDialog.setUserBalance(this.myPriceBalance);
                }
                WsManager wsManager = this.wsManager;
                if (wsManager != null) {
                    wsManager.sendGiftMessage(MessageHelper.convertToGiftMsg(formatGiftItemEntity));
                }
            }
        }
    }

    public /* synthetic */ void lambda$sendGift$17$TomatoLiveFragment() {
        dismissDialogFragment(this.giftBottomDialog);
    }

    private boolean isSendGift(GiftItemEntity giftItemEntity) {
        int giftNum = this.giftBottomDialog.getGiftNum() == 0 ? 1 : this.giftBottomDialog.getGiftNum();
        giftItemEntity.isScoreGift();
        return (giftItemEntity.isScoreGift() ? this.myScoreBalance : this.myPriceBalance) >= NumberUtils.mul((double) giftNum, NumberUtils.string2Double(giftItemEntity.price));
    }

    private List<GiftDownloadItemEntity> formatGiftList(List<GiftDownloadItemEntity> list) {
        ArrayList arrayList = new ArrayList(list);
        int i = 0;
        if (arrayList.isEmpty()) {
            while (i < 8) {
                arrayList.add(new GiftDownloadItemEntity(getString(R$string.fq_come_soon), "0", true));
                i++;
            }
            return arrayList;
        }
        int size = arrayList.size() % 8;
        if (size <= 0) {
            return arrayList;
        }
        int i2 = 8 - size;
        while (i < i2) {
            arrayList.add(new GiftDownloadItemEntity(getString(R$string.fq_come_soon), "0", true));
            i++;
        }
        return arrayList;
    }

    private void showGiftPanel() {
        AnchorEntity anchorEntity = this.anchorItemEntity;
        LogEventUtils.uploadGiftButtonClick(anchorEntity.openId, anchorEntity.appId, anchorEntity.nickname, this.liveId, this.myUserInfoEntity.expGrade);
        AnimUtils.playScaleAnim(this.giftButton);
        if (isCanSendGift() && this.giftBottomDialog != null) {
            getUserBalance(0);
            if (!this.giftBottomDialog.isAdded()) {
                this.isLotteryDialogFlag = false;
                this.giftBottomDialog.show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isCanSendGift() {
        if (TextUtils.equals(this.myUserInfoEntity.getUserId(), this.anchorId)) {
            showToast(R$string.fq_no_send_gift_myself);
            return false;
        } else if (this.isGetGiftListFail) {
            showToast(R$string.fq_gift_loading);
            if (!this.startGetGiftListInfo) {
                this.startGetGiftListInfo = true;
                ((TomatoLivePresenter) this.mPresenter).getGiftList();
            }
            return false;
        } else if (!this.isGiftListUpdating) {
            return true;
        } else {
            showToast(R$string.fq_gift_res_update);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void playMySelfAnimOnMainThread(SocketMessageEvent.ResultData resultData) {
        boolean z;
        GiftIndexEntity giftIndexEntity;
        GiftItemEntity giftItemEntity = GiftDownLoadManager.getInstance().getGiftItemEntity(resultData.markId);
        if (giftItemEntity == null) {
            showToast(R$string.fq_gift_res_update);
            if (!this.isGiftListUpdating) {
                this.isGiftListUpdating = true;
                ((TomatoLivePresenter) this.mPresenter).getGiftList();
            }
            handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$8_xhYPy-aByU_Ua43m0ra8Gcu-s
                @Override // java.lang.Runnable
                public final void run() {
                    TomatoLiveFragment.this.lambda$playMySelfAnimOnMainThread$18$TomatoLiveFragment();
                }
            });
            return;
        }
        boolean z2 = !TextUtils.equals(resultData.giftNum, "1");
        giftItemEntity.onlineDefaultUrl = giftItemEntity.animalUrl;
        if (z2) {
            GiftBatchItemEntity giftBatchByNum = giftItemEntity.getGiftBatchByNum(resultData.giftNum);
            giftItemEntity.markId = MD5Utils.getMd5(resultData.userId + resultData.markId + resultData.giftNum);
            if (giftBatchByNum != null) {
                giftItemEntity.animalUrl = giftBatchByNum.animalUrl;
                giftItemEntity.active_time = giftBatchByNum.active_time;
                giftItemEntity.duration = giftBatchByNum.duration;
                if (!TextUtils.isEmpty(giftItemEntity.animalUrl)) {
                    z = true;
                    giftIndexEntity = this.myGiftIndexMap.get(giftItemEntity.markId);
                    if (giftIndexEntity != null) {
                        giftIndexEntity = new GiftIndexEntity();
                        giftIndexEntity.sendIndex++;
                        this.isContinueCombo = false;
                        this.myGiftIndexMap.put(giftItemEntity.markId, giftIndexEntity);
                    } else if (giftIndexEntity.countDownStartTime == 0) {
                        giftIndexEntity.sendIndex++;
                        this.isContinueCombo = false;
                    } else if (System.currentTimeMillis() - giftIndexEntity.countDownStartTime > NumberUtils.formatMillisecond(giftItemEntity.active_time)) {
                        giftIndexEntity.sendIndex = 1;
                        giftIndexEntity.countDownStartTime = 0L;
                        this.isContinueCombo = false;
                    } else {
                        giftIndexEntity.sendIndex++;
                        this.isContinueCombo = true;
                        giftIndexEntity.countDownStartTime = 0L;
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
                    if (!z2) {
                        if (z) {
                            handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$lKOBVNj5q47ELAoRJiu-H2kz99o
                                @Override // java.lang.Runnable
                                public final void run() {
                                    TomatoLiveFragment.this.lambda$playMySelfAnimOnMainThread$19$TomatoLiveFragment();
                                }
                            });
                            WsManager wsManager = this.wsManager;
                            if (wsManager != null) {
                                wsManager.addLocalAnim(giftItemEntity);
                            }
                        }
                    } else if (giftItemEntity.isBigAnim()) {
                        handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$qSFTw3RX7BR_Q_P8EsuJAzLSMmc
                            @Override // java.lang.Runnable
                            public final void run() {
                                TomatoLiveFragment.this.lambda$playMySelfAnimOnMainThread$20$TomatoLiveFragment();
                            }
                        });
                        WsManager wsManager2 = this.wsManager;
                        if (wsManager2 != null) {
                            wsManager2.addLocalAnim(giftItemEntity);
                        }
                    }
                    playMySelfAnimGift(giftItemEntity);
                    showSelfGiftMsgOnChatList(giftItemEntity);
                    LogEventUtils.uploadSendGift(this.anchorItemEntity, giftItemEntity, resultData.giftNum, this.liveId, this.myUserInfoEntity.expGrade);
                }
            }
        }
        z = false;
        giftIndexEntity = this.myGiftIndexMap.get(giftItemEntity.markId);
        if (giftIndexEntity != null) {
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
        if (!z2) {
        }
        playMySelfAnimGift(giftItemEntity);
        showSelfGiftMsgOnChatList(giftItemEntity);
        LogEventUtils.uploadSendGift(this.anchorItemEntity, giftItemEntity, resultData.giftNum, this.liveId, this.myUserInfoEntity.expGrade);
    }

    public /* synthetic */ void lambda$playMySelfAnimOnMainThread$18$TomatoLiveFragment() {
        dismissDialogFragment(this.giftBottomDialog);
    }

    private void playReceiveAnimGift(final GiftItemEntity giftItemEntity) {
        if (giftItemEntity != null) {
            final GiftAnimModel giftAnimModel = new GiftAnimModel();
            giftAnimModel.setGiftId(giftItemEntity.markId).setProp(giftItemEntity.isPropBigAnimType()).setOnLineUrl(giftItemEntity.animalUrl).setOnlineDefaultUrl(giftItemEntity.onlineDefaultUrl).setEffectType(String.valueOf(giftItemEntity.effect_type)).setGiftName(giftItemEntity.name).setGiftCount(1).setGiftPic(giftItemEntity.imgurl).setGiftPrice(giftItemEntity.price).setSendGiftTime(Long.valueOf(System.currentTimeMillis())).setCurrentStart(true).setGiftDirPath(giftItemEntity.giftDirPath).setGiftShowTime(NumberUtils.formatMillisecond(giftItemEntity.duration)).setSendIndex(giftItemEntity.sendIndex).setAnimationListener(this).setGiftNum(giftItemEntity.giftNum).setSendUserId(giftItemEntity.userId).setSendUserName(giftItemEntity.sendUserName).setSendUserExpGrade(giftItemEntity.expGrade).setSendUserGuardType(giftItemEntity.guardType).setSendUserNobilityType(giftItemEntity.nobilityType).setSendUserRole(giftItemEntity.userRole).setSendRole(giftItemEntity.role).setSendUserSex(giftItemEntity.sex).setAppId(giftItemEntity.appId).setOpenId(giftItemEntity.openId).setSendUserAvatar(giftItemEntity.avatar);
            giftAnimModel.setJumpCombo(giftItemEntity.sendIndex);
            handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$rDvGFfPcVsaNtR7BnS2uoOdFP5o
                @Override // java.lang.Runnable
                public final void run() {
                    TomatoLiveFragment.this.lambda$playReceiveAnimGift$21$TomatoLiveFragment(giftAnimModel, giftItemEntity);
                }
            });
        }
    }

    public /* synthetic */ void lambda$playReceiveAnimGift$21$TomatoLiveFragment(GiftAnimModel giftAnimModel, GiftItemEntity giftItemEntity) {
        this.liveAnimationView.loadReceiveGift(giftAnimModel, giftItemEntity);
    }

    private void playReceiveAnimOnMainThread(SocketMessageEvent.ResultData resultData) {
        WsManager wsManager;
        long currentTimeMillis = System.currentTimeMillis();
        GiftItemEntity giftItemEntity = GiftDownLoadManager.getInstance().getGiftItemEntity(resultData.markId);
        if (giftItemEntity == null) {
            showToast(R$string.fq_gift_res_update);
            if (!this.isGiftListUpdating) {
                this.isGiftListUpdating = true;
                ((TomatoLivePresenter) this.mPresenter).getGiftList();
            }
            handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$UDsoZCi9dBZEz9rkiToi9rUGR6k
                @Override // java.lang.Runnable
                public final void run() {
                    TomatoLiveFragment.this.lambda$playReceiveAnimOnMainThread$22$TomatoLiveFragment();
                }
            });
            return;
        }
        giftItemEntity.onlineDefaultUrl = giftItemEntity.animalUrl;
        boolean z = false;
        boolean z2 = !TextUtils.equals(resultData.giftNum, "1");
        if (z2) {
            GiftBatchItemEntity giftBatchByNum = giftItemEntity.getGiftBatchByNum(resultData.giftNum);
            giftItemEntity.markId = MD5Utils.getMd5(resultData.userId + resultData.markId + resultData.giftNum);
            if (giftBatchByNum != null) {
                giftItemEntity.animalUrl = giftBatchByNum.animalUrl;
                giftItemEntity.active_time = giftBatchByNum.active_time;
                giftItemEntity.duration = giftBatchByNum.duration;
                if (!TextUtils.isEmpty(giftItemEntity.animalUrl)) {
                    z = true;
                }
            }
        }
        if (!this.receiveGiftMap.containsKey(resultData.userId)) {
            HashMap hashMap = new HashMap(8);
            GiftIndexEntity giftIndexEntity = new GiftIndexEntity();
            giftIndexEntity.createTime = currentTimeMillis;
            giftIndexEntity.sendIndex = 1;
            hashMap.put(giftItemEntity.markId, giftIndexEntity);
            this.receiveGiftMap.put(resultData.userId, hashMap);
            giftItemEntity.sendIndex = giftIndexEntity.sendIndex;
        } else {
            Map<String, GiftIndexEntity> map = this.receiveGiftMap.get(resultData.userId);
            GiftIndexEntity giftIndexEntity2 = map.get(giftItemEntity.markId);
            if (giftIndexEntity2 == null) {
                giftIndexEntity2 = new GiftIndexEntity();
                giftIndexEntity2.createTime = currentTimeMillis;
                giftIndexEntity2.sendIndex = 1;
                map.put(giftItemEntity.markId, giftIndexEntity2);
            } else {
                if (currentTimeMillis - giftIndexEntity2.createTime < NumberUtils.formatMillisecond(giftItemEntity.active_time + giftItemEntity.duration)) {
                    giftIndexEntity2.sendIndex++;
                } else {
                    giftIndexEntity2.sendIndex = 1;
                }
                giftIndexEntity2.createTime = currentTimeMillis;
            }
            giftItemEntity.sendIndex = giftIndexEntity2.sendIndex;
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
        if (z2) {
            if (z && (wsManager = this.wsManager) != null) {
                wsManager.addReceiveBigAnim(giftItemEntity);
            }
            if (giftItemEntity.sendIndex == 0) {
                giftItemEntity.sendIndex = 1;
            }
        } else if (giftItemEntity.isBigAnim()) {
            WsManager wsManager2 = this.wsManager;
            if (wsManager2 != null) {
                wsManager2.addReceiveBigAnim(giftItemEntity);
            }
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

    public /* synthetic */ void lambda$playReceiveAnimOnMainThread$22$TomatoLiveFragment() {
        dismissDialogFragment(this.giftBottomDialog);
    }

    private void playMySelfAnimGift(final GiftItemEntity giftItemEntity) {
        if (giftItemEntity != null) {
            final GiftAnimModel giftAnimModel = new GiftAnimModel();
            giftAnimModel.setGiftId(giftItemEntity.markId).setProp(giftItemEntity.isPropBigAnimType()).setOnLineUrl(giftItemEntity.animalUrl).setOnlineDefaultUrl(giftItemEntity.onlineDefaultUrl).setEffectType(String.valueOf(giftItemEntity.effect_type)).setGiftName(giftItemEntity.name).setGiftCount(1).setGiftPic(giftItemEntity.imgurl).setGiftPrice(giftItemEntity.price).setSendGiftTime(Long.valueOf(System.currentTimeMillis())).setCurrentStart(true).setGiftDirPath(giftItemEntity.giftDirPath).setGiftShowTime(NumberUtils.formatMillisecond(giftItemEntity.duration)).setSendIndex(giftItemEntity.sendIndex).setAnimationListener(this).setGiftNum(giftItemEntity.giftNum).setSendUserId(this.myUserInfoEntity.getUserId()).setSendUserName(UserInfoManager.getInstance().getUserNickname()).setSendUserExpGrade(giftItemEntity.expGrade).setSendUserGuardType(giftItemEntity.guardType).setSendUserNobilityType(giftItemEntity.nobilityType).setSendUserRole(giftItemEntity.userRole).setSendRole(giftItemEntity.role).setSendUserSex(giftItemEntity.sex).setAppId(giftItemEntity.appId).setOpenId(giftItemEntity.openId).setSendUserAvatar(giftItemEntity.avatar);
            if (this.isContinueCombo) {
                giftAnimModel.setJumpCombo(giftItemEntity.sendIndex);
            } else {
                giftAnimModel.setJumpCombo(0);
            }
            handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$Ta-AbfXl4SXuhCFcKZk4qOY-yrc
                @Override // java.lang.Runnable
                public final void run() {
                    TomatoLiveFragment.this.lambda$playMySelfAnimGift$23$TomatoLiveFragment(giftAnimModel, giftItemEntity);
                }
            });
        }
    }

    public /* synthetic */ void lambda$playMySelfAnimGift$23$TomatoLiveFragment(GiftAnimModel giftAnimModel, GiftItemEntity giftItemEntity) {
        this.liveAnimationView.loadGift(giftAnimModel, giftItemEntity);
    }

    private boolean isSocketClose() {
        return this.isSocketClose || this.isSocketError;
    }

    private void initSocket() {
        if (this.wsManager == null) {
            addSocketTipMsg(R$string.fq_start_connect_socket);
            this.wsManager = WsManager.getInstance();
            this.wsManager.init(this, this.socketUrl, AppUtils.getSocketHeartBeatInterval());
            this.wsManager.setOnWebSocketListener(new AnonymousClass32());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tomatolive.library.ui.activity.live.TomatoLiveFragment$32  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass32 implements OnWebSocketStatusListener {
        AnonymousClass32() {
        }

        @Override // com.tomatolive.library.websocket.interfaces.OnWebSocketStatusListener
        public void onOpen(boolean z) {
            if (TomatoLiveFragment.this.isTaskSocket) {
                TomatoLiveFragment.this.isTaskSocket = false;
            }
            TomatoLiveFragment.this.isSocketReConn = z;
            TomatoLiveFragment.this.isConnectingChatService = false;
            TomatoLiveFragment.this.reConnectCountOver = false;
            if (z) {
                TomatoLiveFragment.this.addSocketTipMsg(R$string.fq_reconnect_suc);
                TomatoLiveFragment.this.isStartGetRoomInfo = true;
                TomatoLiveFragment.this.sendLiveInitInfoRequest();
                TomatoLiveFragment.this.handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$32$Wczx5QgBYG7AQSr9pJoTxx5_P3I
                    @Override // java.lang.Runnable
                    public final void run() {
                        TomatoLiveFragment.AnonymousClass32.this.lambda$onOpen$0$TomatoLiveFragment$32();
                    }
                });
            } else {
                TomatoLiveFragment.this.addSocketTipMsg(R$string.fq_connect_suc);
                if (AppUtils.isConsumptionPermissionUser() && TomatoLiveFragment.this.myselfEnterMessageEvent != null) {
                    TomatoLiveFragment tomatoLiveFragment = TomatoLiveFragment.this;
                    tomatoLiveFragment.onBackThreadReceiveMessage(tomatoLiveFragment.myselfEnterMessageEvent);
                }
            }
            if (TomatoLiveFragment.this.myUserInfoEntity != null && TomatoLiveFragment.this.myUserInfoEntity.isOfflinePrivateMsg()) {
                ((TomatoLivePresenter) ((BaseFragment) TomatoLiveFragment.this).mPresenter).onSendOfflinePrivateMsg();
            }
            TomatoLiveFragment.this.isSocketClose = false;
            TomatoLiveFragment.this.isSocketError = false;
            TomatoLiveFragment.this.handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$32$6kbjCz7bxZJ2ykTljdTkIfqy3_w
                @Override // java.lang.Runnable
                public final void run() {
                    TomatoLiveFragment.AnonymousClass32.this.lambda$onOpen$1$TomatoLiveFragment$32();
                }
            });
        }

        public /* synthetic */ void lambda$onOpen$0$TomatoLiveFragment$32() {
            TomatoLiveFragment.this.changePrivateMessageNetStatus(true);
        }

        public /* synthetic */ void lambda$onOpen$1$TomatoLiveFragment$32() {
            TomatoLiveFragment.this.tvInput.setText(R$string.fq_talk_something);
        }

        @Override // com.tomatolive.library.websocket.interfaces.OnWebSocketStatusListener
        public void onClose() {
            TomatoLiveFragment.this.isSocketClose = true;
        }

        @Override // com.tomatolive.library.websocket.interfaces.OnWebSocketStatusListener
        public void onError(boolean z, String str) {
            if (str == null || !str.contains("HTTP/1.1 403")) {
                TomatoLiveFragment.this.isSocketError = true;
                TomatoLiveFragment.this.addSocketTipMsg(R$string.fq_connect_fail);
                return;
            }
            TomatoLiveFragment.this.startTokenDialogService();
            TomatoLiveFragment.this.onFinishActivity();
        }

        @Override // com.tomatolive.library.websocket.interfaces.OnWebSocketStatusListener
        public void reConnecting() {
            TomatoLiveFragment.this.isConnectingChatService = true;
            TomatoLiveFragment.this.addSocketTipMsg(R$string.fq_start_reconnect_socket);
            TomatoLiveFragment.this.handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$32$5b41jCiys9NEbXMlFkiSBmEaLf0
                @Override // java.lang.Runnable
                public final void run() {
                    TomatoLiveFragment.AnonymousClass32.this.lambda$reConnecting$2$TomatoLiveFragment$32();
                }
            });
            ((TomatoLivePresenter) ((BaseFragment) TomatoLiveFragment.this).mPresenter).getWebSocketAddress(TomatoLiveFragment.this.liveId, "2");
        }

        public /* synthetic */ void lambda$reConnecting$2$TomatoLiveFragment$32() {
            TomatoLiveFragment.this.tvInput.setText(R$string.fq_reconnect_socket_input_title);
        }

        @Override // com.tomatolive.library.websocket.interfaces.OnWebSocketStatusListener
        public void reConnectCountOver() {
            TomatoLiveFragment.this.isConnectingChatService = false;
            TomatoLiveFragment.this.reConnectCountOver = true;
            TomatoLiveFragment.this.handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$32$I2uKRWGuh6F9pMiSaw_LWkfkLok
                @Override // java.lang.Runnable
                public final void run() {
                    TomatoLiveFragment.AnonymousClass32.this.lambda$reConnectCountOver$3$TomatoLiveFragment$32();
                }
            });
        }

        public /* synthetic */ void lambda$reConnectCountOver$3$TomatoLiveFragment$32() {
            TomatoLiveFragment.this.tvInput.setText(R$string.fq_click_reconnect);
            TomatoLiveFragment.this.changePrivateMessageNetStatus(false);
        }
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onWebSocketAddressSuccess(LiveEntity liveEntity) {
        this.socketUrl = AppUtils.formatLiveSocketUrl(liveEntity.wsAddress, this.liveId, this.myUserInfoEntity.getUserId(), "2", liveEntity.k);
        WsManager wsManager = this.wsManager;
        if (wsManager != null) {
            wsManager.reconnect(this.socketUrl);
        }
    }

    @Override // com.tomatolive.library.ui.view.iview.ITomatoLiveView
    public void onWebSocketAddressFail() {
        addSocketTipMsg(R$string.fq_connect_fail);
        WsManager wsManager = this.wsManager;
        if (wsManager != null) {
            wsManager.resetCount();
            this.wsManager.setStatus(WsStatus.CONNECT_FAIL);
            this.isConnectingChatService = false;
            this.reConnectCountOver = true;
            TextView textView = this.tvInput;
            if (textView != null) {
                textView.setText(R$string.fq_click_reconnect);
            }
        }
        changePrivateMessageNetStatus(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addSocketTipMsg(@StringRes int i) {
        final ChatEntity chatEntity = new ChatEntity();
        chatEntity.setMsgText(getString(i));
        chatEntity.setMsgType(7);
        handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$xs77xG601qNd3prhjTo0eYyVMZg
            @Override // java.lang.Runnable
            public final void run() {
                TomatoLiveFragment.this.lambda$addSocketTipMsg$24$TomatoLiveFragment(chatEntity);
            }
        });
    }

    public /* synthetic */ void lambda$addSocketTipMsg$24$TomatoLiveFragment(ChatEntity chatEntity) {
        this.mLiveChatMsgView.addChatMsg(chatEntity);
    }

    private void stopSocket() {
        WsManager wsManager = this.wsManager;
        if (wsManager != null) {
            wsManager.stopService();
            this.wsManager = null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x0629, code lost:
        if (r1.equals("1") != false) goto L325;
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x06a5, code lost:
        if (r1.equals("recommend") != false) goto L351;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x062f  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x064a  */
    @Override // com.tomatolive.library.websocket.interfaces.BackgroundSocketCallBack
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onBackThreadReceiveMessage(SocketMessageEvent socketMessageEvent) {
        char c;
        char c2;
        int i = 0;
        if (!AppUtils.isSocketEventSuc(socketMessageEvent.code)) {
            showToast(socketMessageEvent.message);
            String str = socketMessageEvent.code;
            int hashCode = str.hashCode();
            if (hashCode != 1445) {
                if (hashCode == 1477268995 && str.equals(ConstantUtils.GIFT_NEED_UPDATE)) {
                    c2 = 0;
                    if (c2 != 0) {
                        if (!this.isGiftListUpdating) {
                            this.isGiftListUpdating = true;
                            ((TomatoLivePresenter) this.mPresenter).getGiftList();
                        }
                        handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$ZlG_04c1YG5baA_zsyiVdaxzF24
                            @Override // java.lang.Runnable
                            public final void run() {
                                TomatoLiveFragment.this.lambda$onBackThreadReceiveMessage$25$TomatoLiveFragment();
                            }
                        });
                        return;
                    } else if (c2 == 1) {
                        this.isNormalBan = true;
                        this.banPostTimeLeft = socketMessageEvent.resultData.remainTime;
                        handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$6F6rM8sccdkAcB9ZDIlGJb-CeJ8
                            @Override // java.lang.Runnable
                            public final void run() {
                                TomatoLiveFragment.this.lambda$onBackThreadReceiveMessage$26$TomatoLiveFragment();
                            }
                        });
                        return;
                    } else {
                        return;
                    }
                }
                c2 = 65535;
                if (c2 != 0) {
                }
            } else {
                if (str.equals(ConstantUtils.BAN_MSG)) {
                    c2 = 1;
                    if (c2 != 0) {
                    }
                }
                c2 = 65535;
                if (c2 != 0) {
                }
            }
        } else {
            final SocketMessageEvent.ResultData resultData = socketMessageEvent.resultData;
            if (resultData != null && !this.mActivity.isFinishing() && this.mainHandler != null && this.workHandler != null) {
                String str2 = socketMessageEvent.messageType;
                switch (str2.hashCode()) {
                    case -1981791680:
                        if (str2.equals(ConnectSocketParams.MESSAGE_MSG_BROADCAST_TYPE)) {
                            c = 28;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1603387347:
                        if (str2.equals(ConnectSocketParams.MESSAGE_OPEN_NOBILITY_BROADCAST_TYPE)) {
                            c = 20;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1598856750:
                        if (str2.equals(ConnectSocketParams.MESSAGE_BANPOSTALL_TYPE)) {
                            c = '\b';
                            break;
                        }
                        c = 65535;
                        break;
                    case -1483460454:
                        if (str2.equals(ConnectSocketParams.MESSAGE_CONVERT_PAID_ROOM)) {
                            c = ')';
                            break;
                        }
                        c = 65535;
                        break;
                    case -1469736309:
                        if (str2.equals(ConnectSocketParams.MESSAGE_AUDIO_SEAT_CHANGE)) {
                            c = '9';
                            break;
                        }
                        c = 65535;
                        break;
                    case -1330790228:
                        if (str2.equals(ConnectSocketParams.MESSAGE_INTIMATE_TASK_ACCEPT)) {
                            c = '-';
                            break;
                        }
                        c = 65535;
                        break;
                    case -1302490523:
                        if (str2.equals(ConnectSocketParams.MESSAGE_CONSUME_NOTIFY_TYPE)) {
                            c = 22;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1268961704:
                        if (str2.equals(ConnectSocketParams.MESSAGE_INTIMATE_TASK_CHARGE)) {
                            c = '0';
                            break;
                        }
                        c = 65535;
                        break;
                    case -1256385881:
                        if (str2.equals(ConnectSocketParams.MESSAGE_TOKEN_INVALID_NOTIFY_TYPE)) {
                            c = 15;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1244355024:
                        if (str2.equals(ConnectSocketParams.MESSAGE_PK_LIANMAI_END_TYPE)) {
                            c = '\"';
                            break;
                        }
                        c = 65535;
                        break;
                    case -1242004544:
                        if (str2.equals(ConnectSocketParams.MESSAGE_CHAT_RECEIPT_TYPE)) {
                            c = 29;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1088127726:
                        if (str2.equals(ConnectSocketParams.MESSAGE_AUDIO_DISCONNECT)) {
                            c = '4';
                            break;
                        }
                        c = 65535;
                        break;
                    case -1052404422:
                        if (str2.equals(ConnectSocketParams.MESSAGE_UPDATE_PAID_ROOM_PULL_STREAM_URL)) {
                            c = '*';
                            break;
                        }
                        c = 65535;
                        break;
                    case -1039689911:
                        if (str2.equals(ConnectSocketParams.MESSAGE_NOTIFY_TYPE)) {
                            c = 11;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1033917736:
                        if (str2.equals(ConnectSocketParams.MESSAGE_PK_LIANMAI_SUCCESS_TYPE)) {
                            c = 31;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1000581427:
                        if (str2.equals(ConnectSocketParams.MESSAGE_AUDIO_SEAT_STATUS)) {
                            c = ':';
                            break;
                        }
                        c = 65535;
                        break;
                    case -993690229:
                        if (str2.equals(ConnectSocketParams.MESSAGE_PROP_SEND_TYPE)) {
                            c = 26;
                            break;
                        }
                        c = 65535;
                        break;
                    case -992867598:
                        if (str2.equals(ConnectSocketParams.MESSAGE_GRAB_GIFTBOX_BROADCAST_TYPE)) {
                            c = 25;
                            break;
                        }
                        c = 65535;
                        break;
                    case -941691210:
                        if (str2.equals(ConnectSocketParams.MESSAGE_UNIVERSAL_BROADCAST_TYPE)) {
                            c = 19;
                            break;
                        }
                        c = 65535;
                        break;
                    case -842142792:
                        if (str2.equals(ConnectSocketParams.MESSAGE_INTIMATE_TASK_REFUSE)) {
                            c = '.';
                            break;
                        }
                        c = 65535;
                        break;
                    case -635004876:
                        if (str2.equals(ConnectSocketParams.MESSAGE_AUDIO_CONNECT)) {
                            c = '2';
                            break;
                        }
                        c = 65535;
                        break;
                    case -634778976:
                        if (str2.equals(ConnectSocketParams.MESSAGE_FORBID_LIVE_TYPE)) {
                            c = '\r';
                            break;
                        }
                        c = 65535;
                        break;
                    case -633171513:
                        if (str2.equals(ConnectSocketParams.MESSAGE_AUDIO_ENTER_SEAT)) {
                            c = '=';
                            break;
                        }
                        c = 65535;
                        break;
                    case -566357442:
                        if (str2.equals(ConnectSocketParams.MESSAGE_CHAT_BUY_LIVE_TICKET_TYPE)) {
                            c = 30;
                            break;
                        }
                        c = 65535;
                        break;
                    case -535278809:
                        if (str2.equals(ConnectSocketParams.MESSAGE_PK_START_TYPE)) {
                            c = ' ';
                            break;
                        }
                        c = 65535;
                        break;
                    case -370196576:
                        if (str2.equals(ConnectSocketParams.MESSAGE_GENERAL_FLUTTERSCREEN_BROADCAST_TYPE)) {
                            c = 21;
                            break;
                        }
                        c = 65535;
                        break;
                    case -355282718:
                        if (str2.equals(ConnectSocketParams.MESSAGE_LIVE_DRAW_FINISHED)) {
                            c = '\'';
                            break;
                        }
                        c = 65535;
                        break;
                    case -339185956:
                        if (str2.equals(ConnectSocketParams.MESSAGE_BALANCE_TYPE)) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    case -337843889:
                        if (str2.equals(ConnectSocketParams.MESSAGE_BAN_POST_TYPE)) {
                            c = 7;
                            break;
                        }
                        c = 65535;
                        break;
                    case -236148015:
                        if (str2.equals(ConnectSocketParams.MESSAGE_LIVECONTROL_TYPE)) {
                            c = '\f';
                            break;
                        }
                        c = 65535;
                        break;
                    case -234370210:
                        if (str2.equals(ConnectSocketParams.MESSAGE_AUDIO_CONNECT_CANCEL)) {
                            c = '7';
                            break;
                        }
                        c = 65535;
                        break;
                    case -148968596:
                        if (str2.equals(ConnectSocketParams.MESSAGE_TURNTABLE_STATUS_UPDATE_TYPE)) {
                            c = 27;
                            break;
                        }
                        c = 65535;
                        break;
                    case -21216891:
                        if (str2.equals(ConnectSocketParams.MESSAGE_POSTINTERVAL_TYPE)) {
                            c = 4;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3052376:
                        if (str2.equals(ConnectSocketParams.MESSAGE_CHAT_TYPE)) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3172656:
                        if (str2.equals(ConnectSocketParams.MESSAGE_GIFT_TYPE)) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    case 16548271:
                        if (str2.equals(ConnectSocketParams.MESSAGE_USER_PRIVATE_MESSAGE)) {
                            c = '(';
                            break;
                        }
                        c = 65535;
                        break;
                    case 96667762:
                        if (str2.equals(ConnectSocketParams.MESSAGE_ENTER_TYPE)) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case 98509126:
                        if (str2.equals(ConnectSocketParams.MESSAGE_GOOUT_TYPE)) {
                            c = '\n';
                            break;
                        }
                        c = 65535;
                        break;
                    case 99368259:
                        if (str2.equals(ConnectSocketParams.MESSAGE_LIVEADMIN_GOOUT_TYPE)) {
                            c = '\t';
                            break;
                        }
                        c = 65535;
                        break;
                    case 102846135:
                        if (str2.equals("leave")) {
                            c = 5;
                            break;
                        }
                        c = 65535;
                        break;
                    case 106691808:
                        if (str2.equals(ConnectSocketParams.MESSAGE_PK_END_TYPE)) {
                            c = '$';
                            break;
                        }
                        c = 65535;
                        break;
                    case 132753966:
                        if (str2.equals(ConnectSocketParams.MESSAGE_PK_FIRST_KILL_TYPE)) {
                            c = '#';
                            break;
                        }
                        c = 65535;
                        break;
                    case 188071978:
                        if (str2.equals(ConnectSocketParams.MESSAGE_AUDIO_PLAY)) {
                            c = '<';
                            break;
                        }
                        c = 65535;
                        break;
                    case 317295308:
                        if (str2.equals(ConnectSocketParams.MESSAGE_USER_GRADE_TYPE)) {
                            c = 16;
                            break;
                        }
                        c = 65535;
                        break;
                    case 395254178:
                        if (str2.equals(ConnectSocketParams.MESSAGE_NOBILITY_TRUMPET_BROADCAST_TYPE)) {
                            c = 18;
                            break;
                        }
                        c = 65535;
                        break;
                    case 441119852:
                        if (str2.equals(ConnectSocketParams.MESSAGE_PUT_GIFT_BOX_TYPE)) {
                            c = 23;
                            break;
                        }
                        c = 65535;
                        break;
                    case 441614241:
                        if (str2.equals(ConnectSocketParams.MESSAGE_INTIMATE_TASK_SHOW)) {
                            c = ',';
                            break;
                        }
                        c = 65535;
                        break;
                    case 443530333:
                        if (str2.equals(ConnectSocketParams.MESSAGE_AUDIO_CONNECT_INVITE)) {
                            c = '5';
                            break;
                        }
                        c = 65535;
                        break;
                    case 487782924:
                        if (str2.equals(ConnectSocketParams.MESSAGE_LIVEADMIN_BANPOST_TYPE)) {
                            c = 6;
                            break;
                        }
                        c = 65535;
                        break;
                    case 692415848:
                        if (str2.equals(ConnectSocketParams.MESSAGE_AUDIO_CONNECT_REFUSE)) {
                            c = '6';
                            break;
                        }
                        c = 65535;
                        break;
                    case 720694193:
                        if (str2.equals(ConnectSocketParams.MESSAGE_INTIMATE_TASK_CHARGE_COMPLETE)) {
                            c = '1';
                            break;
                        }
                        c = 65535;
                        break;
                    case 798249924:
                        if (str2.equals(ConnectSocketParams.MESSAGE_LIVE_SETTING_TYPE)) {
                            c = 14;
                            break;
                        }
                        c = 65535;
                        break;
                    case 805483582:
                        if (str2.equals(ConnectSocketParams.MESSAGE_START_INTIMATE_TASK)) {
                            c = '+';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1225787890:
                        if (str2.equals(ConnectSocketParams.MESSAGE_LIVE_DRAW_START)) {
                            c = '&';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1253899162:
                        if (str2.equals(ConnectSocketParams.MESSAGE_AUDIO_CONNECT_APPLY)) {
                            c = '>';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1316826486:
                        if (str2.equals(ConnectSocketParams.MESSAGE_INTIMATE_TASK_BID_FAILED)) {
                            c = '/';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1332305199:
                        if (str2.equals(ConnectSocketParams.MESSAGE_AUDIO_CONNECT_SUCCESS)) {
                            c = '3';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1374344608:
                        if (str2.equals(ConnectSocketParams.MESSAGE_PK_ASSIST_KING)) {
                            c = '%';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1453750945:
                        if (str2.equals(ConnectSocketParams.MESSAGE_UPDATE_GAME_RECOMMEND)) {
                            c = '?';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1536462846:
                        if (str2.equals(ConnectSocketParams.MESSAGE_AUDIO_QUIET)) {
                            c = '8';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1585377747:
                        if (str2.equals(ConnectSocketParams.MESSAGE_PK_NOTIFY_FP_TYPE)) {
                            c = '!';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1680327801:
                        if (str2.equals(ConnectSocketParams.MESSAGE_GIFT_TRUMPET_TYPE)) {
                            c = 17;
                            break;
                        }
                        c = 65535;
                        break;
                    case 2021199175:
                        if (str2.equals(ConnectSocketParams.MESSAGE_GRAB_GIFTBOX_NOTIFIED_TYPE)) {
                            c = 24;
                            break;
                        }
                        c = 65535;
                        break;
                    case 2095840248:
                        if (str2.equals(ConnectSocketParams.MESSAGE_AUDIO_USER_LIKE)) {
                            c = ';';
                            break;
                        }
                        c = 65535;
                        break;
                    default:
                        c = 65535;
                        break;
                }
                switch (c) {
                    case 0:
                        if (!resultData.isQMTaskGift() || NumberUtils.string2int(resultData.giftNum) <= 1) {
                            dealGiftMsgFormSocket(resultData);
                            return;
                        }
                        int string2int = NumberUtils.string2int(resultData.giftNum);
                        resultData.giftNum = "1";
                        while (i < string2int) {
                            dealGiftMsgFormSocket(resultData);
                            i++;
                        }
                        return;
                    case 1:
                        dealEnterMsgFromSocket(resultData);
                        return;
                    case 2:
                        if (resultData.isPrivateMsg()) {
                            resultData.sysNoticeType = ConnectSocketParams.MESSAGE_CHAT_TYPE;
                            dealPrivateMsgFromSocket(resultData);
                            return;
                        }
                        dealChatMsgFromSocket(resultData);
                        return;
                    case 3:
                        dealUserBalanceMsgFromSocket(resultData);
                        return;
                    case 4:
                        int string2int2 = NumberUtils.string2int(resultData.postIntervalTimes);
                        if (string2int2 >= 0) {
                            this.postIntervalTimes = string2int2;
                            return;
                        }
                        return;
                    case 5:
                        handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$6NpejthXrh303EFCPhbsPxNVx1M
                            @Override // java.lang.Runnable
                            public final void run() {
                                TomatoLiveFragment.this.lambda$onBackThreadReceiveMessage$27$TomatoLiveFragment(resultData);
                            }
                        });
                        return;
                    case 6:
                        dealSuperBanPostMsgFromSocket(resultData);
                        return;
                    case 7:
                        dealBanPostMsgFromSocket(resultData);
                        return;
                    case '\b':
                        dealBannedAllPostMsgFormSocket(resultData);
                        return;
                    case '\t':
                    case '\n':
                        dealKickOutMsgFromSocket(resultData);
                        return;
                    case 11:
                        dealNotifyMsgFromSocket(resultData);
                        return;
                    case '\f':
                        handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$pn7wo3grIHldVjTFEQLyJCNBnKA
                            @Override // java.lang.Runnable
                            public final void run() {
                                TomatoLiveFragment.this.lambda$onBackThreadReceiveMessage$28$TomatoLiveFragment(resultData);
                            }
                        });
                        return;
                    case '\r':
                        return;
                    case 14:
                        dealLiveSettingMsgFromSocket(resultData);
                        return;
                    case 15:
                        startTokenDialogService();
                        onFinishActivity();
                        return;
                    case 16:
                        if (TextUtils.equals(resultData.userId, this.myUserInfoEntity.getUserId())) {
                            this.myUserInfoEntity.setExpGrade(resultData.afterGrade);
                            InputTextMsgForAudienceDialog inputTextMsgForAudienceDialog = this.mInputTextMsgDialog;
                            if (inputTextMsgForAudienceDialog != null) {
                                inputTextMsgForAudienceDialog.setMyUserGrade(this.myUserInfoEntity.getExpGrade());
                            }
                        }
                        handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$rcxc6hVQdTUkYa0NMlSvNyD8LuI
                            @Override // java.lang.Runnable
                            public final void run() {
                                TomatoLiveFragment.this.lambda$onBackThreadReceiveMessage$29$TomatoLiveFragment();
                            }
                        });
                        dealExpGradeUpdate(resultData);
                        return;
                    case 17:
                        if (!resultData.isQMTaskGift() || NumberUtils.string2int(resultData.giftNum) <= 1) {
                            dealGiftNoticeMsgFromSocket(resultData);
                            return;
                        }
                        int string2int3 = NumberUtils.string2int(resultData.giftNum);
                        resultData.giftNum = "1";
                        while (i < string2int3) {
                            dealGiftNoticeMsgFromSocket(resultData);
                            i++;
                        }
                        return;
                    case 18:
                        resultData.sysNoticeType = ConnectSocketParams.MESSAGE_NOBILITY_TRUMPET_BROADCAST_TYPE;
                        dealSysNoticeMsgFromSocket(resultData);
                        return;
                    case 19:
                        resultData.sysNoticeType = ConnectSocketParams.MESSAGE_UNIVERSAL_BROADCAST_TYPE;
                        dealSysNoticeMsgFromSocket(resultData);
                        return;
                    case 20:
                        resultData.sysNoticeType = ConnectSocketParams.MESSAGE_OPEN_NOBILITY_BROADCAST_TYPE;
                        dealSysNoticeMsgFromSocket(resultData);
                        return;
                    case 21:
                        resultData.sysNoticeType = ConnectSocketParams.MESSAGE_GENERAL_FLUTTERSCREEN_BROADCAST_TYPE;
                        String str3 = resultData.type;
                        switch (str3.hashCode()) {
                            case -1671569065:
                                if (str3.equals(ConnectSocketParams.RESULT_DATA_ANCHOR_OPEN)) {
                                    i = 3;
                                    break;
                                }
                                i = -1;
                                break;
                            case -648591709:
                                if (str3.equals(ConnectSocketParams.RESULT_DATA_DAY_RANK_UP)) {
                                    i = 2;
                                    break;
                                }
                                i = -1;
                                break;
                            case 989204668:
                                break;
                            case 1525144764:
                                if (str3.equals(ConnectSocketParams.RESULT_DATA_TYPE_HITNOTIFY)) {
                                    i = 1;
                                    break;
                                }
                                i = -1;
                                break;
                            default:
                                i = -1;
                                break;
                        }
                        if (i == 0) {
                            dealSysNoticeMsgFromSocket(resultData);
                            return;
                        } else if (i != 1) {
                            if (i == 2) {
                                resultData.sysNoticeType = ConnectSocketParams.RESULT_DATA_DAY_RANK_UP;
                                dealAnchorInfoNoticeMsgFromSocket(resultData);
                                return;
                            } else if (i == 3) {
                                resultData.sysNoticeType = ConnectSocketParams.RESULT_DATA_ANCHOR_OPEN;
                                dealAnchorInfoNoticeMsgFromSocket(resultData);
                                return;
                            } else {
                                return;
                            }
                        } else if (AppUtils.isEnableTurntable()) {
                            dealSysLuckMsgFromSocket(resultData);
                            return;
                        } else {
                            return;
                        }
                    case 22:
                        dealConsumeMsgFormSocket(resultData);
                        return;
                    case 23:
                        dealGiftBoxMsgFromSocket(resultData);
                        return;
                    case 24:
                        showToast(getString(R$string.fq_gift_box_toast_tips, resultData.presenterName, resultData.propNum, resultData.propName));
                        return;
                    case 25:
                        dealGiftBoxMsg(resultData);
                        return;
                    case 26:
                        dealPropMsgFormSocket(resultData);
                        return;
                    case 27:
                        handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$vrB1YxInFuLW-mYcSU8z-6I50q0
                            @Override // java.lang.Runnable
                            public final void run() {
                                TomatoLiveFragment.this.lambda$onBackThreadReceiveMessage$30$TomatoLiveFragment(resultData);
                            }
                        });
                        return;
                    case 28:
                        if (CacheUtils.isLocalCacheComponents(resultData.gameId)) {
                            String str4 = resultData.type;
                            int hashCode2 = str4.hashCode();
                            if (hashCode2 == 49) {
                                break;
                            } else {
                                if (hashCode2 == 50 && str4.equals("2")) {
                                    i = 1;
                                    if (i != 0) {
                                        dealBroadcastMsgFromSocket(resultData);
                                        return;
                                    } else if (i == 1) {
                                        resultData.sysNoticeType = ConnectSocketParams.MESSAGE_MSG_BROADCAST_TYPE_GAME;
                                        if (SPUtils.getInstance().getBoolean(ConstantUtils.NOTICE_GAME_KEY, true)) {
                                            dealGameNoticeMsgFromSocket(resultData);
                                            return;
                                        }
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                i = -1;
                                if (i != 0) {
                                }
                            }
                        } else {
                            return;
                        }
                        break;
                    case 29:
                        DBUtils.updatePrivateMsgDetail(resultData.senderId, resultData.messageId, resultData.status);
                        handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$ZxC9nRSr6C92FvhPtnTW43Q0fy8
                            @Override // java.lang.Runnable
                            public final void run() {
                                TomatoLiveFragment.this.lambda$onBackThreadReceiveMessage$31$TomatoLiveFragment(resultData);
                            }
                        });
                        return;
                    case 30:
                        updateAnchorContribution(resultData);
                        return;
                    case 31:
                        handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$mc-ZBTUMjjtQYc0t6w4x0tnyHRM
                            @Override // java.lang.Runnable
                            public final void run() {
                                TomatoLiveFragment.this.lambda$onBackThreadReceiveMessage$32$TomatoLiveFragment(resultData);
                            }
                        });
                        return;
                    case ' ':
                        handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$QMZ0jtH6KCzUqoqjvU6T7nvEAis
                            @Override // java.lang.Runnable
                            public final void run() {
                                TomatoLiveFragment.this.lambda$onBackThreadReceiveMessage$33$TomatoLiveFragment(resultData);
                            }
                        });
                        return;
                    case '!':
                        handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$kTH5yHaYTiK88XzQHA5kHG30loU
                            @Override // java.lang.Runnable
                            public final void run() {
                                TomatoLiveFragment.this.lambda$onBackThreadReceiveMessage$34$TomatoLiveFragment(resultData);
                            }
                        });
                        return;
                    case '\"':
                        handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$hdoi_eScjkqLGiXEgntgsKBFp0Y
                            @Override // java.lang.Runnable
                            public final void run() {
                                TomatoLiveFragment.this.lambda$onBackThreadReceiveMessage$35$TomatoLiveFragment();
                            }
                        });
                        return;
                    case '#':
                        handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$Ksaia3WYksOwcDLuIy6fRgj7e5o
                            @Override // java.lang.Runnable
                            public final void run() {
                                TomatoLiveFragment.this.lambda$onBackThreadReceiveMessage$36$TomatoLiveFragment(resultData);
                            }
                        });
                        return;
                    case '$':
                        handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$S5hTtYEia3HgEcagGclFbJlUXm4
                            @Override // java.lang.Runnable
                            public final void run() {
                                TomatoLiveFragment.this.lambda$onBackThreadReceiveMessage$37$TomatoLiveFragment(resultData);
                            }
                        });
                        return;
                    case '%':
                        if (!isLiveEnd()) {
                            resultData.sysNoticeType = ConnectSocketParams.MESSAGE_PK_ASSIST_KING;
                            dealGameNoticeMsgFromSocket(resultData);
                            return;
                        }
                        return;
                    case '&':
                        handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.33
                            @Override // java.lang.Runnable
                            public void run() {
                                SocketMessageEvent.ResultData resultData2 = resultData;
                                String str5 = resultData2.joinNum;
                                String str6 = resultData2.content;
                                String str7 = resultData2.price;
                                String str8 = resultData2.icon;
                                long string2int4 = NumberUtils.string2int(resultData2.duration, 0) * 60;
                                TomatoLiveFragment.this.liveItemEntity.giftMarkId = resultData.markId;
                                TomatoLiveFragment.this.liveItemEntity.drawStatus = "1";
                                TomatoLiveFragment tomatoLiveFragment = TomatoLiveFragment.this;
                                SocketMessageEvent.ResultData resultData3 = resultData;
                                tomatoLiveFragment.loadHdLotteryDrawInfo(resultData3.liveDrawRecordId, resultData3.prizeName, resultData3.prizeNum, resultData3.scope, resultData3.markId, str5, str6, str7, str8, string2int4, "1");
                            }
                        });
                        return;
                    case '\'':
                        handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.34
                            @Override // java.lang.Runnable
                            public void run() {
                                TomatoLiveFragment.this.mLiveAdBannerBottomView.onLotteryEnd();
                                TomatoLiveFragment.this.hdLotteryDrawingDialog.onLotteryEnd();
                            }
                        });
                        return;
                    case '(':
                        resultData.sysNoticeType = ConnectSocketParams.MESSAGE_USER_PRIVATE_MESSAGE;
                        dealPrivateMsgFromSocket(resultData);
                        return;
                    case ')':
                        if (!isLiveEnd()) {
                            this.isPayLive = true;
                            this.chargeType = resultData.chargeType;
                            this.ticketPrice = resultData.chargePrice;
                            LiveEntity liveEntity = this.liveListItemEntity;
                            liveEntity.chargeType = this.chargeType;
                            liveEntity.ticketPrice = this.ticketPrice;
                            handlerMainPost(new AnonymousClass35(resultData));
                            return;
                        }
                        return;
                    case '*':
                        ((TomatoLivePresenter) this.mPresenter).onTimerDelayAction(3L, new ResultCallBack<Object>() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.36
                            @Override // com.tomatolive.library.http.ResultCallBack
                            public void onError(int i2, String str5) {
                            }

                            @Override // com.tomatolive.library.http.ResultCallBack
                            public void onSuccess(Object obj) {
                                EventBus.getDefault().post(new ListDataUpdateEvent(true));
                                TomatoLiveFragment.this.liveListItemEntity.pullStreamUrl = resultData.pullStreamUrl;
                                TomatoLiveFragment.this.updatePullStreamUrl();
                                TomatoLiveFragment.this.switchStream();
                            }
                        });
                        return;
                    case '+':
                        dealIntimateTaskFromSocket(resultData);
                        return;
                    case ',':
                        handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.37
                            @Override // java.lang.Runnable
                            public void run() {
                                TomatoLiveFragment.this.mLiveAdBannerBottomView.dealIntimateTaskShowFromSocket(false, resultData);
                                TomatoLiveFragment tomatoLiveFragment = TomatoLiveFragment.this;
                                if (tomatoLiveFragment.isDialogFragmentAdded(tomatoLiveFragment.qmTaskListUserDialog)) {
                                    TomatoLiveFragment.this.qmTaskListUserDialog.onSendTaskListRequest();
                                } else if (!TextUtils.equals(resultData.putUserId, UserInfoManager.getInstance().getUserId()) && TomatoLiveFragment.this.mLiveAdBannerBottomView.getTaskListSize() > 1) {
                                    TomatoLiveFragment.this.mLiveAdBannerBottomView.showRedPoint();
                                }
                            }
                        });
                        return;
                    case '-':
                    case '.':
                    case '/':
                        showToast(resultData.text);
                        return;
                    case '0':
                        if (isDialogFragmentAdded(this.qmTaskListUserDialog)) {
                            this.qmTaskListUserDialog.updateTaskChargeList(resultData.intimateTaskChargeList);
                        }
                        this.mLiveAdBannerBottomView.dealIntimateTaskChargeFormSocket(resultData);
                        return;
                    case '1':
                        if (isDialogFragmentAdded(this.qmTaskListUserDialog)) {
                            this.qmTaskListUserDialog.completeTaskCharge(resultData.taskId);
                        }
                        this.mLiveAdBannerBottomView.dealIntimateTaskChargeCompleteFromSocket(resultData);
                        return;
                    case '2':
                        if (resultData.isCurrentLive(this.liveId, String.valueOf(this.liveCount))) {
                            handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.38
                                @Override // java.lang.Runnable
                                public void run() {
                                    TomatoLiveFragment tomatoLiveFragment = TomatoLiveFragment.this;
                                    SocketMessageEvent.ResultData resultData2 = resultData;
                                    tomatoLiveFragment.startRTC(resultData2.rtcAppId, resultData2.rtcToken, NumberUtils.string2int(resultData2.rtcUid), resultData.rtcRoomId);
                                }
                            });
                            return;
                        }
                        return;
                    case '3':
                        if (resultData.isCurrentLive(this.liveId, String.valueOf(this.liveCount))) {
                            handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.39
                                @Override // java.lang.Runnable
                                public void run() {
                                    if (TomatoLiveFragment.this.isVideoRoomType()) {
                                        TomatoLiveFragment.this.addYYLinkChatMsgNotice(((BaseFragment) TomatoLiveFragment.this).mContext.getString(R$string.fq_yy_chat_msg_video_audience_apply_tips, resultData.userName));
                                        TomatoLiveFragment.this.mLiveAdBannerBottomView.showYYSmallWindow(TomatoLiveFragment.this.formatVideoLinkDetailInfo(resultData));
                                        if (AppUtils.isCurrentLoginUser(resultData.userId)) {
                                            TomatoLiveFragment tomatoLiveFragment = TomatoLiveFragment.this;
                                            if (tomatoLiveFragment.isDialogFragmentAdded(tomatoLiveFragment.linkSendApplyDialog)) {
                                                TomatoLiveFragment.this.linkSendApplyDialog.updateCurrentUserLinkingStatus();
                                            }
                                        }
                                    }
                                }
                            });
                            return;
                        }
                        return;
                    case '4':
                        if (resultData.isCurrentLive(this.liveId, String.valueOf(this.liveCount))) {
                            handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.40
                                @Override // java.lang.Runnable
                                public void run() {
                                    TomatoLiveFragment.this.addYYLinkChatMsgNotice(((BaseFragment) TomatoLiveFragment.this).mContext.getString(R$string.fq_yy_chat_msg_disconnect_tips, resultData.userName));
                                    if (AppUtils.isCurrentLoginUser(resultData.userId) && resultData.isToastMsg()) {
                                        TomatoLiveFragment.this.showToast(resultData.text);
                                    }
                                    if (!TomatoLiveFragment.this.isVideoRoomType()) {
                                        TomatoLiveFragment.this.yyLinkSeatListView.removeUserLink(resultData.userId);
                                        if (AppUtils.isCurrentLoginUser(resultData.userId)) {
                                            if (TextUtils.equals("1", resultData.type)) {
                                                TomatoLiveFragment.this.stopRTC();
                                            }
                                            TomatoLiveFragment.this.updateYYLinkIconView(null);
                                            TomatoLiveFragment tomatoLiveFragment = TomatoLiveFragment.this;
                                            tomatoLiveFragment.dismissDialogFragment(tomatoLiveFragment.linkSendApplyDialog);
                                        }
                                    } else if (AppUtils.isCurrentLoginUser(resultData.userId)) {
                                        LogManager.t("视频房，自己RTC需要断开了。。");
                                        TomatoLiveFragment.this.disconnectVideoLink(false);
                                    } else {
                                        TomatoLiveFragment.this.mLiveAdBannerBottomView.dismissYYSmallWindow();
                                    }
                                }
                            });
                            return;
                        }
                        return;
                    case '5':
                        if (resultData.isCurrentLive(this.liveId, String.valueOf(this.liveCount))) {
                            handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.41
                                @Override // java.lang.Runnable
                                public void run() {
                                    TomatoLiveFragment.this.showAnchorInviteUserDialog(resultData.anchorAvatar);
                                }
                            });
                            return;
                        }
                        return;
                    case '6':
                        if (resultData.isCurrentLive(this.liveId, String.valueOf(this.liveCount))) {
                            handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.42
                                @Override // java.lang.Runnable
                                public void run() {
                                    if (AppUtils.isCurrentLoginUser(resultData.userId)) {
                                        if (resultData.isToastMsg()) {
                                            TomatoLiveFragment.this.showToast(resultData.text);
                                        }
                                        if (TomatoLiveFragment.this.isVideoRoomType()) {
                                            TomatoLiveFragment tomatoLiveFragment = TomatoLiveFragment.this;
                                            tomatoLiveFragment.dismissDialogFragment(tomatoLiveFragment.linkSendApplyDialog);
                                        }
                                    }
                                }
                            });
                            return;
                        }
                        return;
                    case '7':
                        if (resultData.isCurrentLive(this.liveId, String.valueOf(this.liveCount))) {
                            handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.43
                                @Override // java.lang.Runnable
                                public void run() {
                                    if (AppUtils.isCurrentLoginUser(resultData.userId)) {
                                        TomatoLiveFragment tomatoLiveFragment = TomatoLiveFragment.this;
                                        if (tomatoLiveFragment.isDialogFragmentAdded(tomatoLiveFragment.linkSendApplyDialog)) {
                                            TomatoLiveFragment tomatoLiveFragment2 = TomatoLiveFragment.this;
                                            tomatoLiveFragment2.dismissDialogFragment(tomatoLiveFragment2.linkSendApplyDialog);
                                        }
                                    }
                                }
                            });
                            return;
                        }
                        return;
                    case '8':
                        if (resultData.isCurrentLive(this.liveId, String.valueOf(this.liveCount))) {
                            handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$SaEY8U30QA954KU0Wo1Fpc6mtDc
                                @Override // java.lang.Runnable
                                public final void run() {
                                    TomatoLiveFragment.this.lambda$onBackThreadReceiveMessage$38$TomatoLiveFragment(resultData);
                                }
                            });
                            return;
                        }
                        return;
                    case '9':
                        if (resultData.isCurrentLive(this.liveId, String.valueOf(this.liveCount))) {
                            handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.44
                                @Override // java.lang.Runnable
                                public void run() {
                                    int string2int4 = NumberUtils.string2int(resultData.quantity, 8);
                                    TomatoLiveFragment.this.yyLinkSeatListView.changeSeatNumMode(string2int4);
                                    TomatoLiveFragment tomatoLiveFragment = TomatoLiveFragment.this;
                                    if (tomatoLiveFragment.isDialogFragmentAdded(tomatoLiveFragment.linkSendApplyDialog)) {
                                        TomatoLiveFragment.this.linkSendApplyDialog.updateVoiceSeatChange(string2int4);
                                    }
                                }
                            });
                            return;
                        }
                        return;
                    case ':':
                        if (resultData.isCurrentLive(this.liveId, String.valueOf(this.liveCount))) {
                            handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.45
                                @Override // java.lang.Runnable
                                public void run() {
                                    TomatoLiveFragment.this.yyLinkSeatListView.switchUserLockMode(NumberUtils.string2int(resultData.seat), resultData.seatStatus);
                                }
                            });
                            return;
                        }
                        return;
                    case ';':
                        if (resultData.isCurrentLive(this.liveId, String.valueOf(this.liveCount))) {
                            handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.46
                                @Override // java.lang.Runnable
                                public void run() {
                                    YYLinkSeatListView yYLinkSeatListView = TomatoLiveFragment.this.yyLinkSeatListView;
                                    SocketMessageEvent.ResultData resultData2 = resultData;
                                    yYLinkSeatListView.updateLikeCount(resultData2.userId, resultData2.quantity);
                                }
                            });
                            return;
                        }
                        return;
                    case '<':
                        if (resultData.isCurrentLive(this.liveId, String.valueOf(this.liveCount))) {
                            handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.47
                                @Override // java.lang.Runnable
                                public void run() {
                                    if (TomatoLiveFragment.this.isVideoRoomType()) {
                                        List<String> list = resultData.userIdList;
                                        if (list == null || list.isEmpty()) {
                                            TomatoLiveFragment.this.mLiveAdBannerBottomView.stopYYVoiceAnim();
                                        } else {
                                            TomatoLiveFragment.this.mLiveAdBannerBottomView.showYYVoiceAnim();
                                        }
                                    }
                                    if (TomatoLiveFragment.this.isVoiceRoomType()) {
                                        TomatoLiveFragment.this.yyLinkSeatListView.setUserSpeakBySocket(resultData.userIdList);
                                    }
                                }
                            });
                            return;
                        }
                        return;
                    case '=':
                        if (resultData.isCurrentLive(this.liveId, String.valueOf(this.liveCount))) {
                            handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.48
                                @Override // java.lang.Runnable
                                public void run() {
                                    if (TomatoLiveFragment.this.isVoiceRoomType()) {
                                        TomatoLiveFragment.this.addYYLinkChatMsgNotice(((BaseFragment) TomatoLiveFragment.this).mContext.getString(R$string.fq_yy_chat_msg_voice_audience_apply_tips, resultData.userName));
                                    }
                                    TomatoLiveFragment.this.yyLinkSeatListView.userJoinLinkSeat(TomatoLiveFragment.this.formatUserJoinLinkSeat(resultData));
                                    if (AppUtils.isCurrentLoginUser(resultData.userId)) {
                                        TomatoLiveFragment.this.updateYYLinkIconView("0");
                                        TomatoLiveFragment tomatoLiveFragment = TomatoLiveFragment.this;
                                        if (tomatoLiveFragment.isDialogFragmentAdded(tomatoLiveFragment.linkSendApplyDialog)) {
                                            TomatoLiveFragment.this.linkSendApplyDialog.updateCurrentUserLinkingStatus();
                                        }
                                    }
                                }
                            });
                            return;
                        }
                        return;
                    case '>':
                        if (resultData.isCurrentLive(this.liveId, String.valueOf(this.liveCount))) {
                            handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.49
                                @Override // java.lang.Runnable
                                public void run() {
                                    TomatoLiveFragment.this.addYYLinkChatMsgNotice(TomatoLiveFragment.this.isVoiceRoomType() ? ((BaseFragment) TomatoLiveFragment.this).mContext.getString(R$string.fq_yy_apply_up, resultData.userName) : ((BaseFragment) TomatoLiveFragment.this).mContext.getString(R$string.fq_yy_apply_video_up, resultData.userName));
                                }
                            });
                            return;
                        }
                        return;
                    case '?':
                        handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.50
                            @Override // java.lang.Runnable
                            public void run() {
                                TomatoLiveFragment.this.liveRecommendGameId = resultData.gameId;
                                TomatoLiveFragment.this.showRecommendComponentsView();
                            }
                        });
                        return;
                    default:
                        return;
                }
            }
        }
    }

    public /* synthetic */ void lambda$onBackThreadReceiveMessage$25$TomatoLiveFragment() {
        dismissDialogFragment(this.giftBottomDialog);
    }

    public /* synthetic */ void lambda$onBackThreadReceiveMessage$29$TomatoLiveFragment() {
        LivePusherInfoView livePusherInfoView = this.mLivePusherInfoView;
        if (livePusherInfoView != null) {
            livePusherInfoView.updateUserGradeInfo(this.myUserInfoEntity.getExpGrade());
        }
    }

    public /* synthetic */ void lambda$onBackThreadReceiveMessage$31$TomatoLiveFragment(SocketMessageEvent.ResultData resultData) {
        PrivateMsgDialog privateMsgDialog = this.privateMsgDialog;
        if (privateMsgDialog != null && privateMsgDialog.isAdded()) {
            this.privateMsgDialog.changeMsgStatus(resultData.messageId, resultData.status);
        }
    }

    public /* synthetic */ void lambda$onBackThreadReceiveMessage$32$TomatoLiveFragment(SocketMessageEvent.ResultData resultData) {
        if (!isLiveEnd()) {
            adjustPkInfoViewLayout();
            PKInfoView pKInfoView = this.mPKInfoView;
            String str = this.liveId;
            AnchorEntity anchorEntity = this.anchorItemEntity;
            pKInfoView.showLMSuccessView(str, anchorEntity.nickname, anchorEntity.avatar, resultData.matcherUserId, resultData.matcherLiveId, resultData.matcherAvatar, resultData.matcherUserName, true);
        }
    }

    public /* synthetic */ void lambda$onBackThreadReceiveMessage$33$TomatoLiveFragment(SocketMessageEvent.ResultData resultData) {
        if (!isLiveEnd()) {
            this.linkMicPKType.set(ConstantUtils.PK_TYPE_PK_PROCESSING);
            this.mPKInfoView.onPKStart(NumberUtils.string2long(resultData.pkCountDownTime), NumberUtils.string2long(resultData.punishCountDownTime));
        }
    }

    public /* synthetic */ void lambda$onBackThreadReceiveMessage$34$TomatoLiveFragment(SocketMessageEvent.ResultData resultData) {
        if (!isLiveEnd()) {
            this.mPKInfoView.initAssistData(resultData.anchorALiveId, resultData.anchorAFP, resultData.anchorAPopularity, resultData.anchorAAssists, resultData.anchorBLiveId, resultData.anchorBFP, resultData.anchorBPopularity, resultData.anchorBAssists);
        }
    }

    public /* synthetic */ void lambda$onBackThreadReceiveMessage$35$TomatoLiveFragment() {
        if (!isLiveEnd()) {
            dismissDialogFragment(this.pkRankDialog);
            stopLinkMicPk();
        }
    }

    public /* synthetic */ void lambda$onBackThreadReceiveMessage$36$TomatoLiveFragment(SocketMessageEvent.ResultData resultData) {
        if (!isLiveEnd()) {
            this.mPKInfoView.dealFirstKill(resultData.liveId, resultData.avatar);
        }
    }

    public /* synthetic */ void lambda$onBackThreadReceiveMessage$37$TomatoLiveFragment(SocketMessageEvent.ResultData resultData) {
        if (!isLiveEnd()) {
            stopPKTimerDisposable();
            this.linkMicPKType.set(ConstantUtils.PK_TYPE_PK_ENDING);
            this.mPKInfoView.onPKEnd(resultData.anchorALiveId, resultData.anchorAFP, resultData.anchorAPopularity, resultData.anchorAAssists, resultData.anchorBLiveId, resultData.anchorBFP, resultData.anchorBPopularity, resultData.anchorBAssists);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tomatolive.library.ui.activity.live.TomatoLiveFragment$35  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass35 implements Runnable {
        final /* synthetic */ SocketMessageEvent.ResultData val$resultData;

        AnonymousClass35(SocketMessageEvent.ResultData resultData) {
            this.val$resultData = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TomatoLiveFragment.this.onFragmentInteractionListener != null) {
                ((TomatoLivePresenter) ((BaseFragment) TomatoLiveFragment.this).mPresenter).onTimerDelayAction(4L, new ResultCallBack<Object>() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.35.1
                    @Override // com.tomatolive.library.http.ResultCallBack
                    public void onError(int i, String str) {
                    }

                    @Override // com.tomatolive.library.http.ResultCallBack
                    public void onSuccess(Object obj) {
                        TomatoLiveFragment.this.onFragmentInteractionListener.updateLiveRoomInfo();
                    }
                });
            }
            if (!this.val$resultData.isNeedBuyTicket()) {
                TomatoLiveFragment.this.showPayLiveTips();
                return;
            }
            TomatoLiveFragment tomatoLiveFragment = TomatoLiveFragment.this;
            tomatoLiveFragment.payLiveTipsDialog = PayLiveTipsDialog.newInstance(this.val$resultData.freeWatchTime, AppUtils.formatMoneyUnitStr(((BaseFragment) tomatoLiveFragment).mContext, TomatoLiveFragment.this.ticketPrice, false), new SimplePayLiveCallback() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.35.2
                @Override // com.tomatolive.library.ui.interfaces.impl.SimplePayLiveCallback, com.tomatolive.library.ui.interfaces.OnPayLiveCallback
                public void onPayEnterClickListener(final View view) {
                    super.onPayEnterClickListener(view);
                    TomatoLiveFragment.this.isPayLiveTipsDialog = false;
                    if (TomatoLiveFragment.this.isConsumptionPermissionUser()) {
                        view.setEnabled(false);
                        ((TomatoLivePresenter) ((BaseFragment) TomatoLiveFragment.this).mPresenter).onBuyLiveTicket(TomatoLiveFragment.this.liveId, new ResultCallBack<MyAccountEntity>() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.35.2.1
                            public void onSuccess(MyAccountEntity myAccountEntity) {
                                view.setEnabled(true);
                                DBUtils.savePayLiveInfo(TomatoLiveFragment.this.liveId, TomatoLiveFragment.this.liveCount, String.valueOf(System.currentTimeMillis()));
                                TomatoLiveFragment.this.showToast(R$string.fq_pay_live_ticket_verification_toast);
                                TomatoLiveFragment.this.updateUserBalance(myAccountEntity.getAccountBalance());
                                TomatoLiveFragment.this.isFirstGetMyBalanceGift = false;
                                TomatoLiveFragment.this.showPayLiveTips();
                                TomatoLiveFragment.this.payLiveTipsDialogOnRelease();
                            }

                            @Override // com.tomatolive.library.http.ResultCallBack
                            public void onError(int i, String str) {
                                view.setEnabled(true);
                                if (i == 300006) {
                                    AppUtils.onRechargeListener(((BaseFragment) TomatoLiveFragment.this).mContext);
                                }
                            }
                        });
                        return;
                    }
                    AppUtils.onLoginListener(((BaseFragment) TomatoLiveFragment.this).mContext);
                }

                @Override // com.tomatolive.library.ui.interfaces.impl.SimplePayLiveCallback, com.tomatolive.library.ui.interfaces.OnPayLiveCallback
                public void onPayExitClickListener() {
                    super.onPayExitClickListener();
                    TomatoLiveFragment.this.isPayLiveTipsDialog = false;
                    TomatoLiveFragment.this.onFinishActivity();
                }

                @Override // com.tomatolive.library.ui.interfaces.impl.SimplePayLiveCallback, com.tomatolive.library.ui.interfaces.OnPayLiveCallback
                public void onPayCancelListener() {
                    super.onPayCancelListener();
                    TomatoLiveFragment.this.isPayLiveTipsDialog = false;
                }
            });
            TomatoLiveFragment.this.payLiveTipsDialog.show(TomatoLiveFragment.this.getChildFragmentManager());
            TomatoLiveFragment.this.isPayLiveTipsDialog = true;
        }
    }

    public /* synthetic */ void lambda$onBackThreadReceiveMessage$38$TomatoLiveFragment(SocketMessageEvent.ResultData resultData) {
        if (AppUtils.isCurrentLoginUser(resultData.userId)) {
            RTCController rTCController = this.rtcController;
            if (rTCController != null) {
                rTCController.muteLocalAudio(resultData.isMuteStatus());
                showToast(!resultData.isMuteStatus() ? R$string.fq_yy_user_open_microphone_tips : R$string.fq_yy_user_disable_microphone_tips);
                SPUtils.getInstance().put(ConstantUtils.MUTE_KEY, resultData.isMuteStatus());
            }
            if (resultData.isToastMsg()) {
                showToast(resultData.text);
            }
        }
        if (isVoiceRoomType()) {
            this.yyLinkSeatListView.switchUserMuteMode(resultData.userId, !resultData.isMuteStatus());
            if (AppUtils.isCurrentLoginUser(resultData.userId)) {
                updateYYLinkIconView(resultData.isQuiet);
                if (isDialogFragmentAdded(this.linkSendApplyDialog)) {
                    this.linkSendApplyDialog.updateCurrentUserMuteStatus(resultData.isQuiet);
                }
            }
        }
        if (isVideoRoomType()) {
            this.mLiveAdBannerBottomView.updateYYLinkMuteStatus(resultData.isQuiet);
            if (isDialogFragmentAdded(this.linkSendApplyDialog)) {
                this.linkSendApplyDialog.updateCurrentUserMuteStatus(resultData.isQuiet);
            }
        }
    }

    private void dealIntimateTaskFromSocket(SocketMessageEvent.ResultData resultData) {
        synchronized (TomatoLiveFragment.class) {
            if (this.intimateTaskQueue == null) {
                this.intimateTaskQueue = new ConcurrentLinkedQueue<>();
            }
            if (this.intimateTaskQueue.size() == 9999) {
                this.intimateTaskQueue.poll();
            }
            this.intimateTaskQueue.offer(resultData);
            sendWorkHandlerEmptyMessage(ConstantUtils.INTIMATE_TASK_NOTICE);
        }
    }

    private void dealPrivateMsgFromSocket(SocketMessageEvent.ResultData resultData) {
        synchronized (TomatoLiveFragment.class) {
            if (this.privateMsgQueue == null) {
                this.privateMsgQueue = new ConcurrentLinkedQueue<>();
            }
            if (this.privateMsgQueue.size() == 9999) {
                this.privateMsgQueue.poll();
            }
            this.privateMsgQueue.offer(resultData);
            sendWorkHandlerEmptyMessage(10006);
        }
    }

    private void dealGameNoticeMsgFromSocket(SocketMessageEvent.ResultData resultData) {
        synchronized (TomatoLiveFragment.class) {
            if (this.gameNoticeQueue == null) {
                this.gameNoticeQueue = new ConcurrentLinkedQueue<>();
            }
            if (this.gameNoticeQueue.size() == 9999) {
                this.gameNoticeQueue.poll();
            }
            this.gameNoticeQueue.offer(resultData);
        }
        sendWorkHandlerEmptyMessage(ConstantUtils.GAME_NOTICE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: dealLotteryMsgFromSocket */
    public void lambda$onBackThreadReceiveMessage$30$TomatoLiveFragment(SocketMessageEvent.ResultData resultData) {
        if (AppUtils.isEnableTurntable() && !isLuxuryBoomStatus()) {
            onLotteryBoomOpen(resultData.propUrl, resultData.boomMultiple, resultData.boomRemainTime, resultData.boomTotalTime, resultData.turntableType);
            LotteryDialog lotteryDialog = this.mLotteryDialog;
            if (lotteryDialog != null && lotteryDialog.isResumed()) {
                this.mLotteryDialog.executeBoom(resultData.turntableType == 20);
            }
        }
    }

    private void dealSysLuckMsgFromSocket(SocketMessageEvent.ResultData resultData) {
        synchronized (TomatoLiveFragment.class) {
            if (this.luckNoticeQueue == null) {
                this.luckNoticeQueue = new ConcurrentLinkedQueue<>();
            }
            if (this.luckNoticeQueue.size() == 9999) {
                this.luckNoticeQueue.poll();
            }
            this.luckNoticeQueue.offer(resultData);
        }
        sendWorkHandlerEmptyMessageDelayed(ConstantUtils.SYS_LUCK_HIT, 4000L);
    }

    private void dealGiftBoxMsgFromSocket(final SocketMessageEvent.ResultData resultData) {
        handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$uZGsELSsZJz0tnN2QSIKiuYh_30
            @Override // java.lang.Runnable
            public final void run() {
                TomatoLiveFragment.this.lambda$dealGiftBoxMsgFromSocket$39$TomatoLiveFragment(resultData);
            }
        });
    }

    public /* synthetic */ void lambda$dealGiftBoxMsgFromSocket$39$TomatoLiveFragment(SocketMessageEvent.ResultData resultData) {
        GiftBoxEntity giftBoxEntity = new GiftBoxEntity();
        giftBoxEntity.expirationTime = NumberUtils.string2long(resultData.expirationTime);
        giftBoxEntity.openTime = NumberUtils.string2long(resultData.openTime);
        giftBoxEntity.giftBoxUniqueCode = resultData.giftBoxUniqueCode;
        giftBoxEntity.presenterAvatar = resultData.presenterAvatar;
        giftBoxEntity.presenterId = resultData.presenterId;
        giftBoxEntity.presenterName = resultData.presenterName;
        giftBoxEntity.userId = this.myUserInfoEntity.getUserId();
        giftBoxEntity.liveId = this.liveId;
        this.mGiftBoxView.addOneBox(giftBoxEntity);
    }

    private void dealGiftNoticeMsgFromSocket(SocketMessageEvent.ResultData resultData) {
        synchronized (TomatoLiveFragment.class) {
            if (this.giftNoticeQueue == null) {
                this.giftNoticeQueue = new ConcurrentLinkedQueue<>();
            }
            if (this.giftNoticeQueue.size() == 9999) {
                this.giftNoticeQueue.poll();
            }
            this.giftNoticeQueue.offer(resultData);
        }
        sendWorkHandlerEmptyMessage(10004);
    }

    private void dealAnchorInfoNoticeMsgFromSocket(SocketMessageEvent.ResultData resultData) {
        synchronized (TomatoLiveFragment.class) {
            if (this.anchorInfoNoticeQueue == null) {
                this.anchorInfoNoticeQueue = new ConcurrentLinkedQueue<>();
            }
            if (this.anchorInfoNoticeQueue.size() == 9999) {
                this.anchorInfoNoticeQueue.poll();
            }
            this.anchorInfoNoticeQueue.offer(resultData);
        }
        sendWorkHandlerEmptyMessage(10011);
    }

    private void dealSysNoticeMsgFromSocket(SocketMessageEvent.ResultData resultData) {
        synchronized (TomatoLiveFragment.class) {
            if (this.sysNoticeQueue == null) {
                this.sysNoticeQueue = new ConcurrentLinkedQueue<>();
            }
            if (this.sysNoticeQueue.size() == 9999) {
                this.sysNoticeQueue.poll();
            }
            this.sysNoticeQueue.offer(resultData);
        }
        sendWorkHandlerEmptyMessage(10005);
    }

    private void dealConsumeMsgFormSocket(final SocketMessageEvent.ResultData resultData) {
        char c;
        updateAnchorContribution(resultData);
        String str = resultData.type;
        int hashCode = str.hashCode();
        if (hashCode == -903754697) {
            if (str.equals(ConstantUtils.SOCKET_CONSUME_TYPE_RENEW_NOBILITY)) {
                c = 2;
            }
            c = 65535;
        } else if (hashCode != -736437516) {
            if (hashCode == 1524196987 && str.equals(ConstantUtils.SOCKET_CONSUME_TYPE_OPEN_GUARD)) {
                c = 0;
            }
            c = 65535;
        } else {
            if (str.equals("openNobility")) {
                c = 1;
            }
            c = 65535;
        }
        if (c == 0) {
            if (isVoiceRoomType()) {
                this.yyLinkSeatListView.updateUserGuardType(resultData.userId, resultData.guardType);
            }
            handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$a2CBuF1VXm0vMEz7B1X7X0i4eUg
                @Override // java.lang.Runnable
                public final void run() {
                    TomatoLiveFragment.this.lambda$dealConsumeMsgFormSocket$40$TomatoLiveFragment(resultData);
                }
            });
            addBigAnim(resultData, ConstantUtils.BIG_ANIM_OPEN_GUARD_TYPE);
            this.liveAnimationView.loadGuardOpenAnimation(resultData);
        } else if (c == 1) {
            if (TextUtils.equals(this.myUserInfoEntity.getUserId(), resultData.userId)) {
                ((TomatoLivePresenter) this.mPresenter).getTrumpetStatus();
                handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$fdoTl7lZOQ0bqPVKJjtCsflv8Xs
                    @Override // java.lang.Runnable
                    public final void run() {
                        TomatoLiveFragment.this.lambda$dealConsumeMsgFormSocket$41$TomatoLiveFragment();
                    }
                });
                this.myNobilityType = resultData.nobilityType;
                UserInfoManager.getInstance().setNobilityType(this.myNobilityType);
            }
            if (isVoiceRoomType()) {
                this.yyLinkSeatListView.updateUserNobility(resultData.userId, resultData.nobilityType);
            }
            handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$auUq-OIRuMMtuGlw_l4MMK40ANI
                @Override // java.lang.Runnable
                public final void run() {
                    TomatoLiveFragment.this.lambda$dealConsumeMsgFormSocket$42$TomatoLiveFragment(resultData);
                }
            });
            if (resultData.isBigAnimRegionShowNotify() && AppUtils.isCanShowOpenNobilityAnim(resultData.nobilityType)) {
                addBigAnim(resultData, ConstantUtils.BIG_ANIM_OPEN_NOBILITY_TYPE);
            }
            if (resultData.isLeftAnimRegionShowNotify()) {
                this.liveAnimationView.loadNobilityOpenAnimation(resultData);
            }
        } else if (c == 2) {
            if (TextUtils.equals(this.myUserInfoEntity.getUserId(), resultData.userId)) {
                ((TomatoLivePresenter) this.mPresenter).getTrumpetStatus();
                handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$ZVoXjdu7LZF2kWSzzF4IKv464DE
                    @Override // java.lang.Runnable
                    public final void run() {
                        TomatoLiveFragment.this.lambda$dealConsumeMsgFormSocket$43$TomatoLiveFragment();
                    }
                });
                this.myNobilityType = resultData.nobilityType;
                UserInfoManager.getInstance().setNobilityType(this.myNobilityType);
            }
            handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$IK634fgdNPUEvQKmVBdrDW2yXKE
                @Override // java.lang.Runnable
                public final void run() {
                    TomatoLiveFragment.this.lambda$dealConsumeMsgFormSocket$44$TomatoLiveFragment(resultData);
                }
            });
        }
    }

    public /* synthetic */ void lambda$dealConsumeMsgFormSocket$40$TomatoLiveFragment(SocketMessageEvent.ResultData resultData) {
        LivePusherInfoView livePusherInfoView = this.mLivePusherInfoView;
        if (livePusherInfoView != null) {
            livePusherInfoView.updateOpenGuardCount(resultData.anchorGuardCount);
        }
        ChatEntity chatEntity = new ChatEntity();
        chatEntity.setMsgType(12);
        chatEntity.setMsgSendName(resultData.userName);
        chatEntity.setExpGrade(resultData.expGrade);
        chatEntity.setGuardType(NumberUtils.string2int(resultData.guardType));
        chatEntity.setNobilityType(resultData.nobilityType);
        chatEntity.setMarkUrls(resultData.markUrls);
        chatEntity.setMsgText(AppUtils.getGuardTypeStr(this.mContext, resultData.guardType));
        this.mLiveChatMsgView.addChatMsg(chatEntity);
        this.mLiveChatMsgView.updateGuardTypeItemDataByUid(resultData.userId, NumberUtils.string2int(resultData.guardType));
        this.mLivePusherInfoView.sortUserList(resultData.userId, resultData.guardType, resultData.expGrade, resultData.nobilityType, resultData.role);
        if (TextUtils.equals(resultData.userId, this.myUserInfoEntity.getUserId())) {
            GuardItemEntity guardItemEntity = this.guardItemEntity;
            guardItemEntity.userGuardType = resultData.guardType;
            InputTextMsgForAudienceDialog inputTextMsgForAudienceDialog = this.mInputTextMsgDialog;
            if (inputTextMsgForAudienceDialog != null) {
                inputTextMsgForAudienceDialog.setMyGuardType(NumberUtils.string2int(guardItemEntity.userGuardType));
            }
        }
    }

    public /* synthetic */ void lambda$dealConsumeMsgFormSocket$41$TomatoLiveFragment() {
        this.giftBottomDialog.updateBackPackCount();
    }

    public /* synthetic */ void lambda$dealConsumeMsgFormSocket$42$TomatoLiveFragment(SocketMessageEvent.ResultData resultData) {
        if (resultData.isChatRegionShowNotify()) {
            ChatEntity chatEntity = new ChatEntity();
            chatEntity.setMsgType(14);
            chatEntity.setMsgSendName(resultData.userName);
            chatEntity.setExpGrade(resultData.expGrade);
            chatEntity.setGuardType(NumberUtils.string2int(resultData.guardType));
            chatEntity.setNobilityType(resultData.nobilityType);
            chatEntity.setMarkUrls(resultData.markUrls);
            chatEntity.setMsgText(getString(R$string.fq_nobility_msg_open_tips, AppUtils.getNobilityBadgeName(this.mContext, resultData.nobilityType)));
            this.mLiveChatMsgView.addChatMsg(chatEntity);
        }
        this.mLiveChatMsgView.updateNobilityTypeItemDataByUid(resultData.userId, resultData.nobilityType);
        this.mLivePusherInfoView.sortUserList(resultData.userId, resultData.guardType, resultData.expGrade, resultData.nobilityType, resultData.role);
    }

    public /* synthetic */ void lambda$dealConsumeMsgFormSocket$43$TomatoLiveFragment() {
        this.giftBottomDialog.updateBackPackCount();
    }

    public /* synthetic */ void lambda$dealConsumeMsgFormSocket$44$TomatoLiveFragment(SocketMessageEvent.ResultData resultData) {
        if (resultData.isChatRegionShowNotify()) {
            ChatEntity chatEntity = new ChatEntity();
            chatEntity.setMsgType(14);
            chatEntity.setMsgSendName(resultData.userName);
            chatEntity.setExpGrade(resultData.expGrade);
            chatEntity.setGuardType(NumberUtils.string2int(resultData.guardType));
            chatEntity.setNobilityType(resultData.nobilityType);
            chatEntity.setMarkUrls(resultData.markUrls);
            chatEntity.setMsgText(getString(R$string.fq_nobility_msg_renewal_tips, AppUtils.getNobilityBadgeName(this.mContext, resultData.nobilityType)));
            this.mLiveChatMsgView.addChatMsg(chatEntity);
        }
        this.mLiveChatMsgView.updateNobilityTypeItemDataByUid(resultData.userId, resultData.nobilityType);
        this.mLivePusherInfoView.sortUserList(resultData.userId, resultData.guardType, resultData.expGrade, resultData.nobilityType, resultData.role);
    }

    private void dealMyPropMsgFormSocket(SocketMessageEvent.ResultData resultData) {
        GiftItemEntity giftItemEntity = new GiftItemEntity();
        giftItemEntity.bigAnimType = ConstantUtils.BIG_ANIM_PROP_TYPE;
        giftItemEntity.duration = NumberUtils.string2int(resultData.duration);
        giftItemEntity.activeTime = NumberUtils.string2int(resultData.activeTime);
        GiftIndexEntity giftIndexEntity = this.myPropIndexMap.get(resultData.propId);
        if (giftIndexEntity == null) {
            giftIndexEntity = new GiftIndexEntity();
            giftIndexEntity.sendIndex++;
            this.isContinueCombo = false;
            this.myPropIndexMap.put(resultData.propId, giftIndexEntity);
        } else if (giftIndexEntity.countDownStartTime == 0) {
            giftIndexEntity.sendIndex++;
            this.isContinueCombo = false;
        } else if (System.currentTimeMillis() - giftIndexEntity.countDownStartTime > NumberUtils.formatMillisecond(giftItemEntity.activeTime)) {
            giftIndexEntity.sendIndex = 1;
            giftIndexEntity.countDownStartTime = 0L;
            this.isContinueCombo = false;
        } else {
            giftIndexEntity.sendIndex++;
            this.isContinueCombo = true;
            giftIndexEntity.countDownStartTime = 0L;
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
            handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$-dDFK8oHIxVICetTX0VFER78VOE
                @Override // java.lang.Runnable
                public final void run() {
                    TomatoLiveFragment.this.lambda$dealMyPropMsgFormSocket$45$TomatoLiveFragment();
                }
            });
            WsManager wsManager = this.wsManager;
            if (wsManager != null) {
                wsManager.addLocalAnim(giftItemEntity);
            }
        }
        playMySelfAnimGift(giftItemEntity);
        showSelfGiftMsgOnChatList(giftItemEntity);
        LogEventUtils.uploadSendProp(this.anchorItemEntity, giftItemEntity, resultData.giftNum, this.liveId, this.myUserInfoEntity.expGrade);
    }

    private void dealReceivePropMsgFromSocket(SocketMessageEvent.ResultData resultData) {
        long currentTimeMillis = System.currentTimeMillis();
        GiftItemEntity giftItemEntity = new GiftItemEntity();
        giftItemEntity.bigAnimType = ConstantUtils.BIG_ANIM_PROP_TYPE;
        giftItemEntity.animalUrl = resultData.animalUrl;
        giftItemEntity.duration = NumberUtils.string2int(resultData.duration);
        giftItemEntity.activeTime = NumberUtils.string2int(resultData.activeTime);
        if (!this.receivePropMap.containsKey(resultData.userId)) {
            HashMap hashMap = new HashMap(8);
            GiftIndexEntity giftIndexEntity = new GiftIndexEntity();
            giftIndexEntity.createTime = currentTimeMillis;
            giftIndexEntity.sendIndex = 1;
            hashMap.put(resultData.propId, giftIndexEntity);
            this.receivePropMap.put(resultData.userId, hashMap);
            giftItemEntity.sendIndex = giftIndexEntity.sendIndex;
        } else {
            Map<String, GiftIndexEntity> map = this.receivePropMap.get(resultData.userId);
            GiftIndexEntity giftIndexEntity2 = map.get(resultData.propId);
            if (giftIndexEntity2 == null) {
                giftIndexEntity2 = new GiftIndexEntity();
                giftIndexEntity2.createTime = currentTimeMillis;
                giftIndexEntity2.sendIndex = 1;
                map.put(resultData.propId, giftIndexEntity2);
            } else {
                if (currentTimeMillis - giftIndexEntity2.createTime < NumberUtils.formatMillisecond(giftItemEntity.activeTime + giftItemEntity.duration)) {
                    giftIndexEntity2.sendIndex++;
                } else {
                    giftIndexEntity2.sendIndex = 1;
                }
                giftIndexEntity2.createTime = currentTimeMillis;
            }
            giftItemEntity.sendIndex = giftIndexEntity2.sendIndex;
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
            WsManager wsManager = this.wsManager;
            if (wsManager != null) {
                wsManager.addReceiveBigAnim(giftItemEntity);
            }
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

    private void dealLiveSettingMsgFromSocket(SocketMessageEvent.ResultData resultData) {
        String str = resultData.changeType;
        if (((str.hashCode() == 1559674578 && str.equals(ConnectSocketParams.MESSAGE_SPEAKLEVEL_TYPE)) ? (char) 0 : (char) 65535) == 0) {
            this.speakLevel = resultData.changeValue;
            final ChatEntity chatEntity = new ChatEntity();
            chatEntity.setMsgText(getString(R$string.fq_speak_level_tip_for_socket, this.speakLevel));
            chatEntity.setExpGrade(this.speakLevel);
            chatEntity.setMsgType(11);
            handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$0G_OsQdcDhtMSZL9DlrANX9DpDk
                @Override // java.lang.Runnable
                public final void run() {
                    TomatoLiveFragment.this.lambda$dealLiveSettingMsgFromSocket$46$TomatoLiveFragment(chatEntity);
                }
            });
        }
    }

    public /* synthetic */ void lambda$dealLiveSettingMsgFromSocket$46$TomatoLiveFragment(ChatEntity chatEntity) {
        this.mLiveChatMsgView.addChatMsg(chatEntity);
    }

    private void dealBroadcastMsgFromSocket(SocketMessageEvent.ResultData resultData) {
        final ChatEntity chatEntity = new ChatEntity();
        chatEntity.setMsgText(resultData.content);
        chatEntity.setPropId(resultData.gameId);
        chatEntity.setMsgType(16);
        handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$EnB0Gh-F9k7onhhSwtFrXSBIiFo
            @Override // java.lang.Runnable
            public final void run() {
                TomatoLiveFragment.this.lambda$dealBroadcastMsgFromSocket$47$TomatoLiveFragment(chatEntity);
            }
        });
    }

    public /* synthetic */ void lambda$dealBroadcastMsgFromSocket$47$TomatoLiveFragment(ChatEntity chatEntity) {
        this.mLiveChatMsgView.addChatMsg(chatEntity);
    }

    private void dealKickOutMsgFromSocket(SocketMessageEvent.ResultData resultData) {
        if (TextUtils.equals(this.anchorId, resultData.userId)) {
            resultData.userName = getString(R$string.fq_anchor);
        }
        showReceiveMsgOnChatList(resultData, resultData.userName, 9);
        if (TextUtils.equals(this.myUserInfoEntity.getUserId(), resultData.targetId)) {
            startKickDialogService(resultData.tipsText);
            this.mainHandler.post(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.51
                @Override // java.lang.Runnable
                public void run() {
                    TomatoLiveFragment.this.onFinishActivity();
                }
            });
        }
    }

    private void dealGiftMsgFormSocket(final SocketMessageEvent.ResultData resultData) {
        if (!resultData.isScoreGift()) {
            updateAnchorContribution(resultData);
        }
        UserEntity userEntity = this.myUserInfoEntity;
        if (userEntity == null || !TextUtils.equals(userEntity.getUserId(), resultData.userId)) {
            playReceiveAnimOnMainThread(resultData);
            return;
        }
        playMySelfAnimOnMainThread(resultData);
        handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.52
            @Override // java.lang.Runnable
            public void run() {
                if (TomatoLiveFragment.this.liveItemEntity.isHdLotterySuccessToast(resultData.markId) && TomatoLiveFragment.this.hdLotteryDrawingDialog != null) {
                    TomatoLiveFragment.this.hdLotteryDrawingDialog.updatePartCount(NumberUtils.string2int(resultData.giftNum, 1));
                }
            }
        });
    }

    private void dealPropMsgFormSocket(SocketMessageEvent.ResultData resultData) {
        if (resultData.isPriceProps()) {
            updateAnchorContribution(resultData);
        }
        if (TextUtils.equals(this.myUserInfoEntity.getUserId(), resultData.userId)) {
            dealMyPropMsgFormSocket(resultData);
        } else {
            dealReceivePropMsgFromSocket(resultData);
        }
    }

    private void dealEnterMsgFromSocket(SocketMessageEvent.ResultData resultData) {
        this.isConnectingChatService = false;
        this.isSocketClose = false;
        this.isSocketError = false;
        if (!resultData.isEnterHideBoolean()) {
            synchronized (TomatoLiveFragment.class) {
                if (this.enterMsgQueue == null) {
                    this.enterMsgQueue = new ConcurrentLinkedQueue<>();
                }
                if (this.enterMsgQueue.size() == 9999) {
                    this.enterMsgQueue.poll();
                }
                this.enterMsgQueue.offer(resultData);
                sendWorkHandlerEmptyMessage(10002);
            }
            if (resultData.isEnterGuardType() || AppUtils.hasCar(resultData.carId)) {
                synchronized (TomatoLiveFragment.class) {
                    if (this.guardEnterMsgQueue == null) {
                        this.guardEnterMsgQueue = new ConcurrentLinkedQueue<>();
                    }
                    if (this.guardEnterMsgQueue.size() == 9999) {
                        this.guardEnterMsgQueue.poll();
                    }
                    this.guardEnterMsgQueue.offer(resultData);
                    sendWorkHandlerEmptyMessage(10003);
                }
            }
            if (!resultData.isHighNobility()) {
                return;
            }
            if (TextUtils.equals(this.myUserInfoEntity.getUserId(), resultData.userId) || resultData.isPlayNobilityEnterAnim()) {
                this.liveAnimationView.loadNobilityEnterAnimation(resultData);
            }
        } else if (TextUtils.equals(resultData.userId, this.myUserInfoEntity.getUserId())) {
            showToast(R$string.fq_hide_enter_live);
            this.myNobilityType = resultData.nobilityType;
            UserInfoManager.getInstance().setNobilityType(this.myNobilityType);
        }
    }

    private void dealChatMsgFromSocket(final SocketMessageEvent.ResultData resultData) {
        if (!this.shieldedList.contains(resultData.userId)) {
            this.chatContent = resultData.content;
            if (this.isTranOpen) {
                TranslationUtils.translationFromText(this.chatContent, new TranslationUtils.OnTransListener() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$FonNSdBqF71saknbNkyJshCarik
                    @Override // com.tomatolive.library.utils.TranslationUtils.OnTransListener
                    public final void onSuc(String str) {
                        TomatoLiveFragment.this.lambda$dealChatMsgFromSocket$48$TomatoLiveFragment(resultData, str);
                    }
                });
            } else {
                showReceiveMsgOnChatList(resultData, this.chatContent, 3);
            }
        }
    }

    public /* synthetic */ void lambda$dealChatMsgFromSocket$48$TomatoLiveFragment(SocketMessageEvent.ResultData resultData, String str) {
        showReceiveMsgOnChatList(resultData, str, 3);
    }

    private void dealUserBalanceMsgFromSocket(final SocketMessageEvent.ResultData resultData) {
        handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$VgBSOe112pelXp8W_IN93MzUfHo
            @Override // java.lang.Runnable
            public final void run() {
                TomatoLiveFragment.this.lambda$dealUserBalanceMsgFromSocket$49$TomatoLiveFragment(resultData);
            }
        });
    }

    public /* synthetic */ void lambda$dealUserBalanceMsgFromSocket$49$TomatoLiveFragment(SocketMessageEvent.ResultData resultData) {
        updateUserBalance(resultData.getAccountBalance());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: dealLiveControlMsgFromSocket */
    public void lambda$onBackThreadReceiveMessage$28$TomatoLiveFragment(SocketMessageEvent.ResultData resultData) {
        InputTextMsgForAudienceDialog inputTextMsgForAudienceDialog;
        InputTextMsgForAudienceDialog inputTextMsgForAudienceDialog2;
        boolean isManager = resultData.isManager();
        if (isManager) {
            showReceiveMsgOnChatList(resultData, resultData.userName, 6);
            if (TextUtils.equals(this.myUserInfoEntity.getUserId(), resultData.targetId)) {
                this.myUserInfoEntity.setRole("3");
                if (this.isSuperBan) {
                    InputTextMsgForAudienceDialog inputTextMsgForAudienceDialog3 = this.mInputTextMsgDialog;
                    if (inputTextMsgForAudienceDialog3 != null) {
                        inputTextMsgForAudienceDialog3.setBandPostBySuperManager();
                    }
                } else if (this.isNormalBan) {
                    InputTextMsgForAudienceDialog inputTextMsgForAudienceDialog4 = this.mInputTextMsgDialog;
                    if (inputTextMsgForAudienceDialog4 != null) {
                        inputTextMsgForAudienceDialog4.setBandOnePost(DateUtils.getClearTime(this.banPostTimeLeft));
                    }
                } else if (this.isAllBan && (inputTextMsgForAudienceDialog2 = this.mInputTextMsgDialog) != null) {
                    inputTextMsgForAudienceDialog2.cancelBandPost();
                }
            }
        } else if (TextUtils.equals(this.myUserInfoEntity.getUserId(), resultData.targetId)) {
            this.myUserInfoEntity.setRole("2");
            if (this.isAllBan && (inputTextMsgForAudienceDialog = this.mInputTextMsgDialog) != null) {
                inputTextMsgForAudienceDialog.setBanedAllPost();
            }
        }
        InputTextMsgForAudienceDialog inputTextMsgForAudienceDialog5 = this.mInputTextMsgDialog;
        if (inputTextMsgForAudienceDialog5 != null) {
            inputTextMsgForAudienceDialog5.setMyRole(this.myUserInfoEntity.getRole());
        }
        String str = isManager ? "3" : "2";
        this.mLiveChatMsgView.updateRoleItemDataByUid(resultData.targetId, str);
        if (isVoiceRoomType()) {
            this.yyLinkSeatListView.updateUserRole(resultData.targetId, str);
        }
        this.mLivePusherInfoView.sortUserList(resultData.targetId, null, null, -1, str);
    }

    private void dealNotifyMsgFromSocket(SocketMessageEvent.ResultData resultData) {
        String str = resultData.type;
        if (!TextUtils.isEmpty(str)) {
            final String str2 = resultData.typeMsg;
            char c = 65535;
            int hashCode = str.hashCode();
            if (hashCode != 50) {
                if (hashCode == 1568 && str.equals("11")) {
                    c = 1;
                }
            } else if (str.equals("2")) {
                c = 0;
            }
            if (c == 0) {
                handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$l2WBoOzZ_P1OHy9bnzWET3oPhK8
                    @Override // java.lang.Runnable
                    public final void run() {
                        TomatoLiveFragment.this.lambda$dealNotifyMsgFromSocket$50$TomatoLiveFragment(str2);
                    }
                });
            } else if (c == 1) {
                this.isBanGroup = true;
            }
        }
    }

    public /* synthetic */ void lambda$dealNotifyMsgFromSocket$50$TomatoLiveFragment(String str) {
        startHideTitleTimer(str);
        ChatEntity chatEntity = new ChatEntity();
        chatEntity.setMsgType(8);
        chatEntity.setMsgText(str);
        this.mLiveChatMsgView.addChatMsg(chatEntity);
    }

    private void dealBannedAllPostMsgFormSocket(SocketMessageEvent.ResultData resultData) {
        this.isAllBan = resultData.isBanAll();
        handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$JclKaHI1LLVaBZ2_1-96jKgmJA0
            @Override // java.lang.Runnable
            public final void run() {
                TomatoLiveFragment.this.lambda$dealBannedAllPostMsgFormSocket$51$TomatoLiveFragment();
            }
        });
        showReceiveMsgOnChatList(resultData, getString(this.isAllBan ? R$string.fq_text_input_banned_hint : R$string.fq_anchor_cancel_banned), 5);
    }

    public /* synthetic */ void lambda$dealBannedAllPostMsgFormSocket$51$TomatoLiveFragment() {
        InputTextMsgForAudienceDialog inputTextMsgForAudienceDialog;
        if (this.isAllBan) {
            if (AppUtils.isAudience(this.myUserInfoEntity.getRole()) && (inputTextMsgForAudienceDialog = this.mInputTextMsgDialog) != null) {
                inputTextMsgForAudienceDialog.setBanedAllPost();
            }
        } else if (this.isSuperBan) {
            InputTextMsgForAudienceDialog inputTextMsgForAudienceDialog2 = this.mInputTextMsgDialog;
            if (inputTextMsgForAudienceDialog2 != null) {
                inputTextMsgForAudienceDialog2.setBandPostBySuperManager();
            }
        } else if (this.isNormalBan) {
            InputTextMsgForAudienceDialog inputTextMsgForAudienceDialog3 = this.mInputTextMsgDialog;
            if (inputTextMsgForAudienceDialog3 != null) {
                inputTextMsgForAudienceDialog3.setBandOnePost(DateUtils.getClearTime(this.banPostTimeLeft));
            }
        } else {
            InputTextMsgForAudienceDialog inputTextMsgForAudienceDialog4 = this.mInputTextMsgDialog;
            if (inputTextMsgForAudienceDialog4 != null) {
                inputTextMsgForAudienceDialog4.cancelBandPost();
            }
        }
    }

    private void dealBanPostMsgFromSocket(final SocketMessageEvent.ResultData resultData) {
        final boolean isSomeoneBanPost = resultData.isSomeoneBanPost();
        if (TextUtils.equals(this.myUserInfoEntity.getUserId(), resultData.targetId)) {
            handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$WlawK2QuUuZETk3JM4H3icrssVE
                @Override // java.lang.Runnable
                public final void run() {
                    TomatoLiveFragment.this.lambda$dealBanPostMsgFromSocket$52$TomatoLiveFragment(isSomeoneBanPost, resultData);
                }
            });
        }
        if (TextUtils.equals(getString(R$string.fq_system), resultData.userName) || TextUtils.equals(this.anchorId, resultData.userId)) {
            resultData.userName = getString(R$string.fq_anchor);
        }
        showReceiveMsgOnChatList(resultData, resultData.userName, 4);
    }

    public /* synthetic */ void lambda$dealBanPostMsgFromSocket$52$TomatoLiveFragment(boolean z, SocketMessageEvent.ResultData resultData) {
        if (z) {
            executeMyNormalBan(resultData.duration);
        } else {
            clearMyNormalBan();
        }
    }

    private void dealSuperBanPostMsgFromSocket(SocketMessageEvent.ResultData resultData) {
        if (TextUtils.equals(this.myUserInfoEntity.getUserId(), resultData.targetId)) {
            this.isSuperBan = true;
            if (!this.isAllBan && this.mInputTextMsgDialog != null) {
                handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$RXgw5WzEKzc7KyDzLQtihlLQsPg
                    @Override // java.lang.Runnable
                    public final void run() {
                        TomatoLiveFragment.this.lambda$dealSuperBanPostMsgFromSocket$53$TomatoLiveFragment();
                    }
                });
            }
        }
        showReceiveMsgOnChatList(resultData, resultData.userName, 4);
    }

    public /* synthetic */ void lambda$dealSuperBanPostMsgFromSocket$53$TomatoLiveFragment() {
        this.mInputTextMsgDialog.setBandPostBySuperManager();
    }

    private void executeMyNormalBan(String str) {
        this.isNormalBan = true;
        this.banPostTimeLeft = str;
        if (this.mInputTextMsgDialog != null) {
            if (!this.isAllBan && !this.isSuperBan) {
                this.mInputTextMsgDialog.setBandOnePost(DateUtils.getClearTime(this.banPostTimeLeft));
            }
            dismissInputMsgDialog();
        }
    }

    private void clearMyNormalBan() {
        this.isNormalBan = false;
        if (this.isAllBan && AppUtils.isAudience(this.myUserInfoEntity.getRole())) {
            InputTextMsgForAudienceDialog inputTextMsgForAudienceDialog = this.mInputTextMsgDialog;
            if (inputTextMsgForAudienceDialog != null) {
                inputTextMsgForAudienceDialog.setBanedAllPost();
            }
        } else if (this.isSuperBan) {
            InputTextMsgForAudienceDialog inputTextMsgForAudienceDialog2 = this.mInputTextMsgDialog;
            if (inputTextMsgForAudienceDialog2 != null) {
                inputTextMsgForAudienceDialog2.setBandPostBySuperManager();
            }
        } else {
            InputTextMsgForAudienceDialog inputTextMsgForAudienceDialog3 = this.mInputTextMsgDialog;
            if (inputTextMsgForAudienceDialog3 != null) {
                inputTextMsgForAudienceDialog3.cancelBandPost();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: dealLeaveMsgFromSocket */
    public void lambda$onBackThreadReceiveMessage$27$TomatoLiveFragment(SocketMessageEvent.ResultData resultData) {
        if (AppUtils.isAnchor(resultData.role)) {
            this.isAutoGiftDialogFromWeekStar = false;
            LiveEndEntity liveEndEntity = resultData.lastLiveData;
            if (liveEndEntity == null) {
                liveEndEntity = new LiveEndEntity();
            }
            this.lastLiveEndEntity = liveEndEntity;
            LiveEndEntity liveEndEntity2 = this.lastLiveEndEntity;
            String str = liveEndEntity2.appId;
            String str2 = liveEndEntity2.openId;
            AnchorEntity anchorEntity = this.anchorItemEntity;
            liveEndEntity2.userId = anchorEntity.userId;
            liveEndEntity2.nickname = anchorEntity.nickname;
            liveEndEntity2.avatar = anchorEntity.avatar;
            liveEndEntity2.expGrade = anchorEntity.expGrade;
            liveEndEntity2.liveId = anchorEntity.liveId;
            liveEndEntity2.sex = anchorEntity.sex;
            liveEndEntity2.appId = str;
            liveEndEntity2.openId = str2;
            clearQMNoticeAnimView();
            ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue = this.intimateTaskQueue;
            if (concurrentLinkedQueue != null) {
                concurrentLinkedQueue.clear();
            }
            goToEnd();
            if (isPayLiveTicket() && isLiving()) {
                payLiveTipsDialogOnRelease();
                if (DBUtils.isPayLiveValidState(this.liveId, this.liveCount)) {
                    showPayLiveEvaluationDialog();
                } else {
                    dismissDialogFragment(this.liveEndEvaluationDialog);
                }
                DBUtils.deletePayLiveInfo(this.liveId, this.liveCount);
            }
            watchRecordReport();
            this.livingStartTime = 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showUserCard(UserEntity userEntity) {
        if (TextUtils.equals(userEntity.getUserId(), this.myUserInfoEntity.getUserId())) {
            showUserAvatarDialog(userEntity, false);
        } else if (TextUtils.equals(userEntity.getUserId(), this.anchorId)) {
            if (!this.isStartGetAnchorInfo) {
                ((TomatoLivePresenter) this.mPresenter).getAnchorInfo(userEntity.getUserId());
                this.isStartGetAnchorInfo = true;
            }
        } else if (userEntity.isRankHideBoolean()) {
            NobilityOpenTipsDialog.newInstance(13, new View.OnClickListener() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$y-tsj7YVPFsEODdwpane9DoBN_Q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TomatoLiveFragment.this.lambda$showUserCard$54$TomatoLiveFragment(view);
                }
            }).show(getChildFragmentManager());
        } else {
            showUserAvatarDialog(userEntity, true);
        }
    }

    public /* synthetic */ void lambda$showUserCard$54$TomatoLiveFragment(View view) {
        toNobilityOpenActivity();
    }

    private void showUserAvatarDialog(UserEntity userEntity, boolean z) {
        String avatar = userEntity.getAvatar();
        String name = TextUtils.isEmpty(userEntity.getName()) ? userEntity.nickname : userEntity.getName();
        String userId = userEntity.getUserId();
        String sex = userEntity.getSex();
        String signature = userEntity.getSignature();
        String expGrade = userEntity.getExpGrade();
        int guardType = userEntity.getGuardType();
        String role = userEntity.getRole();
        int nobilityType = userEntity.getNobilityType();
        boolean contains = this.shieldedList.contains(userId);
        boolean isHouseManager = AppUtils.isHouseManager(role);
        boolean isYearGuard = AppUtils.isYearGuard(guardType);
        boolean z2 = (!isHouseManager || !AppUtils.isAudience(this.myUserInfoEntity.getRole())) ? z : false;
        if (AppUtils.isHouseSuperManager(role)) {
            this.userSuperAvatarDialog = UserSuperAvatarDialog.newInstance(userId, avatar, name, sex, signature, expGrade, guardType);
            this.userSuperAvatarDialog.show(getChildFragmentManager());
        } else if (AppUtils.isNobilityUser(nobilityType)) {
            boolean z3 = z2;
            this.onUserCardCallback = new UserCardCallback(userId, name, 1, isHouseManager, contains, isYearGuard, AppUtils.cannotBannedNobility(nobilityType, this.nobilityTypeThresholdForHasPreventBanned));
            if (this.userNobilityAvatarDialog == null) {
                this.userNobilityAvatarDialog = UserNobilityAvatarDialog.newInstance(userEntity, z3, this.onUserCardCallback);
                this.userNobilityAvatarDialog.show(getChildFragmentManager());
                return;
            }
            this.bundleArgs = new Bundle();
            this.bundleArgs.putBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, z3);
            this.bundleArgs.putBoolean(ConstantUtils.BUNDLE_VALUE_IMPRESSION, false);
            this.bundleArgs.putBoolean(ConstantUtils.BUNDLE_VALUE_REPORT, false);
            this.bundleArgs.putParcelable(ConstantUtils.RESULT_ITEM, AppUtils.formatAnchorEntity(userEntity));
            this.userNobilityAvatarDialog.setArguments(this.bundleArgs);
            this.userNobilityAvatarDialog.setOnUserCardCallback(this.onUserCardCallback);
            showDialogFragment(this.userNobilityAvatarDialog);
        } else {
            boolean z4 = z2;
            if (AppUtils.isGuardUser(guardType)) {
                this.onUserCardCallback = new UserCardCallback(userId, name, 2, isHouseManager, contains, isYearGuard, false);
                if (this.userGuardAvatarDialog == null) {
                    this.userGuardAvatarDialog = UserGuardAvatarDialog.newInstance(userEntity, z4, this.onUserCardCallback);
                    this.userGuardAvatarDialog.show(getChildFragmentManager());
                    return;
                }
                this.bundleArgs = new Bundle();
                this.bundleArgs.putBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, z4);
                this.bundleArgs.putParcelable(ConstantUtils.RESULT_ITEM, AppUtils.formatAnchorEntity(userEntity));
                this.userGuardAvatarDialog.setArguments(this.bundleArgs);
                this.userGuardAvatarDialog.setOnUserCardCallback(this.onUserCardCallback);
                showDialogFragment(this.userGuardAvatarDialog);
                return;
            }
            this.onUserCardCallback = new UserCardCallback(userId, name, 3, isHouseManager, contains, isYearGuard, false);
            if (this.userAvatarDialog == null) {
                this.onUserCardCallback = new UserCardCallback(userId, name, 3, isHouseManager, contains, isYearGuard, false);
                this.userAvatarDialog = UserNormalAvatarDialog.newInstance(userEntity, z4, this.onUserCardCallback);
                this.userAvatarDialog.show(getChildFragmentManager());
                return;
            }
            this.bundleArgs = new Bundle();
            this.bundleArgs.putBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, z4);
            this.bundleArgs.putBoolean(ConstantUtils.BUNDLE_VALUE_IMPRESSION, false);
            this.bundleArgs.putBoolean(ConstantUtils.BUNDLE_VALUE_REPORT, false);
            this.bundleArgs.putParcelable(ConstantUtils.RESULT_ITEM, AppUtils.formatAnchorEntity(userEntity));
            this.userAvatarDialog.setArguments(this.bundleArgs);
            this.userAvatarDialog.setOnUserCardCallback(this.onUserCardCallback);
            showDialogFragment(this.userAvatarDialog);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void userAvatarDialogManager(final int i, final boolean z, final boolean z2, boolean z3, boolean z4, final String str, final String str2) {
        char c;
        String role = this.myUserInfoEntity.getRole();
        switch (role.hashCode()) {
            case 49:
                if (role.equals("1")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 50:
                if (role.equals("2")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 51:
                if (role.equals("3")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 52:
            default:
                c = 65535;
                break;
            case 53:
                if (role.equals("5")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
        }
        if (c == 0) {
            ((TomatoLivePresenter) this.mPresenter).showUserManageMenu(this.liveId, str2, new ResultCallBack<UserEntity>() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.53
                @Override // com.tomatolive.library.http.ResultCallBack
                public void onError(int i2, String str3) {
                }

                /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
                    if (android.text.TextUtils.equals(r3, r9.this$0.userAvatarDialog.getTargetId()) != false) goto L12;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:12:0x002b, code lost:
                    r2 = true;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
                    if (android.text.TextUtils.equals(r3, r9.this$0.userGuardAvatarDialog.getTargetId()) != false) goto L12;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:20:0x0068, code lost:
                    if (android.text.TextUtils.equals(r3, r9.this$0.userNobilityAvatarDialog.getTargetId()) != false) goto L12;
                 */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void onSuccess(UserEntity userEntity) {
                    int i2 = i;
                    boolean z5 = false;
                    if (i2 == 1) {
                        TomatoLiveFragment tomatoLiveFragment = TomatoLiveFragment.this;
                        if (tomatoLiveFragment.isShowDialogFragment(tomatoLiveFragment.userNobilityAvatarDialog)) {
                        }
                    } else if (i2 == 2) {
                        TomatoLiveFragment tomatoLiveFragment2 = TomatoLiveFragment.this;
                        if (tomatoLiveFragment2.isShowDialogFragment(tomatoLiveFragment2.userGuardAvatarDialog)) {
                        }
                    } else if (i2 == 3) {
                        TomatoLiveFragment tomatoLiveFragment3 = TomatoLiveFragment.this;
                        if (tomatoLiveFragment3.isShowDialogFragment(tomatoLiveFragment3.userAvatarDialog)) {
                        }
                    }
                    if (z5) {
                        TomatoLiveFragment.this.showAnchorPermissionDialog(z, userEntity.isBanPostBoolean(), z2, str2, str);
                    }
                }
            });
        } else if (c == 1) {
            showAudiencePermissionDialog(z2, str2, str);
        } else if (c != 2) {
            if (c == 3) {
                showSuperControlPermissionDialog(str2, str);
            }
        } else if (z || z3 || z4) {
            showAudiencePermissionDialog(z2, str2, str);
        } else {
            ((TomatoLivePresenter) this.mPresenter).showUserManageMenu(this.liveId, str2, new ResultCallBack<UserEntity>() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.54
                @Override // com.tomatolive.library.http.ResultCallBack
                public void onError(int i2, String str3) {
                }

                /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
                    if (android.text.TextUtils.equals(r3, r4.this$0.userAvatarDialog.getTargetId()) != false) goto L12;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:12:0x002b, code lost:
                    r2 = true;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
                    if (android.text.TextUtils.equals(r3, r4.this$0.userGuardAvatarDialog.getTargetId()) != false) goto L12;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:20:0x0068, code lost:
                    if (android.text.TextUtils.equals(r3, r4.this$0.userNobilityAvatarDialog.getTargetId()) != false) goto L12;
                 */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void onSuccess(UserEntity userEntity) {
                    int i2 = i;
                    boolean z5 = false;
                    if (i2 == 1) {
                        TomatoLiveFragment tomatoLiveFragment = TomatoLiveFragment.this;
                        if (tomatoLiveFragment.isShowDialogFragment(tomatoLiveFragment.userNobilityAvatarDialog)) {
                        }
                    } else if (i2 == 2) {
                        TomatoLiveFragment tomatoLiveFragment2 = TomatoLiveFragment.this;
                        if (tomatoLiveFragment2.isShowDialogFragment(tomatoLiveFragment2.userGuardAvatarDialog)) {
                        }
                    } else if (i2 == 3) {
                        TomatoLiveFragment tomatoLiveFragment3 = TomatoLiveFragment.this;
                        if (tomatoLiveFragment3.isShowDialogFragment(tomatoLiveFragment3.userAvatarDialog)) {
                        }
                    }
                    if (z5) {
                        TomatoLiveFragment.this.showControlPermissionDialog(z2, userEntity.isBanPostBoolean(), str2, str);
                    }
                }
            });
        }
    }

    private void showAudiencePermissionDialog(boolean z, final String str, final String str2) {
        LiveActionBottomDialog.create("2", z, new LiveActionBottomDialog.OnLiveActionListener() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$_xAnNOXd-lvFw0QHncyaiuGWN-Y
            @Override // com.tomatolive.library.ui.view.dialog.LiveActionBottomDialog.OnLiveActionListener
            public final void onLiveAction(int i, boolean z2) {
                TomatoLiveFragment.this.lambda$showAudiencePermissionDialog$55$TomatoLiveFragment(str, str2, i, z2);
            }
        }).show(getChildFragmentManager());
    }

    public /* synthetic */ void lambda$showAudiencePermissionDialog$55$TomatoLiveFragment(String str, String str2, int i, boolean z) {
        if (i == 3) {
            dismissUserAvatarDialog();
            clickShielded(z, str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showControlPermissionDialog(boolean z, boolean z2, final String str, final String str2) {
        LiveActionBottomDialog.create("3", z, z2, isPayLiveNeedBuyTicket(), new LiveActionBottomDialog.OnLiveActionListener() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$iOyNHg5fCMmL-qfP-l8bS3m2ATA
            @Override // com.tomatolive.library.ui.view.dialog.LiveActionBottomDialog.OnLiveActionListener
            public final void onLiveAction(int i, boolean z3) {
                TomatoLiveFragment.this.lambda$showControlPermissionDialog$56$TomatoLiveFragment(str, str2, i, z3);
            }
        }).show(getChildFragmentManager());
    }

    public /* synthetic */ void lambda$showControlPermissionDialog$56$TomatoLiveFragment(String str, String str2, int i, boolean z) {
        dismissUserAvatarDialog();
        if (i == 2) {
            clickBanned(z, str, str2);
        } else if (i == 3) {
            clickShielded(z, str, str2);
        } else if (i == 4) {
            clickKickOut(str, str2);
        }
    }

    private void showSuperControlPermissionDialog(final String str, final String str2) {
        LiveActionBottomDialog.create("5", new LiveActionBottomDialog.OnLiveActionListener() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$h8Z47JMuNngg83bc8kJNxkaU1OM
            @Override // com.tomatolive.library.ui.view.dialog.LiveActionBottomDialog.OnLiveActionListener
            public final void onLiveAction(int i, boolean z) {
                TomatoLiveFragment.this.lambda$showSuperControlPermissionDialog$57$TomatoLiveFragment(str, str2, i, z);
            }
        }).show(getChildFragmentManager());
    }

    public /* synthetic */ void lambda$showSuperControlPermissionDialog$57$TomatoLiveFragment(String str, String str2, int i, boolean z) {
        WsManager wsManager;
        dismissUserAvatarDialog();
        if (i == 2) {
            WsManager wsManager2 = this.wsManager;
            if (wsManager2 != null) {
                wsManager2.sendSuperBannedMessage(MessageHelper.convertToSuperBanMsg(this.liveId, str, str2));
            }
        } else if (i == 4 && (wsManager = this.wsManager) != null) {
            wsManager.sendSuperGoOutMessage(MessageHelper.convertToSuperGoOutMsg(this.liveId, this.liveCount, str, str2, String.valueOf(this.liveType)));
        }
    }

    private void clickBanned(boolean z, final String str, final String str2) {
        if (z) {
            BottomDialogUtils.showBannedDialog(this.mContext, new BottomDialogUtils.LiveBottomBannedMenuListener() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$frfEptr3N11F4hD7i9Oiy1Lzhqo
                @Override // com.tomatolive.library.ui.view.dialog.BottomDialogUtils.LiveBottomBannedMenuListener
                public final void onLiveBottomBannedMenuListener(long j) {
                    TomatoLiveFragment.this.lambda$clickBanned$58$TomatoLiveFragment(str, str2, j);
                }
            });
            return;
        }
        WsManager wsManager = this.wsManager;
        if (wsManager != null) {
            wsManager.sendBannedMessage(MessageHelper.convertToBanMsg(str, str2, "-1", "2"));
        }
    }

    public /* synthetic */ void lambda$clickBanned$58$TomatoLiveFragment(String str, String str2, long j) {
        WsManager wsManager = this.wsManager;
        if (wsManager != null) {
            wsManager.sendBannedMessage(MessageHelper.convertToBanMsg(str, str2, String.valueOf(j), "1"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showAnchorPermissionDialog(boolean z, boolean z2, boolean z3, final String str, final String str2) {
        LiveActionBottomDialog.create("1", z, z3, z2, true, new LiveActionBottomDialog.OnLiveActionListener() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$Ttp-FeEMC0OfEIFy2vn9P4Zji7c
            @Override // com.tomatolive.library.ui.view.dialog.LiveActionBottomDialog.OnLiveActionListener
            public final void onLiveAction(int i, boolean z4) {
                TomatoLiveFragment.this.lambda$showAnchorPermissionDialog$59$TomatoLiveFragment(str2, str, i, z4);
            }
        }).show(getChildFragmentManager());
    }

    public /* synthetic */ void lambda$showAnchorPermissionDialog$59$TomatoLiveFragment(final String str, final String str2, int i, boolean z) {
        dismissUserAvatarDialog();
        if (i == 1) {
            clickCtrl(z, str2, str);
        } else if (i == 2) {
            clickBanned(z, str2, str);
        } else if (i == 3) {
            clickShielded(z, str2, str);
        } else if (i == 4) {
            clickKickOut(str2, str);
        } else if (i == 5) {
            ((TomatoLivePresenter) this.mPresenter).getAnchorFrozenStatus(new ResultCallBack<AnchorEntity>() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.55
                public void onSuccess(AnchorEntity anchorEntity) {
                    if (anchorEntity == null || anchorEntity.isFrozenFlag()) {
                        TomatoLiveFragment tomatoLiveFragment = TomatoLiveFragment.this;
                        tomatoLiveFragment.showToast(tomatoLiveFragment.getString(R$string.fq_create_chat_fail));
                        return;
                    }
                    boolean z2 = false;
                    if (TomatoLiveFragment.this.privateMsgDialog == null) {
                        TomatoLiveFragment tomatoLiveFragment2 = TomatoLiveFragment.this;
                        String str3 = str;
                        String str4 = str2;
                        if (tomatoLiveFragment2.isSocketError || TomatoLiveFragment.this.isSocketClose) {
                            z2 = true;
                        }
                        tomatoLiveFragment2.privateMsgDialog = PrivateMsgDialog.newInstance(str3, str4, z2);
                        TomatoLiveFragment.this.privateMsgDialog.setSendPrivateMsgListener(TomatoLiveFragment.this);
                        TomatoLiveFragment.this.privateMsgDialog.show(TomatoLiveFragment.this.getChildFragmentManager());
                    } else if (!TomatoLiveFragment.this.privateMsgDialog.isAdded()) {
                        Bundle bundle = new Bundle();
                        bundle.putBoolean(PrivateMsgDialog.TYPE_FORM_ANCHOR, true);
                        bundle.putInt(PrivateMsgDialog.CONTENT_TYPE_KEY, 2);
                        bundle.putString(PrivateMsgDialog.TARGET_ID_KEY, str2);
                        bundle.putString(PrivateMsgDialog.TARGET_NAME_KEY, str);
                        String str5 = PrivateMsgDialog.TYPE_SOCKET_STATUS;
                        if (TomatoLiveFragment.this.isSocketError || TomatoLiveFragment.this.isSocketClose) {
                            z2 = true;
                        }
                        bundle.putBoolean(str5, z2);
                        TomatoLiveFragment.this.privateMsgDialog.setArguments(bundle);
                        TomatoLiveFragment.this.privateMsgDialog.show(TomatoLiveFragment.this.getChildFragmentManager());
                    }
                }

                @Override // com.tomatolive.library.http.ResultCallBack
                public void onError(int i2, String str3) {
                    TomatoLiveFragment tomatoLiveFragment = TomatoLiveFragment.this;
                    tomatoLiveFragment.showToast(tomatoLiveFragment.getString(R$string.fq_create_chat_fail));
                }
            });
        }
    }

    private void clickKickOut(String str, String str2) {
        WsManager wsManager = this.wsManager;
        if (wsManager != null) {
            wsManager.sendKickOutMessage(MessageHelper.convertToKickOutMsg(this.liveId, this.liveCount, str, str2, String.valueOf(this.liveType)));
        }
    }

    private void clickCtrl(boolean z, String str, String str2) {
        WsManager wsManager = this.wsManager;
        if (wsManager != null) {
            wsManager.sendCtrlMessage(MessageHelper.convertToCtrlMsg(this.liveId, str, str2, z));
        }
    }

    private void clickShielded(boolean z, String str, String str2) {
        if (!z) {
            this.shieldedList.remove(str);
            DBUtils.updateShieldUser(str, false);
            showToast(getString(R$string.fq_cancel_shielded, str2));
        } else if (!this.shieldedList.contains(str)) {
            this.shieldedList.add(str);
            DBUtils.updateShieldUser(str, true);
            showToast(getString(R$string.fq_shielded) + str2);
        }
        WsManager wsManager = this.wsManager;
        if (wsManager != null) {
            wsManager.sendShieldMessage(MessageHelper.convertToShieldMsg(this.liveId, str, z));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toggleTrans() {
        if (!AppUtils.isEnableTranslation(this.myUserInfoEntity.getExpGrade()) && !AppUtils.isHouseSuperManager(this.myUserInfoEntity.getRole())) {
            WarnDialog.newInstance(WarnDialog.TRANSLATION_TIP, getString(R$string.fq_enable_translation_level_tips, AppUtils.getEnableTranslationLevel())).show(getChildFragmentManager());
        } else if (this.isTranOpen) {
            this.isTranOpen = false;
            showToast(R$string.fq_close_tran);
        } else {
            TransDialog transDialog = this.transDialog;
            if (transDialog != null) {
                transDialog.show(getChildFragmentManager());
            }
        }
    }

    @Override // com.tomatolive.library.ui.view.dialog.InputTextMsgForAudienceDialog.OnTextSendListener
    public void onTextSend(String str, int i) {
        if (isLoginUser()) {
            if (isSocketClose()) {
                showToast(R$string.fq_text_network_error_chat);
            } else if (i == 0 || i == 1 || i == 2) {
                onSendSocketMsg(str, i);
            } else if (i == 3) {
                if (!this.trumpetStatus) {
                    showToast(R$string.fq_trumpet_freezen);
                } else if (this.curTrumpetCount.get() == 0) {
                    showToast(R$string.fq_trumpet_count_not_enough);
                    NobilityOpenTipsDialog.newInstance(12, new View.OnClickListener() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$9qxYkV3hGW5ZnJ_mVJSTgwv2Aag
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            TomatoLiveFragment.this.lambda$onTextSend$60$TomatoLiveFragment(view);
                        }
                    }).show(getFragmentManager());
                } else {
                    ((TomatoLivePresenter) this.mPresenter).sendTrumpet(str);
                }
            }
        }
    }

    public /* synthetic */ void lambda$onTextSend$60$TomatoLiveFragment(View view) {
        toNobilityOpenActivity();
    }

    @Override // com.tomatolive.library.ui.view.dialog.InputTextMsgForAudienceDialog.OnTextSendListener
    public void selectTypeDialog(View view, int i) {
        if (isConsumptionPermissionUserToLogin()) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (AppUtils.highThanBoJue(this.myNobilityType)) {
                            this.mInputTextMsgDialog.selectTrumpet(view);
                            return;
                        }
                        dismissInputMsgDialog();
                        NobilityOpenTipsDialog.newInstance(12, new View.OnClickListener() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$4Qs8aCOckgEsnD0r6rm2x4iwz4M
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                TomatoLiveFragment.this.lambda$selectTypeDialog$62$TomatoLiveFragment(view2);
                            }
                        }).show(getFragmentManager());
                    }
                } else if (AppUtils.highThanBoJue(this.myNobilityType)) {
                    this.mInputTextMsgDialog.selectNobility();
                } else {
                    dismissInputMsgDialog();
                    NobilityOpenTipsDialog.newInstance(11, new View.OnClickListener() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$A6PJc2jdxTHHvzfVTDUbA7WNiE8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            TomatoLiveFragment.this.lambda$selectTypeDialog$61$TomatoLiveFragment(view2);
                        }
                    }).show(getFragmentManager());
                }
            } else if (AppUtils.isGuardUser(NumberUtils.string2int(this.guardItemEntity.userGuardType))) {
                this.mInputTextMsgDialog.selectGuard();
            } else {
                dismissInputMsgDialog();
                GuardOpenTipsDialog.newInstance(11, this.guardItemEntity, this).show(getChildFragmentManager());
            }
        }
    }

    public /* synthetic */ void lambda$selectTypeDialog$61$TomatoLiveFragment(View view) {
        toNobilityOpenActivity();
    }

    public /* synthetic */ void lambda$selectTypeDialog$62$TomatoLiveFragment(View view) {
        toNobilityOpenActivity();
    }

    public void onSendSocketMsg(String str, int i) {
        if (TextUtils.equals(this.myUserInfoEntity.getUserId(), this.anchorId)) {
            this.myUserInfoEntity.setRole("1");
            InputTextMsgForAudienceDialog inputTextMsgForAudienceDialog = this.mInputTextMsgDialog;
            if (inputTextMsgForAudienceDialog != null) {
                inputTextMsgForAudienceDialog.setMyRole(this.myUserInfoEntity.getRole());
            }
        }
        if (AppUtils.isAudience(this.myUserInfoEntity.getRole())) {
            if (AppUtils.isGuardUser(NumberUtils.string2int(this.guardItemEntity.userGuardType)) || AppUtils.isNobilityUser() || NumberUtils.string2int(this.speakLevel) <= NumberUtils.string2int(this.myUserInfoEntity.getExpGrade())) {
                if (!AppUtils.isNobilityUser()) {
                    this.clickCount.incrementAndGet();
                    if (this.postIntervalTimes == 0) {
                        this.clickCount.getAndSet(2);
                    } else {
                        if (this.clickCount.get() == 3) {
                            startCDCountDown(this.postIntervalTimes * 3);
                        }
                        if (this.clickCount.get() > 3) {
                            ChatTipDialog.newInstance(String.format(getString(R$string.fq_text_CD), Long.valueOf(this.countDownTime))).show(getChildFragmentManager(), "CD");
                            return;
                        }
                    }
                }
                if (TextUtils.equals(str, this.lastMsg)) {
                    ChatTipDialog.newInstance(getString(R$string.fq_text_same_content)).show(getChildFragmentManager(), "same_content");
                    return;
                }
                this.lastMsg = str;
            } else {
                ChatTipDialog.newInstance(getString(R$string.fq_banned_speak_level_tip, this.speakLevel), true).show(getChildFragmentManager(), ConnectSocketParams.MESSAGE_SPEAKLEVEL_TYPE);
                return;
            }
        }
        if (this.isBanGroup) {
            final ChatEntity chatEntity = new ChatEntity();
            chatEntity.setMsgSendName(UserInfoManager.getInstance().getUserNickname());
            chatEntity.setMsgText(str);
            chatEntity.setMsgType(3);
            chatEntity.setSex(UserInfoManager.getInstance().getUserSex());
            chatEntity.setRole(this.myUserInfoEntity.getRole());
            chatEntity.setUserRole(this.myUserInfoEntity.getUserRole());
            chatEntity.setUid(this.myUserInfoEntity.getUserId());
            chatEntity.setUserAvatar(UserInfoManager.getInstance().getAvatar());
            chatEntity.setExpGrade(this.myUserInfoEntity.getExpGrade());
            chatEntity.setGuardType(NumberUtils.string2int(this.guardItemEntity.userGuardType));
            chatEntity.setWeekStar(this.myWeekStar);
            chatEntity.setDanmuType(i);
            chatEntity.setNobilityType(this.myNobilityType);
            chatEntity.setMarkUrls(this.myUserInfoEntity.getMarkUrls());
            this.mLiveChatMsgView.addChatMsg(chatEntity);
            if (i == 1 || i == 2) {
                handlerWorkPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$Jw4imCa_utNbg7dbWRD2vg6qR5Q
                    @Override // java.lang.Runnable
                    public final void run() {
                        TomatoLiveFragment.this.lambda$onSendSocketMsg$63$TomatoLiveFragment(chatEntity);
                    }
                });
                return;
            }
            return;
        }
        WsManager wsManager = this.wsManager;
        if (wsManager != null) {
            wsManager.sendChatMessage(MessageHelper.convertToChatMsg(str, i));
        }
    }

    public /* synthetic */ void lambda$onSendSocketMsg$63$TomatoLiveFragment(ChatEntity chatEntity) {
        this.mLivePusherInfoView.addDanmuMsg(chatEntity);
    }

    private void startCDCountDown(final int i) {
        Observable.interval(1L, TimeUnit.SECONDS).map(new Function() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$IY8CtibqGRypdHJn3ZitdX05w1c
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                Long valueOf;
                valueOf = Long.valueOf(i - ((Long) obj).longValue());
                return valueOf;
            }
        }).take(i + 1).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).compose(bindUntilEvent(FragmentEvent.DESTROY)).subscribe(new Observer<Long>() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.56
            @Override // io.reactivex.Observer
            public void onComplete() {
            }

            @Override // io.reactivex.Observer
            public void onError(Throwable th) {
            }

            @Override // io.reactivex.Observer
            public void onSubscribe(Disposable disposable) {
                TomatoLiveFragment.this.cdDisposable = disposable;
            }

            public void onNext(Long l) {
                TomatoLiveFragment.this.countDownTime = l.longValue();
                if (TomatoLiveFragment.this.countDownTime == 0) {
                    TomatoLiveFragment.this.clickCount.getAndSet(2);
                }
            }
        });
    }

    private void showChatFrames() {
        if (this.isConnectingChatService) {
            showToast(R$string.fq_start_connect_socket);
        } else if (this.reConnectCountOver) {
            WsManager wsManager = this.wsManager;
            if (wsManager != null) {
                wsManager.resetCount();
                this.wsManager.reconnect();
            }
        } else {
            showInputMsgDialog(false);
            moveUpViews(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showInputMsgDialog(boolean z) {
        InputTextMsgForAudienceDialog inputTextMsgForAudienceDialog = this.mInputTextMsgDialog;
        if (inputTextMsgForAudienceDialog != null && !inputTextMsgForAudienceDialog.isShowing()) {
            this.mInputTextMsgDialog.show(z);
        }
    }

    private void moveUpViews(boolean z) {
        float f = 0.0f;
        this.mLiveChatMsgView.setTranslationY(z ? -(ScreenUtils.getScreenHeight() * 0.42f) : 0.0f);
        this.mLivePusherInfoView.setTranslationY(z ? -(ScreenUtils.getScreenHeight() / 4.0f) : 0.0f);
        LiveAnimationView liveAnimationView = this.liveAnimationView;
        if (z) {
            f = -(ScreenUtils.getScreenHeight() / 3.0f);
        }
        liveAnimationView.setTranslationY(f);
    }

    private void addMsgToQueue(ChatEntity chatEntity) {
        synchronized (TomatoLiveFragment.class) {
            if (this.receiveMsgQueue == null) {
                this.receiveMsgQueue = new ConcurrentLinkedQueue<>();
            }
            if (this.receiveMsgQueue.size() == 9999) {
                this.receiveMsgQueue.poll();
            }
            this.receiveMsgQueue.offer(chatEntity);
            if (this.asleep) {
                this.asleep = false;
                sendWorkHandlerEmptyMessage(10001);
            }
        }
    }

    private void showReceiveMsgOnChatList(SocketMessageEvent.ResultData resultData, String str, int i) {
        ChatEntity chatEntity = new ChatEntity();
        chatEntity.setAnchorId(this.anchorId);
        chatEntity.setMsgSendName(resultData.userName);
        chatEntity.setMsgText(str);
        chatEntity.setMsgType(i);
        chatEntity.setSex(resultData.sex);
        chatEntity.setRole(resultData.role);
        chatEntity.setUserRole(resultData.userRole);
        chatEntity.setUid(resultData.userId);
        chatEntity.setWeekStar(resultData.isWeekStar);
        chatEntity.setGiftName(resultData.giftName);
        chatEntity.setGiftNum(resultData.giftNum);
        chatEntity.setUserAvatar(resultData.avatar);
        chatEntity.setTargetAvatar(resultData.targetAvatar);
        chatEntity.setTargetName(resultData.targetName);
        chatEntity.setTargetId(resultData.targetId);
        chatEntity.setExpGrade(AppUtils.formatExpGrade(resultData.expGrade));
        chatEntity.setGuardType(NumberUtils.string2int(resultData.guardType));
        chatEntity.setSomeoneBanPost(resultData.isSomeoneBanPost());
        chatEntity.setAppId(resultData.appId);
        chatEntity.setOpenId(resultData.openId);
        chatEntity.setMarkUrls(resultData.markUrls);
        if (resultData.isOpenGuardDanmu()) {
            chatEntity.setDanmuType(1);
        }
        if (resultData.isOpenNobilityDanmu()) {
            chatEntity.setDanmuType(2);
        }
        chatEntity.setNobilityType(resultData.nobilityType);
        if (i == 6) {
            chatEntity.setSetManager(TextUtils.equals(resultData.action, "1"));
        }
        if (i == 15) {
            chatEntity.setMsgSendName(TextUtils.equals(resultData.userId, this.anchorId) ? this.mContext.getString(R$string.fq_anchor) : resultData.userName);
            chatEntity.setExpGrade(resultData.afterGrade);
        }
        addMsgToQueue(chatEntity);
        if (i == 3 && ((resultData.isOpenGuardDanmu() || resultData.isOpenNobilityDanmu()) && (AppUtils.isGuardUser(NumberUtils.string2int(resultData.guardType)) || AppUtils.isNobilityUser(resultData.nobilityType)))) {
            this.mLivePusherInfoView.addDanmuMsg(chatEntity);
        }
        if (TextUtils.equals(resultData.userId, UserInfoManager.getInstance().getUserId())) {
            this.speakTotalCount.incrementAndGet();
        }
        if (TextUtils.equals(chatEntity.getUid(), UserInfoManager.getInstance().getUserId())) {
            LogEventUtils.uploadBarrageSend(this.anchorItemEntity, chatEntity.getDanmuType(), this.myUserInfoEntity.expGrade);
        }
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
        addMsgToQueue(chatEntity);
    }

    public /* synthetic */ boolean lambda$new$65$TomatoLiveFragment(Message message) {
        switch (message.what) {
            case 10001:
                dealChatMsg();
                return true;
            case 10002:
                dealEnterMsg();
                return true;
            case 10003:
                dealGuardEnterMsg();
                return true;
            case 10004:
                dealGiftNotice();
                return true;
            case 10005:
                dealSysNotice();
                return true;
            case 10006:
                dealPrivateMsg();
                return true;
            case 10007:
            case 10008:
            case 10009:
            default:
                return true;
            case ConstantUtils.SYS_LUCK_HIT /* 10010 */:
                dealSysLuckNotice();
                return true;
            case 10011:
                dealAnchorInfoNotice();
                return true;
            case ConstantUtils.GAME_NOTICE /* 10012 */:
                dealGameNotice();
                return true;
            case ConstantUtils.INTIMATE_TASK_NOTICE /* 10013 */:
                dealIntimateTask();
                return true;
        }
    }

    private void dealIntimateTask() {
        final SocketMessageEvent.ResultData poll;
        if (this.canShowIntimateNotice.get() && (poll = this.intimateTaskQueue.poll()) != null) {
            this.canShowIntimateNotice.set(false);
            handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$B1WvG5qEPchlQQNKw01tkEr-C-I
                @Override // java.lang.Runnable
                public final void run() {
                    TomatoLiveFragment.this.lambda$dealIntimateTask$66$TomatoLiveFragment(poll);
                }
            });
        }
    }

    private void dealPrivateMsg() {
        final SocketMessageEvent.ResultData poll;
        if (this.canShowPrivateMsg.get() && (poll = this.privateMsgQueue.poll()) != null) {
            if (TextUtils.equals(poll.sysNoticeType, ConnectSocketParams.MESSAGE_USER_PRIVATE_MESSAGE)) {
                this.canShowPrivateMsg.set(false);
                final List<UserPrivateMessageEntity> list = poll.userPrivateMessageDetailsDTOList;
                if (list != null && !list.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$cxSXg_Joq-D60YqrYFaeFKUea7c
                        @Override // java.lang.Runnable
                        public final void run() {
                            TomatoLiveFragment.this.lambda$dealPrivateMsg$67$TomatoLiveFragment(poll, list);
                        }
                    });
                    for (UserPrivateMessageEntity userPrivateMessageEntity : list) {
                        if (userPrivateMessageEntity != null) {
                            arrayList.add(userPrivateMessageEntity.messageId);
                            addPrivateMsgData(userPrivateMessageEntity.messageId, userPrivateMessageEntity.userId, userPrivateMessageEntity.avatar, userPrivateMessageEntity.userName, userPrivateMessageEntity.content, userPrivateMessageEntity.winningFlag, userPrivateMessageEntity.flagContent);
                        }
                    }
                    WsManager wsManager = this.wsManager;
                    if (wsManager != null) {
                        wsManager.sendUserPrivateMsgReceiptMessage(MessageHelper.convertUserPrivateMsgReceiptMsg(poll.offlineFlag, arrayList));
                    }
                }
                this.canShowPrivateMsg.set(true);
                sendWorkHandlerEmptyMessage(10006);
            } else if (TextUtils.equals(UserInfoManager.getInstance().getUserId(), poll.userId)) {
                sendWorkHandlerEmptyMessage(10006);
            } else {
                this.canShowPrivateMsg.set(false);
                addPrivateMsgData(poll.messageId, poll.userId, poll.avatar, poll.userName, poll.content, "", "");
                WsManager wsManager2 = this.wsManager;
                if (wsManager2 != null) {
                    wsManager2.sendChatReceiptMessage(MessageHelper.convertToChatReceiptMsg(poll.userId, poll.messageId));
                }
                this.canShowPrivateMsg.set(true);
                sendWorkHandlerEmptyMessage(10006);
                handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$Tw1AmBy8gQJs9GKO5g82nUcYSno
                    @Override // java.lang.Runnable
                    public final void run() {
                        TomatoLiveFragment.this.lambda$dealPrivateMsg$68$TomatoLiveFragment();
                    }
                });
            }
        }
    }

    public /* synthetic */ void lambda$dealPrivateMsg$67$TomatoLiveFragment(SocketMessageEvent.ResultData resultData, List list) {
        LiveMoreDialog liveMoreDialog = this.liveMoreDialog;
        if (liveMoreDialog != null && liveMoreDialog.isAdded()) {
            this.liveMoreDialog.updatePanelView();
        }
        if (resultData.isOfflinePrivateMsgFlag() && DBUtils.isShowOfflinePrivateMsgDialog(list)) {
            this.offlinePrivateMsgDialog = SureCancelDialog.newInstance(null, this.mContext.getString(R$string.fq_hd_offline_private_msg_tips), this.mContext.getString(R$string.fq_hd_not_prompt_tips), this.mContext.getString(R$string.fq_hd_view_detail_tips), R$color.fq_text_black, new View.OnClickListener() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.57
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                }
            }, new View.OnClickListener() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.58
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TomatoLiveFragment.this.showPrivateMessageDialog();
                }
            });
            this.offlinePrivateMsgDialog.show(getChildFragmentManager());
        }
    }

    public /* synthetic */ void lambda$dealPrivateMsg$68$TomatoLiveFragment() {
        LiveMoreDialog liveMoreDialog = this.liveMoreDialog;
        if (liveMoreDialog != null && liveMoreDialog.isAdded()) {
            this.liveMoreDialog.updatePanelView();
        }
    }

    private void dealGameNotice() {
        final SocketMessageEvent.ResultData poll;
        if (this.canShowGameNotice.get() && (poll = this.gameNoticeQueue.poll()) != null) {
            if (SPUtils.getInstance().getBoolean(ConstantUtils.NOTICE_GAME_KEY, true) || !TextUtils.equals(poll.sysNoticeType, ConnectSocketParams.MESSAGE_MSG_BROADCAST_TYPE_GAME)) {
                this.canShowGameNotice.set(false);
                this.curGameNoticeEntity = poll;
                handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$aSFCvFy87fDAj5VvRKAmSxDdy7E
                    @Override // java.lang.Runnable
                    public final void run() {
                        TomatoLiveFragment.this.lambda$dealGameNotice$70$TomatoLiveFragment(poll);
                    }
                });
            } else if (this.gameNoticeQueue.isEmpty()) {
                handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$3iYKG-7uNb4200RABPudiFFC79I
                    @Override // java.lang.Runnable
                    public final void run() {
                        TomatoLiveFragment.this.lambda$dealGameNotice$69$TomatoLiveFragment();
                    }
                });
            } else {
                sendWorkHandlerEmptyMessage(ConstantUtils.GAME_NOTICE);
            }
        }
    }

    public /* synthetic */ void lambda$dealGameNotice$69$TomatoLiveFragment() {
        this.mLivePusherInfoView.hideGameNoticeView();
    }

    public /* synthetic */ void lambda$dealGameNotice$70$TomatoLiveFragment(SocketMessageEvent.ResultData resultData) {
        if (TextUtils.equals(resultData.sysNoticeType, ConnectSocketParams.MESSAGE_MSG_BROADCAST_TYPE_GAME)) {
            this.mLivePusherInfoView.setGameNoticeAnim(resultData, this.trumpetPlayPeriod);
        } else if (TextUtils.equals(resultData.sysNoticeType, ConnectSocketParams.MESSAGE_PK_ASSIST_KING)) {
            this.mLivePusherInfoView.setPkAssistNoticeAnim(resultData, this.trumpetPlayPeriod);
        }
    }

    private void dealSysLuckNotice() {
        final SocketMessageEvent.ResultData poll;
        if (this.canShowLuckNotice.get() && (poll = this.luckNoticeQueue.poll()) != null) {
            this.canShowLuckNotice.set(false);
            this.luckNoticeLiveId = poll.forwardLiveId;
            handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$532Bej40oXoBom_Kl_0kvu7tMU8
                @Override // java.lang.Runnable
                public final void run() {
                    TomatoLiveFragment.this.lambda$dealSysLuckNotice$71$TomatoLiveFragment(poll);
                }
            });
        }
    }

    public /* synthetic */ void lambda$dealSysLuckNotice$71$TomatoLiveFragment(SocketMessageEvent.ResultData resultData) {
        this.mLivePusherInfoView.setLuckNoticeAnim(resultData, this.liveId, this.trumpetPlayPeriod);
        ChatEntity chatEntity = new ChatEntity();
        chatEntity.setMsgText(getString(R$string.fq_msg_attention_tips));
        chatEntity.setMsgType(19);
        chatEntity.setTargetName(resultData.anchorName);
        chatEntity.setMsgSendName(resultData.userName);
        chatEntity.setPropId(resultData.drawWay);
        chatEntity.setPropName(resultData.propName);
        chatEntity.setPropNum(resultData.propCount);
        chatEntity.setTargetId(TextUtils.equals(this.liveId, resultData.forwardLiveId) ? null : resultData.forwardLiveId);
        this.mLiveChatMsgView.addChatMsg(chatEntity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cancelBigAnim */
    public void lambda$playMySelfAnimOnMainThread$20$TomatoLiveFragment() {
        if (this.liveAnimationView.isGiftAnimating() && !TextUtils.equals(this.myUserInfoEntity.getUserId(), this.curBigAnimSendUserId)) {
            this.liveAnimationView.stopGiftAnimating();
        }
    }

    private void addBigAnim(SocketMessageEvent.ResultData resultData, int i) {
        GiftItemEntity giftItemEntity = new GiftItemEntity();
        giftItemEntity.name = resultData.userName;
        giftItemEntity.bigAnimType = i;
        giftItemEntity.avatar = resultData.avatar;
        giftItemEntity.nobilityType = resultData.nobilityType;
        giftItemEntity.guardType = NumberUtils.string2int(resultData.guardType);
        if (TextUtils.equals(resultData.userId, this.myUserInfoEntity.getUserId())) {
            handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$hzhMMz7fNB3q-Fhb0LsdLZhTzeY
                @Override // java.lang.Runnable
                public final void run() {
                    TomatoLiveFragment.this.lambda$addBigAnim$72$TomatoLiveFragment();
                }
            });
            WsManager wsManager = this.wsManager;
            if (wsManager != null) {
                wsManager.addLocalAnim(giftItemEntity);
                return;
            }
            return;
        }
        WsManager wsManager2 = this.wsManager;
        if (wsManager2 != null) {
            wsManager2.addReceiveBigAnim(giftItemEntity);
        }
    }

    private void dealGuardEnterMsg() {
        final SocketMessageEvent.ResultData poll;
        if (this.canShowGuardEnterMsg.get() && this.carFullAnimFinish.get() && (poll = this.guardEnterMsgQueue.poll()) != null) {
            this.canShowGuardEnterMsg.set(false);
            final String formatExpGrade = AppUtils.formatExpGrade(poll.expGrade);
            handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$U3mNjJIwnzYi0N8xodu0kTjLig8
                @Override // java.lang.Runnable
                public final void run() {
                    TomatoLiveFragment.this.lambda$dealGuardEnterMsg$73$TomatoLiveFragment(poll, formatExpGrade);
                }
            });
        }
        ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue = this.guardEnterMsgQueue;
        if (concurrentLinkedQueue != null && !concurrentLinkedQueue.isEmpty()) {
            sendWorkHandlerEmptyMessage(10003);
        }
    }

    public /* synthetic */ void lambda$dealGuardEnterMsg$73$TomatoLiveFragment(SocketMessageEvent.ResultData resultData, String str) {
        if (!resultData.isEnterGuardType() || !AppUtils.hasCar(resultData.carId)) {
            if (resultData.isEnterGuardType()) {
                this.liveAnimationView.loadLiveEnterAnimation(resultData.guardType, GlideUtils.getGuardSVGADynamicEntity(this.mContext, resultData.avatar, resultData.userName, str, resultData.guardType));
            } else if (TextUtils.equals(this.myUserInfoEntity.getUserId(), resultData.userId)) {
                this.carFullAnimFinish.set(false);
                this.liveAnimationView.loadCarJoinAnimation(resultData, true);
            } else if (resultData.isOnPlayCarAnim()) {
                this.carFullAnimFinish.set(false);
                this.liveAnimationView.loadCarJoinAnimation(resultData, true);
            } else {
                this.canShowGuardEnterMsg.set(true);
            }
        } else if (TextUtils.equals(this.myUserInfoEntity.getUserId(), resultData.userId)) {
            this.liveAnimationView.loadLiveEnterAnimation(resultData.guardType, GlideUtils.getGuardSVGADynamicEntity(this.mContext, resultData.avatar, resultData.userName, str, resultData.guardType));
            this.liveAnimationView.loadCarJoinAnimation(resultData, false);
            this.carFullAnimFinish.set(false);
        } else {
            this.liveAnimationView.loadLiveEnterAnimation(resultData.guardType, GlideUtils.getGuardSVGADynamicEntity(this.mContext, resultData.avatar, resultData.userName, str, resultData.guardType));
            if (resultData.isOnPlayCarAnim()) {
                this.carFullAnimFinish.set(false);
                this.liveAnimationView.loadCarJoinAnimation(resultData, false);
            }
        }
    }

    private void dealGiftNotice() {
        final SocketMessageEvent.ResultData poll;
        if (this.canShowGiftNotice.get() && (poll = this.giftNoticeQueue.poll()) != null) {
            this.canShowGiftNotice.set(false);
            this.giftNoticeLiveId = poll.liveId;
            handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$mQTTA0zgco8MaeD-3Hs7cvHDlGk
                @Override // java.lang.Runnable
                public final void run() {
                    TomatoLiveFragment.this.lambda$dealGiftNotice$74$TomatoLiveFragment(poll);
                }
            });
        }
    }

    public /* synthetic */ void lambda$dealGiftNotice$74$TomatoLiveFragment(SocketMessageEvent.ResultData resultData) {
        this.mLivePusherInfoView.setGiftNoticeAnim(resultData.userName, resultData.anchorName, resultData.giftNum, resultData.giftName, resultData.markId, AppUtils.getGiftNoticeInterval());
    }

    private void dealAnchorInfoNotice() {
        final SocketMessageEvent.ResultData poll;
        if (this.canShowAnchorInfoNotice.get() && (poll = this.anchorInfoNoticeQueue.poll()) != null) {
            this.canShowAnchorInfoNotice.set(false);
            this.curAnchorInfoNoticeEntity = poll;
            handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$lcEG_8kQCJFBHAyuwyYyvA98tBM
                @Override // java.lang.Runnable
                public final void run() {
                    TomatoLiveFragment.this.lambda$dealAnchorInfoNotice$75$TomatoLiveFragment(poll);
                }
            });
        }
    }

    public /* synthetic */ void lambda$dealAnchorInfoNotice$75$TomatoLiveFragment(SocketMessageEvent.ResultData resultData) {
        char c;
        String str = resultData.sysNoticeType;
        int hashCode = str.hashCode();
        if (hashCode != -1671569065) {
            if (hashCode == -648591709 && str.equals(ConnectSocketParams.RESULT_DATA_DAY_RANK_UP)) {
                c = 0;
            }
            c = 65535;
        } else {
            if (str.equals(ConnectSocketParams.RESULT_DATA_ANCHOR_OPEN)) {
                c = 1;
            }
            c = 65535;
        }
        if (c == 0) {
            this.mLivePusherInfoView.setCharmNoticeAnim(resultData.anchorName, resultData.anchorNewRank, AppUtils.getGiftNoticeInterval());
        } else if (c == 1) {
            this.mLivePusherInfoView.setAnchorOpenNoticeAnim(resultData, AppUtils.getGiftNoticeInterval());
        }
    }

    private void dealSysNotice() {
        final SocketMessageEvent.ResultData poll;
        if (this.canShowSysNotice.get() && (poll = this.sysNoticeQueue.poll()) != null) {
            this.canShowSysNotice.set(false);
            this.tempSysNoticeResultData = poll;
            handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$WmAr6K8Gi3BLfxsVHpkkKAEbs84
                @Override // java.lang.Runnable
                public final void run() {
                    TomatoLiveFragment.this.lambda$dealSysNotice$76$TomatoLiveFragment(poll);
                }
            });
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public /* synthetic */ void lambda$dealSysNotice$76$TomatoLiveFragment(SocketMessageEvent.ResultData resultData) {
        char c;
        String str = resultData.sysNoticeType;
        switch (str.hashCode()) {
            case -1603387347:
                if (str.equals(ConnectSocketParams.MESSAGE_OPEN_NOBILITY_BROADCAST_TYPE)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -941691210:
                if (str.equals(ConnectSocketParams.MESSAGE_UNIVERSAL_BROADCAST_TYPE)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -370196576:
                if (str.equals(ConnectSocketParams.MESSAGE_GENERAL_FLUTTERSCREEN_BROADCAST_TYPE)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 395254178:
                if (str.equals(ConnectSocketParams.MESSAGE_NOBILITY_TRUMPET_BROADCAST_TYPE)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            this.mLivePusherInfoView.setSysNobilityTrumpetAnim(resultData, this.trumpetPlayPeriod);
            ChatEntity chatEntity = new ChatEntity();
            chatEntity.setMsgText(resultData.content);
            chatEntity.setMsgType(20);
            chatEntity.setMsgSendName(resultData.userName);
            chatEntity.setTargetName(resultData.anchorName);
            this.mLiveChatMsgView.addChatMsg(chatEntity);
        } else if (c == 1) {
            this.mLivePusherInfoView.setSysNoticeAnim(resultData.content, this.nobilityPlayPeriod);
            ChatEntity chatEntity2 = new ChatEntity();
            chatEntity2.setMsgText(resultData.content);
            chatEntity2.setMsgType(21);
            this.mLiveChatMsgView.addChatMsg(chatEntity2);
        } else if (c != 2) {
            if (c == 3 && TextUtils.equals("recommend", resultData.type)) {
                this.mLivePusherInfoView.setSysNobilityRecommendHotAnim(resultData, this.nobilityPlayPeriod);
            }
        } else if (resultData.nobilityType != 1 || !TextUtils.equals(resultData.type, "2")) {
            this.mLivePusherInfoView.setSysNobilityOpenAnim(resultData, this.liveId, this.nobilityPlayPeriod);
        }
    }

    private void dealChatMsg() {
        ChatEntity poll;
        final LinkedList linkedList = new LinkedList();
        synchronized (TomatoLiveFragment.class) {
            if (this.receiveMsgQueue != null && !this.receiveMsgQueue.isEmpty()) {
                for (int i = 0; i < 5 && (poll = this.receiveMsgQueue.poll()) != null; i++) {
                    linkedList.add(poll);
                }
                handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$bsn2P1xXaTWGmZonRD03A9K8pUA
                    @Override // java.lang.Runnable
                    public final void run() {
                        TomatoLiveFragment.this.lambda$dealChatMsg$77$TomatoLiveFragment(linkedList);
                    }
                });
                return;
            }
            this.asleep = true;
        }
    }

    public /* synthetic */ void lambda$dealChatMsg$77$TomatoLiveFragment(List list) {
        this.mLiveChatMsgView.addChatMsgList(list);
        sendWorkHandlerEmptyMessageDelayed(10001, DURATION_GET_MESSAGE);
    }

    private void dealEnterMsg() {
        final SocketMessageEvent.ResultData poll;
        if (this.canShowEnterMsg.get() && (poll = this.enterMsgQueue.poll()) != null) {
            this.canShowEnterMsg.set(false);
            if (TextUtils.equals(this.myUserInfoEntity.getUserId(), poll.userId)) {
                this.myNobilityType = poll.nobilityType;
                UserInfoManager.getInstance().setNobilityType(this.myNobilityType);
                this.myWeekStar = poll.isWeekStar;
            } else if (AppUtils.isNobilityUser(poll.nobilityType) && !poll.isPlayNobilityEnterAnim()) {
                this.canShowEnterMsg.set(true);
                ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue = this.enterMsgQueue;
                if (concurrentLinkedQueue != null && !concurrentLinkedQueue.isEmpty()) {
                    sendWorkHandlerEmptyMessageDelayed(10002, DURATION_GET_MESSAGE);
                    return;
                }
                return;
            }
            final String formatExpGrade = AppUtils.formatExpGrade(poll.expGrade);
            if (!TextUtils.isEmpty(formatExpGrade)) {
                handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$BU6KZdOcm4hT82Wf-n_krEu7Zy8
                    @Override // java.lang.Runnable
                    public final void run() {
                        TomatoLiveFragment.this.lambda$dealEnterMsg$78$TomatoLiveFragment(poll, formatExpGrade);
                    }
                });
            }
        }
    }

    public /* synthetic */ void lambda$dealEnterMsg$78$TomatoLiveFragment(SocketMessageEvent.ResultData resultData, String str) {
        if (!TextUtils.isEmpty(resultData.userId) || AppUtils.isChatEnterMsg(resultData.role, resultData.guardType, resultData.carId, resultData.nobilityType)) {
            updateUserList(resultData);
            ChatEntity chatEntity = new ChatEntity();
            chatEntity.setMsgType(0);
            chatEntity.setMsgSendName(resultData.userName);
            chatEntity.setExpGrade(str);
            chatEntity.setRole(resultData.role);
            chatEntity.setUserRole(resultData.userRole);
            chatEntity.setGuardType(NumberUtils.string2int(resultData.guardType));
            chatEntity.setMsgText(getString(R$string.fq_live_join_notify_nobility));
            chatEntity.setUserAvatar(resultData.avatar);
            chatEntity.setUid(resultData.userId);
            chatEntity.setSex(resultData.sex);
            chatEntity.setCarIcon(resultData.carIcon);
            chatEntity.setNobilityType(resultData.nobilityType);
            chatEntity.setWeekStar(resultData.isWeekStar);
            chatEntity.setOpenId(resultData.openId);
            chatEntity.setAppId(resultData.appId);
            chatEntity.setMarkUrls(resultData.markUrls);
            this.mLiveChatMsgView.addChatMsg(chatEntity);
        } else {
            this.mLiveChatMsgView.setUserGradeInfo(str, resultData.userName);
        }
        this.canShowEnterMsg.set(true);
        ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue = this.enterMsgQueue;
        if (concurrentLinkedQueue != null && !concurrentLinkedQueue.isEmpty()) {
            sendWorkHandlerEmptyMessageDelayed(10002, DURATION_GET_MESSAGE);
        }
    }

    private void updateUserList(SocketMessageEvent.ResultData resultData) {
        UserEntity userEntity = new UserEntity();
        userEntity.setAvatar(resultData.avatar);
        userEntity.setUserId(resultData.userId);
        userEntity.setName(resultData.userName);
        userEntity.setSex(resultData.sex);
        userEntity.setExpGrade(AppUtils.formatExpGrade(resultData.expGrade));
        userEntity.setGuardType(NumberUtils.string2int(resultData.guardType));
        userEntity.setRole(resultData.role);
        userEntity.setUserRole(resultData.userRole);
        userEntity.setNobilityType(resultData.nobilityType);
        this.mLivePusherInfoView.addUserItem(userEntity);
    }

    private void dealGiftBoxMsg(SocketMessageEvent.ResultData resultData) {
        ChatEntity chatEntity = new ChatEntity();
        chatEntity.setMsgSendName(resultData.userName);
        chatEntity.setMsgText(getString(R$string.fq_giftbox_tips));
        chatEntity.setMsgType(13);
        chatEntity.setTargetName(resultData.presenterName);
        chatEntity.setPropId(resultData.propId);
        chatEntity.setPropName(resultData.propName);
        chatEntity.setPropNum(resultData.propNum);
        addMsgToQueue(chatEntity);
    }

    private void dealExpGradeUpdate(SocketMessageEvent.ResultData resultData) {
        showReceiveMsgOnChatList(resultData, "dealExpGradeUpdate", 15);
    }

    private void dismissDialogs() {
        dismissUserAvatarDialog();
        LivePusherInfoView livePusherInfoView = this.mLivePusherInfoView;
        if (livePusherInfoView != null) {
            livePusherInfoView.dismissDedicateTopDialog();
        }
        ComponentsWebViewDialog componentsWebViewDialog = this.componentsWebViewDialog;
        if (componentsWebViewDialog != null && componentsWebViewDialog.isShowing()) {
            this.componentsWebViewDialog.dismiss();
        }
        HdLotteryDrawingDialog hdLotteryDrawingDialog = this.hdLotteryDrawingDialog;
        if (hdLotteryDrawingDialog != null && hdLotteryDrawingDialog.isShowing()) {
            this.hdLotteryDrawingDialog.dismiss();
        }
        dismissInputMsgDialog();
        dismissDialogFragment(this.giftBottomDialog, this.mTaskBottomDialog, this.mLotteryDialog, this.mWeekStarRankingDialog, this.guardListDialog, this.guardOpenContentDialog, this.giftWallDialog, this.userAchieveDialog, this.componentsDialog, this.privateMsgDialog, this.liveMoreDialog, this.webViewDialog, this.pkRankDialog, this.offlinePrivateMsgDialog, this.payLiveTipsDialog, this.qmInteractUserDialog, this.qmInviteSureDialog, this.qmTaskListUserDialog, this.linkSendApplyDialog, this.linkAnchorInviteDialog, this.linkActionMenuDialog, this.noticeManageDialog, this.linkUserDisconnectLinkDialog);
        LivePusherInfoView livePusherInfoView2 = this.mLivePusherInfoView;
        if (livePusherInfoView2 != null) {
            livePusherInfoView2.clearLiveGuide();
        }
    }

    private void dismissUserAvatarDialog() {
        dismissDialogFragment(this.userAvatarDialog, this.userSuperAvatarDialog, this.userGuardAvatarDialog, this.userNobilityAvatarDialog, this.anchorAvatarDialog, this.anchorNobilityAvatarDialog);
    }

    private void dismissInputMsgDialog() {
        InputTextMsgForAudienceDialog inputTextMsgForAudienceDialog = this.mInputTextMsgDialog;
        if (inputTextMsgForAudienceDialog != null && inputTextMsgForAudienceDialog.isShowing()) {
            this.mInputTextMsgDialog.dismiss();
        }
    }

    @Override // com.tomatolive.library.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        onReleaseViewData();
        onDestroyViewData();
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendWorkHandlerEmptyMessage(int i) {
        synchronized (this.synchronizedObj) {
            if (this.workHandler != null && !this.workHandler.hasMessages(i)) {
                this.workHandler.sendEmptyMessage(i);
            }
        }
    }

    private void sendWorkHandlerEmptyMessageDelayed(int i, long j) {
        synchronized (this.synchronizedObj) {
            if (this.workHandler != null && !this.workHandler.hasMessages(i)) {
                this.workHandler.sendEmptyMessageDelayed(i, j);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlerMainPost(Runnable runnable) {
        synchronized (this.synchronizedObj) {
            if (!(this.mainHandler == null || runnable == null)) {
                this.mainHandler.post(runnable);
            }
        }
    }

    private void handlerWorkPost(Runnable runnable) {
        synchronized (this.synchronizedObj) {
            if (!(this.workHandler == null || runnable == null)) {
                this.workHandler.post(runnable);
            }
        }
    }

    private GuardItemEntity formatAnchorGuardInfo(GuardItemEntity guardItemEntity) {
        if (guardItemEntity == null) {
            GuardItemEntity guardItemEntity2 = new GuardItemEntity();
            AnchorEntity anchorEntity = this.anchorItemEntity;
            guardItemEntity2.anchorId = anchorEntity.userId;
            guardItemEntity2.anchorName = anchorEntity.nickname;
            guardItemEntity2.expGrade = this.myUserInfoEntity.getExpGrade();
            guardItemEntity2.anchorGuardCount = this.liveItemEntity.anchorGuardCount;
            guardItemEntity2.liveCount = this.liveCount;
            return guardItemEntity2;
        }
        AnchorEntity anchorEntity2 = this.anchorItemEntity;
        guardItemEntity.anchorId = anchorEntity2.userId;
        guardItemEntity.anchorName = anchorEntity2.nickname;
        guardItemEntity.expGrade = this.myUserInfoEntity.getExpGrade();
        guardItemEntity.anchorGuardCount = this.liveItemEntity.anchorGuardCount;
        guardItemEntity.liveCount = this.liveCount;
        return guardItemEntity;
    }

    private AnchorEntity getAnchorEntityInfo(LiveEntity liveEntity) {
        AnchorEntity anchorEntity = new AnchorEntity();
        anchorEntity.appId = liveEntity.appId;
        anchorEntity.openId = liveEntity.openId;
        anchorEntity.liveId = liveEntity.liveId;
        anchorEntity.liveCount = liveEntity.liveCount;
        anchorEntity.tag = liveEntity.tag;
        anchorEntity.userId = TextUtils.isEmpty(liveEntity.anchorId) ? liveEntity.userId : liveEntity.anchorId;
        anchorEntity.avatar = liveEntity.avatar;
        anchorEntity.sex = liveEntity.sex;
        anchorEntity.nickname = liveEntity.nickname;
        anchorEntity.expGrade = liveEntity.expGrade;
        anchorEntity.liveCoverUrl = TextUtils.isEmpty(liveEntity.liveCoverUrl) ? liveEntity.avatar : liveEntity.liveCoverUrl;
        this.anchorId = anchorEntity.userId;
        this.anchorAppId = anchorEntity.appId;
        return anchorEntity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toNobilityOpenActivity() {
        AppUtils.toNobilityOpenActivity(this.mContext, this.anchorItemEntity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void attentionAnchorAction(View view, String str) {
        if (isConsumptionPermissionUserToLogin() && AppUtils.isAttentionUser(this.mContext, str)) {
            boolean z = !view.isSelected();
            view.setSelected(z);
            attentionAnchorAction(z, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void attentionAnchorAction(boolean z, String str) {
        if (isConsumptionPermissionUserToLogin()) {
            showToast(z ? R$string.fq_text_attention_success : R$string.fq_text_attention_cancel_success);
            ((TomatoLivePresenter) this.mPresenter).attentionAnchor(str, z ? 1 : 0);
            this.mLivePusherInfoView.setFollowed(z);
            DBUtils.attentionAnchor(str, z);
            this.mLiveEndInfoView.setTvAttentionText(z);
            this.mLiveChatMsgView.updateAttentionAnchor(z);
            AnchorEntity anchorEntity = this.anchorItemEntity;
            LogEventUtils.uploadFollow(anchorEntity.openId, anchorEntity.appId, anchorEntity.tag, anchorEntity.expGrade, anchorEntity.nickname, getString(R$string.fq_live_room), z, this.liveId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showGuardListDialog(final GuardItemEntity guardItemEntity) {
        this.guardItemEntity = guardItemEntity;
        this.guardListDialog = GuardListDialog.newInstance(2, guardItemEntity, new View.OnClickListener() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$ONpYgFzz6idPJTSTrAvBQTgJGwY
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TomatoLiveFragment.this.lambda$showGuardListDialog$79$TomatoLiveFragment(guardItemEntity, view);
            }
        });
        this.guardListDialog.show(getChildFragmentManager());
    }

    public /* synthetic */ void lambda$showGuardListDialog$79$TomatoLiveFragment(GuardItemEntity guardItemEntity, View view) {
        if (isConsumptionPermissionUserToLogin() && AppUtils.isEnableGuard()) {
            this.guardOpenContentDialog = GuardOpenContentDialog.newInstance(guardItemEntity, this);
            this.guardOpenContentDialog.show(getChildFragmentManager());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showGiftWallDialog(AnchorEntity anchorEntity) {
        if (this.giftWallDialog == null) {
            this.giftWallDialog = GiftWallDialog.newInstance(anchorEntity);
            this.giftWallDialog.show(getChildFragmentManager());
            return;
        }
        this.bundleArgs = new Bundle();
        this.bundleArgs.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
        this.giftWallDialog.setArguments(this.bundleArgs);
        showDialogFragment(this.giftWallDialog);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showUserAchieveDialog(UserEntity userEntity, String str) {
        if (this.userAchieveDialog == null) {
            this.userAchieveDialog = UserAchieveDialog.newInstance(userEntity, str);
            this.userAchieveDialog.show(getChildFragmentManager());
            return;
        }
        this.bundleArgs = new Bundle();
        this.bundleArgs.putParcelable(ConstantUtils.RESULT_ITEM, userEntity);
        this.bundleArgs.putString(ConstantUtils.RESULT_COUNT, str);
        this.userAchieveDialog.setArguments(this.bundleArgs);
        showDialogFragment(this.userAchieveDialog);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showComponentsWebViewDialog(boolean z, ComponentsEntity componentsEntity) {
        if (isConsumptionPermissionUserToLogin()) {
            if (componentsEntity == null || !componentsEntity.isCorrectLink()) {
                showToast(R$string.fq_game_url_invalid);
            } else if (this.componentsWebViewDialog != null) {
                AnchorEntity anchorEntity = this.anchorItemEntity;
                this.componentsWebViewDialog.showDialog(z, anchorEntity == null ? "" : anchorEntity.openId, this.anchorAppId, componentsEntity);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPrivateMessageDialog() {
        if (isConsumptionPermissionUserToLogin()) {
            boolean equals = TextUtils.equals(this.anchorId, this.myUserInfoEntity.userId);
            boolean z = this.isSocketError || this.isSocketClose;
            PrivateMsgDialog privateMsgDialog = this.privateMsgDialog;
            if (privateMsgDialog == null) {
                if (equals) {
                    this.privateMsgDialog = PrivateMsgDialog.newInstance(true, z);
                } else {
                    this.privateMsgDialog = PrivateMsgDialog.newInstance(z);
                }
                this.privateMsgDialog.setSendPrivateMsgListener(this);
                this.privateMsgDialog.show(getChildFragmentManager());
            } else if (!privateMsgDialog.isAdded()) {
                Bundle bundle = new Bundle();
                if (equals) {
                    bundle.putBoolean(PrivateMsgDialog.TYPE_FORM_ANCHOR, true);
                }
                bundle.putInt(PrivateMsgDialog.CONTENT_TYPE_KEY, 1);
                bundle.putBoolean(PrivateMsgDialog.TYPE_SOCKET_STATUS, z);
                this.privateMsgDialog.setArguments(bundle);
                this.privateMsgDialog.show(getChildFragmentManager());
            }
            MsgStatusEntity msgStatusEntity = new MsgStatusEntity();
            msgStatusEntity.appId = UserInfoManager.getInstance().getAppId();
            msgStatusEntity.userId = UserInfoManager.getInstance().getUserId();
            msgStatusEntity.readStatus = "1";
            DBUtils.saveOrUpdateMsgStatus(msgStatusEntity);
            updateMoreRedDot();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changePrivateMessageNetStatus(boolean z) {
        PrivateMsgDialog privateMsgDialog = this.privateMsgDialog;
        if (privateMsgDialog != null && privateMsgDialog.isAdded()) {
            this.privateMsgDialog.changeNetStatus(z);
        }
    }

    private void showLiveMoreDialog() {
        if (this.liveMoreDialog == null) {
            this.liveMoreDialog = LiveMoreDialog.newInstance(this.isTranOpen, isVideoRoomType(), new LiveMoreDialog.OnMenuItemClickListener() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.59
                @Override // com.tomatolive.library.ui.view.dialog.LiveMoreDialog.OnMenuItemClickListener
                public void onItemClick(int i, MenuEntity menuEntity) {
                    TomatoLiveFragment tomatoLiveFragment = TomatoLiveFragment.this;
                    tomatoLiveFragment.dismissDialogFragment(tomatoLiveFragment.liveMoreDialog);
                    switch (menuEntity.getMenuType()) {
                        case 273:
                            if (TomatoLiveFragment.this.isConsumptionPermissionUserToLogin()) {
                                TomatoLiveFragment.this.toggleTrans();
                                return;
                            }
                            return;
                        case 274:
                            TomatoLiveFragment.this.showPrivateMessageDialog();
                            return;
                        case 275:
                            if (TomatoLiveFragment.this.isConsumptionPermissionUserToLogin()) {
                                if (TomatoLiveFragment.this.isLiveEnd()) {
                                    TomatoLiveFragment.this.showToast(R$string.fq_qm_live_end_start_task_tips);
                                    return;
                                } else if (TomatoLiveFragment.this.mLiveAdBannerBottomView.isOneselfInitiateTask()) {
                                    TomatoLiveFragment.this.showQMInteractTaskListDialog(null);
                                    return;
                                } else {
                                    ((TomatoLivePresenter) ((BaseFragment) TomatoLiveFragment.this).mPresenter).sendUserPendingTaskRequest(TomatoLiveFragment.this.liveId, new ResultCallBack<QMInteractTaskEntity>() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.59.1
                                        public void onSuccess(QMInteractTaskEntity qMInteractTaskEntity) {
                                            TomatoLiveFragment.this.showQMInteractTaskListDialog(qMInteractTaskEntity);
                                        }

                                        @Override // com.tomatolive.library.http.ResultCallBack
                                        public void onError(int i2, String str) {
                                            TomatoLiveFragment.this.showQMInteractUserDialog();
                                        }
                                    });
                                    return;
                                }
                            } else {
                                return;
                            }
                        case 276:
                            TomatoLiveFragment.this.showLinkVoiceApplyDetailDialog(false);
                            return;
                        default:
                            return;
                    }
                }
            });
            this.liveMoreDialog.show(getChildFragmentManager());
            return;
        }
        this.bundleArgs = new Bundle();
        this.bundleArgs.putBoolean(ConstantUtils.RESULT_FLAG, this.isTranOpen);
        this.bundleArgs.putBoolean(ConstantUtils.RESULT_ITEM, isVideoRoomType());
        this.liveMoreDialog.setArguments(this.bundleArgs);
        showDialogFragment(this.liveMoreDialog);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showLotteryDialog() {
        if (this.mLotteryDialog == null) {
            this.mLotteryDialog = LotteryDialog.newInstance(this.liveId, new LotteryDialog.OnLotteryDialogCallback() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.60
                @Override // com.tomatolive.library.ui.view.dialog.LotteryDialog.OnLotteryDialogCallback
                public void onClickAnchorAvatarListener(AnchorEntity anchorEntity) {
                    TomatoLiveFragment.this.startActivityById(anchorEntity.liveId);
                }

                @Override // com.tomatolive.library.ui.view.dialog.LotteryDialog.OnLotteryDialogCallback
                public void onClickUserAvatarListener(UserEntity userEntity) {
                    TomatoLiveFragment.this.showUserCard(userEntity);
                }

                @Override // com.tomatolive.library.ui.view.dialog.LotteryDialog.OnLotteryDialogCallback
                public void onJumpBackpackDialogListener() {
                    if (TomatoLiveFragment.this.giftBottomDialog != null) {
                        TomatoLiveFragment.this.getUserBalance(0);
                        TomatoLiveFragment.this.isLotteryDialogFlag = true;
                        TomatoLiveFragment.this.giftBottomDialog.initTagSelector(false);
                        TomatoLiveFragment.this.giftBottomDialog.show(TomatoLiveFragment.this.getChildFragmentManager());
                    }
                }
            });
            this.mLotteryDialog.show(getChildFragmentManager());
        } else {
            this.bundleArgs = new Bundle();
            this.bundleArgs.putString(ConstantUtils.RESULT_ITEM, this.liveId);
            this.mLotteryDialog.setArguments(this.bundleArgs);
            showDialogFragment(this.mLotteryDialog);
        }
        getUserBalance(1);
    }

    private void showComponentsDialog() {
        if (this.componentsDialog == null) {
            this.componentsDialog = ComponentsDialog.newInstance(this.isLotteryBoomStatus, new ComponentsDialog.OnGameItemClickListener() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.61
                @Override // com.tomatolive.library.ui.view.dialog.ComponentsDialog.OnGameItemClickListener
                public void onItemClick(int i, ComponentsEntity componentsEntity) {
                    if (componentsEntity != null) {
                        TomatoLiveFragment tomatoLiveFragment = TomatoLiveFragment.this;
                        tomatoLiveFragment.dismissDialogFragment(tomatoLiveFragment.componentsDialog);
                        if (componentsEntity.isCacheLotteryComponents()) {
                            TomatoLiveFragment.this.showLotteryDialog();
                        } else {
                            TomatoLiveFragment.this.showComponentsWebViewDialog(true, componentsEntity);
                        }
                    }
                }
            });
            this.componentsDialog.show(getChildFragmentManager());
            return;
        }
        this.bundleArgs = new Bundle();
        this.bundleArgs.putBoolean(ConstantUtils.RESULT_FLAG, this.isLotteryBoomStatus);
        this.componentsDialog.setArguments(this.bundleArgs);
        showDialogFragment(this.componentsDialog);
    }

    private void showWebViewH5Dialog(BannerEntity bannerEntity) {
        this.webViewDialog = WebViewDialog.newInstance(bannerEntity.name, bannerEntity.url);
        this.webViewDialog.show(getChildFragmentManager());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPKRankDialog() {
        if (this.pkRankDialog == null) {
            this.pkRankDialog = PKRankDialog.newInstance(this.liveId, new SimpleUserCardCallback() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.62
                @Override // com.tomatolive.library.ui.interfaces.impl.SimpleUserCardCallback, com.tomatolive.library.ui.interfaces.OnUserCardCallback
                public void onAnchorItemClickListener(AnchorEntity anchorEntity) {
                    super.onAnchorItemClickListener(anchorEntity);
                    TomatoLiveFragment.this.showUserCard(AppUtils.formatUserEntity(anchorEntity));
                }
            });
            this.pkRankDialog.show(getChildFragmentManager());
            return;
        }
        this.bundleArgs = new Bundle();
        this.bundleArgs.putString(ConstantUtils.RESULT_ID, this.liveId);
        this.pkRankDialog.setArguments(this.bundleArgs);
        showDialogFragment(this.pkRankDialog);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showQMInteractUserDialog() {
        SimpleQMInteractCallback simpleQMInteractCallback = new SimpleQMInteractCallback() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.63
            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleQMInteractCallback, com.tomatolive.library.ui.interfaces.OnQMInteractCallback
            public void onSendInvitationListener(final String str, final String str2, final String str3, final String str4) {
                if (TomatoLiveFragment.this.isConsumptionPermissionUserToLogin()) {
                    if (TomatoLiveFragment.this.isFirstGetMyBalanceGift) {
                        TomatoLiveFragment.this.isFirstGetMyBalanceGift = false;
                        ((TomatoLivePresenter) ((BaseFragment) TomatoLiveFragment.this).mPresenter).getUserOver(true, new ResultCallBack<MyAccountEntity>() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.63.1
                            public void onSuccess(MyAccountEntity myAccountEntity) {
                                TomatoLiveFragment.this.showQMInviteSureDialog(str, str2, str3, str4);
                            }

                            @Override // com.tomatolive.library.http.ResultCallBack
                            public void onError(int i, String str5) {
                                TomatoLiveFragment.this.showToast(R$string.fq_userover_loading_fail);
                            }
                        });
                        return;
                    }
                    TomatoLiveFragment.this.showQMInviteSureDialog(str, str2, str3, str4);
                }
            }
        };
        if (this.qmInteractUserDialog == null) {
            this.qmInteractUserDialog = QMInteractUserDialog.newInstance(this.liveId, this.anchorId, simpleQMInteractCallback);
            this.qmInteractUserDialog.show(getChildFragmentManager());
        } else {
            this.bundleArgs = new Bundle();
            this.bundleArgs.putString(ConstantUtils.RESULT_ID, this.liveId);
            this.bundleArgs.putString(ConstantUtils.RESULT_ITEM, this.anchorId);
            this.qmInteractUserDialog.setArguments(this.bundleArgs);
            this.qmInteractUserDialog.setOnQMInteractCallback(simpleQMInteractCallback);
            showDialogFragment(this.qmInteractUserDialog);
        }
        SysConfigInfoManager.getInstance().setEnableQMInteractRedDot(false);
        updateMoreRedDot();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showQMInviteSureDialog(final String str, final String str2, final String str3, final String str4) {
        if (this.myPriceBalance <= 0.0d) {
            AppUtils.onRechargeListener(this.mContext);
        } else if (NumberUtils.mul(NumberUtils.string2Double(str3), NumberUtils.string2Double(str4)) > this.myPriceBalance) {
            AppUtils.onRechargeListener(this.mContext);
        } else {
            this.qmInviteSureDialog = SureCancelDialog.newInstance(null, this.mContext.getString(R$string.fq_qm_invite_sure_tips), this.mContext.getString(R$string.fq_btn_cancel), this.mContext.getString(R$string.fq_qm_sure_send), R$color.fq_text_black, new View.OnClickListener() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.64
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                }
            }, new View.OnClickListener() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.65
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ((TomatoLivePresenter) ((BaseFragment) TomatoLiveFragment.this).mPresenter).sendQMInteractInviteRequest(TomatoLiveFragment.this.liveId, str, str2, str3, str4, new ResultCallBack<Object>() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.65.1
                        @Override // com.tomatolive.library.http.ResultCallBack
                        public void onSuccess(Object obj) {
                            TomatoLiveFragment tomatoLiveFragment = TomatoLiveFragment.this;
                            if (tomatoLiveFragment.isDialogFragmentAdded(tomatoLiveFragment.qmInteractUserDialog)) {
                                TomatoLiveFragment.this.qmInteractUserDialog.resetTask();
                            }
                            TomatoLiveFragment.this.showToast(R$string.fq_qm_interact_task_publish_success);
                            TomatoLiveFragment tomatoLiveFragment2 = TomatoLiveFragment.this;
                            tomatoLiveFragment2.dismissDialogFragment(tomatoLiveFragment2.qmInteractUserDialog);
                        }

                        @Override // com.tomatolive.library.http.ResultCallBack
                        public void onError(int i, String str5) {
                            if (TextUtils.equals(String.valueOf(i), ConstantUtils.GIFT_NEED_UPDATE)) {
                                TomatoLiveFragment tomatoLiveFragment = TomatoLiveFragment.this;
                                if (tomatoLiveFragment.isDialogFragmentAdded(tomatoLiveFragment.qmInteractUserDialog)) {
                                    TomatoLiveFragment.this.qmInteractUserDialog.sendGiftRequest(true);
                                }
                            }
                        }
                    });
                }
            });
            this.qmInviteSureDialog.show(getChildFragmentManager());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showQMInteractTaskListDialog(QMInteractTaskEntity qMInteractTaskEntity) {
        SimpleQMInteractCallback simpleQMInteractCallback = new SimpleQMInteractCallback() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.66
            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleQMInteractCallback, com.tomatolive.library.ui.interfaces.OnQMInteractCallback
            public void onBackQMInteractConfigListener() {
                super.onBackQMInteractConfigListener();
                if (TomatoLiveFragment.this.isLiveEnd()) {
                    TomatoLiveFragment.this.showToast(R$string.fq_qm_live_end_start_task_tips);
                } else if (TomatoLiveFragment.this.mLiveAdBannerBottomView.isOneselfInitiateTask()) {
                    TomatoLiveFragment.this.showToast(R$string.fq_qm_start_task_wait_tips);
                } else {
                    ((TomatoLivePresenter) ((BaseFragment) TomatoLiveFragment.this).mPresenter).sendUserPendingTaskRequest(TomatoLiveFragment.this.liveId, new ResultCallBack<QMInteractTaskEntity>() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.66.1
                        public void onSuccess(QMInteractTaskEntity qMInteractTaskEntity2) {
                            TomatoLiveFragment.this.showToast(R$string.fq_qm_start_task_wait_tips);
                        }

                        @Override // com.tomatolive.library.http.ResultCallBack
                        public void onError(int i, String str) {
                            TomatoLiveFragment tomatoLiveFragment = TomatoLiveFragment.this;
                            tomatoLiveFragment.dismissDialogFragment(tomatoLiveFragment.qmTaskListUserDialog);
                            TomatoLiveFragment.this.showQMInteractUserDialog();
                        }
                    });
                }
            }

            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleQMInteractCallback, com.tomatolive.library.ui.interfaces.OnQMInteractCallback
            public void onSendGiftListener(final GiftDownloadItemEntity giftDownloadItemEntity) {
                super.onSendGiftListener(giftDownloadItemEntity);
                if (!TomatoLiveFragment.this.isConsumptionPermissionUserToLogin() || !TomatoLiveFragment.this.isCanSendGift()) {
                    return;
                }
                if (TomatoLiveFragment.this.isFirstGetMyBalanceGift) {
                    TomatoLiveFragment.this.isFirstGetMyBalanceGift = false;
                    ((TomatoLivePresenter) ((BaseFragment) TomatoLiveFragment.this).mPresenter).getUserOver(true, new ResultCallBack<MyAccountEntity>() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.66.2
                        public void onSuccess(MyAccountEntity myAccountEntity) {
                            TomatoLiveFragment.this.sendGift(giftDownloadItemEntity);
                        }

                        @Override // com.tomatolive.library.http.ResultCallBack
                        public void onError(int i, String str) {
                            TomatoLiveFragment.this.showToast(R$string.fq_userover_loading_fail);
                        }
                    });
                    return;
                }
                TomatoLiveFragment.this.sendGift(giftDownloadItemEntity);
            }
        };
        if (this.qmTaskListUserDialog == null) {
            this.qmTaskListUserDialog = QMTaskListUserDialog.newInstance(this.liveId, qMInteractTaskEntity, simpleQMInteractCallback);
            this.qmTaskListUserDialog.show(getChildFragmentManager());
            return;
        }
        this.bundleArgs = new Bundle();
        this.bundleArgs.putString(ConstantUtils.RESULT_ID, this.liveId);
        this.bundleArgs.putParcelable(ConstantUtils.RESULT_ITEM, qMInteractTaskEntity);
        this.qmTaskListUserDialog.setArguments(this.bundleArgs);
        this.qmTaskListUserDialog.setOnQMInteractCallback(simpleQMInteractCallback);
        showDialogFragment(this.qmTaskListUserDialog);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadHdLotteryDrawInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, long j, String str10) {
        if (TextUtils.equals("1", str10)) {
            this.mLiveAdBannerBottomView.addHdLotteryWindowView(false, str, j);
            UserEntity userEntity = this.myUserInfoEntity;
            int partHdLotteryCount = userEntity == null ? 0 : userEntity.getPartHdLotteryCount();
            AnchorEntity anchorEntity = this.anchorItemEntity;
            this.hdLotteryDrawingDialog.initDrawInfo(str, str2, str3, str4, str5, str6, str7, str8, str9, j, anchorEntity != null ? anchorEntity.nickname : "", partHdLotteryCount);
            return;
        }
        this.mLiveAdBannerBottomView.onLotteryEnd();
        if (TextUtils.equals("3", str10)) {
            this.hdLotteryDrawingDialog.onCompleteLottery(str);
        } else {
            this.hdLotteryDrawingDialog.onStartTimerLotteryEnd(str);
        }
    }

    public void sendHdLotteryGift(GiftDownloadItemEntity giftDownloadItemEntity, String str) {
        if (this.myPriceBalance <= 0.0d) {
            AppUtils.onRechargeListener(this.mContext);
            return;
        }
        if (TextUtils.equals("2", str) && !AppUtils.isAttentionAnchor(this.anchorId)) {
            attentionAnchorAction(true, this.anchorId);
        }
        sendGift(giftDownloadItemEntity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showHdLotteryDrawDialog() {
        HdLotteryDrawingDialog hdLotteryDrawingDialog = this.hdLotteryDrawingDialog;
        if (hdLotteryDrawingDialog != null) {
            hdLotteryDrawingDialog.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPayLiveEvaluationDialog() {
        if (this.liveEndEvaluationDialog == null) {
            this.liveEndEvaluationDialog = LiveEndEvaluationDialog.newInstance(this.liveId, this.liveCount, this.chargeType, this.livingStartTime, this.ticketPrice);
            this.liveEndEvaluationDialog.show(getChildFragmentManager());
            return;
        }
        this.bundleArgs = new Bundle();
        this.bundleArgs.putString("liveId", this.liveId);
        this.bundleArgs.putString("liveCount", this.liveCount);
        this.bundleArgs.putString(LiveEndEvaluationDialog.CHARGE_TYPE, this.chargeType);
        this.bundleArgs.putLong(LiveEndEvaluationDialog.WATCH_DURATION, this.livingStartTime);
        this.bundleArgs.putString(LiveEndEvaluationDialog.TICKET_PRICE, this.ticketPrice);
        this.liveEndEvaluationDialog.setArguments(this.bundleArgs);
        showDialogFragment(this.liveEndEvaluationDialog);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showLinkVoiceApplyDetailDialog(boolean z) {
        boolean isVoiceRoomType = isVoiceRoomType();
        if (isConsumptionPermissionUserToLogin()) {
            if (isLiveEnd()) {
                showToast(isVoiceRoomType ? R$string.fq_yy_live_end_start_link_tips_2 : R$string.fq_yy_live_end_start_link_tips);
            } else if (this.isEnablePK) {
                showToast(R$string.fq_yy_pk_enable_tips);
            } else if (this.isBanGroup) {
                showToast(R$string.fq_yy_pk_ban_group_code_tips);
            } else {
                SimpleYYLinkCallback simpleYYLinkCallback = new SimpleYYLinkCallback() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.67
                    @Override // com.tomatolive.library.ui.interfaces.impl.SimpleYYLinkCallback, com.tomatolive.library.ui.interfaces.YYLinkCallback
                    public void onDisconnectLinkListener() {
                        super.onDisconnectLinkListener();
                        if (TomatoLiveFragment.this.isVoiceRoomType()) {
                            TomatoLiveFragment.this.updateYYLinkIconView(null);
                            TomatoLiveFragment.this.stopRTC();
                        }
                        if (TomatoLiveFragment.this.isVideoRoomType()) {
                            TomatoLiveFragment.this.disconnectVideoLink(false);
                        }
                    }
                };
                int currentLinkMode = this.yyLinkSeatListView.getCurrentLinkMode();
                if (this.linkSendApplyDialog == null) {
                    this.linkSendApplyDialog = YYLinkSendApplyDialog.newInstance(this.anchorItemEntity, currentLinkMode, isVoiceRoomType, this.isRTCStream, z, simpleYYLinkCallback);
                    this.linkSendApplyDialog.show(getChildFragmentManager());
                    return;
                }
                this.bundleArgs = new Bundle();
                this.bundleArgs.putInt(ConstantUtils.RESULT_COUNT, currentLinkMode);
                this.bundleArgs.putBoolean(ConstantUtils.RESULT_FLAG, isVoiceRoomType);
                this.bundleArgs.putBoolean(ConstantUtils.RESULT_ENTER_SOURCE, this.isRTCStream);
                this.bundleArgs.putBoolean(ConstantUtils.RESULT_FLAG_VAR, z);
                this.bundleArgs.putParcelable(ConstantUtils.RESULT_ITEM, this.anchorItemEntity);
                this.linkSendApplyDialog.setArguments(this.bundleArgs);
                this.linkSendApplyDialog.setLinkCallback(simpleYYLinkCallback);
                showDialogFragment(this.linkSendApplyDialog);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showAnchorInviteUserDialog(String str) {
        SimpleYYLinkCallback simpleYYLinkCallback = new SimpleYYLinkCallback() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.68
            @Override // com.tomatolive.library.ui.interfaces.impl.SimpleYYLinkCallback, com.tomatolive.library.ui.interfaces.YYLinkCallback
            public void onUserAcceptRefuseLinkListener(boolean z, boolean z2, YYRTCEntity yYRTCEntity) {
                if (z2 && yYRTCEntity != null) {
                    TomatoLiveFragment.this.startRTC(yYRTCEntity.rtcAppId, yYRTCEntity.rtcToken, NumberUtils.string2int(yYRTCEntity.rtcUid), yYRTCEntity.rtcRoomId);
                    TomatoLiveFragment.this.showLinkVoiceApplyDetailDialog(true);
                }
            }
        };
        boolean isVoiceRoomType = isVoiceRoomType();
        if (this.linkAnchorInviteDialog == null) {
            this.linkAnchorInviteDialog = YYLinkAnchorInviteDialog.newInstance(this.liveId, String.valueOf(this.liveCount), str, isVoiceRoomType, simpleYYLinkCallback);
            this.linkAnchorInviteDialog.show(getChildFragmentManager());
            return;
        }
        this.bundleArgs = new Bundle();
        this.bundleArgs.putString(ConstantUtils.RESULT_ID, this.liveId);
        this.bundleArgs.putString(ConstantUtils.RESULT_COUNT, String.valueOf(this.liveCount));
        this.bundleArgs.putString(ConstantUtils.RESULT_ITEM, str);
        this.bundleArgs.putBoolean(ConstantUtils.RESULT_FLAG, isVoiceRoomType);
        this.linkAnchorInviteDialog.setArguments(this.bundleArgs);
        this.linkAnchorInviteDialog.setLinkCallback(simpleYYLinkCallback);
        this.linkAnchorInviteDialog.show(getChildFragmentManager());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showLinkActionMenuDialog(YYLinkApplyEntity yYLinkApplyEntity) {
        if (yYLinkApplyEntity != null) {
            SimpleYYLinkCallback simpleYYLinkCallback = new SimpleYYLinkCallback() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.69
                @Override // com.tomatolive.library.ui.interfaces.impl.SimpleYYLinkCallback, com.tomatolive.library.ui.interfaces.YYLinkCallback
                public void onLinkActionMenuListener(int i, YYLinkApplyEntity yYLinkApplyEntity2) {
                    if (yYLinkApplyEntity2 != null) {
                        if (i == 4) {
                            TomatoLiveFragment tomatoLiveFragment = TomatoLiveFragment.this;
                            tomatoLiveFragment.dismissDialogFragment(tomatoLiveFragment.linkActionMenuDialog);
                            TomatoLiveFragment tomatoLiveFragment2 = TomatoLiveFragment.this;
                            tomatoLiveFragment2.showUserCard(tomatoLiveFragment2.formatUserEntity(yYLinkApplyEntity2));
                        } else if (i == 1) {
                            if (NumberUtils.string2int(yYLinkApplyEntity2.surplusNum) > 0) {
                                TomatoLiveFragment.this.showLikeSeatView(yYLinkApplyEntity2);
                                TomatoLiveFragment tomatoLiveFragment3 = TomatoLiveFragment.this;
                                tomatoLiveFragment3.dismissDialogFragment(tomatoLiveFragment3.linkActionMenuDialog);
                                return;
                            }
                            ToastUtils.showShort(R$string.fq_yy_like_count_over);
                        } else if (i == 3) {
                            TomatoLiveFragment tomatoLiveFragment4 = TomatoLiveFragment.this;
                            tomatoLiveFragment4.dismissDialogFragment(tomatoLiveFragment4.linkActionMenuDialog);
                        }
                    }
                }
            };
            if (this.linkActionMenuDialog == null) {
                this.linkActionMenuDialog = YYLinkActionMenuDialog.newInstance(this.liveId, String.valueOf(this.liveCount), yYLinkApplyEntity, simpleYYLinkCallback);
                this.linkActionMenuDialog.show(getChildFragmentManager());
                return;
            }
            this.bundleArgs = new Bundle();
            this.bundleArgs.putString(ConstantUtils.RESULT_ID, this.liveId);
            this.bundleArgs.putString(ConstantUtils.RESULT_COUNT, String.valueOf(this.liveCount));
            this.bundleArgs.putParcelable(ConstantUtils.RESULT_ITEM, yYLinkApplyEntity);
            this.linkActionMenuDialog.setArguments(this.bundleArgs);
            this.linkActionMenuDialog.setLinkCallback(simpleYYLinkCallback);
            showDialogFragment(this.linkActionMenuDialog);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showLinkNoticeManageDialog() {
        String liveTitle = this.mLiveChatMsgView.getLiveTitle();
        String linkNoticeContent = this.mLivePusherInfoView.getLinkNoticeContent();
        if (this.noticeManageDialog == null) {
            this.noticeManageDialog = YYNoticeManageDialog.newInstance(this.liveId, liveTitle, linkNoticeContent);
            this.noticeManageDialog.show(getChildFragmentManager());
            return;
        }
        this.bundleArgs = new Bundle();
        this.bundleArgs.putString(ConstantUtils.RESULT_ID, this.liveId);
        this.bundleArgs.putString(ConstantUtils.RESULT_ITEM, liveTitle);
        this.bundleArgs.putString(ConstantUtils.RESULT_FLAG, linkNoticeContent);
        this.noticeManageDialog.setArguments(this.bundleArgs);
        showDialogFragment(this.noticeManageDialog);
    }

    private void showLinkUserDisconnectLinkDialog(View.OnClickListener onClickListener) {
        this.linkUserDisconnectLinkDialog = SureCancelDialog.newInstance(null, getString(R$string.fq_yy_link_leave_tips), getString(R$string.fq_btn_cancel), getString(R$string.fq_yy_link_leave), R$color.fq_text_black, onClickListener);
        this.linkUserDisconnectLinkDialog.show(getChildFragmentManager());
    }

    private void loadOperationActivityAdDialog() {
        ArrayList<ActivityListEntity> operateActivityListByType;
        if (!this.isOperationActivityAdDialog.get() && (operateActivityListByType = CacheUtils.getOperateActivityListByType(true)) != null) {
            Observable.just(operateActivityListByType).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<ArrayList<ActivityListEntity>>() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.70
                public void accept(ArrayList<ActivityListEntity> arrayList) throws Exception {
                    if (arrayList != null && !arrayList.isEmpty()) {
                        Iterator<ActivityListEntity> it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            ActivityListEntity next = it2.next();
                            if (next.isCorrectLink()) {
                                ActivityDBEntity activityItemInfoById = DBUtils.getActivityItemInfoById(next.id);
                                DBUtils.saveOrUpdateActivityItemInfo(next);
                                if (activityItemInfoById == null) {
                                    TomatoLiveFragment.this.showGiftBagWebViewDialog(next);
                                } else if (activityItemInfoById.isShowActivityDialog()) {
                                    TomatoLiveFragment.this.showGiftBagWebViewDialog(next);
                                }
                            }
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showGiftBagWebViewDialog(ActivityListEntity activityListEntity) {
        GiftBagWebViewDialog.newInstance(activityListEntity).show(getChildFragmentManager());
        this.isOperationActivityAdDialog.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void disconnectVideoLink(final boolean z) {
        handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$cNWR_4W1ZSztmZfFL7JIzGO-x_g
            @Override // java.lang.Runnable
            public final void run() {
                TomatoLiveFragment.this.lambda$disconnectVideoLink$80$TomatoLiveFragment(z);
            }
        });
    }

    public /* synthetic */ void lambda$disconnectVideoLink$80$TomatoLiveFragment(boolean z) {
        stopRTC();
        dismissDialogFragment(this.linkSendApplyDialog);
        this.linkSendApplyDialog = null;
        this.mLiveAdBannerBottomView.dismissYYSmallWindow();
        if (z) {
            ((TomatoLivePresenter) this.mPresenter).onSendVideoRoomUserRTCErrorRequest(this.liveId, this.liveCount);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateYYLinkIconView(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.ivYYLink.setImageResource(TextUtils.equals(str, "0") ? R$drawable.fq_ic_anchor_connect_ing : R$drawable.fq_ic_anchor_connect_off);
        } else {
            this.ivYYLink.setImageResource(R$drawable.fq_ic_anchor_connect_default);
        }
    }

    private void showDialogFragment(BaseRxDialogFragment baseRxDialogFragment) {
        if (baseRxDialogFragment != null && !baseRxDialogFragment.isAdded()) {
            baseRxDialogFragment.show(getChildFragmentManager());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissDialogFragment(BaseRxDialogFragment baseRxDialogFragment) {
        if (baseRxDialogFragment != null && baseRxDialogFragment.isAdded()) {
            baseRxDialogFragment.dismiss();
        }
    }

    private void dismissDialogFragment(BaseRxDialogFragment... baseRxDialogFragmentArr) {
        for (BaseRxDialogFragment baseRxDialogFragment : baseRxDialogFragmentArr) {
            if (baseRxDialogFragment != null && baseRxDialogFragment.isAdded()) {
                baseRxDialogFragment.dismiss();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isShowDialogFragment(BaseRxDialogFragment baseRxDialogFragment) {
        return baseRxDialogFragment != null && baseRxDialogFragment.isResumed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isDialogFragmentAdded(BaseRxDialogFragment baseRxDialogFragment) {
        return baseRxDialogFragment != null && baseRxDialogFragment.isAdded();
    }

    private void noticeClickToActivity(final String str) {
        RxTimerUtils.getInstance().timer(this.mContext, 200L, TimeUnit.MILLISECONDS, new RxTimerUtils.RxTimerAction() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$5qrnzkm8FKG6Q7krnBaBIj42FVo
            @Override // com.tomatolive.library.utils.RxTimerUtils.RxTimerAction
            public final void action(long j) {
                TomatoLiveFragment.this.lambda$noticeClickToActivity$81$TomatoLiveFragment(str, j);
            }
        });
    }

    public /* synthetic */ void lambda$noticeClickToActivity$81$TomatoLiveFragment(String str, long j) {
        startActivityById(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAdBannerClick(BannerEntity bannerEntity) {
        if (bannerEntity != null) {
            if (bannerEntity.isLiveSDKCallback()) {
                AppUtils.onCustomAdBannerClickListener(this.mContext, bannerEntity.url);
            } else if (bannerEntity.isGameComponents()) {
                ComponentsEntity localCacheComponentsById = CacheUtils.getLocalCacheComponentsById(bannerEntity.componentId);
                if (localCacheComponentsById == null || !localCacheComponentsById.isCacheLotteryComponents()) {
                    showComponentsWebViewDialog(true, localCacheComponentsById);
                } else {
                    showLotteryDialog();
                }
            } else if (bannerEntity.isJumpLiveRoom()) {
                startActivityById(bannerEntity.url);
            } else if (!bannerEntity.isJumpWebUrl()) {
            } else {
                if (bannerEntity.isJumpCustomUrl()) {
                    AppUtils.onSysWebView(this.mContext, bannerEntity.url);
                } else {
                    showWebViewH5Dialog(bannerEntity);
                }
            }
        }
    }

    private void onLotteryBoomOpen(String str, int i, int i2, int i3, int i4) {
        this.isLotteryBoomStatus = true;
        ComponentsEntity componentsEntity = this.cacheRecommendComponents;
        if (componentsEntity == null || !componentsEntity.isCacheLotteryComponents()) {
            this.ivComponentsView.onLotteryBoomOpen(str, i, i2, i3, i4);
        } else {
            this.ivRecommendComponents.onLotteryBoomOpen(str, i, i2, i3, i4);
        }
    }

    private void onLotteryBoomClosed() {
        this.isLotteryBoomStatus = false;
        ComponentsEntity componentsEntity = this.cacheRecommendComponents;
        if (componentsEntity == null || !componentsEntity.isCacheLotteryComponents()) {
            this.ivComponentsView.onLotteryBoomClosed();
        } else {
            this.ivRecommendComponents.onLotteryBoomClosed();
        }
    }

    private boolean isLuxuryBoomStatus() {
        ComponentsEntity componentsEntity = this.cacheRecommendComponents;
        return (componentsEntity == null || !componentsEntity.isCacheLotteryComponents()) ? this.ivComponentsView.isBoomStatus() && this.ivComponentsView.isLuxuryBoomType() : this.ivRecommendComponents.isBoomStatus() && this.ivRecommendComponents.isLuxuryBoomType();
    }

    private void adjustPkInfoViewLayout() {
        this.isEnablePK = true;
        this.mLivePusherInfoView.setAdBannerViewVisibility(4);
        this.rootView.setBackgroundResource(R$drawable.fq_ic_pk_main_bottom_bg);
        ReSizeUtils.reSizeAudienceViewSmall(this.rootView.getChildAt(0), getContributionViewTopMarginHeight());
        this.mPKInfoView.adjustViewLayout(ReSizeUtils.getPKVideoViewHeight(), getPKViewTopMarginHeight());
    }

    private void stopLinkMicPk() {
        stopPKTimerDisposable();
        this.mLivePusherInfoView.setAdBannerViewVisibility(0);
        this.linkMicPKType.set(288);
        ReSizeUtils.reAudienceSizeViewBig(this.rootView.getChildAt(0));
        this.rootView.setBackgroundResource(0);
        this.mPKInfoView.onRelease();
        this.isEnablePK = false;
    }

    private int getContributionViewTopMarginHeight() {
        return this.mLivePusherInfoView.getContributionViewTopMarginHeight();
    }

    private int getPKViewTopMarginHeight() {
        return getContributionViewTopMarginHeight() - this.titleTopView.getHeight();
    }

    private void watchRecordReport() {
        if (AppUtils.isConsumptionPermissionUser() && this.livingStartTime != 0 && isLiving()) {
            this.livingEndTime = System.currentTimeMillis();
            long j = ((this.livingEndTime - this.livingStartTime) % DateUtils.ONE_HOUR_MILLIONS) / DateUtils.ONE_MINUTE_MILLIONS;
            if (j >= 1) {
                ((TomatoLivePresenter) this.mPresenter).watchHistoryReport(this.liveId, j);
            }
        }
    }

    private boolean isPayLiveNeedBuyTicket() {
        LiveEntity liveEntity = this.liveListItemEntity;
        return liveEntity != null && liveEntity.isPayLiveNeedBuyTicket();
    }

    private boolean isPayLiveTicket() {
        LiveEntity liveEntity = this.liveListItemEntity;
        return liveEntity != null && liveEntity.isPayLiveTicket();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isLiving() {
        return this.liveStatus;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isLiveEnd() {
        return this.isLiveEnd;
    }

    private void updateAnchorContribution(final SocketMessageEvent.ResultData resultData) {
        if (resultData != null) {
            handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$AywAVBgQuzyNJEa3yUG_sx3cBPo
                @Override // java.lang.Runnable
                public final void run() {
                    TomatoLiveFragment.this.lambda$updateAnchorContribution$82$TomatoLiveFragment(resultData);
                }
            });
        }
    }

    public /* synthetic */ void lambda$updateAnchorContribution$82$TomatoLiveFragment(SocketMessageEvent.ResultData resultData) {
        this.mLivePusherInfoView.setAnchorContribution(AppUtils.formatContributionValue(resultData));
    }

    private void onNoEnterLivePermission(String str) {
        if (TomatoLiveSDK.getSingleton().sdkCallbackListener != null) {
            onFinishActivity();
            if (!TomatoLiveSDK.getSingleton().sdkCallbackListener.onEnterLivePermissionListener(this.mContext, 2)) {
                showToast(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onFinishActivity() {
        stopSocket();
        this.mActivity.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showContentView(int i, boolean z) {
        int i2 = 0;
        this.ivClosed.setVisibility(z ? 0 : 4);
        this.mRlControllerView.setVisibility(i == 256 ? 0 : 4);
        this.rlWatermarkShadowBg.setVisibility(i == 256 ? 0 : 4);
        this.mLiveEndInfoView.setVisibility(i == 257 ? 0 : 4);
        LivePayEnterView livePayEnterView = this.livePayEnterView;
        if (i != 259) {
            i2 = 4;
        }
        livePayEnterView.setVisibility(i2);
    }

    private void stopPKTimerDisposable() {
        Disposable disposable = this.mPKTimerDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            this.mPKTimerDisposable.dispose();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setViewPagerScrollEnable(boolean z) {
        OnFragmentInteractionListener onFragmentInteractionListener = this.onFragmentInteractionListener;
        if (onFragmentInteractionListener != null) {
            onFragmentInteractionListener.setViewPagerScroll(z);
        }
    }

    private void initWatermarkConfig() {
        WatermarkConfigEntity watermarkConfig = SysConfigInfoManager.getInstance().getWatermarkConfig();
        if (watermarkConfig != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(watermarkConfig.platform);
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            if (watermarkConfig.isEnableLiveRoom()) {
                sb.append(getString(R$string.fq_live_room_num, this.liveId));
            }
            if (watermarkConfig.isEnableDate()) {
                if (watermarkConfig.isEnableLiveRoom()) {
                    sb.append(" | ");
                }
                sb.append(DateUtils.getCurrentDateTime(DateUtils.C_DATE_PATTON_DEFAULT_1));
            }
            this.tvWatermarkTitle.setText(sb.toString());
            this.tvWatermarkUrl.setText(watermarkConfig.downloadUrl);
            if (!TextUtils.isEmpty(watermarkConfig.logoUrl)) {
                GlideUtils.loadImage(this.mContext, this.ivWatermarkLogo, watermarkConfig.logoUrl, R$drawable.fq_ic_live_watermark);
            }
        }
    }

    private void uploadLeaveLiveEvent() {
        LogEventUtils.shutDownTimerTask(LogConstants.LEAVE_ROOM_EVENT_NAME, false);
        if (this.livingStartTime != 0 && isLiving()) {
            this.livingEndTime = System.currentTimeMillis();
            long j = ((this.livingEndTime - this.livingStartTime) % DateUtils.ONE_HOUR_MILLIONS) / DateUtils.ONE_MINUTE_MILLIONS;
            if (j >= 1) {
                LogEventUtils.uploadLeaveRoom(this.anchorItemEntity, String.valueOf(j), this.liveId, this.myUserInfoEntity.expGrade);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveLiveUploadData() {
        LiveDataEntity liveDataEntity = new LiveDataEntity();
        liveDataEntity.liveId = this.liveId;
        AnchorEntity anchorEntity = this.anchorItemEntity;
        liveDataEntity.anchorId = anchorEntity.openId;
        liveDataEntity.appId = anchorEntity.appId;
        liveDataEntity.endTime = System.currentTimeMillis();
        liveDataEntity.startTime = this.livingStartTime;
        AnchorEntity anchorEntity2 = this.anchorItemEntity;
        liveDataEntity.expGrade = anchorEntity2.expGrade;
        liveDataEntity.nickname = anchorEntity2.nickname;
        liveDataEntity.tag = anchorEntity2.tag;
        liveDataEntity.viewerLevel = this.myUserInfoEntity.expGrade;
        DBUtils.saveOrUpdateLiveData(liveDataEntity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateUserBalance(String str) {
        this.myPriceBalance = NumberUtils.string2Double(str);
        if (this.myPriceBalance < 0.0d) {
            this.myPriceBalance = 0.0d;
        }
        GiftBackpackDialog giftBackpackDialog = this.giftBottomDialog;
        if (giftBackpackDialog != null) {
            giftBackpackDialog.setUserBalance(this.myPriceBalance);
        }
        LotteryDialog lotteryDialog = this.mLotteryDialog;
        if (lotteryDialog != null) {
            lotteryDialog.setUserBalance(this.myPriceBalance);
        }
    }

    private void addPrivateMsgData(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        final MsgDetailListEntity msgDetailListEntity = new MsgDetailListEntity();
        msgDetailListEntity.userId = UserInfoManager.getInstance().getUserId();
        msgDetailListEntity.targetId = str2;
        msgDetailListEntity.targetAvatar = str3;
        msgDetailListEntity.msg = str5;
        msgDetailListEntity.type = 2;
        msgDetailListEntity.targetName = str4;
        msgDetailListEntity.time = String.valueOf(System.currentTimeMillis());
        msgDetailListEntity.status = 1;
        msgDetailListEntity.winningFlag = str6;
        msgDetailListEntity.flagContent = str7;
        msgDetailListEntity.messageId = str;
        DBUtils.saveOnePrivateMsgDetail(msgDetailListEntity);
        final MsgListEntity msgListEntity = new MsgListEntity();
        msgListEntity.userId = UserInfoManager.getInstance().getUserId();
        msgListEntity.appId = UserInfoManager.getInstance().getAppId();
        msgListEntity.targetId = str2;
        msgListEntity.time = String.valueOf(System.currentTimeMillis());
        DBUtils.saveOrUpdateMsgList(msgListEntity);
        handlerMainPost(new Runnable() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$DRPwt8yedCmBpdIN5X46NGcOWuQ
            @Override // java.lang.Runnable
            public final void run() {
                TomatoLiveFragment.this.lambda$addPrivateMsgData$83$TomatoLiveFragment(msgListEntity, msgDetailListEntity);
            }
        });
    }

    public /* synthetic */ void lambda$addPrivateMsgData$83$TomatoLiveFragment(MsgListEntity msgListEntity, MsgDetailListEntity msgDetailListEntity) {
        PrivateMsgDialog privateMsgDialog = this.privateMsgDialog;
        if (privateMsgDialog == null || !privateMsgDialog.isAdded()) {
            MsgStatusEntity msgStatusEntity = new MsgStatusEntity();
            msgStatusEntity.appId = UserInfoManager.getInstance().getAppId();
            msgStatusEntity.userId = UserInfoManager.getInstance().getUserId();
            msgStatusEntity.readStatus = "0";
            DBUtils.saveOrUpdateMsgStatus(msgStatusEntity);
            updateMoreRedDot();
            return;
        }
        this.privateMsgDialog.dealMsg(msgListEntity, msgDetailListEntity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPayLiveTips() {
        this.mLivePusherInfoView.setChargeTypeTips(isPayLiveTicket(), this.ticketPrice);
        if (SysConfigInfoManager.getInstance().isEnableRatingGuide() && isPayLiveTicket() && this.showGuideRating) {
            this.mLivePusherInfoView.showGuideRating(this.mActivity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void payLiveTipsDialogOnRelease() {
        PayLiveTipsDialog payLiveTipsDialog = this.payLiveTipsDialog;
        if (payLiveTipsDialog != null) {
            this.isPayLiveTipsDialog = false;
            payLiveTipsDialog.compositeDisposableClear();
            dismissDialogFragment(this.payLiveTipsDialog);
            this.payLiveTipsDialog = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showRecommendComponentsView() {
        this.cacheRecommendComponents = CacheUtils.getLocalCacheRecommendComponents(this.liveRecommendGameId);
        ComponentsEntity componentsEntity = this.cacheRecommendComponents;
        if (componentsEntity == null) {
            this.ivRecommendComponents.setVisibility(8);
        } else if (componentsEntity.isCacheLotteryComponents()) {
            if (AppUtils.isEnableTurntable()) {
                this.ivRecommendComponents.setVisibility(0);
                this.ivRecommendComponents.initCoverDrawableRes(R$drawable.fq_ic_lottery);
                return;
            }
            this.ivRecommendComponents.setVisibility(8);
        } else if (!TextUtils.isEmpty(this.cacheRecommendComponents.imgUrl)) {
            this.ivRecommendComponents.setVisibility(0);
            this.ivRecommendComponents.initCoverImgUrl(this.cacheRecommendComponents.imgUrl);
        } else {
            this.ivRecommendComponents.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePullStreamUrl() {
        this.pullStreamUrl = this.liveListItemEntity.getDefPullStreamUrlStr();
        this.pullStreamUrlList.clear();
        this.pullStreamUrlList.addAll(this.liveListItemEntity.getPullStreamUrlList());
    }

    private void updateMoreRedDot() {
        if (this.qBadgeView != null) {
            this.qBadgeView.setBadgeNumber((DBUtils.isUnReadBoolean() || SysConfigInfoManager.getInstance().isEnableQMInteractRedDot()) ? -1 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: addQMNoticeAnimView */
    public void lambda$dealIntimateTask$66$TomatoLiveFragment(SocketMessageEvent.ResultData resultData) {
        if (this.qmNoticeAnimView == null) {
            this.qmNoticeAnimView = new QMNoticeAnimView(this.mContext);
            this.qmNoticeAnimView.setOnQMInteractCallback(new SimpleQMInteractCallback() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.71
                @Override // com.tomatolive.library.ui.interfaces.impl.SimpleQMInteractCallback, com.tomatolive.library.ui.interfaces.OnQMInteractCallback
                public void onTaskStatusUpdateListener(String str, String str2) {
                    super.onTaskStatusUpdateListener(str, str2);
                    onNoticeAnimViewDismissListener();
                }

                @Override // com.tomatolive.library.ui.interfaces.impl.SimpleQMInteractCallback, com.tomatolive.library.ui.interfaces.OnQMInteractCallback
                public void onNoticeAnimViewDismissListener() {
                    super.onNoticeAnimViewDismissListener();
                    TomatoLiveFragment.this.canShowIntimateNotice.set(true);
                    if (!TomatoLiveFragment.this.intimateTaskQueue.isEmpty()) {
                        TomatoLiveFragment.this.sendWorkHandlerEmptyMessage(ConstantUtils.INTIMATE_TASK_NOTICE);
                    }
                }

                @Override // com.tomatolive.library.ui.interfaces.impl.SimpleQMInteractCallback, com.tomatolive.library.ui.interfaces.OnQMInteractCallback
                public void onUserCardListener(String str) {
                    super.onUserCardListener(str);
                    ((TomatoLivePresenter) ((BaseFragment) TomatoLiveFragment.this).mPresenter).getUserCardInfo(str);
                }
            });
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            this.rootView.addView(this.qmNoticeAnimView, layoutParams);
        }
        this.qmNoticeAnimView.showNoticeAnimView(false, resultData.putAvatar, resultData.putName, resultData.giftName, resultData.giftNum, resultData.taskName, resultData.putUserId, resultData.taskId);
    }

    private void clearQMNoticeAnimView() {
        QMNoticeAnimView qMNoticeAnimView = this.qmNoticeAnimView;
        if (qMNoticeAnimView != null) {
            qMNoticeAnimView.onRelease();
            this.rootView.removeView(this.qmNoticeAnimView);
            this.qmNoticeAnimView = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public YYLinkApplyEntity formatUserJoinLinkSeat(SocketMessageEvent.ResultData resultData) {
        YYLinkApplyEntity yYLinkApplyEntity = new YYLinkApplyEntity();
        yYLinkApplyEntity.rtcUid = NumberUtils.string2long(resultData.rtcUid);
        yYLinkApplyEntity.userId = resultData.userId;
        yYLinkApplyEntity.userName = resultData.userName;
        yYLinkApplyEntity.sex = resultData.sex;
        yYLinkApplyEntity.userAvatar = resultData.userAvatar;
        yYLinkApplyEntity.likeCount = resultData.likeCount;
        yYLinkApplyEntity.isQuiet = "0";
        yYLinkApplyEntity.seatStatus = "1";
        yYLinkApplyEntity.expGrade = resultData.expGrade;
        yYLinkApplyEntity.guardType = resultData.guardType;
        yYLinkApplyEntity.nobilityType = resultData.nobilityType;
        yYLinkApplyEntity.seat = resultData.seat;
        yYLinkApplyEntity.userOpenId = resultData.userOpenId;
        yYLinkApplyEntity.userAppId = resultData.userAppId;
        yYLinkApplyEntity.role = resultData.role;
        return yYLinkApplyEntity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public YYLinkApplyEntity formatVideoLinkDetailInfo(SocketMessageEvent.ResultData resultData) {
        YYLinkApplyEntity yYLinkApplyEntity = new YYLinkApplyEntity();
        yYLinkApplyEntity.userId = resultData.userId;
        yYLinkApplyEntity.userName = resultData.userName;
        yYLinkApplyEntity.userAvatar = resultData.userAvatar;
        yYLinkApplyEntity.status = "1";
        yYLinkApplyEntity.isQuiet = resultData.isQuiet;
        return yYLinkApplyEntity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public UserEntity formatUserEntity(YYLinkApplyEntity yYLinkApplyEntity) {
        UserEntity userEntity = new UserEntity();
        userEntity.setAvatar(yYLinkApplyEntity.userAvatar);
        userEntity.setUserId(yYLinkApplyEntity.userId);
        userEntity.setName(yYLinkApplyEntity.userName);
        userEntity.setSex(yYLinkApplyEntity.sex);
        userEntity.setExpGrade(yYLinkApplyEntity.expGrade);
        userEntity.setGuardType(NumberUtils.string2int(yYLinkApplyEntity.guardType));
        userEntity.setNobilityType(yYLinkApplyEntity.nobilityType);
        userEntity.setRole(yYLinkApplyEntity.role);
        userEntity.setOpenId(yYLinkApplyEntity.userOpenId);
        userEntity.setAppId(yYLinkApplyEntity.userAppId);
        return userEntity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addYYLinkChatMsgNotice(String str) {
        ChatEntity chatEntity = new ChatEntity();
        chatEntity.setMsgType(10);
        chatEntity.setMsgText(str);
        this.mLiveChatMsgView.addChatMsg(chatEntity);
    }

    private boolean isEnableBackgroundPlay() {
        return SysConfigInfoManager.getInstance().isEnableBackgroundPlay();
    }

    @Override // com.tomatolive.library.base.BaseFragment
    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if (baseEvent instanceof LoginEvent) {
            this.isLoginRequest = true;
            ((TomatoLivePresenter) this.mPresenter).getUserOver();
            if (isPayLiveNeedBuyTicket()) {
                ((TomatoLivePresenter) this.mPresenter).onUserCheckTicket(this.liveId, false);
            } else {
                sendLiveInitInfoRequest();
            }
        } else {
            if (baseEvent instanceof UpdateBalanceEvent) {
                ((TomatoLivePresenter) this.mPresenter).getUserOver();
            }
            if (baseEvent instanceof NobilityOpenEvent) {
                NobilityOpenEvent nobilityOpenEvent = (NobilityOpenEvent) baseEvent;
                if (nobilityOpenEvent.isOpenSuccess) {
                    showToast(nobilityOpenEvent.toastTips);
                    updateUserBalance(nobilityOpenEvent.accountBalance);
                }
            }
        }
    }

    public void onNetNone() {
        this.isNetNone = true;
        RxTimerUtils.getInstance().timerBindDestroyFragment(getLifecycleProvider(), 2L, TimeUnit.SECONDS, new RxTimerUtils.RxTimerAction() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$Q0Hxm-WGwspA_dp1xo-Xret4b74
            @Override // com.tomatolive.library.utils.RxTimerUtils.RxTimerAction
            public final void action(long j) {
                TomatoLiveFragment.this.lambda$onNetNone$84$TomatoLiveFragment(j);
            }
        });
    }

    public /* synthetic */ void lambda$onNetNone$84$TomatoLiveFragment(long j) {
        if (!NetUtils.isNetworkAvailable() && !this.isShowRetryRoomInfo && !this.isStartGetRoomInfo) {
            showToast(R$string.fq_text_no_network);
        }
    }

    public void on4G() {
        NetworkPromptDialog.newInstance(getResources().getString(R$string.fq_text_mobile_net), getResources().getString(R$string.fq_text_go_on), getResources().getString(R$string.fq_text_stop), $$Lambda$TomatoLiveFragment$_cL_l82q8GCc5YoR4KfX_ryqJPM.INSTANCE, new View.OnClickListener() { // from class: com.tomatolive.library.ui.activity.live.-$$Lambda$TomatoLiveFragment$xB71ehrYXlpuE99DSX3463Y_sQU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TomatoLiveFragment.this.lambda$on4G$86$TomatoLiveFragment(view);
            }
        }).show(getChildFragmentManager());
    }

    public /* synthetic */ void lambda$on4G$86$TomatoLiveFragment(View view) {
        onFinishActivity();
    }

    private void resetAllField() {
        this.isShowRetryRoomInfo = false;
        this.liveId = "";
        this.liveCount = "";
        this.pullStreamUrl = "";
        this.luckNoticeLiveId = "";
        this.giftNoticeLiveId = "";
        this.curAnchorInfoNoticeEntity = null;
        this.curBigAnimSendUserId = "";
        this.asleep = true;
        this.lastMsg = "";
        this.liveStatus = false;
        this.canShowGiftNotice.set(true);
        this.canShowAnchorInfoNotice.set(true);
        this.canShowGameNotice.set(true);
        this.canShowEnterMsg.set(true);
        this.canShowGuardEnterMsg.set(true);
        this.canShowSysNotice.set(true);
        this.canShowLuckNotice.set(true);
        this.carFullAnimFinish.set(true);
        this.canShowIntimateNotice.set(true);
        this.isPausing = false;
        this.isLiveEnd = false;
        this.isNormalBan = false;
        this.isAllBan = false;
        this.isSuperBan = false;
        this.reConnectCountOver = false;
        this.isStartGetAnchorInfo = false;
        this.isStartGetRoomInfo = false;
        this.isGiftListUpdating = false;
        this.getUserBalanceFail = false;
        this.isGetGiftListFail = false;
        this.startGetGiftListInfo = false;
        this.isContinueCombo = false;
        this.isSocketReConn = false;
        this.isTaskSocket = false;
        this.isFirstLoadTask = true;
        this.isConnectingChatService = true;
        this.isSocketClose = true;
        this.isSocketError = true;
        this.postIntervalTimes = 1;
        this.clickCount.set(0);
        this.curTrumpetCount.set(0);
        this.countDownTime = this.postIntervalTimes * 3;
        this.myPriceBalance = 0.0d;
        this.myScoreBalance = 0.0d;
        this.onLineCount.set(0L);
        this.speakLevel = "1";
        this.myUserInfoEntity = null;
        this.guardItemEntity = null;
        this.anchorItemEntity = null;
        this.isFirstGetMyBalanceLottery = true;
        this.isFirstGetMyBalanceGift = true;
        this.livingStartTime = 0L;
        this.livingEndTime = 0L;
        this.speakTotalCount.set(0L);
        this.chargeType = "0";
        this.isPayLive = false;
        this.isBuyTicket = false;
        this.isPayLiveTipsDialog = false;
        this.showGuideRating = true;
        this.ticketPrice = "0";
        this.isFirstInitPlayManager = false;
        this.isLotteryBoomStatus = false;
        this.isLoginRequest = false;
        this.isEnablePK = false;
        this.uploadDataEnterSource = getString(R$string.fq_hot_list);
        this.isRTCStream = false;
        this.isBanGroup = false;
        this.liveRecommendGameId = "";
    }

    private void onReleaseViewData() {
        YYLinkSendApplyDialog yYLinkSendApplyDialog;
        SPUtils.getInstance().put(ConstantUtils.MUTE_KEY, false);
        if (this.isRTCStream || ((yYLinkSendApplyDialog = this.linkSendApplyDialog) != null && yYLinkSendApplyDialog.isUserLinkApplying())) {
            ((TomatoLivePresenter) this.mPresenter).onSendUserDisconnectLinkRequest(isVoiceRoomType(), this.liveId, this.liveCount, null);
            stopRTC();
        }
        watchRecordReport();
        uploadLeaveLiveEvent();
        if (isLiving()) {
            ((TomatoLivePresenter) this.mPresenter).setEnterOrLeaveLiveRoomMsg("leave");
        }
        SPUtils.getInstance().put(ConstantUtils.NOTICE_GAME_KEY, true);
        this.swipeAnimationController.resetClearScreen();
        showContentView(258, true);
        showLiveLoadingView(4);
        HandlerUtils.getInstance().stopIOThread();
        stopSocket();
        clearAllMapData();
        dismissDialogs();
        GiftBoxView giftBoxView = this.mGiftBoxView;
        if (giftBoxView != null) {
            giftBoxView.release();
        }
        LiveAdBannerBottomView liveAdBannerBottomView = this.mLiveAdBannerBottomView;
        if (liveAdBannerBottomView != null) {
            liveAdBannerBottomView.onReleaseAllView();
        }
        TaskBottomDialog taskBottomDialog = this.mTaskBottomDialog;
        if (taskBottomDialog != null) {
            taskBottomDialog.onDestroy();
            this.mTaskBottomDialog = null;
        }
        LivePusherInfoView livePusherInfoView = this.mLivePusherInfoView;
        if (livePusherInfoView != null) {
            livePusherInfoView.onRelease();
        }
        LiveChatMsgView liveChatMsgView = this.mLiveChatMsgView;
        if (liveChatMsgView != null) {
            liveChatMsgView.onRelease();
        }
        LivePayEnterView livePayEnterView = this.livePayEnterView;
        if (livePayEnterView != null) {
            livePayEnterView.onRelease();
        }
        LotteryDialog lotteryDialog = this.mLotteryDialog;
        if (lotteryDialog != null) {
            lotteryDialog.onRelease();
            this.mLotteryDialog = null;
        }
        onLotteryBoomClosed();
        showLiveLoadingView(4);
        Handler handler = this.mainHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        Handler handler2 = this.workHandler;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
        }
        Disposable disposable = this.cdDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            this.cdDisposable.dispose();
            this.cdDisposable = null;
        }
        GiftBackpackDialog giftBackpackDialog = this.giftBottomDialog;
        if (giftBackpackDialog != null) {
            giftBackpackDialog.release();
            this.giftBottomDialog = null;
        }
        ComponentsWebViewDialog componentsWebViewDialog = this.componentsWebViewDialog;
        if (componentsWebViewDialog != null) {
            componentsWebViewDialog.onRelease();
        }
        HdLotteryDrawingDialog hdLotteryDrawingDialog = this.hdLotteryDrawingDialog;
        if (hdLotteryDrawingDialog != null) {
            hdLotteryDrawingDialog.onReleaseData();
        }
        if (this.isEnablePK) {
            stopLinkMicPk();
        }
        LiveAnimationView liveAnimationView = this.liveAnimationView;
        if (liveAnimationView != null) {
            liveAnimationView.onDestroy();
        }
        if (this.liveEndEvaluationDialog != null) {
            this.liveEndEvaluationDialog = null;
        }
        if (this.qmInteractUserDialog != null) {
            this.qmInteractUserDialog = null;
        }
        clearQMNoticeAnimView();
        payLiveTipsDialogOnRelease();
        YYLinkSeatListView yYLinkSeatListView = this.yyLinkSeatListView;
        if (yYLinkSeatListView != null) {
            yYLinkSeatListView.onReleaseDataView();
            this.yyLinkSeatListView.setVisibility(4);
        }
        YYLikeSeatView yYLikeSeatView = this.yyLikeCountView;
        if (yYLikeSeatView != null) {
            yYLikeSeatView.setVisibility(8);
            this.yyLikeCountView.onRelease();
        }
        ((TomatoLivePresenter) this.mPresenter).clearCompositeDisposable();
        resetAllField();
    }

    private void clearAllMapData() {
        ConcurrentLinkedQueue<ChatEntity> concurrentLinkedQueue = this.receiveMsgQueue;
        if (concurrentLinkedQueue != null) {
            concurrentLinkedQueue.clear();
        }
        ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue2 = this.enterMsgQueue;
        if (concurrentLinkedQueue2 != null) {
            concurrentLinkedQueue2.clear();
        }
        ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue3 = this.guardEnterMsgQueue;
        if (concurrentLinkedQueue3 != null) {
            concurrentLinkedQueue3.clear();
        }
        ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue4 = this.giftNoticeQueue;
        if (concurrentLinkedQueue4 != null) {
            concurrentLinkedQueue4.clear();
        }
        ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue5 = this.sysNoticeQueue;
        if (concurrentLinkedQueue5 != null) {
            concurrentLinkedQueue5.clear();
        }
        ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue6 = this.gameNoticeQueue;
        if (concurrentLinkedQueue6 != null) {
            concurrentLinkedQueue6.clear();
        }
        ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue7 = this.anchorInfoNoticeQueue;
        if (concurrentLinkedQueue7 != null) {
            concurrentLinkedQueue7.clear();
        }
        ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue8 = this.luckNoticeQueue;
        if (concurrentLinkedQueue8 != null) {
            concurrentLinkedQueue8.clear();
        }
        Map<String, GiftIndexEntity> map = this.myGiftIndexMap;
        if (map != null) {
            map.clear();
        }
        Map<String, GiftIndexEntity> map2 = this.myPropIndexMap;
        if (map2 != null) {
            map2.clear();
        }
        Map<String, Map<String, GiftIndexEntity>> map3 = this.receivePropMap;
        if (map3 != null) {
            map3.clear();
        }
        Map<String, Map<String, GiftIndexEntity>> map4 = this.receiveGiftMap;
        if (map4 != null) {
            map4.clear();
        }
        List<String> list = this.pullStreamUrlList;
        if (list != null) {
            list.clear();
        }
        ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue9 = this.privateMsgQueue;
        if (concurrentLinkedQueue9 != null) {
            concurrentLinkedQueue9.clear();
        }
        ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue10 = this.intimateTaskQueue;
        if (concurrentLinkedQueue10 != null) {
            concurrentLinkedQueue10.clear();
        }
    }

    public void onDestroyViewData() {
        onDestroyPlay();
        InputTextMsgForAudienceDialog inputTextMsgForAudienceDialog = this.mInputTextMsgDialog;
        if (inputTextMsgForAudienceDialog != null) {
            inputTextMsgForAudienceDialog.onDestroy();
            this.mInputTextMsgDialog = null;
        }
        LivePusherInfoView livePusherInfoView = this.mLivePusherInfoView;
        if (livePusherInfoView != null) {
            livePusherInfoView.onDestroy();
        }
        LiveLoadingView liveLoadingView = this.mLiveLoadingView;
        if (liveLoadingView != null) {
            liveLoadingView.onDestroy();
        }
        SwipeAnimationController swipeAnimationController = this.swipeAnimationController;
        if (swipeAnimationController != null) {
            swipeAnimationController.onDestroy();
        }
        LiveAdBannerBottomView liveAdBannerBottomView = this.mLiveAdBannerBottomView;
        if (liveAdBannerBottomView != null) {
            liveAdBannerBottomView.onDestroyWebView();
        }
    }

    @Override // com.tomatolive.library.ui.view.dialog.PrivateMsgDialog.SendPrivateMsgListener
    public void sendPrivateMsg(MsgDetailListEntity msgDetailListEntity) {
        WsManager wsManager = this.wsManager;
        if (wsManager != null) {
            wsManager.sendChatMessage(MessageHelper.convertToPrivateChatMsg(msgDetailListEntity));
        }
    }

    @Override // com.tomatolive.library.ui.view.dialog.PrivateMsgDialog.SendPrivateMsgListener
    public void onReConnSocket() {
        WsManager wsManager = this.wsManager;
        if (wsManager != null) {
            wsManager.resetCount();
            this.wsManager.reconnect();
        }
    }

    public void onFragmentPageChangeListener() {
        WsManager wsManager = this.wsManager;
        if (wsManager != null) {
            wsManager.clearAnimQueue();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public class MainHandler extends Handler {
        public MainHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public class UserCardCallback extends SimpleUserCardCallback {
        private boolean isAnchorUserCard;
        private boolean isCtrlTarget;
        private boolean isEmperorNobilityTarget;
        private boolean isShieldTarget;
        private boolean isYearGuardTarget;
        private String targetId;
        private String targetName;
        private int userDialogType;

        public UserCardCallback(String str, boolean z) {
            this.isAnchorUserCard = false;
            this.targetId = str;
            this.isAnchorUserCard = z;
        }

        public UserCardCallback(String str, String str2, int i, boolean z, boolean z2, boolean z3, boolean z4) {
            this.isAnchorUserCard = false;
            this.targetId = str;
            this.targetName = str2;
            this.userDialogType = i;
            this.isCtrlTarget = z;
            this.isShieldTarget = z2;
            this.isYearGuardTarget = z3;
            this.isEmperorNobilityTarget = z4;
        }

        @Override // com.tomatolive.library.ui.interfaces.impl.SimpleUserCardCallback, com.tomatolive.library.ui.interfaces.OnUserCardCallback
        public void onClickAttentionListener(View view) {
            super.onClickAttentionListener(view);
            if (this.isAnchorUserCard) {
                TomatoLiveFragment.this.attentionAnchorAction(view, this.targetId);
            }
        }

        @Override // com.tomatolive.library.ui.interfaces.impl.SimpleUserCardCallback, com.tomatolive.library.ui.interfaces.OnUserCardCallback
        public void onClickManageListener(View view) {
            super.onClickManageListener(view);
            if (this.isAnchorUserCard) {
                TomatoLiveFragment tomatoLiveFragment = TomatoLiveFragment.this;
                tomatoLiveFragment.dismissDialogFragment(tomatoLiveFragment.anchorNobilityAvatarDialog);
                TomatoLiveFragment tomatoLiveFragment2 = TomatoLiveFragment.this;
                tomatoLiveFragment2.dismissDialogFragment(tomatoLiveFragment2.anchorAvatarDialog);
                TomatoLiveFragment.this.playManager.onScreenshot();
                return;
            }
            TomatoLiveFragment.this.userAvatarDialogManager(this.userDialogType, this.isCtrlTarget, this.isShieldTarget, this.isYearGuardTarget, this.isEmperorNobilityTarget, this.targetName, this.targetId);
        }

        @Override // com.tomatolive.library.ui.interfaces.impl.SimpleUserCardCallback, com.tomatolive.library.ui.interfaces.OnUserCardCallback
        public void onClickGuardListener() {
            super.onClickGuardListener();
            if (this.isAnchorUserCard) {
                TomatoLiveFragment tomatoLiveFragment = TomatoLiveFragment.this;
                tomatoLiveFragment.dismissDialogFragment(tomatoLiveFragment.anchorNobilityAvatarDialog);
                TomatoLiveFragment tomatoLiveFragment2 = TomatoLiveFragment.this;
                tomatoLiveFragment2.dismissDialogFragment(tomatoLiveFragment2.anchorAvatarDialog);
                TomatoLiveFragment tomatoLiveFragment3 = TomatoLiveFragment.this;
                tomatoLiveFragment3.showGuardListDialog(tomatoLiveFragment3.guardItemEntity);
            }
        }

        @Override // com.tomatolive.library.ui.interfaces.impl.SimpleUserCardCallback, com.tomatolive.library.ui.interfaces.OnUserCardCallback
        public void onClickNobilityListener(View view) {
            super.onClickNobilityListener(view);
            TomatoLiveFragment.this.toNobilityOpenActivity();
        }

        @Override // com.tomatolive.library.ui.interfaces.impl.SimpleUserCardCallback, com.tomatolive.library.ui.interfaces.OnUserCardCallback
        public void onUserAchieveListener(UserEntity userEntity, String str) {
            super.onUserAchieveListener(userEntity, str);
            TomatoLiveFragment.this.showUserAchieveDialog(userEntity, str);
        }

        @Override // com.tomatolive.library.ui.interfaces.impl.SimpleUserCardCallback, com.tomatolive.library.ui.interfaces.OnUserCardCallback
        public void onGiftWallClickListener(AnchorEntity anchorEntity) {
            super.onGiftWallClickListener(anchorEntity);
            TomatoLiveFragment.this.showGiftWallDialog(anchorEntity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startRTC(String str, String str2, int i, String str3) {
        if (!PermissionUtils.isGranted("android.permission.RECORD_AUDIO")) {
            PermissionDialog.newInstance(PermissionDialog.MIC_TIP).show(getChildFragmentManager());
            return;
        }
        this.isRTCStream = true;
        if (this.playManager != null) {
            showLiveLoadingView(4);
            this.playManager.stopRTMPStream();
        }
        if (this.rtcController == null) {
            this.rtcController = new RTCController(this.mContext);
        }
        this.rtcController.setCallBack(new RTCCallBack() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.72
            @Override // com.tomatolive.library.ui.interfaces.RTCCallBack
            public void onJoinSuccess(String str4) {
                ((TomatoLivePresenter) ((BaseFragment) TomatoLiveFragment.this).mPresenter).onSendVideoUserConnectSuccessRequest(TomatoLiveFragment.this.liveId, TomatoLiveFragment.this.liveCount, str4);
            }

            @Override // com.tomatolive.library.ui.interfaces.RTCCallBack
            public VideoCanvas onRemoteUserJoinSuccess(int i2) {
                if (TomatoLiveFragment.this.isVoiceRoomType()) {
                    return null;
                }
                return TomatoLiveFragment.this.addRemoteVideoRenderView(i2);
            }

            @Override // com.tomatolive.library.ui.interfaces.RTCCallBack
            public void onJoinFailure() {
                if (TomatoLiveFragment.this.isVideoRoomType()) {
                    TomatoLiveFragment.this.disconnectVideoLink(true);
                }
            }

            @Override // com.tomatolive.library.ui.interfaces.RTCCallBack
            public void onUserQuit(int i2) {
                if (!TomatoLiveFragment.this.isVoiceRoomType()) {
                    TomatoLiveFragment.this.isVideoRoomType();
                }
            }

            @Override // com.tomatolive.library.ui.interfaces.RTCCallBack
            public void onUserDropped(int i2) {
                if (!TomatoLiveFragment.this.isVoiceRoomType() && TomatoLiveFragment.this.isVideoRoomType()) {
                    LogManager.t("主播掉线。。。");
                    TomatoLiveFragment.this.disconnectVideoLink(true);
                }
            }

            @Override // com.tomatolive.library.ui.interfaces.RTCCallBack
            public void onRtcInitError() {
                LogManager.t("onRtcInitError。。。");
                TomatoLiveFragment.this.disconnectVideoLink(true);
            }

            @Override // com.tomatolive.library.ui.interfaces.RTCCallBack
            public void onJoinChannelFail(int i2) {
                LogManager.t("onJoinChannelFail ===> errorCode = " + i2);
                TomatoLiveFragment.this.disconnectVideoLink(true);
            }
        });
        this.rtcController.startRtc(str, i, str3, str2, this.liveType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopRTC() {
        if (this.isRTCStream) {
            this.isRTCStream = false;
            RTCController rTCController = this.rtcController;
            if (rTCController != null) {
                rTCController.onRelease();
                this.rootView.removeView(this.remoteRTCView);
            }
            PlayManager playManager = this.playManager;
            if (playManager != null) {
                playManager.startRTMPStream(this.pullStreamUrl);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public VideoCanvas addRemoteVideoRenderView(int i) {
        TextureView textureView = this.remoteRTCView;
        this.remoteRTCView = RtcEngine.CreateTextureView(this.mContext);
        ReSizeUtils.reAudienceSizeViewBig(this.remoteRTCView);
        FrameLayout frameLayout = this.rootView;
        if (frameLayout != null) {
            if (textureView != null) {
                frameLayout.removeView(textureView);
            }
            this.rootView.addView(this.remoteRTCView, 0);
        }
        return new VideoCanvas(this.remoteRTCView, 1, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showLikeSeatView(YYLinkApplyEntity yYLinkApplyEntity) {
        this.voiceRoomLikeCount.set(NumberUtils.string2int(yYLinkApplyEntity.surplusNum) - 1);
        if (this.yyLikeCountView == null) {
            this.yyLikeCountView = new YYLikeSeatView(this.mContext);
            this.yyLikeCountView.setListener(new YYLikeSeatView.OnProgressListener() { // from class: com.tomatolive.library.ui.activity.live.TomatoLiveFragment.73
                @Override // com.tomatolive.library.ui.view.custom.YYLikeSeatView.OnProgressListener
                public void onStart(boolean z, String str) {
                    if (!z) {
                        TomatoLiveFragment.this.voiceRoomLikeCount.decrementAndGet();
                        if (TomatoLiveFragment.this.voiceRoomLikeCount.get() < 0) {
                            TomatoLiveFragment.this.yyLikeCountView.stopClick(true);
                            return;
                        }
                        TomatoLiveFragment.this.yyLikeCountView.setLikeCount(String.valueOf(TomatoLiveFragment.this.voiceRoomLikeCount.get()));
                        ((TomatoLivePresenter) ((BaseFragment) TomatoLiveFragment.this).mPresenter).onSendVoiceRoomLikeAction(TomatoLiveFragment.this.liveId, String.valueOf(TomatoLiveFragment.this.liveCount), str);
                    }
                }

                @Override // com.tomatolive.library.ui.view.custom.YYLikeSeatView.OnProgressListener
                public void onFinish() {
                    TomatoLiveFragment.this.yyLikeCountView.setVisibility(8);
                }
            });
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 81;
            layoutParams.leftMargin = 20;
            layoutParams.rightMargin = 20;
            layoutParams.bottomMargin = 50;
            this.rootView.addView(this.yyLikeCountView, layoutParams);
        }
        this.yyLikeCountView.stopClick(false);
        this.yyLikeCountView.setLikeCount(String.valueOf(this.voiceRoomLikeCount.get()));
        this.yyLikeCountView.setTargetName(yYLinkApplyEntity.userName);
        this.yyLikeCountView.setUserId(yYLinkApplyEntity.userId);
        this.yyLikeCountView.setVisibility(0);
        this.yyLikeCountView.startAnim();
    }

    public boolean isVideoRoomType() {
        return this.liveType == 1;
    }

    public boolean isVoiceRoomType() {
        return this.liveType == 2;
    }
}
