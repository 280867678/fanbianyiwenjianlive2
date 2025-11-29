package com.google.android.material.bottomsheet;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatDialogFragment;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* loaded from: classes.dex */
public class BottomSheetDialogFragment extends AppCompatDialogFragment {

    /* renamed from: a */
    private boolean f18250a;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.bottomsheet.BottomSheetDialogFragment$b */
    /* loaded from: classes.dex */
    public class C4696b extends BottomSheetBehavior.AbstractC4691f {
        private C4696b() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC4691f
        /* renamed from: a */
        public void mo12497a(View view, float f) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC4691f
        /* renamed from: b */
        public void mo12498b(View view, int i) {
            if (i == 5) {
                BottomSheetDialogFragment.this.m20728J();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public void m20728J() {
        if (this.f18250a) {
            super.dismissAllowingStateLoss();
        } else {
            super.dismiss();
        }
    }

    /* renamed from: K */
    private void m20729K(BottomSheetBehavior<?> bottomSheetBehavior, boolean z) {
        this.f18250a = z;
        if (bottomSheetBehavior.mo16459Y() == 5) {
            m20728J();
            return;
        }
        if (getDialog() instanceof DialogC4697a) {
            ((DialogC4697a) getDialog()).mo16490i();
        }
        bottomSheetBehavior.mo16455M(new C4696b());
        bottomSheetBehavior.mo16473q0(5);
    }

    /* renamed from: L */
    private boolean m20730L(boolean z) {
        Dialog dialog = getDialog();
        if (dialog instanceof DialogC4697a) {
            DialogC4697a dialogC4697a = (DialogC4697a) dialog;
            BottomSheetBehavior<FrameLayout> mo16488f = dialogC4697a.mo16488f();
            if (!mo16488f.mo16461b0() || !dialogC4697a.mo16489g()) {
                return false;
            }
            m20729K(mo16488f, z);
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        if (!m20730L(false)) {
            super.dismiss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        if (!m20730L(true)) {
            super.dismissAllowingStateLoss();
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return new DialogC4697a(getContext(), getTheme());
    }
}
