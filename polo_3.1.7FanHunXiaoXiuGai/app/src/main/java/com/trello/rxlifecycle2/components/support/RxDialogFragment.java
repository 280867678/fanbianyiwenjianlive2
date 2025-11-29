package com.trello.rxlifecycle2.components.support;

import android.app.Activity;
import android.os.Bundle;
import android.support.annotation.CallSuper;
import android.support.annotation.Nullable;
import android.support.p001v4.app.DialogFragment;
import android.view.View;
import com.trello.rxlifecycle2.android.FragmentEvent;
import p067e.p473w.p474a.LifecycleProvider;
import io1.reactivex.subjects.BehaviorSubject;

/* loaded from: classes2.dex */
public abstract class RxDialogFragment extends DialogFragment implements LifecycleProvider<FragmentEvent> {

    /* renamed from: b */
    public final BehaviorSubject<FragmentEvent> f11657b = BehaviorSubject.m542m();

    @Override // android.support.p001v4.app.Fragment
    @CallSuper
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f11657b.onNext(FragmentEvent.ATTACH);
    }

    @Override // android.support.p001v4.app.DialogFragment, android.support.p001v4.app.Fragment
    @CallSuper
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f11657b.onNext(FragmentEvent.CREATE);
    }

    @Override // android.support.p001v4.app.Fragment
    @CallSuper
    public void onDestroy() {
        this.f11657b.onNext(FragmentEvent.DESTROY);
        super.onDestroy();
    }

    @Override // android.support.p001v4.app.DialogFragment, android.support.p001v4.app.Fragment
    @CallSuper
    public void onDestroyView() {
        this.f11657b.onNext(FragmentEvent.DESTROY_VIEW);
        super.onDestroyView();
    }

    @Override // android.support.p001v4.app.DialogFragment, android.support.p001v4.app.Fragment
    @CallSuper
    public void onDetach() {
        this.f11657b.onNext(FragmentEvent.DETACH);
        super.onDetach();
    }

    @Override // android.support.p001v4.app.Fragment
    @CallSuper
    public void onPause() {
        this.f11657b.onNext(FragmentEvent.PAUSE);
        super.onPause();
    }

    @Override // android.support.p001v4.app.Fragment
    @CallSuper
    public void onResume() {
        super.onResume();
        this.f11657b.onNext(FragmentEvent.RESUME);
    }

    @Override // android.support.p001v4.app.DialogFragment, android.support.p001v4.app.Fragment
    @CallSuper
    public void onStart() {
        super.onStart();
        this.f11657b.onNext(FragmentEvent.START);
    }

    @Override // android.support.p001v4.app.DialogFragment, android.support.p001v4.app.Fragment
    @CallSuper
    public void onStop() {
        this.f11657b.onNext(FragmentEvent.STOP);
        super.onStop();
    }

    @Override // android.support.p001v4.app.Fragment
    @CallSuper
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f11657b.onNext(FragmentEvent.CREATE_VIEW);
    }
}
