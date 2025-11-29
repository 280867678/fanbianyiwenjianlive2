package com.niming.framework.widget.dialog;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.niming.framework.C4728R;
import com.niming.framework.base.BaseDialogFragment;

/* loaded from: classes2.dex */
public class AlertDialogFragment extends BaseDialogFragment {

    /* renamed from: b */
    AbstractC4774b f26695b;

    /* renamed from: c */
    AbstractC4775c f26696c;

    /* renamed from: d */
    private View f26697d;

    /* renamed from: e */
    private TextView f26698e;

    /* renamed from: f */
    private TextView f26699f;

    /* renamed from: g */
    private TextView f26700g;

    /* renamed from: h */
    private TextView f26701h;

    /* renamed from: i */
    private CharSequence f26702i;

    /* renamed from: j */
    private CharSequence f26703j;

    /* renamed from: k */
    private CharSequence f26704k;

    /* renamed from: l */
    private CharSequence f26705l;

    /* renamed from: m */
    private boolean f26706m;

    /* renamed from: n */
    private boolean f26707n;

    /* renamed from: o */
    private float f26708o;

    /* renamed from: com.niming.framework.widget.dialog.AlertDialogFragment$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4774b {
        /* renamed from: a */
        void m9284a();
    }

    /* renamed from: com.niming.framework.widget.dialog.AlertDialogFragment$c */
    /* loaded from: classes2.dex */
    public interface AbstractC4775c {
        /* renamed from: a */
        void m9283a();
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public int mo6226c() {
        return 17;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static AlertDialogFragment m9300b(C4773a aVar) {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("title", aVar.f26711a);
        bundle.putCharSequence("message", aVar.f26712b);
        bundle.putCharSequence("cancelled", aVar.f26713c);
        bundle.putCharSequence("submit", aVar.f26714d);
        bundle.putBoolean("isCancelableOutside", aVar.f26716f);
        bundle.putBoolean("isCancelable", aVar.f26715e);
        AlertDialogFragment alertDialogFragment = new AlertDialogFragment();
        alertDialogFragment.setArguments(bundle);
        return alertDialogFragment;
    }

    /* renamed from: c */
    public void m9299c(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), getClass().getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6231a(Bundle bundle) {
        super.mo6231a(bundle);
        if (bundle != null) {
            this.f26702i = bundle.getCharSequence("title");
            this.f26703j = bundle.getCharSequence("message");
            this.f26704k = bundle.getCharSequence("cancelled");
            this.f26705l = bundle.getCharSequence("submit");
            this.f26707n = bundle.getBoolean("isCancelableOutside", true);
            this.f26706m = bundle.getBoolean("isCancelable", true);
            this.f26708o = bundle.getFloat("dimamount", 0.5f);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6232a() {
        return this.f26706m;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: g */
    public boolean mo6223g() {
        return this.f26707n;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public float mo6224d() {
        return this.f26708o;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6230a(View view) {
        this.f26698e = (TextView) view.findViewById(C4728R.C4730id.tv_title);
        this.f26699f = (TextView) view.findViewById(C4728R.C4730id.tv_message);
        this.f26700g = (TextView) view.findViewById(C4728R.C4730id.tv_cancel);
        this.f26697d = view.findViewById(C4728R.C4730id.v_shu);
        this.f26701h = (TextView) view.findViewById(C4728R.C4730id.tv_submit);
        if (!TextUtils.isEmpty(this.f26702i)) {
            this.f26698e.setText(this.f26702i);
        }
        if (!TextUtils.isEmpty(this.f26703j)) {
            this.f26699f.setText(this.f26703j);
        }
        if (!TextUtils.isEmpty(this.f26704k)) {
            this.f26700g.setText(this.f26704k);
        } else {
            this.f26700g.setVisibility(8);
            this.f26697d.setVisibility(8);
            this.f26701h.setBackground(ContextCompat.m35941a(getContext(), C4728R.C4729drawable.dialog_alert_bottom_all));
        }
        if (!TextUtils.isEmpty(this.f26705l)) {
            this.f26701h.setText(this.f26705l);
        }
        this.f26700g.setOnClickListener(new View.OnClickListener() { // from class: com.niming.framework.widget.dialog.AlertDialogFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (AlertDialogFragment.this.f26695b != null) {
                    AlertDialogFragment.this.f26695b.m9284a();
                }
                AlertDialogFragment.this.dismissAllowingStateLoss();
            }
        });
        this.f26701h.setOnClickListener(new View.OnClickListener() { // from class: com.niming.framework.widget.dialog.AlertDialogFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (AlertDialogFragment.this.f26696c != null) {
                    AlertDialogFragment.this.f26696c.m9283a();
                }
                AlertDialogFragment.this.dismissAllowingStateLoss();
            }
        });
    }

    /* renamed from: a */
    public AlertDialogFragment m9302a(AbstractC4774b bVar) {
        this.f26695b = bVar;
        return this;
    }

    /* renamed from: a */
    public AlertDialogFragment m9301a(AbstractC4775c cVar) {
        this.f26696c = cVar;
        return this;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: h */
    protected int mo6222h() {
        return C4728R.C4731layout.dialog_fragment_common_alert_for_ios;
    }

    /* renamed from: com.niming.framework.widget.dialog.AlertDialogFragment$a */
    /* loaded from: classes2.dex */
    public static class C4773a {

        /* renamed from: a */
        private CharSequence f26711a;

        /* renamed from: b */
        private CharSequence f26712b;

        /* renamed from: c */
        private CharSequence f26713c;

        /* renamed from: d */
        private CharSequence f26714d;

        /* renamed from: e */
        private boolean f26715e;

        /* renamed from: f */
        private boolean f26716f;

        /* renamed from: g */
        private float f26717g = 0.5f;

        /* renamed from: a */
        public C4773a m9295a(CharSequence charSequence) {
            this.f26711a = charSequence;
            return this;
        }

        /* renamed from: b */
        public C4773a m9292b(CharSequence charSequence) {
            this.f26712b = charSequence;
            return this;
        }

        /* renamed from: c */
        public C4773a m9289c(CharSequence charSequence) {
            this.f26713c = charSequence;
            return this;
        }

        /* renamed from: d */
        public C4773a m9287d(CharSequence charSequence) {
            this.f26714d = charSequence;
            return this;
        }

        /* renamed from: a */
        public C4773a m9294a(boolean z) {
            this.f26715e = z;
            return this;
        }

        /* renamed from: b */
        public C4773a m9291b(boolean z) {
            this.f26716f = z;
            return this;
        }

        /* renamed from: a */
        public C4773a m9297a(float f) {
            this.f26717g = f;
            return this;
        }

        /* renamed from: a */
        public AlertDialogFragment m9298a() {
            return AlertDialogFragment.m9300b(this);
        }
    }
}
