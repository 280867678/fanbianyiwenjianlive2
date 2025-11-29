package com.bilibili.boxing_impl.p137ui;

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
import com.bilibili.boxing_impl.C1824R;
import com.bilibili.boxing_impl.view.HackyViewPager;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bilibili.boxing_impl.ui.BoxingViewActivity */
/* loaded from: classes.dex */
public class BoxingViewActivity extends AbsBoxingViewActivity {

    /* renamed from: d */
    public static final String f12132d = "com.bilibili.boxing_impl.ui.BoxingViewActivity.type_back";

    /* renamed from: e */
    HackyViewPager f12133e;

    /* renamed from: f */
    ProgressBar f12134f;

    /* renamed from: g */
    private boolean f12135g;

    /* renamed from: h */
    private boolean f12136h;

    /* renamed from: i */
    private boolean f12137i;

    /* renamed from: j */
    private boolean f12138j = true;

    /* renamed from: k */
    private int f12139k;

    /* renamed from: l */
    private int f12140l;

    /* renamed from: m */
    private int f12141m;

    /* renamed from: n */
    private int f12142n;

    /* renamed from: o */
    private int f12143o;

    /* renamed from: p */
    private String f12144p;

    /* renamed from: q */
    private Toolbar f12145q;

    /* renamed from: r */
    private C1841a f12146r;

    /* renamed from: s */
    private ImageMedia f12147s;

    /* renamed from: t */
    private Button f12148t;

    /* renamed from: u */
    private ArrayList<BaseMedia> f12149u;

    /* renamed from: v */
    private ArrayList<BaseMedia> f12150v;

    /* renamed from: w */
    private MenuItem f12151w;

    @Override // com.bilibili.boxing.AbsBoxingViewActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1824R.C1827layout.activity_boxing_view);
        m31656j();
        m31655k();
        m31654l();
        mo6693a();
    }

    /* renamed from: j */
    private void m31656j() {
        this.f12145q = (Toolbar) findViewById(C1824R.C1826id.nav_top_bar);
        setSupportActionBar(this.f12145q);
        getSupportActionBar().mo43515c(true);
        this.f12145q.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.bilibili.boxing_impl.ui.BoxingViewActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BoxingViewActivity.this.onBackPressed();
            }
        });
        getSupportActionBar().mo43510d(false);
    }

    /* renamed from: k */
    private void m31655k() {
        ArrayList<BaseMedia> arrayList;
        this.f12150v = m31940g();
        this.f12144p = m31939h();
        this.f12141m = m31938i();
        this.f12136h = BoxingManager.m31870a().m31866b().m31817p();
        this.f12135g = BoxingManager.m31870a().m31866b().m31816q();
        this.f12143o = m31941f();
        this.f12149u = new ArrayList<>();
        if (!this.f12136h && (arrayList = this.f12150v) != null) {
            this.f12149u.addAll(arrayList);
        }
    }

    /* renamed from: l */
    private void m31654l() {
        this.f12146r = new C1841a(getSupportFragmentManager());
        this.f12148t = (Button) findViewById(C1824R.C1826id.image_items_ok);
        this.f12133e = (HackyViewPager) findViewById(C1824R.C1826id.pager);
        this.f12134f = (ProgressBar) findViewById(C1824R.C1826id.loading);
        this.f12133e.setAdapter(this.f12146r);
        this.f12133e.m35130a(new C1842b());
        if (!this.f12135g) {
            findViewById(C1824R.C1826id.item_choose_layout).setVisibility(8);
            return;
        }
        m31653m();
        this.f12148t.setOnClickListener(new View.OnClickListener() { // from class: com.bilibili.boxing_impl.ui.BoxingViewActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BoxingViewActivity.this.m31661a(false);
            }
        });
    }

    /* renamed from: m */
    private void m31653m() {
        if (this.f12135g) {
            int size = this.f12150v.size();
            boolean z = true;
            this.f12148t.setText(getString(C1824R.string.boxing_image_preview_ok_fmt, new Object[]{String.valueOf(size), String.valueOf(Math.max(this.f12150v.size(), this.f12143o))}));
            Button button = this.f12148t;
            if (size <= 0) {
                z = false;
            }
            button.setEnabled(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m31661a(boolean z) {
        Intent intent = new Intent();
        intent.putParcelableArrayListExtra(Boxing.f11935a, this.f12150v);
        intent.putExtra("com.bilibili.boxing_impl.ui.BoxingViewActivity.type_back", z);
        setResult(-1, intent);
        finish();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        if (!this.f12135g) {
            return false;
        }
        getMenuInflater().inflate(C1824R.C1828menu.activity_boxing_image_viewer, menu);
        this.f12151w = menu.findItem(C1824R.C1826id.menu_image_item_selected);
        ImageMedia imageMedia = this.f12147s;
        if (imageMedia != null) {
            m31659b(imageMedia.isSelected());
            return true;
        }
        m31659b(false);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != C1824R.C1826id.menu_image_item_selected) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (this.f12147s == null) {
            return false;
        }
        if (this.f12150v.size() < this.f12143o || this.f12147s.isSelected()) {
            if (this.f12147s.isSelected()) {
                m31652n();
            } else if (!this.f12150v.contains(this.f12147s)) {
                if (this.f12147s.isGifOverSize()) {
                    Toast.makeText(getApplicationContext(), C1824R.string.boxing_gif_too_big, 0).show();
                    return true;
                }
                this.f12147s.setSelected(true);
                this.f12150v.add(this.f12147s);
            }
            m31653m();
            m31659b(this.f12147s.isSelected());
            return true;
        }
        Toast.makeText(this, getString(C1824R.string.boxing_max_image_over_fmt, new Object[]{Integer.valueOf(this.f12143o)}), 0).show();
        return true;
    }

    /* renamed from: n */
    private void m31652n() {
        if (this.f12150v.contains(this.f12147s)) {
            this.f12150v.remove(this.f12147s);
        }
        this.f12147s.setSelected(false);
    }

    /* renamed from: b */
    private void m31659b(boolean z) {
        if (this.f12135g) {
            this.f12151w.setIcon(z ? BoxingResHelper.m31700a() : BoxingResHelper.m31699b());
        }
    }

    @Override // com.bilibili.boxing.AbsBoxingViewActivity
    /* renamed from: a */
    public void mo6693a() {
        if (!this.f12136h) {
            this.f12147s = (ImageMedia) this.f12150v.get(this.f12141m);
            this.f12145q.setTitle(getString(C1824R.string.boxing_image_preview_title_fmt, new Object[]{String.valueOf(this.f12141m + 1), String.valueOf(this.f12150v.size())}));
            this.f12134f.setVisibility(8);
            this.f12133e.setVisibility(0);
            this.f12146r.m31650a(this.f12149u);
            int i = this.f12141m;
            if (i > 0 && i < this.f12150v.size()) {
                this.f12133e.mo6375a(this.f12141m, false);
                return;
            }
            return;
        }
        m31662a(this.f12144p, this.f12141m, this.f12139k);
        this.f12146r.m31650a(this.f12149u);
    }

    /* renamed from: a */
    private void m31662a(String str, int i, int i2) {
        this.f12142n = i;
        m31947a(i2, str);
    }

    @Override // com.bilibili.boxing.AbsBoxingViewActivity, com.bilibili.boxing.p132b.PickerContract.AbstractC1802b
    /* renamed from: a */
    public void mo6687a(@Nullable List<BaseMedia> list, int i) {
        if (list != null && i > 0) {
            this.f12149u.addAll(list);
            this.f12146r.m35079c();
            m31944a(this.f12149u, this.f12150v);
            m31651o();
            Toolbar toolbar = this.f12145q;
            if (toolbar != null && this.f12138j) {
                int i2 = C1824R.string.boxing_image_preview_title_fmt;
                int i3 = this.f12142n + 1;
                this.f12142n = i3;
                toolbar.setTitle(getString(i2, new Object[]{String.valueOf(i3), String.valueOf(i)}));
                this.f12138j = false;
            }
            m31666a(i);
        }
    }

    /* renamed from: o */
    private void m31651o() {
        int i = this.f12141m;
        if (this.f12133e != null && i >= 0) {
            if (i < this.f12149u.size() && !this.f12137i) {
                this.f12133e.mo6375a(this.f12141m, false);
                this.f12147s = (ImageMedia) this.f12149u.get(i);
                this.f12134f.setVisibility(8);
                this.f12133e.setVisibility(0);
                this.f12137i = true;
                invalidateOptionsMenu();
            } else if (i >= this.f12149u.size()) {
                this.f12134f.setVisibility(0);
                this.f12133e.setVisibility(8);
            }
        }
    }

    /* renamed from: a */
    private void m31666a(int i) {
        this.f12140l = i;
        int i2 = this.f12139k;
        if (i2 <= this.f12140l / 1000) {
            this.f12139k = i2 + 1;
            m31662a(this.f12144p, this.f12141m, this.f12139k);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        ArrayList<BaseMedia> arrayList = this.f12150v;
        if (arrayList != null) {
            bundle.putParcelableArrayList(Boxing.f11935a, arrayList);
        }
        bundle.putString(Boxing.f11936b, this.f12144p);
        super.onSaveInstanceState(bundle);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m31661a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bilibili.boxing_impl.ui.BoxingViewActivity$a */
    /* loaded from: classes.dex */
    public class C1841a extends FragmentStatePagerAdapter {

        /* renamed from: f */
        private ArrayList<BaseMedia> f12155f;

        C1841a(FragmentManager gVar) {
            super(gVar);
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        /* renamed from: a */
        public Fragment mo6675a(int i) {
            return BoxingRawImageFragment.m31639a((ImageMedia) this.f12155f.get(i));
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        /* renamed from: b */
        public int mo6275b() {
            ArrayList<BaseMedia> arrayList = this.f12155f;
            if (arrayList == null) {
                return 0;
            }
            return arrayList.size();
        }

        /* renamed from: a */
        public void m31650a(ArrayList<BaseMedia> arrayList) {
            this.f12155f = arrayList;
            m35079c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bilibili.boxing_impl.ui.BoxingViewActivity$b */
    /* loaded from: classes.dex */
    public class C1842b extends ViewPager.C1249g {
        private C1842b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.C1249g, androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6019a(int i) {
            if (BoxingViewActivity.this.f12145q != null && i < BoxingViewActivity.this.f12149u.size()) {
                Toolbar toolbar = BoxingViewActivity.this.f12145q;
                BoxingViewActivity boxingViewActivity = BoxingViewActivity.this;
                int i2 = C1824R.string.boxing_image_preview_title_fmt;
                Object[] objArr = new Object[2];
                objArr[0] = String.valueOf(i + 1);
                objArr[1] = String.valueOf(BoxingViewActivity.this.f12136h ? BoxingViewActivity.this.f12140l : BoxingViewActivity.this.f12149u.size());
                toolbar.setTitle(boxingViewActivity.getString(i2, objArr));
                BoxingViewActivity boxingViewActivity2 = BoxingViewActivity.this;
                boxingViewActivity2.f12147s = (ImageMedia) boxingViewActivity2.f12149u.get(i);
                BoxingViewActivity.this.invalidateOptionsMenu();
            }
        }
    }
}
