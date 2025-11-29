package com.trello.rxlifecycle2.components.support;

import android.app.Activity;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0235i;
import android.support.annotation.AbstractC0236j;
import android.support.p022v7.app.AppCompatDialogFragment;
import android.view.View;
import com.trello.rxlifecycle2.LifecycleProvider;
import com.trello.rxlifecycle2.LifecycleTransformer;
import com.trello.rxlifecycle2.RxLifecycle;
import com.trello.rxlifecycle2.android.FragmentEvent;
import com.trello.rxlifecycle2.android.RxLifecycleAndroid;
import io.reactivex.AbstractC18590z;
import io.reactivex.subjects.C18575a;

/* loaded from: classes5.dex */
public abstract class RxAppCompatDialogFragment extends AppCompatDialogFragment implements LifecycleProvider<FragmentEvent> {
    private final C18575a<FragmentEvent> lifecycleSubject = C18575a.m15585a();

    @Override // com.trello.rxlifecycle2.LifecycleProvider
    @AbstractC0208af
    @AbstractC0236j
    public final AbstractC18590z<FragmentEvent> lifecycle() {
        return this.lifecycleSubject.m15072v();
    }

    @AbstractC0208af
    @AbstractC0236j
    public final <T> LifecycleTransformer<T> bindUntilEvent(@AbstractC0208af FragmentEvent fragmentEvent) {
        return RxLifecycle.bindUntilEvent(this.lifecycleSubject, fragmentEvent);
    }

    @Override // com.trello.rxlifecycle2.LifecycleProvider
    @AbstractC0208af
    @AbstractC0236j
    public final <T> LifecycleTransformer<T> bindToLifecycle() {
        return RxLifecycleAndroid.bindFragment(this.lifecycleSubject);
    }

    @Override // android.support.p019v4.app.Fragment
    @AbstractC0235i
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.lifecycleSubject.onNext(FragmentEvent.ATTACH);
    }

    @Override // android.support.p019v4.app.DialogFragment, android.support.p019v4.app.Fragment
    @AbstractC0235i
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        this.lifecycleSubject.onNext(FragmentEvent.CREATE);
    }

    @Override // android.support.p019v4.app.Fragment
    @AbstractC0235i
    public void onViewCreated(View view, @AbstractC0209ag Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.lifecycleSubject.onNext(FragmentEvent.CREATE_VIEW);
    }

    @Override // android.support.p019v4.app.DialogFragment, android.support.p019v4.app.Fragment
    @AbstractC0235i
    public void onStart() {
        super.onStart();
        this.lifecycleSubject.onNext(FragmentEvent.START);
    }

    @Override // android.support.p019v4.app.Fragment
    @AbstractC0235i
    public void onResume() {
        super.onResume();
        this.lifecycleSubject.onNext(FragmentEvent.RESUME);
    }

    @Override // android.support.p019v4.app.Fragment
    @AbstractC0235i
    public void onPause() {
        this.lifecycleSubject.onNext(FragmentEvent.PAUSE);
        super.onPause();
    }

    @Override // android.support.p019v4.app.DialogFragment, android.support.p019v4.app.Fragment
    @AbstractC0235i
    public void onStop() {
        this.lifecycleSubject.onNext(FragmentEvent.STOP);
        super.onStop();
    }

    @Override // android.support.p019v4.app.DialogFragment, android.support.p019v4.app.Fragment
    @AbstractC0235i
    public void onDestroyView() {
        this.lifecycleSubject.onNext(FragmentEvent.DESTROY_VIEW);
        super.onDestroyView();
    }

    @Override // android.support.p019v4.app.Fragment
    @AbstractC0235i
    public void onDestroy() {
        this.lifecycleSubject.onNext(FragmentEvent.DESTROY);
        super.onDestroy();
    }

    @Override // android.support.p019v4.app.DialogFragment, android.support.p019v4.app.Fragment
    @AbstractC0235i
    public void onDetach() {
        this.lifecycleSubject.onNext(FragmentEvent.DETACH);
        super.onDetach();
    }
}
