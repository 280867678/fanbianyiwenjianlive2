package com.slzhibo.library.ui.activity.live;

import android.animation.Animator;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Bitmap.CompressFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Handler.Callback;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ImageUtils;
import com.blankj.utilcode.util.NetworkUtils;
import com.blankj.utilcode.util.PermissionUtils;
import com.blankj.utilcode.util.SPUtils;
import com.blankj.utilcode.util.ScreenUtils;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.slzhibo.library.R;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.download.GiftDownLoadManager;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.ActivityListEntity;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.BackpackItemEntity;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.BaseGiftBackpackEntity;
import com.slzhibo.library.model.BaseUserEntity;
import com.slzhibo.library.model.BoomStatusEntity;
import com.slzhibo.library.model.ChatEntity;
import com.slzhibo.library.model.CheckTicketEntity;
import com.slzhibo.library.model.ComponentsEntity;
import com.slzhibo.library.model.GiftBatchItemEntity;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.GiftIndexEntity;
import com.slzhibo.library.model.GiftItemEntity;
import com.slzhibo.library.model.GuardItemEntity;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.LYModelDataEntity.Data;
import com.slzhibo.library.model.LiveEndEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.LiveInitInfoEntity;
import com.slzhibo.library.model.LiveItemEntity;
import com.slzhibo.library.model.LotteryBoomDetailEntity;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.model.MyAccountEntity;
import com.slzhibo.library.model.OnLineUsersEntity;
import com.slzhibo.library.model.PKRecordEntity;
import com.slzhibo.library.model.PropConfigEntity;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.model.SJAnchorCardInfoEntity;
import com.slzhibo.library.model.SocketMessageEvent;
import com.slzhibo.library.model.SocketMessageEvent.ResultData;
import com.slzhibo.library.model.TaskBoxEntity;
import com.slzhibo.library.model.TrumpetStatusEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.model.UserPrivateMessageEntity;
import com.slzhibo.library.model.WSAddressEntity;
import com.slzhibo.library.model.WatermarkConfigEntity;
import com.slzhibo.library.model.YYLinkApplyEntity;
import com.slzhibo.library.model.YYNoticeEntity;
import com.slzhibo.library.model.YYRTCEntity;
import com.slzhibo.library.model.db.ActivityDBEntity;
import com.slzhibo.library.model.db.GiftBoxEntity;
import com.slzhibo.library.model.db.LiveDataEntity;
import com.slzhibo.library.model.db.MsgDetailListEntity;
import com.slzhibo.library.model.db.MsgListEntity;
import com.slzhibo.library.model.db.MsgStatusEntity;
import com.slzhibo.library.model.db.WatchRecordEntity;
import com.slzhibo.library.model.event.AttentionEvent;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.LiveTopAttentionEvent;
import com.slzhibo.library.model.event.LoginEvent;
import com.slzhibo.library.model.event.NobilityOpenEvent;
import com.slzhibo.library.model.event.UpdateBalanceEvent;
import com.slzhibo.library.service.KickDialogService;
import com.slzhibo.library.service.TokenDialogService;
import com.slzhibo.library.ui.adapter.ChatMsgListAdapter.OnItemClickListener;
import com.slzhibo.library.ui.interfaces.OnHJProductCallback;
import com.slzhibo.library.ui.interfaces.OnLYDeviceCallback;
import com.slzhibo.library.ui.interfaces.OnLineChangeCallback;
import com.slzhibo.library.ui.interfaces.OnLiveFloatingWindowCallback;
import com.slzhibo.library.ui.interfaces.OnLiveFloatingWindowCallback.-CC;
import com.slzhibo.library.ui.interfaces.OnPkViewListener;
import com.slzhibo.library.ui.interfaces.OnQMInteractCallback;
import com.slzhibo.library.ui.interfaces.RTCCallBack;
import com.slzhibo.library.ui.interfaces.SJCommonCallback;
import com.slzhibo.library.ui.interfaces.YYLinkCallback;
import com.slzhibo.library.ui.interfaces.impl.SimpleAnimatorListener;
import com.slzhibo.library.ui.interfaces.impl.SimpleLivePusherInfoCallback;
import com.slzhibo.library.ui.interfaces.impl.SimpleOnHJProductCallback;
import com.slzhibo.library.ui.interfaces.impl.SimpleOnLYDeviceCallback;
import com.slzhibo.library.ui.interfaces.impl.SimplePayLiveCallback;
import com.slzhibo.library.ui.interfaces.impl.SimpleQMInteractCallback;
import com.slzhibo.library.ui.interfaces.impl.SimpleSJCommonCallback;
import com.slzhibo.library.ui.interfaces.impl.SimpleSVGACallBack;
import com.slzhibo.library.ui.interfaces.impl.SimpleUserCardCallback;
import com.slzhibo.library.ui.interfaces.impl.SimpleYYLinkCallback;
import com.slzhibo.library.ui.presenter.SLLivePresenter;
import com.slzhibo.library.ui.view.custom.ComponentsView;
import com.slzhibo.library.ui.view.custom.GiftBoxView;
import com.slzhibo.library.ui.view.custom.GiftBoxView.OnSendGiftBoxMsgListener;
import com.slzhibo.library.ui.view.custom.HdLotteryWindowView;
import com.slzhibo.library.ui.view.custom.LYCommandView;
import com.slzhibo.library.ui.view.custom.LYControlWindowView;
import com.slzhibo.library.ui.view.custom.LiveAdBannerBottomView;
import com.slzhibo.library.ui.view.custom.LiveAnimationView;
import com.slzhibo.library.ui.view.custom.LiveAnimationView.OnLeftGiftCallback;
import com.slzhibo.library.ui.view.custom.LiveChatMsgView;
import com.slzhibo.library.ui.view.custom.LiveEndInfoView;
import com.slzhibo.library.ui.view.custom.LiveEndInfoView.LiveEndClickListener;
import com.slzhibo.library.ui.view.custom.LiveLoadingView;
import com.slzhibo.library.ui.view.custom.LiveLoadingView.OnLiveLoadingListener;
import com.slzhibo.library.ui.view.custom.LivePayEnterView;
import com.slzhibo.library.ui.view.custom.LivePusherInfoView;
import com.slzhibo.library.ui.view.custom.LiveVoiceTranslationView;
import com.slzhibo.library.ui.view.custom.PKInfoView;
import com.slzhibo.library.ui.view.custom.TaskBoxView.OnRefreshTaskListener;
import com.slzhibo.library.ui.view.custom.YYLikeSeatView;
import com.slzhibo.library.ui.view.custom.YYLikeSeatView.OnProgressListener;
import com.slzhibo.library.ui.view.custom.YYLinkSeatListView;
import com.slzhibo.library.ui.view.dialog.BottomDialogUtils;
import com.slzhibo.library.ui.view.dialog.CommonRuleTipsDialog;
import com.slzhibo.library.ui.view.dialog.ComponentsDialog;
import com.slzhibo.library.ui.view.dialog.ComponentsDialog.OnGameItemClickListener;
import com.slzhibo.library.ui.view.dialog.ComponentsWebViewDialog;
import com.slzhibo.library.ui.view.dialog.GiftBackpackDialog;
import com.slzhibo.library.ui.view.dialog.GiftBackpackDialog.SendClickListener;
import com.slzhibo.library.ui.view.dialog.GiftBagWebViewDialog;
import com.slzhibo.library.ui.view.dialog.GiftBoxPresenterDialog;
import com.slzhibo.library.ui.view.dialog.GiftWallDialog;
import com.slzhibo.library.ui.view.dialog.GuardListDialog;
import com.slzhibo.library.ui.view.dialog.GuardOpenContentDialog;
import com.slzhibo.library.ui.view.dialog.GuardOpenContentDialog.OnOpenGuardCallbackListener;
import com.slzhibo.library.ui.view.dialog.GuardOpenTipsDialog;
import com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog;
import com.slzhibo.library.ui.view.dialog.HdLotteryDrawingDialog;
import com.slzhibo.library.ui.view.dialog.InputTextMsgForAudienceDialog;
import com.slzhibo.library.ui.view.dialog.InputTextMsgForAudienceDialog.OnTextSendListener;
import com.slzhibo.library.ui.view.dialog.LYControlWindowDialog;
import com.slzhibo.library.ui.view.dialog.LYSendGiftTipsDialog;
import com.slzhibo.library.ui.view.dialog.LineChangeDialog;
import com.slzhibo.library.ui.view.dialog.LiveActionBottomDialog;
import com.slzhibo.library.ui.view.dialog.LiveEndEvaluationDialog;
import com.slzhibo.library.ui.view.dialog.LiveMoreDialog;
import com.slzhibo.library.ui.view.dialog.LiveMoreDialog.OnMenuItemClickListener;
import com.slzhibo.library.ui.view.dialog.LoadingDialog;
import com.slzhibo.library.ui.view.dialog.LotteryDialog;
import com.slzhibo.library.ui.view.dialog.LotteryDialog.OnLotteryDialogCallback;
import com.slzhibo.library.ui.view.dialog.NobilityOpenTipsDialog;
import com.slzhibo.library.ui.view.dialog.PKRankDialog;
import com.slzhibo.library.ui.view.dialog.PayLiveTipsDialog;
import com.slzhibo.library.ui.view.dialog.PrivateMsgDialog;
import com.slzhibo.library.ui.view.dialog.PrivateMsgDialog.SendPrivateMsgListener;
import com.slzhibo.library.ui.view.dialog.QMInteractUserDialog;
import com.slzhibo.library.ui.view.dialog.QMTaskListUserDialog;
import com.slzhibo.library.ui.view.dialog.SJAnchorCardLiveDialog;
import com.slzhibo.library.ui.view.dialog.SJAnchorCardMoreDialog;
import com.slzhibo.library.ui.view.dialog.TaskBottomDialog;
import com.slzhibo.library.ui.view.dialog.UserAchieveDialog;
import com.slzhibo.library.ui.view.dialog.UserGuardAvatarDialog;
import com.slzhibo.library.ui.view.dialog.UserNobilityAvatarDialog;
import com.slzhibo.library.ui.view.dialog.UserNormalAvatarDialog;
import com.slzhibo.library.ui.view.dialog.UserSuperAvatarDialog;
import com.slzhibo.library.ui.view.dialog.WebViewDialog;
import com.slzhibo.library.ui.view.dialog.WeekStarRankingDialog;
import com.slzhibo.library.ui.view.dialog.YYLinkActionMenuDialog;
import com.slzhibo.library.ui.view.dialog.YYLinkAnchorInviteDialog;
import com.slzhibo.library.ui.view.dialog.YYLinkSendApplyDialog;
import com.slzhibo.library.ui.view.dialog.YYNoticeManageDialog;
import com.slzhibo.library.ui.view.dialog.alert.ChatTipDialog;
import com.slzhibo.library.ui.view.dialog.alert.ComposeDialog;
import com.slzhibo.library.ui.view.dialog.alert.ComposeSuccessDialog;
import com.slzhibo.library.ui.view.dialog.alert.WarnDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment;
import com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment.DialogDismissListener;
import com.slzhibo.library.ui.view.dialog.confirm.NetworkPromptDialog;
import com.slzhibo.library.ui.view.dialog.confirm.PermissionDialog;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.dialog.confirm.TransDialog;
import com.slzhibo.library.ui.view.gift.GiftAnimModel;
import com.slzhibo.library.ui.view.gift.GiftFrameLayout.BarrageEndAnimationListener;
import com.slzhibo.library.ui.view.iview.ISLLiveView;
import com.slzhibo.library.ui.view.task.TaskBoxUtils;
import com.slzhibo.library.ui.view.widget.QMNoticeAnimView;
import com.slzhibo.library.ui.view.widget.QMNoticeWindow;
import com.slzhibo.library.ui.view.widget.badgeView.QBadgeView;
import com.slzhibo.library.ui.view.widget.bgabanner.TopBannerUtils.InteractWindowListener;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuFactory;
import com.slzhibo.library.utils.AnimUtils;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.CacheUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DBUtils;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.FileUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.HandlerUtils;
import com.slzhibo.library.utils.LogConstants;
import com.slzhibo.library.utils.LogEventUtils;
import com.slzhibo.library.utils.MD5Utils;
import com.slzhibo.library.utils.NetUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.ReSizeUtils;
import com.slzhibo.library.utils.RxTimerUtils;
import com.slzhibo.library.utils.RxViewUtils;
import com.slzhibo.library.utils.SwipeAnimationController;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.SystemUtils;
import com.slzhibo.library.utils.TranslationUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.live.LiveManagerUtils;
import com.slzhibo.library.utils.live.PlayManager;
import com.slzhibo.library.utils.live.PlayManager.OnPlayListener;
import com.slzhibo.library.utils.live.RTCController;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.rxlifecycle2.android.FragmentEvent;
import com.slzhibo.library.websocket.interfaces.BackgroundSocketCallBack;
import com.slzhibo.library.websocket.interfaces.OnWebSocketStatusListener;
import com.slzhibo.library.websocket.nvwebsocket.ConnectSocketParams;
import com.slzhibo.library.websocket.nvwebsocket.MessageHelper;
import com.slzhibo.library.websocket.nvwebsocket.WsManager;
import com.slzhibo.library.websocket.nvwebsocket.WsStatus;
import com.yanzhenjie.permission.Permission;
import com.zzz.ipfssdk.CodeState;
import io.agora.rtc.RtcEngine;
import io.agora.rtc.video.VideoCanvas;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.greenrobot.eventbus.EventBus;

public class SLLiveFragment extends BaseFragment<SLLivePresenter> implements ISLLiveView, BackgroundSocketCallBack, OnTextSendListener, BarrageEndAnimationListener, OnOpenGuardCallbackListener, SendPrivateMsgListener {
    private static final long DURATION_GET_MESSAGE = 1000;
    private static final String LIVE_ITEM = "LIVE_ITEM";
    private static final int MAX_GET_ITEM_NUM_ONCE = 5;
    private static final int POST_INTERVAL_BASE = 3;
    private final int CONTENT_TYPE_LIVE = 256;
    private final int CONTENT_TYPE_LIVE_END = 257;
    private final int CONTENT_TYPE_LIVE_PAY = 259;
    private final int CONTENT_TYPE_LIVE_RESET = 258;
    private String anchorAppId;
    private UserNormalAvatarDialog anchorAvatarDialog;
    private String anchorId;
    private ConcurrentLinkedQueue<ResultData> anchorInfoNoticeQueue = new ConcurrentLinkedQueue();
    private AnchorEntity anchorItemEntity;
    private UserNobilityAvatarDialog anchorNobilityAvatarDialog;
    private volatile boolean asleep = true;
    private String banPostTimeLeft;
    private Bundle bundleArgs;
    private ComponentsEntity cacheRecommendComponents;
    private AtomicBoolean canShowAnchorInfoNotice = new AtomicBoolean(true);
    private AtomicBoolean canShowEnterMsg = new AtomicBoolean(true);
    private AtomicBoolean canShowGameNotice = new AtomicBoolean(true);
    private AtomicBoolean canShowGiftNotice = new AtomicBoolean(true);
    private AtomicBoolean canShowGuardEnterMsg = new AtomicBoolean(true);
    private AtomicBoolean canShowIntimateNotice = new AtomicBoolean(true);
    private AtomicBoolean canShowLuckNotice = new AtomicBoolean(true);
    private AtomicBoolean canShowPrivateMsg = new AtomicBoolean(true);
    private AtomicBoolean canShowSysNotice = new AtomicBoolean(true);
    private AtomicBoolean carFullAnimFinish = new AtomicBoolean(true);
    private Disposable cdDisposable;
    private String chargeType;
    private String chatContent;
    private AtomicInteger clickCount = new AtomicInteger(0);
    private ComponentsDialog componentsDialog;
    private ComponentsWebViewDialog componentsWebViewDialog;
    private volatile long countDownTime = ((long) (this.postIntervalTimes * 3));
    private ResultData curAnchorInfoNoticeEntity;
    private String curBigAnimSendUserId;
    private String curGameNoticeId;
    private AtomicInteger curTrumpetCount = new AtomicInteger(0);
    private ConcurrentLinkedQueue<ResultData> enterMsgQueue = new ConcurrentLinkedQueue();
    private ConcurrentLinkedQueue<ResultData> gameNoticeQueue = new ConcurrentLinkedQueue();
    private volatile boolean getUserBalanceFail;
    private GiftBackpackDialog giftBottomDialog;
    private View giftButton;
    private String giftNoticeLiveId;
    private ConcurrentLinkedQueue<ResultData> giftNoticeQueue = new ConcurrentLinkedQueue();
    private GiftWallDialog giftWallDialog;
    private ConcurrentLinkedQueue<ResultData> guardEnterMsgQueue = new ConcurrentLinkedQueue();
    private GuardItemEntity guardItemEntity;
    private GuardListDialog guardListDialog;
    private GuardOpenContentDialog guardOpenContentDialog;
    private HdLotteryDrawingDialog hdLotteryDrawingDialog;
    private ConcurrentLinkedQueue<ResultData> intimateTaskQueue = new ConcurrentLinkedQueue();
    private volatile boolean isAllBan;
    private boolean isAutoGiftDialogFromWeekStar = true;
    private volatile boolean isBanGroup = false;
    private volatile boolean isBuyTicket;
    private volatile boolean isConnectingChatService = true;
    private boolean isContinueCombo;
    private volatile boolean isEnableAnchorCard;
    private boolean isEnablePK = false;
    private volatile boolean isFirstGetMyBalanceGift = true;
    private volatile boolean isFirstGetMyBalanceLottery = true;
    private boolean isFirstInitPlayManager;
    private volatile boolean isFirstLoadTask = true;
    private volatile boolean isGetGiftListFail;
    private boolean isGiftListUpdating;
    private boolean isLastVoiceStatusOpen;
    private boolean isLiveEnd = false;
    private volatile boolean isLoginRequest;
    private volatile boolean isLotteryBoomStatus = false;
    private boolean isLotteryDialogFlag = false;
    private volatile boolean isNormalBan;
    private AtomicBoolean isOperationActivityAdDialog;
    private boolean isPausing;
    private volatile boolean isPayLive;
    private volatile boolean isPayLiveTipsDialog;
    private boolean isRTCStream;
    private volatile boolean isSocketClose = true;
    private volatile boolean isSocketError = true;
    private volatile boolean isSocketReConn;
    private boolean isStartGetAnchorInfo;
    private volatile boolean isSuperBan;
    private volatile boolean isTaskSocket = false;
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
    private LineChangeDialog lineChangeDialog;
    private YYLinkActionMenuDialog linkActionMenuDialog;
    private YYLinkAnchorInviteDialog linkAnchorInviteDialog;
    private AtomicInteger linkMicPKType;
    private YYLinkSendApplyDialog linkSendApplyDialog;
    private SureCancelDialog linkUserDisconnectLinkDialog;
    private LiveAnimationView liveAnimationView;
    private String liveCount;
    private LiveEndEvaluationDialog liveEndEvaluationDialog;
    private String liveEnterWay;
    private String liveId;
    private LiveItemEntity liveItemEntity;
    private LiveEntity liveListItemEntity;
    private LiveMoreDialog liveMoreDialog;
    private LivePayEnterView livePayEnterView = null;
    private String liveRecommendGameId;
    private boolean liveStatus = false;
    private int liveType;
    private LiveVoiceTranslationView liveVoiceTranslationView;
    private long livingEndTime = 0;
    private long livingStartTime = 0;
    private LoadingDialog loadingDialog;
    private String luckNoticeLiveId;
    private ConcurrentLinkedQueue<ResultData> luckNoticeQueue = new ConcurrentLinkedQueue();
    private LYCommandView lyCommandView = null;
    private ViewStub lyCommandWindowViewStub;
    private LYControlWindowDialog lyControlWindowDialog;
    private LYControlWindowView lyControlWindowView = null;
    private ViewStub lyControlWindowViewStub;
    private CommonRuleTipsDialog lyPlayDescDialog;
    private LYSendGiftTipsDialog lySendGiftTipsDialog;
    private ImageView mAnchorCoverImg;
    private GiftBoxView mGiftBoxView;
    private InputTextMsgForAudienceDialog mInputTextMsgDialog;
    private LiveAdBannerBottomView mLiveAdBannerBottomView;
    private RelativeLayout mLiveBgView;
    private LiveChatMsgView mLiveChatMsgView;
    private LiveEndInfoView mLiveEndInfoView = null;
    private View mLiveGuideView = null;
    private ViewStub mLiveGuideViewVs;
    private LiveLoadingView mLiveLoadingView;
    private LivePusherInfoView mLivePusherInfoView;
    private LotteryDialog mLotteryDialog;
    private PKInfoView mPKInfoView = null;
    private Disposable mPKTimerDisposable;
    private RelativeLayout mRlControllerView;
    private TaskBottomDialog mTaskBottomDialog;
    private Disposable mThermometerDisposable;
    private WeekStarRankingDialog mWeekStarRankingDialog;
    private Handler mainHandler;
    private Map<String, GiftIndexEntity> myGiftIndexMap = new HashMap(8);
    private int myNobilityType;
    private double myPriceBalance = 0.0d;
    private Map<String, GiftIndexEntity> myPropIndexMap = new HashMap(8);
    private double myScoreBalance = 0.0d;
    private UserEntity myUserInfoEntity;
    private String myWeekStar;
    private SocketMessageEvent myselfEnterMessageEvent;
    private long nobilityPlayPeriod = 6000;
    private int nobilityTypeThresholdForHasPreventBanned = 7;
    private YYNoticeManageDialog noticeManageDialog;
    private SureCancelDialog offlinePrivateMsgDialog;
    private OnFragmentInteractionListener onFragmentInteractionListener;
    private AtomicLong onLineCount = new AtomicLong(0);
    private UserCardCallback onUserCardCallback;
    private PayLiveTipsDialog payLiveTipsDialog;
    private PKRankDialog pkRankDialog;
    private PlayManager playManager;
    private int postIntervalTimes = 1;
    private PrivateMsgDialog privateMsgDialog;
    private ConcurrentLinkedQueue<ResultData> privateMsgQueue = new ConcurrentLinkedQueue();
    private HJProductRecommendDialog productRecommendDialog;
    private String pullStreamUrl;
    private List<String> pullStreamUrlList = new ArrayList(3);
    private Disposable pullTimeOutTimer;
    private QBadgeView qBadgeView;
    private QMInteractUserDialog qmInteractUserDialog;
    private SureCancelDialog qmInviteSureDialog;
    private QMNoticeAnimView qmNoticeAnimView;
    private QMTaskListUserDialog qmTaskListUserDialog;
    private volatile boolean reConnectCountOver;
    private Map<String, Map<String, GiftIndexEntity>> receiveGiftMap = new HashMap(128);
    private ConcurrentLinkedQueue<ChatEntity> receiveMsgQueue = new ConcurrentLinkedQueue();
    private Map<String, Map<String, GiftIndexEntity>> receivePropMap = new HashMap(128);
    private TextureView remoteRTCView;
    private RelativeLayout rlWatermarkShadowBg;
    private FrameLayout rootView;
    private RTCController rtcController;
    private volatile List<String> shieldedList = new ArrayList();
    private volatile boolean showGuideRating;
    private SJAnchorCardLiveDialog sjAnchorCardLiveDialog;
    private SJAnchorCardMoreDialog sjAnchorCardMoreDialog;
    private String socketEncryptionKey;
    private String socketUrl;
    private String speakLevel = "1";
    private AtomicLong speakTotalCount = new AtomicLong(0);
    private boolean startGetGiftListInfo;
    private SwipeAnimationController swipeAnimationController;
    Object synchronizedObj;
    private ConcurrentLinkedQueue<ResultData> sysNoticeQueue = new ConcurrentLinkedQueue();
    private ResultData tempSysNoticeResultData;
    private String ticketPrice;
    private View titleTopView;
    private TransDialog transDialog;
    private long trumpetPlayPeriod = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
    private boolean trumpetStatus;
    private TextView tvInput;
    private TextView tvWatermarkRoom;
    private TextView tvWatermarkTitle;
    private TextView tvWatermarkUrl;
    private String uploadDataEnterSource;
    private UserAchieveDialog userAchieveDialog;
    private UserNormalAvatarDialog userAvatarDialog;
    private UserGuardAvatarDialog userGuardAvatarDialog;
    private UserNobilityAvatarDialog userNobilityAvatarDialog;
    private UserSuperAvatarDialog userSuperAvatarDialog;
    private AtomicInteger voiceRoomLikeCount;
    private ViewStub vsLiveEndInfoView;
    private ViewStub vsLivePayEnterView;
    private ViewStub vsPKInfoView;
    private WebViewDialog webViewDialog;
    private Callback workCallBack;
    private Handler workHandler;
    private WsManager wsManager;
    private YYLikeSeatView yyLikeCountView;
    private YYLinkSeatListView yyLinkSeatListView;

    public interface OnFragmentInteractionListener {
        void setViewPagerScroll(boolean z);

        void updateLiveRoomInfo();
    }

    private class MainHandler extends Handler {
        public MainHandler(Looper looper) {
            super(looper);
        }

        public void handleMessage(Message message) {
            super.handleMessage(message);
        }
    }

    private class UserCardCallback extends SimpleUserCardCallback {
        private boolean isAnchorUserCard = null;
        private boolean isCtrlTarget;
        private boolean isEmperorNobilityTarget;
        private boolean isShieldTarget;
        private boolean isYearGuardTarget;
        private String targetId;
        private String targetName;
        private int userDialogType;

        public UserCardCallback(String str, boolean z) {
            this.targetId = str;
            this.isAnchorUserCard = z;
        }

        public UserCardCallback(String str, String str2, int i, boolean z, boolean z2, boolean z3, boolean z4) {
            this.targetId = str;
            this.targetName = str2;
            this.userDialogType = i;
            this.isCtrlTarget = z;
            this.isShieldTarget = z2;
            this.isYearGuardTarget = z3;
            this.isEmperorNobilityTarget = z4;
        }

        public void onClickAttentionListener(View view) {
            super.onClickAttentionListener(view);
            if (this.isAnchorUserCard) {
                SLLiveFragment.this.attentionAnchorAction(view, this.targetId);
            }
        }

        public void onClickManageListener(View view) {
            super.onClickManageListener(view);
            if (this.isAnchorUserCard != null) {
                view = SLLiveFragment.this;
                view.dismissDialogFragment(view.anchorNobilityAvatarDialog);
                view = SLLiveFragment.this;
                view.dismissDialogFragment(view.anchorAvatarDialog);
                SLLiveFragment.this.playManager.onScreenshot();
                return;
            }
            SLLiveFragment.this.userAvatarDialogManager(this.userDialogType, this.isCtrlTarget, this.isShieldTarget, this.isYearGuardTarget, this.isEmperorNobilityTarget, this.targetName, this.targetId);
        }

        public void onClickGuardListener() {
            super.onClickGuardListener();
            if (this.isAnchorUserCard) {
                SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                sLLiveFragment.dismissDialogFragment(sLLiveFragment.anchorNobilityAvatarDialog);
                sLLiveFragment = SLLiveFragment.this;
                sLLiveFragment.dismissDialogFragment(sLLiveFragment.anchorAvatarDialog);
                sLLiveFragment = SLLiveFragment.this;
                sLLiveFragment.showGuardListDialog(sLLiveFragment.guardItemEntity);
            }
        }

        public void onClickNobilityListener(View view) {
            super.onClickNobilityListener(view);
            SLLiveFragment.this.toNobilityOpenActivity();
        }

        public void onUserAchieveListener(UserEntity userEntity, String str) {
            super.onUserAchieveListener(userEntity, str);
            SLLiveFragment.this.showUserAchieveDialog(userEntity, str);
        }

        public void onGiftWallClickListener(AnchorEntity anchorEntity) {
            super.onGiftWallClickListener(anchorEntity);
            SLLiveFragment.this.showGiftWallDialog(anchorEntity);
        }
    }

    private void initControlView(android.view.View r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.slzhibo.library.ui.activity.live.SLLiveFragment.initControlView(android.view.View):void
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
	at jadx.core.dex.nodes.MethodNode.initTryCatches(MethodNode.java:305)
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:105)
	... 7 more
*/
        /*
        r0 = this;
        r0 = 0;
        r1 = r5.mActivity;
        r1 = com.slzhibo.library.utils.immersionbar.ImmersionBar.with(r1);
        r5.mImmersionBar = r1;
        r1 = r5.mImmersionBar;
        r1 = r1.transparentStatusBar();
        r2 = com.slzhibo.library.R.id.title_top_view;
        r2 = r6.findViewById(r2);
        r1 = r1.statusBarView(r2);
        r1 = r1.statusBarDarkFont(r0);
        r1.init();
        goto L_0x0022;
        r1 = com.slzhibo.library.R.id.rl_play_root;
        r1 = r6.findViewById(r1);
        r1 = (android.widget.FrameLayout) r1;
        r5.rootView = r1;
        r1 = com.slzhibo.library.R.id.rl_live_bg;
        r1 = r6.findViewById(r1);
        r1 = (android.widget.RelativeLayout) r1;
        r5.mLiveBgView = r1;
        r1 = com.slzhibo.library.R.id.iv_private_message;
        r1 = r6.findViewById(r1);
        r1 = (android.widget.ImageView) r1;
        r5.ivMore = r1;
        r1 = com.slzhibo.library.R.id.iv_input;
        r1 = r6.findViewById(r1);
        r1 = (android.widget.TextView) r1;
        r5.tvInput = r1;
        r1 = com.slzhibo.library.R.id.ll_pusher_info;
        r1 = r6.findViewById(r1);
        r1 = (com.slzhibo.library.ui.view.custom.LivePusherInfoView) r1;
        r5.mLivePusherInfoView = r1;
        r1 = com.slzhibo.library.R.id.rl_control_layout;
        r1 = r6.findViewById(r1);
        r1 = (android.widget.RelativeLayout) r1;
        r5.mRlControllerView = r1;
        r1 = com.slzhibo.library.R.id.iv_anchor_cover;
        r1 = r6.findViewById(r1);
        r1 = (android.widget.ImageView) r1;
        r5.mAnchorCoverImg = r1;
        r1 = com.slzhibo.library.R.id.live_loading_view;
        r1 = r6.findViewById(r1);
        r1 = (com.slzhibo.library.ui.view.custom.LiveLoadingView) r1;
        r5.mLiveLoadingView = r1;
        r1 = com.slzhibo.library.R.id.live_end_view;
        r1 = r6.findViewById(r1);
        r1 = (android.view.ViewStub) r1;
        r5.vsLiveEndInfoView = r1;
        r1 = com.slzhibo.library.R.id.live_anim_view;
        r1 = r6.findViewById(r1);
        r1 = (com.slzhibo.library.ui.view.custom.LiveAnimationView) r1;
        r5.liveAnimationView = r1;
        r1 = com.slzhibo.library.R.id.live_chat_msg_view;
        r1 = r6.findViewById(r1);
        r1 = (com.slzhibo.library.ui.view.custom.LiveChatMsgView) r1;
        r5.mLiveChatMsgView = r1;
        r1 = com.slzhibo.library.R.id.iv_gift;
        r1 = r6.findViewById(r1);
        r5.giftButton = r1;
        r1 = com.slzhibo.library.R.id.iv_closed;
        r1 = r6.findViewById(r1);
        r1 = (android.widget.ImageView) r1;
        r5.ivClosed = r1;
        r1 = com.slzhibo.library.R.id.live_guide_view;
        r1 = r6.findViewById(r1);
        r1 = (android.view.ViewStub) r1;
        r5.mLiveGuideViewVs = r1;
        r1 = com.slzhibo.library.R.id.iv_components;
        r1 = r6.findViewById(r1);
        r1 = (com.slzhibo.library.ui.view.custom.ComponentsView) r1;
        r5.ivComponentsView = r1;
        r1 = com.slzhibo.library.R.id.live_bottom_banner_view;
        r1 = r6.findViewById(r1);
        r1 = (com.slzhibo.library.ui.view.custom.LiveAdBannerBottomView) r1;
        r5.mLiveAdBannerBottomView = r1;
        r1 = com.slzhibo.library.R.id.iv_recommend_components;
        r1 = r6.findViewById(r1);
        r1 = (com.slzhibo.library.ui.view.custom.ComponentsView) r1;
        r5.ivRecommendComponents = r1;
        r1 = r5.mLivePusherInfoView;
        r2 = com.slzhibo.library.R.id.gift_box_view;
        r1 = r1.findViewById(r2);
        r1 = (com.slzhibo.library.ui.view.custom.GiftBoxView) r1;
        r5.mGiftBoxView = r1;
        r1 = com.slzhibo.library.R.id.pay_enter_view;
        r1 = r6.findViewById(r1);
        r1 = (android.view.ViewStub) r1;
        r5.vsLivePayEnterView = r1;
        r1 = com.slzhibo.library.R.id.fq_pk_info_view;
        r1 = r6.findViewById(r1);
        r1 = (android.view.ViewStub) r1;
        r5.vsPKInfoView = r1;
        r1 = com.slzhibo.library.R.id.title_top_view;
        r1 = r6.findViewById(r1);
        r5.titleTopView = r1;
        r1 = com.slzhibo.library.R.id.rl_watermark_shadow_bg;
        r1 = r6.findViewById(r1);
        r1 = (android.widget.RelativeLayout) r1;
        r5.rlWatermarkShadowBg = r1;
        r1 = com.slzhibo.library.R.id.tv_watermark_title;
        r1 = r6.findViewById(r1);
        r1 = (android.widget.TextView) r1;
        r5.tvWatermarkTitle = r1;
        r1 = com.slzhibo.library.R.id.tv_watermark_room;
        r1 = r6.findViewById(r1);
        r1 = (android.widget.TextView) r1;
        r5.tvWatermarkRoom = r1;
        r1 = com.slzhibo.library.R.id.tv_watermark_url;
        r1 = r6.findViewById(r1);
        r1 = (android.widget.TextView) r1;
        r5.tvWatermarkUrl = r1;
        r1 = com.slzhibo.library.R.id.iv_watermark_logo;
        r1 = r6.findViewById(r1);
        r1 = (android.widget.ImageView) r1;
        r5.ivWatermarkLogo = r1;
        r1 = com.slzhibo.library.R.id.iv_yy_link;
        r1 = r6.findViewById(r1);
        r1 = (android.widget.ImageView) r1;
        r5.ivYYLink = r1;
        r1 = com.slzhibo.library.R.id.iv_link_cover;
        r1 = r6.findViewById(r1);
        r1 = (android.widget.ImageView) r1;
        r5.ivYYLinkBgCover = r1;
        r1 = r5.mLivePusherInfoView;
        r2 = com.slzhibo.library.R.id.seat_list_view;
        r1 = r1.findViewById(r2);
        r1 = (com.slzhibo.library.ui.view.custom.YYLinkSeatListView) r1;
        r5.yyLinkSeatListView = r1;
        r1 = com.slzhibo.library.R.id.vs_ly_control_view;
        r1 = r6.findViewById(r1);
        r1 = (android.view.ViewStub) r1;
        r5.lyControlWindowViewStub = r1;
        r1 = com.slzhibo.library.R.id.vs_ly_command_view;
        r1 = r6.findViewById(r1);
        r1 = (android.view.ViewStub) r1;
        r5.lyCommandWindowViewStub = r1;
        r1 = com.slzhibo.library.R.id.live_voice_translation;
        r6 = r6.findViewById(r1);
        r6 = (com.slzhibo.library.ui.view.custom.LiveVoiceTranslationView) r6;
        r5.liveVoiceTranslationView = r6;
        r6 = new com.slzhibo.library.utils.SwipeAnimationController;
        r1 = r5.mContext;
        r2 = r5.mRlControllerView;
        r6.<init>(r1, r2);
        r5.swipeAnimationController = r6;
        r6 = new com.slzhibo.library.ui.view.dialog.LoadingDialog;
        r1 = r5.mContext;
        r6.<init>(r1);
        r5.loadingDialog = r6;
        r6 = r5.ivComponentsView;
        r1 = com.slzhibo.library.utils.AppUtils.isEnableComponents();
        if (r1 == 0) goto L_0x017f;
        goto L_0x0181;
        r0 = 8;
        r6.setVisibility(r0);
        r6 = r5.ivComponentsView;
        r0 = com.slzhibo.library.R.drawable.fq_ic_live_game;
        r6.initCoverDrawableRes(r0);
        r6 = com.slzhibo.library.utils.AppUtils.isEnablePrivateMsg();
        if (r6 != 0) goto L_0x0197;
        r6 = com.slzhibo.library.utils.AppUtils.isEnableQMInteract();
        if (r6 == 0) goto L_0x01d1;
        r6 = new com.slzhibo.library.ui.view.widget.badgeView.QBadgeView;
        r0 = r5.mContext;
        r6.<init>(r0);
        r5.qBadgeView = r6;
        r6 = r5.qBadgeView;
        r0 = r5.ivMore;
        r6 = r6.bindTarget(r0);
        r0 = -1;
        r6 = r6.setBadgeTextColor(r0);
        r1 = 1065353216; // 0x3f800000 float:1.0 double:5.263544247E-315;
        r2 = 1;
        r6 = r6.setBadgePadding(r1, r2);
        r6 = r6.isNoNumber(r2);
        r3 = 8388661; // 0x800035 float:1.1755018E-38 double:4.144549E-317;
        r6 = r6.setBadgeGravity(r3);
        r3 = r5.mContext;
        r4 = com.slzhibo.library.R.color.fq_colorRed;
        r3 = androidx.core.content.ContextCompat.getColor(r3, r4);
        r6 = r6.setBadgeBackgroundColor(r3);
        r6.stroke(r0, r1, r2);
        r5.updateMoreRedDot();
        r6 = new com.slzhibo.library.ui.view.dialog.InputTextMsgForAudienceDialog;
        r0 = r5.mActivity;
        r6.<init>(r0, r5);
        r5.mInputTextMsgDialog = r6;
        r6 = new com.slzhibo.library.ui.activity.live.-$$Lambda$SLLiveFragment$H60N9vm4bG339vCWBouXzmoaFhE;
        r6.<init>(r5);
        r6 = com.slzhibo.library.ui.view.dialog.confirm.TransDialog.newInstance(r6);
        r5.transDialog = r6;
        r6 = new com.slzhibo.library.ui.view.dialog.ComponentsWebViewDialog;
        r0 = r5.mContext;
        r1 = new com.slzhibo.library.ui.activity.live.SLLiveFragment$2;
        r1.<init>();
        r6.<init>(r0, r1);
        r5.componentsWebViewDialog = r6;
        r6 = new com.slzhibo.library.ui.view.dialog.HdLotteryDrawingDialog;
        r0 = r5.mContext;
        r1 = com.slzhibo.library.R.style.fq_GeneralDialogStyle;
        r2 = new com.slzhibo.library.ui.activity.live.SLLiveFragment$3;
        r2.<init>();
        r6.<init>(r0, r1, r2);
        r5.hdLotteryDrawingDialog = r6;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.activity.live.SLLiveFragment.initControlView(android.view.View):void");
    }

    public void OnOpenGuardFail() {
    }

    public void onLiveAdListFail(String str) {
    }

    public void onPKLiveRoomFail() {
    }

    public void onPersonalGuardInfoFail() {
    }

    public void onQMInteractShowTaskFail() {
    }

    public void onResultError(int i) {
    }

    public void onStartAnimation(GiftAnimModel giftAnimModel) {
    }

    public void onTaskChangeFail(TaskBoxEntity taskBoxEntity) {
    }

    public void onTaskTakeFail() {
    }

    public void onTrumpetStatusFail() {
    }

    public void onUserCardInfoFail(int i, String str) {
    }

    public SLLiveFragment() {
        String str = "0";
        this.chargeType = str;
        this.ticketPrice = str;
        this.liveEnterWay = "2";
        this.isPayLive = false;
        this.isBuyTicket = false;
        this.isPayLiveTipsDialog = false;
        this.showGuideRating = true;
        this.isLoginRequest = false;
        this.isEnableAnchorCard = false;
        this.giftNoticeLiveId = "";
        this.linkMicPKType = new AtomicInteger(288);
        this.isFirstInitPlayManager = false;
        this.liveType = 1;
        this.voiceRoomLikeCount = new AtomicInteger(0);
        this.isOperationActivityAdDialog = new AtomicBoolean(false);
        this.curGameNoticeId = null;
        this.workCallBack = new -$$Lambda$SLLiveFragment$QMhHaJqn53LIiZBaMqZaNCV5cdA();
        this.synchronizedObj = new Object();
    }

    public static SLLiveFragment newInstance(LiveEntity liveEntity, String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(LIVE_ITEM, liveEntity);
        bundle.putString(ConstantUtils.RESULT_FLAG, str);
        bundle.putString(ConstantUtils.RESULT_ENTER_SOURCE, str2);
        liveEntity = new SLLiveFragment();
        liveEntity.setArguments(bundle);
        return liveEntity;
    }

    public void onAttachToContext(Context context) {
        super.onAttachToContext(context);
        if (context instanceof OnFragmentInteractionListener) {
            this.onFragmentInteractionListener = (OnFragmentInteractionListener) context;
        }
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.liveListItemEntity = (LiveEntity) getArguments().getParcelable(LIVE_ITEM);
        this.liveEnterWay = bundle.getString(ConstantUtils.RESULT_FLAG, "2");
        this.uploadDataEnterSource = bundle.getString(ConstantUtils.RESULT_ENTER_SOURCE, getString(R.string.fq_hot_list));
    }

    protected SLLivePresenter createPresenter() {
        return new SLLivePresenter(this.mContext, this);
    }

    public int getLayoutId() {
        return R.layout.fq_fragment_sl_live;
    }

    public void initView(View view, @Nullable Bundle bundle) {
        this.workHandler = HandlerUtils.getInstance().startIOThread(SLLiveFragment.class.getName(), this.workCallBack);
        this.mainHandler = new MainHandler(Looper.getMainLooper());
        this.playManager = new PlayManager(this.mContext);
        this.shieldedList = DBUtils.getShieldList();
        ((SLLivePresenter) this.mPresenter).initLocalComponentsCache();
        CacheUtils.updateCacheVersion();
        SPUtils.getInstance().put(ConstantUtils.MUTE_KEY, false);
        initControlView(view);
        initGiftDownloadData();
        if (this.liveListItemEntity != null) {
            this.isFirstInitPlayManager = true;
            initSendLiveInitInfoRequest();
            return;
        }
        showToast(R.string.fq_yh_enter_live_fail_tips);
    }

    public void resetLiveRoom(LiveEntity liveEntity, String str) {
        this.uploadDataEnterSource = getString(R.string.fq_hot_list);
        releasePlay();
        onReleaseViewData();
        initGiftDownloadData();
        this.workHandler = HandlerUtils.getInstance().startIOThread(SLLiveFragment.class.getName(), this.workCallBack);
        this.mainHandler = new MainHandler(Looper.getMainLooper());
        this.liveEnterWay = str;
        this.liveListItemEntity = liveEntity;
        if (this.liveListItemEntity != null) {
            this.isFirstInitPlayManager = null;
            initSendLiveInitInfoRequest();
        } else {
            showToast(R.string.fq_yh_enter_live_fail_tips);
        }
        initListener(this.mFragmentRootView);
    }

    private void initSendLiveInitInfoRequest() {
        SPUtils.getInstance().put(ConstantUtils.IS_CLOSE_QM_WINDOW, false);
        BaseUserEntity baseUserEntity = this.liveListItemEntity;
        this.liveId = baseUserEntity.liveId;
        this.liveCount = baseUserEntity.liveCount;
        this.liveStatus = baseUserEntity.isOnLiving();
        this.anchorItemEntity = getAnchorEntityInfo(this.liveListItemEntity);
        setAnchorCoverImg();
        if (this.isFirstInitPlayManager) {
            if (isPayLiveTicket()) {
                this.pullStreamUrl = null;
            } else {
                AnchorEntity anchorEntity = this.liveListItemEntity;
                updatePullStreamUrlByEntity(anchorEntity.pullStreamUrl, anchorEntity.pullStreamUrlH265);
            }
            this.playManager.initRoomPlayManager(this.rootView, this.pullStreamUrl);
        }
        if (TextUtils.equals("2", this.liveEnterWay)) {
            ((SLLivePresenter) this.mPresenter).onUserCheckTicket(this.liveId, true);
        } else if (this.liveListItemEntity.isTimePayLive()) {
            showToast(R.string.fq_pay_time_live_toast);
            onFinishActivity();
        } else if (this.liveListItemEntity.isRelationBoolean()) {
            ((SLLivePresenter) this.mPresenter).onUserCheckTicket(this.liveId, false);
        } else if (!isPayLiveNeedBuyTicket()) {
            if (isPayLiveTicket()) {
                this.isPayLive = isPayLiveTicket();
                this.isBuyTicket = false;
                this.chargeType = this.liveListItemEntity.chargeType;
            }
            sendLiveInitInfoRequest();
        } else if (DBUtils.isPayLiveValidState(this.liveId, this.liveCount)) {
            sendLiveInitInfoRequest(false, true, false);
        } else {
            ((SLLivePresenter) this.mPresenter).onUserCheckTicket(this.liveId, false);
        }
    }

    private void sendLiveInitInfoRequest() {
        sendLiveInitInfoRequest(false, this.isPayLive, this.isBuyTicket);
    }

    private void sendLiveInitInfoRequest(boolean z, boolean z2, boolean z3) {
        this.isPayLive = z2;
        this.isBuyTicket = z3;
        ((SLLivePresenter) this.mPresenter).getLiveInitInfo(this.liveId, this.liveEnterWay, z, z2, z3, this.isLoginRequest);
    }

    public void onLiveInitInfoSuccess(String str, String str2, LiveInitInfoEntity liveInitInfoEntity, boolean z, boolean z2) {
        BaseFragment baseFragment = this;
        String str3 = str;
        LiveInitInfoEntity liveInitInfoEntity2 = liveInitInfoEntity;
        if (liveInitInfoEntity2 != null) {
            if (TextUtils.equals(baseFragment.liveId, str3)) {
                baseFragment.socketEncryptionKey = liveInitInfoEntity2.k;
                baseFragment.liveItemEntity = liveInitInfoEntity2.liveDto;
                baseFragment.myUserInfoEntity = liveInitInfoEntity2.myUserDto;
                baseFragment.myUserInfoEntity.setUserId(UserInfoManager.getInstance().getUserId());
                CharSequence charSequence = "2";
                if (TextUtils.equals(str2, charSequence)) {
                    BaseUserEntity baseUserEntity = liveInitInfoEntity2.anchorDto;
                    BaseUserEntity baseUserEntity2 = baseFragment.anchorItemEntity;
                    baseUserEntity2.userId = baseUserEntity.userId;
                    baseUserEntity2.appId = baseUserEntity.appId;
                    baseUserEntity2.openId = baseUserEntity.openId;
                    baseUserEntity2.tag = baseUserEntity.tag;
                    baseUserEntity2.avatar = baseUserEntity.avatar;
                    baseUserEntity2.sex = baseUserEntity.sex;
                    baseUserEntity2.nickname = baseUserEntity.nickname;
                    baseUserEntity2.expGrade = baseUserEntity.expGrade;
                    baseFragment.anchorId = baseUserEntity2.userId;
                    baseFragment.anchorAppId = baseUserEntity2.appId;
                }
                baseFragment.liveStatus = liveInitInfoEntity.isLiving();
                LiveItemEntity liveItemEntity = baseFragment.liveItemEntity;
                baseFragment.liveCount = liveItemEntity.liveCount;
                AnchorEntity anchorEntity = baseFragment.anchorItemEntity;
                anchorEntity.liveCount = baseFragment.liveCount;
                anchorEntity.topic = liveItemEntity.topic;
                baseFragment.ticketPrice = liveItemEntity.ticketPrice;
                baseFragment.liveType = NumberUtils.string2int(liveItemEntity.liveType);
                liveItemEntity = baseFragment.liveItemEntity;
                baseFragment.liveRecommendGameId = liveItemEntity.gameId;
                baseFragment.speakLevel = liveItemEntity.speakLevel;
                baseFragment.isBanGroup = UserInfoManager.getInstance().isInBanGroup();
                if (TextUtils.equals(baseFragment.myUserInfoEntity.getUserId(), baseFragment.anchorItemEntity.userId)) {
                    baseFragment.myUserInfoEntity.setRole("1");
                }
                baseFragment.isAllBan = baseFragment.liveItemEntity.isBanAll();
                baseFragment.isSuperBan = baseFragment.myUserInfoEntity.isSuperBanPost();
                initBan();
                baseFragment.nobilityTypeThresholdForHasPreventBanned = AppUtils.getNobilityTypeThresholdForHasPreventBanned();
                baseFragment.guardItemEntity = formatAnchorGuardInfo(liveInitInfoEntity2.guardDto);
                baseFragment.myselfEnterMessageEvent = liveInitInfoEntity.formatMyselfEnterMessageEvent();
                int string2int = NumberUtils.string2int(baseFragment.liveItemEntity.postIntervalTimes);
                if (string2int >= 0) {
                    baseFragment.postIntervalTimes = string2int;
                }
                startHideTitleTimer(baseFragment.liveItemEntity.topic);
                baseFragment.onLineCount.set(NumberUtils.string2long(baseFragment.liveItemEntity.onlineUserCount));
                InputTextMsgForAudienceDialog inputTextMsgForAudienceDialog = baseFragment.mInputTextMsgDialog;
                if (inputTextMsgForAudienceDialog != null) {
                    inputTextMsgForAudienceDialog.setMyGuardType(NumberUtils.string2int(baseFragment.guardItemEntity.userGuardType));
                    baseFragment.mInputTextMsgDialog.setSpeakWordLimit(AppUtils.getGradeSet10CharacterLimit());
                    baseFragment.mInputTextMsgDialog.setMyRole(baseFragment.myUserInfoEntity.getRole());
                    baseFragment.mInputTextMsgDialog.setMyUserGrade(baseFragment.myUserInfoEntity.getExpGrade());
                }
                if (AppUtils.isNobilityUser()) {
                    ((SLLivePresenter) baseFragment.mPresenter).getTrumpetStatus();
                }
                CharSequence charSequence2;
                if (baseFragment.liveItemEntity.isEnableHdLottery()) {
                    liveItemEntity = baseFragment.liveItemEntity;
                    charSequence2 = charSequence;
                    loadHdLotteryDrawInfo(liveItemEntity.liveDrawRecordId, liveItemEntity.prizeName, liveItemEntity.prizeNum, liveItemEntity.liveDrawScope, liveItemEntity.giftMarkId, liveItemEntity.joinNum, liveItemEntity.giftName, liveItemEntity.giftPrice, liveItemEntity.giftImg, NumberUtils.string2long(liveItemEntity.liveDrawTimeRemain), baseFragment.liveItemEntity.drawStatus);
                } else {
                    charSequence2 = charSequence;
                }
                liveItemEntity = baseFragment.liveItemEntity;
                updatePullStreamUrlByEntity(liveItemEntity.pullStreamUrl, liveItemEntity.pullStreamUrlH265);
                if (!baseFragment.isFirstInitPlayManager || TextUtils.equals(r15, baseFragment.liveEnterWay) || z2 || z) {
                    switchStream();
                }
                showContentView(256, true);
                if (isPayLiveNeedBuyTicket() && !DBUtils.isPayLiveValidState(str3, baseFragment.liveCount)) {
                    long string2long = NumberUtils.string2long(baseFragment.liveItemEntity.anchorContribution, -1);
                    if (string2long != -1) {
                        string2long += new Double(AppUtils.getFormatVirtualGold(baseFragment.ticketPrice)).longValue();
                        baseFragment.liveItemEntity.anchorContribution = String.valueOf(string2long);
                    }
                }
                baseFragment.mLivePusherInfoView.initData(baseFragment.liveItemEntity, baseFragment.anchorItemEntity, baseFragment.guardItemEntity);
                if (z && isLiving()) {
                    showPayLiveTips();
                    payLiveTipsDialogOnRelease();
                    LivePayEnterView livePayEnterView = baseFragment.livePayEnterView;
                    if (livePayEnterView != null) {
                        livePayEnterView.onRelease();
                    }
                    if (baseFragment.isBuyTicket) {
                        DBUtils.savePayLiveInfo(str3, baseFragment.liveCount, String.valueOf(System.currentTimeMillis()));
                    }
                    showToast(R.string.fq_pay_live_ticket_verification_toast);
                }
                if (z2) {
                    stopSocket();
                    String str4 = str;
                    baseFragment.socketUrl = AppUtils.formatLiveSocketUrl(baseFragment.liveItemEntity.wsAddress, str4, baseFragment.liveCount, baseFragment.myUserInfoEntity.getUserId(), "2", baseFragment.socketEncryptionKey);
                    initSocket();
                    return;
                } else if (!baseFragment.isSocketReConn) {
                    initRoomInfo(liveInitInfoEntity);
                    return;
                } else {
                    return;
                }
            }
        }
        showToast(R.string.fq_room_info_fail);
        onFinishActivity();
    }

    public void onLiveInitInfoFail(int i, String str) {
        if (!AppUtils.isTokenInvalidErrorCode(i)) {
            if (AppUtils.isNoEnterLivePermissionErrorCode(i)) {
                onNoEnterLivePermission(str);
                return;
            }
            if (!(i == ConstantUtils.TICKET_ROOM_CLOSE_ERROR_CODE || i == ConstantUtils.SEND_USER_NOT_EXIST_ERROR_CODE || i == ConstantUtils.CROSS_CHANNEL_CONSUME_ERROR_CODE || i == ConstantUtils.LIMIT_ANCHOR_CONSUME_OWN_LIVE_ERROR_CODE || i == ConstantUtils.VERSION_LOW_ERROR_CODE_2)) {
                if (i != ConstantUtils.BUY_TICKET_FAIL_ERROR_CODE) {
                    if (AppUtils.isKickOutErrorCode(i) != null) {
                        startKickDialogService();
                        onFinishActivity();
                        return;
                    } else if (i == ConstantUtils.BALANCE_NOT_ENOUGH_ERROR_CODE) {
                        if (isPayLiveNeedBuyTicket() != 0) {
                            i = this.livePayEnterView;
                            if (i != 0) {
                                i.onReset();
                            }
                        }
                        AppUtils.onRechargeListener(this.mContext);
                        return;
                    } else if (i == ConstantUtils.LIVE_CHARGE_CHANGE_ERROR_CODE) {
                        this.liveCount = "";
                        ((SLLivePresenter) this.mPresenter).onUserCheckTicket(this.liveId, true);
                        return;
                    } else {
                        this.isLiveEnd = true;
                        showContentView(258, true);
                        stopPlay();
                        showToast(R.string.fq_live_room_loading_fail_tips);
                        showRoomInfoReload();
                        return;
                    }
                }
            }
            onFinishActivity();
        }
    }

    public void onUserCheckTicketSuccess(CheckTicketEntity checkTicketEntity) {
        if (checkTicketEntity != null) {
            if (this.liveListItemEntity != null) {
                this.chargeType = checkTicketEntity.chargeType;
                this.ticketPrice = checkTicketEntity.getPayLivePrice();
                BaseUserEntity baseUserEntity = this.liveListItemEntity;
                baseUserEntity.chargeType = this.chargeType;
                baseUserEntity.ticketPrice = this.ticketPrice;
                baseUserEntity.isPrivateAnchor = checkTicketEntity.isPrivateAnchor;
                baseUserEntity.privateAnchorPrice = checkTicketEntity.privateAnchorPrice;
                baseUserEntity.appId = checkTicketEntity.anchorAppId;
                baseUserEntity.liveStatus = checkTicketEntity.liveStatus;
                baseUserEntity.avatar = checkTicketEntity.avatar;
                baseUserEntity.liveCoverUrl = checkTicketEntity.getLiveCoverUrl();
                AnchorEntity anchorEntity = this.anchorItemEntity;
                if (anchorEntity != null) {
                    anchorEntity.liveCoverUrl = this.liveListItemEntity.liveCoverUrl;
                }
                if (TextUtils.equals("2", this.liveEnterWay)) {
                    setAnchorCoverImg();
                }
                if (!checkTicketEntity.isNeedBuyTicket()) {
                    if (isPayLiveTicket() != null) {
                        this.isPayLive = isPayLiveTicket();
                        this.isBuyTicket = false;
                        this.chargeType = this.liveListItemEntity.chargeType;
                    }
                    sendLiveInitInfoRequest();
                    return;
                } else if (this.liveListItemEntity.isTimePayLive()) {
                    showToast(R.string.fq_pay_time_live_toast);
                    onFinishActivity();
                    return;
                } else if (DBUtils.isPayLiveValidState(this.liveId, this.liveCount)) {
                    sendLiveInitInfoRequest(false, true, false);
                    return;
                } else {
                    if (this.isLoginRequest) {
                        RelativeLayout relativeLayout = this.livePayEnterView;
                        if (relativeLayout != null && relativeLayout.getVisibility() == 0) {
                            this.livePayEnterView.onResume();
                            return;
                        }
                    }
                    showLivePayEnterView(this.chargeType, this.ticketPrice, checkTicketEntity.startTotalTime, checkTicketEntity.historyLiveEvaluation, checkTicketEntity.payLiveCount, checkTicketEntity.predictTicketEnd);
                    return;
                }
            }
        }
        showToast(R.string.fq_room_info_fail);
        onFinishActivity();
    }

    public void onUserCheckTicketFail(int i, String str) {
        if (!AppUtils.isTokenInvalidErrorCode(i)) {
            if (AppUtils.isNoEnterLivePermissionErrorCode(i)) {
                onNoEnterLivePermission(str);
            } else if (AppUtils.isKickOutErrorCode(i) != 0) {
                startKickDialogService();
                onFinishActivity();
            } else {
                onFinishActivity();
            }
        }
    }

    private void initBan() {
        InputTextMsgForAudienceDialog inputTextMsgForAudienceDialog;
        if (this.isAllBan) {
            UserEntity userEntity = this.myUserInfoEntity;
            if (userEntity != null && AppUtils.isAudience(userEntity.getRole())) {
                inputTextMsgForAudienceDialog = this.mInputTextMsgDialog;
                if (inputTextMsgForAudienceDialog != null) {
                    inputTextMsgForAudienceDialog.setBanedAllPost();
                    showReceiveMsgOnChatList(new ResultData(), getString(R.string.fq_anchor_start_banned), 5);
                    return;
                }
                return;
            }
        }
        if (this.isSuperBan) {
            inputTextMsgForAudienceDialog = this.mInputTextMsgDialog;
            if (inputTextMsgForAudienceDialog != null) {
                inputTextMsgForAudienceDialog.setBandPostBySuperManager();
            }
        } else if (this.isNormalBan) {
            inputTextMsgForAudienceDialog = this.mInputTextMsgDialog;
            if (inputTextMsgForAudienceDialog != null) {
                inputTextMsgForAudienceDialog.setBandOnePost(DateUtils.getClearTime(this.banPostTimeLeft));
            }
        } else {
            inputTextMsgForAudienceDialog = this.mInputTextMsgDialog;
            if (inputTextMsgForAudienceDialog != null) {
                inputTextMsgForAudienceDialog.cancelBandPost();
            }
        }
    }

    private void initRoomInfo(LiveInitInfoEntity liveInitInfoEntity) {
        BaseUserEntity baseUserEntity;
        loadOperationActivityAdDialog();
        if (isLiving() || this.isSocketReConn) {
            this.livingStartTime = System.currentTimeMillis();
            LogEventUtils.startLiveDataTimerTask(LogConstants.LEAVE_ROOM_EVENT_NAME, new Runnable() {
                public void run() {
                    SLLiveFragment.this.saveLiveUploadData();
                }
            }, 60000, 10000);
            if (!(isLiving() == null || TextUtils.equals(this.myUserInfoEntity.getUserId(), this.anchorItemEntity.userId) != null || this.isFirstLoadTask == null)) {
                this.isFirstLoadTask = null;
                initTaskDialog();
            }
            goToLive();
        } else {
            liveInitInfoEntity = liveInitInfoEntity.lastLiveData;
            if (liveInitInfoEntity == null) {
                liveInitInfoEntity = new LiveEndEntity();
            }
            this.lastLiveEndEntity = liveInitInfoEntity;
            liveInitInfoEntity = this.lastLiveEndEntity;
            baseUserEntity = this.anchorItemEntity;
            liveInitInfoEntity.liveId = baseUserEntity.liveId;
            liveInitInfoEntity.userId = baseUserEntity.userId;
            liveInitInfoEntity.avatar = baseUserEntity.avatar;
            liveInitInfoEntity.sex = baseUserEntity.sex;
            liveInitInfoEntity.nickname = baseUserEntity.nickname;
            liveInitInfoEntity.expGrade = baseUserEntity.expGrade;
            goToEnd();
        }
        LogEventUtils.uploadInRoom(this.anchorItemEntity, this.liveId, this.myUserInfoEntity.expGrade, this.uploadDataEnterSource);
        liveInitInfoEntity = new WatchRecordEntity();
        liveInitInfoEntity.userId = this.myUserInfoEntity.getUserId();
        baseUserEntity = this.anchorItemEntity;
        liveInitInfoEntity.liveId = baseUserEntity.liveId;
        liveInitInfoEntity.coverUrl = baseUserEntity.liveCoverUrl;
        liveInitInfoEntity.label = baseUserEntity.tag;
        liveInitInfoEntity.title = this.liveItemEntity.topic;
        liveInitInfoEntity.anchorNickname = baseUserEntity.nickname;
        liveInitInfoEntity.liveTime = System.currentTimeMillis();
        DBUtils.saveOrUpdateWatchRecord(liveInitInfoEntity);
    }

    public /* synthetic */ void lambda$initControlView$0$SLLiveFragment(View view) {
        this.isTranOpen = true;
    }

    public void initListener(View view) {
        this.playManager.setOnPlayListener(new OnPlayListener() {
            public void onStartBuffering() {
                if (SLLiveFragment.this.isVideoRoomType()) {
                    SLLiveFragment.this.showLoadingAnim();
                }
                SLLiveFragment.this.startPullTimeOut();
            }

            public void onEndBuffering() {
                SLLiveFragment.this.showLiveLoadingView(4);
            }

            public void onPlaySuccess() {
                SLLiveFragment.this.showLiveLoadingView(4);
                AnimUtils.playHideAnimation(SLLiveFragment.this.mAnchorCoverImg);
            }

            public void onPlayError() {
                SLLiveFragment.this.dealPlayError();
            }

            public void onNetError() {
                SLLiveFragment.this.dealPlayError();
            }

            public void onScreenshot(Bitmap bitmap) {
                Observable.just(AppUtils.getViewBitmap(SLLiveFragment.this.mActivity, SLLiveFragment.this.mLiveBgView)).flatMap(new -$$Lambda$SLLiveFragment$4$Rk99oG2Fthwh2QjNQFEyumkCxzo(bitmap)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(SLLiveFragment.this.bindUntilEvent(FragmentEvent.DESTROY)).subscribe(new SimpleRxObserver<Bitmap>() {
                    public void onSubscribe(Disposable disposable) {
                        super.onSubscribe(disposable);
                        ((SLLivePresenter) SLLiveFragment.this.mPresenter).compositeDisposableAdd(disposable);
                        if (SLLiveFragment.this.loadingDialog != null) {
                            SLLiveFragment.this.loadingDialog.show();
                        }
                    }

                    public void accept(Bitmap bitmap) {
                        ImageUtils.save(bitmap, AppUtils.getScreenshotPath(), CompressFormat.PNG, true);
                    }

                    public void onComplete() {
                        super.onComplete();
                        if (SLLiveFragment.this.loadingDialog != null && SLLiveFragment.this.loadingDialog.isShowing()) {
                            SLLiveFragment.this.loadingDialog.dismiss();
                        }
                        Intent intent = new Intent(SLLiveFragment.this.mContext, ReportLiveActivity.class);
                        intent.putExtra(ConstantUtils.RESULT_ITEM, SLLiveFragment.this.anchorItemEntity);
                        SLLiveFragment.this.startActivity(intent);
                    }

                    public void onError(Throwable th) {
                        super.onError(th);
                        if (SLLiveFragment.this.loadingDialog != null && SLLiveFragment.this.loadingDialog.isShowing() != null) {
                            SLLiveFragment.this.loadingDialog.dismiss();
                        }
                    }
                });
            }

            static /* synthetic */ ObservableSource lambda$onScreenshot$0(Bitmap bitmap, Bitmap bitmap2) throws Exception {
                if (bitmap == null) {
                    return Observable.just(bitmap2);
                }
                ImageUtils.save(bitmap2, AppUtils.getScreenshotPath(), CompressFormat.PNG, true);
                return Observable.just(AppUtils.toConformBitmap(bitmap, ImageUtils.getBitmap(AppUtils.getScreenshotPath())));
            }

            public void resetPlay() {
                SLLiveFragment.this.switchStream();
            }
        });
        this.mLivePusherInfoView.setRootView(this.rootView, this.swipeAnimationController);
        this.mLivePusherInfoView.setGiftAnimListener(new SimpleAnimatorListener() {
            public void onAnimationStart(Animator animator) {
                SLLiveFragment.this.canShowGiftNotice.set(false);
            }

            public void onAnimationEnd(Animator animator) {
                SLLiveFragment.this.canShowGiftNotice.set(true);
                if (SLLiveFragment.this.giftNoticeQueue == null) {
                    return;
                }
                if (SLLiveFragment.this.giftNoticeQueue.isEmpty() != null) {
                    SLLiveFragment.this.mLivePusherInfoView.hideGiftNoticeView();
                } else {
                    SLLiveFragment.this.sendWorkHandlerEmptyMessage(10004);
                }
            }

            public void onAnimationCancel(Animator animator) {
                SLLiveFragment.this.canShowGiftNotice.set(true);
                if (SLLiveFragment.this.giftNoticeQueue == null) {
                    return;
                }
                if (SLLiveFragment.this.giftNoticeQueue.isEmpty() != null) {
                    SLLiveFragment.this.mLivePusherInfoView.hideGiftNoticeView();
                } else {
                    SLLiveFragment.this.sendWorkHandlerEmptyMessage(10004);
                }
            }
        });
        this.mLivePusherInfoView.setCharmAnimListener(new SimpleAnimatorListener() {
            public void onAnimationStart(Animator animator) {
                SLLiveFragment.this.canShowAnchorInfoNotice.set(false);
            }

            public void onAnimationEnd(Animator animator) {
                SLLiveFragment.this.canShowAnchorInfoNotice.set(true);
                if (SLLiveFragment.this.anchorInfoNoticeQueue == null) {
                    return;
                }
                if (SLLiveFragment.this.anchorInfoNoticeQueue.isEmpty() != null) {
                    SLLiveFragment.this.mLivePusherInfoView.hideCharmNoticeView();
                } else {
                    SLLiveFragment.this.sendWorkHandlerEmptyMessage(ConstantUtils.ANCHOR_INFO_NOTICE);
                }
            }

            public void onAnimationCancel(Animator animator) {
                SLLiveFragment.this.canShowAnchorInfoNotice.set(true);
                if (SLLiveFragment.this.anchorInfoNoticeQueue == null) {
                    return;
                }
                if (SLLiveFragment.this.anchorInfoNoticeQueue.isEmpty() != null) {
                    SLLiveFragment.this.mLivePusherInfoView.hideCharmNoticeView();
                } else {
                    SLLiveFragment.this.sendWorkHandlerEmptyMessage(ConstantUtils.ANCHOR_INFO_NOTICE);
                }
            }
        });
        this.mLivePusherInfoView.setSysNoticeAnimListener(new SimpleAnimatorListener() {
            public void onAnimationStart(Animator animator) {
                SLLiveFragment.this.canShowSysNotice.set(false);
            }

            public void onAnimationEnd(Animator animator) {
                SLLiveFragment.this.canShowSysNotice.set(true);
                if (SLLiveFragment.this.sysNoticeQueue == null) {
                    return;
                }
                if (SLLiveFragment.this.sysNoticeQueue.isEmpty() != null) {
                    SLLiveFragment.this.mLivePusherInfoView.hideSysNoticeView();
                } else {
                    SLLiveFragment.this.sendWorkHandlerEmptyMessage(10005);
                }
            }

            public void onAnimationCancel(Animator animator) {
                SLLiveFragment.this.canShowSysNotice.set(true);
                if (SLLiveFragment.this.sysNoticeQueue == null) {
                    return;
                }
                if (SLLiveFragment.this.sysNoticeQueue.isEmpty() != null) {
                    SLLiveFragment.this.mLivePusherInfoView.hideSysNoticeView();
                } else {
                    SLLiveFragment.this.sendWorkHandlerEmptyMessage(10005);
                }
            }
        });
        this.mLivePusherInfoView.setLuckNoticeAnimListener(new SimpleAnimatorListener() {
            public void onAnimationStart(Animator animator) {
                SLLiveFragment.this.canShowLuckNotice.set(false);
            }

            public void onAnimationEnd(Animator animator) {
                SLLiveFragment.this.canShowLuckNotice.set(true);
                if (SLLiveFragment.this.luckNoticeQueue == null) {
                    return;
                }
                if (SLLiveFragment.this.luckNoticeQueue.isEmpty() != null) {
                    SLLiveFragment.this.mLivePusherInfoView.hideLuckNoticeView();
                } else {
                    SLLiveFragment.this.sendWorkHandlerEmptyMessage(ConstantUtils.SYS_LUCK_HIT);
                }
            }

            public void onAnimationCancel(Animator animator) {
                SLLiveFragment.this.canShowLuckNotice.set(true);
                if (SLLiveFragment.this.luckNoticeQueue == null) {
                    return;
                }
                if (SLLiveFragment.this.luckNoticeQueue.isEmpty() != null) {
                    SLLiveFragment.this.mLivePusherInfoView.hideLuckNoticeView();
                } else {
                    SLLiveFragment.this.sendWorkHandlerEmptyMessage(ConstantUtils.SYS_LUCK_HIT);
                }
            }
        });
        this.mLivePusherInfoView.setGameNoticeAnimListener(new SimpleAnimatorListener() {
            public void onAnimationStart(Animator animator) {
                SLLiveFragment.this.canShowGameNotice.set(false);
            }

            public void onAnimationEnd(Animator animator) {
                SLLiveFragment.this.canShowGameNotice.set(true);
                if (SLLiveFragment.this.gameNoticeQueue == null) {
                    return;
                }
                if (SLLiveFragment.this.gameNoticeQueue.isEmpty() != null) {
                    SLLiveFragment.this.mLivePusherInfoView.hideGameNoticeView();
                } else {
                    SLLiveFragment.this.sendWorkHandlerEmptyMessage(ConstantUtils.GAME_NOTICE);
                }
            }

            public void onAnimationCancel(Animator animator) {
                SLLiveFragment.this.canShowGameNotice.set(true);
                if (SLLiveFragment.this.gameNoticeQueue == null) {
                    return;
                }
                if (SLLiveFragment.this.gameNoticeQueue.isEmpty() != null) {
                    SLLiveFragment.this.mLivePusherInfoView.hideGameNoticeView();
                } else {
                    SLLiveFragment.this.sendWorkHandlerEmptyMessage(ConstantUtils.GAME_NOTICE);
                }
            }
        });
        this.mLivePusherInfoView.initLivePusherInfoCallback(2, getChildFragmentManager(), new SimpleLivePusherInfoCallback() {
            public void onClickAnchorAvatarListener(View view) {
                if (SLLiveFragment.this.isStartGetAnchorInfo == null) {
                    ((SLLivePresenter) SLLiveFragment.this.mPresenter).getAnchorInfo(SLLiveFragment.this.anchorId);
                    SLLiveFragment.this.isStartGetAnchorInfo = true;
                }
            }

            public void onClickGiftNoticeListener(View view) {
                view = SLLiveFragment.this;
                view.startActivityById(view.giftNoticeLiveId);
            }

            public void onClickAnchorInfoNoticeListener(View view) {
                if (SLLiveFragment.this.curAnchorInfoNoticeEntity != null) {
                    if (TextUtils.equals(SLLiveFragment.this.curAnchorInfoNoticeEntity.type, ConnectSocketParams.RESULT_DATA_ANCHOR_OPEN) != null) {
                        ((SLLivePresenter) SLLiveFragment.this.mPresenter).updateStartLiveNoticeCount(SLLiveFragment.this.curAnchorInfoNoticeEntity.forwardLiveId);
                    }
                    view = SLLiveFragment.this;
                    view.startActivityById(view.curAnchorInfoNoticeEntity.forwardLiveId);
                }
            }

            public void onClickSysNoticeListener(View view) {
                if (SLLiveFragment.this.tempSysNoticeResultData != null) {
                    view = SLLiveFragment.this.tempSysNoticeResultData.sysNoticeType;
                    int i = -1;
                    switch (view.hashCode()) {
                        case -1603387347:
                            if (view.equals(ConnectSocketParams.MESSAGE_OPEN_NOBILITY_BROADCAST_TYPE) != null) {
                                i = 2;
                                break;
                            }
                            break;
                        case -941691210:
                            if (view.equals(ConnectSocketParams.MESSAGE_UNIVERSAL_BROADCAST_TYPE) != null) {
                                i = 1;
                                break;
                            }
                            break;
                        case -370196576:
                            if (view.equals(ConnectSocketParams.MESSAGE_GENERAL_FLUTTERSCREEN_BROADCAST_TYPE) != null) {
                                i = 3;
                                break;
                            }
                            break;
                        case 395254178:
                            if (view.equals(ConnectSocketParams.MESSAGE_NOBILITY_TRUMPET_BROADCAST_TYPE) != null) {
                                i = 0;
                                break;
                            }
                            break;
                        default:
                            break;
                    }
                    if (i == 0) {
                        SLLiveFragment.this.trumpetNoticeClick();
                    } else if (i == 1) {
                        SLLiveFragment.this.sysNoticeClick();
                    } else if (i == 2) {
                        SLLiveFragment.this.nobilityNoticeClick();
                    } else if (i == 3) {
                        SLLiveFragment.this.generalNoticeClick();
                    }
                }
            }

            public void onClickLuckNoticeListener(View view) {
                view = SLLiveFragment.this;
                view.startActivityById(view.luckNoticeLiveId);
            }

            public void onClickGameNoticeListener(View view) {
                if (TextUtils.isEmpty(SLLiveFragment.this.curGameNoticeId) == null) {
                    view = CacheUtils.getLocalCacheComponentsByGameId(SLLiveFragment.this.curGameNoticeId);
                    if (view != null) {
                        SLLiveFragment.this.showComponentsWebViewDialog(true, view);
                    }
                }
            }

            public void onFollowAnchorListener(View view) {
                SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                sLLiveFragment.attentionAnchorAction(view, sLLiveFragment.anchorId);
            }

            public void onClickUserAvatarListener(UserEntity userEntity) {
                SLLiveFragment.this.showUserCard(userEntity);
            }

            public void onClickAdBannerListener(BannerEntity bannerEntity) {
                SLLiveFragment.this.onAdBannerClick(bannerEntity);
            }

            public void onNobilityOpenListener() {
                SLLiveFragment.this.toNobilityOpenActivity();
            }

            public void onClickGuardListener(GuardItemEntity guardItemEntity) {
                super.onClickGuardListener(guardItemEntity);
                SLLiveFragment.this.showGuardListDialog(guardItemEntity);
            }

            public void onClickAudienceListener(View view) {
                super.onClickAudienceListener(view);
                SLLiveFragment.this.showPayLiveEvaluationDialog();
            }

            public void onClickNoticeListener(View view) {
                super.onClickNoticeListener(view);
                SLLiveFragment.this.showLinkNoticeManageDialog();
            }

            public void onAnchorCardClickCListener() {
                SLLiveFragment.this.showAnchorCardDialog(false);
            }
        });
        RxViewUtils.getInstance().throttleFirst(this.ivMore, 500, new -$$Lambda$SLLiveFragment$tg0TTMpyCpPb_KQZi6ChmxhlKVY());
        RxViewUtils.getInstance().throttleFirst(this.giftButton, 500, new -$$Lambda$SLLiveFragment$Of6lfJM8iIP0D0HiDeEbqMhyJn4());
        RxViewUtils.getInstance().throttleFirst(this.ivClosed, 500, new -$$Lambda$SLLiveFragment$_43jFcvUsjtj8sLBCY7XB32d9Q0());
        RxViewUtils.getInstance().throttleFirst(this.ivRecommendComponents, 500, new -$$Lambda$SLLiveFragment$UePPWI6PS8tZfXHOg-DNU3jxMkk());
        RxViewUtils.getInstance().throttleFirst(this.ivComponentsView, 500, new -$$Lambda$SLLiveFragment$UilcSAzExYxd0A0lO4mSoSWw8vg());
        RxViewUtils.getInstance().throttleFirst(this.tvInput, 500, new -$$Lambda$SLLiveFragment$19JSnVxlNAvJO7617E1qVacT1ds());
        this.mInputTextMsgDialog.setOnDismissListener(new -$$Lambda$SLLiveFragment$TXWURD5vJScNamWC44JpXalE5BQ());
        this.mLiveLoadingView.setOnLiveLoadingListener(new OnLiveLoadingListener() {
            public void onReloadClickListener(int i) {
                if (i != 1) {
                    if (i == 2) {
                        SLLiveFragment.this.changeLineReloadLoading(0);
                    }
                } else if (NetUtils.getNetWorkState() == -1) {
                    i = SLLiveFragment.this;
                    i.showToast(i.getResources().getString(R.string.fq_text_no_network));
                } else {
                    if (SLLiveFragment.this.isVideoRoomType() != 0) {
                        SLLiveFragment.this.showLoadingAnim();
                    }
                    SLLiveFragment.this.pullStreamUrl = "";
                    SLLiveFragment.this.sendLiveInitInfoRequest();
                }
            }

            public void onChangeLineClickListener(int i) {
                if (i == 1) {
                    SLLiveFragment.this.changeLineReloadLoading(0);
                } else if (i == 2) {
                    SLLiveFragment.this.changeLineReloadLoading(1);
                } else if (i == 3) {
                    SLLiveFragment.this.changeLineReloadLoading(2);
                }
            }
        });
        this.liveAnimationView.setAnimationCallback(new SimpleSVGACallBack() {
            public void onFinished() {
                super.onFinished();
                SLLiveFragment.this.liveAnimationView.setGiftAnimViewVisibility(4);
                SLLiveFragment.this.wsManagerNotifyBigAnim();
            }
        }, new SimpleSVGACallBack() {
            public void onFinished() {
                super.onFinished();
                SLLiveFragment.this.liveAnimationView.setGuardEnterAnimViewVisibility(4);
                SLLiveFragment.this.canShowGuardEnterMsg.set(true);
            }
        }, new OnLeftGiftCallback() {
            public void onLeftGiftDeleteListener(GiftAnimModel giftAnimModel) {
                if (!TextUtils.equals(giftAnimModel.getSendUserId(), SLLiveFragment.this.myUserInfoEntity.getUserId())) {
                    return;
                }
                if (giftAnimModel.isProp) {
                    ((GiftIndexEntity) SLLiveFragment.this.myPropIndexMap.get(giftAnimModel.getGiftId())).countDownStartTime = System.currentTimeMillis();
                    return;
                }
                ((GiftIndexEntity) SLLiveFragment.this.myGiftIndexMap.get(giftAnimModel.getGiftId())).countDownStartTime = System.currentTimeMillis();
            }

            public void onLeftGiftClickListener(GiftAnimModel giftAnimModel) {
                SLLiveFragment.this.showUserCard(AppUtils.formatUserEntity(giftAnimModel));
            }
        }, new SimpleSVGACallBack() {
            public void onFinished() {
                super.onFinished();
                SLLiveFragment.this.carFullAnimFinish.set(true);
            }
        });
        this.mLiveChatMsgView.setOnChatMsgItemClickListener(new OnItemClickListener() {
            public void onItemTextClick(ChatEntity chatEntity, Object obj) {
            }

            public void onItemClick(ChatEntity chatEntity) {
                if (AppUtils.isShowUserAvatarDialog(chatEntity)) {
                    SLLiveFragment.this.showUserCard(AppUtils.formatUserEntity(chatEntity));
                    return;
                }
                switch (chatEntity.getMsgType()) {
                    case 16:
                        SLLiveFragment.this.showComponentsWebViewDialog(true, CacheUtils.getLocalCacheComponentsByGameId(chatEntity.getPropId()));
                        break;
                    case 17:
                        SLLiveFragment.this.toNobilityOpenActivity();
                        break;
                    case 18:
                        if (AppUtils.isAttentionAnchor(SLLiveFragment.this.anchorId) == null) {
                            chatEntity = SLLiveFragment.this;
                            chatEntity.attentionAnchorAction(true, chatEntity.anchorId);
                            break;
                        }
                        return;
                    case 19:
                        SLLiveFragment.this.showLotteryDialog();
                        break;
                    case 20:
                        SLLiveFragment.this.trumpetNoticeClick();
                        break;
                    case 21:
                        SLLiveFragment.this.sysNoticeClick();
                        break;
                    case 22:
                        SLLiveFragment.this.showProductRecommendDialog(null);
                        break;
                    case 23:
                        if (!TextUtils.equals(chatEntity.getTargetId(), String.valueOf(1))) {
                            if (TextUtils.equals(chatEntity.getTargetId(), String.valueOf(2)) == null) {
                                SLLiveFragment.this.showLYControlWindowViewStub(true);
                                break;
                            }
                        }
                        SLLiveFragment.this.showLYControlWindowDialog(0);
                        break;
                    case 24:
                        SLLiveFragment.this.showAnchorCardDialog(false);
                        break;
                    default:
                        break;
                }
            }
        });
        this.mGiftBoxView.setOnSendGiftBoxMsgListener(new OnSendGiftBoxMsgListener() {
            public void onSendGiftBoxMsg(GiftBoxEntity giftBoxEntity) {
                if (SLLiveFragment.this.wsManager != null && SLLiveFragment.this.wsManager.getSocketStatus() == WsStatus.CONNECT_SUCCESS) {
                    SLLiveFragment.this.wsManager.sendGrabGiftBoxMessage(MessageHelper.convertToGrabGiftBoxMsg(giftBoxEntity.giftBoxUniqueCode));
                }
            }

            public void onShowDialog(GiftBoxEntity giftBoxEntity) {
                GiftBoxPresenterDialog.newInstance(giftBoxEntity.presenterAvatar, giftBoxEntity.presenterName).show(SLLiveFragment.this.getChildFragmentManager());
            }
        });
        this.mLiveAdBannerBottomView.setOnRefreshTaskListener(new OnRefreshTaskListener() {
            public void onRefreshTask(TaskBoxEntity taskBoxEntity) {
                SLLiveFragment.this.mTaskBottomDialog.updateSingleData(taskBoxEntity);
            }

            public void onShowDialog() {
                if (!(!SLLiveFragment.this.isConsumptionPermissionUserToLogin() || SLLiveFragment.this.mTaskBottomDialog == null || SLLiveFragment.this.mTaskBottomDialog.isAdded())) {
                    SLLiveFragment.this.mTaskBottomDialog.show(SLLiveFragment.this.getChildFragmentManager());
                }
            }

            public void onTaskComplete(TaskBoxEntity taskBoxEntity) {
                if (SLLiveFragment.this.isSocketError) {
                    SLLiveFragment.this.mLiveAdBannerBottomView.releaseForTaskBox();
                    SLLiveFragment.this.isTaskSocket = true;
                    return;
                }
                SLLiveFragment.this.isTaskSocket = false;
                if (SLLiveFragment.this.isLiving()) {
                    ((SLLivePresenter) SLLiveFragment.this.mPresenter).changeTaskState(taskBoxEntity);
                }
            }
        });
        view = this.giftBottomDialog;
        if (view != null) {
            view.setOnDismissListener(new -$$Lambda$SLLiveFragment$dChWuuvcwwvasvujbmUx7WKjW8w());
        }
        this.ivComponentsView.setOnLotteryBoomEndCallback(new -$$Lambda$SLLiveFragment$iqarpKoVitq-4_VIVERsSlWoS-c());
        this.ivRecommendComponents.setOnLotteryBoomEndCallback(new -$$Lambda$SLLiveFragment$eByodGHnwTeGk0J0cZ4-9BdcZQs());
        this.mLiveAdBannerBottomView.setOnAdBannerClickListener(new OnLiveFloatingWindowCallback() {
            public /* synthetic */ void onAnchorCardClickCListener() {
                -CC.$default$onAnchorCardClickCListener(this);
            }

            public void onAdBannerClickListener(BannerEntity bannerEntity) {
                SLLiveFragment.this.onAdBannerClick(bannerEntity);
            }

            public void onYYLinkWindowClickListener(YYLinkApplyEntity yYLinkApplyEntity) {
                if (yYLinkApplyEntity != null && AppUtils.isCurrentLoginUser(yYLinkApplyEntity.userId) != null) {
                    SLLiveFragment.this.showLinkVoiceApplyDetailDialog(false);
                }
            }

            public void onHJProductWindowClickListener(boolean z, HJProductEntity hJProductEntity) {
                if (hJProductEntity != null) {
                    hJProductEntity.setHotFlag(z);
                }
                SLLiveFragment.this.showProductRecommendDialog(hJProductEntity);
            }

            public void onLYBluetoothWindowClickListener() {
                SLLiveFragment.this.showLYControlWindowViewStub(true);
            }
        });
        this.mLiveAdBannerBottomView.setOnInteractWindowClickListener(new InteractWindowListener() {
            public void onClick(View view) {
                if (view instanceof HdLotteryWindowView) {
                    SLLiveFragment.this.showHdLotteryDrawDialog();
                }
                if ((view instanceof QMNoticeWindow) != null) {
                    SLLiveFragment.this.mLiveAdBannerBottomView.hideRedPoint();
                    SLLiveFragment.this.showQMInteractTaskListDialog(null);
                }
            }

            public void onDelete(View view) {
                if ((view instanceof HdLotteryWindowView) != null) {
                    if (SLLiveFragment.this.hdLotteryDrawingDialog != null) {
                        SLLiveFragment.this.hdLotteryDrawingDialog.onReleaseData();
                    }
                    SLLiveFragment.this.mLiveAdBannerBottomView.onDeleteHdLotteryWindowView();
                }
            }
        });
        RxViewUtils.getInstance().throttleFirst(this.ivYYLink, 500, new -$$Lambda$SLLiveFragment$o8gLPOcG5811zv2d7ORkBCMRzUQ());
        this.yyLinkSeatListView.setLinkCallback(new SimpleYYLinkCallback() {
            public void onClickLinkRTCUserListener(int i, YYLinkApplyEntity yYLinkApplyEntity) {
                super.onClickLinkRTCUserListener(i, yYLinkApplyEntity);
                if (i != 4) {
                    SLLiveFragment.this.showLinkActionMenuDialog(yYLinkApplyEntity);
                }
            }
        });
    }

    public /* synthetic */ void lambda$initListener$1$SLLiveFragment(Object obj) {
        showLiveMoreDialog();
    }

    public /* synthetic */ void lambda$initListener$2$SLLiveFragment(Object obj) {
        showGiftPanel();
    }

    public /* synthetic */ void lambda$initListener$3$SLLiveFragment(Object obj) {
        if (this.isRTCStream != null) {
            showLinkUserDisconnectLinkDialog(new OnClickListener() {
                public void onClick(View view) {
                    ((SLLivePresenter) SLLiveFragment.this.mPresenter).onSendUserDisconnectLinkRequest(SLLiveFragment.this.isVoiceRoomType(), SLLiveFragment.this.liveId, SLLiveFragment.this.liveCount, null);
                    SLLiveFragment.this.onFinishActivity();
                }
            });
        } else {
            onFinishActivity();
        }
    }

    public /* synthetic */ void lambda$initListener$4$SLLiveFragment(Object obj) {
        obj = this.cacheRecommendComponents;
        if (obj == null) {
            return;
        }
        if (obj.isCacheLotteryComponents() != null) {
            showLotteryDialog();
        } else {
            showComponentsWebViewDialog(true, this.cacheRecommendComponents);
        }
    }

    public /* synthetic */ void lambda$initListener$5$SLLiveFragment(Object obj) {
        showComponentsDialog();
    }

    public /* synthetic */ void lambda$initListener$6$SLLiveFragment(Object obj) {
        showChatFrames();
    }

    public /* synthetic */ void lambda$initListener$7$SLLiveFragment(DialogInterface dialogInterface) {
        moveUpViews(null);
    }

    public /* synthetic */ void lambda$initListener$8$SLLiveFragment(BaseRxDialogFragment baseRxDialogFragment) {
        if (this.isLotteryDialogFlag != null) {
            showDialogFragment(this.mLotteryDialog);
        }
    }

    public /* synthetic */ void lambda$initListener$9$SLLiveFragment() {
        if (AppUtils.isEnableTurntable()) {
            ((SLLivePresenter) this.mPresenter).getBoomStatus(this.liveId);
        }
    }

    public /* synthetic */ void lambda$initListener$10$SLLiveFragment() {
        if (AppUtils.isEnableTurntable()) {
            ((SLLivePresenter) this.mPresenter).getBoomStatus(this.liveId);
        }
    }

    public /* synthetic */ void lambda$initListener$11$SLLiveFragment(Object obj) {
        showLinkVoiceApplyDetailDialog(null);
    }

    private void generalNoticeClick() {
        if (TextUtils.equals("recommend", this.tempSysNoticeResultData.type) && TextUtils.equals(this.tempSysNoticeResultData.clickEvent, ConstantUtils.SOCKET_MSG_CLICK_EVENT_LIVE)) {
            noticeClickToActivity(this.tempSysNoticeResultData.forwardLiveId);
        }
    }

    private void nobilityNoticeClick() {
        if (AppUtils.highThanBoJue(this.tempSysNoticeResultData.nobilityType) && TextUtils.equals(this.tempSysNoticeResultData.clickEvent, ConstantUtils.SOCKET_MSG_CLICK_EVENT_LIVE)) {
            noticeClickToActivity(this.tempSysNoticeResultData.forwardLiveId);
        }
    }

    private void trumpetNoticeClick() {
        ResultData resultData = this.tempSysNoticeResultData;
        if (resultData != null) {
            ((SLLivePresenter) this.mPresenter).updateTrumpetClickCount(resultData.trumpetId);
            noticeClickToActivity(this.tempSysNoticeResultData.liveId);
        }
    }

    private void sysNoticeClick() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r7 = this;
        r0 = r7.tempSysNoticeResultData;
        if (r0 != 0) goto L_0x0005;
    L_0x0004:
        return;
    L_0x0005:
        r1 = r0.id;
        r2 = r0.clickEvent;
        r0 = r0.forwardText;
        r3 = -1;
        r4 = r2.hashCode();
        r5 = -370076372; // 0xffffffffe9f1152c float:-3.6431388E25 double:NaN;
        r6 = 1;
        if (r4 == r5) goto L_0x0026;
    L_0x0016:
        r5 = -289024721; // 0xffffffffeec5d52f float:-3.0613135E28 double:NaN;
        if (r4 == r5) goto L_0x001c;
    L_0x001b:
        goto L_0x002f;
    L_0x001c:
        r4 = "forwardToURL";
        r2 = r2.equals(r4);
        if (r2 == 0) goto L_0x002f;
    L_0x0024:
        r3 = 1;
        goto L_0x002f;
    L_0x0026:
        r4 = "forwardToLive";
        r2 = r2.equals(r4);
        if (r2 == 0) goto L_0x002f;
    L_0x002e:
        r3 = 0;
    L_0x002f:
        if (r3 == 0) goto L_0x0049;
    L_0x0031:
        if (r3 == r6) goto L_0x0034;
    L_0x0033:
        goto L_0x0053;
    L_0x0034:
        r2 = "    ";	 Catch:{ Exception -> 0x0053 }
        r0 = com.slzhibo.library.ui.view.dialog.WebViewDialog.newInstance(r2, r0);	 Catch:{ Exception -> 0x0053 }
        r2 = r7.getChildFragmentManager();	 Catch:{ Exception -> 0x0053 }
        r0.show(r2);	 Catch:{ Exception -> 0x0053 }
        r0 = r7.mPresenter;	 Catch:{ Exception -> 0x0053 }
        r0 = (com.slzhibo.library.ui.presenter.SLLivePresenter) r0;	 Catch:{ Exception -> 0x0053 }
        r0.getBroadcastClick(r1);	 Catch:{ Exception -> 0x0053 }
        goto L_0x0053;
    L_0x0049:
        r2 = r7.mPresenter;
        r2 = (com.slzhibo.library.ui.presenter.SLLivePresenter) r2;
        r2.getBroadcastClick(r1);
        r7.noticeClickToActivity(r0);
    L_0x0053:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.activity.live.SLLiveFragment.sysNoticeClick():void");
    }

    private void goToLive() {
        boolean z;
        BaseFragment baseFragment = this;
        if (SysConfigInfoManager.getInstance().isEnableLiveGuide()) {
            baseFragment.showGuideRating = false;
            setViewPagerScrollEnable(false);
            if (baseFragment.mLiveGuideView == null) {
                baseFragment.mLiveGuideView = baseFragment.mLiveGuideViewVs.inflate();
            }
            baseFragment.mLiveGuideView.findViewById(R.id.iv_know).setOnClickListener(new -$$Lambda$SLLiveFragment$Whqzsfo8BM1AOXdlNpOTEJJvl2M(baseFragment));
        } else {
            setViewPagerScrollEnable(true);
        }
        initWatermarkConfig();
        if (baseFragment.liveItemEntity.isVoiceRoomType()) {
            baseFragment.ivYYLinkBgCover.setVisibility(0);
            GlideUtils.loadImage(baseFragment.mContext, baseFragment.ivYYLinkBgCover, baseFragment.liveItemEntity.backgroundUrl, R.drawable.fq_ic_yy_link_live_bg);
            setViewPagerScrollEnable(false);
            baseFragment.ivYYLink.setVisibility(0);
            baseFragment.mLivePusherInfoView.setLiveAdBannerViewVisibility(false);
            initSeatData();
            ((SLLivePresenter) baseFragment.mPresenter).onSendLinkNoticeRequest(1, baseFragment.liveId, new ResultCallBack<YYNoticeEntity>() {
                public void onError(int i, String str) {
                }

                public void onSuccess(YYNoticeEntity yYNoticeEntity) {
                    SLLiveFragment.this.mLivePusherInfoView.setLinkNoticeContent(true, yYNoticeEntity == null ? null : yYNoticeEntity.content);
                }
            });
        } else {
            baseFragment.ivYYLink.setVisibility(8);
            baseFragment.ivYYLinkBgCover.setVisibility(4);
            baseFragment.yyLinkSeatListView.setVisibility(4);
            setViewPagerScrollEnable(true);
            baseFragment.mLivePusherInfoView.setLiveAdBannerViewVisibility(true);
            ((SLLivePresenter) baseFragment.mPresenter).onSendVideoLinkDetailRequest(3, baseFragment.liveId, baseFragment.liveCount, new ResultCallBack<YYLinkApplyEntity>() {
                public void onError(int i, String str) {
                }

                public void onSuccess(YYLinkApplyEntity yYLinkApplyEntity) {
                    if (yYLinkApplyEntity != null && !TextUtils.isEmpty(yYLinkApplyEntity.userId)) {
                        yYLinkApplyEntity.status = "1";
                        SLLiveFragment.this.mLiveAdBannerBottomView.showYYSmallWindow(yYLinkApplyEntity, SLLiveFragment.this.getString(R.string.fq_yy_linking));
                    }
                }
            });
        }
        if (baseFragment.liveItemEntity.isPKLiveRoom()) {
            GlideUtils.loadImage(baseFragment.mContext, baseFragment.mAnchorCoverImg, R.drawable.fq_ic_pk_main_bottom_bg);
            String str = baseFragment.liveId;
            BaseUserEntity baseUserEntity = baseFragment.anchorItemEntity;
            String str2 = baseUserEntity.nickname;
            String str3 = baseUserEntity.avatar;
            LiveItemEntity liveItemEntity = baseFragment.liveItemEntity;
            z = false;
            showLinkPKLayoutView(str, str2, str3, liveItemEntity.lianmaiTargetAnchorId, liveItemEntity.lianmaiTargetLiveId, liveItemEntity.lianmaiTargetAnchorAvatar, liveItemEntity.lianmaiTargetAnchorName, NumberUtils.string2long(liveItemEntity.pkTimeRemain), NumberUtils.string2long(baseFragment.liveItemEntity.pkPunishTime), baseFragment.liveItemEntity.isPKStart(), true);
            if (baseFragment.liveItemEntity.isPKStart()) {
                ((SLLivePresenter) baseFragment.mPresenter).onGetFP(baseFragment.liveId, baseFragment.liveItemEntity.isPKEnd(), false);
            }
        } else {
            z = false;
        }
        showRecommendComponentsView();
        baseFragment.socketUrl = AppUtils.formatLiveSocketUrl(baseFragment.liveItemEntity.wsAddress, baseFragment.liveId, baseFragment.liveCount, baseFragment.myUserInfoEntity.getUserId(), "2", baseFragment.socketEncryptionKey);
        initSocket();
        ((SLLivePresenter) baseFragment.mPresenter).getCurrentOnlineUserList(baseFragment.liveId, AppUtils.getOnlineCountSynInterval());
        ((SLLivePresenter) baseFragment.mPresenter).getLivePopularity(baseFragment.liveId, baseFragment.anchorAppId);
        ((SLLivePresenter) baseFragment.mPresenter).getGiftBoxList(5, baseFragment.liveId);
        sendAdImageRequest();
        ((SLLivePresenter) baseFragment.mPresenter).setEnterOrLeaveLiveRoomMsg(ConstantUtils.ENTER_TYPE);
        ((SLLivePresenter) baseFragment.mPresenter).sendUserShowTaskListRequest(5, baseFragment.liveId);
        if (AppUtils.isEnableTurntable()) {
            ((SLLivePresenter) baseFragment.mPresenter).getBoomStatus(baseFragment.liveId);
        }
        ((SLLivePresenter) baseFragment.mPresenter).onAttentionMsgNotice(new ResultCallBack<Object>() {
            public void onError(int i, String str) {
            }

            public void onSuccess(Object obj) {
                if (AppUtils.isAttentionAnchor(SLLiveFragment.this.anchorId) == null) {
                    obj = new ChatEntity();
                    obj.setUid(UserInfoManager.getInstance().getUserId());
                    obj.setMsgText(SLLiveFragment.this.getString(R.string.fq_msg_attention_tips));
                    obj.setMsgType(18);
                    SLLiveFragment.this.mLiveChatMsgView.addChatMsg(obj);
                }
            }
        });
        ((SLLivePresenter) baseFragment.mPresenter).onOpenNobilityMsgNotice(new ResultCallBack<Object>() {
            public void onError(int i, String str) {
            }

            public void onSuccess(Object obj) {
                obj = new ChatEntity();
                obj.setMsgText(SLLiveFragment.this.getString(AppUtils.isNobilityUser() ? R.string.fq_msg_renew_nobility_tips : R.string.fq_msg_open_nobility_tips));
                obj.setMsgType(17);
                SLLiveFragment.this.mLiveChatMsgView.addChatMsg(obj);
            }
        });
        ((SLLivePresenter) baseFragment.mPresenter).onSendHJShelfDetailRequest(5, baseFragment.liveId, new ResultCallBack<HJProductEntity>() {
            public void onError(int i, String str) {
            }

            public void onSuccess(HJProductEntity hJProductEntity) {
                if (hJProductEntity != null) {
                    SLLiveFragment.this.liveItemEntity.shelfId = hJProductEntity.shelfId;
                    hJProductEntity.productId = hJProductEntity.id;
                    hJProductEntity.productName = hJProductEntity.name;
                    SLLiveFragment.this.mLiveAdBannerBottomView.showHJProductWindow(false, hJProductEntity);
                }
            }
        });
        if (isBluetoothConnection()) {
            showLYControlWindowViewStub(z);
            baseFragment.mLiveAdBannerBottomView.showLYBluetoothView(true, z);
            ((SLLivePresenter) baseFragment.mPresenter).sendBluetoothConnectionNotice(new ResultCallBack<Object>() {
                public void onError(int i, String str) {
                }

                public void onSuccess(Object obj) {
                    obj = new ChatEntity();
                    obj.setMsgText(SLLiveFragment.this.anchorItemEntity.nickname);
                    obj.setTargetId(String.valueOf(1));
                    obj.setMsgType(23);
                    SLLiveFragment.this.mLiveChatMsgView.addChatMsg(obj);
                }
            });
            GiftBackpackDialog giftBackpackDialog = baseFragment.giftBottomDialog;
            if (giftBackpackDialog != null) {
                giftBackpackDialog.setBluetoothConnection(isBluetoothConnection());
            }
        }
        ((SLLivePresenter) baseFragment.mPresenter).sendAnchorCardConfigRequest(baseFragment.anchorId, new ResultCallBack<SJAnchorCardInfoEntity>() {
            public void onError(int i, String str) {
            }

            public void onSuccess(SJAnchorCardInfoEntity sJAnchorCardInfoEntity) {
                if (sJAnchorCardInfoEntity != null) {
                    SLLiveFragment.this.isEnableAnchorCard = sJAnchorCardInfoEntity.isOpenAnchorCard();
                    SLLiveFragment.this.updateEnableAnchorCardAction();
                }
            }
        });
    }

    public /* synthetic */ void lambda$goToLive$12$SLLiveFragment(View view) {
        this.mLiveGuideView.setVisibility(8);
        SysConfigInfoManager.getInstance().setEnableLiveGuide(false);
        setViewPagerScrollEnable(true);
        this.showGuideRating = true;
        if (SysConfigInfoManager.getInstance().isEnableRatingGuide() != null && this.isPayLive != null) {
            this.mLivePusherInfoView.showGuideRating(this.mActivity);
        }
    }

    private void initSeatData() {
        ((SLLivePresenter) this.mPresenter).sendSeatListRequest(1, this.liveId, this.liveCount, new ResultCallBack<List<YYLinkApplyEntity>>() {
            public void onSuccess(List<YYLinkApplyEntity> list) {
                SLLiveFragment.this.yyLinkSeatListView.setVisibility(0);
                SLLiveFragment.this.yyLinkSeatListView.initAudienceSeatData(list);
                SLLiveFragment.this.mLivePusherInfoView.updateDanMuMarginTop(ConvertUtils.dp2px(240.0f));
            }

            public void onError(int i, String str) {
                SLLiveFragment.this.yyLinkSeatListView.setVisibility(4);
            }
        });
    }

    private void goToEnd() {
        if (isVideoRoomType()) {
            disconnectVideoLink(false);
        }
        if (isVoiceRoomType()) {
            voiceRoomViewDataRelease();
        }
        dismissDialogs();
        stopPlay();
        this.isLiveEnd = true;
        this.liveStatus = false;
        showLiveEndView();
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

    private void startTokenDialogService() {
        AppUtils.startDialogService(this.mContext, TokenDialogService.class);
    }

    private void startActivityById(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (TextUtils.equals(str, this.liveId)) {
                showToast(R.string.fq_already_in_room);
                return;
            }
            BaseUserEntity liveEntity = new LiveEntity();
            liveEntity.liveId = str;
            resetLiveRoom(liveEntity, "2");
        }
    }

    private void showLoadingAnim() {
        showLiveLoadingView(0);
        this.mLiveLoadingView.showLoadingView();
    }

    private void showReloadButton() {
        showLiveLoadingView(0);
        this.mLiveLoadingView.showReloadView(2);
        dismissDialogs();
    }

    private void showRoomInfoReload() {
        showLiveLoadingView(0);
        this.mLiveLoadingView.showReloadView(1);
    }

    private void hideLoadingAnim() {
        this.mLiveLoadingView.stopLoadingViewAnimation();
    }

    private void showLiveLoadingView(int i) {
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
        GlideUtils.loadImageBlur(this.mContext, this.mAnchorCoverImg, this.anchorItemEntity.liveCoverUrl, R.drawable.fq_shape_default_cover_bg);
    }

    public void onGiftListSuccess(List<GiftDownloadItemEntity> list) {
        if (this.isGiftListUpdating) {
            LiveItemEntity liveItemEntity = this.liveItemEntity;
            if (liveItemEntity != null && liveItemEntity.isEnableHdLottery()) {
                HdLotteryDrawingDialog hdLotteryDrawingDialog = this.hdLotteryDrawingDialog;
                if (hdLotteryDrawingDialog != null) {
                    hdLotteryDrawingDialog.updateGiftInfo();
                }
            }
        }
        this.isGiftListUpdating = false;
        this.isGetGiftListFail = false;
        this.startGetGiftListInfo = false;
        initGiftDialog(list);
    }

    public void onGiftListFail() {
        showToast(R.string.fq_gift_fail);
        this.isGetGiftListFail = true;
        this.isGiftListUpdating = false;
        this.startGetGiftListInfo = false;
    }

    public void onAttentionSuccess() {
        EventBus.getDefault().postSticky(new AttentionEvent());
        EventBus.getDefault().postSticky(new LiveTopAttentionEvent());
    }

    public void onAnchorInfoSuccess(AnchorEntity anchorEntity) {
        if (anchorEntity != null) {
            String str = "1";
            anchorEntity.userRole = str;
            anchorEntity.role = str;
            boolean isNobilityUser = AppUtils.isNobilityUser(anchorEntity.nobilityType);
            String str2 = ConstantUtils.RESULT_ITEM;
            String str3 = "liveType";
            String str4 = ConstantUtils.BUNDLE_VALUE_REPORT;
            String str5 = ConstantUtils.BUNDLE_VALUE_IMPRESSION;
            String str6 = ConstantUtils.BUNDLE_VALUE_MANAGER;
            if (isNobilityUser) {
                this.onUserCardCallback = new UserCardCallback(anchorEntity.userId, true);
                if (this.anchorNobilityAvatarDialog == null) {
                    this.anchorNobilityAvatarDialog = UserNobilityAvatarDialog.newInstance(anchorEntity, this.onUserCardCallback);
                    this.anchorNobilityAvatarDialog.show(getChildFragmentManager());
                } else {
                    this.bundleArgs = new Bundle();
                    this.bundleArgs.putBoolean(str6, true);
                    this.bundleArgs.putBoolean(str5, true);
                    this.bundleArgs.putBoolean(str4, true);
                    this.bundleArgs.putInt(str3, 2);
                    this.bundleArgs.putParcelable(str2, anchorEntity);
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
                this.bundleArgs.putBoolean(str6, true);
                this.bundleArgs.putBoolean(str5, true);
                this.bundleArgs.putBoolean(str4, true);
                this.bundleArgs.putInt(str3, 2);
                this.bundleArgs.putParcelable(str2, anchorEntity);
                this.anchorAvatarDialog.setArguments(this.bundleArgs);
                this.anchorAvatarDialog.setOnUserCardCallback(this.onUserCardCallback);
                showDialogFragment(this.anchorAvatarDialog);
            }
            this.isStartGetAnchorInfo = false;
        }
    }

    public void onAnchorInfoFail() {
        this.isStartGetAnchorInfo = false;
    }

    public void onUserCardInfoSuccess(UserEntity userEntity) {
        showUserCard(userEntity);
    }

    private void getUserBalance(int i) {
        if (AppUtils.isConsumptionPermissionUser()) {
            if (i == 0) {
                if (this.isFirstGetMyBalanceGift != 0) {
                    this.isFirstGetMyBalanceGift = false;
                    this.giftBottomDialog.setUserBalanceTip(R.string.fq_userover_loading);
                    ((SLLivePresenter) this.mPresenter).getUserOver();
                } else if (this.getUserBalanceFail != 0) {
                    this.giftBottomDialog.setUserBalanceTip(R.string.fq_userover_loading);
                    ((SLLivePresenter) this.mPresenter).getUserOver();
                }
            } else if (i == 1) {
                if (this.isFirstGetMyBalanceLottery != 0) {
                    this.isFirstGetMyBalanceLottery = false;
                    this.mLotteryDialog.setUserBalanceTip(R.string.fq_userover_loading);
                    ((SLLivePresenter) this.mPresenter).getUserOver();
                } else if (this.getUserBalanceFail != 0) {
                    this.mLotteryDialog.setUserBalanceTip(R.string.fq_userover_loading);
                    ((SLLivePresenter) this.mPresenter).getUserOver();
                }
            }
            return;
        }
        this.isFirstGetMyBalanceGift = false;
        this.isFirstGetMyBalanceLottery = false;
        this.myPriceBalance = 0.0d;
        this.myScoreBalance = 0.0d;
        i = this.giftBottomDialog;
        if (i != 0) {
            i.setUserBalance(this.myPriceBalance);
            this.giftBottomDialog.setUserScore(this.myScoreBalance);
        }
        i = this.mLotteryDialog;
        if (i != 0) {
            i.setUserBalance(this.myPriceBalance);
        }
    }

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
        if (!(TextUtils.isEmpty(myAccountEntity.score) || this.giftBottomDialog == null)) {
            this.myScoreBalance = NumberUtils.string2Double(myAccountEntity.score);
            this.giftBottomDialog.setUserScore(NumberUtils.string2Double(myAccountEntity.score));
        }
    }

    public void onUserOverFail() {
        this.getUserBalanceFail = true;
        GiftBackpackDialog giftBackpackDialog = this.giftBottomDialog;
        if (giftBackpackDialog != null) {
            giftBackpackDialog.setUserBalanceTip(R.string.fq_userover_loading_fail);
        }
        LotteryDialog lotteryDialog = this.mLotteryDialog;
        if (lotteryDialog != null) {
            lotteryDialog.setUserBalanceTip(R.string.fq_userover_loading_fail);
        }
    }

    public void onLiveAudiencesSuccess(OnLineUsersEntity onLineUsersEntity) {
        if (!(onLineUsersEntity == null || onLineUsersEntity.getUserEntityList() == null)) {
            this.mLivePusherInfoView.replaceData(onLineUsersEntity.getUserEntityList());
        }
        this.mLivePusherInfoView.updateVipCount((long) onLineUsersEntity.vipCount);
    }

    public void onPersonalGuardInfoSuccess(GuardItemEntity guardItemEntity) {
        LivePusherInfoView livePusherInfoView = this.mLivePusherInfoView;
        if (livePusherInfoView != null) {
            livePusherInfoView.updateOpenGuardInfo(guardItemEntity);
        }
    }

    public void onLivePopularitySuccess(long j) {
        this.onLineCount.set(j);
        this.mLivePusherInfoView.setLivePopularityCount(this.onLineCount.get());
    }

    public void onTaskListSuccess(List<TaskBoxEntity> list, boolean z) {
        z = this.mLiveAdBannerBottomView;
        int i = (list == null || list.isEmpty()) ? 8 : 0;
        z.setTaskBoxVisibility(i);
        TaskBoxUtils.getInstance().clearList();
        TaskBoxUtils.getInstance().setData(list);
        this.mTaskBottomDialog.setmData(list);
        this.mLiveAdBannerBottomView.refreshTaskButtonForTaskBox();
    }

    public void onTaskListFail() {
        this.mLiveAdBannerBottomView.setTaskBoxVisibility(8);
    }

    public void onTaskTakeSuccess(TaskBoxEntity taskBoxEntity) {
        taskBoxEntity.setStatus(2);
        this.mLiveAdBannerBottomView.changeRedCountForTaskBox(false);
        this.mLiveAdBannerBottomView.checkToCountdownForTaskBox();
        this.mTaskBottomDialog.updateSingleData(taskBoxEntity);
    }

    public void onTaskChangeSuccess(TaskBoxEntity taskBoxEntity) {
        this.mLiveAdBannerBottomView.changeRedCountForTaskBox(true);
        taskBoxEntity.setStatus(1);
        this.mTaskBottomDialog.updateSingleData(taskBoxEntity);
        List data = TaskBoxUtils.getInstance().getData();
        taskBoxEntity = data.indexOf(taskBoxEntity);
        int i = taskBoxEntity + 1;
        if (i < data.size()) {
            ((TaskBoxEntity) data.get(i)).setStatus(0);
            this.mTaskBottomDialog.updateSingleData((TaskBoxEntity) data.get(taskBoxEntity));
        }
        this.mLiveAdBannerBottomView.checkToCountdownForTaskBox();
    }

    public void onTrumpetStatusSuccess(TrumpetStatusEntity trumpetStatusEntity) {
        this.trumpetStatus = trumpetStatusEntity.isEnable();
        this.curTrumpetCount.set(trumpetStatusEntity.count);
        InputTextMsgForAudienceDialog inputTextMsgForAudienceDialog = this.mInputTextMsgDialog;
        if (inputTextMsgForAudienceDialog != null) {
            inputTextMsgForAudienceDialog.setTrumpetCount(trumpetStatusEntity.isEnable(), trumpetStatusEntity.count);
        }
    }

    public void onTrumpetSendSuccess() {
        showToast(R.string.fq_send_trumpet_suc);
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

    public void onTrumpetSendFail(int i) {
        if (i != 200107) {
            switch (i) {
                case 200099:
                    this.myNobilityType = -1;
                    UserInfoManager.getInstance().setNobilityType(this.myNobilityType);
                    if (this.mInputTextMsgDialog != 0) {
                        this.trumpetStatus = false;
                        this.curTrumpetCount.set(0);
                        this.mInputTextMsgDialog.setTrumpetCount(false, 0);
                        return;
                    }
                    return;
                case 200100:
                    showToast(R.string.fq_nobility_expire);
                    this.myNobilityType = -1;
                    UserInfoManager.getInstance().setNobilityType(this.myNobilityType);
                    i = this.mInputTextMsgDialog;
                    if (i != 0) {
                        this.trumpetStatus = false;
                        i.setTrumpetCount(false, this.curTrumpetCount.get());
                        return;
                    }
                    return;
                case 200101:
                    showToast(R.string.fq_trumpet_freezen);
                    i = this.mInputTextMsgDialog;
                    if (i != 0) {
                        this.trumpetStatus = false;
                        i.setTrumpetCount(false, this.curTrumpetCount.get());
                        return;
                    }
                    return;
                case 200102:
                    showToast(R.string.fq_trumpet_count_not_enough);
                    if (this.mInputTextMsgDialog != 0) {
                        this.trumpetStatus = true;
                        this.curTrumpetCount.set(0);
                        this.mInputTextMsgDialog.setTrumpetCount(true, 0);
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
        i = this.mInputTextMsgDialog;
        if (i != 0) {
            this.trumpetStatus = false;
            i.setTrumpetCount(false, this.curTrumpetCount.get());
        }
    }

    public void onFragmentConfigSuccess(PropConfigEntity propConfigEntity) {
        ComposeDialog.newInstance(propConfigEntity, true, new -$$Lambda$SLLiveFragment$U-aM1Jeq1nc1Y8xv44wvifQR3pQ()).show(getChildFragmentManager());
    }

    public /* synthetic */ void lambda$onFragmentConfigSuccess$13$SLLiveFragment(PropConfigEntity propConfigEntity) {
        ((SLLivePresenter) this.mPresenter).getUsePropService(propConfigEntity, this.liveId);
    }

    public void onUseFragmentSuccess(PropConfigEntity propConfigEntity) {
        propConfigEntity = ComposeSuccessDialog.newInstance(propConfigEntity.propUrl);
        propConfigEntity.show(getChildFragmentManager());
        propConfigEntity.setOnDismissListener(new -$$Lambda$SLLiveFragment$kcUvbiEPUn2gXdr_xmrFtC8lG5I());
    }

    public /* synthetic */ void lambda$onUseFragmentSuccess$14$SLLiveFragment(BaseRxDialogFragment baseRxDialogFragment) {
        baseRxDialogFragment = this.giftBottomDialog;
        if (baseRxDialogFragment != null) {
            baseRxDialogFragment.updateBackPackCount();
        }
    }

    public void onBoomStatusSuccess(BoomStatusEntity boomStatusEntity) {
        LotteryBoomDetailEntity lotteryBoomDetailEntity = boomStatusEntity.rich;
        boomStatusEntity = boomStatusEntity.normal;
        if (lotteryBoomDetailEntity != null && lotteryBoomDetailEntity.boomStatus > -1) {
            onLotteryBoomOpen(lotteryBoomDetailEntity.boomPropUrl, lotteryBoomDetailEntity.boomMultiple, lotteryBoomDetailEntity.boomRemainTime, lotteryBoomDetailEntity.boomTotalTime, 20);
        } else if (boomStatusEntity == null || boomStatusEntity.boomStatus <= -1) {
            onLotteryBoomClosed();
        } else {
            onLotteryBoomOpen(boomStatusEntity.boomPropUrl, boomStatusEntity.boomMultiple, boomStatusEntity.boomRemainTime, boomStatusEntity.boomTotalTime, 1);
        }
    }

    public void onBoomStatusFail() {
        onLotteryBoomClosed();
    }

    public void onPKLiveRoomFPSuccess(boolean z, boolean z2, PKRecordEntity pKRecordEntity) {
        PKRecordEntity pKRecordEntity2 = pKRecordEntity;
        if (z) {
            onLinkPKEnd(pKRecordEntity2.anchorALiveId, pKRecordEntity2.anchorAFP, pKRecordEntity2.anchorAPopularity, pKRecordEntity2.anchorAAssists, pKRecordEntity2.anchorBLiveId, pKRecordEntity2.anchorBFP, pKRecordEntity2.anchorBPopularity, pKRecordEntity2.anchorBAssists, z2);
            return;
        }
        initLinkPKAssistData(pKRecordEntity2.anchorALiveId, pKRecordEntity2.anchorAFP, pKRecordEntity2.anchorAPopularity, pKRecordEntity2.anchorAAssists, pKRecordEntity2.anchorBLiveId, pKRecordEntity2.anchorBFP, pKRecordEntity2.anchorBPopularity, pKRecordEntity2.anchorBAssists);
    }

    public void onQMInteractShowTaskSuccess(List<QMInteractTaskEntity> list) {
        this.mLiveAdBannerBottomView.initIntimateTaskList(false, list);
    }

    public void onGiftBoxListSuccess(List<GiftBoxEntity> list) {
        if (this.mGiftBoxView != null && !list.isEmpty()) {
            this.mGiftBoxView.setVisibility(0);
            this.mGiftBoxView.showBoxList(list, this.liveId);
        }
    }

    public void OnOpenGuardSuccess(GuardItemEntity guardItemEntity) {
        AppUtils.onBalanceUpdateCallback(this.mContext);
        this.myPriceBalance = NumberUtils.string2Double(guardItemEntity.getAccountBalance());
        guardItemEntity = this.giftBottomDialog;
        if (guardItemEntity != null) {
            guardItemEntity.setUserBalance(this.myPriceBalance);
        }
        ((SLLivePresenter) this.mPresenter).getPersonalGuardInfo(this.anchorId);
    }

    private void sendAdImageRequest() {
        ((SLLivePresenter) this.mPresenter).getAdImageList("2");
        ((SLLivePresenter) this.mPresenter).getAdImageList("7");
        ((SLLivePresenter) this.mPresenter).getAdImageList("3");
        ((SLLivePresenter) this.mPresenter).getLiveAdNoticeList();
    }

    public void onLiveAdListSuccess(String str, List<BannerEntity> list) {
        BaseUserEntity baseUserEntity = this.anchorItemEntity;
        String str2 = baseUserEntity == null ? "" : baseUserEntity.openId;
        if (TextUtils.equals(str, "2")) {
            LivePusherInfoView livePusherInfoView = this.mLivePusherInfoView;
            if (livePusherInfoView != null) {
                livePusherInfoView.initAdBannerImages(this.anchorAppId, str2, list);
            }
        }
        if (TextUtils.equals(str, "7")) {
            LiveAdBannerBottomView liveAdBannerBottomView = this.mLiveAdBannerBottomView;
            if (liveAdBannerBottomView != null) {
                liveAdBannerBottomView.initAdBannerImages(this.anchorAppId, str2, list);
            }
        }
        if (TextUtils.equals(str, "3") != null) {
            str = this.mLivePusherInfoView;
            if (str != null) {
                str.initVerticalAdImage(this.anchorAppId, str2, list);
            }
        }
    }

    public void onLiveAdNoticeSuccess(BannerEntity bannerEntity) {
        if (!TextUtils.isEmpty(bannerEntity.content)) {
            ChatEntity chatEntity = new ChatEntity();
            chatEntity.setMsgType(10);
            chatEntity.setMsgText(bannerEntity.content);
            this.mLiveChatMsgView.addChatMsg(chatEntity);
        }
    }

    public void onResume() {
        super.onResume();
        resumePlay();
        LivePusherInfoView livePusherInfoView = this.mLivePusherInfoView;
        if (livePusherInfoView != null) {
            livePusherInfoView.onResume();
        }
        if (this.livePayEnterView != null && isPayLiveNeedBuyTicket()) {
            this.livePayEnterView.onResume();
        }
        if (TaskBoxUtils.getInstance().isPushInBackground() && this.mTaskBottomDialog != null) {
            this.mLiveAdBannerBottomView.checkToCountdownForTaskBox();
            TaskBoxUtils.getInstance().setPushInBackground(false);
        }
        if (this.isPayLiveTipsDialog && isPayLiveNeedBuyTicket()) {
            showDialogFragment(this.payLiveTipsDialog);
        }
    }

    public void onPause() {
        super.onPause();
        pausePlay();
        LivePusherInfoView livePusherInfoView = this.mLivePusherInfoView;
        if (livePusherInfoView != null) {
            livePusherInfoView.onPause();
        }
        if (this.livePayEnterView != null && isPayLiveNeedBuyTicket()) {
            this.livePayEnterView.onPause();
        }
        if (SystemUtils.isApplicationInBackground(this.mContext)) {
            TaskBoxUtils.getInstance().setPushInBackground(true);
        }
    }

    private void changeLineReloadLoading(int i) {
        if (i != -1) {
            i = getPullStreamUrl(i);
            if (!TextUtils.isEmpty(i)) {
                this.pullStreamUrl = i;
            }
        }
        if (NetUtils.getNetWorkState() == -1) {
            showToast(getResources().getString(R.string.fq_text_no_network));
        } else {
            switchStream();
        }
    }

    private java.lang.String getPullStreamUrl(int r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r1 = this;
        r0 = r1.pullStreamUrlList;	 Catch:{ Exception -> 0x0009 }
        r2 = r0.get(r2);	 Catch:{ Exception -> 0x0009 }
        r2 = (java.lang.String) r2;	 Catch:{ Exception -> 0x0009 }
        return r2;
    L_0x0009:
        r2 = "";
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.activity.live.SLLiveFragment.getPullStreamUrl(int):java.lang.String");
    }

    private void switchStream() {
        if (isLiving()) {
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
    }

    private void resumePlay() {
        int isEnableBackgroundPlay = isEnableBackgroundPlay() ^ 1;
        RTCController rTCController = this.rtcController;
        if (rTCController != null && this.isRTCStream) {
            if (this.isLastVoiceStatusOpen) {
                rTCController.muteLocalAudio(false);
                ((SLLivePresenter) this.mPresenter).onSendQuietOptionRequest(isVoiceRoomType(), this.liveId, String.valueOf(this.liveCount), 0);
            }
            if (isEnableBackgroundPlay != 0) {
                this.rtcController.muteAllRemoteVideoAudioStreams(false);
            }
        }
        if (!this.isRTCStream && !isLiveEnd()) {
            PlayManager playManager = this.playManager;
            if (playManager != null) {
                if (isEnableBackgroundPlay != 0) {
                    playManager.resumePlay(this.isPausing);
                }
                this.isPausing = false;
            }
        }
    }

    private void pausePlay() {
        int isEnableBackgroundPlay = isEnableBackgroundPlay() ^ 1;
        if (this.rtcController != null && this.isRTCStream) {
            this.isLastVoiceStatusOpen = SPUtils.getInstance().getBoolean(ConstantUtils.MUTE_KEY) ^ true;
            if (this.isLastVoiceStatusOpen) {
                this.rtcController.muteLocalAudio(true);
                ((SLLivePresenter) this.mPresenter).onSendQuietOptionRequest(isVoiceRoomType(), this.liveId, String.valueOf(this.liveCount), 1);
            }
            if (isEnableBackgroundPlay != 0) {
                this.rtcController.muteAllRemoteVideoAudioStreams(true);
            }
        }
        if (!this.isRTCStream && !isLiveEnd()) {
            PlayManager playManager = this.playManager;
            if (playManager != null) {
                if (isEnableBackgroundPlay != 0) {
                    playManager.pausePlay();
                }
                this.isPausing = true;
            }
        }
    }

    private void stopPlay() {
        PlayManager playManager = this.playManager;
        if (playManager != null) {
            playManager.stopPlayByLiveMode();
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

    private void startPullTimeOut() {
        cancelPullTimeOut();
        this.pullTimeOutTimer = Observable.timer(10, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindUntilEvent(FragmentEvent.DESTROY)).subscribe(new -$$Lambda$SLLiveFragment$PtGLHhIBiPRnSAvVmMTEPwpAJSQ());
    }

    public /* synthetic */ void lambda$startPullTimeOut$15$SLLiveFragment(Long l) throws Exception {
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

    private void dealPlayError() {
        cancelPullTimeOut();
        if (!isLiveEnd()) {
            this.isAutoGiftDialogFromWeekStar = false;
            showReloadButton();
        }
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

    private void playBigAnim(GiftItemEntity giftItemEntity) {
        switch (giftItemEntity.bigAnimType) {
            case ConstantUtils.BIG_ANIM_GIFT_TYPE /*2304*/:
                if (!giftItemEntity.isSendSingleGift()) {
                    this.liveAnimationView.loadPropAnimation(giftItemEntity.animalUrl);
                    break;
                }
                if (!TextUtils.isEmpty(giftItemEntity.giftDirPath)) {
                    if (FileUtils.isFile(AppUtils.getLocalGiftFilePath(giftItemEntity.giftDirPath))) {
                        this.liveAnimationView.loadLocalGiftAnim(giftItemEntity);
                        break;
                    }
                }
                this.liveAnimationView.loadOnlineGiftAnim(giftItemEntity);
                break;
            case ConstantUtils.BIG_ANIM_PROP_TYPE /*2305*/:
                this.liveAnimationView.loadPropAnimation(giftItemEntity.animalUrl);
                break;
            case ConstantUtils.BIG_ANIM_OPEN_NOBILITY_TYPE /*2306*/:
                this.liveAnimationView.loadNobilityOpenBigAnimation(giftItemEntity);
                break;
            case ConstantUtils.BIG_ANIM_OPEN_GUARD_TYPE /*2307*/:
                this.liveAnimationView.loadGuardOpenBigAnim(giftItemEntity.guardType);
                break;
            default:
                return;
        }
    }

    public void onBackThreadReceiveBigAnimMsg(GiftItemEntity giftItemEntity) {
        this.curBigAnimSendUserId = giftItemEntity.userId;
        playBigAnim(giftItemEntity);
    }

    private void wsManagerNotifyBigAnim() {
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
        List localDownloadListFilterLuckyGift = GiftDownLoadManager.getInstance().getLocalDownloadListFilterLuckyGift();
        if (localDownloadListFilterLuckyGift != null) {
            if (localDownloadListFilterLuckyGift.size() != 0) {
                this.isGetGiftListFail = false;
                initGiftDialog(localDownloadListFilterLuckyGift);
                return;
            }
        }
        this.isGetGiftListFail = true;
    }

    private void initGiftDialog(List<GiftDownloadItemEntity> list) {
        GiftBackpackDialog giftBackpackDialog = this.giftBottomDialog;
        if (giftBackpackDialog == null) {
            this.giftBottomDialog = GiftBackpackDialog.create(isBluetoothConnection(), list, new SendClickListener() {
                public void onSendCallback(boolean z, boolean z2, BaseGiftBackpackEntity baseGiftBackpackEntity) {
                    if (z2) {
                        if (baseGiftBackpackEntity instanceof GiftDownloadItemEntity) {
                            SLLiveFragment.this.sendGift((GiftDownloadItemEntity) baseGiftBackpackEntity);
                        }
                    } else if (baseGiftBackpackEntity instanceof BackpackItemEntity) {
                        BackpackItemEntity backpackItemEntity = (BackpackItemEntity) baseGiftBackpackEntity;
                        if (backpackItemEntity.isNobilityTrumpetBoolean()) {
                            SLLiveFragment.this.isLotteryDialogFlag = false;
                            z = SLLiveFragment.this;
                            z.dismissDialogFragment((BaseRxDialogFragment) z.giftBottomDialog);
                            SLLiveFragment.this.showInputMsgDialog(true);
                        } else if (!backpackItemEntity.isPropFragmentBoolean()) {
                            SLLiveFragment.this.sendProp(backpackItemEntity, z);
                        } else if (NumberUtils.string2int(backpackItemEntity.count) < true) {
                            ComposeDialog.newInstance(null, false, null).show(SLLiveFragment.this.getChildFragmentManager());
                        } else {
                            ((SLLivePresenter) SLLiveFragment.this.mPresenter).getFragmentConfig(SLLiveFragment.this.liveId);
                        }
                    }
                }

                public void onRechargeCallback(View view) {
                    AppUtils.onRechargeListener(SLLiveFragment.this.mContext);
                    LogEventUtils.uploadRechargeClick(SLLiveFragment.this.getString(R.string.fq_gift_recharge_entrance));
                }

                public void onScoreCallback(View view) {
                    AppUtils.onScoreListener(SLLiveFragment.this.mContext);
                }

                public void onGoToWeekStarList() {
                    SLLiveFragment.this.isAutoGiftDialogFromWeekStar = true;
                    SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                    sLLiveFragment.mWeekStarRankingDialog = WeekStarRankingDialog.newInstance(sLLiveFragment.anchorItemEntity, new SimpleUserCardCallback() {
                        public void onAnchorItemClickListener(AnchorEntity anchorEntity) {
                            super.onAnchorItemClickListener(anchorEntity);
                            SLLiveFragment.this.isAutoGiftDialogFromWeekStar = false;
                            SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                            sLLiveFragment.dismissDialogFragment(sLLiveFragment.mWeekStarRankingDialog);
                            SLLiveFragment.this.startActivityById(anchorEntity.liveId);
                        }

                        public void onUserItemClickListener(UserEntity userEntity) {
                            super.onUserItemClickListener(userEntity);
                            if (!TextUtils.isEmpty(userEntity.getUserId())) {
                                SLLiveFragment.this.showUserCard(userEntity);
                            }
                        }
                    });
                    SLLiveFragment.this.mWeekStarRankingDialog.show(SLLiveFragment.this.getChildFragmentManager());
                    if (SLLiveFragment.this.mWeekStarRankingDialog != null) {
                        SLLiveFragment.this.mWeekStarRankingDialog.setOnDismissListener(new -$$Lambda$SLLiveFragment$31$PHVzf9QQchYLxiEFkx6v7eRTwTM());
                    }
                }

                public /* synthetic */ void lambda$onGoToWeekStarList$0$SLLiveFragment$31(BaseRxDialogFragment baseRxDialogFragment) {
                    if (SLLiveFragment.this.isAutoGiftDialogFromWeekStar != null && SLLiveFragment.this.giftBottomDialog != null && SLLiveFragment.this.giftBottomDialog.isAdded() == null) {
                        SLLiveFragment.this.giftBottomDialog.show(SLLiveFragment.this.getChildFragmentManager());
                    }
                }

                public void onOpenNobilityCallback() {
                    SLLiveFragment.this.toNobilityOpenActivity();
                }

                public void onShowLYControlWindowDialog(GiftDownloadItemEntity giftDownloadItemEntity) {
                    if (giftDownloadItemEntity.isShakeGiftFlag() == null) {
                        return;
                    }
                    if (SLLiveFragment.this.isBluetoothConnection() != null) {
                        giftDownloadItemEntity = SLLiveFragment.this;
                        giftDownloadItemEntity.dismissDialogFragment(giftDownloadItemEntity.giftBottomDialog);
                        SLLiveFragment.this.showLYControlWindowViewStub(true);
                        return;
                    }
                    SLLiveFragment.this.showToast(R.string.fq_ly_not_support_bluetooth_tips);
                }

                public void onShowShakeGiftPlayDescDialog() {
                    Fragment fragment = SLLiveFragment.this;
                    fragment.lyPlayDescDialog = CommonRuleTipsDialog.newInstance(ConstantUtils.APP_PARAM_SHAKE_GIFT_RULE, fragment.getString(R.string.fq_ly_play_desc), true, SLLiveFragment.this.getString(R.string.fq_yx_i_know), 0.57d);
                    SLLiveFragment.this.lyPlayDescDialog.show(SLLiveFragment.this.getChildFragmentManager());
                    SLLiveFragment.this.lyPlayDescDialog.setOnDismissListener(new DialogDismissListener() {
                        public void onDialogDismiss(BaseRxDialogFragment baseRxDialogFragment) {
                            baseRxDialogFragment = SLLiveFragment.this;
                            baseRxDialogFragment.showDialogFragment(baseRxDialogFragment.giftBottomDialog);
                        }
                    });
                }

                public void onThermometerBombCallback() {
                    ((SLLivePresenter) SLLiveFragment.this.mPresenter).onSendThermometerBombRequest(SLLiveFragment.this.anchorId);
                }
            });
        } else {
            giftBackpackDialog.updateGiftList(list);
        }
    }

    private void sendProp(BackpackItemEntity backpackItemEntity, boolean z) {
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
                    z.sendPropSendMessage(MessageHelper.convertToPropSend("1", backpackItemEntity.id, this.liveCount));
                }
                return;
            }
        }
        showToast(R.string.fq_text_no_network_send_prop);
    }

    private void initTaskDialog() {
        this.mLiveAdBannerBottomView.setTaskBoxVisibility(8);
        if (this.mTaskBottomDialog == null) {
            this.mTaskBottomDialog = TaskBottomDialog.create(new -$$Lambda$SLLiveFragment$chQRu992aDpK1bVXlvPoK6y-aaE());
        }
        ((SLLivePresenter) this.mPresenter).getTaskList(false);
    }

    public /* synthetic */ void lambda$initTaskDialog$16$SLLiveFragment(TaskBoxEntity taskBoxEntity) {
        if (taskBoxEntity.getStatus() == 1 && !this.isSocketError) {
            ((SLLivePresenter) this.mPresenter).getTaskTake(taskBoxEntity);
        }
    }

    private void sendGift(GiftDownloadItemEntity giftDownloadItemEntity) {
        if (giftDownloadItemEntity != null) {
            giftDownloadItemEntity = GiftDownLoadManager.getInstance().formatGiftItemEntity(giftDownloadItemEntity);
            if (!NetUtils.isNetworkAvailable()) {
                showToast(R.string.fq_text_no_network_send_gift);
            } else if (isSocketClose()) {
                showToast(R.string.fq_text_network_error_send_gift);
            } else if (giftDownloadItemEntity == null) {
                showToast(R.string.fq_please_choose_gift);
            } else if (this.getUserBalanceFail) {
                showToast(R.string.fq_userover_loading_fail);
                this.giftBottomDialog.setUserBalanceTip(R.string.fq_userover_loading);
                ((SLLivePresenter) this.mPresenter).getUserOver();
            } else if (!isSendGift(giftDownloadItemEntity)) {
                dismissDialogFragment(this.giftBottomDialog);
                if (giftDownloadItemEntity.isScoreGift() == null) {
                    AppUtils.onRechargeListener(this.mContext);
                    LogEventUtils.uploadRechargeClick(getString(R.string.fq_gift_recharge_entrance));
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
                giftDownloadItemEntity.userId = this.myUserInfoEntity.getUserId();
                giftDownloadItemEntity.avatar = UserInfoManager.getInstance().getAvatar();
                giftDownloadItemEntity.role = this.myUserInfoEntity.getRole();
                giftDownloadItemEntity.anchorId = this.anchorId;
                giftDownloadItemEntity.anchorName = this.anchorItemEntity.nickname;
                giftDownloadItemEntity.liveId = this.liveId;
                giftDownloadItemEntity.expGrade = this.myUserInfoEntity.getExpGrade();
                giftDownloadItemEntity.liveCount = this.liveCount;
                if (TextUtils.isEmpty(iPAddress)) {
                    iPAddress = "172.19.24.10";
                }
                giftDownloadItemEntity.clientIp = iPAddress;
                giftDownloadItemEntity.guardType = NumberUtils.string2int(this.guardItemEntity.userGuardType);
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
                    wsManager.sendGiftMessage(MessageHelper.convertToGiftMsg(giftDownloadItemEntity));
                }
            } else {
                onGiftResUpdateAndTips(true);
            }
        }
    }

    private boolean isSendGift(GiftItemEntity giftItemEntity) {
        double giftNum = (double) (this.giftBottomDialog.getGiftNum() == 0 ? 1 : this.giftBottomDialog.getGiftNum());
        boolean isScoreGift = giftItemEntity.isScoreGift();
        if ((giftItemEntity.isScoreGift() != null ? this.myScoreBalance : this.myPriceBalance) >= NumberUtils.mul(giftNum, NumberUtils.string2Double(giftItemEntity.price))) {
            return true;
        }
        return false;
    }

    private void showGiftPanel() {
        BaseUserEntity baseUserEntity = this.anchorItemEntity;
        LogEventUtils.uploadGiftButtonClick(baseUserEntity.openId, baseUserEntity.appId, baseUserEntity.nickname, this.liveId, this.myUserInfoEntity.expGrade);
        AnimUtils.playScaleAnim(this.giftButton);
        if (!isCanSendGift()) {
            return;
        }
        if (this.giftBottomDialog != null) {
            getUserBalance(0);
            if (!this.giftBottomDialog.isAdded()) {
                this.isLotteryDialogFlag = false;
                showDialogFragment(this.giftBottomDialog);
            }
        }
    }

    private boolean isCanSendGift() {
        if (TextUtils.equals(this.myUserInfoEntity.getUserId(), this.anchorId)) {
            showToast(R.string.fq_no_send_gift_myself);
            return false;
        } else if (this.isGetGiftListFail) {
            showToast(R.string.fq_gift_loading);
            if (!this.startGetGiftListInfo) {
                this.startGetGiftListInfo = true;
                ((SLLivePresenter) this.mPresenter).getGiftList();
            }
            return false;
        } else if (!this.isGiftListUpdating) {
            return true;
        } else {
            showToast(R.string.fq_gift_res_update);
            return false;
        }
    }

    private void playMySelfAnimOnMainThread(ResultData resultData) {
        BaseGiftBackpackEntity giftItemEntity = GiftDownLoadManager.getInstance().getGiftItemEntity(resultData.markId);
        if (giftItemEntity == null) {
            onGiftResUpdateAndTips(true);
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
                    LogEventUtils.uploadSendGift(this.anchorItemEntity, giftItemEntity, resultData.giftNum, this.liveId, this.myUserInfoEntity.expGrade);
                    updateGiftThermometerScale(giftItemEntity, resultData);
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
        LogEventUtils.uploadSendGift(this.anchorItemEntity, giftItemEntity, resultData.giftNum, this.liveId, this.myUserInfoEntity.expGrade);
        updateGiftThermometerScale(giftItemEntity, resultData);
    }

    private void playReceiveAnimGift(GiftItemEntity giftItemEntity) {
        if (giftItemEntity != null) {
            GiftAnimModel giftAnimModel = new GiftAnimModel();
            giftAnimModel.setGiftId(giftItemEntity.markId).setProp(giftItemEntity.isPropBigAnimType()).setOnLineUrl(giftItemEntity.animalUrl).setOnlineDefaultUrl(giftItemEntity.onlineDefaultUrl).setEffectType(String.valueOf(giftItemEntity.effect_type)).setGiftName(giftItemEntity.name).setGiftCount(1).setGiftPic(giftItemEntity.imgurl).setGiftPrice(giftItemEntity.price).setSendGiftTime(Long.valueOf(System.currentTimeMillis())).setCurrentStart(true).setGiftDirPath(giftItemEntity.giftDirPath).setGiftShowTime(NumberUtils.formatMillisecond(giftItemEntity.duration)).setSendIndex(giftItemEntity.sendIndex).setAnimationListener(this).setGiftNum(giftItemEntity.giftNum).setSendUserId(giftItemEntity.userId).setSendUserName(giftItemEntity.sendUserName).setSendUserExpGrade(giftItemEntity.expGrade).setSendUserGuardType(giftItemEntity.guardType).setSendUserNobilityType(giftItemEntity.nobilityType).setSendUserRole(giftItemEntity.userRole).setSendRole(giftItemEntity.role).setSendUserSex(giftItemEntity.sex).setAppId(giftItemEntity.appId).setOpenId(giftItemEntity.openId).setSendUserAvatar(giftItemEntity.avatar);
            giftAnimModel.setJumpCombo(giftItemEntity.sendIndex);
            handlerMainPost(new -$$Lambda$SLLiveFragment$KBXp5RSnqTqKgtenEQ7t_u1v9rE(this, giftAnimModel, giftItemEntity));
        }
    }

    public /* synthetic */ void lambda$playReceiveAnimGift$17$SLLiveFragment(GiftAnimModel giftAnimModel, GiftItemEntity giftItemEntity) {
        this.liveAnimationView.loadReceiveGift(giftAnimModel, giftItemEntity);
    }

    private void playReceiveAnimOnMainThread(ResultData resultData) {
        long currentTimeMillis = System.currentTimeMillis();
        BaseGiftBackpackEntity giftItemEntity = GiftDownLoadManager.getInstance().getGiftItemEntity(resultData.markId);
        if (giftItemEntity == null) {
            onGiftResUpdateAndTips(true);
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

    private void playMySelfAnimGift(GiftItemEntity giftItemEntity) {
        if (giftItemEntity != null) {
            GiftAnimModel giftAnimModel = new GiftAnimModel();
            giftAnimModel.setGiftId(giftItemEntity.markId).setProp(giftItemEntity.isPropBigAnimType()).setOnLineUrl(giftItemEntity.animalUrl).setOnlineDefaultUrl(giftItemEntity.onlineDefaultUrl).setEffectType(String.valueOf(giftItemEntity.effect_type)).setGiftName(giftItemEntity.name).setGiftCount(1).setGiftPic(giftItemEntity.imgurl).setGiftPrice(giftItemEntity.price).setSendGiftTime(Long.valueOf(System.currentTimeMillis())).setCurrentStart(true).setGiftDirPath(giftItemEntity.giftDirPath).setGiftShowTime(NumberUtils.formatMillisecond(giftItemEntity.duration)).setSendIndex(giftItemEntity.sendIndex).setAnimationListener(this).setGiftNum(giftItemEntity.giftNum).setSendUserId(this.myUserInfoEntity.getUserId()).setSendUserName(UserInfoManager.getInstance().getUserNickname()).setSendUserExpGrade(giftItemEntity.expGrade).setSendUserGuardType(giftItemEntity.guardType).setSendUserNobilityType(giftItemEntity.nobilityType).setSendUserRole(giftItemEntity.userRole).setSendRole(giftItemEntity.role).setSendUserSex(giftItemEntity.sex).setAppId(giftItemEntity.appId).setOpenId(giftItemEntity.openId).setSendUserAvatar(giftItemEntity.avatar);
            if (this.isContinueCombo) {
                giftAnimModel.setJumpCombo(giftItemEntity.sendIndex);
            } else {
                giftAnimModel.setJumpCombo(0);
            }
            handlerMainPost(new -$$Lambda$SLLiveFragment$ErdOshf_tRT5wwMm-jVNWvyRGSY(this, giftAnimModel, giftItemEntity));
        }
    }

    public /* synthetic */ void lambda$playMySelfAnimGift$18$SLLiveFragment(GiftAnimModel giftAnimModel, GiftItemEntity giftItemEntity) {
        this.liveAnimationView.loadGift(giftAnimModel, giftItemEntity);
    }

    private boolean isSocketClose() {
        if (!this.isSocketClose) {
            if (!this.isSocketError) {
                return false;
            }
        }
        return true;
    }

    private void initSocket() {
        if (this.wsManager == null) {
            addSocketTipMsg(R.string.fq_start_connect_socket);
            this.wsManager = new WsManager();
            this.wsManager.init(this, this.socketUrl, AppUtils.getSocketHeartBeatInterval());
            this.wsManager.setOnWebSocketListener(new OnWebSocketStatusListener() {
                public void onOpen(boolean z) {
                    if (SLLiveFragment.this.isTaskSocket) {
                        SLLiveFragment.this.isTaskSocket = false;
                    }
                    SLLiveFragment.this.isSocketReConn = z;
                    SLLiveFragment.this.isConnectingChatService = false;
                    SLLiveFragment.this.reConnectCountOver = false;
                    if (z) {
                        SLLiveFragment.this.addSocketTipMsg(R.string.fq_reconnect_suc);
                        SLLiveFragment.this.handlerMainPost(new -$$Lambda$SLLiveFragment$32$zcuXo-gBjVMcVF-MkFTk7ZFwRDM());
                    } else {
                        SLLiveFragment.this.addSocketTipMsg(R.string.fq_connect_suc);
                        if (AppUtils.isConsumptionPermissionUser() && SLLiveFragment.this.myselfEnterMessageEvent) {
                            z = SLLiveFragment.this;
                            z.onBackThreadReceiveMessage(z.myselfEnterMessageEvent);
                        }
                        if (SLLiveFragment.this.isBluetoothConnection() && SysConfigInfoManager.getInstance().isEnableBluetoothTease()) {
                            ((SLLivePresenter) SLLiveFragment.this.mPresenter).sendBluetoothCountdownRequest(SLLiveFragment.this.liveId, new ResultCallBack<Object>() {
                                public void onError(int i, String str) {
                                }

                                public void onSuccess(Object obj) {
                                    if (SLLiveFragment.this.lyControlWindowView == null) {
                                        obj = SLLiveFragment.this;
                                        obj.lyControlWindowView = (LYControlWindowView) obj.lyControlWindowViewStub.inflate();
                                    }
                                    SLLiveFragment.this.lyControlWindowView.startCountdown();
                                }
                            });
                        }
                    }
                    if (SLLiveFragment.this.myUserInfoEntity && SLLiveFragment.this.myUserInfoEntity.isOfflinePrivateMsg()) {
                        ((SLLivePresenter) SLLiveFragment.this.mPresenter).onSendOfflinePrivateMsg();
                    }
                    SLLiveFragment.this.isSocketClose = false;
                    SLLiveFragment.this.isSocketError = false;
                    SLLiveFragment.this.handlerMainPost(new -$$Lambda$SLLiveFragment$32$eKlgTJ9ZT6ToXBnKz7jDqmJy_ZE());
                }

                public /* synthetic */ void lambda$onOpen$0$SLLiveFragment$32() {
                    SLLiveFragment.this.changePrivateMessageNetStatus(true);
                }

                public /* synthetic */ void lambda$onOpen$1$SLLiveFragment$32() {
                    SLLiveFragment.this.tvInput.setText(R.string.fq_talk_something);
                }

                public void onClose() {
                    SLLiveFragment.this.isSocketClose = true;
                }

                public void onError(boolean z, String str) {
                    if (str == null || !str.contains("HTTP/1.1 403")) {
                        SLLiveFragment.this.isSocketError = true;
                        SLLiveFragment.this.addSocketTipMsg(R.string.fq_connect_fail);
                        return;
                    }
                    SLLiveFragment.this.startTokenDialogService();
                    SLLiveFragment.this.onFinishActivity();
                }

                public void reConnecting() {
                    SLLiveFragment.this.isConnectingChatService = true;
                    SLLiveFragment.this.addSocketTipMsg(R.string.fq_start_reconnect_socket);
                    SLLiveFragment.this.handlerMainPost(new -$$Lambda$SLLiveFragment$32$_NIOfY8AeGsPoXk4t1OSkItApNc());
                    ((SLLivePresenter) SLLiveFragment.this.mPresenter).getWebSocketAddress(SLLiveFragment.this.liveId, "2");
                }

                public /* synthetic */ void lambda$reConnecting$2$SLLiveFragment$32() {
                    SLLiveFragment.this.tvInput.setText(R.string.fq_reconnect_socket_input_title);
                }

                public void reConnectCountOver() {
                    SLLiveFragment.this.isConnectingChatService = false;
                    SLLiveFragment.this.reConnectCountOver = true;
                    SLLiveFragment.this.handlerMainPost(new -$$Lambda$SLLiveFragment$32$wsK-MbpSU4oJWrt9SkshNnmNMmI());
                }

                public /* synthetic */ void lambda$reConnectCountOver$3$SLLiveFragment$32() {
                    SLLiveFragment.this.tvInput.setText(R.string.fq_click_reconnect);
                    SLLiveFragment.this.changePrivateMessageNetStatus(false);
                }
            });
        }
    }

    public void onWebSocketAddressSuccess(WSAddressEntity wSAddressEntity) {
        this.socketUrl = AppUtils.formatLiveSocketUrl(wSAddressEntity.wsAddress, this.liveId, this.liveCount, this.myUserInfoEntity.getUserId(), "2", wSAddressEntity.k);
        wSAddressEntity = this.wsManager;
        if (wSAddressEntity != null) {
            wSAddressEntity.reconnect(this.socketUrl);
        }
    }

    public void onWebSocketAddressFail() {
        addSocketTipMsg(R.string.fq_connect_fail);
        WsManager wsManager = this.wsManager;
        if (wsManager != null) {
            wsManager.resetCount();
            this.wsManager.setStatus(WsStatus.CONNECT_FAIL);
            this.isConnectingChatService = false;
            this.reConnectCountOver = true;
            TextView textView = this.tvInput;
            if (textView != null) {
                textView.setText(R.string.fq_click_reconnect);
            }
        }
        changePrivateMessageNetStatus(false);
    }

    private void addSocketTipMsg(@StringRes int i) {
        ChatEntity chatEntity = new ChatEntity();
        chatEntity.setMsgText(getString(i));
        chatEntity.setMsgType(7);
        handlerMainPost(new -$$Lambda$SLLiveFragment$vBTTjADeIeC7XfZs4YvPSSKINyE(this, chatEntity));
    }

    public /* synthetic */ void lambda$addSocketTipMsg$19$SLLiveFragment(ChatEntity chatEntity) {
        this.mLiveChatMsgView.addChatMsg(chatEntity);
    }

    private void stopSocket() {
        WsManager wsManager = this.wsManager;
        if (wsManager != null) {
            wsManager.stopService();
            this.wsManager = null;
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBackThreadReceiveMessage(com.slzhibo.library.model.SocketMessageEvent r17) {
        /*
        r16 = this;
        r0 = r16;
        r1 = r17;
        r2 = r1.code;
        r2 = com.slzhibo.library.utils.AppUtils.isSocketEventSuc(r2);
        r4 = 0;
        r5 = 1;
        if (r2 != 0) goto L_0x0052;
    L_0x000e:
        r2 = r1.message;
        r0.showToast(r2);
        r2 = r1.code;
        r6 = r2.hashCode();
        r7 = 1445; // 0x5a5 float:2.025E-42 double:7.14E-321;
        if (r6 == r7) goto L_0x002d;
    L_0x001d:
        r7 = 1477268995; // 0x580d5603 float:6.2160223E14 double:7.2986786E-315;
        if (r6 == r7) goto L_0x0023;
    L_0x0022:
        goto L_0x0037;
    L_0x0023:
        r6 = "200500";
        r2 = r2.equals(r6);
        if (r2 == 0) goto L_0x0037;
    L_0x002b:
        r3 = 0;
        goto L_0x0038;
    L_0x002d:
        r6 = "-2";
        r2 = r2.equals(r6);
        if (r2 == 0) goto L_0x0037;
    L_0x0035:
        r3 = 1;
        goto L_0x0038;
    L_0x0037:
        r3 = -1;
    L_0x0038:
        if (r3 == 0) goto L_0x004e;
    L_0x003a:
        if (r3 == r5) goto L_0x003d;
    L_0x003c:
        goto L_0x0051;
    L_0x003d:
        r0.isNormalBan = r5;
        r1 = r1.resultData;
        r1 = r1.remainTime;
        r0.banPostTimeLeft = r1;
        r1 = new com.slzhibo.library.ui.activity.live.-$$Lambda$SLLiveFragment$hY1YoqpZUSt0pIr2X9TFG3Nz-0o;
        r1.<init>(r0);
        r0.handlerMainPost(r1);
        goto L_0x0051;
    L_0x004e:
        r0.onGiftResUpdateAndTips(r4);
    L_0x0051:
        return;
    L_0x0052:
        r2 = r1.resultData;
        if (r2 == 0) goto L_0x08b2;
    L_0x0056:
        r6 = r0.mActivity;
        r6 = r6.isFinishing();
        if (r6 != 0) goto L_0x08b2;
    L_0x005e:
        r6 = r0.mainHandler;
        if (r6 == 0) goto L_0x08b2;
    L_0x0062:
        r6 = r0.workHandler;
        if (r6 != 0) goto L_0x0068;
    L_0x0066:
        goto L_0x08b2;
    L_0x0068:
        r1 = r1.messageType;
        r6 = r1.hashCode();
        r7 = 49;
        r8 = 50;
        r9 = "assistKing";
        r10 = "nobilityTrumpetBroadcast";
        r11 = "userPrivateMessage";
        r12 = "chat";
        r13 = "generalFlutterScreen";
        r14 = "universalBroadcast";
        r15 = "openNobilityBroadcast";
        r3 = 3;
        switch(r6) {
            case -1981791680: goto L_0x03ec;
            case -1603387347: goto L_0x03e3;
            case -1598856750: goto L_0x03d8;
            case -1483460454: goto L_0x03cd;
            case -1469736309: goto L_0x03c2;
            case -1330790228: goto L_0x03b7;
            case -1302490523: goto L_0x03ac;
            case -1268961704: goto L_0x03a1;
            case -1256385881: goto L_0x0396;
            case -1244355024: goto L_0x038a;
            case -1242004544: goto L_0x037e;
            case -1099347257: goto L_0x0372;
            case -1088127726: goto L_0x0366;
            case -1052404422: goto L_0x035a;
            case -1039689911: goto L_0x034e;
            case -1033917736: goto L_0x0342;
            case -1000581427: goto L_0x0336;
            case -993690229: goto L_0x032a;
            case -992867598: goto L_0x031e;
            case -941691210: goto L_0x0314;
            case -939529900: goto L_0x0308;
            case -842142792: goto L_0x02fc;
            case -635004876: goto L_0x02f0;
            case -634778976: goto L_0x02e4;
            case -633171513: goto L_0x02d8;
            case -566357442: goto L_0x02cc;
            case -535278809: goto L_0x02c0;
            case -476274530: goto L_0x02b4;
            case -370196576: goto L_0x02aa;
            case -355282718: goto L_0x029e;
            case -339185956: goto L_0x0293;
            case -337843889: goto L_0x0288;
            case -236148015: goto L_0x027c;
            case -234370210: goto L_0x0270;
            case -148968596: goto L_0x0264;
            case -98444021: goto L_0x0258;
            case -21216891: goto L_0x024d;
            case 3052376: goto L_0x0244;
            case 3172656: goto L_0x0239;
            case 16548271: goto L_0x022f;
            case 96667762: goto L_0x0224;
            case 98509126: goto L_0x0218;
            case 99368259: goto L_0x020c;
            case 102846135: goto L_0x0201;
            case 106691808: goto L_0x01f5;
            case 116439572: goto L_0x01e9;
            case 132753966: goto L_0x01dd;
            case 154838451: goto L_0x01d1;
            case 188071978: goto L_0x01c5;
            case 317295308: goto L_0x01b9;
            case 395254178: goto L_0x01af;
            case 441119852: goto L_0x01a3;
            case 441614241: goto L_0x0197;
            case 443530333: goto L_0x018b;
            case 464591988: goto L_0x017f;
            case 487782924: goto L_0x0174;
            case 692415848: goto L_0x0168;
            case 720694193: goto L_0x015c;
            case 798249924: goto L_0x0150;
            case 805483582: goto L_0x0144;
            case 842238472: goto L_0x0138;
            case 1225787890: goto L_0x012c;
            case 1253899162: goto L_0x0120;
            case 1316826486: goto L_0x0114;
            case 1332305199: goto L_0x0108;
            case 1374344608: goto L_0x00fe;
            case 1453750945: goto L_0x00f2;
            case 1536462846: goto L_0x00e6;
            case 1585377747: goto L_0x00da;
            case 1603829384: goto L_0x00ce;
            case 1614129402: goto L_0x00c2;
            case 1680327801: goto L_0x00b6;
            case 1702862769: goto L_0x00aa;
            case 2021199175: goto L_0x009e;
            case 2076727660: goto L_0x0092;
            case 2095840248: goto L_0x0086;
            default: goto L_0x0084;
        };
    L_0x0084:
        goto L_0x03f7;
    L_0x0086:
        r6 = "audioUserLike";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x008e:
        r1 = 59;
        goto L_0x03f8;
    L_0x0092:
        r6 = "unlockContactCard";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x009a:
        r1 = 75;
        goto L_0x03f8;
    L_0x009e:
        r6 = "grabGiftBoxNotified";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x00a6:
        r1 = 24;
        goto L_0x03f8;
    L_0x00aa:
        r6 = "anchorBluetoothNotice";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x00b2:
        r1 = 69;
        goto L_0x03f8;
    L_0x00b6:
        r6 = "giftTrumpet";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x00be:
        r1 = 17;
        goto L_0x03f8;
    L_0x00c2:
        r6 = "startExplainProduct";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x00ca:
        r1 = 66;
        goto L_0x03f8;
    L_0x00ce:
        r6 = "displayShelf";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x00d6:
        r1 = 65;
        goto L_0x03f8;
    L_0x00da:
        r6 = "notifyFP";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x00e2:
        r1 = 33;
        goto L_0x03f8;
    L_0x00e6:
        r6 = "audioQuiet";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x00ee:
        r1 = 56;
        goto L_0x03f8;
    L_0x00f2:
        r6 = "updateGameRecommend";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x00fa:
        r1 = 63;
        goto L_0x03f8;
    L_0x00fe:
        r1 = r1.equals(r9);
        if (r1 == 0) goto L_0x03f7;
    L_0x0104:
        r1 = 37;
        goto L_0x03f8;
    L_0x0108:
        r6 = "audioConnectSuccess";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x0110:
        r1 = 51;
        goto L_0x03f8;
    L_0x0114:
        r6 = "intimateTaskBidFailed";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x011c:
        r1 = 47;
        goto L_0x03f8;
    L_0x0120:
        r6 = "audioConnectApply";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x0128:
        r1 = 62;
        goto L_0x03f8;
    L_0x012c:
        r6 = "liveDrawStart";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x0134:
        r1 = 38;
        goto L_0x03f8;
    L_0x0138:
        r6 = "hideShelf";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x0140:
        r1 = 64;
        goto L_0x03f8;
    L_0x0144:
        r6 = "intimateTaskStart";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x014c:
        r1 = 43;
        goto L_0x03f8;
    L_0x0150:
        r6 = "liveSetting";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x0158:
        r1 = 14;
        goto L_0x03f8;
    L_0x015c:
        r6 = "intimateTaskChargeComplete";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x0164:
        r1 = 49;
        goto L_0x03f8;
    L_0x0168:
        r6 = "audioConnectRefuse";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x0170:
        r1 = 54;
        goto L_0x03f8;
    L_0x0174:
        r6 = "liveAdminBanPost";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x017c:
        r1 = 6;
        goto L_0x03f8;
    L_0x017f:
        r6 = "voiceTranslateSubtitle";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x0187:
        r1 = 72;
        goto L_0x03f8;
    L_0x018b:
        r6 = "audioConnectInvite";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x0193:
        r1 = 53;
        goto L_0x03f8;
    L_0x0197:
        r6 = "intimateTaskShow";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x019f:
        r1 = 44;
        goto L_0x03f8;
    L_0x01a3:
        r6 = "putGiftBox";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x01ab:
        r1 = 23;
        goto L_0x03f8;
    L_0x01af:
        r1 = r1.equals(r10);
        if (r1 == 0) goto L_0x03f7;
    L_0x01b5:
        r1 = 18;
        goto L_0x03f8;
    L_0x01b9:
        r6 = "userGrade";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x01c1:
        r1 = 16;
        goto L_0x03f8;
    L_0x01c5:
        r6 = "audioPlay";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x01cd:
        r1 = 60;
        goto L_0x03f8;
    L_0x01d1:
        r6 = "endExplainProduct";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x01d9:
        r1 = 67;
        goto L_0x03f8;
    L_0x01dd:
        r6 = "firstKill";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x01e5:
        r1 = 35;
        goto L_0x03f8;
    L_0x01e9:
        r6 = "updateContactCardProgress";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x01f1:
        r1 = 73;
        goto L_0x03f8;
    L_0x01f5:
        r6 = "pkEnd";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x01fd:
        r1 = 36;
        goto L_0x03f8;
    L_0x0201:
        r6 = "leave";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x0209:
        r1 = 5;
        goto L_0x03f8;
    L_0x020c:
        r6 = "liveAdminGoOut";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x0214:
        r1 = 9;
        goto L_0x03f8;
    L_0x0218:
        r6 = "goOut";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x0220:
        r1 = 10;
        goto L_0x03f8;
    L_0x0224:
        r6 = "entry";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x022c:
        r1 = 1;
        goto L_0x03f8;
    L_0x022f:
        r1 = r1.equals(r11);
        if (r1 == 0) goto L_0x03f7;
    L_0x0235:
        r1 = 40;
        goto L_0x03f8;
    L_0x0239:
        r6 = "gift";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x0241:
        r1 = 0;
        goto L_0x03f8;
    L_0x0244:
        r1 = r1.equals(r12);
        if (r1 == 0) goto L_0x03f7;
    L_0x024a:
        r1 = 2;
        goto L_0x03f8;
    L_0x024d:
        r6 = "postInterval";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x0255:
        r1 = 4;
        goto L_0x03f8;
    L_0x0258:
        r6 = "buyShelfProduct";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x0260:
        r1 = 68;
        goto L_0x03f8;
    L_0x0264:
        r6 = "turntableStatusUpdate";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x026c:
        r1 = 27;
        goto L_0x03f8;
    L_0x0270:
        r6 = "audioCancelApply";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x0278:
        r1 = 55;
        goto L_0x03f8;
    L_0x027c:
        r6 = "liveControl";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x0284:
        r1 = 12;
        goto L_0x03f8;
    L_0x0288:
        r6 = "banPost";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x0290:
        r1 = 7;
        goto L_0x03f8;
    L_0x0293:
        r6 = "balance";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x029b:
        r1 = 3;
        goto L_0x03f8;
    L_0x029e:
        r6 = "liveDrawFinished";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x02a6:
        r1 = 39;
        goto L_0x03f8;
    L_0x02aa:
        r1 = r1.equals(r13);
        if (r1 == 0) goto L_0x03f7;
    L_0x02b0:
        r1 = 21;
        goto L_0x03f8;
    L_0x02b4:
        r6 = "anchorBluetoothTask";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x02bc:
        r1 = 70;
        goto L_0x03f8;
    L_0x02c0:
        r6 = "pkStart";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x02c8:
        r1 = 32;
        goto L_0x03f8;
    L_0x02cc:
        r6 = "buyLiveTicket";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x02d4:
        r1 = 30;
        goto L_0x03f8;
    L_0x02d8:
        r6 = "audioEnterSeat";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x02e0:
        r1 = 61;
        goto L_0x03f8;
    L_0x02e4:
        r6 = "forbidLive";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x02ec:
        r1 = 13;
        goto L_0x03f8;
    L_0x02f0:
        r6 = "audioConnect";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x02f8:
        r1 = 50;
        goto L_0x03f8;
    L_0x02fc:
        r6 = "intimateTaskRefuse";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x0304:
        r1 = 46;
        goto L_0x03f8;
    L_0x0308:
        r6 = "userBluetoothDetail";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x0310:
        r1 = 71;
        goto L_0x03f8;
    L_0x0314:
        r1 = r1.equals(r14);
        if (r1 == 0) goto L_0x03f7;
    L_0x031a:
        r1 = 19;
        goto L_0x03f8;
    L_0x031e:
        r6 = "grabGiftBoxBroadcast";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x0326:
        r1 = 25;
        goto L_0x03f8;
    L_0x032a:
        r6 = "propSend";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x0332:
        r1 = 26;
        goto L_0x03f8;
    L_0x0336:
        r6 = "audioSeatStatus";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x033e:
        r1 = 58;
        goto L_0x03f8;
    L_0x0342:
        r6 = "lianmaiSuccess";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x034a:
        r1 = 31;
        goto L_0x03f8;
    L_0x034e:
        r6 = "notify";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x0356:
        r1 = 11;
        goto L_0x03f8;
    L_0x035a:
        r6 = "updatePaidRoomPullStreamUrl";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x0362:
        r1 = 42;
        goto L_0x03f8;
    L_0x0366:
        r6 = "audioDisconnect";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x036e:
        r1 = 52;
        goto L_0x03f8;
    L_0x0372:
        r6 = "updateContactCard";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x037a:
        r1 = 74;
        goto L_0x03f8;
    L_0x037e:
        r6 = "chatReceipt";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x0386:
        r1 = 29;
        goto L_0x03f8;
    L_0x038a:
        r6 = "lianmaiEnd";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x0392:
        r1 = 34;
        goto L_0x03f8;
    L_0x0396:
        r6 = "tokenInvalidNotify";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x039e:
        r1 = 15;
        goto L_0x03f8;
    L_0x03a1:
        r6 = "intimateTaskCharge";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x03a9:
        r1 = 48;
        goto L_0x03f8;
    L_0x03ac:
        r6 = "consumeNotify";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x03b4:
        r1 = 22;
        goto L_0x03f8;
    L_0x03b7:
        r6 = "intimateTaskAccept";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x03bf:
        r1 = 45;
        goto L_0x03f8;
    L_0x03c2:
        r6 = "audioSeatChange";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x03ca:
        r1 = 57;
        goto L_0x03f8;
    L_0x03cd:
        r6 = "convertPaidRoom";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x03d5:
        r1 = 41;
        goto L_0x03f8;
    L_0x03d8:
        r6 = "banPostAll";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x03e0:
        r1 = 8;
        goto L_0x03f8;
    L_0x03e3:
        r1 = r1.equals(r15);
        if (r1 == 0) goto L_0x03f7;
    L_0x03e9:
        r1 = 20;
        goto L_0x03f8;
    L_0x03ec:
        r6 = "msgBroadcast";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x03f7;
    L_0x03f4:
        r1 = 28;
        goto L_0x03f8;
    L_0x03f7:
        r1 = -1;
    L_0x03f8:
        r6 = "1";
        switch(r1) {
            case 0: goto L_0x0891;
            case 1: goto L_0x088d;
            case 2: goto L_0x087d;
            case 3: goto L_0x0879;
            case 4: goto L_0x086e;
            case 5: goto L_0x0865;
            case 6: goto L_0x0861;
            case 7: goto L_0x085d;
            case 8: goto L_0x0859;
            case 9: goto L_0x0855;
            case 10: goto L_0x0855;
            case 11: goto L_0x0851;
            case 12: goto L_0x0847;
            case 13: goto L_0x08b2;
            case 14: goto L_0x0842;
            case 15: goto L_0x083a;
            case 16: goto L_0x080b;
            case 17: goto L_0x07e8;
            case 18: goto L_0x07e1;
            case 19: goto L_0x07da;
            case 20: goto L_0x07d3;
            case 21: goto L_0x0771;
            case 22: goto L_0x076c;
            case 23: goto L_0x0767;
            case 24: goto L_0x074d;
            case 25: goto L_0x0748;
            case 26: goto L_0x0743;
            case 27: goto L_0x0739;
            case 28: goto L_0x06f3;
            case 29: goto L_0x06e0;
            case 30: goto L_0x06db;
            case 31: goto L_0x06d1;
            case 32: goto L_0x06c7;
            case 33: goto L_0x06bd;
            case 34: goto L_0x06b3;
            case 35: goto L_0x06a9;
            case 36: goto L_0x069f;
            case 37: goto L_0x0691;
            case 38: goto L_0x0687;
            case 39: goto L_0x067d;
            case 40: goto L_0x0676;
            case 41: goto L_0x0651;
            case 42: goto L_0x0641;
            case 43: goto L_0x063c;
            case 44: goto L_0x0632;
            case 45: goto L_0x062b;
            case 46: goto L_0x062b;
            case 47: goto L_0x062b;
            case 48: goto L_0x0615;
            case 49: goto L_0x05ff;
            case 50: goto L_0x05e6;
            case 51: goto L_0x05cd;
            case 52: goto L_0x05b4;
            case 53: goto L_0x059b;
            case 54: goto L_0x0582;
            case 55: goto L_0x0569;
            case 56: goto L_0x0550;
            case 57: goto L_0x0537;
            case 58: goto L_0x051e;
            case 59: goto L_0x0505;
            case 60: goto L_0x04ec;
            case 61: goto L_0x04d3;
            case 62: goto L_0x04ba;
            case 63: goto L_0x04b0;
            case 64: goto L_0x04a1;
            case 65: goto L_0x0491;
            case 66: goto L_0x0487;
            case 67: goto L_0x047d;
            case 68: goto L_0x0473;
            case 69: goto L_0x0453;
            case 70: goto L_0x0449;
            case 71: goto L_0x043f;
            case 72: goto L_0x0435;
            case 73: goto L_0x0412;
            case 74: goto L_0x0408;
            case 75: goto L_0x03fe;
            default: goto L_0x03fd;
        };
    L_0x03fd:
        return;
    L_0x03fe:
        r1 = new com.slzhibo.library.ui.activity.live.-$$Lambda$SLLiveFragment$PXEZProgJAPNt9F7PpkK9xthiFc;
        r1.<init>(r0, r2);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x0408:
        r1 = new com.slzhibo.library.ui.activity.live.-$$Lambda$SLLiveFragment$VtlOCC66iWPBbfRlUFPDzOxX29U;
        r1.<init>(r0, r2);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x0412:
        r1 = r0.isEnableAnchorCard;
        if (r1 != 0) goto L_0x0417;
    L_0x0416:
        return;
    L_0x0417:
        r1 = r2.userId;
        r1 = com.slzhibo.library.utils.AppUtils.isCurrentLoginUser(r1);
        if (r1 != 0) goto L_0x0420;
    L_0x041f:
        return;
    L_0x0420:
        r1 = r0.anchorId;
        r3 = r2.anchorId;
        r1 = android.text.TextUtils.equals(r1, r3);
        if (r1 != 0) goto L_0x042b;
    L_0x042a:
        return;
    L_0x042b:
        r1 = new com.slzhibo.library.ui.activity.live.-$$Lambda$SLLiveFragment$AosqeuIx2oufjfzl3IoJPD-JbQc;
        r1.<init>(r0, r2);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x0435:
        r1 = new com.slzhibo.library.ui.activity.live.SLLiveFragment$59;
        r1.<init>(r2);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x043f:
        r1 = new com.slzhibo.library.ui.activity.live.SLLiveFragment$58;
        r1.<init>(r2);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x0449:
        r1 = new com.slzhibo.library.ui.activity.live.SLLiveFragment$57;
        r1.<init>(r2);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x0453:
        r1 = r0.liveItemEntity;
        if (r1 == 0) goto L_0x0469;
    L_0x0457:
        r3 = r2.isBluetoothConnection();
        r1.setBluetoothDeviceStatus(r3);
        r1 = r0.giftBottomDialog;
        if (r1 == 0) goto L_0x0469;
    L_0x0462:
        r3 = r2.isBluetoothConnection();
        r1.setBluetoothConnection(r3);
    L_0x0469:
        r1 = new com.slzhibo.library.ui.activity.live.SLLiveFragment$56;
        r1.<init>(r2);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x0473:
        r1 = new com.slzhibo.library.ui.activity.live.SLLiveFragment$55;
        r1.<init>(r2);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x047d:
        r1 = new com.slzhibo.library.ui.activity.live.SLLiveFragment$54;
        r1.<init>(r2);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x0487:
        r1 = new com.slzhibo.library.ui.activity.live.SLLiveFragment$53;
        r1.<init>(r2);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x0491:
        r1 = r0.liveItemEntity;
        r2 = r2.shelfId;
        r1.shelfId = r2;
        r1 = new com.slzhibo.library.ui.activity.live.SLLiveFragment$52;
        r1.<init>();
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x04a1:
        r1 = r0.liveItemEntity;
        r2 = 0;
        r1.shelfId = r2;
        r1 = new com.slzhibo.library.ui.activity.live.SLLiveFragment$51;
        r1.<init>();
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x04b0:
        r1 = new com.slzhibo.library.ui.activity.live.SLLiveFragment$50;
        r1.<init>(r2);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x04ba:
        r1 = r0.liveId;
        r3 = r0.liveCount;
        r3 = java.lang.String.valueOf(r3);
        r1 = r2.isCurrentLive(r1, r3);
        if (r1 != 0) goto L_0x04c9;
    L_0x04c8:
        return;
    L_0x04c9:
        r1 = new com.slzhibo.library.ui.activity.live.SLLiveFragment$49;
        r1.<init>(r2);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x04d3:
        r1 = r0.liveId;
        r3 = r0.liveCount;
        r3 = java.lang.String.valueOf(r3);
        r1 = r2.isCurrentLive(r1, r3);
        if (r1 != 0) goto L_0x04e2;
    L_0x04e1:
        return;
    L_0x04e2:
        r1 = new com.slzhibo.library.ui.activity.live.SLLiveFragment$48;
        r1.<init>(r2);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x04ec:
        r1 = r0.liveId;
        r3 = r0.liveCount;
        r3 = java.lang.String.valueOf(r3);
        r1 = r2.isCurrentLive(r1, r3);
        if (r1 != 0) goto L_0x04fb;
    L_0x04fa:
        return;
    L_0x04fb:
        r1 = new com.slzhibo.library.ui.activity.live.SLLiveFragment$47;
        r1.<init>(r2);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x0505:
        r1 = r0.liveId;
        r3 = r0.liveCount;
        r3 = java.lang.String.valueOf(r3);
        r1 = r2.isCurrentLive(r1, r3);
        if (r1 != 0) goto L_0x0514;
    L_0x0513:
        return;
    L_0x0514:
        r1 = new com.slzhibo.library.ui.activity.live.SLLiveFragment$46;
        r1.<init>(r2);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x051e:
        r1 = r0.liveId;
        r3 = r0.liveCount;
        r3 = java.lang.String.valueOf(r3);
        r1 = r2.isCurrentLive(r1, r3);
        if (r1 != 0) goto L_0x052d;
    L_0x052c:
        return;
    L_0x052d:
        r1 = new com.slzhibo.library.ui.activity.live.SLLiveFragment$45;
        r1.<init>(r2);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x0537:
        r1 = r0.liveId;
        r3 = r0.liveCount;
        r3 = java.lang.String.valueOf(r3);
        r1 = r2.isCurrentLive(r1, r3);
        if (r1 != 0) goto L_0x0546;
    L_0x0545:
        return;
    L_0x0546:
        r1 = new com.slzhibo.library.ui.activity.live.SLLiveFragment$44;
        r1.<init>(r2);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x0550:
        r1 = r0.liveId;
        r3 = r0.liveCount;
        r3 = java.lang.String.valueOf(r3);
        r1 = r2.isCurrentLive(r1, r3);
        if (r1 != 0) goto L_0x055f;
    L_0x055e:
        return;
    L_0x055f:
        r1 = new com.slzhibo.library.ui.activity.live.-$$Lambda$SLLiveFragment$a8SznhKFUY-i2k7fq3yPjuue2to;
        r1.<init>(r0, r2);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x0569:
        r1 = r0.liveId;
        r3 = r0.liveCount;
        r3 = java.lang.String.valueOf(r3);
        r1 = r2.isCurrentLive(r1, r3);
        if (r1 != 0) goto L_0x0578;
    L_0x0577:
        return;
    L_0x0578:
        r1 = new com.slzhibo.library.ui.activity.live.SLLiveFragment$43;
        r1.<init>(r2);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x0582:
        r1 = r0.liveId;
        r3 = r0.liveCount;
        r3 = java.lang.String.valueOf(r3);
        r1 = r2.isCurrentLive(r1, r3);
        if (r1 != 0) goto L_0x0591;
    L_0x0590:
        return;
    L_0x0591:
        r1 = new com.slzhibo.library.ui.activity.live.SLLiveFragment$42;
        r1.<init>(r2);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x059b:
        r1 = r0.liveId;
        r3 = r0.liveCount;
        r3 = java.lang.String.valueOf(r3);
        r1 = r2.isCurrentLive(r1, r3);
        if (r1 != 0) goto L_0x05aa;
    L_0x05a9:
        return;
    L_0x05aa:
        r1 = new com.slzhibo.library.ui.activity.live.SLLiveFragment$41;
        r1.<init>(r2);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x05b4:
        r1 = r0.liveId;
        r3 = r0.liveCount;
        r3 = java.lang.String.valueOf(r3);
        r1 = r2.isCurrentLive(r1, r3);
        if (r1 != 0) goto L_0x05c3;
    L_0x05c2:
        return;
    L_0x05c3:
        r1 = new com.slzhibo.library.ui.activity.live.SLLiveFragment$40;
        r1.<init>(r2);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x05cd:
        r1 = r0.liveId;
        r3 = r0.liveCount;
        r3 = java.lang.String.valueOf(r3);
        r1 = r2.isCurrentLive(r1, r3);
        if (r1 != 0) goto L_0x05dc;
    L_0x05db:
        return;
    L_0x05dc:
        r1 = new com.slzhibo.library.ui.activity.live.SLLiveFragment$39;
        r1.<init>(r2);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x05e6:
        r1 = r0.liveId;
        r3 = r0.liveCount;
        r3 = java.lang.String.valueOf(r3);
        r1 = r2.isCurrentLive(r1, r3);
        if (r1 != 0) goto L_0x05f5;
    L_0x05f4:
        return;
    L_0x05f5:
        r1 = new com.slzhibo.library.ui.activity.live.SLLiveFragment$38;
        r1.<init>(r2);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x05ff:
        r1 = r0.qmTaskListUserDialog;
        r1 = r0.isDialogFragmentAdded(r1);
        if (r1 == 0) goto L_0x060e;
    L_0x0607:
        r1 = r0.qmTaskListUserDialog;
        r3 = r2.taskId;
        r1.completeTaskCharge(r3);
    L_0x060e:
        r1 = r0.mLiveAdBannerBottomView;
        r1.dealIntimateTaskChargeCompleteFromSocket(r2);
        goto L_0x08b2;
    L_0x0615:
        r1 = r0.qmTaskListUserDialog;
        r1 = r0.isDialogFragmentAdded(r1);
        if (r1 == 0) goto L_0x0624;
    L_0x061d:
        r1 = r0.qmTaskListUserDialog;
        r3 = r2.intimateTaskChargeList;
        r1.updateTaskChargeList(r3);
    L_0x0624:
        r1 = r0.mLiveAdBannerBottomView;
        r1.dealIntimateTaskChargeFormSocket(r2);
        goto L_0x08b2;
    L_0x062b:
        r1 = r2.text;
        r0.showToast(r1);
        goto L_0x08b2;
    L_0x0632:
        r1 = new com.slzhibo.library.ui.activity.live.SLLiveFragment$37;
        r1.<init>(r2);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x063c:
        r0.dealIntimateTaskFromSocket(r2);
        goto L_0x08b2;
    L_0x0641:
        r1 = r0.mPresenter;
        r1 = (com.slzhibo.library.ui.presenter.SLLivePresenter) r1;
        r3 = 3;
        r5 = new com.slzhibo.library.ui.activity.live.SLLiveFragment$36;
        r5.<init>(r2);
        r1.onTimerDelayAction(r3, r5);
        goto L_0x08b2;
    L_0x0651:
        r1 = r16.isLiveEnd();
        if (r1 == 0) goto L_0x0658;
    L_0x0657:
        return;
    L_0x0658:
        r0.isPayLive = r5;
        r1 = r2.chargeType;
        r0.chargeType = r1;
        r1 = r2.chargePrice;
        r0.ticketPrice = r1;
        r1 = r0.liveListItemEntity;
        r3 = r0.chargeType;
        r1.chargeType = r3;
        r3 = r0.ticketPrice;
        r1.ticketPrice = r3;
        r1 = new com.slzhibo.library.ui.activity.live.SLLiveFragment$35;
        r1.<init>(r2);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x0676:
        r2.sysNoticeType = r11;
        r0.dealPrivateMsgFromSocket(r2);
        goto L_0x08b2;
    L_0x067d:
        r1 = new com.slzhibo.library.ui.activity.live.SLLiveFragment$34;
        r1.<init>();
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x0687:
        r1 = new com.slzhibo.library.ui.activity.live.SLLiveFragment$33;
        r1.<init>(r2);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x0691:
        r1 = r16.isLiveEnd();
        if (r1 == 0) goto L_0x0698;
    L_0x0697:
        return;
    L_0x0698:
        r2.sysNoticeType = r9;
        r0.dealGameNoticeMsgFromSocket(r2);
        goto L_0x08b2;
    L_0x069f:
        r1 = new com.slzhibo.library.ui.activity.live.-$$Lambda$SLLiveFragment$szW3lj3LI12Yd8eMUwx4IwtGPHw;
        r1.<init>(r0, r2);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x06a9:
        r1 = new com.slzhibo.library.ui.activity.live.-$$Lambda$SLLiveFragment$k51AiaaA8dzkHupfJl57YazyJ7c;
        r1.<init>(r0, r2);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x06b3:
        r1 = new com.slzhibo.library.ui.activity.live.-$$Lambda$SLLiveFragment$8cz5nPnE9DCqpWkprKR6Wnmc4y8;
        r1.<init>(r0);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x06bd:
        r1 = new com.slzhibo.library.ui.activity.live.-$$Lambda$SLLiveFragment$bXDbWNNJEpl_DMB0VjzGGNWh3bI;
        r1.<init>(r0, r2);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x06c7:
        r1 = new com.slzhibo.library.ui.activity.live.-$$Lambda$SLLiveFragment$KNfESfqfgpqK7jqkNSFz8DZ5-zI;
        r1.<init>(r0, r2);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x06d1:
        r1 = new com.slzhibo.library.ui.activity.live.-$$Lambda$SLLiveFragment$og4sWrCCe_xVqU-fSEN2x6R4d5E;
        r1.<init>(r0, r2);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x06db:
        r0.updateAnchorContribution(r2);
        goto L_0x08b2;
    L_0x06e0:
        r1 = r2.senderId;
        r3 = r2.messageId;
        r4 = r2.status;
        com.slzhibo.library.utils.DBUtils.updatePrivateMsgDetail(r1, r3, r4);
        r1 = new com.slzhibo.library.ui.activity.live.-$$Lambda$SLLiveFragment$y7NNcF_fnIO4L3axmgemW8RDZ9A;
        r1.<init>(r0, r2);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x06f3:
        r1 = r2.gameId;
        r1 = com.slzhibo.library.utils.CacheUtils.isLocalCacheComponents(r1);
        if (r1 != 0) goto L_0x06fc;
    L_0x06fb:
        return;
    L_0x06fc:
        r1 = r2.type;
        r3 = r1.hashCode();
        if (r3 == r7) goto L_0x0711;
    L_0x0704:
        if (r3 == r8) goto L_0x0707;
    L_0x0706:
        goto L_0x0718;
    L_0x0707:
        r3 = "2";
        r1 = r1.equals(r3);
        if (r1 == 0) goto L_0x0718;
    L_0x070f:
        r4 = 1;
        goto L_0x0719;
    L_0x0711:
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x0718;
    L_0x0717:
        goto L_0x0719;
    L_0x0718:
        r4 = -1;
    L_0x0719:
        if (r4 == 0) goto L_0x0734;
    L_0x071b:
        if (r4 == r5) goto L_0x071f;
    L_0x071d:
        goto L_0x08b2;
    L_0x071f:
        r1 = "msgBroadcastGame";
        r2.sysNoticeType = r1;
        r1 = com.blankj.utilcode.util.SPUtils.getInstance();
        r3 = "NOT_NOTICE_GAME_KEY";
        r1 = r1.getBoolean(r3, r5);
        if (r1 == 0) goto L_0x08b2;
    L_0x072f:
        r0.dealGameNoticeMsgFromSocket(r2);
        goto L_0x08b2;
    L_0x0734:
        r0.dealBroadcastMsgFromSocket(r2);
        goto L_0x08b2;
    L_0x0739:
        r1 = new com.slzhibo.library.ui.activity.live.-$$Lambda$SLLiveFragment$hLok2xWpfjd7C6N13JYe2pt647I;
        r1.<init>(r0, r2);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x0743:
        r0.dealPropMsgFormSocket(r2);
        goto L_0x08b2;
    L_0x0748:
        r0.dealGiftBoxMsg(r2);
        goto L_0x08b2;
    L_0x074d:
        r1 = com.slzhibo.library.R.string.fq_gift_box_toast_tips;
        r3 = new java.lang.Object[r3];
        r6 = r2.presenterName;
        r3[r4] = r6;
        r4 = r2.propNum;
        r3[r5] = r4;
        r2 = r2.propName;
        r4 = 2;
        r3[r4] = r2;
        r1 = r0.getString(r1, r3);
        r0.showToast(r1);
        goto L_0x08b2;
    L_0x0767:
        r0.dealGiftBoxMsgFromSocket(r2);
        goto L_0x08b2;
    L_0x076c:
        r0.dealConsumeMsgFormSocket(r2);
        goto L_0x08b2;
    L_0x0771:
        r2.sysNoticeType = r13;
        r1 = r2.type;
        r6 = r1.hashCode();
        switch(r6) {
            case -1671569065: goto L_0x079a;
            case -648591709: goto L_0x0790;
            case 989204668: goto L_0x0787;
            case 1525144764: goto L_0x077d;
            default: goto L_0x077c;
        };
    L_0x077c:
        goto L_0x07a4;
    L_0x077d:
        r4 = "hitNotify";
        r1 = r1.equals(r4);
        if (r1 == 0) goto L_0x07a4;
    L_0x0785:
        r4 = 1;
        goto L_0x07a5;
    L_0x0787:
        r6 = "recommend";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x07a4;
    L_0x078f:
        goto L_0x07a5;
    L_0x0790:
        r4 = "dayRankUp";
        r1 = r1.equals(r4);
        if (r1 == 0) goto L_0x07a4;
    L_0x0798:
        r4 = 2;
        goto L_0x07a5;
    L_0x079a:
        r4 = "startLiveNotify";
        r1 = r1.equals(r4);
        if (r1 == 0) goto L_0x07a4;
    L_0x07a2:
        r4 = 3;
        goto L_0x07a5;
    L_0x07a4:
        r4 = -1;
    L_0x07a5:
        if (r4 == 0) goto L_0x07ce;
    L_0x07a7:
        if (r4 == r5) goto L_0x07c2;
    L_0x07a9:
        r1 = 2;
        if (r4 == r1) goto L_0x07b9;
    L_0x07ac:
        if (r4 == r3) goto L_0x07b0;
    L_0x07ae:
        goto L_0x08b2;
    L_0x07b0:
        r1 = "startLiveNotify";
        r2.sysNoticeType = r1;
        r0.dealAnchorInfoNoticeMsgFromSocket(r2);
        goto L_0x08b2;
    L_0x07b9:
        r1 = "dayRankUp";
        r2.sysNoticeType = r1;
        r0.dealAnchorInfoNoticeMsgFromSocket(r2);
        goto L_0x08b2;
    L_0x07c2:
        r1 = com.slzhibo.library.utils.AppUtils.isEnableTurntable();
        if (r1 != 0) goto L_0x07c9;
    L_0x07c8:
        return;
    L_0x07c9:
        r0.dealSysLuckMsgFromSocket(r2);
        goto L_0x08b2;
    L_0x07ce:
        r0.dealSysNoticeMsgFromSocket(r2);
        goto L_0x08b2;
    L_0x07d3:
        r2.sysNoticeType = r15;
        r0.dealSysNoticeMsgFromSocket(r2);
        goto L_0x08b2;
    L_0x07da:
        r2.sysNoticeType = r14;
        r0.dealSysNoticeMsgFromSocket(r2);
        goto L_0x08b2;
    L_0x07e1:
        r2.sysNoticeType = r10;
        r0.dealSysNoticeMsgFromSocket(r2);
        goto L_0x08b2;
    L_0x07e8:
        r1 = r2.isQMTaskGift();
        if (r1 == 0) goto L_0x0806;
    L_0x07ee:
        r1 = r2.giftNum;
        r1 = com.slzhibo.library.utils.NumberUtils.string2int(r1);
        if (r1 <= r5) goto L_0x0806;
    L_0x07f6:
        r1 = r2.giftNum;
        r1 = com.slzhibo.library.utils.NumberUtils.string2int(r1);
        r2.giftNum = r6;
    L_0x07fe:
        if (r4 >= r1) goto L_0x08b2;
    L_0x0800:
        r0.dealGiftNoticeMsgFromSocket(r2);
        r4 = r4 + 1;
        goto L_0x07fe;
    L_0x0806:
        r0.dealGiftNoticeMsgFromSocket(r2);
        goto L_0x08b2;
    L_0x080b:
        r1 = r2.userId;
        r3 = r0.myUserInfoEntity;
        r3 = r3.getUserId();
        r1 = android.text.TextUtils.equals(r1, r3);
        if (r1 == 0) goto L_0x082d;
    L_0x0819:
        r1 = r0.myUserInfoEntity;
        r3 = r2.afterGrade;
        r1.setExpGrade(r3);
        r1 = r0.mInputTextMsgDialog;
        if (r1 == 0) goto L_0x082d;
    L_0x0824:
        r3 = r0.myUserInfoEntity;
        r3 = r3.getExpGrade();
        r1.setMyUserGrade(r3);
    L_0x082d:
        r1 = new com.slzhibo.library.ui.activity.live.-$$Lambda$SLLiveFragment$itTcz8OOhy6oW1Cpq-CYyBu25pc;
        r1.<init>(r0);
        r0.handlerMainPost(r1);
        r0.dealExpGradeUpdate(r2);
        goto L_0x08b2;
    L_0x083a:
        r16.startTokenDialogService();
        r16.onFinishActivity();
        goto L_0x08b2;
    L_0x0842:
        r0.dealLiveSettingMsgFromSocket(r2);
        goto L_0x08b2;
    L_0x0847:
        r1 = new com.slzhibo.library.ui.activity.live.-$$Lambda$SLLiveFragment$RqPs1s36g7BPMvmO5kz5ixaw3BI;
        r1.<init>(r0, r2);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x0851:
        r0.dealNotifyMsgFromSocket(r2);
        goto L_0x08b2;
    L_0x0855:
        r0.dealKickOutMsgFromSocket(r2);
        goto L_0x08b2;
    L_0x0859:
        r0.dealBannedAllPostMsgFormSocket(r2);
        goto L_0x08b2;
    L_0x085d:
        r0.dealBanPostMsgFromSocket(r2);
        goto L_0x08b2;
    L_0x0861:
        r0.dealSuperBanPostMsgFromSocket(r2);
        goto L_0x08b2;
    L_0x0865:
        r1 = new com.slzhibo.library.ui.activity.live.-$$Lambda$SLLiveFragment$BfpLSWGLQDcmBpHgYepfaKVWp0k;
        r1.<init>(r0, r2);
        r0.handlerMainPost(r1);
        goto L_0x08b2;
    L_0x086e:
        r1 = r2.postIntervalTimes;
        r1 = com.slzhibo.library.utils.NumberUtils.string2int(r1);
        if (r1 < 0) goto L_0x08b2;
    L_0x0876:
        r0.postIntervalTimes = r1;
        goto L_0x08b2;
    L_0x0879:
        r0.dealUserBalanceMsgFromSocket(r2);
        goto L_0x08b2;
    L_0x087d:
        r1 = r2.isPrivateMsg();
        if (r1 == 0) goto L_0x0889;
    L_0x0883:
        r2.sysNoticeType = r12;
        r0.dealPrivateMsgFromSocket(r2);
        goto L_0x08b2;
    L_0x0889:
        r0.dealChatMsgFromSocket(r2);
        goto L_0x08b2;
    L_0x088d:
        r0.dealEnterMsgFromSocket(r2);
        goto L_0x08b2;
    L_0x0891:
        r1 = r2.isQMTaskGift();
        if (r1 == 0) goto L_0x08af;
    L_0x0897:
        r1 = r2.giftNum;
        r1 = com.slzhibo.library.utils.NumberUtils.string2int(r1);
        if (r1 <= r5) goto L_0x08af;
    L_0x089f:
        r1 = r2.giftNum;
        r1 = com.slzhibo.library.utils.NumberUtils.string2int(r1);
        r2.giftNum = r6;
    L_0x08a7:
        if (r4 >= r1) goto L_0x08b2;
    L_0x08a9:
        r0.dealGiftMsgFormSocket(r2);
        r4 = r4 + 1;
        goto L_0x08a7;
    L_0x08af:
        r0.dealGiftMsgFormSocket(r2);
    L_0x08b2:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.activity.live.SLLiveFragment.onBackThreadReceiveMessage(com.slzhibo.library.model.SocketMessageEvent):void");
    }

    public /* synthetic */ void lambda$onBackThreadReceiveMessage$20$SLLiveFragment() {
        initBan();
    }

    public /* synthetic */ void lambda$onBackThreadReceiveMessage$21$SLLiveFragment(ResultData resultData) {
        dealLeaveMsgFromSocket(resultData);
    }

    public /* synthetic */ void lambda$onBackThreadReceiveMessage$22$SLLiveFragment(ResultData resultData) {
        dealLiveControlMsgFromSocket(resultData);
    }

    public /* synthetic */ void lambda$onBackThreadReceiveMessage$23$SLLiveFragment() {
        LivePusherInfoView livePusherInfoView = this.mLivePusherInfoView;
        if (livePusherInfoView != null) {
            livePusherInfoView.updateUserGradeInfo(this.myUserInfoEntity.getExpGrade());
        }
    }

    public /* synthetic */ void lambda$onBackThreadReceiveMessage$24$SLLiveFragment(ResultData resultData) {
        dealLotteryMsgFromSocket(resultData);
    }

    public /* synthetic */ void lambda$onBackThreadReceiveMessage$25$SLLiveFragment(ResultData resultData) {
        Fragment fragment = this.privateMsgDialog;
        if (fragment != null && fragment.isAdded()) {
            this.privateMsgDialog.changeMsgStatus(resultData.messageId, resultData.status);
        }
    }

    public /* synthetic */ void lambda$onBackThreadReceiveMessage$26$SLLiveFragment(ResultData resultData) {
        SLLiveFragment sLLiveFragment = this;
        ResultData resultData2 = resultData;
        if (!isLiveEnd()) {
            String str = sLLiveFragment.liveId;
            BaseUserEntity baseUserEntity = sLLiveFragment.anchorItemEntity;
            showLinkPKLayoutView(str, baseUserEntity.nickname, baseUserEntity.avatar, resultData2.matcherUserId, resultData2.matcherLiveId, resultData2.matcherAvatar, resultData2.matcherUserName, 0, 0, false, false);
        }
    }

    public /* synthetic */ void lambda$onBackThreadReceiveMessage$27$SLLiveFragment(ResultData resultData) {
        if (!isLiveEnd()) {
            this.linkMicPKType.set(280);
            PKInfoView pKInfoView = this.mPKInfoView;
            if (pKInfoView != null) {
                pKInfoView.onPKStart(NumberUtils.string2long(resultData.pkCountDownTime), NumberUtils.string2long(resultData.punishCountDownTime));
            }
        }
    }

    public /* synthetic */ void lambda$onBackThreadReceiveMessage$28$SLLiveFragment(ResultData resultData) {
        if (!isLiveEnd()) {
            initLinkPKAssistData(resultData.anchorALiveId, resultData.anchorAFP, resultData.anchorAPopularity, resultData.anchorAAssists, resultData.anchorBLiveId, resultData.anchorBFP, resultData.anchorBPopularity, resultData.anchorBAssists);
        }
    }

    public /* synthetic */ void lambda$onBackThreadReceiveMessage$29$SLLiveFragment() {
        if (!isLiveEnd()) {
            dismissDialogFragment(this.pkRankDialog);
            stopLinkMicPk();
        }
    }

    public /* synthetic */ void lambda$onBackThreadReceiveMessage$30$SLLiveFragment(ResultData resultData) {
        if (!isLiveEnd()) {
            PKInfoView pKInfoView = this.mPKInfoView;
            if (pKInfoView != null) {
                pKInfoView.dealFirstKill(resultData.liveId, resultData.avatar);
            }
        }
    }

    public /* synthetic */ void lambda$onBackThreadReceiveMessage$31$SLLiveFragment(ResultData resultData) {
        if (!isLiveEnd()) {
            stopPKTimerDisposable();
            onLinkPKEnd(resultData.anchorALiveId, resultData.anchorAFP, resultData.anchorAPopularity, resultData.anchorAAssists, resultData.anchorBLiveId, resultData.anchorBFP, resultData.anchorBPopularity, resultData.anchorBAssists, false);
        }
    }

    public /* synthetic */ void lambda$onBackThreadReceiveMessage$32$SLLiveFragment(ResultData resultData) {
        if (AppUtils.isCurrentLoginUser(resultData.userId)) {
            RTCController rTCController = this.rtcController;
            if (rTCController != null) {
                rTCController.muteLocalAudio(resultData.isMuteStatus());
                showToast(!resultData.isMuteStatus() ? R.string.fq_yy_user_open_microphone_tips : R.string.fq_yy_user_disable_microphone_tips);
                SPUtils.getInstance().put(ConstantUtils.MUTE_KEY, resultData.isMuteStatus());
            }
            if (resultData.isToastMsg()) {
                showToast(resultData.text);
            }
        }
        if (isVoiceRoomType()) {
            this.yyLinkSeatListView.switchUserMuteMode(resultData.userId, resultData.isMuteStatus() ^ 1);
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

    public /* synthetic */ void lambda$onBackThreadReceiveMessage$33$SLLiveFragment(ResultData resultData) {
        if (this.mLivePusherInfoView != null) {
            SJAnchorCardInfoEntity sJAnchorCardInfoEntity = new SJAnchorCardInfoEntity();
            sJAnchorCardInfoEntity.state = resultData.state;
            sJAnchorCardInfoEntity.progress = NumberUtils.string2int(resultData.progress);
            sJAnchorCardInfoEntity.threshold = NumberUtils.string2int(resultData.threshold);
            this.mLivePusherInfoView.initAnchorCard(sJAnchorCardInfoEntity);
        }
    }

    public /* synthetic */ void lambda$onBackThreadReceiveMessage$34$SLLiveFragment(ResultData resultData) {
        this.isEnableAnchorCard = resultData.isEnableAnchorCard();
        updateEnableAnchorCardAction();
        if (isDialogFragmentAdded(this.sjAnchorCardMoreDialog) != null) {
            this.sjAnchorCardMoreDialog.updateEnableAnchorCardStatus(this.isEnableAnchorCard);
        }
    }

    public /* synthetic */ void lambda$onBackThreadReceiveMessage$35$SLLiveFragment(ResultData resultData) {
        Object obj = resultData.userId;
        if (!TextUtils.isEmpty(obj)) {
            ChatEntity chatEntity = new ChatEntity();
            chatEntity.setTargetId(obj);
            chatEntity.setTargetName(resultData.userName);
            chatEntity.setMsgText(getString(R.string.fq_sj_go_unlock_msg_tips_2));
            chatEntity.setMsgType(24);
            this.mLiveChatMsgView.addChatMsg(chatEntity);
        }
    }

    private void dealIntimateTaskFromSocket(ResultData resultData) {
        synchronized (SLLiveFragment.class) {
            if (this.intimateTaskQueue == null) {
                this.intimateTaskQueue = new ConcurrentLinkedQueue();
            }
            if (this.intimateTaskQueue.size() == CodeState.IPFSSDKCodeTimeout) {
                this.intimateTaskQueue.poll();
            }
            this.intimateTaskQueue.offer(resultData);
            sendWorkHandlerEmptyMessage(ConstantUtils.INTIMATE_TASK_NOTICE);
        }
    }

    private void dealPrivateMsgFromSocket(ResultData resultData) {
        synchronized (SLLiveFragment.class) {
            if (this.privateMsgQueue == null) {
                this.privateMsgQueue = new ConcurrentLinkedQueue();
            }
            if (this.privateMsgQueue.size() == CodeState.IPFSSDKCodeTimeout) {
                this.privateMsgQueue.poll();
            }
            this.privateMsgQueue.offer(resultData);
            sendWorkHandlerEmptyMessage(10006);
        }
    }

    private void dealGameNoticeMsgFromSocket(ResultData resultData) {
        synchronized (SLLiveFragment.class) {
            if (this.gameNoticeQueue == null) {
                this.gameNoticeQueue = new ConcurrentLinkedQueue();
            }
            if (this.gameNoticeQueue.size() == CodeState.IPFSSDKCodeTimeout) {
                this.gameNoticeQueue.poll();
            }
            this.gameNoticeQueue.offer(resultData);
        }
        sendWorkHandlerEmptyMessage(ConstantUtils.GAME_NOTICE);
    }

    private void dealLotteryMsgFromSocket(ResultData resultData) {
        if (AppUtils.isEnableTurntable() && !isLuxuryBoomStatus()) {
            onLotteryBoomOpen(resultData.propUrl, resultData.boomMultiple, resultData.boomRemainTime, resultData.boomTotalTime, resultData.turntableType);
            Fragment fragment = this.mLotteryDialog;
            if (fragment != null && fragment.isResumed()) {
                this.mLotteryDialog.executeBoom(resultData.turntableType == 20 ? true : null);
            }
        }
    }

    private void dealSysLuckMsgFromSocket(ResultData resultData) {
        synchronized (SLLiveFragment.class) {
            if (this.luckNoticeQueue == null) {
                this.luckNoticeQueue = new ConcurrentLinkedQueue();
            }
            if (this.luckNoticeQueue.size() == CodeState.IPFSSDKCodeTimeout) {
                this.luckNoticeQueue.poll();
            }
            this.luckNoticeQueue.offer(resultData);
        }
        sendWorkHandlerEmptyMessageDelayed(ConstantUtils.SYS_LUCK_HIT, DanmakuFactory.MIN_DANMAKU_DURATION);
    }

    private void dealGiftBoxMsgFromSocket(ResultData resultData) {
        handlerMainPost(new -$$Lambda$SLLiveFragment$8UuHlpUE7s_26O9uOsU1g9WIeik(this, resultData));
    }

    public /* synthetic */ void lambda$dealGiftBoxMsgFromSocket$36$SLLiveFragment(ResultData resultData) {
        GiftBoxEntity giftBoxEntity = new GiftBoxEntity();
        giftBoxEntity.expirationTime = NumberUtils.string2long(resultData.expirationTime);
        giftBoxEntity.openTime = NumberUtils.string2long(resultData.openTime);
        giftBoxEntity.giftBoxUniqueCode = resultData.giftBoxUniqueCode;
        giftBoxEntity.presenterAvatar = resultData.presenterAvatar;
        giftBoxEntity.presenterId = resultData.presenterId;
        giftBoxEntity.presenterName = resultData.presenterName;
        giftBoxEntity.userId = this.myUserInfoEntity.getUserId();
        giftBoxEntity.liveId = this.liveId;
        resultData = this.mGiftBoxView;
        if (resultData != null) {
            resultData.setVisibility(0);
            this.mGiftBoxView.addOneBox(giftBoxEntity);
        }
    }

    private void dealGiftNoticeMsgFromSocket(ResultData resultData) {
        synchronized (SLLiveFragment.class) {
            if (this.giftNoticeQueue == null) {
                this.giftNoticeQueue = new ConcurrentLinkedQueue();
            }
            if (this.giftNoticeQueue.size() == CodeState.IPFSSDKCodeTimeout) {
                this.giftNoticeQueue.poll();
            }
            this.giftNoticeQueue.offer(resultData);
        }
        sendWorkHandlerEmptyMessage(10004);
    }

    private void dealAnchorInfoNoticeMsgFromSocket(ResultData resultData) {
        synchronized (SLLiveFragment.class) {
            if (this.anchorInfoNoticeQueue == null) {
                this.anchorInfoNoticeQueue = new ConcurrentLinkedQueue();
            }
            if (this.anchorInfoNoticeQueue.size() == CodeState.IPFSSDKCodeTimeout) {
                this.anchorInfoNoticeQueue.poll();
            }
            this.anchorInfoNoticeQueue.offer(resultData);
        }
        sendWorkHandlerEmptyMessage(ConstantUtils.ANCHOR_INFO_NOTICE);
    }

    private void dealSysNoticeMsgFromSocket(ResultData resultData) {
        synchronized (SLLiveFragment.class) {
            if (this.sysNoticeQueue == null) {
                this.sysNoticeQueue = new ConcurrentLinkedQueue();
            }
            if (this.sysNoticeQueue.size() == CodeState.IPFSSDKCodeTimeout) {
                this.sysNoticeQueue.poll();
            }
            this.sysNoticeQueue.offer(resultData);
        }
        sendWorkHandlerEmptyMessage(10005);
    }

    private void dealConsumeMsgFormSocket(ResultData resultData) {
        int i;
        updateAnchorContribution(resultData);
        String str = resultData.type;
        int hashCode = str.hashCode();
        if (hashCode != -903754697) {
            if (hashCode != -736437516) {
                if (hashCode == 1524196987) {
                    if (str.equals(ConstantUtils.SOCKET_CONSUME_TYPE_OPEN_GUARD)) {
                        i = 0;
                        if (i == 0) {
                            if (isVoiceRoomType()) {
                                this.yyLinkSeatListView.updateUserGuardType(resultData.userId, resultData.guardType);
                            }
                            handlerMainPost(new -$$Lambda$SLLiveFragment$Gctd6OsUfXNHO7L-pnxSMVrrimE(this, resultData));
                            addBigAnim(resultData, ConstantUtils.BIG_ANIM_OPEN_GUARD_TYPE);
                            this.liveAnimationView.loadGuardOpenAnimation(resultData);
                        } else if (i == 1) {
                            if (TextUtils.equals(this.myUserInfoEntity.getUserId(), resultData.userId)) {
                                ((SLLivePresenter) this.mPresenter).getTrumpetStatus();
                                handlerMainPost(new -$$Lambda$SLLiveFragment$DcbYvub_yVbEcSMLfOeQmQ-64nE());
                                this.myNobilityType = resultData.nobilityType;
                                UserInfoManager.getInstance().setNobilityType(this.myNobilityType);
                            }
                            if (isVoiceRoomType()) {
                                this.yyLinkSeatListView.updateUserNobility(resultData.userId, resultData.nobilityType);
                            }
                            handlerMainPost(new -$$Lambda$SLLiveFragment$asVyAySAftZAI9xcSoGzZEnd3wc(this, resultData));
                            if (resultData.isBigAnimRegionShowNotify() && AppUtils.isCanShowOpenNobilityAnim(resultData.nobilityType)) {
                                addBigAnim(resultData, ConstantUtils.BIG_ANIM_OPEN_NOBILITY_TYPE);
                            }
                            if (!resultData.isLeftAnimRegionShowNotify()) {
                                this.liveAnimationView.loadNobilityOpenAnimation(resultData);
                            }
                        } else if (i == 2) {
                            if (TextUtils.equals(this.myUserInfoEntity.getUserId(), resultData.userId)) {
                                ((SLLivePresenter) this.mPresenter).getTrumpetStatus();
                                handlerMainPost(new -$$Lambda$SLLiveFragment$wPaxG5s3717-XCWeRuvMCr0opj8());
                                this.myNobilityType = resultData.nobilityType;
                                UserInfoManager.getInstance().setNobilityType(this.myNobilityType);
                            }
                            handlerMainPost(new -$$Lambda$SLLiveFragment$3EOrFxGt0CqFC65K5Qjt2SyZibk(this, resultData));
                        }
                    }
                }
            } else if (str.equals("openNobility")) {
                i = 1;
                if (i == 0) {
                    if (isVoiceRoomType()) {
                        this.yyLinkSeatListView.updateUserGuardType(resultData.userId, resultData.guardType);
                    }
                    handlerMainPost(new -$$Lambda$SLLiveFragment$Gctd6OsUfXNHO7L-pnxSMVrrimE(this, resultData));
                    addBigAnim(resultData, ConstantUtils.BIG_ANIM_OPEN_GUARD_TYPE);
                    this.liveAnimationView.loadGuardOpenAnimation(resultData);
                } else if (i == 1) {
                    if (TextUtils.equals(this.myUserInfoEntity.getUserId(), resultData.userId)) {
                        ((SLLivePresenter) this.mPresenter).getTrumpetStatus();
                        handlerMainPost(new -$$Lambda$SLLiveFragment$DcbYvub_yVbEcSMLfOeQmQ-64nE());
                        this.myNobilityType = resultData.nobilityType;
                        UserInfoManager.getInstance().setNobilityType(this.myNobilityType);
                    }
                    if (isVoiceRoomType()) {
                        this.yyLinkSeatListView.updateUserNobility(resultData.userId, resultData.nobilityType);
                    }
                    handlerMainPost(new -$$Lambda$SLLiveFragment$asVyAySAftZAI9xcSoGzZEnd3wc(this, resultData));
                    addBigAnim(resultData, ConstantUtils.BIG_ANIM_OPEN_NOBILITY_TYPE);
                    if (!resultData.isLeftAnimRegionShowNotify()) {
                        this.liveAnimationView.loadNobilityOpenAnimation(resultData);
                    }
                } else if (i == 2) {
                    if (TextUtils.equals(this.myUserInfoEntity.getUserId(), resultData.userId)) {
                        ((SLLivePresenter) this.mPresenter).getTrumpetStatus();
                        handlerMainPost(new -$$Lambda$SLLiveFragment$wPaxG5s3717-XCWeRuvMCr0opj8());
                        this.myNobilityType = resultData.nobilityType;
                        UserInfoManager.getInstance().setNobilityType(this.myNobilityType);
                    }
                    handlerMainPost(new -$$Lambda$SLLiveFragment$3EOrFxGt0CqFC65K5Qjt2SyZibk(this, resultData));
                }
            }
        } else if (str.equals(ConstantUtils.SOCKET_CONSUME_TYPE_RENEW_NOBILITY)) {
            i = 2;
            if (i == 0) {
                if (isVoiceRoomType()) {
                    this.yyLinkSeatListView.updateUserGuardType(resultData.userId, resultData.guardType);
                }
                handlerMainPost(new -$$Lambda$SLLiveFragment$Gctd6OsUfXNHO7L-pnxSMVrrimE(this, resultData));
                addBigAnim(resultData, ConstantUtils.BIG_ANIM_OPEN_GUARD_TYPE);
                this.liveAnimationView.loadGuardOpenAnimation(resultData);
            } else if (i == 1) {
                if (TextUtils.equals(this.myUserInfoEntity.getUserId(), resultData.userId)) {
                    ((SLLivePresenter) this.mPresenter).getTrumpetStatus();
                    handlerMainPost(new -$$Lambda$SLLiveFragment$DcbYvub_yVbEcSMLfOeQmQ-64nE());
                    this.myNobilityType = resultData.nobilityType;
                    UserInfoManager.getInstance().setNobilityType(this.myNobilityType);
                }
                if (isVoiceRoomType()) {
                    this.yyLinkSeatListView.updateUserNobility(resultData.userId, resultData.nobilityType);
                }
                handlerMainPost(new -$$Lambda$SLLiveFragment$asVyAySAftZAI9xcSoGzZEnd3wc(this, resultData));
                addBigAnim(resultData, ConstantUtils.BIG_ANIM_OPEN_NOBILITY_TYPE);
                if (!resultData.isLeftAnimRegionShowNotify()) {
                    this.liveAnimationView.loadNobilityOpenAnimation(resultData);
                }
            } else if (i == 2) {
                if (TextUtils.equals(this.myUserInfoEntity.getUserId(), resultData.userId)) {
                    ((SLLivePresenter) this.mPresenter).getTrumpetStatus();
                    handlerMainPost(new -$$Lambda$SLLiveFragment$wPaxG5s3717-XCWeRuvMCr0opj8());
                    this.myNobilityType = resultData.nobilityType;
                    UserInfoManager.getInstance().setNobilityType(this.myNobilityType);
                }
                handlerMainPost(new -$$Lambda$SLLiveFragment$3EOrFxGt0CqFC65K5Qjt2SyZibk(this, resultData));
            }
        }
        i = -1;
        if (i == 0) {
            if (isVoiceRoomType()) {
                this.yyLinkSeatListView.updateUserGuardType(resultData.userId, resultData.guardType);
            }
            handlerMainPost(new -$$Lambda$SLLiveFragment$Gctd6OsUfXNHO7L-pnxSMVrrimE(this, resultData));
            addBigAnim(resultData, ConstantUtils.BIG_ANIM_OPEN_GUARD_TYPE);
            this.liveAnimationView.loadGuardOpenAnimation(resultData);
        } else if (i == 1) {
            if (TextUtils.equals(this.myUserInfoEntity.getUserId(), resultData.userId)) {
                ((SLLivePresenter) this.mPresenter).getTrumpetStatus();
                handlerMainPost(new -$$Lambda$SLLiveFragment$DcbYvub_yVbEcSMLfOeQmQ-64nE());
                this.myNobilityType = resultData.nobilityType;
                UserInfoManager.getInstance().setNobilityType(this.myNobilityType);
            }
            if (isVoiceRoomType()) {
                this.yyLinkSeatListView.updateUserNobility(resultData.userId, resultData.nobilityType);
            }
            handlerMainPost(new -$$Lambda$SLLiveFragment$asVyAySAftZAI9xcSoGzZEnd3wc(this, resultData));
            addBigAnim(resultData, ConstantUtils.BIG_ANIM_OPEN_NOBILITY_TYPE);
            if (!resultData.isLeftAnimRegionShowNotify()) {
                this.liveAnimationView.loadNobilityOpenAnimation(resultData);
            }
        } else if (i == 2) {
            if (TextUtils.equals(this.myUserInfoEntity.getUserId(), resultData.userId)) {
                ((SLLivePresenter) this.mPresenter).getTrumpetStatus();
                handlerMainPost(new -$$Lambda$SLLiveFragment$wPaxG5s3717-XCWeRuvMCr0opj8());
                this.myNobilityType = resultData.nobilityType;
                UserInfoManager.getInstance().setNobilityType(this.myNobilityType);
            }
            handlerMainPost(new -$$Lambda$SLLiveFragment$3EOrFxGt0CqFC65K5Qjt2SyZibk(this, resultData));
        }
    }

    public /* synthetic */ void lambda$dealConsumeMsgFormSocket$37$SLLiveFragment(ResultData resultData) {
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
            resultData = this.mInputTextMsgDialog;
            if (resultData != null) {
                resultData.setMyGuardType(NumberUtils.string2int(guardItemEntity.userGuardType));
            }
        }
    }

    public /* synthetic */ void lambda$dealConsumeMsgFormSocket$38$SLLiveFragment() {
        this.giftBottomDialog.updateBackPackCount();
    }

    public /* synthetic */ void lambda$dealConsumeMsgFormSocket$39$SLLiveFragment(ResultData resultData) {
        if (resultData.isChatRegionShowNotify()) {
            ChatEntity chatEntity = new ChatEntity();
            chatEntity.setMsgType(14);
            chatEntity.setMsgSendName(resultData.userName);
            chatEntity.setExpGrade(resultData.expGrade);
            chatEntity.setGuardType(NumberUtils.string2int(resultData.guardType));
            chatEntity.setNobilityType(resultData.nobilityType);
            chatEntity.setMarkUrls(resultData.markUrls);
            chatEntity.setMsgText(getString(R.string.fq_nobility_msg_open_tips, new Object[]{AppUtils.getNobilityBadgeName(this.mContext, resultData.nobilityType)}));
            this.mLiveChatMsgView.addChatMsg(chatEntity);
        }
        this.mLiveChatMsgView.updateNobilityTypeItemDataByUid(resultData.userId, resultData.nobilityType);
        this.mLivePusherInfoView.sortUserList(resultData.userId, resultData.guardType, resultData.expGrade, resultData.nobilityType, resultData.role);
    }

    public /* synthetic */ void lambda$dealConsumeMsgFormSocket$40$SLLiveFragment() {
        this.giftBottomDialog.updateBackPackCount();
    }

    public /* synthetic */ void lambda$dealConsumeMsgFormSocket$41$SLLiveFragment(ResultData resultData) {
        if (resultData.isChatRegionShowNotify()) {
            ChatEntity chatEntity = new ChatEntity();
            chatEntity.setMsgType(14);
            chatEntity.setMsgSendName(resultData.userName);
            chatEntity.setExpGrade(resultData.expGrade);
            chatEntity.setGuardType(NumberUtils.string2int(resultData.guardType));
            chatEntity.setNobilityType(resultData.nobilityType);
            chatEntity.setMarkUrls(resultData.markUrls);
            chatEntity.setMsgText(getString(R.string.fq_nobility_msg_renewal_tips, new Object[]{AppUtils.getNobilityBadgeName(this.mContext, resultData.nobilityType)}));
            this.mLiveChatMsgView.addChatMsg(chatEntity);
        }
        this.mLiveChatMsgView.updateNobilityTypeItemDataByUid(resultData.userId, resultData.nobilityType);
        this.mLivePusherInfoView.sortUserList(resultData.userId, resultData.guardType, resultData.expGrade, resultData.nobilityType, resultData.role);
    }

    private void dealMyPropMsgFormSocket(ResultData resultData) {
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
        LogEventUtils.uploadSendProp(this.anchorItemEntity, giftItemEntity, resultData.giftNum, this.liveId, this.myUserInfoEntity.expGrade);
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

    private void dealLiveSettingMsgFromSocket(ResultData resultData) {
        Object obj;
        String str = resultData.changeType;
        if (str.hashCode() == 1559674578) {
            if (str.equals(ConnectSocketParams.MESSAGE_SPEAKLEVEL_TYPE)) {
                obj = null;
                if (obj != null) {
                    this.speakLevel = resultData.changeValue;
                    resultData = new ChatEntity();
                    resultData.setMsgText(getString(R.string.fq_speak_level_tip_for_socket, new Object[]{this.speakLevel}));
                    resultData.setExpGrade(this.speakLevel);
                    resultData.setMsgType(11);
                    handlerMainPost(new -$$Lambda$SLLiveFragment$ul0bLgGy1fG7QpTB8wPzuynGofI(this, resultData));
                }
            }
        }
        obj = -1;
        if (obj != null) {
            this.speakLevel = resultData.changeValue;
            resultData = new ChatEntity();
            resultData.setMsgText(getString(R.string.fq_speak_level_tip_for_socket, new Object[]{this.speakLevel}));
            resultData.setExpGrade(this.speakLevel);
            resultData.setMsgType(11);
            handlerMainPost(new -$$Lambda$SLLiveFragment$ul0bLgGy1fG7QpTB8wPzuynGofI(this, resultData));
        }
    }

    public /* synthetic */ void lambda$dealLiveSettingMsgFromSocket$42$SLLiveFragment(ChatEntity chatEntity) {
        this.mLiveChatMsgView.addChatMsg(chatEntity);
    }

    private void dealBroadcastMsgFromSocket(ResultData resultData) {
        ChatEntity chatEntity = new ChatEntity();
        chatEntity.setMsgText(resultData.content);
        chatEntity.setPropId(resultData.gameId);
        chatEntity.setMsgType(16);
        handlerMainPost(new -$$Lambda$SLLiveFragment$znZxLWUa2Y4cZ-7cSxSC99zDNWc(this, chatEntity));
    }

    public /* synthetic */ void lambda$dealBroadcastMsgFromSocket$43$SLLiveFragment(ChatEntity chatEntity) {
        this.mLiveChatMsgView.addChatMsg(chatEntity);
    }

    private void dealKickOutMsgFromSocket(ResultData resultData) {
        if (TextUtils.equals(this.anchorId, resultData.userId)) {
            resultData.userName = getString(R.string.fq_anchor);
        }
        showReceiveMsgOnChatList(resultData, resultData.userName, 9);
        if (TextUtils.equals(this.myUserInfoEntity.getUserId(), resultData.targetId)) {
            startKickDialogService(resultData.tipsText);
            this.mainHandler.post(new Runnable() {
                public void run() {
                    SLLiveFragment.this.onFinishActivity();
                }
            });
        }
    }

    private void dealGiftMsgFormSocket(final ResultData resultData) {
        if (!resultData.isScoreGift()) {
            updateAnchorContribution(resultData);
        }
        UserEntity userEntity = this.myUserInfoEntity;
        if (userEntity == null || !TextUtils.equals(userEntity.getUserId(), resultData.userId)) {
            playReceiveAnimOnMainThread(resultData);
            return;
        }
        playMySelfAnimOnMainThread(resultData);
        handlerMainPost(new Runnable() {
            public void run() {
                if (SLLiveFragment.this.liveItemEntity.isHdLotterySuccessToast(resultData.markId) && SLLiveFragment.this.hdLotteryDrawingDialog != null) {
                    SLLiveFragment.this.hdLotteryDrawingDialog.updatePartCount(NumberUtils.string2int(resultData.giftNum, 1));
                }
            }
        });
    }

    private void dealPropMsgFormSocket(ResultData resultData) {
        if (resultData.isPriceProps()) {
            updateAnchorContribution(resultData);
        }
        if (TextUtils.equals(this.myUserInfoEntity.getUserId(), resultData.userId)) {
            dealMyPropMsgFormSocket(resultData);
        } else {
            dealReceivePropMsgFromSocket(resultData);
        }
    }

    private void dealEnterMsgFromSocket(ResultData resultData) {
        this.isConnectingChatService = false;
        this.isSocketClose = false;
        this.isSocketError = false;
        if (resultData.isEnterHideBoolean()) {
            if (TextUtils.equals(resultData.userId, this.myUserInfoEntity.getUserId())) {
                showToast(R.string.fq_hide_enter_live);
                this.myNobilityType = resultData.nobilityType;
                UserInfoManager.getInstance().setNobilityType(this.myNobilityType);
            }
            return;
        }
        synchronized (SLLiveFragment.class) {
            if (this.enterMsgQueue == null) {
                this.enterMsgQueue = new ConcurrentLinkedQueue();
            }
            if (this.enterMsgQueue.size() == CodeState.IPFSSDKCodeTimeout) {
                this.enterMsgQueue.poll();
            }
            this.enterMsgQueue.offer(resultData);
            sendWorkHandlerEmptyMessage(10002);
        }
        if (resultData.isEnterGuardType() || AppUtils.hasCar(resultData.carId)) {
            synchronized (SLLiveFragment.class) {
                if (this.guardEnterMsgQueue == null) {
                    this.guardEnterMsgQueue = new ConcurrentLinkedQueue();
                }
                if (this.guardEnterMsgQueue.size() == CodeState.IPFSSDKCodeTimeout) {
                    this.guardEnterMsgQueue.poll();
                }
                this.guardEnterMsgQueue.offer(resultData);
                sendWorkHandlerEmptyMessage(10003);
            }
        }
        if (resultData.isHighNobility() && (TextUtils.equals(this.myUserInfoEntity.getUserId(), resultData.userId) || resultData.isPlayNobilityEnterAnim())) {
            this.liveAnimationView.loadNobilityEnterAnimation(resultData);
        }
    }

    private void dealChatMsgFromSocket(ResultData resultData) {
        if (!this.shieldedList.contains(resultData.userId)) {
            this.chatContent = resultData.content;
            if (this.isTranOpen) {
                TranslationUtils.translationFromText(this.chatContent, new -$$Lambda$SLLiveFragment$4bacdlD7NTKpBvDMU2BxreSScK0(this, resultData));
            } else {
                showReceiveMsgOnChatList(resultData, this.chatContent, 3);
            }
        }
    }

    public /* synthetic */ void lambda$dealChatMsgFromSocket$44$SLLiveFragment(ResultData resultData, String str) {
        showReceiveMsgOnChatList(resultData, str, 3);
    }

    private void dealUserBalanceMsgFromSocket(ResultData resultData) {
        AppUtils.onBalanceUpdateCallback(this.mContext);
        LiveManagerUtils.getInstance().addUserConsumptionMap(this.liveId, this.liveCount, true);
        handlerMainPost(new -$$Lambda$SLLiveFragment$YZYBrbTU4wtdSAYVgQFex8KAwEw(this, resultData));
    }

    public /* synthetic */ void lambda$dealUserBalanceMsgFromSocket$45$SLLiveFragment(ResultData resultData) {
        updateUserBalance(resultData.getAccountBalance());
    }

    private void dealLiveControlMsgFromSocket(ResultData resultData) {
        InputTextMsgForAudienceDialog inputTextMsgForAudienceDialog;
        boolean isManager = resultData.isManager();
        String str = "3";
        String str2 = "2";
        if (isManager) {
            showReceiveMsgOnChatList(resultData, resultData.userName, 6);
            if (TextUtils.equals(this.myUserInfoEntity.getUserId(), resultData.targetId)) {
                this.myUserInfoEntity.setRole(str);
                if (this.isSuperBan) {
                    inputTextMsgForAudienceDialog = this.mInputTextMsgDialog;
                    if (inputTextMsgForAudienceDialog != null) {
                        inputTextMsgForAudienceDialog.setBandPostBySuperManager();
                    }
                } else if (this.isNormalBan) {
                    inputTextMsgForAudienceDialog = this.mInputTextMsgDialog;
                    if (inputTextMsgForAudienceDialog != null) {
                        inputTextMsgForAudienceDialog.setBandOnePost(DateUtils.getClearTime(this.banPostTimeLeft));
                    }
                } else if (this.isAllBan) {
                    inputTextMsgForAudienceDialog = this.mInputTextMsgDialog;
                    if (inputTextMsgForAudienceDialog != null) {
                        inputTextMsgForAudienceDialog.cancelBandPost();
                    }
                }
            }
        } else if (TextUtils.equals(this.myUserInfoEntity.getUserId(), resultData.targetId)) {
            this.myUserInfoEntity.setRole(str2);
            if (this.isAllBan) {
                inputTextMsgForAudienceDialog = this.mInputTextMsgDialog;
                if (inputTextMsgForAudienceDialog != null) {
                    inputTextMsgForAudienceDialog.setBanedAllPost();
                }
            }
        }
        inputTextMsgForAudienceDialog = this.mInputTextMsgDialog;
        if (inputTextMsgForAudienceDialog != null) {
            inputTextMsgForAudienceDialog.setMyRole(this.myUserInfoEntity.getRole());
        }
        String str3 = isManager ? str : str2;
        this.mLiveChatMsgView.updateRoleItemDataByUid(resultData.targetId, str3);
        if (isVoiceRoomType()) {
            this.yyLinkSeatListView.updateUserRole(resultData.targetId, str3);
        }
        this.mLivePusherInfoView.sortUserList(resultData.targetId, null, null, -1, str3);
    }

    private void dealNotifyMsgFromSocket(ResultData resultData) {
        String str = resultData.type;
        if (!TextUtils.isEmpty(str)) {
            resultData = resultData.typeMsg;
            Object obj = -1;
            int hashCode = str.hashCode();
            if (hashCode != 50) {
                if (hashCode == 1568) {
                    if (str.equals(SessionUser.AUTH_AVATAR)) {
                        obj = 1;
                    }
                }
            } else if (str.equals("2")) {
                obj = null;
            }
            if (obj == null) {
                handlerMainPost(new -$$Lambda$SLLiveFragment$-9PpdExdXJ2pWjP5EIdUHOS1Jbg(this, resultData));
            } else if (obj == 1) {
                this.isBanGroup = true;
            }
        }
    }

    public /* synthetic */ void lambda$dealNotifyMsgFromSocket$46$SLLiveFragment(String str) {
        startHideTitleTimer(str);
        ChatEntity chatEntity = new ChatEntity();
        chatEntity.setMsgType(8);
        chatEntity.setMsgText(str);
        this.mLiveChatMsgView.addChatMsg(chatEntity);
    }

    private void dealBannedAllPostMsgFormSocket(ResultData resultData) {
        this.isAllBan = resultData.isBanAll();
        handlerMainPost(new -$$Lambda$SLLiveFragment$WYlhM-LZmGfW6UJjuX6JeBeV8FU());
        showReceiveMsgOnChatList(resultData, getString(this.isAllBan ? R.string.fq_text_input_banned_hint : R.string.fq_anchor_cancel_banned), 5);
    }

    public /* synthetic */ void lambda$dealBannedAllPostMsgFormSocket$47$SLLiveFragment() {
        InputTextMsgForAudienceDialog inputTextMsgForAudienceDialog;
        if (this.isAllBan) {
            if (AppUtils.isAudience(this.myUserInfoEntity.getRole())) {
                inputTextMsgForAudienceDialog = this.mInputTextMsgDialog;
                if (inputTextMsgForAudienceDialog != null) {
                    inputTextMsgForAudienceDialog.setBanedAllPost();
                }
            }
        } else if (this.isSuperBan) {
            inputTextMsgForAudienceDialog = this.mInputTextMsgDialog;
            if (inputTextMsgForAudienceDialog != null) {
                inputTextMsgForAudienceDialog.setBandPostBySuperManager();
            }
        } else if (this.isNormalBan) {
            inputTextMsgForAudienceDialog = this.mInputTextMsgDialog;
            if (inputTextMsgForAudienceDialog != null) {
                inputTextMsgForAudienceDialog.setBandOnePost(DateUtils.getClearTime(this.banPostTimeLeft));
            }
        } else {
            inputTextMsgForAudienceDialog = this.mInputTextMsgDialog;
            if (inputTextMsgForAudienceDialog != null) {
                inputTextMsgForAudienceDialog.cancelBandPost();
            }
        }
    }

    private void dealBanPostMsgFromSocket(ResultData resultData) {
        boolean isSomeoneBanPost = resultData.isSomeoneBanPost();
        if (TextUtils.equals(this.myUserInfoEntity.getUserId(), resultData.targetId)) {
            handlerMainPost(new -$$Lambda$SLLiveFragment$t4zQ7cyn8kOLnB9xKqk1mVVlcyY(this, isSomeoneBanPost, resultData));
        }
        if (TextUtils.equals(getString(R.string.fq_system), resultData.userName) || TextUtils.equals(this.anchorId, resultData.userId)) {
            resultData.userName = getString(R.string.fq_anchor);
        }
        showReceiveMsgOnChatList(resultData, resultData.userName, 4);
    }

    public /* synthetic */ void lambda$dealBanPostMsgFromSocket$48$SLLiveFragment(boolean z, ResultData resultData) {
        if (z) {
            executeMyNormalBan(resultData.duration);
        } else {
            clearMyNormalBan();
        }
    }

    private void dealSuperBanPostMsgFromSocket(ResultData resultData) {
        if (TextUtils.equals(this.myUserInfoEntity.getUserId(), resultData.targetId)) {
            this.isSuperBan = true;
            if (!(this.isAllBan || this.mInputTextMsgDialog == null)) {
                handlerMainPost(new -$$Lambda$SLLiveFragment$N8h-nDTEqJXSdN9tl7914EIAqmo());
            }
        }
        showReceiveMsgOnChatList(resultData, resultData.userName, 4);
    }

    public /* synthetic */ void lambda$dealSuperBanPostMsgFromSocket$49$SLLiveFragment() {
        this.mInputTextMsgDialog.setBandPostBySuperManager();
    }

    private void executeMyNormalBan(String str) {
        this.isNormalBan = true;
        this.banPostTimeLeft = str;
        if (this.mInputTextMsgDialog != null) {
            if (this.isAllBan == null && this.isSuperBan == null) {
                this.mInputTextMsgDialog.setBandOnePost(DateUtils.getClearTime(this.banPostTimeLeft));
            }
            dismissInputMsgDialog();
        }
    }

    private void clearMyNormalBan() {
        this.isNormalBan = false;
        InputTextMsgForAudienceDialog inputTextMsgForAudienceDialog;
        if (this.isAllBan && AppUtils.isAudience(this.myUserInfoEntity.getRole())) {
            inputTextMsgForAudienceDialog = this.mInputTextMsgDialog;
            if (inputTextMsgForAudienceDialog != null) {
                inputTextMsgForAudienceDialog.setBanedAllPost();
            }
        } else if (this.isSuperBan) {
            inputTextMsgForAudienceDialog = this.mInputTextMsgDialog;
            if (inputTextMsgForAudienceDialog != null) {
                inputTextMsgForAudienceDialog.setBandPostBySuperManager();
            }
        } else {
            inputTextMsgForAudienceDialog = this.mInputTextMsgDialog;
            if (inputTextMsgForAudienceDialog != null) {
                inputTextMsgForAudienceDialog.cancelBandPost();
            }
        }
    }

    private void dealLeaveMsgFromSocket(ResultData resultData) {
        if (AppUtils.isAnchor(resultData.role)) {
            this.isAutoGiftDialogFromWeekStar = false;
            resultData = resultData.lastLiveData;
            if (resultData == null) {
                resultData = new LiveEndEntity();
            }
            this.lastLiveEndEntity = resultData;
            resultData = this.lastLiveEndEntity;
            String str = resultData.appId;
            String str2 = resultData.openId;
            BaseUserEntity baseUserEntity = this.anchorItemEntity;
            resultData.userId = baseUserEntity.userId;
            resultData.nickname = baseUserEntity.nickname;
            resultData.avatar = baseUserEntity.avatar;
            resultData.expGrade = baseUserEntity.expGrade;
            resultData.liveId = baseUserEntity.liveId;
            resultData.sex = baseUserEntity.sex;
            resultData.appId = str;
            resultData.openId = str2;
            clearQMNoticeAnimView();
            resultData = this.intimateTaskQueue;
            if (resultData != null) {
                resultData.clear();
            }
            if (this.isEnablePK != null) {
                stopLinkMicPk();
            }
            if (!(isPayLiveTicket() == null || isLiving() == null)) {
                payLiveTipsDialogOnRelease();
                if (DBUtils.isPayLiveValidState(this.liveId, this.liveCount) != null) {
                    showPayLiveEvaluationDialog();
                } else {
                    dismissDialogFragment(this.liveEndEvaluationDialog);
                }
                DBUtils.deletePayLiveInfo(this.liveId, this.liveCount);
            }
            goToEnd();
            watchRecordReport();
            this.livingStartTime = 0;
        }
    }

    private void showUserCard(UserEntity userEntity) {
        if (TextUtils.equals(userEntity.getUserId(), this.myUserInfoEntity.getUserId())) {
            showUserAvatarDialog(userEntity, false);
            return;
        }
        if (TextUtils.equals(userEntity.getUserId(), this.anchorId)) {
            if (!this.isStartGetAnchorInfo) {
                ((SLLivePresenter) this.mPresenter).getAnchorInfo(userEntity.getUserId());
                this.isStartGetAnchorInfo = true;
            }
        } else if (userEntity.isRankHideBoolean()) {
            NobilityOpenTipsDialog.newInstance(13, new -$$Lambda$SLLiveFragment$DOYSrhCE9FWMVGvqGkJ5LVZ6DXc()).show(getChildFragmentManager());
        } else {
            showUserAvatarDialog(userEntity, true);
        }
    }

    public /* synthetic */ void lambda$showUserCard$50$SLLiveFragment(View view) {
        toNobilityOpenActivity();
    }

    private void showUserAvatarDialog(UserEntity userEntity, boolean z) {
        SLLiveFragment sLLiveFragment = this;
        BaseUserEntity baseUserEntity = userEntity;
        userEntity.getAvatar();
        String name = TextUtils.isEmpty(userEntity.getName()) ? baseUserEntity.nickname : userEntity.getName();
        String userId = userEntity.getUserId();
        String sex = userEntity.getSex();
        String signature = userEntity.getSignature();
        String expGrade = userEntity.getExpGrade();
        int guardType = userEntity.getGuardType();
        String role = userEntity.getRole();
        int nobilityType = userEntity.getNobilityType();
        boolean contains = sLLiveFragment.shieldedList.contains(userId);
        boolean isHouseManager = AppUtils.isHouseManager(role);
        boolean isYearGuard = AppUtils.isYearGuard(guardType);
        boolean z2 = (isHouseManager && AppUtils.isAudience(sLLiveFragment.myUserInfoEntity.getRole())) ? false : z;
        if (AppUtils.isHouseSuperManager(role)) {
            sLLiveFragment.userSuperAvatarDialog = UserSuperAvatarDialog.newInstance(userId, name, sex, signature, expGrade, guardType);
            sLLiveFragment.userSuperAvatarDialog.show(getChildFragmentManager());
            return;
        }
        boolean isNobilityUser = AppUtils.isNobilityUser(nobilityType);
        expGrade = ConstantUtils.BUNDLE_VALUE_REPORT;
        signature = ConstantUtils.BUNDLE_VALUE_IMPRESSION;
        sex = ConstantUtils.RESULT_ITEM;
        String str = ConstantUtils.BUNDLE_VALUE_MANAGER;
        if (isNobilityUser) {
            String str2 = str;
            str = userId;
            userId = sex;
            sex = name;
            name = signature;
            String str3 = expGrade;
            boolean z3 = isHouseManager;
            UserCardCallback userCardCallback = r0;
            boolean z4 = contains;
            contains = z2;
            UserCardCallback userCardCallback2 = new UserCardCallback(str, sex, 1, z3, z4, isYearGuard, AppUtils.cannotBannedNobility(nobilityType, sLLiveFragment.nobilityTypeThresholdForHasPreventBanned));
            sLLiveFragment.onUserCardCallback = userCardCallback;
            if (sLLiveFragment.userNobilityAvatarDialog == null) {
                sLLiveFragment.userNobilityAvatarDialog = UserNobilityAvatarDialog.newInstance(baseUserEntity, contains, sLLiveFragment.onUserCardCallback);
                sLLiveFragment.userNobilityAvatarDialog.show(getChildFragmentManager());
            } else {
                sLLiveFragment.bundleArgs = new Bundle();
                sLLiveFragment.bundleArgs.putBoolean(str2, contains);
                sLLiveFragment.bundleArgs.putBoolean(name, false);
                sLLiveFragment.bundleArgs.putBoolean(str3, false);
                sLLiveFragment.bundleArgs.putParcelable(userId, AppUtils.formatAnchorEntity(userEntity));
                sLLiveFragment.userNobilityAvatarDialog.setArguments(sLLiveFragment.bundleArgs);
                sLLiveFragment.userNobilityAvatarDialog.setOnUserCardCallback(sLLiveFragment.onUserCardCallback);
                showDialogFragment(sLLiveFragment.userNobilityAvatarDialog);
            }
            return;
        }
        String str4 = str;
        boolean z5 = z2;
        String str5 = expGrade;
        z3 = z5;
        if (AppUtils.isGuardUser(guardType)) {
            str = userId;
            userId = sex;
            sex = name;
            boolean z6 = z3;
            z4 = contains;
            UserCardCallback userCardCallback3 = userCardCallback2;
            String str6 = str4;
            userCardCallback2 = new UserCardCallback(str, sex, 2, isHouseManager, z4, isYearGuard, false);
            sLLiveFragment.onUserCardCallback = userCardCallback3;
            if (sLLiveFragment.userGuardAvatarDialog == null) {
                sLLiveFragment.userGuardAvatarDialog = UserGuardAvatarDialog.newInstance(baseUserEntity, z6, sLLiveFragment.onUserCardCallback);
                sLLiveFragment.userGuardAvatarDialog.show(getChildFragmentManager());
            } else {
                sLLiveFragment.bundleArgs = new Bundle();
                sLLiveFragment.bundleArgs.putBoolean(str6, z6);
                sLLiveFragment.bundleArgs.putParcelable(userId, AppUtils.formatAnchorEntity(userEntity));
                sLLiveFragment.userGuardAvatarDialog.setArguments(sLLiveFragment.bundleArgs);
                sLLiveFragment.userGuardAvatarDialog.setOnUserCardCallback(sLLiveFragment.onUserCardCallback);
                showDialogFragment(sLLiveFragment.userGuardAvatarDialog);
            }
            return;
        }
        UserCardCallback userCardCallback4 = userCardCallback2;
        String str7 = signature;
        String str8 = str4;
        String str9 = sex;
        String str10 = str5;
        boolean z7 = z3;
        userCardCallback2 = new UserCardCallback(userId, name, 3, isHouseManager, contains, isYearGuard, false);
        sLLiveFragment.onUserCardCallback = userCardCallback4;
        if (sLLiveFragment.userAvatarDialog == null) {
            UserCardCallback userCardCallback5 = userCardCallback2;
            userCardCallback2 = new UserCardCallback(userId, name, 3, isHouseManager, contains, isYearGuard, false);
            sLLiveFragment.onUserCardCallback = userCardCallback5;
            sLLiveFragment.userAvatarDialog = UserNormalAvatarDialog.newInstance(userEntity, z7, sLLiveFragment.onUserCardCallback);
            sLLiveFragment.userAvatarDialog.show(getChildFragmentManager());
        } else {
            UserEntity userEntity2 = userEntity;
            boolean z8 = z7;
            sLLiveFragment.bundleArgs = new Bundle();
            sLLiveFragment.bundleArgs.putBoolean(str8, z8);
            sLLiveFragment.bundleArgs.putBoolean(str7, false);
            sLLiveFragment.bundleArgs.putBoolean(str10, false);
            sLLiveFragment.bundleArgs.putParcelable(str9, AppUtils.formatAnchorEntity(userEntity));
            sLLiveFragment.userAvatarDialog.setArguments(sLLiveFragment.bundleArgs);
            sLLiveFragment.userAvatarDialog.setOnUserCardCallback(sLLiveFragment.onUserCardCallback);
            showDialogFragment(sLLiveFragment.userAvatarDialog);
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void userAvatarDialogManager(int r9, boolean r10, boolean r11, boolean r12, boolean r13, java.lang.String r14, java.lang.String r15) {
        /*
        r8 = this;
        r0 = r8.myUserInfoEntity;
        r0 = r0.getRole();
        r1 = r0.hashCode();
        r2 = 3;
        r3 = 2;
        r4 = 1;
        switch(r1) {
            case 49: goto L_0x002f;
            case 50: goto L_0x0025;
            case 51: goto L_0x001b;
            case 52: goto L_0x0010;
            case 53: goto L_0x0011;
            default: goto L_0x0010;
        };
    L_0x0010:
        goto L_0x0039;
    L_0x0011:
        r1 = "5";
        r0 = r0.equals(r1);
        if (r0 == 0) goto L_0x0039;
    L_0x0019:
        r0 = 3;
        goto L_0x003a;
    L_0x001b:
        r1 = "3";
        r0 = r0.equals(r1);
        if (r0 == 0) goto L_0x0039;
    L_0x0023:
        r0 = 2;
        goto L_0x003a;
    L_0x0025:
        r1 = "2";
        r0 = r0.equals(r1);
        if (r0 == 0) goto L_0x0039;
    L_0x002d:
        r0 = 1;
        goto L_0x003a;
    L_0x002f:
        r1 = "1";
        r0 = r0.equals(r1);
        if (r0 == 0) goto L_0x0039;
    L_0x0037:
        r0 = 0;
        goto L_0x003a;
    L_0x0039:
        r0 = -1;
    L_0x003a:
        if (r0 == 0) goto L_0x006b;
    L_0x003c:
        if (r0 == r4) goto L_0x0067;
    L_0x003e:
        if (r0 == r3) goto L_0x0047;
    L_0x0040:
        if (r0 == r2) goto L_0x0043;
    L_0x0042:
        return;
    L_0x0043:
        r8.showSuperControlPermissionDialog(r15, r14);
        goto L_0x0080;
    L_0x0047:
        if (r10 != 0) goto L_0x0063;
    L_0x0049:
        if (r12 != 0) goto L_0x0063;
    L_0x004b:
        if (r13 == 0) goto L_0x004e;
    L_0x004d:
        goto L_0x0063;
    L_0x004e:
        r10 = r8.mPresenter;
        r10 = (com.slzhibo.library.ui.presenter.SLLivePresenter) r10;
        r12 = r8.liveId;
        r13 = new com.slzhibo.library.ui.activity.live.SLLiveFragment$63;
        r0 = r13;
        r1 = r8;
        r2 = r9;
        r3 = r15;
        r4 = r11;
        r5 = r14;
        r0.<init>(r2, r3, r4, r5);
        r10.showUserManageMenu(r12, r15, r13);
        goto L_0x0080;
    L_0x0063:
        r8.showAudiencePermissionDialog(r11, r15, r14);
        goto L_0x0080;
    L_0x0067:
        r8.showAudiencePermissionDialog(r11, r15, r14);
        goto L_0x0080;
    L_0x006b:
        r12 = r8.mPresenter;
        r12 = (com.slzhibo.library.ui.presenter.SLLivePresenter) r12;
        r13 = r8.liveId;
        r7 = new com.slzhibo.library.ui.activity.live.SLLiveFragment$62;
        r0 = r7;
        r1 = r8;
        r2 = r9;
        r3 = r15;
        r4 = r10;
        r5 = r11;
        r6 = r14;
        r0.<init>(r2, r3, r4, r5, r6);
        r12.showUserManageMenu(r13, r15, r7);
    L_0x0080:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.activity.live.SLLiveFragment.userAvatarDialogManager(int, boolean, boolean, boolean, boolean, java.lang.String, java.lang.String):void");
    }

    private void showAudiencePermissionDialog(boolean z, String str, String str2) {
        LiveActionBottomDialog.create("2", z, new -$$Lambda$SLLiveFragment$T7HhS8jbT9zELRQv1AexecCGiQw(this, str, str2)).show(getChildFragmentManager());
    }

    public /* synthetic */ void lambda$showAudiencePermissionDialog$51$SLLiveFragment(String str, String str2, int i, boolean z) {
        if (i == 3) {
            dismissUserAvatarDialog();
            clickShielded(z, str, str2);
        }
    }

    private void showControlPermissionDialog(boolean z, boolean z2, String str, String str2) {
        LiveActionBottomDialog.create("3", z, z2, isPayLiveNeedBuyTicket(), new -$$Lambda$SLLiveFragment$RMSb62nXjoQN23iTMIoU0BYVRH0(this, str, str2)).show(getChildFragmentManager());
    }

    public /* synthetic */ void lambda$showControlPermissionDialog$52$SLLiveFragment(String str, String str2, int i, boolean z) {
        dismissUserAvatarDialog();
        if (i == 2) {
            clickBanned(z, str, str2);
        } else if (i == 3) {
            clickShielded(z, str, str2);
        } else if (i == true) {
            clickKickOut(str, str2);
        }
    }

    private void showSuperControlPermissionDialog(String str, String str2) {
        LiveActionBottomDialog.create("5", new -$$Lambda$SLLiveFragment$sRfdGZ6eEZYN0NU901s9Eb6Npwk(this, str, str2)).show(getChildFragmentManager());
    }

    public /* synthetic */ void lambda$showSuperControlPermissionDialog$53$SLLiveFragment(String str, String str2, int i, boolean z) {
        dismissUserAvatarDialog();
        if (i == true) {
            i = this.wsManager;
            if (i != 0) {
                i.sendSuperBannedMessage(MessageHelper.convertToSuperBanMsg(this.liveId, str, str2));
            }
        } else if (i == true) {
            i = this.wsManager;
            if (i != 0) {
                i.sendSuperGoOutMessage(MessageHelper.convertToSuperGoOutMsg(this.liveId, this.liveCount, str, str2, String.valueOf(this.liveType)));
            }
        }
    }

    private void clickBanned(boolean z, String str, String str2) {
        if (z) {
            BottomDialogUtils.showBannedDialog(this.mContext, new -$$Lambda$SLLiveFragment$6WOxi5Khnmu8zcAZ-SbUbHZnsgE(this, str, str2));
            return;
        }
        z = this.wsManager;
        if (z) {
            z.sendBannedMessage(MessageHelper.convertToBanMsg(str, str2, "-1", "2"));
        }
    }

    public /* synthetic */ void lambda$clickBanned$54$SLLiveFragment(String str, String str2, long j) {
        WsManager wsManager = this.wsManager;
        if (wsManager != null) {
            wsManager.sendBannedMessage(MessageHelper.convertToBanMsg(str, str2, String.valueOf(j), "1"));
        }
    }

    private void showAnchorPermissionDialog(boolean z, boolean z2, boolean z3, String str, String str2) {
        LiveActionBottomDialog.create("1", z, z3, z2, true, new -$$Lambda$SLLiveFragment$w0yijOxWu9l5IGQZe2WUg75wcRc(this, str2, str)).show(getChildFragmentManager());
    }

    public /* synthetic */ void lambda$showAnchorPermissionDialog$55$SLLiveFragment(final String str, final String str2, int i, boolean z) {
        dismissUserAvatarDialog();
        if (i == 1) {
            clickCtrl(z, str2, str);
        } else if (i == 2) {
            clickBanned(z, str2, str);
        } else if (i == 3) {
            clickShielded(z, str2, str);
        } else if (i == true) {
            clickKickOut(str2, str);
        } else if (i == true) {
            ((SLLivePresenter) this.mPresenter).getAnchorFrozenStatus(new ResultCallBack<AnchorEntity>() {
                public void onSuccess(AnchorEntity anchorEntity) {
                    if (anchorEntity != null) {
                        if (anchorEntity.isFrozenFlag() == null) {
                            boolean z = false;
                            String str;
                            if (SLLiveFragment.this.privateMsgDialog == null) {
                                anchorEntity = SLLiveFragment.this;
                                str = str;
                                String str2 = str2;
                                if (anchorEntity.isSocketError || SLLiveFragment.this.isSocketClose) {
                                    z = true;
                                }
                                anchorEntity.privateMsgDialog = PrivateMsgDialog.newInstance(str, str2, z);
                                SLLiveFragment.this.privateMsgDialog.setSendPrivateMsgListener(SLLiveFragment.this);
                                SLLiveFragment.this.privateMsgDialog.show(SLLiveFragment.this.getChildFragmentManager());
                            } else if (SLLiveFragment.this.privateMsgDialog.isAdded() == null) {
                                anchorEntity = new Bundle();
                                anchorEntity.putBoolean(PrivateMsgDialog.TYPE_FORM_ANCHOR, true);
                                anchorEntity.putInt(PrivateMsgDialog.CONTENT_TYPE_KEY, 2);
                                anchorEntity.putString(PrivateMsgDialog.TARGET_ID_KEY, str2);
                                anchorEntity.putString(PrivateMsgDialog.TARGET_NAME_KEY, str);
                                str = PrivateMsgDialog.TYPE_SOCKET_STATUS;
                                if (SLLiveFragment.this.isSocketError || SLLiveFragment.this.isSocketClose) {
                                    z = true;
                                }
                                anchorEntity.putBoolean(str, z);
                                SLLiveFragment.this.privateMsgDialog.setArguments(anchorEntity);
                                SLLiveFragment.this.privateMsgDialog.show(SLLiveFragment.this.getChildFragmentManager());
                            }
                            return;
                        }
                    }
                    anchorEntity = SLLiveFragment.this;
                    anchorEntity.showToast(anchorEntity.getString(R.string.fq_create_chat_fail));
                }

                public void onError(int i, String str) {
                    i = SLLiveFragment.this;
                    i.showToast(i.getString(R.string.fq_create_chat_fail));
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
            showToast(getString(R.string.fq_cancel_shielded, new Object[]{str2}));
        } else if (!this.shieldedList.contains(str)) {
            this.shieldedList.add(str);
            DBUtils.updateShieldUser(str, true);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(getString(R.string.fq_shielded));
            stringBuilder.append(str2);
            showToast(stringBuilder.toString());
        }
        str2 = this.wsManager;
        if (str2 != null) {
            str2.sendShieldMessage(MessageHelper.convertToShieldMsg(this.liveId, str, z));
        }
    }

    private void toggleTrans() {
        if (!AppUtils.isEnableTranslation(this.myUserInfoEntity.getExpGrade())) {
            if (!AppUtils.isHouseSuperManager(this.myUserInfoEntity.getRole())) {
                WarnDialog.newInstance(WarnDialog.TRANSLATION_TIP, getString(R.string.fq_enable_translation_level_tips, new Object[]{AppUtils.getEnableTranslationLevel()})).show(getChildFragmentManager());
                return;
            }
        }
        if (this.isTranOpen) {
            this.isTranOpen = false;
            showToast(R.string.fq_close_tran);
            return;
        }
        BaseRxDialogFragment baseRxDialogFragment = this.transDialog;
        if (baseRxDialogFragment != null) {
            baseRxDialogFragment.show(getChildFragmentManager());
        }
    }

    public void onTextSend(String str, int i) {
        if (!isLoginUser()) {
            return;
        }
        if (isSocketClose()) {
            showToast(R.string.fq_text_network_error_chat);
            return;
        }
        if (i == 0 || i == 1 || i == 2) {
            onSendSocketMsg(str, i);
        } else if (i == 3) {
            if (this.trumpetStatus == 0) {
                showToast(R.string.fq_trumpet_freezen);
            } else if (this.curTrumpetCount.get() == 0) {
                showToast(R.string.fq_trumpet_count_not_enough);
                NobilityOpenTipsDialog.newInstance(12, new -$$Lambda$SLLiveFragment$gZkR5EqkTIJtcTJnCR7pPPzFwSE()).show(getFragmentManager());
            } else {
                ((SLLivePresenter) this.mPresenter).sendTrumpet(str);
            }
        }
    }

    public /* synthetic */ void lambda$onTextSend$56$SLLiveFragment(View view) {
        toNobilityOpenActivity();
    }

    public void selectTypeDialog(View view, int i) {
        if (isConsumptionPermissionUserToLogin()) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (AppUtils.highThanBoJue(this.myNobilityType) != 0) {
                            this.mInputTextMsgDialog.selectTrumpet(view);
                        } else {
                            dismissInputMsgDialog();
                            NobilityOpenTipsDialog.newInstance(12, new -$$Lambda$SLLiveFragment$5L6gJzvem-7SX5qbEu3oriif3Xk()).show(getFragmentManager());
                        }
                    }
                } else if (AppUtils.highThanBoJue(this.myNobilityType) != null) {
                    this.mInputTextMsgDialog.selectNobility();
                } else {
                    dismissInputMsgDialog();
                    NobilityOpenTipsDialog.newInstance(11, new -$$Lambda$SLLiveFragment$hPC0Kzm4syhHCpbKHnADsZB2vbs()).show(getFragmentManager());
                }
            } else if (AppUtils.isGuardUser(NumberUtils.string2int(this.guardItemEntity.userGuardType)) != null) {
                this.mInputTextMsgDialog.selectGuard();
            } else {
                dismissInputMsgDialog();
                GuardOpenTipsDialog.newInstance(11, this.guardItemEntity, this).show(getChildFragmentManager());
            }
        }
    }

    public /* synthetic */ void lambda$selectTypeDialog$57$SLLiveFragment(View view) {
        toNobilityOpenActivity();
    }

    public /* synthetic */ void lambda$selectTypeDialog$58$SLLiveFragment(View view) {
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
                            ChatTipDialog.newInstance(String.format(getString(R.string.fq_text_CD), new Object[]{Long.valueOf(this.countDownTime)})).show(getChildFragmentManager(), "CD");
                            return;
                        }
                    }
                }
                if (TextUtils.equals(str, this.lastMsg)) {
                    ChatTipDialog.newInstance(getString(R.string.fq_text_same_content)).show(getChildFragmentManager(), "same_content");
                    return;
                }
                this.lastMsg = str;
            } else {
                ChatTipDialog.newInstance(getString(R.string.fq_banned_speak_level_tip, new Object[]{this.speakLevel}), true).show(getChildFragmentManager(), ConnectSocketParams.MESSAGE_SPEAKLEVEL_TYPE);
                return;
            }
        }
        if (this.isBanGroup) {
            ChatEntity chatEntity = new ChatEntity();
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
                handlerWorkPost(new -$$Lambda$SLLiveFragment$AHF05y5SJlTWMB9kago6TCNm5Yg(this, chatEntity));
            }
            return;
        }
        WsManager wsManager = this.wsManager;
        if (wsManager != null) {
            wsManager.sendChatMessage(MessageHelper.convertToChatMsg(str, i));
        }
    }

    public /* synthetic */ void lambda$onSendSocketMsg$59$SLLiveFragment(ChatEntity chatEntity) {
        this.mLivePusherInfoView.addDanmuMsg(chatEntity);
    }

    private void startCDCountDown(int i) {
        Observable.interval(1, TimeUnit.SECONDS).map(new -$$Lambda$SLLiveFragment$4fmmn6I3hV_OFVDJs3mo1JmgkOQ(i)).take(((long) i) + 1).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).compose(bindUntilEvent(FragmentEvent.DESTROY)).subscribe(new Observer<Long>() {
            public void onComplete() {
            }

            public void onError(Throwable th) {
            }

            public void onSubscribe(Disposable disposable) {
                SLLiveFragment.this.cdDisposable = disposable;
            }

            public void onNext(Long l) {
                SLLiveFragment.this.countDownTime = l.longValue();
                if (SLLiveFragment.this.countDownTime == 0) {
                    SLLiveFragment.this.clickCount.getAndSet(2);
                }
            }
        });
    }

    private void showChatFrames() {
        if (this.isConnectingChatService) {
            showToast(R.string.fq_start_connect_socket);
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

    private void showInputMsgDialog(boolean z) {
        Dialog dialog = this.mInputTextMsgDialog;
        if (dialog != null && !dialog.isShowing()) {
            this.mInputTextMsgDialog.show(z);
        }
    }

    private void moveUpViews(boolean z) {
        float f = 0.0f;
        this.mLiveChatMsgView.setTranslationY(z ? -(((float) ScreenUtils.getScreenHeight()) * 0.42f) : 0.0f);
        this.mLivePusherInfoView.setTranslationY(z ? -(((float) ScreenUtils.getScreenHeight()) / 4.0f) : 0.0f);
        RelativeLayout relativeLayout = this.liveAnimationView;
        if (z) {
            f = -(((float) ScreenUtils.getScreenHeight()) / true);
        }
        relativeLayout.setTranslationY(f);
    }

    private void addMsgToQueue(ChatEntity chatEntity) {
        synchronized (SLLiveFragment.class) {
            if (this.receiveMsgQueue == null) {
                this.receiveMsgQueue = new ConcurrentLinkedQueue();
            }
            if (this.receiveMsgQueue.size() == CodeState.IPFSSDKCodeTimeout) {
                this.receiveMsgQueue.poll();
            }
            this.receiveMsgQueue.offer(chatEntity);
            if (this.asleep != null) {
                this.asleep = null;
                sendWorkHandlerEmptyMessage(10001);
            }
        }
    }

    private void showReceiveMsgOnChatList(ResultData resultData, String str, int i) {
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
        if (resultData.isOpenGuardDanmu() != null) {
            chatEntity.setDanmuType(1);
        }
        if (resultData.isOpenNobilityDanmu() != null) {
            chatEntity.setDanmuType(2);
        }
        chatEntity.setNobilityType(resultData.nobilityType);
        if (i == 6) {
            chatEntity.setSetManager(TextUtils.equals(resultData.action, "1"));
        }
        if (i == 15) {
            chatEntity.setMsgSendName(TextUtils.equals(resultData.userId, this.anchorId) != null ? this.mContext.getString(R.string.fq_anchor) : resultData.userName);
            chatEntity.setExpGrade(resultData.afterGrade);
        }
        addMsgToQueue(chatEntity);
        if (i == 3 && !((resultData.isOpenGuardDanmu() == null && resultData.isOpenNobilityDanmu() == null) || (AppUtils.isGuardUser(NumberUtils.string2int(resultData.guardType)) == null && AppUtils.isNobilityUser(resultData.nobilityType) == null))) {
            this.mLivePusherInfoView.addDanmuMsg(chatEntity);
        }
        if (TextUtils.equals(resultData.userId, UserInfoManager.getInstance().getUserId()) != null) {
            this.speakTotalCount.incrementAndGet();
        }
        if (TextUtils.equals(chatEntity.getUid(), UserInfoManager.getInstance().getUserId()) != null) {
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

    public /* synthetic */ boolean lambda$new$61$SLLiveFragment(Message message) {
        switch (message.what) {
            case 10001:
                dealChatMsg();
                break;
            case 10002:
                dealEnterMsg();
                break;
            case 10003:
                dealGuardEnterMsg();
                break;
            case 10004:
                dealGiftNotice();
                break;
            case 10005:
                dealSysNotice();
                break;
            case 10006:
                dealPrivateMsg();
                break;
            case ConstantUtils.SYS_LUCK_HIT /*10010*/:
                dealSysLuckNotice();
                break;
            case ConstantUtils.ANCHOR_INFO_NOTICE /*10011*/:
                dealAnchorInfoNotice();
                break;
            case ConstantUtils.GAME_NOTICE /*10012*/:
                dealGameNotice();
                break;
            case ConstantUtils.INTIMATE_TASK_NOTICE /*10013*/:
                dealIntimateTask();
                break;
            default:
                break;
        }
        return true;
    }

    private void dealIntimateTask() {
        if (this.canShowIntimateNotice.get()) {
            ResultData resultData = (ResultData) this.intimateTaskQueue.poll();
            if (resultData != null) {
                this.canShowIntimateNotice.set(false);
                handlerMainPost(new -$$Lambda$SLLiveFragment$CED_LQ-0Z_GcCWulxLH0asyiZMM(this, resultData));
            }
        }
    }

    public /* synthetic */ void lambda$dealIntimateTask$62$SLLiveFragment(ResultData resultData) {
        addQMNoticeAnimView(resultData);
    }

    private void dealPrivateMsg() {
        if (this.canShowPrivateMsg.get()) {
            ResultData resultData = (ResultData) this.privateMsgQueue.poll();
            if (resultData != null) {
                WsManager wsManager;
                if (TextUtils.equals(resultData.sysNoticeType, ConnectSocketParams.MESSAGE_USER_PRIVATE_MESSAGE)) {
                    this.canShowPrivateMsg.set(false);
                    List<UserPrivateMessageEntity> list = resultData.userPrivateMessageDetailsDTOList;
                    if (!(list == null || list.isEmpty())) {
                        List arrayList = new ArrayList();
                        handlerMainPost(new -$$Lambda$SLLiveFragment$jTOqQpg9k_7yCTl7pHGBKto-S-c(this, resultData, list));
                        for (UserPrivateMessageEntity userPrivateMessageEntity : list) {
                            if (userPrivateMessageEntity != null) {
                                arrayList.add(userPrivateMessageEntity.messageId);
                                addPrivateMsgData(userPrivateMessageEntity.messageId, userPrivateMessageEntity.userId, userPrivateMessageEntity.avatar, userPrivateMessageEntity.userName, userPrivateMessageEntity.content, userPrivateMessageEntity.winningFlag, userPrivateMessageEntity.flagContent);
                            }
                        }
                        wsManager = this.wsManager;
                        if (wsManager != null) {
                            wsManager.sendUserPrivateMsgReceiptMessage(MessageHelper.convertUserPrivateMsgReceiptMsg(resultData.offlineFlag, arrayList));
                        }
                    }
                    this.canShowPrivateMsg.set(true);
                    sendWorkHandlerEmptyMessage(10006);
                } else if (TextUtils.equals(UserInfoManager.getInstance().getUserId(), resultData.userId)) {
                    sendWorkHandlerEmptyMessage(10006);
                } else {
                    this.canShowPrivateMsg.set(false);
                    addPrivateMsgData(resultData.messageId, resultData.userId, resultData.avatar, resultData.userName, resultData.content, "", "");
                    wsManager = this.wsManager;
                    if (wsManager != null) {
                        wsManager.sendChatReceiptMessage(MessageHelper.convertToChatReceiptMsg(resultData.userId, resultData.messageId));
                    }
                    this.canShowPrivateMsg.set(true);
                    sendWorkHandlerEmptyMessage(10006);
                    handlerMainPost(new -$$Lambda$SLLiveFragment$eyAYiZF4Yc5pey2XhzAIJnBiR30());
                }
            }
        }
    }

    public /* synthetic */ void lambda$dealPrivateMsg$63$SLLiveFragment(ResultData resultData, List list) {
        Fragment fragment = this.liveMoreDialog;
        if (fragment != null && fragment.isAdded()) {
            this.liveMoreDialog.updateShowPrivateMsgRedDot();
        }
        if (resultData.isOfflinePrivateMsgFlag() != null && DBUtils.isShowOfflinePrivateMsgDialog(list) != null) {
            this.offlinePrivateMsgDialog = SureCancelDialog.newInstance(null, this.mContext.getString(R.string.fq_hd_offline_private_msg_tips), this.mContext.getString(R.string.fq_hd_not_prompt_tips), this.mContext.getString(R.string.fq_hd_view_detail_tips), R.color.fq_text_black, new OnClickListener() {
                public void onClick(View view) {
                }
            }, new OnClickListener() {
                public void onClick(View view) {
                    SLLiveFragment.this.showPrivateMessageDialog();
                }
            });
            this.offlinePrivateMsgDialog.show(getChildFragmentManager());
        }
    }

    public /* synthetic */ void lambda$dealPrivateMsg$64$SLLiveFragment() {
        Fragment fragment = this.liveMoreDialog;
        if (fragment != null && fragment.isAdded()) {
            this.liveMoreDialog.updateShowPrivateMsgRedDot();
        }
    }

    private void dealGameNotice() {
        if (this.canShowGameNotice.get()) {
            ResultData resultData = (ResultData) this.gameNoticeQueue.poll();
            if (resultData != null) {
                if (SPUtils.getInstance().getBoolean(ConstantUtils.NOTICE_GAME_KEY, true) || !TextUtils.equals(resultData.sysNoticeType, ConnectSocketParams.MESSAGE_MSG_BROADCAST_TYPE_GAME)) {
                    this.canShowGameNotice.set(false);
                    this.curGameNoticeId = resultData.gameId;
                    handlerMainPost(new -$$Lambda$SLLiveFragment$bRyRXQeC56iZUyfpvvYp4SeXahY(this, resultData));
                } else {
                    if (this.gameNoticeQueue.isEmpty()) {
                        handlerMainPost(new -$$Lambda$SLLiveFragment$ArAIRGVcsdbfHxDs89nPsXVOUV0());
                    } else {
                        sendWorkHandlerEmptyMessage(ConstantUtils.GAME_NOTICE);
                    }
                }
            }
        }
    }

    public /* synthetic */ void lambda$dealGameNotice$65$SLLiveFragment() {
        this.mLivePusherInfoView.hideGameNoticeView();
    }

    public /* synthetic */ void lambda$dealGameNotice$66$SLLiveFragment(ResultData resultData) {
        if (TextUtils.equals(resultData.sysNoticeType, ConnectSocketParams.MESSAGE_MSG_BROADCAST_TYPE_GAME)) {
            this.mLivePusherInfoView.setGameNoticeAnim(resultData, this.trumpetPlayPeriod);
        } else if (TextUtils.equals(resultData.sysNoticeType, ConnectSocketParams.MESSAGE_PK_ASSIST_KING)) {
            this.mLivePusherInfoView.setPkAssistNoticeAnim(resultData, this.trumpetPlayPeriod);
        }
    }

    private void dealSysLuckNotice() {
        if (this.canShowLuckNotice.get()) {
            ResultData resultData = (ResultData) this.luckNoticeQueue.poll();
            if (resultData != null) {
                this.canShowLuckNotice.set(false);
                this.luckNoticeLiveId = resultData.forwardLiveId;
                handlerMainPost(new -$$Lambda$SLLiveFragment$8ijQsWwNlIY9AzoUYheLIoJUzdw(this, resultData));
            }
        }
    }

    public /* synthetic */ void lambda$dealSysLuckNotice$67$SLLiveFragment(ResultData resultData) {
        this.mLivePusherInfoView.setLuckNoticeAnim(resultData, this.liveId, this.trumpetPlayPeriod);
        ChatEntity chatEntity = new ChatEntity();
        chatEntity.setMsgText(getString(R.string.fq_msg_attention_tips));
        chatEntity.setMsgType(19);
        chatEntity.setTargetName(resultData.anchorName);
        chatEntity.setMsgSendName(resultData.userName);
        chatEntity.setPropId(resultData.drawWay);
        chatEntity.setPropName(resultData.propName);
        chatEntity.setPropNum(resultData.propCount);
        chatEntity.setTargetId(TextUtils.equals(this.liveId, resultData.forwardLiveId) ? null : resultData.forwardLiveId);
        this.mLiveChatMsgView.addChatMsg(chatEntity);
    }

    private void cancelBigAnim() {
        if (this.liveAnimationView.isGiftAnimating() && !TextUtils.equals(this.myUserInfoEntity.getUserId(), this.curBigAnimSendUserId)) {
            this.liveAnimationView.stopGiftAnimating();
        }
    }

    private void addBigAnim(ResultData resultData, int i) {
        GiftDownloadItemEntity giftItemEntity = new GiftItemEntity();
        giftItemEntity.name = resultData.userName;
        giftItemEntity.bigAnimType = i;
        giftItemEntity.avatar = resultData.avatar;
        giftItemEntity.nobilityType = resultData.nobilityType;
        giftItemEntity.guardType = NumberUtils.string2int(resultData.guardType);
        if (TextUtils.equals(resultData.userId, this.myUserInfoEntity.getUserId()) != null) {
            wsManagerPlayLocalAnim(giftItemEntity);
        } else {
            setWsManagerPlayReceiveAnim(giftItemEntity);
        }
    }

    private void dealGuardEnterMsg() {
        if (this.canShowGuardEnterMsg.get() && this.carFullAnimFinish.get()) {
            ResultData resultData = (ResultData) this.guardEnterMsgQueue.poll();
            if (resultData != null) {
                this.canShowGuardEnterMsg.set(false);
                handlerMainPost(new -$$Lambda$SLLiveFragment$opdg1_8UY3u3S3t_GI_LvBIwEwU(this, resultData, AppUtils.formatExpGrade(resultData.expGrade)));
            }
        }
        ConcurrentLinkedQueue concurrentLinkedQueue = this.guardEnterMsgQueue;
        if (concurrentLinkedQueue != null && !concurrentLinkedQueue.isEmpty()) {
            sendWorkHandlerEmptyMessage(10003);
        }
    }

    public /* synthetic */ void lambda$dealGuardEnterMsg$68$SLLiveFragment(ResultData resultData, String str) {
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

    private void dealGiftNotice() {
        if (this.canShowGiftNotice.get()) {
            ResultData resultData = (ResultData) this.giftNoticeQueue.poll();
            if (resultData != null) {
                this.canShowGiftNotice.set(false);
                this.giftNoticeLiveId = resultData.liveId;
                handlerMainPost(new -$$Lambda$SLLiveFragment$8t7OXjGdJoFTnwp4V4jOSq1Cd6E(this, resultData));
            }
        }
    }

    public /* synthetic */ void lambda$dealGiftNotice$69$SLLiveFragment(ResultData resultData) {
        this.mLivePusherInfoView.setGiftNoticeAnim(resultData.userName, resultData.anchorName, resultData.giftNum, resultData.giftName, resultData.markId, AppUtils.getGiftNoticeInterval());
    }

    private void dealAnchorInfoNotice() {
        if (this.canShowAnchorInfoNotice.get()) {
            ResultData resultData = (ResultData) this.anchorInfoNoticeQueue.poll();
            if (resultData != null) {
                this.canShowAnchorInfoNotice.set(false);
                this.curAnchorInfoNoticeEntity = resultData;
                handlerMainPost(new -$$Lambda$SLLiveFragment$sYLFCO0XDHIqbpjVROL_xAsVO4A(this, resultData));
            }
        }
    }

    public /* synthetic */ void lambda$dealAnchorInfoNotice$70$SLLiveFragment(ResultData resultData) {
        int i;
        String str = resultData.sysNoticeType;
        int hashCode = str.hashCode();
        if (hashCode != -1671569065) {
            if (hashCode == -648591709) {
                if (str.equals(ConnectSocketParams.RESULT_DATA_DAY_RANK_UP)) {
                    i = 0;
                    if (i != 0) {
                        this.mLivePusherInfoView.setCharmNoticeAnim(resultData.anchorName, resultData.anchorNewRank, AppUtils.getGiftNoticeInterval());
                    } else if (i != 1) {
                        this.mLivePusherInfoView.setAnchorOpenNoticeAnim(resultData, AppUtils.getGiftNoticeInterval());
                    }
                }
            }
        } else if (str.equals(ConnectSocketParams.RESULT_DATA_ANCHOR_OPEN)) {
            i = 1;
            if (i != 0) {
                this.mLivePusherInfoView.setCharmNoticeAnim(resultData.anchorName, resultData.anchorNewRank, AppUtils.getGiftNoticeInterval());
            } else if (i != 1) {
                this.mLivePusherInfoView.setAnchorOpenNoticeAnim(resultData, AppUtils.getGiftNoticeInterval());
            }
        }
        i = -1;
        if (i != 0) {
            this.mLivePusherInfoView.setCharmNoticeAnim(resultData.anchorName, resultData.anchorNewRank, AppUtils.getGiftNoticeInterval());
        } else if (i != 1) {
            this.mLivePusherInfoView.setAnchorOpenNoticeAnim(resultData, AppUtils.getGiftNoticeInterval());
        }
    }

    private void dealSysNotice() {
        if (this.canShowSysNotice.get()) {
            ResultData resultData = (ResultData) this.sysNoticeQueue.poll();
            if (resultData != null) {
                this.canShowSysNotice.set(false);
                this.tempSysNoticeResultData = resultData;
                handlerMainPost(new -$$Lambda$SLLiveFragment$mbRZweNBmmgwSNlxYJ38Tq2ibSU(this, resultData));
            }
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void lambda$dealSysNotice$71$SLLiveFragment(com.slzhibo.library.model.SocketMessageEvent.ResultData r6) {
        /*
        r5 = this;
        r0 = r6.sysNoticeType;
        r1 = r0.hashCode();
        r2 = 3;
        r3 = 2;
        r4 = 1;
        switch(r1) {
            case -1603387347: goto L_0x002b;
            case -941691210: goto L_0x0021;
            case -370196576: goto L_0x0017;
            case 395254178: goto L_0x000d;
            default: goto L_0x000c;
        };
    L_0x000c:
        goto L_0x0035;
    L_0x000d:
        r1 = "nobilityTrumpetBroadcast";
        r0 = r0.equals(r1);
        if (r0 == 0) goto L_0x0035;
    L_0x0015:
        r0 = 0;
        goto L_0x0036;
    L_0x0017:
        r1 = "generalFlutterScreen";
        r0 = r0.equals(r1);
        if (r0 == 0) goto L_0x0035;
    L_0x001f:
        r0 = 3;
        goto L_0x0036;
    L_0x0021:
        r1 = "universalBroadcast";
        r0 = r0.equals(r1);
        if (r0 == 0) goto L_0x0035;
    L_0x0029:
        r0 = 1;
        goto L_0x0036;
    L_0x002b:
        r1 = "openNobilityBroadcast";
        r0 = r0.equals(r1);
        if (r0 == 0) goto L_0x0035;
    L_0x0033:
        r0 = 2;
        goto L_0x0036;
    L_0x0035:
        r0 = -1;
    L_0x0036:
        if (r0 == 0) goto L_0x0088;
    L_0x0038:
        if (r0 == r4) goto L_0x006a;
    L_0x003a:
        if (r0 == r3) goto L_0x0051;
    L_0x003c:
        if (r0 == r2) goto L_0x003f;
    L_0x003e:
        goto L_0x00ad;
    L_0x003f:
        r0 = r6.type;
        r1 = "recommend";
        r0 = android.text.TextUtils.equals(r1, r0);
        if (r0 == 0) goto L_0x00ad;
    L_0x0049:
        r0 = r5.mLivePusherInfoView;
        r1 = r5.nobilityPlayPeriod;
        r0.setSysNobilityRecommendHotAnim(r6, r1);
        goto L_0x00ad;
    L_0x0051:
        r0 = r6.nobilityType;
        if (r0 != r4) goto L_0x0060;
    L_0x0055:
        r0 = r6.type;
        r1 = "2";
        r0 = android.text.TextUtils.equals(r0, r1);
        if (r0 == 0) goto L_0x0060;
    L_0x005f:
        return;
    L_0x0060:
        r0 = r5.mLivePusherInfoView;
        r1 = r5.liveId;
        r2 = r5.nobilityPlayPeriod;
        r0.setSysNobilityOpenAnim(r6, r1, r2);
        goto L_0x00ad;
    L_0x006a:
        r0 = r5.mLivePusherInfoView;
        r1 = r6.content;
        r2 = r5.nobilityPlayPeriod;
        r0.setSysNoticeAnim(r1, r2);
        r0 = new com.slzhibo.library.model.ChatEntity;
        r0.<init>();
        r6 = r6.content;
        r0.setMsgText(r6);
        r6 = 21;
        r0.setMsgType(r6);
        r6 = r5.mLiveChatMsgView;
        r6.addChatMsg(r0);
        goto L_0x00ad;
    L_0x0088:
        r0 = r5.mLivePusherInfoView;
        r1 = r5.trumpetPlayPeriod;
        r0.setSysNobilityTrumpetAnim(r6, r1);
        r0 = new com.slzhibo.library.model.ChatEntity;
        r0.<init>();
        r1 = r6.content;
        r0.setMsgText(r1);
        r1 = 20;
        r0.setMsgType(r1);
        r1 = r6.userName;
        r0.setMsgSendName(r1);
        r6 = r6.anchorName;
        r0.setTargetName(r6);
        r6 = r5.mLiveChatMsgView;
        r6.addChatMsg(r0);
    L_0x00ad:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.activity.live.SLLiveFragment.lambda$dealSysNotice$71$SLLiveFragment(com.slzhibo.library.model.SocketMessageEvent$ResultData):void");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void dealChatMsg() {
        /*
        r4 = this;
        r0 = new java.util.LinkedList;
        r0.<init>();
        r1 = com.slzhibo.library.ui.activity.live.SLLiveFragment.class;
        monitor-enter(r1);
        r2 = r4.receiveMsgQueue;	 Catch:{ all -> 0x0038 }
        if (r2 == 0) goto L_0x0033;
    L_0x000c:
        r2 = r4.receiveMsgQueue;	 Catch:{ all -> 0x0038 }
        r2 = r2.isEmpty();	 Catch:{ all -> 0x0038 }
        if (r2 == 0) goto L_0x0015;
    L_0x0014:
        goto L_0x0033;
    L_0x0015:
        r2 = 0;
    L_0x0016:
        r3 = 5;
        if (r2 >= r3) goto L_0x0029;
    L_0x0019:
        r3 = r4.receiveMsgQueue;	 Catch:{ all -> 0x0038 }
        r3 = r3.poll();	 Catch:{ all -> 0x0038 }
        r3 = (com.slzhibo.library.model.ChatEntity) r3;	 Catch:{ all -> 0x0038 }
        if (r3 == 0) goto L_0x0029;
    L_0x0023:
        r0.add(r3);	 Catch:{ all -> 0x0038 }
        r2 = r2 + 1;
        goto L_0x0016;
    L_0x0029:
        monitor-exit(r1);	 Catch:{ all -> 0x0038 }
        r1 = new com.slzhibo.library.ui.activity.live.-$$Lambda$SLLiveFragment$ncr1QSMmshwsq-BP7UNGTQRNUCA;
        r1.<init>(r4, r0);
        r4.handlerMainPost(r1);
        return;
    L_0x0033:
        r0 = 1;
        r4.asleep = r0;	 Catch:{ all -> 0x0038 }
        monitor-exit(r1);	 Catch:{ all -> 0x0038 }
        return;
    L_0x0038:
        r0 = move-exception;
        monitor-exit(r1);	 Catch:{ all -> 0x0038 }
        goto L_0x003c;
    L_0x003b:
        throw r0;
    L_0x003c:
        goto L_0x003b;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.activity.live.SLLiveFragment.dealChatMsg():void");
    }

    public /* synthetic */ void lambda$dealChatMsg$72$SLLiveFragment(List list) {
        this.mLiveChatMsgView.addChatMsgList(list);
        sendWorkHandlerEmptyMessageDelayed(10001, 1000);
    }

    private void dealEnterMsg() {
        if (this.canShowEnterMsg.get()) {
            ResultData resultData = (ResultData) this.enterMsgQueue.poll();
            if (resultData != null) {
                this.canShowEnterMsg.set(false);
                if (TextUtils.equals(this.myUserInfoEntity.getUserId(), resultData.userId)) {
                    this.myNobilityType = resultData.nobilityType;
                    UserInfoManager.getInstance().setNobilityType(this.myNobilityType);
                    this.myWeekStar = resultData.isWeekStar;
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
                    handlerMainPost(new -$$Lambda$SLLiveFragment$NBiPZXf-ONm9HdzzuhWvP08MgQ8(this, resultData, formatExpGrade));
                }
            }
        }
    }

    public /* synthetic */ void lambda$dealEnterMsg$73$SLLiveFragment(ResultData resultData, String str) {
        if (TextUtils.isEmpty(resultData.userId)) {
            if (!AppUtils.isChatEnterMsg(resultData.role, resultData.guardType, resultData.carId, resultData.nobilityType)) {
                this.mLiveChatMsgView.setUserGradeInfo(str, resultData.userName);
                this.canShowEnterMsg.set(true);
                resultData = this.enterMsgQueue;
                if (resultData != null && resultData.isEmpty() == null) {
                    sendWorkHandlerEmptyMessageDelayed(10002, 1000);
                    return;
                }
            }
        }
        updateUserList(resultData);
        ChatEntity chatEntity = new ChatEntity();
        chatEntity.setMsgType(0);
        chatEntity.setMsgSendName(resultData.userName);
        chatEntity.setExpGrade(str);
        chatEntity.setRole(resultData.role);
        chatEntity.setUserRole(resultData.userRole);
        chatEntity.setGuardType(NumberUtils.string2int(resultData.guardType));
        chatEntity.setMsgText(getString(R.string.fq_live_join_notify_nobility));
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
        this.canShowEnterMsg.set(true);
        resultData = this.enterMsgQueue;
        if (resultData != null) {
        }
    }

    private void updateUserList(ResultData resultData) {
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

    private void dealGiftBoxMsg(ResultData resultData) {
        ChatEntity chatEntity = new ChatEntity();
        chatEntity.setMsgSendName(resultData.userName);
        chatEntity.setMsgText(getString(R.string.fq_giftbox_tips));
        chatEntity.setMsgType(13);
        chatEntity.setTargetName(resultData.presenterName);
        chatEntity.setPropId(resultData.propId);
        chatEntity.setPropName(resultData.propName);
        chatEntity.setPropNum(resultData.propNum);
        addMsgToQueue(chatEntity);
    }

    private void dealExpGradeUpdate(ResultData resultData) {
        showReceiveMsgOnChatList(resultData, "dealExpGradeUpdate", 15);
    }

    private void dismissDialogs() {
        dismissUserAvatarDialog();
        LivePusherInfoView livePusherInfoView = this.mLivePusherInfoView;
        if (livePusherInfoView != null) {
            livePusherInfoView.dismissDedicateTopDialog();
        }
        Dialog dialog = this.componentsWebViewDialog;
        if (dialog != null && dialog.isShowing()) {
            this.componentsWebViewDialog.dismiss();
        }
        dialog = this.hdLotteryDrawingDialog;
        if (dialog != null && dialog.isShowing()) {
            this.hdLotteryDrawingDialog.dismiss();
        }
        dismissInputMsgDialog();
        dismissDialogFragment(this.giftBottomDialog, this.mTaskBottomDialog, this.mLotteryDialog, this.mWeekStarRankingDialog, this.guardListDialog, this.guardOpenContentDialog, this.giftWallDialog, this.userAchieveDialog, this.componentsDialog, this.privateMsgDialog, this.liveMoreDialog, this.webViewDialog, this.pkRankDialog, this.offlinePrivateMsgDialog, this.payLiveTipsDialog, this.qmInteractUserDialog, this.qmInviteSureDialog, this.qmTaskListUserDialog, this.linkSendApplyDialog, this.linkAnchorInviteDialog, this.linkActionMenuDialog, this.noticeManageDialog, this.linkUserDisconnectLinkDialog, this.productRecommendDialog, this.lyControlWindowDialog, this.lyPlayDescDialog, this.lySendGiftTipsDialog, this.lineChangeDialog, this.sjAnchorCardMoreDialog, this.sjAnchorCardLiveDialog);
        livePusherInfoView = this.mLivePusherInfoView;
        if (livePusherInfoView != null) {
            livePusherInfoView.clearLiveGuide();
        }
        LYCommandView lYCommandView = this.lyCommandView;
        if (lYCommandView != null) {
            lYCommandView.onReleaseData();
        }
        RelativeLayout relativeLayout = this.lyControlWindowView;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(4);
        }
        LiveVoiceTranslationView liveVoiceTranslationView = this.liveVoiceTranslationView;
        if (liveVoiceTranslationView != null) {
            liveVoiceTranslationView.onReleaseData();
        }
    }

    private void dismissUserAvatarDialog() {
        dismissDialogFragment(this.userAvatarDialog, this.userSuperAvatarDialog, this.userGuardAvatarDialog, this.userNobilityAvatarDialog, this.anchorAvatarDialog, this.anchorNobilityAvatarDialog);
    }

    private void dismissInputMsgDialog() {
        Dialog dialog = this.mInputTextMsgDialog;
        if (dialog != null && dialog.isShowing()) {
            this.mInputTextMsgDialog.dismiss();
        }
    }

    public void onDestroy() {
        onReleaseViewData();
        onDestroyViewData();
        super.onDestroy();
    }

    private void sendWorkHandlerEmptyMessage(int i) {
        synchronized (this.synchronizedObj) {
            if (!(this.workHandler == null || this.workHandler.hasMessages(i))) {
                this.workHandler.sendEmptyMessage(i);
            }
        }
    }

    private void sendWorkHandlerEmptyMessageDelayed(int i, long j) {
        synchronized (this.synchronizedObj) {
            if (!(this.workHandler == null || this.workHandler.hasMessages(i))) {
                this.workHandler.sendEmptyMessageDelayed(i, j);
            }
        }
    }

    private void handlerMainPost(Runnable runnable) {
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
            guardItemEntity = new GuardItemEntity();
            BaseUserEntity baseUserEntity = this.anchorItemEntity;
            guardItemEntity.anchorId = baseUserEntity.userId;
            guardItemEntity.anchorName = baseUserEntity.nickname;
            guardItemEntity.expGrade = this.myUserInfoEntity.getExpGrade();
            guardItemEntity.anchorGuardCount = this.liveItemEntity.anchorGuardCount;
            guardItemEntity.liveCount = this.liveCount;
            return guardItemEntity;
        }
        baseUserEntity = this.anchorItemEntity;
        guardItemEntity.anchorId = baseUserEntity.userId;
        guardItemEntity.anchorName = baseUserEntity.nickname;
        guardItemEntity.expGrade = this.myUserInfoEntity.getExpGrade();
        guardItemEntity.anchorGuardCount = this.liveItemEntity.anchorGuardCount;
        guardItemEntity.liveCount = this.liveCount;
        return guardItemEntity;
    }

    private AnchorEntity getAnchorEntityInfo(LiveEntity liveEntity) {
        BaseUserEntity anchorEntity = new AnchorEntity();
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

    private void toNobilityOpenActivity() {
        AppUtils.toNobilityOpenActivity(this.mContext, this.anchorItemEntity);
    }

    private void attentionAnchorAction(View view, String str) {
        if (isConsumptionPermissionUserToLogin() && AppUtils.isAttentionUser(this.mContext, str)) {
            boolean isSelected = view.isSelected() ^ 1;
            view.setSelected(isSelected);
            attentionAnchorAction(isSelected, str);
        }
    }

    private void attentionAnchorAction(boolean z, String str) {
        if (isConsumptionPermissionUserToLogin()) {
            showToast(z ? R.string.fq_text_attention_success : R.string.fq_text_attention_cancel_success);
            ((SLLivePresenter) this.mPresenter).attentionAnchor(str, z);
            this.mLivePusherInfoView.setFollowed(z);
            DBUtils.attentionAnchor(str, z);
            this.mLiveChatMsgView.updateAttentionAnchor(z);
            if (this.mLiveEndInfoView == null) {
                this.mLiveEndInfoView = (LiveEndInfoView) this.vsLiveEndInfoView.inflate();
                this.mLiveEndInfoView.setVisibility(4);
            }
            this.mLiveEndInfoView.setTvAttentionText(z);
            str = this.anchorItemEntity;
            LogEventUtils.uploadFollow(str.openId, str.appId, str.tag, str.expGrade, str.nickname, getString(R.string.fq_live_room), z, this.liveId);
        }
    }

    private void showGuardListDialog(GuardItemEntity guardItemEntity) {
        this.guardItemEntity = guardItemEntity;
        this.guardListDialog = GuardListDialog.newInstance(2, guardItemEntity, new -$$Lambda$SLLiveFragment$-HFtGUHwdCY3d8p2cFMH-HnnPLQ(this, guardItemEntity));
        this.guardListDialog.show(getChildFragmentManager());
    }

    public /* synthetic */ void lambda$showGuardListDialog$74$SLLiveFragment(GuardItemEntity guardItemEntity, View view) {
        if (isConsumptionPermissionUserToLogin() != null && AppUtils.isEnableGuard() != null) {
            this.guardOpenContentDialog = GuardOpenContentDialog.newInstance(guardItemEntity, this);
            this.guardOpenContentDialog.show(getChildFragmentManager());
        }
    }

    private void showGiftWallDialog(AnchorEntity anchorEntity) {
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

    private void showUserAchieveDialog(UserEntity userEntity, String str) {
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

    private void showComponentsWebViewDialog(boolean z, ComponentsEntity componentsEntity) {
        if (isConsumptionPermissionUserToLogin()) {
            if (componentsEntity == null || !componentsEntity.isCorrectLink()) {
                showToast(R.string.fq_game_url_invalid);
            } else if (this.componentsWebViewDialog != null) {
                BaseUserEntity baseUserEntity = this.anchorItemEntity;
                this.componentsWebViewDialog.showDialog(z, baseUserEntity == null ? "" : baseUserEntity.openId, this.anchorAppId, componentsEntity);
            }
        }
    }

    private void showPrivateMessageDialog() {
        if (isConsumptionPermissionUserToLogin()) {
            boolean z;
            Fragment fragment;
            Bundle bundle;
            MsgStatusEntity msgStatusEntity;
            boolean equals = TextUtils.equals(this.anchorId, this.myUserInfoEntity.userId);
            if (!this.isSocketError) {
                if (!this.isSocketClose) {
                    z = false;
                    fragment = this.privateMsgDialog;
                    if (fragment == null) {
                        if (equals) {
                            this.privateMsgDialog = PrivateMsgDialog.newInstance(z);
                        } else {
                            this.privateMsgDialog = PrivateMsgDialog.newInstance(true, z);
                        }
                        this.privateMsgDialog.setSendPrivateMsgListener(this);
                        this.privateMsgDialog.show(getChildFragmentManager());
                    } else if (!fragment.isAdded()) {
                        bundle = new Bundle();
                        if (equals) {
                            bundle.putBoolean(PrivateMsgDialog.TYPE_FORM_ANCHOR, true);
                        }
                        bundle.putInt(PrivateMsgDialog.CONTENT_TYPE_KEY, 1);
                        bundle.putBoolean(PrivateMsgDialog.TYPE_SOCKET_STATUS, z);
                        this.privateMsgDialog.setArguments(bundle);
                        this.privateMsgDialog.show(getChildFragmentManager());
                    }
                    msgStatusEntity = new MsgStatusEntity();
                    msgStatusEntity.appId = UserInfoManager.getInstance().getAppId();
                    msgStatusEntity.userId = UserInfoManager.getInstance().getUserId();
                    msgStatusEntity.readStatus = "1";
                    DBUtils.saveOrUpdateMsgStatus(msgStatusEntity);
                    updateMoreRedDot();
                }
            }
            z = true;
            fragment = this.privateMsgDialog;
            if (fragment == null) {
                if (equals) {
                    this.privateMsgDialog = PrivateMsgDialog.newInstance(z);
                } else {
                    this.privateMsgDialog = PrivateMsgDialog.newInstance(true, z);
                }
                this.privateMsgDialog.setSendPrivateMsgListener(this);
                this.privateMsgDialog.show(getChildFragmentManager());
            } else if (fragment.isAdded()) {
                bundle = new Bundle();
                if (equals) {
                    bundle.putBoolean(PrivateMsgDialog.TYPE_FORM_ANCHOR, true);
                }
                bundle.putInt(PrivateMsgDialog.CONTENT_TYPE_KEY, 1);
                bundle.putBoolean(PrivateMsgDialog.TYPE_SOCKET_STATUS, z);
                this.privateMsgDialog.setArguments(bundle);
                this.privateMsgDialog.show(getChildFragmentManager());
            }
            msgStatusEntity = new MsgStatusEntity();
            msgStatusEntity.appId = UserInfoManager.getInstance().getAppId();
            msgStatusEntity.userId = UserInfoManager.getInstance().getUserId();
            msgStatusEntity.readStatus = "1";
            DBUtils.saveOrUpdateMsgStatus(msgStatusEntity);
            updateMoreRedDot();
        }
    }

    private void changePrivateMessageNetStatus(boolean z) {
        Fragment fragment = this.privateMsgDialog;
        if (fragment != null && fragment.isAdded()) {
            this.privateMsgDialog.changeNetStatus(z);
        }
    }

    private void showLiveMoreDialog() {
        boolean isEmpty = TextUtils.isEmpty(this.liveItemEntity.shelfId) ^ 1;
        OnMenuItemClickListener anonymousClass68 = new OnMenuItemClickListener() {
            public void onItemClick(int i, MenuEntity menuEntity) {
                i = SLLiveFragment.this;
                i.dismissDialogFragment(i.liveMoreDialog);
                switch (menuEntity.getMenuType()) {
                    case 273:
                        if (SLLiveFragment.this.isConsumptionPermissionUserToLogin() != 0) {
                            SLLiveFragment.this.toggleTrans();
                            break;
                        }
                        return;
                    case 274:
                        SLLiveFragment.this.showPrivateMessageDialog();
                        break;
                    case 275:
                        if (SLLiveFragment.this.isConsumptionPermissionUserToLogin() != 0) {
                            if (SLLiveFragment.this.isLiveEnd() == 0) {
                                if (SLLiveFragment.this.mLiveAdBannerBottomView.isOneselfInitiateTask() == 0) {
                                    ((SLLivePresenter) SLLiveFragment.this.mPresenter).sendUserPendingTaskRequest(SLLiveFragment.this.liveId, new ResultCallBack<QMInteractTaskEntity>() {
                                        public void onSuccess(QMInteractTaskEntity qMInteractTaskEntity) {
                                            SLLiveFragment.this.showQMInteractTaskListDialog(qMInteractTaskEntity);
                                        }

                                        public void onError(int i, String str) {
                                            SLLiveFragment.this.showQMInteractUserDialog();
                                        }
                                    });
                                    break;
                                } else {
                                    SLLiveFragment.this.showQMInteractTaskListDialog(null);
                                    return;
                                }
                            }
                            SLLiveFragment.this.showToast(R.string.fq_qm_live_end_start_task_tips);
                            return;
                        }
                        return;
                    case 276:
                        SLLiveFragment.this.showLinkVoiceApplyDetailDialog(false);
                        break;
                    case 277:
                        SLLiveFragment.this.showProductRecommendDialog(null);
                        break;
                    case 278:
                        SLLiveFragment.this.showLYControlWindowDialog(0);
                        break;
                    case 279:
                        SLLiveFragment.this.showLineChangeDialog();
                        break;
                    case 280:
                        SLLiveFragment.this.showAnchorCardDialog(true);
                        break;
                    default:
                        break;
                }
            }
        };
        if (this.liveMoreDialog == null) {
            this.liveMoreDialog = LiveMoreDialog.newInstance(this.isTranOpen, isVideoRoomType(), isEmpty, anonymousClass68);
            this.liveMoreDialog.show(getChildFragmentManager());
            return;
        }
        this.bundleArgs = new Bundle();
        this.bundleArgs.putBoolean(ConstantUtils.RESULT_FLAG, this.isTranOpen);
        this.bundleArgs.putBoolean(ConstantUtils.RESULT_ITEM, isVideoRoomType());
        this.bundleArgs.putBoolean(ConstantUtils.RESULT_FLAG_VAR, isEmpty);
        this.liveMoreDialog.setArguments(this.bundleArgs);
        this.liveMoreDialog.setOnItemClickListener(anonymousClass68);
        showDialogFragment(this.liveMoreDialog);
    }

    private void showLotteryDialog() {
        if (this.mLotteryDialog == null) {
            this.mLotteryDialog = LotteryDialog.newInstance(this.liveId, new OnLotteryDialogCallback() {
                public void onClickAnchorAvatarListener(AnchorEntity anchorEntity) {
                    SLLiveFragment.this.startActivityById(anchorEntity.liveId);
                }

                public void onClickUserAvatarListener(UserEntity userEntity) {
                    SLLiveFragment.this.showUserCard(userEntity);
                }

                public void onJumpBackpackDialogListener() {
                    if (SLLiveFragment.this.giftBottomDialog != null) {
                        SLLiveFragment.this.getUserBalance(0);
                        SLLiveFragment.this.isLotteryDialogFlag = true;
                        SLLiveFragment.this.giftBottomDialog.initTagSelector(false);
                        SLLiveFragment.this.giftBottomDialog.show(SLLiveFragment.this.getChildFragmentManager());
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
            this.componentsDialog = ComponentsDialog.newInstance(this.isLotteryBoomStatus, new OnGameItemClickListener() {
                public void onItemClick(int i, ComponentsEntity componentsEntity) {
                    if (componentsEntity != null) {
                        i = SLLiveFragment.this;
                        i.dismissDialogFragment(i.componentsDialog);
                        if (componentsEntity.isCacheLotteryComponents() != 0) {
                            SLLiveFragment.this.showLotteryDialog();
                        } else {
                            SLLiveFragment.this.showComponentsWebViewDialog(true, componentsEntity);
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

    private void showPKRankDialog() {
        if (this.pkRankDialog == null) {
            this.pkRankDialog = PKRankDialog.newInstance(this.liveId, new SimpleUserCardCallback() {
                public void onAnchorItemClickListener(AnchorEntity anchorEntity) {
                    super.onAnchorItemClickListener(anchorEntity);
                    SLLiveFragment.this.showUserCard(AppUtils.formatUserEntity(anchorEntity));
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

    private void showQMInteractUserDialog() {
        OnQMInteractCallback anonymousClass72 = new SimpleQMInteractCallback() {
            public void onSendInvitationListener(String str, String str2, String str3, String str4) {
                if (SLLiveFragment.this.isConsumptionPermissionUserToLogin()) {
                    if (SLLiveFragment.this.isFirstGetMyBalanceGift) {
                        SLLiveFragment.this.isFirstGetMyBalanceGift = false;
                        final String str5 = str;
                        final String str6 = str2;
                        final String str7 = str3;
                        final String str8 = str4;
                        ((SLLivePresenter) SLLiveFragment.this.mPresenter).getUserOver(true, new ResultCallBack<MyAccountEntity>() {
                            public void onSuccess(MyAccountEntity myAccountEntity) {
                                SLLiveFragment.this.showQMInviteSureDialog(str5, str6, str7, str8);
                            }

                            public void onError(int i, String str) {
                                SLLiveFragment.this.showToast(R.string.fq_userover_loading_fail);
                            }
                        });
                    } else {
                        SLLiveFragment.this.showQMInviteSureDialog(str, str2, str3, str4);
                    }
                }
            }
        };
        if (this.qmInteractUserDialog == null) {
            this.qmInteractUserDialog = QMInteractUserDialog.newInstance(this.liveId, this.anchorId, anonymousClass72);
            this.qmInteractUserDialog.show(getChildFragmentManager());
        } else {
            this.bundleArgs = new Bundle();
            this.bundleArgs.putString(ConstantUtils.RESULT_ID, this.liveId);
            this.bundleArgs.putString(ConstantUtils.RESULT_ITEM, this.anchorId);
            this.qmInteractUserDialog.setArguments(this.bundleArgs);
            this.qmInteractUserDialog.setOnQMInteractCallback(anonymousClass72);
            showDialogFragment(this.qmInteractUserDialog);
        }
        SysConfigInfoManager.getInstance().setEnableQMInteractRedDot(false);
        updateMoreRedDot();
    }

    private void showQMInviteSureDialog(String str, String str2, String str3, String str4) {
        if (this.myPriceBalance <= 0.0d) {
            AppUtils.onRechargeListener(r6.mContext);
        } else if (NumberUtils.mul(NumberUtils.string2Double(str3), NumberUtils.string2Double(str4)) > r6.myPriceBalance) {
            AppUtils.onRechargeListener(r6.mContext);
        } else {
            final String str5 = str;
            final String str6 = str2;
            final String str7 = str3;
            final String str8 = str4;
            r6.qmInviteSureDialog = SureCancelDialog.newInstance(null, r6.mContext.getString(R.string.fq_qm_invite_sure_tips), r6.mContext.getString(R.string.fq_btn_cancel), r6.mContext.getString(R.string.fq_qm_sure_send), R.color.fq_text_black, new OnClickListener() {
                public void onClick(View view) {
                }
            }, new OnClickListener() {
                public void onClick(View view) {
                    ((SLLivePresenter) SLLiveFragment.this.mPresenter).sendQMInteractInviteRequest(SLLiveFragment.this.liveId, str5, str6, str7, str8, new ResultCallBack<Object>() {
                        public void onSuccess(Object obj) {
                            obj = SLLiveFragment.this;
                            if (obj.isDialogFragmentAdded(obj.qmInteractUserDialog) != null) {
                                SLLiveFragment.this.qmInteractUserDialog.resetTask();
                            }
                            SLLiveFragment.this.showToast(R.string.fq_qm_interact_task_publish_success);
                            obj = SLLiveFragment.this;
                            obj.dismissDialogFragment(obj.qmInteractUserDialog);
                        }

                        public void onError(int i, String str) {
                            if (TextUtils.equals(String.valueOf(i), ConstantUtils.GIFT_NEED_UPDATE) != 0) {
                                i = SLLiveFragment.this;
                                if (i.isDialogFragmentAdded(i.qmInteractUserDialog) != 0) {
                                    SLLiveFragment.this.qmInteractUserDialog.sendGiftRequest(true);
                                }
                            }
                        }
                    });
                }
            });
            r6.qmInviteSureDialog.show(getChildFragmentManager());
        }
    }

    private void showQMInteractTaskListDialog(QMInteractTaskEntity qMInteractTaskEntity) {
        OnQMInteractCallback anonymousClass75 = new SimpleQMInteractCallback() {
            public void onBackQMInteractConfigListener() {
                super.onBackQMInteractConfigListener();
                if (SLLiveFragment.this.isLiveEnd()) {
                    SLLiveFragment.this.showToast(R.string.fq_qm_live_end_start_task_tips);
                } else if (SLLiveFragment.this.mLiveAdBannerBottomView.isOneselfInitiateTask()) {
                    SLLiveFragment.this.showToast(R.string.fq_qm_start_task_wait_tips);
                } else {
                    ((SLLivePresenter) SLLiveFragment.this.mPresenter).sendUserPendingTaskRequest(SLLiveFragment.this.liveId, new ResultCallBack<QMInteractTaskEntity>() {
                        public void onSuccess(QMInteractTaskEntity qMInteractTaskEntity) {
                            SLLiveFragment.this.showToast(R.string.fq_qm_start_task_wait_tips);
                        }

                        public void onError(int i, String str) {
                            i = SLLiveFragment.this;
                            i.dismissDialogFragment((BaseRxDialogFragment) i.qmTaskListUserDialog);
                            SLLiveFragment.this.showQMInteractUserDialog();
                        }
                    });
                }
            }

            public void onSendGiftListener(final GiftDownloadItemEntity giftDownloadItemEntity) {
                super.onSendGiftListener(giftDownloadItemEntity);
                if (SLLiveFragment.this.isConsumptionPermissionUserToLogin() && SLLiveFragment.this.isCanSendGift()) {
                    if (SLLiveFragment.this.isFirstGetMyBalanceGift) {
                        SLLiveFragment.this.isFirstGetMyBalanceGift = false;
                        ((SLLivePresenter) SLLiveFragment.this.mPresenter).getUserOver(true, new ResultCallBack<MyAccountEntity>() {
                            public void onSuccess(MyAccountEntity myAccountEntity) {
                                SLLiveFragment.this.sendGift(giftDownloadItemEntity);
                            }

                            public void onError(int i, String str) {
                                SLLiveFragment.this.showToast(R.string.fq_userover_loading_fail);
                            }
                        });
                    } else {
                        SLLiveFragment.this.sendGift(giftDownloadItemEntity);
                    }
                }
            }
        };
        if (this.qmTaskListUserDialog == null) {
            this.qmTaskListUserDialog = QMTaskListUserDialog.newInstance(this.liveId, qMInteractTaskEntity, anonymousClass75);
            this.qmTaskListUserDialog.show(getChildFragmentManager());
            return;
        }
        this.bundleArgs = new Bundle();
        this.bundleArgs.putString(ConstantUtils.RESULT_ID, this.liveId);
        this.bundleArgs.putParcelable(ConstantUtils.RESULT_ITEM, qMInteractTaskEntity);
        this.qmTaskListUserDialog.setArguments(this.bundleArgs);
        this.qmTaskListUserDialog.setOnQMInteractCallback(anonymousClass75);
        showDialogFragment(this.qmTaskListUserDialog);
    }

    private void loadHdLotteryDrawInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, long j, String str10) {
        SLLiveFragment sLLiveFragment = this;
        String str11 = str;
        String str12 = str10;
        if (TextUtils.equals("1", str12)) {
            sLLiveFragment.mLiveAdBannerBottomView.addHdLotteryWindowView(false, str11, j);
            UserEntity userEntity = sLLiveFragment.myUserInfoEntity;
            int partHdLotteryCount = userEntity == null ? 0 : userEntity.getPartHdLotteryCount();
            BaseUserEntity baseUserEntity = sLLiveFragment.anchorItemEntity;
            sLLiveFragment.hdLotteryDrawingDialog.initDrawInfo(str, str2, str3, str4, str5, str6, str7, str8, str9, j, baseUserEntity != null ? baseUserEntity.nickname : "", partHdLotteryCount);
            return;
        }
        sLLiveFragment.mLiveAdBannerBottomView.onLotteryEnd();
        if (TextUtils.equals("3", str12)) {
            sLLiveFragment.hdLotteryDrawingDialog.onCompleteLottery(str11);
        } else {
            sLLiveFragment.hdLotteryDrawingDialog.onStartTimerLotteryEnd(str11);
        }
    }

    public void sendHdLotteryGift(GiftDownloadItemEntity giftDownloadItemEntity, String str) {
        if (this.myPriceBalance <= 0.0d) {
            AppUtils.onRechargeListener(this.mContext);
            return;
        }
        if (TextUtils.equals("2", str) != null && AppUtils.isAttentionAnchor(this.anchorId) == null) {
            attentionAnchorAction(true, this.anchorId);
        }
        sendGift(giftDownloadItemEntity);
    }

    private void showHdLotteryDrawDialog() {
        HdLotteryDrawingDialog hdLotteryDrawingDialog = this.hdLotteryDrawingDialog;
        if (hdLotteryDrawingDialog != null) {
            hdLotteryDrawingDialog.show();
        }
    }

    private void showPayLiveEvaluationDialog() {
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

    private void showLinkVoiceApplyDetailDialog(boolean z) {
        boolean isVoiceRoomType = isVoiceRoomType();
        if (!isConsumptionPermissionUserToLogin()) {
            return;
        }
        if (isLiveEnd()) {
            showToast(isVoiceRoomType ? R.string.fq_yy_live_end_start_link_tips_2 : R.string.fq_yy_live_end_start_link_tips);
        } else if (this.isEnablePK) {
            showToast(R.string.fq_yy_pk_enable_tips);
        } else if (!this.isBanGroup || this.isRTCStream) {
            YYLinkCallback anonymousClass76 = new SimpleYYLinkCallback() {
                public void onDisconnectLinkListener() {
                    super.onDisconnectLinkListener();
                    if (SLLiveFragment.this.isVoiceRoomType()) {
                        SLLiveFragment.this.updateYYLinkIconView(null);
                        SLLiveFragment.this.stopRTC();
                    }
                    if (SLLiveFragment.this.isVideoRoomType()) {
                        SLLiveFragment.this.disconnectVideoLink(false);
                    }
                }
            };
            int currentLinkMode = this.yyLinkSeatListView.getCurrentLinkMode();
            if (this.linkSendApplyDialog == null) {
                this.linkSendApplyDialog = YYLinkSendApplyDialog.newInstance(this.anchorItemEntity, currentLinkMode, isVoiceRoomType, this.isRTCStream, z, anonymousClass76);
                this.linkSendApplyDialog.show(getChildFragmentManager());
            } else {
                this.bundleArgs = new Bundle();
                this.bundleArgs.putInt(ConstantUtils.RESULT_COUNT, currentLinkMode);
                this.bundleArgs.putBoolean(ConstantUtils.RESULT_FLAG, isVoiceRoomType);
                this.bundleArgs.putBoolean(ConstantUtils.RESULT_ENTER_SOURCE, this.isRTCStream);
                this.bundleArgs.putBoolean(ConstantUtils.RESULT_FLAG_VAR, z);
                this.bundleArgs.putParcelable(ConstantUtils.RESULT_ITEM, this.anchorItemEntity);
                this.linkSendApplyDialog.setArguments(this.bundleArgs);
                this.linkSendApplyDialog.setLinkCallback(anonymousClass76);
                showDialogFragment(this.linkSendApplyDialog);
            }
        } else {
            showToast(R.string.fq_yy_pk_ban_group_code_tips);
        }
    }

    private void showAnchorInviteUserDialog(String str) {
        YYLinkCallback anonymousClass77 = new SimpleYYLinkCallback() {
            public void onUserAcceptRefuseLinkListener(boolean z, boolean z2, YYRTCEntity yYRTCEntity) {
                if (z2 && yYRTCEntity != null) {
                    SLLiveFragment.this.startRTC(yYRTCEntity.rtcAppId, yYRTCEntity.rtcToken, NumberUtils.string2int(yYRTCEntity.rtcUid), yYRTCEntity.rtcRoomId);
                    SLLiveFragment.this.showLinkVoiceApplyDetailDialog(true);
                }
            }
        };
        boolean isVoiceRoomType = isVoiceRoomType();
        if (this.linkAnchorInviteDialog == null) {
            this.linkAnchorInviteDialog = YYLinkAnchorInviteDialog.newInstance(this.liveId, String.valueOf(this.liveCount), str, isVoiceRoomType, anonymousClass77);
            this.linkAnchorInviteDialog.show(getChildFragmentManager());
            return;
        }
        this.bundleArgs = new Bundle();
        this.bundleArgs.putString(ConstantUtils.RESULT_ID, this.liveId);
        this.bundleArgs.putString(ConstantUtils.RESULT_COUNT, String.valueOf(this.liveCount));
        this.bundleArgs.putString(ConstantUtils.RESULT_ITEM, str);
        this.bundleArgs.putBoolean(ConstantUtils.RESULT_FLAG, isVoiceRoomType);
        this.linkAnchorInviteDialog.setArguments(this.bundleArgs);
        this.linkAnchorInviteDialog.setLinkCallback(anonymousClass77);
        this.linkAnchorInviteDialog.show(getChildFragmentManager());
    }

    private void showLinkActionMenuDialog(YYLinkApplyEntity yYLinkApplyEntity) {
        if (yYLinkApplyEntity != null) {
            YYLinkCallback anonymousClass78 = new SimpleYYLinkCallback() {
                public void onLinkActionMenuListener(int i, YYLinkApplyEntity yYLinkApplyEntity) {
                    if (yYLinkApplyEntity != null) {
                        if (i == 4) {
                            i = SLLiveFragment.this;
                            i.dismissDialogFragment(i.linkActionMenuDialog);
                            i = SLLiveFragment.this;
                            i.showUserCard(i.formatUserEntity(yYLinkApplyEntity));
                        } else if (i == 1) {
                            if (NumberUtils.string2int(yYLinkApplyEntity.surplusNum) > 0) {
                                SLLiveFragment.this.showLikeSeatView(yYLinkApplyEntity);
                                i = SLLiveFragment.this;
                                i.dismissDialogFragment((BaseRxDialogFragment) i.linkActionMenuDialog);
                            } else {
                                SLLiveFragment.this.showToast(R.string.fq_yy_like_count_over);
                            }
                        } else if (i == 3) {
                            i = SLLiveFragment.this;
                            i.dismissDialogFragment((BaseRxDialogFragment) i.linkActionMenuDialog);
                        }
                    }
                }
            };
            if (this.linkActionMenuDialog == null) {
                this.linkActionMenuDialog = YYLinkActionMenuDialog.newInstance(this.liveId, String.valueOf(this.liveCount), yYLinkApplyEntity, anonymousClass78);
                this.linkActionMenuDialog.show(getChildFragmentManager());
            } else {
                this.bundleArgs = new Bundle();
                this.bundleArgs.putString(ConstantUtils.RESULT_ID, this.liveId);
                this.bundleArgs.putString(ConstantUtils.RESULT_COUNT, String.valueOf(this.liveCount));
                this.bundleArgs.putParcelable(ConstantUtils.RESULT_ITEM, yYLinkApplyEntity);
                this.linkActionMenuDialog.setArguments(this.bundleArgs);
                this.linkActionMenuDialog.setLinkCallback(anonymousClass78);
                showDialogFragment(this.linkActionMenuDialog);
            }
        }
    }

    private void showLinkNoticeManageDialog() {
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

    private void showLinkUserDisconnectLinkDialog(OnClickListener onClickListener) {
        this.linkUserDisconnectLinkDialog = SureCancelDialog.newInstance(null, getString(R.string.fq_yy_link_leave_tips), getString(R.string.fq_btn_cancel), getString(R.string.fq_yy_link_leave), R.color.fq_text_black, onClickListener);
        this.linkUserDisconnectLinkDialog.show(getChildFragmentManager());
    }

    private void showProductRecommendDialog(HJProductEntity hJProductEntity) {
        String str = this.liveItemEntity.shelfId;
        OnHJProductCallback anonymousClass79 = new SimpleOnHJProductCallback() {
            public void onBuyProductSuccessCallback(MyAccountEntity myAccountEntity) {
                super.onBuyProductSuccessCallback(myAccountEntity);
                SLLiveFragment.this.onUserOverSuccess(myAccountEntity);
            }
        };
        if (this.productRecommendDialog == null) {
            this.productRecommendDialog = HJProductRecommendDialog.newInstance(str, this.anchorId, hJProductEntity, anonymousClass79);
            this.productRecommendDialog.show(getChildFragmentManager());
            return;
        }
        this.bundleArgs = new Bundle();
        this.bundleArgs.putString(ConstantUtils.RESULT_ID, str);
        this.bundleArgs.putString(ConstantUtils.RESULT_FLAG, this.anchorId);
        this.bundleArgs.putParcelable(ConstantUtils.RESULT_ITEM, hJProductEntity);
        this.productRecommendDialog.setArguments(this.bundleArgs);
        this.productRecommendDialog.setOnHJProductCallback(anonymousClass79);
        showDialogFragment(this.productRecommendDialog);
    }

    private void showLYControlWindowDialog(int i) {
        if (isBluetoothConnection()) {
            OnLYDeviceCallback anonymousClass80 = new SimpleOnLYDeviceCallback() {
                public void onModelSelectedCallback(int i, Data data) {
                    super.onModelSelectedCallback(i, data);
                    SLLiveFragment.this.showLYSendGiftTipsDialog(false, i, data);
                }

                public void onShowControlWindowView() {
                    super.onShowControlWindowView();
                    SLLiveFragment.this.showLYControlWindowViewStub(true);
                }
            };
            if (this.lyControlWindowDialog == null) {
                this.lyControlWindowDialog = LYControlWindowDialog.newInstance(this.liveId, i, anonymousClass80);
                this.lyControlWindowDialog.show(getChildFragmentManager());
            } else {
                this.bundleArgs = new Bundle();
                this.bundleArgs.putString(ConstantUtils.RESULT_ID, this.liveId);
                this.bundleArgs.putInt(ConstantUtils.RESULT_FLAG, i);
                this.lyControlWindowDialog.setArguments(this.bundleArgs);
                this.lyControlWindowDialog.setCallback(anonymousClass80);
                showDialogFragment(this.lyControlWindowDialog);
            }
            return;
        }
        showToast(R.string.fq_ly_anchor_bluetooth_tips);
    }

    private void showLYControlWindowViewStub(boolean z) {
        if (isBluetoothConnection()) {
            if (this.lyControlWindowView == null) {
                this.lyControlWindowView = (LYControlWindowView) this.lyControlWindowViewStub.inflate();
            }
            if (!z || this.lyControlWindowView.getVisibility() != 0) {
                this.lyControlWindowView.setVisibility(z ? false : true);
                this.lyControlWindowView.updateModelData(this.liveId);
                this.lyControlWindowView.setCallback(new SimpleOnLYDeviceCallback() {
                    public void onModelSelectedCallback(int i, Data data) {
                        super.onModelSelectedCallback(i, data);
                        if (i != -2) {
                            SLLiveFragment.this.showLYSendGiftTipsDialog(true, i, data);
                        } else if (SLLiveFragment.this.isConsumptionPermissionUserToLogin() != 0) {
                            SLLiveFragment.this.showLYControlWindowDialog(-2);
                        }
                    }

                    public void onShowModelDataDialog() {
                        super.onShowModelDataDialog();
                        SLLiveFragment.this.showLYControlWindowDialog(0);
                    }

                    public void onFreeCountdownCompleteCallback() {
                        super.onFreeCountdownCompleteCallback();
                        SLLiveFragment.this.mLiveAdBannerBottomView.showLYBluetoothView(true, true);
                    }

                    public void onClose() {
                        if (SLLiveFragment.this.lyControlWindowDialog != null) {
                            SLLiveFragment.this.lyControlWindowDialog.resetCustomPaint();
                        }
                    }
                });
                return;
            }
            return;
        }
        showToast(R.string.fq_ly_anchor_bluetooth_tips);
    }

    private void showLYSendGiftTipsDialog(boolean z, int i, final Data data) {
        if (!isConsumptionPermissionUserToLogin()) {
            return;
        }
        if (isSocketClose()) {
            showToast(R.string.fq_ly_socket_error_send_tips);
        } else if (i == 5) {
            ((SLLivePresenter) this.mPresenter).onSendBluetoothSendRequest(this.liveId, new ResultCallBack<Object>() {
                public void onError(int i, String str) {
                }

                public void onSuccess(Object obj) {
                    SLLiveFragment.this.mLiveAdBannerBottomView.showLYBluetoothView(false);
                    if (SLLiveFragment.this.lyControlWindowView != null) {
                        SLLiveFragment.this.lyControlWindowView.startCountdown();
                    }
                }
            });
        } else if (data != null) {
            BaseGiftBackpackEntity shakeGiftItem = GiftDownLoadManager.getInstance().getShakeGiftItem();
            if (shakeGiftItem != null) {
                final ResultCallBack anonymousClass83 = new ResultCallBack<Object>() {
                    public void onSuccess(Object obj) {
                        SLLiveFragment.this.showLYControlWindowViewStub(true);
                    }

                    public void onError(int i, String str) {
                        if (TextUtils.equals(String.valueOf(i), ConstantUtils.GIFT_NEED_UPDATE) != 0) {
                            SLLiveFragment.this.onGiftResUpdateAndTips(null);
                            if (SLLiveFragment.this.lyControlWindowView != 0) {
                                SLLiveFragment.this.lyControlWindowView.setVisibility(4);
                            }
                        }
                    }
                };
                final String str = shakeGiftItem.markId;
                if (z) {
                    if (i != true) {
                        if (SysConfigInfoManager.getInstance().isLYSendGiftPrompt(i)) {
                            ((SLLivePresenter) this.mPresenter).onSendBluetoothSendRequest(data.id, data.waveBand, this.liveId, str, data.totalPrice, anonymousClass83);
                        } else {
                            long string2long = NumberUtils.string2long(data.totalPrice) / NumberUtils.string2long(shakeGiftItem.price, 1);
                            z = getString(R.string.fq_ly_send_gift_tips, new Object[]{String.valueOf(string2long), shakeGiftItem.name, AppUtils.formatDisplayPrice(data.totalPrice, false), data.name});
                            OnClickListener anonymousClass84 = new OnClickListener() {
                                public void onClick(View view) {
                                    SLLivePresenter sLLivePresenter = (SLLivePresenter) SLLiveFragment.this.mPresenter;
                                    view = data;
                                    sLLivePresenter.onSendBluetoothSendRequest(view.id, view.waveBand, SLLiveFragment.this.liveId, str, data.totalPrice, anonymousClass83);
                                }
                            };
                            if (this.lySendGiftTipsDialog == null) {
                                this.lySendGiftTipsDialog = LYSendGiftTipsDialog.newInstance(z, i, anonymousClass84);
                                this.lySendGiftTipsDialog.show(getChildFragmentManager());
                            } else {
                                this.bundleArgs = new Bundle();
                                this.bundleArgs.putString(ConstantUtils.RESULT_ITEM, z);
                                this.bundleArgs.putInt(ConstantUtils.RESULT_FLAG, i);
                                this.lySendGiftTipsDialog.setArguments(this.bundleArgs);
                                this.lySendGiftTipsDialog.setOnSureListener(anonymousClass84);
                                showDialogFragment(this.lySendGiftTipsDialog);
                            }
                        }
                        return;
                    }
                }
                ((SLLivePresenter) this.mPresenter).onSendBluetoothSendRequest(data.id, data.waveBand, this.liveId, str, data.totalPrice, anonymousClass83);
            }
        }
    }

    private void showLineChangeDialog() {
        OnLineChangeCallback anonymousClass85 = new OnLineChangeCallback() {
            public void onChangeLineH264() {
                if (SLLiveFragment.this.liveItemEntity != null) {
                    SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                    sLLiveFragment.updatePullStreamUrl(sLLiveFragment.liveItemEntity.getDefPullStreamUrlStr(SLLiveFragment.this.liveItemEntity.getPullStreamUrlListByH264()), SLLiveFragment.this.liveItemEntity.getPullStreamUrlListByH264());
                    SLLiveFragment.this.switchStream();
                }
            }

            public void onChangeLineH265() {
                if (SLLiveFragment.this.liveItemEntity != null) {
                    SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                    sLLiveFragment.updatePullStreamUrl(sLLiveFragment.liveItemEntity.getDefPullStreamUrlStr(SLLiveFragment.this.liveItemEntity.getPullStreamUrlListByH265()), SLLiveFragment.this.liveItemEntity.getPullStreamUrlListByH265());
                    SLLiveFragment.this.switchStream();
                }
            }

            public void onDecodingType(boolean z) {
                if (SLLiveFragment.this.playManager != null) {
                    SLLiveFragment.this.playManager.setUsingMediaCodec(z);
                    SLLiveFragment.this.switchStream();
                }
            }

            public void onBackMoreDialog() {
                SLLiveFragment.this.showLiveMoreDialog();
            }
        };
        LineChangeDialog lineChangeDialog = this.lineChangeDialog;
        if (lineChangeDialog == null) {
            this.lineChangeDialog = LineChangeDialog.newInstance(anonymousClass85);
            this.lineChangeDialog.show(getChildFragmentManager());
            return;
        }
        lineChangeDialog.setOnLineChangeCallback(anonymousClass85);
        showDialogFragment(this.lineChangeDialog);
    }

    private void showAnchorCardDialog(final boolean z) {
        final SJCommonCallback anonymousClass86 = new SimpleSJCommonCallback() {
            public void onAnchorCardUnlockClickListener() {
                super.onAnchorCardUnlockClickListener();
                if (z) {
                    SLLiveFragment.this.showAnchorCardDialog(false);
                } else {
                    SLLiveFragment.this.showGiftPanel();
                }
            }

            public void onCopyContentCallback(String str) {
                super.onCopyContentCallback(str);
                if (TextUtils.isEmpty(str)) {
                    SLLiveFragment.this.showToast(R.string.fq_sj_copy_content_fail_tips);
                    return;
                }
                ((ClipboardManager) SLLiveFragment.this.mContext.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text/plain", str));
                SLLiveFragment.this.showToast(R.string.fq_sj_copy_content_success_tips);
            }

            public void onAnchorCardCloseCallback() {
                super.onAnchorCardCloseCallback();
                SLLiveFragment.this.isEnableAnchorCard = false;
                if (SLLiveFragment.this.mLivePusherInfoView != null) {
                    SLLiveFragment.this.mLivePusherInfoView.closeAnchorCardWindow();
                }
            }

            public void onAnchorCardUnlockStatusCallback(boolean z, int i) {
                super.onAnchorCardUnlockStatusCallback(z, i);
                if (z) {
                    if (SLLiveFragment.this.mLivePusherInfoView) {
                        z = new SJAnchorCardInfoEntity();
                        z.state = "1";
                        SLLiveFragment.this.mLivePusherInfoView.initAnchorCard(z);
                    }
                    i = 100;
                }
                if (!LiveManagerUtils.getInstance().isUserConsumptionFlag(SLLiveFragment.this.liveId, SLLiveFragment.this.liveCount)) {
                    LiveManagerUtils.getInstance().addUserConsumptionMap(SLLiveFragment.this.liveId, SLLiveFragment.this.liveCount, i > 0);
                }
            }
        };
        if (!z) {
            ((SLLivePresenter) this.mPresenter).sendAnchorCardProgressRequest(this.anchorId, false, new ResultCallBack<SJAnchorCardInfoEntity>() {
                public void onSuccess(SJAnchorCardInfoEntity sJAnchorCardInfoEntity) {
                    if (sJAnchorCardInfoEntity != null) {
                        if (!sJAnchorCardInfoEntity.isCloseAnchorCard()) {
                            if (SLLiveFragment.this.sjAnchorCardLiveDialog == null) {
                                SLLiveFragment.this.sjAnchorCardLiveDialog = SJAnchorCardLiveDialog.newInstance(sJAnchorCardInfoEntity, anonymousClass86);
                                SLLiveFragment.this.sjAnchorCardLiveDialog.show(SLLiveFragment.this.getChildFragmentManager());
                            } else {
                                SLLiveFragment.this.bundleArgs = new Bundle();
                                SLLiveFragment.this.bundleArgs.putParcelable(ConstantUtils.RESULT_ITEM, sJAnchorCardInfoEntity);
                                SLLiveFragment.this.sjAnchorCardLiveDialog.setArguments(SLLiveFragment.this.bundleArgs);
                                SLLiveFragment.this.sjAnchorCardLiveDialog.setCommonCallback(anonymousClass86);
                                sJAnchorCardInfoEntity = SLLiveFragment.this;
                                sJAnchorCardInfoEntity.showDialogFragment(sJAnchorCardInfoEntity.sjAnchorCardLiveDialog);
                            }
                            return;
                        }
                    }
                    sJAnchorCardInfoEntity = anonymousClass86;
                    if (sJAnchorCardInfoEntity != null) {
                        sJAnchorCardInfoEntity.onAnchorCardCloseCallback();
                    }
                    SLLiveFragment.this.showToast(R.string.fq_sj_anchor_no_enable_card_toast);
                }

                public void onError(int i, String str) {
                    i = anonymousClass86;
                    if (i != 0) {
                        i.onAnchorCardCloseCallback();
                    }
                    SLLiveFragment.this.showToast(R.string.fq_sj_anchor_no_enable_card_toast);
                }
            });
        } else if (this.sjAnchorCardMoreDialog) {
            this.bundleArgs = new Bundle();
            this.bundleArgs.putString(ConstantUtils.RESULT_ID, this.liveId);
            this.bundleArgs.putString(ConstantUtils.RESULT_ENTER_SOURCE, this.anchorId);
            this.bundleArgs.putString(ConstantUtils.RESULT_COUNT, this.liveCount);
            this.bundleArgs.putBoolean(ConstantUtils.RESULT_FLAG, this.isEnableAnchorCard);
            this.sjAnchorCardMoreDialog.setArguments(this.bundleArgs);
            this.sjAnchorCardMoreDialog.setCommonCallback(anonymousClass86);
            showDialogFragment(this.sjAnchorCardMoreDialog);
        } else {
            this.sjAnchorCardMoreDialog = SJAnchorCardMoreDialog.newInstance(this.isEnableAnchorCard, this.anchorId, this.liveId, this.liveCount, anonymousClass86);
            this.sjAnchorCardMoreDialog.show(getChildFragmentManager());
        }
    }

    private void loadOperationActivityAdDialog() {
        if (!this.isOperationActivityAdDialog.get()) {
            ArrayList operateActivityListByType = CacheUtils.getOperateActivityListByType(true);
            if (operateActivityListByType != null) {
                Observable.just(operateActivityListByType).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<ArrayList<ActivityListEntity>>() {
                    public void accept(ArrayList<ActivityListEntity> arrayList) throws Exception {
                        if (arrayList == null) {
                            return;
                        }
                        if (!arrayList.isEmpty()) {
                            arrayList = arrayList.iterator();
                            while (arrayList.hasNext()) {
                                ActivityListEntity activityListEntity = (ActivityListEntity) arrayList.next();
                                if (activityListEntity.isCorrectLink()) {
                                    ActivityDBEntity activityItemInfoById = DBUtils.getActivityItemInfoById(activityListEntity.id);
                                    DBUtils.saveOrUpdateActivityItemInfo(activityListEntity);
                                    if (activityItemInfoById == null) {
                                        SLLiveFragment.this.showGiftBagWebViewDialog(activityListEntity);
                                    } else if (activityItemInfoById.isShowActivityDialog()) {
                                        SLLiveFragment.this.showGiftBagWebViewDialog(activityListEntity);
                                    }
                                }
                            }
                        }
                    }
                });
            }
        }
    }

    private void showGiftBagWebViewDialog(ActivityListEntity activityListEntity) {
        GiftBagWebViewDialog.newInstance(activityListEntity).show(getChildFragmentManager());
        this.isOperationActivityAdDialog.set(true);
    }

    private void disconnectVideoLink(boolean z) {
        handlerMainPost(new -$$Lambda$SLLiveFragment$gTpg6pP98sObLBcEZVScqfxdDSo(this, z));
    }

    public /* synthetic */ void lambda$disconnectVideoLink$75$SLLiveFragment(boolean z) {
        stopRTC();
        dismissDialogFragment(this.linkSendApplyDialog);
        this.linkSendApplyDialog = null;
        this.mLiveAdBannerBottomView.dismissYYSmallWindow();
        if (z) {
            ((SLLivePresenter) this.mPresenter).onSendVideoRoomUserRTCErrorRequest(this.liveId, this.liveCount);
        }
    }

    private void updateYYLinkIconView(String str) {
        if (TextUtils.isEmpty(str)) {
            this.ivYYLink.setImageResource(R.drawable.fq_ic_anchor_connect_default);
        } else {
            this.ivYYLink.setImageResource(TextUtils.equals(str, "0") != null ? R.drawable.fq_ic_anchor_connect_ing : R.drawable.fq_ic_anchor_connect_off);
        }
    }

    private void showDialogFragment(BaseRxDialogFragment baseRxDialogFragment) {
        if (baseRxDialogFragment != null && !baseRxDialogFragment.isAdded()) {
            baseRxDialogFragment.show(getChildFragmentManager());
        }
    }

    private void dismissDialogFragment(BaseRxDialogFragment baseRxDialogFragment) {
        if (baseRxDialogFragment != null && baseRxDialogFragment.isAdded()) {
            baseRxDialogFragment.dismiss();
        }
    }

    private void dismissDialogFragment(BaseRxDialogFragment... baseRxDialogFragmentArr) {
        for (Fragment fragment : baseRxDialogFragmentArr) {
            if (fragment != null && fragment.isAdded()) {
                fragment.dismiss();
            }
        }
    }

    private boolean isShowDialogFragment(BaseRxDialogFragment baseRxDialogFragment) {
        return (baseRxDialogFragment == null || baseRxDialogFragment.isResumed() == null) ? null : true;
    }

    private boolean isDialogFragmentAdded(BaseRxDialogFragment baseRxDialogFragment) {
        return (baseRxDialogFragment == null || baseRxDialogFragment.isAdded() == null) ? null : true;
    }

    private void noticeClickToActivity(String str) {
        RxTimerUtils.getInstance().timer(this.mContext, 200, TimeUnit.MILLISECONDS, new -$$Lambda$SLLiveFragment$Xq0jQS4YIgBn0RVUGXHv27aHAsA(this, str));
    }

    public /* synthetic */ void lambda$noticeClickToActivity$76$SLLiveFragment(String str, long j) {
        startActivityById(str);
    }

    private void onAdBannerClick(BannerEntity bannerEntity) {
        if (bannerEntity != null) {
            if (bannerEntity.isLiveSDKCallback()) {
                AppUtils.onCustomAdBannerClickListener(this.mContext, bannerEntity.url);
                return;
            }
            if (bannerEntity.isGameComponents()) {
                bannerEntity = CacheUtils.getLocalCacheComponentsById(bannerEntity.componentId);
                if (bannerEntity == null || !bannerEntity.isCacheLotteryComponents()) {
                    showComponentsWebViewDialog(true, bannerEntity);
                } else {
                    showLotteryDialog();
                }
            } else if (bannerEntity.isJumpLiveRoom()) {
                startActivityById(bannerEntity.url);
            } else if (bannerEntity.isJumpWebUrl()) {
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
        boolean z = true;
        if (componentsEntity == null || !componentsEntity.isCacheLotteryComponents()) {
            if (!this.ivComponentsView.isBoomStatus() || !this.ivComponentsView.isLuxuryBoomType()) {
                z = false;
            }
            return z;
        }
        if (!this.ivRecommendComponents.isBoomStatus() || !this.ivRecommendComponents.isLuxuryBoomType()) {
            z = false;
        }
        return z;
    }

    private void showLinkPKLayoutView(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, long j2, boolean z, boolean z2) {
        if (this.mPKInfoView == null) {
            r0.mPKInfoView = (PKInfoView) r0.vsPKInfoView.inflate();
        }
        r0.isEnablePK = true;
        r0.mLivePusherInfoView.setLiveAdBannerViewVisibility(false);
        r0.rootView.setBackgroundResource(R.drawable.fq_ic_pk_main_bottom_bg);
        ReSizeUtils.reSizeAudienceViewSmall(r0.rootView.getChildAt(0), getContributionViewTopMarginHeight());
        r0.mPKInfoView.adjustViewLayout(ReSizeUtils.getPKVideoViewHeight(), getPKViewTopMarginHeight());
        if (z2) {
            r0.mPKInfoView.showLMSuccessView(str, str2, str3, str4, str5, str6, str7, j, j2, z);
        } else {
            r0.mPKInfoView.showLMSuccessView(str, str2, str3, str4, str5, str6, str7, true);
        }
        r0.mPKInfoView.setOnPkViewListener(new OnPkViewListener() {
            public void onReadyPK(View view) {
            }

            public void onAttentionAnchor(String str, View view) {
                if (SLLiveFragment.this.isConsumptionPermissionUserToLogin()) {
                    ((SLLivePresenter) SLLiveFragment.this.mPresenter).attentionAnchor(str, 1);
                    SLLiveFragment.this.showToast(R.string.fq_text_attention_success);
                    DBUtils.attentionAnchor(str, true);
                    view.setVisibility(4);
                }
            }

            public void onEnterLiveRoom(String str) {
                SLLiveFragment.this.startActivityById(str);
            }

            public void onShowPKRanking() {
                SLLiveFragment.this.showPKRankDialog();
            }

            public void onPkCountDownComplete() {
                SLLiveFragment.this.mPKTimerDisposable = Observable.timer(30, TimeUnit.SECONDS, AndroidSchedulers.mainThread()).subscribe(new Consumer<Long>() {
                    public void accept(Long l) throws Exception {
                        if (SLLiveFragment.this.linkMicPKType.get() != 281 || SLLiveFragment.this.linkMicPKType.get() != 288) {
                            ((SLLivePresenter) SLLiveFragment.this.mPresenter).onGetFP(SLLiveFragment.this.liveId, SLLiveFragment.this.liveItemEntity.isPKEnd(), true);
                        }
                    }
                });
                ((SLLivePresenter) SLLiveFragment.this.mPresenter).compositeDisposableAdd(SLLiveFragment.this.mPKTimerDisposable);
            }
        });
    }

    private void stopLinkMicPk() {
        stopPKTimerDisposable();
        this.mLivePusherInfoView.setLiveAdBannerViewVisibility(true);
        this.linkMicPKType.set(288);
        ReSizeUtils.reAudienceSizeViewBig(this.rootView.getChildAt(0));
        this.rootView.setBackgroundResource(0);
        PKInfoView pKInfoView = this.mPKInfoView;
        if (pKInfoView != null) {
            pKInfoView.onRelease();
        }
        this.isEnablePK = false;
    }

    private void initLinkPKAssistData(String str, String str2, String str3, List<String> list, String str4, String str5, String str6, List<String> list2) {
        PKInfoView pKInfoView = this.mPKInfoView;
        if (pKInfoView != null) {
            pKInfoView.initAssistData(str, str2, str3, list, str4, str5, str6, list2);
        }
    }

    private void onLinkPKEnd(String str, String str2, String str3, List<String> list, String str4, String str5, String str6, List<String> list2, boolean z) {
        this.linkMicPKType.set(ConstantUtils.PK_TYPE_PK_ENDING);
        PKInfoView pKInfoView = this.mPKInfoView;
        if (pKInfoView != null) {
            pKInfoView.onPKEnd(str, str2, str3, list, str4, str5, str6, list2, z);
        }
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
            long j = ((this.livingEndTime - this.livingStartTime) % DateUtils.ONE_HOUR_MILLIONS) / 60000;
            if (j >= 1) {
                ((SLLivePresenter) this.mPresenter).watchHistoryReport(this.liveId, j);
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

    private boolean isLiving() {
        return this.liveStatus;
    }

    private boolean isLiveEnd() {
        return this.isLiveEnd;
    }

    private void updateAnchorContribution(ResultData resultData) {
        if (resultData != null) {
            handlerMainPost(new -$$Lambda$SLLiveFragment$AOR8FXpbkukjDr8OaM8Tr9ohoO4(this, resultData));
        }
    }

    public /* synthetic */ void lambda$updateAnchorContribution$77$SLLiveFragment(ResultData resultData) {
        this.mLivePusherInfoView.setAnchorContribution(AppUtils.formatContributionValue(resultData));
    }

    private void onNoEnterLivePermission(String str) {
        if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            onFinishActivity();
            if (!SLLiveSDK.getSingleton().sdkCallbackListener.onEnterLivePermissionListener(this.mContext, 2)) {
                showToast(str);
            }
        }
    }

    private void onFinishActivity() {
        try {
            stopSocket();
            this.mActivity.onBackPressed();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showContentView(int i, boolean z) {
        int i2 = 0;
        this.ivClosed.setVisibility(z ? false : true);
        this.mRlControllerView.setVisibility(i == 256 ? 0 : 4);
        this.rlWatermarkShadowBg.setVisibility(i == 256 ? 0 : 4);
        z = this.livePayEnterView;
        if (z) {
            z.setVisibility(i == 259 ? 0 : 4);
        }
        z = this.mLiveEndInfoView;
        if (z) {
            if (i != 257) {
                i2 = 4;
            }
            z.setVisibility(i2);
        }
    }

    private void stopPKTimerDisposable() {
        Disposable disposable = this.mPKTimerDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            this.mPKTimerDisposable.dispose();
        }
    }

    private void setViewPagerScrollEnable(boolean z) {
        OnFragmentInteractionListener onFragmentInteractionListener = this.onFragmentInteractionListener;
        if (onFragmentInteractionListener != null) {
            onFragmentInteractionListener.setViewPagerScroll(z);
        }
    }

    private void initWatermarkConfig() {
        WatermarkConfigEntity watermarkConfig = SysConfigInfoManager.getInstance().getWatermarkConfig();
        if (watermarkConfig != null) {
            StringBuilder stringBuilder = new StringBuilder();
            if (watermarkConfig.isEnableLiveRoom()) {
                stringBuilder.append(getString(R.string.fq_live_room_num, new Object[]{this.liveId}));
            }
            if (watermarkConfig.isEnableDate()) {
                if (watermarkConfig.isEnableLiveRoom()) {
                    stringBuilder.append(" | ");
                }
                stringBuilder.append(DateUtils.getCurrentDateTime(DateUtils.C_DATE_PATTON_DEFAULT_1));
            }
            this.tvWatermarkRoom.setText(stringBuilder.toString());
            this.tvWatermarkTitle.setText(watermarkConfig.platform);
            this.tvWatermarkUrl.setText(watermarkConfig.downloadUrl);
            if (!TextUtils.isEmpty(watermarkConfig.logoUrl)) {
                GlideUtils.loadImage(this.mContext, this.ivWatermarkLogo, watermarkConfig.logoUrl, R.drawable.fq_ic_live_watermark);
            }
        }
    }

    private void uploadLeaveLiveEvent() {
        LogEventUtils.shutDownTimerTask(LogConstants.LEAVE_ROOM_EVENT_NAME, false);
        if (this.livingStartTime != 0 && isLiving()) {
            this.livingEndTime = System.currentTimeMillis();
            long j = ((this.livingEndTime - this.livingStartTime) % DateUtils.ONE_HOUR_MILLIONS) / 60000;
            if (j >= 1) {
                LogEventUtils.uploadLeaveRoom(this.anchorItemEntity, String.valueOf(j), this.liveId, this.myUserInfoEntity.expGrade);
            }
        }
    }

    private void saveLiveUploadData() {
        LiveDataEntity liveDataEntity = new LiveDataEntity();
        liveDataEntity.liveId = this.liveId;
        BaseUserEntity baseUserEntity = this.anchorItemEntity;
        liveDataEntity.anchorId = baseUserEntity.openId;
        liveDataEntity.appId = baseUserEntity.appId;
        liveDataEntity.endTime = System.currentTimeMillis();
        liveDataEntity.startTime = this.livingStartTime;
        baseUserEntity = this.anchorItemEntity;
        liveDataEntity.expGrade = baseUserEntity.expGrade;
        liveDataEntity.nickname = baseUserEntity.nickname;
        liveDataEntity.tag = baseUserEntity.tag;
        liveDataEntity.viewerLevel = this.myUserInfoEntity.expGrade;
        DBUtils.saveOrUpdateLiveData(liveDataEntity);
    }

    private void updateUserBalance(String str) {
        this.myPriceBalance = NumberUtils.string2Double(str);
        if (this.myPriceBalance < 0.0d) {
            this.myPriceBalance = 0.0d;
        }
        str = this.giftBottomDialog;
        if (str != null) {
            str.setUserBalance(this.myPriceBalance);
        }
        str = this.mLotteryDialog;
        if (str != null) {
            str.setUserBalance(this.myPriceBalance);
        }
    }

    private void addPrivateMsgData(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        MsgDetailListEntity msgDetailListEntity = new MsgDetailListEntity();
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
        str = new MsgListEntity();
        str.userId = UserInfoManager.getInstance().getUserId();
        str.appId = UserInfoManager.getInstance().getAppId();
        str.targetId = str2;
        str.time = String.valueOf(System.currentTimeMillis());
        DBUtils.saveOrUpdateMsgList(str);
        handlerMainPost(new -$$Lambda$SLLiveFragment$sc9szmsjNrLNUGF_zxnVgXV75JY(this, str, msgDetailListEntity));
    }

    public /* synthetic */ void lambda$addPrivateMsgData$78$SLLiveFragment(MsgListEntity msgListEntity, MsgDetailListEntity msgDetailListEntity) {
        Fragment fragment = this.privateMsgDialog;
        if (fragment == null || !fragment.isAdded()) {
            msgListEntity = new MsgStatusEntity();
            msgListEntity.appId = UserInfoManager.getInstance().getAppId();
            msgListEntity.userId = UserInfoManager.getInstance().getUserId();
            msgListEntity.readStatus = "0";
            DBUtils.saveOrUpdateMsgStatus(msgListEntity);
            updateMoreRedDot();
            return;
        }
        this.privateMsgDialog.dealMsg(msgListEntity, msgDetailListEntity);
    }

    private void showPayLiveTips() {
        this.mLivePusherInfoView.setChargeTypeTips(isPayLiveTicket(), this.ticketPrice);
        if (SysConfigInfoManager.getInstance().isEnableRatingGuide() && isPayLiveTicket() && this.showGuideRating) {
            this.mLivePusherInfoView.showGuideRating(this.mActivity);
        }
    }

    private void payLiveTipsDialogOnRelease() {
        PayLiveTipsDialog payLiveTipsDialog = this.payLiveTipsDialog;
        if (payLiveTipsDialog != null) {
            this.isPayLiveTipsDialog = false;
            payLiveTipsDialog.compositeDisposableClear();
            dismissDialogFragment(this.payLiveTipsDialog);
            this.payLiveTipsDialog = null;
        }
    }

    private void showRecommendComponentsView() {
        this.cacheRecommendComponents = CacheUtils.getLocalCacheRecommendComponents(this.liveRecommendGameId);
        ComponentsEntity componentsEntity = this.cacheRecommendComponents;
        if (componentsEntity == null) {
            this.ivRecommendComponents.setVisibility(8);
        } else if (componentsEntity.isCacheLotteryComponents()) {
            if (AppUtils.isEnableTurntable()) {
                this.ivRecommendComponents.setVisibility(0);
                this.ivRecommendComponents.initCoverDrawableRes(R.drawable.fq_ic_lottery);
                return;
            }
            this.ivRecommendComponents.setVisibility(8);
        } else if (TextUtils.isEmpty(this.cacheRecommendComponents.imgUrl)) {
            this.ivRecommendComponents.setVisibility(8);
        } else {
            this.ivRecommendComponents.setVisibility(0);
            this.ivRecommendComponents.initCoverImgUrl(this.cacheRecommendComponents.imgUrl);
        }
    }

    private void updatePullStreamUrl(String str, List<String> list) {
        this.pullStreamUrl = str;
        this.pullStreamUrlList.clear();
        this.pullStreamUrlList.addAll(list);
    }

    private void updatePullStreamUrlByEntity(String str, String str2) {
        if (this.liveItemEntity == null) {
            this.liveItemEntity = new LiveItemEntity();
        }
        LiveItemEntity liveItemEntity = this.liveItemEntity;
        liveItemEntity.pullStreamUrl = str;
        liveItemEntity.pullStreamUrlH265 = str2;
        if (SysConfigInfoManager.getInstance().isPlayH265Video() != null) {
            str = this.liveItemEntity;
            updatePullStreamUrl(str.getDefPullStreamUrlStr(str.getPullStreamUrlListByH265()), this.liveItemEntity.getPullStreamUrlListByH265());
            return;
        }
        str = this.liveItemEntity;
        updatePullStreamUrl(str.getDefPullStreamUrlStr(str.getPullStreamUrlListByH264()), this.liveItemEntity.getPullStreamUrlListByH264());
    }

    private void updateMoreRedDot() {
        if (this.qBadgeView != null) {
            int i;
            if (!DBUtils.isUnReadBoolean()) {
                if (!SysConfigInfoManager.getInstance().isEnableQMInteractRedDot()) {
                    i = 0;
                    this.qBadgeView.setBadgeNumber(i);
                }
            }
            i = -1;
            this.qBadgeView.setBadgeNumber(i);
        }
    }

    private void addQMNoticeAnimView(ResultData resultData) {
        if (this.qmNoticeAnimView == null) {
            this.qmNoticeAnimView = new QMNoticeAnimView(this.mContext);
            this.qmNoticeAnimView.setOnQMInteractCallback(new SimpleQMInteractCallback() {
                public void onTaskStatusUpdateListener(String str, String str2) {
                    super.onTaskStatusUpdateListener(str, str2);
                    onNoticeAnimViewDismissListener();
                }

                public void onNoticeAnimViewDismissListener() {
                    super.onNoticeAnimViewDismissListener();
                    SLLiveFragment.this.canShowIntimateNotice.set(true);
                    if (!SLLiveFragment.this.intimateTaskQueue.isEmpty()) {
                        SLLiveFragment.this.sendWorkHandlerEmptyMessage(ConstantUtils.INTIMATE_TASK_NOTICE);
                    }
                }

                public void onUserCardListener(String str) {
                    super.onUserCardListener(str);
                    ((SLLivePresenter) SLLiveFragment.this.mPresenter).getUserCardInfo(str);
                }
            });
            LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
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

    private YYLinkApplyEntity formatUserJoinLinkSeat(ResultData resultData) {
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

    private YYLinkApplyEntity formatVideoLinkDetailInfo(ResultData resultData) {
        YYLinkApplyEntity yYLinkApplyEntity = new YYLinkApplyEntity();
        yYLinkApplyEntity.userId = resultData.userId;
        yYLinkApplyEntity.userName = resultData.userName;
        yYLinkApplyEntity.userAvatar = resultData.userAvatar;
        yYLinkApplyEntity.status = "1";
        yYLinkApplyEntity.isQuiet = resultData.isQuiet;
        return yYLinkApplyEntity;
    }

    private UserEntity formatUserEntity(YYLinkApplyEntity yYLinkApplyEntity) {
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

    private void addYYLinkChatMsgNotice(String str) {
        ChatEntity chatEntity = new ChatEntity();
        chatEntity.setMsgType(10);
        chatEntity.setMsgText(str);
        this.mLiveChatMsgView.addChatMsg(chatEntity);
    }

    private boolean isEnableBackgroundPlay() {
        return SysConfigInfoManager.getInstance().isEnableBackgroundPlay();
    }

    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if (baseEvent instanceof LoginEvent) {
            this.isLoginRequest = true;
            ((SLLivePresenter) this.mPresenter).getUserOver();
            if (isPayLiveNeedBuyTicket() != null) {
                ((SLLivePresenter) this.mPresenter).onUserCheckTicket(this.liveId, false);
            } else {
                sendLiveInitInfoRequest();
            }
            return;
        }
        if (baseEvent instanceof UpdateBalanceEvent) {
            ((SLLivePresenter) this.mPresenter).getUserOver();
        }
        if (baseEvent instanceof NobilityOpenEvent) {
            NobilityOpenEvent nobilityOpenEvent = (NobilityOpenEvent) baseEvent;
            if (nobilityOpenEvent.isOpenSuccess) {
                showToast(nobilityOpenEvent.toastTips);
                updateUserBalance(nobilityOpenEvent.accountBalance);
            }
        }
    }

    public void onNetNone() {
        RxTimerUtils.getInstance().timerBindDestroyFragment(getLifecycleProvider(), 2, TimeUnit.SECONDS, new -$$Lambda$SLLiveFragment$xsAxpuUdqjdF3CKKuQ-eXsjdLuY());
    }

    public /* synthetic */ void lambda$onNetNone$79$SLLiveFragment(long j) {
        if (NetUtils.isNetworkAvailable() == null) {
            showToast(R.string.fq_text_no_network);
        }
    }

    public void on4G() {
        NetworkPromptDialog.newInstance(getResources().getString(R.string.fq_text_mobile_net), getResources().getString(R.string.fq_text_go_on), getResources().getString(R.string.fq_text_stop), -$$Lambda$SLLiveFragment$W7wrLRe4KaBMakEBR2ye8Tkp1ZQ.INSTANCE, new -$$Lambda$SLLiveFragment$LbToyOlXqBn86UcfBRIXQKweP4Y()).show(getChildFragmentManager());
    }

    public /* synthetic */ void lambda$on4G$81$SLLiveFragment(View view) {
        onFinishActivity();
    }

    private void resetAllField() {
        String str = "";
        this.liveId = str;
        this.liveCount = str;
        this.pullStreamUrl = str;
        this.luckNoticeLiveId = str;
        this.giftNoticeLiveId = str;
        this.curAnchorInfoNoticeEntity = null;
        this.curBigAnimSendUserId = str;
        this.asleep = true;
        this.lastMsg = str;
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
        this.countDownTime = (long) (this.postIntervalTimes * 3);
        this.myPriceBalance = 0.0d;
        this.myScoreBalance = 0.0d;
        this.onLineCount.set(0);
        this.speakLevel = "1";
        this.myUserInfoEntity = null;
        this.guardItemEntity = null;
        this.anchorItemEntity = null;
        this.isFirstGetMyBalanceLottery = true;
        this.isFirstGetMyBalanceGift = true;
        this.livingStartTime = 0;
        this.livingEndTime = 0;
        this.speakTotalCount.set(0);
        String str2 = "0";
        this.chargeType = str2;
        this.isPayLive = false;
        this.isBuyTicket = false;
        this.isPayLiveTipsDialog = false;
        this.showGuideRating = true;
        this.ticketPrice = str2;
        this.isFirstInitPlayManager = false;
        this.isLotteryBoomStatus = false;
        this.isLoginRequest = false;
        this.isEnablePK = false;
        this.uploadDataEnterSource = getString(R.string.fq_hot_list);
        this.isRTCStream = false;
        this.isBanGroup = false;
        this.liveRecommendGameId = str;
        this.isEnableAnchorCard = false;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void onReleaseViewData() {
        /*
        r6 = this;
        r6.thermometerDisposable();
        r0 = com.blankj.utilcode.util.SPUtils.getInstance();
        r1 = "MUTE_KEY";
        r2 = 0;
        r0.put(r1, r2);
        r0 = com.blankj.utilcode.util.SPUtils.getInstance();
        r1 = 1;
        r2 = "NOT_NOTICE_GAME_KEY";
        r0.put(r2, r1);
        r0 = r6.isRTCStream;
        r2 = 0;
        if (r0 != 0) goto L_0x0026;
    L_0x001c:
        r0 = r6.linkSendApplyDialog;
        if (r0 == 0) goto L_0x0038;
    L_0x0020:
        r0 = r0.isUserLinkApplying();
        if (r0 == 0) goto L_0x0038;
    L_0x0026:
        r0 = r6.mPresenter;
        r0 = (com.slzhibo.library.ui.presenter.SLLivePresenter) r0;
        r3 = r6.isVoiceRoomType();
        r4 = r6.liveId;
        r5 = r6.liveCount;
        r0.onSendUserDisconnectLinkRequest(r3, r4, r5, r2);
        r6.stopRTC();
    L_0x0038:
        r6.watchRecordReport();
        r6.uploadLeaveLiveEvent();
        r0 = r6.isLiving();
        if (r0 == 0) goto L_0x004d;
    L_0x0044:
        r0 = r6.mPresenter;
        r0 = (com.slzhibo.library.ui.presenter.SLLivePresenter) r0;
        r3 = "leave";
        r0.setEnterOrLeaveLiveRoomMsg(r3);
    L_0x004d:
        r0 = r6.swipeAnimationController;
        r0.resetClearScreen();
        r0 = 258; // 0x102 float:3.62E-43 double:1.275E-321;
        r6.showContentView(r0, r1);
        r0 = 4;
        r6.showLiveLoadingView(r0);
        r1 = com.slzhibo.library.utils.HandlerUtils.getInstance();
        r1.stopIOThread();
        r6.stopSocket();
        r6.dismissDialogs();
        r1 = r6.mGiftBoxView;
        if (r1 == 0) goto L_0x0074;
    L_0x006c:
        r1.setVisibility(r0);
        r0 = r6.mGiftBoxView;
        r0.release();
    L_0x0074:
        r0 = r6.mLiveAdBannerBottomView;
        if (r0 == 0) goto L_0x007b;
    L_0x0078:
        r0.onReleaseAllView();
    L_0x007b:
        r0 = r6.mTaskBottomDialog;
        if (r0 == 0) goto L_0x0084;
    L_0x007f:
        r0.onDestroy();
        r6.mTaskBottomDialog = r2;
    L_0x0084:
        r0 = r6.mLivePusherInfoView;
        if (r0 == 0) goto L_0x008b;
    L_0x0088:
        r0.onRelease();
    L_0x008b:
        r0 = r6.mLiveChatMsgView;
        if (r0 == 0) goto L_0x0092;
    L_0x008f:
        r0.onRelease();
    L_0x0092:
        r0 = r6.livePayEnterView;
        if (r0 == 0) goto L_0x00a1;
    L_0x0096:
        r0 = r6.isPayLiveNeedBuyTicket();
        if (r0 == 0) goto L_0x00a1;
    L_0x009c:
        r0 = r6.livePayEnterView;
        r0.onRelease();
    L_0x00a1:
        r0 = r6.mLotteryDialog;
        if (r0 == 0) goto L_0x00aa;
    L_0x00a5:
        r0.onRelease();
        r6.mLotteryDialog = r2;
    L_0x00aa:
        r6.onLotteryBoomClosed();
        r0 = r6.mainHandler;
        if (r0 == 0) goto L_0x00b4;
    L_0x00b1:
        r0.removeCallbacksAndMessages(r2);
    L_0x00b4:
        r0 = r6.workHandler;
        if (r0 == 0) goto L_0x00bb;
    L_0x00b8:
        r0.removeCallbacksAndMessages(r2);
    L_0x00bb:
        r0 = r6.cdDisposable;
        if (r0 == 0) goto L_0x00cc;
    L_0x00bf:
        r0 = r0.isDisposed();
        if (r0 != 0) goto L_0x00cc;
    L_0x00c5:
        r0 = r6.cdDisposable;
        r0.dispose();
        r6.cdDisposable = r2;
    L_0x00cc:
        r0 = r6.giftBottomDialog;
        if (r0 == 0) goto L_0x00d5;
    L_0x00d0:
        r0.release();
        r6.giftBottomDialog = r2;
    L_0x00d5:
        r0 = r6.componentsWebViewDialog;
        if (r0 == 0) goto L_0x00dc;
    L_0x00d9:
        r0.onRelease();
    L_0x00dc:
        r0 = r6.hdLotteryDrawingDialog;
        if (r0 == 0) goto L_0x00e3;
    L_0x00e0:
        r0.onReleaseData();
    L_0x00e3:
        r0 = r6.isEnablePK;
        if (r0 == 0) goto L_0x00ea;
    L_0x00e7:
        r6.stopLinkMicPk();
    L_0x00ea:
        r0 = r6.liveAnimationView;
        if (r0 == 0) goto L_0x00f1;
    L_0x00ee:
        r0.onDestroy();
    L_0x00f1:
        r0 = r6.liveEndEvaluationDialog;
        if (r0 == 0) goto L_0x00f7;
    L_0x00f5:
        r6.liveEndEvaluationDialog = r2;
    L_0x00f7:
        r0 = r6.qmInteractUserDialog;
        if (r0 == 0) goto L_0x00fd;
    L_0x00fb:
        r6.qmInteractUserDialog = r2;
    L_0x00fd:
        r6.clearQMNoticeAnimView();
        r6.payLiveTipsDialogOnRelease();
        r0 = r6.isVoiceRoomType();
        if (r0 == 0) goto L_0x010c;
    L_0x0109:
        r6.voiceRoomViewDataRelease();
    L_0x010c:
        r0 = r6.mPresenter;
        r0 = (com.slzhibo.library.ui.presenter.SLLivePresenter) r0;
        r0.clearCompositeDisposable();
        r6.clearAllMapData();
        r6.resetAllField();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.activity.live.SLLiveFragment.onReleaseViewData():void");
    }

    private void clearAllMapData() {
        ConcurrentLinkedQueue concurrentLinkedQueue = this.receiveMsgQueue;
        if (concurrentLinkedQueue != null) {
            concurrentLinkedQueue.clear();
        }
        concurrentLinkedQueue = this.enterMsgQueue;
        if (concurrentLinkedQueue != null) {
            concurrentLinkedQueue.clear();
        }
        concurrentLinkedQueue = this.guardEnterMsgQueue;
        if (concurrentLinkedQueue != null) {
            concurrentLinkedQueue.clear();
        }
        concurrentLinkedQueue = this.giftNoticeQueue;
        if (concurrentLinkedQueue != null) {
            concurrentLinkedQueue.clear();
        }
        concurrentLinkedQueue = this.sysNoticeQueue;
        if (concurrentLinkedQueue != null) {
            concurrentLinkedQueue.clear();
        }
        concurrentLinkedQueue = this.gameNoticeQueue;
        if (concurrentLinkedQueue != null) {
            concurrentLinkedQueue.clear();
        }
        concurrentLinkedQueue = this.anchorInfoNoticeQueue;
        if (concurrentLinkedQueue != null) {
            concurrentLinkedQueue.clear();
        }
        concurrentLinkedQueue = this.luckNoticeQueue;
        if (concurrentLinkedQueue != null) {
            concurrentLinkedQueue.clear();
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
        List list = this.pullStreamUrlList;
        if (list != null) {
            list.clear();
        }
        concurrentLinkedQueue = this.privateMsgQueue;
        if (concurrentLinkedQueue != null) {
            concurrentLinkedQueue.clear();
        }
        concurrentLinkedQueue = this.intimateTaskQueue;
        if (concurrentLinkedQueue != null) {
            concurrentLinkedQueue.clear();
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

    public void sendPrivateMsg(MsgDetailListEntity msgDetailListEntity) {
        WsManager wsManager = this.wsManager;
        if (wsManager != null) {
            wsManager.sendChatMessage(MessageHelper.convertToPrivateChatMsg(msgDetailListEntity));
        }
    }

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

    private void startRTC(String str, String str2, int i, String str3) {
        if (PermissionUtils.isGranted(new String[]{Permission.RECORD_AUDIO})) {
            this.isRTCStream = true;
            if (this.playManager != null) {
                showLiveLoadingView(4);
                this.playManager.stopRTMPStream();
            }
            if (this.rtcController == null) {
                this.rtcController = new RTCController(this.mContext);
            }
            this.rtcController.setCallBack(new RTCCallBack() {
                public void onJoinSuccess(String str) {
                    ((SLLivePresenter) SLLiveFragment.this.mPresenter).onSendVideoUserConnectSuccessRequest(SLLiveFragment.this.liveId, SLLiveFragment.this.liveCount, str);
                }

                public VideoCanvas onRemoteUserJoinSuccess(int i) {
                    if (SLLiveFragment.this.isVoiceRoomType()) {
                        return 0;
                    }
                    return SLLiveFragment.this.addRemoteVideoRenderView(i);
                }

                public void onJoinFailure() {
                    if (SLLiveFragment.this.isVideoRoomType()) {
                        SLLiveFragment.this.disconnectVideoLink(true);
                    }
                }

                public void onUserQuit(int i) {
                    if (SLLiveFragment.this.isVoiceRoomType() == 0) {
                        SLLiveFragment.this.isVideoRoomType();
                    }
                }

                public void onUserDropped(int i) {
                    if (SLLiveFragment.this.isVoiceRoomType() == 0 && SLLiveFragment.this.isVideoRoomType() != 0) {
                        SLLiveFragment.this.disconnectVideoLink(true);
                    }
                }

                public void onRtcInitError() {
                    SLLiveFragment.this.disconnectVideoLink(true);
                }

                public void onJoinChannelFail(int i) {
                    SLLiveFragment.this.disconnectVideoLink(true);
                }
            });
            this.rtcController.startRtc(str, i, str3, str2, this.liveType);
            return;
        }
        PermissionDialog.newInstance(PermissionDialog.MIC_TIP).show(getChildFragmentManager());
    }

    private void stopRTC() {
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

    private VideoCanvas addRemoteVideoRenderView(int i) {
        View view = this.remoteRTCView;
        this.remoteRTCView = RtcEngine.CreateTextureView(this.mContext);
        ReSizeUtils.reAudienceSizeViewBig(this.remoteRTCView);
        FrameLayout frameLayout = this.rootView;
        if (frameLayout != null) {
            if (view != null) {
                frameLayout.removeView(view);
            }
            this.rootView.addView(this.remoteRTCView, 0);
        }
        return new VideoCanvas(this.remoteRTCView, 1, i);
    }

    private void showLikeSeatView(YYLinkApplyEntity yYLinkApplyEntity) {
        this.voiceRoomLikeCount.set(NumberUtils.string2int(yYLinkApplyEntity.surplusNum) - 1);
        if (this.yyLikeCountView == null) {
            this.yyLikeCountView = new YYLikeSeatView(this.mContext);
            this.yyLikeCountView.setListener(new OnProgressListener() {
                public void onStart(boolean z, String str) {
                    if (!z) {
                        SLLiveFragment.this.voiceRoomLikeCount.decrementAndGet();
                        if (SLLiveFragment.this.voiceRoomLikeCount.get() >= false) {
                            SLLiveFragment.this.yyLikeCountView.stopClick(true);
                            return;
                        }
                        SLLiveFragment.this.yyLikeCountView.setLikeCount(String.valueOf(SLLiveFragment.this.voiceRoomLikeCount.get()));
                        ((SLLivePresenter) SLLiveFragment.this.mPresenter).onSendVoiceRoomLikeAction(SLLiveFragment.this.liveId, String.valueOf(SLLiveFragment.this.liveCount), str);
                    }
                }

                public void onFinish() {
                    SLLiveFragment.this.yyLikeCountView.setVisibility(8);
                }
            });
            LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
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

    private boolean isBluetoothConnection() {
        LiveItemEntity liveItemEntity = this.liveItemEntity;
        return liveItemEntity != null && liveItemEntity.isBluetoothDeviceStatus() && isLiving();
    }

    private void onGiftResUpdateAndTips(boolean z) {
        if (z) {
            showToast(R.string.fq_gift_res_update);
        }
        if (!this.isGiftListUpdating) {
            this.isGiftListUpdating = true;
            ((SLLivePresenter) this.mPresenter).getGiftList();
        }
        handlerMainPost(new -$$Lambda$SLLiveFragment$pRAqqe7_31YI_-BB78ap_X0L5MU());
    }

    public /* synthetic */ void lambda$onGiftResUpdateAndTips$82$SLLiveFragment() {
        dismissDialogFragment(this.giftBottomDialog);
    }

    private void updateGiftThermometerScale(final GiftItemEntity giftItemEntity, ResultData resultData) {
        if (giftItemEntity.isShakeGiftFlag() && this.giftBottomDialog != null && isBluetoothConnection() && resultData.isUpdateThermometerScale() != null) {
            handlerMainPost(new Runnable() {
                public void run() {
                    SLLiveFragment.this.giftBottomDialog.updateGiftThermometerScale(giftItemEntity.markId, true);
                    SLLiveFragment.this.thermometerDisposable();
                    SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                    BaseGiftBackpackEntity baseGiftBackpackEntity = giftItemEntity;
                    sLLiveFragment.startThermometerTimeCount((long) (baseGiftBackpackEntity.duration + baseGiftBackpackEntity.active_time), baseGiftBackpackEntity.markId);
                }
            });
        }
    }

    private void startThermometerTimeCount(long j, final String str) {
        this.mThermometerDisposable = Flowable.intervalRange(0, j + 1, 0, 1, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).doOnComplete(new Action() {
            public void run() throws Exception {
                SLLiveFragment.this.giftBottomDialog.updateGiftThermometerScale(str, false);
            }
        }).subscribe();
    }

    private void thermometerDisposable() {
        Disposable disposable = this.mThermometerDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            this.mThermometerDisposable.dispose();
        }
    }

    private void showLiveEndView() {
        setAnchorCoverImg();
        showLiveLoadingView(4);
        setViewPagerScrollEnable(false);
        if (this.mLiveEndInfoView == null) {
            this.mLiveEndInfoView = (LiveEndInfoView) this.vsLiveEndInfoView.inflate();
        }
        showContentView(257, false);
        this.mLiveEndInfoView.initData(this.lastLiveEndEntity);
        this.mLiveEndInfoView.setLiveEndClickListener(new LiveEndClickListener() {
            public void onAttentionClick(View view) {
                SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                sLLiveFragment.attentionAnchorAction(view, sLLiveFragment.anchorId);
            }

            public void onGoHomeClick() {
                SLLiveFragment.this.onFinishActivity();
            }

            public void onNavBackClick() {
                SLLiveFragment.this.setViewPagerScrollEnable(true);
                SLLiveFragment.this.showContentView(256, true);
                if (!SLLiveFragment.this.isLiving() && SLLiveFragment.this.liveListItemEntity != null) {
                    SLLiveFragment.this.goToLive();
                }
            }
        });
    }

    private void showLivePayEnterView(String str, String str2, String str3, String str4, String str5, String str6) {
        if (this.livePayEnterView == null) {
            this.livePayEnterView = (LivePayEnterView) this.vsLivePayEnterView.inflate();
        }
        showContentView(259, false);
        this.livePayEnterView.initData(str, str2, str3, str4, str5, str6);
        this.livePayEnterView.setOnPayLiveEnterCallback(new SimplePayLiveCallback() {
            public void onPayExitClickListener() {
                SLLiveFragment.this.onFinishActivity();
            }

            public void onPayEnterClickListener(View view) {
                if (SLLiveFragment.this.isConsumptionPermissionUser() != null) {
                    SLLiveFragment.this.livePayEnterView.onRelease();
                    SLLiveFragment.this.sendLiveInitInfoRequest(true, true, true);
                    return;
                }
                AppUtils.onLoginListener(SLLiveFragment.this.mContext);
            }
        });
    }

    private void voiceRoomViewDataRelease() {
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

    private void wsManagerPlayLocalAnim(GiftItemEntity giftItemEntity) {
        handlerMainPost(new -$$Lambda$SLLiveFragment$XX1G49fUO_KMmXoSkz9UZyiulEw());
        WsManager wsManager = this.wsManager;
        if (wsManager != null) {
            wsManager.addLocalAnim(giftItemEntity);
        }
    }

    public /* synthetic */ void lambda$wsManagerPlayLocalAnim$83$SLLiveFragment() {
        cancelBigAnim();
    }

    private void setWsManagerPlayReceiveAnim(GiftItemEntity giftItemEntity) {
        WsManager wsManager = this.wsManager;
        if (wsManager != null) {
            wsManager.addReceiveBigAnim(giftItemEntity);
        }
    }

    private void updateEnableAnchorCardAction() {
        if (this.isEnableAnchorCard) {
            ChatEntity chatEntity = new ChatEntity();
            chatEntity.setTargetId(null);
            chatEntity.setMsgText(getString(R.string.fq_sj_go_unlock_msg_tips));
            chatEntity.setMsgType(24);
            this.mLiveChatMsgView.addChatMsg(chatEntity);
            if (LiveManagerUtils.getInstance().isUserConsumptionFlag(this.liveId, this.liveCount)) {
                ((SLLivePresenter) this.mPresenter).sendAnchorCardProgressRequest(this.anchorId, false, new ResultCallBack<SJAnchorCardInfoEntity>() {
                    public void onError(int i, String str) {
                    }

                    public void onSuccess(SJAnchorCardInfoEntity sJAnchorCardInfoEntity) {
                        if (SLLiveFragment.this.mLivePusherInfoView != null) {
                            SLLiveFragment.this.mLivePusherInfoView.initAnchorCard(sJAnchorCardInfoEntity);
                        }
                    }
                });
                return;
            }
            SJAnchorCardInfoEntity sJAnchorCardInfoEntity = new SJAnchorCardInfoEntity();
            sJAnchorCardInfoEntity.progress = 0;
            sJAnchorCardInfoEntity.state = "0";
            LivePusherInfoView livePusherInfoView = this.mLivePusherInfoView;
            if (livePusherInfoView != null) {
                livePusherInfoView.initAnchorCard(sJAnchorCardInfoEntity);
                return;
            }
            return;
        }
        LivePusherInfoView livePusherInfoView2 = this.mLivePusherInfoView;
        if (livePusherInfoView2 != null) {
            livePusherInfoView2.closeAnchorCardWindow();
        }
        dismissDialogFragment(this.sjAnchorCardLiveDialog);
    }
}
