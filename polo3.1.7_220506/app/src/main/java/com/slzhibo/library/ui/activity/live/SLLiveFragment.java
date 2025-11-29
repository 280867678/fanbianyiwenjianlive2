package com.slzhibo.library.ui.activity.live;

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
import android.support.p001v4.content.ContextCompat;
import android.support.p001v4.view.InputDeviceCompat;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.fastjson.parser.JSONLexer;
import com.blankj.utilcode.util.NetworkUtils;
import com.blankj.utilcode.util.PermissionUtils;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.R$style;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.ActivityListEntity;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.BackpackItemEntity;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.BaseGiftBackpackEntity;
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
import com.slzhibo.library.model.LYModelDataEntity;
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
import com.slzhibo.library.model.SocketMessageEvent;
import com.slzhibo.library.model.TaskBoxEntity;
import com.slzhibo.library.model.TrumpetStatusEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.model.UserPrivateMessageEntity;
import com.slzhibo.library.model.WSAddressEntity;
import com.slzhibo.library.model.WatermarkConfigEntity;
import com.slzhibo.library.model.YYLinkApplyEntity;
import com.slzhibo.library.model.YYNoticeEntity;
import com.slzhibo.library.model.YYRTCEntity;
import com.slzhibo.library.model.event.AttentionEvent;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.ListDataUpdateEvent;
import com.slzhibo.library.model.event.LiveTopAttentionEvent;
import com.slzhibo.library.model.event.LoginEvent;
import com.slzhibo.library.model.event.NobilityOpenEvent;
import com.slzhibo.library.model.event.UpdateBalanceEvent;
import com.slzhibo.library.model.p017db.ActivityDBEntity;
import com.slzhibo.library.model.p017db.GiftBoxEntity;
import com.slzhibo.library.model.p017db.LiveDataEntity;
import com.slzhibo.library.model.p017db.MsgDetailListEntity;
import com.slzhibo.library.model.p017db.MsgListEntity;
import com.slzhibo.library.model.p017db.MsgStatusEntity;
import com.slzhibo.library.model.p017db.WatchRecordEntity;
import com.slzhibo.library.ui.adapter.ChatMsgListAdapter;
import com.slzhibo.library.ui.view.custom.ComponentsView;
import com.slzhibo.library.ui.view.custom.GiftBoxView;
import com.slzhibo.library.ui.view.custom.HdLotteryWindowView;
import com.slzhibo.library.ui.view.custom.LYCommandView;
import com.slzhibo.library.ui.view.custom.LYControlWindowView;
import com.slzhibo.library.ui.view.custom.LiveAdBannerBottomView;
import com.slzhibo.library.ui.view.custom.LiveAnimationView;
import com.slzhibo.library.ui.view.custom.LiveChatMsgView;
import com.slzhibo.library.ui.view.custom.LiveEndInfoView;
import com.slzhibo.library.ui.view.custom.LiveLoadingView;
import com.slzhibo.library.ui.view.custom.LivePayEnterView;
import com.slzhibo.library.ui.view.custom.LivePusherInfoView;
import com.slzhibo.library.ui.view.custom.PKInfoView;
import com.slzhibo.library.ui.view.custom.TaskBoxView;
import com.slzhibo.library.ui.view.custom.YYLikeSeatView;
import com.slzhibo.library.ui.view.custom.YYLinkSeatListView;
import com.slzhibo.library.ui.view.dialog.CommonRuleTipsDialog;
import com.slzhibo.library.ui.view.dialog.ComponentsDialog;
import com.slzhibo.library.ui.view.dialog.GiftBackpackDialog;
import com.slzhibo.library.ui.view.dialog.GiftBagWebViewDialog;
import com.slzhibo.library.ui.view.dialog.GiftBoxPresenterDialog;
import com.slzhibo.library.ui.view.dialog.GiftWallDialog;
import com.slzhibo.library.ui.view.dialog.GuardListDialog;
import com.slzhibo.library.ui.view.dialog.GuardOpenContentDialog;
import com.slzhibo.library.ui.view.dialog.GuardOpenTipsDialog;
import com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog;
import com.slzhibo.library.ui.view.dialog.LYControlWindowDialog;
import com.slzhibo.library.ui.view.dialog.LYSendGiftTipsDialog;
import com.slzhibo.library.ui.view.dialog.LiveActionBottomDialog;
import com.slzhibo.library.ui.view.dialog.LiveEndEvaluationDialog;
import com.slzhibo.library.ui.view.dialog.LiveMoreDialog;
import com.slzhibo.library.ui.view.dialog.LoadingDialog;
import com.slzhibo.library.ui.view.dialog.LotteryDialog;
import com.slzhibo.library.ui.view.dialog.NobilityOpenTipsDialog;
import com.slzhibo.library.ui.view.dialog.PKRankDialog;
import com.slzhibo.library.ui.view.dialog.PayLiveTipsDialog;
import com.slzhibo.library.ui.view.dialog.PrivateMsgDialog;
import com.slzhibo.library.ui.view.dialog.QMInteractUserDialog;
import com.slzhibo.library.ui.view.dialog.QMTaskListUserDialog;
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
import com.slzhibo.library.ui.view.dialog.confirm.NetworkPromptDialog;
import com.slzhibo.library.ui.view.dialog.confirm.PermissionDialog;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.dialog.confirm.TransDialog;
import com.slzhibo.library.ui.view.gift.GiftFrameLayout;
import com.slzhibo.library.ui.view.widget.QMNoticeAnimView;
import com.slzhibo.library.ui.view.widget.QMNoticeWindow;
import com.slzhibo.library.ui.view.widget.badgeView.QBadgeView;
import com.slzhibo.library.ui.view.widget.bgabanner.TopBannerUtils;
import com.slzhibo.library.service.KickDialogService;
import com.slzhibo.library.service.TokenDialogService;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.CacheUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.immersionbar.ImmersionBar;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.picker.ImageSet;
import com.slzhibo.library.utils.rxlifecycle2.android.FragmentEvent;
import com.slzhibo.library.websocket.nvwebsocket.WsStatus;
import com.tencent.qcloud.core.util.IOUtils;
import io.agora.rtc.RtcEngine;
import io.agora.rtc.video.VideoCanvas;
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
import p067e.blankj.utilcode.util.ConvertUtils;
import p067e.blankj.utilcode.util.ImageUtils;
import p067e.blankj.utilcode.util.SPUtils;
import p067e.blankj.utilcode.util.ScreenUtils;
import p067e.slzhibo.library.download.GiftDownLoadManager;
import p067e.slzhibo.library.ui.activity.live.C4974w2;
import p067e.slzhibo.library.ui.activity.live.View$OnClickListenerC4885a0;
import p067e.slzhibo.library.ui.activity.live.View$OnClickListenerC4978x2;
import p067e.slzhibo.library.ui.activity.live.View$OnClickListenerC4982y2;
import p067e.slzhibo.library.ui.interfaces.OnLiveFloatingWindowCallback;
import p067e.slzhibo.library.ui.interfaces.OnLotteryBoomCallback;
import p067e.slzhibo.library.ui.interfaces.OnPkViewListener;
import p067e.slzhibo.library.ui.interfaces.OnQMInteractCallback;
import p067e.slzhibo.library.ui.interfaces.RTCCallBack;
import p067e.slzhibo.library.ui.interfaces.WebViewJSCallback;
import p067e.slzhibo.library.ui.interfaces.impl.SimpleAnimatorListener;
import p067e.slzhibo.library.ui.interfaces.impl.SimpleHdLotteryCallback;
import p067e.slzhibo.library.ui.interfaces.impl.SimpleLivePusherInfoCallback;
import p067e.slzhibo.library.ui.interfaces.impl.SimpleOnHJProductCallback;
import p067e.slzhibo.library.ui.interfaces.impl.SimpleOnLYDeviceCallback;
import p067e.slzhibo.library.ui.interfaces.impl.SimplePayLiveCallback;
import p067e.slzhibo.library.ui.interfaces.impl.SimpleQMInteractCallback;
import p067e.slzhibo.library.ui.interfaces.impl.SimpleSVGACallBack;
import p067e.slzhibo.library.ui.interfaces.impl.SimpleUserCardCallback;
import p067e.slzhibo.library.ui.interfaces.impl.SimpleYYLinkCallback;
import p067e.slzhibo.library.ui.presenter.SLLivePresenter;
import p067e.slzhibo.library.ui.view.dialog.C5694t3;
import p067e.slzhibo.library.ui.view.dialog.ComponentsWebViewDialog;
import p067e.slzhibo.library.ui.view.dialog.HdLotteryDrawingDialog;
import p067e.slzhibo.library.ui.view.dialog.InputTextMsgForAudienceDialog;
import p067e.slzhibo.library.ui.view.gift.GiftAnimModel;
import p067e.slzhibo.library.ui.view.iview.ISLLiveView;
import p067e.slzhibo.library.ui.view.task.TaskBoxUtils;
import p067e.slzhibo.library.utils.AnimUtils;
import p067e.slzhibo.library.utils.C5991i;
import p067e.slzhibo.library.utils.C6014k;
import p067e.slzhibo.library.utils.C6047s;
import p067e.slzhibo.library.utils.DBUtils;
import p067e.slzhibo.library.utils.HandlerUtils;
import p067e.slzhibo.library.utils.LogEventUtils;
import p067e.slzhibo.library.utils.MD5Utils;
import p067e.slzhibo.library.utils.ReSizeUtils;
import p067e.slzhibo.library.utils.RxTimerUtils;
import p067e.slzhibo.library.utils.RxViewUtils;
import p067e.slzhibo.library.utils.SwipeAnimationController;
import p067e.slzhibo.library.utils.SystemUtils;
import p067e.slzhibo.library.utils.TranslationUtils;
import p067e.slzhibo.library.utils.live.PlayManager;
import p067e.slzhibo.library.utils.live.RTCController;
import p067e.slzhibo.library.websocket.interfaces.BackgroundSocketCallBack;
import p067e.slzhibo.library.websocket.interfaces.OnWebSocketStatusListener;
import p067e.slzhibo.library.websocket.nvwebsocket.MessageHelper;
import p067e.slzhibo.library.websocket.nvwebsocket.WsManager;
import io1.reactivex.Flowable;
import io1.reactivex.Observable;
import io1.reactivex.ObservableSource;
import io1.reactivex.ObservableTransformer;
import io1.reactivex.Observer;
import io1.reactivex.functions.Action;
import io1.reactivex.functions.Consumer;
import io1.reactivex.functions.Function;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.p507y.Disposable;
import org1.greenrobot.p524a.EventBus;

/* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment */
/* loaded from: classes2.dex */
public class SLLiveFragment extends BaseFragment<SLLivePresenter> implements ISLLiveView, BackgroundSocketCallBack, InputTextMsgForAudienceDialog.AbstractC5577c, GiftFrameLayout.AbstractC2801f, GuardOpenContentDialog.AbstractC2480h, PrivateMsgDialog.AbstractC2620o {

    /* renamed from: A0 */
    public LYControlWindowDialog f4825A0;

    /* renamed from: A2 */
    public String f4827A2;

    /* renamed from: B */
    public View f4828B;

    /* renamed from: B0 */
    public CommonRuleTipsDialog f4829B0;

    /* renamed from: B2 */
    public SocketMessageEvent f4831B2;

    /* renamed from: C */
    public RelativeLayout f4832C;

    /* renamed from: C0 */
    public LYSendGiftTipsDialog f4833C0;

    /* renamed from: C2 */
    public LiveEndEntity f4835C2;

    /* renamed from: D */
    public TextView f4836D;

    /* renamed from: D2 */
    public AnchorEntity f4839D2;

    /* renamed from: E */
    public TextView f4840E;

    /* renamed from: E2 */
    public String f4843E2;

    /* renamed from: F */
    public TextView f4844F;

    /* renamed from: F2 */
    public String f4847F2;

    /* renamed from: G */
    public ImageView f4848G;

    /* renamed from: G2 */
    public LiveEntity f4851G2;

    /* renamed from: H */
    public YYLinkSeatListView f4852H;

    /* renamed from: H2 */
    public GuardItemEntity f4855H2;

    /* renamed from: I */
    public ImageView f4856I;

    /* renamed from: I2 */
    public UserEntity f4859I2;

    /* renamed from: J */
    public YYLikeSeatView f4860J;

    /* renamed from: J2 */
    public int f4863J2;

    /* renamed from: K */
    public ImageView f4864K;

    /* renamed from: K2 */
    public String f4867K2;

    /* renamed from: L */
    public QMNoticeAnimView f4868L;

    /* renamed from: L2 */
    public ComponentsEntity f4871L2;

    /* renamed from: M */
    public ViewStub f4872M;

    /* renamed from: O */
    public ViewStub f4880O;

    /* renamed from: O2 */
    public String f4883O2;

    /* renamed from: P0 */
    public boolean f4885P0;

    /* renamed from: P2 */
    public TextureView f4887P2;

    /* renamed from: Q */
    public LoadingDialog f4888Q;

    /* renamed from: Q2 */
    public RTCController f4891Q2;

    /* renamed from: R */
    public TransDialog f4892R;

    /* renamed from: R0 */
    public String f4893R0;

    /* renamed from: R2 */
    public boolean f4895R2;

    /* renamed from: S */
    public UserNormalAvatarDialog f4896S;

    /* renamed from: S0 */
    public boolean f4897S0;

    /* renamed from: T */
    public UserSuperAvatarDialog f4900T;

    /* renamed from: T0 */
    public String f4901T0;

    /* renamed from: U */
    public UserGuardAvatarDialog f4904U;

    /* renamed from: U0 */
    public String f4905U0;

    /* renamed from: U2 */
    public boolean f4907U2;

    /* renamed from: V */
    public UserNobilityAvatarDialog f4908V;

    /* renamed from: V0 */
    public String f4909V0;

    /* renamed from: V2 */
    public String f4911V2;

    /* renamed from: W */
    public UserNobilityAvatarDialog f4912W;

    /* renamed from: W0 */
    public String f4913W0;

    /* renamed from: W1 */
    public SocketMessageEvent.ResultData f4914W1;

    /* renamed from: X */
    public UserNormalAvatarDialog f4916X;

    /* renamed from: X0 */
    public boolean f4917X0;

    /* renamed from: X1 */
    public SocketMessageEvent.ResultData f4918X1;

    /* renamed from: Y */
    public TaskBottomDialog f4920Y;

    /* renamed from: Y0 */
    public volatile boolean f4921Y0;

    /* renamed from: Y1 */
    public WsManager f4922Y1;

    /* renamed from: Z */
    public GiftBackpackDialog f4924Z;

    /* renamed from: Z0 */
    public boolean f4925Z0;

    /* renamed from: Z1 */
    public Handler f4926Z1;

    /* renamed from: a0 */
    public InputTextMsgForAudienceDialog f4928a0;

    /* renamed from: a1 */
    public boolean f4929a1;

    /* renamed from: a2 */
    public Handler f4930a2;

    /* renamed from: b */
    public FrameLayout f4931b;

    /* renamed from: b0 */
    public LotteryDialog f4932b0;

    /* renamed from: b1 */
    public volatile boolean f4933b1;

    /* renamed from: b2 */
    public Disposable f4934b2;

    /* renamed from: c */
    public RelativeLayout f4935c;

    /* renamed from: c0 */
    public WeekStarRankingDialog f4936c0;

    /* renamed from: c2 */
    public Disposable f4938c2;

    /* renamed from: d */
    public ViewStub f4939d;

    /* renamed from: d0 */
    public GuardListDialog f4940d0;

    /* renamed from: d2 */
    public Disposable f4942d2;

    /* renamed from: e0 */
    public GuardOpenContentDialog f4944e0;

    /* renamed from: e1 */
    public volatile boolean f4945e1;

    /* renamed from: e2 */
    public Disposable f4946e2;

    /* renamed from: f */
    public LivePusherInfoView f4947f;

    /* renamed from: f0 */
    public GiftWallDialog f4948f0;

    /* renamed from: f2 */
    public boolean f4950f2;

    /* renamed from: g */
    public LiveLoadingView f4951g;

    /* renamed from: g0 */
    public UserAchieveDialog f4952g0;

    /* renamed from: g2 */
    public PlayManager f4954g2;

    /* renamed from: h */
    public LiveChatMsgView f4955h;

    /* renamed from: h0 */
    public ComponentsDialog f4956h0;

    /* renamed from: h2 */
    public AbstractC2063k2 f4958h2;

    /* renamed from: i */
    public ViewStub f4959i;

    /* renamed from: i0 */
    public PrivateMsgDialog f4960i0;

    /* renamed from: i2 */
    public boolean f4962i2;

    /* renamed from: j0 */
    public LiveMoreDialog f4964j0;

    /* renamed from: k */
    public RelativeLayout f4967k;

    /* renamed from: k0 */
    public WebViewDialog f4968k0;

    /* renamed from: k1 */
    public volatile boolean f4969k1;

    /* renamed from: l */
    public ImageView f4971l;

    /* renamed from: l0 */
    public ComponentsWebViewDialog f4972l0;

    /* renamed from: m */
    public SwipeAnimationController f4975m;

    /* renamed from: m0 */
    public PKRankDialog f4976m0;

    /* renamed from: m1 */
    public volatile boolean f4977m1;

    /* renamed from: n */
    public ImageView f4979n;

    /* renamed from: n0 */
    public HdLotteryDrawingDialog f4980n0;

    /* renamed from: n1 */
    public volatile boolean f4981n1;

    /* renamed from: n2 */
    public LiveItemEntity f4982n2;

    /* renamed from: o */
    public TextView f4983o;

    /* renamed from: o0 */
    public SureCancelDialog f4984o0;

    /* renamed from: o1 */
    public volatile boolean f4985o1;

    /* renamed from: o2 */
    public String f4986o2;

    /* renamed from: p */
    public View f4987p;

    /* renamed from: p0 */
    public LiveEndEvaluationDialog f4988p0;

    /* renamed from: p2 */
    public String f4990p2;

    /* renamed from: q */
    public ImageView f4991q;

    /* renamed from: q0 */
    public PayLiveTipsDialog f4992q0;

    /* renamed from: r */
    public LiveAnimationView f4995r;

    /* renamed from: r0 */
    public QMInteractUserDialog f4996r0;

    /* renamed from: r1 */
    public String f4997r1;

    /* renamed from: s */
    public GiftBoxView f4999s;

    /* renamed from: s0 */
    public QMTaskListUserDialog f5000s0;

    /* renamed from: t */
    public ComponentsView f5003t;

    /* renamed from: t0 */
    public SureCancelDialog f5004t0;

    /* renamed from: t2 */
    public String f5006t2;

    /* renamed from: u */
    public LiveAdBannerBottomView f5007u;

    /* renamed from: u0 */
    public YYLinkSendApplyDialog f5008u0;

    /* renamed from: u1 */
    public C2067l2 f5009u1;

    /* renamed from: v */
    public QBadgeView f5011v;

    /* renamed from: v0 */
    public YYLinkAnchorInviteDialog f5012v0;

    /* renamed from: v1 */
    public Bundle f5013v1;

    /* renamed from: w */
    public ComponentsView f5015w;

    /* renamed from: w0 */
    public YYLinkActionMenuDialog f5016w0;

    /* renamed from: x */
    public ViewStub f5019x;

    /* renamed from: x0 */
    public YYNoticeManageDialog f5020x0;

    /* renamed from: y0 */
    public SureCancelDialog f5024y0;

    /* renamed from: z */
    public ViewStub f5027z;

    /* renamed from: z0 */
    public HJProductRecommendDialog f5028z0;

    /* renamed from: e */
    public LiveEndInfoView f4943e = null;

    /* renamed from: j */
    public View f4963j = null;

    /* renamed from: y */
    public LivePayEnterView f5023y = null;

    /* renamed from: A */
    public PKInfoView f4824A = null;

    /* renamed from: N */
    public LYControlWindowView f4876N = null;

    /* renamed from: P */
    public LYCommandView f4884P = null;

    /* renamed from: D0 */
    public volatile boolean f4837D0 = false;

    /* renamed from: E0 */
    public volatile boolean f4841E0 = true;

    /* renamed from: F0 */
    public volatile boolean f4845F0 = true;

    /* renamed from: G0 */
    public volatile boolean f4849G0 = true;

    /* renamed from: H0 */
    public volatile boolean f4853H0 = true;

    /* renamed from: I0 */
    public int f4857I0 = 1;

    /* renamed from: J0 */
    public AtomicInteger f4861J0 = new AtomicInteger(0);

    /* renamed from: K0 */
    public volatile long f4865K0 = this.f4857I0 * 3;

    /* renamed from: L0 */
    public double f4869L0 = 0.0d;

    /* renamed from: M0 */
    public double f4873M0 = 0.0d;

    /* renamed from: N0 */
    public AtomicLong f4877N0 = new AtomicLong(0);

    /* renamed from: O0 */
    public String f4881O0 = "1";

    /* renamed from: Q0 */
    public boolean f4889Q0 = false;

    /* renamed from: c1 */
    public volatile boolean f4937c1 = true;

    /* renamed from: d1 */
    public volatile boolean f4941d1 = true;

    /* renamed from: f1 */
    public boolean f4949f1 = false;

    /* renamed from: g1 */
    public boolean f4953g1 = false;

    /* renamed from: h1 */
    public long f4957h1 = 6000;

    /* renamed from: i1 */
    public long f4961i1 = 5000;

    /* renamed from: j1 */
    public int f4965j1 = 7;

    /* renamed from: l1 */
    public volatile boolean f4973l1 = true;

    /* renamed from: p1 */
    public volatile boolean f4989p1 = false;

    /* renamed from: q1 */
    public volatile boolean f4993q1 = false;

    /* renamed from: s1 */
    public boolean f5001s1 = false;

    /* renamed from: t1 */
    public boolean f5005t1 = true;

    /* renamed from: w1 */
    public Map<String, GiftIndexEntity> f5017w1 = new HashMap(8);

    /* renamed from: x1 */
    public Map<String, GiftIndexEntity> f5021x1 = new HashMap(8);

    /* renamed from: y1 */
    public Map<String, Map<String, GiftIndexEntity>> f5025y1 = new HashMap(128);

    /* renamed from: z1 */
    public Map<String, Map<String, GiftIndexEntity>> f5029z1 = new HashMap(128);

    /* renamed from: A1 */
    public ConcurrentLinkedQueue<ChatEntity> f4826A1 = new ConcurrentLinkedQueue<>();

    /* renamed from: B1 */
    public ConcurrentLinkedQueue<SocketMessageEvent.ResultData> f4830B1 = new ConcurrentLinkedQueue<>();

    /* renamed from: C1 */
    public ConcurrentLinkedQueue<SocketMessageEvent.ResultData> f4834C1 = new ConcurrentLinkedQueue<>();

    /* renamed from: D1 */
    public List<String> f4838D1 = new ArrayList(3);

    /* renamed from: E1 */
    public volatile List<String> f4842E1 = new ArrayList();

    /* renamed from: F1 */
    public ConcurrentLinkedQueue<SocketMessageEvent.ResultData> f4846F1 = new ConcurrentLinkedQueue<>();

    /* renamed from: G1 */
    public ConcurrentLinkedQueue<SocketMessageEvent.ResultData> f4850G1 = new ConcurrentLinkedQueue<>();

    /* renamed from: H1 */
    public ConcurrentLinkedQueue<SocketMessageEvent.ResultData> f4854H1 = new ConcurrentLinkedQueue<>();

    /* renamed from: I1 */
    public ConcurrentLinkedQueue<SocketMessageEvent.ResultData> f4858I1 = new ConcurrentLinkedQueue<>();

    /* renamed from: J1 */
    public ConcurrentLinkedQueue<SocketMessageEvent.ResultData> f4862J1 = new ConcurrentLinkedQueue<>();

    /* renamed from: K1 */
    public ConcurrentLinkedQueue<SocketMessageEvent.ResultData> f4866K1 = new ConcurrentLinkedQueue<>();

    /* renamed from: L1 */
    public ConcurrentLinkedQueue<SocketMessageEvent.ResultData> f4870L1 = new ConcurrentLinkedQueue<>();

    /* renamed from: M1 */
    public AtomicBoolean f4874M1 = new AtomicBoolean(true);

    /* renamed from: N1 */
    public AtomicBoolean f4878N1 = new AtomicBoolean(true);

    /* renamed from: O1 */
    public AtomicBoolean f4882O1 = new AtomicBoolean(true);

    /* renamed from: P1 */
    public AtomicBoolean f4886P1 = new AtomicBoolean(true);

    /* renamed from: Q1 */
    public AtomicBoolean f4890Q1 = new AtomicBoolean(true);

    /* renamed from: R1 */
    public AtomicBoolean f4894R1 = new AtomicBoolean(true);

    /* renamed from: S1 */
    public AtomicBoolean f4898S1 = new AtomicBoolean(true);

    /* renamed from: T1 */
    public AtomicBoolean f4902T1 = new AtomicBoolean(true);

    /* renamed from: U1 */
    public AtomicBoolean f4906U1 = new AtomicBoolean(true);

    /* renamed from: V1 */
    public AtomicBoolean f4910V1 = new AtomicBoolean(true);

    /* renamed from: j2 */
    public AtomicInteger f4966j2 = new AtomicInteger(0);

    /* renamed from: k2 */
    public long f4970k2 = 0;

    /* renamed from: l2 */
    public long f4974l2 = 0;

    /* renamed from: m2 */
    public AtomicLong f4978m2 = new AtomicLong(0);

    /* renamed from: q2 */
    public String f4994q2 = "0";

    /* renamed from: r2 */
    public String f4998r2 = "0";

    /* renamed from: s2 */
    public String f5002s2 = "2";

    /* renamed from: u2 */
    public volatile boolean f5010u2 = false;

    /* renamed from: v2 */
    public volatile boolean f5014v2 = false;

    /* renamed from: w2 */
    public volatile boolean f5018w2 = false;

    /* renamed from: x2 */
    public volatile boolean f5022x2 = true;

    /* renamed from: y2 */
    public volatile boolean f5026y2 = false;

    /* renamed from: z2 */
    public String f5030z2 = "";

    /* renamed from: M2 */
    public AtomicInteger f4875M2 = new AtomicInteger(288);

    /* renamed from: N2 */
    public boolean f4879N2 = false;

    /* renamed from: S2 */
    public int f4899S2 = 1;

    /* renamed from: T2 */
    public AtomicInteger f4903T2 = new AtomicInteger(0);

    /* renamed from: W2 */
    public AtomicBoolean f4915W2 = new AtomicBoolean(false);

    /* renamed from: X2 */
    public String f4919X2 = null;

    /* renamed from: Y2 */
    public Handler.Callback f4923Y2 = new Handler.Callback() { // from class: e.t.a.h.a.b.v0
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            return SLLiveFragment.this.m18035a(message);
        }
    };

    /* renamed from: Z2 */
    public Object f4927Z2 = new Object();

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$a1 */
    /* loaded from: classes2.dex */
    public class RunnableC2019a1 implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ SocketMessageEvent.ResultData f5038b;

        public RunnableC2019a1(SocketMessageEvent.ResultData resultData) {
            this.f5038b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SLLiveFragment.this.f4982n2.isHdLotterySuccessToast(this.f5038b.markId) && SLLiveFragment.this.f4980n0 != null) {
                SLLiveFragment.this.f4980n0.m3373c(NumberUtils.string2int(this.f5038b.giftNum, 1));
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$b */
    /* loaded from: classes2.dex */
    public class C2021b implements LiveLoadingView.AbstractC2348a {
        public C2021b() {
        }

        @Override // com.slzhibo.library.p018ui.view.custom.LiveLoadingView.AbstractC2348a
        /* renamed from: a */
        public void mo16295a(int i) {
            if (i == 1) {
                SLLiveFragment.this.m17903c(0);
            } else if (i == 2) {
                SLLiveFragment.this.m17903c(1);
            } else if (i == 3) {
                SLLiveFragment.this.m17903c(2);
            }
        }

        @Override // com.slzhibo.library.p018ui.view.custom.LiveLoadingView.AbstractC2348a
        /* renamed from: b */
        public void mo16294b(int i) {
            if (i != 1) {
                if (i == 2) {
                    SLLiveFragment.this.m17903c(0);
                }
            } else if (C6047s.m1134b() == -1) {
                SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                sLLiveFragment.showToast(sLLiveFragment.getResources().getString(R$string.fq_text_no_network));
            } else {
                if (SLLiveFragment.this.m17700u0()) {
                    SLLiveFragment.this.m17754m1();
                }
                SLLiveFragment.this.f4893R0 = "";
                SLLiveFragment.this.m17857d1();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$b0 */
    /* loaded from: classes2.dex */
    public class C2022b0 implements ResultCallBack<Object> {

        /* renamed from: a */
        public final /* synthetic */ SocketMessageEvent.ResultData f5042a;

        public C2022b0(SocketMessageEvent.ResultData resultData) {
            this.f5042a = resultData;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            EventBus.m309d().m320a(new ListDataUpdateEvent(true));
            SLLiveFragment.this.f4851G2.pullStreamUrl = this.f5042a.pullStreamUrl;
            SLLiveFragment.this.m18121L1();
            SLLiveFragment.this.m18168E1();
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$b1 */
    /* loaded from: classes2.dex */
    public class C2023b1 extends SimpleAnimatorListener {
        public C2023b1() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            SLLiveFragment.this.f4874M1.set(true);
            if (SLLiveFragment.this.f4846F1 == null) {
                return;
            }
            if (SLLiveFragment.this.f4846F1.isEmpty()) {
                SLLiveFragment.this.f4947f.m16239e();
            } else {
                SLLiveFragment.this.m17824g(10004);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SLLiveFragment.this.f4874M1.set(true);
            if (SLLiveFragment.this.f4846F1 == null) {
                return;
            }
            if (SLLiveFragment.this.f4846F1.isEmpty()) {
                SLLiveFragment.this.f4947f.m16239e();
            } else {
                SLLiveFragment.this.m17824g(10004);
            }
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            SLLiveFragment.this.f4874M1.set(false);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$b2 */
    /* loaded from: classes2.dex */
    public class C2024b2 implements RTCCallBack {
        public C2024b2() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.RTCCallBack
        /* renamed from: a */
        public void mo4267a(String str) {
            ((SLLivePresenter) SLLiveFragment.this.mPresenter).m4097a(SLLiveFragment.this.f4986o2, SLLiveFragment.this.f4990p2, str);
        }

        @Override // p067e.p304t.p305a.p316h.p325d.RTCCallBack
        /* renamed from: b */
        public void mo4266b() {
            if (SLLiveFragment.this.m17700u0()) {
                SLLiveFragment.this.m17862d(true);
            }
        }

        @Override // p067e.p304t.p305a.p316h.p325d.RTCCallBack
        /* renamed from: c */
        public VideoCanvas mo4264c(int i) {
            if (SLLiveFragment.this.m17693v0()) {
                return null;
            }
            return SLLiveFragment.this.m18041a(i);
        }

        @Override // p067e.p304t.p305a.p316h.p325d.RTCCallBack
        /* renamed from: d */
        public void mo4263d(int i) {
            if (!SLLiveFragment.this.m17693v0() && SLLiveFragment.this.m17700u0()) {
                SLLiveFragment.this.m17862d(true);
            }
        }

        @Override // p067e.p304t.p305a.p316h.p325d.RTCCallBack
        /* renamed from: a */
        public void mo4269a() {
            SLLiveFragment.this.m17862d(true);
        }

        @Override // p067e.p304t.p305a.p316h.p325d.RTCCallBack
        /* renamed from: a */
        public void mo4268a(int i) {
            SLLiveFragment.this.m17862d(true);
        }

        @Override // p067e.p304t.p305a.p316h.p325d.RTCCallBack
        /* renamed from: b */
        public void mo4265b(int i) {
            if (!SLLiveFragment.this.m17693v0()) {
                SLLiveFragment.this.m17700u0();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$c */
    /* loaded from: classes2.dex */
    public class C2025c extends SimpleSVGACallBack {
        public C2025c() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleSVGACallBack, p067e.p304t.p305a.p316h.p328f.p352k.p357b0.SVGACallback
        /* renamed from: a */
        public void mo2833a() {
            super.mo2833a();
            SLLiveFragment.this.f4995r.setGiftAnimViewVisibility(4);
            SLLiveFragment.this.m18089Q1();
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$c0 */
    /* loaded from: classes2.dex */
    public class RunnableC2026c0 implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ SocketMessageEvent.ResultData f5047b;

        public RunnableC2026c0(SocketMessageEvent.ResultData resultData) {
            this.f5047b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            SLLiveFragment.this.f5007u.m16434a(false, this.f5047b);
            SLLiveFragment sLLiveFragment = SLLiveFragment.this;
            if (sLLiveFragment.m17971a((BaseRxDialogFragment) sLLiveFragment.f5000s0)) {
                SLLiveFragment.this.f5000s0.m15020v();
            } else if (!TextUtils.equals(this.f5047b.putUserId, UserInfoManager.getInstance().getUserId()) && SLLiveFragment.this.f5007u.getTaskListSize() > 1) {
                SLLiveFragment.this.f5007u.m16395r();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$c1 */
    /* loaded from: classes2.dex */
    public class C2027c1 implements ResultCallBack<UserEntity> {

        /* renamed from: a */
        public final /* synthetic */ int f5049a;

        /* renamed from: b */
        public final /* synthetic */ String f5050b;

        /* renamed from: c */
        public final /* synthetic */ boolean f5051c;

        /* renamed from: d */
        public final /* synthetic */ boolean f5052d;

        /* renamed from: e */
        public final /* synthetic */ String f5053e;

        public C2027c1(int i, String str, boolean z, boolean z2, String str2) {
            this.f5049a = i;
            this.f5050b = str;
            this.f5051c = z;
            this.f5052d = z2;
            this.f5053e = str2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
            if (android.text.TextUtils.equals(r9.f5050b, r9.f5054f.f4896S.m14837r()) != false) goto L_0x002b;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x002b, code lost:
            r2 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
            if (android.text.TextUtils.equals(r9.f5050b, r9.f5054f.f4904U.m14920q()) != false) goto L_0x002b;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0068, code lost:
            if (android.text.TextUtils.equals(r9.f5050b, r9.f5054f.f4908V.m14877r()) != false) goto L_0x002b;
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onSuccess(UserEntity userEntity) {
            int i = this.f5049a;
            boolean z = false;
            if (i == 1) {
                SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                if (sLLiveFragment.m17918b((BaseRxDialogFragment) sLLiveFragment.f4908V)) {
                }
            } else if (i == 2) {
                SLLiveFragment sLLiveFragment2 = SLLiveFragment.this;
                if (sLLiveFragment2.m17918b((BaseRxDialogFragment) sLLiveFragment2.f4904U)) {
                }
            } else if (i == 3) {
                SLLiveFragment sLLiveFragment3 = SLLiveFragment.this;
                if (sLLiveFragment3.m17918b((BaseRxDialogFragment) sLLiveFragment3.f4896S)) {
                }
            }
            if (z) {
                SLLiveFragment.this.m17945a(this.f5051c, userEntity.isBanPostBoolean(), this.f5052d, this.f5050b, this.f5053e);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$c2 */
    /* loaded from: classes2.dex */
    public class C2028c2 implements YYLikeSeatView.AbstractC2388a {
        public C2028c2() {
        }

        @Override // com.slzhibo.library.p018ui.view.custom.YYLikeSeatView.AbstractC2388a
        /* renamed from: a */
        public void mo16046a(boolean z, String str) {
            if (!z) {
                SLLiveFragment.this.f4903T2.decrementAndGet();
                if (SLLiveFragment.this.f4903T2.get() < 0) {
                    SLLiveFragment.this.f4860J.m16050a(true);
                    return;
                }
                SLLiveFragment.this.f4860J.setLikeCount(String.valueOf(SLLiveFragment.this.f4903T2.get()));
                ((SLLivePresenter) SLLiveFragment.this.mPresenter).m4075b(SLLiveFragment.this.f4986o2, String.valueOf(SLLiveFragment.this.f4990p2), str);
            }
        }

        @Override // com.slzhibo.library.p018ui.view.custom.YYLikeSeatView.AbstractC2388a
        public void onFinish() {
            SLLiveFragment.this.f4860J.setVisibility(8);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$d */
    /* loaded from: classes2.dex */
    public class C2029d extends SimpleSVGACallBack {
        public C2029d() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleSVGACallBack, p067e.p304t.p305a.p316h.p328f.p352k.p357b0.SVGACallback
        /* renamed from: a */
        public void mo2833a() {
            super.mo2833a();
            SLLiveFragment.this.f4995r.setGuardEnterAnimViewVisibility(4);
            SLLiveFragment.this.f4886P1.set(true);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$d0 */
    /* loaded from: classes2.dex */
    public class RunnableC2030d0 implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ SocketMessageEvent.ResultData f5057b;

        public RunnableC2030d0(SocketMessageEvent.ResultData resultData) {
            this.f5057b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            SLLiveFragment sLLiveFragment = SLLiveFragment.this;
            SocketMessageEvent.ResultData resultData = this.f5057b;
            sLLiveFragment.m17962a(resultData.rtcAppId, resultData.rtcToken, NumberUtils.string2int(resultData.rtcUid), this.f5057b.rtcRoomId);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$d1 */
    /* loaded from: classes2.dex */
    public class C2031d1 implements ResultCallBack<UserEntity> {

        /* renamed from: a */
        public final /* synthetic */ int f5059a;

        /* renamed from: b */
        public final /* synthetic */ String f5060b;

        /* renamed from: c */
        public final /* synthetic */ boolean f5061c;

        /* renamed from: d */
        public final /* synthetic */ String f5062d;

        public C2031d1(int i, String str, boolean z, String str2) {
            this.f5059a = i;
            this.f5060b = str;
            this.f5061c = z;
            this.f5062d = str2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
            if (android.text.TextUtils.equals(r4.f5060b, r4.f5063e.f4896S.m14837r()) != false) goto L_0x002b;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x002b, code lost:
            r2 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
            if (android.text.TextUtils.equals(r4.f5060b, r4.f5063e.f4904U.m14920q()) != false) goto L_0x002b;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0068, code lost:
            if (android.text.TextUtils.equals(r4.f5060b, r4.f5063e.f4908V.m14877r()) != false) goto L_0x002b;
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onSuccess(UserEntity userEntity) {
            int i = this.f5059a;
            boolean z = false;
            if (i == 1) {
                SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                if (sLLiveFragment.m17918b((BaseRxDialogFragment) sLLiveFragment.f4908V)) {
                }
            } else if (i == 2) {
                SLLiveFragment sLLiveFragment2 = SLLiveFragment.this;
                if (sLLiveFragment2.m17918b((BaseRxDialogFragment) sLLiveFragment2.f4904U)) {
                }
            } else if (i == 3) {
                SLLiveFragment sLLiveFragment3 = SLLiveFragment.this;
                if (sLLiveFragment3.m17918b((BaseRxDialogFragment) sLLiveFragment3.f4896S)) {
                }
            }
            if (z) {
                SLLiveFragment.this.m17947a(this.f5061c, userEntity.isBanPostBoolean(), this.f5060b, this.f5062d);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$d2 */
    /* loaded from: classes2.dex */
    public class RunnableC2032d2 implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ GiftItemEntity f5064b;

        public RunnableC2032d2(GiftItemEntity giftItemEntity) {
            this.f5064b = giftItemEntity;
        }

        @Override // java.lang.Runnable
        public void run() {
            SLLiveFragment.this.f4924Z.m15795a(this.f5064b.markId, true);
            SLLiveFragment.this.m18155G1();
            SLLiveFragment sLLiveFragment = SLLiveFragment.this;
            GiftItemEntity giftItemEntity = this.f5064b;
            sLLiveFragment.m18037a(giftItemEntity.duration + giftItemEntity.active_time, giftItemEntity.markId);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$e */
    /* loaded from: classes2.dex */
    public class C2033e implements LiveAnimationView.AbstractC2341i {
        public C2033e() {
        }

        @Override // com.slzhibo.library.p018ui.view.custom.LiveAnimationView.AbstractC2341i
        /* renamed from: a */
        public void mo16337a(GiftAnimModel dVar) {
            SLLiveFragment.this.m18015a(AppUtils.formatUserEntity(dVar));
        }

        @Override // com.slzhibo.library.p018ui.view.custom.LiveAnimationView.AbstractC2341i
        /* renamed from: b */
        public void mo16336b(GiftAnimModel dVar) {
            if (!TextUtils.equals(dVar.m3256n(), SLLiveFragment.this.f4859I2.getUserId())) {
                return;
            }
            if (dVar.f18922x) {
                ((GiftIndexEntity) SLLiveFragment.this.f5021x1.get(dVar.m3280d())).countDownStartTime = System.currentTimeMillis();
                return;
            }
            ((GiftIndexEntity) SLLiveFragment.this.f5017w1.get(dVar.m3280d())).countDownStartTime = System.currentTimeMillis();
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$e0 */
    /* loaded from: classes2.dex */
    public class RunnableC2034e0 implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ SocketMessageEvent.ResultData f5067b;

        public RunnableC2034e0(SocketMessageEvent.ResultData resultData) {
            this.f5067b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SLLiveFragment.this.m17700u0()) {
                SLLiveFragment.this.m17966a(SLLiveFragment.this.mContext.getString(R$string.fq_yy_chat_msg_video_audience_apply_tips, this.f5067b.userName));
                SLLiveFragment.this.f5007u.m16448a(SLLiveFragment.this.m18172E(this.f5067b), SLLiveFragment.this.getString(R$string.fq_yy_linking));
                if (AppUtils.isCurrentLoginUser(this.f5067b.userId) && SLLiveFragment.this.f5008u0 != null) {
                    if (SLLiveFragment.this.f5008u0.isAdded()) {
                        SLLiveFragment.this.f5008u0.m14740L();
                    } else {
                        SLLiveFragment.this.f5008u0.m14747A();
                    }
                }
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$e1 */
    /* loaded from: classes2.dex */
    public class C2035e1 implements Observer<Long> {
        public C2035e1() {
        }

        /* renamed from: a */
        public void onNext(Long l) {
            SLLiveFragment.this.f4865K0 = l.longValue();
            if (SLLiveFragment.this.f4865K0 == 0) {
                SLLiveFragment.this.f4861J0.getAndSet(2);
            }
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            SLLiveFragment.this.f4938c2 = bVar;
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$e2 */
    /* loaded from: classes2.dex */
    public class C2036e2 implements Action {

        /* renamed from: a */
        public final /* synthetic */ String f5070a;

        public C2036e2(String str) {
            this.f5070a = str;
        }

        @Override // p481f.p482a.p483a0.Action
        public void run() throws Exception {
            SLLiveFragment.this.f4924Z.m15795a(this.f5070a, false);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$f */
    /* loaded from: classes2.dex */
    public class C2037f extends SimpleSVGACallBack {
        public C2037f() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleSVGACallBack, p067e.p304t.p305a.p316h.p328f.p352k.p357b0.SVGACallback
        /* renamed from: a */
        public void mo2833a() {
            super.mo2833a();
            SLLiveFragment.this.f4890Q1.set(true);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$f0 */
    /* loaded from: classes2.dex */
    public class RunnableC2038f0 implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ SocketMessageEvent.ResultData f5073b;

        public RunnableC2038f0(SocketMessageEvent.ResultData resultData) {
            this.f5073b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            SLLiveFragment.this.m17966a(SLLiveFragment.this.mContext.getString(R$string.fq_yy_chat_msg_disconnect_tips, this.f5073b.userName));
            if (AppUtils.isCurrentLoginUser(this.f5073b.userId) && this.f5073b.isToastMsg()) {
                SLLiveFragment.this.showToast(this.f5073b.text);
            }
            if (SLLiveFragment.this.f5008u0 != null) {
                SLLiveFragment.this.f5008u0.m14710r();
            }
            if (!SLLiveFragment.this.m17700u0()) {
                SLLiveFragment.this.f4852H.m16006c(this.f5073b.userId);
                if (AppUtils.isCurrentLoginUser(this.f5073b.userId)) {
                    if (TextUtils.equals("1", this.f5073b.type)) {
                        SLLiveFragment.this.m18182C1();
                    }
                    SLLiveFragment.this.m17757m((String) null);
                    SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                    sLLiveFragment.dismissDialogFragment(sLLiveFragment.f5008u0);
                }
            } else if (AppUtils.isCurrentLoginUser(this.f5073b.userId)) {
                SLLiveFragment.this.m17862d(false);
            } else {
                SLLiveFragment.this.f5007u.m16422c();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$f1 */
    /* loaded from: classes2.dex */
    public class C2039f1 implements LiveMoreDialog.AbstractC2538a {

        /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$f1$a */
        /* loaded from: classes2.dex */
        public class C2040a implements ResultCallBack<QMInteractTaskEntity> {
            public C2040a() {
            }

            /* renamed from: a */
            public void onSuccess(QMInteractTaskEntity qMInteractTaskEntity) {
                SLLiveFragment.this.m18021a(qMInteractTaskEntity);
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                SLLiveFragment.this.m17711s1();
            }
        }

        public C2039f1() {
        }

        @Override // com.slzhibo.library.p018ui.view.dialog.LiveMoreDialog.AbstractC2538a
        /* renamed from: a */
        public void mo15472a(int i, MenuEntity menuEntity) {
            SLLiveFragment sLLiveFragment = SLLiveFragment.this;
            sLLiveFragment.dismissDialogFragment(sLLiveFragment.f4964j0);
            switch (menuEntity.getMenuType()) {
                case 273:
                    if (SLLiveFragment.this.isConsumptionPermissionUserToLogin()) {
                        SLLiveFragment.this.m18141I1();
                        return;
                    }
                    return;
                case 274:
                    SLLiveFragment.this.m17717r1();
                    return;
                case 275:
                    if (SLLiveFragment.this.isConsumptionPermissionUserToLogin()) {
                        if (SLLiveFragment.this.m17742o0()) {
                            SLLiveFragment.this.showToast(R$string.fq_qm_live_end_start_task_tips);
                            return;
                        } else if (SLLiveFragment.this.f5007u.m16408h()) {
                            SLLiveFragment.this.m18021a((QMInteractTaskEntity) null);
                            return;
                        } else {
                            ((SLLivePresenter) SLLiveFragment.this.mPresenter).m4062d(SLLiveFragment.this.f4986o2, new C2040a());
                            return;
                        }
                    } else {
                        return;
                    }
                case 276:
                    SLLiveFragment.this.m17765l(false);
                    return;
                case 277:
                    SLLiveFragment.this.m18025a((HJProductEntity) null);
                    return;
                case 278:
                    SLLiveFragment.this.m17810h(0);
                    return;
                default:
                    return;
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$f2 */
    /* loaded from: classes2.dex */
    public class C2041f2 extends SimpleAnimatorListener {
        public C2041f2() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            SLLiveFragment.this.f4898S1.set(true);
            if (SLLiveFragment.this.f4858I1 == null) {
                return;
            }
            if (SLLiveFragment.this.f4858I1.isEmpty()) {
                SLLiveFragment.this.f4947f.m16236f();
            } else {
                SLLiveFragment.this.m17824g((int) ConstantUtils.SYS_LUCK_HIT);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SLLiveFragment.this.f4898S1.set(true);
            if (SLLiveFragment.this.f4858I1 == null) {
                return;
            }
            if (SLLiveFragment.this.f4858I1.isEmpty()) {
                SLLiveFragment.this.f4947f.m16236f();
            } else {
                SLLiveFragment.this.m17824g((int) ConstantUtils.SYS_LUCK_HIT);
            }
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            SLLiveFragment.this.f4898S1.set(false);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$g */
    /* loaded from: classes2.dex */
    public class C2042g implements ChatMsgListAdapter.AbstractC2245a {
        public C2042g() {
        }

        @Override // com.slzhibo.library.p018ui.adapter.ChatMsgListAdapter.AbstractC2245a
        /* renamed from: a */
        public void mo17049a(ChatEntity chatEntity) {
            if (AppUtils.isShowUserAvatarDialog(chatEntity)) {
                SLLiveFragment.this.m18015a(AppUtils.formatUserEntity(chatEntity));
                return;
            }
            switch (chatEntity.getMsgType()) {
                case 16:
                    SLLiveFragment.this.m17951a(true, CacheUtils.getLocalCacheComponentsByGameId(chatEntity.getPropId()));
                    return;
                case 17:
                    SLLiveFragment.this.m18148H1();
                    return;
                case 18:
                    if (!AppUtils.isAttentionAnchor(SLLiveFragment.this.f4843E2)) {
                        SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                        sLLiveFragment.m17949a(true, sLLiveFragment.f4843E2);
                        return;
                    }
                    return;
                case 19:
                    SLLiveFragment.this.m17747n1();
                    return;
                case 20:
                    SLLiveFragment.this.m18134J1();
                    return;
                case 21:
                    SLLiveFragment.this.m18161F1();
                    return;
                case 22:
                    SLLiveFragment.this.m18025a((HJProductEntity) null);
                    return;
                case 23:
                    if (TextUtils.equals(chatEntity.getTargetId(), String.valueOf(1)) || TextUtils.equals(chatEntity.getTargetId(), String.valueOf(2))) {
                        SLLiveFragment.this.m17810h(0);
                        return;
                    } else {
                        SLLiveFragment.this.m17774k(true);
                        return;
                    }
                default:
                    return;
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$g0 */
    /* loaded from: classes2.dex */
    public class C2043g0 implements PlayManager.AbstractC6028d {

        /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$g0$a */
        /* loaded from: classes2.dex */
        public class C2044a extends SimpleRxObserver<Bitmap> {
            public C2044a() {
            }

            /* renamed from: a */
            public void accept(Bitmap bitmap) {
                ImageUtils.m10340a(bitmap, AppUtils.getScreenshotPath(), Bitmap.CompressFormat.PNG, true);
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
            public void onComplete() {
                super.onComplete();
                if (SLLiveFragment.this.f4888Q != null && SLLiveFragment.this.f4888Q.isShowing()) {
                    SLLiveFragment.this.f4888Q.dismiss();
                }
                Intent intent = new Intent(SLLiveFragment.this.mContext, ReportLiveActivity.class);
                intent.putExtra(ConstantUtils.RESULT_ITEM, SLLiveFragment.this.f4839D2);
                SLLiveFragment.this.startActivity(intent);
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
            public void onError(Throwable th) {
                super.onError(th);
                if (SLLiveFragment.this.f4888Q != null && SLLiveFragment.this.f4888Q.isShowing()) {
                    SLLiveFragment.this.f4888Q.dismiss();
                }
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
            public void onSubscribe(Disposable bVar) {
                super.onSubscribe(bVar);
                ((SLLivePresenter) SLLiveFragment.this.mPresenter).m4080b(bVar);
                if (SLLiveFragment.this.f4888Q != null) {
                    SLLiveFragment.this.f4888Q.show();
                }
            }
        }

        public C2043g0() {
        }

        @Override // p067e.p304t.p305a.p432i.p437k0.PlayManager.AbstractC6028d
        /* renamed from: a */
        public void mo1274a() {
            SLLiveFragment.this.m17799i(4);
        }

        @Override // p067e.p304t.p305a.p432i.p437k0.PlayManager.AbstractC6028d
        /* renamed from: b */
        public void mo1272b() {
            if (SLLiveFragment.this.m17700u0()) {
                SLLiveFragment.this.m17754m1();
            }
            SLLiveFragment.this.m17677x1();
        }

        @Override // p067e.p304t.p305a.p432i.p437k0.PlayManager.AbstractC6028d
        /* renamed from: c */
        public void mo1271c() {
            SLLiveFragment.this.m18139J();
        }

        @Override // p067e.p304t.p305a.p432i.p437k0.PlayManager.AbstractC6028d
        /* renamed from: d */
        public void mo1270d() {
            SLLiveFragment.this.m18168E1();
        }

        @Override // p067e.p304t.p305a.p432i.p437k0.PlayManager.AbstractC6028d
        /* renamed from: e */
        public void mo1269e() {
            SLLiveFragment.this.m17799i(4);
            AnimUtils.m1593a(SLLiveFragment.this.f4971l);
        }

        @Override // p067e.p304t.p305a.p432i.p437k0.PlayManager.AbstractC6028d
        /* renamed from: a */
        public void mo1273a(final Bitmap bitmap) {
            Observable.m503a(AppUtils.getViewBitmap(SLLiveFragment.this.mActivity, SLLiveFragment.this.f4935c)).m522a(new Function() { // from class: e.t.a.h.a.b.s
                @Override // p481f.p482a.p483a0.Function
                public final Object apply(Object obj) {
                    return SLLiveFragment.C2043g0.m17658a(bitmap, (Bitmap) obj);
                }
            }).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) SLLiveFragment.this.bindUntilEvent(FragmentEvent.DESTROY)).mo118a((Observer) new C2044a());
        }

        /* renamed from: a */
        public static /* synthetic */ ObservableSource m17658a(Bitmap bitmap, Bitmap bitmap2) throws Exception {
            if (bitmap == null) {
                return Observable.m503a(bitmap2);
            }
            ImageUtils.m10340a(bitmap2, AppUtils.getScreenshotPath(), Bitmap.CompressFormat.PNG, true);
            return Observable.m503a(AppUtils.toConformBitmap(bitmap, ImageUtils.m10337a(AppUtils.getScreenshotPath())));
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$g1 */
    /* loaded from: classes2.dex */
    public class C2045g1 implements LotteryDialog.AbstractC2573p0 {
        public C2045g1() {
        }

        @Override // com.slzhibo.library.p018ui.view.dialog.LotteryDialog.AbstractC2573p0
        /* renamed from: a */
        public void mo15315a(AnchorEntity anchorEntity) {
            SLLiveFragment.this.m17794i(anchorEntity.liveId);
        }

        @Override // com.slzhibo.library.p018ui.view.dialog.LotteryDialog.AbstractC2573p0
        /* renamed from: a */
        public void mo15314a(UserEntity userEntity) {
            SLLiveFragment.this.m18015a(userEntity);
        }

        @Override // com.slzhibo.library.p018ui.view.dialog.LotteryDialog.AbstractC2573p0
        /* renamed from: a */
        public void mo15316a() {
            if (SLLiveFragment.this.f4924Z != null) {
                SLLiveFragment.this.m17839f(0);
                SLLiveFragment.this.f5001s1 = true;
                SLLiveFragment.this.f4924Z.m15780d(false);
                SLLiveFragment.this.f4924Z.show(SLLiveFragment.this.getChildFragmentManager());
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$g2 */
    /* loaded from: classes2.dex */
    public class C2046g2 implements LiveEndInfoView.AbstractC2347a {
        public C2046g2() {
        }

        @Override // com.slzhibo.library.p018ui.view.custom.LiveEndInfoView.AbstractC2347a
        /* renamed from: a */
        public void mo16308a(View view) {
            SLLiveFragment sLLiveFragment = SLLiveFragment.this;
            sLLiveFragment.m18033a(view, sLLiveFragment.f4843E2);
        }

        @Override // com.slzhibo.library.p018ui.view.custom.LiveEndInfoView.AbstractC2347a
        /* renamed from: b */
        public void mo16307b() {
            SLLiveFragment.this.m18085R0();
        }

        @Override // com.slzhibo.library.p018ui.view.custom.LiveEndInfoView.AbstractC2347a
        /* renamed from: a */
        public void mo16309a() {
            SLLiveFragment.this.m17793i(true);
            SLLiveFragment.this.m17937b(256, true);
            if (!SLLiveFragment.this.m17735p0() && SLLiveFragment.this.f4851G2 != null) {
                SLLiveFragment.this.m17882c0();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$h */
    /* loaded from: classes2.dex */
    public class C2047h implements GiftBoxView.AbstractC2297d {
        public C2047h() {
        }

        @Override // com.slzhibo.library.p018ui.view.custom.GiftBoxView.AbstractC2297d
        /* renamed from: a */
        public void mo16525a(GiftBoxEntity giftBoxEntity) {
            if (SLLiveFragment.this.f4922Y1 != null && SLLiveFragment.this.f4922Y1.m1027e() == WsStatus.CONNECT_SUCCESS) {
                SLLiveFragment.this.f4922Y1.m1023f(MessageHelper.m1074a(giftBoxEntity.giftBoxUniqueCode));
            }
        }

        @Override // com.slzhibo.library.p018ui.view.custom.GiftBoxView.AbstractC2297d
        /* renamed from: b */
        public void mo16524b(GiftBoxEntity giftBoxEntity) {
            GiftBoxPresenterDialog.m15728a(giftBoxEntity.presenterAvatar, giftBoxEntity.presenterName).show(SLLiveFragment.this.getChildFragmentManager());
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$h0 */
    /* loaded from: classes2.dex */
    public class RunnableC2048h0 implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ SocketMessageEvent.ResultData f5084b;

        public RunnableC2048h0(SocketMessageEvent.ResultData resultData) {
            this.f5084b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            SLLiveFragment.this.m17805h(this.f5084b.anchorAvatar);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$h1 */
    /* loaded from: classes2.dex */
    public class C2049h1 implements ComponentsDialog.AbstractC2439b {
        public C2049h1() {
        }

        @Override // com.slzhibo.library.p018ui.view.dialog.ComponentsDialog.AbstractC2439b
        /* renamed from: a */
        public void mo15841a(int i, ComponentsEntity componentsEntity) {
            if (componentsEntity != null) {
                SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                sLLiveFragment.dismissDialogFragment(sLLiveFragment.f4956h0);
                if (componentsEntity.isCacheLotteryComponents()) {
                    SLLiveFragment.this.m17747n1();
                } else {
                    SLLiveFragment.this.m17951a(true, componentsEntity);
                }
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$h2 */
    /* loaded from: classes2.dex */
    public class C2050h2 extends SimplePayLiveCallback {
        public C2050h2() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimplePayLiveCallback, p067e.p304t.p305a.p316h.p325d.OnPayLiveCallback
        /* renamed from: a */
        public void mo4245a(View view) {
            if (SLLiveFragment.this.isConsumptionPermissionUser()) {
                SLLiveFragment.this.f5023y.m16279d();
                SLLiveFragment.this.m17946a(true, true, true);
                return;
            }
            AppUtils.onLoginListener(SLLiveFragment.this.mContext);
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimplePayLiveCallback, p067e.p304t.p305a.p316h.p325d.OnPayLiveCallback
        /* renamed from: b */
        public void mo4243b() {
            SLLiveFragment.this.m18085R0();
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$i0 */
    /* loaded from: classes2.dex */
    public class RunnableC2052i0 implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ SocketMessageEvent.ResultData f5089b;

        public RunnableC2052i0(SocketMessageEvent.ResultData resultData) {
            this.f5089b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AppUtils.isCurrentLoginUser(this.f5089b.userId)) {
                if (this.f5089b.isToastMsg()) {
                    SLLiveFragment.this.showToast(this.f5089b.text);
                }
                if (SLLiveFragment.this.m17700u0()) {
                    SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                    sLLiveFragment.dismissDialogFragment(sLLiveFragment.f5008u0);
                }
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$i1 */
    /* loaded from: classes2.dex */
    public class C2053i1 extends SimpleUserCardCallback {
        public C2053i1() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleUserCardCallback, p067e.p304t.p305a.p316h.p325d.OnUserCardCallback
        /* renamed from: a */
        public void mo4233a(AnchorEntity anchorEntity) {
            super.mo4233a(anchorEntity);
            SLLiveFragment.this.m18015a(AppUtils.formatUserEntity(anchorEntity));
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$i2 */
    /* loaded from: classes2.dex */
    public class C2054i2 extends SimpleAnimatorListener {
        public C2054i2() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            SLLiveFragment.this.f4906U1.set(true);
            if (SLLiveFragment.this.f4862J1 == null) {
                return;
            }
            if (SLLiveFragment.this.f4862J1.isEmpty()) {
                SLLiveFragment.this.f4947f.m16242d();
            } else {
                SLLiveFragment.this.m17824g((int) ConstantUtils.GAME_NOTICE);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SLLiveFragment.this.f4906U1.set(true);
            if (SLLiveFragment.this.f4862J1 == null) {
                return;
            }
            if (SLLiveFragment.this.f4862J1.isEmpty()) {
                SLLiveFragment.this.f4947f.m16242d();
            } else {
                SLLiveFragment.this.m17824g((int) ConstantUtils.GAME_NOTICE);
            }
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            SLLiveFragment.this.f4906U1.set(false);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$j */
    /* loaded from: classes2.dex */
    public class RunnableC2055j implements Runnable {
        public RunnableC2055j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SLLiveFragment.this.m17905b1();
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$j0 */
    /* loaded from: classes2.dex */
    public class RunnableC2056j0 implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ SocketMessageEvent.ResultData f5094b;

        public RunnableC2056j0(SocketMessageEvent.ResultData resultData) {
            this.f5094b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AppUtils.isCurrentLoginUser(this.f5094b.userId)) {
                SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                if (sLLiveFragment.m17971a((BaseRxDialogFragment) sLLiveFragment.f5008u0)) {
                    SLLiveFragment sLLiveFragment2 = SLLiveFragment.this;
                    sLLiveFragment2.dismissDialogFragment(sLLiveFragment2.f5008u0);
                }
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$j1 */
    /* loaded from: classes2.dex */
    public class C2057j1 extends SimpleAnimatorListener {
        public C2057j1() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            SLLiveFragment.this.f4902T1.set(true);
            if (SLLiveFragment.this.f4850G1 == null) {
                return;
            }
            if (SLLiveFragment.this.f4850G1.isEmpty()) {
                SLLiveFragment.this.f4947f.m16245c();
            } else {
                SLLiveFragment.this.m17824g((int) ConstantUtils.ANCHOR_INFO_NOTICE);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SLLiveFragment.this.f4902T1.set(true);
            if (SLLiveFragment.this.f4850G1 == null) {
                return;
            }
            if (SLLiveFragment.this.f4850G1.isEmpty()) {
                SLLiveFragment.this.f4947f.m16245c();
            } else {
                SLLiveFragment.this.m17824g((int) ConstantUtils.ANCHOR_INFO_NOTICE);
            }
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            SLLiveFragment.this.f4902T1.set(false);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$j2 */
    /* loaded from: classes2.dex */
    public class HandlerC2058j2 extends Handler {
        public HandlerC2058j2(SLLiveFragment sLLiveFragment, Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$k */
    /* loaded from: classes2.dex */
    public class C2059k implements OnLiveFloatingWindowCallback {
        public C2059k() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.OnLiveFloatingWindowCallback
        /* renamed from: a */
        public void mo4286a(BannerEntity bannerEntity) {
            SLLiveFragment.this.m17933b(bannerEntity);
        }

        @Override // p067e.p304t.p305a.p316h.p325d.OnLiveFloatingWindowCallback
        /* renamed from: a */
        public void mo4258a(YYLinkApplyEntity yYLinkApplyEntity) {
            if (yYLinkApplyEntity != null && AppUtils.isCurrentLoginUser(yYLinkApplyEntity.userId)) {
                SLLiveFragment.this.m17765l(false);
            }
        }

        @Override // p067e.p304t.p305a.p316h.p325d.OnLiveFloatingWindowCallback
        /* renamed from: a */
        public void mo4257a(boolean z, HJProductEntity hJProductEntity) {
            if (hJProductEntity != null) {
                hJProductEntity.setHotFlag(z);
            }
            SLLiveFragment.this.m18025a(hJProductEntity);
        }

        @Override // p067e.p304t.p305a.p316h.p325d.OnLiveFloatingWindowCallback
        /* renamed from: a */
        public void mo4259a() {
            SLLiveFragment.this.m17774k(true);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$k0 */
    /* loaded from: classes2.dex */
    public class RunnableC2060k0 implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ SocketMessageEvent.ResultData f5098b;

        public RunnableC2060k0(SocketMessageEvent.ResultData resultData) {
            this.f5098b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            int string2int = NumberUtils.string2int(this.f5098b.quantity, 8);
            SLLiveFragment.this.f4852H.m16044a(string2int);
            SLLiveFragment sLLiveFragment = SLLiveFragment.this;
            if (sLLiveFragment.m17971a((BaseRxDialogFragment) sLLiveFragment.f5008u0)) {
                SLLiveFragment.this.f5008u0.m14728b(string2int);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$k1 */
    /* loaded from: classes2.dex */
    public class C2061k1 extends SimpleQMInteractCallback {

        /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$k1$a */
        /* loaded from: classes2.dex */
        public class C2062a implements ResultCallBack<MyAccountEntity> {

            /* renamed from: a */
            public final /* synthetic */ String f5101a;

            /* renamed from: b */
            public final /* synthetic */ String f5102b;

            /* renamed from: c */
            public final /* synthetic */ String f5103c;

            /* renamed from: d */
            public final /* synthetic */ String f5104d;

            public C2062a(String str, String str2, String str3, String str4) {
                this.f5101a = str;
                this.f5102b = str2;
                this.f5103c = str3;
                this.f5104d = str4;
            }

            /* renamed from: a */
            public void onSuccess(MyAccountEntity myAccountEntity) {
                SLLiveFragment.this.m17959a(this.f5101a, this.f5102b, this.f5103c, this.f5104d);
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                SLLiveFragment.this.showToast(R$string.fq_userover_loading_fail);
            }
        }

        public C2061k1() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleQMInteractCallback, p067e.p304t.p305a.p316h.p325d.OnQMInteractCallback
        /* renamed from: a */
        public void mo4238a(String str, String str2, String str3, String str4) {
            if (SLLiveFragment.this.isConsumptionPermissionUserToLogin()) {
                if (SLLiveFragment.this.f4937c1) {
                    SLLiveFragment.this.f4937c1 = false;
                    ((SLLivePresenter) SLLiveFragment.this.mPresenter).m4091a(true, (ResultCallBack<MyAccountEntity>) new C2062a(str, str2, str3, str4));
                    return;
                }
                SLLiveFragment.this.m17959a(str, str2, str3, str4);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$k2 */
    /* loaded from: classes2.dex */
    public interface AbstractC2063k2 {
        /* renamed from: b */
        void mo17655b(boolean z);

        /* renamed from: u */
        void mo17654u();
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$l */
    /* loaded from: classes2.dex */
    public class C2064l implements TopBannerUtils.AbstractC2878d {
        public C2064l() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.bgabanner.TopBannerUtils.AbstractC2878d
        /* renamed from: a */
        public void mo14168a(View view) {
            if (view instanceof HdLotteryWindowView) {
                if (SLLiveFragment.this.f4980n0 != null) {
                    SLLiveFragment.this.f4980n0.m3341t();
                }
                SLLiveFragment.this.f5007u.m16406i();
            }
        }

        @Override // com.slzhibo.library.p018ui.view.widget.bgabanner.TopBannerUtils.AbstractC2878d
        public void onClick(View view) {
            if (view instanceof HdLotteryWindowView) {
                SLLiveFragment.this.m17790i1();
            }
            if (view instanceof QMNoticeWindow) {
                SLLiveFragment.this.f5007u.m16414e();
                SLLiveFragment.this.m18021a((QMInteractTaskEntity) null);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$l0 */
    /* loaded from: classes2.dex */
    public class RunnableC2065l0 implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ SocketMessageEvent.ResultData f5107b;

        public RunnableC2065l0(SocketMessageEvent.ResultData resultData) {
            this.f5107b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            SLLiveFragment.this.f4852H.m16043a(NumberUtils.string2int(this.f5107b.seat), this.f5107b.seatStatus);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$l1 */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2066l1 implements View.OnClickListener {
        public View$OnClickListenerC2066l1(SLLiveFragment sLLiveFragment) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$m */
    /* loaded from: classes2.dex */
    public class C2068m extends SimpleYYLinkCallback {
        public C2068m() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleYYLinkCallback, p067e.p304t.p305a.p316h.p325d.YYLinkCallback
        /* renamed from: b */
        public void mo4223b(int i, YYLinkApplyEntity yYLinkApplyEntity) {
            super.mo4223b(i, yYLinkApplyEntity);
            if (i != 4) {
                SLLiveFragment.this.m17894c(yYLinkApplyEntity);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$m0 */
    /* loaded from: classes2.dex */
    public class RunnableC2069m0 implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ SocketMessageEvent.ResultData f5119b;

        public RunnableC2069m0(SocketMessageEvent.ResultData resultData) {
            this.f5119b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            YYLinkSeatListView yYLinkSeatListView = SLLiveFragment.this.f4852H;
            SocketMessageEvent.ResultData resultData = this.f5119b;
            yYLinkSeatListView.m16027a(resultData.userId, resultData.quantity);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$m1 */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2070m1 implements View.OnClickListener {

        /* renamed from: b */
        public final /* synthetic */ String f5121b;

        /* renamed from: c */
        public final /* synthetic */ String f5122c;

        /* renamed from: d */
        public final /* synthetic */ String f5123d;

        /* renamed from: e */
        public final /* synthetic */ String f5124e;

        /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$m1$a */
        /* loaded from: classes2.dex */
        public class C2071a implements ResultCallBack<Object> {
            public C2071a() {
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                if (TextUtils.equals(String.valueOf(i), ConstantUtils.GIFT_NEED_UPDATE)) {
                    SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                    if (sLLiveFragment.m17971a((BaseRxDialogFragment) sLLiveFragment.f4996r0)) {
                        SLLiveFragment.this.f4996r0.m15092c(true);
                    }
                }
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                if (sLLiveFragment.m17971a((BaseRxDialogFragment) sLLiveFragment.f4996r0)) {
                    SLLiveFragment.this.f4996r0.m15070x();
                }
                SLLiveFragment.this.showToast(R$string.fq_qm_interact_task_publish_success);
                SLLiveFragment sLLiveFragment2 = SLLiveFragment.this;
                sLLiveFragment2.dismissDialogFragment(sLLiveFragment2.f4996r0);
            }
        }

        public View$OnClickListenerC2070m1(String str, String str2, String str3, String str4) {
            this.f5121b = str;
            this.f5122c = str2;
            this.f5123d = str3;
            this.f5124e = str4;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((SLLivePresenter) SLLiveFragment.this.mPresenter).m4074b(SLLiveFragment.this.f4986o2, this.f5121b, this.f5122c, this.f5123d, this.f5124e, new C2071a());
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$n */
    /* loaded from: classes2.dex */
    public class C2072n implements ResultCallBack<YYNoticeEntity> {
        public C2072n() {
        }

        /* renamed from: a */
        public void onSuccess(YYNoticeEntity yYNoticeEntity) {
            SLLiveFragment.this.f4947f.setLinkNoticeContent(true, yYNoticeEntity == null ? null : yYNoticeEntity.content);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$n0 */
    /* loaded from: classes2.dex */
    public class RunnableC2073n0 implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ SocketMessageEvent.ResultData f5128b;

        public RunnableC2073n0(SocketMessageEvent.ResultData resultData) {
            this.f5128b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SLLiveFragment.this.m17700u0()) {
                List<String> list = this.f5128b.userIdList;
                if (list == null || list.isEmpty()) {
                    SLLiveFragment.this.f5007u.m16393t();
                } else {
                    SLLiveFragment.this.f5007u.m16394s();
                }
            }
            if (SLLiveFragment.this.m17693v0()) {
                SLLiveFragment.this.f4852H.setUserSpeakBySocket(this.f5128b.userIdList);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$o */
    /* loaded from: classes2.dex */
    public class C2077o implements ResultCallBack<YYLinkApplyEntity> {
        public C2077o() {
        }

        /* renamed from: a */
        public void onSuccess(YYLinkApplyEntity yYLinkApplyEntity) {
            if (yYLinkApplyEntity != null && !TextUtils.isEmpty(yYLinkApplyEntity.userId)) {
                yYLinkApplyEntity.status = "1";
                SLLiveFragment.this.f5007u.m16448a(yYLinkApplyEntity, SLLiveFragment.this.getString(R$string.fq_yy_linking));
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$o0 */
    /* loaded from: classes2.dex */
    public class RunnableC2078o0 implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ SocketMessageEvent.ResultData f5135b;

        public RunnableC2078o0(SocketMessageEvent.ResultData resultData) {
            this.f5135b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SLLiveFragment.this.m17693v0()) {
                SLLiveFragment.this.m17966a(SLLiveFragment.this.mContext.getString(R$string.fq_yy_chat_msg_voice_audience_apply_tips, this.f5135b.userName));
            }
            SLLiveFragment.this.f4852H.m16001d(SLLiveFragment.this.m18179D(this.f5135b));
            if (AppUtils.isCurrentLoginUser(this.f5135b.userId)) {
                SLLiveFragment.this.m17757m("0");
                if (SLLiveFragment.this.f5008u0 == null) {
                    return;
                }
                if (SLLiveFragment.this.f5008u0.isAdded()) {
                    SLLiveFragment.this.f5008u0.m14740L();
                } else {
                    SLLiveFragment.this.f5008u0.m14747A();
                }
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$o1 */
    /* loaded from: classes2.dex */
    public class C2079o1 extends SimpleYYLinkCallback {
        public C2079o1() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleYYLinkCallback, p067e.p304t.p305a.p316h.p325d.YYLinkCallback
        /* renamed from: a */
        public void mo4227a() {
            super.mo4227a();
            if (SLLiveFragment.this.m17693v0()) {
                SLLiveFragment.this.m17757m((String) null);
                SLLiveFragment.this.m18182C1();
            }
            if (SLLiveFragment.this.m17700u0()) {
                SLLiveFragment.this.m17862d(false);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$p */
    /* loaded from: classes2.dex */
    public class C2080p implements ResultCallBack<Object> {
        public C2080p() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            if (!AppUtils.isAttentionAnchor(SLLiveFragment.this.f4843E2)) {
                ChatEntity chatEntity = new ChatEntity();
                chatEntity.setUid(UserInfoManager.getInstance().getUserId());
                chatEntity.setMsgText(SLLiveFragment.this.getString(R$string.fq_msg_attention_tips));
                chatEntity.setMsgType(18);
                SLLiveFragment.this.f4955h.m16332a(chatEntity);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$p0 */
    /* loaded from: classes2.dex */
    public class RunnableC2081p0 implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ SocketMessageEvent.ResultData f5139b;

        public RunnableC2081p0(SocketMessageEvent.ResultData resultData) {
            this.f5139b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            SLLiveFragment.this.m17966a(SLLiveFragment.this.m17693v0() ? SLLiveFragment.this.mContext.getString(R$string.fq_yy_apply_up, this.f5139b.userName) : SLLiveFragment.this.mContext.getString(R$string.fq_yy_apply_video_up, this.f5139b.userName));
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$p1 */
    /* loaded from: classes2.dex */
    public class C2082p1 extends SimpleYYLinkCallback {
        public C2082p1() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleYYLinkCallback, p067e.p304t.p305a.p316h.p325d.YYLinkCallback
        /* renamed from: a */
        public void mo4224a(boolean z, boolean z2, YYRTCEntity yYRTCEntity) {
            if (z2 && yYRTCEntity != null) {
                SLLiveFragment.this.m17962a(yYRTCEntity.rtcAppId, yYRTCEntity.rtcToken, NumberUtils.string2int(yYRTCEntity.rtcUid), yYRTCEntity.rtcRoomId);
                SLLiveFragment.this.m17765l(true);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$q */
    /* loaded from: classes2.dex */
    public class C2083q implements ResultCallBack<Object> {
        public C2083q() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ChatEntity chatEntity = new ChatEntity();
            chatEntity.setMsgText(SLLiveFragment.this.getString(AppUtils.isNobilityUser() ? R$string.fq_msg_renew_nobility_tips : R$string.fq_msg_open_nobility_tips));
            chatEntity.setMsgType(17);
            SLLiveFragment.this.f4955h.m16332a(chatEntity);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$q0 */
    /* loaded from: classes2.dex */
    public class RunnableC2084q0 implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ SocketMessageEvent.ResultData f5143b;

        public RunnableC2084q0(SocketMessageEvent.ResultData resultData) {
            this.f5143b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            SLLiveFragment.this.f4911V2 = this.f5143b.gameId;
            SLLiveFragment.this.m17704t1();
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$q1 */
    /* loaded from: classes2.dex */
    public class C2085q1 extends SimpleYYLinkCallback {
        public C2085q1() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleYYLinkCallback, p067e.p304t.p305a.p316h.p325d.YYLinkCallback
        /* renamed from: a */
        public void mo4226a(int i, YYLinkApplyEntity yYLinkApplyEntity) {
            if (yYLinkApplyEntity != null) {
                if (i == 4) {
                    SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                    sLLiveFragment.dismissDialogFragment(sLLiveFragment.f5016w0);
                    SLLiveFragment sLLiveFragment2 = SLLiveFragment.this;
                    sLLiveFragment2.m18015a(sLLiveFragment2.m18012a(yYLinkApplyEntity));
                } else if (i == 1) {
                    if (NumberUtils.string2int(yYLinkApplyEntity.surplusNum) > 0) {
                        SLLiveFragment.this.m17927b(yYLinkApplyEntity);
                        SLLiveFragment sLLiveFragment3 = SLLiveFragment.this;
                        sLLiveFragment3.dismissDialogFragment(sLLiveFragment3.f5016w0);
                        return;
                    }
                    SLLiveFragment.this.showToast(R$string.fq_yy_like_count_over);
                } else if (i == 3) {
                    SLLiveFragment sLLiveFragment4 = SLLiveFragment.this;
                    sLLiveFragment4.dismissDialogFragment(sLLiveFragment4.f5016w0);
                }
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$r */
    /* loaded from: classes2.dex */
    public class C2086r implements ResultCallBack<HJProductEntity> {
        public C2086r() {
        }

        /* renamed from: a */
        public void onSuccess(HJProductEntity hJProductEntity) {
            if (hJProductEntity != null) {
                SLLiveFragment.this.f4982n2.shelfId = hJProductEntity.shelfId;
                hJProductEntity.productId = hJProductEntity.f4637id;
                hJProductEntity.productName = hJProductEntity.name;
                SLLiveFragment.this.f5007u.m16436a(false, hJProductEntity);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$r0 */
    /* loaded from: classes2.dex */
    public class RunnableC2087r0 implements Runnable {
        public RunnableC2087r0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SLLiveFragment.this.f5007u.m16431a(false, false);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$r1 */
    /* loaded from: classes2.dex */
    public class C2088r1 extends SimpleOnHJProductCallback {
        public C2088r1() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleOnHJProductCallback, p067e.p304t.p305a.p316h.p325d.OnHJProductCallback
        /* renamed from: a */
        public void mo4251a(MyAccountEntity myAccountEntity) {
            super.mo4251a(myAccountEntity);
            SLLiveFragment.this.mo3014a(myAccountEntity);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$s */
    /* loaded from: classes2.dex */
    public class C2089s implements ResultCallBack<Object> {
        public C2089s() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ChatEntity chatEntity = new ChatEntity();
            chatEntity.setMsgText(SLLiveFragment.this.f4839D2.nickname);
            chatEntity.setTargetId(String.valueOf(1));
            chatEntity.setMsgType(23);
            SLLiveFragment.this.f4955h.m16332a(chatEntity);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$s0 */
    /* loaded from: classes2.dex */
    public class RunnableC2090s0 implements Runnable {
        public RunnableC2090s0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SLLiveFragment.this.f5007u.m16431a(false, true);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$t */
    /* loaded from: classes2.dex */
    public class C2092t implements ResultCallBack<List<YYLinkApplyEntity>> {
        public C2092t() {
        }

        /* renamed from: a */
        public void onSuccess(List<YYLinkApplyEntity> list) {
            SLLiveFragment.this.f4852H.setVisibility(0);
            SLLiveFragment.this.f4852H.m16022a(list);
            SLLiveFragment.this.f4947f.m16273a(ConvertUtils.m10356a(240.0f));
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            SLLiveFragment.this.f4852H.setVisibility(4);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$t0 */
    /* loaded from: classes2.dex */
    public class RunnableC2093t0 implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ SocketMessageEvent.ResultData f5153b;

        public RunnableC2093t0(SocketMessageEvent.ResultData resultData) {
            this.f5153b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            HJProductEntity hJProductEntity = new HJProductEntity();
            SocketMessageEvent.ResultData resultData = this.f5153b;
            hJProductEntity.productId = resultData.productId;
            hJProductEntity.productName = resultData.productName;
            hJProductEntity.image = resultData.image;
            hJProductEntity.setHotFlag(true);
            SLLiveFragment sLLiveFragment = SLLiveFragment.this;
            if (sLLiveFragment.m17971a((BaseRxDialogFragment) sLLiveFragment.f5028z0)) {
                SLLiveFragment.this.f5028z0.m15598a(this.f5153b.productId, true);
            }
            SLLiveFragment.this.f5007u.m16451a(hJProductEntity);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$t1 */
    /* loaded from: classes2.dex */
    public class C2094t1 extends SimpleOnLYDeviceCallback {
        public C2094t1() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleOnLYDeviceCallback, p067e.p304t.p305a.p316h.p325d.OnLYDeviceCallback
        /* renamed from: a */
        public void mo4249a(int i, LYModelDataEntity.Data data) {
            super.mo4249a(i, data);
            if (i != -2) {
                SLLiveFragment.this.m17952a(true, i, data);
            } else if (SLLiveFragment.this.isConsumptionPermissionUserToLogin()) {
                SLLiveFragment.this.m17810h(-2);
            }
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleOnLYDeviceCallback, p067e.p304t.p305a.p316h.p325d.OnLYDeviceCallback
        /* renamed from: b */
        public void mo4248b() {
            super.mo4248b();
            SLLiveFragment.this.m17810h(0);
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleOnLYDeviceCallback, p067e.p304t.p305a.p316h.p325d.OnLYDeviceCallback
        /* renamed from: c */
        public void mo4247c() {
            super.mo4247c();
            SLLiveFragment.this.f5007u.m16418c(true);
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleOnLYDeviceCallback, p067e.p304t.p305a.p316h.p325d.OnLYDeviceCallback
        public void onClose() {
            if (SLLiveFragment.this.f4825A0 != null) {
                SLLiveFragment.this.f4825A0.m15534w();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$u */
    /* loaded from: classes2.dex */
    public class C2095u implements WebViewJSCallback {
        public C2095u() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.WebViewJSCallback
        /* renamed from: a */
        public void mo4262a() {
            ((SLLivePresenter) SLLiveFragment.this.mPresenter).m4031o();
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$u0 */
    /* loaded from: classes2.dex */
    public class RunnableC2096u0 implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ SocketMessageEvent.ResultData f5157b;

        public RunnableC2096u0(SocketMessageEvent.ResultData resultData) {
            this.f5157b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            SLLiveFragment sLLiveFragment = SLLiveFragment.this;
            if (sLLiveFragment.m17971a((BaseRxDialogFragment) sLLiveFragment.f5028z0)) {
                SLLiveFragment.this.f5028z0.m15598a(this.f5157b.productId, false);
            }
            SLLiveFragment.this.f5007u.m16451a((HJProductEntity) null);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$u1 */
    /* loaded from: classes2.dex */
    public class C2097u1 extends SimpleAnimatorListener {
        public C2097u1() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            SLLiveFragment.this.f4882O1.set(true);
            if (SLLiveFragment.this.f4854H1 == null) {
                return;
            }
            if (SLLiveFragment.this.f4854H1.isEmpty()) {
                SLLiveFragment.this.f4947f.m16233g();
            } else {
                SLLiveFragment.this.m17824g(10005);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SLLiveFragment.this.f4882O1.set(true);
            if (SLLiveFragment.this.f4854H1 == null) {
                return;
            }
            if (SLLiveFragment.this.f4854H1.isEmpty()) {
                SLLiveFragment.this.f4947f.m16233g();
            } else {
                SLLiveFragment.this.m17824g(10005);
            }
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            SLLiveFragment.this.f4882O1.set(false);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$v0 */
    /* loaded from: classes2.dex */
    public class RunnableC2100v0 implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ SocketMessageEvent.ResultData f5164b;

        public RunnableC2100v0(SocketMessageEvent.ResultData resultData) {
            this.f5164b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            ChatEntity chatEntity = new ChatEntity();
            chatEntity.setMsgText(this.f5164b.productName);
            chatEntity.setMsgType(22);
            chatEntity.setMsgSendName(this.f5164b.userName);
            SLLiveFragment.this.f4955h.m16332a(chatEntity);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$v1 */
    /* loaded from: classes2.dex */
    public class C2101v1 implements ResultCallBack<Object> {
        public C2101v1() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            SLLiveFragment.this.f5007u.m16418c(false);
            if (SLLiveFragment.this.f4876N != null) {
                SLLiveFragment.this.f4876N.m16475e();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$w */
    /* loaded from: classes2.dex */
    public class C2102w implements GiftBackpackDialog.AbstractC2451h {

        /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$w$b */
        /* loaded from: classes2.dex */
        public class C2104b implements BaseRxDialogFragment.AbstractC2793a {
            public C2104b() {
            }

            @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment.AbstractC2793a
            /* renamed from: a */
            public void mo4312a(BaseRxDialogFragment baseRxDialogFragment) {
                SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                sLLiveFragment.showDialogFragment(sLLiveFragment.f4924Z);
            }
        }

        public C2102w() {
        }

        @Override // com.slzhibo.library.p018ui.view.dialog.GiftBackpackDialog.AbstractC2451h
        /* renamed from: a */
        public void mo15754a(boolean z, boolean z2, BaseGiftBackpackEntity baseGiftBackpackEntity) {
            if (z2) {
                if (baseGiftBackpackEntity instanceof GiftDownloadItemEntity) {
                    SLLiveFragment.this.m18029a((GiftDownloadItemEntity) baseGiftBackpackEntity);
                }
            } else if (baseGiftBackpackEntity instanceof BackpackItemEntity) {
                BackpackItemEntity backpackItemEntity = (BackpackItemEntity) baseGiftBackpackEntity;
                if (backpackItemEntity.isNobilityTrumpetBoolean()) {
                    SLLiveFragment.this.f5001s1 = false;
                    SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                    sLLiveFragment.dismissDialogFragment(sLLiveFragment.f4924Z);
                    SLLiveFragment.this.m17783j(true);
                } else if (!backpackItemEntity.isPropFragmentBoolean()) {
                    SLLiveFragment.this.m18031a(backpackItemEntity, z);
                } else if (NumberUtils.string2int(backpackItemEntity.count) < 50) {
                    ComposeDialog.m14694a(null, false, null).show(SLLiveFragment.this.getChildFragmentManager());
                } else {
                    ((SLLivePresenter) SLLiveFragment.this.mPresenter).m4059e(SLLiveFragment.this.f4986o2);
                }
            }
        }

        @Override // com.slzhibo.library.p018ui.view.dialog.GiftBackpackDialog.AbstractC2451h
        /* renamed from: b */
        public void mo15752b(View view) {
            AppUtils.onScoreListener(SLLiveFragment.this.mContext);
        }

        @Override // com.slzhibo.library.p018ui.view.dialog.GiftBackpackDialog.AbstractC2451h
        /* renamed from: c */
        public void mo15751c() {
            SLLiveFragment sLLiveFragment = SLLiveFragment.this;
            sLLiveFragment.f4829B0 = CommonRuleTipsDialog.m15851a(ConstantUtils.APP_PARAM_SHAKE_GIFT_RULE, sLLiveFragment.getString(R$string.fq_ly_play_desc), true, SLLiveFragment.this.getString(R$string.fq_yx_i_know), 0.57d);
            SLLiveFragment.this.f4829B0.show(SLLiveFragment.this.getChildFragmentManager());
            SLLiveFragment.this.f4829B0.setOnDismissListener(new C2104b());
        }

        @Override // com.slzhibo.library.p018ui.view.dialog.GiftBackpackDialog.AbstractC2451h
        /* renamed from: d */
        public void mo15750d() {
            SLLiveFragment.this.m18148H1();
        }

        @Override // com.slzhibo.library.p018ui.view.dialog.GiftBackpackDialog.AbstractC2451h
        /* renamed from: b */
        public void mo15753b() {
            SLLiveFragment.this.f5005t1 = true;
            SLLiveFragment sLLiveFragment = SLLiveFragment.this;
            sLLiveFragment.f4936c0 = WeekStarRankingDialog.m14796a(sLLiveFragment.f4839D2, new C2103a());
            SLLiveFragment.this.f4936c0.show(SLLiveFragment.this.getChildFragmentManager());
            if (SLLiveFragment.this.f4936c0 != null) {
                SLLiveFragment.this.f4936c0.setOnDismissListener(new BaseRxDialogFragment.AbstractC2793a() { // from class: e.t.a.h.a.b.n
                    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment.AbstractC2793a
                    /* renamed from: a */
                    public final void mo4312a(BaseRxDialogFragment baseRxDialogFragment) {
                        SLLiveFragment.C2102w.this.m17646a(baseRxDialogFragment);
                    }
                });
            }
        }

        /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$w$a */
        /* loaded from: classes2.dex */
        public class C2103a extends SimpleUserCardCallback {
            public C2103a() {
            }

            @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleUserCardCallback, p067e.p304t.p305a.p316h.p325d.OnUserCardCallback
            /* renamed from: a */
            public void mo4233a(AnchorEntity anchorEntity) {
                super.mo4233a(anchorEntity);
                SLLiveFragment.this.f5005t1 = false;
                SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                sLLiveFragment.dismissDialogFragment(sLLiveFragment.f4936c0);
                SLLiveFragment.this.m17794i(anchorEntity.liveId);
            }

            @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleUserCardCallback, p067e.p304t.p305a.p316h.p325d.OnUserCardCallback
            /* renamed from: a */
            public void mo4232a(UserEntity userEntity) {
                super.mo4232a(userEntity);
                if (!TextUtils.isEmpty(userEntity.getUserId())) {
                    SLLiveFragment.this.m18015a(userEntity);
                }
            }
        }

        @Override // com.slzhibo.library.p018ui.view.dialog.GiftBackpackDialog.AbstractC2451h
        /* renamed from: a */
        public void mo15756a(View view) {
            AppUtils.onRechargeListener(SLLiveFragment.this.mContext);
            LogEventUtils.m1158d(SLLiveFragment.this.getString(R$string.fq_gift_recharge_entrance));
        }

        /* renamed from: a */
        public /* synthetic */ void m17646a(BaseRxDialogFragment baseRxDialogFragment) {
            if (SLLiveFragment.this.f5005t1 && SLLiveFragment.this.f4924Z != null && !SLLiveFragment.this.f4924Z.isAdded()) {
                SLLiveFragment.this.f4924Z.show(SLLiveFragment.this.getChildFragmentManager());
            }
        }

        @Override // com.slzhibo.library.p018ui.view.dialog.GiftBackpackDialog.AbstractC2451h
        /* renamed from: a */
        public void mo15755a(GiftDownloadItemEntity giftDownloadItemEntity) {
            if (!giftDownloadItemEntity.isShakeGiftFlag()) {
                return;
            }
            if (SLLiveFragment.this.m17764l0()) {
                SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                sLLiveFragment.dismissDialogFragment(sLLiveFragment.f4924Z);
                SLLiveFragment.this.m17774k(true);
                return;
            }
            SLLiveFragment.this.showToast(R$string.fq_ly_not_support_bluetooth_tips);
        }

        @Override // com.slzhibo.library.p018ui.view.dialog.GiftBackpackDialog.AbstractC2451h
        /* renamed from: a */
        public void mo15757a() {
            ((SLLivePresenter) SLLiveFragment.this.mPresenter).m4046i(SLLiveFragment.this.f4843E2);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$w0 */
    /* loaded from: classes2.dex */
    public class RunnableC2105w0 implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ SocketMessageEvent.ResultData f5170b;

        public RunnableC2105w0(SocketMessageEvent.ResultData resultData) {
            this.f5170b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f5170b.isBluetoothConnection()) {
                ChatEntity chatEntity = new ChatEntity();
                chatEntity.setMsgText(SLLiveFragment.this.getString(R$string.fq_ly_bluetooth_connection_msg_tips_2));
                chatEntity.setTargetId(String.valueOf(2));
                chatEntity.setMsgType(23);
                SLLiveFragment.this.f4955h.m16332a(chatEntity);
                return;
            }
            if (SLLiveFragment.this.f4876N != null) {
                SLLiveFragment.this.f4876N.m16479c();
            }
            SLLiveFragment sLLiveFragment = SLLiveFragment.this;
            sLLiveFragment.dismissDialogFragment(sLLiveFragment.f4825A0);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$w1 */
    /* loaded from: classes2.dex */
    public class C2106w1 implements ResultCallBack<Object> {
        public C2106w1() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            if (TextUtils.equals(String.valueOf(i), ConstantUtils.GIFT_NEED_UPDATE)) {
                SLLiveFragment.this.m17804h(false);
                if (SLLiveFragment.this.f4876N != null) {
                    SLLiveFragment.this.f4876N.setVisibility(4);
                }
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            SLLiveFragment.this.m17774k(true);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$x0 */
    /* loaded from: classes2.dex */
    public class RunnableC2109x0 implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ SocketMessageEvent.ResultData f5175b;

        public RunnableC2109x0(SocketMessageEvent.ResultData resultData) {
            this.f5175b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AppUtils.isCurrentLoginUser(this.f5175b.userId) && this.f5175b.isBluetoothWaveBandType()) {
                SLLiveFragment.this.showToast(R$string.fq_ly_bluetooth_connection_msg_tips_4);
            }
            if (this.f5175b.isBluetoothWaveBandType()) {
                ChatEntity chatEntity = new ChatEntity();
                chatEntity.setMsgSendName(this.f5175b.userName);
                chatEntity.setMsgText(this.f5175b.modelName);
                chatEntity.setTargetId(String.valueOf(3));
                chatEntity.setMsgType(23);
                SLLiveFragment.this.f4955h.m16332a(chatEntity);
            }
            if (this.f5175b.isBluetoothFreeType()) {
                ChatEntity chatEntity2 = new ChatEntity();
                chatEntity2.setMsgText(this.f5175b.userName);
                chatEntity2.setTargetId(String.valueOf(4));
                chatEntity2.setMsgType(23);
                SLLiveFragment.this.f4955h.m16332a(chatEntity2);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$x1 */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2110x1 implements View.OnClickListener {

        /* renamed from: b */
        public final /* synthetic */ LYModelDataEntity.Data f5177b;

        /* renamed from: c */
        public final /* synthetic */ String f5178c;

        /* renamed from: d */
        public final /* synthetic */ ResultCallBack f5179d;

        public View$OnClickListenerC2110x1(LYModelDataEntity.Data data, String str, ResultCallBack resultCallBack) {
            this.f5177b = data;
            this.f5178c = str;
            this.f5179d = resultCallBack;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SLLivePresenter c1Var = (SLLivePresenter) SLLiveFragment.this.mPresenter;
            LYModelDataEntity.Data data = this.f5177b;
            c1Var.m4096a(data.f4639id, data.waveBand, SLLiveFragment.this.f4986o2, this.f5178c, this.f5177b.totalPrice, this.f5179d);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$y */
    /* loaded from: classes2.dex */
    public class RunnableC2111y implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ SocketMessageEvent.ResultData f5181b;

        public RunnableC2111y(SocketMessageEvent.ResultData resultData) {
            this.f5181b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            SocketMessageEvent.ResultData resultData = this.f5181b;
            String str = resultData.joinNum;
            String str2 = resultData.content;
            String str3 = resultData.price;
            String str4 = resultData.icon;
            long string2int = NumberUtils.string2int(resultData.duration, 0) * 60;
            SLLiveFragment.this.f4982n2.giftMarkId = this.f5181b.markId;
            SLLiveFragment.this.f4982n2.drawStatus = "1";
            SLLiveFragment sLLiveFragment = SLLiveFragment.this;
            SocketMessageEvent.ResultData resultData2 = this.f5181b;
            sLLiveFragment.m17955a(resultData2.liveDrawRecordId, resultData2.prizeName, resultData2.prizeNum, resultData2.scope, resultData2.markId, str, str2, str3, str4, string2int, "1");
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$y0 */
    /* loaded from: classes2.dex */
    public class RunnableC2112y0 implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ SocketMessageEvent.ResultData f5183b;

        public RunnableC2112y0(SocketMessageEvent.ResultData resultData) {
            this.f5183b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SLLiveFragment.this.f4884P == null) {
                SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                sLLiveFragment.f4884P = (LYCommandView) sLLiveFragment.f4880O.inflate();
            }
            LYCommandView lYCommandView = SLLiveFragment.this.f4884P;
            SocketMessageEvent.ResultData resultData = this.f5183b;
            lYCommandView.m16494a(resultData.waitNum, resultData.duration);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$y1 */
    /* loaded from: classes2.dex */
    public class C2113y1 implements Consumer<ArrayList<ActivityListEntity>> {
        public C2113y1() {
        }

        /* renamed from: a */
        public void accept(ArrayList<ActivityListEntity> arrayList) throws Exception {
            if (arrayList != null && !arrayList.isEmpty()) {
                Iterator<ActivityListEntity> it = arrayList.iterator();
                while (it.hasNext()) {
                    ActivityListEntity next = it.next();
                    if (next.isCorrectLink()) {
                        ActivityDBEntity f = DBUtils.m1526f(next.f4621id);
                        DBUtils.m1575a(next);
                        if (f == null) {
                            SLLiveFragment.this.m18032a(next);
                        } else if (f.isShowActivityDialog()) {
                            SLLiveFragment.this.m18032a(next);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$z */
    /* loaded from: classes2.dex */
    public class RunnableC2114z implements Runnable {
        public RunnableC2114z() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SLLiveFragment.this.f5007u.m16401l();
            SLLiveFragment.this.f4980n0.m3343s();
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$z0 */
    /* loaded from: classes2.dex */
    public class RunnableC2115z0 implements Runnable {
        public RunnableC2115z0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SLLiveFragment.this.m18085R0();
        }
    }

    private void showLinkUserDisconnectLinkDialog(View.OnClickListener onClickListener) {
        this.f5024y0 = SureCancelDialog.m14652a(null, getString(R$string.fq_yy_link_leave_tips), getString(R$string.fq_btn_cancel), getString(R$string.fq_yy_link_leave), R$color.fq_text_black, onClickListener);
        this.f5024y0.show(getChildFragmentManager());
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: B */
    public void mo3025B() {
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: G */
    public void mo3024G() {
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: a */
    public void mo3011a(TaskBoxEntity taskBoxEntity) {
    }

    @Override // com.slzhibo.library.p018ui.view.gift.GiftFrameLayout.AbstractC2801f
    /* renamed from: b */
    public void mo14577b(GiftAnimModel dVar) {
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: c */
    public void mo3002c() {
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: d */
    public void mo2997d(String str) {
    }

    public final void dismissDialogFragment(BaseRxDialogFragment baseRxDialogFragment) {
        if (baseRxDialogFragment != null && baseRxDialogFragment.isAdded()) {
            baseRxDialogFragment.dismiss();
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f4851G2 = (LiveEntity) getArguments().getParcelable("LIVE_ITEM");
        this.f5002s2 = bundle.getString(ConstantUtils.RESULT_FLAG, "2");
        this.f4883O2 = bundle.getString(ConstantUtils.RESULT_ENTER_SOURCE, getString(R$string.fq_hot_list));
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_fragment_sl_live;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: h */
    public void mo2992h(int i, String str) {
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        this.f4954g2.setOnPlayListener(new C2043g0());
        this.f4947f.setRootView(this.f4931b, this.f4975m);
        this.f4947f.setGiftAnimListener(new C2023b1());
        this.f4947f.setCharmAnimListener(new C2057j1());
        this.f4947f.setSysNoticeAnimListener(new C2097u1());
        this.f4947f.setLuckNoticeAnimListener(new C2041f2());
        this.f4947f.setGameNoticeAnimListener(new C2054i2());
        this.f4947f.m16272a(2, getChildFragmentManager(), new C2014a());
        RxViewUtils.m1121a().m1120a(this.f4979n, 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.a.b.o2
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                SLLiveFragment.this.m17968a(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(this.f4987p, 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.a.b.s0
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                SLLiveFragment.this.m17886c(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(this.f4991q, 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.a.b.j1
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                SLLiveFragment.this.m17864d(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(this.f5015w, 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.a.b.b1
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                SLLiveFragment.this.m17847e(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(this.f5003t, 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.a.b.c1
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                SLLiveFragment.this.m17831f(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(this.f4983o, 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.a.b.k
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                SLLiveFragment.this.m17817g(obj);
            }
        });
        this.f4928a0.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: e.t.a.h.a.b.z0
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                SLLiveFragment.this.m18036a(dialogInterface);
            }
        });
        this.f4951g.setOnLiveLoadingListener(new C2021b());
        this.f4995r.setAnimationCallback(new C2025c(), new C2029d(), new C2033e(), new C2037f());
        this.f4955h.setOnChatMsgItemClickListener(new C2042g());
        this.f4999s.setOnSendGiftBoxMsgListener(new C2047h());
        this.f5007u.setOnRefreshTaskListener(new C2051i());
        GiftBackpackDialog giftBackpackDialog = this.f4924Z;
        if (giftBackpackDialog != null) {
            giftBackpackDialog.setOnDismissListener(new BaseRxDialogFragment.AbstractC2793a() { // from class: e.t.a.h.a.b.q1
                @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment.AbstractC2793a
                /* renamed from: a */
                public final void mo4312a(BaseRxDialogFragment baseRxDialogFragment) {
                    SLLiveFragment.this.m17887c(baseRxDialogFragment);
                }
            });
        }
        this.f5003t.setOnLotteryBoomEndCallback(new OnLotteryBoomCallback() { // from class: e.t.a.h.a.b.b2
            @Override // p067e.p304t.p305a.p316h.p325d.OnLotteryBoomCallback
            /* renamed from: a */
            public final void mo4275a() {
                SLLiveFragment.this.m18163F0();
            }
        });
        this.f5015w.setOnLotteryBoomEndCallback(new OnLotteryBoomCallback() { // from class: e.t.a.h.a.b.r1
            @Override // p067e.p304t.p305a.p316h.p325d.OnLotteryBoomCallback
            /* renamed from: a */
            public final void mo4275a() {
                SLLiveFragment.this.m18170E0();
            }
        });
        this.f5007u.setOnAdBannerClickListener(new C2059k());
        this.f5007u.setOnInteractWindowClickListener(new C2064l());
        RxViewUtils.m1121a().m1120a(this.f4856I, 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.a.b.i2
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                SLLiveFragment.this.m17916b(obj);
            }
        });
        this.f4852H.setLinkCallback(new C2068m());
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.f4926Z1 = HandlerUtils.m1195b().m1196a(SLLiveFragment.class.getName(), this.f4923Y2);
        this.f4930a2 = new HandlerC2058j2(this, Looper.getMainLooper());
        this.f4954g2 = new PlayManager(this.mContext);
        this.f4842E1 = DBUtils.m1523h();
        ((SLLivePresenter) this.mPresenter).m4027q();
        CacheUtils.updateCacheVersion();
        m18034a(view);
        m17828f0();
        if (this.f4851G2 != null) {
            this.f4879N2 = true;
            m17803h0();
        }
        SPUtils.m10252a().m10238b(ConstantUtils.MUTE_KEY, false);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.GuardOpenContentDialog.AbstractC2480h
    /* renamed from: j */
    public void mo15625j() {
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onAttachToContext(Context context) {
        super.onAttachToContext(context);
        if (context instanceof AbstractC2063k2) {
            this.f4958h2 = (AbstractC2063k2) context;
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.p001v4.app.Fragment
    public void onDestroy() {
        m18064V0();
        m18091Q0();
        super.onDestroy();
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if (baseEvent instanceof LoginEvent) {
            this.f5026y2 = true;
            ((SLLivePresenter) this.mPresenter).m4031o();
            if (m17719r0()) {
                ((SLLivePresenter) this.mPresenter).m4094a(this.f4986o2, false);
            } else {
                m17857d1();
            }
        } else {
            if (baseEvent instanceof UpdateBalanceEvent) {
                ((SLLivePresenter) this.mPresenter).m4031o();
            }
            if (baseEvent instanceof NobilityOpenEvent) {
                NobilityOpenEvent nobilityOpenEvent = (NobilityOpenEvent) baseEvent;
                if (nobilityOpenEvent.isOpenSuccess) {
                    showToast(nobilityOpenEvent.toastTips);
                    m17766l(nobilityOpenEvent.accountBalance);
                }
            }
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.p001v4.app.Fragment
    public void onPause() {
        super.onPause();
        m18058W0();
        LivePusherInfoView livePusherInfoView = this.f4947f;
        if (livePusherInfoView != null) {
            livePusherInfoView.m16219m();
        }
        if (this.f5023y != null && m17719r0()) {
            this.f5023y.m16281c();
        }
        if (SystemUtils.m1597a(this.mContext)) {
            TaskBoxUtils.m2842e().m2846a(true);
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.p001v4.app.Fragment
    public void onResume() {
        super.onResume();
        m17940a1();
        LivePusherInfoView livePusherInfoView = this.f4947f;
        if (livePusherInfoView != null) {
            livePusherInfoView.m16217o();
        }
        if (this.f5023y != null && m17719r0()) {
            this.f5023y.m16277f();
        }
        if (TaskBoxUtils.m2842e().m2843d() && this.f4920Y != null) {
            this.f5007u.m16455a();
            TaskBoxUtils.m2842e().m2846a(false);
        }
        if (this.f5018w2 && m17719r0()) {
            showDialogFragment(this.f4992q0);
        }
    }

    public final void showDialogFragment(BaseRxDialogFragment baseRxDialogFragment) {
        if (baseRxDialogFragment != null && !baseRxDialogFragment.isAdded()) {
            baseRxDialogFragment.show(getChildFragmentManager());
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: u */
    public void mo2989u() {
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$a2 */
    /* loaded from: classes2.dex */
    public class C2020a2 extends SimpleQMInteractCallback {
        public C2020a2() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleQMInteractCallback, p067e.p304t.p305a.p316h.p325d.OnQMInteractCallback
        /* renamed from: a */
        public void mo4239a(String str, String str2) {
            super.mo4239a(str, str2);
            mo4237b();
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleQMInteractCallback, p067e.p304t.p305a.p316h.p325d.OnQMInteractCallback
        /* renamed from: b */
        public void mo4237b() {
            super.mo4237b();
            SLLiveFragment.this.f4910V1.set(true);
            if (!SLLiveFragment.this.f4870L1.isEmpty()) {
                SLLiveFragment.this.m17824g((int) ConstantUtils.INTIMATE_TASK_NOTICE);
            }
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleQMInteractCallback, p067e.p304t.p305a.p316h.p325d.OnQMInteractCallback
        /* renamed from: a */
        public void mo4240a(String str) {
            super.mo4240a(str);
            ((SLLivePresenter) SLLiveFragment.this.mPresenter).m4053g(str);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$s1 */
    /* loaded from: classes2.dex */
    public class C2091s1 extends SimpleOnLYDeviceCallback {
        public C2091s1() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleOnLYDeviceCallback, p067e.p304t.p305a.p316h.p325d.OnLYDeviceCallback
        /* renamed from: a */
        public void mo4249a(int i, LYModelDataEntity.Data data) {
            super.mo4249a(i, data);
            SLLiveFragment.this.m17952a(false, i, data);
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleOnLYDeviceCallback, p067e.p304t.p305a.p316h.p325d.OnLYDeviceCallback
        /* renamed from: a */
        public void mo4250a() {
            super.mo4250a();
            SLLiveFragment.this.m17774k(true);
        }
    }

    /* renamed from: A */
    public final void m18198A(SocketMessageEvent.ResultData resultData) {
        synchronized (SLLiveFragment.class) {
            if (this.f4858I1 == null) {
                this.f4858I1 = new ConcurrentLinkedQueue<>();
            }
            if (this.f4858I1.size() == 9999) {
                this.f4858I1.poll();
            }
            this.f4858I1.offer(resultData);
        }
        m18040a(ConstantUtils.SYS_LUCK_HIT, 4000L);
    }

    /* renamed from: A0 */
    public /* synthetic */ void m18196A0() {
        this.f4947f.m16242d();
    }

    /* renamed from: A1 */
    public final void m18194A1() {
        Disposable bVar = this.f4942d2;
        if (bVar != null && !bVar.isDisposed()) {
            this.f4942d2.dispose();
        }
    }

    /* renamed from: B */
    public final void m18192B(SocketMessageEvent.ResultData resultData) {
        synchronized (SLLiveFragment.class) {
            if (this.f4854H1 == null) {
                this.f4854H1 = new ConcurrentLinkedQueue<>();
            }
            if (this.f4854H1.size() == 9999) {
                this.f4854H1.poll();
            }
            this.f4854H1.offer(resultData);
        }
        m17824g(10005);
    }

    /* renamed from: B1 */
    public final void m18188B1() {
        PlayManager lVar = this.f4954g2;
        if (lVar != null) {
            lVar.m1279p();
        }
    }

    /* renamed from: C */
    public final void m18186C(final SocketMessageEvent.ResultData resultData) {
        m17967a(new Runnable() { // from class: e.t.a.h.a.b.i1
            @Override // java.lang.Runnable
            public final void run() {
                SLLiveFragment.this.m18099P(resultData);
            }
        });
    }

    /* renamed from: C0 */
    public /* synthetic */ void m18184C0() {
        LiveMoreDialog liveMoreDialog = this.f4964j0;
        if (liveMoreDialog != null && liveMoreDialog.isAdded()) {
            this.f4964j0.m15473t();
        }
    }

    /* renamed from: C1 */
    public final void m18182C1() {
        if (this.f4895R2) {
            this.f4895R2 = false;
            RTCController nVar = this.f4891Q2;
            if (nVar != null) {
                nVar.m1255a();
                this.f4931b.removeView(this.f4887P2);
            }
            PlayManager lVar = this.f4954g2;
            if (lVar != null) {
                lVar.m1299b(this.f4893R0);
            }
        }
    }

    /* renamed from: D */
    public final void m18180D() {
        final SocketMessageEvent.ResultData poll;
        if (this.f4878N1.get() && (poll = this.f4830B1.poll()) != null) {
            this.f4878N1.set(false);
            if (TextUtils.equals(this.f4859I2.getUserId(), poll.userId)) {
                this.f4863J2 = poll.nobilityType;
                UserInfoManager.getInstance().setNobilityType(this.f4863J2);
                this.f4867K2 = poll.isWeekStar;
            } else if (AppUtils.isNobilityUser(poll.nobilityType) && !poll.isPlayNobilityEnterAnim()) {
                this.f4878N1.set(true);
                ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue = this.f4830B1;
                if (concurrentLinkedQueue != null && !concurrentLinkedQueue.isEmpty()) {
                    m18040a(10002, 1000L);
                    return;
                }
                return;
            }
            final String formatExpGrade = AppUtils.formatExpGrade(poll.expGrade);
            if (!TextUtils.isEmpty(formatExpGrade)) {
                m17967a(new Runnable() { // from class: e.t.a.h.a.b.m1
                    @Override // java.lang.Runnable
                    public final void run() {
                        SLLiveFragment.this.m17928b(poll, formatExpGrade);
                    }
                });
            }
        }
    }

    /* renamed from: D0 */
    public /* synthetic */ void m18177D0() {
        this.f4928a0.m3452q();
    }

    /* renamed from: D1 */
    public final void m18175D1() {
        WsManager fVar = this.f4922Y1;
        if (fVar != null) {
            fVar.m1004q();
            this.f4922Y1 = null;
        }
    }

    /* renamed from: E */
    public final void m18173E() {
        final SocketMessageEvent.ResultData poll;
        if (this.f4906U1.get() && (poll = this.f4862J1.poll()) != null) {
            if (SPUtils.m10252a().m10244a(ConstantUtils.NOTICE_GAME_KEY, true) || !TextUtils.equals(poll.sysNoticeType, "msgBroadcastGame")) {
                this.f4906U1.set(false);
                this.f4919X2 = poll.gameId;
                m17967a(new Runnable() { // from class: e.t.a.h.a.b.n1
                    @Override // java.lang.Runnable
                    public final void run() {
                        SLLiveFragment.this.m18138J(poll);
                    }
                });
            } else if (this.f4862J1.isEmpty()) {
                m17967a(new Runnable() { // from class: e.t.a.h.a.b.d0
                    @Override // java.lang.Runnable
                    public final void run() {
                        SLLiveFragment.this.m18196A0();
                    }
                });
            } else {
                m17824g(ConstantUtils.GAME_NOTICE);
            }
        }
    }

    /* renamed from: E0 */
    public /* synthetic */ void m18170E0() {
        if (AppUtils.isEnableTurntable()) {
            ((SLLivePresenter) this.mPresenter).m4069c(this.f4986o2);
        }
    }

    /* renamed from: E1 */
    public final void m18168E1() {
        if (!m17735p0()) {
            return;
        }
        if (this.f4895R2) {
            if (m17693v0()) {
                m18182C1();
                m17814g0();
                m17757m((String) null);
            }
            m17799i(4);
            return;
        }
        m17677x1();
        if (m17700u0()) {
            m17754m1();
        }
        PlayManager lVar = this.f4954g2;
        if (lVar != null) {
            lVar.m1296c(this.f4893R0);
        }
    }

    /* renamed from: F */
    public final void m18166F() {
        final SocketMessageEvent.ResultData poll;
        if (this.f4874M1.get() && (poll = this.f4846F1.poll()) != null) {
            this.f4874M1.set(false);
            this.f5030z2 = poll.liveId;
            m17967a(new Runnable() { // from class: e.t.a.h.a.b.m
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.this.m18125L(poll);
                }
            });
        }
    }

    /* renamed from: F0 */
    public /* synthetic */ void m18163F0() {
        if (AppUtils.isEnableTurntable()) {
            ((SLLivePresenter) this.mPresenter).m4069c(this.f4986o2);
        }
    }

    /* renamed from: F1 */
    public final void m18161F1() {
        SocketMessageEvent.ResultData resultData = this.f4914W1;
        if (resultData != null) {
            String str = resultData.f4648id;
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
                        WebViewDialog.m14804a("    ", str3).show(getChildFragmentManager());
                        ((SLLivePresenter) this.mPresenter).m4063d(str);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
            }
            ((SLLivePresenter) this.mPresenter).m4063d(str);
            m17830f(str3);
        }
    }

    /* renamed from: G */
    public /* synthetic */ void m18159G(SocketMessageEvent.ResultData resultData) {
        LivePusherInfoView livePusherInfoView = this.f4947f;
        if (livePusherInfoView != null) {
            livePusherInfoView.m16256a(resultData.anchorGuardCount);
        }
        ChatEntity chatEntity = new ChatEntity();
        chatEntity.setMsgType(12);
        chatEntity.setMsgSendName(resultData.userName);
        chatEntity.setExpGrade(resultData.expGrade);
        chatEntity.setGuardType(NumberUtils.string2int(resultData.guardType));
        chatEntity.setNobilityType(resultData.nobilityType);
        chatEntity.setMarkUrls(resultData.markUrls);
        chatEntity.setMsgText(AppUtils.getGuardTypeStr(this.mContext, resultData.guardType));
        this.f4955h.m16332a(chatEntity);
        this.f4955h.m16329a(resultData.userId, NumberUtils.string2int(resultData.guardType));
        this.f4947f.m16255a(resultData.userId, resultData.guardType, resultData.expGrade, resultData.nobilityType, resultData.role);
        if (TextUtils.equals(resultData.userId, this.f4859I2.getUserId())) {
            GuardItemEntity guardItemEntity = this.f4855H2;
            guardItemEntity.userGuardType = resultData.guardType;
            InputTextMsgForAudienceDialog a4Var = this.f4928a0;
            if (a4Var != null) {
                a4Var.m3481a(NumberUtils.string2int(guardItemEntity.userGuardType));
            }
        }
    }

    /* renamed from: G1 */
    public final void m18155G1() {
        Disposable bVar = this.f4946e2;
        if (bVar != null && !bVar.isDisposed()) {
            this.f4946e2.dispose();
        }
    }

    /* renamed from: H */
    public /* synthetic */ void m18152H(SocketMessageEvent.ResultData resultData) {
        if (resultData.isChatRegionShowNotify()) {
            ChatEntity chatEntity = new ChatEntity();
            chatEntity.setMsgType(14);
            chatEntity.setMsgSendName(resultData.userName);
            chatEntity.setExpGrade(resultData.expGrade);
            chatEntity.setGuardType(NumberUtils.string2int(resultData.guardType));
            chatEntity.setNobilityType(resultData.nobilityType);
            chatEntity.setMarkUrls(resultData.markUrls);
            chatEntity.setMsgText(getString(R$string.fq_nobility_msg_open_tips, AppUtils.getNobilityBadgeName(this.mContext, resultData.nobilityType)));
            this.f4955h.m16332a(chatEntity);
        }
        this.f4955h.m16320b(resultData.userId, resultData.nobilityType);
        this.f4947f.m16255a(resultData.userId, resultData.guardType, resultData.expGrade, resultData.nobilityType, resultData.role);
    }

    /* renamed from: H0 */
    public /* synthetic */ void m18150H0() {
        LivePusherInfoView livePusherInfoView = this.f4947f;
        if (livePusherInfoView != null) {
            livePusherInfoView.m16247b(this.f4859I2.getExpGrade());
        }
    }

    /* renamed from: H1 */
    public final void m18148H1() {
        AppUtils.toNobilityOpenActivity(this.mContext, this.f4839D2);
    }

    /* renamed from: I */
    public /* synthetic */ void m18145I(SocketMessageEvent.ResultData resultData) {
        if (resultData.isChatRegionShowNotify()) {
            ChatEntity chatEntity = new ChatEntity();
            chatEntity.setMsgType(14);
            chatEntity.setMsgSendName(resultData.userName);
            chatEntity.setExpGrade(resultData.expGrade);
            chatEntity.setGuardType(NumberUtils.string2int(resultData.guardType));
            chatEntity.setNobilityType(resultData.nobilityType);
            chatEntity.setMarkUrls(resultData.markUrls);
            chatEntity.setMsgText(getString(R$string.fq_nobility_msg_renewal_tips, AppUtils.getNobilityBadgeName(this.mContext, resultData.nobilityType)));
            this.f4955h.m16332a(chatEntity);
        }
        this.f4955h.m16320b(resultData.userId, resultData.nobilityType);
        this.f4947f.m16255a(resultData.userId, resultData.guardType, resultData.expGrade, resultData.nobilityType, resultData.role);
    }

    /* renamed from: I0 */
    public /* synthetic */ void m18143I0() {
        if (!m17742o0()) {
            dismissDialogFragment(this.f4976m0);
            m17665z1();
        }
    }

    /* renamed from: I1 */
    public final void m18141I1() {
        if (!AppUtils.isEnableTranslation(this.f4859I2.getExpGrade()) && !AppUtils.isHouseSuperManager(this.f4859I2.getRole())) {
            WarnDialog.m14683a("TRANSLATION_TIP", getString(R$string.fq_enable_translation_level_tips, AppUtils.getEnableTranslationLevel())).show(getChildFragmentManager());
        } else if (this.f4917X0) {
            this.f4917X0 = false;
            showToast(R$string.fq_close_tran);
        } else {
            TransDialog transDialog = this.f4892R;
            if (transDialog != null) {
                transDialog.show(getChildFragmentManager());
            }
        }
    }

    /* renamed from: J */
    public final void m18139J() {
        m17723r();
        if (!m17742o0()) {
            this.f5005t1 = false;
            m17698u1();
        }
    }

    /* renamed from: J0 */
    public /* synthetic */ void m18136J0() {
        dismissDialogFragment(this.f4924Z);
    }

    /* renamed from: J1 */
    public final void m18134J1() {
        SocketMessageEvent.ResultData resultData = this.f4914W1;
        if (resultData != null) {
            ((SLLivePresenter) this.mPresenter).m4034m(resultData.trumpetId);
            m17830f(this.f4914W1.liveId);
        }
    }

    /* renamed from: K */
    public /* synthetic */ void m18132K(SocketMessageEvent.ResultData resultData) {
        GiftBoxEntity giftBoxEntity = new GiftBoxEntity();
        giftBoxEntity.expirationTime = NumberUtils.string2long(resultData.expirationTime);
        giftBoxEntity.openTime = NumberUtils.string2long(resultData.openTime);
        giftBoxEntity.giftBoxUniqueCode = resultData.giftBoxUniqueCode;
        giftBoxEntity.presenterAvatar = resultData.presenterAvatar;
        giftBoxEntity.presenterId = resultData.presenterId;
        giftBoxEntity.presenterName = resultData.presenterName;
        giftBoxEntity.userId = this.f4859I2.getUserId();
        giftBoxEntity.liveId = this.f4986o2;
        GiftBoxView giftBoxView = this.f4999s;
        if (giftBoxView != null) {
            giftBoxView.setVisibility(0);
            this.f4999s.m16551a(giftBoxEntity);
        }
    }

    /* renamed from: K1 */
    public final void m18128K1() {
        if (this.f5011v != null) {
            this.f5011v.m14227d((DBUtils.m1519j() || SysConfigInfoManager.getInstance().isEnableQMInteractRedDot()) ? -1 : 0);
        }
    }

    /* renamed from: L */
    public final void m18126L() {
        final SocketMessageEvent.ResultData poll;
        if (this.f4894R1.get() && (poll = this.f4866K1.poll()) != null) {
            if (TextUtils.equals(poll.sysNoticeType, "userPrivateMessage")) {
                this.f4894R1.set(false);
                final List<UserPrivateMessageEntity> list = poll.userPrivateMessageDetailsDTOList;
                if (list != null && !list.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    m17967a(new Runnable() { // from class: e.t.a.h.a.b.c2
                        @Override // java.lang.Runnable
                        public final void run() {
                            SLLiveFragment.this.m18016a(poll, list);
                        }
                    });
                    for (UserPrivateMessageEntity userPrivateMessageEntity : list) {
                        if (userPrivateMessageEntity != null) {
                            arrayList.add(userPrivateMessageEntity.messageId);
                            m17957a(userPrivateMessageEntity.messageId, userPrivateMessageEntity.userId, userPrivateMessageEntity.avatar, userPrivateMessageEntity.userName, userPrivateMessageEntity.content, userPrivateMessageEntity.winningFlag, userPrivateMessageEntity.flagContent);
                        }
                    }
                    WsManager fVar = this.f4922Y1;
                    if (fVar != null) {
                        fVar.m1009l(MessageHelper.m1066a(poll.offlineFlag, arrayList));
                    }
                }
                this.f4894R1.set(true);
                m17824g(10006);
            } else if (TextUtils.equals(UserInfoManager.getInstance().getUserId(), poll.userId)) {
                m17824g(10006);
            } else {
                this.f4894R1.set(false);
                m17957a(poll.messageId, poll.userId, poll.avatar, poll.userName, poll.content, "", "");
                WsManager fVar2 = this.f4922Y1;
                if (fVar2 != null) {
                    fVar2.m1032c(MessageHelper.m1072a(poll.userId, poll.messageId));
                }
                this.f4894R1.set(true);
                m17824g(10006);
                m17967a(new Runnable() { // from class: e.t.a.h.a.b.t1
                    @Override // java.lang.Runnable
                    public final void run() {
                        SLLiveFragment.this.m18184C0();
                    }
                });
            }
        }
    }

    /* renamed from: L1 */
    public final void m18121L1() {
        this.f4893R0 = this.f4851G2.getDefPullStreamUrlStr();
        this.f4838D1.clear();
        this.f4838D1.addAll(this.f4851G2.getPullStreamUrlList());
    }

    /* renamed from: M0 */
    public final void m18117M0() {
        ArrayList<ActivityListEntity> operateActivityListByType;
        if (!this.f4915W2.get() && (operateActivityListByType = CacheUtils.getOperateActivityListByType(true)) != null) {
            Observable.m503a(operateActivityListByType).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m494b(new C2113y1());
        }
    }

    /* renamed from: M1 */
    public final void m18115M1() {
        LogEventUtils.m1168a("LeaveRoom", false);
        if (this.f4970k2 != 0 && m17735p0()) {
            this.f4974l2 = System.currentTimeMillis();
            long j = ((this.f4974l2 - this.f4970k2) % 3600000) / 60000;
            if (j >= 1) {
                LogEventUtils.m1164b(this.f4839D2, String.valueOf(j), this.f4986o2, this.f4859I2.expGrade);
            }
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: N */
    public void mo3023N() {
        showToast(R$string.fq_send_trumpet_suc);
        this.f4966j2.decrementAndGet();
        if (this.f4966j2.get() == 0) {
            this.f4966j2.set(0);
        }
        this.f4928a0.m3474a(this.f4962i2, this.f4966j2.get());
        GiftBackpackDialog giftBackpackDialog = this.f4924Z;
        if (giftBackpackDialog != null) {
            giftBackpackDialog.m15807E();
        }
    }

    /* renamed from: N0 */
    public final void m18111N0() {
        if (AppUtils.highThanBoJue(this.f4914W1.nobilityType) && TextUtils.equals(this.f4914W1.clickEvent, ConstantUtils.SOCKET_MSG_CLICK_EVENT_LIVE)) {
            m17830f(this.f4914W1.forwardLiveId);
        }
    }

    /* renamed from: N1 */
    public final void m18109N1() {
        m17757m((String) null);
        YYLinkSeatListView yYLinkSeatListView = this.f4852H;
        if (yYLinkSeatListView != null) {
            yYLinkSeatListView.m16045a();
        }
        YYLikeSeatView yYLikeSeatView = this.f4860J;
        if (yYLikeSeatView != null) {
            yYLikeSeatView.setVisibility(8);
            this.f4860J.m16048c();
        }
    }

    /* renamed from: O */
    public final void m18107O() {
        final SocketMessageEvent.ResultData poll;
        if (this.f4898S1.get() && (poll = this.f4858I1.poll()) != null) {
            this.f4898S1.set(false);
            this.f4827A2 = poll.forwardLiveId;
            m17967a(new Runnable() { // from class: e.t.a.h.a.b.z
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.this.m18113N(poll);
                }
            });
        }
    }

    /* renamed from: O0 */
    public void m18104O0() {
        NetworkPromptDialog.m14661a(getResources().getString(R$string.fq_text_mobile_net), getResources().getString(R$string.fq_text_go_on), getResources().getString(R$string.fq_text_stop), View$OnClickListenerC4885a0.f17702b, new View.OnClickListener() { // from class: e.t.a.h.a.b.h0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SLLiveFragment.this.m17876d(view);
            }
        }).show(getChildFragmentManager());
    }

    /* renamed from: O1 */
    public final void m18102O1() {
        if (AppUtils.isConsumptionPermissionUser() && this.f4970k2 != 0 && m17735p0()) {
            this.f4974l2 = System.currentTimeMillis();
            long j = ((this.f4974l2 - this.f4970k2) % 3600000) / 60000;
            if (j >= 1) {
                ((SLLivePresenter) this.mPresenter).m4078b(this.f4986o2, j);
            }
        }
    }

    /* renamed from: P */
    public /* synthetic */ void m18099P(SocketMessageEvent.ResultData resultData) {
        m17766l(resultData.getAccountBalance());
    }

    /* renamed from: P0 */
    public final void m18097P0() {
        PlayManager lVar = this.f4954g2;
        if (lVar != null) {
            lVar.m1293e();
        }
    }

    /* renamed from: P1 */
    public final void m18095P1() {
        WsManager fVar = this.f4922Y1;
        if (fVar != null) {
            fVar.m1016i();
        }
    }

    /* renamed from: Q0 */
    public void m18091Q0() {
        m18097P0();
        InputTextMsgForAudienceDialog a4Var = this.f4928a0;
        if (a4Var != null) {
            a4Var.m3457l();
            this.f4928a0 = null;
        }
        LivePusherInfoView livePusherInfoView = this.f4947f;
        if (livePusherInfoView != null) {
            livePusherInfoView.m16221l();
        }
        LiveLoadingView liveLoadingView = this.f4951g;
        if (liveLoadingView != null) {
            liveLoadingView.m16304a();
        }
        SwipeAnimationController d0Var = this.f4975m;
        if (d0Var != null) {
            d0Var.m1605a();
        }
        LiveAdBannerBottomView liveAdBannerBottomView = this.f5007u;
        if (liveAdBannerBottomView != null) {
            liveAdBannerBottomView.m16402k();
        }
    }

    /* renamed from: Q1 */
    public final void m18089Q1() {
        this.f4901T0 = "";
        WsManager fVar = this.f4922Y1;
        if (fVar != null) {
            fVar.m1014j();
        }
    }

    /* renamed from: R0 */
    public final void m18085R0() {
        m18175D1();
        this.mActivity.onBackPressed();
    }

    /* renamed from: S0 */
    public void m18080S0() {
        WsManager fVar = this.f4922Y1;
        if (fVar != null) {
            fVar.m1039b();
        }
    }

    /* renamed from: T */
    public /* synthetic */ void m18076T(SocketMessageEvent.ResultData resultData) {
        PrivateMsgDialog privateMsgDialog = this.f4960i0;
        if (privateMsgDialog != null && privateMsgDialog.isAdded()) {
            this.f4960i0.m15229a(resultData.messageId, resultData.status);
        }
    }

    /* renamed from: T0 */
    public final void m18074T0() {
        this.f4989p1 = false;
        ComponentsEntity componentsEntity = this.f4871L2;
        if (componentsEntity == null || !componentsEntity.isCacheLotteryComponents()) {
            this.f5003t.m16593c();
        } else {
            this.f5015w.m16593c();
        }
    }

    /* renamed from: U */
    public /* synthetic */ void m18071U(SocketMessageEvent.ResultData resultData) {
        if (!m17742o0()) {
            String str = this.f4986o2;
            AnchorEntity anchorEntity = this.f4839D2;
            m17956a(str, anchorEntity.nickname, anchorEntity.avatar, resultData.matcherUserId, resultData.matcherLiveId, resultData.matcherAvatar, resultData.matcherUserName, 0L, 0L, false, false);
        }
    }

    /* renamed from: U0 */
    public void m18069U0() {
        RxTimerUtils.m1129a().m1127a(getLifecycleProvider(), 2L, TimeUnit.SECONDS, new RxTimerUtils.AbstractC6051d() { // from class: e.t.a.h.a.b.l1
            @Override // p067e.p304t.p305a.p432i.RxTimerUtils.AbstractC6051d
            /* renamed from: a */
            public final void mo1123a(long j) {
                SLLiveFragment.this.m17936b(j);
            }
        });
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: V */
    public void mo3022V() {
        m17938b(R$string.fq_connect_fail);
        WsManager fVar = this.f4922Y1;
        if (fVar != null) {
            fVar.m1010l();
            this.f4922Y1.m1048a(WsStatus.CONNECT_FAIL);
            this.f4845F0 = false;
            this.f4921Y0 = true;
            TextView textView = this.f4983o;
            if (textView != null) {
                textView.setText(R$string.fq_click_reconnect);
            }
        }
        m17884c(false);
    }

    /* renamed from: V0 */
    public final void m18064V0() {
        YYLinkSendApplyDialog yYLinkSendApplyDialog;
        m18155G1();
        SPUtils.m10252a().m10238b(ConstantUtils.MUTE_KEY, false);
        SPUtils.m10252a().m10238b(ConstantUtils.NOTICE_GAME_KEY, true);
        if (this.f4895R2 || ((yYLinkSendApplyDialog = this.f5008u0) != null && yYLinkSendApplyDialog.m14705x())) {
            ((SLLivePresenter) this.mPresenter).m4089a(m17693v0(), this.f4986o2, this.f4990p2, (ResultCallBack<Object>) null);
            m18182C1();
        }
        m18102O1();
        m18115M1();
        if (m17735p0()) {
            ((SLLivePresenter) this.mPresenter).m4040k(ConstantUtils.LEAVE_TYPE);
        }
        this.f4975m.m1602b();
        m17937b(258, true);
        m17799i(4);
        HandlerUtils.m1195b().m1197a();
        m18175D1();
        m18077T();
        GiftBoxView giftBoxView = this.f4999s;
        if (giftBoxView != null) {
            giftBoxView.setVisibility(4);
            this.f4999s.m16534h();
        }
        LiveAdBannerBottomView liveAdBannerBottomView = this.f5007u;
        if (liveAdBannerBottomView != null) {
            liveAdBannerBottomView.m16400m();
        }
        TaskBottomDialog taskBottomDialog = this.f4920Y;
        if (taskBottomDialog != null) {
            taskBottomDialog.onDestroy();
            this.f4920Y = null;
        }
        LivePusherInfoView livePusherInfoView = this.f4947f;
        if (livePusherInfoView != null) {
            livePusherInfoView.m16218n();
        }
        LiveChatMsgView liveChatMsgView = this.f4955h;
        if (liveChatMsgView != null) {
            liveChatMsgView.m16317d();
        }
        if (this.f5023y != null && m17719r0()) {
            this.f5023y.m16279d();
        }
        LotteryDialog lotteryDialog = this.f4932b0;
        if (lotteryDialog != null) {
            lotteryDialog.m15442T();
            this.f4932b0 = null;
        }
        m18074T0();
        Handler handler = this.f4930a2;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        Handler handler2 = this.f4926Z1;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
        }
        Disposable bVar = this.f4938c2;
        if (bVar != null && !bVar.isDisposed()) {
            this.f4938c2.dispose();
            this.f4938c2 = null;
        }
        GiftBackpackDialog giftBackpackDialog = this.f4924Z;
        if (giftBackpackDialog != null) {
            giftBackpackDialog.m15809A();
            this.f4924Z = null;
        }
        ComponentsWebViewDialog u3Var = this.f4972l0;
        if (u3Var != null) {
            u3Var.m3396n();
        }
        HdLotteryDrawingDialog z3Var = this.f4980n0;
        if (z3Var != null) {
            z3Var.m3341t();
        }
        if (this.f4949f1) {
            m17665z1();
        }
        LiveAnimationView liveAnimationView = this.f4995r;
        if (liveAnimationView != null) {
            liveAnimationView.m16347e();
        }
        if (this.f4988p0 != null) {
            this.f4988p0 = null;
        }
        if (this.f4996r0 != null) {
            this.f4996r0 = null;
        }
        m17689w();
        m18053X0();
        if (m17693v0()) {
            m18109N1();
        }
        ((SLLivePresenter) this.mPresenter).m4048i();
        m17709t();
        m18043Z0();
    }

    /* renamed from: W */
    public /* synthetic */ void m18060W(SocketMessageEvent.ResultData resultData) {
        if (!m17742o0()) {
            m17954a(resultData.anchorALiveId, resultData.anchorAFP, resultData.anchorAPopularity, resultData.anchorAAssists, resultData.anchorBLiveId, resultData.anchorBFP, resultData.anchorBPopularity, resultData.anchorBAssists);
        }
    }

    /* renamed from: W0 */
    public final void m18058W0() {
        PlayManager lVar;
        boolean z = !m17749n0();
        if (this.f4891Q2 != null && this.f4895R2) {
            this.f4907U2 = !SPUtils.m10252a().m10251a(ConstantUtils.MUTE_KEY);
            if (this.f4907U2) {
                this.f4891Q2.m1242b(true);
                ((SLLivePresenter) this.mPresenter).m4090a(m17693v0(), this.f4986o2, String.valueOf(this.f4990p2), 1);
            }
            if (z) {
                this.f4891Q2.m1246a(true);
            }
        }
        if (!this.f4895R2 && !m17742o0() && (lVar = this.f4954g2) != null) {
            if (z) {
                lVar.m1284k();
            }
            this.f4885P0 = true;
        }
    }

    /* renamed from: X */
    public /* synthetic */ void m18055X(SocketMessageEvent.ResultData resultData) {
        PKInfoView pKInfoView;
        if (!m17742o0() && (pKInfoView = this.f4824A) != null) {
            pKInfoView.m16151a(resultData.liveId, resultData.avatar);
        }
    }

    /* renamed from: X0 */
    public final void m18053X0() {
        PayLiveTipsDialog payLiveTipsDialog = this.f4992q0;
        if (payLiveTipsDialog != null) {
            this.f5018w2 = false;
            payLiveTipsDialog.m15246q();
            dismissDialogFragment(this.f4992q0);
            this.f4992q0 = null;
        }
    }

    /* renamed from: Y */
    public final void m18051Y() {
        if (TextUtils.equals("recommend", this.f4914W1.type) && TextUtils.equals(this.f4914W1.clickEvent, ConstantUtils.SOCKET_MSG_CLICK_EVENT_LIVE)) {
            m17830f(this.f4914W1.forwardLiveId);
        }
    }

    /* renamed from: Y0 */
    public final void m18048Y0() {
        PlayManager lVar = this.f4954g2;
        if (lVar != null) {
            lVar.m1281n();
        }
    }

    /* renamed from: Z */
    public /* synthetic */ void m18045Z(SocketMessageEvent.ResultData resultData) {
        if (AppUtils.isCurrentLoginUser(resultData.userId)) {
            RTCController nVar = this.f4891Q2;
            if (nVar != null) {
                nVar.m1242b(resultData.isMuteStatus());
                showToast(!resultData.isMuteStatus() ? R$string.fq_yy_user_open_microphone_tips : R$string.fq_yy_user_disable_microphone_tips);
                SPUtils.m10252a().m10238b(ConstantUtils.MUTE_KEY, resultData.isMuteStatus());
            }
            if (resultData.isToastMsg()) {
                showToast(resultData.text);
            }
        }
        if (m17693v0()) {
            this.f4852H.m16024a(resultData.userId, !resultData.isMuteStatus());
            if (AppUtils.isCurrentLoginUser(resultData.userId)) {
                m17757m(resultData.isQuiet);
                if (m17971a((BaseRxDialogFragment) this.f5008u0)) {
                    this.f5008u0.m14730a(resultData.isQuiet);
                }
            }
        }
        if (m17700u0()) {
            this.f5007u.m16425b(resultData.isQuiet);
            if (m17971a((BaseRxDialogFragment) this.f5008u0)) {
                this.f5008u0.m14730a(resultData.isQuiet);
            }
        }
    }

    /* renamed from: Z0 */
    public final void m18043Z0() {
        this.f4986o2 = "";
        this.f4990p2 = "";
        this.f4893R0 = "";
        this.f4827A2 = "";
        this.f5030z2 = "";
        this.f4918X1 = null;
        this.f4901T0 = "";
        this.f4973l1 = true;
        this.f4905U0 = "";
        this.f4953g1 = false;
        this.f4874M1.set(true);
        this.f4902T1.set(true);
        this.f4906U1.set(true);
        this.f4878N1.set(true);
        this.f4886P1.set(true);
        this.f4882O1.set(true);
        this.f4898S1.set(true);
        this.f4890Q1.set(true);
        this.f4910V1.set(true);
        this.f4885P0 = false;
        this.f4889Q0 = false;
        this.f4985o1 = false;
        this.f4981n1 = false;
        this.f4977m1 = false;
        this.f4921Y0 = false;
        this.f4925Z0 = false;
        this.f4929a1 = false;
        this.f4933b1 = false;
        this.f4945e1 = false;
        this.f4950f2 = false;
        this.f4897S0 = false;
        this.f4969k1 = false;
        this.f4837D0 = false;
        this.f4841E0 = true;
        this.f4845F0 = true;
        this.f4849G0 = true;
        this.f4853H0 = true;
        this.f4857I0 = 1;
        this.f4861J0.set(0);
        this.f4966j2.set(0);
        this.f4865K0 = this.f4857I0 * 3;
        this.f4869L0 = 0.0d;
        this.f4873M0 = 0.0d;
        this.f4877N0.set(0L);
        this.f4881O0 = "1";
        this.f4859I2 = null;
        this.f4855H2 = null;
        this.f4839D2 = null;
        this.f4941d1 = true;
        this.f4937c1 = true;
        this.f4970k2 = 0L;
        this.f4974l2 = 0L;
        this.f4978m2.set(0L);
        this.f4994q2 = "0";
        this.f5010u2 = false;
        this.f5014v2 = false;
        this.f5018w2 = false;
        this.f5022x2 = true;
        this.f4998r2 = "0";
        this.f4879N2 = false;
        this.f4989p1 = false;
        this.f5026y2 = false;
        this.f4949f1 = false;
        this.f4883O2 = getString(R$string.fq_hot_list);
        this.f4895R2 = false;
        this.f4993q1 = false;
        this.f4911V2 = "";
    }

    /* renamed from: a0 */
    public final int m17943a0() {
        return m18046Z() - this.f4828B.getHeight();
    }

    /* renamed from: a1 */
    public final void m17940a1() {
        PlayManager lVar;
        boolean z = !m17749n0();
        RTCController nVar = this.f4891Q2;
        if (nVar != null && this.f4895R2) {
            if (this.f4907U2) {
                nVar.m1242b(false);
                ((SLLivePresenter) this.mPresenter).m4090a(m17693v0(), this.f4986o2, String.valueOf(this.f4990p2), 0);
            }
            if (z) {
                this.f4891Q2.m1246a(false);
            }
        }
        if (!this.f4895R2 && !m17742o0() && (lVar = this.f4954g2) != null) {
            if (z) {
                lVar.m1302a(this.f4885P0);
            }
            this.f4885P0 = false;
        }
    }

    /* renamed from: b0 */
    public final void m17908b0() {
        if (m17700u0()) {
            m17862d(false);
        }
        if (m17693v0()) {
            m18109N1();
        }
        m18077T();
        m18188B1();
        this.f4889Q0 = true;
        this.f4953g1 = false;
        m17771k1();
    }

    /* renamed from: b1 */
    public final void m17905b1() {
        LiveDataEntity liveDataEntity = new LiveDataEntity();
        liveDataEntity.liveId = this.f4986o2;
        AnchorEntity anchorEntity = this.f4839D2;
        liveDataEntity.anchorId = anchorEntity.openId;
        liveDataEntity.appId = anchorEntity.appId;
        liveDataEntity.endTime = System.currentTimeMillis();
        liveDataEntity.startTime = this.f4970k2;
        AnchorEntity anchorEntity2 = this.f4839D2;
        liveDataEntity.expGrade = anchorEntity2.expGrade;
        liveDataEntity.nickname = anchorEntity2.nickname;
        liveDataEntity.tag = anchorEntity2.tag;
        liveDataEntity.viewerLevel = this.f4859I2.expGrade;
        DBUtils.m1569a(liveDataEntity);
    }

    /* renamed from: c0 */
    public final void m17882c0() {
        if (SysConfigInfoManager.getInstance().isEnableLiveGuide()) {
            this.f5022x2 = false;
            m17793i(false);
            if (this.f4963j == null) {
                this.f4963j = this.f4959i.inflate();
            }
            this.f4963j.findViewById(R$id.iv_know).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.b.g1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SLLiveFragment.this.m17935b(view);
                }
            });
        } else {
            m17793i(true);
        }
        m17773k0();
        if (this.f4982n2.isVoiceRoomType()) {
            this.f4864K.setVisibility(0);
            GlideUtils.loadImage(this.mContext, this.f4864K, this.f4982n2.backgroundUrl, R$drawable.fq_ic_yy_link_live_bg);
            m17793i(false);
            this.f4856I.setVisibility(0);
            this.f4947f.setLiveAdBannerViewVisibility(false);
            m17814g0();
            ((SLLivePresenter) this.mPresenter).m4086b(1L, this.f4986o2, new C2072n());
        } else {
            this.f4856I.setVisibility(8);
            this.f4864K.setVisibility(4);
            this.f4852H.setVisibility(4);
            m17793i(true);
            this.f4947f.setLiveAdBannerViewVisibility(true);
            ((SLLivePresenter) this.mPresenter).m4111a(3L, this.f4986o2, this.f4990p2, new C2077o());
        }
        if (this.f4982n2.isPKLiveRoom()) {
            GlideUtils.loadImage(this.mContext, this.f4971l, R$drawable.fq_ic_pk_main_bottom_bg);
            String str = this.f4986o2;
            AnchorEntity anchorEntity = this.f4839D2;
            String str2 = anchorEntity.nickname;
            String str3 = anchorEntity.avatar;
            LiveItemEntity liveItemEntity = this.f4982n2;
            m17956a(str, str2, str3, liveItemEntity.lianmaiTargetAnchorId, liveItemEntity.lianmaiTargetLiveId, liveItemEntity.lianmaiTargetAnchorAvatar, liveItemEntity.lianmaiTargetAnchorName, NumberUtils.string2long(liveItemEntity.pkTimeRemain), NumberUtils.string2long(this.f4982n2.pkPunishTime), this.f4982n2.isPKStart(), true);
            if (this.f4982n2.isPKStart()) {
                ((SLLivePresenter) this.mPresenter).m4093a(this.f4986o2, this.f4982n2.isPKEnd(), false);
            }
        }
        m17704t1();
        this.f4909V0 = AppUtils.formatLiveSocketUrl(this.f4982n2.wsAddress, this.f4986o2, this.f4990p2, this.f4859I2.getUserId(), "2", this.f5006t2);
        m17792i0();
        ((SLLivePresenter) this.mPresenter).m4101a(this.f4986o2, AppUtils.getOnlineCountSynInterval());
        ((SLLivePresenter) this.mPresenter).m4099a(this.f4986o2, this.f4847F2);
        ((SLLivePresenter) this.mPresenter).m4113a(5L, this.f4986o2);
        m17879c1();
        ((SLLivePresenter) this.mPresenter).m4040k(ConstantUtils.ENTER_TYPE);
        ((SLLivePresenter) this.mPresenter).m4087b(5L, this.f4986o2);
        if (AppUtils.isEnableTurntable()) {
            ((SLLivePresenter) this.mPresenter).m4069c(this.f4986o2);
        }
        ((SLLivePresenter) this.mPresenter).m4084b(new C2080p());
        ((SLLivePresenter) this.mPresenter).m4071c(new C2083q());
        ((SLLivePresenter) this.mPresenter).m4112a(5L, this.f4986o2, new C2086r());
        if (m17764l0()) {
            m17774k(false);
            ((SLLivePresenter) this.mPresenter).m4065d(new C2089s());
            GiftBackpackDialog giftBackpackDialog = this.f4924Z;
            if (giftBackpackDialog != null) {
                giftBackpackDialog.m15772g(m17764l0());
            }
        }
    }

    /* renamed from: c1 */
    public final void m17879c1() {
        ((SLLivePresenter) this.mPresenter).m4103a("2");
        ((SLLivePresenter) this.mPresenter).m4103a("7");
        ((SLLivePresenter) this.mPresenter).m4103a("3");
        ((SLLivePresenter) this.mPresenter).m4039l();
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public SLLivePresenter createPresenter() {
        return new SLLivePresenter(this.mContext, this);
    }

    /* renamed from: d0 */
    public final void m17860d0() {
        this.f4951g.m16298c();
    }

    /* renamed from: d1 */
    public final void m17857d1() {
        m17946a(false, this.f5010u2, this.f5014v2);
    }

    /* renamed from: e0 */
    public final void m18157G0() {
        UserEntity userEntity;
        if (this.f4981n1 && (userEntity = this.f4859I2) != null && AppUtils.isAudience(userEntity.getRole())) {
            InputTextMsgForAudienceDialog a4Var = this.f4928a0;
            if (a4Var != null) {
                a4Var.m3451r();
                m18017a(new SocketMessageEvent.ResultData(), getString(R$string.fq_anchor_start_banned), 5);
            }
        } else if (this.f4977m1) {
            InputTextMsgForAudienceDialog a4Var2 = this.f4928a0;
            if (a4Var2 != null) {
                a4Var2.m3452q();
            }
        } else if (this.f4985o1) {
            InputTextMsgForAudienceDialog a4Var3 = this.f4928a0;
            if (a4Var3 != null) {
                a4Var3.m3470b(C5991i.m1484b(this.f4913W0));
            }
        } else {
            InputTextMsgForAudienceDialog a4Var4 = this.f4928a0;
            if (a4Var4 != null) {
                a4Var4.m3473b();
            }
        }
    }

    /* renamed from: e1 */
    public final void m17841e1() {
        if (this.f4971l.getVisibility() != 0) {
            this.f4971l.setVisibility(0);
        }
        GlideUtils.loadImageBlur(this.mContext, this.f4971l, this.f4839D2.liveCoverUrl, R$drawable.fq_shape_default_cover_bg);
    }

    /* renamed from: f0 */
    public final void m17828f0() {
        List<GiftDownloadItemEntity> b = GiftDownLoadManager.m4388g().m4404b();
        if (b == null || b.size() == 0) {
            this.f4945e1 = true;
            return;
        }
        this.f4945e1 = false;
        m17910b(b);
    }

    /* renamed from: f1 */
    public final void m17826f1() {
        if (this.f4845F0) {
            showToast(R$string.fq_start_connect_socket);
        } else if (this.f4921Y0) {
            WsManager fVar = this.f4922Y1;
            if (fVar != null) {
                fVar.m1010l();
                this.f4922Y1.m1012k();
            }
        } else {
            m17783j(false);
            m17815g(true);
        }
    }

    /* renamed from: g0 */
    public final void m17814g0() {
        ((SLLivePresenter) this.mPresenter).m4085b(1L, this.f4986o2, this.f4990p2, new C2092t());
    }

    /* renamed from: g1 */
    public final void m17812g1() {
        if (this.f4956h0 == null) {
            this.f4956h0 = ComponentsDialog.m15846a(this.f4989p1, new C2049h1());
            this.f4956h0.show(getChildFragmentManager());
            return;
        }
        this.f5013v1 = new Bundle();
        this.f5013v1.putBoolean(ConstantUtils.RESULT_FLAG, this.f4989p1);
        this.f4956h0.setArguments(this.f5013v1);
        showDialogFragment(this.f4956h0);
    }

    /* renamed from: h0 */
    public final void m17803h0() {
        SPUtils.m10252a().m10238b(ConstantUtils.IS_CLOSE_QM_WINDOW, false);
        LiveEntity liveEntity = this.f4851G2;
        this.f4986o2 = liveEntity.liveId;
        this.f4990p2 = liveEntity.liveCount;
        this.f4953g1 = liveEntity.isOnLiving();
        this.f4839D2 = m18024a(this.f4851G2);
        m17841e1();
        if (this.f4879N2) {
            m18121L1();
            this.f4954g2.m1305a(this.f4931b, this.f4893R0);
        }
        if (TextUtils.equals("2", this.f5002s2)) {
            ((SLLivePresenter) this.mPresenter).m4094a(this.f4986o2, true);
        } else if (this.f4851G2.isTimePayLive()) {
            showToast(R$string.fq_pay_time_live_toast);
            m18085R0();
        } else if (this.f4851G2.isRelationBoolean()) {
            ((SLLivePresenter) this.mPresenter).m4094a(this.f4986o2, false);
        } else if (!m17719r0()) {
            if (this.f4851G2.isPayLiveTicket()) {
                this.f5010u2 = m17713s0();
                this.f5014v2 = false;
                this.f4994q2 = this.f4851G2.chargeType;
            }
            m17857d1();
        } else if (DBUtils.m1529e(this.f4986o2, this.f4990p2)) {
            m17946a(false, true, false);
        } else {
            ((SLLivePresenter) this.mPresenter).m4094a(this.f4986o2, false);
        }
    }

    /* renamed from: h1 */
    public final void m17801h1() {
        AnchorEntity anchorEntity = this.f4839D2;
        LogEventUtils.m1171a(anchorEntity.openId, anchorEntity.appId, anchorEntity.nickname, this.f4986o2, this.f4859I2.expGrade);
        AnimUtils.m1589c(this.f4987p);
        if (m17756m0() && this.f4924Z != null) {
            m17839f(0);
            if (!this.f4924Z.isAdded()) {
                this.f5001s1 = false;
                showDialogFragment(this.f4924Z);
            }
        }
    }

    /* renamed from: i0 */
    public final void m17792i0() {
        if (this.f4922Y1 == null) {
            m17938b(R$string.fq_start_connect_socket);
            this.f4922Y1 = WsManager.m1003r();
            this.f4922Y1.m1047a(this, this.f4909V0, AppUtils.getSocketHeartBeatInterval());
            this.f4922Y1.setOnWebSocketListener(new C2107x());
        }
    }

    /* renamed from: i1 */
    public final void m17790i1() {
        HdLotteryDrawingDialog z3Var = this.f4980n0;
        if (z3Var != null) {
            z3Var.show();
        }
    }

    /* renamed from: j0 */
    public final void m17782j0() {
        this.f5007u.setTaskBoxVisibility(8);
        if (this.f4920Y == null) {
            this.f4920Y = TaskBottomDialog.m14972b(new TaskBottomDialog.AbstractC2721a() { // from class: e.t.a.h.a.b.p1
                @Override // com.slzhibo.library.p018ui.view.dialog.TaskBottomDialog.AbstractC2721a
                /* renamed from: a */
                public final void mo4313a(TaskBoxEntity taskBoxEntity) {
                    SLLiveFragment.this.m17871d(taskBoxEntity);
                }
            });
        }
        ((SLLivePresenter) this.mPresenter).m4092a(false);
    }

    /* renamed from: j1 */
    public final void m17780j1() {
        String liveTitle = this.f4955h.getLiveTitle();
        String linkNoticeContent = this.f4947f.getLinkNoticeContent();
        if (this.f5020x0 == null) {
            this.f5020x0 = YYNoticeManageDialog.m14699a(this.f4986o2, liveTitle, linkNoticeContent);
            this.f5020x0.show(getChildFragmentManager());
            return;
        }
        this.f5013v1 = new Bundle();
        this.f5013v1.putString(ConstantUtils.RESULT_ID, this.f4986o2);
        this.f5013v1.putString(ConstantUtils.RESULT_ITEM, liveTitle);
        this.f5013v1.putString(ConstantUtils.RESULT_FLAG, linkNoticeContent);
        this.f5020x0.setArguments(this.f5013v1);
        showDialogFragment(this.f5020x0);
    }

    /* renamed from: k0 */
    public final void m17773k0() {
        WatermarkConfigEntity watermarkConfig = SysConfigInfoManager.getInstance().getWatermarkConfig();
        if (watermarkConfig != null) {
            StringBuilder sb = new StringBuilder();
            if (watermarkConfig.isEnableLiveRoom()) {
                sb.append(getString(R$string.fq_live_room_num, this.f4986o2));
            }
            if (watermarkConfig.isEnableDate()) {
                if (watermarkConfig.isEnableLiveRoom()) {
                    sb.append(" | ");
                }
                sb.append(C5991i.m1480c("yyyy.MM.dd"));
            }
            this.f4840E.setText(sb.toString());
            this.f4836D.setText(watermarkConfig.platform);
            this.f4844F.setText(watermarkConfig.downloadUrl);
            if (!TextUtils.isEmpty(watermarkConfig.logoUrl)) {
                GlideUtils.loadImage(this.mContext, this.f4848G, watermarkConfig.logoUrl, R$drawable.fq_ic_live_watermark);
            }
        }
    }

    /* renamed from: k1 */
    public final void m17771k1() {
        m17841e1();
        m17799i(4);
        m17793i(false);
        if (this.f4943e == null) {
            this.f4943e = (LiveEndInfoView) this.f4939d.inflate();
        }
        m17937b(InputDeviceCompat.SOURCE_KEYBOARD, false);
        this.f4943e.m16311a(this.f4835C2);
        this.f4943e.setLiveEndClickListener(new C2046g2());
    }

    /* renamed from: l0 */
    public final boolean m17764l0() {
        LiveItemEntity liveItemEntity = this.f4982n2;
        return liveItemEntity != null && liveItemEntity.isBluetoothDeviceStatus() && m17735p0();
    }

    /* renamed from: l1 */
    public final void m17762l1() {
        boolean z = !TextUtils.isEmpty(this.f4982n2.shelfId);
        C2039f1 f1Var = new C2039f1();
        if (this.f4964j0 == null) {
            this.f4964j0 = LiveMoreDialog.m15475a(this.f4917X0, m17700u0(), z, f1Var);
            this.f4964j0.show(getChildFragmentManager());
            return;
        }
        this.f5013v1 = new Bundle();
        this.f5013v1.putBoolean(ConstantUtils.RESULT_FLAG, this.f4917X0);
        this.f5013v1.putBoolean(ConstantUtils.RESULT_ITEM, m17700u0());
        this.f5013v1.putBoolean(ConstantUtils.RESULT_FLAG_VAR, z);
        this.f4964j0.setArguments(this.f5013v1);
        this.f4964j0.setOnItemClickListener(f1Var);
        showDialogFragment(this.f4964j0);
    }

    /* renamed from: m0 */
    public final boolean m17756m0() {
        if (TextUtils.equals(this.f4859I2.getUserId(), this.f4843E2)) {
            showToast(R$string.fq_no_send_gift_myself);
            return false;
        } else if (this.f4945e1) {
            showToast(R$string.fq_gift_loading);
            if (!this.f4950f2) {
                this.f4950f2 = true;
                ((SLLivePresenter) this.mPresenter).m4042k();
            }
            return false;
        } else if (!this.f4929a1) {
            return true;
        } else {
            showToast(R$string.fq_gift_res_update);
            return false;
        }
    }

    /* renamed from: m1 */
    public final void m17754m1() {
        m17799i(0);
        this.f4951g.m16300b();
    }

    /* renamed from: n0 */
    public final boolean m17749n0() {
        return SysConfigInfoManager.getInstance().isEnableBackgroundPlay();
    }

    /* renamed from: n1 */
    public final void m17747n1() {
        if (this.f4932b0 == null) {
            this.f4932b0 = LotteryDialog.m15418a(this.f4986o2, new C2045g1());
            this.f4932b0.show(getChildFragmentManager());
        } else {
            this.f5013v1 = new Bundle();
            this.f5013v1.putString(ConstantUtils.RESULT_ITEM, this.f4986o2);
            this.f4932b0.setArguments(this.f5013v1);
            showDialogFragment(this.f4932b0);
        }
        m17839f(1);
    }

    /* renamed from: o0 */
    public final boolean m17742o0() {
        return this.f4889Q0;
    }

    /* renamed from: o1 */
    public final void m17740o1() {
        if (this.f4976m0 == null) {
            this.f4976m0 = PKRankDialog.m15291a(this.f4986o2, new C2053i1());
            this.f4976m0.show(getChildFragmentManager());
            return;
        }
        this.f5013v1 = new Bundle();
        this.f5013v1.putString(ConstantUtils.RESULT_ID, this.f4986o2);
        this.f4976m0.setArguments(this.f5013v1);
        showDialogFragment(this.f4976m0);
    }

    /* renamed from: p0 */
    public final boolean m17735p0() {
        return this.f4953g1;
    }

    /* renamed from: p1 */
    public final void m17733p1() {
        if (this.f4988p0 == null) {
            this.f4988p0 = LiveEndEvaluationDialog.m15510a(this.f4986o2, this.f4990p2, this.f4994q2, this.f4970k2, this.f4998r2);
            this.f4988p0.show(getChildFragmentManager());
            return;
        }
        this.f5013v1 = new Bundle();
        this.f5013v1.putString("liveId", this.f4986o2);
        this.f5013v1.putString("liveCount", this.f4990p2);
        this.f5013v1.putString("chargeType", this.f4994q2);
        this.f5013v1.putLong("watchDuration", this.f4970k2);
        this.f5013v1.putString("ticketPrice", this.f4998r2);
        this.f4988p0.setArguments(this.f5013v1);
        showDialogFragment(this.f4988p0);
    }

    /* renamed from: q0 */
    public final boolean m17727q0() {
        ComponentsEntity componentsEntity = this.f4871L2;
        return (componentsEntity == null || !componentsEntity.isCacheLotteryComponents()) ? this.f5003t.m16604a() && this.f5003t.m16596b() : this.f5015w.m16604a() && this.f5015w.m16596b();
    }

    /* renamed from: q1 */
    public final void m17725q1() {
        this.f4947f.setChargeTypeTips(m17713s0(), this.f4998r2);
        if (SysConfigInfoManager.getInstance().isEnableRatingGuide() && m17713s0() && this.f5022x2) {
            this.f4947f.m16268a(this.mActivity);
        }
    }

    /* renamed from: r0 */
    public final boolean m17719r0() {
        LiveEntity liveEntity = this.f4851G2;
        return liveEntity != null && liveEntity.isPayLiveNeedBuyTicket();
    }

    /* renamed from: r1 */
    public final void m17717r1() {
        if (isConsumptionPermissionUserToLogin()) {
            boolean equals = TextUtils.equals(this.f4843E2, this.f4859I2.userId);
            boolean z = this.f4853H0 || this.f4849G0;
            PrivateMsgDialog privateMsgDialog = this.f4960i0;
            if (privateMsgDialog == null) {
                if (equals) {
                    this.f4960i0 = PrivateMsgDialog.m15227a(true, z);
                } else {
                    this.f4960i0 = PrivateMsgDialog.newInstance(z);
                }
                this.f4960i0.m15237a(this);
                this.f4960i0.show(getChildFragmentManager());
            } else if (!privateMsgDialog.isAdded()) {
                Bundle bundle = new Bundle();
                if (equals) {
                    bundle.putBoolean(PrivateMsgDialog.f7150S, true);
                }
                bundle.putInt(PrivateMsgDialog.f7147P, 1);
                bundle.putBoolean(PrivateMsgDialog.f7151T, z);
                this.f4960i0.setArguments(bundle);
                this.f4960i0.show(getChildFragmentManager());
            }
            MsgStatusEntity msgStatusEntity = new MsgStatusEntity();
            msgStatusEntity.appId = UserInfoManager.getInstance().getAppId();
            msgStatusEntity.userId = UserInfoManager.getInstance().getUserId();
            msgStatusEntity.readStatus = "1";
            DBUtils.m1566a(msgStatusEntity);
            m18128K1();
        }
    }

    /* renamed from: s */
    public final void m17715s(SocketMessageEvent.ResultData resultData) {
        String str = resultData.changeType;
        if (((str.hashCode() == 1559674578 && str.equals("speakLevel")) ? (char) 0 : (char) 65535) == 0) {
            this.f4881O0 = resultData.changeValue;
            final ChatEntity chatEntity = new ChatEntity();
            chatEntity.setMsgText(getString(R$string.fq_speak_level_tip_for_socket, this.f4881O0));
            chatEntity.setExpGrade(this.f4881O0);
            chatEntity.setMsgType(11);
            m17967a(new Runnable() { // from class: e.t.a.h.a.b.p2
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.this.m17875d(chatEntity);
                }
            });
        }
    }

    /* renamed from: s0 */
    public final boolean m17713s0() {
        LiveEntity liveEntity = this.f4851G2;
        return liveEntity != null && liveEntity.isPayLiveTicket();
    }

    /* renamed from: s1 */
    public final void m17711s1() {
        C2061k1 k1Var = new C2061k1();
        if (this.f4996r0 == null) {
            this.f4996r0 = QMInteractUserDialog.m15099a(this.f4986o2, this.f4843E2, k1Var);
            this.f4996r0.show(getChildFragmentManager());
        } else {
            this.f5013v1 = new Bundle();
            this.f5013v1.putString(ConstantUtils.RESULT_ID, this.f4986o2);
            this.f5013v1.putString(ConstantUtils.RESULT_ITEM, this.f4843E2);
            this.f4996r0.setArguments(this.f5013v1);
            this.f4996r0.m15102a((OnQMInteractCallback) k1Var);
            showDialogFragment(this.f4996r0);
        }
        SysConfigInfoManager.getInstance().setEnableQMInteractRedDot(false);
        m18128K1();
    }

    /* renamed from: t */
    public final void m18082S(SocketMessageEvent.ResultData resultData) {
        if (AppUtils.isEnableTurntable() && !m17727q0()) {
            m17965a(resultData.propUrl, resultData.boomMultiple, resultData.boomRemainTime, resultData.boomTotalTime, resultData.turntableType);
            LotteryDialog lotteryDialog = this.f4932b0;
            if (lotteryDialog != null && lotteryDialog.isResumed()) {
                this.f4932b0.m15381d(resultData.turntableType == 20);
            }
        }
    }

    /* renamed from: t0 */
    public final boolean m17706t0() {
        return this.f4849G0 || this.f4853H0;
    }

    /* renamed from: t1 */
    public final void m17704t1() {
        this.f4871L2 = CacheUtils.getLocalCacheRecommendComponents(this.f4911V2);
        ComponentsEntity componentsEntity = this.f4871L2;
        if (componentsEntity == null) {
            this.f5015w.setVisibility(8);
        } else if (componentsEntity.isCacheLotteryComponents()) {
            if (AppUtils.isEnableTurntable()) {
                this.f5015w.setVisibility(0);
                this.f5015w.m16603a(R$drawable.fq_ic_lottery);
                return;
            }
            this.f5015w.setVisibility(8);
        } else if (!TextUtils.isEmpty(this.f4871L2.imgUrl)) {
            this.f5015w.setVisibility(0);
            this.f5015w.m16598a(this.f4871L2.imgUrl);
        } else {
            this.f5015w.setVisibility(8);
        }
    }

    /* renamed from: u */
    public final void m17702u(SocketMessageEvent.ResultData resultData) {
        GiftItemEntity giftItemEntity = new GiftItemEntity();
        giftItemEntity.bigAnimType = ConstantUtils.BIG_ANIM_PROP_TYPE;
        giftItemEntity.duration = NumberUtils.string2int(resultData.duration);
        giftItemEntity.activeTime = NumberUtils.string2int(resultData.activeTime);
        GiftIndexEntity giftIndexEntity = this.f5021x1.get(resultData.propId);
        if (giftIndexEntity == null) {
            giftIndexEntity = new GiftIndexEntity();
            giftIndexEntity.sendIndex++;
            this.f4897S0 = false;
            this.f5021x1.put(resultData.propId, giftIndexEntity);
        } else if (giftIndexEntity.countDownStartTime == 0) {
            giftIndexEntity.sendIndex++;
            this.f4897S0 = false;
        } else if (System.currentTimeMillis() - giftIndexEntity.countDownStartTime > NumberUtils.formatMillisecond(giftItemEntity.activeTime)) {
            giftIndexEntity.sendIndex = 1;
            giftIndexEntity.countDownStartTime = 0L;
            this.f4897S0 = false;
        } else {
            giftIndexEntity.sendIndex++;
            this.f4897S0 = true;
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
            m17967a(new Runnable() { // from class: e.t.a.h.a.b.k0
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.this.m18190B0();
                }
            });
            WsManager fVar = this.f4922Y1;
            if (fVar != null) {
                fVar.m1050a(giftItemEntity);
            }
        }
        m17874d(giftItemEntity);
        m17837f(giftItemEntity);
        LogEventUtils.m1165b(this.f4839D2, giftItemEntity, resultData.giftNum, this.f4986o2, this.f4859I2.expGrade);
    }

    /* renamed from: u0 */
    public boolean m17700u0() {
        return this.f4899S2 == 1;
    }

    /* renamed from: u1 */
    public final void m17698u1() {
        m17799i(0);
        this.f4951g.m16303a(2);
        m18077T();
    }

    /* renamed from: v */
    public final void m17695v(SocketMessageEvent.ResultData resultData) {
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
                m17967a(new Runnable() { // from class: e.t.a.h.a.b.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        SLLiveFragment.this.m17846e(str2);
                    }
                });
            } else if (c == 1) {
                this.f4993q1 = true;
            }
        }
    }

    /* renamed from: v0 */
    public boolean m17693v0() {
        return this.f4899S2 == 2;
    }

    /* renamed from: v1 */
    public final void m17691v1() {
        m17799i(0);
        this.f4951g.m16303a(1);
    }

    /* renamed from: w */
    public final void m17688w(SocketMessageEvent.ResultData resultData) {
        synchronized (SLLiveFragment.class) {
            if (this.f4866K1 == null) {
                this.f4866K1 = new ConcurrentLinkedQueue<>();
            }
            if (this.f4866K1.size() == 9999) {
                this.f4866K1.poll();
            }
            this.f4866K1.offer(resultData);
            m17824g(10006);
        }
    }

    /* renamed from: w1 */
    public final void m17684w1() {
        AppUtils.startDialogService(this.mContext, KickDialogService.class);
    }

    /* renamed from: x */
    public final void m17681x(SocketMessageEvent.ResultData resultData) {
        if (resultData.isPriceProps()) {
            m17859d0(resultData);
        }
        if (TextUtils.equals(this.f4859I2.getUserId(), resultData.userId)) {
            m17702u(resultData);
        } else {
            m17675y(resultData);
        }
    }

    /* renamed from: x0 */
    public /* synthetic */ void m17679x0() {
        InputTextMsgForAudienceDialog a4Var;
        if (this.f4981n1) {
            if (AppUtils.isAudience(this.f4859I2.getRole()) && (a4Var = this.f4928a0) != null) {
                a4Var.m3451r();
            }
        } else if (this.f4977m1) {
            InputTextMsgForAudienceDialog a4Var2 = this.f4928a0;
            if (a4Var2 != null) {
                a4Var2.m3452q();
            }
        } else if (this.f4985o1) {
            InputTextMsgForAudienceDialog a4Var3 = this.f4928a0;
            if (a4Var3 != null) {
                a4Var3.m3470b(C5991i.m1484b(this.f4913W0));
            }
        } else {
            InputTextMsgForAudienceDialog a4Var4 = this.f4928a0;
            if (a4Var4 != null) {
                a4Var4.m3473b();
            }
        }
    }

    /* renamed from: x1 */
    public final void m17677x1() {
        m17723r();
        this.f4934b2 = Observable.m477e(10L, TimeUnit.SECONDS).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a(bindUntilEvent(FragmentEvent.DESTROY)).m494b(new Consumer() { // from class: e.t.a.h.a.b.u0
            @Override // p481f.p482a.p483a0.Consumer
            public final void accept(Object obj) {
                SLLiveFragment.this.m17969a((Long) obj);
            }
        });
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: y */
    public void mo2988y() {
        this.f5007u.setTaskBoxVisibility(8);
    }

    /* renamed from: y0 */
    public /* synthetic */ void m17673y0() {
        this.f4924Z.m15807E();
    }

    /* renamed from: y1 */
    public final void m17671y1() {
        AppUtils.startDialogService(this.mContext, TokenDialogService.class);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: z */
    public void mo2987z() {
        m18074T0();
    }

    /* renamed from: z0 */
    public /* synthetic */ void m17667z0() {
        this.f4924Z.m15807E();
    }

    /* renamed from: z1 */
    public final void m17665z1() {
        m18194A1();
        this.f4947f.setLiveAdBannerViewVisibility(true);
        this.f4875M2.set(288);
        ReSizeUtils.m1131a(this.f4931b.getChildAt(0));
        this.f4931b.setBackgroundResource(0);
        PKInfoView pKInfoView = this.f4824A;
        if (pKInfoView != null) {
            pKInfoView.m16127f();
        }
        this.f4949f1 = false;
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$a */
    /* loaded from: classes2.dex */
    public class C2014a extends SimpleLivePusherInfoCallback {
        public C2014a() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.OnLivePusherInfoCallback
        /* renamed from: a */
        public void mo4284a(View view) {
            if (!SLLiveFragment.this.f4925Z0) {
                ((SLLivePresenter) SLLiveFragment.this.mPresenter).m4079b(SLLiveFragment.this.f4843E2);
                SLLiveFragment.this.f4925Z0 = true;
            }
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleLivePusherInfoCallback, p067e.p304t.p305a.p316h.p325d.OnLivePusherInfoCallback
        /* renamed from: b */
        public void mo4255b(View view) {
            super.mo4255b(view);
            SLLiveFragment.this.m17733p1();
        }

        @Override // p067e.p304t.p305a.p316h.p325d.OnLivePusherInfoCallback
        /* renamed from: c */
        public void mo4281c(View view) {
            if (SLLiveFragment.this.f4918X1 != null) {
                if (TextUtils.equals(SLLiveFragment.this.f4918X1.type, "startLiveNotify")) {
                    ((SLLivePresenter) SLLiveFragment.this.mPresenter).m4037l(SLLiveFragment.this.f4918X1.forwardLiveId);
                }
                SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                sLLiveFragment.m17794i(sLLiveFragment.f4918X1.forwardLiveId);
            }
        }

        @Override // p067e.p304t.p305a.p316h.p325d.OnLivePusherInfoCallback
        /* renamed from: d */
        public void mo4280d(View view) {
            if (SLLiveFragment.this.f4914W1 != null) {
                String str = SLLiveFragment.this.f4914W1.sysNoticeType;
                char c = 65535;
                switch (str.hashCode()) {
                    case -1603387347:
                        if (str.equals("openNobilityBroadcast")) {
                            c = 2;
                            break;
                        }
                        break;
                    case -941691210:
                        if (str.equals("universalBroadcast")) {
                            c = 1;
                            break;
                        }
                        break;
                    case -370196576:
                        if (str.equals("generalFlutterScreen")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 395254178:
                        if (str.equals("nobilityTrumpetBroadcast")) {
                            c = 0;
                            break;
                        }
                        break;
                }
                if (c == 0) {
                    SLLiveFragment.this.m18134J1();
                } else if (c == 1) {
                    SLLiveFragment.this.m18161F1();
                } else if (c == 2) {
                    SLLiveFragment.this.m18111N0();
                } else if (c == 3) {
                    SLLiveFragment.this.m18051Y();
                }
            }
        }

        @Override // p067e.p304t.p305a.p316h.p325d.OnLivePusherInfoCallback
        /* renamed from: e */
        public void mo4279e(View view) {
            SLLiveFragment sLLiveFragment = SLLiveFragment.this;
            sLLiveFragment.m17794i(sLLiveFragment.f4827A2);
        }

        @Override // p067e.p304t.p305a.p316h.p325d.OnLivePusherInfoCallback
        /* renamed from: f */
        public void mo4278f(View view) {
            SLLiveFragment sLLiveFragment = SLLiveFragment.this;
            sLLiveFragment.m17794i(sLLiveFragment.f5030z2);
        }

        @Override // p067e.p304t.p305a.p316h.p325d.OnLivePusherInfoCallback
        /* renamed from: g */
        public void mo4277g(View view) {
            ComponentsEntity localCacheComponentsByGameId;
            if (!TextUtils.isEmpty(SLLiveFragment.this.f4919X2) && (localCacheComponentsByGameId = CacheUtils.getLocalCacheComponentsByGameId(SLLiveFragment.this.f4919X2)) != null) {
                SLLiveFragment.this.m17951a(true, localCacheComponentsByGameId);
            }
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleLivePusherInfoCallback, p067e.p304t.p305a.p316h.p325d.OnLivePusherInfoCallback
        /* renamed from: h */
        public void mo4254h(View view) {
            super.mo4254h(view);
            SLLiveFragment.this.m17780j1();
        }

        @Override // p067e.p304t.p305a.p316h.p325d.OnLivePusherInfoCallback
        /* renamed from: i */
        public void mo4276i(View view) {
            SLLiveFragment sLLiveFragment = SLLiveFragment.this;
            sLLiveFragment.m18033a(view, sLLiveFragment.f4843E2);
        }

        @Override // p067e.p304t.p305a.p316h.p325d.OnLivePusherInfoCallback
        /* renamed from: a */
        public void mo4282a(UserEntity userEntity) {
            SLLiveFragment.this.m18015a(userEntity);
        }

        @Override // p067e.p304t.p305a.p316h.p325d.OnLivePusherInfoCallback
        /* renamed from: a */
        public void mo4283a(BannerEntity bannerEntity) {
            SLLiveFragment.this.m17933b(bannerEntity);
        }

        @Override // p067e.p304t.p305a.p316h.p325d.OnLivePusherInfoCallback
        /* renamed from: a */
        public void mo4285a() {
            SLLiveFragment.this.m18148H1();
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleLivePusherInfoCallback, p067e.p304t.p305a.p316h.p325d.OnLivePusherInfoCallback
        /* renamed from: a */
        public void mo4256a(GuardItemEntity guardItemEntity) {
            super.mo4256a(guardItemEntity);
            SLLiveFragment.this.m17873d(guardItemEntity);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$i */
    /* loaded from: classes2.dex */
    public class C2051i implements TaskBoxView.AbstractC2385b {
        public C2051i() {
        }

        @Override // com.slzhibo.library.p018ui.view.custom.TaskBoxView.AbstractC2385b
        /* renamed from: a */
        public void mo16085a() {
            if (SLLiveFragment.this.isConsumptionPermissionUserToLogin() && SLLiveFragment.this.f4920Y != null && !SLLiveFragment.this.f4920Y.isAdded()) {
                SLLiveFragment.this.f4920Y.show(SLLiveFragment.this.getChildFragmentManager());
            }
        }

        @Override // com.slzhibo.library.p018ui.view.custom.TaskBoxView.AbstractC2385b
        /* renamed from: b */
        public void mo16083b(TaskBoxEntity taskBoxEntity) {
            SLLiveFragment.this.f4920Y.m14970d(taskBoxEntity);
        }

        @Override // com.slzhibo.library.p018ui.view.custom.TaskBoxView.AbstractC2385b
        /* renamed from: a */
        public void mo16084a(TaskBoxEntity taskBoxEntity) {
            if (SLLiveFragment.this.f4853H0) {
                SLLiveFragment.this.f5007u.m16396q();
                SLLiveFragment.this.f4837D0 = true;
                return;
            }
            SLLiveFragment.this.f4837D0 = false;
            if (SLLiveFragment.this.m17735p0()) {
                ((SLLivePresenter) SLLiveFragment.this.mPresenter).m4107a(taskBoxEntity);
            }
        }
    }

    /* renamed from: P */
    public final void m18100P() {
        final SocketMessageEvent.ResultData poll;
        if (this.f4882O1.get() && (poll = this.f4854H1.poll()) != null) {
            this.f4882O1.set(false);
            this.f4914W1 = poll;
            m17967a(new Runnable() { // from class: e.t.a.h.a.b.o0
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.this.m18106O(poll);
                }
            });
        }
    }

    /* renamed from: a0 */
    public /* synthetic */ void m17942a0(SocketMessageEvent.ResultData resultData) {
        this.f4947f.setAnchorContribution(AppUtils.formatContributionValue(resultData));
    }

    /* renamed from: d0 */
    public final void m17859d0(final SocketMessageEvent.ResultData resultData) {
        if (resultData != null) {
            m17967a(new Runnable() { // from class: e.t.a.h.a.b.m0
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.this.m17942a0(resultData);
                }
            });
        }
    }

    /* renamed from: h */
    public final void m17808h(SocketMessageEvent.ResultData resultData) {
        this.f4845F0 = false;
        this.f4849G0 = false;
        this.f4853H0 = false;
        if (!resultData.isEnterHideBoolean()) {
            synchronized (SLLiveFragment.class) {
                if (this.f4830B1 == null) {
                    this.f4830B1 = new ConcurrentLinkedQueue<>();
                }
                if (this.f4830B1.size() == 9999) {
                    this.f4830B1.poll();
                }
                this.f4830B1.offer(resultData);
                m17824g(10002);
            }
            if (resultData.isEnterGuardType() || AppUtils.hasCar(resultData.carId)) {
                synchronized (SLLiveFragment.class) {
                    if (this.f4834C1 == null) {
                        this.f4834C1 = new ConcurrentLinkedQueue<>();
                    }
                    if (this.f4834C1.size() == 9999) {
                        this.f4834C1.poll();
                    }
                    this.f4834C1.offer(resultData);
                    m17824g(10003);
                }
            }
            if (!resultData.isHighNobility()) {
                return;
            }
            if (TextUtils.equals(this.f4859I2.getUserId(), resultData.userId) || resultData.isPlayNobilityEnterAnim()) {
                this.f4995r.m16360b(resultData);
            }
        } else if (TextUtils.equals(resultData.userId, this.f4859I2.getUserId())) {
            showToast(R$string.fq_hide_enter_live);
            this.f4863J2 = resultData.nobilityType;
            UserInfoManager.getInstance().setNobilityType(this.f4863J2);
        }
    }

    /* renamed from: i */
    public final void m17794i(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (TextUtils.equals(str, this.f4986o2)) {
                showToast(R$string.fq_already_in_room);
                return;
            }
            LiveEntity liveEntity = new LiveEntity();
            liveEntity.liveId = str;
            m18023a(liveEntity, "2");
        }
    }

    /* renamed from: j */
    public final void m17784j(String str) {
        this.f4955h.setLiveTitle(str);
    }

    /* renamed from: k */
    public final void m17775k(String str) {
        AppUtils.startDialogService(this.mContext, KickDialogService.class, str);
    }

    /* renamed from: l */
    public final void m17769l(final SocketMessageEvent.ResultData resultData) {
        m17967a(new Runnable() { // from class: e.t.a.h.a.b.n0
            @Override // java.lang.Runnable
            public final void run() {
                SLLiveFragment.this.m18132K(resultData);
            }
        });
    }

    /* renamed from: m */
    public final void m17760m(SocketMessageEvent.ResultData resultData) {
        if (!resultData.isScoreGift()) {
            m17859d0(resultData);
        }
        UserEntity userEntity = this.f4859I2;
        if (userEntity == null || !TextUtils.equals(userEntity.getUserId(), resultData.userId)) {
            m17881c0(resultData);
            return;
        }
        m17907b0(resultData);
        m17967a((Runnable) new RunnableC2019a1(resultData));
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: n */
    public void mo2990n() {
        this.f4925Z0 = false;
    }

    /* renamed from: o */
    public final void m17745o(SocketMessageEvent.ResultData resultData) {
        synchronized (SLLiveFragment.class) {
            if (this.f4870L1 == null) {
                this.f4870L1 = new ConcurrentLinkedQueue<>();
            }
            if (this.f4870L1.size() == 9999) {
                this.f4870L1.poll();
            }
            this.f4870L1.offer(resultData);
            m17824g(ConstantUtils.INTIMATE_TASK_NOTICE);
        }
    }

    /* renamed from: p */
    public final void m17738p(SocketMessageEvent.ResultData resultData) {
        if (TextUtils.equals(this.f4843E2, resultData.userId)) {
            resultData.userName = getString(R$string.fq_anchor);
        }
        m18017a(resultData, resultData.userName, 9);
        if (TextUtils.equals(this.f4859I2.getUserId(), resultData.targetId)) {
            m17775k(resultData.tipsText);
            this.f4930a2.post(new RunnableC2115z0());
        }
    }

    /* renamed from: q */
    public final void m18093Q(SocketMessageEvent.ResultData resultData) {
        if (AppUtils.isAnchor(resultData.role)) {
            this.f5005t1 = false;
            LiveEndEntity liveEndEntity = resultData.lastLiveData;
            if (liveEndEntity == null) {
                liveEndEntity = new LiveEndEntity();
            }
            this.f4835C2 = liveEndEntity;
            LiveEndEntity liveEndEntity2 = this.f4835C2;
            String str = liveEndEntity2.appId;
            String str2 = liveEndEntity2.openId;
            AnchorEntity anchorEntity = this.f4839D2;
            liveEndEntity2.userId = anchorEntity.userId;
            liveEndEntity2.nickname = anchorEntity.nickname;
            liveEndEntity2.avatar = anchorEntity.avatar;
            liveEndEntity2.expGrade = anchorEntity.expGrade;
            liveEndEntity2.liveId = anchorEntity.liveId;
            liveEndEntity2.sex = anchorEntity.sex;
            liveEndEntity2.appId = str;
            liveEndEntity2.openId = str2;
            m17689w();
            ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue = this.f4870L1;
            if (concurrentLinkedQueue != null) {
                concurrentLinkedQueue.clear();
            }
            if (this.f4949f1) {
                m17665z1();
            }
            if (m17713s0() && m17735p0()) {
                m18053X0();
                if (DBUtils.m1529e(this.f4986o2, this.f4990p2)) {
                    m17733p1();
                } else {
                    dismissDialogFragment(this.f4988p0);
                }
                DBUtils.m1554a(this.f4986o2, this.f4990p2);
            }
            m17908b0();
            m18102O1();
            this.f4970k2 = 0L;
        }
    }

    /* renamed from: r */
    public final void m17723r() {
        Disposable bVar = this.f4934b2;
        if (bVar != null && !bVar.isDisposed()) {
            this.f4934b2.dispose();
            this.f4934b2 = null;
        }
    }

    /* renamed from: y */
    public final void m17675y(SocketMessageEvent.ResultData resultData) {
        long currentTimeMillis = System.currentTimeMillis();
        GiftItemEntity giftItemEntity = new GiftItemEntity();
        giftItemEntity.bigAnimType = ConstantUtils.BIG_ANIM_PROP_TYPE;
        giftItemEntity.animalUrl = resultData.animalUrl;
        giftItemEntity.duration = NumberUtils.string2int(resultData.duration);
        giftItemEntity.activeTime = NumberUtils.string2int(resultData.activeTime);
        if (!this.f5029z1.containsKey(resultData.userId)) {
            HashMap hashMap = new HashMap(8);
            GiftIndexEntity giftIndexEntity = new GiftIndexEntity();
            giftIndexEntity.createTime = currentTimeMillis;
            giftIndexEntity.sendIndex = 1;
            hashMap.put(resultData.propId, giftIndexEntity);
            this.f5029z1.put(resultData.userId, hashMap);
            giftItemEntity.sendIndex = giftIndexEntity.sendIndex;
        } else {
            Map<String, GiftIndexEntity> map = this.f5029z1.get(resultData.userId);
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
        m17853e(giftItemEntity);
        if (giftItemEntity.isBigProp()) {
            WsManager fVar = this.f4922Y1;
            if (fVar != null) {
                fVar.m1038b(giftItemEntity);
            }
            m18017a(resultData, AppUtils.appendGiftStringWithIndex(giftItemEntity), 1);
        } else {
            int i = giftItemEntity.sendIndex;
            if (i == 1) {
                m18017a(resultData, AppUtils.appendGiftStringNoIndex(giftItemEntity), 1);
            } else if (i != 0 && i % 10 == 0) {
                m18017a(resultData, AppUtils.appendGiftStringWithIndex(giftItemEntity), 1);
            }
        }
        m18095P1();
    }

    /* renamed from: z */
    public final void m17669z(SocketMessageEvent.ResultData resultData) {
        if (TextUtils.equals(this.f4859I2.getUserId(), resultData.targetId)) {
            this.f4977m1 = true;
            if (!this.f4981n1 && this.f4928a0 != null) {
                m17967a(new Runnable() { // from class: e.t.a.h.a.b.r0
                    @Override // java.lang.Runnable
                    public final void run() {
                        SLLiveFragment.this.m18177D0();
                    }
                });
            }
        }
        m18017a(resultData, resultData.userName, 4);
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$l2 */
    /* loaded from: classes2.dex */
    public class C2067l2 extends SimpleUserCardCallback {

        /* renamed from: a */
        public String f5109a;

        /* renamed from: b */
        public String f5110b;

        /* renamed from: c */
        public int f5111c;

        /* renamed from: d */
        public boolean f5112d;

        /* renamed from: e */
        public boolean f5113e;

        /* renamed from: f */
        public boolean f5114f;

        /* renamed from: g */
        public boolean f5115g;

        /* renamed from: h */
        public boolean f5116h;

        public C2067l2(String str, boolean z) {
            this.f5116h = false;
            this.f5109a = str;
            this.f5116h = z;
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleUserCardCallback, p067e.p304t.p305a.p316h.p325d.OnUserCardCallback
        /* renamed from: a */
        public void mo4236a() {
            super.mo4236a();
            if (this.f5116h) {
                SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                sLLiveFragment.dismissDialogFragment(sLLiveFragment.f4912W);
                SLLiveFragment sLLiveFragment2 = SLLiveFragment.this;
                sLLiveFragment2.dismissDialogFragment(sLLiveFragment2.f4916X);
                SLLiveFragment sLLiveFragment3 = SLLiveFragment.this;
                sLLiveFragment3.m17873d(sLLiveFragment3.f4855H2);
            }
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleUserCardCallback, p067e.p304t.p305a.p316h.p325d.OnUserCardCallback
        /* renamed from: b */
        public void mo4230b(View view) {
            super.mo4230b(view);
            if (this.f5116h) {
                SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                sLLiveFragment.dismissDialogFragment(sLLiveFragment.f4912W);
                SLLiveFragment sLLiveFragment2 = SLLiveFragment.this;
                sLLiveFragment2.dismissDialogFragment(sLLiveFragment2.f4916X);
                SLLiveFragment.this.f4954g2.m1287h();
                return;
            }
            SLLiveFragment.this.m18038a(this.f5111c, this.f5112d, this.f5113e, this.f5114f, this.f5115g, this.f5110b, this.f5109a);
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleUserCardCallback, p067e.p304t.p305a.p316h.p325d.OnUserCardCallback
        /* renamed from: c */
        public void mo4228c(View view) {
            super.mo4228c(view);
            if (this.f5116h) {
                SLLiveFragment.this.m18033a(view, this.f5109a);
            }
        }

        public C2067l2(String str, String str2, int i, boolean z, boolean z2, boolean z3, boolean z4) {
            this.f5116h = false;
            this.f5109a = str;
            this.f5110b = str2;
            this.f5111c = i;
            this.f5112d = z;
            this.f5113e = z2;
            this.f5114f = z3;
            this.f5115g = z4;
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleUserCardCallback, p067e.p304t.p305a.p316h.p325d.OnUserCardCallback
        /* renamed from: a */
        public void mo4235a(View view) {
            super.mo4235a(view);
            SLLiveFragment.this.m18148H1();
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleUserCardCallback, p067e.p304t.p305a.p316h.p325d.OnUserCardCallback
        /* renamed from: b */
        public void mo4229b(AnchorEntity anchorEntity) {
            super.mo4229b(anchorEntity);
            SLLiveFragment.this.m17934b(anchorEntity);
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleUserCardCallback, p067e.p304t.p305a.p316h.p325d.OnUserCardCallback
        /* renamed from: a */
        public void mo4231a(UserEntity userEntity, String str) {
            super.mo4231a(userEntity, str);
            SLLiveFragment.this.m18014a(userEntity, str);
        }
    }

    /* renamed from: T */
    public final void m18077T() {
        m18056X();
        LivePusherInfoView livePusherInfoView = this.f4947f;
        if (livePusherInfoView != null) {
            livePusherInfoView.m16252b();
        }
        ComponentsWebViewDialog u3Var = this.f4972l0;
        if (u3Var != null && u3Var.isShowing()) {
            this.f4972l0.dismiss();
        }
        HdLotteryDrawingDialog z3Var = this.f4980n0;
        if (z3Var != null && z3Var.isShowing()) {
            this.f4980n0.dismiss();
        }
        m18061W();
        m17944a(this.f4924Z, this.f4920Y, this.f4932b0, this.f4936c0, this.f4940d0, this.f4944e0, this.f4948f0, this.f4952g0, this.f4956h0, this.f4960i0, this.f4964j0, this.f4968k0, this.f4976m0, this.f4984o0, this.f4992q0, this.f4996r0, this.f5004t0, this.f5000s0, this.f5008u0, this.f5012v0, this.f5016w0, this.f5020x0, this.f5024y0, this.f5028z0, this.f4825A0, this.f4829B0, this.f4833C0);
        LivePusherInfoView livePusherInfoView2 = this.f4947f;
        if (livePusherInfoView2 != null) {
            livePusherInfoView2.m16274a();
        }
        LYCommandView lYCommandView = this.f4884P;
        if (lYCommandView != null) {
            lYCommandView.m16493b();
        }
        LYControlWindowView lYControlWindowView = this.f4876N;
        if (lYControlWindowView != null) {
            lYControlWindowView.setVisibility(4);
        }
    }

    /* renamed from: W */
    public final void m18061W() {
        InputTextMsgForAudienceDialog a4Var = this.f4928a0;
        if (a4Var != null && a4Var.isShowing()) {
            this.f4928a0.dismiss();
        }
    }

    /* renamed from: j */
    public final void m17787j(SocketMessageEvent.ResultData resultData) {
        synchronized (SLLiveFragment.class) {
            if (this.f4862J1 == null) {
                this.f4862J1 = new ConcurrentLinkedQueue<>();
            }
            if (this.f4862J1.size() == 9999) {
                this.f4862J1.poll();
            }
            this.f4862J1.offer(resultData);
        }
        m17824g(ConstantUtils.GAME_NOTICE);
    }

    /* renamed from: k */
    public final void m17778k(SocketMessageEvent.ResultData resultData) {
        ChatEntity chatEntity = new ChatEntity();
        chatEntity.setMsgSendName(resultData.userName);
        chatEntity.setMsgText(getString(R$string.fq_giftbox_tips));
        chatEntity.setMsgType(13);
        chatEntity.setTargetName(resultData.presenterName);
        chatEntity.setPropId(resultData.propId);
        chatEntity.setPropName(resultData.propName);
        chatEntity.setPropNum(resultData.propNum);
        m18030a(chatEntity);
    }

    /* renamed from: l */
    public final void m17765l(boolean z) {
        boolean v0 = m17693v0();
        if (isConsumptionPermissionUserToLogin()) {
            if (m17742o0()) {
                showToast(v0 ? R$string.fq_yy_live_end_start_link_tips_2 : R$string.fq_yy_live_end_start_link_tips);
            } else if (this.f4949f1) {
                showToast(R$string.fq_yy_pk_enable_tips);
            } else if (!this.f4993q1 || this.f4895R2) {
                C2079o1 o1Var = new C2079o1();
                int currentLinkMode = this.f4852H.getCurrentLinkMode();
                if (this.f5008u0 == null) {
                    this.f5008u0 = YYLinkSendApplyDialog.m14738a(this.f4839D2, currentLinkMode, v0, this.f4895R2, z, o1Var);
                    this.f5008u0.show(getChildFragmentManager());
                    return;
                }
                this.f5013v1 = new Bundle();
                this.f5013v1.putInt(ConstantUtils.RESULT_COUNT, currentLinkMode);
                this.f5013v1.putBoolean(ConstantUtils.RESULT_FLAG, v0);
                this.f5013v1.putBoolean(ConstantUtils.RESULT_ENTER_SOURCE, this.f4895R2);
                this.f5013v1.putBoolean(ConstantUtils.RESULT_FLAG_VAR, z);
                this.f5013v1.putParcelable(ConstantUtils.RESULT_ITEM, this.f4839D2);
                this.f5008u0.setArguments(this.f5013v1);
                this.f5008u0.m14731a(o1Var);
                showDialogFragment(this.f5008u0);
            } else {
                showToast(R$string.fq_yy_pk_ban_group_code_tips);
            }
        }
    }

    /* renamed from: n */
    public final void m17752n(SocketMessageEvent.ResultData resultData) {
        synchronized (SLLiveFragment.class) {
            if (this.f4846F1 == null) {
                this.f4846F1 = new ConcurrentLinkedQueue<>();
            }
            if (this.f4846F1.size() == 9999) {
                this.f4846F1.poll();
            }
            this.f4846F1.offer(resultData);
        }
        m17824g(10004);
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$a0 */
    /* loaded from: classes2.dex */
    public class RunnableC2015a0 implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ SocketMessageEvent.ResultData f5032b;

        /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$a0$a */
        /* loaded from: classes2.dex */
        public class C2016a implements ResultCallBack<Object> {
            public C2016a() {
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                SLLiveFragment.this.f4958h2.mo17654u();
            }
        }

        public RunnableC2015a0(SocketMessageEvent.ResultData resultData) {
            this.f5032b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SLLiveFragment.this.f4958h2 != null) {
                ((SLLivePresenter) SLLiveFragment.this.mPresenter).m4114a(4L, new C2016a());
            }
            if (!this.f5032b.isNeedBuyTicket()) {
                SLLiveFragment.this.m17725q1();
                return;
            }
            SLLiveFragment sLLiveFragment = SLLiveFragment.this;
            sLLiveFragment.f4992q0 = PayLiveTipsDialog.m15248a(this.f5032b.freeWatchTime, AppUtils.formatMoneyUnitStr(sLLiveFragment.mContext, SLLiveFragment.this.f4998r2, false), new C2017b());
            SLLiveFragment.this.f4992q0.show(SLLiveFragment.this.getChildFragmentManager());
            SLLiveFragment.this.f5018w2 = true;
        }

        /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$a0$b */
        /* loaded from: classes2.dex */
        public class C2017b extends SimplePayLiveCallback {

            /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$a0$b$a */
            /* loaded from: classes2.dex */
            public class C2018a implements ResultCallBack<MyAccountEntity> {

                /* renamed from: a */
                public final /* synthetic */ View f5036a;

                public C2018a(View view) {
                    this.f5036a = view;
                }

                /* renamed from: a */
                public void onSuccess(MyAccountEntity myAccountEntity) {
                    this.f5036a.setEnabled(true);
                    DBUtils.m1552a(SLLiveFragment.this.f4986o2, SLLiveFragment.this.f4990p2, String.valueOf(System.currentTimeMillis()));
                    SLLiveFragment.this.showToast(R$string.fq_pay_live_ticket_verification_toast);
                    SLLiveFragment.this.m17766l(myAccountEntity.getAccountBalance());
                    SLLiveFragment.this.f4937c1 = false;
                    SLLiveFragment.this.m17725q1();
                    SLLiveFragment.this.m18053X0();
                }

                @Override // com.slzhibo.library.http.ResultCallBack
                public void onError(int i, String str) {
                    this.f5036a.setEnabled(true);
                    if (i == 300006) {
                        AppUtils.onRechargeListener(SLLiveFragment.this.mContext);
                    }
                }
            }

            public C2017b() {
            }

            @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimplePayLiveCallback, p067e.p304t.p305a.p316h.p325d.OnPayLiveCallback
            /* renamed from: a */
            public void mo4245a(View view) {
                super.mo4245a(view);
                SLLiveFragment.this.f5018w2 = false;
                if (SLLiveFragment.this.isConsumptionPermissionUser()) {
                    view.setEnabled(false);
                    ((SLLivePresenter) SLLiveFragment.this.mPresenter).m4100a(SLLiveFragment.this.f4986o2, new C2018a(view));
                    return;
                }
                AppUtils.onLoginListener(SLLiveFragment.this.mContext);
            }

            @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimplePayLiveCallback, p067e.p304t.p305a.p316h.p325d.OnPayLiveCallback
            /* renamed from: b */
            public void mo4243b() {
                super.mo4243b();
                SLLiveFragment.this.f5018w2 = false;
                SLLiveFragment.this.m18085R0();
            }

            @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimplePayLiveCallback, p067e.p304t.p305a.p316h.p325d.OnPayLiveCallback
            /* renamed from: a */
            public void mo4246a() {
                super.mo4246a();
                SLLiveFragment.this.f5018w2 = false;
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$z1 */
    /* loaded from: classes2.dex */
    public class C2116z1 implements OnPkViewListener {

        /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$z1$a */
        /* loaded from: classes2.dex */
        public class C2117a implements Consumer<Long> {
            public C2117a() {
            }

            /* renamed from: a */
            public void accept(Long l) throws Exception {
                if (SLLiveFragment.this.f4875M2.get() != 281 || SLLiveFragment.this.f4875M2.get() != 288) {
                    ((SLLivePresenter) SLLiveFragment.this.mPresenter).m4093a(SLLiveFragment.this.f4986o2, SLLiveFragment.this.f4982n2.isPKEnd(), true);
                }
            }
        }

        public C2116z1() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.OnPkViewListener
        /* renamed from: a */
        public void mo4273a(View view) {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.OnPkViewListener
        /* renamed from: a */
        public void mo4271a(String str, View view) {
            if (SLLiveFragment.this.isConsumptionPermissionUserToLogin()) {
                ((SLLivePresenter) SLLiveFragment.this.mPresenter).m4102a(str, 1);
                SLLiveFragment.this.showToast(R$string.fq_text_attention_success);
                DBUtils.m1551a(str, true);
                view.setVisibility(4);
            }
        }

        @Override // p067e.p304t.p305a.p316h.p325d.OnPkViewListener
        /* renamed from: b */
        public void mo4270b() {
            SLLiveFragment.this.m17740o1();
        }

        @Override // p067e.p304t.p305a.p316h.p325d.OnPkViewListener
        /* renamed from: a */
        public void mo4272a(String str) {
            SLLiveFragment.this.m17794i(str);
        }

        @Override // p067e.p304t.p305a.p316h.p325d.OnPkViewListener
        /* renamed from: a */
        public void mo4274a() {
            SLLiveFragment.this.f4942d2 = Observable.m485c(30L, TimeUnit.SECONDS, AndroidSchedulers.m453a()).m494b(new C2117a());
            ((SLLivePresenter) SLLiveFragment.this.mPresenter).m4080b(SLLiveFragment.this.f4942d2);
        }
    }

    /* renamed from: X */
    public final void m18056X() {
        m17944a(this.f4896S, this.f4900T, this.f4904U, this.f4908V, this.f4916X, this.f4912W);
    }

    /* renamed from: Y */
    public /* synthetic */ void m18050Y(SocketMessageEvent.ResultData resultData) {
        if (!m17742o0()) {
            m18194A1();
            m17953a(resultData.anchorALiveId, resultData.anchorAFP, resultData.anchorAPopularity, resultData.anchorAAssists, resultData.anchorBLiveId, resultData.anchorBFP, resultData.anchorBPopularity, resultData.anchorBAssists, false);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: e */
    public void mo2994e(int i, String str) {
        if (!AppUtils.isTokenInvalidErrorCode(i)) {
            if (AppUtils.isNoEnterLivePermissionErrorCode(i)) {
                m17816g(str);
            } else if (AppUtils.isKickOutErrorCode(i)) {
                m17684w1();
                m18085R0();
            } else {
                m18085R0();
            }
        }
    }

    /* renamed from: f */
    public /* synthetic */ void m17831f(Object obj) {
        m17812g1();
    }

    /* renamed from: g */
    public /* synthetic */ void m17817g(Object obj) {
        m17826f1();
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$n1 */
    /* loaded from: classes2.dex */
    public class C2074n1 extends SimpleQMInteractCallback {

        /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$n1$a */
        /* loaded from: classes2.dex */
        public class C2075a implements ResultCallBack<QMInteractTaskEntity> {
            public C2075a() {
            }

            /* renamed from: a */
            public void onSuccess(QMInteractTaskEntity qMInteractTaskEntity) {
                SLLiveFragment.this.showToast(R$string.fq_qm_start_task_wait_tips);
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                sLLiveFragment.dismissDialogFragment(sLLiveFragment.f5000s0);
                SLLiveFragment.this.m17711s1();
            }
        }

        /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$n1$b */
        /* loaded from: classes2.dex */
        public class C2076b implements ResultCallBack<MyAccountEntity> {

            /* renamed from: a */
            public final /* synthetic */ GiftDownloadItemEntity f5132a;

            public C2076b(GiftDownloadItemEntity giftDownloadItemEntity) {
                this.f5132a = giftDownloadItemEntity;
            }

            /* renamed from: a */
            public void onSuccess(MyAccountEntity myAccountEntity) {
                SLLiveFragment.this.m18029a(this.f5132a);
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                SLLiveFragment.this.showToast(R$string.fq_userover_loading_fail);
            }
        }

        public C2074n1() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleQMInteractCallback, p067e.p304t.p305a.p316h.p325d.OnQMInteractCallback
        /* renamed from: a */
        public void mo4242a() {
            super.mo4242a();
            if (SLLiveFragment.this.m17742o0()) {
                SLLiveFragment.this.showToast(R$string.fq_qm_live_end_start_task_tips);
            } else if (SLLiveFragment.this.f5007u.m16408h()) {
                SLLiveFragment.this.showToast(R$string.fq_qm_start_task_wait_tips);
            } else {
                ((SLLivePresenter) SLLiveFragment.this.mPresenter).m4062d(SLLiveFragment.this.f4986o2, new C2075a());
            }
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleQMInteractCallback, p067e.p304t.p305a.p316h.p325d.OnQMInteractCallback
        /* renamed from: a */
        public void mo4241a(GiftDownloadItemEntity giftDownloadItemEntity) {
            super.mo4241a(giftDownloadItemEntity);
            if (!SLLiveFragment.this.isConsumptionPermissionUserToLogin() || !SLLiveFragment.this.m17756m0()) {
                return;
            }
            if (SLLiveFragment.this.f4937c1) {
                SLLiveFragment.this.f4937c1 = false;
                ((SLLivePresenter) SLLiveFragment.this.mPresenter).m4091a(true, (ResultCallBack<MyAccountEntity>) new C2076b(giftDownloadItemEntity));
                return;
            }
            SLLiveFragment.this.m18029a(giftDownloadItemEntity);
        }
    }

    /* renamed from: J */
    public /* synthetic */ void m18138J(SocketMessageEvent.ResultData resultData) {
        if (TextUtils.equals(resultData.sysNoticeType, "msgBroadcastGame")) {
            this.f4947f.setGameNoticeAnim(resultData, this.f4961i1);
        } else if (TextUtils.equals(resultData.sysNoticeType, "assistKing")) {
            this.f4947f.setPkAssistNoticeAnim(resultData, this.f4961i1);
        }
    }

    /* renamed from: d */
    public /* synthetic */ void m17864d(Object obj) {
        if (this.f4895R2) {
            showLinkUserDisconnectLinkDialog(new p067e.slzhibo.library.ui.activity.live.SLLiveFragment(this));
        } else {
            m18085R0();
        }
    }

    /* renamed from: f */
    public final void m17839f(int i) {
        if (!AppUtils.isConsumptionPermissionUser()) {
            this.f4937c1 = false;
            this.f4941d1 = false;
            this.f4869L0 = 0.0d;
            this.f4873M0 = 0.0d;
            GiftBackpackDialog giftBackpackDialog = this.f4924Z;
            if (giftBackpackDialog != null) {
                giftBackpackDialog.m15792b(this.f4869L0);
                this.f4924Z.m15786c(this.f4873M0);
            }
            LotteryDialog lotteryDialog = this.f4932b0;
            if (lotteryDialog != null) {
                lotteryDialog.m15435a(this.f4869L0);
            }
        } else if (i == 0) {
            if (this.f4937c1) {
                this.f4937c1 = false;
                this.f4924Z.m15791b(R$string.fq_userover_loading);
                ((SLLivePresenter) this.mPresenter).m4031o();
            } else if (this.f4933b1) {
                this.f4924Z.m15791b(R$string.fq_userover_loading);
                ((SLLivePresenter) this.mPresenter).m4031o();
            }
        } else if (i != 1) {
        } else {
            if (this.f4941d1) {
                this.f4941d1 = false;
                this.f4932b0.m15396c(R$string.fq_userover_loading);
                ((SLLivePresenter) this.mPresenter).m4031o();
            } else if (this.f4933b1) {
                this.f4932b0.m15396c(R$string.fq_userover_loading);
                ((SLLivePresenter) this.mPresenter).m4031o();
            }
        }
    }

    /* renamed from: g */
    public final void m17822g(final SocketMessageEvent.ResultData resultData) {
        char c;
        m17859d0(resultData);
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
            if (m17693v0()) {
                this.f4852H.m16014b(resultData.userId, resultData.guardType);
            }
            m17967a(new Runnable() { // from class: e.t.a.h.a.b.w0
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.this.m18159G(resultData);
                }
            });
            m18019a(resultData, ConstantUtils.BIG_ANIM_OPEN_GUARD_TYPE);
            this.f4995r.m16373a(resultData);
        } else if (c == 1) {
            if (TextUtils.equals(this.f4859I2.getUserId(), resultData.userId)) {
                ((SLLivePresenter) this.mPresenter).m4033n();
                m17967a(new Runnable() { // from class: e.t.a.h.a.b.s2
                    @Override // java.lang.Runnable
                    public final void run() {
                        SLLiveFragment.this.m17673y0();
                    }
                });
                this.f4863J2 = resultData.nobilityType;
                UserInfoManager.getInstance().setNobilityType(this.f4863J2);
            }
            if (m17693v0()) {
                this.f4852H.m16029a(resultData.userId, resultData.nobilityType);
            }
            m17967a(new Runnable() { // from class: e.t.a.h.a.b.d1
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.this.m18152H(resultData);
                }
            });
            if (resultData.isBigAnimRegionShowNotify() && AppUtils.isCanShowOpenNobilityAnim(resultData.nobilityType)) {
                m18019a(resultData, ConstantUtils.BIG_ANIM_OPEN_NOBILITY_TYPE);
            }
            if (resultData.isLeftAnimRegionShowNotify()) {
                this.f4995r.m16352c(resultData);
            }
        } else if (c == 2) {
            if (TextUtils.equals(this.f4859I2.getUserId(), resultData.userId)) {
                ((SLLivePresenter) this.mPresenter).m4033n();
                m17967a(new Runnable() { // from class: e.t.a.h.a.b.y
                    @Override // java.lang.Runnable
                    public final void run() {
                        SLLiveFragment.this.m17667z0();
                    }
                });
                this.f4863J2 = resultData.nobilityType;
                UserInfoManager.getInstance().setNobilityType(this.f4863J2);
            }
            m17967a(new Runnable() { // from class: e.t.a.h.a.b.a2
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.this.m18145I(resultData);
                }
            });
        }
    }

    /* renamed from: r */
    public final void m18087R(SocketMessageEvent.ResultData resultData) {
        InputTextMsgForAudienceDialog a4Var;
        InputTextMsgForAudienceDialog a4Var2;
        boolean isManager = resultData.isManager();
        if (isManager) {
            m18017a(resultData, resultData.userName, 6);
            if (TextUtils.equals(this.f4859I2.getUserId(), resultData.targetId)) {
                this.f4859I2.setRole("3");
                if (this.f4977m1) {
                    InputTextMsgForAudienceDialog a4Var3 = this.f4928a0;
                    if (a4Var3 != null) {
                        a4Var3.m3452q();
                    }
                } else if (this.f4985o1) {
                    InputTextMsgForAudienceDialog a4Var4 = this.f4928a0;
                    if (a4Var4 != null) {
                        a4Var4.m3470b(C5991i.m1484b(this.f4913W0));
                    }
                } else if (this.f4981n1 && (a4Var2 = this.f4928a0) != null) {
                    a4Var2.m3473b();
                }
            }
        } else if (TextUtils.equals(this.f4859I2.getUserId(), resultData.targetId)) {
            this.f4859I2.setRole("2");
            if (this.f4981n1 && (a4Var = this.f4928a0) != null) {
                a4Var.m3451r();
            }
        }
        InputTextMsgForAudienceDialog a4Var5 = this.f4928a0;
        if (a4Var5 != null) {
            a4Var5.m3467c(this.f4859I2.getRole());
        }
        String str = isManager ? "3" : "2";
        this.f4955h.m16327a(resultData.targetId, str);
        if (m17693v0()) {
            this.f4852H.m16005c(resultData.targetId, str);
        }
        this.f4947f.m16255a(resultData.targetId, null, null, -1, str);
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$v */
    /* loaded from: classes2.dex */
    public class C2098v extends SimpleHdLotteryCallback {

        /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$v$a */
        /* loaded from: classes2.dex */
        public class C2099a implements ResultCallBack<MyAccountEntity> {

            /* renamed from: a */
            public final /* synthetic */ GiftDownloadItemEntity f5161a;

            /* renamed from: b */
            public final /* synthetic */ String f5162b;

            public C2099a(GiftDownloadItemEntity giftDownloadItemEntity, String str) {
                this.f5161a = giftDownloadItemEntity;
                this.f5162b = str;
            }

            /* renamed from: a */
            public void onSuccess(MyAccountEntity myAccountEntity) {
                SLLiveFragment.this.m18028a(this.f5161a, this.f5162b);
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                SLLiveFragment.this.showToast(R$string.fq_userover_loading_fail);
            }
        }

        public C2098v() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleHdLotteryCallback, p067e.p304t.p305a.p316h.p325d.OnHdLotteryCallback
        /* renamed from: a */
        public void mo4260a(GiftDownloadItemEntity giftDownloadItemEntity, String str) {
            super.mo4260a(giftDownloadItemEntity, str);
            if (!SLLiveFragment.this.isConsumptionPermissionUserToLogin() || !SLLiveFragment.this.m17756m0()) {
                return;
            }
            if (SLLiveFragment.this.f4937c1) {
                SLLiveFragment.this.f4937c1 = false;
                ((SLLivePresenter) SLLiveFragment.this.mPresenter).m4091a(true, (ResultCallBack<MyAccountEntity>) new C2099a(giftDownloadItemEntity, str));
                return;
            }
            SLLiveFragment.this.m18028a(giftDownloadItemEntity, str);
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleHdLotteryCallback, p067e.p304t.p305a.p316h.p325d.OnHdLotteryCallback
        /* renamed from: a */
        public void mo4261a() {
            super.mo4261a();
            SLLiveFragment.this.f5007u.m16399n();
        }
    }

    /* renamed from: F */
    public /* synthetic */ void m18165F(SocketMessageEvent.ResultData resultData) {
        char c;
        String str = resultData.sysNoticeType;
        int hashCode = str.hashCode();
        if (hashCode != -1671569065) {
            if (hashCode == -648591709 && str.equals("dayRankUp")) {
                c = 0;
            }
            c = 65535;
        } else {
            if (str.equals("startLiveNotify")) {
                c = 1;
            }
            c = 65535;
        }
        if (c == 0) {
            this.f4947f.setCharmNoticeAnim(resultData.anchorName, resultData.anchorNewRank, AppUtils.getGiftNoticeInterval());
        } else if (c == 1) {
            this.f4947f.setAnchorOpenNoticeAnim(resultData, AppUtils.getGiftNoticeInterval());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: O */
    public /* synthetic */ void m18106O(SocketMessageEvent.ResultData resultData) {
        char c;
        String str = resultData.sysNoticeType;
        switch (str.hashCode()) {
            case -1603387347:
                if (str.equals("openNobilityBroadcast")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -941691210:
                if (str.equals("universalBroadcast")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -370196576:
                if (str.equals("generalFlutterScreen")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 395254178:
                if (str.equals("nobilityTrumpetBroadcast")) {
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
            this.f4947f.setSysNobilityTrumpetAnim(resultData, this.f4961i1);
            ChatEntity chatEntity = new ChatEntity();
            chatEntity.setMsgText(resultData.content);
            chatEntity.setMsgType(20);
            chatEntity.setMsgSendName(resultData.userName);
            chatEntity.setTargetName(resultData.anchorName);
            this.f4955h.m16332a(chatEntity);
        } else if (c == 1) {
            this.f4947f.setSysNoticeAnim(resultData.content, this.f4957h1);
            ChatEntity chatEntity2 = new ChatEntity();
            chatEntity2.setMsgText(resultData.content);
            chatEntity2.setMsgType(21);
            this.f4955h.m16332a(chatEntity2);
        } else if (c != 2) {
            if (c == 3 && TextUtils.equals("recommend", resultData.type)) {
                this.f4947f.setSysNobilityRecommendHotAnim(resultData, this.f4957h1);
            }
        } else if (resultData.nobilityType != 1 || !TextUtils.equals(resultData.type, "2")) {
            this.f4947f.setSysNobilityOpenAnim(resultData, this.f4986o2, this.f4957h1);
        }
    }

    /* renamed from: c */
    public /* synthetic */ void m17902c(View view) {
        this.f4917X0 = true;
    }

    /* renamed from: t */
    public final void m17709t() {
        ConcurrentLinkedQueue<ChatEntity> concurrentLinkedQueue = this.f4826A1;
        if (concurrentLinkedQueue != null) {
            concurrentLinkedQueue.clear();
        }
        ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue2 = this.f4830B1;
        if (concurrentLinkedQueue2 != null) {
            concurrentLinkedQueue2.clear();
        }
        ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue3 = this.f4834C1;
        if (concurrentLinkedQueue3 != null) {
            concurrentLinkedQueue3.clear();
        }
        ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue4 = this.f4846F1;
        if (concurrentLinkedQueue4 != null) {
            concurrentLinkedQueue4.clear();
        }
        ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue5 = this.f4854H1;
        if (concurrentLinkedQueue5 != null) {
            concurrentLinkedQueue5.clear();
        }
        ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue6 = this.f4862J1;
        if (concurrentLinkedQueue6 != null) {
            concurrentLinkedQueue6.clear();
        }
        ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue7 = this.f4850G1;
        if (concurrentLinkedQueue7 != null) {
            concurrentLinkedQueue7.clear();
        }
        ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue8 = this.f4858I1;
        if (concurrentLinkedQueue8 != null) {
            concurrentLinkedQueue8.clear();
        }
        Map<String, GiftIndexEntity> map = this.f5017w1;
        if (map != null) {
            map.clear();
        }
        Map<String, GiftIndexEntity> map2 = this.f5021x1;
        if (map2 != null) {
            map2.clear();
        }
        Map<String, Map<String, GiftIndexEntity>> map3 = this.f5029z1;
        if (map3 != null) {
            map3.clear();
        }
        Map<String, Map<String, GiftIndexEntity>> map4 = this.f5025y1;
        if (map4 != null) {
            map4.clear();
        }
        List<String> list = this.f4838D1;
        if (list != null) {
            list.clear();
        }
        ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue9 = this.f4866K1;
        if (concurrentLinkedQueue9 != null) {
            concurrentLinkedQueue9.clear();
        }
        ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue10 = this.f4870L1;
        if (concurrentLinkedQueue10 != null) {
            concurrentLinkedQueue10.clear();
        }
    }

    /* renamed from: x */
    public final void m17682x() {
        final SocketMessageEvent.ResultData poll;
        if (this.f4902T1.get() && (poll = this.f4850G1.poll()) != null) {
            this.f4902T1.set(false);
            this.f4918X1 = poll;
            m17967a(new Runnable() { // from class: e.t.a.h.a.b.k2
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.this.m18165F(poll);
                }
            });
        }
    }

    /* renamed from: c */
    public /* synthetic */ void m17886c(Object obj) {
        m17801h1();
    }

    /* renamed from: v */
    public final void m17696v() {
        this.f4985o1 = false;
        if (this.f4981n1 && AppUtils.isAudience(this.f4859I2.getRole())) {
            InputTextMsgForAudienceDialog a4Var = this.f4928a0;
            if (a4Var != null) {
                a4Var.m3451r();
            }
        } else if (this.f4977m1) {
            InputTextMsgForAudienceDialog a4Var2 = this.f4928a0;
            if (a4Var2 != null) {
                a4Var2.m3452q();
            }
        } else {
            InputTextMsgForAudienceDialog a4Var3 = this.f4928a0;
            if (a4Var3 != null) {
                a4Var3.m3473b();
            }
        }
    }

    /* renamed from: b */
    public static SLLiveFragment m17930b(LiveEntity liveEntity, String str) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("LIVE_ITEM", liveEntity);
        bundle.putString(ConstantUtils.RESULT_FLAG, str);
        SLLiveFragment sLLiveFragment = new SLLiveFragment();
        sLLiveFragment.setArguments(bundle);
        return sLLiveFragment;
    }

    /* renamed from: N */
    public /* synthetic */ void m18113N(SocketMessageEvent.ResultData resultData) {
        this.f4947f.setLuckNoticeAnim(resultData, this.f4986o2, this.f4961i1);
        ChatEntity chatEntity = new ChatEntity();
        chatEntity.setMsgText(getString(R$string.fq_msg_attention_tips));
        chatEntity.setMsgType(19);
        chatEntity.setTargetName(resultData.anchorName);
        chatEntity.setMsgSendName(resultData.userName);
        chatEntity.setPropId(resultData.drawWay);
        chatEntity.setPropName(resultData.propName);
        chatEntity.setPropNum(resultData.propCount);
        chatEntity.setTargetId(TextUtils.equals(this.f4986o2, resultData.forwardLiveId) ? null : resultData.forwardLiveId);
        this.f4955h.m16332a(chatEntity);
    }

    /* renamed from: c */
    public /* synthetic */ void m17887c(BaseRxDialogFragment baseRxDialogFragment) {
        if (this.f5001s1) {
            showDialogFragment(this.f4932b0);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: d */
    public void mo2996d(List<GiftDownloadItemEntity> list) {
        LiveItemEntity liveItemEntity;
        HdLotteryDrawingDialog z3Var;
        if (this.f4929a1 && (liveItemEntity = this.f4982n2) != null && liveItemEntity.isEnableHdLottery() && (z3Var = this.f4980n0) != null) {
            z3Var.m3389A();
        }
        this.f4929a1 = false;
        this.f4945e1 = false;
        this.f4950f2 = false;
        m17910b(list);
    }

    /* renamed from: i */
    public final void m17799i(int i) {
        this.f4951g.setVisibility(i);
        if (i == 4 || i == 8) {
            m17860d0();
            m17723r();
        }
    }

    /* renamed from: m */
    public final void m17757m(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f4856I.setImageResource(TextUtils.equals(str, "0") ? R$drawable.fq_ic_anchor_connect_ing : R$drawable.fq_ic_anchor_connect_off);
        } else {
            this.f4856I.setImageResource(R$drawable.fq_ic_anchor_connect_default);
        }
    }

    /* renamed from: w */
    public final void m17689w() {
        QMNoticeAnimView qMNoticeAnimView = this.f4868L;
        if (qMNoticeAnimView != null) {
            qMNoticeAnimView.m14338e();
            this.f4931b.removeView(this.f4868L);
            this.f4868L = null;
        }
    }

    /* renamed from: A */
    public final void m18199A() {
        ChatEntity poll;
        final LinkedList linkedList = new LinkedList();
        synchronized (SLLiveFragment.class) {
            if (this.f4826A1 != null && !this.f4826A1.isEmpty()) {
                for (int i = 0; i < 5 && (poll = this.f4826A1.poll()) != null; i++) {
                    linkedList.add(poll);
                }
                m17967a(new Runnable() { // from class: e.t.a.h.a.b.e2
                    @Override // java.lang.Runnable
                    public final void run() {
                        SLLiveFragment.this.m17829f(linkedList);
                    }
                });
                return;
            }
            this.f4973l1 = true;
        }
    }

    /* renamed from: V */
    public /* synthetic */ void m18066V(SocketMessageEvent.ResultData resultData) {
        if (!m17742o0()) {
            this.f4875M2.set(ConstantUtils.PK_TYPE_PK_PROCESSING);
            PKInfoView pKInfoView = this.f4824A;
            if (pKInfoView != null) {
                pKInfoView.m16158a(NumberUtils.string2long(resultData.pkCountDownTime), NumberUtils.string2long(resultData.punishCountDownTime));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0108  */
    /* renamed from: b0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m17907b0(SocketMessageEvent.ResultData resultData) {
        boolean z;
        GiftIndexEntity giftIndexEntity;
        GiftItemEntity b = GiftDownLoadManager.m4388g().m4400b(resultData.markId);
        if (b == null) {
            m17804h(true);
            return;
        }
        boolean z2 = !TextUtils.equals(resultData.giftNum, "1");
        b.onlineDefaultUrl = b.animalUrl;
        if (z2) {
            GiftBatchItemEntity giftBatchByNum = b.getGiftBatchByNum(resultData.giftNum);
            b.markId = MD5Utils.m1145a(resultData.userId + resultData.markId + resultData.giftNum);
            if (giftBatchByNum != null) {
                b.animalUrl = giftBatchByNum.animalUrl;
                b.active_time = giftBatchByNum.active_time;
                b.duration = giftBatchByNum.duration;
                if (!TextUtils.isEmpty(b.animalUrl)) {
                    z = true;
                    giftIndexEntity = this.f5017w1.get(b.markId);
                    if (giftIndexEntity != null) {
                        giftIndexEntity = new GiftIndexEntity();
                        giftIndexEntity.sendIndex++;
                        this.f4897S0 = false;
                        this.f5017w1.put(b.markId, giftIndexEntity);
                    } else if (giftIndexEntity.countDownStartTime == 0) {
                        giftIndexEntity.sendIndex++;
                        this.f4897S0 = false;
                    } else if (System.currentTimeMillis() - giftIndexEntity.countDownStartTime > NumberUtils.formatMillisecond(b.active_time)) {
                        giftIndexEntity.sendIndex = 1;
                        giftIndexEntity.countDownStartTime = 0L;
                        this.f4897S0 = false;
                    } else {
                        giftIndexEntity.sendIndex++;
                        this.f4897S0 = true;
                        giftIndexEntity.countDownStartTime = 0L;
                    }
                    b.sendUserName = resultData.userName;
                    b.userId = resultData.userId;
                    b.sendIndex = giftIndexEntity.sendIndex;
                    b.avatar = resultData.avatar;
                    b.role = resultData.role;
                    b.userRole = resultData.userRole;
                    b.sex = resultData.sex;
                    b.expGrade = AppUtils.formatExpGrade(resultData.expGrade);
                    b.guardType = NumberUtils.string2int(resultData.guardType);
                    b.nobilityType = resultData.nobilityType;
                    b.weekStar = resultData.isWeekStar;
                    b.openId = resultData.openId;
                    b.appId = resultData.appId;
                    b.giftNum = resultData.giftNum;
                    b.marks = resultData.markUrls;
                    if (!z2) {
                        if (z) {
                            m17967a(new Runnable() { // from class: e.t.a.h.a.b.x
                                @Override // java.lang.Runnable
                                public final void run() {
                                    SLLiveFragment.this.m18130K0();
                                }
                            });
                            WsManager fVar = this.f4922Y1;
                            if (fVar != null) {
                                fVar.m1050a(b);
                            }
                        }
                    } else if (b.isBigAnim()) {
                        m17967a(new Runnable() { // from class: e.t.a.h.a.b.h2
                            @Override // java.lang.Runnable
                            public final void run() {
                                SLLiveFragment.this.m18123L0();
                            }
                        });
                        WsManager fVar2 = this.f4922Y1;
                        if (fVar2 != null) {
                            fVar2.m1050a(b);
                        }
                    }
                    m17874d(b);
                    m17837f(b);
                    LogEventUtils.m1181a(this.f4839D2, b, resultData.giftNum, this.f4986o2, this.f4859I2.expGrade);
                    m18027a(b, resultData);
                }
            }
        }
        z = false;
        giftIndexEntity = this.f5017w1.get(b.markId);
        if (giftIndexEntity != null) {
        }
        b.sendUserName = resultData.userName;
        b.userId = resultData.userId;
        b.sendIndex = giftIndexEntity.sendIndex;
        b.avatar = resultData.avatar;
        b.role = resultData.role;
        b.userRole = resultData.userRole;
        b.sex = resultData.sex;
        b.expGrade = AppUtils.formatExpGrade(resultData.expGrade);
        b.guardType = NumberUtils.string2int(resultData.guardType);
        b.nobilityType = resultData.nobilityType;
        b.weekStar = resultData.isWeekStar;
        b.openId = resultData.openId;
        b.appId = resultData.appId;
        b.giftNum = resultData.giftNum;
        b.marks = resultData.markUrls;
        if (!z2) {
        }
        m17874d(b);
        m17837f(b);
        LogEventUtils.m1181a(this.f4839D2, b, resultData.giftNum, this.f4986o2, this.f4859I2.expGrade);
        m18027a(b, resultData);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: c */
    public void mo3000c(UserEntity userEntity) {
        m18015a(userEntity);
    }

    /* renamed from: E */
    public final YYLinkApplyEntity m18172E(SocketMessageEvent.ResultData resultData) {
        YYLinkApplyEntity yYLinkApplyEntity = new YYLinkApplyEntity();
        yYLinkApplyEntity.userId = resultData.userId;
        yYLinkApplyEntity.userName = resultData.userName;
        yYLinkApplyEntity.userAvatar = resultData.userAvatar;
        yYLinkApplyEntity.status = "1";
        yYLinkApplyEntity.isQuiet = resultData.isQuiet;
        return yYLinkApplyEntity;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: c */
    public void mo2999c(List<TaskBoxEntity> list, boolean z) {
        this.f5007u.setTaskBoxVisibility((list == null || list.isEmpty()) ? 8 : 0);
        TaskBoxUtils.m2842e().m2845b();
        TaskBoxUtils.m2842e().m2847a(list);
        this.f4920Y.m14971b(list);
        this.f5007u.m16397p();
    }

    /* renamed from: e */
    public /* synthetic */ void m17847e(Object obj) {
        ComponentsEntity componentsEntity = this.f4871L2;
        if (componentsEntity == null) {
            return;
        }
        if (componentsEntity.isCacheLotteryComponents()) {
            m17747n1();
        } else {
            m17951a(true, this.f4871L2);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: i */
    public void mo2991i(List<QMInteractTaskEntity> list) {
        this.f5007u.m16432a(false, list);
    }

    /* renamed from: i */
    public final void m17797i(SocketMessageEvent.ResultData resultData) {
        m18017a(resultData, "dealExpGradeUpdate", 15);
    }

    /* renamed from: j */
    public final void m17788j(final int i) {
        Observable.m480d(1L, TimeUnit.SECONDS).m484c(new Function() { // from class: e.t.a.h.a.b.u
            @Override // p481f.p482a.p483a0.Function
            public final Object apply(Object obj) {
                Long valueOf;
                valueOf = Long.valueOf(i - ((Long) obj).longValue());
                return valueOf;
            }
        }).m481d(i + 1).m489b(Schedulers.m549b()).m507a(Schedulers.m549b()).m508a((ObservableTransformer) bindUntilEvent(FragmentEvent.DESTROY)).mo118a((Observer) new C2035e1());
    }

    /* renamed from: k */
    public final void m17774k(boolean z) {
        if (!m17764l0()) {
            showToast(R$string.fq_ly_anchor_bluetooth_tips);
            return;
        }
        if (this.f4876N == null) {
            this.f4876N = (LYControlWindowView) this.f4872M.inflate();
        }
        if (!z || this.f4876N.getVisibility() != 0) {
            this.f4876N.setVisibility(z ? 0 : 4);
            this.f4876N.m16484a(this.f4986o2);
            this.f4876N.setCallback(new C2094t1());
        }
    }

    /* renamed from: H */
    public final void m18153H() {
        final SocketMessageEvent.ResultData poll;
        if (this.f4886P1.get() && this.f4890Q1.get() && (poll = this.f4834C1.poll()) != null) {
            this.f4886P1.set(false);
            final String formatExpGrade = AppUtils.formatExpGrade(poll.expGrade);
            m17967a(new Runnable() { // from class: e.t.a.h.a.b.t0
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.this.m17895c(poll, formatExpGrade);
                }
            });
        }
        ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue = this.f4834C1;
        if (concurrentLinkedQueue != null && !concurrentLinkedQueue.isEmpty()) {
            m17824g(10003);
        }
    }

    /* renamed from: I */
    public final void m18146I() {
        final SocketMessageEvent.ResultData poll;
        if (this.f4910V1.get() && (poll = this.f4870L1.poll()) != null) {
            this.f4910V1.set(false);
            m17967a(new Runnable() { // from class: e.t.a.h.a.b.e0
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.this.m18119M(poll);
                }
            });
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m17916b(Object obj) {
        m17765l(false);
    }

    /* renamed from: e0 */
    public final void m17843e0(SocketMessageEvent.ResultData resultData) {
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
        this.f4947f.m16264a(userEntity);
    }

    /* renamed from: i */
    public final void m17793i(boolean z) {
        AbstractC2063k2 k2Var = this.f4958h2;
        if (k2Var != null) {
            k2Var.mo17655b(z);
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m17935b(View view) {
        this.f4963j.setVisibility(8);
        SysConfigInfoManager.getInstance().setEnableLiveGuide(false);
        m17793i(true);
        this.f5022x2 = true;
        if (SysConfigInfoManager.getInstance().isEnableRatingGuide() && this.f5010u2) {
            this.f4947f.m16268a(this.mActivity);
        }
    }

    /* renamed from: D */
    public final YYLinkApplyEntity m18179D(SocketMessageEvent.ResultData resultData) {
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

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: d */
    public void mo2998d(AnchorEntity anchorEntity) {
        if (anchorEntity != null) {
            anchorEntity.userRole = "1";
            anchorEntity.role = "1";
            if (AppUtils.isNobilityUser(anchorEntity.nobilityType)) {
                this.f5009u1 = new C2067l2(anchorEntity.userId, true);
                if (this.f4912W == null) {
                    this.f4912W = UserNobilityAvatarDialog.m14911a(anchorEntity, this.f5009u1);
                    this.f4912W.show(getChildFragmentManager());
                } else {
                    this.f5013v1 = new Bundle();
                    this.f5013v1.putBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, true);
                    this.f5013v1.putBoolean(ConstantUtils.BUNDLE_VALUE_IMPRESSION, true);
                    this.f5013v1.putBoolean(ConstantUtils.BUNDLE_VALUE_REPORT, true);
                    this.f5013v1.putInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, 2);
                    this.f5013v1.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
                    this.f4912W.setArguments(this.f5013v1);
                    this.f4912W.m14906a(this.f5009u1);
                    showDialogFragment(this.f4912W);
                }
                this.f4925Z0 = false;
                return;
            }
            this.f5009u1 = new C2067l2(anchorEntity.userId, true);
            if (this.f4916X == null) {
                this.f4916X = UserNormalAvatarDialog.m14865a(anchorEntity, this.f5009u1);
                this.f4916X.show(getChildFragmentManager());
            } else {
                this.f5013v1 = new Bundle();
                this.f5013v1.putBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, true);
                this.f5013v1.putBoolean(ConstantUtils.BUNDLE_VALUE_IMPRESSION, true);
                this.f5013v1.putBoolean(ConstantUtils.BUNDLE_VALUE_REPORT, true);
                this.f5013v1.putInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, 2);
                this.f5013v1.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
                this.f4916X.setArguments(this.f5013v1);
                this.f4916X.m14860a(this.f5009u1);
                showDialogFragment(this.f4916X);
            }
            this.f4925Z0 = false;
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: e */
    public void mo2995e(int i) {
        if (i != 200107) {
            switch (i) {
                case 200099:
                    this.f4863J2 = -1;
                    UserInfoManager.getInstance().setNobilityType(this.f4863J2);
                    if (this.f4928a0 != null) {
                        this.f4962i2 = false;
                        this.f4966j2.set(0);
                        this.f4928a0.m3474a(false, 0);
                        return;
                    }
                    return;
                case 200100:
                    showToast(R$string.fq_nobility_expire);
                    this.f4863J2 = -1;
                    UserInfoManager.getInstance().setNobilityType(this.f4863J2);
                    InputTextMsgForAudienceDialog a4Var = this.f4928a0;
                    if (a4Var != null) {
                        this.f4962i2 = false;
                        a4Var.m3474a(false, this.f4966j2.get());
                        return;
                    }
                    return;
                case 200101:
                    showToast(R$string.fq_trumpet_freezen);
                    InputTextMsgForAudienceDialog a4Var2 = this.f4928a0;
                    if (a4Var2 != null) {
                        this.f4962i2 = false;
                        a4Var2.m3474a(false, this.f4966j2.get());
                        return;
                    }
                    return;
                case 200102:
                    showToast(R$string.fq_trumpet_count_not_enough);
                    if (this.f4928a0 != null) {
                        this.f4962i2 = true;
                        this.f4966j2.set(0);
                        this.f4928a0.m3474a(true, 0);
                        return;
                    }
                    return;
                default:
                    return;
            }
        } else {
            InputTextMsgForAudienceDialog a4Var3 = this.f4928a0;
            if (a4Var3 != null) {
                this.f4962i2 = false;
                a4Var3.m3474a(false, this.f4966j2.get());
            }
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: c */
    public void mo3001c(TaskBoxEntity taskBoxEntity) {
        this.f5007u.m16437a(true);
        taskBoxEntity.setStatus(1);
        this.f4920Y.m14970d(taskBoxEntity);
        List<TaskBoxEntity> c = TaskBoxUtils.m2842e().m2844c();
        int indexOf = c.indexOf(taskBoxEntity);
        int i = indexOf + 1;
        if (i < c.size()) {
            c.get(i).setStatus(0);
            this.f4920Y.m14970d(c.get(indexOf));
        }
        this.f5007u.m16455a();
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$x */
    /* loaded from: classes2.dex */
    public class C2107x implements OnWebSocketStatusListener {

        /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveFragment$x$a */
        /* loaded from: classes2.dex */
        public class C2108a implements ResultCallBack<Object> {
            public C2108a() {
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                if (SLLiveFragment.this.f4876N == null) {
                    SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                    sLLiveFragment.f4876N = (LYControlWindowView) sLLiveFragment.f4872M.inflate();
                }
                SLLiveFragment.this.f4876N.m16475e();
            }
        }

        public C2107x() {
        }

        @Override // p067e.p304t.p305a.p449j.p450a.OnWebSocketStatusListener
        /* renamed from: a */
        public void mo1082a(boolean z) {
            if (SLLiveFragment.this.f4837D0) {
                SLLiveFragment.this.f4837D0 = false;
            }
            SLLiveFragment.this.f4969k1 = z;
            SLLiveFragment.this.f4845F0 = false;
            SLLiveFragment.this.f4921Y0 = false;
            if (z) {
                SLLiveFragment.this.m17938b(R$string.fq_reconnect_suc);
                SLLiveFragment.this.m17857d1();
                SLLiveFragment.this.m17967a(new Runnable() { // from class: e.t.a.h.a.b.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        SLLiveFragment.C2107x.this.m17645c();
                    }
                });
            } else {
                SLLiveFragment.this.m17938b(R$string.fq_connect_suc);
                if (AppUtils.isConsumptionPermissionUser() && SLLiveFragment.this.f4831B2 != null) {
                    SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                    sLLiveFragment.mo1084a(sLLiveFragment.f4831B2);
                }
                if (SLLiveFragment.this.m17764l0()) {
                    ((SLLivePresenter) SLLiveFragment.this.mPresenter).m4068c(SLLiveFragment.this.f4986o2, new C2108a());
                }
            }
            if (SLLiveFragment.this.f4859I2 != null && SLLiveFragment.this.f4859I2.isOfflinePrivateMsg()) {
                ((SLLivePresenter) SLLiveFragment.this.mPresenter).m4025r();
            }
            SLLiveFragment.this.f4849G0 = false;
            SLLiveFragment.this.f4853H0 = false;
            SLLiveFragment.this.m17967a(new Runnable() { // from class: e.t.a.h.a.b.p
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.C2107x.this.m17644d();
                }
            });
        }

        @Override // p067e.p304t.p305a.p449j.p450a.OnWebSocketStatusListener
        /* renamed from: b */
        public void mo1080b() {
            SLLiveFragment.this.f4845F0 = false;
            SLLiveFragment.this.f4921Y0 = true;
            SLLiveFragment.this.m17967a(new Runnable() { // from class: e.t.a.h.a.b.r
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.C2107x.this.m17643e();
                }
            });
        }

        /* renamed from: c */
        public /* synthetic */ void m17645c() {
            SLLiveFragment.this.m17884c(true);
        }

        /* renamed from: d */
        public /* synthetic */ void m17644d() {
            SLLiveFragment.this.f4983o.setText(R$string.fq_talk_something);
        }

        /* renamed from: e */
        public /* synthetic */ void m17643e() {
            SLLiveFragment.this.f4983o.setText(R$string.fq_click_reconnect);
            SLLiveFragment.this.m17884c(false);
        }

        /* renamed from: f */
        public /* synthetic */ void m17642f() {
            SLLiveFragment.this.f4983o.setText(R$string.fq_reconnect_socket_input_title);
        }

        @Override // p067e.p304t.p305a.p449j.p450a.OnWebSocketStatusListener
        public void onClose() {
            SLLiveFragment.this.f4849G0 = true;
        }

        @Override // p067e.p304t.p305a.p449j.p450a.OnWebSocketStatusListener
        /* renamed from: a */
        public void mo1081a(boolean z, String str) {
            if (str == null || !str.contains("HTTP/1.1 403")) {
                SLLiveFragment.this.f4853H0 = true;
                SLLiveFragment.this.m17938b(R$string.fq_connect_fail);
                return;
            }
            SLLiveFragment.this.m17671y1();
            SLLiveFragment.this.m18085R0();
        }

        @Override // p067e.p304t.p305a.p449j.p450a.OnWebSocketStatusListener
        /* renamed from: a */
        public void mo1083a() {
            SLLiveFragment.this.f4845F0 = true;
            SLLiveFragment.this.m17938b(R$string.fq_start_reconnect_socket);
            SLLiveFragment.this.m17967a(new Runnable() { // from class: e.t.a.h.a.b.o
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.C2107x.this.m17642f();
                }
            });
            ((SLLivePresenter) SLLiveFragment.this.mPresenter).m4076b(SLLiveFragment.this.f4986o2, "2");
        }
    }

    /* renamed from: Z */
    public final int m18046Z() {
        return this.f4947f.getContributionViewTopMarginHeight();
    }

    /* renamed from: j */
    public final void m17783j(boolean z) {
        InputTextMsgForAudienceDialog a4Var = this.f4928a0;
        if (a4Var != null && !a4Var.isShowing()) {
            this.f4928a0.m3469b(z);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: b */
    public void mo3005b() {
        this.f4933b1 = true;
        GiftBackpackDialog giftBackpackDialog = this.f4924Z;
        if (giftBackpackDialog != null) {
            giftBackpackDialog.m15791b(R$string.fq_userover_loading_fail);
        }
        LotteryDialog lotteryDialog = this.f4932b0;
        if (lotteryDialog != null) {
            lotteryDialog.m15396c(R$string.fq_userover_loading_fail);
        }
    }

    /* renamed from: L */
    public /* synthetic */ void m18125L(SocketMessageEvent.ResultData resultData) {
        this.f4947f.setGiftNoticeAnim(resultData.userName, resultData.anchorName, resultData.giftNum, resultData.giftName, resultData.markId, AppUtils.getGiftNoticeInterval());
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: b */
    public void mo3003b(TaskBoxEntity taskBoxEntity) {
        taskBoxEntity.setStatus(2);
        this.f5007u.m16437a(false);
        this.f5007u.m16455a();
        this.f4920Y.m14970d(taskBoxEntity);
    }

    /* renamed from: l */
    public final void m17766l(String str) {
        this.f4869L0 = NumberUtils.string2Double(str);
        if (this.f4869L0 < 0.0d) {
            this.f4869L0 = 0.0d;
        }
        GiftBackpackDialog giftBackpackDialog = this.f4924Z;
        if (giftBackpackDialog != null) {
            giftBackpackDialog.m15792b(this.f4869L0);
        }
        LotteryDialog lotteryDialog = this.f4932b0;
        if (lotteryDialog != null) {
            lotteryDialog.m15435a(this.f4869L0);
        }
    }

    /* renamed from: c */
    public /* synthetic */ void m17897c(PropConfigEntity propConfigEntity) {
        ((SLLivePresenter) this.mPresenter).m4108a(propConfigEntity, this.f4986o2);
    }

    /* renamed from: c */
    public final void m17903c(int i) {
        if (i != -1) {
            String d = m17877d(i);
            if (!TextUtils.isEmpty(d)) {
                this.f4893R0 = d;
            }
        }
        if (C6047s.m1134b() == -1) {
            showToast(getResources().getString(R$string.fq_text_no_network));
        } else {
            m18168E1();
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: b */
    public void mo3004b(PropConfigEntity propConfigEntity) {
        ComposeDialog.m14694a(propConfigEntity, true, new ComposeDialog.AbstractC2792a() { // from class: e.t.a.h.a.b.a1
            @Override // com.slzhibo.library.p018ui.view.dialog.alert.ComposeDialog.AbstractC2792a
            /* renamed from: a */
            public final void mo4314a(PropConfigEntity propConfigEntity2) {
                SLLiveFragment.this.m17897c(propConfigEntity2);
            }
        }).show(getChildFragmentManager());
    }

    /* renamed from: f */
    public final void m17836f(final SocketMessageEvent.ResultData resultData) {
        if (!this.f4842E1.contains(resultData.userId)) {
            this.f4997r1 = resultData.content;
            if (this.f4917X0) {
                TranslationUtils.m1587a(this.f4997r1, new TranslationUtils.AbstractC5985b() { // from class: e.t.a.h.a.b.t
                    @Override // p067e.p304t.p305a.p432i.TranslationUtils.AbstractC5985b
                    /* renamed from: a */
                    public final void mo1584a(String str) {
                        SLLiveFragment.this.m18018a(resultData, str);
                    }
                });
            } else {
                m18017a(resultData, this.f4997r1, 3);
            }
        }
    }

    /* renamed from: q */
    public final void m17686w0() {
        if (this.f4995r.m16349d() && !TextUtils.equals(this.f4859I2.getUserId(), this.f4901T0)) {
            this.f4995r.m16345f();
        }
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.GuardOpenContentDialog.AbstractC2480h
    /* renamed from: b */
    public void mo15626b(GuardItemEntity guardItemEntity) {
        this.f4869L0 = NumberUtils.string2Double(guardItemEntity.getAccountBalance());
        GiftBackpackDialog giftBackpackDialog = this.f4924Z;
        if (giftBackpackDialog != null) {
            giftBackpackDialog.m15792b(this.f4869L0);
        }
        ((SLLivePresenter) this.mPresenter).m4056f(this.f4843E2);
    }

    /* renamed from: g */
    public /* synthetic */ void m17823g(View view) {
        m18148H1();
    }

    /* renamed from: g */
    public final void m17815g(boolean z) {
        float f = 0.0f;
        this.f4955h.setTranslationY(z ? -(ScreenUtils.m10231b() * 0.42f) : 0.0f);
        this.f4947f.setTranslationY(z ? -(ScreenUtils.m10231b() / 4.0f) : 0.0f);
        LiveAnimationView liveAnimationView = this.f4995r;
        if (z) {
            f = -(ScreenUtils.m10231b() / 3.0f);
        }
        liveAnimationView.setTranslationY(f);
    }

    /* renamed from: h */
    public /* synthetic */ void m17809h(View view) {
        m18148H1();
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.PrivateMsgDialog.AbstractC2620o
    /* renamed from: l */
    public void mo15194l() {
        WsManager fVar = this.f4922Y1;
        if (fVar != null) {
            fVar.m1010l();
            this.f4922Y1.m1012k();
        }
    }

    /* renamed from: c */
    public final void m17899c(GiftItemEntity giftItemEntity) {
        switch (giftItemEntity.bigAnimType) {
            case ConstantUtils.BIG_ANIM_GIFT_TYPE /* 2304 */:
                if (!giftItemEntity.isSendSingleGift()) {
                    this.f4995r.m16350c(giftItemEntity.animalUrl);
                    return;
                } else if (TextUtils.isEmpty(giftItemEntity.giftDirPath) || !C6014k.m1337i(AppUtils.getLocalGiftFilePath(giftItemEntity.giftDirPath))) {
                    this.f4995r.m16353c(giftItemEntity);
                    return;
                } else {
                    this.f4995r.m16375a(giftItemEntity);
                    return;
                }
            case ConstantUtils.BIG_ANIM_PROP_TYPE /* 2305 */:
                this.f4995r.m16350c(giftItemEntity.animalUrl);
                return;
            case ConstantUtils.BIG_ANIM_OPEN_NOBILITY_TYPE /* 2306 */:
                this.f4995r.m16361b(giftItemEntity);
                return;
            case ConstantUtils.BIG_ANIM_OPEN_GUARD_TYPE /* 2307 */:
                this.f4995r.m16377a(giftItemEntity.guardType);
                return;
            default:
                return;
        }
    }

    /* renamed from: h */
    public final void m17805h(String str) {
        C2082p1 p1Var = new C2082p1();
        boolean v0 = m17693v0();
        if (this.f5012v0 == null) {
            this.f5012v0 = YYLinkAnchorInviteDialog.m14762a(this.f4986o2, String.valueOf(this.f4990p2), str, v0, p1Var);
            this.f5012v0.show(getChildFragmentManager());
            return;
        }
        this.f5013v1 = new Bundle();
        this.f5013v1.putString(ConstantUtils.RESULT_ID, this.f4986o2);
        this.f5013v1.putString(ConstantUtils.RESULT_COUNT, String.valueOf(this.f4990p2));
        this.f5013v1.putString(ConstantUtils.RESULT_ITEM, str);
        this.f5013v1.putBoolean(ConstantUtils.RESULT_FLAG, v0);
        this.f5012v0.setArguments(this.f5013v1);
        this.f5012v0.m14763a(p1Var);
        this.f5012v0.show(getChildFragmentManager());
    }

    /* renamed from: f */
    public /* synthetic */ void m17838f(View view) {
        m18148H1();
    }

    /* renamed from: b */
    public final void m17910b(List<GiftDownloadItemEntity> list) {
        GiftBackpackDialog giftBackpackDialog = this.f4924Z;
        if (giftBackpackDialog == null) {
            this.f4924Z = GiftBackpackDialog.m15794a(m17764l0(), list, new C2102w());
        } else {
            giftBackpackDialog.m15773g(list);
        }
    }

    /* renamed from: f */
    public final void m17837f(GiftItemEntity giftItemEntity) {
        ChatEntity chatEntity = new ChatEntity();
        chatEntity.setMsgSendName(UserInfoManager.getInstance().getUserNickname());
        chatEntity.setUid(this.f4859I2.getUserId());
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
        m18030a(chatEntity);
    }

    /* renamed from: g */
    public final void m17824g(int i) {
        synchronized (this.f4927Z2) {
            if (this.f4926Z1 != null && !this.f4926Z1.hasMessages(i)) {
                this.f4926Z1.sendEmptyMessage(i);
            }
        }
    }

    /* renamed from: b */
    public final boolean m17931b(GiftItemEntity giftItemEntity) {
        int r = this.f4924Z.m15763r() == 0 ? 1 : this.f4924Z.m15763r();
        giftItemEntity.isScoreGift();
        return (giftItemEntity.isScoreGift() ? this.f4873M0 : this.f4869L0) >= NumberUtils.mul((double) r, NumberUtils.string2Double(giftItemEntity.price));
    }

    /* renamed from: a */
    public void m18023a(LiveEntity liveEntity, String str) {
        this.f4883O2 = getString(R$string.fq_hot_list);
        m18048Y0();
        m18064V0();
        m17828f0();
        this.f4926Z1 = HandlerUtils.m1195b().m1196a(SLLiveFragment.class.getName(), this.f4923Y2);
        this.f4930a2 = new HandlerC2058j2(this, Looper.getMainLooper());
        this.f5002s2 = str;
        this.f4851G2 = liveEntity;
        if (this.f4851G2 != null) {
            this.f4879N2 = false;
            m17803h0();
        }
        initListener(this.mFragmentRootView);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: e */
    public void mo2993e(List<GiftBoxEntity> list) {
        if (this.f4999s != null && !list.isEmpty()) {
            this.f4999s.setVisibility(0);
            this.f4999s.m16545a(list, this.f4986o2);
        }
    }

    /* renamed from: g */
    public final void m17816g(String str) {
        if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            m18085R0();
            if (!SLLiveSDK.getSingleton().sdkCallbackListener.onEnterLivePermissionListener(this.mContext, 2)) {
                showToast(str);
            }
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m17917b(GiftAnimModel dVar, GiftItemEntity giftItemEntity) {
        this.f4995r.m16356b(dVar, giftItemEntity);
    }

    /* renamed from: b */
    public final void m17938b(@StringRes int i) {
        final ChatEntity chatEntity = new ChatEntity();
        chatEntity.setMsgText(getString(i));
        chatEntity.setMsgType(7);
        m17967a(new Runnable() { // from class: e.t.a.h.a.b.p0
            @Override // java.lang.Runnable
            public final void run() {
                SLLiveFragment.this.m17932b(chatEntity);
            }
        });
    }

    /* renamed from: e */
    public final void m17853e(final GiftItemEntity giftItemEntity) {
        if (giftItemEntity != null) {
            final GiftAnimModel dVar = new GiftAnimModel();
            dVar.m3278d(giftItemEntity.markId);
            dVar.m3284b(giftItemEntity.isPropBigAnimType());
            dVar.m3265i(giftItemEntity.animalUrl);
            dVar.m3263j(giftItemEntity.onlineDefaultUrl);
            dVar.m3285b(String.valueOf(giftItemEntity.effect_type));
            dVar.m3275e(giftItemEntity.name);
            dVar.m3292a(1);
            dVar.m3269g(giftItemEntity.imgurl);
            dVar.m3267h(giftItemEntity.price);
            dVar.m3290a(Long.valueOf(System.currentTimeMillis()));
            dVar.m3288a(true);
            dVar.m3281c(giftItemEntity.giftDirPath);
            dVar.m3286b(NumberUtils.formatMillisecond(giftItemEntity.duration));
            dVar.m3276e(giftItemEntity.sendIndex);
            dVar.m3291a(this);
            dVar.m3272f(giftItemEntity.giftNum);
            dVar.m3253o(giftItemEntity.userId);
            dVar.m3251p(giftItemEntity.sendUserName);
            dVar.m3255n(giftItemEntity.expGrade);
            dVar.m3273f(giftItemEntity.guardType);
            dVar.m3270g(giftItemEntity.nobilityType);
            dVar.m3249q(giftItemEntity.userRole);
            dVar.m3259l(giftItemEntity.role);
            dVar.m3247r(giftItemEntity.sex);
            dVar.m3289a(giftItemEntity.appId);
            dVar.m3261k(giftItemEntity.openId);
            dVar.m3257m(giftItemEntity.avatar);
            dVar.m3279d(giftItemEntity.sendIndex);
            m17967a(new Runnable() { // from class: e.t.a.h.a.b.r2
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.this.m17917b(dVar, giftItemEntity);
                }
            });
        }
    }

    /* renamed from: c */
    public /* synthetic */ void m17900c(ChatEntity chatEntity) {
        this.f4955h.m16332a(chatEntity);
    }

    /* renamed from: c */
    public final void m17896c(final SocketMessageEvent.ResultData resultData) {
        final boolean isSomeoneBanPost = resultData.isSomeoneBanPost();
        if (TextUtils.equals(this.f4859I2.getUserId(), resultData.targetId)) {
            m17967a(new Runnable() { // from class: e.t.a.h.a.b.n2
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.this.m17950a(isSomeoneBanPost, resultData);
                }
            });
        }
        if (TextUtils.equals(getString(R$string.fq_system), resultData.userName) || TextUtils.equals(this.f4843E2, resultData.userId)) {
            resultData.userName = getString(R$string.fq_anchor);
        }
        m18017a(resultData, resultData.userName, 4);
    }

    /* renamed from: b */
    public /* synthetic */ void m17932b(ChatEntity chatEntity) {
        this.f4955h.m16332a(chatEntity);
    }

    /* renamed from: d */
    public /* synthetic */ void m17865d(BaseRxDialogFragment baseRxDialogFragment) {
        GiftBackpackDialog giftBackpackDialog = this.f4924Z;
        if (giftBackpackDialog != null) {
            giftBackpackDialog.m15807E();
        }
    }

    /* renamed from: h */
    public final void m17810h(int i) {
        if (!m17764l0()) {
            showToast(R$string.fq_ly_anchor_bluetooth_tips);
            return;
        }
        C2091s1 s1Var = new C2091s1();
        if (this.f4825A0 == null) {
            this.f4825A0 = LYControlWindowDialog.m15550a(this.f4986o2, i, s1Var);
            this.f4825A0.show(getChildFragmentManager());
            return;
        }
        this.f5013v1 = new Bundle();
        this.f5013v1.putString(ConstantUtils.RESULT_ID, this.f4986o2);
        this.f5013v1.putInt(ConstantUtils.RESULT_FLAG, i);
        this.f4825A0.setArguments(this.f5013v1);
        this.f4825A0.m15552a(s1Var);
        showDialogFragment(this.f4825A0);
    }

    /* renamed from: b */
    public final void m17929b(SocketMessageEvent.ResultData resultData) {
        synchronized (SLLiveFragment.class) {
            if (this.f4850G1 == null) {
                this.f4850G1 = new ConcurrentLinkedQueue<>();
            }
            if (this.f4850G1.size() == 9999) {
                this.f4850G1.poll();
            }
            this.f4850G1.offer(resultData);
        }
        m17824g(ConstantUtils.ANCHOR_INFO_NOTICE);
    }

    /* renamed from: d */
    public final String m17877d(int i) {
        try {
            return this.f4838D1.get(i);
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: d */
    public /* synthetic */ void m17871d(TaskBoxEntity taskBoxEntity) {
        if (taskBoxEntity.getStatus() == 1 && !this.f4853H0) {
            ((SLLivePresenter) this.mPresenter).m4083b(taskBoxEntity);
        }
    }

    /* renamed from: c */
    public /* synthetic */ void m17885c(String str, String str2, int i, boolean z) {
        m18056X();
        if (i == 2) {
            m17948a(z, str, str2);
        } else if (i == 3) {
            m17883c(z, str, str2);
        } else if (i == 4) {
            m17963a(str, str2);
        }
    }

    /* renamed from: a */
    public final void m17946a(boolean z, boolean z2, boolean z3) {
        this.f5010u2 = z2;
        this.f5014v2 = z3;
        ((SLLivePresenter) this.mPresenter).m4095a(this.f4986o2, this.f5002s2, z, z2, z3, this.f5026y2);
    }

    /* renamed from: d */
    public final void m17874d(final GiftItemEntity giftItemEntity) {
        if (giftItemEntity != null) {
            final GiftAnimModel dVar = new GiftAnimModel();
            dVar.m3278d(giftItemEntity.markId);
            dVar.m3284b(giftItemEntity.isPropBigAnimType());
            dVar.m3265i(giftItemEntity.animalUrl);
            dVar.m3263j(giftItemEntity.onlineDefaultUrl);
            dVar.m3285b(String.valueOf(giftItemEntity.effect_type));
            dVar.m3275e(giftItemEntity.name);
            dVar.m3292a(1);
            dVar.m3269g(giftItemEntity.imgurl);
            dVar.m3267h(giftItemEntity.price);
            dVar.m3290a(Long.valueOf(System.currentTimeMillis()));
            dVar.m3288a(true);
            dVar.m3281c(giftItemEntity.giftDirPath);
            dVar.m3286b(NumberUtils.formatMillisecond(giftItemEntity.duration));
            dVar.m3276e(giftItemEntity.sendIndex);
            dVar.m3291a(this);
            dVar.m3272f(giftItemEntity.giftNum);
            dVar.m3253o(this.f4859I2.getUserId());
            dVar.m3251p(UserInfoManager.getInstance().getUserNickname());
            dVar.m3255n(giftItemEntity.expGrade);
            dVar.m3273f(giftItemEntity.guardType);
            dVar.m3270g(giftItemEntity.nobilityType);
            dVar.m3249q(giftItemEntity.userRole);
            dVar.m3259l(giftItemEntity.role);
            dVar.m3247r(giftItemEntity.sex);
            dVar.m3289a(giftItemEntity.appId);
            dVar.m3261k(giftItemEntity.openId);
            dVar.m3257m(giftItemEntity.avatar);
            if (this.f4897S0) {
                dVar.m3279d(giftItemEntity.sendIndex);
            } else {
                dVar.m3279d(0);
            }
            m17967a(new Runnable() { // from class: e.t.a.h.a.b.s1
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.this.m17970a(dVar, giftItemEntity);
                }
            });
        }
    }

    /* renamed from: c0 */
    public final void m17881c0(SocketMessageEvent.ResultData resultData) {
        WsManager fVar;
        long currentTimeMillis = System.currentTimeMillis();
        GiftItemEntity b = GiftDownLoadManager.m4388g().m4400b(resultData.markId);
        if (b == null) {
            m17804h(true);
            return;
        }
        b.onlineDefaultUrl = b.animalUrl;
        boolean z = false;
        boolean z2 = !TextUtils.equals(resultData.giftNum, "1");
        if (z2) {
            GiftBatchItemEntity giftBatchByNum = b.getGiftBatchByNum(resultData.giftNum);
            b.markId = MD5Utils.m1145a(resultData.userId + resultData.markId + resultData.giftNum);
            if (giftBatchByNum != null) {
                b.animalUrl = giftBatchByNum.animalUrl;
                b.active_time = giftBatchByNum.active_time;
                b.duration = giftBatchByNum.duration;
                if (!TextUtils.isEmpty(b.animalUrl)) {
                    z = true;
                }
            }
        }
        if (!this.f5025y1.containsKey(resultData.userId)) {
            HashMap hashMap = new HashMap(8);
            GiftIndexEntity giftIndexEntity = new GiftIndexEntity();
            giftIndexEntity.createTime = currentTimeMillis;
            giftIndexEntity.sendIndex = 1;
            hashMap.put(b.markId, giftIndexEntity);
            this.f5025y1.put(resultData.userId, hashMap);
            b.sendIndex = giftIndexEntity.sendIndex;
        } else {
            Map<String, GiftIndexEntity> map = this.f5025y1.get(resultData.userId);
            GiftIndexEntity giftIndexEntity2 = map.get(b.markId);
            if (giftIndexEntity2 == null) {
                giftIndexEntity2 = new GiftIndexEntity();
                giftIndexEntity2.createTime = currentTimeMillis;
                giftIndexEntity2.sendIndex = 1;
                map.put(b.markId, giftIndexEntity2);
            } else {
                if (currentTimeMillis - giftIndexEntity2.createTime < NumberUtils.formatMillisecond(b.active_time + b.duration)) {
                    giftIndexEntity2.sendIndex++;
                } else {
                    giftIndexEntity2.sendIndex = 1;
                }
                giftIndexEntity2.createTime = currentTimeMillis;
            }
            b.sendIndex = giftIndexEntity2.sendIndex;
        }
        b.sendUserName = resultData.userName;
        b.userId = resultData.userId;
        b.avatar = resultData.avatar;
        b.role = resultData.role;
        b.userRole = resultData.userRole;
        b.expGrade = AppUtils.formatExpGrade(resultData.expGrade);
        b.sex = resultData.sex;
        b.nobilityType = resultData.nobilityType;
        b.guardType = NumberUtils.string2int(resultData.guardType);
        b.openId = resultData.openId;
        b.appId = resultData.appId;
        b.giftNum = resultData.giftNum;
        if (z2) {
            if (z && (fVar = this.f4922Y1) != null) {
                fVar.m1038b(b);
            }
            if (b.sendIndex == 0) {
                b.sendIndex = 1;
            }
        } else if (b.isBigAnim()) {
            WsManager fVar2 = this.f4922Y1;
            if (fVar2 != null) {
                fVar2.m1038b(b);
            }
            if (b.sendIndex == 0) {
                b.sendIndex = 1;
            }
        }
        if (NumberUtils.string2int(resultData.giftNum) > 1) {
            m18017a(resultData, AppUtils.appendBatchGiftString(b), 1);
        } else if (b.isBigAnim()) {
            m18017a(resultData, AppUtils.appendGiftStringWithIndex(b), 1);
        } else {
            int i = b.sendIndex;
            if (i == 1) {
                m18017a(resultData, AppUtils.appendGiftStringNoIndex(b), 1);
            } else if (i != 0 && i % 10 == 0) {
                m18017a(resultData, AppUtils.appendGiftStringWithIndex(b), 1);
            }
        }
        m17853e(b);
        m18095P1();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: a */
    public void mo3008a(String str, String str2, LiveInitInfoEntity liveInitInfoEntity, boolean z, boolean z2) {
        CharSequence charSequence;
        if (liveInitInfoEntity != null && TextUtils.equals(this.f4986o2, str)) {
            this.f5006t2 = liveInitInfoEntity.f4642k;
            this.f4982n2 = liveInitInfoEntity.liveDto;
            this.f4859I2 = liveInitInfoEntity.myUserDto;
            this.f4859I2.setUserId(UserInfoManager.getInstance().getUserId());
            if (TextUtils.equals(str2, "2")) {
                AnchorEntity anchorEntity = liveInitInfoEntity.anchorDto;
                AnchorEntity anchorEntity2 = this.f4839D2;
                anchorEntity2.userId = anchorEntity.userId;
                anchorEntity2.appId = anchorEntity.appId;
                anchorEntity2.openId = anchorEntity.openId;
                anchorEntity2.tag = anchorEntity.tag;
                anchorEntity2.avatar = anchorEntity.avatar;
                anchorEntity2.sex = anchorEntity.sex;
                anchorEntity2.nickname = anchorEntity.nickname;
                anchorEntity2.expGrade = anchorEntity.expGrade;
                this.f4843E2 = anchorEntity2.userId;
                this.f4847F2 = anchorEntity2.appId;
            }
            this.f4953g1 = liveInitInfoEntity.isLiving();
            LiveItemEntity liveItemEntity = this.f4982n2;
            this.f4990p2 = liveItemEntity.liveCount;
            AnchorEntity anchorEntity3 = this.f4839D2;
            anchorEntity3.liveCount = this.f4990p2;
            anchorEntity3.topic = liveItemEntity.topic;
            this.f4998r2 = liveItemEntity.ticketPrice;
            this.f4899S2 = NumberUtils.string2int(liveItemEntity.liveType);
            LiveItemEntity liveItemEntity2 = this.f4982n2;
            this.f4911V2 = liveItemEntity2.gameId;
            this.f4881O0 = liveItemEntity2.speakLevel;
            this.f4993q1 = UserInfoManager.getInstance().isInBanGroup();
            if (TextUtils.equals(this.f4859I2.getUserId(), this.f4839D2.userId)) {
                this.f4859I2.setRole("1");
            }
            this.f4981n1 = this.f4982n2.isBanAll();
            this.f4977m1 = this.f4859I2.isSuperBanPost();
            m18157G0();
            this.f4965j1 = AppUtils.getNobilityTypeThresholdForHasPreventBanned();
            this.f4855H2 = m17898c(liveInitInfoEntity.guardDto);
            this.f4831B2 = liveInitInfoEntity.formatMyselfEnterMessageEvent();
            int string2int = NumberUtils.string2int(this.f4982n2.postIntervalTimes);
            if (string2int >= 0) {
                this.f4857I0 = string2int;
            }
            m17784j(this.f4982n2.topic);
            this.f4877N0.set(NumberUtils.string2long(this.f4982n2.onlineUserCount));
            InputTextMsgForAudienceDialog a4Var = this.f4928a0;
            if (a4Var != null) {
                a4Var.m3481a(NumberUtils.string2int(this.f4855H2.userGuardType));
                this.f4928a0.m3472b(AppUtils.getGradeSet10CharacterLimit());
                this.f4928a0.m3467c(this.f4859I2.getRole());
                this.f4928a0.m3465d(this.f4859I2.getExpGrade());
            }
            if (AppUtils.isNobilityUser()) {
                ((SLLivePresenter) this.mPresenter).m4033n();
            }
            if (this.f4982n2.isEnableHdLottery()) {
                LiveItemEntity liveItemEntity3 = this.f4982n2;
                charSequence = "2";
                m17955a(liveItemEntity3.liveDrawRecordId, liveItemEntity3.prizeName, liveItemEntity3.prizeNum, liveItemEntity3.liveDrawScope, liveItemEntity3.giftMarkId, liveItemEntity3.joinNum, liveItemEntity3.giftName, liveItemEntity3.giftPrice, liveItemEntity3.giftImg, NumberUtils.string2long(liveItemEntity3.liveDrawTimeRemain), this.f4982n2.drawStatus);
            } else {
                charSequence = "2";
            }
            if (!this.f4879N2 || TextUtils.equals(charSequence, this.f5002s2) || z2) {
                this.f4893R0 = this.f4982n2.getDefPullStreamUrlStr();
                m18168E1();
            }
            this.f4851G2.pullStreamUrl = this.f4982n2.getDefPullStreamUrlStr();
            m18121L1();
            m17937b(256, true);
            if (m17719r0() && !DBUtils.m1529e(str, this.f4990p2)) {
                long string2long = NumberUtils.string2long(this.f4982n2.anchorContribution, -1L);
                if (string2long != -1) {
                    long longValue = string2long + new Double(AppUtils.getFormatVirtualGold(this.f4998r2)).longValue();
                    this.f4982n2.anchorContribution = String.valueOf(longValue);
                }
            }
            this.f4947f.m16265a(this.f4982n2, this.f4839D2, this.f4855H2);
            if (z && m17735p0()) {
                m17725q1();
                m18053X0();
                LivePayEnterView livePayEnterView = this.f5023y;
                if (livePayEnterView != null) {
                    livePayEnterView.m16279d();
                }
                if (this.f5014v2) {
                    DBUtils.m1552a(str, this.f4990p2, String.valueOf(System.currentTimeMillis()));
                }
                showToast(R$string.fq_pay_live_ticket_verification_toast);
            }
            if (z2) {
                m18175D1();
                this.f4909V0 = AppUtils.formatLiveSocketUrl(this.f4982n2.wsAddress, str, this.f4990p2, this.f4859I2.getUserId(), "2", this.f5006t2);
                m17792i0();
            } else if (!this.f4969k1) {
                m18022a(liveInitInfoEntity);
            }
        }
    }

    /* renamed from: c */
    public final void m17883c(boolean z, String str, String str2) {
        if (!z) {
            this.f4842E1.remove(str);
            DBUtils.m1542b(str, false);
            showToast(getString(R$string.fq_cancel_shielded, str2));
        } else if (!this.f4842E1.contains(str)) {
            this.f4842E1.add(str);
            DBUtils.m1542b(str, true);
            showToast(getString(R$string.fq_shielded) + str2);
        }
        WsManager fVar = this.f4922Y1;
        if (fVar != null) {
            fVar.m1015i(MessageHelper.m1067a(this.f4986o2, str, z));
        }
    }

    /* renamed from: b */
    public final void m17914b(String str) {
        this.f4985o1 = true;
        this.f4913W0 = str;
        if (this.f4928a0 != null) {
            if (!this.f4981n1 && !this.f4977m1) {
                this.f4928a0.m3470b(C5991i.m1484b(this.f4913W0));
            }
            m18061W();
        }
    }

    /* renamed from: h */
    public final void m17804h(boolean z) {
        if (z) {
            showToast(R$string.fq_gift_res_update);
        }
        if (!this.f4929a1) {
            this.f4929a1 = true;
            ((SLLivePresenter) this.mPresenter).m4042k();
        }
        m17967a(new Runnable() { // from class: e.t.a.h.a.b.u1
            @Override // java.lang.Runnable
            public final void run() {
                SLLiveFragment.this.m18136J0();
            }
        });
    }

    /* renamed from: f */
    public /* synthetic */ void m17829f(List list) {
        this.f4955h.m16325a(list);
        m18040a(10001, 1000L);
    }

    /* renamed from: b */
    public /* synthetic */ void m17911b(String str, String str2, int i, boolean z) {
        if (i == 3) {
            m18056X();
            m17883c(z, str, str2);
        }
    }

    /* renamed from: c */
    public /* synthetic */ void m17895c(SocketMessageEvent.ResultData resultData, String str) {
        if (!resultData.isEnterGuardType() || !AppUtils.hasCar(resultData.carId)) {
            if (resultData.isEnterGuardType()) {
                this.f4995r.m16364a(resultData.guardType, GlideUtils.getGuardSVGADynamicEntity(this.mContext, resultData.avatar, resultData.userName, str, resultData.guardType));
            } else if (TextUtils.equals(this.f4859I2.getUserId(), resultData.userId)) {
                this.f4890Q1.set(false);
                this.f4995r.m16372a(resultData, true);
            } else if (resultData.isOnPlayCarAnim()) {
                this.f4890Q1.set(false);
                this.f4995r.m16372a(resultData, true);
            } else {
                this.f4886P1.set(true);
            }
        } else if (TextUtils.equals(this.f4859I2.getUserId(), resultData.userId)) {
            this.f4995r.m16364a(resultData.guardType, GlideUtils.getGuardSVGADynamicEntity(this.mContext, resultData.avatar, resultData.userName, str, resultData.guardType));
            this.f4995r.m16372a(resultData, false);
            this.f4890Q1.set(false);
        } else {
            this.f4995r.m16364a(resultData.guardType, GlideUtils.getGuardSVGADynamicEntity(this.mContext, resultData.avatar, resultData.userName, str, resultData.guardType));
            if (resultData.isOnPlayCarAnim()) {
                this.f4890Q1.set(false);
                this.f4995r.m16372a(resultData, false);
            }
        }
    }

    /* renamed from: f */
    public final void m17830f(final String str) {
        RxTimerUtils.m1129a().m1128a(this.mContext, 200L, TimeUnit.MILLISECONDS, new RxTimerUtils.AbstractC6051d() { // from class: e.t.a.h.a.b.z1
            @Override // p067e.p304t.p305a.p432i.RxTimerUtils.AbstractC6051d
            /* renamed from: a */
            public final void mo1123a(long j) {
                SLLiveFragment.this.m17964a(str, j);
            }
        });
    }

    /* renamed from: b */
    public final void m17912b(final String str, final String str2) {
        LiveActionBottomDialog.m15522a("5", new LiveActionBottomDialog.AbstractC2521b() { // from class: e.t.a.h.a.b.m2
            @Override // com.slzhibo.library.p018ui.view.dialog.LiveActionBottomDialog.AbstractC2521b
            /* renamed from: a */
            public final void mo4310a(int i, boolean z) {
                SLLiveFragment.this.m17863d(str, str2, i, z);
            }
        }).show(getChildFragmentManager());
    }

    /* renamed from: b */
    public final void m17909b(boolean z, String str, String str2) {
        WsManager fVar = this.f4922Y1;
        if (fVar != null) {
            fVar.m1029d(MessageHelper.m1068a(this.f4986o2, str, str2, z));
        }
    }

    /* renamed from: b */
    public void m17913b(String str, int i) {
        if (TextUtils.equals(this.f4859I2.getUserId(), this.f4843E2)) {
            this.f4859I2.setRole("1");
            InputTextMsgForAudienceDialog a4Var = this.f4928a0;
            if (a4Var != null) {
                a4Var.m3467c(this.f4859I2.getRole());
            }
        }
        if (AppUtils.isAudience(this.f4859I2.getRole())) {
            if (AppUtils.isGuardUser(NumberUtils.string2int(this.f4855H2.userGuardType)) || AppUtils.isNobilityUser() || NumberUtils.string2int(this.f4881O0) <= NumberUtils.string2int(this.f4859I2.getExpGrade())) {
                if (!AppUtils.isNobilityUser()) {
                    this.f4861J0.incrementAndGet();
                    if (this.f4857I0 == 0) {
                        this.f4861J0.getAndSet(2);
                    } else {
                        if (this.f4861J0.get() == 3) {
                            m17788j(this.f4857I0 * 3);
                        }
                        if (this.f4861J0.get() > 3) {
                            ChatTipDialog.m14697a(String.format(getString(R$string.fq_text_CD), Long.valueOf(this.f4865K0))).show(getChildFragmentManager(), "CD");
                            return;
                        }
                    }
                }
                if (TextUtils.equals(str, this.f4905U0)) {
                    ChatTipDialog.m14697a(getString(R$string.fq_text_same_content)).show(getChildFragmentManager(), "same_content");
                    return;
                }
                this.f4905U0 = str;
            } else {
                ChatTipDialog.m14696a(getString(R$string.fq_banned_speak_level_tip, this.f4881O0), true).show(getChildFragmentManager(), "speakLevel");
                return;
            }
        }
        if (this.f4993q1) {
            final ChatEntity chatEntity = new ChatEntity();
            chatEntity.setMsgSendName(UserInfoManager.getInstance().getUserNickname());
            chatEntity.setMsgText(str);
            chatEntity.setMsgType(3);
            chatEntity.setSex(UserInfoManager.getInstance().getUserSex());
            chatEntity.setRole(this.f4859I2.getRole());
            chatEntity.setUserRole(this.f4859I2.getUserRole());
            chatEntity.setUid(this.f4859I2.getUserId());
            chatEntity.setUserAvatar(UserInfoManager.getInstance().getAvatar());
            chatEntity.setExpGrade(this.f4859I2.getExpGrade());
            chatEntity.setGuardType(NumberUtils.string2int(this.f4855H2.userGuardType));
            chatEntity.setWeekStar(this.f4867K2);
            chatEntity.setDanmuType(i);
            chatEntity.setNobilityType(this.f4863J2);
            chatEntity.setMarkUrls(this.f4859I2.getMarkUrls());
            this.f4955h.m16332a(chatEntity);
            if (i == 1 || i == 2) {
                m17915b(new Runnable() { // from class: e.t.a.h.a.b.b0
                    @Override // java.lang.Runnable
                    public final void run() {
                        SLLiveFragment.this.m17854e(chatEntity);
                    }
                });
                return;
            }
            return;
        }
        WsManager fVar = this.f4922Y1;
        if (fVar != null) {
            fVar.m1037b(MessageHelper.m1073a(str, i));
        }
    }

    /* renamed from: e */
    public final void m17852e(SocketMessageEvent.ResultData resultData) {
        final ChatEntity chatEntity = new ChatEntity();
        chatEntity.setMsgText(resultData.content);
        chatEntity.setPropId(resultData.gameId);
        chatEntity.setMsgType(16);
        m17967a(new Runnable() { // from class: e.t.a.h.a.b.u2
            @Override // java.lang.Runnable
            public final void run() {
                SLLiveFragment.this.m17900c(chatEntity);
            }
        });
    }

    /* renamed from: e */
    public /* synthetic */ void m17846e(String str) {
        m17784j(str);
        ChatEntity chatEntity = new ChatEntity();
        chatEntity.setMsgType(8);
        chatEntity.setMsgText(str);
        this.f4955h.m16332a(chatEntity);
    }

    /* renamed from: e */
    public /* synthetic */ void m17855e(View view) {
        m18148H1();
    }

    /* renamed from: d */
    public /* synthetic */ void m17875d(ChatEntity chatEntity) {
        this.f4955h.m16332a(chatEntity);
    }

    /* renamed from: e */
    public /* synthetic */ void m17854e(ChatEntity chatEntity) {
        this.f4947f.m16267a(chatEntity);
    }

    /* renamed from: c */
    public final GuardItemEntity m17898c(GuardItemEntity guardItemEntity) {
        if (guardItemEntity == null) {
            GuardItemEntity guardItemEntity2 = new GuardItemEntity();
            AnchorEntity anchorEntity = this.f4839D2;
            guardItemEntity2.anchorId = anchorEntity.userId;
            guardItemEntity2.anchorName = anchorEntity.nickname;
            guardItemEntity2.expGrade = this.f4859I2.getExpGrade();
            guardItemEntity2.anchorGuardCount = this.f4982n2.anchorGuardCount;
            guardItemEntity2.liveCount = this.f4990p2;
            return guardItemEntity2;
        }
        AnchorEntity anchorEntity2 = this.f4839D2;
        guardItemEntity.anchorId = anchorEntity2.userId;
        guardItemEntity.anchorName = anchorEntity2.nickname;
        guardItemEntity.expGrade = this.f4859I2.getExpGrade();
        guardItemEntity.anchorGuardCount = this.f4982n2.anchorGuardCount;
        guardItemEntity.liveCount = this.f4990p2;
        return guardItemEntity;
    }

    /* renamed from: d */
    public final void m17872d(SocketMessageEvent.ResultData resultData) {
        this.f4981n1 = resultData.isBanAll();
        m17967a(new Runnable() { // from class: e.t.a.h.a.b.f1
            @Override // java.lang.Runnable
            public final void run() {
                SLLiveFragment.this.m17679x0();
            }
        });
        m18017a(resultData, getString(this.f4981n1 ? R$string.fq_text_input_banned_hint : R$string.fq_anchor_cancel_banned), 5);
    }

    /* renamed from: e */
    public /* synthetic */ void m17845e(boolean z) {
        m18182C1();
        dismissDialogFragment(this.f5008u0);
        this.f5008u0 = null;
        this.f5007u.m16422c();
        if (z) {
            ((SLLivePresenter) this.mPresenter).m4067c(this.f4986o2, this.f4990p2);
        }
    }

    /* renamed from: d */
    public final void m17861d(boolean z, final String str, final String str2) {
        LiveActionBottomDialog.m15521a("2", z, new LiveActionBottomDialog.AbstractC2521b() { // from class: e.t.a.h.a.b.y0
            @Override // com.slzhibo.library.p018ui.view.dialog.LiveActionBottomDialog.AbstractC2521b
            /* renamed from: a */
            public final void mo4310a(int i, boolean z2) {
                SLLiveFragment.this.m17911b(str, str2, i, z2);
            }
        }).show(getChildFragmentManager());
    }

    /* renamed from: d */
    public /* synthetic */ void m17863d(String str, String str2, int i, boolean z) {
        WsManager fVar;
        m18056X();
        if (i == 2) {
            WsManager fVar2 = this.f4922Y1;
            if (fVar2 != null) {
                fVar2.m1013j(MessageHelper.m1063b(this.f4986o2, str, str2));
            }
        } else if (i == 4 && (fVar = this.f4922Y1) != null) {
            fVar.m1011k(MessageHelper.m1062b(this.f4986o2, this.f4990p2, str, str2, String.valueOf(this.f4899S2)));
        }
    }

    /* renamed from: d */
    public final void m17873d(final GuardItemEntity guardItemEntity) {
        this.f4855H2 = guardItemEntity;
        this.f4940d0 = GuardListDialog.m15678a(2, guardItemEntity, new View.OnClickListener() { // from class: e.t.a.h.a.b.t2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SLLiveFragment.this.m18026a(guardItemEntity, view);
            }
        });
        this.f4940d0.show(getChildFragmentManager());
    }

    /* renamed from: c */
    public final void m17884c(boolean z) {
        PrivateMsgDialog privateMsgDialog = this.f4960i0;
        if (privateMsgDialog != null && privateMsgDialog.isAdded()) {
            this.f4960i0.m15221d(z);
        }
    }

    /* renamed from: c */
    public final void m17901c(BannerEntity bannerEntity) {
        this.f4968k0 = WebViewDialog.m14804a(bannerEntity.name, bannerEntity.url);
        this.f4968k0.show(getChildFragmentManager());
    }

    /* renamed from: d */
    public final void m17862d(final boolean z) {
        m17967a(new Runnable() { // from class: e.t.a.h.a.b.l
            @Override // java.lang.Runnable
            public final void run() {
                SLLiveFragment.this.m17845e(z);
            }
        });
    }

    /* renamed from: d */
    public /* synthetic */ void m17876d(View view) {
        m18085R0();
    }

    /* renamed from: c */
    public final void m17894c(YYLinkApplyEntity yYLinkApplyEntity) {
        if (yYLinkApplyEntity != null) {
            C2085q1 q1Var = new C2085q1();
            if (this.f5016w0 == null) {
                this.f5016w0 = YYLinkActionMenuDialog.m14775a(this.f4986o2, String.valueOf(this.f4990p2), yYLinkApplyEntity, q1Var);
                this.f5016w0.show(getChildFragmentManager());
                return;
            }
            this.f5013v1 = new Bundle();
            this.f5013v1.putString(ConstantUtils.RESULT_ID, this.f4986o2);
            this.f5013v1.putString(ConstantUtils.RESULT_COUNT, String.valueOf(this.f4990p2));
            this.f5013v1.putParcelable(ConstantUtils.RESULT_ITEM, yYLinkApplyEntity);
            this.f5016w0.setArguments(this.f5013v1);
            this.f5016w0.m14776a(q1Var);
            showDialogFragment(this.f5016w0);
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m17928b(SocketMessageEvent.ResultData resultData, String str) {
        if (!TextUtils.isEmpty(resultData.userId) || AppUtils.isChatEnterMsg(resultData.role, resultData.guardType, resultData.carId, resultData.nobilityType)) {
            m17843e0(resultData);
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
            this.f4955h.m16332a(chatEntity);
        } else {
            this.f4955h.setUserGradeInfo(str, resultData.userName);
        }
        this.f4878N1.set(true);
        ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue = this.f4830B1;
        if (concurrentLinkedQueue != null && !concurrentLinkedQueue.isEmpty()) {
            m18040a(10002, 1000L);
        }
    }

    /* renamed from: b */
    public final void m17915b(Runnable runnable) {
        synchronized (this.f4927Z2) {
            if (!(this.f4926Z1 == null || runnable == null)) {
                this.f4926Z1.post(runnable);
            }
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: a */
    public void mo3020a(int i, String str) {
        LivePayEnterView livePayEnterView;
        if (!AppUtils.isTokenInvalidErrorCode(i)) {
            if (AppUtils.isNoEnterLivePermissionErrorCode(i)) {
                m17816g(str);
            } else if (i == 200164 || i == 300004 || i == 200157 || i == 200171 || i == 200169 || i == 200165) {
                m18085R0();
            } else if (AppUtils.isKickOutErrorCode(i)) {
                m17684w1();
                m18085R0();
            } else if (i == 300006) {
                if (m17719r0() && (livePayEnterView = this.f5023y) != null) {
                    livePayEnterView.m16278e();
                }
                AppUtils.onRechargeListener(this.mContext);
            } else if (i == 200166) {
                this.f4990p2 = "";
                ((SLLivePresenter) this.mPresenter).m4094a(this.f4986o2, true);
            } else {
                this.f4889Q0 = true;
                m17937b(258, true);
                m18188B1();
                showToast(R$string.fq_live_room_loading_fail_tips);
                m17691v1();
            }
        }
    }

    /* renamed from: b */
    public final void m17934b(AnchorEntity anchorEntity) {
        if (this.f4948f0 == null) {
            this.f4948f0 = GiftWallDialog.m15699b(anchorEntity);
            this.f4948f0.show(getChildFragmentManager());
            return;
        }
        this.f5013v1 = new Bundle();
        this.f5013v1.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
        this.f4948f0.setArguments(this.f5013v1);
        showDialogFragment(this.f4948f0);
    }

    /* renamed from: b */
    public final boolean m17918b(BaseRxDialogFragment baseRxDialogFragment) {
        return baseRxDialogFragment != null && baseRxDialogFragment.isResumed();
    }

    /* renamed from: b */
    public final void m17933b(BannerEntity bannerEntity) {
        if (bannerEntity != null) {
            if (bannerEntity.isLiveSDKCallback()) {
                AppUtils.onCustomAdBannerClickListener(this.mContext, bannerEntity.url);
            } else if (bannerEntity.isGameComponents()) {
                ComponentsEntity localCacheComponentsById = CacheUtils.getLocalCacheComponentsById(bannerEntity.componentId);
                if (localCacheComponentsById == null || !localCacheComponentsById.isCacheLotteryComponents()) {
                    m17951a(true, localCacheComponentsById);
                } else {
                    m17747n1();
                }
            } else if (bannerEntity.isJumpLiveRoom()) {
                m17794i(bannerEntity.url);
            } else if (!bannerEntity.isJumpWebUrl()) {
            } else {
                if (bannerEntity.isJumpCustomUrl()) {
                    AppUtils.onSysWebView(this.mContext, bannerEntity.url);
                } else {
                    m17901c(bannerEntity);
                }
            }
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: a */
    public void mo3016a(CheckTicketEntity checkTicketEntity) {
        if (checkTicketEntity == null) {
            showToast(R$string.fq_room_info_fail);
            m18085R0();
            return;
        }
        this.f4994q2 = checkTicketEntity.chargeType;
        this.f4998r2 = checkTicketEntity.getPayLivePrice();
        LiveEntity liveEntity = this.f4851G2;
        liveEntity.chargeType = this.f4994q2;
        liveEntity.ticketPrice = this.f4998r2;
        liveEntity.isPrivateAnchor = checkTicketEntity.isPrivateAnchor;
        liveEntity.privateAnchorPrice = checkTicketEntity.privateAnchorPrice;
        liveEntity.appId = checkTicketEntity.anchorAppId;
        liveEntity.pullStreamUrl = checkTicketEntity.pullStreamUrl;
        liveEntity.liveStatus = checkTicketEntity.liveStatus;
        liveEntity.avatar = checkTicketEntity.avatar;
        liveEntity.liveCoverUrl = checkTicketEntity.getLiveCoverUrl();
        if (TextUtils.equals("2", this.f5002s2)) {
            m17841e1();
            m18121L1();
        }
        if (!checkTicketEntity.isNeedBuyTicket()) {
            if (this.f4851G2.isPayLiveTicket()) {
                this.f5010u2 = m17713s0();
                this.f5014v2 = false;
                this.f4994q2 = this.f4851G2.chargeType;
            }
            m17857d1();
        } else if (this.f4851G2.isTimePayLive()) {
            showToast(R$string.fq_pay_time_live_toast);
            m18085R0();
        } else if (DBUtils.m1529e(this.f4986o2, this.f4990p2)) {
            m17946a(false, true, false);
        } else {
            LivePayEnterView livePayEnterView = this.f5023y;
            if (livePayEnterView != null) {
                livePayEnterView.m16277f();
            } else {
                m17958a(this.f4994q2, this.f4998r2, checkTicketEntity.startTotalTime, checkTicketEntity.historyLiveEvaluation, checkTicketEntity.payLiveCount, checkTicketEntity.predictTicketEnd);
            }
        }
    }

    /* renamed from: b */
    public final void m17937b(int i, boolean z) {
        int i2 = 0;
        this.f4991q.setVisibility(z ? 0 : 4);
        this.f4967k.setVisibility(i == 256 ? 0 : 4);
        this.f4832C.setVisibility(i == 256 ? 0 : 4);
        LivePayEnterView livePayEnterView = this.f5023y;
        if (livePayEnterView != null) {
            livePayEnterView.setVisibility(i == 259 ? 0 : 4);
        }
        LiveEndInfoView liveEndInfoView = this.f4943e;
        if (liveEndInfoView != null) {
            if (i != 257) {
                i2 = 4;
            }
            liveEndInfoView.setVisibility(i2);
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m17936b(long j) {
        if (!C6047s.m1133c()) {
            showToast(R$string.fq_text_no_network);
        }
    }

    /* renamed from: b */
    public final void m17927b(YYLinkApplyEntity yYLinkApplyEntity) {
        this.f4903T2.set(NumberUtils.string2int(yYLinkApplyEntity.surplusNum) - 1);
        if (this.f4860J == null) {
            this.f4860J = new YYLikeSeatView(this.mContext);
            this.f4860J.setListener(new C2028c2());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 81;
            layoutParams.leftMargin = 20;
            layoutParams.rightMargin = 20;
            layoutParams.bottomMargin = 50;
            this.f4931b.addView(this.f4860J, layoutParams);
        }
        this.f4860J.m16050a(false);
        this.f4860J.setLikeCount(String.valueOf(this.f4903T2.get()));
        this.f4860J.setTargetName(yYLinkApplyEntity.userName);
        this.f4860J.setUserId(yYLinkApplyEntity.userId);
        this.f4860J.setVisibility(0);
        this.f4860J.m16047d();
    }

    /* renamed from: a */
    public final void m18022a(LiveInitInfoEntity liveInitInfoEntity) {
        m18117M0();
        if (m17735p0() || this.f4969k1) {
            this.f4970k2 = System.currentTimeMillis();
            LogEventUtils.m1175a("LeaveRoom", new RunnableC2055j(), 60000L, 10000L);
            if (m17735p0() && !TextUtils.equals(this.f4859I2.getUserId(), this.f4839D2.userId) && this.f4841E0) {
                this.f4841E0 = false;
                m17782j0();
            }
            m17882c0();
        } else {
            LiveEndEntity liveEndEntity = liveInitInfoEntity.lastLiveData;
            if (liveEndEntity == null) {
                liveEndEntity = new LiveEndEntity();
            }
            this.f4835C2 = liveEndEntity;
            LiveEndEntity liveEndEntity2 = this.f4835C2;
            AnchorEntity anchorEntity = this.f4839D2;
            liveEndEntity2.liveId = anchorEntity.liveId;
            liveEndEntity2.userId = anchorEntity.userId;
            liveEndEntity2.avatar = anchorEntity.avatar;
            liveEndEntity2.sex = anchorEntity.sex;
            liveEndEntity2.nickname = anchorEntity.nickname;
            liveEndEntity2.expGrade = anchorEntity.expGrade;
            m17908b0();
        }
        LogEventUtils.m1180a(this.f4839D2, this.f4986o2, this.f4859I2.expGrade, this.f4883O2);
        WatchRecordEntity watchRecordEntity = new WatchRecordEntity();
        watchRecordEntity.userId = this.f4859I2.getUserId();
        AnchorEntity anchorEntity2 = this.f4839D2;
        watchRecordEntity.liveId = anchorEntity2.liveId;
        watchRecordEntity.coverUrl = anchorEntity2.liveCoverUrl;
        watchRecordEntity.label = anchorEntity2.tag;
        watchRecordEntity.title = this.f4982n2.topic;
        watchRecordEntity.anchorNickname = anchorEntity2.nickname;
        watchRecordEntity.liveTime = System.currentTimeMillis();
        DBUtils.m1564a(watchRecordEntity);
    }

    /* renamed from: a */
    public final void m18034a(View view) {
        int i = 0;
        try {
            this.mImmersionBar = ImmersionBar.with(this.mActivity);
            this.mImmersionBar.transparentStatusBar().statusBarView(view.findViewById(R$id.title_top_view)).statusBarDarkFont(false).init();
        } catch (Exception unused) {
        }
        this.f4931b = (FrameLayout) view.findViewById(R$id.rl_play_root);
        this.f4935c = (RelativeLayout) view.findViewById(R$id.rl_live_bg);
        this.f4979n = (ImageView) view.findViewById(R$id.iv_private_message);
        this.f4983o = (TextView) view.findViewById(R$id.iv_input);
        this.f4947f = (LivePusherInfoView) view.findViewById(R$id.ll_pusher_info);
        this.f4967k = (RelativeLayout) view.findViewById(R$id.rl_control_layout);
        this.f4971l = (ImageView) view.findViewById(R$id.iv_anchor_cover);
        this.f4951g = (LiveLoadingView) view.findViewById(R$id.live_loading_view);
        this.f4939d = (ViewStub) view.findViewById(R$id.live_end_view);
        this.f4995r = (LiveAnimationView) view.findViewById(R$id.live_anim_view);
        this.f4955h = (LiveChatMsgView) view.findViewById(R$id.live_chat_msg_view);
        this.f4987p = view.findViewById(R$id.iv_gift);
        this.f4991q = (ImageView) view.findViewById(R$id.iv_closed);
        this.f4959i = (ViewStub) view.findViewById(R$id.live_guide_view);
        this.f5003t = (ComponentsView) view.findViewById(R$id.iv_components);
        this.f5007u = (LiveAdBannerBottomView) view.findViewById(R$id.live_bottom_banner_view);
        this.f5015w = (ComponentsView) view.findViewById(R$id.iv_recommend_components);
        this.f4999s = (GiftBoxView) this.f4947f.findViewById(R$id.gift_box_view);
        this.f5019x = (ViewStub) view.findViewById(R$id.pay_enter_view);
        this.f5027z = (ViewStub) view.findViewById(R$id.fq_pk_info_view);
        this.f4828B = view.findViewById(R$id.title_top_view);
        this.f4832C = (RelativeLayout) view.findViewById(R$id.rl_watermark_shadow_bg);
        this.f4836D = (TextView) view.findViewById(R$id.tv_watermark_title);
        this.f4840E = (TextView) view.findViewById(R$id.tv_watermark_room);
        this.f4844F = (TextView) view.findViewById(R$id.tv_watermark_url);
        this.f4848G = (ImageView) view.findViewById(R$id.iv_watermark_logo);
        this.f4856I = (ImageView) view.findViewById(R$id.iv_yy_link);
        this.f4864K = (ImageView) view.findViewById(R$id.iv_link_cover);
        this.f4852H = (YYLinkSeatListView) this.f4947f.findViewById(R$id.seat_list_view);
        this.f4872M = (ViewStub) view.findViewById(R$id.vs_ly_control_view);
        this.f4880O = (ViewStub) view.findViewById(R$id.vs_ly_command_view);
        this.f4975m = new SwipeAnimationController(this.mContext, this.f4967k);
        this.f4888Q = new LoadingDialog(this.mContext);
        ComponentsView componentsView = this.f5003t;
        if (!AppUtils.isEnableComponents()) {
            i = 8;
        }
        componentsView.setVisibility(i);
        this.f5003t.m16603a(R$drawable.fq_ic_live_game);
        if (AppUtils.isEnablePrivateMsg() || AppUtils.isEnableQMInteract()) {
            this.f5011v = new QBadgeView(this.mContext);
            this.f5011v.m14235a(this.f4979n).mo2723a(-1).mo2724a(1.0f, true).mo2721a(true).mo2719b(8388661).mo2718c(ContextCompat.getColor(this.mContext, R$color.fq_colorRed)).mo2722a(-1, 1.0f, true);
            m18128K1();
        }
        this.f4928a0 = new InputTextMsgForAudienceDialog(this.mActivity, this);
        this.f4892R = TransDialog.m14647a(new View.OnClickListener() { // from class: e.t.a.h.a.b.i0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SLLiveFragment.this.m17902c(view2);
            }
        });
        this.f4972l0 = new ComponentsWebViewDialog(this.mContext, new C2095u());
        this.f4980n0 = new HdLotteryDrawingDialog(this.mContext, R$style.fq_GeneralDialogStyle, new C2098v());
    }

    /* renamed from: a */
    public /* synthetic */ void m17968a(Object obj) {
        m17762l1();
    }

    /* renamed from: a */
    public /* synthetic */ void m18036a(DialogInterface dialogInterface) {
        m17815g(false);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: a */
    public void mo3021a() {
        EventBus.m309d().m312b(new AttentionEvent());
        EventBus.m309d().m312b(new LiveTopAttentionEvent());
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: a */
    public void mo3014a(MyAccountEntity myAccountEntity) {
        if (myAccountEntity == null) {
            this.f4933b1 = true;
            return;
        }
        this.f4933b1 = false;
        if (!TextUtils.isEmpty(myAccountEntity.getAccountBalance())) {
            if (this.f4924Z != null) {
                this.f4869L0 = NumberUtils.string2Double(myAccountEntity.getAccountBalance());
                this.f4924Z.m15792b(this.f4869L0);
            }
            if (this.f4932b0 != null) {
                this.f4869L0 = NumberUtils.string2Double(myAccountEntity.getAccountBalance());
                this.f4932b0.m15435a(this.f4869L0);
            }
        }
        if (!TextUtils.isEmpty(myAccountEntity.score) && this.f4924Z != null) {
            this.f4873M0 = NumberUtils.string2Double(myAccountEntity.score);
            this.f4924Z.m15786c(NumberUtils.string2Double(myAccountEntity.score));
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: a */
    public void mo3013a(OnLineUsersEntity onLineUsersEntity) {
        if (!(onLineUsersEntity == null || onLineUsersEntity.getUserEntityList() == null)) {
            this.f4947f.m16253a(onLineUsersEntity.getUserEntityList());
        }
        this.f4947f.m16251b(onLineUsersEntity.vipCount);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: a */
    public void mo3015a(GuardItemEntity guardItemEntity) {
        LivePusherInfoView livePusherInfoView = this.f4947f;
        if (livePusherInfoView != null) {
            livePusherInfoView.m16266a(guardItemEntity);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: a */
    public void mo3019a(long j) {
        this.f4877N0.set(j);
        this.f4947f.setLivePopularityCount(this.f4877N0.get());
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: a */
    public void mo3010a(TrumpetStatusEntity trumpetStatusEntity) {
        this.f4962i2 = trumpetStatusEntity.isEnable();
        this.f4966j2.set(trumpetStatusEntity.count);
        InputTextMsgForAudienceDialog a4Var = this.f4928a0;
        if (a4Var != null) {
            a4Var.m3474a(trumpetStatusEntity.isEnable(), trumpetStatusEntity.count);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: a */
    public void mo3012a(PropConfigEntity propConfigEntity) {
        ComposeSuccessDialog a = ComposeSuccessDialog.m14691a(propConfigEntity.propUrl);
        a.show(getChildFragmentManager());
        a.setOnDismissListener(new BaseRxDialogFragment.AbstractC2793a() { // from class: e.t.a.h.a.b.f2
            @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment.AbstractC2793a
            /* renamed from: a */
            public final void mo4312a(BaseRxDialogFragment baseRxDialogFragment) {
                SLLiveFragment.this.m17865d(baseRxDialogFragment);
            }
        });
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: a */
    public void mo3017a(BoomStatusEntity boomStatusEntity) {
        LotteryBoomDetailEntity lotteryBoomDetailEntity = boomStatusEntity.rich;
        LotteryBoomDetailEntity lotteryBoomDetailEntity2 = boomStatusEntity.normal;
        if (lotteryBoomDetailEntity != null && lotteryBoomDetailEntity.boomStatus > -1) {
            m17965a(lotteryBoomDetailEntity.boomPropUrl, lotteryBoomDetailEntity.boomMultiple, lotteryBoomDetailEntity.boomRemainTime, lotteryBoomDetailEntity.boomTotalTime, 20);
        } else if (lotteryBoomDetailEntity2 == null || lotteryBoomDetailEntity2.boomStatus <= -1) {
            m18074T0();
        } else {
            m17965a(lotteryBoomDetailEntity2.boomPropUrl, lotteryBoomDetailEntity2.boomMultiple, lotteryBoomDetailEntity2.boomRemainTime, lotteryBoomDetailEntity2.boomTotalTime, 1);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: a */
    public void mo3006a(boolean z, boolean z2, PKRecordEntity pKRecordEntity) {
        if (z) {
            m17953a(pKRecordEntity.anchorALiveId, pKRecordEntity.anchorAFP, pKRecordEntity.anchorAPopularity, pKRecordEntity.anchorAAssists, pKRecordEntity.anchorBLiveId, pKRecordEntity.anchorBFP, pKRecordEntity.anchorBPopularity, pKRecordEntity.anchorBAssists, z2);
        } else {
            m17954a(pKRecordEntity.anchorALiveId, pKRecordEntity.anchorAFP, pKRecordEntity.anchorAPopularity, pKRecordEntity.anchorAAssists, pKRecordEntity.anchorBLiveId, pKRecordEntity.anchorBFP, pKRecordEntity.anchorBPopularity, pKRecordEntity.anchorBAssists);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: a */
    public void mo3007a(String str, List<BannerEntity> list) {
        LivePusherInfoView livePusherInfoView;
        LiveAdBannerBottomView liveAdBannerBottomView;
        LivePusherInfoView livePusherInfoView2;
        AnchorEntity anchorEntity = this.f4839D2;
        String str2 = anchorEntity == null ? "" : anchorEntity.openId;
        if (TextUtils.equals(str, "2") && (livePusherInfoView2 = this.f4947f) != null) {
            livePusherInfoView2.m16254a(this.f4847F2, str2, list);
        }
        if (TextUtils.equals(str, "7") && (liveAdBannerBottomView = this.f5007u) != null) {
            liveAdBannerBottomView.m16440a(this.f4847F2, str2, list);
        }
        if (TextUtils.equals(str, "3") && (livePusherInfoView = this.f4947f) != null) {
            livePusherInfoView.m16246b(this.f4847F2, str2, list);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: a */
    public void mo3018a(BannerEntity bannerEntity) {
        if (!TextUtils.isEmpty(bannerEntity.content)) {
            ChatEntity chatEntity = new ChatEntity();
            chatEntity.setMsgType(10);
            chatEntity.setMsgText(bannerEntity.content);
            this.f4955h.m16332a(chatEntity);
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m17969a(Long l) throws Exception {
        if (this.f4934b2 != null && this.f4954g2.m1301b() != null) {
            this.f4954g2.m1301b().mo1271c();
        }
    }

    @Override // com.slzhibo.library.p018ui.view.gift.GiftFrameLayout.AbstractC2801f
    /* renamed from: a */
    public void mo14578a(GiftAnimModel dVar) {
        if (this.f4859I2 != null && TextUtils.equals(dVar.m3256n(), this.f4859I2.getUserId())) {
            if (dVar.f18922x) {
                this.f5021x1.get(dVar.m3280d()).countDownStartTime = System.currentTimeMillis();
                return;
            }
            this.f5017w1.get(dVar.m3280d()).countDownStartTime = System.currentTimeMillis();
        }
    }

    @Override // p067e.p304t.p305a.p449j.p450a.BackgroundSocketCallBack
    /* renamed from: a */
    public void mo1085a(GiftItemEntity giftItemEntity) {
        this.f4901T0 = giftItemEntity.userId;
        m17899c(giftItemEntity);
    }

    /* renamed from: a */
    public final void m18031a(BackpackItemEntity backpackItemEntity, boolean z) {
        if (!C6047s.m1133c() || m17706t0()) {
            showToast(R$string.fq_text_no_network_send_prop);
        } else if (backpackItemEntity == null) {
            showToast(R$string.fq_please_choose_prop);
        } else {
            GiftBackpackDialog giftBackpackDialog = this.f4924Z;
            if (giftBackpackDialog != null && giftBackpackDialog.isResumed()) {
                this.f4924Z.m15770h(z);
            }
            WsManager fVar = this.f4922Y1;
            if (fVar != null) {
                fVar.m1017h(MessageHelper.m1071a("1", backpackItemEntity.f4627id, this.f4990p2));
            }
        }
    }

    /* renamed from: a */
    public final void m18029a(GiftDownloadItemEntity giftDownloadItemEntity) {
        if (giftDownloadItemEntity != null) {
            GiftItemEntity b = GiftDownLoadManager.m4388g().m4403b(giftDownloadItemEntity);
            if (!C6047s.m1133c()) {
                showToast(R$string.fq_text_no_network_send_gift);
            } else if (m17706t0()) {
                showToast(R$string.fq_text_network_error_send_gift);
            } else if (b == null) {
                showToast(R$string.fq_please_choose_gift);
            } else if (this.f4933b1) {
                showToast(R$string.fq_userover_loading_fail);
                this.f4924Z.m15791b(R$string.fq_userover_loading);
                ((SLLivePresenter) this.mPresenter).m4031o();
            } else if (!m17931b(b)) {
                dismissDialogFragment(this.f4924Z);
                if (!b.isScoreGift()) {
                    AppUtils.onRechargeListener(this.mContext);
                    LogEventUtils.m1158d(getString(R$string.fq_gift_recharge_entrance));
                } else if (AppUtils.isEnableScore()) {
                    AppUtils.onScoreListener(this.mContext);
                } else {
                    showToast(R$string.fq_score_not_enough_tips);
                }
            } else if (!GiftDownLoadManager.m4388g().m4410a(b)) {
                m17804h(true);
            } else {
                GiftBackpackDialog giftBackpackDialog = this.f4924Z;
                if (giftBackpackDialog != null && giftBackpackDialog.isResumed()) {
                    this.f4924Z.m15770h(false);
                }
                String a = NetworkUtils.m21366a(true);
                b.userId = this.f4859I2.getUserId();
                b.avatar = UserInfoManager.getInstance().getAvatar();
                b.role = this.f4859I2.getRole();
                b.anchorId = this.f4843E2;
                b.anchorName = this.f4839D2.nickname;
                b.liveId = this.f4986o2;
                b.expGrade = this.f4859I2.getExpGrade();
                b.liveCount = this.f4990p2;
                if (TextUtils.isEmpty(a)) {
                    a = "172.19.24.10";
                }
                b.clientIp = a;
                b.guardType = NumberUtils.string2int(this.f4855H2.userGuardType);
                if (b.isScoreGift()) {
                    this.f4873M0 -= NumberUtils.mul(this.f4924Z.m15763r(), NumberUtils.string2Double(b.price));
                    if (this.f4873M0 < 0.0d) {
                        this.f4873M0 = 0.0d;
                    }
                    this.f4924Z.m15786c(this.f4873M0);
                } else {
                    this.f4869L0 -= NumberUtils.mul(this.f4924Z.m15763r(), NumberUtils.string2Double(b.price));
                    if (this.f4869L0 < 0.0d) {
                        this.f4869L0 = 0.0d;
                    }
                    this.f4924Z.m15792b(this.f4869L0);
                }
                WsManager fVar = this.f4922Y1;
                if (fVar != null) {
                    fVar.m1026e(MessageHelper.m1078a(b));
                }
            }
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m17970a(GiftAnimModel dVar, GiftItemEntity giftItemEntity) {
        this.f4995r.m16366a(dVar, giftItemEntity);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISLLiveView
    /* renamed from: a */
    public void mo3009a(WSAddressEntity wSAddressEntity) {
        this.f4909V0 = AppUtils.formatLiveSocketUrl(wSAddressEntity.wsAddress, this.f4986o2, this.f4990p2, this.f4859I2.getUserId(), "2", wSAddressEntity.f4650k);
        WsManager fVar = this.f4922Y1;
        if (fVar != null) {
            fVar.m1034b(this.f4909V0);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x06a4, code lost:
        if (r1.equals("1") != false) goto L_0x06a8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:377:0x071c, code lost:
        if (r1.equals("recommend") != false) goto L_0x0734;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x06aa  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x06c3  */
    @Override // p067e.p304t.p305a.p449j.p450a.BackgroundSocketCallBack
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo1084a(SocketMessageEvent socketMessageEvent) {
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
                        m17804h(false);
                        return;
                    } else if (c2 == 1) {
                        this.f4985o1 = true;
                        this.f4913W0 = socketMessageEvent.resultData.remainTime;
                        m17967a(new Runnable() { // from class: e.t.a.h.a.b.h1
                            @Override // java.lang.Runnable
                            public final void run() {
                                SLLiveFragment.this.m18157G0();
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
                if (str.equals("-2")) {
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
            if (resultData != null && !this.mActivity.isFinishing() && this.f4930a2 != null && this.f4926Z1 != null) {
                String str2 = socketMessageEvent.messageType;
                switch (str2.hashCode()) {
                    case -1981791680:
                        if (str2.equals("msgBroadcast")) {
                            c = 28;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1603387347:
                        if (str2.equals("openNobilityBroadcast")) {
                            c = 20;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1598856750:
                        if (str2.equals("banPostAll")) {
                            c = '\b';
                            break;
                        }
                        c = 65535;
                        break;
                    case -1483460454:
                        if (str2.equals("convertPaidRoom")) {
                            c = ')';
                            break;
                        }
                        c = 65535;
                        break;
                    case -1469736309:
                        if (str2.equals("audioSeatChange")) {
                            c = '9';
                            break;
                        }
                        c = 65535;
                        break;
                    case -1330790228:
                        if (str2.equals("intimateTaskAccept")) {
                            c = '-';
                            break;
                        }
                        c = 65535;
                        break;
                    case -1302490523:
                        if (str2.equals("consumeNotify")) {
                            c = 22;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1268961704:
                        if (str2.equals("intimateTaskCharge")) {
                            c = '0';
                            break;
                        }
                        c = 65535;
                        break;
                    case -1256385881:
                        if (str2.equals("tokenInvalidNotify")) {
                            c = 15;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1244355024:
                        if (str2.equals("lianmaiEnd")) {
                            c = '\"';
                            break;
                        }
                        c = 65535;
                        break;
                    case -1242004544:
                        if (str2.equals("chatReceipt")) {
                            c = 29;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1088127726:
                        if (str2.equals("audioDisconnect")) {
                            c = '4';
                            break;
                        }
                        c = 65535;
                        break;
                    case -1052404422:
                        if (str2.equals("updatePaidRoomPullStreamUrl")) {
                            c = '*';
                            break;
                        }
                        c = 65535;
                        break;
                    case -1039689911:
                        if (str2.equals("notify")) {
                            c = 11;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1033917736:
                        if (str2.equals("lianmaiSuccess")) {
                            c = 31;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1000581427:
                        if (str2.equals("audioSeatStatus")) {
                            c = ':';
                            break;
                        }
                        c = 65535;
                        break;
                    case -993690229:
                        if (str2.equals("propSend")) {
                            c = JSONLexer.EOI;
                            break;
                        }
                        c = 65535;
                        break;
                    case -992867598:
                        if (str2.equals("grabGiftBoxBroadcast")) {
                            c = 25;
                            break;
                        }
                        c = 65535;
                        break;
                    case -941691210:
                        if (str2.equals("universalBroadcast")) {
                            c = 19;
                            break;
                        }
                        c = 65535;
                        break;
                    case -939529900:
                        if (str2.equals("userBluetoothDetail")) {
                            c = 'G';
                            break;
                        }
                        c = 65535;
                        break;
                    case -842142792:
                        if (str2.equals("intimateTaskRefuse")) {
                            c = '.';
                            break;
                        }
                        c = 65535;
                        break;
                    case -635004876:
                        if (str2.equals("audioConnect")) {
                            c = '2';
                            break;
                        }
                        c = 65535;
                        break;
                    case -634778976:
                        if (str2.equals("forbidLive")) {
                            c = '\r';
                            break;
                        }
                        c = 65535;
                        break;
                    case -633171513:
                        if (str2.equals("audioEnterSeat")) {
                            c = '=';
                            break;
                        }
                        c = 65535;
                        break;
                    case -566357442:
                        if (str2.equals("buyLiveTicket")) {
                            c = 30;
                            break;
                        }
                        c = 65535;
                        break;
                    case -535278809:
                        if (str2.equals("pkStart")) {
                            c = ' ';
                            break;
                        }
                        c = 65535;
                        break;
                    case -476274530:
                        if (str2.equals("anchorBluetoothTask")) {
                            c = 'F';
                            break;
                        }
                        c = 65535;
                        break;
                    case -370196576:
                        if (str2.equals("generalFlutterScreen")) {
                            c = 21;
                            break;
                        }
                        c = 65535;
                        break;
                    case -355282718:
                        if (str2.equals("liveDrawFinished")) {
                            c = '\'';
                            break;
                        }
                        c = 65535;
                        break;
                    case -339185956:
                        if (str2.equals("balance")) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    case -337843889:
                        if (str2.equals("banPost")) {
                            c = 7;
                            break;
                        }
                        c = 65535;
                        break;
                    case -236148015:
                        if (str2.equals("liveControl")) {
                            c = '\f';
                            break;
                        }
                        c = 65535;
                        break;
                    case -234370210:
                        if (str2.equals("audioCancelApply")) {
                            c = '7';
                            break;
                        }
                        c = 65535;
                        break;
                    case -148968596:
                        if (str2.equals("turntableStatusUpdate")) {
                            c = 27;
                            break;
                        }
                        c = 65535;
                        break;
                    case -98444021:
                        if (str2.equals("buyShelfProduct")) {
                            c = 'D';
                            break;
                        }
                        c = 65535;
                        break;
                    case -21216891:
                        if (str2.equals("postInterval")) {
                            c = 4;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3052376:
                        if (str2.equals("chat")) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3172656:
                        if (str2.equals("gift")) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    case 16548271:
                        if (str2.equals("userPrivateMessage")) {
                            c = '(';
                            break;
                        }
                        c = 65535;
                        break;
                    case 96667762:
                        if (str2.equals("entry")) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case 98509126:
                        if (str2.equals("goOut")) {
                            c = '\n';
                            break;
                        }
                        c = 65535;
                        break;
                    case 99368259:
                        if (str2.equals("liveAdminGoOut")) {
                            c = '\t';
                            break;
                        }
                        c = 65535;
                        break;
                    case 102846135:
                        if (str2.equals(ConstantUtils.LEAVE_TYPE)) {
                            c = 5;
                            break;
                        }
                        c = 65535;
                        break;
                    case 106691808:
                        if (str2.equals("pkEnd")) {
                            c = '$';
                            break;
                        }
                        c = 65535;
                        break;
                    case 132753966:
                        if (str2.equals("firstKill")) {
                            c = '#';
                            break;
                        }
                        c = 65535;
                        break;
                    case 154838451:
                        if (str2.equals("endExplainProduct")) {
                            c = 'C';
                            break;
                        }
                        c = 65535;
                        break;
                    case 188071978:
                        if (str2.equals("audioPlay")) {
                            c = '<';
                            break;
                        }
                        c = 65535;
                        break;
                    case 317295308:
                        if (str2.equals("userGrade")) {
                            c = 16;
                            break;
                        }
                        c = 65535;
                        break;
                    case 395254178:
                        if (str2.equals("nobilityTrumpetBroadcast")) {
                            c = 18;
                            break;
                        }
                        c = 65535;
                        break;
                    case 441119852:
                        if (str2.equals("putGiftBox")) {
                            c = 23;
                            break;
                        }
                        c = 65535;
                        break;
                    case 441614241:
                        if (str2.equals("intimateTaskShow")) {
                            c = ',';
                            break;
                        }
                        c = 65535;
                        break;
                    case 443530333:
                        if (str2.equals("audioConnectInvite")) {
                            c = '5';
                            break;
                        }
                        c = 65535;
                        break;
                    case 487782924:
                        if (str2.equals("liveAdminBanPost")) {
                            c = 6;
                            break;
                        }
                        c = 65535;
                        break;
                    case 692415848:
                        if (str2.equals("audioConnectRefuse")) {
                            c = '6';
                            break;
                        }
                        c = 65535;
                        break;
                    case 720694193:
                        if (str2.equals("intimateTaskChargeComplete")) {
                            c = '1';
                            break;
                        }
                        c = 65535;
                        break;
                    case 798249924:
                        if (str2.equals("liveSetting")) {
                            c = 14;
                            break;
                        }
                        c = 65535;
                        break;
                    case 805483582:
                        if (str2.equals("intimateTaskStart")) {
                            c = '+';
                            break;
                        }
                        c = 65535;
                        break;
                    case 842238472:
                        if (str2.equals("hideShelf")) {
                            c = '@';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1225787890:
                        if (str2.equals("liveDrawStart")) {
                            c = '&';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1253899162:
                        if (str2.equals("audioConnectApply")) {
                            c = '>';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1316826486:
                        if (str2.equals("intimateTaskBidFailed")) {
                            c = IOUtils.DIR_SEPARATOR_UNIX;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1332305199:
                        if (str2.equals("audioConnectSuccess")) {
                            c = '3';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1374344608:
                        if (str2.equals("assistKing")) {
                            c = '%';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1453750945:
                        if (str2.equals("updateGameRecommend")) {
                            c = '?';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1536462846:
                        if (str2.equals("audioQuiet")) {
                            c = '8';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1585377747:
                        if (str2.equals("notifyFP")) {
                            c = '!';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1603829384:
                        if (str2.equals("displayShelf")) {
                            c = 'A';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1614129402:
                        if (str2.equals("startExplainProduct")) {
                            c = 'B';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1680327801:
                        if (str2.equals("giftTrumpet")) {
                            c = 17;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1702862769:
                        if (str2.equals("anchorBluetoothNotice")) {
                            c = 'E';
                            break;
                        }
                        c = 65535;
                        break;
                    case 2021199175:
                        if (str2.equals("grabGiftBoxNotified")) {
                            c = 24;
                            break;
                        }
                        c = 65535;
                        break;
                    case 2095840248:
                        if (str2.equals("audioUserLike")) {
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
                            m17760m(resultData);
                            return;
                        }
                        int string2int = NumberUtils.string2int(resultData.giftNum);
                        resultData.giftNum = "1";
                        while (i < string2int) {
                            m17760m(resultData);
                            i++;
                        }
                        return;
                    case 1:
                        m17808h(resultData);
                        return;
                    case 2:
                        if (resultData.isPrivateMsg()) {
                            resultData.sysNoticeType = "chat";
                            m17688w(resultData);
                            return;
                        }
                        m17836f(resultData);
                        return;
                    case 3:
                        m18186C(resultData);
                        return;
                    case 4:
                        int string2int2 = NumberUtils.string2int(resultData.postIntervalTimes);
                        if (string2int2 >= 0) {
                            this.f4857I0 = string2int2;
                            return;
                        }
                        return;
                    case 5:
                        m17967a(new Runnable() { // from class: e.t.a.h.a.b.w1
                            @Override // java.lang.Runnable
                            public final void run() {
                                SLLiveFragment.this.m18093Q(resultData);
                            }
                        });
                        return;
                    case 6:
                        m17669z(resultData);
                        return;
                    case 7:
                        m17896c(resultData);
                        return;
                    case '\b':
                        m17872d(resultData);
                        return;
                    case '\t':
                    case '\n':
                        m17738p(resultData);
                        return;
                    case 11:
                        m17695v(resultData);
                        return;
                    case '\f':
                        m17967a(new Runnable() { // from class: e.t.a.h.a.b.x1
                            @Override // java.lang.Runnable
                            public final void run() {
                                SLLiveFragment.this.m18087R(resultData);
                            }
                        });
                        return;
                    case '\r':
                        return;
                    case 14:
                        m17715s(resultData);
                        return;
                    case 15:
                        m17671y1();
                        m18085R0();
                        return;
                    case 16:
                        if (TextUtils.equals(resultData.userId, this.f4859I2.getUserId())) {
                            this.f4859I2.setExpGrade(resultData.afterGrade);
                            InputTextMsgForAudienceDialog a4Var = this.f4928a0;
                            if (a4Var != null) {
                                a4Var.m3465d(this.f4859I2.getExpGrade());
                            }
                        }
                        m17967a(new Runnable() { // from class: e.t.a.h.a.b.j0
                            @Override // java.lang.Runnable
                            public final void run() {
                                SLLiveFragment.this.m18150H0();
                            }
                        });
                        m17797i(resultData);
                        return;
                    case 17:
                        if (!resultData.isQMTaskGift() || NumberUtils.string2int(resultData.giftNum) <= 1) {
                            m17752n(resultData);
                            return;
                        }
                        int string2int3 = NumberUtils.string2int(resultData.giftNum);
                        resultData.giftNum = "1";
                        while (i < string2int3) {
                            m17752n(resultData);
                            i++;
                        }
                        return;
                    case 18:
                        resultData.sysNoticeType = "nobilityTrumpetBroadcast";
                        m18192B(resultData);
                        return;
                    case 19:
                        resultData.sysNoticeType = "universalBroadcast";
                        m18192B(resultData);
                        return;
                    case 20:
                        resultData.sysNoticeType = "openNobilityBroadcast";
                        m18192B(resultData);
                        return;
                    case 21:
                        resultData.sysNoticeType = "generalFlutterScreen";
                        String str3 = resultData.type;
                        switch (str3.hashCode()) {
                            case -1671569065:
                                if (str3.equals("startLiveNotify")) {
                                    i = 3;
                                    break;
                                }
                                i = -1;
                                break;
                            case -648591709:
                                if (str3.equals("dayRankUp")) {
                                    i = 2;
                                    break;
                                }
                                i = -1;
                                break;
                            case 989204668:
                                break;
                            case 1525144764:
                                if (str3.equals("hitNotify")) {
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
                            m18192B(resultData);
                            return;
                        } else if (i != 1) {
                            if (i == 2) {
                                resultData.sysNoticeType = "dayRankUp";
                                m17929b(resultData);
                                return;
                            } else if (i == 3) {
                                resultData.sysNoticeType = "startLiveNotify";
                                m17929b(resultData);
                                return;
                            } else {
                                return;
                            }
                        } else if (AppUtils.isEnableTurntable()) {
                            m18198A(resultData);
                            return;
                        } else {
                            return;
                        }
                    case 22:
                        m17822g(resultData);
                        return;
                    case 23:
                        m17769l(resultData);
                        return;
                    case 24:
                        showToast(getString(R$string.fq_gift_box_toast_tips, resultData.presenterName, resultData.propNum, resultData.propName));
                        return;
                    case 25:
                        m17778k(resultData);
                        return;
                    case 26:
                        m17681x(resultData);
                        return;
                    case 27:
                        m17967a(new Runnable() { // from class: e.t.a.h.a.b.j2
                            @Override // java.lang.Runnable
                            public final void run() {
                                SLLiveFragment.this.m18082S(resultData);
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
                                        m17852e(resultData);
                                        return;
                                    } else if (i == 1) {
                                        resultData.sysNoticeType = "msgBroadcastGame";
                                        if (SPUtils.m10252a().m10244a(ConstantUtils.NOTICE_GAME_KEY, true)) {
                                            m17787j(resultData);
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
                        DBUtils.m1543b(resultData.senderId, resultData.messageId, resultData.status);
                        m17967a(new Runnable() { // from class: e.t.a.h.a.b.l0
                            @Override // java.lang.Runnable
                            public final void run() {
                                SLLiveFragment.this.m18076T(resultData);
                            }
                        });
                        return;
                    case 30:
                        m17859d0(resultData);
                        return;
                    case 31:
                        m17967a(new Runnable() { // from class: e.t.a.h.a.b.o1
                            @Override // java.lang.Runnable
                            public final void run() {
                                SLLiveFragment.this.m18071U(resultData);
                            }
                        });
                        return;
                    case ' ':
                        m17967a(new Runnable() { // from class: e.t.a.h.a.b.g2
                            @Override // java.lang.Runnable
                            public final void run() {
                                SLLiveFragment.this.m18066V(resultData);
                            }
                        });
                        return;
                    case '!':
                        m17967a(new Runnable() { // from class: e.t.a.h.a.b.d2
                            @Override // java.lang.Runnable
                            public final void run() {
                                SLLiveFragment.this.m18060W(resultData);
                            }
                        });
                        return;
                    case '\"':
                        m17967a(new Runnable() { // from class: e.t.a.h.a.b.g0
                            @Override // java.lang.Runnable
                            public final void run() {
                                SLLiveFragment.this.m18143I0();
                            }
                        });
                        return;
                    case '#':
                        m17967a(new Runnable() { // from class: e.t.a.h.a.b.k1
                            @Override // java.lang.Runnable
                            public final void run() {
                                SLLiveFragment.this.m18055X(resultData);
                            }
                        });
                        return;
                    case '$':
                        m17967a(new Runnable() { // from class: e.t.a.h.a.b.c0
                            @Override // java.lang.Runnable
                            public final void run() {
                                SLLiveFragment.this.m18050Y(resultData);
                            }
                        });
                        return;
                    case '%':
                        if (!m17742o0()) {
                            resultData.sysNoticeType = "assistKing";
                            m17787j(resultData);
                            return;
                        }
                        return;
                    case '&':
                        m17967a((Runnable) new RunnableC2111y(resultData));
                        return;
                    case '\'':
                        m17967a((Runnable) new RunnableC2114z());
                        return;
                    case '(':
                        resultData.sysNoticeType = "userPrivateMessage";
                        m17688w(resultData);
                        return;
                    case ')':
                        if (!m17742o0()) {
                            this.f5010u2 = true;
                            this.f4994q2 = resultData.chargeType;
                            this.f4998r2 = resultData.chargePrice;
                            LiveEntity liveEntity = this.f4851G2;
                            liveEntity.chargeType = this.f4994q2;
                            liveEntity.ticketPrice = this.f4998r2;
                            m17967a((Runnable) new RunnableC2015a0(resultData));
                            return;
                        }
                        return;
                    case '*':
                        ((SLLivePresenter) this.mPresenter).m4114a(3L, new C2022b0(resultData));
                        return;
                    case '+':
                        m17745o(resultData);
                        return;
                    case ',':
                        m17967a((Runnable) new RunnableC2026c0(resultData));
                        return;
                    case '-':
                    case '.':
                    case '/':
                        showToast(resultData.text);
                        return;
                    case '0':
                        if (m17971a((BaseRxDialogFragment) this.f5000s0)) {
                            this.f5000s0.m15024b(resultData.intimateTaskChargeList);
                        }
                        this.f5007u.m16427b(resultData);
                        return;
                    case '1':
                        if (m17971a((BaseRxDialogFragment) this.f5000s0)) {
                            this.f5000s0.m15029a(resultData.taskId);
                        }
                        this.f5007u.m16449a(resultData);
                        return;
                    case '2':
                        if (resultData.isCurrentLive(this.f4986o2, String.valueOf(this.f4990p2))) {
                            m17967a((Runnable) new RunnableC2030d0(resultData));
                            return;
                        }
                        return;
                    case '3':
                        if (resultData.isCurrentLive(this.f4986o2, String.valueOf(this.f4990p2))) {
                            m17967a((Runnable) new RunnableC2034e0(resultData));
                            return;
                        }
                        return;
                    case '4':
                        if (resultData.isCurrentLive(this.f4986o2, String.valueOf(this.f4990p2))) {
                            m17967a((Runnable) new RunnableC2038f0(resultData));
                            return;
                        }
                        return;
                    case '5':
                        if (resultData.isCurrentLive(this.f4986o2, String.valueOf(this.f4990p2))) {
                            m17967a((Runnable) new RunnableC2048h0(resultData));
                            return;
                        }
                        return;
                    case '6':
                        if (resultData.isCurrentLive(this.f4986o2, String.valueOf(this.f4990p2))) {
                            m17967a((Runnable) new RunnableC2052i0(resultData));
                            return;
                        }
                        return;
                    case '7':
                        if (resultData.isCurrentLive(this.f4986o2, String.valueOf(this.f4990p2))) {
                            m17967a((Runnable) new RunnableC2056j0(resultData));
                            return;
                        }
                        return;
                    case '8':
                        if (resultData.isCurrentLive(this.f4986o2, String.valueOf(this.f4990p2))) {
                            m17967a(new Runnable() { // from class: e.t.a.h.a.b.e1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    SLLiveFragment.this.m18045Z(resultData);
                                }
                            });
                            return;
                        }
                        return;
                    case '9':
                        if (resultData.isCurrentLive(this.f4986o2, String.valueOf(this.f4990p2))) {
                            m17967a((Runnable) new RunnableC2060k0(resultData));
                            return;
                        }
                        return;
                    case ':':
                        if (resultData.isCurrentLive(this.f4986o2, String.valueOf(this.f4990p2))) {
                            m17967a((Runnable) new RunnableC2065l0(resultData));
                            return;
                        }
                        return;
                    case ';':
                        if (resultData.isCurrentLive(this.f4986o2, String.valueOf(this.f4990p2))) {
                            m17967a((Runnable) new RunnableC2069m0(resultData));
                            return;
                        }
                        return;
                    case '<':
                        if (resultData.isCurrentLive(this.f4986o2, String.valueOf(this.f4990p2))) {
                            m17967a((Runnable) new RunnableC2073n0(resultData));
                            return;
                        }
                        return;
                    case '=':
                        if (resultData.isCurrentLive(this.f4986o2, String.valueOf(this.f4990p2))) {
                            m17967a((Runnable) new RunnableC2078o0(resultData));
                            return;
                        }
                        return;
                    case '>':
                        if (resultData.isCurrentLive(this.f4986o2, String.valueOf(this.f4990p2))) {
                            m17967a((Runnable) new RunnableC2081p0(resultData));
                            return;
                        }
                        return;
                    case '?':
                        m17967a((Runnable) new RunnableC2084q0(resultData));
                        return;
                    case '@':
                        this.f4982n2.shelfId = null;
                        m17967a((Runnable) new RunnableC2087r0());
                        return;
                    case 'A':
                        this.f4982n2.shelfId = resultData.shelfId;
                        m17967a((Runnable) new RunnableC2090s0());
                        return;
                    case 'B':
                        m17967a((Runnable) new RunnableC2093t0(resultData));
                        return;
                    case 'C':
                        m17967a((Runnable) new RunnableC2096u0(resultData));
                        return;
                    case 'D':
                        m17967a((Runnable) new RunnableC2100v0(resultData));
                        return;
                    case 'E':
                        LiveItemEntity liveItemEntity = this.f4982n2;
                        if (liveItemEntity != null) {
                            liveItemEntity.setBluetoothDeviceStatus(resultData.isBluetoothConnection());
                            GiftBackpackDialog giftBackpackDialog = this.f4924Z;
                            if (giftBackpackDialog != null) {
                                giftBackpackDialog.m15772g(resultData.isBluetoothConnection());
                            }
                        }
                        m17967a((Runnable) new RunnableC2105w0(resultData));
                        return;
                    case 'F':
                        m17967a((Runnable) new RunnableC2109x0(resultData));
                        return;
                    case 'G':
                        m17967a((Runnable) new RunnableC2112y0(resultData));
                        return;
                    default:
                        return;
                }
            }
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m18018a(SocketMessageEvent.ResultData resultData, String str) {
        m18017a(resultData, str, 3);
    }

    /* renamed from: a */
    public /* synthetic */ void m17950a(boolean z, SocketMessageEvent.ResultData resultData) {
        if (z) {
            m17914b(resultData.duration);
        } else {
            m17696v();
        }
    }

    /* renamed from: a */
    public final void m18015a(UserEntity userEntity) {
        if (TextUtils.equals(userEntity.getUserId(), this.f4859I2.getUserId())) {
            m18013a(userEntity, false);
        } else if (TextUtils.equals(userEntity.getUserId(), this.f4843E2)) {
            if (!this.f4925Z0) {
                ((SLLivePresenter) this.mPresenter).m4079b(userEntity.getUserId());
                this.f4925Z0 = true;
            }
        } else if (userEntity.isRankHideBoolean()) {
            NobilityOpenTipsDialog.m15296a(13, new View.OnClickListener() { // from class: e.t.a.h.a.b.f0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SLLiveFragment.this.m17809h(view);
                }
            }).show(getChildFragmentManager());
        } else {
            m18013a(userEntity, true);
        }
    }

    /* renamed from: a */
    public final void m18013a(UserEntity userEntity, boolean z) {
        userEntity.getAvatar();
        String name = TextUtils.isEmpty(userEntity.getName()) ? userEntity.nickname : userEntity.getName();
        String userId = userEntity.getUserId();
        String sex = userEntity.getSex();
        String signature = userEntity.getSignature();
        String expGrade = userEntity.getExpGrade();
        int guardType = userEntity.getGuardType();
        String role = userEntity.getRole();
        int nobilityType = userEntity.getNobilityType();
        boolean contains = this.f4842E1.contains(userId);
        boolean isHouseManager = AppUtils.isHouseManager(role);
        boolean isYearGuard = AppUtils.isYearGuard(guardType);
        boolean z2 = (!isHouseManager || !AppUtils.isAudience(this.f4859I2.getRole())) ? z : false;
        if (AppUtils.isHouseSuperManager(role)) {
            this.f4900T = UserSuperAvatarDialog.m14825a(userId, name, sex, signature, expGrade, guardType);
            this.f4900T.show(getChildFragmentManager());
        } else if (AppUtils.isNobilityUser(nobilityType)) {
            this.f5009u1 = new C2067l2(userId, name, 1, isHouseManager, contains, isYearGuard, AppUtils.cannotBannedNobility(nobilityType, this.f4965j1));
            if (this.f4908V == null) {
                this.f4908V = UserNobilityAvatarDialog.m14910a(userEntity, z2, this.f5009u1);
                this.f4908V.show(getChildFragmentManager());
                return;
            }
            this.f5013v1 = new Bundle();
            this.f5013v1.putBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, z2);
            this.f5013v1.putBoolean(ConstantUtils.BUNDLE_VALUE_IMPRESSION, false);
            this.f5013v1.putBoolean(ConstantUtils.BUNDLE_VALUE_REPORT, false);
            this.f5013v1.putParcelable(ConstantUtils.RESULT_ITEM, AppUtils.formatAnchorEntity(userEntity));
            this.f4908V.setArguments(this.f5013v1);
            this.f4908V.m14906a(this.f5009u1);
            showDialogFragment(this.f4908V);
        } else if (AppUtils.isGuardUser(guardType)) {
            this.f5009u1 = new C2067l2(userId, name, 2, isHouseManager, contains, isYearGuard, false);
            if (this.f4904U == null) {
                this.f4904U = UserGuardAvatarDialog.m14943a(userEntity, z2, this.f5009u1);
                this.f4904U.show(getChildFragmentManager());
                return;
            }
            this.f5013v1 = new Bundle();
            this.f5013v1.putBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, z2);
            this.f5013v1.putParcelable(ConstantUtils.RESULT_ITEM, AppUtils.formatAnchorEntity(userEntity));
            this.f4904U.setArguments(this.f5013v1);
            this.f4904U.m14939a(this.f5009u1);
            showDialogFragment(this.f4904U);
        } else {
            this.f5009u1 = new C2067l2(userId, name, 3, isHouseManager, contains, isYearGuard, false);
            if (this.f4896S == null) {
                this.f5009u1 = new C2067l2(userId, name, 3, isHouseManager, contains, isYearGuard, false);
                this.f4896S = UserNormalAvatarDialog.m14864a(userEntity, z2, this.f5009u1);
                this.f4896S.show(getChildFragmentManager());
                return;
            }
            this.f5013v1 = new Bundle();
            this.f5013v1.putBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, z2);
            this.f5013v1.putBoolean(ConstantUtils.BUNDLE_VALUE_IMPRESSION, false);
            this.f5013v1.putBoolean(ConstantUtils.BUNDLE_VALUE_REPORT, false);
            this.f5013v1.putParcelable(ConstantUtils.RESULT_ITEM, AppUtils.formatAnchorEntity(userEntity));
            this.f4896S.setArguments(this.f5013v1);
            this.f4896S.m14860a(this.f5009u1);
            showDialogFragment(this.f4896S);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public final void m18038a(int i, boolean z, boolean z2, boolean z3, boolean z4, String str, String str2) {
        char c;
        String role = this.f4859I2.getRole();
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
            ((SLLivePresenter) this.mPresenter).m4098a(this.f4986o2, str2, new C2027c1(i, str2, z, z2, str));
        } else if (c == 1) {
            m17861d(z2, str2, str);
        } else if (c != 2) {
            if (c == 3) {
                m17912b(str2, str);
            }
        } else if (z || z3 || z4) {
            m17861d(z2, str2, str);
        } else {
            ((SLLivePresenter) this.mPresenter).m4098a(this.f4986o2, str2, new C2031d1(i, str2, z2, str));
        }
    }

    /* renamed from: a */
    public final void m17947a(boolean z, boolean z2, final String str, final String str2) {
        LiveActionBottomDialog.m15520a("3", z, z2, m17719r0(), new LiveActionBottomDialog.AbstractC2521b() { // from class: e.t.a.h.a.b.x0
            @Override // com.slzhibo.library.p018ui.view.dialog.LiveActionBottomDialog.AbstractC2521b
            /* renamed from: a */
            public final void mo4310a(int i, boolean z3) {
                SLLiveFragment.this.m17885c(str, str2, i, z3);
            }
        }).show(getChildFragmentManager());
    }

    /* renamed from: a */
    public final void m17948a(boolean z, final String str, final String str2) {
        if (z) {
            C5694t3.m3434a(this.mContext, new C5694t3.AbstractC5704j() { // from class: e.t.a.h.a.b.w
                @Override // p067e.p304t.p305a.p316h.p328f.p331b.C5694t3.AbstractC5704j
                /* renamed from: a */
                public final void mo3417a(long j) {
                    SLLiveFragment.this.m17960a(str, str2, j);
                }
            });
            return;
        }
        WsManager fVar = this.f4922Y1;
        if (fVar != null) {
            fVar.m1049a(MessageHelper.m1070a(str, str2, ImageSet.ID_ALL_MEDIA, "2"));
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m17960a(String str, String str2, long j) {
        WsManager fVar = this.f4922Y1;
        if (fVar != null) {
            fVar.m1049a(MessageHelper.m1070a(str, str2, String.valueOf(j), "1"));
        }
    }

    /* renamed from: a */
    public final void m17945a(boolean z, boolean z2, boolean z3, final String str, final String str2) {
        LiveActionBottomDialog.m15519a("1", z, z3, z2, true, new LiveActionBottomDialog.AbstractC2521b() { // from class: e.t.a.h.a.b.q2
            @Override // com.slzhibo.library.p018ui.view.dialog.LiveActionBottomDialog.AbstractC2521b
            /* renamed from: a */
            public final void mo4310a(int i, boolean z4) {
                SLLiveFragment.this.m17961a(str2, str, i, z4);
            }
        }).show(getChildFragmentManager());
    }

    /* renamed from: a */
    public /* synthetic */ void m17961a(String str, String str2, int i, boolean z) {
        m18056X();
        if (i == 1) {
            m17909b(z, str2, str);
        } else if (i == 2) {
            m17948a(z, str2, str);
        } else if (i == 3) {
            m17883c(z, str2, str);
        } else if (i == 4) {
            m17963a(str2, str);
        } else if (i == 5) {
            ((SLLivePresenter) this.mPresenter).m4110a(new C4974w2(this, str, str2));
        }
    }

    /* renamed from: a */
    public final void m17963a(String str, String str2) {
        WsManager fVar = this.f4922Y1;
        if (fVar != null) {
            fVar.m1020g(MessageHelper.m1069a(this.f4986o2, this.f4990p2, str, str2, String.valueOf(this.f4899S2)));
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p331b.InputTextMsgForAudienceDialog.AbstractC5577c
    /* renamed from: a */
    public void mo3447a(String str, int i) {
        if (isLoginUser()) {
            if (m17706t0()) {
                showToast(R$string.fq_text_network_error_chat);
            } else if (i == 0 || i == 1 || i == 2) {
                m17913b(str, i);
            } else if (i == 3) {
                if (!this.f4962i2) {
                    showToast(R$string.fq_trumpet_freezen);
                } else if (this.f4966j2.get() == 0) {
                    showToast(R$string.fq_trumpet_count_not_enough);
                    NobilityOpenTipsDialog.m15296a(12, new View.OnClickListener() { // from class: e.t.a.h.a.b.v1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            SLLiveFragment.this.m17855e(view);
                        }
                    }).show(getFragmentManager());
                } else {
                    ((SLLivePresenter) this.mPresenter).m4043j(str);
                }
            }
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p331b.InputTextMsgForAudienceDialog.AbstractC5577c
    /* renamed from: a */
    public void mo3448a(View view, int i) {
        if (isConsumptionPermissionUserToLogin()) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (AppUtils.highThanBoJue(this.f4863J2)) {
                            this.f4928a0.m3480a(view);
                            return;
                        }
                        m18061W();
                        NobilityOpenTipsDialog.m15296a(12, new View.OnClickListener() { // from class: e.t.a.h.a.b.v
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                SLLiveFragment.this.m17823g(view2);
                            }
                        }).show(getFragmentManager());
                    }
                } else if (AppUtils.highThanBoJue(this.f4863J2)) {
                    this.f4928a0.m3455n();
                } else {
                    m18061W();
                    NobilityOpenTipsDialog.m15296a(11, new View.OnClickListener() { // from class: e.t.a.h.a.b.y1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            SLLiveFragment.this.m17838f(view2);
                        }
                    }).show(getFragmentManager());
                }
            } else if (AppUtils.isGuardUser(NumberUtils.string2int(this.f4855H2.userGuardType))) {
                this.f4928a0.m3456m();
            } else {
                m18061W();
                GuardOpenTipsDialog.m15622a(11, this.f4855H2, this).show(getChildFragmentManager());
            }
        }
    }

    /* renamed from: a */
    public final void m18030a(ChatEntity chatEntity) {
        synchronized (SLLiveFragment.class) {
            if (this.f4826A1 == null) {
                this.f4826A1 = new ConcurrentLinkedQueue<>();
            }
            if (this.f4826A1.size() == 9999) {
                this.f4826A1.poll();
            }
            this.f4826A1.offer(chatEntity);
            if (this.f4973l1) {
                this.f4973l1 = false;
                m17824g(10001);
            }
        }
    }

    /* renamed from: a */
    public final void m18017a(SocketMessageEvent.ResultData resultData, String str, int i) {
        ChatEntity chatEntity = new ChatEntity();
        chatEntity.setAnchorId(this.f4843E2);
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
            chatEntity.setMsgSendName(TextUtils.equals(resultData.userId, this.f4843E2) ? this.mContext.getString(R$string.fq_anchor) : resultData.userName);
            chatEntity.setExpGrade(resultData.afterGrade);
        }
        m18030a(chatEntity);
        if (i == 3 && ((resultData.isOpenGuardDanmu() || resultData.isOpenNobilityDanmu()) && (AppUtils.isGuardUser(NumberUtils.string2int(resultData.guardType)) || AppUtils.isNobilityUser(resultData.nobilityType)))) {
            this.f4947f.m16267a(chatEntity);
        }
        if (TextUtils.equals(resultData.userId, UserInfoManager.getInstance().getUserId())) {
            this.f4978m2.incrementAndGet();
        }
        if (TextUtils.equals(chatEntity.getUid(), UserInfoManager.getInstance().getUserId())) {
            LogEventUtils.m1182a(this.f4839D2, chatEntity.getDanmuType(), this.f4859I2.expGrade);
        }
    }

    /* renamed from: a */
    public /* synthetic */ boolean m18035a(Message message) {
        switch (message.what) {
            case 10001:
                m18199A();
                return true;
            case 10002:
                m18180D();
                return true;
            case 10003:
                m18153H();
                return true;
            case 10004:
                m18166F();
                return true;
            case 10005:
                m18100P();
                return true;
            case 10006:
                m18126L();
                return true;
            case 10007:
            case 10008:
            case 10009:
            default:
                return true;
            case ConstantUtils.SYS_LUCK_HIT /* 10010 */:
                m18107O();
                return true;
            case ConstantUtils.ANCHOR_INFO_NOTICE /* 10011 */:
                m17682x();
                return true;
            case ConstantUtils.GAME_NOTICE /* 10012 */:
                m18173E();
                return true;
            case ConstantUtils.INTIMATE_TASK_NOTICE /* 10013 */:
                m18146I();
                return true;
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m18016a(SocketMessageEvent.ResultData resultData, List list) {
        LiveMoreDialog liveMoreDialog = this.f4964j0;
        if (liveMoreDialog != null && liveMoreDialog.isAdded()) {
            this.f4964j0.m15473t();
        }
        if (resultData.isOfflinePrivateMsgFlag() && DBUtils.m1550a(list)) {
            this.f4984o0 = SureCancelDialog.m14651a(null, this.mContext.getString(R$string.fq_hd_offline_private_msg_tips), this.mContext.getString(R$string.fq_hd_not_prompt_tips), this.mContext.getString(R$string.fq_hd_view_detail_tips), R$color.fq_text_black, new View$OnClickListenerC4978x2(this), new View$OnClickListenerC4982y2(this));
            this.f4984o0.show(getChildFragmentManager());
        }
    }

    /* renamed from: a */
    public final void m18019a(SocketMessageEvent.ResultData resultData, int i) {
        GiftItemEntity giftItemEntity = new GiftItemEntity();
        giftItemEntity.name = resultData.userName;
        giftItemEntity.bigAnimType = i;
        giftItemEntity.avatar = resultData.avatar;
        giftItemEntity.nobilityType = resultData.nobilityType;
        giftItemEntity.guardType = NumberUtils.string2int(resultData.guardType);
        if (TextUtils.equals(resultData.userId, this.f4859I2.getUserId())) {
            m17967a(new Runnable() { // from class: e.t.a.h.a.b.q0
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.this.m17686w0();
                }
            });
            WsManager fVar = this.f4922Y1;
            if (fVar != null) {
                fVar.m1050a(giftItemEntity);
                return;
            }
            return;
        }
        WsManager fVar2 = this.f4922Y1;
        if (fVar2 != null) {
            fVar2.m1038b(giftItemEntity);
        }
    }

    /* renamed from: a */
    public final void m18040a(int i, long j) {
        synchronized (this.f4927Z2) {
            if (this.f4926Z1 != null && !this.f4926Z1.hasMessages(i)) {
                this.f4926Z1.sendEmptyMessageDelayed(i, j);
            }
        }
    }

    /* renamed from: a */
    public final void m17967a(Runnable runnable) {
        synchronized (this.f4927Z2) {
            if (!(this.f4930a2 == null || runnable == null)) {
                this.f4930a2.post(runnable);
            }
        }
    }

    /* renamed from: a */
    public final AnchorEntity m18024a(LiveEntity liveEntity) {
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
        this.f4843E2 = anchorEntity.userId;
        this.f4847F2 = anchorEntity.appId;
        return anchorEntity;
    }

    /* renamed from: a */
    public final void m18033a(View view, String str) {
        if (isConsumptionPermissionUserToLogin() && AppUtils.isAttentionUser(this.mContext, str)) {
            boolean z = !view.isSelected();
            view.setSelected(z);
            m17949a(z, str);
        }
    }

    /* renamed from: a */
    public final void m17949a(boolean z, String str) {
        if (isConsumptionPermissionUserToLogin()) {
            showToast(z ? R$string.fq_text_attention_success : R$string.fq_text_attention_cancel_success);
            ((SLLivePresenter) this.mPresenter).m4102a(str, z ? 1 : 0);
            this.f4947f.setFollowed(z);
            DBUtils.m1551a(str, z);
            this.f4955h.m16324a(z);
            if (this.f4943e == null) {
                this.f4943e = (LiveEndInfoView) this.f4939d.inflate();
                this.f4943e.setVisibility(4);
            }
            this.f4943e.setTvAttentionText(z);
            AnchorEntity anchorEntity = this.f4839D2;
            LogEventUtils.m1169a(anchorEntity.openId, anchorEntity.appId, anchorEntity.tag, anchorEntity.expGrade, anchorEntity.nickname, getString(R$string.fq_live_room), z, this.f4986o2);
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m18026a(GuardItemEntity guardItemEntity, View view) {
        if (isConsumptionPermissionUserToLogin() && AppUtils.isEnableGuard()) {
            this.f4944e0 = GuardOpenContentDialog.m15659a(guardItemEntity, this);
            this.f4944e0.show(getChildFragmentManager());
        }
    }

    /* renamed from: a */
    public final void m18014a(UserEntity userEntity, String str) {
        if (this.f4952g0 == null) {
            this.f4952g0 = UserAchieveDialog.m14963a(userEntity, str);
            this.f4952g0.show(getChildFragmentManager());
            return;
        }
        this.f5013v1 = new Bundle();
        this.f5013v1.putParcelable(ConstantUtils.RESULT_ITEM, userEntity);
        this.f5013v1.putString(ConstantUtils.RESULT_COUNT, str);
        this.f4952g0.setArguments(this.f5013v1);
        showDialogFragment(this.f4952g0);
    }

    /* renamed from: a */
    public final void m17951a(boolean z, ComponentsEntity componentsEntity) {
        if (isConsumptionPermissionUserToLogin()) {
            if (componentsEntity == null || !componentsEntity.isCorrectLink()) {
                showToast(R$string.fq_game_url_invalid);
            } else if (this.f4972l0 != null) {
                AnchorEntity anchorEntity = this.f4839D2;
                this.f4972l0.m3407a(z, anchorEntity == null ? "" : anchorEntity.openId, this.f4847F2, componentsEntity);
            }
        }
    }

    /* renamed from: a */
    public final void m17959a(String str, String str2, String str3, String str4) {
        if (this.f4869L0 <= 0.0d) {
            AppUtils.onRechargeListener(this.mContext);
        } else if (NumberUtils.mul(NumberUtils.string2Double(str3), NumberUtils.string2Double(str4)) > this.f4869L0) {
            AppUtils.onRechargeListener(this.mContext);
        } else {
            this.f5004t0 = SureCancelDialog.m14651a(null, this.mContext.getString(R$string.fq_qm_invite_sure_tips), this.mContext.getString(R$string.fq_btn_cancel), this.mContext.getString(R$string.fq_qm_sure_send), R$color.fq_text_black, new View$OnClickListenerC2066l1(this), new View$OnClickListenerC2070m1(str, str2, str3, str4));
            this.f5004t0.show(getChildFragmentManager());
        }
    }

    /* renamed from: a */
    public final void m18021a(QMInteractTaskEntity qMInteractTaskEntity) {
        C2074n1 n1Var = new C2074n1();
        if (this.f5000s0 == null) {
            this.f5000s0 = QMTaskListUserDialog.m15028a(this.f4986o2, qMInteractTaskEntity, n1Var);
            this.f5000s0.show(getChildFragmentManager());
            return;
        }
        this.f5013v1 = new Bundle();
        this.f5013v1.putString(ConstantUtils.RESULT_ID, this.f4986o2);
        this.f5013v1.putParcelable(ConstantUtils.RESULT_ITEM, qMInteractTaskEntity);
        this.f5000s0.setArguments(this.f5013v1);
        this.f5000s0.m15031a((OnQMInteractCallback) n1Var);
        showDialogFragment(this.f5000s0);
    }

    /* renamed from: a */
    public final void m17955a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, long j, String str10) {
        if (TextUtils.equals("1", str10)) {
            this.f5007u.m16433a(false, str, j);
            UserEntity userEntity = this.f4859I2;
            int partHdLotteryCount = userEntity == null ? 0 : userEntity.getPartHdLotteryCount();
            AnchorEntity anchorEntity = this.f4839D2;
            this.f4980n0.m3379a(str, str2, str3, str4, str5, str6, str7, str8, str9, j, anchorEntity != null ? anchorEntity.nickname : "", partHdLotteryCount);
            return;
        }
        this.f5007u.m16401l();
        if (TextUtils.equals("3", str10)) {
            this.f4980n0.m3371c(str);
        } else {
            this.f4980n0.m3368d(str);
        }
    }

    /* renamed from: a */
    public void m18028a(GiftDownloadItemEntity giftDownloadItemEntity, String str) {
        if (this.f4869L0 <= 0.0d) {
            AppUtils.onRechargeListener(this.mContext);
            return;
        }
        if (TextUtils.equals("2", str) && !AppUtils.isAttentionAnchor(this.f4843E2)) {
            m17949a(true, this.f4843E2);
        }
        m18029a(giftDownloadItemEntity);
    }

    /* renamed from: a */
    public final void m18025a(HJProductEntity hJProductEntity) {
        String str = this.f4982n2.shelfId;
        C2088r1 r1Var = new C2088r1();
        if (this.f5028z0 == null) {
            this.f5028z0 = HJProductRecommendDialog.m15599a(str, this.f4843E2, hJProductEntity, r1Var);
            this.f5028z0.show(getChildFragmentManager());
            return;
        }
        this.f5013v1 = new Bundle();
        this.f5013v1.putString(ConstantUtils.RESULT_ID, str);
        this.f5013v1.putString(ConstantUtils.RESULT_FLAG, this.f4843E2);
        this.f5013v1.putParcelable(ConstantUtils.RESULT_ITEM, hJProductEntity);
        this.f5028z0.setArguments(this.f5013v1);
        this.f5028z0.m15600a(r1Var);
        showDialogFragment(this.f5028z0);
    }

    /* renamed from: a */
    public final void m17952a(boolean z, int i, LYModelDataEntity.Data data) {
        GiftDownloadItemEntity e;
        if (isConsumptionPermissionUserToLogin()) {
            if (m17706t0()) {
                showToast(R$string.fq_ly_socket_error_send_tips);
            } else if (i == 5) {
                ((SLLivePresenter) this.mPresenter).m4077b(this.f4986o2, new C2101v1());
            } else if (data != null && (e = GiftDownLoadManager.m4388g().m4392e()) != null) {
                C2106w1 w1Var = new C2106w1();
                String str = e.markId;
                if (!z || i == -2) {
                    ((SLLivePresenter) this.mPresenter).m4096a(data.f4639id, data.waveBand, this.f4986o2, str, data.totalPrice, w1Var);
                } else if (!SysConfigInfoManager.getInstance().isLYSendGiftPrompt(i)) {
                    String string = getString(R$string.fq_ly_send_gift_tips, String.valueOf(NumberUtils.string2long(data.totalPrice) / NumberUtils.string2long(e.price, 1L)), e.name, AppUtils.formatDisplayPrice(data.totalPrice, false), data.name);
                    View$OnClickListenerC2110x1 x1Var = new View$OnClickListenerC2110x1(data, str, w1Var);
                    if (this.f4833C0 == null) {
                        this.f4833C0 = LYSendGiftTipsDialog.m15528a(string, i, x1Var);
                        this.f4833C0.show(getChildFragmentManager());
                        return;
                    }
                    this.f5013v1 = new Bundle();
                    this.f5013v1.putString(ConstantUtils.RESULT_ITEM, string);
                    this.f5013v1.putInt(ConstantUtils.RESULT_FLAG, i);
                    this.f4833C0.setArguments(this.f5013v1);
                    this.f4833C0.setOnSureListener(x1Var);
                    showDialogFragment(this.f4833C0);
                } else {
                    ((SLLivePresenter) this.mPresenter).m4096a(data.f4639id, data.waveBand, this.f4986o2, str, data.totalPrice, w1Var);
                }
            }
        }
    }

    /* renamed from: a */
    public final void m18032a(ActivityListEntity activityListEntity) {
        GiftBagWebViewDialog.m15748a(activityListEntity).show(getChildFragmentManager());
        this.f4915W2.set(true);
    }

    /* renamed from: a */
    public final void m17944a(BaseRxDialogFragment... baseRxDialogFragmentArr) {
        for (BaseRxDialogFragment baseRxDialogFragment : baseRxDialogFragmentArr) {
            if (baseRxDialogFragment != null && baseRxDialogFragment.isAdded()) {
                baseRxDialogFragment.dismiss();
            }
        }
    }

    /* renamed from: a */
    public final boolean m17971a(BaseRxDialogFragment baseRxDialogFragment) {
        return baseRxDialogFragment != null && baseRxDialogFragment.isAdded();
    }

    /* renamed from: a */
    public /* synthetic */ void m17964a(String str, long j) {
        m17794i(str);
    }

    /* renamed from: a */
    public final void m17965a(String str, int i, int i2, int i3, int i4) {
        this.f4989p1 = true;
        ComponentsEntity componentsEntity = this.f4871L2;
        if (componentsEntity == null || !componentsEntity.isCacheLotteryComponents()) {
            this.f5003t.m16597a(str, i, i2, i3, i4);
        } else {
            this.f5015w.m16597a(str, i, i2, i3, i4);
        }
    }

    /* renamed from: a */
    public final void m17956a(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, long j2, boolean z, boolean z2) {
        if (this.f4824A == null) {
            this.f4824A = (PKInfoView) this.f5027z.inflate();
        }
        this.f4949f1 = true;
        this.f4947f.setLiveAdBannerViewVisibility(false);
        this.f4931b.setBackgroundResource(R$drawable.fq_ic_pk_main_bottom_bg);
        ReSizeUtils.m1130a(this.f4931b.getChildAt(0), m18046Z());
        this.f4824A.m16159a(ReSizeUtils.m1132a(), m17943a0());
        if (z2) {
            this.f4824A.m16150a(str, str2, str3, str4, str5, str6, str7, j, j2, z);
        } else {
            this.f4824A.m16149a(str, str2, str3, str4, str5, str6, str7, true);
        }
        this.f4824A.setOnPkViewListener(new C2116z1());
    }

    /* renamed from: a */
    public final void m17954a(String str, String str2, String str3, List<String> list, String str4, String str5, String str6, List<String> list2) {
        PKInfoView pKInfoView = this.f4824A;
        if (pKInfoView != null) {
            pKInfoView.m16148a(str, str2, str3, list, str4, str5, str6, list2);
        }
    }

    /* renamed from: a */
    public final void m17953a(String str, String str2, String str3, List<String> list, String str4, String str5, String str6, List<String> list2, boolean z) {
        this.f4875M2.set(ConstantUtils.PK_TYPE_PK_ENDING);
        PKInfoView pKInfoView = this.f4824A;
        if (pKInfoView != null) {
            pKInfoView.m16147a(str, str2, str3, list, str4, str5, str6, list2, z);
        }
    }

    /* renamed from: a */
    public final void m17957a(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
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
        DBUtils.m1568a(msgDetailListEntity);
        final MsgListEntity msgListEntity = new MsgListEntity();
        msgListEntity.userId = UserInfoManager.getInstance().getUserId();
        msgListEntity.appId = UserInfoManager.getInstance().getAppId();
        msgListEntity.targetId = str2;
        msgListEntity.time = String.valueOf(System.currentTimeMillis());
        DBUtils.m1567a(msgListEntity);
        m17967a(new Runnable() { // from class: e.t.a.h.a.b.l2
            @Override // java.lang.Runnable
            public final void run() {
                SLLiveFragment.this.m18011a(msgListEntity, msgDetailListEntity);
            }
        });
    }

    /* renamed from: a */
    public /* synthetic */ void m18011a(MsgListEntity msgListEntity, MsgDetailListEntity msgDetailListEntity) {
        PrivateMsgDialog privateMsgDialog = this.f4960i0;
        if (privateMsgDialog == null || !privateMsgDialog.isAdded()) {
            MsgStatusEntity msgStatusEntity = new MsgStatusEntity();
            msgStatusEntity.appId = UserInfoManager.getInstance().getAppId();
            msgStatusEntity.userId = UserInfoManager.getInstance().getUserId();
            msgStatusEntity.readStatus = "0";
            DBUtils.m1566a(msgStatusEntity);
            m18128K1();
            return;
        }
        this.f4960i0.m15238a(msgListEntity, msgDetailListEntity);
    }

    /* renamed from: a */
    public final void m18119M(SocketMessageEvent.ResultData resultData) {
        if (this.f4868L == null) {
            this.f4868L = new QMNoticeAnimView(this.mContext);
            this.f4868L.setOnQMInteractCallback(new C2020a2());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            this.f4931b.addView(this.f4868L, layoutParams);
        }
        this.f4868L.m14347a(false, resultData.putAvatar, resultData.putName, resultData.giftName, resultData.giftNum, resultData.taskName, resultData.putUserId, resultData.taskId);
    }

    /* renamed from: a */
    public final UserEntity m18012a(YYLinkApplyEntity yYLinkApplyEntity) {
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

    /* renamed from: a */
    public final void m17966a(String str) {
        ChatEntity chatEntity = new ChatEntity();
        chatEntity.setMsgType(10);
        chatEntity.setMsgText(str);
        this.f4955h.m16332a(chatEntity);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.PrivateMsgDialog.AbstractC2620o
    /* renamed from: a */
    public void mo15195a(MsgDetailListEntity msgDetailListEntity) {
        WsManager fVar = this.f4922Y1;
        if (fVar != null) {
            fVar.m1037b(MessageHelper.m1075a(msgDetailListEntity));
        }
    }

    /* renamed from: a */
    public final void m17962a(String str, String str2, int i, String str3) {
        if (!PermissionUtils.m21344a("android.permission.RECORD_AUDIO")) {
            PermissionDialog.m14658a("MIC_TIP").show(getChildFragmentManager());
            return;
        }
        this.f4895R2 = true;
        if (this.f4954g2 != null) {
            m17799i(4);
            this.f4954g2.m1277r();
        }
        if (this.f4891Q2 == null) {
            this.f4891Q2 = new RTCController(this.mContext);
        }
        this.f4891Q2.m1253a(new C2024b2());
        this.f4891Q2.m1248a(str, i, str3, str2, this.f4899S2);
    }

    /* renamed from: a */
    public final VideoCanvas m18041a(int i) {
        TextureView textureView = this.f4887P2;
        this.f4887P2 = RtcEngine.CreateTextureView(this.mContext);
        ReSizeUtils.m1131a(this.f4887P2);
        FrameLayout frameLayout = this.f4931b;
        if (frameLayout != null) {
            if (textureView != null) {
                frameLayout.removeView(textureView);
            }
            this.f4931b.addView(this.f4887P2, 0);
        }
        return new VideoCanvas(this.f4887P2, 1, i);
    }

    /* renamed from: a */
    public final void m18027a(GiftItemEntity giftItemEntity, SocketMessageEvent.ResultData resultData) {
        if (giftItemEntity.isShakeGiftFlag() && this.f4924Z != null && m17764l0() && resultData.isUpdateThermometerScale()) {
            m17967a((Runnable) new RunnableC2032d2(giftItemEntity));
        }
    }

    /* renamed from: a */
    public final void m18037a(long j, String str) {
        this.f4946e2 = Flowable.m577a(0L, j + 1, 0L, 1L, TimeUnit.SECONDS).m563a(AndroidSchedulers.m453a()).m571a(new C2036e2(str)).m553d();
    }

    /* renamed from: a */
    public final void m17958a(String str, String str2, String str3, String str4, String str5, String str6) {
        if (this.f5023y == null) {
            this.f5023y = (LivePayEnterView) this.f5019x.inflate();
        }
        m17937b(259, false);
        this.f5023y.m16285a(str, str2, str3, str4, str5, str6);
        this.f5023y.setOnPayLiveEnterCallback(new C2050h2());
    }
}
