package com.slzhibo.library.p018ui.view.dialog;

import android.support.p001v4.app.Fragment;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.GiftBatchItemEntity;
import com.slzhibo.library.p018ui.view.dialog.GiftNumPopDialog;
import com.slzhibo.library.p018ui.view.divider.RecyclerViewCornerRadius;
import com.slzhibo.library.p018ui.view.gift.GiftNumAdapter;
import com.slzhibo.library.p018ui.view.widget.pop.basepopup.BasePopupWindow;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.List;
import p067e.p304t.p305a.p432i.SystemUtils;

/* renamed from: com.slzhibo.library.ui.view.dialog.GiftNumPopDialog */
/* loaded from: classes2.dex */
public class GiftNumPopDialog extends BasePopupWindow {

    /* renamed from: l */
    public RecyclerView f6739l;

    /* renamed from: m */
    public GiftNumAdapter f6740m;

    /* renamed from: n */
    public List<GiftBatchItemEntity> f6741n;

    /* renamed from: o */
    public RecyclerViewCornerRadius f6742o;

    /* renamed from: p */
    public AbstractC2457a f6743p;

    /* renamed from: com.slzhibo.library.ui.view.dialog.GiftNumPopDialog$a */
    /* loaded from: classes2.dex */
    public interface AbstractC2457a {
        /* renamed from: a */
        void mo3437a(GiftBatchItemEntity giftBatchItemEntity);
    }

    public GiftNumPopDialog(Fragment fragment) {
        super(fragment);
        m15724r();
    }

    /* renamed from: a */
    public /* synthetic */ void m15726a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        GiftBatchItemEntity giftBatchItemEntity = (GiftBatchItemEntity) baseQuickAdapter.getItem(i);
        if (giftBatchItemEntity != null) {
            this.f6740m.m14576a(i);
            if (this.f6743p != null) {
                m13596a();
                this.f6743p.mo3437a(giftBatchItemEntity);
            }
        }
    }

    @Override // com.slzhibo.library.p018ui.view.widget.pop.basepopup.BasePopupWindow
    /* renamed from: j */
    public View mo13473j() {
        return m13595a(R$layout.fq_dialog_pop_gift_num_choose);
    }

    /* renamed from: r */
    public final void m15724r() {
        this.f6741n = new ArrayList();
        this.f6739l = (RecyclerView) m13573b(R$id.fq_rv_num_list);
        this.f6740m = new GiftNumAdapter(R$layout.fq_item_gift_num, this.f6741n);
        this.f6739l.setLayoutManager(new LinearLayoutManager(m13574b()));
        this.f6742o = new RecyclerViewCornerRadius();
        this.f6742o.m14633a((int) SystemUtils.m1600a(10.0f));
        this.f6739l.addItemDecoration(this.f6742o);
        this.f6740m.bindToRecyclerView(this.f6739l);
        this.f6739l.setAdapter(this.f6740m);
        this.f6740m.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.f.b.e0
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                GiftNumPopDialog.this.m15726a(baseQuickAdapter, view, i);
            }
        });
    }

    /* renamed from: a */
    public void m15725a(List<GiftBatchItemEntity> list) {
        RecyclerView recyclerView;
        if (list != null && !list.isEmpty()) {
            this.f6741n.clear();
            this.f6741n.addAll(list);
            this.f6741n.add(new GiftBatchItemEntity("一心一意", 1));
            this.f6740m.m14576a(-1);
            RecyclerViewCornerRadius recyclerViewCornerRadius = this.f6742o;
            if (recyclerViewCornerRadius != null && (recyclerView = this.f6739l) != null) {
                recyclerViewCornerRadius.m14628b(recyclerView);
            }
        }
    }

    /* renamed from: a */
    public GiftNumPopDialog m15727a(AbstractC2457a aVar) {
        this.f6743p = aVar;
        return this;
    }
}
