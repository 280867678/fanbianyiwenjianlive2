package com.slzhibo.library.ui.view.dialog;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.CacheDiskUtils;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.SPUtils;
import com.bumptech.glide.Glide;
import com.slzhibo.library.R;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.download.GiftDownLoadManager;
import com.slzhibo.library.download.ResHotLoadManager;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.exception.ApiException;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.BaseUserEntity;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.LotteryBoomDetailEntity;
import com.slzhibo.library.model.LotteryLuckReportEntity;
import com.slzhibo.library.model.LotteryPrizeEntity;
import com.slzhibo.library.model.LotteryRecordEntity;
import com.slzhibo.library.model.LotteryTurntableDrawEntity;
import com.slzhibo.library.model.LotteryTurntableInfoEntity;
import com.slzhibo.library.model.LotteryUserRankEntity;
import com.slzhibo.library.model.LuckValueEntity;
import com.slzhibo.library.model.TurntableMode;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.ui.adapter.LotteryRecordAdapter;
import com.slzhibo.library.ui.adapter.LotteryTopAnchorAdapter;
import com.slzhibo.library.ui.adapter.LotteryTopUserAdapter;
import com.slzhibo.library.ui.interfaces.OnLotteryBoomCallback;
import com.slzhibo.library.ui.interfaces.impl.SimpleSVGACallBack;
import com.slzhibo.library.ui.view.custom.LotteryBoomView;
import com.slzhibo.library.ui.view.custom.LotteryTicketBtnView;
import com.slzhibo.library.ui.view.custom.MarqueeLotteryNoticeView;
import com.slzhibo.library.ui.view.custom.luckpan.LuckPanView;
import com.slzhibo.library.ui.view.custom.luckpan.LuckPanView.Builder;
import com.slzhibo.library.ui.view.custom.luckpan.RotateListener;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.divider.RVDividerLotteryRecord;
import com.slzhibo.library.ui.view.emptyview.LotteryTopEmptyView;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.headview.LotteryAnchorTopHeadView;
import com.slzhibo.library.ui.view.headview.LotteryRecordHeadView;
import com.slzhibo.library.ui.view.widget.Html5WebView;
import com.slzhibo.library.ui.view.widget.Html5WebView.BaseWebViewClient;
import com.slzhibo.library.ui.view.widget.marqueen.MarqueeFactory;
import com.slzhibo.library.ui.view.widget.marqueen.MarqueeView;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow$GravityMode;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.svga.SVGAImageView;
import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.LogEventUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SvgaUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.rxlifecycle2.android.FragmentEvent;
import com.tencent.smtt.sdk.WebView;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class LotteryDialog extends BaseBottomDialogFragment {
    public static final int DEF_BOOM_STATUS = -1;
    public static final int MAX_VALUE = 400;
    private final int CONTENT_TYPE_1 = 1;
    private final int CONTENT_TYPE_2 = 2;
    private final int CONTENT_TYPE_3 = 3;
    private final int CONTENT_TYPE_4 = 4;
    private final int TICKET_TYPE_1 = 1;
    private final int TICKET_TYPE_10 = 10;
    private final int TICKET_TYPE_100 = 100;
    private LotteryTopAnchorAdapter anchorAdapter;
    private LotteryAnchorTopHeadView anchorTopHeadView;
    private ArrayList<LotteryPrizeEntity> awardList;
    private int contentType = 1;
    private Bitmap defaultPrizeBitmap;
    private LotteryTopEmptyView emptyViewAnchor;
    private LotteryTopEmptyView emptyViewUser;
    private FrameLayout flDialogBg;
    private FrameLayout flRotateContentView;
    private LotteryBoomView generalBoomView;
    private LuckPanView generalLuckPanView;
    private int generalProgress = 0;
    private int generalTicketType = 1;
    private String generalVersion;
    private boolean isGeneralBooming;
    private boolean isGeneralClick;
    private boolean isGeneralLoading = true;
    private boolean isLoadingGeneralSuccess = false;
    private boolean isLoadingLuxurySuccess = false;
    private boolean isLuxury = false;
    private boolean isLuxuryBooming;
    private boolean isLuxuryClick;
    private boolean isLuxuryLoading = true;
    private ImageView ivBack;
    private ImageView ivFullStars;
    private ImageView ivLotteryTopLuck;
    private ImageView ivNoticeDot;
    private String liveId;
    private LinearLayout llLoadingFailBg;
    private LinearLayout llLotteryContentBg;
    private LinearLayout llMoreContentBg;
    private LinearLayout llTicketBtnContentBg;
    private LinearLayout llTopAnchorBg;
    private LinearLayout llTopContentBg;
    private String localGeneralVersion;
    private String localLuxuryVersion;
    private LotteryTicketBtnView lotteryTicketBtnView1;
    private LotteryTicketBtnView lotteryTicketBtnView10;
    private LotteryTicketBtnView lotteryTicketBtnView100;
    private LotteryBoomView luxuryBoomView;
    private LuckPanView luxuryLuckPanView;
    private int luxuryProgress = 0;
    private int luxuryTicketType = 1;
    private String luxuryVersion;
    private MarqueeFactory<LinearLayout, LotteryLuckReportEntity> marqueeFactory;
    private List<LotteryLuckReportEntity> marqueeList = new ArrayList();
    private MarqueeView marqueeViewNotice;
    private View marqueeViewRoot;
    private MorePopDialog morePopDialog;
    private double myBalance;
    private OnLotteryDialogCallback onLotteryDialogCallback;
    private LotteryRecordAdapter recordAdapter;
    private String recordDateStr;
    private LotteryRecordHeadView recordHeadView;
    private SmartRefreshLayout recordRefreshLayout;
    private RecyclerView recyclerViewAnchor;
    private RecyclerView recyclerViewRecord;
    private RecyclerView recyclerViewUser;
    private RelativeLayout rlNoticeBellBg;
    private SimpleSVGACallBack simpleSVGACallBack;
    private SVGAImageView svLuckAnim;
    private SVGAParser svgaParser;
    private TextView tvGeneralRoulette;
    private TextView tvLoadingText;
    private TextView tvLuckyValue;
    private TextView tvLuxuryRoulette;
    private TextView tvMore;
    private TextView tvMoreTitle;
    private TextView tvPrice;
    private TextView tvTicketTips;
    private TextView tvTopAnchor;
    private TextView tvTopTips;
    private TextView tvTopUser;
    private LotteryTopUserAdapter userAdapter;
    private Html5WebView webView;

    private class Html5WebViewClient extends BaseWebViewClient {
        private Html5WebViewClient() {
        }

        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            LotteryDialog.this.tvLoadingText.setVisibility(null);
            LotteryDialog.this.recordRefreshLayout.setVisibility(4);
            LotteryDialog.this.webView.setVisibility(4);
        }

        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            LotteryDialog.this.tvLoadingText.setVisibility(4);
            LotteryDialog.this.recordRefreshLayout.setVisibility(4);
            LotteryDialog.this.webView.setVisibility(null);
        }
    }

    public interface OnLotteryDialogCallback {
        void onClickAnchorAvatarListener(AnchorEntity anchorEntity);

        void onClickUserAvatarListener(UserEntity userEntity);

        void onJumpBackpackDialogListener();
    }

    private String getAreaBgColor(int i) {
        return (i == 0 || i == 1) ? "#FFECA2" : (i == 2 || i == 3) ? "#FFD4D4" : (i == 4 || i == 5) ? "#D4E9FF" : "#FFFFFF";
    }

    public float getDimAmount() {
        return 0.0f;
    }

    public static LotteryDialog newInstance(String str, OnLotteryDialogCallback onLotteryDialogCallback) {
        Bundle bundle = new Bundle();
        Fragment lotteryDialog = new LotteryDialog();
        bundle.putString(ConstantUtils.RESULT_ITEM, str);
        lotteryDialog.setArguments(bundle);
        lotteryDialog.setOnLotteryDialogCallback(onLotteryDialogCallback);
        return lotteryDialog;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.liveId = bundle.getString(ConstantUtils.RESULT_ITEM);
    }

    protected int getLayoutRes() {
        return R.layout.fq_dialog_lottery;
    }

    protected void initView(View view) {
        this.generalLuckPanView = (LuckPanView) view.findViewById(R.id.general_rotate);
        this.luxuryLuckPanView = (LuckPanView) view.findViewById(R.id.luxury_rotate);
        this.tvPrice = (TextView) view.findViewById(R.id.tv_price);
        this.svLuckAnim = (SVGAImageView) view.findViewById(R.id.iv_svga);
        this.svgaParser = new SVGAParser(this.mContext);
        this.tvGeneralRoulette = (TextView) view.findViewById(R.id.tv_general_roulette);
        this.tvLuxuryRoulette = (TextView) view.findViewById(R.id.tv_luxury_roulette);
        this.tvLoadingText = (TextView) view.findViewById(R.id.tv_loading_text);
        this.tvMore = (TextView) view.findViewById(R.id.tv_more);
        this.tvLuckyValue = (TextView) view.findViewById(R.id.tv_lucky_value);
        this.tvTicketTips = (TextView) view.findViewById(R.id.tv_ticket_tips);
        this.ivNoticeDot = (ImageView) view.findViewById(R.id.iv_dot);
        this.lotteryTicketBtnView1 = (LotteryTicketBtnView) view.findViewById(R.id.btn_ticket_1);
        this.lotteryTicketBtnView10 = (LotteryTicketBtnView) view.findViewById(R.id.btn_ticket_10);
        this.lotteryTicketBtnView100 = (LotteryTicketBtnView) view.findViewById(R.id.btn_ticket_100);
        this.ivBack = (ImageView) view.findViewById(R.id.iv_back);
        this.ivLotteryTopLuck = (ImageView) view.findViewById(R.id.iv_lottery_top_luck);
        this.ivFullStars = (ImageView) view.findViewById(R.id.iv_full_stars);
        this.marqueeViewNotice = (MarqueeView) view.findViewById(R.id.marquee_notice_tips);
        this.marqueeViewRoot = view.findViewById(R.id.ll_marquee_root);
        this.flDialogBg = (FrameLayout) view.findViewById(R.id.fl_lottery_dialog_bg);
        this.llTopContentBg = (LinearLayout) view.findViewById(R.id.ll_top_content_bg);
        this.llLotteryContentBg = (LinearLayout) view.findViewById(R.id.ll_lottery_content_bg);
        this.llTopAnchorBg = (LinearLayout) view.findViewById(R.id.ll_top_anchor_bg);
        this.llMoreContentBg = (LinearLayout) view.findViewById(R.id.ll_more_content_bg);
        this.flRotateContentView = (FrameLayout) view.findViewById(R.id.fl_rotate_content_view);
        this.llTicketBtnContentBg = (LinearLayout) view.findViewById(R.id.ll_ticket_btn_bg);
        this.llLoadingFailBg = (LinearLayout) view.findViewById(R.id.ll_loading_fail_bg);
        this.rlNoticeBellBg = (RelativeLayout) view.findViewById(R.id.rl_notice_bell_bg);
        this.webView = (Html5WebView) view.findViewById(R.id.web_view);
        this.tvTopAnchor = (TextView) view.findViewById(R.id.tv_top_anchor);
        this.tvTopUser = (TextView) view.findViewById(R.id.tv_top_user);
        this.tvTopTips = (TextView) view.findViewById(R.id.tv_top_tips);
        this.tvMoreTitle = (TextView) view.findViewById(R.id.tv_more_title);
        this.recyclerViewAnchor = (RecyclerView) view.findViewById(R.id.recycler_view_anchor);
        this.recyclerViewUser = (RecyclerView) view.findViewById(R.id.recycler_view_user);
        this.recyclerViewRecord = (RecyclerView) view.findViewById(R.id.recycler_view_record);
        this.recordRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.record_refreshLayout);
        this.generalBoomView = (LotteryBoomView) view.findViewById(R.id.general_boom_view);
        this.luxuryBoomView = (LotteryBoomView) view.findViewById(R.id.luxury_boom_view);
        this.marqueeFactory = new MarqueeLotteryNoticeView(this.mContext);
        this.marqueeViewNotice.setMarqueeFactory(this.marqueeFactory);
        this.tvGeneralRoulette.setSelected(true);
        this.lotteryTicketBtnView1.setTicketName(getString(R.string.fq_lottery_1));
        this.lotteryTicketBtnView10.setTicketName(getString(R.string.fq_lottery_10));
        this.lotteryTicketBtnView100.setTicketName(getString(R.string.fq_lottery_100));
        this.defaultPrizeBitmap = BitmapFactory.decodeResource(getResources(), R.drawable.fq_ic_gift_default);
        int i = 0;
        this.ivNoticeDot.setVisibility(SPUtils.getInstance().getBoolean(ConstantUtils.SHOW_LOTTERY_NOTICE_DOT_TIP, true) ? 0 : 4);
        view = this.rlNoticeBellBg;
        if (!SysConfigInfoManager.getInstance().isEnableTurntableUpdateTip()) {
            i = 4;
        }
        view.setVisibility(i);
        setTextViewLeftDrawable(this.tvPrice);
        updateLuckyValue();
        updateTicketTypeViewSelected();
        initMorePopDialog();
        initAnchorAdapter();
        initUserAdapter();
        initRecordAdapter();
        initWebView();
    }

    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        dialogInterface = this.morePopDialog;
        if (dialogInterface != null && dialogInterface.isShowing() != null) {
            this.morePopDialog.dismiss();
        }
    }

    public void onResume() {
        super.onResume();
        if (this.contentType != 1) {
            this.contentType = 1;
            initContentView(this.contentType);
        }
        this.llLotteryContentBg.setVisibility(4);
        this.llLoadingFailBg.setVisibility(4);
        this.isLoadingGeneralSuccess = false;
        this.isLoadingLuxurySuccess = false;
        sendLuckValueRequest();
        sendLuckReportRequest();
        if (this.isLuxury) {
            sendLuxuryTurntableRequest(true);
        } else {
            sendGeneralRequest(true);
        }
    }

    private void sendTurntableDrawRequest(final boolean z) {
        if (!isRestrictionUser()) {
            return;
        }
        if (getTicketTypeValue() == 0) {
            showToast(R.string.fq_select_lottery_type);
        } else if (GiftDownLoadManager.getInstance().getLuckyGiftItem() == null) {
            showToast(R.string.fq_luck_gift_error_tips);
        } else {
            double mul = NumberUtils.mul((double) ((long) (this.isLuxury ? this.luxuryTicketType * 20 : this.generalTicketType)), (double) getLuckyGiftPrice());
            double d = this.myBalance;
            if (d > 0.0d) {
                if (d >= mul) {
                    if (SPUtils.getInstance().getBoolean(ConstantUtils.SHOW_CONSUME_GOLD_LOTTERY_TIP)) {
                        loadingSendTurntableDrawRequest(z);
                        return;
                    } else {
                        SureCancelDialog.newInstance(getString(R.string.fq_virtual_gold_lottery), getString(R.string.fq_virtual_gold_lottery_tips), getString(R.string.fq_think_again), getString(R.string.fq_allow), new OnClickListener() {
                            public void onClick(View view) {
                                SPUtils.getInstance().put(ConstantUtils.SHOW_CONSUME_GOLD_LOTTERY_TIP, true);
                                LotteryDialog.this.loadingSendTurntableDrawRequest(z);
                            }
                        }).show(getChildFragmentManager());
                        return;
                    }
                }
            }
            SureCancelDialog.newInstance(getString(R.string.fq_virtual_gold_short), getString(R.string.fq_text_whether_recharge), getString(R.string.fq_btn_cancel), getString(R.string.fq_go_recharge), new OnClickListener() {
                public void onClick(View view) {
                    AppUtils.onRechargeListener(LotteryDialog.this.mContext);
                    LogEventUtils.uploadRechargeClick(LotteryDialog.this.getString(R.string.fq_lottery_recharge_entrance));
                }
            }).show(getChildFragmentManager());
        }
    }

    private void loadingSendTurntableDrawRequest(final boolean z) {
        if (!this.isLuxuryClick) {
            if (!this.isGeneralClick) {
                if (z) {
                    this.isLuxuryClick = true;
                } else {
                    this.isGeneralClick = true;
                }
                setDialogCancelable(false);
                turntableDrawEventReport();
                ApiRetrofit.getInstance().getApiService().getTurntableDrawService(new RequestParams().getTurntableDrawParams(this.liveId, this.isLuxury, getTicketTypeValue(), this.isLuxury ? this.luxuryVersion : this.generalVersion)).map(new ServerResultFunction<LotteryTurntableDrawEntity>() {
                }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new Observer<LotteryTurntableDrawEntity>() {
                    public void onComplete() {
                    }

                    public void onSubscribe(Disposable disposable) {
                    }

                    public void onNext(LotteryTurntableDrawEntity lotteryTurntableDrawEntity) {
                        LotteryDialog.this.awardList = (ArrayList) lotteryTurntableDrawEntity.awardList;
                        int i = lotteryTurntableDrawEntity.code;
                        LotteryDialog lotteryDialog;
                        if (z) {
                            LotteryDialog.this.luxuryLuckPanView.startClickLottery(i);
                            lotteryDialog = LotteryDialog.this;
                            lotteryDialog.luxuryProgress = Math.max(lotteryDialog.luxuryProgress, lotteryTurntableDrawEntity.luckValue);
                            LotteryDialog.this.luxuryLuckPanView.setProgress((float) LotteryDialog.this.luxuryProgress);
                            if (LotteryDialog.this.isLuxuryBoomStatus() != null) {
                                LotteryDialog.this.executeBoom(true);
                            }
                        } else {
                            LotteryDialog.this.generalLuckPanView.startClickLottery(i);
                            lotteryDialog = LotteryDialog.this;
                            lotteryDialog.generalProgress = Math.max(lotteryDialog.generalProgress, lotteryTurntableDrawEntity.luckValue);
                            LotteryDialog.this.generalLuckPanView.setProgress((float) LotteryDialog.this.generalProgress);
                            if (LotteryDialog.this.isGeneralBoomStatus() != null) {
                                LotteryDialog.this.executeBoom(false);
                            }
                        }
                        LotteryDialog.this.updateLuckyValue();
                    }

                    public void onError(Throwable th) {
                        th.printStackTrace();
                        if (z) {
                            LotteryDialog.this.isLuxuryClick = false;
                        } else {
                            LotteryDialog.this.isGeneralClick = false;
                        }
                        LotteryDialog.this.setDialogCancelable(true);
                        if (th instanceof ApiException) {
                            ApiException apiException = (ApiException) th;
                            int code = apiException.getCode();
                            String msg = apiException.getMsg();
                            if (!TextUtils.isEmpty(msg)) {
                                LotteryDialog.this.showToast(msg);
                            }
                            if (code != 200038) {
                                return;
                            }
                            if (z != null) {
                                LotteryDialog.this.sendAgainLuxuryTurntableRequest();
                            } else {
                                LotteryDialog.this.sendAgainTurntableRequest();
                            }
                        }
                    }
                });
                return;
            }
        }
        showToast(R.string.fq_luck_draw);
    }

    public void onPause() {
        super.onPause();
        if (this.marqueeViewNotice.isFlipping()) {
            this.marqueeViewNotice.stopFlipping();
        }
    }

    protected void initListener(View view) {
        this.tvGeneralRoulette.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (LotteryDialog.this.isLuxuryClick == null) {
                    if (LotteryDialog.this.isGeneralClick == null) {
                        if (LotteryDialog.this.isLuxury == null || LotteryDialog.this.svLuckAnim.isAnimating() == null) {
                            LotteryDialog.this.svLuckAnim.setVisibility(0);
                        } else {
                            LotteryDialog.this.svLuckAnim.setVisibility(4);
                        }
                        LotteryDialog.this.initRouletteTagView(false);
                        view = LotteryDialog.this;
                        view.initBoomBgViewVisibility(view.isGeneralBoomStatus());
                        LotteryDialog.this.initBoomViewVisibility();
                        LotteryDialog.this.sendGeneralRequest(true);
                        return;
                    }
                }
                LotteryDialog.this.showToast(R.string.fq_luck_draw);
            }
        });
        this.tvLuxuryRoulette.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (LotteryDialog.this.isGeneralClick == null) {
                    if (LotteryDialog.this.isLuxuryClick == null) {
                        if (LotteryDialog.this.isLuxury != null || LotteryDialog.this.svLuckAnim.isAnimating() == null) {
                            LotteryDialog.this.svLuckAnim.setVisibility(0);
                        } else {
                            LotteryDialog.this.svLuckAnim.setVisibility(4);
                        }
                        LotteryDialog.this.initRouletteTagView(true);
                        view = LotteryDialog.this;
                        view.initBoomBgViewVisibility(view.isLuxuryBoomStatus());
                        LotteryDialog.this.initBoomViewVisibility();
                        LotteryDialog.this.sendLuxuryTurntableRequest(true);
                        return;
                    }
                }
                LotteryDialog.this.showToast(R.string.fq_luck_draw);
            }
        });
        this.lotteryTicketBtnView1.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                LotteryDialog.this.updateTicketTypeValue(1);
            }
        });
        this.lotteryTicketBtnView10.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                LotteryDialog.this.updateTicketTypeValue(10);
            }
        });
        this.lotteryTicketBtnView100.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                LotteryDialog.this.updateTicketTypeValue(100);
            }
        });
        view.findViewById(R.id.tv_lucky_top).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (LotteryDialog.this.llLoadingFailBg.getVisibility() != null) {
                    LotteryDialog.this.flDialogBg.setBackgroundResource(R.drawable.fq_shape_lottery_dialog_bg);
                    LotteryDialog.this.ivFullStars.setVisibility(4);
                    LotteryDialog.this.tvTopAnchor.setSelected(true);
                    LotteryDialog.this.tvTopUser.setSelected(false);
                    LotteryDialog.this.initContentView(2);
                    LotteryDialog.this.sendAnchorTopRequest();
                }
            }
        });
        this.ivBack.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                int i = 4;
                if (LotteryDialog.this.isLuxury == null) {
                    LotteryDialog.this.flDialogBg.setBackgroundResource(LotteryDialog.this.isGeneralBoomStatus() ? R.drawable.fq_shape_lottery_dialog_full_bg : R.drawable.fq_shape_lottery_dialog_bg);
                    view = LotteryDialog.this.ivFullStars;
                    if (LotteryDialog.this.isGeneralBoomStatus()) {
                        i = 0;
                    }
                    view.setVisibility(i);
                } else {
                    LotteryDialog.this.flDialogBg.setBackgroundResource(LotteryDialog.this.isLuxuryBoomStatus() ? R.drawable.fq_shape_lottery_dialog_full_bg : R.drawable.fq_shape_lottery_dialog_bg);
                    view = LotteryDialog.this.ivFullStars;
                    if (LotteryDialog.this.isLuxuryBoomStatus()) {
                        i = 0;
                    }
                    view.setVisibility(i);
                }
                LotteryDialog.this.tvTopAnchor.setSelected(true);
                LotteryDialog.this.tvTopUser.setSelected(false);
                LotteryDialog.this.initContentView(1);
            }
        });
        this.tvTopAnchor.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                LotteryDialog.this.initTopContentView(true);
                LotteryDialog.this.sendAnchorTopRequest();
            }
        });
        this.tvTopUser.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                LotteryDialog.this.initTopContentView(false);
                LotteryDialog.this.sendUserTopRequest();
            }
        });
        this.tvMore.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (!(LotteryDialog.this.llLoadingFailBg.getVisibility() == null || LotteryDialog.this.morePopDialog == null)) {
                    LotteryDialog.this.morePopDialog.showPopupWindow(LotteryDialog.this.tvMore);
                }
            }
        });
        view.findViewById(R.id.tv_my_backpack).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (LotteryDialog.this.onLotteryDialogCallback != null) {
                    LotteryDialog.this.dismiss();
                    LotteryDialog.this.onLotteryDialogCallback.onJumpBackpackDialogListener();
                }
            }
        });
        this.generalLuckPanView.setRotateListener(new RotateListener() {
            public void rotateEnd(int i, String str) {
                LotteryDialog.this.isGeneralClick = null;
                LotteryDialog.this.setDialogCancelable(true);
                if (LotteryDialog.this.isAdded() != 0) {
                    if (LotteryDialog.this.awardList != 0) {
                        if (LotteryDialog.this.awardList.isEmpty() == 0) {
                            LotteryResultTipsDialog.newInstance(LotteryDialog.this.awardList, new OnClickListener() {
                                public void onClick(View view) {
                                    LotteryDialog.this.sendTurntableDrawRequest(false);
                                }
                            }).show(LotteryDialog.this.getChildFragmentManager());
                            return;
                        }
                    }
                    LotteryDialog.this.showToast(R.string.fq_lottery_no_winning_tips);
                }
            }

            public void rotateBefore() {
                LotteryDialog.this.sendTurntableDrawRequest(false);
            }
        });
        this.luxuryLuckPanView.setRotateListener(new RotateListener() {
            public void rotateEnd(int i, String str) {
                LotteryDialog.this.isLuxuryClick = null;
                LotteryDialog.this.setDialogCancelable(true);
                if (LotteryDialog.this.isAdded() != 0) {
                    if (LotteryDialog.this.awardList != 0) {
                        if (LotteryDialog.this.awardList.isEmpty() == 0) {
                            LotteryResultTipsDialog.newInstance(LotteryDialog.this.awardList, new OnClickListener() {
                                public void onClick(View view) {
                                    LotteryDialog.this.sendTurntableDrawRequest(true);
                                }
                            }).show(LotteryDialog.this.getChildFragmentManager());
                            return;
                        }
                    }
                    LotteryDialog.this.showToast(R.string.fq_lottery_no_winning_tips);
                }
            }

            public void rotateBefore() {
                LotteryDialog.this.sendTurntableDrawRequest(true);
            }
        });
        this.generalBoomView.setOnLotteryBoomCallback(new OnLotteryBoomCallback() {
            public void onBoomCountDownEnd() {
                LotteryDialog.this.isGeneralBooming = false;
                LotteryDialog.this.generalProgress = 0;
                if (!LotteryDialog.this.isLuxury) {
                    LotteryDialog lotteryDialog = LotteryDialog.this;
                    lotteryDialog.initBoomBgViewVisibility(lotteryDialog.isGeneralBoomStatus());
                }
                LotteryDialog.this.generalLuckPanView.onReset();
                LotteryDialog.this.sendAgainTurntableRequest();
            }
        });
        this.luxuryBoomView.setOnLotteryBoomCallback(new OnLotteryBoomCallback() {
            public void onBoomCountDownEnd() {
                LotteryDialog.this.isLuxuryBooming = false;
                LotteryDialog.this.luxuryProgress = 0;
                if (LotteryDialog.this.isLuxury) {
                    LotteryDialog lotteryDialog = LotteryDialog.this;
                    lotteryDialog.initBoomBgViewVisibility(lotteryDialog.isLuxuryBoomStatus());
                }
                LotteryDialog.this.luxuryLuckPanView.onReset();
                LotteryDialog.this.sendAgainLuxuryTurntableRequest();
            }
        });
        this.simpleSVGACallBack = new SimpleSVGACallBack() {
            public void onFinished() {
                super.onFinished();
                LotteryDialog.this.initBoomViewVisibility();
            }
        };
        this.svLuckAnim.setCallback(this.simpleSVGACallBack);
        view.findViewById(R.id.tv_reload).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                LotteryDialog.this.llLoadingFailBg.setVisibility(4);
                if (LotteryDialog.this.isLuxury != null) {
                    LotteryDialog.this.sendLuxuryTurntableRequest(true);
                } else {
                    LotteryDialog.this.sendGeneralRequest(true);
                }
            }
        });
        this.recordRefreshLayout.setOnLoadMoreListener(new -$$Lambda$LotteryDialog$ZW7blLvmoUvz3hrExnmkh8uYDVs());
        this.tvLuckyValue.setOnClickListener(new -$$Lambda$LotteryDialog$2W8RDL-HBm6ugM3je92XFdZxuDk());
        this.tvPrice.setOnClickListener(new -$$Lambda$LotteryDialog$v7pQivtcJWZA87LGeWQ6kZP6eH0());
        view.findViewById(R.id.iv_notice_bell).setOnClickListener(new -$$Lambda$LotteryDialog$ZZYAzOSIMNkXsPfmu0f6WU1WX_Y());
    }

    public /* synthetic */ void lambda$initListener$0$LotteryDialog(RefreshLayout refreshLayout) {
        this.pageNum++;
        sendRecordRequest(this.recordDateStr, false);
    }

    public /* synthetic */ void lambda$initListener$1$LotteryDialog(View view) {
        LotteryLuckyValueTipsDialog.newInstance().show(getChildFragmentManager());
    }

    public /* synthetic */ void lambda$initListener$3$LotteryDialog(View view) {
        if (isRestrictionUser() != null) {
            SureCancelDialog.newInstance(getString(R.string.fq_text_whether_recharge), new -$$Lambda$LotteryDialog$9LECtID6vLaBJ1kjnTQ6AYTmsjI()).show(getChildFragmentManager());
        }
    }

    public /* synthetic */ void lambda$null$2$LotteryDialog(View view) {
        AppUtils.onRechargeListener(this.mContext);
        LogEventUtils.uploadRechargeClick(getString(R.string.fq_lottery_recharge_entrance));
    }

    public /* synthetic */ void lambda$initListener$4$LotteryDialog(View view) {
        view = SPUtils.getInstance();
        String str = ConstantUtils.SHOW_LOTTERY_NOTICE_DOT_TIP;
        if (view.getBoolean(str, true) != null) {
            this.ivNoticeDot.setVisibility(4);
            SPUtils.getInstance().put(str, false);
        }
        LotteryNoticeCenterDialog.newInstance().show(getChildFragmentManager());
    }

    public void loadBoomAnim() {
        SvgaUtils.playHotLoadRes(ResHotLoadManager.getInstance().getResHotLoadPath(ResHotLoadManager.BOOM_ANIM_RES), this.svLuckAnim, this.svgaParser, this.simpleSVGACallBack);
    }

    public double getHeightScale() {
        return (this.mHeightPixels == 1280 && this.mWidthPixels == 720) ? 0.82d : 0.75d;
    }

    public OnLotteryDialogCallback getOnLotteryDialogCallback() {
        return this.onLotteryDialogCallback;
    }

    public void setOnLotteryDialogCallback(OnLotteryDialogCallback onLotteryDialogCallback) {
        this.onLotteryDialogCallback = onLotteryDialogCallback;
    }

    public void onRelease() {
        this.generalBoomView.onRelease();
        this.luxuryBoomView.onRelease();
        this.generalLuckPanView.onRelease();
        this.luxuryLuckPanView.onRelease();
        this.marqueeViewNotice.stopFlipping();
        SPUtils.getInstance().put(ConstantUtils.LOAD_GENERAL_BOOM_ANIM, false);
        SPUtils.getInstance().put(ConstantUtils.LOAD_LUXURY_BOOM_ANIM, false);
    }

    private void initMorePopDialog() {
        this.morePopDialog = new MorePopDialog((Fragment) this);
        this.morePopDialog.setBackground(0).setPopupGravity(BasePopupWindow$GravityMode.ALIGN_TO_ANCHOR_SIDE, 5);
        this.morePopDialog.findViewById(R.id.tv_plate_play).setOnClickListener(new -$$Lambda$LotteryDialog$MZtxeiAHE_-SJ8im8gUSOVOMa7E());
        this.morePopDialog.findViewById(R.id.tv_lottery_record).setOnClickListener(new -$$Lambda$LotteryDialog$vaEhBybhvJaX3N3XiI3o-dBmIRw());
    }

    public /* synthetic */ void lambda$initMorePopDialog$5$LotteryDialog(View view) {
        SLLiveSDK.getSingleton().statisticsReport("ZP_more_desc");
        this.flDialogBg.setBackgroundResource(R.drawable.fq_shape_lottery_dialog_bg);
        this.ivFullStars.setVisibility(4);
        this.morePopDialog.dismiss();
        this.tvMoreTitle.setText(R.string.fq_lottery_plate_play_desc);
        initContentView(3);
        view = new StringBuilder();
        view.append(AppUtils.getApiURl());
        view.append("static/turntableIntroduce.htm");
        this.webView.loadUrl(view.toString());
    }

    public /* synthetic */ void lambda$initMorePopDialog$6$LotteryDialog(View view) {
        if (isRestrictionUser() != null) {
            SLLiveSDK.getSingleton().statisticsReport("ZP_more_record");
            this.flDialogBg.setBackgroundResource(R.drawable.fq_shape_lottery_dialog_bg);
            this.ivFullStars.setVisibility(4);
            this.morePopDialog.dismiss();
            this.tvMoreTitle.setText(R.string.fq_lottery_record);
            initContentView(4);
            if (TextUtils.isEmpty(this.recordDateStr) != null) {
                this.recordDateStr = DateUtils.getCurrentDateTime("yyyy-MM-dd");
            }
            sendRecordRequest(this.recordDateStr, true);
        }
    }

    private void initAnchorAdapter() {
        this.emptyViewAnchor = new LotteryTopEmptyView(this.mContext, 43);
        this.anchorTopHeadView = new LotteryAnchorTopHeadView(this.mContext);
        this.anchorAdapter = new LotteryTopAnchorAdapter(R.layout.fq_item_list_lottery_top_anchor);
        this.recyclerViewAnchor.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.recyclerViewAnchor.setAdapter(this.anchorAdapter);
        this.anchorAdapter.bindToRecyclerView(this.recyclerViewAnchor);
        this.anchorAdapter.addHeaderView(this.anchorTopHeadView);
        this.anchorAdapter.setEmptyView(this.emptyViewAnchor);
        this.emptyViewAnchor.setOnEventListener(new OnClickListener() {
            public void onClick(View view) {
                LotteryDialog.this.tvTopAnchor.setSelected(true);
                LotteryDialog.this.tvTopUser.setSelected(false);
                LotteryDialog.this.initContentView(1);
            }
        });
        this.anchorTopHeadView.setOnAvatarClickListener(new -$$Lambda$LotteryDialog$HU-p5kghJqtAsk0k523FW6UJjmI());
        this.anchorAdapter.setOnItemClickListener(new -$$Lambda$LotteryDialog$83m0LxsyAIcwEn-KF1lTf5Qu7h8());
    }

    public /* synthetic */ void lambda$initAnchorAdapter$7$LotteryDialog(AnchorEntity anchorEntity) {
        if (!(anchorEntity == null || TextUtils.isEmpty(anchorEntity.nickname) || this.onLotteryDialogCallback == null)) {
            dismiss();
            this.onLotteryDialogCallback.onClickAnchorAvatarListener(anchorEntity);
        }
    }

    public /* synthetic */ void lambda$initAnchorAdapter$8$LotteryDialog(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i);
        if (!(anchorEntity == null || TextUtils.isEmpty(anchorEntity.nickname) != null || this.onLotteryDialogCallback == null)) {
            dismiss();
            this.onLotteryDialogCallback.onClickAnchorAvatarListener(anchorEntity);
        }
    }

    private void initUserAdapter() {
        this.emptyViewUser = new LotteryTopEmptyView(this.mContext, 44);
        this.userAdapter = new LotteryTopUserAdapter(R.layout.fq_item_list_lottery_top_user);
        this.recyclerViewUser.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.recyclerViewUser.setAdapter(this.userAdapter);
        this.userAdapter.bindToRecyclerView(this.recyclerViewUser);
        this.userAdapter.setEmptyView(this.emptyViewUser);
        this.emptyViewUser.setOnEventListener(new OnClickListener() {
            public void onClick(View view) {
                LotteryDialog.this.tvTopAnchor.setSelected(true);
                LotteryDialog.this.tvTopUser.setSelected(false);
                LotteryDialog.this.initContentView(1);
            }
        });
        this.userAdapter.setOnItemChildClickListener(new -$$Lambda$LotteryDialog$fTzbHqxsdBNY4Dr-JXjo99pPYig());
    }

    public /* synthetic */ void lambda$initUserAdapter$9$LotteryDialog(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i);
        if (anchorEntity != null) {
            if (view.getId() == R.id.iv_avatar || view.getId() == R.id.tv_anchor_name) {
                view = this.onLotteryDialogCallback;
                if (view != null) {
                    view.onClickUserAvatarListener(AppUtils.formatUserEntity(anchorEntity));
                }
            }
        }
    }

    private void initRecordAdapter() {
        this.recordHeadView = new LotteryRecordHeadView(this.mContext);
        this.recordAdapter = new LotteryRecordAdapter(R.layout.fq_item_list_lottery_record);
        this.recyclerViewRecord.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.recyclerViewRecord.addItemDecoration(new RVDividerLotteryRecord(this.mContext));
        this.recyclerViewRecord.setAdapter(this.recordAdapter);
        this.recordAdapter.bindToRecyclerView(this.recyclerViewRecord);
        this.recordAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 45));
        this.recordAdapter.addHeaderView(this.recordHeadView);
        this.recordAdapter.setHeaderAndEmpty(true);
        this.recordHeadView.setOnDateSelectedListener(new -$$Lambda$LotteryDialog$gTAsjJYwVEa8wskDHMm3v4cuyIc());
    }

    public /* synthetic */ void lambda$initRecordAdapter$10$LotteryDialog(Date date) {
        this.pageNum = 1;
        this.recordDateStr = DateUtils.dateToString(date, "yyyy-MM-dd");
        sendRecordRequest(this.recordDateStr, true);
    }

    private void initWebView() {
        this.webView.setWebViewClient(new Html5WebViewClient());
        this.webView.setBackgroundColor(0);
        this.webView.getBackground().setAlpha(0);
        this.webView.setHorizontalScrollBarEnabled(false);
        this.webView.setVerticalScrollBarEnabled(false);
    }

    private void initRouletteTagView(boolean z) {
        this.isLuxury = z;
        this.tvGeneralRoulette.setSelected(z ^ 1);
        this.tvLuxuryRoulette.setSelected(z);
        int i = 0;
        this.generalLuckPanView.setVisibility(!z ? 0 : 4);
        FrameLayout frameLayout = this.luxuryLuckPanView;
        if (!z) {
            i = 4;
        }
        frameLayout.setVisibility(i);
        updateLuckyValue();
        updateTicketTypeViewSelected();
    }

    private void initBoomBgViewVisibility(boolean z) {
        this.flDialogBg.setBackgroundResource(z ? R.drawable.fq_shape_lottery_dialog_full_bg : R.drawable.fq_shape_lottery_dialog_bg);
        this.ivFullStars.setVisibility(z ? 0 : 4);
        this.lotteryTicketBtnView1.initTicketBtnBg(z);
        this.lotteryTicketBtnView10.initTicketBtnBg(z);
        this.lotteryTicketBtnView100.initTicketBtnBg(z);
    }

    private void initBoomViewVisibility() {
        LotteryBoomView lotteryBoomView = this.generalBoomView;
        int i = 0;
        int i2 = (this.isLuxury || !isGeneralBoomStatus()) ? 4 : 0;
        lotteryBoomView.setVisibility(i2);
        lotteryBoomView = this.luxuryBoomView;
        if (!this.isLuxury || !isLuxuryBoomStatus()) {
            i = 4;
        }
        lotteryBoomView.setVisibility(i);
    }

    private boolean isGeneralBoomStatus() {
        return this.generalProgress >= 400;
    }

    private boolean isLuxuryBoomStatus() {
        return this.luxuryProgress >= 400;
    }

    private void updateLuckyValue() {
        int i = this.isLuxury ? this.luxuryProgress : this.generalProgress;
        if (i > 400) {
            i = 400;
        }
        this.tvLuckyValue.setText(getString(R.string.fq_lottery_lucky_value, new Object[]{String.valueOf(i), String.valueOf(400)}));
    }

    private void initMarqueeViewNotice() {
        this.marqueeFactory.setData(this.marqueeList);
        this.marqueeViewNotice.startFlipping();
    }

    private void sendAgainTurntableRequest() {
        this.isLoadingGeneralSuccess = false;
        this.isGeneralLoading = false;
        sendGeneralRequest(false);
    }

    private void sendAgainLuxuryTurntableRequest() {
        this.isLoadingLuxurySuccess = false;
        this.isLuxuryLoading = false;
        sendLuxuryTurntableRequest(false);
    }

    @SuppressLint({"CheckResult"})
    private void sendGeneralRequest(boolean z) {
        if (this.isLoadingGeneralSuccess) {
            showRotateContentView();
            return;
        }
        if (z) {
            Observable.just(Boolean.valueOf(true)).map(new -$$Lambda$LotteryDialog$PhAiKjd01p67YoQ5yq0hPPE0Pf4()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<LotteryTurntableInfoEntity>() {
                public void onComplete() {
                }

                public void onSubscribe(Disposable disposable) {
                    if (LotteryDialog.this.isGeneralLoading != null) {
                        LotteryDialog.this.showRotateLoadingView();
                    }
                }

                public void onNext(LotteryTurntableInfoEntity lotteryTurntableInfoEntity) {
                    if (lotteryTurntableInfoEntity != null) {
                        Map map = lotteryTurntableInfoEntity.turntableAward;
                        if (map != null && map.size() > 0) {
                            LotteryDialog.this.isGeneralLoading = false;
                            LotteryDialog.this.localGeneralVersion = lotteryTurntableInfoEntity.version;
                            LotteryDialog.this.dealGeneralTurntableLocalInfo(lotteryTurntableInfoEntity);
                            LotteryDialog.this.isLoadingGeneralSuccess = true;
                            LotteryDialog.this.showRotateContentView();
                        }
                    }
                    LotteryDialog.this.getGeneralInfo();
                }

                public void onError(Throwable th) {
                    LotteryDialog.this.getGeneralInfo();
                }
            });
        } else {
            getGeneralInfo();
        }
    }

    public /* synthetic */ LotteryTurntableInfoEntity lambda$sendGeneralRequest$11$LotteryDialog(Boolean bool) throws Exception {
        return getLocalCacheTurntableInfo(null, ConstantUtils.GENERAL_TURNTABLE_KEY);
    }

    private void getGeneralInfo() {
        ApiRetrofit.getInstance().getApiService().getTurntableAwardInfoService(new RequestParams().getTurntableAwardInfoParams(this.liveId, false)).map(new ServerResultFunction<LotteryTurntableInfoEntity>() {
        }).flatMap(new -$$Lambda$LotteryDialog$MscYebI5FCtef03nnL085ouxuC4()).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new Observer<LotteryTurntableInfoEntity>() {
            public void onSubscribe(Disposable disposable) {
                if (LotteryDialog.this.isGeneralLoading != null) {
                    LotteryDialog.this.showRotateLoadingView();
                }
            }

            public void onNext(LotteryTurntableInfoEntity lotteryTurntableInfoEntity) {
                if (lotteryTurntableInfoEntity == null) {
                    LotteryDialog.this.isLoadingGeneralSuccess = false;
                    if (LotteryDialog.this.isGeneralLoading != null) {
                        LotteryDialog.this.showRotateFailView();
                    }
                    return;
                }
                LotteryDialog.this.dealGeneralTurntableLocalInfo(lotteryTurntableInfoEntity);
            }

            public void onError(Throwable th) {
                th.printStackTrace();
                LotteryDialog.this.isLoadingGeneralSuccess = false;
                if (LotteryDialog.this.isGeneralLoading != null) {
                    LotteryDialog.this.showRotateFailView();
                }
            }

            public void onComplete() {
                LotteryDialog.this.isLoadingGeneralSuccess = true;
                LotteryDialog.this.showRotateContentView();
            }
        });
    }

    public /* synthetic */ ObservableSource lambda$getGeneralInfo$12$LotteryDialog(LotteryTurntableInfoEntity lotteryTurntableInfoEntity) throws Exception {
        return Observable.just(putLocalCacheTurntableInfo(false, ConstantUtils.GENERAL_TURNTABLE_KEY, lotteryTurntableInfoEntity));
    }

    private void dealGeneralTurntableLocalInfo(LotteryTurntableInfoEntity lotteryTurntableInfoEntity) {
        this.generalVersion = lotteryTurntableInfoEntity.version;
        TurntableMode turntableMode = lotteryTurntableInfoEntity.turntableInfoData;
        LotteryBoomDetailEntity lotteryBoomDetailEntity = lotteryTurntableInfoEntity.boomDetail;
        int i = lotteryTurntableInfoEntity.luckValue;
        this.generalProgress = i;
        if (i == 0) {
            this.generalProgress = i;
        } else {
            this.generalProgress = Math.max(this.generalProgress, i);
        }
        this.generalLuckPanView.setConfig(new Builder().setmColors(turntableMode.bgColors).setmNum(turntableMode.prizeNum).setmName(turntableMode.prizeNames).setmIcons(turntableMode.bitmaps).setmTypeNum(turntableMode.bgColors.length).setCodeList(turntableMode.codes).setBoomStatus(lotteryBoomDetailEntity == null ? -1 : lotteryBoomDetailEntity.boomStatus).setBoomMultiple(lotteryBoomDetailEntity == null ? 0 : lotteryBoomDetailEntity.boomMultiple).build());
        this.generalLuckPanView.setProgress((float) this.generalProgress);
        this.generalBoomView.initData(lotteryTurntableInfoEntity.boomDetail);
        updateLuckyValue();
        if (lotteryTurntableInfoEntity.isBoomStatus() != null) {
            this.isGeneralBooming = true;
            this.generalProgress = 400;
            this.generalLuckPanView.setProgress((float) this.generalProgress);
            this.generalLuckPanView.startBoom();
            this.generalBoomView.setVisibility(4);
            this.generalBoomView.showBoomCountDown();
            if (!this.isLuxury) {
                initBoomBgViewVisibility(isGeneralBoomStatus());
                SPUtils instance = SPUtils.getInstance();
                String str = ConstantUtils.LOAD_GENERAL_BOOM_ANIM;
                if (!instance.getBoolean(str)) {
                    if (lotteryBoomDetailEntity.boomRemainTime >= 5) {
                        SPUtils.getInstance().put(str, true);
                        loadBoomAnim();
                        return;
                    }
                }
                initBoomViewVisibility();
            }
        }
    }

    @SuppressLint({"CheckResult"})
    private void sendLuxuryTurntableRequest(boolean z) {
        if (this.isLoadingLuxurySuccess) {
            showRotateContentView();
            return;
        }
        if (z) {
            Observable.just(Boolean.valueOf(true)).map(new -$$Lambda$LotteryDialog$ypaJHx7Y2KhrhIYs0KBz4qz-3rM()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<LotteryTurntableInfoEntity>() {
                public void onComplete() {
                }

                public void onSubscribe(Disposable disposable) {
                    if (LotteryDialog.this.isLuxuryLoading != null) {
                        LotteryDialog.this.showRotateLoadingView();
                    }
                }

                public void onNext(LotteryTurntableInfoEntity lotteryTurntableInfoEntity) {
                    if (lotteryTurntableInfoEntity != null) {
                        Map map = lotteryTurntableInfoEntity.turntableAward;
                        if (map != null && map.size() > 0) {
                            LotteryDialog.this.isLuxuryLoading = false;
                            LotteryDialog.this.localLuxuryVersion = lotteryTurntableInfoEntity.version;
                            LotteryDialog.this.dealLuxuryTurntableInfo(lotteryTurntableInfoEntity);
                            LotteryDialog.this.isLoadingLuxurySuccess = true;
                            LotteryDialog.this.showRotateContentView();
                        }
                    }
                    LotteryDialog.this.getLuxuryInfo();
                }

                public void onError(Throwable th) {
                    LotteryDialog.this.getLuxuryInfo();
                }
            });
        } else {
            getLuxuryInfo();
        }
    }

    public /* synthetic */ LotteryTurntableInfoEntity lambda$sendLuxuryTurntableRequest$13$LotteryDialog(Boolean bool) throws Exception {
        return getLocalCacheTurntableInfo(true, ConstantUtils.LUXURY_TURNTABLE_KEY);
    }

    private void getLuxuryInfo() {
        ApiRetrofit.getInstance().getApiService().getTurntableAwardInfoService(new RequestParams().getTurntableAwardInfoParams(this.liveId, true)).map(new ServerResultFunction<LotteryTurntableInfoEntity>() {
        }).flatMap(new -$$Lambda$LotteryDialog$Poyw4BSphg7GrwetxJRwJW_tcF0()).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<LotteryTurntableInfoEntity>() {
            public void onSubscribe(Disposable disposable) {
                if (LotteryDialog.this.isLuxuryLoading != null) {
                    LotteryDialog.this.showRotateLoadingView();
                }
            }

            public void onNext(LotteryTurntableInfoEntity lotteryTurntableInfoEntity) {
                if (lotteryTurntableInfoEntity == null) {
                    LotteryDialog.this.isLoadingLuxurySuccess = false;
                    if (LotteryDialog.this.isLuxuryLoading != null) {
                        LotteryDialog.this.showRotateFailView();
                    }
                    return;
                }
                LotteryDialog.this.dealLuxuryTurntableInfo(lotteryTurntableInfoEntity);
            }

            public void onError(Throwable th) {
                th.printStackTrace();
                LotteryDialog.this.isLoadingLuxurySuccess = false;
                if (LotteryDialog.this.isLuxuryLoading != null) {
                    LotteryDialog.this.showRotateFailView();
                }
            }

            public void onComplete() {
                LotteryDialog.this.isLoadingLuxurySuccess = true;
                LotteryDialog.this.showRotateContentView();
            }
        });
    }

    public /* synthetic */ ObservableSource lambda$getLuxuryInfo$14$LotteryDialog(LotteryTurntableInfoEntity lotteryTurntableInfoEntity) throws Exception {
        return Observable.just(putLocalCacheTurntableInfo(true, ConstantUtils.LUXURY_TURNTABLE_KEY, lotteryTurntableInfoEntity));
    }

    private void dealLuxuryTurntableInfo(LotteryTurntableInfoEntity lotteryTurntableInfoEntity) {
        TurntableMode turntableMode = lotteryTurntableInfoEntity.turntableInfoData;
        LotteryBoomDetailEntity lotteryBoomDetailEntity = lotteryTurntableInfoEntity.boomDetail;
        int i = lotteryTurntableInfoEntity.luckValue;
        if (i == 0) {
            this.luxuryProgress = i;
        } else {
            this.luxuryProgress = Math.max(this.luxuryProgress, i);
        }
        this.luxuryVersion = lotteryTurntableInfoEntity.version;
        this.luxuryLuckPanView.setConfig(new Builder().setmColors(turntableMode.bgColors).setmNum(turntableMode.prizeNum).setmName(turntableMode.prizeNames).setmIcons(turntableMode.bitmaps).setmTypeNum(turntableMode.bgColors.length).setCodeList(turntableMode.codes).setBoomStatus(lotteryBoomDetailEntity == null ? -1 : lotteryBoomDetailEntity.boomStatus).setBoomMultiple(lotteryBoomDetailEntity == null ? 0 : lotteryBoomDetailEntity.boomMultiple).build());
        this.luxuryLuckPanView.setProgress((float) this.luxuryProgress);
        this.luxuryBoomView.initData(lotteryTurntableInfoEntity.boomDetail);
        updateLuckyValue();
        if (lotteryTurntableInfoEntity.isBoomStatus() != null) {
            this.luxuryProgress = 400;
            this.luxuryLuckPanView.setProgress((float) this.luxuryProgress);
            this.luxuryLuckPanView.startBoom();
            this.luxuryBoomView.setVisibility(4);
            this.luxuryBoomView.showBoomCountDown();
            if (this.isLuxury != null) {
                initBoomBgViewVisibility(isLuxuryBoomStatus());
                lotteryTurntableInfoEntity = SPUtils.getInstance();
                String str = ConstantUtils.LOAD_LUXURY_BOOM_ANIM;
                if (lotteryTurntableInfoEntity.getBoolean(str) == null) {
                    if (lotteryBoomDetailEntity.boomRemainTime >= 5) {
                        SPUtils.getInstance().put(str, true);
                        loadBoomAnim();
                        return;
                    }
                }
                initBoomViewVisibility();
            }
        }
    }

    public void executeBoom(boolean z) {
        if (z) {
            if (!this.isLuxuryBooming) {
                this.isLuxuryBooming = true;
                SPUtils.getInstance().put(ConstantUtils.LOAD_LUXURY_BOOM_ANIM, false);
                sendAgainLuxuryTurntableRequest();
            }
        } else if (!this.isGeneralBooming) {
            this.isGeneralBooming = true;
            SPUtils.getInstance().put(ConstantUtils.LOAD_GENERAL_BOOM_ANIM, false);
            sendAgainTurntableRequest();
        }
    }

    private void sendAnchorTopRequest() {
        ApiRetrofit.getInstance().getApiService().getTurntableAnchorRankService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<List<AnchorEntity>>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new Observer<List<AnchorEntity>>() {
            public void onSubscribe(Disposable disposable) {
                LotteryDialog.this.tvLoadingText.setVisibility(0);
                LotteryDialog.this.llTopAnchorBg.setVisibility(4);
                LotteryDialog.this.recyclerViewUser.setVisibility(4);
            }

            public void onNext(List<AnchorEntity> list) {
                if (list != null) {
                    LotteryDialog.this.anchorTopHeadView.initData(list);
                    if (list.isEmpty() || list.size() > 3) {
                        if (list.size() > 3) {
                            LotteryDialog.this.anchorAdapter.setNewData(list.subList(3, list.size()));
                        }
                        return;
                    }
                    LotteryDialog.this.anchorAdapter.setNewData(LotteryDialog.this.getEmptyAnchorList());
                }
            }

            public void onError(Throwable th) {
                LotteryDialog.this.tvLoadingText.setVisibility(4);
                th = LotteryDialog.this;
                th.loadTopContentView(th.tvTopAnchor.isSelected());
            }

            public void onComplete() {
                LotteryDialog.this.tvLoadingText.setVisibility(4);
                LotteryDialog lotteryDialog = LotteryDialog.this;
                lotteryDialog.loadTopContentView(lotteryDialog.tvTopAnchor.isSelected());
            }
        });
    }

    private void sendUserTopRequest() {
        ApiRetrofit.getInstance().getApiService().getTurntableUserRankService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<List<LotteryUserRankEntity>>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new Observer<List<LotteryUserRankEntity>>() {
            public void onSubscribe(Disposable disposable) {
                LotteryDialog.this.tvLoadingText.setVisibility(0);
                LotteryDialog.this.llTopAnchorBg.setVisibility(4);
                LotteryDialog.this.recyclerViewUser.setVisibility(4);
            }

            public void onNext(List<LotteryUserRankEntity> list) {
                if (list != null) {
                    LotteryDialog.this.userAdapter.setNewData(list);
                }
            }

            public void onError(Throwable th) {
                LotteryDialog.this.tvLoadingText.setVisibility(4);
                th = LotteryDialog.this;
                th.loadTopContentView(th.tvTopAnchor.isSelected());
            }

            public void onComplete() {
                LotteryDialog.this.tvLoadingText.setVisibility(4);
                LotteryDialog lotteryDialog = LotteryDialog.this;
                lotteryDialog.loadTopContentView(lotteryDialog.tvTopAnchor.isSelected());
            }
        });
    }

    private void sendRecordRequest(String str, final boolean z) {
        ApiRetrofit.getInstance().getApiService().getLotteryDrawRecordService(new RequestParams().getTurntableDrawRecordParams(this.pageNum, str)).map(new ServerResultFunction<HttpResultPageModel<LotteryRecordEntity>>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new Observer<HttpResultPageModel<LotteryRecordEntity>>() {
            public void onSubscribe(Disposable disposable) {
                if (z != null) {
                    LotteryDialog.this.tvLoadingText.setVisibility(0);
                    LotteryDialog.this.recordRefreshLayout.setVisibility(4);
                    LotteryDialog.this.webView.setVisibility(4);
                }
            }

            public void onNext(HttpResultPageModel<LotteryRecordEntity> httpResultPageModel) {
                if (httpResultPageModel != null) {
                    if (z) {
                        LotteryDialog.this.recordAdapter.replaceData(httpResultPageModel.dataList);
                    } else {
                        LotteryDialog.this.recordAdapter.addData(httpResultPageModel.dataList);
                    }
                    AppUtils.updateRefreshLayoutFinishStatus(LotteryDialog.this.recordRefreshLayout, httpResultPageModel.isMorePage(), z);
                }
            }

            public void onError(Throwable th) {
                if (z == null) {
                    LotteryDialog.this.recordRefreshLayout.finishLoadMore();
                    return;
                }
                LotteryDialog.this.tvLoadingText.setVisibility(4);
                LotteryDialog.this.recordRefreshLayout.setVisibility(0);
                LotteryDialog.this.webView.setVisibility(4);
            }

            public void onComplete() {
                if (z) {
                    LotteryDialog.this.tvLoadingText.setVisibility(4);
                    LotteryDialog.this.recordRefreshLayout.setVisibility(0);
                    LotteryDialog.this.webView.setVisibility(4);
                }
            }
        });
    }

    private void sendLuckValueRequest() {
        ApiRetrofit.getInstance().getApiService().getLuckValueService(new RequestParams().getTurntableLuckValueList(this.liveId)).map(new ServerResultFunction<LuckValueEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).delay(10, TimeUnit.SECONDS).repeatWhen(new Function<Observable<Object>, ObservableSource<?>>() {
            public ObservableSource<?> apply(Observable<Object> observable) throws Exception {
                return observable.flatMap(new Function<Object, ObservableSource<?>>() {
                    public ObservableSource<?> apply(Object obj) throws Exception {
                        return Observable.just(Integer.valueOf(1)).delay(10, TimeUnit.SECONDS);
                    }
                });
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindUntilEvent(FragmentEvent.PAUSE)).subscribe(new SimpleRxObserver<LuckValueEntity>() {
            public void accept(LuckValueEntity luckValueEntity) {
                if (luckValueEntity != null) {
                    LotteryDialog lotteryDialog;
                    int i = luckValueEntity.normalLuckValue;
                    if (i == 0) {
                        LotteryDialog.this.generalProgress = i;
                    } else {
                        lotteryDialog = LotteryDialog.this;
                        lotteryDialog.generalProgress = Math.max(lotteryDialog.generalProgress, luckValueEntity.normalLuckValue);
                    }
                    i = luckValueEntity.richLuckValue;
                    if (i == 0) {
                        LotteryDialog.this.luxuryProgress = i;
                    } else {
                        lotteryDialog = LotteryDialog.this;
                        lotteryDialog.luxuryProgress = Math.max(lotteryDialog.luxuryProgress, luckValueEntity.richLuckValue);
                    }
                    LotteryDialog.this.luxuryLuckPanView.setProgress((float) LotteryDialog.this.luxuryProgress);
                    LotteryDialog.this.generalLuckPanView.setProgress((float) LotteryDialog.this.generalProgress);
                    LotteryDialog.this.updateLuckyValue();
                }
            }

            public void onError(Throwable th) {
                super.onError(th);
            }
        });
    }

    private void sendLuckReportRequest() {
        ApiRetrofit.getInstance().getApiService().getTurntableLuckReportService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<HttpResultPageModel<LotteryLuckReportEntity>>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindUntilEvent(FragmentEvent.PAUSE)).subscribe(new Observer<HttpResultPageModel<LotteryLuckReportEntity>>() {
            public void onComplete() {
            }

            public void onSubscribe(Disposable disposable) {
            }

            public void onNext(HttpResultPageModel<LotteryLuckReportEntity> httpResultPageModel) {
                if (httpResultPageModel != null) {
                    httpResultPageModel = httpResultPageModel.dataList;
                    if (LotteryDialog.this.marqueeViewNotice.isFlipping()) {
                        LotteryDialog.this.marqueeViewNotice.stopFlipping();
                    }
                    if (httpResultPageModel == null || httpResultPageModel.size() <= 0) {
                        LotteryDialog.this.marqueeViewRoot.setVisibility(4);
                    } else {
                        LotteryDialog.this.marqueeViewRoot.setVisibility(0);
                        LotteryDialog.this.marqueeList.clear();
                        LotteryDialog.this.marqueeList.addAll(httpResultPageModel);
                        LotteryDialog.this.initMarqueeViewNotice();
                    }
                }
            }

            public void onError(Throwable th) {
                th.printStackTrace();
                LotteryDialog.this.marqueeViewRoot.setVisibility(4);
            }
        });
    }

    private void updateTicketTypeValue(int i) {
        if (this.isLuxury) {
            this.luxuryTicketType = i;
        } else {
            this.generalTicketType = i;
        }
        updateTicketTypeViewSelected();
    }

    private void updateTicketTypeViewSelected() {
        String formatTicketTips;
        int ticketTypeValue = getTicketTypeValue();
        this.lotteryTicketBtnView1.setItemSelected(ticketTypeValue == 1);
        this.lotteryTicketBtnView10.setItemSelected(ticketTypeValue == 10);
        this.lotteryTicketBtnView100.setItemSelected(ticketTypeValue == 100);
        CharSequence string = getString(R.string.fq_lottery_use_tips);
        if (ticketTypeValue == 1) {
            formatTicketTips = this.isLuxury ? formatTicketTips(3) : formatTicketTips(0);
        } else if (ticketTypeValue == 10) {
            formatTicketTips = this.isLuxury ? formatTicketTips(4) : formatTicketTips(1);
        } else if (ticketTypeValue != 100) {
            this.tvTicketTips.setText(string);
        } else {
            formatTicketTips = formatTicketTips(this.isLuxury ? 5 : 2);
        }
        string = formatTicketTips;
        this.tvTicketTips.setText(string);
    }

    private String formatTicketTips(int i) {
        String[] stringArray = getResources().getStringArray(R.array.fq_lottery_ticket_tips);
        String[] stringArray2 = getResources().getStringArray(R.array.fq_lottery_ticket_gold);
        return String.format(stringArray[i], new Object[]{formatTipsPrice(stringArray2[i])});
    }

    private int getTicketTypeValue() {
        return this.isLuxury ? this.luxuryTicketType : this.generalTicketType;
    }

    private void initContentView(int i) {
        this.contentType = i;
        int i2 = 0;
        this.ivBack.setVisibility(i == 1 ? 4 : 0);
        this.ivLotteryTopLuck.setVisibility(i == 1 ? 0 : 4);
        this.llLotteryContentBg.setVisibility(i == 1 ? 0 : 4);
        this.llTopContentBg.setVisibility(i == 2 ? 0 : 4);
        LinearLayout linearLayout = this.llMoreContentBg;
        if (i != 3) {
            if (i != 4) {
                i2 = 4;
            }
        }
        linearLayout.setVisibility(i2);
    }

    private void initTopContentView(boolean z) {
        this.tvTopAnchor.setSelected(z);
        this.tvTopUser.setSelected(z ^ 1);
        this.tvTopTips.setText(z ? R.string.fq_lottery_anchor_top_tips : R.string.fq_lottery_user_top_tips);
    }

    private void loadTopContentView(boolean z) {
        int i = 0;
        this.llTopAnchorBg.setVisibility(z ? 0 : 4);
        ViewGroup viewGroup = this.recyclerViewUser;
        if (z) {
            i = 4;
        }
        viewGroup.setVisibility(i);
    }

    private void showRotateLoadingView() {
        this.tvLoadingText.setVisibility(0);
        if (this.llLotteryContentBg.getVisibility() == 0) {
            this.flRotateContentView.setVisibility(4);
            this.llTicketBtnContentBg.setVisibility(4);
            this.tvLuckyValue.setVisibility(4);
            return;
        }
        this.llLotteryContentBg.setVisibility(4);
    }

    private void showRotateContentView() {
        int i = 4;
        this.tvLoadingText.setVisibility(4);
        this.llLoadingFailBg.setVisibility(4);
        if (this.llLotteryContentBg.getVisibility() != 0) {
            LinearLayout linearLayout = this.llLotteryContentBg;
            if (this.contentType == 1) {
                i = 0;
            }
            linearLayout.setVisibility(i);
        }
        if (this.flRotateContentView.getVisibility() != 0) {
            this.flRotateContentView.setVisibility(0);
            this.llTicketBtnContentBg.setVisibility(0);
            this.tvLuckyValue.setVisibility(0);
        }
    }

    private void showRotateFailView() {
        this.tvLoadingText.setVisibility(4);
        this.llLoadingFailBg.setVisibility(0);
    }

    private List<AnchorEntity> getEmptyAnchorList() {
        List<AnchorEntity> arrayList = new ArrayList();
        BaseUserEntity anchorEntity = new AnchorEntity();
        anchorEntity.nickname = "";
        arrayList.add(anchorEntity);
        return arrayList;
    }

    public TurntableMode getTurntableDataModel(boolean z, Map<String, LotteryPrizeEntity> map) {
        LotteryDialog lotteryDialog = this;
        Map<String, LotteryPrizeEntity> map2 = map;
        TurntableMode turntableMode = new TurntableMode();
        if (map2 == null) {
            return null;
        }
        Integer[] numArr = new Integer[9];
        String[] strArr = new String[9];
        String[] strArr2 = new String[9];
        List arrayList = new ArrayList();
        List arrayList2 = new ArrayList();
        if (z) {
            numArr[0] = getItemBgColor(0, map2);
            strArr[0] = getItemPrizeNum(0, map2);
            strArr2[0] = getItemPrizeName(0, map2);
            arrayList.add(getItemBitmap(0, map2));
            arrayList2.add(Integer.valueOf(0));
            numArr[1] = getItemBgColor(5, map2);
            strArr[1] = getItemPrizeNum(5, map2);
            strArr2[1] = getItemPrizeName(5, map2);
            arrayList.add(getItemBitmap(5, map2));
            arrayList2.add(Integer.valueOf(5));
            numArr[2] = getItemBgColor(2, map2);
            strArr[2] = getItemPrizeNum(2, map2);
            strArr2[2] = getItemPrizeName(2, map2);
            arrayList.add(getItemBitmap(2, map2));
            arrayList2.add(Integer.valueOf(2));
            numArr[3] = getItemBgColor(7, map2);
            strArr[3] = getItemPrizeNum(7, map2);
            strArr2[3] = getItemPrizeName(7, map2);
            arrayList.add(getItemBitmap(7, map2));
            arrayList2.add(Integer.valueOf(7));
            numArr[4] = getItemBgColor(4, map2);
            strArr[4] = getItemPrizeNum(4, map2);
            strArr2[4] = getItemPrizeName(4, map2);
            arrayList.add(getItemBitmap(4, map2));
            arrayList2.add(Integer.valueOf(4));
            numArr[5] = getItemBgColor(1, map2);
            strArr[5] = getItemPrizeNum(1, map2);
            strArr2[5] = getItemPrizeName(1, map2);
            arrayList.add(getItemBitmap(1, map2));
            arrayList2.add(Integer.valueOf(1));
            numArr[6] = getItemBgColor(8, map2);
            strArr[6] = getItemPrizeNum(8, map2);
            strArr2[6] = getItemPrizeName(8, map2);
            arrayList.add(getItemBitmap(8, map2));
            arrayList2.add(Integer.valueOf(8));
            numArr[7] = getItemBgColor(3, map2);
            strArr[7] = getItemPrizeNum(3, map2);
            strArr2[7] = getItemPrizeName(3, map2);
            arrayList.add(getItemBitmap(3, map2));
            arrayList2.add(Integer.valueOf(3));
            numArr[8] = getItemBgColor(6, map2);
            strArr[8] = getItemPrizeNum(6, map2);
            strArr2[8] = getItemPrizeName(6, map2);
            arrayList.add(getItemBitmap(6, map2));
            arrayList2.add(Integer.valueOf(6));
        } else {
            numArr[0] = getItemBgColor(0, map2);
            strArr[0] = getItemPrizeNum(0, map2);
            strArr2[0] = getItemPrizeName(0, map2);
            arrayList.add(getItemBitmap(0, map2));
            arrayList2.add(Integer.valueOf(0));
            numArr[1] = getItemBgColor(7, map2);
            strArr[1] = getItemPrizeNum(7, map2);
            strArr2[1] = getItemPrizeName(7, map2);
            arrayList.add(getItemBitmap(7, map2));
            arrayList2.add(Integer.valueOf(7));
            numArr[2] = getItemBgColor(2, map2);
            strArr[2] = getItemPrizeNum(2, map2);
            strArr2[2] = getItemPrizeName(2, map2);
            arrayList.add(getItemBitmap(2, map2));
            arrayList2.add(Integer.valueOf(2));
            numArr[3] = getItemBgColor(5, map2);
            strArr[3] = getItemPrizeNum(5, map2);
            strArr2[3] = getItemPrizeName(5, map2);
            arrayList.add(getItemBitmap(5, map2));
            arrayList2.add(Integer.valueOf(5));
            numArr[4] = getItemBgColor(6, map2);
            strArr[4] = getItemPrizeNum(6, map2);
            strArr2[4] = getItemPrizeName(6, map2);
            arrayList.add(getItemBitmap(6, map2));
            arrayList2.add(Integer.valueOf(6));
            numArr[5] = getItemBgColor(1, map2);
            strArr[5] = getItemPrizeNum(1, map2);
            strArr2[5] = getItemPrizeName(1, map2);
            arrayList.add(getItemBitmap(1, map2));
            arrayList2.add(Integer.valueOf(1));
            numArr[6] = getItemBgColor(4, map2);
            strArr[6] = getItemPrizeNum(4, map2);
            strArr2[6] = getItemPrizeName(4, map2);
            arrayList.add(getItemBitmap(4, map2));
            arrayList2.add(Integer.valueOf(4));
            numArr[7] = getItemBgColor(8, map2);
            strArr[7] = getItemPrizeNum(8, map2);
            strArr2[7] = getItemPrizeName(8, map2);
            arrayList.add(getItemBitmap(8, map2));
            arrayList2.add(Integer.valueOf(8));
            numArr[8] = getItemBgColor(3, map2);
            strArr[8] = getItemPrizeNum(3, map2);
            strArr2[8] = getItemPrizeName(3, map2);
            arrayList.add(getItemBitmap(3, map2));
            arrayList2.add(Integer.valueOf(3));
        }
        turntableMode.bgColors = numArr;
        turntableMode.prizeNum = strArr;
        turntableMode.prizeNames = strArr2;
        turntableMode.bitmaps = arrayList;
        turntableMode.codes = arrayList2;
        return turntableMode;
    }

    private LotteryPrizeEntity getLotteryPrizeEntityOfMap(String str, Map<String, LotteryPrizeEntity> map) {
        return map == null ? null : (LotteryPrizeEntity) map.get(str);
    }

    private String getAreaBgColor(String str) {
        int hashCode = str.hashCode();
        if (hashCode != -734239628) {
            if (hashCode != 112785) {
                if (hashCode == 3027034) {
                    if (str.equals("blue") != null) {
                        str = 2;
                        if (str == null) {
                            return "#FFECA2";
                        }
                        if (str != 1) {
                            return str == 2 ? "#FFFFFF" : "#D4E9FF";
                        } else {
                            return "#FFD4D4";
                        }
                    }
                }
            } else if (str.equals("red") != null) {
                str = true;
                if (str == null) {
                    return "#FFECA2";
                }
                if (str != 1) {
                    return "#FFD4D4";
                }
                if (str == 2) {
                }
            }
        } else if (str.equals("yellow") != null) {
            str = null;
            if (str == null) {
                return "#FFECA2";
            }
            if (str != 1) {
                return "#FFD4D4";
            }
            if (str == 2) {
            }
        }
        str = -1;
        if (str == null) {
            return "#FFECA2";
        }
        if (str != 1) {
            return "#FFD4D4";
        }
        if (str == 2) {
        }
    }

    private Bitmap getBitmap(String str) {
        if (TextUtils.isEmpty(str)) {
            return this.defaultPrizeBitmap;
        }
        try {
            return (Bitmap) Glide.with(this).asBitmap().load(GlideUtils.formatDownUrl(str)).submit(80, 80).get();
        } catch (String str2) {
            str2.printStackTrace();
            return this.defaultPrizeBitmap;
        } catch (String str22) {
            str22.printStackTrace();
            return this.defaultPrizeBitmap;
        }
    }

    private java.lang.Integer getItemBgColor(int r1, java.util.Map<java.lang.String, com.slzhibo.library.model.LotteryPrizeEntity> r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r1 = java.lang.String.valueOf(r1);
        r1 = r0.getLotteryPrizeEntityOfMap(r1, r2);
        r2 = "#FFFFFF";
        if (r1 == 0) goto L_0x0024;
    L_0x000c:
        r1 = r1.color;	 Catch:{ Exception -> 0x001b }
        r1 = r0.getAreaBgColor(r1);	 Catch:{ Exception -> 0x001b }
        r1 = android.graphics.Color.parseColor(r1);	 Catch:{ Exception -> 0x001b }
        r1 = java.lang.Integer.valueOf(r1);	 Catch:{ Exception -> 0x001b }
        return r1;
    L_0x001b:
        r1 = android.graphics.Color.parseColor(r2);
        r1 = java.lang.Integer.valueOf(r1);
        return r1;
    L_0x0024:
        r1 = android.graphics.Color.parseColor(r2);
        r1 = java.lang.Integer.valueOf(r1);
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.dialog.LotteryDialog.getItemBgColor(int, java.util.Map):java.lang.Integer");
    }

    private String getItemPrizeNum(int i, Map<String, LotteryPrizeEntity> map) {
        i = getLotteryPrizeEntityOfMap(String.valueOf(i), map);
        return i != 0 ? i.propNum : "";
    }

    private String getItemPrizeName(int i, Map<String, LotteryPrizeEntity> map) {
        i = getLotteryPrizeEntityOfMap(String.valueOf(i), map);
        return i != 0 ? i.propName : "";
    }

    private Bitmap getItemBitmap(int i, Map<String, LotteryPrizeEntity> map) {
        i = getLotteryPrizeEntityOfMap(String.valueOf(i), map);
        if (i == 0) {
            return this.defaultPrizeBitmap;
        }
        if (NumberUtils.string2int(i.propNum) == null) {
            return BitmapFactory.decodeResource(getResources(), R.drawable.fq_ic_lottery_turntable_xxcy);
        }
        return getBitmap(i.propUrl);
    }

    private LotteryTurntableInfoEntity getLocalCacheTurntableInfo(boolean z, String str) {
        LotteryTurntableInfoEntity lotteryTurntableInfoEntity = (LotteryTurntableInfoEntity) CacheDiskUtils.getInstance().getParcelable(str, LotteryTurntableInfoEntity.CREATOR);
        if (lotteryTurntableInfoEntity != null) {
            Map map = lotteryTurntableInfoEntity.turntableAward;
            if (!(map == null || map.isEmpty())) {
                lotteryTurntableInfoEntity.turntableInfoData = getTurntableDataModel(z, lotteryTurntableInfoEntity.turntableAward);
            }
        }
        return lotteryTurntableInfoEntity;
    }

    private LotteryTurntableInfoEntity putLocalCacheTurntableInfo(boolean z, String str, LotteryTurntableInfoEntity lotteryTurntableInfoEntity) {
        if (lotteryTurntableInfoEntity.isBoomStatus()) {
            CacheDiskUtils.getInstance().put(str, new LotteryTurntableInfoEntity());
        } else {
            CacheDiskUtils.getInstance().put(str, lotteryTurntableInfoEntity);
        }
        lotteryTurntableInfoEntity.turntableInfoData = getTurntableDataModel(z, lotteryTurntableInfoEntity.turntableAward);
        return lotteryTurntableInfoEntity;
    }

    private void turntableDrawEventReport() {
        Object obj;
        int i;
        if (this.isLuxury) {
            if (isLuxuryBoomStatus()) {
                i = this.luxuryTicketType;
                if (i == 1) {
                    obj = "ZP_luxury_eggs_1";
                } else if (i == 10) {
                    obj = "ZP_luxury_eggs_10";
                } else if (i == 100) {
                    obj = "ZP_luxury_eggs_100";
                }
                if (!TextUtils.isEmpty(obj)) {
                    SLLiveSDK.getSingleton().statisticsReport(obj);
                }
            }
            i = this.luxuryTicketType;
            if (i == 1) {
                obj = "ZP_luxury_1";
            } else if (i == 10) {
                obj = "ZP_luxury_10";
            } else if (i == 100) {
                obj = "ZP_luxury_100";
            }
            if (!TextUtils.isEmpty(obj)) {
                SLLiveSDK.getSingleton().statisticsReport(obj);
            }
        } else if (isGeneralBoomStatus()) {
            i = this.generalTicketType;
            if (i == 1) {
                obj = "ZP_ordinary_eggs_1";
            } else if (i == 10) {
                obj = "ZP_ordinary_eggs_10";
            } else if (i == 100) {
                obj = "ZP_ordinary_eggs_100";
            }
            if (!TextUtils.isEmpty(obj)) {
                SLLiveSDK.getSingleton().statisticsReport(obj);
            }
        } else {
            i = this.generalTicketType;
            if (i == 1) {
                obj = "ZP_ordinary_1";
            } else if (i == 10) {
                obj = "ZP_ordinary_10";
            } else if (i == 100) {
                obj = "ZP_ordinary_100";
            }
            if (!TextUtils.isEmpty(obj)) {
                SLLiveSDK.getSingleton().statisticsReport(obj);
            }
        }
        obj = "";
        if (!TextUtils.isEmpty(obj)) {
            SLLiveSDK.getSingleton().statisticsReport(obj);
        }
    }

    public void setUserBalanceTip(@StringRes int i) {
        TextView textView = this.tvPrice;
        if (textView != null) {
            textView.setText(i);
        }
    }

    public void setUserBalance(double d) {
        this.myBalance = d;
        TextView textView = this.tvPrice;
        if (textView != null) {
            textView.setText(AppUtils.formatDisplayPrice(d, true));
        }
    }

    private String formatTipsPrice(String str) {
        return String.valueOf(new Double(NumberUtils.mul(AppUtils.changeF2Y(String.valueOf(getLuckyGiftPrice())), NumberUtils.string2Double(str))).longValue());
    }

    private long getLuckyGiftPrice() {
        GiftDownloadItemEntity luckyGiftItem = GiftDownLoadManager.getInstance().getLuckyGiftItem();
        return luckyGiftItem != null ? NumberUtils.string2long(luckyGiftItem.price) : 100;
    }

    private void setTextViewLeftDrawable(TextView textView) {
        Drawable drawable = ContextCompat.getDrawable(this.mContext, R.drawable.fq_ic_placeholder_gold);
        drawable.setBounds(0, 0, ConvertUtils.dp2px(20.0f), ConvertUtils.dp2px(20.0f));
        Drawable drawable2 = ContextCompat.getDrawable(this.mContext, R.drawable.fq_ic_lottery_arrow_y);
        drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), drawable2.getMinimumHeight());
        textView.setCompoundDrawables(drawable, null, drawable2, null);
    }
}
