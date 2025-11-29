package com.slzhibo.library.p018ui.view.dialog;

import android.content.Context;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.HJProductUrlEntity;
import com.slzhibo.library.p018ui.view.divider.RecyclerViewCornerRadius;
import com.slzhibo.library.p018ui.view.widget.pop.basepopup.BasePopupWindow;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import java.util.ArrayList;
import java.util.List;
import p067e.p304t.p305a.p432i.SystemUtils;

/* renamed from: com.slzhibo.library.ui.view.dialog.StreamResolutionDialog */
/* loaded from: classes2.dex */
public class StreamResolutionDialog extends BasePopupWindow {

    /* renamed from: l */
    public RecyclerView f7398l;

    /* renamed from: m */
    public C2720c f7399m;

    /* renamed from: n */
    public RecyclerViewCornerRadius f7400n;

    /* renamed from: o */
    public AbstractC2719b f7401o;

    /* renamed from: p */
    public List<HJProductUrlEntity> f7402p;

    /* renamed from: com.slzhibo.library.ui.view.dialog.StreamResolutionDialog$a */
    /* loaded from: classes2.dex */
    public class C2718a implements BaseQuickAdapter.OnItemClickListener {
        public C2718a() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            if (StreamResolutionDialog.this.f7401o != null) {
                StreamResolutionDialog.this.m13596a();
                StreamResolutionDialog.this.f7401o.onItemClick(i);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.StreamResolutionDialog$b */
    /* loaded from: classes2.dex */
    public interface AbstractC2719b {
        void onItemClick(int i);
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.StreamResolutionDialog$c */
    /* loaded from: classes2.dex */
    public class C2720c extends BaseQuickAdapter<HJProductUrlEntity, BaseViewHolder> {
        public C2720c(StreamResolutionDialog streamResolutionDialog, List<HJProductUrlEntity> list) {
            super(R$layout.fq_item_list_spinner_stream, list);
        }

        public void convert(BaseViewHolder baseViewHolder, HJProductUrlEntity hJProductUrlEntity) {
            int i = R$id.tv_spinner_item;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(hJProductUrlEntity.resolutionName);
            stringBuffer.append("(");
            stringBuffer.append(hJProductUrlEntity.resolution);
            stringBuffer.append(")");
            baseViewHolder.setText(i, stringBuffer.toString());
            baseViewHolder.getView(R$id.tv_spinner_item).setSelected(hJProductUrlEntity.select);
        }
    }

    public StreamResolutionDialog(Context context) {
        super(context);
        m14976r();
    }

    @Override // com.slzhibo.library.p018ui.view.widget.pop.basepopup.BasePopupWindow
    /* renamed from: j */
    public View mo13473j() {
        return m13595a(R$layout.fq_dialog_stream_spinner);
    }

    /* renamed from: r */
    public final void m14976r() {
        this.f7402p = new ArrayList();
        this.f7398l = (RecyclerView) m13573b(R$id.rv_spinner);
        this.f7399m = new C2720c(this, this.f7402p);
        this.f7398l.setLayoutManager(new LinearLayoutManager(m13574b()));
        this.f7400n = new RecyclerViewCornerRadius();
        this.f7400n.m14633a((int) SystemUtils.m1600a(10.0f));
        this.f7398l.addItemDecoration(this.f7400n);
        this.f7399m.bindToRecyclerView(this.f7398l);
        this.f7398l.setAdapter(this.f7399m);
        this.f7400n.m14632a(this.f7398l);
        this.f7399m.setOnItemClickListener(new C2718a());
    }

    /* renamed from: s */
    public void m14975s() {
        this.f7399m.notifyDataSetChanged();
    }

    public void setOnSpinnerItemClickListener(AbstractC2719b bVar) {
        this.f7401o = bVar;
    }

    /* renamed from: a */
    public void m14977a(List<HJProductUrlEntity> list) {
        this.f7402p.clear();
        this.f7402p.addAll(list);
        this.f7399m.notifyDataSetChanged();
    }
}
