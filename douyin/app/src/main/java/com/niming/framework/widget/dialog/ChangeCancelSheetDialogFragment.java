package com.niming.framework.widget.dialog;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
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
public class ChangeCancelSheetDialogFragment extends BaseDialogFragment {
    RecyclerView q0;
    private c r0;
    private Drawable s0;
    private ArrayList<CharSequence> t0;
    private boolean[] u0;
    private CharSequence v0;
    private boolean w0;
    private boolean x0;
    private float y0;
    d z0;

    /* loaded from: classes2.dex */
    class a implements c.b {
        a() {
        }

        @Override // com.niming.framework.widget.dialog.ChangeCancelSheetDialogFragment.c.b
        public void clickCell(int i) {
            d dVar = ChangeCancelSheetDialogFragment.this.z0;
            if (dVar != null) {
                dVar.clickCell(i);
                if (ChangeCancelSheetDialogFragment.this.u0 != null) {
                    for (int i2 = 0; i2 < ChangeCancelSheetDialogFragment.this.u0.length; i2++) {
                        if (i2 == i) {
                            ChangeCancelSheetDialogFragment.this.u0[i2] = true;
                        } else {
                            ChangeCancelSheetDialogFragment.this.u0[i2] = false;
                        }
                    }
                    ChangeCancelSheetDialogFragment.this.r0.f8350b = ChangeCancelSheetDialogFragment.this.u0;
                    ChangeCancelSheetDialogFragment.this.r0.notifyDataSetChanged();
                }
                ChangeCancelSheetDialogFragment.this.dismissAllowingStateLoss();
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private CharSequence f8345a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f8346b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f8347c;
        private ArrayList<CharSequence> e;
        private boolean[] g;

        /* renamed from: d  reason: collision with root package name */
        private boolean f8348d = true;
        private float f = 0.5f;

        public b a(boolean[] zArr) {
            this.g = zArr;
            return this;
        }

        public b b(boolean z) {
            this.f8347c = z;
            return this;
        }

        public b c(boolean z) {
            this.f8348d = z;
            return this;
        }

        public b a(CharSequence charSequence) {
            this.f8345a = charSequence;
            return this;
        }

        public b a(boolean z) {
            this.f8346b = z;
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

        public ChangeCancelSheetDialogFragment a() {
            return ChangeCancelSheetDialogFragment.b(this);
        }
    }

    /* loaded from: classes2.dex */
    private static class c extends RecyclerView.Adapter<e> {

        /* renamed from: a  reason: collision with root package name */
        private ArrayList<CharSequence> f8349a;

        /* renamed from: b  reason: collision with root package name */
        private boolean[] f8350b;

        /* renamed from: c  reason: collision with root package name */
        b f8351c;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public class a implements View.OnClickListener {
            final /* synthetic */ int o0;

            a(int i) {
                this.o0 = i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                b bVar = c.this.f8351c;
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
            this.f8349a = arrayList;
            this.f8350b = zArr;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f8349a.size();
        }

        /* renamed from: a */
        public void onBindViewHolder(@NonNull e eVar, int i) {
            if (i == 0) {
                LinearLayout linearLayout = eVar.f8354c;
                linearLayout.setBackground(androidx.core.content.c.c(linearLayout.getContext(), R.drawable.bg_round_dark_top));
            } else if (i == this.f8349a.size() - 1) {
                LinearLayout linearLayout2 = eVar.f8354c;
                linearLayout2.setBackground(androidx.core.content.c.c(linearLayout2.getContext(), R.drawable.bg_round_dark_none));
            } else {
                LinearLayout linearLayout3 = eVar.f8354c;
                linearLayout3.setBackground(androidx.core.content.c.c(linearLayout3.getContext(), R.drawable.bg_round_dark_none));
            }
            eVar.f8352a.setText(this.f8349a.get(i));
            boolean[] zArr = this.f8350b;
            if (zArr != null) {
                eVar.f8352a.setSelected(zArr[i]);
                eVar.f8353b.setSelected(this.f8350b[i]);
            }
            eVar.f8352a.setOnClickListener(new a(i));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            return new e(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.dialog_fragment_change_cancel_sheet_item, viewGroup, false));
        }

        public void a(b bVar) {
            this.f8351c = bVar;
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
        TextView f8352a;

        /* renamed from: b  reason: collision with root package name */
        ImageView f8353b;

        /* renamed from: c  reason: collision with root package name */
        LinearLayout f8354c;

        e(@NonNull View view) {
            super(view);
            this.f8352a = (TextView) view.findViewById(R.id.tv_item);
            this.f8353b = (ImageView) view.findViewById(R.id.ivChooseState);
            this.f8354c = (LinearLayout) view.findViewById(R.id.llItemContainer);
        }
    }

    public void c(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), ChangeCancelSheetDialogFragment.class.getSimpleName());
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected int getViewRes() {
        return R.layout.dialog_fragment_change_cancel_sheet;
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
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ChangeCancelSheetDialogFragment b(b bVar) {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("cancelled", bVar.f8345a);
        bundle.putBoolean("isCancelableOutside", bVar.f8347c);
        bundle.putBoolean("isCancelable", bVar.f8346b);
        bundle.putCharSequenceArrayList("items", bVar.e);
        bundle.putBooleanArray("itemSelected", bVar.g);
        bundle.putBoolean("isShowBottomCancel", bVar.f8348d);
        ChangeCancelSheetDialogFragment changeCancelSheetDialogFragment = new ChangeCancelSheetDialogFragment();
        changeCancelSheetDialogFragment.setArguments(bundle);
        return changeCancelSheetDialogFragment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public void a(Bundle bundle) {
        super.a(bundle);
        if (bundle != null) {
            this.v0 = bundle.getCharSequence("cancelled");
            this.u0 = bundle.getBooleanArray("itemSelected");
            this.t0 = bundle.getCharSequenceArrayList("items");
            this.x0 = bundle.getBoolean("isCancelableOutside", true);
            this.w0 = bundle.getBoolean("isCancelable", true);
            this.y0 = bundle.getFloat("dimamount", 0.5f);
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected void a(View view) {
        this.q0 = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.s0 = androidx.core.content.c.c(getContext(), R.drawable.change_cancel_sheet_diveder);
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

    public ChangeCancelSheetDialogFragment a(d dVar) {
        this.z0 = dVar;
        return this;
    }
}
