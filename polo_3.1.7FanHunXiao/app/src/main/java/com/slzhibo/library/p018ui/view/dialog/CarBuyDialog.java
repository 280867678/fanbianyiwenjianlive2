package com.slzhibo.library.p018ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.CarDownloadEntity;
import com.slzhibo.library.model.CarEntity;
import com.slzhibo.library.model.MyAccountEntity;
import com.slzhibo.library.p018ui.view.dialog.CarBuyDialog;
import com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.p018ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.p018ui.view.widget.svga.SVGAImageView;
import com.slzhibo.library.p018ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.p018ui.view.widget.svga.SVGAVideoEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import p067e.p304t.p305a.p312f.CarDownLoadManager;
import p067e.p304t.p305a.p432i.LogEventUtils;
import p067e.p304t.p305a.p432i.RxViewUtils;
import p481f.p482a.Observable;
import p481f.p482a.ObservableTransformer;
import p481f.p482a.Observer;
import p481f.p482a.p483a0.Function;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;
import p481f.p482a.p507y.Disposable;

/* renamed from: com.slzhibo.library.ui.view.dialog.CarBuyDialog */
/* loaded from: classes2.dex */
public class CarBuyDialog extends BaseDialogFragment {

    /* renamed from: b */
    public AbstractC2420h f6594b;

    /* renamed from: c */
    public TextView f6595c;

    /* renamed from: d */
    public TextView f6596d;

    /* renamed from: e */
    public TextView f6597e;

    /* renamed from: f */
    public TextView f6598f;

    /* renamed from: g */
    public TextView f6599g;

    /* renamed from: h */
    public LinearLayout f6600h;

    /* renamed from: i */
    public LinearLayout f6601i;

    /* renamed from: j */
    public SVGAImageView f6602j;

    /* renamed from: k */
    public CarEntity f6603k;

    /* renamed from: l */
    public SVGAParser f6604l;

    /* renamed from: m */
    public String f6605m = "0";

    /* renamed from: com.slzhibo.library.ui.view.dialog.CarBuyDialog$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2412a implements View.OnClickListener {
        public View$OnClickListenerC2412a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CarBuyDialog.this.m15901c(true);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.CarBuyDialog$b */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2413b implements View.OnClickListener {
        public View$OnClickListenerC2413b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CarBuyDialog.this.m15901c(false);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.CarBuyDialog$c */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2414c implements View.OnClickListener {
        public View$OnClickListenerC2414c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String str;
            if (CarBuyDialog.this.f6594b != null && CarBuyDialog.this.f6603k != null && CarBuyDialog.this.f6603k.isPublicCar()) {
                String weekPrice = (!CarBuyDialog.this.f6600h.isSelected() || CarBuyDialog.this.f6601i.isSelected()) ? "0" : CarBuyDialog.this.f6603k.getWeekPrice();
                if (CarBuyDialog.this.f6600h.isSelected() || !CarBuyDialog.this.f6601i.isSelected()) {
                    str = "7";
                } else {
                    weekPrice = CarBuyDialog.this.f6603k.getMonthPrice();
                    str = ConstantUtils.CAR_TIMES_30;
                }
                if (NumberUtils.string2long(CarBuyDialog.this.f6605m) == 0 || NumberUtils.string2long(CarBuyDialog.this.f6605m) < NumberUtils.string2long(weekPrice)) {
                    CarBuyDialog.this.m15890t();
                    return;
                }
                CarBuyDialog.this.dismiss();
                CarBuyDialog.this.f6594b.mo4308a(str, weekPrice);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.CarBuyDialog$d */
    /* loaded from: classes2.dex */
    public class C2415d implements Observer<InputStream> {

        /* renamed from: com.slzhibo.library.ui.view.dialog.CarBuyDialog$d$a */
        /* loaded from: classes2.dex */
        public class C2416a implements SVGAParser.AbstractC3036c {
            public C2416a() {
            }

            @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
            /* renamed from: a */
            public void mo1607a() {
            }

            @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
            /* renamed from: a */
            public void mo1606a(SVGAVideoEntity sVGAVideoEntity) {
                CarBuyDialog.this.f6602j.setVisibility(0);
                CarBuyDialog.this.f6602j.setVideoItem(sVGAVideoEntity);
                CarBuyDialog.this.f6602j.m13368e();
            }
        }

        public C2415d() {
        }

        /* renamed from: a */
        public void onNext(InputStream inputStream) {
            if (inputStream == null) {
                CarBuyDialog.this.m15889v();
                return;
            }
            if (CarBuyDialog.this.f6604l == null) {
                CarBuyDialog carBuyDialog = CarBuyDialog.this;
                carBuyDialog.f6604l = new SVGAParser(carBuyDialog.mContext);
            }
            CarBuyDialog.this.f6604l.m13353a(inputStream, CarBuyDialog.this.f6603k.f4632id, new C2416a(), true);
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            CarBuyDialog.this.m15889v();
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.CarBuyDialog$e */
    /* loaded from: classes2.dex */
    public class C2417e implements SVGAParser.AbstractC3036c {
        public C2417e() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
        /* renamed from: a */
        public void mo1607a() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
        /* renamed from: a */
        public void mo1606a(SVGAVideoEntity sVGAVideoEntity) {
            CarBuyDialog.this.f6602j.setVideoItem(sVGAVideoEntity);
            CarBuyDialog.this.f6602j.m13368e();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.CarBuyDialog$f */
    /* loaded from: classes2.dex */
    public class C2418f extends SimpleRxObserver<MyAccountEntity> {
        public C2418f(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(MyAccountEntity myAccountEntity) {
            String str = "0";
            String accountBalance = myAccountEntity == null ? str : myAccountEntity.getAccountBalance();
            CarBuyDialog carBuyDialog = CarBuyDialog.this;
            if (myAccountEntity != null) {
                str = myAccountEntity.getAccountBalance();
            }
            carBuyDialog.f6605m = str;
            CarBuyDialog.this.f6599g.setText(AppUtils.formatDisplayPrice(accountBalance, true));
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            CarBuyDialog.this.f6599g.setText(R$string.fq_userover_loading_fail);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.CarBuyDialog$g */
    /* loaded from: classes2.dex */
    public class C2419g extends ServerResultFunction<MyAccountEntity> {
        public C2419g(CarBuyDialog carBuyDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.CarBuyDialog$h */
    /* loaded from: classes2.dex */
    public interface AbstractC2420h {
        /* renamed from: a */
        void mo4308a(String str, String str2);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_car_buy;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f6600h.setOnClickListener(new View$OnClickListenerC2412a());
        this.f6601i.setOnClickListener(new View$OnClickListenerC2413b());
        RxViewUtils.m1121a().m1120a(this.f6599g, 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.f.b.d
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                CarBuyDialog.this.m15905a(obj);
            }
        });
        view.findViewById(R$id.tv_now_buy).setOnClickListener(new View$OnClickListenerC2414c());
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        if (getArguments() != null) {
            this.f6603k = (CarEntity) getArguments().getSerializable("ITEM");
        }
        TextView textView = (TextView) view.findViewById(R$id.tv_name);
        this.f6595c = (TextView) view.findViewById(R$id.tv_price_7);
        this.f6596d = (TextView) view.findViewById(R$id.tv_time_7);
        this.f6597e = (TextView) view.findViewById(R$id.tv_price_30);
        this.f6598f = (TextView) view.findViewById(R$id.tv_time_30);
        this.f6599g = (TextView) view.findViewById(R$id.tv_buy_gold);
        this.f6600h = (LinearLayout) view.findViewById(R$id.ll_price_7_bg);
        this.f6601i = (LinearLayout) view.findViewById(R$id.ll_price_30_bg);
        this.f6602j = (SVGAImageView) view.findViewById(R$id.iv_anim);
        m15891r();
        CarEntity carEntity = this.f6603k;
        if (carEntity != null) {
            textView.setText(carEntity.name);
            this.f6595c.setText(Html.fromHtml(this.mContext.getString(R$string.fq_car_buy_gold, getString(R$string.fq_sl_money_str) + m15904a(this.f6603k.getWeekPrice()))));
            this.f6597e.setText(Html.fromHtml(this.mContext.getString(R$string.fq_car_buy_gold, getString(R$string.fq_sl_money_str) + m15904a(this.f6603k.getMonthPrice()))));
            this.f6596d.setText(this.mContext.getString(R$string.fq_count_day, "7"));
            this.f6598f.setText(this.mContext.getString(R$string.fq_count_day, ConstantUtils.CAR_TIMES_30));
            m15901c(true);
            m15888w();
        }
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        SVGAImageView sVGAImageView = this.f6602j;
        if (sVGAImageView != null) {
            sVGAImageView.m13375a(true);
        }
        if (this.f6604l != null) {
            this.f6604l = null;
        }
    }

    /* renamed from: q */
    public final CarDownloadEntity m15892q() {
        if (this.f6603k == null) {
            return null;
        }
        CarDownloadEntity carDownloadEntity = new CarDownloadEntity();
        CarEntity carEntity = this.f6603k;
        carDownloadEntity.f4631id = carEntity.f4632id;
        carDownloadEntity.imgUrl = carEntity.imgUrl;
        carDownloadEntity.name = carEntity.name;
        carDownloadEntity.animalUrl = carEntity.animalUrl;
        return carDownloadEntity;
    }

    /* renamed from: r */
    public final void m15891r() {
        this.f6599g.setText(getString(R$string.fq_userover_loading));
        ApiRetrofit.getInstance().getApiService().getQueryBalanceService(new RequestParams().getDefaultParams()).m484c(new C2419g(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2418f(this.mContext));
    }

    public void setBuyListener(AbstractC2420h hVar) {
        this.f6594b = hVar;
    }

    /* renamed from: t */
    public final void m15890t() {
        if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SureCancelDialog.m14655a(getString(R$string.fq_over_insufficient), new View.OnClickListener() { // from class: e.t.a.h.f.b.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CarBuyDialog.this.m15912a(view);
                }
            }).show(getFragmentManager());
        }
    }

    /* renamed from: v */
    public final void m15889v() {
        CarDownloadEntity q = m15892q();
        if (q != null) {
            CarDownLoadManager.m4420c().m4425a(q);
            if (this.f6604l == null) {
                this.f6604l = new SVGAParser(this.mContext);
            }
            try {
                this.f6604l.m13350a(new URL(q.getAnimalUrl()), new C2417e());
            } catch (MalformedURLException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: w */
    public final void m15888w() {
        try {
            Observable.m503a(true).m484c(new Function() { // from class: e.t.a.h.f.b.c
                @Override // p481f.p482a.p483a0.Function
                public final Object apply(Object obj) {
                    return CarBuyDialog.this.m15906a((Boolean) obj);
                }
            }).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2415d());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: c */
    public final void m15901c(boolean z) {
        this.f6600h.setSelected(z);
        this.f6595c.setSelected(z);
        this.f6596d.setSelected(z);
        this.f6601i.setSelected(!z);
        this.f6597e.setSelected(!z);
        this.f6598f.setSelected(!z);
    }

    /* renamed from: a */
    public static CarBuyDialog m15911a(CarEntity carEntity, AbstractC2420h hVar) {
        Bundle bundle = new Bundle();
        CarBuyDialog carBuyDialog = new CarBuyDialog();
        carBuyDialog.setArguments(bundle);
        bundle.putSerializable("ITEM", carEntity);
        carBuyDialog.setBuyListener(hVar);
        return carBuyDialog;
    }

    /* renamed from: a */
    public /* synthetic */ void m15905a(Object obj) {
        m15891r();
    }

    /* renamed from: a */
    public /* synthetic */ InputStream m15906a(Boolean bool) throws Exception {
        CarEntity carEntity = this.f6603k;
        if (carEntity == null) {
            return null;
        }
        return AppUtils.getCarSVGAFileInputStream(carEntity.f4632id, carEntity.versionCode);
    }

    /* renamed from: a */
    public final String m15904a(String str) {
        return AppUtils.formatDisplayPrice(str, false);
    }

    /* renamed from: a */
    public /* synthetic */ void m15912a(View view) {
        dismiss();
        AppUtils.onRechargeListener(this.mContext);
        LogEventUtils.m1158d(getString(R$string.fq_car_buy_recharge_entrance));
    }
}
