package com.niming.framework.widget.dialog;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.niming.framework.R;
import com.niming.framework.base.BaseDialogFragment;

/* loaded from: classes2.dex */
public class AlertDialogFragment extends BaseDialogFragment {
    private boolean A0;
    private float B0;
    d C0;
    e D0;
    private View q0;
    private TextView r0;
    private TextView s0;
    private TextView t0;
    private TextView u0;
    private CharSequence v0;
    private CharSequence w0;
    private CharSequence x0;
    private CharSequence y0;
    private boolean z0;

    /* loaded from: classes2.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d dVar = AlertDialogFragment.this.C0;
            if (dVar != null) {
                dVar.a();
            }
            AlertDialogFragment.this.dismissAllowingStateLoss();
        }
    }

    /* loaded from: classes2.dex */
    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e eVar = AlertDialogFragment.this.D0;
            if (eVar != null) {
                eVar.a();
            }
            AlertDialogFragment.this.dismissAllowingStateLoss();
        }
    }

    /* loaded from: classes2.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private CharSequence f8313a;

        /* renamed from: b  reason: collision with root package name */
        private CharSequence f8314b;

        /* renamed from: c  reason: collision with root package name */
        private CharSequence f8315c;

        /* renamed from: d  reason: collision with root package name */
        private CharSequence f8316d;
        private boolean e;
        private boolean f;
        private float g = 0.5f;

        public c a(CharSequence charSequence) {
            this.f8315c = charSequence;
            return this;
        }

        public c b(CharSequence charSequence) {
            this.f8314b = charSequence;
            return this;
        }

        public c c(CharSequence charSequence) {
            this.f8316d = charSequence;
            return this;
        }

        public c d(CharSequence charSequence) {
            this.f8313a = charSequence;
            return this;
        }

        public c a(boolean z) {
            this.e = z;
            return this;
        }

        public c b(boolean z) {
            this.f = z;
            return this;
        }

        public c a(float f) {
            this.g = f;
            return this;
        }

        public AlertDialogFragment a() {
            return AlertDialogFragment.b(this);
        }
    }

    /* loaded from: classes2.dex */
    public interface d {
        void a();
    }

    /* loaded from: classes2.dex */
    public interface e {
        void a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static AlertDialogFragment b(c cVar) {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("title", cVar.f8313a);
        bundle.putCharSequence("message", cVar.f8314b);
        bundle.putCharSequence("cancelled", cVar.f8315c);
        bundle.putCharSequence("submit", cVar.f8316d);
        bundle.putBoolean("isCancelableOutside", cVar.f);
        bundle.putBoolean("isCancelable", cVar.e);
        AlertDialogFragment alertDialogFragment = new AlertDialogFragment();
        alertDialogFragment.setArguments(bundle);
        return alertDialogFragment;
    }

    public void c(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), AlertDialogFragment.class.getSimpleName());
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected int getViewRes() {
        return R.layout.dialog_fragment_common_alert_for_ios;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public float j() {
        return this.B0;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public int k() {
        return 17;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public boolean l() {
        return this.z0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public boolean n() {
        return this.A0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public void a(Bundle bundle) {
        super.a(bundle);
        if (bundle != null) {
            this.v0 = bundle.getCharSequence("title");
            this.w0 = bundle.getCharSequence("message");
            this.x0 = bundle.getCharSequence("cancelled");
            this.y0 = bundle.getCharSequence("submit");
            this.A0 = bundle.getBoolean("isCancelableOutside", true);
            this.z0 = bundle.getBoolean("isCancelable", true);
            this.B0 = bundle.getFloat("dimamount", 0.5f);
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected void a(View view) {
        this.r0 = (TextView) view.findViewById(R.id.tv_title);
        this.s0 = (TextView) view.findViewById(R.id.tv_message);
        this.t0 = (TextView) view.findViewById(R.id.tv_cancel);
        this.q0 = view.findViewById(R.id.v_shu);
        this.u0 = (TextView) view.findViewById(R.id.tv_submit);
        if (!TextUtils.isEmpty(this.v0)) {
            this.r0.setText(this.v0);
        }
        if (!TextUtils.isEmpty(this.w0)) {
            this.s0.setText(this.w0);
        }
        if (!TextUtils.isEmpty(this.x0)) {
            this.t0.setText(this.x0);
        } else {
            this.t0.setVisibility(8);
            this.q0.setVisibility(8);
            this.u0.setBackground(androidx.core.content.c.c(getContext(), R.drawable.dialog_alert_bottom_all));
        }
        if (!TextUtils.isEmpty(this.y0)) {
            this.u0.setText(this.y0);
        }
        this.t0.setOnClickListener(new a());
        this.u0.setOnClickListener(new b());
    }

    public AlertDialogFragment a(d dVar) {
        this.C0 = dVar;
        return this;
    }

    public AlertDialogFragment a(e eVar) {
        this.D0 = eVar;
        return this;
    }
}
