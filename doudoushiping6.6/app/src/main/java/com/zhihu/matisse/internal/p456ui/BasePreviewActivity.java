package com.zhihu.matisse.internal.p456ui;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.view.ViewPager;
import android.support.p022v7.app.AppCompatActivity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.zhihu.matisse.C17369R;
import com.zhihu.matisse.internal.entity.C17400b;
import com.zhihu.matisse.internal.entity.C17402c;
import com.zhihu.matisse.internal.entity.Item;
import com.zhihu.matisse.internal.model.C17407a;
import com.zhihu.matisse.internal.p455a.C17390d;
import com.zhihu.matisse.internal.p455a.C17391e;
import com.zhihu.matisse.internal.p455a.C17392f;
import com.zhihu.matisse.internal.p456ui.adapter.PreviewPagerAdapter;
import com.zhihu.matisse.internal.p456ui.widget.CheckView;
import com.zhihu.matisse.p457ui.ImageCropActivity;

/* renamed from: com.zhihu.matisse.internal.ui.BasePreviewActivity */
/* loaded from: classes5.dex */
public abstract class BasePreviewActivity extends AppCompatActivity implements ViewPager.OnPageChangeListener, View.OnClickListener {

    /* renamed from: a */
    private static final int f55322a = 25;

    /* renamed from: c */
    public static final String f55323c = "extra_default_bundle";

    /* renamed from: d */
    public static final String f55324d = "extra_result_bundle";

    /* renamed from: e */
    public static final String f55325e = "extra_result_apply";

    /* renamed from: g */
    protected C17402c f55327g;

    /* renamed from: h */
    protected ViewPager f55328h;

    /* renamed from: i */
    protected PreviewPagerAdapter f55329i;

    /* renamed from: j */
    protected CheckView f55330j;

    /* renamed from: k */
    protected TextView f55331k;

    /* renamed from: l */
    protected TextView f55332l;

    /* renamed from: m */
    protected TextView f55333m;

    /* renamed from: f */
    protected final C17407a f55326f = new C17407a(this);

    /* renamed from: n */
    protected int f55334n = -1;

    @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
    }

    @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        setTheme(C17402c.m18420a().f55256d);
        super.onCreate(bundle);
        setContentView(C17369R.C17373layout.activity_media_preview);
        if (C17392f.m18474b()) {
            getWindow().addFlags(67108864);
        }
        this.f55327g = C17402c.m18420a();
        if (this.f55327g.m18417d()) {
            setRequestedOrientation(this.f55327g.f55257e);
        }
        if (bundle == null) {
            this.f55326f.m18392a(getIntent().getBundleExtra("extra_default_bundle"));
        } else {
            this.f55326f.m18392a(bundle);
        }
        this.f55331k = (TextView) findViewById(C17369R.C17372id.button_back);
        this.f55332l = (TextView) findViewById(C17369R.C17372id.button_apply);
        this.f55333m = (TextView) findViewById(C17369R.C17372id.size);
        this.f55331k.setOnClickListener(this);
        this.f55332l.setOnClickListener(this);
        this.f55328h = (ViewPager) findViewById(C17369R.C17372id.pager);
        this.f55328h.addOnPageChangeListener(this);
        this.f55329i = new PreviewPagerAdapter(getSupportFragmentManager(), null);
        this.f55328h.setAdapter(this.f55329i);
        this.f55330j = (CheckView) findViewById(C17369R.C17372id.check_view);
        this.f55330j.setCountable(this.f55327g.f55258f);
        this.f55330j.setOnClickListener(new View.OnClickListener() { // from class: com.zhihu.matisse.internal.ui.BasePreviewActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Item a = BasePreviewActivity.this.f55329i.m18349a(BasePreviewActivity.this.f55328h.getCurrentItem());
                if (BasePreviewActivity.this.f55326f.m18384c(a)) {
                    BasePreviewActivity.this.f55326f.m18386b(a);
                    if (BasePreviewActivity.this.f55327g.f55258f) {
                        BasePreviewActivity.this.f55330j.setCheckedNum(Integer.MIN_VALUE);
                    } else {
                        BasePreviewActivity.this.f55330j.setChecked(false);
                    }
                } else if (BasePreviewActivity.this.m18367b(a)) {
                    BasePreviewActivity.this.f55326f.m18391a(a);
                    if (BasePreviewActivity.this.f55327g.f55258f) {
                        BasePreviewActivity.this.f55330j.setCheckedNum(BasePreviewActivity.this.f55326f.m18378f(a));
                    } else {
                        BasePreviewActivity.this.f55330j.setChecked(true);
                    }
                }
                BasePreviewActivity.this.m18372a();
            }
        });
        m18372a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        this.f55326f.m18387b(bundle);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        m18368a(false);
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == C17369R.C17372id.button_back) {
            onBackPressed();
        } else if (view.getId() != C17369R.C17372id.button_apply) {
        } else {
            if (!this.f55327g.f55272t || this.f55327g.f55259g > 1) {
                m18368a(true);
                finish();
                return;
            }
            Intent intent = new Intent(this, ImageCropActivity.class);
            intent.putExtra("extra_result_selection_path", C17390d.m18488a(this, this.f55329i.m18349a(this.f55328h.getCurrentItem()).m18429a()));
            startActivityForResult(intent, 25);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == 25) {
            String stringExtra = intent.getStringExtra("extra_result_bundle");
            Intent intent2 = new Intent();
            intent2.putExtra("extra_result_bundle", stringExtra);
            setResult(-1, intent2);
            finish();
        }
    }

    @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        PreviewPagerAdapter previewPagerAdapter = (PreviewPagerAdapter) this.f55328h.getAdapter();
        int i2 = this.f55334n;
        if (!(i2 == -1 || i2 == i)) {
            ((PreviewItemFragment) previewPagerAdapter.instantiateItem((ViewGroup) this.f55328h, i2)).m18361a();
            Item a = previewPagerAdapter.m18349a(i);
            if (this.f55327g.f55258f) {
                int f = this.f55326f.m18378f(a);
                this.f55330j.setCheckedNum(f);
                if (f > 0) {
                    this.f55330j.setEnabled(true);
                } else {
                    this.f55330j.setEnabled(true ^ this.f55326f.m18377g());
                }
            } else {
                boolean c = this.f55326f.m18384c(a);
                this.f55330j.setChecked(c);
                if (c) {
                    this.f55330j.setEnabled(true);
                } else {
                    this.f55330j.setEnabled(true ^ this.f55326f.m18377g());
                }
            }
            m18371a(a);
        }
        this.f55334n = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m18372a() {
        int i = this.f55326f.m18375i();
        if (i == 0) {
            this.f55332l.setText(C17369R.string.button_apply_default);
            this.f55332l.setEnabled(false);
        } else if (i != 1 || !this.f55327g.m18418c()) {
            this.f55332l.setEnabled(true);
            this.f55332l.setText(getString(C17369R.string.button_apply, new Object[]{Integer.valueOf(i)}));
        } else {
            this.f55332l.setText(C17369R.string.button_apply_default);
            this.f55332l.setEnabled(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m18371a(Item item) {
        if (item.m18425d()) {
            this.f55333m.setVisibility(0);
            TextView textView = this.f55333m;
            textView.setText(C17391e.m18483a(item.f55242f) + "M");
            return;
        }
        this.f55333m.setVisibility(8);
    }

    /* renamed from: a */
    protected void m18368a(boolean z) {
        Intent intent = new Intent();
        intent.putExtra("extra_result_bundle", this.f55326f.m18393a());
        intent.putExtra("extra_result_apply", z);
        setResult(-1, intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public boolean m18367b(Item item) {
        C17400b d = this.f55326f.m18382d(item);
        C17400b.m18421a(this, d);
        return d == null;
    }
}
