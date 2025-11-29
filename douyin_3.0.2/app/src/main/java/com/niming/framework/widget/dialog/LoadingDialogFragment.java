package com.niming.framework.widget.dialog;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.niming.framework.C4728R;
import com.niming.framework.base.BaseDialogFragment;

/* loaded from: classes2.dex */
public class LoadingDialogFragment extends BaseDialogFragment {

    /* renamed from: b */
    private TextView f26796b;

    /* renamed from: c */
    private ProgressBar f26797c;

    /* renamed from: d */
    private CharSequence f26798d;

    /* renamed from: e */
    private CharSequence f26799e;

    /* renamed from: f */
    private boolean f26800f;

    /* renamed from: g */
    private boolean f26801g;

    /* renamed from: h */
    private float f26802h;

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: b */
    protected int mo9202b(Activity activity) {
        return -2;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: b */
    public boolean mo9203b() {
        return false;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public int mo6226c() {
        return 17;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static LoadingDialogFragment m9201b(C4797a aVar) {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("message", aVar.f26803a);
        bundle.putBoolean("isCancelable", aVar.f26804b);
        bundle.putBoolean("isCancelableOutside", aVar.f26805c);
        bundle.putFloat("dimamount", aVar.f26806d);
        LoadingDialogFragment loadingDialogFragment = new LoadingDialogFragment();
        loadingDialogFragment.setArguments(bundle);
        return loadingDialogFragment;
    }

    /* renamed from: a */
    public void m9205a(Activity activity, String str) {
        if (activity instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
            this.f26799e = str;
            if (!isAdded()) {
                show(supportFragmentManager, getClass().getSimpleName());
            } else {
                m9199i();
            }
        }
    }

    /* renamed from: i */
    private void m9199i() {
        if (this.f26796b != null && !TextUtils.isEmpty(this.f26799e)) {
            this.f26796b.setText(this.f26799e);
            this.f26796b.setVisibility(0);
        }
    }

    /* renamed from: c */
    public void m9200c(Activity activity) {
        if (activity instanceof FragmentActivity) {
            this.f26799e = "";
            FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
            if (isAdded() || isVisible() || isRemoving() || supportFragmentManager.mo33966a(getClass().getSimpleName()) != null) {
                m9199i();
            } else {
                show(supportFragmentManager.mo33999a(), getClass().getSimpleName());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6231a(Bundle bundle) {
        super.mo6231a(bundle);
        if (bundle != null) {
            this.f26798d = bundle.getCharSequence("message");
            this.f26801g = bundle.getBoolean("isCancelableOutside", true);
            this.f26800f = bundle.getBoolean("isCancelable", true);
            this.f26802h = bundle.getFloat("dimamount", 0.5f);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6232a() {
        return this.f26800f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: g */
    public boolean mo6223g() {
        return this.f26801g;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public float mo6224d() {
        return this.f26802h;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6230a(View view) {
        this.f26796b = (TextView) view.findViewById(C4728R.C4730id.tv_message);
        this.f26797c = (ProgressBar) view.findViewById(C4728R.C4730id.progress);
        if (!TextUtils.isEmpty(this.f26799e)) {
            this.f26796b.setText(this.f26799e);
            this.f26796b.setVisibility(0);
        } else if (!TextUtils.isEmpty(this.f26798d)) {
            this.f26796b.setText(this.f26798d);
            this.f26796b.setVisibility(0);
        } else {
            this.f26796b.setVisibility(8);
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: h */
    protected int mo6222h() {
        return C4728R.C4731layout.dialog_fragment_common_loading;
    }

    /* renamed from: com.niming.framework.widget.dialog.LoadingDialogFragment$a */
    /* loaded from: classes2.dex */
    public static class C4797a {

        /* renamed from: a */
        private CharSequence f26803a;

        /* renamed from: b */
        private boolean f26804b;

        /* renamed from: c */
        private boolean f26805c;

        /* renamed from: d */
        private float f26806d = 0.5f;

        /* renamed from: a */
        public C4797a m9195a(CharSequence charSequence) {
            this.f26803a = charSequence;
            return this;
        }

        /* renamed from: a */
        public C4797a m9194a(boolean z) {
            this.f26804b = z;
            return this;
        }

        /* renamed from: b */
        public C4797a m9192b(boolean z) {
            this.f26805c = z;
            return this;
        }

        /* renamed from: a */
        public C4797a m9197a(float f) {
            this.f26806d = f;
            return this;
        }

        /* renamed from: a */
        public LoadingDialogFragment m9198a() {
            return LoadingDialogFragment.m9201b(this);
        }
    }
}
