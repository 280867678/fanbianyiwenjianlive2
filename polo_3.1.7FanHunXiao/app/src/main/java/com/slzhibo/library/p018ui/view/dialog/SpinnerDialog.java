package com.slzhibo.library.p018ui.view.dialog;

import android.graphics.Color;
import android.support.p001v4.app.Fragment;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.p018ui.view.divider.RecyclerViewCornerRadius;
import com.slzhibo.library.p018ui.view.widget.pop.basepopup.BasePopupWindow;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import java.util.List;
import p067e.p304t.p305a.p432i.SystemUtils;

/* renamed from: com.slzhibo.library.ui.view.dialog.SpinnerDialog */
/* loaded from: classes2.dex */
public class SpinnerDialog extends BasePopupWindow {

    /* renamed from: l */
    public RecyclerView f7391l;

    /* renamed from: m */
    public C2717c f7392m;

    /* renamed from: n */
    public RecyclerViewCornerRadius f7393n;

    /* renamed from: o */
    public AbstractC2716b f7394o;

    /* renamed from: com.slzhibo.library.ui.view.dialog.SpinnerDialog$a */
    /* loaded from: classes2.dex */
    public class C2715a implements BaseQuickAdapter.OnItemClickListener {
        public C2715a() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            SpinnerDialog.this.f7392m.m14983a(i);
            if (SpinnerDialog.this.f7394o != null) {
                SpinnerDialog.this.m13596a();
                SpinnerDialog.this.f7394o.mo14984a((String) baseQuickAdapter.getItem(i), i);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.SpinnerDialog$b */
    /* loaded from: classes2.dex */
    public interface AbstractC2716b {
        /* renamed from: a */
        void mo14984a(String str, int i);
    }

    public SpinnerDialog(Fragment fragment, List<String> list) {
        super(fragment);
        m14988a(list);
    }

    @Override // com.slzhibo.library.p018ui.view.widget.pop.basepopup.BasePopupWindow
    /* renamed from: j */
    public View mo13473j() {
        return m13595a(R$layout.fq_dialog_pay_spinner);
    }

    /* renamed from: r */
    public String m14986r() {
        return this.f7392m.getItem(0);
    }

    /* renamed from: s */
    public void m14985s(int i) {
        this.f7392m.m14983a(i);
    }

    public void setOnSpinnerItemClickListener(AbstractC2716b bVar) {
        this.f7394o = bVar;
    }

    /* renamed from: a */
    public final void m14988a(List<String> list) {
        this.f7391l = (RecyclerView) m13573b(R$id.rv_spinner);
        this.f7392m = new C2717c(this, list);
        this.f7391l.setLayoutManager(new LinearLayoutManager(m13574b()));
        this.f7393n = new RecyclerViewCornerRadius();
        this.f7393n.m14633a((int) SystemUtils.m1600a(10.0f));
        this.f7391l.addItemDecoration(this.f7393n);
        this.f7392m.bindToRecyclerView(this.f7391l);
        this.f7391l.setAdapter(this.f7392m);
        this.f7393n.m14632a(this.f7391l);
        this.f7392m.setOnItemClickListener(new C2715a());
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.SpinnerDialog$c */
    /* loaded from: classes2.dex */
    public class C2717c extends BaseQuickAdapter<String, BaseViewHolder> {

        /* renamed from: a */
        public int f7396a = -1;

        public C2717c(SpinnerDialog spinnerDialog, List<String> list) {
            super(R$layout.fq_item_list_spinner_pay, list);
        }

        /* renamed from: a */
        public void convert(BaseViewHolder baseViewHolder, String str) {
            baseViewHolder.setText(R$id.tv_spinner_item, str);
            int i = -1;
            baseViewHolder.setBackgroundColor(R$id.rl_spinner_bg, baseViewHolder.getLayoutPosition() == this.f7396a ? Color.parseColor("#FF5252") : -1);
            int i2 = R$id.tv_spinner_item;
            if (baseViewHolder.getLayoutPosition() != this.f7396a) {
                i = Color.parseColor("#292F37");
            }
            baseViewHolder.setTextColor(i2, i);
        }

        /* renamed from: a */
        public void m14983a(int i) {
            this.f7396a = i;
            notifyDataSetChanged();
        }
    }
}
