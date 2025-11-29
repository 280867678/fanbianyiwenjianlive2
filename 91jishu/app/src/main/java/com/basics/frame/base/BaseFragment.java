package com.basics.frame.base;

import android.app.Activity;
import android.view.View;
import com.gyf.immersionbar.C5087h;
import com.trello.rxlifecycle2.components.support.RxFragment;
import p063c.p089d.p090a.C1436c;
import p063c.p089d.p090a.p093l.C1481x;

/* loaded from: classes.dex */
public class BaseFragment extends RxFragment {

    /* renamed from: b */
    public Activity f13549b;

    /* renamed from: J */
    public void m14610J(View view) {
        C5087h.m8387s0(this).m8405j0(true).m8409h0(C1436c.f6624a).m8435O(C1436c.f6625b).m8433Q(true).m8401l0(view).m8445E();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity != null) {
            this.f13549b = activity;
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        C1481x.f6880a.m20605d(requireContext());
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        C1481x.f6880a.m20606c(requireContext(), getClass().getSimpleName());
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        C1481x.f6880a.m20607b(requireContext(), getClass().getSimpleName());
    }
}
