package com.limit.cache.p342ui.page.mine.wallet;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.limit.cache.R$id;
import com.limit.cache.bean.Banner;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.vip.PayAmountEntity;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5472d;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p340h.C5543r;
import com.p481cw.p482x173d658.R;
import com.stx.xhb.xbanner.XBanner;
import java.util.List;
import p063c.p089d.p090a.p091j.C1445c;
import p063c.p089d.p090a.p093l.C1474s;
import p063c.p089d.p090a.p093l.C1477v;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.page.mine.wallet.WalletKmActivity */
/* loaded from: classes.dex */
public final class WalletKmActivity extends BaseActivity {

    /* renamed from: u */
    private double f24219u;

    /* renamed from: v */
    private PayAmountEntity f24220v;

    /* renamed from: com.limit.cache.ui.page.mine.wallet.WalletKmActivity$a */
    /* loaded from: classes.dex */
    public static final class C6013a extends AbstractC5471c<ListEntity<Banner>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6013a() {
            super(r2, true);
            WalletKmActivity.this = r2;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<Banner> listEntity) {
            WalletKmActivity.this.m5617W0(listEntity == null ? null : listEntity.getList());
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.wallet.WalletKmActivity$b */
    /* loaded from: classes.dex */
    public static final class C6014b extends AbstractC5471c<PayAmountEntity> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6014b() {
            super(r2, true);
            WalletKmActivity.this = r2;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(PayAmountEntity payAmountEntity) {
            if (payAmountEntity != null) {
                WalletKmActivity.this.f24220v = payAmountEntity;
                ((TextView) WalletKmActivity.this.findViewById(R$id.tv_activity_wallet_km_money)).setText(C1474s.m20632c(Double.valueOf(payAmountEntity.getAmount())));
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.wallet.WalletKmActivity$c */
    /* loaded from: classes.dex */
    public static final class C6015c implements ViewPager.AbstractC0828j {

        /* renamed from: b */
        final /* synthetic */ List<Banner> f24224b;

        /* JADX WARN: Multi-variable type inference failed */
        C6015c(List<? extends Banner> list) {
            WalletKmActivity.this = r1;
            this.f24224b = list;
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
        /* renamed from: a */
        public void mo4875a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
        /* renamed from: c */
        public void mo4874c(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
        /* renamed from: d */
        public void mo4873d(int i) {
            ((TextView) WalletKmActivity.this.findViewById(R$id.tv_activity_wallet_km_ad_hint)).setText(this.f24224b.get(i).getTitle());
        }
    }

    /* renamed from: I0 */
    private final void m5631I0() {
        C5482i.m7101b().m7166a0().m2454k(C1477v.m20621f(this)).mo2376d(new C6013a());
    }

    /* renamed from: J0 */
    private final void m5630J0() {
        C5482i.m7101b().m7129t().m2454k(C1477v.m20621f(this)).mo2376d(new C6014b());
    }

    /* renamed from: K0 */
    private final void m5629K0() {
        int i = R$id.tvRight;
        ((TextView) findViewById(i)).setText("交易记录");
        ((TextView) findViewById(i)).setVisibility(0);
        ((TextView) findViewById(i)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.wallet.c
            {
                WalletKmActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WalletKmActivity.m5628L0(WalletKmActivity.this, view);
            }
        });
    }

    /* renamed from: L0 */
    public static final void m5628L0(WalletKmActivity walletKmActivity, View view) {
        C7261l.m1863e(walletKmActivity, "this$0");
        C5377i.m7528J(walletKmActivity);
    }

    /* renamed from: M0 */
    private final void m5627M0() {
        m5629K0();
        double doubleExtra = getIntent().getDoubleExtra("money", -1.0d);
        this.f24219u = doubleExtra;
        if (doubleExtra >= 0.0d) {
            ((TextView) findViewById(R$id.tv_activity_wallet_km_money)).setText(C1474s.m20632c(Double.valueOf(this.f24219u)));
        }
        ((ImageView) findViewById(R$id.iv_back)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.wallet.d
            {
                WalletKmActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WalletKmActivity.m5626N0(WalletKmActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.tv_activity_wallet_km_recharge)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.wallet.b
            {
                WalletKmActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WalletKmActivity.m5625O0(WalletKmActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.tv_activity_wallet_km_money_refresh)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.wallet.e
            {
                WalletKmActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WalletKmActivity.m5624P0(WalletKmActivity.this, view);
            }
        });
    }

    /* renamed from: N0 */
    public static final void m5626N0(WalletKmActivity walletKmActivity, View view) {
        C7261l.m1863e(walletKmActivity, "this$0");
        walletKmActivity.finish();
    }

    /* renamed from: O0 */
    public static final void m5625O0(WalletKmActivity walletKmActivity, View view) {
        C7261l.m1863e(walletKmActivity, "this$0");
        C5377i.m7520R(walletKmActivity);
    }

    /* renamed from: P0 */
    public static final void m5624P0(WalletKmActivity walletKmActivity, View view) {
        C7261l.m1863e(walletKmActivity, "this$0");
        walletKmActivity.m5630J0();
    }

    /* renamed from: W0 */
    public final void m5617W0(List<? extends Banner> list) {
        if (list == null || list.isEmpty()) {
            ((XBanner) findViewById(R$id.banner_activity_wallet_km_ad)).setVisibility(8);
            return;
        }
        boolean z = false;
        ((TextView) findViewById(R$id.tv_activity_wallet_km_ad_hint)).setText(list.get(0).getTitle());
        int i = R$id.banner_activity_wallet_km_ad;
        ((XBanner) findViewById(i)).setVisibility(0);
        ((XBanner) findViewById(i)).setOnItemClickListener(new XBanner.AbstractC6314c() { // from class: com.limit.cache.ui.page.mine.wallet.a
            {
                WalletKmActivity.this = this;
            }

            @Override // com.stx.xhb.xbanner.XBanner.AbstractC6314c
            /* renamed from: a */
            public final void mo4850a(XBanner xBanner, Object obj, View view, int i2) {
                WalletKmActivity.m5616X0(WalletKmActivity.this, xBanner, obj, view, i2);
            }
        });
        ((XBanner) findViewById(i)).m4856u(C6021f.f24230a);
        XBanner xBanner = (XBanner) findViewById(i);
        if (list.size() > 1) {
            z = true;
        }
        xBanner.setAutoPlayAble(z);
        ((XBanner) findViewById(i)).m4852y(R.layout.xbanner_item_image, list);
        ((XBanner) findViewById(i)).setOnPageChangeListener(new C6015c(list));
    }

    /* renamed from: X0 */
    public static final void m5616X0(WalletKmActivity walletKmActivity, XBanner xBanner, Object obj, View view, int i) {
        C7261l.m1863e(walletKmActivity, "this$0");
        C7261l.m1863e(obj, "model");
        Banner banner = (Banner) obj;
        C5472d.f23102a.m7112a((Activity) (xBanner == null ? null : xBanner.getContext()), String.valueOf(banner.getId()));
        String url = banner.getUrl();
        C7261l.m1864d(url, "model.url");
        C5377i.m7503k(walletKmActivity, url, banner.getTitle());
    }

    /* renamed from: Y0 */
    public static final void m5615Y0(XBanner xBanner, Object obj, View view, int i) {
        C7261l.m1863e(obj, "model");
        C1445c.f6845a.m20702f((ImageView) view, ((Banner) obj).getPic());
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_wallet_km);
        m14616B0(findViewById(R.id.toolbar));
        m5627M0();
        m5631I0();
    }

    @Override // com.basics.frame.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m5630J0();
        C5543r.f23213a.m6959a(this);
    }
}
