package com.slzhibo.library.p018ui.activity.noble;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.event.NobilityOpenEvent;
import com.slzhibo.library.p018ui.activity.noble.NobleHiddenInRankListActivity;
import com.slzhibo.library.utils.ConstantUtils;
import p067e.p099b.p100a.p102b.ToastUtils;
import p067e.p304t.p305a.p316h.p327e.RankHiddenPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IHiddenInRankListView;
import p522h.p523a.p524a.EventBus;

/* renamed from: com.slzhibo.library.ui.activity.noble.NobleHiddenInRankListActivity */
/* loaded from: classes2.dex */
public class NobleHiddenInRankListActivity extends BaseActivity<RankHiddenPresenter> implements IHiddenInRankListView {

    /* renamed from: n */
    public CheckBox f5483n;

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_nobility_rank_hidden;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHiddenInRankListView
    /* renamed from: I */
    public void mo3031I() {
        EventBus.m309d().m320a(new NobilityOpenEvent());
    }

    /* renamed from: a */
    public /* synthetic */ void m17273a(View view) {
        ((RankHiddenPresenter) this.f4602d).m3595a(this.f5483n.isChecked());
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHiddenInRankListView
    /* renamed from: b */
    public void mo3030b(String str) {
        ToastUtils.m10208a(str);
        this.f5483n.toggle();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        m18395i(R$string.fq_nobility_privilege_hidden_in_rank_list);
        this.f5483n = (CheckBox) findViewById(R$id.cb_box);
        this.f5483n.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.d.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NobleHiddenInRankListActivity.this.m17273a(view);
            }
        });
        this.f5483n.setChecked(getIntent().getBooleanExtra(ConstantUtils.RESULT_FLAG, false));
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public RankHiddenPresenter mo17085z() {
        return new RankHiddenPresenter(this, this);
    }
}
