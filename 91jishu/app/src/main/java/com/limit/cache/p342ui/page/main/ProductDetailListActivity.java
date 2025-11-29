package com.limit.cache.p342ui.page.main;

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
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.adapter.C5323q;
import com.limit.cache.bean.ProductFollowEvent;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p342ui.fragment.ProductDetailListFragment;
import com.p481cw.p482x173d658.R;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p093l.C1454b0;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1483z;

/* renamed from: com.limit.cache.ui.page.main.ProductDetailListActivity */
/* loaded from: classes.dex */
public class ProductDetailListActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: A */
    private int f23849A;

    /* renamed from: u */
    private List<Fragment> f23850u = new ArrayList();

    /* renamed from: v */
    private List<String> f23851v = new ArrayList();

    /* renamed from: w */
    private String f23852w;

    /* renamed from: x */
    private String f23853x;

    /* renamed from: y */
    private TextView f23854y;

    /* renamed from: z */
    private int f23855z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.ProductDetailListActivity$a */
    /* loaded from: classes.dex */
    public class C5804a extends AbstractC5471c<Object> {
        C5804a(Activity activity, boolean z) {
            super(activity, z);
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: h */
        protected void mo5349h(Object obj) {
            int i;
            ProductDetailListActivity productDetailListActivity;
            int i2;
            if (ProductDetailListActivity.this.f23855z == 0) {
                i = 1;
                ProductDetailListActivity.this.m6132M0(true);
                productDetailListActivity = ProductDetailListActivity.this;
                i2 = R.string.product_subscribe;
            } else {
                i = 0;
                ProductDetailListActivity.this.m6132M0(false);
                productDetailListActivity = ProductDetailListActivity.this;
                i2 = R.string.cancel_product_subscribe;
            }
            C1483z.m20581e(productDetailListActivity, productDetailListActivity.getString(i2));
            ProductDetailListActivity.this.f23855z = i;
            C7786c.m177c().m168l(new ProductFollowEvent(ProductDetailListActivity.this.f23852w, ProductDetailListActivity.this.f23855z, ProductDetailListActivity.class.getName()));
        }
    }

    /* renamed from: K0 */
    private void m6134K0() {
        if (ApplicationC5344b.f22811h.m14597l()) {
            C5377i.m7491w(this);
        } else {
            C5482i.m7101b().m7164b0(this.f23852w).m2454k(C1477v.m20621f(this)).mo2376d(new C5804a(this, true));
        }
    }

    /* renamed from: L0 */
    private void m6133L0() {
        ViewPager viewPager = (ViewPager) findViewById(R.id.viewPager);
        SlidingTabLayout slidingTabLayout = (SlidingTabLayout) findViewById(R.id.tabs);
        TextView m14611z0 = m14611z0();
        this.f23854y = m14611z0;
        m14611z0.setVisibility(0);
        this.f23854y.setTextColor(C0464b.m24647b(this, R.color.white));
        m6132M0(this.f23855z == 1);
        this.f23854y.setOnClickListener(this);
        ViewGroup.LayoutParams layoutParams = this.f23854y.getLayoutParams();
        layoutParams.height = C1454b0.m20689a(this, 30);
        layoutParams.width = C1454b0.m20689a(this, 68);
        this.f23854y.setLayoutParams(layoutParams);
        this.f23850u.add(ProductDetailListFragment.m6769V(this.f23852w, 2));
        this.f23850u.add(ProductDetailListFragment.m6769V(this.f23852w, 1));
        this.f23850u.add(ProductDetailListFragment.m6769V(this.f23852w, 3));
        this.f23851v.add(getString(R.string.recent_publish));
        this.f23851v.add(getString(R.string.most_play));
        this.f23851v.add(getString(R.string.most_discuss));
        m14612F0(this.f23853x + getString(R.string.product_detail_title, new Object[]{Integer.valueOf(this.f23849A)}));
        viewPager.setAdapter(new C5323q(m24335c0(), this.f23850u, this.f23851v));
        viewPager.setOffscreenPageLimit(4);
        slidingTabLayout.setViewPager(viewPager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M0 */
    public void m6132M0(boolean z) {
        TextView textView;
        int i;
        if (z) {
            this.f23854y.setBackgroundResource(R.drawable.normal_btn_gray);
            textView = this.f23854y;
            i = R.string.has_subscribe;
        } else {
            this.f23854y.setBackgroundResource(R.drawable.normal_btn_selector);
            textView = this.f23854y;
            i = R.string.subscribe;
        }
        textView.setText(i);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.tvRight) {
            return;
        }
        m6134K0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_product);
        m14615C0();
        Bundle extras = getIntent().getExtras();
        this.f23852w = extras.getString("id");
        this.f23853x = extras.getString("name");
        this.f23855z = extras.getInt("isSub");
        this.f23849A = extras.getInt("productNum");
        m6133L0();
    }
}
