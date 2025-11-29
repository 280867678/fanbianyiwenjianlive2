package com.limit.cache.p348ui.page.main;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.C0464b;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.adapter.C5414t;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.Nation;
import com.limit.cache.dialog.DialogC5547f0;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p348ui.fragment.ProductListFragment;
import com.p490wr.p491xf0493707.R;
import java.util.ArrayList;
import java.util.List;
import p063c.p089d.p090a.p093l.C1493w;

/* renamed from: com.limit.cache.ui.page.main.ProductListActivity */
/* loaded from: classes.dex */
public class ProductListActivity extends BaseActivity {

    /* renamed from: w */
    private DialogC5547f0 f24482w;

    /* renamed from: x */
    private ViewPager f24483x;

    /* renamed from: z */
    private C5414t f24485z;

    /* renamed from: u */
    private final List<ProductListFragment> f24480u = new ArrayList();

    /* renamed from: v */
    private final List<String> f24481v = new ArrayList();

    /* renamed from: y */
    private int f24484y = 1;

    /* renamed from: A */
    private int f24479A = 1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.ProductListActivity$a */
    /* loaded from: classes.dex */
    public class C6084a implements ViewPager.AbstractC0835j {
        C6084a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
        /* renamed from: b */
        public void mo5002b(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
        /* renamed from: c */
        public void mo5001c(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
        /* renamed from: d */
        public void mo5000d(int i) {
            ProductListActivity.this.f24484y = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.ProductListActivity$b */
    /* loaded from: classes.dex */
    public class C6085b extends AbstractC5583c<ListEntity<Nation>> {
        C6085b(Activity activity, boolean z) {
            super(activity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<Nation> listEntity) {
            List<Nation> list = listEntity.getList();
            if (!list.isEmpty()) {
                list.get(0).setCheck(true);
                ProductListActivity.this.f24482w.m8015d(list);
            }
        }
    }

    /* renamed from: S0 */
    private void m6423S0() {
        C5594i.m7839b().m7882n0(2).m2583k(C1493w.m21634f(this)).mo2505d(new C6085b(this, false));
    }

    /* renamed from: T0 */
    private void m6422T0() {
        m15551M0();
        m15548P0(getString(R.string.product_list));
        TextView textView = (TextView) findViewById(R.id.tvRight);
        this.f24483x = (ViewPager) findViewById(R.id.viewPager);
        SlidingTabLayout slidingTabLayout = (SlidingTabLayout) findViewById(R.id.tabs);
        Drawable m25680d = C0464b.m25680d(this, R.drawable.shoucang_icon);
        m25680d.setBounds(0, 0, m25680d.getMinimumWidth(), m25680d.getMinimumHeight());
        textView.setCompoundDrawables(null, null, m25680d, null);
        textView.setVisibility(0);
        textView.setTextColor(C0464b.m25682b(this, R.color.color_666666));
        textView.setText(getString(R.string.filter));
        this.f24481v.add(getString(R.string.new_collect));
        this.f24481v.add(getString(R.string.most_opus));
        this.f24481v.add(getString(R.string.most_popular));
        this.f24480u.add(ProductListFragment.m7357X(3));
        this.f24480u.add(ProductListFragment.m7357X(2));
        this.f24480u.add(ProductListFragment.m7357X(1));
        this.f24485z = new C5414t(m25370m0(), this.f24480u, this.f24481v);
        this.f24483x.setOffscreenPageLimit(3);
        this.f24483x.setAdapter(this.f24485z);
        slidingTabLayout.setViewPager(this.f24483x);
        slidingTabLayout.setCurrentTab(this.f24479A);
        this.f24482w = new DialogC5547f0(this);
        m6423S0();
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.g0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductListActivity.this.m6420V0(view);
            }
        });
        this.f24483x.addOnPageChangeListener(new C6084a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U0 */
    public /* synthetic */ void m6420V0(View view) {
        this.f24482w.show();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1 && i2 == -1) {
            ((ProductListFragment) this.f24485z.mo5492v(0)).m7356Y();
        } else {
            this.f24483x.setCurrentItem(this.f24484y);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_product);
        this.f24479A = getIntent().getIntExtra("currentTab", 1);
        m6422T0();
    }
}
