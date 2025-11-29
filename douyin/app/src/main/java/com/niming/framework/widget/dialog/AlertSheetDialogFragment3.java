package com.niming.framework.widget.dialog;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.k0;
import com.niming.framework.R;
import com.niming.framework.base.BaseDialogFragment;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes2.dex */
public class AlertSheetDialogFragment3 extends BaseDialogFragment {
    d A0;
    RecyclerView q0;
    private c r0;
    private Drawable s0;
    private ArrayList<CharSequence> t0;
    private boolean[] u0;
    private CharSequence v0;
    private boolean w0;
    private boolean x0;
    private float y0;
    private boolean z0;

    /* loaded from: classes2.dex */
    class a implements c.b {
        a() {
        }

        @Override // com.niming.framework.widget.dialog.AlertSheetDialogFragment3.c.b
        public void clickCell(int i) {
            d dVar = AlertSheetDialogFragment3.this.A0;
            if (dVar != null) {
                dVar.clickCell(i);
                if (AlertSheetDialogFragment3.this.u0 != null) {
                    for (int i2 = 0; i2 < AlertSheetDialogFragment3.this.u0.length; i2++) {
                        if (i2 == i) {
                            AlertSheetDialogFragment3.this.u0[i2] = true;
                        } else {
                            AlertSheetDialogFragment3.this.u0[i2] = false;
                        }
                    }
                    AlertSheetDialogFragment3.this.r0.f8341b = AlertSheetDialogFragment3.this.u0;
                    AlertSheetDialogFragment3.this.r0.notifyDataSetChanged();
                }
                AlertSheetDialogFragment3.this.dismissAllowingStateLoss();
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private CharSequence f8336a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f8337b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f8338c;
        private ArrayList<CharSequence> e;
        private boolean[] g;

        /* renamed from: d  reason: collision with root package name */
        private boolean f8339d = true;
        private float f = 0.5f;

        public b a(boolean[] zArr) {
            this.g = zArr;
            return this;
        }

        public b b(boolean z) {
            this.f8338c = z;
            return this;
        }

        public b c(boolean z) {
            this.f8339d = z;
            return this;
        }

        public b a(CharSequence charSequence) {
            this.f8336a = charSequence;
            return this;
        }

        public b a(boolean z) {
            this.f8337b = z;
            return this;
        }

        public b a(float f) {
            this.f = f;
            return this;
        }

        public b a(ArrayList arrayList) {
            this.e = arrayList;
            return this;
        }

        public AlertSheetDialogFragment3 a() {
            return AlertSheetDialogFragment3.b(this);
        }
    }

    /* loaded from: classes2.dex */
    private static class c extends RecyclerView.Adapter<e> {

        /* renamed from: a  reason: collision with root package name */
        private ArrayList<CharSequence> f8340a;

        /* renamed from: b  reason: collision with root package name */
        private boolean[] f8341b;

        /* renamed from: c  reason: collision with root package name */
        b f8342c;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public class a implements View.OnClickListener {
            final /* synthetic */ int o0;

            a(int i) {
                this.o0 = i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                b bVar = c.this.f8342c;
                if (bVar != null) {
                    bVar.clickCell(this.o0);
                }
            }
        }

        /* loaded from: classes2.dex */
        public interface b {
            void clickCell(int i);
        }

        public c(ArrayList<CharSequence> arrayList, boolean[] zArr) {
            this.f8340a = arrayList;
            this.f8341b = zArr;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f8340a.size();
        }

        /* renamed from: a */
        public void onBindViewHolder(@NonNull e eVar, int i) {
            if (i == 0) {
                eVar.f8343a.setBackground(androidx.core.content.c.c(eVar.itemView.getContext(), R.drawable.bg_round_white_top));
            } else if (i == this.f8340a.size() - 1) {
                eVar.f8343a.setBackground(androidx.core.content.c.c(eVar.itemView.getContext(), R.drawable.bg_round_white_none));
            } else {
                eVar.f8343a.setBackground(androidx.core.content.c.c(eVar.itemView.getContext(), R.drawable.bg_round_white_none));
            }
            eVar.f8343a.setText(this.f8340a.get(i));
            boolean[] zArr = this.f8341b;
            if (zArr != null) {
                eVar.f8343a.setSelected(zArr[i]);
            }
            eVar.f8343a.setOnClickListener(new a(i));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            return new e(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.dialog_fragment_common_alert_sheet_item3, (ViewGroup) null));
        }

        public void a(b bVar) {
            this.f8342c = bVar;
        }
    }

    /* loaded from: classes2.dex */
    public interface d {
        void clickCell(int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class e extends RecyclerView.a0 {

        /* renamed from: a  reason: collision with root package name */
        TextView f8343a;

        e(@NonNull View view) {
            super(view);
            this.f8343a = (TextView) view.findViewById(R.id.tv_item);
        }
    }

    public void c(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), AlertSheetDialogFragment3.class.getSimpleName());
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected int getViewRes() {
        return R.layout.dialog_fragment_common_alert_sheet3;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public float j() {
        return this.y0;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public int k() {
        return 80;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public boolean l() {
        return this.w0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public boolean n() {
        return this.x0;
    }

    @Override // com.niming.framework.base.BaseDialogFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == R.id.tv_cancel) {
            dismissAllowingStateLoss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static AlertSheetDialogFragment3 b(b bVar) {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("cancelled", bVar.f8336a);
        bundle.putBoolean("isCancelableOutside", bVar.f8338c);
        bundle.putBoolean("isCancelable", bVar.f8337b);
        bundle.putCharSequenceArrayList("items", bVar.e);
        bundle.putBooleanArray("itemSelected", bVar.g);
        bundle.putBoolean("isShowBottomCancel", bVar.f8339d);
        AlertSheetDialogFragment3 alertSheetDialogFragment3 = new AlertSheetDialogFragment3();
        alertSheetDialogFragment3.setArguments(bundle);
        return alertSheetDialogFragment3;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public void a(Bundle bundle) {
        super.a(bundle);
        if (bundle != null) {
            this.v0 = bundle.getCharSequence("cancelled");
            this.u0 = bundle.getBooleanArray("itemSelected");
            this.t0 = bundle.getCharSequenceArrayList("items");
            this.z0 = bundle.getBoolean("isShowBottomCancel", this.z0);
            this.x0 = bundle.getBoolean("isCancelableOutside", true);
            this.w0 = bundle.getBoolean("isCancelable", true);
            this.y0 = bundle.getFloat("dimamount", 0.5f);
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected void a(View view) {
        this.q0 = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.s0 = androidx.core.content.c.c(getContext(), R.drawable.alert_sheet_diveder_white243);
        com.niming.framework.widget.dialog.a aVar = new com.niming.framework.widget.dialog.a(getContext(), 1);
        aVar.a(this.s0);
        this.q0.addItemDecoration(aVar);
        if (k0.a((Collection) this.t0)) {
            this.q0.setVisibility(8);
            return;
        }
        this.q0.setVisibility(0);
        this.r0 = new c(this.t0, this.u0);
        this.r0.a(new a());
        this.q0.setAdapter(this.r0);
    }

    public AlertSheetDialogFragment3 a(d dVar) {
        this.A0 = dVar;
        return this;
    }
}
