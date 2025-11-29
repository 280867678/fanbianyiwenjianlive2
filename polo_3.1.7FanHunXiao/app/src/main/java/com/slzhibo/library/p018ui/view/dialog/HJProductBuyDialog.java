package com.slzhibo.library.p018ui.view.dialog;

import android.os.Bundle;
import android.view.View;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.p018ui.view.dialog.HJProductBuyDialog;
import com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment;
import p067e.p304t.p305a.p316h.p325d.OnHJProductCallback;
import p067e.p304t.p305a.p432i.RxViewUtils;

/* renamed from: com.slzhibo.library.ui.view.dialog.HJProductBuyDialog */
/* loaded from: classes2.dex */
public class HJProductBuyDialog extends BaseDialogFragment {

    /* renamed from: b */
    public OnHJProductCallback f6834b;

    /* renamed from: com.slzhibo.library.ui.view.dialog.HJProductBuyDialog$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2483a implements View.OnClickListener {
        public View$OnClickListenerC2483a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HJProductBuyDialog.this.dismiss();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.HJProductBuyDialog$b */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2484b implements View.OnClickListener {
        public View$OnClickListenerC2484b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HJProductBuyDialog.this.dismiss();
        }
    }

    /* renamed from: b */
    public static HJProductBuyDialog m15609b(OnHJProductCallback dVar) {
        Bundle bundle = new Bundle();
        HJProductBuyDialog hJProductBuyDialog = new HJProductBuyDialog();
        hJProductBuyDialog.setArguments(bundle);
        hJProductBuyDialog.m15611a(dVar);
        return hJProductBuyDialog;
    }

    /* renamed from: a */
    public /* synthetic */ void m15610a(Object obj) {
        if (this.f6834b != null) {
            dismiss();
            this.f6834b.mo4253a();
        }
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_hj_product_buy;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.0d;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        view.findViewById(R$id.iv_close).setOnClickListener(new View$OnClickListenerC2483a());
        view.findViewById(R$id.tv_think).setOnClickListener(new View$OnClickListenerC2484b());
        RxViewUtils.m1121a().m1120a(view.findViewById(R$id.iv_buy), 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.f.b.d1
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                HJProductBuyDialog.this.m15610a(obj);
            }
        });
    }

    /* renamed from: a */
    public void m15611a(OnHJProductCallback dVar) {
        this.f6834b = dVar;
    }
}
