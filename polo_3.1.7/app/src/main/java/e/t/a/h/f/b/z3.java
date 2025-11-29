package e.t.a.h.f.b;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.support.annotation.DrawableRes;
import android.support.annotation.NonNull;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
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
import e.t.a.i.v;
import f.a.r;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: HdLotteryDrawingDialog.java */
/* loaded from: classes2.dex */
public class z3 extends e.t.a.h.f.b.c4.e {
    public TextView A;
    public TextView B;
    public RecyclerView C;
    public LinearLayout D;
    public Html5WebView E;
    public LinearLayout F;
    public SVGAImageView G;
    public SVGAParser H;
    public f.a.y.b J;
    public f.a.y.b K;
    public HdWinningNamesAdapter O;
    public String P;
    public String Q;
    public String R;
    public String S;
    public String U;
    public GiftDownloadItemEntity V;
    public e.t.a.h.d.e X;

    /* renamed from: f  reason: collision with root package name */
    public LinearLayout f12986f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f12987g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f12988h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f12989i;
    public TextView j;
    public TextView k;
    public TextView l;
    public ImageView m;
    public TextView n;
    public TextView o;
    public TextView p;
    public ImageView q;
    public ImageView r;
    public ImageView s;
    public ImageView t;
    public ImageView u;
    public LinearLayout v;
    public LinearLayout w;
    public LinearLayout x;
    public TextView y;
    public TextView z;
    public int I = 1;
    public long L = 0;
    public volatile boolean M = false;
    public boolean N = false;
    public String T = "";
    public AtomicInteger W = new AtomicInteger(0);

    /* compiled from: HdLotteryDrawingDialog.java */
    /* loaded from: classes2.dex */
    public class a extends ServerResultFunction<HdDrawEndEntity> {
        public a(z3 z3Var) {
        }
    }

    /* compiled from: HdLotteryDrawingDialog.java */
    /* loaded from: classes2.dex */
    public class b implements SVGAParser.c {
        public b() {
        }

        @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
        public void a() {
        }

        @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
        public void a(SVGAVideoEntity sVGAVideoEntity) {
            if (z3.this.G != null) {
                z3.this.G.setClearsAfterDetached(false);
                z3.this.G.setVisibility(0);
                z3.this.G.setImageDrawable(new e.t.a.h.f.k.b0.d(sVGAVideoEntity));
                z3.this.G.e();
            }
        }
    }

    /* compiled from: HdLotteryDrawingDialog.java */
    /* loaded from: classes2.dex */
    public class c extends SimpleRxObserver<H5WebDataEntity> {
        public c(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(H5WebDataEntity h5WebDataEntity) {
            if (h5WebDataEntity != null) {
                z3.this.E.a(h5WebDataEntity.value);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* compiled from: HdLotteryDrawingDialog.java */
    /* loaded from: classes2.dex */
    public class d extends ServerResultFunction<H5WebDataEntity> {
        public d(z3 z3Var) {
        }
    }

    /* compiled from: HdLotteryDrawingDialog.java */
    /* loaded from: classes2.dex */
    public class e extends ClickableSpan {
        public e() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View view) {
            if (!TextUtils.isEmpty(z3.this.R)) {
                Intent intent = new Intent(z3.this.f12829b, AwardDetailActivity.class);
                intent.putExtra(ConstantUtils.RESULT_ITEM, z3.this.S);
                intent.putExtra(ConstantUtils.RESULT_ID, z3.this.R);
                intent.putExtra(ConstantUtils.RESULT_FLAG, true);
                z3.this.f12829b.startActivity(intent);
                return;
            }
            Intent intent2 = new Intent(z3.this.f12829b, AwardHistoryActivity.class);
            intent2.putExtra(ConstantUtils.RESULT_FLAG, true);
            z3.this.f12829b.startActivity(intent2);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setColor(Color.parseColor("#FFD713"));
            textPaint.setUnderlineText(true);
        }
    }

    /* compiled from: HdLotteryDrawingDialog.java */
    /* loaded from: classes2.dex */
    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            z3.this.b(5);
            z3.this.v();
        }
    }

    /* compiled from: HdLotteryDrawingDialog.java */
    /* loaded from: classes2.dex */
    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            z3.this.b(1);
        }
    }

    /* compiled from: HdLotteryDrawingDialog.java */
    /* loaded from: classes2.dex */
    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            z3.this.dismiss();
        }
    }

    /* compiled from: HdLotteryDrawingDialog.java */
    /* loaded from: classes2.dex */
    public class i implements f.a.a0.e<Long> {
        public i() {
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            if (!z3.this.M) {
                z3.this.s();
            }
        }
    }

    /* compiled from: HdLotteryDrawingDialog.java */
    /* loaded from: classes2.dex */
    public class j implements f.a.a0.a {
        public j() {
        }

        @Override // f.a.a0.a
        public void run() throws Exception {
            z3.this.u();
        }
    }

    /* compiled from: HdLotteryDrawingDialog.java */
    /* loaded from: classes2.dex */
    public class k implements f.a.a0.e<Long> {
        public k() {
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            List a2 = z3.this.a(z3.this.a(z3.this.L - l.longValue()));
            if (a2 == null || a2.isEmpty()) {
                z3.this.f12988h.setText("0");
                z3.this.f12989i.setText("0");
                z3.this.j.setText("0");
                z3.this.k.setText("0");
                return;
            }
            z3.this.f12988h.setText((CharSequence) a2.get(0));
            z3.this.f12989i.setText((CharSequence) a2.get(1));
            z3.this.j.setText((CharSequence) a2.get(2));
            z3.this.k.setText((CharSequence) a2.get(3));
        }
    }

    /* compiled from: HdLotteryDrawingDialog.java */
    /* loaded from: classes2.dex */
    public class l implements f.a.a0.e<h.b.c> {
        public l(z3 z3Var) {
        }

        /* renamed from: a */
        public void accept(h.b.c cVar) throws Exception {
        }
    }

    /* compiled from: HdLotteryDrawingDialog.java */
    /* loaded from: classes2.dex */
    public class m extends SimpleRxObserver<HdDrawEndEntity> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ boolean f12999b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(Context context, boolean z) {
            super(context);
            this.f12999b = z;
        }

        /* renamed from: a */
        public void accept(HdDrawEndEntity hdDrawEndEntity) {
            if (hdDrawEndEntity != null) {
                z3.this.B.setText(z3.this.f12829b.getString(R$string.fq_hd_lottery_winners, hdDrawEndEntity.getWinningUserNum()));
                z3.this.b(hdDrawEndEntity.isOneselfWinning() ? 4 : 3);
                z3.this.R = hdDrawEndEntity.getWinningRecordId();
                z3.this.O.setNewData(hdDrawEndEntity.winningUserList);
                if ((z3.this.o() > 0 || hdDrawEndEntity.isOneselfWinning()) && this.f12999b) {
                    z3.this.show();
                }
                z3.this.a(0);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            if (z3.this.X != null) {
                z3.this.dismiss();
                z3.this.X.a();
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
        }
    }

    public z3(@NonNull Context context, int i2, e.t.a.h.d.e eVar) {
        super(context, i2);
        this.X = eVar;
    }

    public void A() {
        GiftItemEntity b2;
        if (!TextUtils.isEmpty(this.T) && (b2 = e.t.a.f.k.g().b(this.T)) != null) {
            TextView textView = this.n;
            Context context = this.f12829b;
            textView.setText(context.getString(R$string.fq_hd_gift_price_tips, b2.name + ("x" + this.U), AppUtils.formatMoneyUnitStr(context, b2.price, false)));
            GlideUtils.loadAvatar(this.f12829b, this.m, b2.imgurl, R$drawable.fq_ic_gift_default);
            this.V.price = b2.price;
        }
    }

    @Override // e.t.a.h.f.b.c4.e
    public int d() {
        return 17;
    }

    @Override // e.t.a.h.f.b.c4.e
    public double g() {
        return 0.72d;
    }

    @Override // e.t.a.h.f.b.c4.e, android.app.Dialog
    public void show() {
        super.show();
        if (this.N && this.I == 1) {
            b(1);
        }
    }

    public void t() {
        m();
        z();
        y();
        this.M = false;
        this.P = "";
        this.W.set(0);
    }

    public void u() {
        if (!this.M) {
            w();
            this.K = f.a.m.e(10L, TimeUnit.SECONDS).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).b(new i());
        }
    }

    public final void v() {
        ApiRetrofit.getInstance().getApiService().getAppParamConfigService(new RequestParams().getCodeParams(ConstantUtils.APP_PARAM_HD_LOTTERY_RULE)).c(new d(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new c(this.f12829b));
    }

    public final void w() {
        b(2);
        p();
        if (this.H != null && !this.G.c()) {
            this.G.e();
        }
    }

    public final void x() {
        if (this.L > 0) {
            m();
            this.J = f.a.f.a(0L, this.L + 1, 0L, 1L, TimeUnit.SECONDS).a(f.a.x.c.a.a()).b(new l(this)).a(new k()).a(new j()).d();
        }
    }

    public final void y() {
        if (this.G.c()) {
            this.G.f();
        }
    }

    public final void z() {
        f.a.y.b bVar = this.K;
        if (bVar != null && !bVar.isDisposed()) {
            this.K.dispose();
        }
    }

    public void c(int i2) {
        this.W.addAndGet(i2);
        this.p.setVisibility(o() > 0 ? 0 : 8);
        this.p.setText(this.f12829b.getString(R$string.fq_hd_lottery_part_count, String.valueOf(this.W.get())));
    }

    public void d(String str) {
        this.P = str;
        u();
    }

    @Override // e.t.a.h.f.b.c4.e
    public int f() {
        return R$layout.fq_dialog_hd_lottery_drawing;
    }

    @Override // e.t.a.h.f.b.c4.e
    public void h() {
        super.h();
        this.q.setOnClickListener(new f());
        findViewById(R$id.iv_back).setOnClickListener(new g());
        this.t.setOnClickListener(new h());
        v.a().a(this.v, 500, new v.c() { // from class: e.t.a.h.f.b.f1
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                z3.this.a(obj);
            }
        });
    }

    @Override // e.t.a.h.f.b.c4.e
    public void j() {
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R$id.rl_content_bg);
        this.f12986f = (LinearLayout) findViewById(R$id.ll_drawing_bg);
        this.f12987g = (TextView) findViewById(R$id.tv_prize_tips);
        this.f12988h = (TextView) findViewById(R$id.tv_time_1);
        this.f12989i = (TextView) findViewById(R$id.tv_time_2);
        this.j = (TextView) findViewById(R$id.tv_time_3);
        this.k = (TextView) findViewById(R$id.tv_time_4);
        this.l = (TextView) findViewById(R$id.tv_condition_tips);
        this.m = (ImageView) findViewById(R$id.iv_gift_img);
        this.n = (TextView) findViewById(R$id.tv_price_tips);
        this.p = (TextView) findViewById(R$id.tv_now_join);
        this.q = (ImageView) findViewById(R$id.iv_rule);
        this.r = (ImageView) findViewById(R$id.iv_lottery_gift);
        this.s = (ImageView) findViewById(R$id.iv_lottery_draw);
        this.o = (TextView) findViewById(R$id.tv_gift_num);
        this.t = (ImageView) findViewById(R$id.iv_close);
        this.u = (ImageView) findViewById(R$id.iv_flower);
        this.v = (LinearLayout) findViewById(R$id.ll_now_join_bg);
        this.w = (LinearLayout) findViewById(R$id.ll_draw_end_bg);
        this.x = (LinearLayout) findViewById(R$id.ll_has_won_bg);
        this.y = (TextView) findViewById(R$id.tv_winning_pws_tips);
        this.z = (TextView) findViewById(R$id.tv_no_winning_tips);
        this.A = (TextView) findViewById(R$id.tv_address);
        this.B = (TextView) findViewById(R$id.tv_winners_name);
        this.C = (RecyclerView) findViewById(R$id.rv_winning_names);
        this.D = (LinearLayout) findViewById(R$id.ll_rule_bg);
        this.E = (Html5WebView) findViewById(R$id.web_view);
        this.F = (LinearLayout) findViewById(R$id.ll_draw_open_bg);
        this.G = (SVGAImageView) findViewById(R$id.iv_open_anim);
        this.E.getSettings().setLoadWithOverviewMode(false);
        this.E.getSettings().setUseWideViewPort(false);
        q();
        String string = this.f12829b.getString(R$string.fq_hd_now_write_address);
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new e(), 2, string.length() - 2, 33);
        this.A.setText(spannableString);
        this.A.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public final void m() {
        f.a.y.b bVar = this.J;
        if (bVar != null && !bVar.isDisposed()) {
            this.J.dispose();
        }
    }

    @DrawableRes
    public final int n() {
        int i2 = this.I;
        if (i2 == 2) {
            return R$drawable.fq_ic_hd_lottery_draw_open;
        }
        if (i2 == 3) {
            return R$drawable.fq_ic_hd_lottery_draw_over;
        }
        if (i2 != 4) {
            return R$drawable.fq_ic_hd_lottery_draw_over;
        }
        return R$drawable.fq_ic_hd_lottery_draw_winning;
    }

    public int o() {
        return this.W.get();
    }

    public final void p() {
        if (this.H == null) {
            this.H = new SVGAParser(this.f12829b);
            this.H.b(ConstantUtils.HD_LOTTERY_DRAWING_PATH, new b());
        }
    }

    public final void q() {
        this.O = new HdWinningNamesAdapter(R$layout.fq_item_grid_hd_winning_names);
        this.C.setLayoutManager(new LinearLayoutManager(this.f12829b));
        this.C.addItemDecoration(new RVDividerLinear(this.f12829b, R$color.fq_colorWhite, 10.0f));
        this.C.setAdapter(this.O);
        this.O.bindToRecyclerView(this.C);
        this.O.setEmptyView(new HdWinningEmptyView(this.f12829b));
    }

    public final boolean r() {
        int i2 = this.I;
        return i2 == 3 || i2 == 4 || i2 == 2;
    }

    public void s() {
        this.M = true;
        this.N = false;
        m();
        z();
        b(true);
    }

    public final void b(int i2) {
        this.I = i2;
        int i3 = 4;
        this.f12986f.setVisibility(i2 == 1 ? 0 : 4);
        this.F.setVisibility(i2 == 2 ? 0 : 4);
        this.w.setVisibility((i2 == 3 || i2 == 4) ? 0 : 4);
        this.D.setVisibility(i2 == 5 ? 0 : 4);
        this.q.setVisibility(i2 == 1 ? 0 : 4);
        this.u.setVisibility(i2 != 4 ? 0 : 4);
        this.x.setVisibility(i2 == 4 ? 0 : 4);
        this.y.setVisibility(i2 == 4 ? 0 : 4);
        TextView textView = this.z;
        if (i2 == 3) {
            i3 = 0;
        }
        textView.setVisibility(i3);
        int i4 = 8;
        this.r.setVisibility(i2 == 1 ? 0 : 8);
        this.s.setVisibility(r() ? 0 : 8);
        ImageView imageView = this.t;
        if (r()) {
            i4 = 0;
        }
        imageView.setVisibility(i4);
        this.s.setImageResource(n());
        if (i2 != 2) {
            y();
        }
        if (this.I == 1) {
            this.N = false;
        }
    }

    public /* synthetic */ void a(Object obj) {
        e.t.a.h.d.e eVar = this.X;
        if (eVar != null) {
            eVar.a(this.V, this.Q);
            e.t.a.i.f.c(this.v);
        }
    }

    public void c(String str) {
        this.M = true;
        this.N = false;
        this.P = str;
        b(false);
    }

    public void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, long j2, String str10, int i2) {
        this.L = j2;
        this.V = a(str5, str6, str7, str8, str9);
        this.Q = str4;
        this.M = false;
        this.P = str;
        this.S = str10;
        this.T = str5;
        this.U = str6;
        a(i2);
        x();
        this.f12987g.setText(Html.fromHtml(this.f12829b.getString(R$string.fq_hd_winning_prize, str2, str3)));
        this.l.setText(this.f12829b.getString(R$string.fq_hd_lottery_condition_tips, b(str4)));
        String str11 = "x" + str6;
        String str12 = str7 + str11;
        this.o.setText(str11);
        TextView textView = this.n;
        Context context = this.f12829b;
        textView.setText(context.getString(R$string.fq_hd_gift_price_tips, str12, AppUtils.formatMoneyUnitStr(context, str8, false)));
        GlideUtils.loadAvatar(this.f12829b, this.m, str9, R$drawable.fq_ic_gift_default);
        int i3 = this.I;
        if (i3 == 3 || i3 == 4) {
            a(0);
            this.N = true;
            this.I = 1;
            return;
        }
        b(1);
    }

    public final String b(String str) {
        String[] stringArray = this.f12829b.getResources().getStringArray(R$array.fq_hd_lottery_scope);
        return TextUtils.equals("1", str) ? stringArray[1] : stringArray[0];
    }

    public final void b(boolean z) {
        if (!TextUtils.isEmpty(this.P)) {
            ApiRetrofit.getInstance().getApiService().getEndLiveDrawInfoService(new RequestParams().getEndLiveDrawInfoParams(this.P)).c(new a(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new m(this.f12829b, z));
        }
    }

    public final List<String> a(String str) {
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

    public final String a(long j2) {
        StringBuilder sb = new StringBuilder();
        Formatter formatter = new Formatter(sb, Locale.getDefault());
        sb.setLength(0);
        return formatter.format("%02d%02d", Long.valueOf(j2 / 60), Long.valueOf(j2 % 60)).toString();
    }

    public final GiftDownloadItemEntity a(String str, String str2, String str3, String str4, String str5) {
        GiftDownloadItemEntity giftDownloadItemEntity = new GiftDownloadItemEntity();
        giftDownloadItemEntity.markId = str;
        giftDownloadItemEntity.price = str4;
        giftDownloadItemEntity.giftCostType = "1";
        giftDownloadItemEntity.giftNum = str2;
        giftDownloadItemEntity.name = str3;
        giftDownloadItemEntity.imgurl = str5;
        return giftDownloadItemEntity;
    }

    public void a(int i2) {
        this.W.set(i2);
        this.p.setVisibility(o() > 0 ? 0 : 8);
        this.p.setText(this.f12829b.getString(R$string.fq_hd_lottery_part_count, String.valueOf(this.W.get())));
    }
}
