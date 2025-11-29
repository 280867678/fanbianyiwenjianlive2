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
import com.niming.framework.C4728R;
import com.niming.framework.base.BaseDialogFragment;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes2.dex */
public class AlertSheetDialogFragment extends BaseDialogFragment {

    /* renamed from: b */
    RecyclerView f26718b;

    /* renamed from: c */
    TextView f26719c;

    /* renamed from: d */
    AbstractC4781c f26720d;

    /* renamed from: e */
    private C4778b f26721e;

    /* renamed from: f */
    private Drawable f26722f;

    /* renamed from: g */
    private ArrayList<CharSequence> f26723g;

    /* renamed from: h */
    private boolean[] f26724h;

    /* renamed from: i */
    private CharSequence f26725i;

    /* renamed from: j */
    private boolean f26726j;

    /* renamed from: k */
    private boolean f26727k;

    /* renamed from: l */
    private float f26728l;

    /* renamed from: m */
    private boolean f26729m;

    /* renamed from: com.niming.framework.widget.dialog.AlertSheetDialogFragment$c */
    /* loaded from: classes2.dex */
    public interface AbstractC4781c {
        /* renamed from: a */
        void mo6808a(int i);
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public int mo6226c() {
        return 80;
    }

    /* renamed from: c */
    public void m9277c(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), getClass().getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static AlertSheetDialogFragment m9279b(C4777a aVar) {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("cancelled", aVar.f26731a);
        bundle.putBoolean("isCancelableOutside", aVar.f26733c);
        bundle.putBoolean("isCancelable", aVar.f26732b);
        bundle.putCharSequenceArrayList("items", aVar.f26735e);
        bundle.putBooleanArray("itemSelected", aVar.f26737g);
        bundle.putBoolean("isShowBottomCancel", aVar.f26734d);
        AlertSheetDialogFragment alertSheetDialogFragment = new AlertSheetDialogFragment();
        alertSheetDialogFragment.setArguments(bundle);
        return alertSheetDialogFragment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6232a() {
        return this.f26726j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: g */
    public boolean mo6223g() {
        return this.f26727k;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public float mo6224d() {
        return this.f26728l;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6231a(Bundle bundle) {
        super.mo6231a(bundle);
        if (bundle != null) {
            this.f26725i = bundle.getCharSequence("cancelled");
            this.f26724h = bundle.getBooleanArray("itemSelected");
            this.f26723g = bundle.getCharSequenceArrayList("items");
            this.f26729m = bundle.getBoolean("isShowBottomCancel", this.f26729m);
            this.f26727k = bundle.getBoolean("isCancelableOutside", true);
            this.f26726j = bundle.getBoolean("isCancelable", true);
            this.f26728l = bundle.getFloat("dimamount", 0.5f);
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6230a(View view) {
        this.f26718b = (RecyclerView) view.findViewById(C4728R.C4730id.recycler_view);
        this.f26719c = (TextView) view.findViewById(C4728R.C4730id.tv_cancel);
        this.f26719c.setOnClickListener(this);
        this.f26722f = ContextCompat.m35941a(getContext(), C4728R.C4729drawable.alert_sheet_diveder);
        C4798a aVar = new C4798a(getContext(), 1);
        aVar.m9187a(this.f26722f);
        this.f26718b.m32970a(aVar);
        if (ObjectUtils.m27083a((Collection) this.f26723g)) {
            this.f26718b.setVisibility(8);
        } else {
            this.f26718b.setVisibility(0);
            this.f26721e = new C4778b(this.f26723g, this.f26724h);
            this.f26721e.m9261a(new C4778b.AbstractC4780a() { // from class: com.niming.framework.widget.dialog.AlertSheetDialogFragment.1
                @Override // com.niming.framework.widget.dialog.AlertSheetDialogFragment.C4778b.AbstractC4780a
                /* renamed from: a */
                public void mo9258a(int i) {
                    if (AlertSheetDialogFragment.this.f26720d != null) {
                        AlertSheetDialogFragment.this.f26720d.mo6808a(i);
                        if (AlertSheetDialogFragment.this.f26724h != null) {
                            for (int i2 = 0; i2 < AlertSheetDialogFragment.this.f26724h.length; i2++) {
                                if (i2 == i) {
                                    AlertSheetDialogFragment.this.f26724h[i2] = true;
                                } else {
                                    AlertSheetDialogFragment.this.f26724h[i2] = false;
                                }
                            }
                            AlertSheetDialogFragment.this.f26721e.f26740c = AlertSheetDialogFragment.this.f26724h;
                            AlertSheetDialogFragment.this.f26721e.notifyDataSetChanged();
                        }
                        AlertSheetDialogFragment.this.dismissAllowingStateLoss();
                    }
                }
            });
            this.f26718b.setAdapter(this.f26721e);
        }
        if (ObjectUtils.m27073b(this.f26725i)) {
            this.f26719c.setText(this.f26725i);
        }
        if (this.f26729m) {
            this.f26719c.setVisibility(0);
        } else {
            this.f26719c.setVisibility(8);
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == C4728R.C4730id.tv_cancel) {
            dismissAllowingStateLoss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.niming.framework.widget.dialog.AlertSheetDialogFragment$d */
    /* loaded from: classes2.dex */
    public static class C4782d extends RecyclerView.AbstractC0832u {

        /* renamed from: F */
        TextView f26743F;

        C4782d(@NonNull View view) {
            super(view);
            this.f26743F = (TextView) view.findViewById(C4728R.C4730id.tv_item);
        }
    }

    /* renamed from: com.niming.framework.widget.dialog.AlertSheetDialogFragment$b */
    /* loaded from: classes2.dex */
    private static class C4778b extends RecyclerView.AbstractC0805a<C4782d> {

        /* renamed from: a */
        AbstractC4780a f26738a;

        /* renamed from: b */
        private ArrayList<CharSequence> f26739b;

        /* renamed from: c */
        private boolean[] f26740c;

        /* renamed from: com.niming.framework.widget.dialog.AlertSheetDialogFragment$b$a */
        /* loaded from: classes2.dex */
        public interface AbstractC4780a {
            /* renamed from: a */
            void mo9258a(int i);
        }

        public C4778b(ArrayList<CharSequence> arrayList, boolean[] zArr) {
            this.f26739b = arrayList;
            this.f26740c = zArr;
        }

        @NonNull
        /* renamed from: a */
        public C4782d onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            return new C4782d(LayoutInflater.from(viewGroup.getContext()).inflate(C4728R.C4731layout.dialog_fragment_common_alert_sheet_item, (ViewGroup) null));
        }

        /* renamed from: a */
        public void onBindViewHolder(@NonNull C4782d dVar, final int i) {
            if (i == 0) {
                dVar.f26743F.setBackground(ContextCompat.m35941a(dVar.f6243a.getContext(), C4728R.C4729drawable.bg_round_white_top));
            } else if (i == this.f26739b.size() - 1) {
                dVar.f26743F.setBackground(ContextCompat.m35941a(dVar.f6243a.getContext(), C4728R.C4729drawable.bg_round_white_bottom));
            } else {
                dVar.f26743F.setBackground(ContextCompat.m35941a(dVar.f6243a.getContext(), C4728R.C4729drawable.bg_round_white_none));
            }
            dVar.f26743F.setText(this.f26739b.get(i));
            if (this.f26740c != null) {
                dVar.f26743F.setSelected(this.f26740c[i]);
            }
            dVar.f26743F.setOnClickListener(new View.OnClickListener() { // from class: com.niming.framework.widget.dialog.AlertSheetDialogFragment.b.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (C4778b.this.f26738a != null) {
                        C4778b.this.f26738a.mo9258a(i);
                    }
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0805a
        public int getItemCount() {
            return this.f26739b.size();
        }

        /* renamed from: a */
        public void m9261a(AbstractC4780a aVar) {
            this.f26738a = aVar;
        }
    }

    /* renamed from: a */
    public AlertSheetDialogFragment m9281a(AbstractC4781c cVar) {
        this.f26720d = cVar;
        return this;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: h */
    protected int mo6222h() {
        return C4728R.C4731layout.dialog_fragment_common_alert_sheet;
    }

    /* renamed from: com.niming.framework.widget.dialog.AlertSheetDialogFragment$a */
    /* loaded from: classes2.dex */
    public static class C4777a {

        /* renamed from: a */
        private CharSequence f26731a;

        /* renamed from: b */
        private boolean f26732b;

        /* renamed from: c */
        private boolean f26733c;

        /* renamed from: e */
        private ArrayList<CharSequence> f26735e;

        /* renamed from: g */
        private boolean[] f26737g;

        /* renamed from: d */
        private boolean f26734d = true;

        /* renamed from: f */
        private float f26736f = 0.5f;

        /* renamed from: a */
        public C4777a m9271a(boolean z) {
            this.f26734d = z;
            return this;
        }

        /* renamed from: a */
        public C4777a m9270a(boolean[] zArr) {
            this.f26737g = zArr;
            return this;
        }

        /* renamed from: a */
        public C4777a m9273a(CharSequence charSequence) {
            this.f26731a = charSequence;
            return this;
        }

        /* renamed from: b */
        public C4777a m9268b(boolean z) {
            this.f26732b = z;
            return this;
        }

        /* renamed from: c */
        public C4777a m9266c(boolean z) {
            this.f26733c = z;
            return this;
        }

        /* renamed from: a */
        public C4777a m9275a(float f) {
            this.f26736f = f;
            return this;
        }

        /* renamed from: a */
        public C4777a m9272a(ArrayList arrayList) {
            this.f26735e = arrayList;
            return this;
        }

        /* renamed from: a */
        public AlertSheetDialogFragment m9276a() {
            return AlertSheetDialogFragment.m9279b(this);
        }
    }
}
