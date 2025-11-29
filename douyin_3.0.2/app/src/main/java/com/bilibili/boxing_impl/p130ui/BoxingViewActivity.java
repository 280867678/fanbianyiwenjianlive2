package com.bilibili.boxing_impl.p130ui;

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
import com.bilibili.boxing_impl.BoxingResHelper;
import com.bilibili.boxing_impl.C1612R;
import com.bilibili.boxing_impl.view.HackyViewPager;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bilibili.boxing_impl.ui.BoxingViewActivity */
/* loaded from: classes.dex */
public class BoxingViewActivity extends AbsBoxingViewActivity {

    /* renamed from: d */
    public static final String f10614d = "com.bilibili.boxing_impl.ui.BoxingViewActivity.type_back";

    /* renamed from: e */
    HackyViewPager f10615e;

    /* renamed from: f */
    ProgressBar f10616f;

    /* renamed from: g */
    private boolean f10617g;

    /* renamed from: h */
    private boolean f10618h;

    /* renamed from: i */
    private boolean f10619i;

    /* renamed from: j */
    private boolean f10620j = true;

    /* renamed from: k */
    private int f10621k;

    /* renamed from: l */
    private int f10622l;

    /* renamed from: m */
    private int f10623m;

    /* renamed from: n */
    private int f10624n;

    /* renamed from: o */
    private int f10625o;

    /* renamed from: p */
    private String f10626p;

    /* renamed from: q */
    private Toolbar f10627q;

    /* renamed from: r */
    private C1629a f10628r;

    /* renamed from: s */
    private ImageMedia f10629s;

    /* renamed from: t */
    private Button f10630t;

    /* renamed from: u */
    private ArrayList<BaseMedia> f10631u;

    /* renamed from: v */
    private ArrayList<BaseMedia> f10632v;

    /* renamed from: w */
    private MenuItem f10633w;

    @Override // com.bilibili.boxing.AbsBoxingViewActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1612R.C1615layout.activity_boxing_view);
        m27777j();
        m27776k();
        m27775l();
        mo6518a();
    }

    /* renamed from: j */
    private void m27777j() {
        this.f10627q = (Toolbar) findViewById(C1612R.C1614id.nav_top_bar);
        setSupportActionBar(this.f10627q);
        getSupportActionBar().mo38591c(true);
        this.f10627q.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.bilibili.boxing_impl.ui.BoxingViewActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BoxingViewActivity.this.onBackPressed();
            }
        });
        getSupportActionBar().mo38586d(false);
    }

    /* renamed from: k */
    private void m27776k() {
        ArrayList<BaseMedia> arrayList;
        this.f10632v = m28090g();
        this.f10626p = m28089h();
        this.f10623m = m28088i();
        this.f10618h = BoxingManager.m28020a().m28016b().m27971n();
        this.f10617g = BoxingManager.m28020a().m28016b().m27970o();
        this.f10625o = m28091f();
        this.f10631u = new ArrayList<>();
        if (!this.f10618h && (arrayList = this.f10632v) != null) {
            this.f10631u.addAll(arrayList);
        }
    }

    /* renamed from: l */
    private void m27775l() {
        this.f10628r = new C1629a(getSupportFragmentManager());
        this.f10630t = (Button) findViewById(C1612R.C1614id.image_items_ok);
        this.f10615e = (HackyViewPager) findViewById(C1612R.C1614id.pager);
        this.f10616f = (ProgressBar) findViewById(C1612R.C1614id.loading);
        this.f10615e.setAdapter(this.f10628r);
        this.f10615e.m31144a(new C1630b());
        if (!this.f10617g) {
            findViewById(C1612R.C1614id.item_choose_layout).setVisibility(8);
            return;
        }
        m27774m();
        this.f10630t.setOnClickListener(new View.OnClickListener() { // from class: com.bilibili.boxing_impl.ui.BoxingViewActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BoxingViewActivity.this.m27782a(false);
            }
        });
    }

    /* renamed from: m */
    private void m27774m() {
        if (this.f10617g) {
            int size = this.f10632v.size();
            boolean z = true;
            this.f10630t.setText(getString(C1612R.string.boxing_image_preview_ok_fmt, new Object[]{String.valueOf(size), String.valueOf(Math.max(this.f10632v.size(), this.f10625o))}));
            Button button = this.f10630t;
            if (size <= 0) {
                z = false;
            }
            button.setEnabled(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m27782a(boolean z) {
        Intent intent = new Intent();
        intent.putParcelableArrayListExtra(Boxing.f10405a, this.f10632v);
        intent.putExtra("com.bilibili.boxing_impl.ui.BoxingViewActivity.type_back", z);
        setResult(-1, intent);
        finish();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        if (!this.f10617g) {
            return false;
        }
        getMenuInflater().inflate(C1612R.C1616menu.activity_boxing_image_viewer, menu);
        this.f10633w = menu.findItem(C1612R.C1614id.menu_image_item_selected);
        ImageMedia imageMedia = this.f10629s;
        if (imageMedia != null) {
            m27780b(imageMedia.m27933e());
            return true;
        }
        m27780b(false);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != C1612R.C1614id.menu_image_item_selected) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (this.f10629s == null) {
            return false;
        }
        if (this.f10632v.size() < this.f10625o || this.f10629s.m27933e()) {
            if (this.f10629s.m27933e()) {
                m27773n();
            } else if (!this.f10632v.contains(this.f10629s)) {
                if (this.f10629s.m27931f()) {
                    Toast.makeText(getApplicationContext(), C1612R.string.boxing_gif_too_big, 0).show();
                    return true;
                }
                this.f10629s.m27938a(true);
                this.f10632v.add(this.f10629s);
            }
            m27774m();
            m27780b(this.f10629s.m27933e());
            return true;
        }
        Toast.makeText(this, getString(C1612R.string.boxing_max_image_over_fmt, new Object[]{Integer.valueOf(this.f10625o)}), 0).show();
        return true;
    }

    /* renamed from: n */
    private void m27773n() {
        if (this.f10632v.contains(this.f10629s)) {
            this.f10632v.remove(this.f10629s);
        }
        this.f10629s.m27938a(false);
    }

    /* renamed from: b */
    private void m27780b(boolean z) {
        if (this.f10617g) {
            this.f10633w.setIcon(z ? BoxingResHelper.m27821a() : BoxingResHelper.m27820b());
        }
    }

    @Override // com.bilibili.boxing.AbsBoxingViewActivity
    /* renamed from: a */
    public void mo6518a() {
        if (!this.f10618h) {
            this.f10629s = (ImageMedia) this.f10632v.get(this.f10623m);
            this.f10627q.setTitle(getString(C1612R.string.boxing_image_preview_title_fmt, new Object[]{String.valueOf(this.f10623m + 1), String.valueOf(this.f10632v.size())}));
            this.f10616f.setVisibility(8);
            this.f10615e.setVisibility(0);
            this.f10628r.m27771a(this.f10631u);
            int i = this.f10623m;
            if (i > 0 && i < this.f10632v.size()) {
                this.f10615e.mo6326a(this.f10623m, false);
                return;
            }
            return;
        }
        m27783a(this.f10626p, this.f10623m, this.f10621k);
        this.f10628r.m27771a(this.f10631u);
    }

    /* renamed from: a */
    private void m27783a(String str, int i, int i2) {
        this.f10624n = i;
        m28097a(i2, str);
    }

    @Override // com.bilibili.boxing.AbsBoxingViewActivity, com.bilibili.boxing.p125b.PickerContract.AbstractC1590b
    /* renamed from: a */
    public void mo6512a(@Nullable List<BaseMedia> list, int i) {
        if (list != null && i > 0) {
            this.f10631u.addAll(list);
            this.f10628r.m31094c();
            m28094a(this.f10631u, this.f10632v);
            m27772o();
            Toolbar toolbar = this.f10627q;
            if (toolbar != null && this.f10620j) {
                int i2 = C1612R.string.boxing_image_preview_title_fmt;
                int i3 = this.f10624n + 1;
                this.f10624n = i3;
                toolbar.setTitle(getString(i2, new Object[]{String.valueOf(i3), String.valueOf(i)}));
                this.f10620j = false;
            }
            m27787a(i);
        }
    }

    /* renamed from: o */
    private void m27772o() {
        int i = this.f10623m;
        if (this.f10615e != null && i >= 0) {
            if (i < this.f10631u.size() && !this.f10619i) {
                this.f10615e.mo6326a(this.f10623m, false);
                this.f10629s = (ImageMedia) this.f10631u.get(i);
                this.f10616f.setVisibility(8);
                this.f10615e.setVisibility(0);
                this.f10619i = true;
                invalidateOptionsMenu();
            } else if (i >= this.f10631u.size()) {
                this.f10616f.setVisibility(0);
                this.f10615e.setVisibility(8);
            }
        }
    }

    /* renamed from: a */
    private void m27787a(int i) {
        this.f10622l = i;
        int i2 = this.f10621k;
        if (i2 <= this.f10622l / 1000) {
            this.f10621k = i2 + 1;
            m27783a(this.f10626p, this.f10623m, this.f10621k);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        ArrayList<BaseMedia> arrayList = this.f10632v;
        if (arrayList != null) {
            bundle.putParcelableArrayList(Boxing.f10405a, arrayList);
        }
        bundle.putString(Boxing.f10406b, this.f10626p);
        super.onSaveInstanceState(bundle);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m27782a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bilibili.boxing_impl.ui.BoxingViewActivity$a */
    /* loaded from: classes.dex */
    public class C1629a extends FragmentStatePagerAdapter {

        /* renamed from: f */
        private ArrayList<BaseMedia> f10637f;

        C1629a(FragmentManager gVar) {
            super(gVar);
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        /* renamed from: a */
        public Fragment mo6500a(int i) {
            return BoxingRawImageFragment.m27760a((ImageMedia) this.f10637f.get(i));
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        /* renamed from: b */
        public int mo4051b() {
            ArrayList<BaseMedia> arrayList = this.f10637f;
            if (arrayList == null) {
                return 0;
            }
            return arrayList.size();
        }

        /* renamed from: a */
        public void m27771a(ArrayList<BaseMedia> arrayList) {
            this.f10637f = arrayList;
            m31094c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bilibili.boxing_impl.ui.BoxingViewActivity$b */
    /* loaded from: classes.dex */
    public class C1630b extends ViewPager.C1088g {
        private C1630b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.C1088g, androidx.viewpager.widget.ViewPager.AbstractC1085d
        /* renamed from: a */
        public void mo4096a(int i) {
            if (BoxingViewActivity.this.f10627q != null && i < BoxingViewActivity.this.f10631u.size()) {
                Toolbar toolbar = BoxingViewActivity.this.f10627q;
                BoxingViewActivity boxingViewActivity = BoxingViewActivity.this;
                int i2 = C1612R.string.boxing_image_preview_title_fmt;
                Object[] objArr = new Object[2];
                objArr[0] = String.valueOf(i + 1);
                objArr[1] = String.valueOf(BoxingViewActivity.this.f10618h ? BoxingViewActivity.this.f10622l : BoxingViewActivity.this.f10631u.size());
                toolbar.setTitle(boxingViewActivity.getString(i2, objArr));
                BoxingViewActivity boxingViewActivity2 = BoxingViewActivity.this;
                boxingViewActivity2.f10629s = (ImageMedia) boxingViewActivity2.f10631u.get(i);
                BoxingViewActivity.this.invalidateOptionsMenu();
            }
        }
    }
}
