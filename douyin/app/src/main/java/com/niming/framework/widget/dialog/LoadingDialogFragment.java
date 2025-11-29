package com.niming.framework.widget.dialog;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.g;
import com.niming.framework.R;
import com.niming.framework.base.BaseDialogFragment;

/* loaded from: classes2.dex */
public class LoadingDialogFragment extends BaseDialogFragment {
    private TextView q0;
    private ProgressBar r0;
    private CharSequence s0;
    private CharSequence t0;
    private boolean u0;
    private boolean v0;
    private float w0;

    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private CharSequence f8355a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f8356b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f8357c;

        /* renamed from: d  reason: collision with root package name */
        private float f8358d = 0.5f;

        public a a(CharSequence charSequence) {
            this.f8355a = charSequence;
            return this;
        }

        public a b(boolean z) {
            this.f8357c = z;
            return this;
        }

        public a a(boolean z) {
            this.f8356b = z;
            return this;
        }

        public a a(float f) {
            this.f8358d = f;
            return this;
        }

        public LoadingDialogFragment a() {
            return LoadingDialogFragment.b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static LoadingDialogFragment b(a aVar) {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("message", aVar.f8355a);
        bundle.putBoolean("isCancelable", aVar.f8356b);
        bundle.putBoolean("isCancelableOutside", aVar.f8357c);
        bundle.putFloat("dimamount", aVar.f8358d);
        LoadingDialogFragment loadingDialogFragment = new LoadingDialogFragment();
        loadingDialogFragment.setArguments(bundle);
        return loadingDialogFragment;
    }

    private void o() {
        if (this.q0 != null && !TextUtils.isEmpty(this.t0)) {
            this.q0.setText(this.t0);
            this.q0.setVisibility(0);
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected int b(Activity activity) {
        return -2;
    }

    public void c(Activity activity) {
        if (activity instanceof FragmentActivity) {
            this.t0 = "";
            g supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
            if (isAdded() || isVisible() || isRemoving() || supportFragmentManager.a(LoadingDialogFragment.class.getSimpleName()) != null) {
                o();
            } else {
                show(supportFragmentManager.a(), LoadingDialogFragment.class.getSimpleName());
            }
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected int getViewRes() {
        return R.layout.dialog_fragment_common_loading;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public float j() {
        return this.w0;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public int k() {
        return 17;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public boolean l() {
        return this.u0;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public boolean m() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public boolean n() {
        return this.v0;
    }

    public void a(Activity activity, String str) {
        if (activity instanceof FragmentActivity) {
            g supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
            this.t0 = str;
            if (!isAdded()) {
                show(supportFragmentManager, LoadingDialogFragment.class.getSimpleName());
            } else {
                o();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public void a(Bundle bundle) {
        super.a(bundle);
        if (bundle != null) {
            this.s0 = bundle.getCharSequence("message");
            this.v0 = bundle.getBoolean("isCancelableOutside", true);
            this.u0 = bundle.getBoolean("isCancelable", true);
            this.w0 = bundle.getFloat("dimamount", 0.5f);
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected void a(View view) {
        this.q0 = (TextView) view.findViewById(R.id.tv_message);
        this.r0 = (ProgressBar) view.findViewById(R.id.progress);
        if (!TextUtils.isEmpty(this.t0)) {
            this.q0.setText(this.t0);
            this.q0.setVisibility(0);
        } else if (!TextUtils.isEmpty(this.s0)) {
            this.q0.setText(this.s0);
            this.q0.setVisibility(0);
        } else {
            this.q0.setVisibility(8);
        }
    }
}
