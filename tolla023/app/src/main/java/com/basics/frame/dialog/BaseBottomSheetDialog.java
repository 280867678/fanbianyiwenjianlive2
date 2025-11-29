package com.basics.frame.dialog;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.AbstractC0557j;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.android.material.bottomsheet.DialogC4792a;
import p063c.p089d.p090a.C1450h;
import p063c.p120j.p121a.p168b.C2577f;

/* loaded from: classes.dex */
public class BaseBottomSheetDialog extends BottomSheetDialogFragment {

    /* renamed from: b */
    private FrameLayout f13708b;

    /* renamed from: c */
    public BottomSheetBehavior<FrameLayout> f13709c;

    /* renamed from: com.basics.frame.dialog.BaseBottomSheetDialog$a */
    /* loaded from: classes.dex */
    class C3390a extends BottomSheetBehavior.AbstractC4786f {
        C3390a() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC4786f
        /* renamed from: a */
        public void mo11093a(View view, float f) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC4786f
        /* renamed from: b */
        public void mo11092b(View view, int i) {
            if (i == 4) {
                BaseBottomSheetDialog.this.dismiss();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: Q */
    public int mo6258Q() {
        return getResources().getDisplayMetrics().heightPixels;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, C1450h.f6651a);
        setCancelable(true);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        FrameLayout frameLayout = (FrameLayout) ((DialogC4792a) getDialog()).m27345a().mo27395i(C2577f.f11078e);
        this.f13708b = frameLayout;
        if (frameLayout != null) {
            CoordinatorLayout.C0425f c0425f = (CoordinatorLayout.C0425f) frameLayout.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) c0425f).height = mo6258Q();
            this.f13708b.setLayoutParams(c0425f);
            BottomSheetBehavior<FrameLayout> m11154W = BottomSheetBehavior.m11154W(this.f13708b);
            this.f13709c = m11154W;
            m11154W.m11137m0(mo6258Q());
            this.f13709c.m11131q0(3);
        }
        this.f13709c.m11164M(new C3390a());
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(AbstractC0557j abstractC0557j, String str) {
        try {
            abstractC0557j.m25198i().mo25085p(this).mo25093h();
            super.show(abstractC0557j, str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
