package com.slzhibo.library.p018ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.Html;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.model.NobilityEntity;
import com.slzhibo.library.p018ui.activity.noble.NobilityOpenOrderActivity;
import com.slzhibo.library.p018ui.adapter.NobilityOpenAdapter;
import com.slzhibo.library.p018ui.fragment.NobilityOpenFragment;
import com.slzhibo.library.p018ui.view.dialog.LoadingDialog;
import com.slzhibo.library.p018ui.view.divider.RVDividerNobilityOpenGrid;
import com.slzhibo.library.p018ui.view.headview.NobilityOpenHeadView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import java.util.ArrayList;
import java.util.List;
import p067e.p304t.p305a.p311e.BasePresenter;
import p067e.p304t.p305a.p312f.NobilityDownLoadManager;
import p067e.p304t.p305a.p432i.C6014k;
import p067e.p304t.p305a.p432i.RxViewUtils;

/* renamed from: com.slzhibo.library.ui.fragment.NobilityOpenFragment */
/* loaded from: classes2.dex */
public class NobilityOpenFragment extends BaseFragment {

    /* renamed from: b */
    public TextView f5790b;

    /* renamed from: c */
    public TextView f5791c;

    /* renamed from: d */
    public TextView f5792d;

    /* renamed from: e */
    public TextView f5793e;

    /* renamed from: f */
    public LinearLayout f5794f;

    /* renamed from: g */
    public RecyclerView f5795g;

    /* renamed from: h */
    public NobilityOpenAdapter f5796h;

    /* renamed from: i */
    public NobilityOpenHeadView f5797i;

    /* renamed from: j */
    public NobilityEntity f5798j;

    /* renamed from: k */
    public int f5799k = -1;

    /* renamed from: l */
    public LoadingDialog f5800l;

    @Override // com.slzhibo.library.base.BaseFragment
    public BasePresenter createPresenter() {
        return null;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f5798j = (NobilityEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        NobilityEntity nobilityEntity = this.f5798j;
        this.f5799k = nobilityEntity != null ? NumberUtils.string2int(nobilityEntity.type) : 0;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_fragment_nobility_open;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        RxViewUtils.m1121a().m1120a(this.f5793e, 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.c.h0
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                NobilityOpenFragment.this.m16753a(obj);
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.f5790b = (TextView) view.findViewById(R$id.tv_first_open);
        this.f5791c = (TextView) view.findViewById(R$id.tv_renewal_fee);
        this.f5793e = (TextView) view.findViewById(R$id.tv_open);
        this.f5792d = (TextView) view.findViewById(R$id.tv_tips);
        this.f5794f = (LinearLayout) view.findViewById(R$id.ll_open_bg);
        this.f5795g = (RecyclerView) view.findViewById(R$id.recycler_view);
        this.f5800l = new LoadingDialog(this.mContext, getString(R$string.fq_nobility_open_loading_tips));
        this.f5793e.setEnabled(AppUtils.isEnableNobility());
        m16747v();
        NobilityEntity nobilityEntity = this.f5798j;
        if (nobilityEntity != null) {
            this.f5790b.setText(Html.fromHtml(getString(R$string.fq_nobility_open_first_tips, m16752a(nobilityEntity.getOpenPrice()), AppUtils.formatDisplayPrice(this.f5798j.getRebatePrice(), false), AppUtils.getNobilityGoldUnitStr(this.mContext))));
            this.f5791c.setText(Html.fromHtml(getString(R$string.fq_nobility_open_fee_tips, m16752a(this.f5798j.getRenewPrice()), AppUtils.formatDisplayPrice(this.f5798j.getRebatePrice(), false), AppUtils.getNobilityGoldUnitStr(this.mContext))));
            int i = 4;
            this.f5792d.setVisibility(this.f5798j.isBanBuy() ? 0 : 4);
            LinearLayout linearLayout = this.f5794f;
            if (!this.f5798j.isBanBuy()) {
                i = 0;
            }
            linearLayout.setVisibility(i);
            if (!this.f5798j.isBanBuy()) {
                this.f5793e.setText(this.f5798j.isRenew() ? R$string.fq_nobility_renewal_fee : R$string.fq_btn_open);
            }
        }
    }

    /* renamed from: q */
    public final void m16750q() {
        LoadingDialog loadingDialog = this.f5800l;
        if (loadingDialog != null && loadingDialog.isShowing()) {
            this.f5800l.dismiss();
        }
    }

    /* renamed from: r */
    public final String[] m16749r() {
        switch (this.f5799k) {
            case 1:
                return getResources().getStringArray(R$array.fq_nobility_privilege_open_tips_desc_1);
            case 2:
                return getResources().getStringArray(R$array.fq_nobility_privilege_open_tips_desc_2);
            case 3:
                return getResources().getStringArray(R$array.fq_nobility_privilege_open_tips_desc_3);
            case 4:
                return getResources().getStringArray(R$array.fq_nobility_privilege_open_tips_desc_4);
            case 5:
                return getResources().getStringArray(R$array.fq_nobility_privilege_open_tips_desc_5);
            case 6:
                return getResources().getStringArray(R$array.fq_nobility_privilege_open_tips_desc_6);
            case 7:
                return getResources().getStringArray(R$array.fq_nobility_privilege_open_tips_desc_7);
            default:
                return getResources().getStringArray(R$array.fq_nobility_privilege_open_tips_desc_1);
        }
    }

    /* renamed from: t */
    public final List<MenuEntity> m16748t() {
        ArrayList arrayList = new ArrayList();
        int[] iArr = {R$drawable.fq_ic_nobility_privilege_label_2, R$drawable.fq_ic_nobility_privilege_label_5, R$drawable.fq_ic_nobility_privilege_label_4, R$drawable.fq_ic_nobility_privilege_label_3, R$drawable.fq_ic_nobility_privilege_label_1, R$drawable.fq_ic_nobility_privilege_label_6, R$drawable.fq_ic_nobility_privilege_label_7, R$drawable.fq_ic_nobility_privilege_label_8, R$drawable.fq_ic_nobility_privilege_label_12, R$drawable.fq_ic_nobility_stealth_in_list, R$drawable.fq_ic_nobility_privilege_label_11, R$drawable.fq_ic_nobility_privilege_label_10, R$drawable.fq_ic_nobility_privilege_label_9, R$drawable.fq_ic_nobility_privilege_label_14};
        String[] r = m16749r();
        String[] stringArray = getResources().getStringArray(R$array.fq_nobility_privilege_open_tips);
        for (int i = 0; i < r.length; i++) {
            MenuEntity menuEntity = new MenuEntity();
            menuEntity.menuTitle = stringArray[i];
            menuEntity.menuDesc = r[i];
            menuEntity.menuIcon = iArr[i];
            if (this.f5799k == 1 && i >= 5) {
                menuEntity.isSelected = true;
            }
            if (this.f5799k == 2 && i >= 6) {
                menuEntity.isSelected = true;
            }
            if (this.f5799k == 3 && i >= 6) {
                menuEntity.isSelected = true;
            }
            if (this.f5799k == 4 && i >= 8) {
                menuEntity.isSelected = true;
            }
            if (this.f5799k == 5 && i >= 9) {
                menuEntity.isSelected = true;
            }
            if (this.f5799k == 6 && i >= 10) {
                menuEntity.isSelected = true;
            }
            arrayList.add(menuEntity);
        }
        return arrayList;
    }

    /* renamed from: v */
    public final void m16747v() {
        this.f5797i = new NobilityOpenHeadView(this.mContext);
        this.f5796h = new NobilityOpenAdapter(R$layout.fq_item_grid_nobility_open);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.mContext, 4);
        this.f5795g.addItemDecoration(new RVDividerNobilityOpenGrid(getContext(), R$color.fq_colorWhite));
        this.f5795g.setLayoutManager(gridLayoutManager);
        this.f5795g.setAdapter(this.f5796h);
        this.f5796h.bindToRecyclerView(this.f5795g);
        this.f5796h.addHeaderView(this.f5797i);
        this.f5796h.setNewData(m16748t());
        this.f5797i.m14508c(this.f5799k);
    }

    /* renamed from: w */
    public final void m16746w() {
        Intent intent = new Intent(this.mContext, NobilityOpenOrderActivity.class);
        intent.putExtra(ConstantUtils.RESULT_ITEM, this.f5798j);
        startActivity(intent);
    }

    /* renamed from: a */
    public static NobilityOpenFragment m16755a(NobilityEntity nobilityEntity) {
        Bundle bundle = new Bundle();
        NobilityOpenFragment nobilityOpenFragment = new NobilityOpenFragment();
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, nobilityEntity);
        nobilityOpenFragment.setArguments(bundle);
        return nobilityOpenFragment;
    }

    /* renamed from: a */
    public /* synthetic */ void m16753a(Object obj) {
        if (!AppUtils.isCanShowOpenNobilityAnim(this.f5799k)) {
            m16746w();
        } else if (!C6014k.m1336j(NobilityDownLoadManager.m4362b().m4361b(this.f5799k))) {
            NobilityDownLoadManager.m4362b().m4371a(this.f5799k, this.f5800l, new p067e.p304t.p305a.p316h.p324c.NobilityOpenFragment(this));
        } else {
            m16746w();
        }
    }

    /* renamed from: a */
    public final String m16752a(String str) {
        return AppUtils.formatMoneyUnitStr(this.mContext, str, false);
    }
}
