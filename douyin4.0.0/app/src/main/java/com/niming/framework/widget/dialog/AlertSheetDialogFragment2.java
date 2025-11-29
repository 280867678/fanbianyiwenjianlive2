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
public class AlertSheetDialogFragment2 extends BaseDialogFragment {

    /* renamed from: a */
    RecyclerView f28954a;

    /* renamed from: b */
    TextView f28955b;

    /* renamed from: d */
    AbstractC5186c f28956d;

    /* renamed from: e */
    private C5183b f28957e;

    /* renamed from: f */
    private Drawable f28958f;

    /* renamed from: g */
    private ArrayList<CharSequence> f28959g;

    /* renamed from: h */
    private boolean[] f28960h;

    /* renamed from: i */
    private CharSequence f28961i;

    /* renamed from: j */
    private boolean f28962j;

    /* renamed from: k */
    private boolean f28963k;

    /* renamed from: l */
    private float f28964l;

    /* renamed from: m */
    private boolean f28965m;

    /* renamed from: com.niming.framework.widget.dialog.AlertSheetDialogFragment2$c */
    /* loaded from: classes2.dex */
    public interface AbstractC5186c {
        /* renamed from: a */
        void m11612a(int i);
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public int mo6177d() {
        return 80;
    }

    /* renamed from: a */
    public void m11637a(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), getClass().getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static AlertSheetDialogFragment2 m11633b(C5182a aVar) {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("cancelled", aVar.f28967a);
        bundle.putBoolean("isCancelableOutside", aVar.f28969c);
        bundle.putBoolean("isCancelable", aVar.f28968b);
        bundle.putCharSequenceArrayList("items", aVar.f28971e);
        bundle.putBooleanArray("itemSelected", aVar.f28973g);
        bundle.putBoolean("isShowBottomCancel", aVar.f28970d);
        AlertSheetDialogFragment2 alertSheetDialogFragment2 = new AlertSheetDialogFragment2();
        alertSheetDialogFragment2.setArguments(bundle);
        return alertSheetDialogFragment2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6186a() {
        return this.f28962j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: b */
    public boolean mo6180b() {
        return this.f28963k;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public float mo6178c() {
        return this.f28964l;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6184a(Bundle bundle) {
        super.mo6184a(bundle);
        if (bundle != null) {
            this.f28961i = bundle.getCharSequence("cancelled");
            this.f28960h = bundle.getBooleanArray("itemSelected");
            this.f28959g = bundle.getCharSequenceArrayList("items");
            this.f28965m = bundle.getBoolean("isShowBottomCancel", this.f28965m);
            this.f28963k = bundle.getBoolean("isCancelableOutside", true);
            this.f28962j = bundle.getBoolean("isCancelable", true);
            this.f28964l = bundle.getFloat("dimamount", 0.5f);
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6183a(View view) {
        this.f28954a = (RecyclerView) view.findViewById(C5124R.C5126id.recycler_view);
        this.f28955b = (TextView) view.findViewById(C5124R.C5126id.tv_cancel);
        this.f28955b.setOnClickListener(this);
        this.f28958f = ContextCompat.m39737a(getContext(), C5124R.C5125drawable.alert_sheet_diveder);
        C5203a aVar = new C5203a(getContext(), 1);
        aVar.m11542a(this.f28958f);
        this.f28954a.addItemDecoration(aVar);
        if (ObjectUtils.m30709a((Collection) this.f28959g)) {
            this.f28954a.setVisibility(8);
        } else {
            this.f28954a.setVisibility(0);
            this.f28957e = new C5183b(this.f28959g, this.f28960h);
            this.f28957e.m11616a(new C5183b.AbstractC5185a() { // from class: com.niming.framework.widget.dialog.AlertSheetDialogFragment2.1
                @Override // com.niming.framework.widget.dialog.AlertSheetDialogFragment2.C5183b.AbstractC5185a
                /* renamed from: a */
                public void mo11613a(int i) {
                    if (AlertSheetDialogFragment2.this.f28956d != null) {
                        AlertSheetDialogFragment2.this.f28956d.m11612a(i);
                        if (AlertSheetDialogFragment2.this.f28960h != null) {
                            for (int i2 = 0; i2 < AlertSheetDialogFragment2.this.f28960h.length; i2++) {
                                if (i2 == i) {
                                    AlertSheetDialogFragment2.this.f28960h[i2] = true;
                                } else {
                                    AlertSheetDialogFragment2.this.f28960h[i2] = false;
                                }
                            }
                            AlertSheetDialogFragment2.this.f28957e.f28976c = AlertSheetDialogFragment2.this.f28960h;
                            AlertSheetDialogFragment2.this.f28957e.notifyDataSetChanged();
                        }
                        AlertSheetDialogFragment2.this.dismissAllowingStateLoss();
                    }
                }
            });
            this.f28954a.setAdapter(this.f28957e);
        }
        if (ObjectUtils.m30699b(this.f28961i)) {
            this.f28955b.setText(this.f28961i);
        }
        if (this.f28965m) {
            this.f28955b.setVisibility(0);
        } else {
            this.f28955b.setVisibility(8);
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
    /* renamed from: com.niming.framework.widget.dialog.AlertSheetDialogFragment2$d */
    /* loaded from: classes2.dex */
    public static class C5187d extends RecyclerView.AbstractC0959t {

        /* renamed from: a */
        TextView f28979a;

        C5187d(@NonNull View view) {
            super(view);
            this.f28979a = (TextView) view.findViewById(C5124R.C5126id.tv_item);
        }
    }

    /* renamed from: com.niming.framework.widget.dialog.AlertSheetDialogFragment2$b */
    /* loaded from: classes2.dex */
    private static class C5183b extends RecyclerView.Adapter<C5187d> {

        /* renamed from: a */
        AbstractC5185a f28974a;

        /* renamed from: b */
        private ArrayList<CharSequence> f28975b;

        /* renamed from: c */
        private boolean[] f28976c;

        /* renamed from: com.niming.framework.widget.dialog.AlertSheetDialogFragment2$b$a */
        /* loaded from: classes2.dex */
        public interface AbstractC5185a {
            /* renamed from: a */
            void mo11613a(int i);
        }

        public C5183b(ArrayList<CharSequence> arrayList, boolean[] zArr) {
            this.f28975b = arrayList;
            this.f28976c = zArr;
        }

        @NonNull
        /* renamed from: a */
        public C5187d onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            return new C5187d(LayoutInflater.from(viewGroup.getContext()).inflate(C5124R.C5127layout.dialog_fragment_common_alert_sheet_item2, (ViewGroup) null));
        }

        /* renamed from: a */
        public void onBindViewHolder(@NonNull C5187d dVar, final int i) {
            if (i == 0) {
                dVar.f28979a.setBackground(ContextCompat.m39737a(dVar.itemView.getContext(), C5124R.C5125drawable.bg_round_gray_top));
            } else if (i == this.f28975b.size() - 1) {
                dVar.f28979a.setBackground(ContextCompat.m39737a(dVar.itemView.getContext(), C5124R.C5125drawable.bg_round_gray_bottom));
            } else {
                dVar.f28979a.setBackground(ContextCompat.m39737a(dVar.itemView.getContext(), C5124R.C5125drawable.bg_round_gray_none));
            }
            dVar.f28979a.setText(this.f28975b.get(i));
            if (this.f28976c != null) {
                dVar.f28979a.setSelected(this.f28976c[i]);
            }
            dVar.f28979a.setOnClickListener(new View.OnClickListener() { // from class: com.niming.framework.widget.dialog.AlertSheetDialogFragment2.b.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (C5183b.this.f28974a != null) {
                        C5183b.this.f28974a.mo11613a(i);
                    }
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f28975b.size();
        }

        /* renamed from: a */
        public void m11616a(AbstractC5185a aVar) {
            this.f28974a = aVar;
        }
    }

    /* renamed from: a */
    public AlertSheetDialogFragment2 m11635a(AbstractC5186c cVar) {
        this.f28956d = cVar;
        return this;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: f */
    protected int mo6175f() {
        return C5124R.C5127layout.dialog_fragment_common_alert_sheet2;
    }

    /* renamed from: com.niming.framework.widget.dialog.AlertSheetDialogFragment2$a */
    /* loaded from: classes2.dex */
    public static class C5182a {

        /* renamed from: a */
        private CharSequence f28967a;

        /* renamed from: b */
        private boolean f28968b;

        /* renamed from: c */
        private boolean f28969c;

        /* renamed from: e */
        private ArrayList<CharSequence> f28971e;

        /* renamed from: g */
        private boolean[] f28973g;

        /* renamed from: d */
        private boolean f28970d = true;

        /* renamed from: f */
        private float f28972f = 0.5f;

        /* renamed from: a */
        public C5182a m11626a(boolean z) {
            this.f28970d = z;
            return this;
        }

        /* renamed from: a */
        public C5182a m11625a(boolean[] zArr) {
            this.f28973g = zArr;
            return this;
        }

        /* renamed from: a */
        public C5182a m11628a(CharSequence charSequence) {
            this.f28967a = charSequence;
            return this;
        }

        /* renamed from: b */
        public C5182a m11623b(boolean z) {
            this.f28968b = z;
            return this;
        }

        /* renamed from: c */
        public C5182a m11621c(boolean z) {
            this.f28969c = z;
            return this;
        }

        /* renamed from: a */
        public C5182a m11630a(float f) {
            this.f28972f = f;
            return this;
        }

        /* renamed from: a */
        public C5182a m11627a(ArrayList arrayList) {
            this.f28971e = arrayList;
            return this;
        }

        /* renamed from: a */
        public AlertSheetDialogFragment2 m11631a() {
            return AlertSheetDialogFragment2.m11633b(this);
        }
    }
}
