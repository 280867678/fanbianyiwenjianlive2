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
import com.niming.framework.C5124R;
import com.niming.framework.base.BaseDialogFragment;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes2.dex */
public class ChangeCancelSheetDialogFragment extends BaseDialogFragment {

    /* renamed from: a */
    RecyclerView f29005a;

    /* renamed from: b */
    AbstractC5200c f29006b;

    /* renamed from: d */
    private C5197b f29007d;

    /* renamed from: e */
    private Drawable f29008e;

    /* renamed from: f */
    private ArrayList<CharSequence> f29009f;

    /* renamed from: g */
    private boolean[] f29010g;

    /* renamed from: h */
    private CharSequence f29011h;

    /* renamed from: i */
    private boolean f29012i;

    /* renamed from: j */
    private boolean f29013j;

    /* renamed from: k */
    private float f29014k;

    /* renamed from: com.niming.framework.widget.dialog.ChangeCancelSheetDialogFragment$c */
    /* loaded from: classes2.dex */
    public interface AbstractC5200c {
        /* renamed from: a */
        void m11561a(int i);
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public int mo6177d() {
        return 80;
    }

    /* renamed from: a */
    public void m11586a(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), getClass().getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static ChangeCancelSheetDialogFragment m11582b(C5196a aVar) {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("cancelled", aVar.f29016a);
        bundle.putBoolean("isCancelableOutside", aVar.f29018c);
        bundle.putBoolean("isCancelable", aVar.f29017b);
        bundle.putCharSequenceArrayList("items", aVar.f29020e);
        bundle.putBooleanArray("itemSelected", aVar.f29022g);
        bundle.putBoolean("isShowBottomCancel", aVar.f29019d);
        ChangeCancelSheetDialogFragment changeCancelSheetDialogFragment = new ChangeCancelSheetDialogFragment();
        changeCancelSheetDialogFragment.setArguments(bundle);
        return changeCancelSheetDialogFragment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6186a() {
        return this.f29012i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: b */
    public boolean mo6180b() {
        return this.f29013j;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public float mo6178c() {
        return this.f29014k;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6184a(Bundle bundle) {
        super.mo6184a(bundle);
        if (bundle != null) {
            this.f29011h = bundle.getCharSequence("cancelled");
            this.f29010g = bundle.getBooleanArray("itemSelected");
            this.f29009f = bundle.getCharSequenceArrayList("items");
            this.f29013j = bundle.getBoolean("isCancelableOutside", true);
            this.f29012i = bundle.getBoolean("isCancelable", true);
            this.f29014k = bundle.getFloat("dimamount", 0.5f);
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6183a(View view) {
        this.f29005a = (RecyclerView) view.findViewById(C5124R.C5126id.recycler_view);
        this.f29008e = ContextCompat.m39737a(getContext(), C5124R.C5125drawable.change_cancel_sheet_diveder);
        C5203a aVar = new C5203a(getContext(), 1);
        aVar.m11542a(this.f29008e);
        this.f29005a.addItemDecoration(aVar);
        if (ObjectUtils.m30709a((Collection) this.f29009f)) {
            this.f29005a.setVisibility(8);
            return;
        }
        this.f29005a.setVisibility(0);
        this.f29007d = new C5197b(this.f29009f, this.f29010g);
        this.f29007d.m11565a(new C5197b.AbstractC5199a() { // from class: com.niming.framework.widget.dialog.ChangeCancelSheetDialogFragment.1
            @Override // com.niming.framework.widget.dialog.ChangeCancelSheetDialogFragment.C5197b.AbstractC5199a
            /* renamed from: a */
            public void mo11562a(int i) {
                if (ChangeCancelSheetDialogFragment.this.f29006b != null) {
                    ChangeCancelSheetDialogFragment.this.f29006b.m11561a(i);
                    if (ChangeCancelSheetDialogFragment.this.f29010g != null) {
                        for (int i2 = 0; i2 < ChangeCancelSheetDialogFragment.this.f29010g.length; i2++) {
                            if (i2 == i) {
                                ChangeCancelSheetDialogFragment.this.f29010g[i2] = true;
                            } else {
                                ChangeCancelSheetDialogFragment.this.f29010g[i2] = false;
                            }
                        }
                        ChangeCancelSheetDialogFragment.this.f29007d.f29025c = ChangeCancelSheetDialogFragment.this.f29010g;
                        ChangeCancelSheetDialogFragment.this.f29007d.notifyDataSetChanged();
                    }
                    ChangeCancelSheetDialogFragment.this.dismissAllowingStateLoss();
                }
            }
        });
        this.f29005a.setAdapter(this.f29007d);
    }

    @Override // com.niming.framework.base.BaseDialogFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.niming.framework.widget.dialog.ChangeCancelSheetDialogFragment$d */
    /* loaded from: classes2.dex */
    public static class C5201d extends RecyclerView.AbstractC0959t {

        /* renamed from: a */
        TextView f29028a;

        /* renamed from: b */
        ImageView f29029b;

        /* renamed from: c */
        LinearLayout f29030c;

        C5201d(@NonNull View view) {
            super(view);
            this.f29028a = (TextView) view.findViewById(C5124R.C5126id.tv_item);
            this.f29029b = (ImageView) view.findViewById(C5124R.C5126id.ivChooseState);
            this.f29030c = (LinearLayout) view.findViewById(C5124R.C5126id.llItemContainer);
        }
    }

    /* renamed from: com.niming.framework.widget.dialog.ChangeCancelSheetDialogFragment$b */
    /* loaded from: classes2.dex */
    private static class C5197b extends RecyclerView.Adapter<C5201d> {

        /* renamed from: a */
        AbstractC5199a f29023a;

        /* renamed from: b */
        private ArrayList<CharSequence> f29024b;

        /* renamed from: c */
        private boolean[] f29025c;

        /* renamed from: com.niming.framework.widget.dialog.ChangeCancelSheetDialogFragment$b$a */
        /* loaded from: classes2.dex */
        public interface AbstractC5199a {
            /* renamed from: a */
            void mo11562a(int i);
        }

        public C5197b(ArrayList<CharSequence> arrayList, boolean[] zArr) {
            this.f29024b = arrayList;
            this.f29025c = zArr;
        }

        @NonNull
        /* renamed from: a */
        public C5201d onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            return new C5201d(LayoutInflater.from(viewGroup.getContext()).inflate(C5124R.C5127layout.dialog_fragment_change_cancel_sheet_item, viewGroup, false));
        }

        /* renamed from: a */
        public void onBindViewHolder(@NonNull C5201d dVar, final int i) {
            if (i == 0) {
                dVar.f29030c.setBackground(ContextCompat.m39737a(dVar.f29030c.getContext(), C5124R.C5125drawable.bg_round_dark_top));
            } else if (i == this.f29024b.size() - 1) {
                dVar.f29030c.setBackground(ContextCompat.m39737a(dVar.f29030c.getContext(), C5124R.C5125drawable.bg_round_dark_none));
            } else {
                dVar.f29030c.setBackground(ContextCompat.m39737a(dVar.f29030c.getContext(), C5124R.C5125drawable.bg_round_dark_none));
            }
            dVar.f29028a.setText(this.f29024b.get(i));
            if (this.f29025c != null) {
                dVar.f29028a.setSelected(this.f29025c[i]);
                dVar.f29029b.setSelected(this.f29025c[i]);
            }
            dVar.f29028a.setOnClickListener(new View.OnClickListener() { // from class: com.niming.framework.widget.dialog.ChangeCancelSheetDialogFragment.b.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (C5197b.this.f29023a != null) {
                        C5197b.this.f29023a.mo11562a(i);
                    }
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f29024b.size();
        }

        /* renamed from: a */
        public void m11565a(AbstractC5199a aVar) {
            this.f29023a = aVar;
        }
    }

    /* renamed from: a */
    public ChangeCancelSheetDialogFragment m11584a(AbstractC5200c cVar) {
        this.f29006b = cVar;
        return this;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: f */
    protected int mo6175f() {
        return C5124R.C5127layout.dialog_fragment_change_cancel_sheet;
    }

    /* renamed from: com.niming.framework.widget.dialog.ChangeCancelSheetDialogFragment$a */
    /* loaded from: classes2.dex */
    public static class C5196a {

        /* renamed from: a */
        private CharSequence f29016a;

        /* renamed from: b */
        private boolean f29017b;

        /* renamed from: c */
        private boolean f29018c;

        /* renamed from: e */
        private ArrayList<CharSequence> f29020e;

        /* renamed from: g */
        private boolean[] f29022g;

        /* renamed from: d */
        private boolean f29019d = true;

        /* renamed from: f */
        private float f29021f = 0.5f;

        /* renamed from: a */
        public C5196a m11575a(boolean z) {
            this.f29019d = z;
            return this;
        }

        /* renamed from: a */
        public C5196a m11574a(boolean[] zArr) {
            this.f29022g = zArr;
            return this;
        }

        /* renamed from: a */
        public C5196a m11577a(CharSequence charSequence) {
            this.f29016a = charSequence;
            return this;
        }

        /* renamed from: b */
        public C5196a m11572b(boolean z) {
            this.f29017b = z;
            return this;
        }

        /* renamed from: c */
        public C5196a m11570c(boolean z) {
            this.f29018c = z;
            return this;
        }

        /* renamed from: a */
        public C5196a m11579a(float f) {
            this.f29021f = f;
            return this;
        }

        /* renamed from: a */
        public C5196a m11576a(ArrayList arrayList) {
            this.f29020e = arrayList;
            return this;
        }

        /* renamed from: a */
        public ChangeCancelSheetDialogFragment m11580a() {
            return ChangeCancelSheetDialogFragment.m11582b(this);
        }
    }
}
