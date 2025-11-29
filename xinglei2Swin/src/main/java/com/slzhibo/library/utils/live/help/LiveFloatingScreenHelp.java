package com.slzhibo.library.utils.live.help;

import android.animation.Animator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentManager;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.SPUtils;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.slzhibo.library.R;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.ChatEntity;
import com.slzhibo.library.model.ComponentsEntity;
import com.slzhibo.library.model.GuardItemEntity;
import com.slzhibo.library.model.SocketMessageEvent.ResultData;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.ui.interfaces.impl.SimpleAnimatorListener;
import com.slzhibo.library.ui.interfaces.impl.SimpleLivePusherInfoCallback;
import com.slzhibo.library.ui.interfaces.impl.SimpleQMInteractCallback;
import com.slzhibo.library.ui.view.custom.LivePusherInfoView;
import com.slzhibo.library.ui.view.widget.QMNoticeAnimView;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuFactory;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.CacheUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.RxTimerUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.websocket.nvwebsocket.ConnectSocketParams;
import com.zzz.ipfssdk.CodeState;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public class LiveFloatingScreenHelp {
    private ConcurrentLinkedQueue<ResultData> anchorInfoNoticeQueue = new ConcurrentLinkedQueue();
    private AtomicBoolean canShowAnchorInfoNotice = new AtomicBoolean(true);
    private AtomicBoolean canShowGameNotice = new AtomicBoolean(true);
    private AtomicBoolean canShowGiftNotice = new AtomicBoolean(true);
    private AtomicBoolean canShowIntimateNotice = new AtomicBoolean(true);
    private AtomicBoolean canShowLuckNotice = new AtomicBoolean(true);
    private AtomicBoolean canShowSysNotice = new AtomicBoolean(true);
    private CompositeDisposable compositeDisposable;
    private ResultData curAnchorInfoNoticeEntity;
    private ResultData curGameNoticeEntity;
    private ConcurrentLinkedQueue<ResultData> gameNoticeQueue = new ConcurrentLinkedQueue();
    private String giftNoticeLiveId = "";
    private ConcurrentLinkedQueue<ResultData> giftNoticeQueue = new ConcurrentLinkedQueue();
    private ConcurrentLinkedQueue<ResultData> intimateTaskQueue = new ConcurrentLinkedQueue();
    private String liveId;
    private String luckNoticeLiveId;
    private ConcurrentLinkedQueue<ResultData> luckNoticeQueue = new ConcurrentLinkedQueue();
    private Context mContext;
    private FragmentManager mFragmentManager;
    private LivePusherInfoView mLivePusherInfoView;
    private long nobilityPlayPeriod = 6000;
    private OnLiveFloatingScreenHelpCallback onLiveFloatingScreenHelpCallback;
    private QMNoticeAnimView qmNoticeAnimView;
    private FrameLayout rootView;
    private ConcurrentLinkedQueue<ResultData> sysNoticeQueue = new ConcurrentLinkedQueue();
    private ResultData tempSysNoticeResultData;
    private long trumpetPlayPeriod = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;

    public interface OnLiveFloatingScreenHelpCallback {
        void addMsgToLiveChatMsgView(ChatEntity chatEntity);

        void getUserCardInfo(String str);

        void handlerMainPost(Runnable runnable);

        boolean isLiveEnd();

        void onAdBannerClick(BannerEntity bannerEntity);

        void onClickAnchorAvatarListener();

        void onClickUserAvatarListener(UserEntity userEntity);

        void onFollowAnchorListener(View view);

        void sendWorkHandlerEmptyMessage(int i);

        void sendWorkHandlerEmptyMessage(int i, long j);

        void showComponentsWebViewDialog(boolean z, ComponentsEntity componentsEntity);

        void showGuardListDialog(GuardItemEntity guardItemEntity);

        void showLinkNoticeManageDialog();

        void showPayLiveEvaluationDialog();

        void startActivityById(String str);

        void toNobilityOpenActivity();
    }

    public LiveFloatingScreenHelp(Context context, FragmentManager fragmentManager, FrameLayout frameLayout, LivePusherInfoView livePusherInfoView, OnLiveFloatingScreenHelpCallback onLiveFloatingScreenHelpCallback) {
        this.mContext = context;
        this.mFragmentManager = fragmentManager;
        this.rootView = frameLayout;
        this.mLivePusherInfoView = livePusherInfoView;
        this.onLiveFloatingScreenHelpCallback = onLiveFloatingScreenHelpCallback;
        initListener();
    }

    public void init(String str) {
        this.liveId = str;
    }

    public void clearQMNoticeAnimView() {
        QMNoticeAnimView qMNoticeAnimView = this.qmNoticeAnimView;
        if (qMNoticeAnimView != null) {
            qMNoticeAnimView.onRelease();
            this.rootView.removeView(this.qmNoticeAnimView);
            this.qmNoticeAnimView = null;
        }
        ConcurrentLinkedQueue concurrentLinkedQueue = this.intimateTaskQueue;
        if (concurrentLinkedQueue != null) {
            concurrentLinkedQueue.clear();
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBackThreadReceiveMessage(com.slzhibo.library.model.SocketMessageEvent r17) {
        /*
        r16 = this;
        r0 = r16;
        r1 = r17;
        r2 = r1.resultData;
        if (r2 != 0) goto L_0x0009;
    L_0x0008:
        return;
    L_0x0009:
        r3 = 1;
        r4 = new java.lang.Object[r3];
        r5 = 0;
        r6 = "处理 == onBackThreadReceiveMessage";
        r4[r5] = r6;
        com.blankj.utilcode.util.LogUtils.d(r4);
        r1 = r1.messageType;
        r4 = r1.hashCode();
        r6 = "hitNotify";
        r7 = "assistKing";
        r8 = "nobilityTrumpetBroadcast";
        r9 = "generalFlutterScreen";
        r10 = "universalBroadcast";
        r11 = "openNobilityBroadcast";
        r12 = 3;
        r13 = 2;
        r15 = "dayRankUp";
        r14 = "startLiveNotify";
        switch(r4) {
            case -1981791680: goto L_0x0088;
            case -1671569065: goto L_0x0080;
            case -1603387347: goto L_0x0077;
            case -941691210: goto L_0x006e;
            case -648591709: goto L_0x0066;
            case -370196576: goto L_0x005e;
            case 395254178: goto L_0x0055;
            case 805483582: goto L_0x004b;
            case 1374344608: goto L_0x0043;
            case 1525144764: goto L_0x003b;
            case 1680327801: goto L_0x0031;
            default: goto L_0x002f;
        };
    L_0x002f:
        goto L_0x0092;
    L_0x0031:
        r4 = "giftTrumpet";
        r1 = r1.equals(r4);
        if (r1 == 0) goto L_0x0092;
    L_0x0039:
        r1 = 4;
        goto L_0x0093;
    L_0x003b:
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x0092;
    L_0x0041:
        r1 = 3;
        goto L_0x0093;
    L_0x0043:
        r1 = r1.equals(r7);
        if (r1 == 0) goto L_0x0092;
    L_0x0049:
        r1 = 1;
        goto L_0x0093;
    L_0x004b:
        r4 = "intimateTaskStart";
        r1 = r1.equals(r4);
        if (r1 == 0) goto L_0x0092;
    L_0x0053:
        r1 = 0;
        goto L_0x0093;
    L_0x0055:
        r1 = r1.equals(r8);
        if (r1 == 0) goto L_0x0092;
    L_0x005b:
        r1 = 8;
        goto L_0x0093;
    L_0x005e:
        r1 = r1.equals(r9);
        if (r1 == 0) goto L_0x0092;
    L_0x0064:
        r1 = 5;
        goto L_0x0093;
    L_0x0066:
        r1 = r1.equals(r15);
        if (r1 == 0) goto L_0x0092;
    L_0x006c:
        r1 = 6;
        goto L_0x0093;
    L_0x006e:
        r1 = r1.equals(r10);
        if (r1 == 0) goto L_0x0092;
    L_0x0074:
        r1 = 9;
        goto L_0x0093;
    L_0x0077:
        r1 = r1.equals(r11);
        if (r1 == 0) goto L_0x0092;
    L_0x007d:
        r1 = 10;
        goto L_0x0093;
    L_0x0080:
        r1 = r1.equals(r14);
        if (r1 == 0) goto L_0x0092;
    L_0x0086:
        r1 = 7;
        goto L_0x0093;
    L_0x0088:
        r4 = "msgBroadcast";
        r1 = r1.equals(r4);
        if (r1 == 0) goto L_0x0092;
    L_0x0090:
        r1 = 2;
        goto L_0x0093;
    L_0x0092:
        r1 = -1;
    L_0x0093:
        switch(r1) {
            case 0: goto L_0x018e;
            case 1: goto L_0x017f;
            case 2: goto L_0x014a;
            case 3: goto L_0x013f;
            case 4: goto L_0x0112;
            case 5: goto L_0x00bb;
            case 6: goto L_0x00b4;
            case 7: goto L_0x00ad;
            case 8: goto L_0x00a6;
            case 9: goto L_0x009f;
            case 10: goto L_0x0098;
            default: goto L_0x0096;
        };
    L_0x0096:
        goto L_0x0191;
    L_0x0098:
        r2.sysNoticeType = r11;
        r0.dealSysNoticeMsgFromSocket(r2);
        goto L_0x0191;
    L_0x009f:
        r2.sysNoticeType = r10;
        r0.dealSysNoticeMsgFromSocket(r2);
        goto L_0x0191;
    L_0x00a6:
        r2.sysNoticeType = r8;
        r0.dealSysNoticeMsgFromSocket(r2);
        goto L_0x0191;
    L_0x00ad:
        r2.sysNoticeType = r14;
        r0.dealAnchorInfoNoticeMsgFromSocket(r2);
        goto L_0x0191;
    L_0x00b4:
        r2.sysNoticeType = r15;
        r0.dealAnchorInfoNoticeMsgFromSocket(r2);
        goto L_0x0191;
    L_0x00bb:
        r2.sysNoticeType = r9;
        r1 = r2.type;
        r4 = r1.hashCode();
        switch(r4) {
            case -1671569065: goto L_0x00e0;
            case -648591709: goto L_0x00d8;
            case 989204668: goto L_0x00cf;
            case 1525144764: goto L_0x00c7;
            default: goto L_0x00c6;
        };
    L_0x00c6:
        goto L_0x00e8;
    L_0x00c7:
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x00e8;
    L_0x00cd:
        r5 = 1;
        goto L_0x00e9;
    L_0x00cf:
        r4 = "recommend";
        r1 = r1.equals(r4);
        if (r1 == 0) goto L_0x00e8;
    L_0x00d7:
        goto L_0x00e9;
    L_0x00d8:
        r1 = r1.equals(r15);
        if (r1 == 0) goto L_0x00e8;
    L_0x00de:
        r5 = 2;
        goto L_0x00e9;
    L_0x00e0:
        r1 = r1.equals(r14);
        if (r1 == 0) goto L_0x00e8;
    L_0x00e6:
        r5 = 3;
        goto L_0x00e9;
    L_0x00e8:
        r5 = -1;
    L_0x00e9:
        if (r5 == 0) goto L_0x010d;
    L_0x00eb:
        if (r5 == r3) goto L_0x0101;
    L_0x00ed:
        if (r5 == r13) goto L_0x00fa;
    L_0x00ef:
        if (r5 == r12) goto L_0x00f3;
    L_0x00f1:
        goto L_0x0191;
    L_0x00f3:
        r2.sysNoticeType = r14;
        r0.dealAnchorInfoNoticeMsgFromSocket(r2);
        goto L_0x0191;
    L_0x00fa:
        r2.sysNoticeType = r15;
        r0.dealAnchorInfoNoticeMsgFromSocket(r2);
        goto L_0x0191;
    L_0x0101:
        r1 = com.slzhibo.library.utils.AppUtils.isEnableTurntable();
        if (r1 != 0) goto L_0x0108;
    L_0x0107:
        return;
    L_0x0108:
        r0.dealSysLuckMsgFromSocket(r2);
        goto L_0x0191;
    L_0x010d:
        r0.dealSysNoticeMsgFromSocket(r2);
        goto L_0x0191;
    L_0x0112:
        r1 = new java.lang.Object[r3];
        r4 = "处理高价值礼物 == MESSAGE_GIFT_TRUMPET_TYPE";
        r1[r5] = r4;
        com.blankj.utilcode.util.LogUtils.d(r1);
        r1 = r2.isQMTaskGift();
        if (r1 == 0) goto L_0x013b;
    L_0x0121:
        r1 = r2.giftNum;
        r1 = com.slzhibo.library.utils.NumberUtils.string2int(r1);
        if (r1 <= r3) goto L_0x013b;
    L_0x0129:
        r1 = r2.giftNum;
        r1 = com.slzhibo.library.utils.NumberUtils.string2int(r1);
        r3 = "1";
        r2.giftNum = r3;
    L_0x0133:
        if (r5 >= r1) goto L_0x0191;
    L_0x0135:
        r0.dealGiftNoticeMsgFromSocket(r2);
        r5 = r5 + 1;
        goto L_0x0133;
    L_0x013b:
        r0.dealGiftNoticeMsgFromSocket(r2);
        goto L_0x0191;
    L_0x013f:
        r1 = com.slzhibo.library.utils.AppUtils.isEnableTurntable();
        if (r1 != 0) goto L_0x0146;
    L_0x0145:
        return;
    L_0x0146:
        r0.dealSysLuckMsgFromSocket(r2);
        goto L_0x0191;
    L_0x014a:
        r1 = r2.gameId;
        r1 = com.slzhibo.library.utils.CacheUtils.isLocalCacheComponents(r1);
        if (r1 != 0) goto L_0x0153;
    L_0x0152:
        return;
    L_0x0153:
        r1 = r2.type;
        r4 = r1.hashCode();
        r6 = 50;
        if (r4 == r6) goto L_0x015e;
    L_0x015d:
        goto L_0x0167;
    L_0x015e:
        r4 = "2";
        r1 = r1.equals(r4);
        if (r1 == 0) goto L_0x0167;
    L_0x0166:
        goto L_0x0168;
    L_0x0167:
        r5 = -1;
    L_0x0168:
        if (r5 == 0) goto L_0x016b;
    L_0x016a:
        goto L_0x0191;
    L_0x016b:
        r1 = "msgBroadcastGame";
        r2.sysNoticeType = r1;
        r1 = com.blankj.utilcode.util.SPUtils.getInstance();
        r4 = "NOT_NOTICE_GAME_KEY";
        r1 = r1.getBoolean(r4, r3);
        if (r1 == 0) goto L_0x0191;
    L_0x017b:
        r0.dealGameNoticeMsgFromSocket(r2);
        goto L_0x0191;
    L_0x017f:
        r1 = r0.onLiveFloatingScreenHelpCallback;
        r1 = r1.isLiveEnd();
        if (r1 == 0) goto L_0x0188;
    L_0x0187:
        return;
    L_0x0188:
        r2.sysNoticeType = r7;
        r0.dealGameNoticeMsgFromSocket(r2);
        goto L_0x0191;
    L_0x018e:
        r0.dealIntimateTaskFromSocket(r2);
    L_0x0191:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.live.help.LiveFloatingScreenHelp.onBackThreadReceiveMessage(com.slzhibo.library.model.SocketMessageEvent):void");
    }

    public void dealWorkCallBackMsg(int i) {
        if (i == 10004) {
            LogUtils.d(new Object[]{"处理高价值礼物 == dealWorkCallBackMsg"});
            dealGiftNotice();
        } else if (i != 10005) {
            switch (i) {
                case ConstantUtils.SYS_LUCK_HIT /*10010*/:
                    dealSysLuckNotice();
                    return;
                case ConstantUtils.ANCHOR_INFO_NOTICE /*10011*/:
                    dealAnchorInfoNotice();
                    return;
                case ConstantUtils.GAME_NOTICE /*10012*/:
                    dealGameNotice();
                    return;
                case ConstantUtils.INTIMATE_TASK_NOTICE /*10013*/:
                    dealIntimateTask();
                    return;
                default:
                    return;
            }
        } else {
            dealSysNotice();
        }
    }

    public void clear() {
        clearAllMapData();
        clearQMNoticeAnimView();
        clearCompositeDisposable();
        this.canShowGiftNotice.set(true);
        this.canShowAnchorInfoNotice.set(true);
        this.canShowGameNotice.set(true);
        this.canShowSysNotice.set(true);
        this.canShowLuckNotice.set(true);
        this.canShowIntimateNotice.set(true);
        this.curAnchorInfoNoticeEntity = null;
        this.curGameNoticeEntity = null;
        this.tempSysNoticeResultData = null;
        String str = "";
        this.luckNoticeLiveId = str;
        this.giftNoticeLiveId = str;
        this.mContext = null;
        this.rootView = null;
        this.mFragmentManager = null;
        this.liveId = null;
        this.mLivePusherInfoView = null;
        this.qmNoticeAnimView = null;
        this.giftNoticeQueue = null;
        this.anchorInfoNoticeQueue = null;
        this.sysNoticeQueue = null;
        this.luckNoticeQueue = null;
        this.gameNoticeQueue = null;
        this.intimateTaskQueue = null;
        this.canShowGiftNotice = null;
        this.canShowSysNotice = null;
        this.canShowLuckNotice = null;
        this.canShowAnchorInfoNotice = null;
        this.canShowGameNotice = null;
        this.canShowIntimateNotice = null;
        this.onLiveFloatingScreenHelpCallback = null;
    }

    private void initListener() {
        this.mLivePusherInfoView.setGiftAnimListener(new SimpleAnimatorListener() {
            public void onAnimationStart(Animator animator) {
                LiveFloatingScreenHelp.this.canShowGiftNotice.set(false);
            }

            public void onAnimationEnd(Animator animator) {
                LiveFloatingScreenHelp.this.canShowGiftNotice.set(true);
                if (LiveFloatingScreenHelp.this.giftNoticeQueue == null) {
                    return;
                }
                if (LiveFloatingScreenHelp.this.giftNoticeQueue.isEmpty() != null) {
                    LiveFloatingScreenHelp.this.mLivePusherInfoView.hideGiftNoticeView();
                } else {
                    LiveFloatingScreenHelp.this.sendWorkHandlerEmptyMessage(10004);
                }
            }

            public void onAnimationCancel(Animator animator) {
                LiveFloatingScreenHelp.this.canShowGiftNotice.set(true);
                if (LiveFloatingScreenHelp.this.giftNoticeQueue == null) {
                    return;
                }
                if (LiveFloatingScreenHelp.this.giftNoticeQueue.isEmpty() != null) {
                    LiveFloatingScreenHelp.this.mLivePusherInfoView.hideGiftNoticeView();
                } else {
                    LiveFloatingScreenHelp.this.sendWorkHandlerEmptyMessage(10004);
                }
            }
        });
        this.mLivePusherInfoView.setCharmAnimListener(new SimpleAnimatorListener() {
            public void onAnimationStart(Animator animator) {
                LiveFloatingScreenHelp.this.canShowAnchorInfoNotice.set(false);
            }

            public void onAnimationEnd(Animator animator) {
                LiveFloatingScreenHelp.this.canShowAnchorInfoNotice.set(true);
                if (LiveFloatingScreenHelp.this.anchorInfoNoticeQueue == null) {
                    return;
                }
                if (LiveFloatingScreenHelp.this.anchorInfoNoticeQueue.isEmpty() != null) {
                    LiveFloatingScreenHelp.this.mLivePusherInfoView.hideCharmNoticeView();
                } else {
                    LiveFloatingScreenHelp.this.sendWorkHandlerEmptyMessage(ConstantUtils.ANCHOR_INFO_NOTICE);
                }
            }

            public void onAnimationCancel(Animator animator) {
                LiveFloatingScreenHelp.this.canShowAnchorInfoNotice.set(true);
                if (LiveFloatingScreenHelp.this.anchorInfoNoticeQueue == null) {
                    return;
                }
                if (LiveFloatingScreenHelp.this.anchorInfoNoticeQueue.isEmpty() != null) {
                    LiveFloatingScreenHelp.this.mLivePusherInfoView.hideCharmNoticeView();
                } else {
                    LiveFloatingScreenHelp.this.sendWorkHandlerEmptyMessage(ConstantUtils.ANCHOR_INFO_NOTICE);
                }
            }
        });
        this.mLivePusherInfoView.setSysNoticeAnimListener(new SimpleAnimatorListener() {
            public void onAnimationStart(Animator animator) {
                LiveFloatingScreenHelp.this.canShowSysNotice.set(false);
            }

            public void onAnimationEnd(Animator animator) {
                LiveFloatingScreenHelp.this.canShowSysNotice.set(true);
                if (LiveFloatingScreenHelp.this.sysNoticeQueue == null) {
                    return;
                }
                if (LiveFloatingScreenHelp.this.sysNoticeQueue.isEmpty() != null) {
                    LiveFloatingScreenHelp.this.mLivePusherInfoView.hideSysNoticeView();
                } else {
                    LiveFloatingScreenHelp.this.sendWorkHandlerEmptyMessage(10005);
                }
            }

            public void onAnimationCancel(Animator animator) {
                LiveFloatingScreenHelp.this.canShowSysNotice.set(true);
                if (LiveFloatingScreenHelp.this.sysNoticeQueue == null) {
                    return;
                }
                if (LiveFloatingScreenHelp.this.sysNoticeQueue.isEmpty() != null) {
                    LiveFloatingScreenHelp.this.mLivePusherInfoView.hideSysNoticeView();
                } else {
                    LiveFloatingScreenHelp.this.sendWorkHandlerEmptyMessage(10005);
                }
            }
        });
        this.mLivePusherInfoView.setLuckNoticeAnimListener(new SimpleAnimatorListener() {
            public void onAnimationStart(Animator animator) {
                LiveFloatingScreenHelp.this.canShowLuckNotice.set(false);
            }

            public void onAnimationEnd(Animator animator) {
                LiveFloatingScreenHelp.this.canShowLuckNotice.set(true);
                if (LiveFloatingScreenHelp.this.luckNoticeQueue == null) {
                    return;
                }
                if (LiveFloatingScreenHelp.this.luckNoticeQueue.isEmpty() != null) {
                    LiveFloatingScreenHelp.this.mLivePusherInfoView.hideLuckNoticeView();
                } else {
                    LiveFloatingScreenHelp.this.sendWorkHandlerEmptyMessage(ConstantUtils.SYS_LUCK_HIT);
                }
            }

            public void onAnimationCancel(Animator animator) {
                LiveFloatingScreenHelp.this.canShowLuckNotice.set(true);
                if (LiveFloatingScreenHelp.this.luckNoticeQueue == null) {
                    return;
                }
                if (LiveFloatingScreenHelp.this.luckNoticeQueue.isEmpty() != null) {
                    LiveFloatingScreenHelp.this.mLivePusherInfoView.hideLuckNoticeView();
                } else {
                    LiveFloatingScreenHelp.this.sendWorkHandlerEmptyMessage(ConstantUtils.SYS_LUCK_HIT);
                }
            }
        });
        this.mLivePusherInfoView.setGameNoticeAnimListener(new SimpleAnimatorListener() {
            public void onAnimationStart(Animator animator) {
                LiveFloatingScreenHelp.this.canShowGameNotice.set(false);
            }

            public void onAnimationEnd(Animator animator) {
                LiveFloatingScreenHelp.this.canShowGameNotice.set(true);
                if (LiveFloatingScreenHelp.this.gameNoticeQueue == null) {
                    return;
                }
                if (LiveFloatingScreenHelp.this.gameNoticeQueue.isEmpty() != null) {
                    LiveFloatingScreenHelp.this.mLivePusherInfoView.hideGameNoticeView();
                } else {
                    LiveFloatingScreenHelp.this.sendWorkHandlerEmptyMessage(ConstantUtils.GAME_NOTICE);
                }
            }

            public void onAnimationCancel(Animator animator) {
                LiveFloatingScreenHelp.this.canShowGameNotice.set(true);
                if (LiveFloatingScreenHelp.this.gameNoticeQueue == null) {
                    return;
                }
                if (LiveFloatingScreenHelp.this.gameNoticeQueue.isEmpty() != null) {
                    LiveFloatingScreenHelp.this.mLivePusherInfoView.hideGameNoticeView();
                } else {
                    LiveFloatingScreenHelp.this.sendWorkHandlerEmptyMessage(ConstantUtils.GAME_NOTICE);
                }
            }
        });
        this.mLivePusherInfoView.initLivePusherInfoCallback(2, this.mFragmentManager, new SimpleLivePusherInfoCallback() {
            public void onClickAnchorAvatarListener(View view) {
                if (LiveFloatingScreenHelp.this.onLiveFloatingScreenHelpCallback != null) {
                    LiveFloatingScreenHelp.this.onLiveFloatingScreenHelpCallback.onClickAnchorAvatarListener();
                }
            }

            public void onClickGiftNoticeListener(View view) {
                if (LiveFloatingScreenHelp.this.onLiveFloatingScreenHelpCallback != null) {
                    LiveFloatingScreenHelp.this.onLiveFloatingScreenHelpCallback.startActivityById(LiveFloatingScreenHelp.this.giftNoticeLiveId);
                }
            }

            public void onClickAnchorInfoNoticeListener(View view) {
                if (LiveFloatingScreenHelp.this.curAnchorInfoNoticeEntity != null) {
                    if (TextUtils.equals(LiveFloatingScreenHelp.this.curAnchorInfoNoticeEntity.type, ConnectSocketParams.RESULT_DATA_ANCHOR_OPEN) != null) {
                        view = LiveFloatingScreenHelp.this;
                        view.updateStartLiveNoticeCount(view.curAnchorInfoNoticeEntity.forwardLiveId);
                    }
                    LiveFloatingScreenHelp.this.onLiveFloatingScreenHelpCallback.startActivityById(LiveFloatingScreenHelp.this.curAnchorInfoNoticeEntity.forwardLiveId);
                }
            }

            public void onClickSysNoticeListener(View view) {
                if (LiveFloatingScreenHelp.this.tempSysNoticeResultData != null) {
                    view = LiveFloatingScreenHelp.this.tempSysNoticeResultData.sysNoticeType;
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
                        LiveFloatingScreenHelp.this.trumpetNoticeClick();
                    } else if (i == 1) {
                        LiveFloatingScreenHelp.this.sysNoticeClick();
                    } else if (i == 2) {
                        LiveFloatingScreenHelp.this.nobilityNoticeClick();
                    } else if (i == 3) {
                        LiveFloatingScreenHelp.this.generalNoticeClick();
                    }
                }
            }

            public void onClickLuckNoticeListener(View view) {
                if (LiveFloatingScreenHelp.this.onLiveFloatingScreenHelpCallback != null) {
                    LiveFloatingScreenHelp.this.onLiveFloatingScreenHelpCallback.startActivityById(LiveFloatingScreenHelp.this.luckNoticeLiveId);
                }
            }

            public void onClickGameNoticeListener(View view) {
                if (LiveFloatingScreenHelp.this.curGameNoticeEntity != null) {
                    view = CacheUtils.getLocalCacheComponentsByGameId(LiveFloatingScreenHelp.this.curGameNoticeEntity.gameId);
                    if (!(view == null || LiveFloatingScreenHelp.this.onLiveFloatingScreenHelpCallback == null)) {
                        LiveFloatingScreenHelp.this.onLiveFloatingScreenHelpCallback.showComponentsWebViewDialog(true, view);
                    }
                }
            }

            public void onFollowAnchorListener(View view) {
                if (LiveFloatingScreenHelp.this.onLiveFloatingScreenHelpCallback != null) {
                    LiveFloatingScreenHelp.this.onLiveFloatingScreenHelpCallback.onFollowAnchorListener(view);
                }
            }

            public void onClickUserAvatarListener(UserEntity userEntity) {
                if (LiveFloatingScreenHelp.this.onLiveFloatingScreenHelpCallback != null) {
                    LiveFloatingScreenHelp.this.onLiveFloatingScreenHelpCallback.onClickUserAvatarListener(userEntity);
                }
            }

            public void onClickAdBannerListener(BannerEntity bannerEntity) {
                if (LiveFloatingScreenHelp.this.onLiveFloatingScreenHelpCallback != null) {
                    LiveFloatingScreenHelp.this.onLiveFloatingScreenHelpCallback.onAdBannerClick(bannerEntity);
                }
            }

            public void onNobilityOpenListener() {
                if (LiveFloatingScreenHelp.this.onLiveFloatingScreenHelpCallback != null) {
                    LiveFloatingScreenHelp.this.onLiveFloatingScreenHelpCallback.toNobilityOpenActivity();
                }
            }

            public void onClickGuardListener(GuardItemEntity guardItemEntity) {
                super.onClickGuardListener(guardItemEntity);
                if (LiveFloatingScreenHelp.this.onLiveFloatingScreenHelpCallback != null) {
                    LiveFloatingScreenHelp.this.onLiveFloatingScreenHelpCallback.showGuardListDialog(guardItemEntity);
                }
            }

            public void onClickAudienceListener(View view) {
                super.onClickAudienceListener(view);
                if (LiveFloatingScreenHelp.this.onLiveFloatingScreenHelpCallback != null) {
                    LiveFloatingScreenHelp.this.onLiveFloatingScreenHelpCallback.showPayLiveEvaluationDialog();
                }
            }

            public void onClickNoticeListener(View view) {
                super.onClickNoticeListener(view);
                if (LiveFloatingScreenHelp.this.onLiveFloatingScreenHelpCallback != null) {
                    LiveFloatingScreenHelp.this.onLiveFloatingScreenHelpCallback.showLinkNoticeManageDialog();
                }
            }
        });
    }

    private void dealIntimateTaskFromSocket(ResultData resultData) {
        synchronized (LiveFloatingScreenHelp.class) {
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

    private void dealGameNoticeMsgFromSocket(ResultData resultData) {
        synchronized (LiveFloatingScreenHelp.class) {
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

    private void dealSysLuckMsgFromSocket(ResultData resultData) {
        synchronized (LiveFloatingScreenHelp.class) {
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

    private void dealGiftNoticeMsgFromSocket(ResultData resultData) {
        LogUtils.d(new Object[]{"处理高价值礼物 == dealGiftNoticeMsgFromSocket"});
        synchronized (LiveFloatingScreenHelp.class) {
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
        synchronized (LiveFloatingScreenHelp.class) {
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
        synchronized (LiveFloatingScreenHelp.class) {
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

    private void dealIntimateTask() {
        if (this.canShowIntimateNotice.get()) {
            ResultData resultData = (ResultData) this.intimateTaskQueue.poll();
            if (resultData != null) {
                this.canShowIntimateNotice.set(false);
                handlerMainPost(new -$$Lambda$LiveFloatingScreenHelp$U7-K5NxskKrU6Z_dmvpeRmmFgcU(this, resultData));
            }
        }
    }

    public /* synthetic */ void lambda$dealIntimateTask$0$LiveFloatingScreenHelp(ResultData resultData) {
        addQMNoticeAnimView(resultData);
    }

    private void dealGameNotice() {
        if (this.canShowGameNotice.get()) {
            ResultData resultData = (ResultData) this.gameNoticeQueue.poll();
            if (resultData != null) {
                if (SPUtils.getInstance().getBoolean(ConstantUtils.NOTICE_GAME_KEY, true) || !TextUtils.equals(resultData.sysNoticeType, ConnectSocketParams.MESSAGE_MSG_BROADCAST_TYPE_GAME)) {
                    this.canShowGameNotice.set(false);
                    this.curGameNoticeEntity = resultData;
                    handlerMainPost(new -$$Lambda$LiveFloatingScreenHelp$KiEqXQ300Ef9MUraYQnllMUenVQ(this, resultData));
                } else {
                    if (this.gameNoticeQueue.isEmpty()) {
                        handlerMainPost(new -$$Lambda$LiveFloatingScreenHelp$zzGY25tlGzkW3MgDyeiHWb4T18s());
                    } else {
                        sendWorkHandlerEmptyMessage(ConstantUtils.GAME_NOTICE);
                    }
                }
            }
        }
    }

    public /* synthetic */ void lambda$dealGameNotice$1$LiveFloatingScreenHelp() {
        this.mLivePusherInfoView.hideGameNoticeView();
    }

    public /* synthetic */ void lambda$dealGameNotice$2$LiveFloatingScreenHelp(ResultData resultData) {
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
                handlerMainPost(new -$$Lambda$LiveFloatingScreenHelp$zenTIoKgK_yUdGJzk-H-_neAWXw(this, resultData));
            }
        }
    }

    public /* synthetic */ void lambda$dealSysLuckNotice$3$LiveFloatingScreenHelp(ResultData resultData) {
        this.mLivePusherInfoView.setLuckNoticeAnim(resultData, this.liveId, this.trumpetPlayPeriod);
        ChatEntity chatEntity = new ChatEntity();
        chatEntity.setMsgText(this.mContext.getString(R.string.fq_msg_attention_tips));
        chatEntity.setMsgType(19);
        chatEntity.setTargetName(resultData.anchorName);
        chatEntity.setMsgSendName(resultData.userName);
        chatEntity.setPropId(resultData.drawWay);
        chatEntity.setPropName(resultData.propName);
        chatEntity.setPropNum(resultData.propCount);
        chatEntity.setTargetId(TextUtils.equals(this.liveId, resultData.forwardLiveId) ? null : resultData.forwardLiveId);
        resultData = this.onLiveFloatingScreenHelpCallback;
        if (resultData != null) {
            resultData.addMsgToLiveChatMsgView(chatEntity);
        }
    }

    private void handlerMainPost(Runnable runnable) {
        OnLiveFloatingScreenHelpCallback onLiveFloatingScreenHelpCallback = this.onLiveFloatingScreenHelpCallback;
        if (onLiveFloatingScreenHelpCallback != null) {
            onLiveFloatingScreenHelpCallback.handlerMainPost(runnable);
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
                    LiveFloatingScreenHelp.this.canShowIntimateNotice.set(true);
                    if (!LiveFloatingScreenHelp.this.intimateTaskQueue.isEmpty()) {
                        LiveFloatingScreenHelp.this.sendWorkHandlerEmptyMessage(ConstantUtils.INTIMATE_TASK_NOTICE);
                    }
                }

                public void onUserCardListener(String str) {
                    super.onUserCardListener(str);
                    if (LiveFloatingScreenHelp.this.onLiveFloatingScreenHelpCallback != null) {
                        LiveFloatingScreenHelp.this.onLiveFloatingScreenHelpCallback.getUserCardInfo(str);
                    }
                }
            });
            LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            this.rootView.addView(this.qmNoticeAnimView, layoutParams);
        }
        this.qmNoticeAnimView.showNoticeAnimView(false, resultData.putAvatar, resultData.putName, resultData.giftName, resultData.giftNum, resultData.taskName, resultData.putUserId, resultData.taskId);
    }

    private void dealAnchorInfoNotice() {
        if (this.canShowAnchorInfoNotice.get()) {
            ResultData resultData = (ResultData) this.anchorInfoNoticeQueue.poll();
            if (resultData != null) {
                this.canShowAnchorInfoNotice.set(false);
                this.curAnchorInfoNoticeEntity = resultData;
                handlerMainPost(new -$$Lambda$LiveFloatingScreenHelp$PJQ6ykF-z33nmhP1XYQHOuZtsAY(this, resultData));
            }
        }
    }

    public /* synthetic */ void lambda$dealAnchorInfoNotice$4$LiveFloatingScreenHelp(ResultData resultData) {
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
                handlerMainPost(new -$$Lambda$LiveFloatingScreenHelp$cUh4xwhwkDxqmlZJQLa3kHhtzgI(this, resultData));
            }
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void lambda$dealSysNotice$5$LiveFloatingScreenHelp(com.slzhibo.library.model.SocketMessageEvent.ResultData r6) {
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
        if (r0 == 0) goto L_0x008b;
    L_0x0038:
        if (r0 == r4) goto L_0x006b;
    L_0x003a:
        if (r0 == r3) goto L_0x0052;
    L_0x003c:
        if (r0 == r2) goto L_0x0040;
    L_0x003e:
        goto L_0x00b2;
    L_0x0040:
        r0 = r6.type;
        r1 = "recommend";
        r0 = android.text.TextUtils.equals(r1, r0);
        if (r0 == 0) goto L_0x00b2;
    L_0x004a:
        r0 = r5.mLivePusherInfoView;
        r1 = r5.nobilityPlayPeriod;
        r0.setSysNobilityRecommendHotAnim(r6, r1);
        goto L_0x00b2;
    L_0x0052:
        r0 = r6.nobilityType;
        if (r0 != r4) goto L_0x0061;
    L_0x0056:
        r0 = r6.type;
        r1 = "2";
        r0 = android.text.TextUtils.equals(r0, r1);
        if (r0 == 0) goto L_0x0061;
    L_0x0060:
        return;
    L_0x0061:
        r0 = r5.mLivePusherInfoView;
        r1 = r5.liveId;
        r2 = r5.nobilityPlayPeriod;
        r0.setSysNobilityOpenAnim(r6, r1, r2);
        goto L_0x00b2;
    L_0x006b:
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
        r6 = r5.onLiveFloatingScreenHelpCallback;
        if (r6 == 0) goto L_0x00b2;
    L_0x0087:
        r6.addMsgToLiveChatMsgView(r0);
        goto L_0x00b2;
    L_0x008b:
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
        r6 = r5.onLiveFloatingScreenHelpCallback;
        if (r6 == 0) goto L_0x00b2;
    L_0x00af:
        r6.addMsgToLiveChatMsgView(r0);
    L_0x00b2:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.live.help.LiveFloatingScreenHelp.lambda$dealSysNotice$5$LiveFloatingScreenHelp(com.slzhibo.library.model.SocketMessageEvent$ResultData):void");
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

    public void sysNoticeClick() {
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
        if (r3 == 0) goto L_0x0043;
    L_0x0031:
        if (r3 == r6) goto L_0x0034;
    L_0x0033:
        goto L_0x0049;
    L_0x0034:
        r2 = "    ";	 Catch:{ Exception -> 0x0049 }
        r0 = com.slzhibo.library.ui.view.dialog.WebViewDialog.newInstance(r2, r0);	 Catch:{ Exception -> 0x0049 }
        r2 = r7.mFragmentManager;	 Catch:{ Exception -> 0x0049 }
        r0.show(r2);	 Catch:{ Exception -> 0x0049 }
        r7.getBroadcastClick(r1);	 Catch:{ Exception -> 0x0049 }
        goto L_0x0049;
    L_0x0043:
        r7.getBroadcastClick(r1);
        r7.noticeClickToActivity(r0);
    L_0x0049:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.live.help.LiveFloatingScreenHelp.sysNoticeClick():void");
    }

    public void trumpetNoticeClick() {
        ResultData resultData = this.tempSysNoticeResultData;
        if (resultData != null) {
            updateTrumpetClickCount(resultData.trumpetId);
            noticeClickToActivity(this.tempSysNoticeResultData.liveId);
        }
    }

    private void noticeClickToActivity(String str) {
        if (this.onLiveFloatingScreenHelpCallback != null) {
            RxTimerUtils.getInstance().timer(this.mContext, 200, TimeUnit.MILLISECONDS, new -$$Lambda$LiveFloatingScreenHelp$s6UhxE-WWWwEq_bUvBwFKNrW-G8(this, str));
        }
    }

    public /* synthetic */ void lambda$noticeClickToActivity$6$LiveFloatingScreenHelp(String str, long j) {
        this.onLiveFloatingScreenHelpCallback.startActivityById(str);
    }

    private void sendWorkHandlerEmptyMessage(int i) {
        OnLiveFloatingScreenHelpCallback onLiveFloatingScreenHelpCallback = this.onLiveFloatingScreenHelpCallback;
        if (onLiveFloatingScreenHelpCallback != null) {
            onLiveFloatingScreenHelpCallback.sendWorkHandlerEmptyMessage(i);
        }
    }

    private void sendWorkHandlerEmptyMessageDelayed(int i, long j) {
        OnLiveFloatingScreenHelpCallback onLiveFloatingScreenHelpCallback = this.onLiveFloatingScreenHelpCallback;
        if (onLiveFloatingScreenHelpCallback != null) {
            onLiveFloatingScreenHelpCallback.sendWorkHandlerEmptyMessage(i, j);
        }
    }

    private void dealGiftNotice() {
        if (this.canShowGiftNotice.get()) {
            ResultData resultData = (ResultData) this.giftNoticeQueue.poll();
            if (resultData != null) {
                this.canShowGiftNotice.set(false);
                this.giftNoticeLiveId = resultData.liveId;
                handlerMainPost(new -$$Lambda$LiveFloatingScreenHelp$lOltO6qB0VDZmIIUbWIC1jntYhw(this, resultData));
            }
        }
    }

    public /* synthetic */ void lambda$dealGiftNotice$7$LiveFloatingScreenHelp(ResultData resultData) {
        this.mLivePusherInfoView.setGiftNoticeAnim(resultData.userName, resultData.anchorName, resultData.giftNum, resultData.giftName, resultData.markId, AppUtils.getGiftNoticeInterval());
    }

    private void getBroadcastClick(String str) {
        ApiRetrofit.getInstance().getApiService().broadcastClickCountUpdate(new RequestParams().getBroadcastClickParams(str)).map(new ServerResultFunction<Object>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Object>(this.mContext, false) {
            public void accept(Object obj) {
            }

            public void onError(Throwable th) {
            }

            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                LiveFloatingScreenHelp.this.compositeDisposableAdd(disposable);
            }
        });
    }

    private void updateTrumpetClickCount(String str) {
        ApiRetrofit.getInstance().getApiService().updateClickTrumpetCount(new RequestParams().getTrumpetSendUpdateTrumpetClickCountParams(str)).map(new ServerResultFunction<Object>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Object>(this.mContext, false) {
            public void accept(Object obj) {
            }

            public void onError(Throwable th) {
            }

            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                LiveFloatingScreenHelp.this.compositeDisposableAdd(disposable);
            }
        });
    }

    private void updateStartLiveNoticeCount(String str) {
        ApiRetrofit.getInstance().getApiService().startLiveNoticeClickCountUpdateService(new RequestParams().getVipSeatListParams(str)).map(new ServerResultFunction<Object>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Object>(this.mContext, false) {
            public void accept(Object obj) {
            }

            public void onError(Throwable th) {
            }

            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                LiveFloatingScreenHelp.this.compositeDisposableAdd(disposable);
            }
        });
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

    private void clearAllMapData() {
        ConcurrentLinkedQueue concurrentLinkedQueue = this.giftNoticeQueue;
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
        concurrentLinkedQueue = this.intimateTaskQueue;
        if (concurrentLinkedQueue != null) {
            concurrentLinkedQueue.clear();
        }
    }
}
