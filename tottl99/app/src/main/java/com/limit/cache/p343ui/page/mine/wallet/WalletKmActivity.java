package com.limit.cache.p343ui.page.mine.wallet;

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
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5446d;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p341h.C5517r;
import com.p486fq.p000x2d5a7ca1.R;
import com.stx.xhb.xbanner.XBanner;
import java.util.List;
import p063c.p089d.p090a.p091j.C1427c;
import p063c.p089d.p090a.p093l.C1456s;
import p063c.p089d.p090a.p093l.C1459v;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.page.mine.wallet.WalletKmActivity */
/* loaded from: classes.dex */
public final class WalletKmActivity extends BaseActivity {

    /* renamed from: u */
    private double f22067u;

    /* renamed from: v */
    private PayAmountEntity f22068v;

    /* renamed from: com.limit.cache.ui.page.mine.wallet.WalletKmActivity$a */
    /* loaded from: classes.dex */
    public static final class C5986a extends AbstractC5445c<ListEntity<Banner>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5986a() {
            super(r2, true);
            WalletKmActivity.this = r2;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<Banner> listEntity) {
            WalletKmActivity.this.m26229W0(listEntity == null ? null : listEntity.getList());
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.wallet.WalletKmActivity$b */
    /* loaded from: classes.dex */
    public static final class C5987b extends AbstractC5445c<PayAmountEntity> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5987b() {
            super(r2, true);
            WalletKmActivity.this = r2;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(PayAmountEntity payAmountEntity) {
            if (payAmountEntity != null) {
                WalletKmActivity.this.f22068v = payAmountEntity;
                ((TextView) WalletKmActivity.this.findViewById(R$id.tv_activity_wallet_km_money)).setText(C1456s.m7413c(Double.valueOf(payAmountEntity.getAmount())));
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.wallet.WalletKmActivity$c */
    /* loaded from: classes.dex */
    public static final class C5988c implements ViewPager.AbstractC0811j {

        /* renamed from: b */
        final /* synthetic */ List<Banner> f22072b;

        /* JADX WARN: Multi-variable type inference failed */
        C5988c(List<? extends Banner> list) {
            WalletKmActivity.this = r1;
            this.f22072b = list;
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0811j
        /* renamed from: a */
        public void mo4844a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0811j
        /* renamed from: c */
        public void mo4846c(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0811j
        /* renamed from: d */
        public void mo4847d(int i) {
            ((TextView) WalletKmActivity.this.findViewById(R$id.tv_activity_wallet_km_ad_hint)).setText(this.f22072b.get(i).getTitle());
        }
    }

    /* renamed from: I0 */
    private final void m26215I0() {
        C5456i.m24297b().mo21025a0().mo24599k(C1459v.m7424f(this)).mo24598d(new C5986a());
    }

    /* renamed from: J0 */
    private final void m26216J0() {
        C5456i.m24297b().mo21062t().mo24599k(C1459v.m7424f(this)).mo24598d(new C5987b());
    }

    /* renamed from: K0 */
    private final void m26217K0() {
        int i = R$id.tvRight;
        ((TextView) findViewById(i)).setText("交易记录");
        ((TextView) findViewById(i)).setVisibility(0);
        ((TextView) findViewById(i)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.wallet.c
            {
                WalletKmActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WalletKmActivity.m26218L0(WalletKmActivity.this, view);
            }
        });
    }

    /* renamed from: L0 */
    public static final void m26218L0(WalletKmActivity walletKmActivity, View view) {
        C7234l.m30617e(walletKmActivity, "this$0");
        C5352i.m23808J(walletKmActivity);
    }

    /* renamed from: M0 */
    private final void m26219M0() {
        m26217K0();
        double doubleExtra = getIntent().getDoubleExtra("money", -1.0d);
        this.f22067u = doubleExtra;
        if (doubleExtra >= 0.0d) {
            ((TextView) findViewById(R$id.tv_activity_wallet_km_money)).setText(C1456s.m7413c(Double.valueOf(this.f22067u)));
        }
        ((ImageView) findViewById(R$id.iv_back)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.wallet.d
            {
                WalletKmActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WalletKmActivity.m26220N0(WalletKmActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.tv_activity_wallet_km_recharge)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.wallet.b
            {
                WalletKmActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WalletKmActivity.m26221O0(WalletKmActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.tv_activity_wallet_km_money_refresh)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.wallet.e
            {
                WalletKmActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WalletKmActivity.m26222P0(WalletKmActivity.this, view);
            }
        });
    }

    /* renamed from: N0 */
    public static final void m26220N0(WalletKmActivity walletKmActivity, View view) {
        C7234l.m30617e(walletKmActivity, "this$0");
        walletKmActivity.finish();
    }

    /* renamed from: O0 */
    public static final void m26221O0(WalletKmActivity walletKmActivity, View view) {
        C7234l.m30617e(walletKmActivity, "this$0");
        C5352i.m23816R(walletKmActivity);
    }

    /* renamed from: P0 */
    public static final void m26222P0(WalletKmActivity walletKmActivity, View view) {
        C7234l.m30617e(walletKmActivity, "this$0");
        walletKmActivity.m26216J0();
    }

    /* renamed from: W0 */
    public final void m26229W0(List<? extends Banner> list) {
        if (list == null || list.isEmpty()) {
            ((XBanner) findViewById(R$id.banner_activity_wallet_km_ad)).setVisibility(8);
            return;
        }
        boolean z = false;
        ((TextView) findViewById(R$id.tv_activity_wallet_km_ad_hint)).setText(list.get(0).getTitle());
        int i = R$id.banner_activity_wallet_km_ad;
        ((XBanner) findViewById(i)).setVisibility(0);
        ((XBanner) findViewById(i)).setOnItemClickListener(new XBanner.AbstractC6287c() { // from class: com.limit.cache.ui.page.mine.wallet.a
            {
                WalletKmActivity.this = this;
            }

            @Override // com.stx.xhb.xbanner.XBanner.AbstractC6287c
            /* renamed from: a */
            public final void mo19343a(XBanner xBanner, Object obj, View view, int i2) {
                WalletKmActivity.m26230X0(WalletKmActivity.this, xBanner, obj, view, i2);
            }
        });
        ((XBanner) findViewById(i)).mo23221u(C5994f.f22078a);
        XBanner xBanner = (XBanner) findViewById(i);
        if (list.size() > 1) {
            z = true;
        }
        xBanner.setAutoPlayAble(z);
        ((XBanner) findViewById(i)).mo23223y(R.layout.xbanner_item_image, list);
        ((XBanner) findViewById(i)).setOnPageChangeListener(new C5988c(list));
    }

    /* renamed from: X0 */
    public static final void m26230X0(WalletKmActivity walletKmActivity, XBanner xBanner, Object obj, View view, int i) {
        C7234l.m30617e(walletKmActivity, "this$0");
        C7234l.m30617e(obj, "model");
        Banner banner = (Banner) obj;
        C5446d.f20950a.mo21078a((Activity) (xBanner == null ? null : xBanner.getContext()), String.valueOf(banner.getId()));
        String url = banner.getUrl();
        C7234l.m30616d(url, "model.url");
        C5352i.m23833k(walletKmActivity, url, banner.getTitle());
    }

    /* renamed from: Y0 */
    public static final void m26231Y0(XBanner xBanner, Object obj, View view, int i) {
        C7234l.m30617e(obj, "model");
        C1427c.f6839a.mo6742f((ImageView) view, ((Banner) obj).getPic());
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_wallet_km);
        mo12187B0(findViewById(R.id.toolbar));
        m26219M0();
        m26215I0();
    }

    @Override // com.basics.frame.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m26216J0();
        C5517r.f21061a.mo21168a(this);
    }
}
