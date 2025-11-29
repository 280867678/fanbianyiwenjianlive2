package com.slzhibo.library.p018ui.activity.live;

import android.os.Bundle;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.Html;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.ImpressionEntity;
import com.slzhibo.library.model.p017db.LightImpressionDBEntity;
import com.slzhibo.library.p018ui.activity.live.AnchorImpressionActivity;
import com.slzhibo.library.p018ui.adapter.AnchorImpressionAdapter;
import com.slzhibo.library.p018ui.view.divider.RVDividerGridItem3;
import com.slzhibo.library.p018ui.view.widget.StateView;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.List;
import p067e.p304t.p305a.p316h.p327e.AnchorImpressionPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IAnchorImpressionView;
import p067e.p304t.p305a.p432i.C5970b0;
import p067e.p304t.p305a.p432i.DBUtils;

/* renamed from: com.slzhibo.library.ui.activity.live.AnchorImpressionActivity */
/* loaded from: classes2.dex */
public class AnchorImpressionActivity extends BaseActivity<AnchorImpressionPresenter> implements IAnchorImpressionView {

    /* renamed from: n */
    public TextView f4782n;

    /* renamed from: o */
    public RecyclerView f4783o;

    /* renamed from: p */
    public AnchorImpressionAdapter f4784p;

    /* renamed from: q */
    public List<String> f4785q;

    /* renamed from: r */
    public List<ImpressionEntity> f4786r = new ArrayList();

    /* renamed from: s */
    public String f4787s;

    /* renamed from: t */
    public String f4788t;

    /* renamed from: u */
    public String f4789u;

    /* renamed from: v */
    public ImpressionEntity f4790v;

    /* renamed from: com.slzhibo.library.ui.activity.live.AnchorImpressionActivity$a */
    /* loaded from: classes2.dex */
    public class C2007a implements StateView.AbstractC2856e {
        public C2007a() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
        /* renamed from: a */
        public void mo3390a() {
            if (AnchorImpressionActivity.this.f4790v != null) {
                ((AnchorImpressionPresenter) AnchorImpressionActivity.this.f4602d).m3859a(AnchorImpressionActivity.this.f4788t, AnchorImpressionActivity.this.f4789u, AnchorImpressionActivity.this.f4604f);
            }
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_achieve_activity_anchor_impression;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IAnchorImpressionView
    /* renamed from: D */
    public void mo3158D() {
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        this.f4784p.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.a.b.b
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                AnchorImpressionActivity.this.m18233a(baseQuickAdapter, view, i);
            }
        });
        this.f4604f.setOnRetryClickListener(new C2007a());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: Q */
    public View mo17146Q() {
        return findViewById(R$id.fl_content_view);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IAnchorImpressionView
    /* renamed from: f */
    public void mo3156f(List<ImpressionEntity> list) {
        this.f4786r.clear();
        this.f4786r.addAll(list);
        List<String> list2 = this.f4785q;
        if (list2 == null || list2.isEmpty()) {
            this.f4784p.notifyDataSetChanged();
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            ImpressionEntity impressionEntity = list.get(i);
            if (this.f4785q.contains(impressionEntity.impressionId)) {
                this.f4784p.m17079a(String.valueOf(i), impressionEntity.impressionId);
            }
        }
        this.f4784p.notifyDataSetChanged();
    }

    /* renamed from: h0 */
    public final void m18227h0() {
        this.f4783o.setLayoutManager(new GridLayoutManager(this.f4601c, 3));
        this.f4784p = new AnchorImpressionAdapter(R$layout.fq_achieve_item_impression_label, this.f4786r);
        this.f4783o.addItemDecoration(new RVDividerGridItem3(this.f4601c, 17170445));
        this.f4783o.setAdapter(this.f4784p);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initData() {
        this.f4790v = (ImpressionEntity) getIntent().getParcelableExtra(ConstantUtils.RESULT_ITEM);
        ImpressionEntity impressionEntity = this.f4790v;
        if (impressionEntity != null) {
            this.f4782n.setText(Html.fromHtml(getString(R$string.fq_achieve_add_anchor_impression_tips, new Object[]{impressionEntity.anchorName})));
            ImpressionEntity impressionEntity2 = this.f4790v;
            this.f4787s = impressionEntity2.anchorId;
            this.f4789u = impressionEntity2.anchorOpenId;
            this.f4788t = impressionEntity2.anchorAppId;
            this.f4785q = ((AnchorImpressionPresenter) this.f4602d).m3860a(this.f4787s, this.f4788t);
            ((AnchorImpressionPresenter) this.f4602d).m3859a(this.f4788t, this.f4789u, this.f4604f);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.f4782n = (TextView) findViewById(R$id.tv_anchor_name);
        this.f4783o = (RecyclerView) findViewById(R$id.recycler_view);
        m18416a(R$string.fq_achieve_add_anchor_impression, R$string.fq_btn_save, new View.OnClickListener() { // from class: e.t.a.h.a.b.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnchorImpressionActivity.this.m18235a(view);
            }
        });
        m18227h0();
    }

    /* renamed from: a */
    public /* synthetic */ void m18235a(View view) {
        List<ImpressionEntity> list = this.f4786r;
        if (!(list == null || list.isEmpty())) {
            List<String> a = this.f4784p.m17082a();
            String a2 = C5970b0.m1621a(a);
            this.f4785q = ((AnchorImpressionPresenter) this.f4602d).m3860a(this.f4787s, this.f4788t);
            List<String> list2 = this.f4785q;
            String str = "";
            if (list2 != null && !list2.isEmpty()) {
                StringBuffer stringBuffer = new StringBuffer();
                for (String str2 : this.f4785q) {
                    if (!a.contains(str2)) {
                        stringBuffer.append(str2);
                        stringBuffer.append(",");
                    }
                }
                if (stringBuffer.length() != 0) {
                    str = stringBuffer.substring(0, stringBuffer.length() - 1);
                }
            }
            ((AnchorImpressionPresenter) this.f4602d).m3858a(this.f4788t, this.f4789u, a2, str);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public AnchorImpressionPresenter mo17085z() {
        return new AnchorImpressionPresenter(this.f4601c, this);
    }

    /* renamed from: a */
    public /* synthetic */ void m18233a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        this.f4784p.m17080a(String.valueOf(i), this.f4786r.get(i));
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IAnchorImpressionView
    /* renamed from: a */
    public void mo3157a(List<ImpressionEntity> list, String str) {
        m18232a(this.f4787s, this.f4788t, str);
        m18393j(R$string.fq_achieve_save_success);
        finish();
    }

    /* renamed from: a */
    public final void m18232a(String str, String str2, String str3) {
        LightImpressionDBEntity lightImpressionDBEntity = new LightImpressionDBEntity();
        lightImpressionDBEntity.appId = UserInfoManager.getInstance().getAppId();
        lightImpressionDBEntity.userId = UserInfoManager.getInstance().getUserId();
        lightImpressionDBEntity.anchorId = str;
        lightImpressionDBEntity.anchorAppId = str2;
        lightImpressionDBEntity.impressionIds = str3;
        DBUtils.m1570a(lightImpressionDBEntity);
    }
}
