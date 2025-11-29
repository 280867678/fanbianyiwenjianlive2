package com.trello.rxlifecycle2.components.support;

import android.os.Bundle;
import android.support.annotation.CallSuper;
import android.support.annotation.Nullable;
import android.support.p004v7.app.AppCompatActivity;
import com.trello.rxlifecycle2.android.ActivityEvent;
import p067e.p473w.p474a.LifecycleProvider;
import io1.reactivex.subjects.BehaviorSubject;

/* loaded from: classes2.dex */
public abstract class RxAppCompatActivity extends AppCompatActivity implements LifecycleProvider<ActivityEvent> {

    /* renamed from: b */
    public final BehaviorSubject<ActivityEvent> f11655b = BehaviorSubject.m542m();

    @Override // android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.support.p001v4.app.ComponentActivity, android.app.Activity
    @CallSuper
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f11655b.onNext(ActivityEvent.CREATE);
    }

    @Override // android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    @CallSuper
    public void onDestroy() {
        this.f11655b.onNext(ActivityEvent.DESTROY);
        super.onDestroy();
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    @CallSuper
    public void onPause() {
        this.f11655b.onNext(ActivityEvent.PAUSE);
        super.onPause();
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    @CallSuper
    public void onResume() {
        super.onResume();
        this.f11655b.onNext(ActivityEvent.RESUME);
    }

    @Override // android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    @CallSuper
    public void onStart() {
        super.onStart();
        this.f11655b.onNext(ActivityEvent.START);
    }

    @Override // android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    @CallSuper
    public void onStop() {
        this.f11655b.onNext(ActivityEvent.STOP);
        super.onStop();
    }
}
