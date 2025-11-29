package com.slzhibo.library.p018ui.activity.shelf;

import android.content.Intent;
import android.os.Bundle;
import android.support.p001v4.view.ViewPager;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.p018ui.adapter.PreviewVideoAdapter;
import java.util.ArrayList;
import java.util.List;
import p067e.p304t.p305a.p311e.BasePresenter;
import p067e.p304t.p305a.p432i.p437k0.ProductEntityManage;

/* renamed from: com.slzhibo.library.ui.activity.shelf.VodPreviewPlayerActivity */
/* loaded from: classes2.dex */
public class VodPreviewPlayerActivity extends BaseActivity implements ViewPager.OnPageChangeListener {

    /* renamed from: n */
    public ViewPager f5650n;

    /* renamed from: o */
    public PreviewVideoAdapter f5651o;

    /* renamed from: p */
    public int f5652p = -1;

    /* renamed from: q */
    public TextView f5653q;

    /* renamed from: r */
    public List<HJProductContentEntity> f5654r;

    /* renamed from: s */
    public List<HJProductContentEntity> f5655s;

    /* renamed from: t */
    public int f5656t;

    /* renamed from: u */
    public boolean f5657u;

    /* renamed from: v */
    public int f5658v;

    /* renamed from: w */
    public boolean f5659w;

    /* renamed from: com.slzhibo.library.ui.activity.shelf.VodPreviewPlayerActivity$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2243a implements View.OnClickListener {
        public View$OnClickListenerC2243a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VodPreviewPlayerActivity.this.onBackPressed();
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.VodPreviewPlayerActivity$b */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2244b implements View.OnClickListener {
        public View$OnClickListenerC2244b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VodPreviewPlayerActivity.this.f5653q.setSelected(!VodPreviewPlayerActivity.this.f5653q.isSelected());
            VodPreviewPlayerActivity vodPreviewPlayerActivity = VodPreviewPlayerActivity.this;
            HJProductContentEntity a = vodPreviewPlayerActivity.f5651o.m16932a(vodPreviewPlayerActivity.f5650n.getCurrentItem());
            if (VodPreviewPlayerActivity.this.f5653q.isSelected()) {
                VodPreviewPlayerActivity.this.f5654r.add(a);
                a.selectStatus = 1;
                VodPreviewPlayerActivity.this.f5653q.setText(String.valueOf(VodPreviewPlayerActivity.this.f5657u ? VodPreviewPlayerActivity.this.f5658v + VodPreviewPlayerActivity.this.f5654r.indexOf(a) + 1 : VodPreviewPlayerActivity.this.f5654r.indexOf(a) + 1));
                return;
            }
            a.selectStatus = 0;
            VodPreviewPlayerActivity.this.f5654r.remove(a);
            VodPreviewPlayerActivity.this.f5653q.setText("");
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_hj_activity_player_view;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        findViewById(R$id.app_video_finish).setOnClickListener(new View$OnClickListenerC2243a());
        this.f5653q.setOnClickListener(new View$OnClickListenerC2244b());
    }

    /* renamed from: h0 */
    public final void m17087h0() {
        this.f5659w = getIntent().getBooleanExtra("hide_index", false);
        this.f5650n.addOnPageChangeListener(this);
        this.f5651o = new PreviewVideoAdapter(getSupportFragmentManager(), null);
        this.f5650n.setAdapter(this.f5651o);
        this.f5655s = ProductEntityManage.m1257g().m1263c();
        this.f5657u = getIntent().getBooleanExtra("APPEND_MODE", false);
        if (this.f5657u) {
            this.f5654r = new ArrayList();
            this.f5658v = getIntent().getIntExtra("START_INDEX", 0);
        } else {
            m17086i0();
        }
        this.f5651o.m16931a(this.f5655s);
        this.f5651o.notifyDataSetChanged();
        this.f5656t = getIntent().getIntExtra("pos", 0);
        this.f5650n.setCurrentItem(this.f5656t);
    }

    /* renamed from: i0 */
    public final void m17086i0() {
        if (!this.f5659w) {
            this.f5654r = new ArrayList();
            for (HJProductContentEntity hJProductContentEntity : this.f5655s) {
                if (hJProductContentEntity.isSelect()) {
                    this.f5654r.add(hJProductContentEntity);
                }
            }
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initData() {
        super.initData();
        if (this.f5659w) {
            this.f5653q.setVisibility(8);
            return;
        }
        HJProductContentEntity a = this.f5651o.m16932a(this.f5656t);
        if (this.f5654r.contains(a)) {
            this.f5653q.setText(String.valueOf(this.f5654r.indexOf(a) + 1));
            this.f5653q.setSelected(true);
            return;
        }
        this.f5653q.setText("");
        this.f5653q.setSelected(false);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.f5650n = (ViewPager) findViewById(R$id.f4544vp);
        this.f5653q = (TextView) findViewById(R$id.tv_index);
        m17087h0();
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (!this.f5659w) {
            ProductEntityManage.m1257g().m1260d(this.f5654r);
            Intent intent = new Intent();
            intent.putExtra("APPEND_MODE", this.f5657u);
            setResult(-1, intent);
        }
        super.onBackPressed();
    }

    @Override // android.support.p001v4.view.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
    }

    @Override // android.support.p001v4.view.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
    }

    @Override // android.support.p001v4.view.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        if (this.f5652p == -1) {
            ((VodPlayerFragment) this.f5651o.instantiateItem((ViewGroup) this.f5650n, 0)).m17094q();
            if (!this.f5659w) {
                HJProductContentEntity a = this.f5651o.m16932a(i);
                if (this.f5654r.contains(a)) {
                    this.f5653q.setText(String.valueOf(this.f5657u ? this.f5658v + this.f5654r.indexOf(a) + 1 : this.f5654r.indexOf(a) + 1));
                    this.f5653q.setSelected(true);
                } else {
                    this.f5653q.setText("");
                    this.f5653q.setSelected(false);
                }
            }
        }
        int i2 = this.f5652p;
        if (!(i2 == -1 || i2 == i)) {
            ((VodPlayerFragment) this.f5651o.instantiateItem((ViewGroup) this.f5650n, i2)).m17094q();
            if (!this.f5659w) {
                HJProductContentEntity a2 = this.f5651o.m16932a(i);
                if (this.f5654r.contains(a2)) {
                    this.f5653q.setText(String.valueOf(this.f5657u ? this.f5658v + this.f5654r.indexOf(a2) + 1 : this.f5654r.indexOf(a2) + 1));
                    this.f5653q.setSelected(true);
                } else {
                    this.f5653q.setText("");
                    this.f5653q.setSelected(false);
                }
            }
        }
        this.f5652p = i;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z */
    public BasePresenter mo17085z() {
        return null;
    }
}
