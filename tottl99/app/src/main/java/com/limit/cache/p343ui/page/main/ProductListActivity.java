package com.limit.cache.p343ui.page.main;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.C0453b;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.adapter.C5297p;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.Nation;
import com.limit.cache.dialog.DialogC5405a0;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p343ui.fragment.ProductListFragment;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.ArrayList;
import java.util.List;
import p063c.p089d.p090a.p093l.C1459v;

/* renamed from: com.limit.cache.ui.page.main.ProductListActivity */
/* loaded from: classes.dex */
public class ProductListActivity extends BaseActivity {

    /* renamed from: w */
    private DialogC5405a0 f21708w;

    /* renamed from: x */
    private ViewPager f21709x;

    /* renamed from: z */
    private C5297p f21711z;

    /* renamed from: u */
    private final List<ProductListFragment> f21706u = new ArrayList();

    /* renamed from: v */
    private final List<String> f21707v = new ArrayList();

    /* renamed from: y */
    private int f21710y = 1;

    /* renamed from: A */
    private int f21705A = 1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.ProductListActivity$a */
    /* loaded from: classes.dex */
    public class C5779a implements ViewPager.AbstractC0811j {
        C5779a() {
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
            if (i != 0 || !ApplicationC5319b.f20658h.mo12209l()) {
                ProductListActivity.this.f21710y = i;
            } else {
                C5352i.m23846x(ProductListActivity.this, 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.ProductListActivity$b */
    /* loaded from: classes.dex */
    public class C5780b extends AbstractC5445c<ListEntity<Nation>> {
        C5780b(Activity activity, boolean z) {
            super(activity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<Nation> listEntity) {
            List<Nation> list = listEntity.getList();
            if (!list.isEmpty()) {
                list.get(0).setCheck(true);
                ProductListActivity.this.f21708w.mo20930d(list);
            }
        }
    }

    /* renamed from: I0 */
    private void m25594I0() {
        C5456i.m24297b().mo21022Y(2).mo24599k(C1459v.m7424f(this)).mo24598d(new C5780b(this, false));
    }

    /* renamed from: J0 */
    private void m25595J0() {
        mo12188C0();
        mo12190F0(getString(R.string.product_list));
        TextView textView = (TextView) findViewById(R.id.tvRight);
        this.f21709x = (ViewPager) findViewById(R.id.viewPager);
        SlidingTabLayout slidingTabLayout = (SlidingTabLayout) findViewById(R.id.tabs);
        Drawable m2468d = C0453b.m2468d(this, R.drawable.video_count);
        m2468d.setBounds(0, 0, m2468d.getMinimumWidth(), m2468d.getMinimumHeight());
        textView.setCompoundDrawables(m2468d, null, null, null);
        textView.setVisibility(0);
        textView.setTextColor(C0453b.m2466b(this, R.color.colorBlackText));
        textView.setText(getString(R.string.filter));
        this.f21707v.add(getString(R.string.my_subscribe));
        this.f21707v.add(getString(R.string.new_collect));
        this.f21707v.add(getString(R.string.most_opus));
        this.f21707v.add(getString(R.string.most_popular));
        this.f21706u.add(ProductListFragment.m24760S(0));
        this.f21706u.add(ProductListFragment.m24760S(3));
        this.f21706u.add(ProductListFragment.m24760S(2));
        this.f21706u.add(ProductListFragment.m24760S(1));
        this.f21711z = new C5297p(mo3155c0(), this.f21706u, this.f21707v);
        this.f21709x.setOffscreenPageLimit(4);
        this.f21709x.setAdapter(this.f21711z);
        slidingTabLayout.setViewPager(this.f21709x);
        slidingTabLayout.setCurrentTab(this.f21705A);
        this.f21708w = new DialogC5405a0(this);
        m25594I0();
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductListActivity.this.mo21490L0(view);
            }
        });
        this.f21709x.mo4866c(new C5779a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K0 */
    public /* synthetic */ void mo21490L0(View view) {
        this.f21708w.show();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1 && i2 == -1) {
            ((ProductListFragment) this.f21711z.mo3448v(0)).mo21244T();
        } else {
            this.f21709x.setCurrentItem(this.f21710y);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_product);
        this.f21705A = getIntent().getIntExtra("currentTab", 1);
        m25595J0();
    }
}
