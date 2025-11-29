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
import com.bilibili.boxing_impl.p137ui.BoxingRawImageFragment;
import com.bilibili.boxing_impl.view.HackyViewPager;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class CBoxingViewActivity extends AbsBoxingViewActivity {

    /* renamed from: d */
    public static final String f32563d = "com.bilibili.boxing_impl.ui.BoxingViewActivity.type_back";

    /* renamed from: e */
    HackyViewPager f32564e;

    /* renamed from: f */
    ProgressBar f32565f;

    /* renamed from: g */
    private boolean f32566g;

    /* renamed from: h */
    private boolean f32567h;

    /* renamed from: i */
    private boolean f32568i;

    /* renamed from: j */
    private boolean f32569j = true;

    /* renamed from: k */
    private int f32570k;

    /* renamed from: l */
    private int f32571l;

    /* renamed from: m */
    private int f32572m;

    /* renamed from: n */
    private int f32573n;

    /* renamed from: o */
    private int f32574o;

    /* renamed from: p */
    private String f32575p;

    /* renamed from: q */
    private Toolbar f32576q;

    /* renamed from: r */
    private C6533a f32577r;

    /* renamed from: s */
    private ImageMedia f32578s;

    /* renamed from: t */
    private Button f32579t;

    /* renamed from: u */
    private ArrayList<BaseMedia> f32580u;

    /* renamed from: v */
    private ArrayList<BaseMedia> f32581v;

    /* renamed from: w */
    private MenuItem f32582w;

    @Override // com.bilibili.boxing.AbsBoxingViewActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_boxing_view);
        m6681j();
        m6680k();
        m6679l();
        mo6693a();
    }

    /* renamed from: j */
    private void m6681j() {
        this.f32576q = (Toolbar) findViewById(R.id.nav_top_bar);
        setSupportActionBar(this.f32576q);
        getSupportActionBar().mo43515c(true);
        this.f32576q.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.utils.CBoxingViewActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CBoxingViewActivity.this.onBackPressed();
            }
        });
        getSupportActionBar().mo43510d(false);
    }

    /* renamed from: k */
    private void m6680k() {
        this.f32581v = m31940g();
        this.f32575p = m31939h();
        this.f32572m = m31938i();
        this.f32567h = BoxingManager.m31870a().m31866b().m31817p();
        this.f32566g = BoxingManager.m31870a().m31866b().m31816q();
        this.f32574o = m31941f();
        if (!this.f32567h || this.f32580u != null) {
            this.f32580u = new ArrayList<>();
            this.f32580u.addAll(this.f32581v);
            return;
        }
        this.f32580u = new ArrayList<>();
    }

    /* renamed from: l */
    private void m6679l() {
        this.f32577r = new C6533a(getSupportFragmentManager());
        this.f32579t = (Button) findViewById(R.id.image_items_ok);
        this.f32564e = (HackyViewPager) findViewById(R.id.pager);
        this.f32565f = (ProgressBar) findViewById(R.id.loading);
        this.f32564e.setAdapter(this.f32577r);
        this.f32564e.m35130a(new C6534b());
        if (!this.f32566g) {
            findViewById(R.id.item_choose_layout).setVisibility(8);
            return;
        }
        m6678m();
        this.f32579t.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.utils.CBoxingViewActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CBoxingViewActivity.this.m6686a(false);
            }
        });
    }

    /* renamed from: m */
    private void m6678m() {
        if (this.f32580u != null && this.f32566g) {
            int size = this.f32581v.size();
            boolean z = true;
            this.f32579t.setText(getString(R.string.boxing_image_preview_ok_fmt, new Object[]{String.valueOf(size), String.valueOf(Math.max(this.f32581v.size(), this.f32574o))}));
            Button button = this.f32579t;
            if (size <= 0) {
                z = false;
            }
            button.setEnabled(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6686a(boolean z) {
        Intent intent = new Intent();
        intent.putParcelableArrayListExtra(Boxing.f11935a, this.f32581v);
        intent.putExtra("com.bilibili.boxing_impl.ui.BoxingViewActivity.type_back", z);
        setResult(-1, intent);
        finish();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        if (!this.f32566g) {
            return false;
        }
        getMenuInflater().inflate(R.menu.activity_boxing_image_viewer, menu);
        this.f32582w = menu.findItem(R.id.menu_image_item_selected);
        ImageMedia imageMedia = this.f32578s;
        if (imageMedia != null) {
            m6684b(imageMedia.isSelected());
            return true;
        }
        m6684b(false);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.menu_image_item_selected) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (this.f32578s == null) {
            return false;
        }
        if (this.f32581v.size() < this.f32574o || this.f32578s.isSelected()) {
            if (this.f32578s.isSelected()) {
                m6677n();
            } else if (!this.f32581v.contains(this.f32578s)) {
                if (this.f32578s.isGifOverSize()) {
                    Toast.makeText(getApplicationContext(), (int) R.string.boxing_gif_too_big, 0).show();
                    return true;
                }
                this.f32578s.setSelected(true);
                this.f32581v.add(this.f32578s);
            }
            m6678m();
            m6684b(this.f32578s.isSelected());
            return true;
        }
        Toast.makeText(this, getString(R.string.boxing_max_image_over_fmt, new Object[]{Integer.valueOf(this.f32574o)}), 0).show();
        return true;
    }

    /* renamed from: n */
    private void m6677n() {
        if (this.f32581v.contains(this.f32578s)) {
            this.f32581v.remove(this.f32578s);
        }
        this.f32578s.setSelected(false);
    }

    /* renamed from: b */
    private void m6684b(boolean z) {
        if (this.f32566g) {
            this.f32582w.setIcon(z ? R.drawable.ic_boxing_checked : R.drawable.shape_boxing_unchecked);
        }
    }

    @Override // com.bilibili.boxing.AbsBoxingViewActivity
    /* renamed from: a */
    public void mo6693a() {
        if (!this.f32567h) {
            this.f32576q.setTitle(getString(R.string.boxing_image_preview_title_fmt, new Object[]{String.valueOf(this.f32572m + 1), String.valueOf(this.f32581v.size())}));
            this.f32565f.setVisibility(8);
            this.f32564e.setVisibility(0);
            this.f32577r.m6674a(this.f32580u);
            this.f32578s = (ImageMedia) this.f32581v.get(this.f32572m);
            int i = this.f32572m;
            if (i > 0 && i < this.f32581v.size()) {
                this.f32564e.mo6375a(this.f32572m, false);
                return;
            }
            return;
        }
        m6688a(this.f32575p, this.f32572m, this.f32570k);
        this.f32577r.m6674a(this.f32580u);
    }

    /* renamed from: a */
    private void m6688a(String str, int i, int i2) {
        this.f32573n = i;
        m31947a(i2, str);
    }

    @Override // com.bilibili.boxing.AbsBoxingViewActivity, com.bilibili.boxing.p132b.PickerContract.AbstractC1802b
    /* renamed from: a */
    public void mo6687a(@Nullable List<BaseMedia> list, int i) {
        if (list != null && i > 0) {
            this.f32580u.addAll(list);
            this.f32577r.m35079c();
            m31944a(this.f32580u, this.f32581v);
            m6676o();
            Toolbar toolbar = this.f32576q;
            if (toolbar != null && this.f32569j) {
                int i2 = this.f32573n + 1;
                this.f32573n = i2;
                toolbar.setTitle(getString(R.string.boxing_image_preview_title_fmt, new Object[]{String.valueOf(i2), String.valueOf(i)}));
                this.f32569j = false;
            }
            m6692a(i);
        }
    }

    /* renamed from: o */
    private void m6676o() {
        int i = this.f32572m;
        if (this.f32564e != null && i >= 0) {
            if (i < this.f32580u.size() && !this.f32568i) {
                this.f32564e.mo6375a(this.f32572m, false);
                this.f32578s = (ImageMedia) this.f32580u.get(i);
                this.f32565f.setVisibility(8);
                this.f32564e.setVisibility(0);
                this.f32568i = true;
                invalidateOptionsMenu();
            } else if (i >= this.f32580u.size()) {
                this.f32565f.setVisibility(0);
                this.f32564e.setVisibility(8);
            }
        }
    }

    /* renamed from: a */
    private void m6692a(int i) {
        this.f32571l = i;
        int i2 = this.f32570k;
        if (i2 <= this.f32571l / 1000) {
            this.f32570k = i2 + 1;
            m6688a(this.f32575p, this.f32572m, this.f32570k);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        ArrayList<BaseMedia> arrayList = this.f32581v;
        if (arrayList != null) {
            bundle.putParcelableArrayList(Boxing.f11935a, arrayList);
        }
        bundle.putString(Boxing.f11936b, this.f32575p);
        super.onSaveInstanceState(bundle);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m6686a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.niming.weipa.utils.CBoxingViewActivity$a */
    /* loaded from: classes2.dex */
    public class C6533a extends FragmentStatePagerAdapter {

        /* renamed from: f */
        private ArrayList<BaseMedia> f32586f;

        C6533a(FragmentManager gVar) {
            super(gVar);
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        /* renamed from: a */
        public Fragment mo6675a(int i) {
            return BoxingRawImageFragment.m31639a((ImageMedia) this.f32586f.get(i));
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        /* renamed from: b */
        public int mo6275b() {
            ArrayList<BaseMedia> arrayList = this.f32586f;
            if (arrayList == null) {
                return 0;
            }
            return arrayList.size();
        }

        /* renamed from: a */
        public void m6674a(ArrayList<BaseMedia> arrayList) {
            this.f32586f = arrayList;
            m35079c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.niming.weipa.utils.CBoxingViewActivity$b */
    /* loaded from: classes2.dex */
    public class C6534b extends ViewPager.C1249g {
        private C6534b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.C1249g, androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6019a(int i) {
            if (CBoxingViewActivity.this.f32576q != null && i < CBoxingViewActivity.this.f32580u.size()) {
                Toolbar toolbar = CBoxingViewActivity.this.f32576q;
                CBoxingViewActivity cBoxingViewActivity = CBoxingViewActivity.this;
                Object[] objArr = new Object[2];
                objArr[0] = String.valueOf(i + 1);
                objArr[1] = String.valueOf(CBoxingViewActivity.this.f32567h ? CBoxingViewActivity.this.f32571l : CBoxingViewActivity.this.f32580u.size());
                toolbar.setTitle(cBoxingViewActivity.getString(R.string.boxing_image_preview_title_fmt, objArr));
                CBoxingViewActivity cBoxingViewActivity2 = CBoxingViewActivity.this;
                cBoxingViewActivity2.f32578s = (ImageMedia) cBoxingViewActivity2.f32580u.get(i);
                CBoxingViewActivity.this.invalidateOptionsMenu();
            }
        }
    }
}
