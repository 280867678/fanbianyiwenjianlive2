package com.basics.frame.base;

import android.app.Activity;
import android.view.View;
import com.gyf.immersionbar.C5160h;
import com.trello.rxlifecycle2.components.support.RxFragment;
import p063c.p089d.p090a.C1445c;
import p063c.p089d.p090a.p093l.C1498z;

/* loaded from: classes.dex */
public class BaseFragment extends RxFragment {

    /* renamed from: b */
    public Activity f13691b;

    /* renamed from: M */
    public void m15547M(View view) {
        C5160h.m9297s0(this).m9315j0(true).m9319h0(C1445c.f6611a).m9345O(C1445c.f6612b).m9343Q(true).m9311l0(view).m9355E();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity != null) {
            this.f13691b = activity;
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        C1498z.f6887a.m21617d(requireContext());
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        C1498z.f6887a.m21618c(requireContext(), getClass().getSimpleName());
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        C1498z.f6887a.m21619b(requireContext(), getClass().getSimpleName());
    }
}
