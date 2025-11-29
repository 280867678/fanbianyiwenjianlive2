package com.dhh.rxlifecycle2;

import android.app.Fragment;
import android.os.Bundle;
import android.support.annotation.Nullable;
import p114io.reactivex.subjects.BehaviorSubject;

public class LifecycleFragment extends Fragment implements LifecycleManager {
    private final BehaviorSubject<ActivityEvent> lifecycleSubject = BehaviorSubject.create();

    public void onCreate(@Nullable Bundle bundle) {
        this.lifecycleSubject.onNext(ActivityEvent.onCreate);
        super.onCreate(bundle);
    }

    public void onStart() {
        this.lifecycleSubject.onNext(ActivityEvent.onStart);
        super.onStart();
    }

    public void onResume() {
        this.lifecycleSubject.onNext(ActivityEvent.onResume);
        super.onResume();
    }

    public void onPause() {
        this.lifecycleSubject.onNext(ActivityEvent.onPause);
        super.onPause();
    }

    public void onStop() {
        this.lifecycleSubject.onNext(ActivityEvent.onStop);
        super.onStop();
    }

    public void onDestroy() {
        this.lifecycleSubject.onNext(ActivityEvent.onDestory);
        super.onDestroy();
    }
}
