package com.google.android.material.bottomsheet;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDialogFragment;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* loaded from: classes.dex */
public class BottomSheetDialogFragment extends AppCompatDialogFragment {

    /* renamed from: ra */
    public boolean f22440ra;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class BottomSheetDismissCallback extends BottomSheetBehavior.BottomSheetCallback {
        public BottomSheetDismissCallback() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        /* renamed from: a */
        public void mo21422a(@NonNull View view, float f) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        /* renamed from: a */
        public void mo21421a(@NonNull View view, int i) {
            if (i == 5) {
                BottomSheetDialogFragment.this.m21426Oa();
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    /* renamed from: Ja */
    public void mo21427Ja() {
        if (!m21423o(true)) {
            super.mo21427Ja();
        }
    }

    /* renamed from: Oa */
    public final void m21426Oa() {
        if (this.f22440ra) {
            super.mo21427Ja();
        } else {
            super.m38834Ia();
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @NonNull
    /* renamed from: n */
    public Dialog mo363n(@Nullable Bundle bundle) {
        return new BottomSheetDialog(m38707l(), m38832La());
    }

    /* renamed from: o */
    public final boolean m21423o(boolean z) {
        Dialog Ka = m38833Ka();
        if (!(Ka instanceof BottomSheetDialog)) {
            return false;
        }
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) Ka;
        BottomSheetBehavior<FrameLayout> c = bottomSheetDialog.m21433c();
        if (!c.m21454k() || !bottomSheetDialog.m21431d()) {
            return false;
        }
        m21425a(c, z);
        return true;
    }

    /* renamed from: a */
    public final void m21425a(@NonNull BottomSheetBehavior<?> bottomSheetBehavior, boolean z) {
        this.f22440ra = z;
        if (bottomSheetBehavior.m21462h() == 5) {
            m21426Oa();
            return;
        }
        if (m38833Ka() instanceof BottomSheetDialog) {
            ((BottomSheetDialog) m38833Ka()).m21430e();
        }
        bottomSheetBehavior.m21499a(new BottomSheetDismissCallback());
        bottomSheetBehavior.m21465g(5);
    }
}
