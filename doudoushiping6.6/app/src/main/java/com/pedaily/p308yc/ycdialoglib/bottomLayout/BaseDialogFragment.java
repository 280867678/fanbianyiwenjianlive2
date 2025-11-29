package com.pedaily.p308yc.ycdialoglib.bottomLayout;

import android.app.Dialog;
import android.os.Bundle;
import android.support.annotation.AbstractC0203aa;
import android.support.p019v4.app.DialogFragment;
import android.support.p019v4.app.FragmentManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.pedaily.p308yc.ycdialoglib.C11235R;
import com.pedaily.p308yc.ycdialoglib.p311c.C11256a;

/* renamed from: com.pedaily.yc.ycdialoglib.bottomLayout.BaseDialogFragment */
/* loaded from: classes4.dex */
public abstract class BaseDialogFragment extends DialogFragment {

    /* renamed from: a */
    private static final String f38491a = "base_bottom_dialog";

    /* renamed from: b */
    private static final float f38492b = 0.2f;

    /* renamed from: c */
    private Dialog f38493c;

    @AbstractC0203aa
    /* renamed from: a */
    public abstract int mo34114a();

    /* renamed from: a */
    public abstract void mo34111a(View view);

    /* renamed from: b */
    public int mo34107b() {
        return -1;
    }

    /* renamed from: c */
    public float mo34104c() {
        return 0.2f;
    }

    /* renamed from: d */
    public boolean mo34102d() {
        return true;
    }

    /* renamed from: e */
    public String mo34101e() {
        return f38491a;
    }

    @Override // android.support.p019v4.app.DialogFragment, android.support.p019v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, C11235R.style.BottomDialog);
    }

    @Override // android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f38493c = getDialog();
        Dialog dialog = this.f38493c;
        if (dialog != null) {
            if (dialog.getWindow() != null) {
                this.f38493c.getWindow().requestFeature(1);
            }
            this.f38493c.setCanceledOnTouchOutside(mo34102d());
            this.f38493c.setCancelable(false);
        }
        View inflate = layoutInflater.inflate(mo34114a(), viewGroup, false);
        mo34111a(inflate);
        return inflate;
    }

    @Override // android.support.p019v4.app.DialogFragment, android.support.p019v4.app.Fragment
    public void onStart() {
        super.onStart();
        if (this.f38493c == null) {
            this.f38493c = getDialog();
        }
        Window window = this.f38493c.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = mo34104c();
            attributes.width = -1;
            if (mo34107b() > 0) {
                attributes.height = mo34107b();
            } else {
                attributes.height = -2;
            }
            attributes.gravity = 80;
            window.setAttributes(attributes);
        }
    }

    /* renamed from: a */
    public void m34116a(FragmentManager fragmentManager) {
        if (fragmentManager != null) {
            show(fragmentManager, mo34101e());
        } else {
            C11256a.m34096a(getContext(), "需要设置setFragmentManager");
        }
    }

    /* renamed from: f */
    public void m34115f() {
        Dialog dialog = this.f38493c;
        if (dialog != null && dialog.isShowing()) {
            this.f38493c.dismiss();
            this.f38493c = null;
        }
    }
}
