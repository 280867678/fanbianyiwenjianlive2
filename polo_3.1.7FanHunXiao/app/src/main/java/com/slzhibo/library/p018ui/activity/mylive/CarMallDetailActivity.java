package com.slzhibo.library.p018ui.activity.mylive;

import android.os.Bundle;
import android.text.Html;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.CarDownloadEntity;
import com.slzhibo.library.model.CarEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.UpdateBalanceEvent;
import com.slzhibo.library.p018ui.activity.mylive.CarMallDetailActivity;
import com.slzhibo.library.p018ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.p018ui.view.widget.svga.SVGAImageView;
import com.slzhibo.library.p018ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.p018ui.view.widget.svga.SVGAVideoEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.UserInfoManager;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import p067e.p304t.p305a.p312f.CarDownLoadManager;
import p067e.p304t.p305a.p316h.p327e.CarMallDetailPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.ICarMallDetailView;
import p067e.p304t.p305a.p432i.LogEventUtils;
import p481f.p482a.Observable;
import p481f.p482a.Observer;
import p481f.p482a.p483a0.Function;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;
import p481f.p482a.p507y.Disposable;

/* renamed from: com.slzhibo.library.ui.activity.mylive.CarMallDetailActivity */
/* loaded from: classes2.dex */
public class CarMallDetailActivity extends BaseActivity<CarMallDetailPresenter> implements ICarMallDetailView {

    /* renamed from: n */
    public SVGAImageView f5276n;

    /* renamed from: o */
    public TextView f5277o;

    /* renamed from: p */
    public TextView f5278p;

    /* renamed from: q */
    public TextView f5279q;

    /* renamed from: r */
    public TextView f5280r;

    /* renamed from: s */
    public TextView f5281s;

    /* renamed from: t */
    public RelativeLayout f5282t;

    /* renamed from: u */
    public LinearLayout f5283u;

    /* renamed from: v */
    public TextView f5284v;

    /* renamed from: w */
    public TextView f5285w;

    /* renamed from: x */
    public CarEntity f5286x;

    /* renamed from: y */
    public SVGAParser f5287y;

    /* renamed from: z */
    public String f5288z = "0";

    /* renamed from: A */
    public String f5275A = "0";

    /* renamed from: com.slzhibo.library.ui.activity.mylive.CarMallDetailActivity$a */
    /* loaded from: classes2.dex */
    public class C2136a implements Observer<InputStream> {

        /* renamed from: com.slzhibo.library.ui.activity.mylive.CarMallDetailActivity$a$a */
        /* loaded from: classes2.dex */
        public class C2137a implements SVGAParser.AbstractC3036c {
            public C2137a() {
            }

            @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
            /* renamed from: a */
            public void mo1607a() {
            }

            @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
            /* renamed from: a */
            public void mo1606a(SVGAVideoEntity sVGAVideoEntity) {
                CarMallDetailActivity.this.f5276n.setVisibility(0);
                CarMallDetailActivity.this.f5276n.setVideoItem(sVGAVideoEntity);
                CarMallDetailActivity.this.f5276n.m13368e();
            }
        }

        public C2136a() {
        }

        /* renamed from: a */
        public void onNext(InputStream inputStream) {
            if (CarMallDetailActivity.this.f5287y == null) {
                CarMallDetailActivity carMallDetailActivity = CarMallDetailActivity.this;
                carMallDetailActivity.f5287y = new SVGAParser(carMallDetailActivity.f4601c);
            }
            if (inputStream == null) {
                CarMallDetailActivity.this.m17513k0();
            } else {
                CarMallDetailActivity.this.f5287y.m13353a(inputStream, CarMallDetailActivity.this.f5286x.f4632id, new C2137a(), true);
            }
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            CarMallDetailActivity.this.m17513k0();
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.mylive.CarMallDetailActivity$b */
    /* loaded from: classes2.dex */
    public class C2138b implements SVGAParser.AbstractC3036c {
        public C2138b() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
        /* renamed from: a */
        public void mo1607a() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
        /* renamed from: a */
        public void mo1606a(SVGAVideoEntity sVGAVideoEntity) {
            CarMallDetailActivity.this.f5276n.setVideoItem(sVGAVideoEntity);
            CarMallDetailActivity.this.f5276n.m13368e();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_car_mall_detail;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        this.f5278p.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.k0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CarMallDetailActivity.this.m17527b(view);
            }
        });
        this.f5279q.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.g0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CarMallDetailActivity.this.m17525c(view);
            }
        });
        this.f5280r.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.l0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CarMallDetailActivity.this.m17523d(view);
            }
        });
        this.f5281s.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.h0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CarMallDetailActivity.this.m17521e(view);
            }
        });
    }

    /* renamed from: f */
    public final void m17519f(boolean z) {
        if (this.f5286x != null) {
            this.f5278p.setSelected(z);
            this.f5279q.setSelected(!z);
            CarEntity carEntity = this.f5286x;
            m17514k(z ? carEntity.getWeekPrice() : carEntity.getMonthPrice());
            this.f5275A = z ? this.f5286x.getWeekPrice() : this.f5286x.getMonthPrice();
        }
    }

    /* renamed from: h0 */
    public final CarDownloadEntity m17518h0() {
        if (this.f5286x == null) {
            return null;
        }
        CarDownloadEntity carDownloadEntity = new CarDownloadEntity();
        CarEntity carEntity = this.f5286x;
        carDownloadEntity.f4631id = carEntity.f4632id;
        carDownloadEntity.imgUrl = carEntity.imgUrl;
        carDownloadEntity.name = carEntity.name;
        carDownloadEntity.animalUrl = carEntity.animalUrl;
        return carDownloadEntity;
    }

    /* renamed from: i0 */
    public final String m17517i0() {
        return this.f5278p.isSelected() ? "7" : ConstantUtils.CAR_TIMES_30;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        m18395i(R$string.fq_my_live_car_mall_detail);
        this.f5286x = (CarEntity) getIntent().getSerializableExtra(ConstantUtils.RESULT_ITEM);
        this.f5276n = (SVGAImageView) findViewById(R$id.iv_anim);
        this.f5277o = (TextView) findViewById(R$id.tv_name_gold);
        this.f5278p = (TextView) findViewById(R$id.tv_day_7);
        this.f5279q = (TextView) findViewById(R$id.tv_day_30);
        TextView textView = (TextView) findViewById(R$id.tv_desc);
        this.f5280r = (TextView) findViewById(R$id.tv_buy_gold);
        this.f5281s = (TextView) findViewById(R$id.tv_now_buy);
        this.f5282t = (RelativeLayout) findViewById(R$id.ll_week_star_bg);
        this.f5284v = (TextView) findViewById(R$id.tv_week_star_gold);
        this.f5285w = (TextView) findViewById(R$id.tv_week_star_7_day);
        this.f5283u = (LinearLayout) findViewById(R$id.ll_day_tab_bg);
        textView.setMovementMethod(ScrollingMovementMethod.getInstance());
        m17512l0();
        CarEntity carEntity = this.f5286x;
        if (carEntity != null) {
            textView.setText(carEntity.description);
            m17511m0();
            if (this.f5286x.isWeekStarCar()) {
                this.f5277o.setText(this.f5286x.name);
                this.f5281s.setVisibility(4);
                this.f5283u.setVisibility(4);
                this.f5285w.setVisibility(0);
                this.f5282t.setVisibility(0);
                this.f5284v.setText(Html.fromHtml(getString(R$string.fq_week_star_car_gold_tips, new Object[]{m17516j(this.f5286x.getWeekPrice())})));
                return;
            }
            m17519f(true);
            this.f5278p.setText(getString(R$string.fq_count_day, new Object[]{"7"}));
            this.f5279q.setText(getString(R$string.fq_count_day, new Object[]{ConstantUtils.CAR_TIMES_30}));
        }
    }

    /* renamed from: j */
    public final String m17516j(String str) {
        return AppUtils.formatDisplayPrice(str, false);
    }

    /* renamed from: j0 */
    public final void m17515j0() {
        if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SureCancelDialog.m14655a(getString(R$string.fq_over_insufficient), new View.OnClickListener() { // from class: e.t.a.h.a.c.i0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CarMallDetailActivity.this.m17531a(view);
                }
            }).show(getSupportFragmentManager());
        }
    }

    /* renamed from: k */
    public final void m17514k(String str) {
        this.f5277o.setText(Html.fromHtml(getString(R$string.fq_car_buy_gold_tips, new Object[]{this.f5286x.name, getString(R$string.fq_sl_money_str) + m17516j(str)})));
    }

    /* renamed from: k0 */
    public final void m17513k0() {
        CarDownloadEntity h0 = m17518h0();
        if (h0 != null) {
            CarDownLoadManager.m4420c().m4425a(h0);
            if (this.f5287y == null) {
                this.f5287y = new SVGAParser(this.f4601c);
            }
            try {
                this.f5287y.m13350a(new URL(h0.getAnimalUrl()), new C2138b());
            } catch (MalformedURLException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: l0 */
    public final void m17512l0() {
        this.f5280r.setText(getString(R$string.fq_userover_loading));
        ((CarMallDetailPresenter) this.f4602d).m3684i();
    }

    /* renamed from: m0 */
    public final void m17511m0() {
        try {
            Observable.m503a(true).m484c(new Function() { // from class: e.t.a.h.a.c.j0
                @Override // p481f.p482a.p483a0.Function
                public final Object apply(Object obj) {
                    return CarMallDetailActivity.this.m17528a((Boolean) obj);
                }
            }).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2136a());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        SVGAImageView sVGAImageView = this.f5276n;
        if (sVGAImageView != null) {
            sVGAImageView.m13367f();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if (baseEvent instanceof UpdateBalanceEvent) {
            m17512l0();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        SVGAImageView sVGAImageView = this.f5276n;
        if (sVGAImageView != null) {
            sVGAImageView.m13367f();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        SVGAImageView sVGAImageView = this.f5276n;
        if (sVGAImageView != null) {
            sVGAImageView.m13368e();
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m17527b(View view) {
        m17519f(true);
    }

    /* renamed from: c */
    public /* synthetic */ void m17525c(View view) {
        m17519f(false);
    }

    /* renamed from: d */
    public /* synthetic */ void m17523d(View view) {
        m17512l0();
    }

    /* renamed from: e */
    public /* synthetic */ void m17521e(View view) {
        CarEntity carEntity = this.f5286x;
        if (carEntity != null) {
            if (!carEntity.isPublicCar()) {
                m18393j(R$string.fq_private_car_buy_tips);
            } else if (NumberUtils.string2long(this.f5288z) == 0 || NumberUtils.string2long(this.f5288z) < NumberUtils.string2long(this.f5275A)) {
                m17515j0();
            } else {
                ((CarMallDetailPresenter) this.f4602d).m3690a(this.f5286x.f4632id, m17517i0(), this.f5275A);
            }
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public CarMallDetailPresenter mo17085z() {
        return new CarMallDetailPresenter(this.f4601c, this);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ICarMallDetailView
    /* renamed from: a */
    public void mo3098a(String str, String str2) {
        m18393j(R$string.fq_purchase_succeeded);
        String string = getString(this.f5286x.isPrivatePermission() ? R$string.fq_private_car : R$string.fq_public_car);
        CarEntity carEntity = this.f5286x;
        LogEventUtils.m1170a(carEntity.f4632id, string, str, carEntity.name, str2, UserInfoManager.getInstance().getExpGrade());
        finish();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ICarMallDetailView
    /* renamed from: b */
    public void mo3097b() {
        this.f5280r.setText(R$string.fq_userover_loading_fail);
    }

    /* renamed from: a */
    public /* synthetic */ void m17531a(View view) {
        AppUtils.onRechargeListener(this.f4601c);
        LogEventUtils.m1158d(getString(R$string.fq_car_mall_detail_recharge_entrance));
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ICarMallDetailView
    /* renamed from: e */
    public void mo3096e(String str) {
        this.f5288z = str;
        this.f5280r.setText(AppUtils.formatDisplayPrice(str, true));
    }

    /* renamed from: a */
    public /* synthetic */ InputStream m17528a(Boolean bool) throws Exception {
        CarEntity carEntity = this.f5286x;
        if (carEntity == null) {
            return null;
        }
        return AppUtils.getCarSVGAFileInputStream(carEntity.f4632id, carEntity.versionCode);
    }
}
