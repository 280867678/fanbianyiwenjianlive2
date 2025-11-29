package com.app.hubert.guide.lifecycle;

import androidx.fragment.app.Fragment;
import p063c.p082b.p083a.p084a.p086b.C1432a;

/* loaded from: classes.dex */
public class V4ListenerFragment extends Fragment {

    /* renamed from: a */
    AbstractC3273a f13541a;

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C1432a.m20712a("onDestroy: ");
        AbstractC3273a abstractC3273a = this.f13541a;
        if (abstractC3273a != null) {
            abstractC3273a.onDestroy();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        AbstractC3273a abstractC3273a = this.f13541a;
        if (abstractC3273a != null) {
            abstractC3273a.m14630c();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        C1432a.m20712a("onStart: ");
        AbstractC3273a abstractC3273a = this.f13541a;
        if (abstractC3273a != null) {
            abstractC3273a.m14632a();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        AbstractC3273a abstractC3273a = this.f13541a;
        if (abstractC3273a != null) {
            abstractC3273a.m14631b();
        }
    }
}
