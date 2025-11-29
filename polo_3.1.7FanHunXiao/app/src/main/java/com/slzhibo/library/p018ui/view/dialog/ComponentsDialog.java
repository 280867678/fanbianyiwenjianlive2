package com.slzhibo.library.p018ui.view.dialog;

import android.os.Bundle;
import android.support.p001v4.view.ViewPager;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.ComponentsEntity;
import com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.utils.CacheUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.List;
import p067e.p304t.p305a.p316h.p328f.p329a.ComponentsPanelControl;

/* renamed from: com.slzhibo.library.ui.view.dialog.ComponentsDialog */
/* loaded from: classes2.dex */
public class ComponentsDialog extends BaseBottomDialogFragment {

    /* renamed from: f */
    public ViewPager f6650f;

    /* renamed from: g */
    public TextView f6651g;

    /* renamed from: h */
    public TextView f6652h;

    /* renamed from: i */
    public LinearLayout f6653i;

    /* renamed from: j */
    public ComponentsPanelControl f6654j;

    /* renamed from: k */
    public AbstractC2439b f6655k;

    /* renamed from: l */
    public boolean f6656l = false;

    /* renamed from: com.slzhibo.library.ui.view.dialog.ComponentsDialog$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2438a implements View.OnClickListener {
        public View$OnClickListenerC2438a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ComponentsDialog.this.m15842t();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.ComponentsDialog$b */
    /* loaded from: classes2.dex */
    public interface AbstractC2439b {
        /* renamed from: a */
        void mo15841a(int i, ComponentsEntity componentsEntity);
    }

    /* renamed from: b */
    public final List<ComponentsEntity> m15845b(List<ComponentsEntity> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            for (ComponentsEntity componentsEntity : list) {
                if (componentsEntity.isCacheLotteryComponents()) {
                    componentsEntity.name = this.mContext.getString(R$string.fq_lottery_menu);
                }
                arrayList.add(componentsEntity);
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    public final void m15844f(List<ComponentsEntity> list) {
        if (list == null || list.isEmpty()) {
            list = m15845b(null);
        }
        ComponentsPanelControl s1Var = this.f6654j;
        if (s1Var == null) {
            this.f6654j = new ComponentsPanelControl(this.mContext, this.f6650f, this.f6653i, list);
            AbstractC2439b bVar = this.f6655k;
            if (bVar != null) {
                this.f6654j.setOnItemClickListener(bVar);
                return;
            }
            return;
        }
        s1Var.m3510a(list);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f6656l = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public float getDimAmount() {
        return 0.0f;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_live_game_view;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f6652h.setOnClickListener(new View$OnClickListenerC2438a());
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f6650f = (ViewPager) view.findViewById(R$id.view_pager);
        this.f6651g = (TextView) view.findViewById(R$id.tv_loading_view);
        this.f6652h = (TextView) view.findViewById(R$id.tv_loading_fail);
        this.f6653i = (LinearLayout) view.findViewById(R$id.ll_dot_bg);
        m15842t();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onResume() {
        super.onResume();
        ComponentsPanelControl s1Var = this.f6654j;
        if (s1Var != null) {
            s1Var.m3509a(this.f6656l);
        }
    }

    /* renamed from: r */
    public final void m15843r() {
        List<ComponentsEntity> localCacheComponentsList = CacheUtils.getLocalCacheComponentsList();
        m15848a(2);
        if (localCacheComponentsList == null || localCacheComponentsList.isEmpty()) {
            m15844f(m15845b(null));
        } else {
            m15844f(m15845b(localCacheComponentsList));
        }
    }

    public void setOnItemClickListener(AbstractC2439b bVar) {
        this.f6655k = bVar;
    }

    /* renamed from: t */
    public final void m15842t() {
        m15843r();
    }

    /* renamed from: a */
    public static ComponentsDialog m15846a(boolean z, AbstractC2439b bVar) {
        Bundle bundle = new Bundle();
        ComponentsDialog componentsDialog = new ComponentsDialog();
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        componentsDialog.setOnItemClickListener(bVar);
        componentsDialog.setArguments(bundle);
        return componentsDialog;
    }

    /* renamed from: a */
    public final void m15848a(int i) {
        int i2 = 0;
        this.f6651g.setVisibility(i == 1 ? 0 : 4);
        this.f6652h.setVisibility(i == 3 ? 0 : 4);
        ViewPager viewPager = this.f6650f;
        if (i != 2) {
            i2 = 4;
        }
        viewPager.setVisibility(i2);
    }
}
