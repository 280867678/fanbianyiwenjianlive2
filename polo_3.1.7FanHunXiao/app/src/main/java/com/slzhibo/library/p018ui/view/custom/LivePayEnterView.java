package com.slzhibo.library.p018ui.view.custom;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.text.Html;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.p018ui.activity.home.WebViewActivity;
import com.slzhibo.library.p018ui.view.custom.LivePayEnterView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p067e.p099b.p100a.p102b.ToastUtils;
import p067e.p304t.p305a.p316h.p325d.OnPayLiveCallback;
import p067e.p304t.p305a.p432i.C5991i;
import p067e.p304t.p305a.p432i.RxViewUtils;
import p481f.p482a.Flowable;
import p481f.p482a.p483a0.Action;
import p481f.p482a.p483a0.Consumer;
import p481f.p482a.p504x.p506c.AndroidSchedulers;
import p481f.p482a.p507y.Disposable;
import p522h.p534b.AbstractC6273c;

/* renamed from: com.slzhibo.library.ui.view.custom.LivePayEnterView */
/* loaded from: classes2.dex */
public class LivePayEnterView extends RelativeLayout {

    /* renamed from: b */
    public TextView f6182b;

    /* renamed from: c */
    public TextView f6183c;

    /* renamed from: d */
    public TextView f6184d;

    /* renamed from: e */
    public TextView f6185e;

    /* renamed from: f */
    public TextView f6186f;

    /* renamed from: g */
    public TextView f6187g;

    /* renamed from: h */
    public TextView f6188h;

    /* renamed from: i */
    public TextView f6189i;

    /* renamed from: j */
    public long f6190j = 10;

    /* renamed from: k */
    public AtomicBoolean f6191k = new AtomicBoolean(false);

    /* renamed from: l */
    public Disposable f6192l;

    /* renamed from: m */
    public OnPayLiveCallback f6193m;

    /* renamed from: com.slzhibo.library.ui.view.custom.LivePayEnterView$a */
    /* loaded from: classes2.dex */
    public class C2349a implements RxViewUtils.AbstractC6055c {
        public C2349a() {
        }

        @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
        /* renamed from: a */
        public void mo1118a(Object obj) {
            if (LivePayEnterView.this.f6193m != null) {
                LivePayEnterView.this.f6193m.mo4245a(LivePayEnterView.this.f6184d);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LivePayEnterView$b */
    /* loaded from: classes2.dex */
    public class C2350b implements Action {
        public C2350b() {
        }

        @Override // p481f.p482a.p483a0.Action
        public void run() throws Exception {
            LivePayEnterView.this.m16284a(true);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LivePayEnterView$c */
    /* loaded from: classes2.dex */
    public class C2351c implements Consumer<Long> {

        /* renamed from: b */
        public final /* synthetic */ long f6196b;

        public C2351c(long j) {
            this.f6196b = j;
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            long longValue = this.f6196b - l.longValue();
            LivePayEnterView.this.f6190j = longValue;
            LivePayEnterView.this.f6183c.setText(LivePayEnterView.this.getContext().getString(R$string.fq_pay_exit_room_tips, String.valueOf(longValue)));
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LivePayEnterView$d */
    /* loaded from: classes2.dex */
    public class C2352d implements Consumer<AbstractC6273c> {
        public C2352d(LivePayEnterView livePayEnterView) {
        }

        /* renamed from: a */
        public void accept(AbstractC6273c cVar) throws Exception {
        }
    }

    public LivePayEnterView(Context context) {
        super(context);
        m16291a(context);
    }

    /* renamed from: d */
    public void m16279d() {
        m16293a();
        this.f6191k.set(false);
    }

    /* renamed from: e */
    public void m16278e() {
        this.f6191k.set(true);
        m16277f();
    }

    /* renamed from: f */
    public void m16277f() {
        if (this.f6191k.get()) {
            m16292a(this.f6190j);
        }
    }

    public void setOnPayLiveEnterCallback(OnPayLiveCallback jVar) {
        this.f6193m = jVar;
    }

    /* renamed from: b */
    public final void m16283b() {
        RxViewUtils.m1121a().m1120a(this.f6184d, 1000, new C2349a());
        this.f6183c.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.a.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LivePayEnterView.this.m16290a(view);
            }
        });
        RxViewUtils.m1121a().m1120a(this.f6185e, 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.f.a.e0
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                LivePayEnterView.this.m16286a(obj);
            }
        });
    }

    /* renamed from: c */
    public void m16281c() {
        if (this.f6191k.get()) {
            m16293a();
        }
    }

    /* renamed from: a */
    public final void m16291a(Context context) {
        setBackground(new ColorDrawable(Color.parseColor("#B8000000")));
        RelativeLayout.inflate(context, R$layout.fq_layout_pay_tickets_enter_view, this);
        this.f6182b = (TextView) findViewById(R$id.tv_tickets_price);
        this.f6183c = (TextView) findViewById(R$id.tv_exit);
        this.f6184d = (TextView) findViewById(R$id.tv_enter);
        this.f6186f = (TextView) findViewById(R$id.tv_history_score);
        this.f6187g = (TextView) findViewById(R$id.tv_total_count);
        this.f6188h = (TextView) findViewById(R$id.tv_live_time);
        this.f6185e = (TextView) findViewById(R$id.tv_rule_desc);
        this.f6189i = (TextView) findViewById(R$id.tv_pay_end_live_time);
        m16283b();
    }

    public LivePayEnterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m16291a(context);
    }

    /* renamed from: a */
    public void m16285a(String str, String str2, String str3, String str4, String str5, String str6) {
        String str7 = AppUtils.getLiveMoneyUnitStr(getContext()) + AppUtils.formatDisplayPrice(str2, false);
        this.f6182b.setText(Html.fromHtml(getContext().getString(R$string.fq_current_live_tickets_room_price_tips, str7, str7)));
        TextView textView = this.f6186f;
        Context context = getContext();
        int i = R$string.fq_pay_history_score;
        Object[] objArr = new Object[1];
        if (TextUtils.isEmpty(str4)) {
            str4 = getContext().getString(R$string.fq_pay_history_score_empty);
        }
        objArr[0] = str4;
        textView.setText(context.getString(i, objArr));
        this.f6187g.setText(getContext().getString(R$string.fq_pay_live_total_count, str5));
        this.f6188h.setText(getContext().getString(R$string.fq_pay_live_time, C5991i.m1478d(NumberUtils.string2long(str3))));
        this.f6189i.setText(R$string.fq_yh_end_live_time_tips_2);
        if (!TextUtils.isEmpty(str6) && str6.contains(",")) {
            String[] split = str6.split(",");
            if (split.length > 1) {
                this.f6189i.setVisibility(0);
                this.f6189i.setText(getContext().getString(R$string.fq_yh_end_live_time_tips, split[0], split[1]));
            }
        }
        this.f6190j = 10L;
        this.f6191k.set(true);
        m16292a(this.f6190j);
    }

    /* renamed from: a */
    public /* synthetic */ void m16290a(View view) {
        if (this.f6193m != null) {
            m16279d();
            this.f6193m.mo4243b();
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m16286a(Object obj) {
        Intent intent = new Intent(getContext(), WebViewActivity.class);
        intent.putExtra(ConstantUtils.WEB_VIEW_FROM_SERVICE, true);
        intent.putExtra("url", ConstantUtils.APP_PARAM_PAY_LIVE);
        intent.putExtra("title", getContext().getString(R$string.fq_week_star_rule_desc));
        getContext().startActivity(intent);
    }

    /* renamed from: a */
    public final void m16292a(long j) {
        if (j <= 0) {
            m16284a(true);
            return;
        }
        m16293a();
        this.f6183c.setText(getContext().getString(R$string.fq_pay_exit_room_tips, String.valueOf(j)));
        this.f6192l = Flowable.m577a(1L, j, 1L, 1L, TimeUnit.SECONDS).m563a(AndroidSchedulers.m453a()).m557b(new C2352d(this)).m570a(new C2351c(j)).m571a(new C2350b()).m553d();
    }

    /* renamed from: a */
    public final void m16284a(boolean z) {
        if (this.f6193m != null) {
            if (z) {
                ToastUtils.m10208a(getContext().getString(R$string.fq_pay_live_timeout_toast));
            }
            this.f6193m.mo4243b();
        }
    }

    /* renamed from: a */
    public final void m16293a() {
        Disposable bVar = this.f6192l;
        if (bVar != null && !bVar.isDisposed()) {
            this.f6192l.dispose();
        }
    }
}
