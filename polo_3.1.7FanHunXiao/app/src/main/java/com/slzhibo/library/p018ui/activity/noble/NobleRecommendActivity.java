package com.slzhibo.library.p018ui.activity.noble;

import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.MyNobilityEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.NobilityOpenEvent;
import com.slzhibo.library.p018ui.activity.noble.NobleRecommendActivity;
import com.slzhibo.library.p018ui.view.dialog.NobilityGoldUseDescDialog;
import com.slzhibo.library.p018ui.view.dialog.RecommendDialog;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import java.util.concurrent.atomic.AtomicInteger;
import p067e.p099b.p100a.p102b.TimeUtils;
import p067e.p304t.p305a.p316h.p327e.NobleRecommendPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IRecommendSearchView;
import p522h.p523a.p524a.EventBus;

/* renamed from: com.slzhibo.library.ui.activity.noble.NobleRecommendActivity */
/* loaded from: classes2.dex */
public class NobleRecommendActivity extends BaseActivity<NobleRecommendPresenter> implements IRecommendSearchView {

    /* renamed from: n */
    public TextView f5484n;

    /* renamed from: o */
    public TextView f5485o;

    /* renamed from: p */
    public TextView f5486p;

    /* renamed from: q */
    public TextView f5487q;

    /* renamed from: r */
    public EditText f5488r;

    /* renamed from: s */
    public TextView f5489s;

    /* renamed from: t */
    public TextView f5490t;

    /* renamed from: u */
    public TextView f5491u;

    /* renamed from: v */
    public LinearLayout f5492v;

    /* renamed from: w */
    public AnchorEntity f5493w;

    /* renamed from: x */
    public AtomicInteger f5494x = new AtomicInteger(0);

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_nobility_recommended_top;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IRecommendSearchView
    /* renamed from: E */
    public void mo3036E() {
        EventBus.m309d().m320a(new NobilityOpenEvent());
        m18393j(R$string.fq_text_recommend_success);
        this.f5494x.decrementAndGet();
        this.f5484n.setText(Html.fromHtml(getString(R$string.fq_text_remain_recommend_times, new Object[]{String.valueOf(this.f5494x)})));
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        this.f5485o.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.d.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NobleRecommendActivity.this.m17272a(view);
            }
        });
        this.f5486p.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.d.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NobleRecommendActivity.this.m17271b(view);
            }
        });
        this.f5487q.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.d.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NobleRecommendActivity.this.m17270c(view);
            }
        });
        findViewById(R$id.tv_watch_record).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.d.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NobleRecommendActivity.this.m17269d(view);
            }
        });
        findViewById(R$id.iv_help).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.d.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NobleRecommendActivity.this.m17268e(view);
            }
        });
    }

    /* renamed from: a */
    public /* synthetic */ void m17272a(View view) {
        m17264k("RECOMMEND_ANONYMOUS");
    }

    /* renamed from: b */
    public /* synthetic */ void m17271b(View view) {
        m17264k("RECOMMEND_PUBLIC");
    }

    /* renamed from: c */
    public /* synthetic */ void m17270c(View view) {
        if (this.f5494x.get() == 0) {
            RecommendDialog.m14999a("RECOMMEND_FAIL_2", getString(R$string.fq_text_recommend_count_fail_title_tips), getString(R$string.fq_text_recommend_count_fail_tips)).m15001a(new RecommendDialog.AbstractC2713a() { // from class: e.t.a.h.a.d.k
                @Override // com.slzhibo.library.p018ui.view.dialog.RecommendDialog.AbstractC2713a
                /* renamed from: a */
                public final void mo4304a() {
                    NobleRecommendActivity.this.m17267h0();
                }
            }).show(getSupportFragmentManager());
        } else if (TextUtils.isEmpty(this.f5488r.getText().toString().trim())) {
            m18393j(R$string.fq_text_input_live_no);
        } else {
            ((NobleRecommendPresenter) this.f4602d).m3649a(this.f5488r.getText().toString());
        }
    }

    /* renamed from: d */
    public /* synthetic */ void m17269d(View view) {
        m18410a(NobilityRecommendHistoryActivity.class);
    }

    /* renamed from: e */
    public /* synthetic */ void m17268e(View view) {
        NobilityGoldUseDescDialog.m15299a("typeRecommend").show(getSupportFragmentManager());
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IRecommendSearchView
    /* renamed from: f */
    public void mo3032f() {
    }

    /* renamed from: h0 */
    public /* synthetic */ void m17267h0() {
        AppUtils.toNobilityOpenActivity(this.f4601c, null);
    }

    /* renamed from: i0 */
    public /* synthetic */ void m17266i0() {
        AppUtils.toNobilityOpenActivity(this.f4601c, null);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        Intent intent = getIntent();
        this.f5494x.set(NumberUtils.string2int(intent.getStringExtra("recommend_number")));
        String stringExtra = intent.getStringExtra("recommend_end_time");
        m18395i(R$string.fq_text_recommended_top);
        this.f5491u = (TextView) findViewById(R$id.fq_noble_recommend_expire);
        this.f5491u.setText(Html.fromHtml(getString(R$string.fq_text_expired_time, new Object[]{TimeUtils.m10214c(NumberUtils.string2long(stringExtra) * 1000)})));
        this.f5484n = (TextView) findViewById(R$id.fq_noble_recommend_count);
        this.f5484n.setText(Html.fromHtml(getString(R$string.fq_text_remain_recommend_times, new Object[]{String.valueOf(this.f5494x)})));
        this.f5485o = (TextView) findViewById(R$id.fq_tv_recommend_anonymous);
        this.f5486p = (TextView) findViewById(R$id.fq_tv_recommend_public);
        this.f5487q = (TextView) findViewById(R$id.fq_noble_recommend_search_anchor);
        this.f5488r = (EditText) findViewById(R$id.fq_et_search);
        this.f5489s = (TextView) findViewById(R$id.fq_text_search_item);
        this.f5490t = (TextView) findViewById(R$id.tv_living);
        this.f5492v = (LinearLayout) findViewById(R$id.ll_search_bg);
    }

    /* renamed from: j */
    public /* synthetic */ void m17265j(String str) {
        ((NobleRecommendPresenter) this.f4602d).m3648a(str, this.f5493w.liveId);
    }

    /* renamed from: k */
    public final void m17264k(String str) {
        if (TextUtils.isEmpty(this.f5488r.getText().toString().trim())) {
            m18393j(R$string.fq_text_input_live_no);
        } else if (this.f5493w == null) {
            m18393j(R$string.fq_text_recommend_search_empty);
        } else if (this.f5494x.get() == 0) {
            RecommendDialog.m14999a("RECOMMEND_FAIL_2", getString(R$string.fq_text_recommend_count_fail_title_tips), getString(R$string.fq_text_recommend_count_fail_tips)).m15001a(new RecommendDialog.AbstractC2713a() { // from class: e.t.a.h.a.d.p
                @Override // com.slzhibo.library.p018ui.view.dialog.RecommendDialog.AbstractC2713a
                /* renamed from: a */
                public final void mo4304a() {
                    NobleRecommendActivity.this.m17266i0();
                }
            }).show(getSupportFragmentManager());
        } else {
            final String str2 = str.equals("RECOMMEND_PUBLIC") ? "0" : "1";
            RecommendDialog.m15000a(str, this.f5493w.nickname).m15001a(new RecommendDialog.AbstractC2713a() { // from class: e.t.a.h.a.d.l
                @Override // com.slzhibo.library.p018ui.view.dialog.RecommendDialog.AbstractC2713a
                /* renamed from: a */
                public final void mo4304a() {
                    NobleRecommendActivity.this.m17265j(str2);
                }
            }).show(getSupportFragmentManager());
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if (baseEvent instanceof NobilityOpenEvent) {
            ((NobleRecommendPresenter) this.f4602d).m3643i();
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IRecommendSearchView
    /* renamed from: a */
    public void mo3035a(MyNobilityEntity myNobilityEntity) {
        this.f5494x.set(NumberUtils.string2int(myNobilityEntity.recommendNumber));
        this.f5484n.setText(Html.fromHtml(getString(R$string.fq_text_remain_recommend_times, new Object[]{String.valueOf(this.f5494x)})));
        this.f5491u.setText(Html.fromHtml(getString(R$string.fq_text_expired_time, new Object[]{TimeUtils.m10214c(NumberUtils.string2long(myNobilityEntity.endTime) * 1000)})));
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IRecommendSearchView
    /* renamed from: b */
    public void mo3034b(AnchorEntity anchorEntity) {
        int i = 0;
        this.f5492v.setVisibility(0);
        if (TextUtils.isEmpty(anchorEntity.nickname)) {
            this.f5493w = null;
            this.f5489s.setText(R$string.fq_text_recommend_search_empty);
            this.f5490t.setVisibility(4);
            return;
        }
        this.f5493w = anchorEntity;
        this.f5489s.setText(this.f4601c.getString(R$string.fq_text_live_id, anchorEntity.expGrade, anchorEntity.nickname));
        TextView textView = this.f5490t;
        if (!TextUtils.equals(anchorEntity.liveStatus, "1")) {
            i = 4;
        }
        textView.setVisibility(i);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public NobleRecommendPresenter mo17085z() {
        return new NobleRecommendPresenter(this.f4601c, this);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IRecommendSearchView
    /* renamed from: c */
    public void mo3033c(int i, String str) {
        String str2;
        String str3;
        switch (i) {
            case ConstantUtils.NOBILITY_RECOMMEND_STATUS_ERROR_CODE /* 200111 */:
                str2 = getString(R$string.fq_text_recommend_count_fail_title_tips_2);
                str = getString(R$string.fq_text_recommend_is_not_living);
                str3 = "RECOMMEND_FAIL";
                break;
            case ConstantUtils.NOBILITY_RECOMMEND_USED_ERROR_CODE /* 200112 */:
                str2 = getString(R$string.fq_text_recommend_count_fail_title_tips_3);
                str3 = "RECOMMEND_FAIL_3";
                break;
            default:
                return;
        }
        RecommendDialog.m14999a(str3, str2, str).show(getSupportFragmentManager());
    }
}
