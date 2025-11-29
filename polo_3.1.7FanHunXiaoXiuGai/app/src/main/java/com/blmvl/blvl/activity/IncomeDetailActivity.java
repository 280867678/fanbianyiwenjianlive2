package com.blmvl.blvl.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.adapter.IncomeDetailAdapter;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.bean.VideoIncomeDetailBean;
import com.comod.baselib.view.CustomTextView;
import com.comod.baselib.view.MultipleStatusLayout;
import com.makeramen.roundedimageview.RoundedImageView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import java.util.List;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p103c.p104a.p113k.SmartRefreshLayoutUtil;
import p067e.p130f.p131a.p135d.NumberUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p282r.p283a.p284a.p285a.RefreshLayout;
import p067e.p282r.p283a.p284a.p289e.OnLoadMoreListener;
import p067e.p282r.p283a.p284a.p289e.OnRefreshListener;
import p067e.p282r.p283a.p284a.p289e.OnRefreshLoadMoreListener;

/* loaded from: classes.dex */
public class IncomeDetailActivity extends AbsActivity implements OnRefreshListener, OnRefreshLoadMoreListener {

    /* renamed from: b */
    public RoundedImageView f556b;

    /* renamed from: c */
    public CustomTextView f557c;

    /* renamed from: d */
    public CustomTextView f558d;

    /* renamed from: e */
    public RecyclerView f559e;

    /* renamed from: f */
    public SmartRefreshLayout f560f;

    /* renamed from: g */
    public IncomeDetailAdapter f561g;

    /* renamed from: h */
    public VideoBean f562h;

    /* renamed from: i */
    public TextView f563i;

    /* renamed from: j */
    public TextView f564j;

    /* renamed from: k */
    public boolean f565k = false;

    /* renamed from: l */
    public int f566l = 1;

    /* renamed from: m */
    public boolean f567m = true;

    /* renamed from: n */
    public MultipleStatusLayout f568n;

    /* renamed from: com.blmvl.blvl.activity.IncomeDetailActivity$a */
    /* loaded from: classes.dex */
    public class C0632a extends HttpCallback {
        public C0632a() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            IncomeDetailActivity.this.m21080G();
            if (IncomeDetailActivity.this.f561g.getItemCount() == 0) {
                IncomeDetailActivity.this.f568n.m20128d();
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(IncomeDetailActivity.this, str);
            }
            IncomeDetailActivity.this.m21080G();
            if (IncomeDetailActivity.this.f561g.getItemCount() == 0) {
                IncomeDetailActivity.this.f568n.m20128d();
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            IncomeDetailActivity.this.m21080G();
            if (IncomeDetailActivity.this.f561g.getItemCount() == 0) {
                IncomeDetailActivity.this.f568n.m20124f();
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                IncomeDetailActivity.this.m21080G();
                if (!TextUtils.isEmpty(str)) {
                    List parseArray = JSON.parseArray(str, VideoIncomeDetailBean.class);
                    if (parseArray == null || parseArray.isEmpty()) {
                        IncomeDetailActivity.this.f560f.m18522d(false);
                        IncomeDetailActivity.this.f560f.m18516f(true);
                        IncomeDetailActivity.this.f567m = false;
                    } else {
                        if (IncomeDetailActivity.this.f566l == 1) {
                            IncomeDetailActivity.this.f561g.refreshAddItems(parseArray);
                        } else {
                            IncomeDetailActivity.this.f561g.addItems(parseArray);
                        }
                        IncomeDetailActivity.m21071c(IncomeDetailActivity.this);
                    }
                }
                if (IncomeDetailActivity.this.f561g.getItemCount() == 0) {
                    IncomeDetailActivity.this.f568n.m20131c();
                }
            } catch (Exception e) {
                e.printStackTrace();
                if (IncomeDetailActivity.this.f561g.getItemCount() == 0) {
                    IncomeDetailActivity.this.f568n.m20128d();
                }
            }
        }
    }

    /* renamed from: c */
    public static /* synthetic */ int m21071c(IncomeDetailActivity incomeDetailActivity) {
        int i = incomeDetailActivity.f566l;
        incomeDetailActivity.f566l = i + 1;
        return i;
    }

    /* renamed from: G */
    public final void m21080G() {
        this.f565k = false;
        this.f560f.m18524d();
        this.f560f.m18534b();
    }

    /* renamed from: N */
    public final void m21079N() {
        this.f556b = (RoundedImageView) findViewById(R.id.img_cover);
        this.f557c = (CustomTextView) findViewById(R.id.tv_play_num);
        this.f558d = (CustomTextView) findViewById(R.id.tv_video_duration);
        this.f563i = (TextView) findViewById(R.id.tv_total);
        this.f564j = (TextView) findViewById(R.id.tv_video_title);
        if (!TextUtils.isEmpty(this.f562h.getTitle())) {
            this.f564j.setText(this.f562h.getTitle());
        } else {
            this.f564j.setText("");
        }
        if (!TextUtils.isEmpty(this.f562h.getDuration_str())) {
            this.f558d.setText(this.f562h.getDuration_str());
        } else {
            this.f558d.setText("");
        }
        this.f563i.setText(String.format("%s%s", String.valueOf(this.f562h.getCoins() * this.f562h.getCount_pay()), "菠蘿幣"));
        this.f557c.setText(String.format("%s%s", NumberUtil.m9067a(this.f562h.getRating(), 1), getString(R.string.str_play_count_hint)));
        ImgLoader.m9424b(CustomWordUtil.m9462a(this.f562h.getCover_thumb_url()), this.f556b, (int) R.drawable.bg_cover_default_horizontal);
        this.f559e = (RecyclerView) findViewById(R.id.recyclerView);
        this.f560f = (SmartRefreshLayout) findViewById(R.id.smartRefreshLayout);
        this.f560f.m18540a(SmartRefreshLayoutUtil.m9579b(this));
        this.f560f.m18542a(SmartRefreshLayoutUtil.m9581a(this));
        this.f560f.m18537a((OnRefreshListener) this);
        this.f560f.m18538a((OnLoadMoreListener) this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.f559e.setLayoutManager(linearLayoutManager);
        this.f561g = new IncomeDetailAdapter();
        this.f559e.setAdapter(this.f561g);
        this.f560f.m18551a();
        this.f568n = (MultipleStatusLayout) findViewById(R.id.multipleStatusLayout);
    }

    /* renamed from: Q */
    public final void m21078Q() {
        this.f568n.m20141a();
        HttpUtil.m9709d(this.f562h.getId(), this.f566l, new C0632a());
    }

    /* renamed from: R */
    public final void m21077R() {
        if (!this.f565k && this.f567m) {
            this.f565k = true;
            m21078Q();
        }
    }

    /* renamed from: U */
    public final void m21076U() {
        if (!this.f565k) {
            this.f565k = true;
            this.f566l = 1;
            this.f560f.m18522d(true);
            this.f560f.m18516f(false);
            this.f567m = true;
            m21078Q();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        HttpUtil.m9735b("getVideoIncomeDetail");
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_income_detail;
    }

    @Override // p067e.p282r.p283a.p284a.p289e.OnRefreshListener
    /* renamed from: b */
    public void mo4721b(@NonNull RefreshLayout jVar) {
        m21076U();
    }

    /* renamed from: a */
    public static void m21075a(Context context, VideoBean videoBean) {
        Intent intent = new Intent(context, IncomeDetailActivity.class);
        intent.putExtra("key_video_data", videoBean);
        context.startActivity(intent);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        try {
            m21291d(getString(R.string.str_income_detail));
            this.f562h = (VideoBean) getIntent().getParcelableExtra("key_video_data");
            if (this.f562h == null) {
                finish();
                return;
            }
            m21079N();
            LogUtil.m9410a("BL_VIDEO_INCOME_DETAIL_PAGE");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // p067e.p282r.p283a.p284a.p289e.OnLoadMoreListener
    /* renamed from: a */
    public void mo4730a(@NonNull RefreshLayout jVar) {
        m21077R();
    }
}
