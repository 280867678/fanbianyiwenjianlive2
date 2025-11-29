package com.niming.weipa.utils;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bilibili.boxing.AbsBoxingViewActivity;
import com.bilibili.boxing.Boxing;
import com.bilibili.boxing.model.BoxingManager;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing.model.entity.impl.ImageMedia;
import com.bilibili.boxing_impl.p130ui.BoxingRawImageFragment;
import com.bilibili.boxing_impl.view.HackyViewPager;
import com.lili.dwalulu.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class CBoxingViewActivity extends AbsBoxingViewActivity {

    /* renamed from: d */
    public static final String f29076d = "com.bilibili.boxing_impl.ui.BoxingViewActivity.type_back";

    /* renamed from: e */
    HackyViewPager f29077e;

    /* renamed from: f */
    ProgressBar f29078f;

    /* renamed from: g */
    private boolean f29079g;

    /* renamed from: h */
    private boolean f29080h;

    /* renamed from: i */
    private boolean f29081i;

    /* renamed from: j */
    private boolean f29082j = true;

    /* renamed from: k */
    private int f29083k;

    /* renamed from: l */
    private int f29084l;

    /* renamed from: m */
    private int f29085m;

    /* renamed from: n */
    private int f29086n;

    /* renamed from: o */
    private int f29087o;

    /* renamed from: p */
    private String f29088p;

    /* renamed from: q */
    private Toolbar f29089q;

    /* renamed from: r */
    private C5496a f29090r;

    /* renamed from: s */
    private ImageMedia f29091s;

    /* renamed from: t */
    private Button f29092t;

    /* renamed from: u */
    private ArrayList<BaseMedia> f29093u;

    /* renamed from: v */
    private ArrayList<BaseMedia> f29094v;

    /* renamed from: w */
    private MenuItem f29095w;

    @Override // com.bilibili.boxing.AbsBoxingViewActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_boxing_view);
        m6506j();
        m6505k();
        m6504l();
        mo6518a();
    }

    /* renamed from: j */
    private void m6506j() {
        this.f29089q = (Toolbar) findViewById(R.id.nav_top_bar);
        setSupportActionBar(this.f29089q);
        getSupportActionBar().mo38591c(true);
        this.f29089q.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.utils.CBoxingViewActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CBoxingViewActivity.this.onBackPressed();
            }
        });
        getSupportActionBar().mo38586d(false);
    }

    /* renamed from: k */
    private void m6505k() {
        this.f29094v = m28090g();
        this.f29088p = m28089h();
        this.f29085m = m28088i();
        this.f29080h = BoxingManager.m28020a().m28016b().m27971n();
        this.f29079g = BoxingManager.m28020a().m28016b().m27970o();
        this.f29087o = m28091f();
        if (!this.f29080h || this.f29093u != null) {
            this.f29093u = new ArrayList<>();
            this.f29093u.addAll(this.f29094v);
            return;
        }
        this.f29093u = new ArrayList<>();
    }

    /* renamed from: l */
    private void m6504l() {
        this.f29090r = new C5496a(getSupportFragmentManager());
        this.f29092t = (Button) findViewById(R.id.image_items_ok);
        this.f29077e = (HackyViewPager) findViewById(R.id.pager);
        this.f29078f = (ProgressBar) findViewById(R.id.loading);
        this.f29077e.setAdapter(this.f29090r);
        this.f29077e.m31144a(new C5497b());
        if (!this.f29079g) {
            findViewById(R.id.item_choose_layout).setVisibility(8);
            return;
        }
        m6503m();
        this.f29092t.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.utils.CBoxingViewActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CBoxingViewActivity.this.m6511a(false);
            }
        });
    }

    /* renamed from: m */
    private void m6503m() {
        if (this.f29093u != null && this.f29079g) {
            int size = this.f29094v.size();
            boolean z = true;
            this.f29092t.setText(getString(R.string.boxing_image_preview_ok_fmt, new Object[]{String.valueOf(size), String.valueOf(Math.max(this.f29094v.size(), this.f29087o))}));
            Button button = this.f29092t;
            if (size <= 0) {
                z = false;
            }
            button.setEnabled(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6511a(boolean z) {
        Intent intent = new Intent();
        intent.putParcelableArrayListExtra(Boxing.f10405a, this.f29094v);
        intent.putExtra("com.bilibili.boxing_impl.ui.BoxingViewActivity.type_back", z);
        setResult(-1, intent);
        finish();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        if (!this.f29079g) {
            return false;
        }
        getMenuInflater().inflate(R.menu.activity_boxing_image_viewer, menu);
        this.f29095w = menu.findItem(R.id.menu_image_item_selected);
        ImageMedia imageMedia = this.f29091s;
        if (imageMedia != null) {
            m6509b(imageMedia.m27933e());
            return true;
        }
        m6509b(false);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.menu_image_item_selected) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (this.f29091s == null) {
            return false;
        }
        if (this.f29094v.size() < this.f29087o || this.f29091s.m27933e()) {
            if (this.f29091s.m27933e()) {
                m6502n();
            } else if (!this.f29094v.contains(this.f29091s)) {
                if (this.f29091s.m27931f()) {
                    Toast.makeText(getApplicationContext(), (int) R.string.boxing_gif_too_big, 0).show();
                    return true;
                }
                this.f29091s.m27938a(true);
                this.f29094v.add(this.f29091s);
            }
            m6503m();
            m6509b(this.f29091s.m27933e());
            return true;
        }
        Toast.makeText(this, getString(R.string.boxing_max_image_over_fmt, new Object[]{Integer.valueOf(this.f29087o)}), 0).show();
        return true;
    }

    /* renamed from: n */
    private void m6502n() {
        if (this.f29094v.contains(this.f29091s)) {
            this.f29094v.remove(this.f29091s);
        }
        this.f29091s.m27938a(false);
    }

    /* renamed from: b */
    private void m6509b(boolean z) {
        if (this.f29079g) {
            this.f29095w.setIcon(z ? R.drawable.ic_boxing_checked : R.drawable.shape_boxing_unchecked);
        }
    }

    @Override // com.bilibili.boxing.AbsBoxingViewActivity
    /* renamed from: a */
    public void mo6518a() {
        if (!this.f29080h) {
            this.f29089q.setTitle(getString(R.string.boxing_image_preview_title_fmt, new Object[]{String.valueOf(this.f29085m + 1), String.valueOf(this.f29094v.size())}));
            this.f29078f.setVisibility(8);
            this.f29077e.setVisibility(0);
            this.f29090r.m6499a(this.f29093u);
            this.f29091s = (ImageMedia) this.f29094v.get(this.f29085m);
            int i = this.f29085m;
            if (i > 0 && i < this.f29094v.size()) {
                this.f29077e.mo6326a(this.f29085m, false);
                return;
            }
            return;
        }
        m6513a(this.f29088p, this.f29085m, this.f29083k);
        this.f29090r.m6499a(this.f29093u);
    }

    /* renamed from: a */
    private void m6513a(String str, int i, int i2) {
        this.f29086n = i;
        m28097a(i2, str);
    }

    @Override // com.bilibili.boxing.AbsBoxingViewActivity, com.bilibili.boxing.p125b.PickerContract.AbstractC1590b
    /* renamed from: a */
    public void mo6512a(@Nullable List<BaseMedia> list, int i) {
        if (list != null && i > 0) {
            this.f29093u.addAll(list);
            this.f29090r.m31094c();
            m28094a(this.f29093u, this.f29094v);
            m6501o();
            Toolbar toolbar = this.f29089q;
            if (toolbar != null && this.f29082j) {
                int i2 = this.f29086n + 1;
                this.f29086n = i2;
                toolbar.setTitle(getString(R.string.boxing_image_preview_title_fmt, new Object[]{String.valueOf(i2), String.valueOf(i)}));
                this.f29082j = false;
            }
            m6517a(i);
        }
    }

    /* renamed from: o */
    private void m6501o() {
        int i = this.f29085m;
        if (this.f29077e != null && i >= 0) {
            if (i < this.f29093u.size() && !this.f29081i) {
                this.f29077e.mo6326a(this.f29085m, false);
                this.f29091s = (ImageMedia) this.f29093u.get(i);
                this.f29078f.setVisibility(8);
                this.f29077e.setVisibility(0);
                this.f29081i = true;
                invalidateOptionsMenu();
            } else if (i >= this.f29093u.size()) {
                this.f29078f.setVisibility(0);
                this.f29077e.setVisibility(8);
            }
        }
    }

    /* renamed from: a */
    private void m6517a(int i) {
        this.f29084l = i;
        int i2 = this.f29083k;
        if (i2 <= this.f29084l / 1000) {
            this.f29083k = i2 + 1;
            m6513a(this.f29088p, this.f29085m, this.f29083k);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        ArrayList<BaseMedia> arrayList = this.f29094v;
        if (arrayList != null) {
            bundle.putParcelableArrayList(Boxing.f10405a, arrayList);
        }
        bundle.putString(Boxing.f10406b, this.f29088p);
        super.onSaveInstanceState(bundle);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m6511a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.niming.weipa.utils.CBoxingViewActivity$a */
    /* loaded from: classes2.dex */
    public class C5496a extends FragmentStatePagerAdapter {

        /* renamed from: f */
        private ArrayList<BaseMedia> f29099f;

        C5496a(FragmentManager gVar) {
            super(gVar);
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        /* renamed from: a */
        public Fragment mo6500a(int i) {
            return BoxingRawImageFragment.m27760a((ImageMedia) this.f29099f.get(i));
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        /* renamed from: b */
        public int mo4051b() {
            ArrayList<BaseMedia> arrayList = this.f29099f;
            if (arrayList == null) {
                return 0;
            }
            return arrayList.size();
        }

        /* renamed from: a */
        public void m6499a(ArrayList<BaseMedia> arrayList) {
            this.f29099f = arrayList;
            m31094c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.niming.weipa.utils.CBoxingViewActivity$b */
    /* loaded from: classes2.dex */
    public class C5497b extends ViewPager.C1088g {
        private C5497b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.C1088g, androidx.viewpager.widget.ViewPager.AbstractC1085d
        /* renamed from: a */
        public void mo4096a(int i) {
            if (CBoxingViewActivity.this.f29089q != null && i < CBoxingViewActivity.this.f29093u.size()) {
                Toolbar toolbar = CBoxingViewActivity.this.f29089q;
                CBoxingViewActivity cBoxingViewActivity = CBoxingViewActivity.this;
                Object[] objArr = new Object[2];
                objArr[0] = String.valueOf(i + 1);
                objArr[1] = String.valueOf(CBoxingViewActivity.this.f29080h ? CBoxingViewActivity.this.f29084l : CBoxingViewActivity.this.f29093u.size());
                toolbar.setTitle(cBoxingViewActivity.getString(R.string.boxing_image_preview_title_fmt, objArr));
                CBoxingViewActivity cBoxingViewActivity2 = CBoxingViewActivity.this;
                cBoxingViewActivity2.f29091s = (ImageMedia) cBoxingViewActivity2.f29093u.get(i);
                CBoxingViewActivity.this.invalidateOptionsMenu();
            }
        }
    }
}
