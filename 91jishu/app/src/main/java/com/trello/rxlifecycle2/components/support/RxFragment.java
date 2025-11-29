package com.trello.rxlifecycle2.components.support;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import p063c.p266p.p267a.C3230b;
import p063c.p266p.p267a.p268e.C3237c;
import p063c.p266p.p267a.p268e.EnumC3236b;
import p392d.p393a.p415v.C7071a;

/* loaded from: classes.dex */
public abstract class RxFragment extends Fragment {

    /* renamed from: a */
    private final C7071a<EnumC3236b> f25746a = C7071a.m2263G();

    /* renamed from: I */
    public final <T> C3230b<T> m4579I() {
        return C3237c.m14731b(this.f25746a);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f25746a.mo214c(EnumC3236b.ATTACH);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f25746a.mo214c(EnumC3236b.CREATE);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.f25746a.mo214c(EnumC3236b.DESTROY);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.f25746a.mo214c(EnumC3236b.DESTROY_VIEW);
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        this.f25746a.mo214c(EnumC3236b.DETACH);
        super.onDetach();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        this.f25746a.mo214c(EnumC3236b.PAUSE);
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f25746a.mo214c(EnumC3236b.RESUME);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.f25746a.mo214c(EnumC3236b.START);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        this.f25746a.mo214c(EnumC3236b.STOP);
        super.onStop();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f25746a.mo214c(EnumC3236b.CREATE_VIEW);
    }
}
