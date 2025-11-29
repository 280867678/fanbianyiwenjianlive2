package com.limit.cache.p343ui.page.main;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.C0453b;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.adapter.C5298q;
import com.limit.cache.bean.ProductFollowEvent;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p343ui.fragment.ProductDetailListFragment;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p093l.C1436b0;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1465z;

/* renamed from: com.limit.cache.ui.page.main.ProductDetailListActivity */
/* loaded from: classes.dex */
public class ProductDetailListActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: A */
    private int f21697A;

    /* renamed from: u */
    private List<Fragment> f21698u = new ArrayList();

    /* renamed from: v */
    private List<String> f21699v = new ArrayList();

    /* renamed from: w */
    private String f21700w;

    /* renamed from: x */
    private String f21701x;

    /* renamed from: y */
    private TextView f21702y;

    /* renamed from: z */
    private int f21703z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.ProductDetailListActivity$a */
    /* loaded from: classes.dex */
    public class C5778a extends AbstractC5445c<Object> {
        C5778a(Activity activity, boolean z) {
            super(activity, z);
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: h */
        protected void mo19264h(Object obj) {
            int i;
            ProductDetailListActivity productDetailListActivity;
            int i2;
            if (ProductDetailListActivity.this.f21703z == 0) {
                i = 1;
                ProductDetailListActivity.this.m25590M0(true);
                productDetailListActivity = ProductDetailListActivity.this;
                i2 = R.string.product_subscribe;
            } else {
                i = 0;
                ProductDetailListActivity.this.m25590M0(false);
                productDetailListActivity = ProductDetailListActivity.this;
                i2 = R.string.cancel_product_subscribe;
            }
            C1465z.m7463e(productDetailListActivity, productDetailListActivity.getString(i2));
            ProductDetailListActivity.this.f21703z = i;
            C7759c.m32683c().mo26425l(new ProductFollowEvent(ProductDetailListActivity.this.f21700w, ProductDetailListActivity.this.f21703z, ProductDetailListActivity.class.getName()));
        }
    }

    /* renamed from: K0 */
    private void m25588K0() {
        if (ApplicationC5319b.f20658h.mo12209l()) {
            C5352i.m23845w(this);
        } else {
            C5456i.m24297b().mo21027b0(this.f21700w).mo24599k(C1459v.m7424f(this)).mo24598d(new C5778a(this, true));
        }
    }

    /* renamed from: L0 */
    private void m25589L0() {
        ViewPager viewPager = (ViewPager) findViewById(R.id.viewPager);
        SlidingTabLayout slidingTabLayout = (SlidingTabLayout) findViewById(R.id.tabs);
        TextView mo12191z0 = mo12191z0();
        this.f21702y = mo12191z0;
        mo12191z0.setVisibility(0);
        this.f21702y.setTextColor(C0453b.m2466b(this, R.color.white));
        m25590M0(this.f21703z == 1);
        this.f21702y.setOnClickListener(this);
        ViewGroup.LayoutParams layoutParams = this.f21702y.getLayoutParams();
        layoutParams.height = C1436b0.m7349a(this, 30);
        layoutParams.width = C1436b0.m7349a(this, 68);
        this.f21702y.setLayoutParams(layoutParams);
        this.f21698u.add(ProductDetailListFragment.m24744V(this.f21700w, 2));
        this.f21698u.add(ProductDetailListFragment.m24744V(this.f21700w, 1));
        this.f21698u.add(ProductDetailListFragment.m24744V(this.f21700w, 3));
        this.f21699v.add(getString(R.string.recent_publish));
        this.f21699v.add(getString(R.string.most_play));
        this.f21699v.add(getString(R.string.most_discuss));
        mo12190F0(this.f21701x + getString(R.string.product_detail_title, new Object[]{Integer.valueOf(this.f21697A)}));
        viewPager.setAdapter(new C5298q(mo3155c0(), this.f21698u, this.f21699v));
        viewPager.setOffscreenPageLimit(4);
        slidingTabLayout.setViewPager(viewPager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M0 */
    public void m25590M0(boolean z) {
        TextView textView;
        int i;
        if (z) {
            this.f21702y.setBackgroundResource(R.drawable.normal_btn_gray);
            textView = this.f21702y;
            i = R.string.has_subscribe;
        } else {
            this.f21702y.setBackgroundResource(R.drawable.normal_btn_selector);
            textView = this.f21702y;
            i = R.string.subscribe;
        }
        textView.setText(i);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.tvRight) {
            return;
        }
        m25588K0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_product);
        mo12188C0();
        Bundle extras = getIntent().getExtras();
        this.f21700w = extras.getString("id");
        this.f21701x = extras.getString("name");
        this.f21703z = extras.getInt("isSub");
        this.f21697A = extras.getInt("productNum");
        m25589L0();
    }
}
