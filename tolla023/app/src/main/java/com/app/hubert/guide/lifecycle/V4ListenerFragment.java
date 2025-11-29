package com.app.hubert.guide.lifecycle;

import androidx.fragment.app.Fragment;
import p063c.p082b.p083a.p084a.p086b.C1440a;

/* loaded from: classes.dex */
public class V4ListenerFragment extends Fragment {

    /* renamed from: a */
    AbstractC3334a f13683a;

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C1440a.m21757a("onDestroy: ");
        AbstractC3334a abstractC3334a = this.f13683a;
        if (abstractC3334a != null) {
            abstractC3334a.onDestroy();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        AbstractC3334a abstractC3334a = this.f13683a;
        if (abstractC3334a != null) {
            abstractC3334a.m15567c();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        C1440a.m21757a("onStart: ");
        AbstractC3334a abstractC3334a = this.f13683a;
        if (abstractC3334a != null) {
            abstractC3334a.m15568b();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        AbstractC3334a abstractC3334a = this.f13683a;
        if (abstractC3334a != null) {
            abstractC3334a.m15569a();
        }
    }
}
