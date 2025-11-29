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
import androidx.fragment.app.g;
import androidx.fragment.app.l;
import androidx.viewpager.widget.ViewPager;
import com.bilibili.boxing.AbsBoxingViewActivity;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing.model.entity.impl.ImageMedia;
import com.bilibili.boxing_impl.view.HackyViewPager;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class CBoxingViewActivity extends AbsBoxingViewActivity {
    public static final String L0 = "com.bilibili.boxing_impl.ui.BoxingViewActivity.type_back";
    private int A0;
    private int B0;
    private int C0;
    private String D0;
    private Toolbar E0;
    private c F0;
    private ImageMedia G0;
    private Button H0;
    private ArrayList<BaseMedia> I0;
    private ArrayList<BaseMedia> J0;
    private MenuItem K0;
    HackyViewPager s0;
    ProgressBar t0;
    private boolean u0;
    private boolean v0;
    private boolean w0;
    private boolean x0 = true;
    private int y0;
    private int z0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CBoxingViewActivity.this.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CBoxingViewActivity.this.b(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class c extends l {
        private ArrayList<BaseMedia> o;

        c(g gVar) {
            super(gVar);
        }

        @Override // androidx.viewpager.widget.a
        public int a() {
            ArrayList<BaseMedia> arrayList = this.o;
            if (arrayList == null) {
                return 0;
            }
            return arrayList.size();
        }

        @Override // androidx.fragment.app.l
        public Fragment c(int i) {
            return com.bilibili.boxing_impl.ui.c.a((ImageMedia) this.o.get(i));
        }

        public void a(ArrayList<BaseMedia> arrayList) {
            this.o = arrayList;
            b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class d extends ViewPager.k {
        private d() {
        }

        @Override // androidx.viewpager.widget.ViewPager.k, androidx.viewpager.widget.ViewPager.h
        public void onPageSelected(int i) {
            if (CBoxingViewActivity.this.E0 != null && i < CBoxingViewActivity.this.I0.size()) {
                Toolbar toolbar = CBoxingViewActivity.this.E0;
                CBoxingViewActivity cBoxingViewActivity = CBoxingViewActivity.this;
                Object[] objArr = new Object[2];
                objArr[0] = String.valueOf(i + 1);
                objArr[1] = String.valueOf(CBoxingViewActivity.this.v0 ? CBoxingViewActivity.this.z0 : CBoxingViewActivity.this.I0.size());
                toolbar.setTitle(cBoxingViewActivity.getString(R.string.boxing_image_preview_title_fmt, objArr));
                CBoxingViewActivity cBoxingViewActivity2 = CBoxingViewActivity.this;
                cBoxingViewActivity2.G0 = (ImageMedia) cBoxingViewActivity2.I0.get(i);
                CBoxingViewActivity.this.invalidateOptionsMenu();
            }
        }

        /* synthetic */ d(CBoxingViewActivity cBoxingViewActivity, a aVar) {
            this();
        }
    }

    private void k() {
        if (this.J0.contains(this.G0)) {
            this.J0.remove(this.G0);
        }
        this.G0.setSelected(false);
    }

    private void l() {
        this.E0 = (Toolbar) findViewById(R.id.nav_top_bar);
        setSupportActionBar(this.E0);
        getSupportActionBar().d(true);
        this.E0.setNavigationOnClickListener(new a());
        getSupportActionBar().g(false);
    }

    private void m() {
        this.J0 = d();
        this.D0 = b();
        this.A0 = g();
        this.v0 = com.bilibili.boxing.g.b.b().a().r();
        this.u0 = com.bilibili.boxing.g.b.b().a().p();
        this.C0 = c();
        if (!this.v0 || this.I0 != null) {
            this.I0 = new ArrayList<>();
            this.I0.addAll(this.J0);
            return;
        }
        this.I0 = new ArrayList<>();
    }

    private void n() {
        this.F0 = new c(getSupportFragmentManager());
        this.H0 = (Button) findViewById(R.id.image_items_ok);
        this.s0 = (HackyViewPager) findViewById(R.id.pager);
        this.t0 = (ProgressBar) findViewById(R.id.loading);
        this.s0.setAdapter(this.F0);
        this.s0.a(new d(this, null));
        if (!this.u0) {
            findViewById(R.id.item_choose_layout).setVisibility(8);
            return;
        }
        o();
        this.H0.setOnClickListener(new b());
    }

    private void o() {
        if (this.I0 != null && this.u0) {
            int size = this.J0.size();
            boolean z = true;
            this.H0.setText(getString(R.string.boxing_image_preview_ok_fmt, new Object[]{String.valueOf(size), String.valueOf(Math.max(this.J0.size(), this.C0))}));
            Button button = this.H0;
            if (size <= 0) {
                z = false;
            }
            button.setEnabled(z);
        }
    }

    private void p() {
        int i = this.A0;
        if (this.s0 != null && i >= 0) {
            if (i < this.I0.size() && !this.w0) {
                this.s0.a(this.A0, false);
                this.G0 = (ImageMedia) this.I0.get(i);
                this.t0.setVisibility(8);
                this.s0.setVisibility(0);
                this.w0 = true;
                invalidateOptionsMenu();
            } else if (i >= this.I0.size()) {
                this.t0.setVisibility(0);
                this.s0.setVisibility(8);
            }
        }
    }

    @Override // com.bilibili.boxing.AbsBoxingViewActivity
    public void j() {
        if (!this.v0) {
            this.E0.setTitle(getString(R.string.boxing_image_preview_title_fmt, new Object[]{String.valueOf(this.A0 + 1), String.valueOf(this.J0.size())}));
            this.t0.setVisibility(8);
            this.s0.setVisibility(0);
            this.F0.a(this.I0);
            this.G0 = (ImageMedia) this.J0.get(this.A0);
            int i = this.A0;
            if (i > 0 && i < this.J0.size()) {
                this.s0.a(this.A0, false);
                return;
            }
            return;
        }
        a(this.D0, this.A0, this.y0);
        this.F0.a(this.I0);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        b(true);
    }

    @Override // com.bilibili.boxing.AbsBoxingViewActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_boxing_view);
        l();
        m();
        n();
        j();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        if (!this.u0) {
            return false;
        }
        getMenuInflater().inflate(R.menu.activity_boxing_image_viewer, menu);
        this.K0 = menu.findItem(R.id.menu_image_item_selected);
        ImageMedia imageMedia = this.G0;
        if (imageMedia != null) {
            c(imageMedia.isSelected());
            return true;
        }
        c(false);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.menu_image_item_selected) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (this.G0 == null) {
            return false;
        }
        if (this.J0.size() < this.C0 || this.G0.isSelected()) {
            if (this.G0.isSelected()) {
                k();
            } else if (!this.J0.contains(this.G0)) {
                if (this.G0.isGifOverSize()) {
                    Toast.makeText(getApplicationContext(), (int) R.string.boxing_gif_too_big, 0).show();
                    return true;
                }
                this.G0.setSelected(true);
                this.J0.add(this.G0);
            }
            o();
            c(this.G0.isSelected());
            return true;
        }
        Toast.makeText(this, getString(R.string.boxing_max_image_over_fmt, new Object[]{Integer.valueOf(this.C0)}), 0).show();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        ArrayList<BaseMedia> arrayList = this.J0;
        if (arrayList != null) {
            bundle.putParcelableArrayList(com.bilibili.boxing.b.f3345b, arrayList);
        }
        bundle.putString(com.bilibili.boxing.b.f3346c, this.D0);
        super.onSaveInstanceState(bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z) {
        Intent intent = new Intent();
        intent.putParcelableArrayListExtra(com.bilibili.boxing.b.f3345b, this.J0);
        intent.putExtra("com.bilibili.boxing_impl.ui.BoxingViewActivity.type_back", z);
        setResult(-1, intent);
        finish();
    }

    private void c(boolean z) {
        if (this.u0) {
            this.K0.setIcon(z ? R.drawable.ic_boxing_checked : R.drawable.shape_boxing_unchecked);
        }
    }

    private void a(String str, int i, int i2) {
        this.B0 = i;
        a(i2, str);
    }

    @Override // com.bilibili.boxing.AbsBoxingViewActivity, com.bilibili.boxing.h.a.b
    public void a(@Nullable List<BaseMedia> list, int i) {
        if (list != null && i > 0) {
            this.I0.addAll(list);
            this.F0.b();
            a(this.I0, this.J0);
            p();
            Toolbar toolbar = this.E0;
            if (toolbar != null && this.x0) {
                int i2 = this.B0 + 1;
                this.B0 = i2;
                toolbar.setTitle(getString(R.string.boxing_image_preview_title_fmt, new Object[]{String.valueOf(i2), String.valueOf(i)}));
                this.x0 = false;
            }
            a(i);
        }
    }

    private void a(int i) {
        this.z0 = i;
        int i2 = this.y0;
        if (i2 <= this.z0 / 1000) {
            this.y0 = i2 + 1;
            a(this.D0, this.A0, this.y0);
        }
    }
}
