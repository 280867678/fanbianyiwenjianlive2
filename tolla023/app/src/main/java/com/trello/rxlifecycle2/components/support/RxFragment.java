package com.trello.rxlifecycle2.components.support;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import p063c.p270q.p271a.C3259b;
import p063c.p270q.p271a.p272e.C3266c;
import p063c.p270q.p271a.p272e.EnumC3265b;
import p397d.p398a.p420v.C7413a;

/* loaded from: classes.dex */
public abstract class RxFragment extends Fragment {

    /* renamed from: a */
    private final C7413a<EnumC3265b> f26504a = C7413a.m2392G();

    /* renamed from: L */
    public final <T> C3259b<T> m4708L() {
        return C3266c.m15718b(this.f26504a);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f26504a.mo246c(EnumC3265b.ATTACH);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f26504a.mo246c(EnumC3265b.CREATE);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.f26504a.mo246c(EnumC3265b.DESTROY);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.f26504a.mo246c(EnumC3265b.DESTROY_VIEW);
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        this.f26504a.mo246c(EnumC3265b.DETACH);
        super.onDetach();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        this.f26504a.mo246c(EnumC3265b.PAUSE);
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f26504a.mo246c(EnumC3265b.RESUME);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.f26504a.mo246c(EnumC3265b.START);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        this.f26504a.mo246c(EnumC3265b.STOP);
        super.onStop();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f26504a.mo246c(EnumC3265b.CREATE_VIEW);
    }
}
