package com.trello.rxlifecycle2.components.support;

import android.app.Activity;
import android.os.Bundle;
import android.support.annotation.CallSuper;
import android.support.annotation.Nullable;
import android.support.p004v7.app.AppCompatDialogFragment;
import android.view.View;
import com.trello.rxlifecycle2.android.FragmentEvent;
import p067e.p473w.p474a.LifecycleProvider;
import io1.reactivex.subjects.BehaviorSubject;

/* loaded from: classes2.dex */
public abstract class RxAppCompatDialogFragment extends AppCompatDialogFragment implements LifecycleProvider<FragmentEvent> {

    /* renamed from: b */
    public final BehaviorSubject<FragmentEvent> f11656b = BehaviorSubject.m542m();

    @Override // android.support.p001v4.app.Fragment
    @CallSuper
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f11656b.onNext(FragmentEvent.ATTACH);
    }

    @Override // android.support.p001v4.app.DialogFragment, android.support.p001v4.app.Fragment
    @CallSuper
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f11656b.onNext(FragmentEvent.CREATE);
    }

    @Override // android.support.p001v4.app.Fragment
    @CallSuper
    public void onDestroy() {
        this.f11656b.onNext(FragmentEvent.DESTROY);
        super.onDestroy();
    }

    @Override // android.support.p001v4.app.DialogFragment, android.support.p001v4.app.Fragment
    @CallSuper
    public void onDestroyView() {
        this.f11656b.onNext(FragmentEvent.DESTROY_VIEW);
        super.onDestroyView();
    }

    @Override // android.support.p001v4.app.DialogFragment, android.support.p001v4.app.Fragment
    @CallSuper
    public void onDetach() {
        this.f11656b.onNext(FragmentEvent.DETACH);
        super.onDetach();
    }

    @Override // android.support.p001v4.app.Fragment
    @CallSuper
    public void onPause() {
        this.f11656b.onNext(FragmentEvent.PAUSE);
        super.onPause();
    }

    @Override // android.support.p001v4.app.Fragment
    @CallSuper
    public void onResume() {
        super.onResume();
        this.f11656b.onNext(FragmentEvent.RESUME);
    }

    @Override // android.support.p001v4.app.DialogFragment, android.support.p001v4.app.Fragment
    @CallSuper
    public void onStart() {
        super.onStart();
        this.f11656b.onNext(FragmentEvent.START);
    }

    @Override // android.support.p001v4.app.DialogFragment, android.support.p001v4.app.Fragment
    @CallSuper
    public void onStop() {
        this.f11656b.onNext(FragmentEvent.STOP);
        super.onStop();
    }

    @Override // android.support.p001v4.app.Fragment
    @CallSuper
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f11656b.onNext(FragmentEvent.CREATE_VIEW);
    }
}
