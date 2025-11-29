package com.limit.cache.p348ui.page.main;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.C0464b;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.adapter.C5415u;
import com.limit.cache.bean.ProductFollowEvent;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p348ui.fragment.ProductDetailListFragment;
import com.p490wr.p491xf0493707.R;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1471d0;
import p063c.p089d.p090a.p093l.C1493w;

/* renamed from: com.limit.cache.ui.page.main.ProductDetailListActivity */
/* loaded from: classes.dex */
public class ProductDetailListActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: A */
    private int f24471A;

    /* renamed from: u */
    private List<Fragment> f24472u = new ArrayList();

    /* renamed from: v */
    private List<String> f24473v = new ArrayList();

    /* renamed from: w */
    private String f24474w;

    /* renamed from: x */
    private String f24475x;

    /* renamed from: y */
    private TextView f24476y;

    /* renamed from: z */
    private int f24477z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.ProductDetailListActivity$a */
    /* loaded from: classes.dex */
    public class C6083a extends AbstractC5583c<Object> {
        C6083a(Activity activity, boolean z) {
            super(activity, z);
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            int i;
            ProductDetailListActivity productDetailListActivity;
            int i2;
            if (ProductDetailListActivity.this.f24477z == 0) {
                i = 1;
                ProductDetailListActivity.this.m6426W0(true);
                productDetailListActivity = ProductDetailListActivity.this;
                i2 = R.string.product_subscribe;
            } else {
                i = 0;
                ProductDetailListActivity.this.m6426W0(false);
                productDetailListActivity = ProductDetailListActivity.this;
                i2 = R.string.cancel_product_subscribe;
            }
            C1467b0.m21713e(productDetailListActivity, productDetailListActivity.getString(i2));
            ProductDetailListActivity.this.f24477z = i;
            C8162c.m177c().m168l(new ProductFollowEvent(ProductDetailListActivity.this.f24474w, ProductDetailListActivity.this.f24477z, ProductDetailListActivity.class.getName()));
        }
    }

    /* renamed from: U0 */
    private void m6428U0() {
        if (ApplicationC5437b.f23061h.m15534l()) {
            C5477j.m8341B(this);
        } else {
            C5594i.m7839b().m7873q0(this.f24474w).m2583k(C1493w.m21634f(this)).mo2505d(new C6083a(this, true));
        }
    }

    /* renamed from: V0 */
    private void m6427V0() {
        ViewPager viewPager = (ViewPager) findViewById(R.id.viewPager);
        SlidingTabLayout slidingTabLayout = (SlidingTabLayout) findViewById(R.id.tabs);
        TextView m15554J0 = m15554J0();
        this.f24476y = m15554J0;
        m15554J0.setVisibility(0);
        this.f24476y.setTextColor(C0464b.m25682b(this, R.color.white));
        m6426W0(this.f24477z == 1);
        this.f24476y.setOnClickListener(this);
        ViewGroup.LayoutParams layoutParams = this.f24476y.getLayoutParams();
        layoutParams.height = C1471d0.m21710a(this, 30);
        layoutParams.width = C1471d0.m21710a(this, 68);
        this.f24476y.setLayoutParams(layoutParams);
        this.f24472u.add(ProductDetailListFragment.m7367a0(this.f24474w, 2));
        this.f24472u.add(ProductDetailListFragment.m7367a0(this.f24474w, 1));
        this.f24472u.add(ProductDetailListFragment.m7367a0(this.f24474w, 3));
        this.f24473v.add(getString(R.string.recent_publish));
        this.f24473v.add(getString(R.string.most_play));
        this.f24473v.add(getString(R.string.most_discuss));
        m15548P0(this.f24475x + getString(R.string.product_detail_title, new Object[]{Integer.valueOf(this.f24471A)}));
        viewPager.setAdapter(new C5415u(m25370m0(), this.f24472u, this.f24473v));
        viewPager.setOffscreenPageLimit(4);
        slidingTabLayout.setViewPager(viewPager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W0 */
    public void m6426W0(boolean z) {
        TextView textView;
        int i;
        if (z) {
            this.f24476y.setBackgroundResource(R.drawable.normal_btn_gray);
            textView = this.f24476y;
            i = R.string.has_subscribe;
        } else {
            this.f24476y.setBackgroundResource(R.drawable.normal_btn_selector);
            textView = this.f24476y;
            i = R.string.subscribe;
        }
        textView.setText(i);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.tvRight) {
            return;
        }
        m6428U0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_product);
        m15551M0();
        Bundle extras = getIntent().getExtras();
        this.f24474w = extras.getString("id");
        this.f24475x = extras.getString("name");
        this.f24477z = extras.getInt("isSub");
        this.f24471A = extras.getInt("productNum");
        m6427V0();
    }
}
