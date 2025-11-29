package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.text.Html;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.download.GiftDownLoadManager;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.BaseGiftBackpackEntity;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.H5WebDataEntity;
import com.slzhibo.library.model.HdDrawEndEntity;
import com.slzhibo.library.ui.activity.mylive.AwardDetailActivity;
import com.slzhibo.library.ui.activity.mylive.AwardHistoryActivity;
import com.slzhibo.library.ui.adapter.HdWinningNamesAdapter;
import com.slzhibo.library.ui.interfaces.OnHdLotteryCallback;
import com.slzhibo.library.ui.view.dialog.base.BaseGeneralDialog;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.ui.view.emptyview.HdWinningEmptyView;
import com.slzhibo.library.ui.view.widget.Html5WebView;
import com.slzhibo.library.ui.view.widget.svga.SVGADrawable;
import com.slzhibo.library.ui.view.widget.svga.SVGAImageView;
import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.ui.view.widget.svga.SVGAParser$ParseCompletion;
import com.slzhibo.library.ui.view.widget.svga.SVGAVideoEntity;
import com.slzhibo.library.utils.AnimUtils;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.RxViewUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Formatter;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Subscription;

public class HdLotteryDrawingDialog extends BaseGeneralDialog {
    private final int CONTENT_TYPE_DRAWING = 1;
    private final int CONTENT_TYPE_DRAW_END = 3;
    private final int CONTENT_TYPE_DRAW_END_WINNING = 4;
    private final int CONTENT_TYPE_DRAW_OPEN = 2;
    private final int CONTENT_TYPE_RULE = 5;
    private String anchorName;
    private int contentType = 1;
    private long countdownSecond = null;
    private GiftDownloadItemEntity downloadItemEntity;
    private String giftNum;
    private HdWinningNamesAdapter hdWinningNamesAdapter;
    private boolean isAgainStartLottery = false;
    private volatile boolean isLotteryEnd = false;
    private ImageView ivClose;
    private ImageView ivFlower;
    private ImageView ivGiftImg;
    private ImageView ivLotteryDraw;
    private ImageView ivLotteryGift;
    private SVGAImageView ivOpenAnim;
    private ImageView ivRule;
    private String liveDrawRecordId;
    private LinearLayout llDrawEndBg;
    private LinearLayout llDrawOpenBg;
    private LinearLayout llDrawingBg;
    private LinearLayout llHasWonBg;
    private LinearLayout llNowJoinBg;
    private LinearLayout llRuleBg;
    private Disposable mCountdownDisposable;
    private String markId = "";
    private OnHdLotteryCallback onHdLotteryCallback;
    private AtomicInteger participateCount = new AtomicInteger(0);
    private RelativeLayout rlContentBg;
    private RecyclerView rvWinningNames;
    private String scope;
    private SVGAParser svgaParser;
    private Disposable timerDisposable;
    private TextView tvAddress;
    private TextView tvConditionTips;
    private TextView tvGiftNum;
    private TextView tvNoWinningTips;
    private TextView tvPartCount;
    private TextView tvPriceTips;
    private TextView tvPrizeTips;
    private TextView tvTime_1;
    private TextView tvTime_2;
    private TextView tvTime_3;
    private TextView tvTime_4;
    private TextView tvWinnersName;
    private TextView tvWinningPwsTips;
    private Html5WebView webView;
    private String winningRecordId;

    public int getGravityType() {
        return 17;
    }

    protected double getWidthScale() {
        return 0.72d;
    }

    public HdLotteryDrawingDialog(@NonNull Context context, int i, OnHdLotteryCallback onHdLotteryCallback) {
        super(context, i);
        this.onHdLotteryCallback = onHdLotteryCallback;
    }

    protected int getLayoutRes() {
        return R.layout.fq_dialog_hd_lottery_drawing;
    }

    protected void initView() {
        this.rlContentBg = (RelativeLayout) findViewById(R.id.rl_content_bg);
        this.llDrawingBg = (LinearLayout) findViewById(R.id.ll_drawing_bg);
        this.tvPrizeTips = (TextView) findViewById(R.id.tv_prize_tips);
        this.tvTime_1 = (TextView) findViewById(R.id.tv_time_1);
        this.tvTime_2 = (TextView) findViewById(R.id.tv_time_2);
        this.tvTime_3 = (TextView) findViewById(R.id.tv_time_3);
        this.tvTime_4 = (TextView) findViewById(R.id.tv_time_4);
        this.tvConditionTips = (TextView) findViewById(R.id.tv_condition_tips);
        this.ivGiftImg = (ImageView) findViewById(R.id.iv_gift_img);
        this.tvPriceTips = (TextView) findViewById(R.id.tv_price_tips);
        this.tvPartCount = (TextView) findViewById(R.id.tv_now_join);
        this.ivRule = (ImageView) findViewById(R.id.iv_rule);
        this.ivLotteryGift = (ImageView) findViewById(R.id.iv_lottery_gift);
        this.ivLotteryDraw = (ImageView) findViewById(R.id.iv_lottery_draw);
        this.tvGiftNum = (TextView) findViewById(R.id.tv_gift_num);
        this.ivClose = (ImageView) findViewById(R.id.iv_close);
        this.ivFlower = (ImageView) findViewById(R.id.iv_flower);
        this.llNowJoinBg = (LinearLayout) findViewById(R.id.ll_now_join_bg);
        this.llDrawEndBg = (LinearLayout) findViewById(R.id.ll_draw_end_bg);
        this.llHasWonBg = (LinearLayout) findViewById(R.id.ll_has_won_bg);
        this.tvWinningPwsTips = (TextView) findViewById(R.id.tv_winning_pws_tips);
        this.tvNoWinningTips = (TextView) findViewById(R.id.tv_no_winning_tips);
        this.tvAddress = (TextView) findViewById(R.id.tv_address);
        this.tvWinnersName = (TextView) findViewById(R.id.tv_winners_name);
        this.rvWinningNames = (RecyclerView) findViewById(R.id.rv_winning_names);
        this.llRuleBg = (LinearLayout) findViewById(R.id.ll_rule_bg);
        this.webView = (Html5WebView) findViewById(R.id.web_view);
        this.llDrawOpenBg = (LinearLayout) findViewById(R.id.ll_draw_open_bg);
        this.ivOpenAnim = (SVGAImageView) findViewById(R.id.iv_open_anim);
        this.webView.getSettings().setLoadWithOverviewMode(false);
        this.webView.getSettings().setUseWideViewPort(false);
        initWinningNamesAdapter();
        Object string = this.mContext.getString(R.string.fq_hd_now_write_address);
        CharSequence spannableString = new SpannableString(string);
        spannableString.setSpan(new ClickableSpan() {
            public void updateDrawState(@NonNull TextPaint textPaint) {
                super.updateDrawState(textPaint);
                textPaint.setColor(Color.parseColor("#FFD713"));
                textPaint.setUnderlineText(true);
            }

            public void onClick(@NonNull View view) {
                view = TextUtils.isEmpty(HdLotteryDrawingDialog.this.winningRecordId);
                String str = ConstantUtils.RESULT_FLAG;
                if (view == null) {
                    view = new Intent(HdLotteryDrawingDialog.this.mContext, AwardDetailActivity.class);
                    view.putExtra(ConstantUtils.RESULT_ITEM, HdLotteryDrawingDialog.this.anchorName);
                    view.putExtra(ConstantUtils.RESULT_ID, HdLotteryDrawingDialog.this.winningRecordId);
                    view.putExtra(str, true);
                    HdLotteryDrawingDialog.this.mContext.startActivity(view);
                    return;
                }
                view = new Intent(HdLotteryDrawingDialog.this.mContext, AwardHistoryActivity.class);
                view.putExtra(str, true);
                HdLotteryDrawingDialog.this.mContext.startActivity(view);
            }
        }, 2, string.length() - 2, 33);
        this.tvAddress.setText(spannableString);
        this.tvAddress.setMovementMethod(LinkMovementMethod.getInstance());
    }

    protected void initListener() {
        super.initListener();
        this.ivRule.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                HdLotteryDrawingDialog.this.showContentView(5);
                HdLotteryDrawingDialog.this.sendDescRequest();
            }
        });
        findViewById(R.id.iv_back).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                HdLotteryDrawingDialog.this.showContentView(1);
            }
        });
        this.ivClose.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                HdLotteryDrawingDialog.this.dismiss();
            }
        });
        RxViewUtils.getInstance().throttleFirst(this.llNowJoinBg, 500, new -$$Lambda$HdLotteryDrawingDialog$sO04-G-hKKd1mI9qPEJRK6Er5MU());
    }

    public /* synthetic */ void lambda$initListener$0$HdLotteryDrawingDialog(Object obj) {
        obj = this.onHdLotteryCallback;
        if (obj != null) {
            obj.onJoinLotteryListener(this.downloadItemEntity, this.scope);
            AnimUtils.playScaleAnim(this.llNowJoinBg);
        }
    }

    public void initDrawInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, long j, String str10, int i) {
        String str11 = str4;
        String str12 = str6;
        this.countdownSecond = j;
        this.downloadItemEntity = getGiftDownloadItemEntity(str5, str6, str7, str8, str9);
        this.scope = str11;
        this.isLotteryEnd = false;
        this.liveDrawRecordId = str;
        this.anchorName = str10;
        this.markId = str5;
        this.giftNum = str12;
        setParticipateCount(i);
        startCountdown();
        this.tvPrizeTips.setText(Html.fromHtml(this.mContext.getString(R.string.fq_hd_winning_prize, new Object[]{str2, str3})));
        this.tvConditionTips.setText(this.mContext.getString(R.string.fq_hd_lottery_condition_tips, new Object[]{getConditionTips(str4)}));
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("x");
        stringBuilder.append(str12);
        CharSequence stringBuilder2 = stringBuilder.toString();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(str7);
        stringBuilder3.append(stringBuilder2);
        String stringBuilder4 = stringBuilder3.toString();
        this.tvGiftNum.setText(stringBuilder2);
        this.tvPriceTips.setText(this.mContext.getString(R.string.fq_hd_gift_price_tips, new Object[]{stringBuilder4, AppUtils.formatMoneyUnitStr(r3, str8, false)}));
        GlideUtils.loadAvatar(this.mContext, this.ivGiftImg, str9, R.drawable.fq_ic_gift_default);
        int i2 = this.contentType;
        if (i2 != 3) {
            if (i2 != 4) {
                showContentView(1);
                return;
            }
        }
        setParticipateCount(0);
        r6.isAgainStartLottery = true;
        r6.contentType = 1;
    }

    public void updatePartCount(int i) {
        this.participateCount.addAndGet(i);
        this.tvPartCount.setVisibility(getParticipateCount() > 0 ? 0 : 8);
        this.tvPartCount.setText(this.mContext.getString(R.string.fq_hd_lottery_part_count, new Object[]{String.valueOf(this.participateCount.get())}));
    }

    public void onLotteryEnd() {
        this.isLotteryEnd = true;
        this.isAgainStartLottery = false;
        countdownDispose();
        timerDispose();
        sendLotteryOpenRequest(true);
    }

    public void show() {
        super.show();
        if (this.isAgainStartLottery && this.contentType == 1) {
            showContentView(1);
        }
    }

    public void onCompleteLottery(String str) {
        this.isLotteryEnd = true;
        this.isAgainStartLottery = false;
        this.liveDrawRecordId = str;
        sendLotteryOpenRequest(false);
    }

    public void onStartTimerLotteryEnd(String str) {
        this.liveDrawRecordId = str;
        onStartTimerLotteryEnd();
    }

    public void onStartTimerLotteryEnd() {
        if (!this.isLotteryEnd) {
            showOpenAnim();
            this.timerDisposable = Observable.timer(10, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<Long>() {
                public void accept(Long l) throws Exception {
                    if (HdLotteryDrawingDialog.this.isLotteryEnd == null) {
                        HdLotteryDrawingDialog.this.onLotteryEnd();
                    }
                }
            });
        }
    }

    public void onReleaseData() {
        countdownDispose();
        timerDispose();
        stopOpenAnim();
        this.isLotteryEnd = false;
        this.liveDrawRecordId = "";
        this.participateCount.set(0);
    }

    public String getLiveDrawRecordId() {
        return this.liveDrawRecordId;
    }

    private void initWinningNamesAdapter() {
        this.hdWinningNamesAdapter = new HdWinningNamesAdapter(R.layout.fq_item_grid_hd_winning_names);
        this.rvWinningNames.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.rvWinningNames.addItemDecoration(new RVDividerLinear(this.mContext, R.color.fq_colorWhite, 10.0f));
        this.rvWinningNames.setAdapter(this.hdWinningNamesAdapter);
        this.hdWinningNamesAdapter.bindToRecyclerView(this.rvWinningNames);
        this.hdWinningNamesAdapter.setEmptyView(new HdWinningEmptyView(this.mContext));
    }

    private void showContentView(int i) {
        int i2;
        TextView textView;
        ImageView imageView;
        this.contentType = i;
        int i3 = 4;
        this.llDrawingBg.setVisibility(i == 1 ? 0 : 4);
        this.llDrawOpenBg.setVisibility(i == 2 ? 0 : 4);
        LinearLayout linearLayout = this.llDrawEndBg;
        if (i != 3) {
            if (i != 4) {
                i2 = 4;
                linearLayout.setVisibility(i2);
                this.llRuleBg.setVisibility(i != 5 ? 0 : 4);
                this.ivRule.setVisibility(i != 1 ? 0 : 4);
                this.ivFlower.setVisibility(i == 4 ? 0 : 4);
                this.llHasWonBg.setVisibility(i != 4 ? 0 : 4);
                this.tvWinningPwsTips.setVisibility(i != 4 ? 0 : 4);
                textView = this.tvNoWinningTips;
                if (i == 3) {
                    i3 = 0;
                }
                textView.setVisibility(i3);
                i3 = 8;
                this.ivLotteryGift.setVisibility(i != 1 ? 0 : 8);
                this.ivLotteryDraw.setVisibility(isDrawEndStatus() ? 0 : 8);
                imageView = this.ivClose;
                if (isDrawEndStatus()) {
                    i3 = 0;
                }
                imageView.setVisibility(i3);
                this.ivLotteryDraw.setImageResource(getLotteryDrawResId());
                if (i != 2) {
                    stopOpenAnim();
                }
                if (this.contentType == 1) {
                    this.isAgainStartLottery = false;
                }
            }
        }
        i2 = 0;
        linearLayout.setVisibility(i2);
        if (i != 5) {
        }
        this.llRuleBg.setVisibility(i != 5 ? 0 : 4);
        if (i != 1) {
        }
        this.ivRule.setVisibility(i != 1 ? 0 : 4);
        if (i == 4) {
        }
        this.ivFlower.setVisibility(i == 4 ? 0 : 4);
        if (i != 4) {
        }
        this.llHasWonBg.setVisibility(i != 4 ? 0 : 4);
        if (i != 4) {
        }
        this.tvWinningPwsTips.setVisibility(i != 4 ? 0 : 4);
        textView = this.tvNoWinningTips;
        if (i == 3) {
            i3 = 0;
        }
        textView.setVisibility(i3);
        i3 = 8;
        if (i != 1) {
        }
        this.ivLotteryGift.setVisibility(i != 1 ? 0 : 8);
        if (isDrawEndStatus()) {
        }
        this.ivLotteryDraw.setVisibility(isDrawEndStatus() ? 0 : 8);
        imageView = this.ivClose;
        if (isDrawEndStatus()) {
            i3 = 0;
        }
        imageView.setVisibility(i3);
        this.ivLotteryDraw.setImageResource(getLotteryDrawResId());
        if (i != 2) {
            stopOpenAnim();
        }
        if (this.contentType == 1) {
            this.isAgainStartLottery = false;
        }
    }

    @DrawableRes
    private int getLotteryDrawResId() {
        int i = this.contentType;
        if (i == 2) {
            return R.drawable.fq_ic_hd_lottery_draw_open;
        }
        if (i == 3) {
            return R.drawable.fq_ic_hd_lottery_draw_over;
        }
        if (i != 4) {
            return R.drawable.fq_ic_hd_lottery_draw_over;
        }
        return R.drawable.fq_ic_hd_lottery_draw_winning;
    }

    private boolean isDrawEndStatus() {
        int i = this.contentType;
        if (!(i == 3 || i == 4)) {
            if (i != 2) {
                return false;
            }
        }
        return true;
    }

    private void startCountdown() {
        if (this.countdownSecond > 0) {
            countdownDispose();
            this.mCountdownDisposable = Flowable.intervalRange(0, this.countdownSecond + 1, 0, 1, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new Consumer<Subscription>() {
                public void accept(Subscription subscription) throws Exception {
                }
            }).doOnNext(new Consumer<Long>() {
                public void accept(Long l) throws Exception {
                    l = HdLotteryDrawingDialog.this.formatCountTime(HdLotteryDrawingDialog.this.secondToMinutesString(HdLotteryDrawingDialog.this.countdownSecond - l.longValue()));
                    if (l != null) {
                        if (!l.isEmpty()) {
                            HdLotteryDrawingDialog.this.tvTime_1.setText((CharSequence) l.get(0));
                            HdLotteryDrawingDialog.this.tvTime_2.setText((CharSequence) l.get(1));
                            HdLotteryDrawingDialog.this.tvTime_3.setText((CharSequence) l.get(2));
                            HdLotteryDrawingDialog.this.tvTime_4.setText((CharSequence) l.get(3));
                            return;
                        }
                    }
                    CharSequence charSequence = "0";
                    HdLotteryDrawingDialog.this.tvTime_1.setText(charSequence);
                    HdLotteryDrawingDialog.this.tvTime_2.setText(charSequence);
                    HdLotteryDrawingDialog.this.tvTime_3.setText(charSequence);
                    HdLotteryDrawingDialog.this.tvTime_4.setText(charSequence);
                }
            }).doOnComplete(new Action() {
                public void run() throws Exception {
                    HdLotteryDrawingDialog.this.onStartTimerLotteryEnd();
                }
            }).subscribe();
        }
    }

    private String getConditionTips(String str) {
        String[] stringArray = this.mContext.getResources().getStringArray(R.array.fq_hd_lottery_scope);
        return TextUtils.equals("1", str) != null ? stringArray[1] : stringArray[null];
    }

    private java.util.List<java.lang.String> formatCountTime(java.lang.String r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = android.text.TextUtils.isEmpty(r4);
        r1 = 0;
        if (r0 == 0) goto L_0x0008;
    L_0x0007:
        return r1;
    L_0x0008:
        r0 = new java.util.ArrayList;	 Catch:{ Exception -> 0x003e }
        r0.<init>();	 Catch:{ Exception -> 0x003e }
        r2 = 0;	 Catch:{ Exception -> 0x003e }
        r2 = r4.charAt(r2);	 Catch:{ Exception -> 0x003e }
        r2 = java.lang.String.valueOf(r2);	 Catch:{ Exception -> 0x003e }
        r0.add(r2);	 Catch:{ Exception -> 0x003e }
        r2 = 1;	 Catch:{ Exception -> 0x003e }
        r2 = r4.charAt(r2);	 Catch:{ Exception -> 0x003e }
        r2 = java.lang.String.valueOf(r2);	 Catch:{ Exception -> 0x003e }
        r0.add(r2);	 Catch:{ Exception -> 0x003e }
        r2 = 2;	 Catch:{ Exception -> 0x003e }
        r2 = r4.charAt(r2);	 Catch:{ Exception -> 0x003e }
        r2 = java.lang.String.valueOf(r2);	 Catch:{ Exception -> 0x003e }
        r0.add(r2);	 Catch:{ Exception -> 0x003e }
        r2 = 3;	 Catch:{ Exception -> 0x003e }
        r4 = r4.charAt(r2);	 Catch:{ Exception -> 0x003e }
        r4 = java.lang.String.valueOf(r4);	 Catch:{ Exception -> 0x003e }
        r0.add(r4);	 Catch:{ Exception -> 0x003e }
        return r0;
    L_0x003e:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.dialog.HdLotteryDrawingDialog.formatCountTime(java.lang.String):java.util.List<java.lang.String>");
    }

    private String secondToMinutesString(long j) {
        Appendable stringBuilder = new StringBuilder();
        Formatter formatter = new Formatter(stringBuilder, Locale.getDefault());
        long j2 = j % 60;
        j /= 60;
        stringBuilder.setLength(0);
        return formatter.format("%02d%02d", new Object[]{Long.valueOf(j), Long.valueOf(j2)}).toString();
    }

    private void sendLotteryOpenRequest(final boolean z) {
        if (!TextUtils.isEmpty(this.liveDrawRecordId)) {
            ApiRetrofit.getInstance().getApiService().getEndLiveDrawInfoService(new RequestParams().getEndLiveDrawInfoParams(this.liveDrawRecordId)).map(new ServerResultFunction<HdDrawEndEntity>() {
            }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<HdDrawEndEntity>(this.mContext) {
                public void onSubscribe(Disposable disposable) {
                    super.onSubscribe(disposable);
                }

                public void accept(HdDrawEndEntity hdDrawEndEntity) {
                    if (hdDrawEndEntity != null) {
                        HdLotteryDrawingDialog.this.tvWinnersName.setText(HdLotteryDrawingDialog.this.mContext.getString(R.string.fq_hd_lottery_winners, new Object[]{hdDrawEndEntity.getWinningUserNum()}));
                        HdLotteryDrawingDialog.this.showContentView(hdDrawEndEntity.isOneselfWinning() ? 4 : 3);
                        HdLotteryDrawingDialog.this.winningRecordId = hdDrawEndEntity.getWinningRecordId();
                        HdLotteryDrawingDialog.this.hdWinningNamesAdapter.setNewData(hdDrawEndEntity.winningUserList);
                        if ((HdLotteryDrawingDialog.this.getParticipateCount() > 0 || hdDrawEndEntity.isOneselfWinning() != null) && z != null) {
                            HdLotteryDrawingDialog.this.show();
                        }
                        HdLotteryDrawingDialog.this.setParticipateCount(0);
                    }
                }

                public void onError(Throwable th) {
                    super.onError(th);
                    if (HdLotteryDrawingDialog.this.onHdLotteryCallback != null) {
                        HdLotteryDrawingDialog.this.dismiss();
                        HdLotteryDrawingDialog.this.onHdLotteryCallback.onFloatingWindowCloseListener();
                    }
                }
            });
        }
    }

    private void initOpenAnim() {
        if (this.svgaParser == null) {
            this.svgaParser = new SVGAParser(this.mContext);
            this.svgaParser.decodeFromAssets(ConstantUtils.HD_LOTTERY_DRAWING_PATH, new SVGAParser$ParseCompletion() {
                public void onError() {
                }

                public void onComplete(SVGAVideoEntity sVGAVideoEntity) {
                    if (HdLotteryDrawingDialog.this.ivOpenAnim != null) {
                        HdLotteryDrawingDialog.this.ivOpenAnim.setClearsAfterDetached(false);
                        HdLotteryDrawingDialog.this.ivOpenAnim.setVisibility(0);
                        HdLotteryDrawingDialog.this.ivOpenAnim.setImageDrawable(new SVGADrawable(sVGAVideoEntity));
                        HdLotteryDrawingDialog.this.ivOpenAnim.startAnimation();
                    }
                }
            });
        }
    }

    private void stopOpenAnim() {
        if (this.ivOpenAnim.isAnimating()) {
            this.ivOpenAnim.stopAnimation();
        }
    }

    private void countdownDispose() {
        Disposable disposable = this.mCountdownDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            this.mCountdownDisposable.dispose();
        }
    }

    private void timerDispose() {
        Disposable disposable = this.timerDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            this.timerDisposable.dispose();
        }
    }

    private void sendDescRequest() {
        ApiRetrofit.getInstance().getApiService().getAppParamConfigService(new RequestParams().getCodeParams(ConstantUtils.APP_PARAM_HD_LOTTERY_RULE)).map(new ServerResultFunction<H5WebDataEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<H5WebDataEntity>(this.mContext) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(H5WebDataEntity h5WebDataEntity) {
                if (h5WebDataEntity != null) {
                    HdLotteryDrawingDialog.this.webView.loadDataWithUrl(h5WebDataEntity.value);
                }
            }

            public void onError(Throwable th) {
                super.onError(th);
            }
        });
    }

    private void showOpenAnim() {
        showContentView(2);
        initOpenAnim();
        if (this.svgaParser != null && !this.ivOpenAnim.isAnimating()) {
            this.ivOpenAnim.startAnimation();
        }
    }

    private GiftDownloadItemEntity getGiftDownloadItemEntity(String str, String str2, String str3, String str4, String str5) {
        BaseGiftBackpackEntity giftDownloadItemEntity = new GiftDownloadItemEntity();
        giftDownloadItemEntity.markId = str;
        giftDownloadItemEntity.price = str4;
        giftDownloadItemEntity.giftCostType = "1";
        giftDownloadItemEntity.giftNum = str2;
        giftDownloadItemEntity.name = str3;
        giftDownloadItemEntity.imgurl = str5;
        return giftDownloadItemEntity;
    }

    public String getMarkId() {
        return this.markId;
    }

    public void updateGiftInfo() {
        if (!TextUtils.isEmpty(this.markId)) {
            GiftDownloadItemEntity giftItemEntity = GiftDownLoadManager.getInstance().getGiftItemEntity(this.markId);
            if (giftItemEntity != null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("x");
                stringBuilder.append(this.giftNum);
                String stringBuilder2 = stringBuilder.toString();
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append(giftItemEntity.name);
                stringBuilder3.append(stringBuilder2);
                stringBuilder2 = stringBuilder3.toString();
                this.tvPriceTips.setText(this.mContext.getString(R.string.fq_hd_gift_price_tips, new Object[]{stringBuilder2, AppUtils.formatMoneyUnitStr(r3, giftItemEntity.price, false)}));
                GlideUtils.loadAvatar(this.mContext, this.ivGiftImg, giftItemEntity.imgurl, R.drawable.fq_ic_gift_default);
                this.downloadItemEntity.price = giftItemEntity.price;
            }
        }
    }

    public void setParticipateCount(int i) {
        this.participateCount.set(i);
        this.tvPartCount.setVisibility(getParticipateCount() > 0 ? 0 : 8);
        this.tvPartCount.setText(this.mContext.getString(R.string.fq_hd_lottery_part_count, new Object[]{String.valueOf(this.participateCount.get())}));
    }

    public int getParticipateCount() {
        return this.participateCount.get();
    }
}
