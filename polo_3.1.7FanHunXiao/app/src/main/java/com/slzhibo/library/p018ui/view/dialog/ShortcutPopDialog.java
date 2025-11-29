package com.slzhibo.library.p018ui.view.dialog;

import android.support.p001v4.app.Fragment;
import android.support.p004v7.widget.LinearLayoutManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.p017db.ShortcutItemEntity;
import com.slzhibo.library.p018ui.adapter.ShortcutItemAdapter;
import com.slzhibo.library.p018ui.view.dialog.ShortcutPopDialog;
import com.slzhibo.library.p018ui.view.divider.RVDividerListShortcutMsg;
import com.slzhibo.library.p018ui.view.widget.MaxHeightRecyclerView;
import com.slzhibo.library.p018ui.view.widget.pop.basepopup.BasePopupWindow;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.dialog.ShortcutPopDialog */
/* loaded from: classes2.dex */
public class ShortcutPopDialog extends BasePopupWindow {

    /* renamed from: l */
    public MaxHeightRecyclerView f7388l;

    /* renamed from: m */
    public ShortcutItemAdapter f7389m;

    /* renamed from: n */
    public AbstractC2714a f7390n;

    /* renamed from: com.slzhibo.library.ui.view.dialog.ShortcutPopDialog$a */
    /* loaded from: classes2.dex */
    public interface AbstractC2714a {
        /* renamed from: a */
        void mo14991a();

        /* renamed from: a */
        void mo14990a(ShortcutItemEntity shortcutItemEntity);
    }

    public ShortcutPopDialog(Fragment fragment) {
        super(fragment);
        m14992r();
    }

    /* renamed from: a */
    public /* synthetic */ void m14995a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        ShortcutItemEntity shortcutItemEntity = (ShortcutItemEntity) baseQuickAdapter.getItem(i);
        if (shortcutItemEntity != null && this.f7390n != null) {
            m13596a();
            this.f7390n.mo14990a(shortcutItemEntity);
        }
    }

    /* renamed from: e */
    public /* synthetic */ void m14993e(View view) {
        if (this.f7390n != null) {
            m13596a();
            this.f7390n.mo14991a();
        }
    }

    @Override // com.slzhibo.library.p018ui.view.widget.pop.basepopup.BasePopupWindow
    /* renamed from: j */
    public View mo13473j() {
        return m13595a(R$layout.fq_dialog_pop_shortcut);
    }

    /* renamed from: r */
    public final void m14992r() {
        m13537k(true);
        this.f7388l = (MaxHeightRecyclerView) m13573b(R$id.rv_shortcut_list);
        this.f7389m = new ShortcutItemAdapter(R$layout.fq_item_shortcut);
        this.f7388l.setLayoutManager(new LinearLayoutManager(m13574b()));
        this.f7388l.addItemDecoration(new RVDividerListShortcutMsg(m13574b(), R$color.fq_msg_1AFFFFFF));
        View inflate = LayoutInflater.from(m13574b()).inflate(R$layout.fq_item_add_shortcut, (ViewGroup) null, false);
        this.f7389m.addFooterView(inflate);
        this.f7389m.bindToRecyclerView(this.f7388l);
        this.f7388l.setAdapter(this.f7389m);
        this.f7389m.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.f.b.t2
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                ShortcutPopDialog.this.m14995a(baseQuickAdapter, view, i);
            }
        });
        inflate.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.s2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShortcutPopDialog.this.m14993e(view);
            }
        });
    }

    /* renamed from: a */
    public void m14994a(List<ShortcutItemEntity> list) {
        ShortcutItemAdapter shortcutItemAdapter = this.f7389m;
        if (shortcutItemAdapter != null) {
            shortcutItemAdapter.setNewData(list);
            ((LinearLayoutManager) this.f7388l.getLayoutManager()).scrollToPositionWithOffset(0, 0);
        }
    }

    /* renamed from: a */
    public void m14997a(ShortcutItemEntity shortcutItemEntity) {
        ShortcutItemAdapter shortcutItemAdapter = this.f7389m;
        if (shortcutItemAdapter != null) {
            shortcutItemAdapter.m16893a(shortcutItemEntity);
            ((LinearLayoutManager) this.f7388l.getLayoutManager()).scrollToPositionWithOffset(0, 0);
        }
    }

    /* renamed from: a */
    public ShortcutPopDialog m14996a(AbstractC2714a aVar) {
        this.f7390n = aVar;
        return this;
    }
}
