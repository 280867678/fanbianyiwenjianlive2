package com.niming.framework.widget.dialog;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.niming.framework.C5124R;
import com.niming.framework.base.BaseDialogFragment;

/* loaded from: classes2.dex */
public class AlertDialogFragment extends BaseDialogFragment {

    /* renamed from: a */
    AbstractC5172b f28905a;

    /* renamed from: b */
    AbstractC5173c f28906b;

    /* renamed from: d */
    private View f28907d;

    /* renamed from: e */
    private TextView f28908e;

    /* renamed from: f */
    private TextView f28909f;

    /* renamed from: g */
    private TextView f28910g;

    /* renamed from: h */
    private TextView f28911h;

    /* renamed from: i */
    private CharSequence f28912i;

    /* renamed from: j */
    private CharSequence f28913j;

    /* renamed from: k */
    private CharSequence f28914k;

    /* renamed from: l */
    private CharSequence f28915l;

    /* renamed from: m */
    private boolean f28916m;

    /* renamed from: n */
    private boolean f28917n;

    /* renamed from: o */
    private float f28918o;

    /* renamed from: com.niming.framework.widget.dialog.AlertDialogFragment$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5172b {
        /* renamed from: a */
        void m11664a();
    }

    /* renamed from: com.niming.framework.widget.dialog.AlertDialogFragment$c */
    /* loaded from: classes2.dex */
    public interface AbstractC5173c {
        /* renamed from: a */
        void m11663a();
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public int mo6177d() {
        return 17;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static AlertDialogFragment m11679b(C5171a aVar) {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("title", aVar.f28921a);
        bundle.putCharSequence("message", aVar.f28922b);
        bundle.putCharSequence("cancelled", aVar.f28923c);
        bundle.putCharSequence("submit", aVar.f28924d);
        bundle.putBoolean("isCancelableOutside", aVar.f28926f);
        bundle.putBoolean("isCancelable", aVar.f28925e);
        AlertDialogFragment alertDialogFragment = new AlertDialogFragment();
        alertDialogFragment.setArguments(bundle);
        return alertDialogFragment;
    }

    /* renamed from: a */
    public void m11683a(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), getClass().getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6184a(Bundle bundle) {
        super.mo6184a(bundle);
        if (bundle != null) {
            this.f28912i = bundle.getCharSequence("title");
            this.f28913j = bundle.getCharSequence("message");
            this.f28914k = bundle.getCharSequence("cancelled");
            this.f28915l = bundle.getCharSequence("submit");
            this.f28917n = bundle.getBoolean("isCancelableOutside", true);
            this.f28916m = bundle.getBoolean("isCancelable", true);
            this.f28918o = bundle.getFloat("dimamount", 0.5f);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6186a() {
        return this.f28916m;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: b */
    public boolean mo6180b() {
        return this.f28917n;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public float mo6178c() {
        return this.f28918o;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6183a(View view) {
        this.f28908e = (TextView) view.findViewById(C5124R.C5126id.tv_title);
        this.f28909f = (TextView) view.findViewById(C5124R.C5126id.tv_message);
        this.f28910g = (TextView) view.findViewById(C5124R.C5126id.tv_cancel);
        this.f28907d = view.findViewById(C5124R.C5126id.v_shu);
        this.f28911h = (TextView) view.findViewById(C5124R.C5126id.tv_submit);
        if (!TextUtils.isEmpty(this.f28912i)) {
            this.f28908e.setText(this.f28912i);
        }
        if (!TextUtils.isEmpty(this.f28913j)) {
            this.f28909f.setText(this.f28913j);
        }
        if (!TextUtils.isEmpty(this.f28914k)) {
            this.f28910g.setText(this.f28914k);
        } else {
            this.f28910g.setVisibility(8);
            this.f28907d.setVisibility(8);
            this.f28911h.setBackground(ContextCompat.m39737a(getContext(), C5124R.C5125drawable.dialog_alert_bottom_all));
        }
        if (!TextUtils.isEmpty(this.f28915l)) {
            this.f28911h.setText(this.f28915l);
        }
        this.f28910g.setOnClickListener(new View.OnClickListener() { // from class: com.niming.framework.widget.dialog.AlertDialogFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (AlertDialogFragment.this.f28905a != null) {
                    AlertDialogFragment.this.f28905a.m11664a();
                }
                AlertDialogFragment.this.dismissAllowingStateLoss();
            }
        });
        this.f28911h.setOnClickListener(new View.OnClickListener() { // from class: com.niming.framework.widget.dialog.AlertDialogFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (AlertDialogFragment.this.f28906b != null) {
                    AlertDialogFragment.this.f28906b.m11663a();
                }
                AlertDialogFragment.this.dismissAllowingStateLoss();
            }
        });
    }

    /* renamed from: a */
    public AlertDialogFragment m11681a(AbstractC5172b bVar) {
        this.f28905a = bVar;
        return this;
    }

    /* renamed from: a */
    public AlertDialogFragment m11680a(AbstractC5173c cVar) {
        this.f28906b = cVar;
        return this;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: f */
    protected int mo6175f() {
        return C5124R.C5127layout.dialog_fragment_common_alert_for_ios;
    }

    /* renamed from: com.niming.framework.widget.dialog.AlertDialogFragment$a */
    /* loaded from: classes2.dex */
    public static class C5171a {

        /* renamed from: a */
        private CharSequence f28921a;

        /* renamed from: b */
        private CharSequence f28922b;

        /* renamed from: c */
        private CharSequence f28923c;

        /* renamed from: d */
        private CharSequence f28924d;

        /* renamed from: e */
        private boolean f28925e;

        /* renamed from: f */
        private boolean f28926f;

        /* renamed from: g */
        private float f28927g = 0.5f;

        /* renamed from: a */
        public C5171a m11675a(CharSequence charSequence) {
            this.f28921a = charSequence;
            return this;
        }

        /* renamed from: b */
        public C5171a m11672b(CharSequence charSequence) {
            this.f28922b = charSequence;
            return this;
        }

        /* renamed from: c */
        public C5171a m11669c(CharSequence charSequence) {
            this.f28923c = charSequence;
            return this;
        }

        /* renamed from: d */
        public C5171a m11667d(CharSequence charSequence) {
            this.f28924d = charSequence;
            return this;
        }

        /* renamed from: a */
        public C5171a m11674a(boolean z) {
            this.f28925e = z;
            return this;
        }

        /* renamed from: b */
        public C5171a m11671b(boolean z) {
            this.f28926f = z;
            return this;
        }

        /* renamed from: a */
        public C5171a m11677a(float f) {
            this.f28927g = f;
            return this;
        }

        /* renamed from: a */
        public AlertDialogFragment m11678a() {
            return AlertDialogFragment.m11679b(this);
        }
    }
}
