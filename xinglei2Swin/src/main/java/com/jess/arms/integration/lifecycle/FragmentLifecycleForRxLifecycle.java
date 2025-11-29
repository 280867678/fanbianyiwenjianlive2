package com.jess.arms.integration.lifecycle;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks;
import com.trello.rxlifecycle2.android.FragmentEvent;
import io.reactivex.subjects.Subject;
import javax.inject.Singleton;

@Singleton
public class FragmentLifecycleForRxLifecycle extends FragmentLifecycleCallbacks {
    public void onFragmentAttached(FragmentManager fragmentManager, Fragment fragment, Context context) {
        if ((fragment instanceof FragmentLifecycleable) != null) {
            obtainSubject(fragment).onNext(FragmentEvent.ATTACH);
        }
    }

    public void onFragmentCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        if ((fragment instanceof FragmentLifecycleable) != null) {
            obtainSubject(fragment).onNext(FragmentEvent.CREATE);
        }
    }

    public void onFragmentViewCreated(FragmentManager fragmentManager, Fragment fragment, View view, Bundle bundle) {
        if ((fragment instanceof FragmentLifecycleable) != null) {
            obtainSubject(fragment).onNext(FragmentEvent.CREATE_VIEW);
        }
    }

    public void onFragmentStarted(FragmentManager fragmentManager, Fragment fragment) {
        if ((fragment instanceof FragmentLifecycleable) != null) {
            obtainSubject(fragment).onNext(FragmentEvent.START);
        }
    }

    public void onFragmentResumed(FragmentManager fragmentManager, Fragment fragment) {
        if ((fragment instanceof FragmentLifecycleable) != null) {
            obtainSubject(fragment).onNext(FragmentEvent.RESUME);
        }
    }

    public void onFragmentPaused(FragmentManager fragmentManager, Fragment fragment) {
        if ((fragment instanceof FragmentLifecycleable) != null) {
            obtainSubject(fragment).onNext(FragmentEvent.PAUSE);
        }
    }

    public void onFragmentStopped(FragmentManager fragmentManager, Fragment fragment) {
        if ((fragment instanceof FragmentLifecycleable) != null) {
            obtainSubject(fragment).onNext(FragmentEvent.STOP);
        }
    }

    public void onFragmentViewDestroyed(FragmentManager fragmentManager, Fragment fragment) {
        if ((fragment instanceof FragmentLifecycleable) != null) {
            obtainSubject(fragment).onNext(FragmentEvent.DESTROY_VIEW);
        }
    }

    public void onFragmentDestroyed(FragmentManager fragmentManager, Fragment fragment) {
        if ((fragment instanceof FragmentLifecycleable) != null) {
            obtainSubject(fragment).onNext(FragmentEvent.DESTROY);
        }
    }

    public void onFragmentDetached(FragmentManager fragmentManager, Fragment fragment) {
        if ((fragment instanceof FragmentLifecycleable) != null) {
            obtainSubject(fragment).onNext(FragmentEvent.DETACH);
        }
    }

    private Subject<FragmentEvent> obtainSubject(Fragment fragment) {
        return ((FragmentLifecycleable) fragment).provideLifecycleSubject();
    }
}
