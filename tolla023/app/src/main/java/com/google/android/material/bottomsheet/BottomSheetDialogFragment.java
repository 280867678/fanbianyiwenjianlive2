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
    private boolean f18436a;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.bottomsheet.BottomSheetDialogFragment$b */
    /* loaded from: classes.dex */
    public class C4791b extends BottomSheetBehavior.AbstractC4786f {
        private C4791b() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC4786f
        /* renamed from: a */
        public void mo11093a(View view, float f) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC4786f
        /* renamed from: b */
        public void mo11092b(View view, int i) {
            if (i == 5) {
                BottomSheetDialogFragment.this.m11103M();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M */
    public void m11103M() {
        if (this.f18436a) {
            super.dismissAllowingStateLoss();
        } else {
            super.dismiss();
        }
    }

    /* renamed from: O */
    private void m11102O(BottomSheetBehavior<?> bottomSheetBehavior, boolean z) {
        this.f18436a = z;
        if (bottomSheetBehavior.m11152Y() == 5) {
            m11103M();
            return;
        }
        if (getDialog() instanceof DialogC4792a) {
            ((DialogC4792a) getDialog()).m11096h();
        }
        bottomSheetBehavior.m11164M(new C4791b());
        bottomSheetBehavior.m11131q0(5);
    }

    /* renamed from: P */
    private boolean m11101P(boolean z) {
        Dialog dialog = getDialog();
        if (dialog instanceof DialogC4792a) {
            DialogC4792a dialogC4792a = (DialogC4792a) dialog;
            BottomSheetBehavior<FrameLayout> m11098f = dialogC4792a.m11098f();
            if (!m11098f.m11149b0() || !dialogC4792a.m11097g()) {
                return false;
            }
            m11102O(m11098f, z);
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        if (!m11101P(false)) {
            super.dismiss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        if (!m11101P(true)) {
            super.dismissAllowingStateLoss();
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return new DialogC4792a(getContext(), getTheme());
    }
}
