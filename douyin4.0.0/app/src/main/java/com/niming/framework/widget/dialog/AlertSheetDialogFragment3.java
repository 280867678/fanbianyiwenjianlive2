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
public class AlertSheetDialogFragment3 extends BaseDialogFragment {

    /* renamed from: a */
    RecyclerView f28980a;

    /* renamed from: b */
    AbstractC5193c f28981b;

    /* renamed from: d */
    private C5190b f28982d;

    /* renamed from: e */
    private Drawable f28983e;

    /* renamed from: f */
    private ArrayList<CharSequence> f28984f;

    /* renamed from: g */
    private boolean[] f28985g;

    /* renamed from: h */
    private CharSequence f28986h;

    /* renamed from: i */
    private boolean f28987i;

    /* renamed from: j */
    private boolean f28988j;

    /* renamed from: k */
    private float f28989k;

    /* renamed from: l */
    private boolean f28990l;

    /* renamed from: com.niming.framework.widget.dialog.AlertSheetDialogFragment3$c */
    /* loaded from: classes2.dex */
    public interface AbstractC5193c {
        /* renamed from: a */
        void mo7594a(int i);
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public int mo6177d() {
        return 80;
    }

    /* renamed from: a */
    public void m11611a(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), getClass().getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static AlertSheetDialogFragment3 m11607b(C5189a aVar) {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("cancelled", aVar.f28992a);
        bundle.putBoolean("isCancelableOutside", aVar.f28994c);
        bundle.putBoolean("isCancelable", aVar.f28993b);
        bundle.putCharSequenceArrayList("items", aVar.f28996e);
        bundle.putBooleanArray("itemSelected", aVar.f28998g);
        bundle.putBoolean("isShowBottomCancel", aVar.f28995d);
        AlertSheetDialogFragment3 alertSheetDialogFragment3 = new AlertSheetDialogFragment3();
        alertSheetDialogFragment3.setArguments(bundle);
        return alertSheetDialogFragment3;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6186a() {
        return this.f28987i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: b */
    public boolean mo6180b() {
        return this.f28988j;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public float mo6178c() {
        return this.f28989k;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6184a(Bundle bundle) {
        super.mo6184a(bundle);
        if (bundle != null) {
            this.f28986h = bundle.getCharSequence("cancelled");
            this.f28985g = bundle.getBooleanArray("itemSelected");
            this.f28984f = bundle.getCharSequenceArrayList("items");
            this.f28990l = bundle.getBoolean("isShowBottomCancel", this.f28990l);
            this.f28988j = bundle.getBoolean("isCancelableOutside", true);
            this.f28987i = bundle.getBoolean("isCancelable", true);
            this.f28989k = bundle.getFloat("dimamount", 0.5f);
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6183a(View view) {
        this.f28980a = (RecyclerView) view.findViewById(C5124R.C5126id.recycler_view);
        this.f28983e = ContextCompat.m39737a(getContext(), C5124R.C5125drawable.alert_sheet_diveder_white243);
        C5203a aVar = new C5203a(getContext(), 1);
        aVar.m11542a(this.f28983e);
        this.f28980a.addItemDecoration(aVar);
        if (ObjectUtils.m30709a((Collection) this.f28984f)) {
            this.f28980a.setVisibility(8);
            return;
        }
        this.f28980a.setVisibility(0);
        this.f28982d = new C5190b(this.f28984f, this.f28985g);
        this.f28982d.m11590a(new C5190b.AbstractC5192a() { // from class: com.niming.framework.widget.dialog.AlertSheetDialogFragment3.1
            @Override // com.niming.framework.widget.dialog.AlertSheetDialogFragment3.C5190b.AbstractC5192a
            /* renamed from: a */
            public void mo11587a(int i) {
                if (AlertSheetDialogFragment3.this.f28981b != null) {
                    AlertSheetDialogFragment3.this.f28981b.mo7594a(i);
                    if (AlertSheetDialogFragment3.this.f28985g != null) {
                        for (int i2 = 0; i2 < AlertSheetDialogFragment3.this.f28985g.length; i2++) {
                            if (i2 == i) {
                                AlertSheetDialogFragment3.this.f28985g[i2] = true;
                            } else {
                                AlertSheetDialogFragment3.this.f28985g[i2] = false;
                            }
                        }
                        AlertSheetDialogFragment3.this.f28982d.f29001c = AlertSheetDialogFragment3.this.f28985g;
                        AlertSheetDialogFragment3.this.f28982d.notifyDataSetChanged();
                    }
                    AlertSheetDialogFragment3.this.dismissAllowingStateLoss();
                }
            }
        });
        this.f28980a.setAdapter(this.f28982d);
    }

    @Override // com.niming.framework.base.BaseDialogFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == C5124R.C5126id.tv_cancel) {
            dismissAllowingStateLoss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.niming.framework.widget.dialog.AlertSheetDialogFragment3$d */
    /* loaded from: classes2.dex */
    public static class C5194d extends RecyclerView.AbstractC0959t {

        /* renamed from: a */
        TextView f29004a;

        C5194d(@NonNull View view) {
            super(view);
            this.f29004a = (TextView) view.findViewById(C5124R.C5126id.tv_item);
        }
    }

    /* renamed from: com.niming.framework.widget.dialog.AlertSheetDialogFragment3$b */
    /* loaded from: classes2.dex */
    private static class C5190b extends RecyclerView.Adapter<C5194d> {

        /* renamed from: a */
        AbstractC5192a f28999a;

        /* renamed from: b */
        private ArrayList<CharSequence> f29000b;

        /* renamed from: c */
        private boolean[] f29001c;

        /* renamed from: com.niming.framework.widget.dialog.AlertSheetDialogFragment3$b$a */
        /* loaded from: classes2.dex */
        public interface AbstractC5192a {
            /* renamed from: a */
            void mo11587a(int i);
        }

        public C5190b(ArrayList<CharSequence> arrayList, boolean[] zArr) {
            this.f29000b = arrayList;
            this.f29001c = zArr;
        }

        @NonNull
        /* renamed from: a */
        public C5194d onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            return new C5194d(LayoutInflater.from(viewGroup.getContext()).inflate(C5124R.C5127layout.dialog_fragment_common_alert_sheet_item3, (ViewGroup) null));
        }

        /* renamed from: a */
        public void onBindViewHolder(@NonNull C5194d dVar, final int i) {
            if (i == 0) {
                dVar.f29004a.setBackground(ContextCompat.m39737a(dVar.itemView.getContext(), C5124R.C5125drawable.bg_round_white_top));
            } else if (i == this.f29000b.size() - 1) {
                dVar.f29004a.setBackground(ContextCompat.m39737a(dVar.itemView.getContext(), C5124R.C5125drawable.bg_round_white_none));
            } else {
                dVar.f29004a.setBackground(ContextCompat.m39737a(dVar.itemView.getContext(), C5124R.C5125drawable.bg_round_white_none));
            }
            dVar.f29004a.setText(this.f29000b.get(i));
            if (this.f29001c != null) {
                dVar.f29004a.setSelected(this.f29001c[i]);
            }
            dVar.f29004a.setOnClickListener(new View.OnClickListener() { // from class: com.niming.framework.widget.dialog.AlertSheetDialogFragment3.b.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (C5190b.this.f28999a != null) {
                        C5190b.this.f28999a.mo11587a(i);
                    }
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f29000b.size();
        }

        /* renamed from: a */
        public void m11590a(AbstractC5192a aVar) {
            this.f28999a = aVar;
        }
    }

    /* renamed from: a */
    public AlertSheetDialogFragment3 m11609a(AbstractC5193c cVar) {
        this.f28981b = cVar;
        return this;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: f */
    protected int mo6175f() {
        return C5124R.C5127layout.dialog_fragment_common_alert_sheet3;
    }

    /* renamed from: com.niming.framework.widget.dialog.AlertSheetDialogFragment3$a */
    /* loaded from: classes2.dex */
    public static class C5189a {

        /* renamed from: a */
        private CharSequence f28992a;

        /* renamed from: b */
        private boolean f28993b;

        /* renamed from: c */
        private boolean f28994c;

        /* renamed from: e */
        private ArrayList<CharSequence> f28996e;

        /* renamed from: g */
        private boolean[] f28998g;

        /* renamed from: d */
        private boolean f28995d = true;

        /* renamed from: f */
        private float f28997f = 0.5f;

        /* renamed from: a */
        public C5189a m11600a(boolean z) {
            this.f28995d = z;
            return this;
        }

        /* renamed from: a */
        public C5189a m11599a(boolean[] zArr) {
            this.f28998g = zArr;
            return this;
        }

        /* renamed from: a */
        public C5189a m11602a(CharSequence charSequence) {
            this.f28992a = charSequence;
            return this;
        }

        /* renamed from: b */
        public C5189a m11597b(boolean z) {
            this.f28993b = z;
            return this;
        }

        /* renamed from: c */
        public C5189a m11595c(boolean z) {
            this.f28994c = z;
            return this;
        }

        /* renamed from: a */
        public C5189a m11604a(float f) {
            this.f28997f = f;
            return this;
        }

        /* renamed from: a */
        public C5189a m11601a(ArrayList arrayList) {
            this.f28996e = arrayList;
            return this;
        }

        /* renamed from: a */
        public AlertSheetDialogFragment3 m11605a() {
            return AlertSheetDialogFragment3.m11607b(this);
        }
    }
}
