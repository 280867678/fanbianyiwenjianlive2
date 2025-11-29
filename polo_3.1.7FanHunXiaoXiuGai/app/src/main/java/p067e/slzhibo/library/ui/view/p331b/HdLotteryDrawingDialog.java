package p067e.slzhibo.library.ui.view.p331b;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.support.annotation.DrawableRes;
import android.support.annotation.NonNull;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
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
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.GiftItemEntity;
import com.slzhibo.library.model.H5WebDataEntity;
import com.slzhibo.library.model.HdDrawEndEntity;
import com.slzhibo.library.ui.activity.mylive.AwardDetailActivity;
import com.slzhibo.library.ui.activity.mylive.AwardHistoryActivity;
import com.slzhibo.library.ui.adapter.HdWinningNamesAdapter;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.ui.view.emptyview.HdWinningEmptyView;
import com.slzhibo.library.ui.view.widget.Html5WebView;
import com.slzhibo.library.ui.view.widget.svga.SVGAImageView;
import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.ui.view.widget.svga.SVGAVideoEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p067e.slzhibo.library.download.GiftDownLoadManager;
import p067e.slzhibo.library.ui.p325d.OnHdLotteryCallback;
import p067e.slzhibo.library.ui.view.p331b.p333c4.BaseGeneralDialog;
import p067e.slzhibo.library.ui.view.widget.p357b0.SVGADrawable;
import p067e.slzhibo.library.utils.AnimUtils;
import p067e.slzhibo.library.utils.RxViewUtils;
import io1.reactivex.Flowable;
import io1.reactivex.Observable;
import io1.reactivex.Observer;
import io1.reactivex.functions.Action;
import io1.reactivex.functions.Consumer;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.Disposable;
import org1.p534b.AbstractC6273c;

/* renamed from: e.t.a.h.f.b.z3 */
/* loaded from: classes2.dex */
public class HdLotteryDrawingDialog extends BaseGeneralDialog {

    /* renamed from: A */
    public TextView f18817A;

    /* renamed from: B */
    public TextView f18818B;

    /* renamed from: C */
    public RecyclerView f18819C;

    /* renamed from: D */
    public LinearLayout f18820D;

    /* renamed from: E */
    public Html5WebView f18821E;

    /* renamed from: F */
    public LinearLayout f18822F;

    /* renamed from: G */
    public SVGAImageView f18823G;

    /* renamed from: H */
    public SVGAParser f18824H;

    /* renamed from: J */
    public Disposable f18826J;

    /* renamed from: K */
    public Disposable f18827K;

    /* renamed from: O */
    public HdWinningNamesAdapter f18831O;

    /* renamed from: P */
    public String f18832P;

    /* renamed from: Q */
    public String f18833Q;

    /* renamed from: R */
    public String f18834R;

    /* renamed from: S */
    public String f18835S;

    /* renamed from: U */
    public String f18837U;

    /* renamed from: V */
    public GiftDownloadItemEntity f18838V;

    /* renamed from: X */
    public OnHdLotteryCallback f18840X;

    /* renamed from: f */
    public LinearLayout f18841f;

    /* renamed from: g */
    public TextView f18842g;

    /* renamed from: h */
    public TextView f18843h;

    /* renamed from: i */
    public TextView f18844i;

    /* renamed from: j */
    public TextView f18845j;

    /* renamed from: k */
    public TextView f18846k;

    /* renamed from: l */
    public TextView f18847l;

    /* renamed from: m */
    public ImageView f18848m;

    /* renamed from: n */
    public TextView f18849n;

    /* renamed from: o */
    public TextView f18850o;

    /* renamed from: p */
    public TextView f18851p;

    /* renamed from: q */
    public ImageView f18852q;

    /* renamed from: r */
    public ImageView f18853r;

    /* renamed from: s */
    public ImageView f18854s;

    /* renamed from: t */
    public ImageView f18855t;

    /* renamed from: u */
    public ImageView f18856u;

    /* renamed from: v */
    public LinearLayout f18857v;

    /* renamed from: w */
    public LinearLayout f18858w;

    /* renamed from: x */
    public LinearLayout f18859x;

    /* renamed from: y */
    public TextView f18860y;

    /* renamed from: z */
    public TextView f18861z;

    /* renamed from: I */
    public int f18825I = 1;

    /* renamed from: L */
    public long f18828L = 0;

    /* renamed from: M */
    public volatile boolean f18829M = false;

    /* renamed from: N */
    public boolean f18830N = false;

    /* renamed from: T */
    public String f18836T = "";

    /* renamed from: W */
    public AtomicInteger f18839W = new AtomicInteger(0);

    /* compiled from: HdLotteryDrawingDialog.java */
    /* renamed from: e.t.a.h.f.b.z3$a */
    /* loaded from: classes2.dex */
    public class C5743a extends ServerResultFunction<HdDrawEndEntity> {
        public C5743a(HdLotteryDrawingDialog z3Var) {
        }
    }

    /* compiled from: HdLotteryDrawingDialog.java */
    /* renamed from: e.t.a.h.f.b.z3$b */
    /* loaded from: classes2.dex */
    public class C5744b implements SVGAParser.AbstractC3036c {
        public C5744b() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
        /* renamed from: a */
        public void mo1607a() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
        /* renamed from: a */
        public void mo1606a(SVGAVideoEntity sVGAVideoEntity) {
            if (HdLotteryDrawingDialog.this.f18823G != null) {
                HdLotteryDrawingDialog.this.f18823G.setClearsAfterDetached(false);
                HdLotteryDrawingDialog.this.f18823G.setVisibility(0);
                HdLotteryDrawingDialog.this.f18823G.setImageDrawable(new SVGADrawable(sVGAVideoEntity));
                HdLotteryDrawingDialog.this.f18823G.m13368e();
            }
        }
    }

    /* compiled from: HdLotteryDrawingDialog.java */
    /* renamed from: e.t.a.h.f.b.z3$c */
    /* loaded from: classes2.dex */
    public class C5745c extends SimpleRxObserver<H5WebDataEntity> {
        public C5745c(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(H5WebDataEntity h5WebDataEntity) {
            if (h5WebDataEntity != null) {
                HdLotteryDrawingDialog.this.f18821E.m14372a(h5WebDataEntity.value);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* compiled from: HdLotteryDrawingDialog.java */
    /* renamed from: e.t.a.h.f.b.z3$d */
    /* loaded from: classes2.dex */
    public class C5746d extends ServerResultFunction<H5WebDataEntity> {
        public C5746d(HdLotteryDrawingDialog z3Var) {
        }
    }

    /* compiled from: HdLotteryDrawingDialog.java */
    /* renamed from: e.t.a.h.f.b.z3$e */
    /* loaded from: classes2.dex */
    public class C5747e extends ClickableSpan {
        public C5747e() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View view) {
            if (!TextUtils.isEmpty(HdLotteryDrawingDialog.this.f18834R)) {
                Intent intent = new Intent(HdLotteryDrawingDialog.this.f18647b, AwardDetailActivity.class);
                intent.putExtra(ConstantUtils.RESULT_ITEM, HdLotteryDrawingDialog.this.f18835S);
                intent.putExtra(ConstantUtils.RESULT_ID, HdLotteryDrawingDialog.this.f18834R);
                intent.putExtra(ConstantUtils.RESULT_FLAG, true);
                HdLotteryDrawingDialog.this.f18647b.startActivity(intent);
                return;
            }
            Intent intent2 = new Intent(HdLotteryDrawingDialog.this.f18647b, AwardHistoryActivity.class);
            intent2.putExtra(ConstantUtils.RESULT_FLAG, true);
            HdLotteryDrawingDialog.this.f18647b.startActivity(intent2);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setColor(Color.parseColor("#FFD713"));
            textPaint.setUnderlineText(true);
        }
    }

    /* compiled from: HdLotteryDrawingDialog.java */
    /* renamed from: e.t.a.h.f.b.z3$f */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC5748f implements View.OnClickListener {
        public View$OnClickListenerC5748f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HdLotteryDrawingDialog.this.m3378b(5);
            HdLotteryDrawingDialog.this.m3339v();
        }
    }

    /* compiled from: HdLotteryDrawingDialog.java */
    /* renamed from: e.t.a.h.f.b.z3$g */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC5749g implements View.OnClickListener {
        public View$OnClickListenerC5749g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HdLotteryDrawingDialog.this.m3378b(1);
        }
    }

    /* compiled from: HdLotteryDrawingDialog.java */
    /* renamed from: e.t.a.h.f.b.z3$h */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC5750h implements View.OnClickListener {
        public View$OnClickListenerC5750h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HdLotteryDrawingDialog.this.dismiss();
        }
    }

    /* compiled from: HdLotteryDrawingDialog.java */
    /* renamed from: e.t.a.h.f.b.z3$i */
    /* loaded from: classes2.dex */
    public class C5751i implements Consumer<Long> {
        public C5751i() {
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            if (!HdLotteryDrawingDialog.this.f18829M) {
                HdLotteryDrawingDialog.this.m3343s();
            }
        }
    }

    /* compiled from: HdLotteryDrawingDialog.java */
    /* renamed from: e.t.a.h.f.b.z3$j */
    /* loaded from: classes2.dex */
    public class C5752j implements Action {
        public C5752j() {
        }

        @Override // p481f.p482a.p483a0.Action
        public void run() throws Exception {
            HdLotteryDrawingDialog.this.m3340u();
        }
    }

    /* compiled from: HdLotteryDrawingDialog.java */
    /* renamed from: e.t.a.h.f.b.z3$k */
    /* loaded from: classes2.dex */
    public class C5753k implements Consumer<Long> {
        public C5753k() {
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            List a = HdLotteryDrawingDialog.this.m3381a(HdLotteryDrawingDialog.this.m3387a(HdLotteryDrawingDialog.this.f18828L - l.longValue()));
            if (a == null || a.isEmpty()) {
                HdLotteryDrawingDialog.this.f18843h.setText("0");
                HdLotteryDrawingDialog.this.f18844i.setText("0");
                HdLotteryDrawingDialog.this.f18845j.setText("0");
                HdLotteryDrawingDialog.this.f18846k.setText("0");
                return;
            }
            HdLotteryDrawingDialog.this.f18843h.setText((CharSequence) a.get(0));
            HdLotteryDrawingDialog.this.f18844i.setText((CharSequence) a.get(1));
            HdLotteryDrawingDialog.this.f18845j.setText((CharSequence) a.get(2));
            HdLotteryDrawingDialog.this.f18846k.setText((CharSequence) a.get(3));
        }
    }

    /* compiled from: HdLotteryDrawingDialog.java */
    /* renamed from: e.t.a.h.f.b.z3$l */
    /* loaded from: classes2.dex */
    public class C5754l implements Consumer<AbstractC6273c> {
        public C5754l(HdLotteryDrawingDialog z3Var) {
        }

        /* renamed from: a */
        public void accept(AbstractC6273c cVar) throws Exception {
        }
    }

    /* compiled from: HdLotteryDrawingDialog.java */
    /* renamed from: e.t.a.h.f.b.z3$m */
    /* loaded from: classes2.dex */
    public class C5755m extends SimpleRxObserver<HdDrawEndEntity> {

        /* renamed from: b */
        public final /* synthetic */ boolean f18871b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5755m(Context context, boolean z) {
            super(context);
            this.f18871b = z;
        }

        /* renamed from: a */
        public void accept(HdDrawEndEntity hdDrawEndEntity) {
            if (hdDrawEndEntity != null) {
                HdLotteryDrawingDialog.this.f18818B.setText(HdLotteryDrawingDialog.this.f18647b.getString(R$string.fq_hd_lottery_winners, hdDrawEndEntity.getWinningUserNum()));
                HdLotteryDrawingDialog.this.m3378b(hdDrawEndEntity.isOneselfWinning() ? 4 : 3);
                HdLotteryDrawingDialog.this.f18834R = hdDrawEndEntity.getWinningRecordId();
                HdLotteryDrawingDialog.this.f18831O.setNewData(hdDrawEndEntity.winningUserList);
                if ((HdLotteryDrawingDialog.this.m3351o() > 0 || hdDrawEndEntity.isOneselfWinning()) && this.f18871b) {
                    HdLotteryDrawingDialog.this.show();
                }
                HdLotteryDrawingDialog.this.m3388a(0);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            if (HdLotteryDrawingDialog.this.f18840X != null) {
                HdLotteryDrawingDialog.this.dismiss();
                HdLotteryDrawingDialog.this.f18840X.mo4261a();
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
        }
    }

    public HdLotteryDrawingDialog(@NonNull Context context, int i, OnHdLotteryCallback eVar) {
        super(context, i);
        this.f18840X = eVar;
    }

    /* renamed from: A */
    public void m3389A() {
        GiftItemEntity b;
        if (!TextUtils.isEmpty(this.f18836T) && (b = GiftDownLoadManager.m4388g().m4400b(this.f18836T)) != null) {
            TextView textView = this.f18849n;
            Context context = this.f18647b;
            textView.setText(context.getString(R$string.fq_hd_gift_price_tips, b.name + ("x" + this.f18837U), AppUtils.formatMoneyUnitStr(context, b.price, false)));
            GlideUtils.loadAvatar(this.f18647b, this.f18848m, b.imgurl, R$drawable.fq_ic_gift_default);
            this.f18838V.price = b.price;
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p331b.p333c4.BaseGeneralDialog
    /* renamed from: d */
    public int mo3370d() {
        return 17;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p331b.p333c4.BaseGeneralDialog
    /* renamed from: g */
    public double mo3364g() {
        return 0.72d;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p331b.p333c4.BaseGeneralDialog, android.app.Dialog
    public void show() {
        super.show();
        if (this.f18830N && this.f18825I == 1) {
            m3378b(1);
        }
    }

    /* renamed from: t */
    public void m3341t() {
        m3355m();
        m3335z();
        m3336y();
        this.f18829M = false;
        this.f18832P = "";
        this.f18839W.set(0);
    }

    /* renamed from: u */
    public void m3340u() {
        if (!this.f18829M) {
            m3338w();
            this.f18827K = Observable.m477e(10L, TimeUnit.SECONDS).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m494b(new C5751i());
        }
    }

    /* renamed from: v */
    public final void m3339v() {
        ApiRetrofit.getInstance().getApiService().getAppParamConfigService(new RequestParams().getCodeParams(ConstantUtils.APP_PARAM_HD_LOTTERY_RULE)).m484c(new C5746d(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5745c(this.f18647b));
    }

    /* renamed from: w */
    public final void m3338w() {
        m3378b(2);
        m3349p();
        if (this.f18824H != null && !this.f18823G.m13371c()) {
            this.f18823G.m13368e();
        }
    }

    /* renamed from: x */
    public final void m3337x() {
        if (this.f18828L > 0) {
            m3355m();
            this.f18826J = Flowable.m577a(0L, this.f18828L + 1, 0L, 1L, TimeUnit.SECONDS).m563a(AndroidSchedulers.m453a()).m557b(new C5754l(this)).m570a(new C5753k()).m571a(new C5752j()).m553d();
        }
    }

    /* renamed from: y */
    public final void m3336y() {
        if (this.f18823G.m13371c()) {
            this.f18823G.m13367f();
        }
    }

    /* renamed from: z */
    public final void m3335z() {
        Disposable bVar = this.f18827K;
        if (bVar != null && !bVar.isDisposed()) {
            this.f18827K.dispose();
        }
    }

    /* renamed from: c */
    public void m3373c(int i) {
        this.f18839W.addAndGet(i);
        this.f18851p.setVisibility(m3351o() > 0 ? 0 : 8);
        this.f18851p.setText(this.f18647b.getString(R$string.fq_hd_lottery_part_count, String.valueOf(this.f18839W.get())));
    }

    /* renamed from: d */
    public void m3368d(String str) {
        this.f18832P = str;
        m3340u();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p331b.p333c4.BaseGeneralDialog
    /* renamed from: f */
    public int mo3366f() {
        return R$layout.fq_dialog_hd_lottery_drawing;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p331b.p333c4.BaseGeneralDialog
    /* renamed from: h */
    public void mo3362h() {
        super.mo3362h();
        this.f18852q.setOnClickListener(new View$OnClickListenerC5748f());
        findViewById(R$id.iv_back).setOnClickListener(new View$OnClickListenerC5749g());
        this.f18855t.setOnClickListener(new View$OnClickListenerC5750h());
        RxViewUtils.m1121a().m1120a(this.f18857v, 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.f.b.f1
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                HdLotteryDrawingDialog.this.m3382a(obj);
            }
        });
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p331b.p333c4.BaseGeneralDialog
    /* renamed from: j */
    public void mo3359j() {
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R$id.rl_content_bg);
        this.f18841f = (LinearLayout) findViewById(R$id.ll_drawing_bg);
        this.f18842g = (TextView) findViewById(R$id.tv_prize_tips);
        this.f18843h = (TextView) findViewById(R$id.tv_time_1);
        this.f18844i = (TextView) findViewById(R$id.tv_time_2);
        this.f18845j = (TextView) findViewById(R$id.tv_time_3);
        this.f18846k = (TextView) findViewById(R$id.tv_time_4);
        this.f18847l = (TextView) findViewById(R$id.tv_condition_tips);
        this.f18848m = (ImageView) findViewById(R$id.iv_gift_img);
        this.f18849n = (TextView) findViewById(R$id.tv_price_tips);
        this.f18851p = (TextView) findViewById(R$id.tv_now_join);
        this.f18852q = (ImageView) findViewById(R$id.iv_rule);
        this.f18853r = (ImageView) findViewById(R$id.iv_lottery_gift);
        this.f18854s = (ImageView) findViewById(R$id.iv_lottery_draw);
        this.f18850o = (TextView) findViewById(R$id.tv_gift_num);
        this.f18855t = (ImageView) findViewById(R$id.iv_close);
        this.f18856u = (ImageView) findViewById(R$id.iv_flower);
        this.f18857v = (LinearLayout) findViewById(R$id.ll_now_join_bg);
        this.f18858w = (LinearLayout) findViewById(R$id.ll_draw_end_bg);
        this.f18859x = (LinearLayout) findViewById(R$id.ll_has_won_bg);
        this.f18860y = (TextView) findViewById(R$id.tv_winning_pws_tips);
        this.f18861z = (TextView) findViewById(R$id.tv_no_winning_tips);
        this.f18817A = (TextView) findViewById(R$id.tv_address);
        this.f18818B = (TextView) findViewById(R$id.tv_winners_name);
        this.f18819C = (RecyclerView) findViewById(R$id.rv_winning_names);
        this.f18820D = (LinearLayout) findViewById(R$id.ll_rule_bg);
        this.f18821E = (Html5WebView) findViewById(R$id.web_view);
        this.f18822F = (LinearLayout) findViewById(R$id.ll_draw_open_bg);
        this.f18823G = (SVGAImageView) findViewById(R$id.iv_open_anim);
        this.f18821E.getSettings().setLoadWithOverviewMode(false);
        this.f18821E.getSettings().setUseWideViewPort(false);
        m3347q();
        String string = this.f18647b.getString(R$string.fq_hd_now_write_address);
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new C5747e(), 2, string.length() - 2, 33);
        this.f18817A.setText(spannableString);
        this.f18817A.setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* renamed from: m */
    public final void m3355m() {
        Disposable bVar = this.f18826J;
        if (bVar != null && !bVar.isDisposed()) {
            this.f18826J.dispose();
        }
    }

    @DrawableRes
    /* renamed from: n */
    public final int m3353n() {
        int i = this.f18825I;
        if (i == 2) {
            return R$drawable.fq_ic_hd_lottery_draw_open;
        }
        if (i == 3) {
            return R$drawable.fq_ic_hd_lottery_draw_over;
        }
        if (i != 4) {
            return R$drawable.fq_ic_hd_lottery_draw_over;
        }
        return R$drawable.fq_ic_hd_lottery_draw_winning;
    }

    /* renamed from: o */
    public int m3351o() {
        return this.f18839W.get();
    }

    /* renamed from: p */
    public final void m3349p() {
        if (this.f18824H == null) {
            this.f18824H = new SVGAParser(this.f18647b);
            this.f18824H.m13346b(ConstantUtils.HD_LOTTERY_DRAWING_PATH, new C5744b());
        }
    }

    /* renamed from: q */
    public final void m3347q() {
        this.f18831O = new HdWinningNamesAdapter(R$layout.fq_item_grid_hd_winning_names);
        this.f18819C.setLayoutManager(new LinearLayoutManager(this.f18647b));
        this.f18819C.addItemDecoration(new RVDividerLinear(this.f18647b, R$color.fq_colorWhite, 10.0f));
        this.f18819C.setAdapter(this.f18831O);
        this.f18831O.bindToRecyclerView(this.f18819C);
        this.f18831O.setEmptyView(new HdWinningEmptyView(this.f18647b));
    }

    /* renamed from: r */
    public final boolean m3345r() {
        int i = this.f18825I;
        return i == 3 || i == 4 || i == 2;
    }

    /* renamed from: s */
    public void m3343s() {
        this.f18829M = true;
        this.f18830N = false;
        m3355m();
        m3335z();
        m3374b(true);
    }

    /* renamed from: b */
    public final void m3378b(int i) {
        this.f18825I = i;
        int i2 = 4;
        this.f18841f.setVisibility(i == 1 ? 0 : 4);
        this.f18822F.setVisibility(i == 2 ? 0 : 4);
        this.f18858w.setVisibility((i == 3 || i == 4) ? 0 : 4);
        this.f18820D.setVisibility(i == 5 ? 0 : 4);
        this.f18852q.setVisibility(i == 1 ? 0 : 4);
        this.f18856u.setVisibility(i != 4 ? 0 : 4);
        this.f18859x.setVisibility(i == 4 ? 0 : 4);
        this.f18860y.setVisibility(i == 4 ? 0 : 4);
        TextView textView = this.f18861z;
        if (i == 3) {
            i2 = 0;
        }
        textView.setVisibility(i2);
        int i3 = 8;
        this.f18853r.setVisibility(i == 1 ? 0 : 8);
        this.f18854s.setVisibility(m3345r() ? 0 : 8);
        ImageView imageView = this.f18855t;
        if (m3345r()) {
            i3 = 0;
        }
        imageView.setVisibility(i3);
        this.f18854s.setImageResource(m3353n());
        if (i != 2) {
            m3336y();
        }
        if (this.f18825I == 1) {
            this.f18830N = false;
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m3382a(Object obj) {
        OnHdLotteryCallback eVar = this.f18840X;
        if (eVar != null) {
            eVar.mo4260a(this.f18838V, this.f18833Q);
            AnimUtils.m1589c(this.f18857v);
        }
    }

    /* renamed from: c */
    public void m3371c(String str) {
        this.f18829M = true;
        this.f18830N = false;
        this.f18832P = str;
        m3374b(false);
    }

    /* renamed from: a */
    public void m3379a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, long j, String str10, int i) {
        this.f18828L = j;
        this.f18838V = m3380a(str5, str6, str7, str8, str9);
        this.f18833Q = str4;
        this.f18829M = false;
        this.f18832P = str;
        this.f18835S = str10;
        this.f18836T = str5;
        this.f18837U = str6;
        m3388a(i);
        m3337x();
        this.f18842g.setText(Html.fromHtml(this.f18647b.getString(R$string.fq_hd_winning_prize, str2, str3)));
        this.f18847l.setText(this.f18647b.getString(R$string.fq_hd_lottery_condition_tips, m3375b(str4)));
        String str11 = "x" + str6;
        String str12 = str7 + str11;
        this.f18850o.setText(str11);
        TextView textView = this.f18849n;
        Context context = this.f18647b;
        textView.setText(context.getString(R$string.fq_hd_gift_price_tips, str12, AppUtils.formatMoneyUnitStr(context, str8, false)));
        GlideUtils.loadAvatar(this.f18647b, this.f18848m, str9, R$drawable.fq_ic_gift_default);
        int i2 = this.f18825I;
        if (i2 == 3 || i2 == 4) {
            m3388a(0);
            this.f18830N = true;
            this.f18825I = 1;
            return;
        }
        m3378b(1);
    }

    /* renamed from: b */
    public final String m3375b(String str) {
        String[] stringArray = this.f18647b.getResources().getStringArray(R$array.fq_hd_lottery_scope);
        return TextUtils.equals("1", str) ? stringArray[1] : stringArray[0];
    }

    /* renamed from: b */
    public final void m3374b(boolean z) {
        if (!TextUtils.isEmpty(this.f18832P)) {
            ApiRetrofit.getInstance().getApiService().getEndLiveDrawInfoService(new RequestParams().getEndLiveDrawInfoParams(this.f18832P)).m484c(new C5743a(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5755m(this.f18647b, z));
        }
    }

    /* renamed from: a */
    public final List<String> m3381a(String str) {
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

    /* renamed from: a */
    public final String m3387a(long j) {
        StringBuilder sb = new StringBuilder();
        Formatter formatter = new Formatter(sb, Locale.getDefault());
        sb.setLength(0);
        return formatter.format("%02d%02d", Long.valueOf(j / 60), Long.valueOf(j % 60)).toString();
    }

    /* renamed from: a */
    public final GiftDownloadItemEntity m3380a(String str, String str2, String str3, String str4, String str5) {
        GiftDownloadItemEntity giftDownloadItemEntity = new GiftDownloadItemEntity();
        giftDownloadItemEntity.markId = str;
        giftDownloadItemEntity.price = str4;
        giftDownloadItemEntity.giftCostType = "1";
        giftDownloadItemEntity.giftNum = str2;
        giftDownloadItemEntity.name = str3;
        giftDownloadItemEntity.imgurl = str5;
        return giftDownloadItemEntity;
    }

    /* renamed from: a */
    public void m3388a(int i) {
        this.f18839W.set(i);
        this.f18851p.setVisibility(m3351o() > 0 ? 0 : 8);
        this.f18851p.setText(this.f18647b.getString(R$string.fq_hd_lottery_part_count, String.valueOf(this.f18839W.get())));
    }
}
