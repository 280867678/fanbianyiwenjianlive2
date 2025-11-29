package com.trello.rxlifecycle2.components;

import android.app.Activity;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0235i;
import android.support.annotation.AbstractC0236j;
import com.trello.rxlifecycle2.LifecycleProvider;
import com.trello.rxlifecycle2.LifecycleTransformer;
import com.trello.rxlifecycle2.RxLifecycle;
import com.trello.rxlifecycle2.android.ActivityEvent;
import com.trello.rxlifecycle2.android.RxLifecycleAndroid;
import io.reactivex.AbstractC18590z;
import io.reactivex.subjects.C18575a;

/* loaded from: classes5.dex */
public abstract class RxActivity extends Activity implements LifecycleProvider<ActivityEvent> {
    private final C18575a<ActivityEvent> lifecycleSubject = C18575a.m15585a();

    @Override // com.trello.rxlifecycle2.LifecycleProvider
    @AbstractC0208af
    @AbstractC0236j
    public final AbstractC18590z<ActivityEvent> lifecycle() {
        return this.lifecycleSubject.m15072v();
    }

    @AbstractC0208af
    @AbstractC0236j
    public final <T> LifecycleTransformer<T> bindUntilEvent(@AbstractC0208af ActivityEvent activityEvent) {
        return RxLifecycle.bindUntilEvent(this.lifecycleSubject, activityEvent);
    }

    @Override // com.trello.rxlifecycle2.LifecycleProvider
    @AbstractC0208af
    @AbstractC0236j
    public final <T> LifecycleTransformer<T> bindToLifecycle() {
        return RxLifecycleAndroid.bindActivity(this.lifecycleSubject);
    }

    @Override // android.app.Activity
    @AbstractC0235i
    protected void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        this.lifecycleSubject.onNext(ActivityEvent.CREATE);
    }

    @Override // android.app.Activity
    @AbstractC0235i
    protected void onStart() {
        super.onStart();
        this.lifecycleSubject.onNext(ActivityEvent.START);
    }

    @Override // android.app.Activity
    @AbstractC0235i
    protected void onResume() {
        super.onResume();
        this.lifecycleSubject.onNext(ActivityEvent.RESUME);
    }

    @Override // android.app.Activity
    @AbstractC0235i
    protected void onPause() {
        this.lifecycleSubject.onNext(ActivityEvent.PAUSE);
        super.onPause();
    }

    @Override // android.app.Activity
    @AbstractC0235i
    protected void onStop() {
        this.lifecycleSubject.onNext(ActivityEvent.STOP);
        super.onStop();
    }

    @Override // android.app.Activity
    @AbstractC0235i
    protected void onDestroy() {
        this.lifecycleSubject.onNext(ActivityEvent.DESTROY);
        super.onDestroy();
    }
}
