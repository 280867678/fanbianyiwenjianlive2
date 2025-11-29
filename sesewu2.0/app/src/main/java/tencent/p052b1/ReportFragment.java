package tencent.p052b1;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Build;
import android.os.Bundle;
import tencent.p052b1.Lifecycle;

/* renamed from: tencent.b1.o */
/* loaded from: classes.dex */
public class ReportFragment extends Fragment {

    /* compiled from: ReportFragment.java */
    /* renamed from: tencent.b1.o$a */
    /* loaded from: classes.dex */
    public static class C0986a implements Application.ActivityLifecycleCallbacks {
        public static void registerIn(Activity activity) {
            activity.registerActivityLifecycleCallbacks(new C0986a());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostCreated(Activity activity, Bundle bundle) {
            ReportFragment.m9799a(activity, Lifecycle.EnumC0983a.ON_CREATE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            ReportFragment.m9799a(activity, Lifecycle.EnumC0983a.ON_RESUME);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            ReportFragment.m9799a(activity, Lifecycle.EnumC0983a.ON_START);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreDestroyed(Activity activity) {
            ReportFragment.m9799a(activity, Lifecycle.EnumC0983a.ON_DESTROY);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPrePaused(Activity activity) {
            ReportFragment.m9799a(activity, Lifecycle.EnumC0983a.ON_PAUSE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStopped(Activity activity) {
            ReportFragment.m9799a(activity, Lifecycle.EnumC0983a.ON_STOP);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    /* renamed from: a */
    public static void m9799a(Activity activity, Lifecycle.EnumC0983a aVar) {
        if (activity instanceof LifecycleRegistryOwner) {
            LifecycleRegistry e = ((LifecycleRegistryOwner) activity).mo839e();
            e.m9809d("handleLifecycleEvent");
            e.m9806g(aVar.m9814a());
        } else if (activity instanceof LifecycleOwner) {
            Lifecycle e2 = ((LifecycleOwner) activity).mo839e();
            if (e2 instanceof LifecycleRegistry) {
                LifecycleRegistry hVar = (LifecycleRegistry) e2;
                hVar.m9809d("handleLifecycleEvent");
                hVar.m9806g(aVar.m9814a());
            }
        }
    }

    /* renamed from: c */
    public static void m9797c(Activity activity) {
        if (Build.VERSION.SDK_INT >= 29) {
            C0986a.registerIn(activity);
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new ReportFragment(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }

    /* renamed from: b */
    public final void m9798b(Lifecycle.EnumC0983a aVar) {
        if (Build.VERSION.SDK_INT < 29) {
            m9799a(getActivity(), aVar);
        }
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        m9798b(Lifecycle.EnumC0983a.ON_CREATE);
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        m9798b(Lifecycle.EnumC0983a.ON_DESTROY);
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        m9798b(Lifecycle.EnumC0983a.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        m9798b(Lifecycle.EnumC0983a.ON_RESUME);
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        m9798b(Lifecycle.EnumC0983a.ON_START);
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        m9798b(Lifecycle.EnumC0983a.ON_STOP);
    }
}
