package com.basics.frame.dialog;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.AbstractC0557j;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.android.material.bottomsheet.DialogC4719a;
import p063c.p089d.p090a.C1441h;
import p063c.p118i.p119a.p166b.C2553f;

/* loaded from: classes.dex */
public class BaseBottomSheetDialog extends BottomSheetDialogFragment {

    /* renamed from: b */
    private FrameLayout f13563b;

    /* renamed from: c */
    public BottomSheetBehavior<FrameLayout> f13564c;

    /* renamed from: com.basics.frame.dialog.BaseBottomSheetDialog$a */
    /* loaded from: classes.dex */
    class C3327a extends BottomSheetBehavior.AbstractC4713f {
        C3327a() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC4713f
        /* renamed from: a */
        public void mo10183a(View view, float f) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC4713f
        /* renamed from: b */
        public void mo10182b(View view, int i) {
            if (i == 4) {
                BaseBottomSheetDialog.this.dismiss();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: M */
    public int mo5984M() {
        return getResources().getDisplayMetrics().heightPixels;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, C1441h.f6659a);
        setCancelable(true);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        FrameLayout frameLayout = (FrameLayout) ((DialogC4719a) getDialog()).m26311a().mo26360i(C2553f.f11050e);
        this.f13563b = frameLayout;
        if (frameLayout != null) {
            CoordinatorLayout.C0425f c0425f = (CoordinatorLayout.C0425f) frameLayout.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) c0425f).height = mo5984M();
            this.f13563b.setLayoutParams(c0425f);
            BottomSheetBehavior<FrameLayout> m10244W = BottomSheetBehavior.m10244W(this.f13563b);
            this.f13564c = m10244W;
            m10244W.m10227m0(mo5984M());
            this.f13564c.m10221q0(3);
        }
        this.f13564c.m10254M(new C3327a());
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(AbstractC0557j abstractC0557j, String str) {
        try {
            abstractC0557j.m24163i().mo24050p(this).mo24058h();
            super.show(abstractC0557j, str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
