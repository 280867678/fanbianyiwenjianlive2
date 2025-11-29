package com.tomatolive.library.p400ui.view.dialog;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0242p;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.Html;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.opensource.svgaplayer.C11166e;
import com.opensource.svgaplayer.C11180g;
import com.opensource.svgaplayer.C11190i;
import com.opensource.svgaplayer.SVGAImageView;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.download.GiftDownLoadManager;
import com.tomatolive.library.http.ApiRetrofit;
import com.tomatolive.library.http.RequestParams;
import com.tomatolive.library.http.function.HttpResultFunction;
import com.tomatolive.library.http.function.ServerResultFunction;
import com.tomatolive.library.model.GiftDownloadItemEntity;
import com.tomatolive.library.model.GiftItemEntity;
import com.tomatolive.library.model.HdDrawEndEntity;
import com.tomatolive.library.model.PopularCardEntity;
import com.tomatolive.library.p400ui.activity.mylive.AwardDetailActivity;
import com.tomatolive.library.p400ui.activity.mylive.AwardHistoryActivity;
import com.tomatolive.library.p400ui.adapter.HdWinningNamesAdapter;
import com.tomatolive.library.p400ui.interfaces.OnHdLotteryCallback;
import com.tomatolive.library.p400ui.view.dialog.base.BaseGeneralDialog;
import com.tomatolive.library.p400ui.view.divider.RVDividerLinear;
import com.tomatolive.library.p400ui.view.emptyview.HdWinningEmptyView;
import com.tomatolive.library.p400ui.view.widget.Html5WebView;
import com.tomatolive.library.utils.AnimUtils;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.live.SimpleRxObserver;
import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p471f.C17800b;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.p551b.AbstractC20361d;

/* renamed from: com.tomatolive.library.ui.view.dialog.HdLotteryDrawingDialog */
/* loaded from: classes5.dex */
public class HdLotteryDrawingDialog extends BaseGeneralDialog {
    private String anchorName;
    private GiftDownloadItemEntity downloadItemEntity;
    private String giftNum;
    private HdWinningNamesAdapter hdWinningNamesAdapter;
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
    private AbstractC17789b mCountdownDisposable;
    private OnHdLotteryCallback onHdLotteryCallback;
    private RelativeLayout rlContentBg;
    private RecyclerView rvWinningNames;
    private String scope;
    private C11180g svgaParser;
    private AbstractC17789b timerDisposable;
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
    private final int CONTENT_TYPE_DRAWING = 1;
    private final int CONTENT_TYPE_DRAW_OPEN = 2;
    private final int CONTENT_TYPE_DRAW_END = 3;
    private final int CONTENT_TYPE_DRAW_END_WINNING = 4;
    private final int CONTENT_TYPE_RULE = 5;
    private int contentType = 1;
    private long countdownSecond = 0;
    private volatile boolean isLotteryEnd = false;
    private boolean isAgainStartLottery = false;
    private String markId = "";
    private AtomicInteger participateCount = new AtomicInteger(0);

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseGeneralDialog
    public int getGravityType() {
        return 17;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseGeneralDialog
    protected double getWidthScale() {
        return 0.72d;
    }

    public HdLotteryDrawingDialog(@AbstractC0208af Context context, int i, OnHdLotteryCallback onHdLotteryCallback) {
        super(context, i);
        this.onHdLotteryCallback = onHdLotteryCallback;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseGeneralDialog
    protected int getLayoutRes() {
        return C14375R.C14379layout.fq_dialog_hd_lottery_drawing;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseGeneralDialog
    protected void initView() {
        this.rlContentBg = (RelativeLayout) findViewById(C14375R.C14378id.rl_content_bg);
        this.llDrawingBg = (LinearLayout) findViewById(C14375R.C14378id.ll_drawing_bg);
        this.tvPrizeTips = (TextView) findViewById(C14375R.C14378id.tv_prize_tips);
        this.tvTime_1 = (TextView) findViewById(C14375R.C14378id.tv_time_1);
        this.tvTime_2 = (TextView) findViewById(C14375R.C14378id.tv_time_2);
        this.tvTime_3 = (TextView) findViewById(C14375R.C14378id.tv_time_3);
        this.tvTime_4 = (TextView) findViewById(C14375R.C14378id.tv_time_4);
        this.tvConditionTips = (TextView) findViewById(C14375R.C14378id.tv_condition_tips);
        this.ivGiftImg = (ImageView) findViewById(C14375R.C14378id.iv_gift_img);
        this.tvPriceTips = (TextView) findViewById(C14375R.C14378id.tv_price_tips);
        this.tvPartCount = (TextView) findViewById(C14375R.C14378id.tv_now_join);
        this.ivRule = (ImageView) findViewById(C14375R.C14378id.iv_rule);
        this.ivLotteryGift = (ImageView) findViewById(C14375R.C14378id.iv_lottery_gift);
        this.ivLotteryDraw = (ImageView) findViewById(C14375R.C14378id.iv_lottery_draw);
        this.tvGiftNum = (TextView) findViewById(C14375R.C14378id.tv_gift_num);
        this.ivClose = (ImageView) findViewById(C14375R.C14378id.iv_close);
        this.ivFlower = (ImageView) findViewById(C14375R.C14378id.iv_flower);
        this.llNowJoinBg = (LinearLayout) findViewById(C14375R.C14378id.ll_now_join_bg);
        this.llDrawEndBg = (LinearLayout) findViewById(C14375R.C14378id.ll_draw_end_bg);
        this.llHasWonBg = (LinearLayout) findViewById(C14375R.C14378id.ll_has_won_bg);
        this.tvWinningPwsTips = (TextView) findViewById(C14375R.C14378id.tv_winning_pws_tips);
        this.tvNoWinningTips = (TextView) findViewById(C14375R.C14378id.tv_no_winning_tips);
        this.tvAddress = (TextView) findViewById(C14375R.C14378id.tv_address);
        this.tvWinnersName = (TextView) findViewById(C14375R.C14378id.tv_winners_name);
        this.rvWinningNames = (RecyclerView) findViewById(C14375R.C14378id.rv_winning_names);
        this.llRuleBg = (LinearLayout) findViewById(C14375R.C14378id.ll_rule_bg);
        this.webView = (Html5WebView) findViewById(C14375R.C14378id.web_view);
        this.llDrawOpenBg = (LinearLayout) findViewById(C14375R.C14378id.ll_draw_open_bg);
        this.ivOpenAnim = (SVGAImageView) findViewById(C14375R.C14378id.iv_open_anim);
        this.webView.getSettings().setLoadWithOverviewMode(false);
        this.webView.getSettings().setUseWideViewPort(false);
        initWinningNamesAdapter();
        String string = this.mContext.getString(C14375R.string.fq_hd_now_write_address);
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new ClickableSpan() { // from class: com.tomatolive.library.ui.view.dialog.HdLotteryDrawingDialog.1
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(@AbstractC0208af TextPaint textPaint) {
                super.updateDrawState(textPaint);
                textPaint.setColor(Color.parseColor("#FFD713"));
                textPaint.setUnderlineText(true);
            }

            @Override // android.text.style.ClickableSpan
            public void onClick(@AbstractC0208af View view) {
                if (!TextUtils.isEmpty(HdLotteryDrawingDialog.this.winningRecordId)) {
                    Intent intent = new Intent(HdLotteryDrawingDialog.this.mContext, AwardDetailActivity.class);
                    intent.putExtra(ConstantUtils.RESULT_ITEM, HdLotteryDrawingDialog.this.anchorName);
                    intent.putExtra(ConstantUtils.RESULT_ID, HdLotteryDrawingDialog.this.winningRecordId);
                    intent.putExtra(ConstantUtils.RESULT_FLAG, true);
                    HdLotteryDrawingDialog.this.mContext.startActivity(intent);
                    return;
                }
                Intent intent2 = new Intent(HdLotteryDrawingDialog.this.mContext, AwardHistoryActivity.class);
                intent2.putExtra(ConstantUtils.RESULT_FLAG, true);
                HdLotteryDrawingDialog.this.mContext.startActivity(intent2);
            }
        }, 2, string.length() - 2, 33);
        this.tvAddress.setText(spannableString);
        this.tvAddress.setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseGeneralDialog
    public void initListener() {
        super.initListener();
        this.ivRule.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.HdLotteryDrawingDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                HdLotteryDrawingDialog.this.showContentView(5);
                HdLotteryDrawingDialog.this.sendDescRequest();
            }
        });
        findViewById(C14375R.C14378id.iv_back).setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.HdLotteryDrawingDialog.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                HdLotteryDrawingDialog.this.showContentView(1);
            }
        });
        this.ivClose.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.HdLotteryDrawingDialog.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                HdLotteryDrawingDialog.this.dismiss();
            }
        });
        this.llNowJoinBg.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.HdLotteryDrawingDialog.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (HdLotteryDrawingDialog.this.onHdLotteryCallback != null) {
                    HdLotteryDrawingDialog.this.onHdLotteryCallback.onJoinLotteryListener(HdLotteryDrawingDialog.this.downloadItemEntity, HdLotteryDrawingDialog.this.scope);
                    AnimUtils.playScaleAnim(view);
                }
            }
        });
    }

    public void initDrawInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, long j, String str10, int i) {
        this.countdownSecond = j;
        this.downloadItemEntity = getGiftDownloadItemEntity(str5, str6, str7, str8, str9);
        this.scope = str4;
        this.isLotteryEnd = false;
        this.liveDrawRecordId = str;
        this.anchorName = str10;
        this.markId = str5;
        this.giftNum = str6;
        setParticipateCount(i);
        startCountdown();
        this.tvPrizeTips.setText(Html.fromHtml(this.mContext.getString(C14375R.string.fq_hd_winning_prize, str2, str3)));
        this.tvConditionTips.setText(this.mContext.getString(C14375R.string.fq_hd_lottery_condition_tips, getConditionTips(str4)));
        String str11 = "x" + str6;
        this.tvGiftNum.setText(str11);
        this.tvPriceTips.setText(this.mContext.getString(C14375R.string.fq_hd_gift_price_tips, str7 + str11, AppUtils.formatMoneyUnitStr(this.mContext, str8, false)));
        GlideUtils.loadAvatar(this.mContext, this.ivGiftImg, str9, C14375R.C14377drawable.fq_ic_gift_default);
        int i2 = this.contentType;
        if (i2 == 3 || i2 == 4) {
            setParticipateCount(0);
            this.isAgainStartLottery = true;
            this.contentType = 1;
            return;
        }
        showContentView(1);
    }

    public void updatePartCount(int i) {
        this.participateCount.addAndGet(i);
        this.tvPartCount.setVisibility(getParticipateCount() > 0 ? 0 : 8);
        this.tvPartCount.setText(this.mContext.getString(C14375R.string.fq_hd_lottery_part_count, String.valueOf(this.participateCount.get())));
    }

    public void onLotteryEnd() {
        this.isLotteryEnd = true;
        this.isAgainStartLottery = false;
        countdownDispose();
        timerDispose();
        sendLotteryOpenRequest(true);
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseGeneralDialog, android.app.Dialog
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
            this.timerDisposable = AbstractC18590z.m15326b(10L, TimeUnit.SECONDS).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15126j(new AbstractC17773g<Long>() { // from class: com.tomatolive.library.ui.view.dialog.HdLotteryDrawingDialog.6
                public void accept(Long l) throws Exception {
                    if (!HdLotteryDrawingDialog.this.isLotteryEnd) {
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
        this.hdWinningNamesAdapter = new HdWinningNamesAdapter(C14375R.C14379layout.fq_item_grid_hd_winning_names);
        this.rvWinningNames.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.rvWinningNames.addItemDecoration(new RVDividerLinear(this.mContext, C14375R.color.fq_colorWhite, 10.0f));
        this.rvWinningNames.setAdapter(this.hdWinningNamesAdapter);
        this.hdWinningNamesAdapter.bindToRecyclerView(this.rvWinningNames);
        this.hdWinningNamesAdapter.setEmptyView(new HdWinningEmptyView(this.mContext));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showContentView(int i) {
        this.contentType = i;
        int i2 = 4;
        this.llDrawingBg.setVisibility(i == 1 ? 0 : 4);
        this.llDrawOpenBg.setVisibility(i == 2 ? 0 : 4);
        this.llDrawEndBg.setVisibility((i == 3 || i == 4) ? 0 : 4);
        this.llRuleBg.setVisibility(i == 5 ? 0 : 4);
        this.ivRule.setVisibility(i == 1 ? 0 : 4);
        this.ivFlower.setVisibility(i != 4 ? 0 : 4);
        this.llHasWonBg.setVisibility(i == 4 ? 0 : 4);
        this.tvWinningPwsTips.setVisibility(i == 4 ? 0 : 4);
        TextView textView = this.tvNoWinningTips;
        if (i == 3) {
            i2 = 0;
        }
        textView.setVisibility(i2);
        int i3 = 8;
        this.ivLotteryGift.setVisibility(i == 1 ? 0 : 8);
        this.ivLotteryDraw.setVisibility(isDrawEndStatus() ? 0 : 8);
        ImageView imageView = this.ivClose;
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

    @AbstractC0242p
    private int getLotteryDrawResId() {
        int i = this.contentType;
        if (i == 2) {
            return C14375R.C14377drawable.fq_ic_hd_lottery_draw_open;
        }
        if (i == 3) {
            return C14375R.C14377drawable.fq_ic_hd_lottery_draw_over;
        }
        if (i != 4) {
            return C14375R.C14377drawable.fq_ic_hd_lottery_draw_over;
        }
        return C14375R.C14377drawable.fq_ic_hd_lottery_draw_winning;
    }

    private boolean isDrawEndStatus() {
        int i = this.contentType;
        return i == 3 || i == 4 || i == 2;
    }

    private void startCountdown() {
        if (this.countdownSecond > 0) {
            countdownDispose();
            this.mCountdownDisposable = AbstractC18536j.m16470a(0L, this.countdownSecond + 1, 0L, 1L, TimeUnit.SECONDS).m16443a(C17730a.m17310a()).m16113h(new AbstractC17773g<AbstractC20361d>() { // from class: com.tomatolive.library.ui.view.dialog.HdLotteryDrawingDialog.9
                public void accept(AbstractC20361d dVar) throws Exception {
                }
            }).m16127g(new AbstractC17773g<Long>() { // from class: com.tomatolive.library.ui.view.dialog.HdLotteryDrawingDialog.8
                public void accept(Long l) throws Exception {
                    List formatCountTime = HdLotteryDrawingDialog.this.formatCountTime(HdLotteryDrawingDialog.this.secondToMinutesString(HdLotteryDrawingDialog.this.countdownSecond - l.longValue()));
                    if (formatCountTime == null || formatCountTime.isEmpty()) {
                        HdLotteryDrawingDialog.this.tvTime_1.setText("0");
                        HdLotteryDrawingDialog.this.tvTime_2.setText("0");
                        HdLotteryDrawingDialog.this.tvTime_3.setText("0");
                        HdLotteryDrawingDialog.this.tvTime_4.setText("0");
                        return;
                    }
                    HdLotteryDrawingDialog.this.tvTime_1.setText((CharSequence) formatCountTime.get(0));
                    HdLotteryDrawingDialog.this.tvTime_2.setText((CharSequence) formatCountTime.get(1));
                    HdLotteryDrawingDialog.this.tvTime_3.setText((CharSequence) formatCountTime.get(2));
                    HdLotteryDrawingDialog.this.tvTime_4.setText((CharSequence) formatCountTime.get(3));
                }
            }).m16188d(new AbstractC17767a() { // from class: com.tomatolive.library.ui.view.dialog.HdLotteryDrawingDialog.7
                @Override // io.reactivex.p468c.AbstractC17767a
                public void run() throws Exception {
                    HdLotteryDrawingDialog.this.onStartTimerLotteryEnd();
                }
            }).m16494M();
        }
    }

    private String getConditionTips(String str) {
        String[] stringArray = this.mContext.getResources().getStringArray(C14375R.array.fq_hd_lottery_scope);
        return TextUtils.equals("1", str) ? stringArray[1] : stringArray[0];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<String> formatCountTime(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(String.valueOf(str.charAt(0)));
            arrayList.add(String.valueOf(str.charAt(1)));
            arrayList.add(String.valueOf(str.charAt(2)));
            arrayList.add(String.valueOf(str.charAt(3)));
            return arrayList;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String secondToMinutesString(long j) {
        StringBuilder sb = new StringBuilder();
        Formatter formatter = new Formatter(sb, Locale.getDefault());
        sb.setLength(0);
        return formatter.format("%02d%02d", Long.valueOf(j / 60), Long.valueOf(j % 60)).toString();
    }

    private void sendLotteryOpenRequest(final boolean z) {
        if (!TextUtils.isEmpty(this.liveDrawRecordId)) {
            ApiRetrofit.getInstance().getApiService().getEndLiveDrawInfoService(new RequestParams().getEndLiveDrawInfoParams(this.liveDrawRecordId)).m15073u(new ServerResultFunction<HdDrawEndEntity>() { // from class: com.tomatolive.library.ui.view.dialog.HdLotteryDrawingDialog.11
            }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<HdDrawEndEntity>() { // from class: com.tomatolive.library.ui.view.dialog.HdLotteryDrawingDialog.10
                @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
                public void onSubscribe(AbstractC17789b bVar) {
                    super.onSubscribe(bVar);
                }

                public void accept(HdDrawEndEntity hdDrawEndEntity) {
                    if (hdDrawEndEntity != null) {
                        HdLotteryDrawingDialog.this.tvWinnersName.setText(HdLotteryDrawingDialog.this.mContext.getString(C14375R.string.fq_hd_lottery_winners, hdDrawEndEntity.getWinningUserNum()));
                        HdLotteryDrawingDialog.this.showContentView(hdDrawEndEntity.isOneselfWinning() ? 4 : 3);
                        HdLotteryDrawingDialog.this.winningRecordId = hdDrawEndEntity.getWinningRecordId();
                        HdLotteryDrawingDialog.this.hdWinningNamesAdapter.setNewData(hdDrawEndEntity.winningUserList);
                        if ((HdLotteryDrawingDialog.this.getParticipateCount() > 0 || hdDrawEndEntity.isOneselfWinning()) && z) {
                            HdLotteryDrawingDialog.this.show();
                        }
                        HdLotteryDrawingDialog.this.setParticipateCount(0);
                    }
                }

                @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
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
            this.svgaParser = new C11180g(this.mContext);
            this.svgaParser.m34353a(ConstantUtils.HD_LOTTERY_DRAWING_PATH, new C11180g.AbstractC11184c() { // from class: com.tomatolive.library.ui.view.dialog.HdLotteryDrawingDialog.12
                @Override // com.opensource.svgaplayer.C11180g.AbstractC11184c
                public void onError() {
                }

                @Override // com.opensource.svgaplayer.C11180g.AbstractC11184c
                public void onComplete(C11190i iVar) {
                    if (HdLotteryDrawingDialog.this.ivOpenAnim != null) {
                        HdLotteryDrawingDialog.this.ivOpenAnim.setVisibility(0);
                        HdLotteryDrawingDialog.this.ivOpenAnim.setImageDrawable(new C11166e(iVar));
                        HdLotteryDrawingDialog.this.ivOpenAnim.m34533b();
                    }
                }
            });
        }
    }

    private void stopOpenAnim() {
        if (this.ivOpenAnim.m34542a()) {
            this.ivOpenAnim.m34531d();
        }
    }

    private void countdownDispose() {
        AbstractC17789b bVar = this.mCountdownDisposable;
        if (bVar != null && !bVar.isDisposed()) {
            this.mCountdownDisposable.dispose();
        }
    }

    private void timerDispose() {
        AbstractC17789b bVar = this.timerDisposable;
        if (bVar != null && !bVar.isDisposed()) {
            this.timerDisposable.dispose();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendDescRequest() {
        ApiRetrofit.getInstance().getApiService().getAppParamConfigService(new RequestParams().getCodeParams(ConstantUtils.APP_PARAM_HD_LOTTERY_RULE)).m15073u(new ServerResultFunction<PopularCardEntity>() { // from class: com.tomatolive.library.ui.view.dialog.HdLotteryDrawingDialog.14
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<PopularCardEntity>() { // from class: com.tomatolive.library.ui.view.dialog.HdLotteryDrawingDialog.13
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
            }

            public void accept(PopularCardEntity popularCardEntity) {
                if (popularCardEntity != null) {
                    HdLotteryDrawingDialog.this.webView.loadDataWithBaseURL(null, popularCardEntity.value, "text/html", "UTF-8", null);
                }
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
                super.onError(th);
            }
        });
    }

    private void showOpenAnim() {
        showContentView(2);
        initOpenAnim();
        if (this.svgaParser != null && !this.ivOpenAnim.m34542a()) {
            this.ivOpenAnim.m34533b();
        }
    }

    private GiftDownloadItemEntity getGiftDownloadItemEntity(String str, String str2, String str3, String str4, String str5) {
        GiftDownloadItemEntity giftDownloadItemEntity = new GiftDownloadItemEntity();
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
        GiftItemEntity giftItemEntity;
        if (!TextUtils.isEmpty(this.markId) && (giftItemEntity = GiftDownLoadManager.getInstance().getGiftItemEntity(this.markId)) != null) {
            this.tvPriceTips.setText(this.mContext.getString(C14375R.string.fq_hd_gift_price_tips, giftItemEntity.name + ("x" + this.giftNum), AppUtils.formatMoneyUnitStr(this.mContext, giftItemEntity.price, false)));
            GlideUtils.loadAvatar(this.mContext, this.ivGiftImg, giftItemEntity.imgurl, C14375R.C14377drawable.fq_ic_gift_default);
            this.downloadItemEntity.price = giftItemEntity.price;
        }
    }

    public void setParticipateCount(int i) {
        this.participateCount.set(i);
        this.tvPartCount.setVisibility(getParticipateCount() > 0 ? 0 : 8);
        this.tvPartCount.setText(this.mContext.getString(C14375R.string.fq_hd_lottery_part_count, String.valueOf(this.participateCount.get())));
    }

    public int getParticipateCount() {
        return this.participateCount.get();
    }
}
