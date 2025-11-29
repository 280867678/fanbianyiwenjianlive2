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
public class AlertSheetDialogFragment2 extends BaseDialogFragment {

    /* renamed from: b */
    RecyclerView f26744b;

    /* renamed from: c */
    TextView f26745c;

    /* renamed from: d */
    AbstractC4788c f26746d;

    /* renamed from: e */
    private C4785b f26747e;

    /* renamed from: f */
    private Drawable f26748f;

    /* renamed from: g */
    private ArrayList<CharSequence> f26749g;

    /* renamed from: h */
    private boolean[] f26750h;

    /* renamed from: i */
    private CharSequence f26751i;

    /* renamed from: j */
    private boolean f26752j;

    /* renamed from: k */
    private boolean f26753k;

    /* renamed from: l */
    private float f26754l;

    /* renamed from: m */
    private boolean f26755m;

    /* renamed from: com.niming.framework.widget.dialog.AlertSheetDialogFragment2$c */
    /* loaded from: classes2.dex */
    public interface AbstractC4788c {
        /* renamed from: a */
        void m9232a(int i);
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public int mo6226c() {
        return 80;
    }

    /* renamed from: c */
    public void m9252c(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), getClass().getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static AlertSheetDialogFragment2 m9254b(C4784a aVar) {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("cancelled", aVar.f26757a);
        bundle.putBoolean("isCancelableOutside", aVar.f26759c);
        bundle.putBoolean("isCancelable", aVar.f26758b);
        bundle.putCharSequenceArrayList("items", aVar.f26761e);
        bundle.putBooleanArray("itemSelected", aVar.f26763g);
        bundle.putBoolean("isShowBottomCancel", aVar.f26760d);
        AlertSheetDialogFragment2 alertSheetDialogFragment2 = new AlertSheetDialogFragment2();
        alertSheetDialogFragment2.setArguments(bundle);
        return alertSheetDialogFragment2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6232a() {
        return this.f26752j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: g */
    public boolean mo6223g() {
        return this.f26753k;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public float mo6224d() {
        return this.f26754l;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6231a(Bundle bundle) {
        super.mo6231a(bundle);
        if (bundle != null) {
            this.f26751i = bundle.getCharSequence("cancelled");
            this.f26750h = bundle.getBooleanArray("itemSelected");
            this.f26749g = bundle.getCharSequenceArrayList("items");
            this.f26755m = bundle.getBoolean("isShowBottomCancel", this.f26755m);
            this.f26753k = bundle.getBoolean("isCancelableOutside", true);
            this.f26752j = bundle.getBoolean("isCancelable", true);
            this.f26754l = bundle.getFloat("dimamount", 0.5f);
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6230a(View view) {
        this.f26744b = (RecyclerView) view.findViewById(C4728R.C4730id.recycler_view);
        this.f26745c = (TextView) view.findViewById(C4728R.C4730id.tv_cancel);
        this.f26745c.setOnClickListener(this);
        this.f26748f = ContextCompat.m35941a(getContext(), C4728R.C4729drawable.alert_sheet_diveder);
        C4798a aVar = new C4798a(getContext(), 1);
        aVar.m9187a(this.f26748f);
        this.f26744b.m32970a(aVar);
        if (ObjectUtils.m27083a((Collection) this.f26749g)) {
            this.f26744b.setVisibility(8);
        } else {
            this.f26744b.setVisibility(0);
            this.f26747e = new C4785b(this.f26749g, this.f26750h);
            this.f26747e.m9236a(new C4785b.AbstractC4787a() { // from class: com.niming.framework.widget.dialog.AlertSheetDialogFragment2.1
                @Override // com.niming.framework.widget.dialog.AlertSheetDialogFragment2.C4785b.AbstractC4787a
                /* renamed from: a */
                public void mo9233a(int i) {
                    if (AlertSheetDialogFragment2.this.f26746d != null) {
                        AlertSheetDialogFragment2.this.f26746d.m9232a(i);
                        if (AlertSheetDialogFragment2.this.f26750h != null) {
                            for (int i2 = 0; i2 < AlertSheetDialogFragment2.this.f26750h.length; i2++) {
                                if (i2 == i) {
                                    AlertSheetDialogFragment2.this.f26750h[i2] = true;
                                } else {
                                    AlertSheetDialogFragment2.this.f26750h[i2] = false;
                                }
                            }
                            AlertSheetDialogFragment2.this.f26747e.f26766c = AlertSheetDialogFragment2.this.f26750h;
                            AlertSheetDialogFragment2.this.f26747e.notifyDataSetChanged();
                        }
                        AlertSheetDialogFragment2.this.dismissAllowingStateLoss();
                    }
                }
            });
            this.f26744b.setAdapter(this.f26747e);
        }
        if (ObjectUtils.m27073b(this.f26751i)) {
            this.f26745c.setText(this.f26751i);
        }
        if (this.f26755m) {
            this.f26745c.setVisibility(0);
        } else {
            this.f26745c.setVisibility(8);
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
    /* renamed from: com.niming.framework.widget.dialog.AlertSheetDialogFragment2$d */
    /* loaded from: classes2.dex */
    public static class C4789d extends RecyclerView.AbstractC0832u {

        /* renamed from: F */
        TextView f26769F;

        C4789d(@NonNull View view) {
            super(view);
            this.f26769F = (TextView) view.findViewById(C4728R.C4730id.tv_item);
        }
    }

    /* renamed from: com.niming.framework.widget.dialog.AlertSheetDialogFragment2$b */
    /* loaded from: classes2.dex */
    private static class C4785b extends RecyclerView.AbstractC0805a<C4789d> {

        /* renamed from: a */
        AbstractC4787a f26764a;

        /* renamed from: b */
        private ArrayList<CharSequence> f26765b;

        /* renamed from: c */
        private boolean[] f26766c;

        /* renamed from: com.niming.framework.widget.dialog.AlertSheetDialogFragment2$b$a */
        /* loaded from: classes2.dex */
        public interface AbstractC4787a {
            /* renamed from: a */
            void mo9233a(int i);
        }

        public C4785b(ArrayList<CharSequence> arrayList, boolean[] zArr) {
            this.f26765b = arrayList;
            this.f26766c = zArr;
        }

        @NonNull
        /* renamed from: a */
        public C4789d onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            return new C4789d(LayoutInflater.from(viewGroup.getContext()).inflate(C4728R.C4731layout.dialog_fragment_common_alert_sheet_item2, (ViewGroup) null));
        }

        /* renamed from: a */
        public void onBindViewHolder(@NonNull C4789d dVar, final int i) {
            if (i == 0) {
                dVar.f26769F.setBackground(ContextCompat.m35941a(dVar.f6243a.getContext(), C4728R.C4729drawable.bg_round_gray_top));
            } else if (i == this.f26765b.size() - 1) {
                dVar.f26769F.setBackground(ContextCompat.m35941a(dVar.f6243a.getContext(), C4728R.C4729drawable.bg_round_gray_bottom));
            } else {
                dVar.f26769F.setBackground(ContextCompat.m35941a(dVar.f6243a.getContext(), C4728R.C4729drawable.bg_round_gray_none));
            }
            dVar.f26769F.setText(this.f26765b.get(i));
            if (this.f26766c != null) {
                dVar.f26769F.setSelected(this.f26766c[i]);
            }
            dVar.f26769F.setOnClickListener(new View.OnClickListener() { // from class: com.niming.framework.widget.dialog.AlertSheetDialogFragment2.b.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (C4785b.this.f26764a != null) {
                        C4785b.this.f26764a.mo9233a(i);
                    }
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0805a
        public int getItemCount() {
            return this.f26765b.size();
        }

        /* renamed from: a */
        public void m9236a(AbstractC4787a aVar) {
            this.f26764a = aVar;
        }
    }

    /* renamed from: a */
    public AlertSheetDialogFragment2 m9256a(AbstractC4788c cVar) {
        this.f26746d = cVar;
        return this;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: h */
    protected int mo6222h() {
        return C4728R.C4731layout.dialog_fragment_common_alert_sheet2;
    }

    /* renamed from: com.niming.framework.widget.dialog.AlertSheetDialogFragment2$a */
    /* loaded from: classes2.dex */
    public static class C4784a {

        /* renamed from: a */
        private CharSequence f26757a;

        /* renamed from: b */
        private boolean f26758b;

        /* renamed from: c */
        private boolean f26759c;

        /* renamed from: e */
        private ArrayList<CharSequence> f26761e;

        /* renamed from: g */
        private boolean[] f26763g;

        /* renamed from: d */
        private boolean f26760d = true;

        /* renamed from: f */
        private float f26762f = 0.5f;

        /* renamed from: a */
        public C4784a m9246a(boolean z) {
            this.f26760d = z;
            return this;
        }

        /* renamed from: a */
        public C4784a m9245a(boolean[] zArr) {
            this.f26763g = zArr;
            return this;
        }

        /* renamed from: a */
        public C4784a m9248a(CharSequence charSequence) {
            this.f26757a = charSequence;
            return this;
        }

        /* renamed from: b */
        public C4784a m9243b(boolean z) {
            this.f26758b = z;
            return this;
        }

        /* renamed from: c */
        public C4784a m9241c(boolean z) {
            this.f26759c = z;
            return this;
        }

        /* renamed from: a */
        public C4784a m9250a(float f) {
            this.f26762f = f;
            return this;
        }

        /* renamed from: a */
        public C4784a m9247a(ArrayList arrayList) {
            this.f26761e = arrayList;
            return this;
        }

        /* renamed from: a */
        public AlertSheetDialogFragment2 m9251a() {
            return AlertSheetDialogFragment2.m9254b(this);
        }
    }
}
