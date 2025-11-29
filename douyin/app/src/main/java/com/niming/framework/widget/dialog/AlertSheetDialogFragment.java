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
public class AlertSheetDialogFragment extends BaseDialogFragment {
    private boolean A0;
    d B0;
    RecyclerView q0;
    TextView r0;
    private c s0;
    private Drawable t0;
    private ArrayList<CharSequence> u0;
    private boolean[] v0;
    private CharSequence w0;
    private boolean x0;
    private boolean y0;
    private float z0;

    /* loaded from: classes2.dex */
    class a implements c.b {
        a() {
        }

        @Override // com.niming.framework.widget.dialog.AlertSheetDialogFragment.c.b
        public void clickCell(int i) {
            d dVar = AlertSheetDialogFragment.this.B0;
            if (dVar != null) {
                dVar.clickCell(i);
                if (AlertSheetDialogFragment.this.v0 != null) {
                    for (int i2 = 0; i2 < AlertSheetDialogFragment.this.v0.length; i2++) {
                        if (i2 == i) {
                            AlertSheetDialogFragment.this.v0[i2] = true;
                        } else {
                            AlertSheetDialogFragment.this.v0[i2] = false;
                        }
                    }
                    AlertSheetDialogFragment.this.s0.f8323b = AlertSheetDialogFragment.this.v0;
                    AlertSheetDialogFragment.this.s0.notifyDataSetChanged();
                }
                AlertSheetDialogFragment.this.dismissAllowingStateLoss();
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private CharSequence f8318a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f8319b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f8320c;
        private ArrayList<CharSequence> e;
        private boolean[] g;

        /* renamed from: d  reason: collision with root package name */
        private boolean f8321d = true;
        private float f = 0.5f;

        public b a(boolean[] zArr) {
            this.g = zArr;
            return this;
        }

        public b b(boolean z) {
            this.f8320c = z;
            return this;
        }

        public b c(boolean z) {
            this.f8321d = z;
            return this;
        }

        public b a(CharSequence charSequence) {
            this.f8318a = charSequence;
            return this;
        }

        public b a(boolean z) {
            this.f8319b = z;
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

        public AlertSheetDialogFragment a() {
            return AlertSheetDialogFragment.b(this);
        }
    }

    /* loaded from: classes2.dex */
    private static class c extends RecyclerView.Adapter<e> {

        /* renamed from: a  reason: collision with root package name */
        private ArrayList<CharSequence> f8322a;

        /* renamed from: b  reason: collision with root package name */
        private boolean[] f8323b;

        /* renamed from: c  reason: collision with root package name */
        b f8324c;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public class a implements View.OnClickListener {
            final /* synthetic */ int o0;

            a(int i) {
                this.o0 = i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                b bVar = c.this.f8324c;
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
            this.f8322a = arrayList;
            this.f8323b = zArr;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f8322a.size();
        }

        /* renamed from: a */
        public void onBindViewHolder(@NonNull e eVar, int i) {
            if (i == 0) {
                eVar.f8325a.setBackground(androidx.core.content.c.c(eVar.itemView.getContext(), R.drawable.bg_round_dark_top));
            } else if (i == this.f8322a.size() - 1) {
                eVar.f8325a.setBackground(androidx.core.content.c.c(eVar.itemView.getContext(), R.drawable.bg_round_dark_bottom));
            } else {
                eVar.f8325a.setBackground(androidx.core.content.c.c(eVar.itemView.getContext(), R.drawable.bg_round_dark_none));
            }
            eVar.f8325a.setText(this.f8322a.get(i));
            boolean[] zArr = this.f8323b;
            if (zArr != null) {
                eVar.f8325a.setSelected(zArr[i]);
            }
            eVar.f8325a.setOnClickListener(new a(i));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            return new e(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.dialog_fragment_common_alert_sheet_item, (ViewGroup) null));
        }

        public void a(b bVar) {
            this.f8324c = bVar;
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
        TextView f8325a;

        e(@NonNull View view) {
            super(view);
            this.f8325a = (TextView) view.findViewById(R.id.tv_item);
        }
    }

    public void c(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), AlertSheetDialogFragment.class.getSimpleName());
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected int getViewRes() {
        return R.layout.dialog_fragment_common_alert_sheet;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public float j() {
        return this.z0;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public int k() {
        return 80;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public boolean l() {
        return this.x0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public boolean n() {
        return this.y0;
    }

    @Override // com.niming.framework.base.BaseDialogFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == R.id.tv_cancel) {
            dismissAllowingStateLoss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static AlertSheetDialogFragment b(b bVar) {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("cancelled", bVar.f8318a);
        bundle.putBoolean("isCancelableOutside", bVar.f8320c);
        bundle.putBoolean("isCancelable", bVar.f8319b);
        bundle.putCharSequenceArrayList("items", bVar.e);
        bundle.putBooleanArray("itemSelected", bVar.g);
        bundle.putBoolean("isShowBottomCancel", bVar.f8321d);
        AlertSheetDialogFragment alertSheetDialogFragment = new AlertSheetDialogFragment();
        alertSheetDialogFragment.setArguments(bundle);
        return alertSheetDialogFragment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public void a(Bundle bundle) {
        super.a(bundle);
        if (bundle != null) {
            this.w0 = bundle.getCharSequence("cancelled");
            this.v0 = bundle.getBooleanArray("itemSelected");
            this.u0 = bundle.getCharSequenceArrayList("items");
            this.A0 = bundle.getBoolean("isShowBottomCancel", this.A0);
            this.y0 = bundle.getBoolean("isCancelableOutside", true);
            this.x0 = bundle.getBoolean("isCancelable", true);
            this.z0 = bundle.getFloat("dimamount", 0.5f);
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected void a(View view) {
        this.q0 = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.r0 = (TextView) view.findViewById(R.id.tv_cancel);
        this.r0.setOnClickListener(this);
        this.t0 = androidx.core.content.c.c(getContext(), R.drawable.alert_sheet_diveder);
        com.niming.framework.widget.dialog.a aVar = new com.niming.framework.widget.dialog.a(getContext(), 1);
        aVar.a(this.t0);
        this.q0.addItemDecoration(aVar);
        if (k0.a((Collection) this.u0)) {
            this.q0.setVisibility(8);
        } else {
            this.q0.setVisibility(0);
            this.s0 = new c(this.u0, this.v0);
            this.s0.a(new a());
            this.q0.setAdapter(this.s0);
        }
        if (k0.b(this.w0)) {
            this.r0.setText(this.w0);
        }
        if (this.A0) {
            this.r0.setVisibility(0);
        } else {
            this.r0.setVisibility(8);
        }
    }

    public AlertSheetDialogFragment a(d dVar) {
        this.B0 = dVar;
        return this;
    }
}
