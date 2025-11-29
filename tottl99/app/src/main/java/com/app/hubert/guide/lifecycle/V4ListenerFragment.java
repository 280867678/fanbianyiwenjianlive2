package com.app.hubert.guide.lifecycle;

import androidx.fragment.app.Fragment;
import p063c.p082b.p083a.p084a.p086b.C1414a;

/* loaded from: classes.dex */
public class V4ListenerFragment extends Fragment {

    /* renamed from: a */
    AbstractC3255a f13535a;

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C1414a.m7322a("onDestroy: ");
        AbstractC3255a abstractC3255a = this.f13535a;
        if (abstractC3255a != null) {
            abstractC3255a.onDestroy();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        AbstractC3255a abstractC3255a = this.f13535a;
        if (abstractC3255a != null) {
            abstractC3255a.mo11011c();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        C1414a.m7322a("onStart: ");
        AbstractC3255a abstractC3255a = this.f13535a;
        if (abstractC3255a != null) {
            abstractC3255a.mo11009a();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        AbstractC3255a abstractC3255a = this.f13535a;
        if (abstractC3255a != null) {
            abstractC3255a.mo11010b();
        }
    }
}
