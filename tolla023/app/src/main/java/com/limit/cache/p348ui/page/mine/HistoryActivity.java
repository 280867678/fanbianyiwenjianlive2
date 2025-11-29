package com.limit.cache.p348ui.page.mine;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.fragment.app.AbstractC0557j;
import androidx.fragment.app.AbstractC0577p;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.p341d.C5502v;
import com.limit.cache.p348ui.fragment.HistoryListFragment;
import com.p490wr.p491xf0493707.R;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.C8162c;

/* renamed from: com.limit.cache.ui.page.mine.HistoryActivity */
/* loaded from: classes.dex */
public class HistoryActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: u */
    private TextView f24728u;

    /* renamed from: v */
    private SlidingTabLayout f24729v;

    /* renamed from: w */
    private ViewPager f24730w;

    /* renamed from: x */
    private View f24731x;

    /* renamed from: y */
    private CheckBox f24732y;

    /* renamed from: z */
    private TextView f24733z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.mine.HistoryActivity$a */
    /* loaded from: classes.dex */
    public class C6217a implements ViewPager.AbstractC0835j {
        C6217a() {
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
            HistoryActivity.this.m6108W0(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.mine.HistoryActivity$b */
    /* loaded from: classes.dex */
    public static class C6218b extends AbstractC0577p {

        /* renamed from: j */
        private List<HistoryListFragment> f24735j;

        C6218b(AbstractC0557j abstractC0557j) {
            super(abstractC0557j);
            ArrayList arrayList = new ArrayList();
            this.f24735j = arrayList;
            arrayList.add(HistoryListFragment.m7508Z(1));
            this.f24735j.add(HistoryListFragment.m7508Z(2));
            this.f24735j.add(HistoryListFragment.m7508Z(3));
        }

        @Override // androidx.viewpager.widget.AbstractC0842a
        /* renamed from: e */
        public int mo4974e() {
            return this.f24735j.size();
        }

        @Override // androidx.fragment.app.AbstractC0577p
        /* renamed from: v */
        public Fragment mo5492v(int i) {
            return this.f24735j.get(i);
        }
    }

    /* renamed from: R0 */
    private void m6113R0() {
        C5502v c5502v = new C5502v();
        c5502v.m8177d(this.f24730w.getCurrentItem() + 1);
        c5502v.m8178c(3);
        C8162c.m177c().m168l(c5502v);
    }

    /* renamed from: T0 */
    private void m6111T0() {
        this.f24728u.setOnClickListener(this);
        this.f24732y.setOnClickListener(this);
        this.f24733z.setOnClickListener(this);
    }

    /* renamed from: U0 */
    private void m6110U0() {
        TextView m15554J0 = m15554J0();
        this.f24728u = m15554J0;
        m15554J0.setVisibility(0);
        this.f24728u.setText(getResources().getString(R.string.edit));
        this.f24729v = (SlidingTabLayout) findViewById(R.id.tabLayout);
        this.f24730w = (ViewPager) findViewById(R.id.viewpager);
        this.f24731x = findViewById(R.id.favor_bottom_root_l);
        this.f24732y = (CheckBox) findViewById(R.id.favor_all_t);
        this.f24733z = (TextView) findViewById(R.id.favor_clear_t);
        m6109V0();
    }

    /* renamed from: V0 */
    private void m6109V0() {
        this.f24730w.setAdapter(new C6218b(m25370m0()));
        this.f24729v.m13317p(this.f24730w, new String[]{"今日", "七日", "更早"});
        this.f24730w.setOffscreenPageLimit(3);
        this.f24730w.addOnPageChangeListener(new C6217a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W0 */
    public void m6108W0(int i) {
        this.f24731x.setVisibility(8);
        C5502v c5502v = new C5502v();
        c5502v.m8177d(i + 1);
        c5502v.m8178c(4);
        C8162c.m177c().m168l(c5502v);
    }

    /* renamed from: X0 */
    private void m6107X0() {
        C5502v c5502v = new C5502v();
        c5502v.m8177d(this.f24730w.getCurrentItem() + 1);
        c5502v.m8178c(1);
        this.f24732y.setText("取消全选");
        C8162c.m177c().m168l(c5502v);
    }

    /* renamed from: Z0 */
    private void m6105Z0() {
        C5502v c5502v = new C5502v();
        c5502v.m8177d(this.f24730w.getCurrentItem() + 1);
        this.f24732y.setText("全选");
        c5502v.m8178c(2);
        C8162c.m177c().m168l(c5502v);
    }

    /* renamed from: S0 */
    public void m6112S0(int i) {
        if (i == 1 ? this.f24730w.getCurrentItem() == 0 : !(i == 2 ? this.f24730w.getCurrentItem() != 1 : i != 3 || this.f24730w.getCurrentItem() != 2)) {
            this.f24728u.setVisibility(8);
            this.f24728u.setText(getString(R.string.edit));
        }
        this.f24731x.setVisibility(8);
    }

    /* renamed from: Y0 */
    public void m6106Y0(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3 || this.f24730w.getCurrentItem() != 2) {
                    return;
                }
            } else if (this.f24730w.getCurrentItem() != 1) {
                return;
            }
        } else if (this.f24730w.getCurrentItem() != 0) {
            return;
        }
        this.f24728u.setVisibility(0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C5502v c5502v;
        int i;
        int id = view.getId();
        if (id == R.id.favor_all_t) {
            if (this.f24732y.isChecked()) {
                m6107X0();
            } else {
                m6105Z0();
            }
        } else if (id == R.id.favor_clear_t) {
            m6113R0();
        } else if (id != R.id.tvRight) {
        } else {
            if (this.f24728u.getText().equals(getResources().getString(R.string.edit))) {
                this.f24731x.setVisibility(0);
                this.f24728u.setText(getResources().getString(R.string.complete));
                c5502v = new C5502v();
                c5502v.m8177d(this.f24730w.getCurrentItem() + 1);
                i = 5;
            } else {
                this.f24731x.setVisibility(8);
                this.f24728u.setText(getResources().getString(R.string.edit));
                c5502v = new C5502v();
                c5502v.m8177d(this.f24730w.getCurrentItem() + 1);
                i = 6;
            }
            c5502v.m8178c(i);
            C8162c.m177c().m168l(c5502v);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_history);
        m15551M0();
        m15548P0(getString(R.string.my_brose));
        m6110U0();
        m6111T0();
    }
}
