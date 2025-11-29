package com.niming.framework.widget.dialog;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ObjectUtils;
import com.niming.framework.C5124R;
import com.niming.framework.base.BaseDialogFragment;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes2.dex */
public class AlertSheetDialogFragment extends BaseDialogFragment {

    /* renamed from: a */
    RecyclerView f28928a;

    /* renamed from: b */
    TextView f28929b;

    /* renamed from: d */
    AbstractC5179c f28930d;

    /* renamed from: e */
    private C5176b f28931e;

    /* renamed from: f */
    private Drawable f28932f;

    /* renamed from: g */
    private ArrayList<CharSequence> f28933g;

    /* renamed from: h */
    private boolean[] f28934h;

    /* renamed from: i */
    private CharSequence f28935i;

    /* renamed from: j */
    private boolean f28936j;

    /* renamed from: k */
    private boolean f28937k;

    /* renamed from: l */
    private float f28938l;

    /* renamed from: m */
    private boolean f28939m;

    /* renamed from: com.niming.framework.widget.dialog.AlertSheetDialogFragment$c */
    /* loaded from: classes2.dex */
    public interface AbstractC5179c {
        /* renamed from: a */
        void mo7076a(int i);
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public int mo6177d() {
        return 80;
    }

    /* renamed from: a */
    public void m11662a(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), getClass().getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static AlertSheetDialogFragment m11658b(C5175a aVar) {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("cancelled", aVar.f28941a);
        bundle.putBoolean("isCancelableOutside", aVar.f28943c);
        bundle.putBoolean("isCancelable", aVar.f28942b);
        bundle.putCharSequenceArrayList("items", aVar.f28945e);
        bundle.putBooleanArray("itemSelected", aVar.f28947g);
        bundle.putBoolean("isShowBottomCancel", aVar.f28944d);
        AlertSheetDialogFragment alertSheetDialogFragment = new AlertSheetDialogFragment();
        alertSheetDialogFragment.setArguments(bundle);
        return alertSheetDialogFragment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6186a() {
        return this.f28936j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: b */
    public boolean mo6180b() {
        return this.f28937k;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public float mo6178c() {
        return this.f28938l;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6184a(Bundle bundle) {
        super.mo6184a(bundle);
        if (bundle != null) {
            this.f28935i = bundle.getCharSequence("cancelled");
            this.f28934h = bundle.getBooleanArray("itemSelected");
            this.f28933g = bundle.getCharSequenceArrayList("items");
            this.f28939m = bundle.getBoolean("isShowBottomCancel", this.f28939m);
            this.f28937k = bundle.getBoolean("isCancelableOutside", true);
            this.f28936j = bundle.getBoolean("isCancelable", true);
            this.f28938l = bundle.getFloat("dimamount", 0.5f);
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6183a(View view) {
        this.f28928a = (RecyclerView) view.findViewById(C5124R.C5126id.recycler_view);
        this.f28929b = (TextView) view.findViewById(C5124R.C5126id.tv_cancel);
        this.f28929b.setOnClickListener(this);
        this.f28932f = ContextCompat.m39737a(getContext(), C5124R.C5125drawable.alert_sheet_diveder);
        C5203a aVar = new C5203a(getContext(), 1);
        aVar.m11542a(this.f28932f);
        this.f28928a.addItemDecoration(aVar);
        if (ObjectUtils.m30709a((Collection) this.f28933g)) {
            this.f28928a.setVisibility(8);
        } else {
            this.f28928a.setVisibility(0);
            this.f28931e = new C5176b(this.f28933g, this.f28934h);
            this.f28931e.m11641a(new C5176b.AbstractC5178a() { // from class: com.niming.framework.widget.dialog.AlertSheetDialogFragment.1
                @Override // com.niming.framework.widget.dialog.AlertSheetDialogFragment.C5176b.AbstractC5178a
                /* renamed from: a */
                public void mo11638a(int i) {
                    if (AlertSheetDialogFragment.this.f28930d != null) {
                        AlertSheetDialogFragment.this.f28930d.mo7076a(i);
                        if (AlertSheetDialogFragment.this.f28934h != null) {
                            for (int i2 = 0; i2 < AlertSheetDialogFragment.this.f28934h.length; i2++) {
                                if (i2 == i) {
                                    AlertSheetDialogFragment.this.f28934h[i2] = true;
                                } else {
                                    AlertSheetDialogFragment.this.f28934h[i2] = false;
                                }
                            }
                            AlertSheetDialogFragment.this.f28931e.f28950c = AlertSheetDialogFragment.this.f28934h;
                            AlertSheetDialogFragment.this.f28931e.notifyDataSetChanged();
                        }
                        AlertSheetDialogFragment.this.dismissAllowingStateLoss();
                    }
                }
            });
            this.f28928a.setAdapter(this.f28931e);
        }
        if (ObjectUtils.m30699b(this.f28935i)) {
            this.f28929b.setText(this.f28935i);
        }
        if (this.f28939m) {
            this.f28929b.setVisibility(0);
        } else {
            this.f28929b.setVisibility(8);
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == C5124R.C5126id.tv_cancel) {
            dismissAllowingStateLoss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.niming.framework.widget.dialog.AlertSheetDialogFragment$d */
    /* loaded from: classes2.dex */
    public static class C5180d extends RecyclerView.AbstractC0959t {

        /* renamed from: a */
        TextView f28953a;

        C5180d(@NonNull View view) {
            super(view);
            this.f28953a = (TextView) view.findViewById(C5124R.C5126id.tv_item);
        }
    }

    /* renamed from: com.niming.framework.widget.dialog.AlertSheetDialogFragment$b */
    /* loaded from: classes2.dex */
    private static class C5176b extends RecyclerView.Adapter<C5180d> {

        /* renamed from: a */
        AbstractC5178a f28948a;

        /* renamed from: b */
        private ArrayList<CharSequence> f28949b;

        /* renamed from: c */
        private boolean[] f28950c;

        /* renamed from: com.niming.framework.widget.dialog.AlertSheetDialogFragment$b$a */
        /* loaded from: classes2.dex */
        public interface AbstractC5178a {
            /* renamed from: a */
            void mo11638a(int i);
        }

        public C5176b(ArrayList<CharSequence> arrayList, boolean[] zArr) {
            this.f28949b = arrayList;
            this.f28950c = zArr;
        }

        @NonNull
        /* renamed from: a */
        public C5180d onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            return new C5180d(LayoutInflater.from(viewGroup.getContext()).inflate(C5124R.C5127layout.dialog_fragment_common_alert_sheet_item, (ViewGroup) null));
        }

        /* renamed from: a */
        public void onBindViewHolder(@NonNull C5180d dVar, final int i) {
            if (i == 0) {
                dVar.f28953a.setBackground(ContextCompat.m39737a(dVar.itemView.getContext(), C5124R.C5125drawable.bg_round_dark_top));
            } else if (i == this.f28949b.size() - 1) {
                dVar.f28953a.setBackground(ContextCompat.m39737a(dVar.itemView.getContext(), C5124R.C5125drawable.bg_round_dark_bottom));
            } else {
                dVar.f28953a.setBackground(ContextCompat.m39737a(dVar.itemView.getContext(), C5124R.C5125drawable.bg_round_dark_none));
            }
            dVar.f28953a.setText(this.f28949b.get(i));
            if (this.f28950c != null) {
                dVar.f28953a.setSelected(this.f28950c[i]);
            }
            dVar.f28953a.setOnClickListener(new View.OnClickListener() { // from class: com.niming.framework.widget.dialog.AlertSheetDialogFragment.b.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (C5176b.this.f28948a != null) {
                        C5176b.this.f28948a.mo11638a(i);
                    }
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f28949b.size();
        }

        /* renamed from: a */
        public void m11641a(AbstractC5178a aVar) {
            this.f28948a = aVar;
        }
    }

    /* renamed from: a */
    public AlertSheetDialogFragment m11660a(AbstractC5179c cVar) {
        this.f28930d = cVar;
        return this;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: f */
    protected int mo6175f() {
        return C5124R.C5127layout.dialog_fragment_common_alert_sheet;
    }

    /* renamed from: com.niming.framework.widget.dialog.AlertSheetDialogFragment$a */
    /* loaded from: classes2.dex */
    public static class C5175a {

        /* renamed from: a */
        private CharSequence f28941a;

        /* renamed from: b */
        private boolean f28942b;

        /* renamed from: c */
        private boolean f28943c;

        /* renamed from: e */
        private ArrayList<CharSequence> f28945e;

        /* renamed from: g */
        private boolean[] f28947g;

        /* renamed from: d */
        private boolean f28944d = true;

        /* renamed from: f */
        private float f28946f = 0.5f;

        /* renamed from: a */
        public C5175a m11651a(boolean z) {
            this.f28944d = z;
            return this;
        }

        /* renamed from: a */
        public C5175a m11650a(boolean[] zArr) {
            this.f28947g = zArr;
            return this;
        }

        /* renamed from: a */
        public C5175a m11653a(CharSequence charSequence) {
            this.f28941a = charSequence;
            return this;
        }

        /* renamed from: b */
        public C5175a m11648b(boolean z) {
            this.f28942b = z;
            return this;
        }

        /* renamed from: c */
        public C5175a m11646c(boolean z) {
            this.f28943c = z;
            return this;
        }

        /* renamed from: a */
        public C5175a m11655a(float f) {
            this.f28946f = f;
            return this;
        }

        /* renamed from: a */
        public C5175a m11652a(ArrayList arrayList) {
            this.f28945e = arrayList;
            return this;
        }

        /* renamed from: a */
        public AlertSheetDialogFragment m11656a() {
            return AlertSheetDialogFragment.m11658b(this);
        }
    }
}
