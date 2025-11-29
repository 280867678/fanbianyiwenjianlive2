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
    private boolean f18263a;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.bottomsheet.BottomSheetDialogFragment$b */
    /* loaded from: classes.dex */
    public class C4718b extends BottomSheetBehavior.AbstractC4713f {
        private C4718b() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC4713f
        /* renamed from: a */
        public void mo10183a(View view, float f) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC4713f
        /* renamed from: b */
        public void mo10182b(View view, int i) {
            if (i == 5) {
                BottomSheetDialogFragment.this.m10193J();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public void m10193J() {
        if (this.f18263a) {
            super.dismissAllowingStateLoss();
        } else {
            super.dismiss();
        }
    }

    /* renamed from: K */
    private void m10192K(BottomSheetBehavior<?> bottomSheetBehavior, boolean z) {
        this.f18263a = z;
        if (bottomSheetBehavior.m10242Y() == 5) {
            m10193J();
            return;
        }
        if (getDialog() instanceof DialogC4719a) {
            ((DialogC4719a) getDialog()).m10186i();
        }
        bottomSheetBehavior.m10254M(new C4718b());
        bottomSheetBehavior.m10221q0(5);
    }

    /* renamed from: L */
    private boolean m10191L(boolean z) {
        Dialog dialog = getDialog();
        if (dialog instanceof DialogC4719a) {
            DialogC4719a dialogC4719a = (DialogC4719a) dialog;
            BottomSheetBehavior<FrameLayout> m10188f = dialogC4719a.m10188f();
            if (!m10188f.m10239b0() || !dialogC4719a.m10187g()) {
                return false;
            }
            m10192K(m10188f, z);
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        if (!m10191L(false)) {
            super.dismiss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        if (!m10191L(true)) {
            super.dismissAllowingStateLoss();
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return new DialogC4719a(getContext(), getTheme());
    }
}
