package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Build;
import android.os.Bundle;
import androidx.lifecycle.AbstractC0605e;

/* renamed from: androidx.lifecycle.p */
/* loaded from: classes.dex */
public class FragmentC0620p extends Fragment {

    /* renamed from: a */
    private AbstractC0621a f3340a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.lifecycle.p$a */
    /* loaded from: classes.dex */
    public interface AbstractC0621a {
        /* renamed from: a */
        void mo3594a();

        /* renamed from: b */
        void mo3595b();

        void onResume();
    }

    /* renamed from: androidx.lifecycle.p$b */
    /* loaded from: classes.dex */
    static class C0622b implements Application.ActivityLifecycleCallbacks {
        C0622b() {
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
            FragmentC0620p.m3303a(activity, AbstractC0605e.EnumC0606a.ON_CREATE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            FragmentC0620p.m3303a(activity, AbstractC0605e.EnumC0606a.ON_RESUME);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            FragmentC0620p.m3303a(activity, AbstractC0605e.EnumC0606a.ON_START);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreDestroyed(Activity activity) {
            FragmentC0620p.m3303a(activity, AbstractC0605e.EnumC0606a.ON_DESTROY);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPrePaused(Activity activity) {
            FragmentC0620p.m3303a(activity, AbstractC0605e.EnumC0606a.ON_PAUSE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStopped(Activity activity) {
            FragmentC0620p.m3303a(activity, AbstractC0605e.EnumC0606a.ON_STOP);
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
    static void m3303a(Activity activity, AbstractC0605e.EnumC0606a enumC0606a) {
        if (activity instanceof AbstractC0614j) {
            ((AbstractC0614j) activity).getLifecycle().mo3582i(enumC0606a);
        } else if (!(activity instanceof AbstractC0610h)) {
        } else {
            AbstractC0605e lifecycle = ((AbstractC0610h) activity).getLifecycle();
            if (!(lifecycle instanceof C0611i)) {
                return;
            }
            ((C0611i) lifecycle).mo3582i(enumC0606a);
        }
    }

    /* renamed from: b */
    private void m3304b(AbstractC0605e.EnumC0606a enumC0606a) {
        if (Build.VERSION.SDK_INT < 29) {
            m3303a(getActivity(), enumC0606a);
        }
    }

    /* renamed from: c */
    private void m3305c(AbstractC0621a abstractC0621a) {
        if (abstractC0621a != null) {
            abstractC0621a.mo3595b();
        }
    }

    /* renamed from: d */
    private void m3306d(AbstractC0621a abstractC0621a) {
        if (abstractC0621a != null) {
            abstractC0621a.onResume();
        }
    }

    /* renamed from: e */
    private void m3307e(AbstractC0621a abstractC0621a) {
        if (abstractC0621a != null) {
            abstractC0621a.mo3594a();
        }
    }

    /* renamed from: f */
    public static void m3308f(Activity activity) {
        if (Build.VERSION.SDK_INT >= 29) {
            activity.registerActivityLifecycleCallbacks(new C0622b());
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new FragmentC0620p(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        m3305c(this.f3340a);
        m3304b(AbstractC0605e.EnumC0606a.ON_CREATE);
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        m3304b(AbstractC0605e.EnumC0606a.ON_DESTROY);
        this.f3340a = null;
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        m3304b(AbstractC0605e.EnumC0606a.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        m3306d(this.f3340a);
        m3304b(AbstractC0605e.EnumC0606a.ON_RESUME);
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        m3307e(this.f3340a);
        m3304b(AbstractC0605e.EnumC0606a.ON_START);
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        m3304b(AbstractC0605e.EnumC0606a.ON_STOP);
    }
}
