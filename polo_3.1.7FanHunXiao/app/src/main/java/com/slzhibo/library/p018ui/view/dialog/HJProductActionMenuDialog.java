package com.slzhibo.library.p018ui.view.dialog;

import android.os.Bundle;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.p018ui.adapter.YYLinkActionMenuAdapter;
import com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.p018ui.view.divider.RVDividerLinear;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.List;
import p067e.p304t.p305a.p316h.p325d.OnHJProductCallback;

/* renamed from: com.slzhibo.library.ui.view.dialog.HJProductActionMenuDialog */
/* loaded from: classes2.dex */
public class HJProductActionMenuDialog extends BaseBottomDialogFragment {

    /* renamed from: f */
    public RecyclerView f6828f;

    /* renamed from: g */
    public YYLinkActionMenuAdapter f6829g;

    /* renamed from: h */
    public OnHJProductCallback f6830h;

    /* renamed from: i */
    public HJProductEntity f6831i;

    /* renamed from: com.slzhibo.library.ui.view.dialog.HJProductActionMenuDialog$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2481a implements View.OnClickListener {
        public View$OnClickListenerC2481a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HJProductActionMenuDialog.this.dismiss();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.HJProductActionMenuDialog$b */
    /* loaded from: classes2.dex */
    public class C2482b implements BaseQuickAdapter.OnItemClickListener {
        public C2482b() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            MenuEntity menuEntity = (MenuEntity) baseQuickAdapter.getItem(i);
            if (menuEntity != null && HJProductActionMenuDialog.this.f6830h != null) {
                HJProductActionMenuDialog.this.f6830h.mo4252a(menuEntity.getMenuType());
                HJProductActionMenuDialog.this.dismiss();
            }
        }
    }

    /* renamed from: b */
    public final MenuEntity m15614b(String str, int i) {
        MenuEntity menuEntity = new MenuEntity();
        menuEntity.menuTitle = str;
        menuEntity.menuType = i;
        return menuEntity;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f6831i = (HJProductEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_hj_dialog_action_menu;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(R$id.tv_cancel).setOnClickListener(new View$OnClickListenerC2481a());
        this.f6829g.setOnItemClickListener(new C2482b());
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f6828f = (RecyclerView) view.findViewById(R$id.rv_operate);
        m15612t();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onResume() {
        super.onResume();
        this.f6829g.setNewData(m15613r());
    }

    /* renamed from: r */
    public final List<MenuEntity> m15613r() {
        int i;
        String[] stringArray = getResources().getStringArray(R$array.fq_hj_product_action_menu);
        ArrayList arrayList = new ArrayList();
        String str = stringArray[0];
        HJProductEntity hJProductEntity = this.f6831i;
        if (hJProductEntity == null || !hJProductEntity.isPutAwayFlag()) {
            i = 1;
        } else {
            str = this.mContext.getString(R$string.fq_hj_product_shelf_down);
            i = 2;
        }
        arrayList.add(m15614b(str, i));
        arrayList.add(m15614b(stringArray[1], 8));
        arrayList.add(m15614b(stringArray[2], 3));
        return arrayList;
    }

    /* renamed from: t */
    public final void m15612t() {
        this.f6829g = new YYLinkActionMenuAdapter(R$layout.fq_item_actionsheet_text);
        this.f6828f.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f6828f.addItemDecoration(new RVDividerLinear(this.mContext, R$color.fq_view_divider_color));
        this.f6829g.bindToRecyclerView(this.f6828f);
        this.f6828f.setAdapter(this.f6829g);
    }

    /* renamed from: a */
    public static HJProductActionMenuDialog m15617a(HJProductEntity hJProductEntity, OnHJProductCallback dVar) {
        Bundle bundle = new Bundle();
        HJProductActionMenuDialog hJProductActionMenuDialog = new HJProductActionMenuDialog();
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, hJProductEntity);
        hJProductActionMenuDialog.setArguments(bundle);
        hJProductActionMenuDialog.m15615a(dVar);
        return hJProductActionMenuDialog;
    }

    /* renamed from: a */
    public void m15615a(OnHJProductCallback dVar) {
        this.f6830h = dVar;
    }
}
