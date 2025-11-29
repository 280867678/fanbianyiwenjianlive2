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
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ObjectUtils;
import com.niming.framework.C4728R;
import com.niming.framework.base.BaseDialogFragment;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes2.dex */
public class ChangeCancelSheetDialogFragment extends BaseDialogFragment {

    /* renamed from: b */
    RecyclerView f26770b;

    /* renamed from: c */
    AbstractC4795c f26771c;

    /* renamed from: d */
    private C4792b f26772d;

    /* renamed from: e */
    private Drawable f26773e;

    /* renamed from: f */
    private ArrayList<CharSequence> f26774f;

    /* renamed from: g */
    private boolean[] f26775g;

    /* renamed from: h */
    private CharSequence f26776h;

    /* renamed from: i */
    private boolean f26777i;

    /* renamed from: j */
    private boolean f26778j;

    /* renamed from: k */
    private float f26779k;

    /* renamed from: com.niming.framework.widget.dialog.ChangeCancelSheetDialogFragment$c */
    /* loaded from: classes2.dex */
    public interface AbstractC4795c {
        /* renamed from: a */
        void m9206a(int i);
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public int mo6226c() {
        return 80;
    }

    /* renamed from: c */
    public void m9226c(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), getClass().getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static ChangeCancelSheetDialogFragment m9228b(C4791a aVar) {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("cancelled", aVar.f26781a);
        bundle.putBoolean("isCancelableOutside", aVar.f26783c);
        bundle.putBoolean("isCancelable", aVar.f26782b);
        bundle.putCharSequenceArrayList("items", aVar.f26785e);
        bundle.putBooleanArray("itemSelected", aVar.f26787g);
        bundle.putBoolean("isShowBottomCancel", aVar.f26784d);
        ChangeCancelSheetDialogFragment changeCancelSheetDialogFragment = new ChangeCancelSheetDialogFragment();
        changeCancelSheetDialogFragment.setArguments(bundle);
        return changeCancelSheetDialogFragment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6232a() {
        return this.f26777i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: g */
    public boolean mo6223g() {
        return this.f26778j;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public float mo6224d() {
        return this.f26779k;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6231a(Bundle bundle) {
        super.mo6231a(bundle);
        if (bundle != null) {
            this.f26776h = bundle.getCharSequence("cancelled");
            this.f26775g = bundle.getBooleanArray("itemSelected");
            this.f26774f = bundle.getCharSequenceArrayList("items");
            this.f26778j = bundle.getBoolean("isCancelableOutside", true);
            this.f26777i = bundle.getBoolean("isCancelable", true);
            this.f26779k = bundle.getFloat("dimamount", 0.5f);
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6230a(View view) {
        this.f26770b = (RecyclerView) view.findViewById(C4728R.C4730id.recycler_view);
        this.f26773e = ContextCompat.m35941a(getContext(), C4728R.C4729drawable.change_cancel_sheet_diveder);
        C4798a aVar = new C4798a(getContext(), 1);
        aVar.m9187a(this.f26773e);
        this.f26770b.m32970a(aVar);
        if (ObjectUtils.m27083a((Collection) this.f26774f)) {
            this.f26770b.setVisibility(8);
            return;
        }
        this.f26770b.setVisibility(0);
        this.f26772d = new C4792b(this.f26774f, this.f26775g);
        this.f26772d.m9210a(new C4792b.AbstractC4794a() { // from class: com.niming.framework.widget.dialog.ChangeCancelSheetDialogFragment.1
            @Override // com.niming.framework.widget.dialog.ChangeCancelSheetDialogFragment.C4792b.AbstractC4794a
            /* renamed from: a */
            public void mo9207a(int i) {
                if (ChangeCancelSheetDialogFragment.this.f26771c != null) {
                    ChangeCancelSheetDialogFragment.this.f26771c.m9206a(i);
                    if (ChangeCancelSheetDialogFragment.this.f26775g != null) {
                        for (int i2 = 0; i2 < ChangeCancelSheetDialogFragment.this.f26775g.length; i2++) {
                            if (i2 == i) {
                                ChangeCancelSheetDialogFragment.this.f26775g[i2] = true;
                            } else {
                                ChangeCancelSheetDialogFragment.this.f26775g[i2] = false;
                            }
                        }
                        ChangeCancelSheetDialogFragment.this.f26772d.f26790c = ChangeCancelSheetDialogFragment.this.f26775g;
                        ChangeCancelSheetDialogFragment.this.f26772d.notifyDataSetChanged();
                    }
                    ChangeCancelSheetDialogFragment.this.dismissAllowingStateLoss();
                }
            }
        });
        this.f26770b.setAdapter(this.f26772d);
    }

    @Override // com.niming.framework.base.BaseDialogFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.niming.framework.widget.dialog.ChangeCancelSheetDialogFragment$d */
    /* loaded from: classes2.dex */
    public static class C4796d extends RecyclerView.AbstractC0832u {

        /* renamed from: F */
        TextView f26793F;

        /* renamed from: G */
        ImageView f26794G;

        /* renamed from: H */
        LinearLayout f26795H;

        C4796d(@NonNull View view) {
            super(view);
            this.f26793F = (TextView) view.findViewById(C4728R.C4730id.tv_item);
            this.f26794G = (ImageView) view.findViewById(C4728R.C4730id.ivChooseState);
            this.f26795H = (LinearLayout) view.findViewById(C4728R.C4730id.llItemContainer);
        }
    }

    /* renamed from: com.niming.framework.widget.dialog.ChangeCancelSheetDialogFragment$b */
    /* loaded from: classes2.dex */
    private static class C4792b extends RecyclerView.AbstractC0805a<C4796d> {

        /* renamed from: a */
        AbstractC4794a f26788a;

        /* renamed from: b */
        private ArrayList<CharSequence> f26789b;

        /* renamed from: c */
        private boolean[] f26790c;

        /* renamed from: com.niming.framework.widget.dialog.ChangeCancelSheetDialogFragment$b$a */
        /* loaded from: classes2.dex */
        public interface AbstractC4794a {
            /* renamed from: a */
            void mo9207a(int i);
        }

        public C4792b(ArrayList<CharSequence> arrayList, boolean[] zArr) {
            this.f26789b = arrayList;
            this.f26790c = zArr;
        }

        @NonNull
        /* renamed from: a */
        public C4796d onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            return new C4796d(LayoutInflater.from(viewGroup.getContext()).inflate(C4728R.C4731layout.dialog_fragment_change_cancel_sheet_item, viewGroup, false));
        }

        /* renamed from: a */
        public void onBindViewHolder(@NonNull C4796d dVar, final int i) {
            if (i == 0) {
                dVar.f26795H.setBackground(ContextCompat.m35941a(dVar.f26795H.getContext(), C4728R.C4729drawable.bg_round_white_top));
            } else if (i == this.f26789b.size() - 1) {
                dVar.f26795H.setBackground(ContextCompat.m35941a(dVar.f26795H.getContext(), C4728R.C4729drawable.bg_round_white_none));
            } else {
                dVar.f26795H.setBackground(ContextCompat.m35941a(dVar.f26795H.getContext(), C4728R.C4729drawable.bg_round_white_none));
            }
            dVar.f26793F.setText(this.f26789b.get(i));
            if (this.f26790c != null) {
                dVar.f26793F.setSelected(this.f26790c[i]);
                dVar.f26794G.setSelected(this.f26790c[i]);
            }
            dVar.f26793F.setOnClickListener(new View.OnClickListener() { // from class: com.niming.framework.widget.dialog.ChangeCancelSheetDialogFragment.b.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (C4792b.this.f26788a != null) {
                        C4792b.this.f26788a.mo9207a(i);
                    }
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0805a
        public int getItemCount() {
            return this.f26789b.size();
        }

        /* renamed from: a */
        public void m9210a(AbstractC4794a aVar) {
            this.f26788a = aVar;
        }
    }

    /* renamed from: a */
    public ChangeCancelSheetDialogFragment m9230a(AbstractC4795c cVar) {
        this.f26771c = cVar;
        return this;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: h */
    protected int mo6222h() {
        return C4728R.C4731layout.dialog_fragment_change_cancel_sheet;
    }

    /* renamed from: com.niming.framework.widget.dialog.ChangeCancelSheetDialogFragment$a */
    /* loaded from: classes2.dex */
    public static class C4791a {

        /* renamed from: a */
        private CharSequence f26781a;

        /* renamed from: b */
        private boolean f26782b;

        /* renamed from: c */
        private boolean f26783c;

        /* renamed from: e */
        private ArrayList<CharSequence> f26785e;

        /* renamed from: g */
        private boolean[] f26787g;

        /* renamed from: d */
        private boolean f26784d = true;

        /* renamed from: f */
        private float f26786f = 0.5f;

        /* renamed from: a */
        public C4791a m9220a(boolean z) {
            this.f26784d = z;
            return this;
        }

        /* renamed from: a */
        public C4791a m9219a(boolean[] zArr) {
            this.f26787g = zArr;
            return this;
        }

        /* renamed from: a */
        public C4791a m9222a(CharSequence charSequence) {
            this.f26781a = charSequence;
            return this;
        }

        /* renamed from: b */
        public C4791a m9217b(boolean z) {
            this.f26782b = z;
            return this;
        }

        /* renamed from: c */
        public C4791a m9215c(boolean z) {
            this.f26783c = z;
            return this;
        }

        /* renamed from: a */
        public C4791a m9224a(float f) {
            this.f26786f = f;
            return this;
        }

        /* renamed from: a */
        public C4791a m9221a(ArrayList arrayList) {
            this.f26785e = arrayList;
            return this;
        }

        /* renamed from: a */
        public ChangeCancelSheetDialogFragment m9225a() {
            return ChangeCancelSheetDialogFragment.m9228b(this);
        }
    }
}
