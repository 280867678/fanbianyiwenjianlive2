package com.niming.framework.widget.dialog;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.niming.framework.C5124R;
import com.niming.framework.base.BaseDialogFragment;

/* loaded from: classes2.dex */
public class LoadingDialogFragment extends BaseDialogFragment {

    /* renamed from: a */
    private TextView f29031a;

    /* renamed from: b */
    private ProgressBar f29032b;

    /* renamed from: d */
    private CharSequence f29033d;

    /* renamed from: e */
    private CharSequence f29034e;

    /* renamed from: f */
    private boolean f29035f;

    /* renamed from: g */
    private boolean f29036g;

    /* renamed from: h */
    private float f29037h;

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    protected int mo11556c(Activity activity) {
        return -2;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public int mo6177d() {
        return 17;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: i */
    public boolean mo11554i() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static LoadingDialogFragment m11557b(C5202a aVar) {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("message", aVar.f29038a);
        bundle.putBoolean("isCancelable", aVar.f29039b);
        bundle.putBoolean("isCancelableOutside", aVar.f29040c);
        bundle.putFloat("dimamount", aVar.f29041d);
        LoadingDialogFragment loadingDialogFragment = new LoadingDialogFragment();
        loadingDialogFragment.setArguments(bundle);
        return loadingDialogFragment;
    }

    /* renamed from: a */
    public void m11559a(Activity activity, String str) {
        if (activity instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
            this.f29034e = str;
            if (!isAdded()) {
                show(supportFragmentManager, getClass().getSimpleName());
            } else {
                m11555e();
            }
        }
    }

    /* renamed from: e */
    private void m11555e() {
        if (this.f29031a != null && !TextUtils.isEmpty(this.f29034e)) {
            this.f29031a.setText(this.f29034e);
            this.f29031a.setVisibility(0);
        }
    }

    /* renamed from: a */
    public void m11560a(Activity activity) {
        if (activity instanceof FragmentActivity) {
            this.f29034e = "";
            FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
            if (isAdded() || isVisible() || isRemoving() || supportFragmentManager.mo37644a(getClass().getSimpleName()) != null) {
                m11555e();
            } else {
                show(supportFragmentManager.mo37677a(), getClass().getSimpleName());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6184a(Bundle bundle) {
        super.mo6184a(bundle);
        if (bundle != null) {
            this.f29033d = bundle.getCharSequence("message");
            this.f29036g = bundle.getBoolean("isCancelableOutside", true);
            this.f29035f = bundle.getBoolean("isCancelable", true);
            this.f29037h = bundle.getFloat("dimamount", 0.5f);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6186a() {
        return this.f29035f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: b */
    public boolean mo6180b() {
        return this.f29036g;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public float mo6178c() {
        return this.f29037h;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6183a(View view) {
        this.f29031a = (TextView) view.findViewById(C5124R.C5126id.tv_message);
        this.f29032b = (ProgressBar) view.findViewById(C5124R.C5126id.progress);
        if (!TextUtils.isEmpty(this.f29034e)) {
            this.f29031a.setText(this.f29034e);
            this.f29031a.setVisibility(0);
        } else if (!TextUtils.isEmpty(this.f29033d)) {
            this.f29031a.setText(this.f29033d);
            this.f29031a.setVisibility(0);
        } else {
            this.f29031a.setVisibility(8);
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: f */
    protected int mo6175f() {
        return C5124R.C5127layout.dialog_fragment_common_loading;
    }

    /* renamed from: com.niming.framework.widget.dialog.LoadingDialogFragment$a */
    /* loaded from: classes2.dex */
    public static class C5202a {

        /* renamed from: a */
        private CharSequence f29038a;

        /* renamed from: b */
        private boolean f29039b;

        /* renamed from: c */
        private boolean f29040c;

        /* renamed from: d */
        private float f29041d = 0.5f;

        /* renamed from: a */
        public C5202a m11550a(CharSequence charSequence) {
            this.f29038a = charSequence;
            return this;
        }

        /* renamed from: a */
        public C5202a m11549a(boolean z) {
            this.f29039b = z;
            return this;
        }

        /* renamed from: b */
        public C5202a m11547b(boolean z) {
            this.f29040c = z;
            return this;
        }

        /* renamed from: a */
        public C5202a m11552a(float f) {
            this.f29041d = f;
            return this;
        }

        /* renamed from: a */
        public LoadingDialogFragment m11553a() {
            return LoadingDialogFragment.m11557b(this);
        }
    }
}
