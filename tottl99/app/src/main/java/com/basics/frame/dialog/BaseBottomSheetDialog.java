package com.basics.frame.dialog;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.AbstractC0546j;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.android.material.bottomsheet.DialogC4697a;
import p063c.p089d.p090a.C1423h;
import p063c.p118i.p119a.p166b.C2535f;

/* loaded from: classes.dex */
public class BaseBottomSheetDialog extends BottomSheetDialogFragment {

    /* renamed from: b */
    private FrameLayout f13557b;

    /* renamed from: c */
    public BottomSheetBehavior<FrameLayout> f13558c;

    /* renamed from: com.basics.frame.dialog.BaseBottomSheetDialog$a */
    /* loaded from: classes.dex */
    class C3309a extends BottomSheetBehavior.AbstractC4691f {
        C3309a() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC4691f
        /* renamed from: a */
        public void mo12497a(View view, float f) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC4691f
        /* renamed from: b */
        public void mo12498b(View view, int i) {
            if (i == 4) {
                BaseBottomSheetDialog.this.dismiss();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: M */
    public int mo12496M() {
        return getResources().getDisplayMetrics().heightPixels;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, C1423h.f6653a);
        setCancelable(true);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        FrameLayout frameLayout = (FrameLayout) ((DialogC4697a) getDialog()).mo369a().mo282i(C2535f.f11044e);
        this.f13557b = frameLayout;
        if (frameLayout != null) {
            CoordinatorLayout.C0414f c0414f = (CoordinatorLayout.C0414f) frameLayout.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) c0414f).height = mo12496M();
            this.f13557b.setLayoutParams(c0414f);
            BottomSheetBehavior<FrameLayout> m20665W = BottomSheetBehavior.m20665W(this.f13557b);
            this.f13558c = m20665W;
            m20665W.mo16469m0(mo12496M());
            this.f13558c.mo16473q0(3);
        }
        this.f13558c.mo16455M(new C3309a());
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(AbstractC0546j abstractC0546j, String str) {
        try {
            abstractC0546j.mo3359i().mo3240p(this).mo3233h();
            super.show(abstractC0546j, str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
