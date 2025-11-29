package com.slzhibo.library.p018ui.view.dialog;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.p001v4.content.ContextCompat;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.util.DisplayMetrics;
import android.view.View;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.p018ui.adapter.LabelMenuAdapter;
import com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.p018ui.view.divider.decoration.Y_DividerItemDecoration;
import p067e.p304t.p305a.p316h.p328f.p335c.p336a.Y_Divider;
import p067e.p304t.p305a.p316h.p328f.p335c.p336a.Y_DividerBuilder;

/* renamed from: com.slzhibo.library.ui.view.dialog.LabelDialog */
/* loaded from: classes2.dex */
public class LabelDialog extends BaseDialogFragment {

    /* renamed from: b */
    public RecyclerView f6909b;

    /* renamed from: c */
    public LabelMenuAdapter f6910c;

    /* renamed from: com.slzhibo.library.ui.view.dialog.LabelDialog$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2518a implements View.OnClickListener {
        public View$OnClickListenerC2518a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LabelDialog.this.dismiss();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LabelDialog$b */
    /* loaded from: classes2.dex */
    public static class C2519b extends Y_DividerItemDecoration {

        /* renamed from: a */
        public final Context f6912a;

        /* renamed from: b */
        public int f6913b;

        public /* synthetic */ C2519b(Context context, int i, View$OnClickListenerC2518a aVar) {
            this(context, i);
        }

        @Override // com.slzhibo.library.p018ui.view.divider.decoration.Y_DividerItemDecoration
        public Y_Divider getDivider(int i) {
            int i2 = i % 2;
            if (i2 == 0 || i2 == 1) {
                Y_DividerBuilder cVar = new Y_DividerBuilder();
                cVar.m3323a(true, ContextCompat.getColor(this.f6912a, this.f6913b), 20.0f, 0.0f, 0.0f);
                return cVar.m3324a();
            }
            Y_DividerBuilder cVar2 = new Y_DividerBuilder();
            cVar2.m3323a(true, ContextCompat.getColor(this.f6912a, this.f6913b), 20.0f, 0.0f, 0.0f);
            return cVar2.m3324a();
        }

        public C2519b(Context context, @ColorRes int i) {
            super(context);
            this.f6912a = context;
            this.f6913b = i;
        }
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_layout_label;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        this.f6909b = (RecyclerView) view.findViewById(R$id.recycler_view);
        m15526q();
        view.findViewById(R$id.rl_label_root).setOnClickListener(new View$OnClickListenerC2518a());
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment, com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.DialogFragment, android.support.p001v4.app.Fragment
    public void onStart() {
        super.onStart();
        if (((BaseDialogFragment) this).mDialog != null) {
            getActivity().getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
            ((BaseDialogFragment) this).mDialog.getWindow().setLayout(-1, -1);
            ((BaseDialogFragment) this).mDialog.setCancelable(false);
            ((BaseDialogFragment) this).mDialog.getWindow().setDimAmount(0.5f);
            ((BaseDialogFragment) this).mDialog.setCanceledOnTouchOutside(false);
        }
    }

    /* renamed from: q */
    public final void m15526q() {
        this.f6909b.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.f6909b.addItemDecoration(new C2519b(this.mContext, 17170445, null));
        LabelMenuAdapter labelMenuAdapter = this.f6910c;
        if (labelMenuAdapter != null) {
            this.f6909b.setAdapter(labelMenuAdapter);
        }
    }
}
