package com.slzhibo.library.p018ui.activity.live;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.Html;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.http.ApiService;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.ReportTypeEntity;
import com.slzhibo.library.p018ui.activity.live.ReportLiveActivity;
import com.slzhibo.library.p018ui.adapter.ReportTypeAdapter;
import com.slzhibo.library.p018ui.view.dialog.alert.WarnDialog;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.immersionbar.ImmersionBar;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.util.List;
import p067e.p099b.p100a.p102b.ImageUtils;
import p067e.p304t.p305a.p316h.p317a.p319b.C4900e;
import p067e.p304t.p305a.p316h.p317a.p319b.C4912h;
import p067e.p304t.p305a.p316h.p327e.ReportLivePresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IReportLiveView;
import p067e.p304t.p305a.p316h.p328f.p352k.p353a0.p356d.RxTextView;
import p067e.p304t.p305a.p432i.C5970b0;
import p067e.p304t.p305a.p432i.C6014k;
import p067e.p304t.p305a.p432i.EmojiFilter;
import p067e.p304t.p305a.p432i.RxViewUtils;
import p067e.p304t.p305a.p432i.SoftKeyboardUtils;
import p481f.p482a.Observer;

/* renamed from: com.slzhibo.library.ui.activity.live.ReportLiveActivity */
/* loaded from: classes2.dex */
public class ReportLiveActivity extends BaseActivity<ReportLivePresenter> implements IReportLiveView {

    /* renamed from: A */
    public Bitmap f4792A;

    /* renamed from: n */
    public TextView f4793n;

    /* renamed from: o */
    public TextView f4794o;

    /* renamed from: p */
    public TextView f4795p;

    /* renamed from: q */
    public TextView f4796q;

    /* renamed from: r */
    public TextView f4797r;

    /* renamed from: s */
    public EditText f4798s;

    /* renamed from: t */
    public EditText f4799t;

    /* renamed from: u */
    public ImageView f4800u;

    /* renamed from: v */
    public ImageView f4801v;

    /* renamed from: w */
    public RecyclerView f4802w;

    /* renamed from: x */
    public String f4803x;

    /* renamed from: y */
    public AnchorEntity f4804y;

    /* renamed from: z */
    public ReportTypeAdapter f4805z;

    /* renamed from: com.slzhibo.library.ui.activity.live.ReportLiveActivity$a */
    /* loaded from: classes2.dex */
    public class C2008a extends SimpleRxObserver<Integer> {
        public C2008a() {
        }

        /* renamed from: a */
        public void accept(Integer num) {
            ReportLiveActivity.this.f4793n.setText(num + "/100");
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.ReportLiveActivity$b */
    /* loaded from: classes2.dex */
    public class C2009b extends SimpleRxObserver<Boolean> {
        public C2009b() {
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            ReportLiveActivity.this.f4797r.setEnabled(bool.booleanValue());
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_report_live;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: C */
    public void mo17295C() {
        this.f4603e = ImmersionBar.with(this);
        this.f4603e.transparentStatusBar().statusBarView(findViewById(R$id.title_top_view)).keyboardEnable(true).statusBarDarkFont(true, ImmersionBar.isSupportStatusBarDarkFont() ? 0.0f : 0.2f).init();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        this.f4805z.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.a.b.g
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                ReportLiveActivity.this.m18224a(baseQuickAdapter, view, i);
            }
        });
        RxTextView.m2837a(this.f4798s).m484c(C4912h.f17740b).m508a(bindToLifecycle()).mo118a((Observer) new C2008a());
        RxTextView.m2837a(this.f4799t).m484c(C4900e.f17724b).m508a(bindToLifecycle()).mo118a((Observer) new C2009b());
        RxViewUtils.m1121a().m1120a(this.f4801v, 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.a.b.f
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                ReportLiveActivity.this.m18222a(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(this.f4797r, 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.a.b.c
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                ReportLiveActivity.this.m18219b(obj);
            }
        });
    }

    /* renamed from: h0 */
    public final String m18218h0() {
        return AppUtils.getApiURl() + ApiService.BASE_TL_REPORT_SERVER_URL + "verifyCode?" + C5970b0.m1626a(5);
    }

    /* renamed from: i0 */
    public final void m18217i0() {
        this.f4805z = new ReportTypeAdapter(R$layout.fq_item_grid_report_type);
        this.f4802w.setLayoutManager(new GridLayoutManager(this.f4601c, 3));
        this.f4802w.setAdapter(this.f4805z);
        this.f4805z.bindToRecyclerView(this.f4802w);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.f4793n = (TextView) findViewById(R$id.tv_number);
        this.f4794o = (TextView) findViewById(R$id.tv_report);
        this.f4795p = (TextView) findViewById(R$id.tv_reported);
        this.f4796q = (TextView) findViewById(R$id.tv_live_title);
        this.f4797r = (TextView) findViewById(R$id.tv_submit);
        this.f4798s = (EditText) findViewById(R$id.et_content);
        this.f4799t = (EditText) findViewById(R$id.et_code);
        this.f4800u = (ImageView) findViewById(R$id.iv_img);
        this.f4801v = (ImageView) findViewById(R$id.iv_code_img);
        this.f4802w = (RecyclerView) findViewById(R$id.recycler_view);
        m18395i(R$string.fq_report_live_content);
        m18217i0();
        ((ReportLivePresenter) this.f4602d).m4195i();
        this.f4804y = (AnchorEntity) getIntent().getParcelableExtra(ConstantUtils.RESULT_ITEM);
        if (this.f4804y != null) {
            this.f4794o.setText(Html.fromHtml(getString(R$string.fq_report_personal, new Object[]{UserInfoManager.getInstance().getUserNickname()})));
            TextView textView = this.f4795p;
            int i = R$string.fq_reported;
            AnchorEntity anchorEntity = this.f4804y;
            textView.setText(Html.fromHtml(getString(i, new Object[]{anchorEntity.nickname, anchorEntity.liveId})));
            this.f4796q.setText(Html.fromHtml(getString(R$string.fq_report_live_title, new Object[]{this.f4804y.topic})));
        }
        GlideUtils.loadImage(this.f4601c, this.f4801v, m18218h0());
        this.f4792A = ImageUtils.m10337a(AppUtils.getScreenshotPath());
        Bitmap bitmap = this.f4792A;
        if (bitmap != null) {
            this.f4800u.setImageBitmap(bitmap);
        } else {
            this.f4800u.setImageResource(R$drawable.fq_ic_placeholder_screen);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IReportLiveView
    /* renamed from: l */
    public void mo3028l(List<ReportTypeEntity> list) {
        if (list != null && !list.isEmpty()) {
            this.f4803x = list.get(0).code;
            this.f4805z.setNewData(list);
            this.f4805z.m16902a(0);
        }
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        SoftKeyboardUtils.m1634a(this.f4600b);
        super.onBackPressed();
    }

    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C6014k.m1345c(AppUtils.getScreenshotPath());
        Bitmap bitmap = this.f4792A;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f4792A.recycle();
            this.f4792A = null;
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m18224a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        ReportTypeEntity reportTypeEntity = (ReportTypeEntity) baseQuickAdapter.getItem(i);
        if (reportTypeEntity != null) {
            this.f4803x = reportTypeEntity.code;
            this.f4805z.m16902a(i);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public ReportLivePresenter mo17085z() {
        return new ReportLivePresenter(this.f4601c, this);
    }

    /* renamed from: b */
    public /* synthetic */ void m18219b(Object obj) {
        if (this.f4804y != null) {
            String trim = this.f4799t.getText().toString().trim();
            String str = this.f4804y.userId;
            String trim2 = this.f4798s.getText().toString().trim();
            if (EmojiFilter.m1470a(trim2) || EmojiFilter.m1470a(trim)) {
                m18393j(R$string.fq_input_content_emoji_tips);
            } else {
                ((ReportLivePresenter) this.f4602d).m4198a(str, this.f4803x, trim2, trim);
            }
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IReportLiveView
    /* renamed from: l */
    public void mo3029l() {
        C6014k.m1345c(AppUtils.getScreenshotPath());
        WarnDialog.m14684a("REPORT_TIP", new View.OnClickListener() { // from class: e.t.a.h.a.b.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReportLiveActivity.this.m18226a(view);
            }
        }).show(getSupportFragmentManager());
    }

    /* renamed from: a */
    public /* synthetic */ void m18222a(Object obj) {
        GlideUtils.loadImage(this.f4601c, this.f4801v, m18218h0());
    }

    /* renamed from: a */
    public /* synthetic */ void m18226a(View view) {
        finish();
    }
}
