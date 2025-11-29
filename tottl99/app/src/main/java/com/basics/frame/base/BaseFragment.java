package com.basics.frame.base;

import android.app.Activity;
import android.view.View;
import com.gyf.immersionbar.C5062h;
import com.trello.rxlifecycle2.components.support.RxFragment;
import p063c.p089d.p090a.C1418c;
import p063c.p089d.p090a.p093l.C1463x;

/* loaded from: classes.dex */
public class BaseFragment extends RxFragment {

    /* renamed from: b */
    public Activity f13543b;

    /* renamed from: J */
    public void mo12192J(View view) {
        C5062h.m22688s0(this).mo18449j0(true).mo18447h0(C1418c.f6618a).mo18437O(C1418c.f6619b).mo18439Q(true).mo18451l0(view).mo18432E();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity != null) {
            this.f13543b = activity;
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        C1463x.f6874a.mo6787d(requireContext());
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        C1463x.f6874a.mo6786c(requireContext(), getClass().getSimpleName());
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        C1463x.f6874a.mo6785b(requireContext(), getClass().getSimpleName());
    }
}
