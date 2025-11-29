package com.limit.cache.p342ui.page.main;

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
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.adapter.C5322p;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.Nation;
import com.limit.cache.dialog.DialogC5463z;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p342ui.fragment.ProductListFragment;
import com.p481cw.p482x173d658.R;
import java.util.ArrayList;
import java.util.List;
import p063c.p089d.p090a.p093l.C1477v;

/* renamed from: com.limit.cache.ui.page.main.ProductListActivity */
/* loaded from: classes.dex */
public class ProductListActivity extends BaseActivity {

    /* renamed from: w */
    private DialogC5463z f23860w;

    /* renamed from: x */
    private ViewPager f23861x;

    /* renamed from: z */
    private C5322p f23863z;

    /* renamed from: u */
    private final List<ProductListFragment> f23858u = new ArrayList();

    /* renamed from: v */
    private final List<String> f23859v = new ArrayList();

    /* renamed from: y */
    private int f23862y = 1;

    /* renamed from: A */
    private int f23857A = 1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.ProductListActivity$a */
    /* loaded from: classes.dex */
    public class C5805a implements ViewPager.AbstractC0828j {
        C5805a() {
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
            if (i != 0 || !ApplicationC5344b.f22811h.m14597l()) {
                ProductListActivity.this.f23862y = i;
            } else {
                C5377i.m7490x(ProductListActivity.this, 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.ProductListActivity$b */
    /* loaded from: classes.dex */
    public class C5806b extends AbstractC5471c<ListEntity<Nation>> {
        C5806b(Activity activity, boolean z) {
            super(activity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<Nation> listEntity) {
            List<Nation> list = listEntity.getList();
            if (!list.isEmpty()) {
                list.get(0).setCheck(true);
                ProductListActivity.this.f23860w.m7230d(list);
            }
        }
    }

    /* renamed from: I0 */
    private void m6129I0() {
        C5482i.m7101b().m7169Y(2).m2454k(C1477v.m20621f(this)).mo2376d(new C5806b(this, false));
    }

    /* renamed from: J0 */
    private void m6128J0() {
        m14615C0();
        m14612F0(getString(R.string.product_list));
        TextView textView = (TextView) findViewById(R.id.tvRight);
        this.f23861x = (ViewPager) findViewById(R.id.viewPager);
        SlidingTabLayout slidingTabLayout = (SlidingTabLayout) findViewById(R.id.tabs);
        Drawable m24645d = C0464b.m24645d(this, R.drawable.video_count);
        m24645d.setBounds(0, 0, m24645d.getMinimumWidth(), m24645d.getMinimumHeight());
        textView.setCompoundDrawables(m24645d, null, null, null);
        textView.setVisibility(0);
        textView.setTextColor(C0464b.m24647b(this, R.color.colorBlackText));
        textView.setText(getString(R.string.filter));
        this.f23859v.add(getString(R.string.my_subscribe));
        this.f23859v.add(getString(R.string.new_collect));
        this.f23859v.add(getString(R.string.most_opus));
        this.f23859v.add(getString(R.string.most_popular));
        this.f23858u.add(ProductListFragment.m6759S(0));
        this.f23858u.add(ProductListFragment.m6759S(3));
        this.f23858u.add(ProductListFragment.m6759S(2));
        this.f23858u.add(ProductListFragment.m6759S(1));
        this.f23863z = new C5322p(m24335c0(), this.f23858u, this.f23859v);
        this.f23861x.setOffscreenPageLimit(4);
        this.f23861x.setAdapter(this.f23863z);
        slidingTabLayout.setViewPager(this.f23861x);
        slidingTabLayout.setCurrentTab(this.f23857A);
        this.f23860w = new DialogC5463z(this);
        m6129I0();
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductListActivity.this.m6126L0(view);
            }
        });
        this.f23861x.m22871c(new C5805a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K0 */
    public /* synthetic */ void m6126L0(View view) {
        this.f23860w.show();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1 && i2 == -1) {
            ((ProductListFragment) this.f23863z.mo5361v(0)).m6758T();
        } else {
            this.f23861x.setCurrentItem(this.f23862y);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_product);
        this.f23857A = getIntent().getIntExtra("currentTab", 1);
        m6128J0();
    }
}
