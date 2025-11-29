package com.slzhibo.library.ui.view.widget.matisse.internal.p021ui;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.p001v4.view.ViewPager;
import android.support.p001v4.view.animation.FastOutSlowInInterpolator;
import android.support.p004v7.app.AppCompatActivity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Item;
import com.slzhibo.library.ui.view.widget.matisse.internal.p021ui.adapter.PreviewPagerAdapter;
import com.slzhibo.library.ui.view.widget.matisse.internal.p021ui.widget.CheckRadioView;
import com.slzhibo.library.ui.view.widget.matisse.internal.p021ui.widget.CheckView;
import com.slzhibo.library.ui.view.widget.matisse.internal.p021ui.widget.IncapableDialog;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.entity.IncapableCause;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.entity.SelectionSpec;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.model.SelectedItemCollection;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.utils.PhotoMetadataUtils;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.utils.Platform;
import p067e.slzhibo.library.ui.view.widget.matisse.listener.OnCheckedListener;
import p067e.slzhibo.library.ui.view.widget.matisse.listener.OnFragmentInteractionListener;
import p067e.slzhibo.library.ui.view.widget.matisse.listener.OnSelectedListener;

/* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.ui.BasePreviewActivity */
/* loaded from: classes2.dex */
public abstract class BasePreviewActivity extends AppCompatActivity implements View.OnClickListener, ViewPager.OnPageChangeListener, OnFragmentInteractionListener {

    /* renamed from: c */
    public SelectionSpec f8904c;

    /* renamed from: d */
    public ViewPager f8905d;

    /* renamed from: e */
    public PreviewPagerAdapter f8906e;

    /* renamed from: f */
    public CheckView f8907f;

    /* renamed from: g */
    public TextView f8908g;

    /* renamed from: h */
    public TextView f8909h;

    /* renamed from: i */
    public TextView f8910i;

    /* renamed from: k */
    public LinearLayout f8912k;

    /* renamed from: l */
    public CheckRadioView f8913l;

    /* renamed from: m */
    public boolean f8914m;

    /* renamed from: n */
    public FrameLayout f8915n;

    /* renamed from: o */
    public FrameLayout f8916o;

    /* renamed from: b */
    public final SelectedItemCollection f8903b = new SelectedItemCollection(this);

    /* renamed from: j */
    public int f8911j = -1;

    /* renamed from: p */
    public boolean f8917p = false;

    /* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.ui.BasePreviewActivity$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2922a implements View.OnClickListener {
        public View$OnClickListenerC2922a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BasePreviewActivity basePreviewActivity = BasePreviewActivity.this;
            Item a = basePreviewActivity.f8906e.m13744a(basePreviewActivity.f8905d.getCurrentItem());
            if (BasePreviewActivity.this.f8903b.m2012d(a)) {
                BasePreviewActivity.this.f8903b.m2010e(a);
                BasePreviewActivity basePreviewActivity2 = BasePreviewActivity.this;
                if (basePreviewActivity2.f8904c.f19711f) {
                    basePreviewActivity2.f8907f.setCheckedNum(Integer.MIN_VALUE);
                } else {
                    basePreviewActivity2.f8907f.setChecked(false);
                }
            } else if (BasePreviewActivity.this.m13768a(a)) {
                BasePreviewActivity.this.f8903b.m2020a(a);
                BasePreviewActivity basePreviewActivity3 = BasePreviewActivity.this;
                if (basePreviewActivity3.f8904c.f19711f) {
                    basePreviewActivity3.f8907f.setCheckedNum(basePreviewActivity3.f8903b.m2016b(a));
                } else {
                    basePreviewActivity3.f8907f.setChecked(true);
                }
            }
            BasePreviewActivity.this.m13770B();
            BasePreviewActivity basePreviewActivity4 = BasePreviewActivity.this;
            OnSelectedListener cVar = basePreviewActivity4.f8904c.f19723r;
            if (cVar != null) {
                cVar.m1972a(basePreviewActivity4.f8903b.m2015c(), BasePreviewActivity.this.f8903b.m2018b());
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.ui.BasePreviewActivity$b */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2923b implements View.OnClickListener {
        public View$OnClickListenerC2923b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int z = BasePreviewActivity.this.m13761z();
            if (z > 0) {
                IncapableDialog.m13732a("", BasePreviewActivity.this.getString(R$string.fq_matisse_error_over_original_count, new Object[]{Integer.valueOf(z), Integer.valueOf(BasePreviewActivity.this.f8904c.f19726u)})).show(BasePreviewActivity.this.getSupportFragmentManager(), IncapableDialog.class.getName());
                return;
            }
            BasePreviewActivity basePreviewActivity = BasePreviewActivity.this;
            basePreviewActivity.f8914m = true ^ basePreviewActivity.f8914m;
            basePreviewActivity.f8913l.setChecked(BasePreviewActivity.this.f8914m);
            BasePreviewActivity basePreviewActivity2 = BasePreviewActivity.this;
            if (!basePreviewActivity2.f8914m) {
                basePreviewActivity2.f8913l.setColor(-1);
            }
            BasePreviewActivity basePreviewActivity3 = BasePreviewActivity.this;
            OnCheckedListener aVar = basePreviewActivity3.f8904c.f19727v;
            if (aVar != null) {
                aVar.m1974a(basePreviewActivity3.f8914m);
            }
        }
    }

    /* renamed from: B */
    public final void m13770B() {
        int d = this.f8903b.m2013d();
        if (d == 0) {
            this.f8909h.setText(R$string.fq_matisse_button_sure_default);
            this.f8909h.setEnabled(false);
        } else if (d != 1 || !this.f8904c.m2026e()) {
            this.f8909h.setEnabled(true);
            this.f8909h.setText(getString(R$string.fq_matisse_button_sure, new Object[]{Integer.valueOf(d)}));
        } else {
            this.f8909h.setText(R$string.fq_matisse_button_sure_default);
            this.f8909h.setEnabled(true);
        }
        if (this.f8904c.f19724s) {
            this.f8912k.setVisibility(0);
            m13769C();
            return;
        }
        this.f8912k.setVisibility(8);
    }

    /* renamed from: C */
    public final void m13769C() {
        this.f8913l.setChecked(this.f8914m);
        if (!this.f8914m) {
            this.f8913l.setColor(-1);
        }
        if (m13761z() > 0 && this.f8914m) {
            IncapableDialog.m13732a("", getString(R$string.fq_matisse_error_over_original_size, new Object[]{Integer.valueOf(this.f8904c.f19726u)})).show(getSupportFragmentManager(), IncapableDialog.class.getName());
            this.f8913l.setChecked(false);
            this.f8913l.setColor(-1);
            this.f8914m = false;
        }
    }

    /* renamed from: f */
    public void m13762f(boolean z) {
        Intent intent = new Intent();
        intent.putExtra("extra_result_bundle", this.f8903b.m2009f());
        intent.putExtra("extra_result_apply", z);
        intent.putExtra("extra_result_original_enable", this.f8914m);
        setResult(-1, intent);
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        m13762f(false);
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R$id.button_back) {
            onBackPressed();
        } else if (view.getId() == R$id.button_apply) {
            m13762f(true);
            finish();
        }
    }

    @Override // android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.support.p001v4.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        setTheme(SelectionSpec.m2024g().f19709d);
        super.onCreate(bundle);
        if (!SelectionSpec.m2024g().f19722q) {
            setResult(0);
            finish();
            return;
        }
        setContentView(R$layout.fq_matisse_activity_media_preview);
        if (Platform.m1976b()) {
            getWindow().addFlags(67108864);
        }
        this.f8904c = SelectionSpec.m2024g();
        if (this.f8904c.m2030a()) {
            setRequestedOrientation(this.f8904c.f19710e);
        }
        if (bundle == null) {
            this.f8903b.m2021a(getIntent().getBundleExtra("extra_default_bundle"));
            this.f8914m = getIntent().getBooleanExtra("extra_result_original_enable", false);
        } else {
            this.f8903b.m2021a(bundle);
            this.f8914m = bundle.getBoolean("checkState");
        }
        this.f8908g = (TextView) findViewById(R$id.button_back);
        this.f8909h = (TextView) findViewById(R$id.button_apply);
        this.f8910i = (TextView) findViewById(R$id.size);
        this.f8908g.setOnClickListener(this);
        this.f8909h.setOnClickListener(this);
        this.f8905d = (ViewPager) findViewById(R$id.pager);
        this.f8905d.addOnPageChangeListener(this);
        this.f8906e = new PreviewPagerAdapter(getSupportFragmentManager(), null);
        this.f8905d.setAdapter(this.f8906e);
        this.f8907f = (CheckView) findViewById(R$id.check_view);
        this.f8907f.setCountable(this.f8904c.f19711f);
        this.f8915n = (FrameLayout) findViewById(R$id.bottom_toolbar);
        this.f8916o = (FrameLayout) findViewById(R$id.top_toolbar);
        this.f8907f.setOnClickListener(new View$OnClickListenerC2922a());
        this.f8912k = (LinearLayout) findViewById(R$id.originalLayout);
        this.f8913l = (CheckRadioView) findViewById(R$id.original);
        this.f8912k.setOnClickListener(new View$OnClickListenerC2923b());
        m13770B();
    }

    @Override // android.support.p001v4.view.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
    }

    @Override // android.support.p001v4.view.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
    }

    @Override // android.support.p001v4.view.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        PreviewPagerAdapter previewPagerAdapter = (PreviewPagerAdapter) this.f8905d.getAdapter();
        int i2 = this.f8911j;
        if (!(i2 == -1 || i2 == i)) {
            ((PreviewItemFragment) previewPagerAdapter.instantiateItem((ViewGroup) this.f8905d, i2)).m13754q();
            Item a = previewPagerAdapter.m13744a(i);
            if (this.f8904c.f19711f) {
                int b = this.f8903b.m2016b(a);
                this.f8907f.setCheckedNum(b);
                if (b > 0) {
                    this.f8907f.setEnabled(true);
                } else {
                    this.f8907f.setEnabled(true ^ this.f8903b.m2007g());
                }
            } else {
                boolean d = this.f8903b.m2012d(a);
                this.f8907f.setChecked(d);
                if (d) {
                    this.f8907f.setEnabled(true);
                } else {
                    this.f8907f.setEnabled(true ^ this.f8903b.m2007g());
                }
            }
            m13765b(a);
        }
        this.f8911j = i;
    }

    @Override // android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.support.p001v4.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        this.f8903b.m2017b(bundle);
        bundle.putBoolean("checkState", this.f8914m);
        super.onSaveInstanceState(bundle);
    }

    /* renamed from: z */
    public final int m13761z() {
        int d = this.f8903b.m2013d();
        int i = 0;
        for (int i2 = 0; i2 < d; i2++) {
            Item item = this.f8903b.m2022a().get(i2);
            if (item.m13793q() && PhotoMetadataUtils.m1984a(item.f8882e) > this.f8904c.f19726u) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: b */
    public void m13765b(Item item) {
        if (item.m13794p()) {
            this.f8910i.setVisibility(0);
            TextView textView = this.f8910i;
            textView.setText(PhotoMetadataUtils.m1984a(item.f8882e) + "M");
        } else {
            this.f8910i.setVisibility(8);
        }
        if (item.m13792r()) {
            this.f8912k.setVisibility(8);
        } else if (this.f8904c.f19724s) {
            this.f8912k.setVisibility(0);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p402w.p413f.OnFragmentInteractionListener
    /* renamed from: c */
    public void mo1973c() {
        if (this.f8904c.f19725t) {
            if (this.f8917p) {
                this.f8916o.animate().setInterpolator(new FastOutSlowInInterpolator()).translationYBy(this.f8916o.getMeasuredHeight()).start();
                this.f8915n.animate().translationYBy(-this.f8915n.getMeasuredHeight()).setInterpolator(new FastOutSlowInInterpolator()).start();
            } else {
                this.f8916o.animate().setInterpolator(new FastOutSlowInInterpolator()).translationYBy(-this.f8916o.getMeasuredHeight()).start();
                this.f8915n.animate().setInterpolator(new FastOutSlowInInterpolator()).translationYBy(this.f8915n.getMeasuredHeight()).start();
            }
            this.f8917p = !this.f8917p;
        }
    }

    /* renamed from: a */
    public final boolean m13768a(Item item) {
        IncapableCause c = this.f8903b.m2014c(item);
        IncapableCause.m2031a(this, c);
        return c == null;
    }
}
