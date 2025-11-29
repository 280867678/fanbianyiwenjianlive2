package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Build;
import android.os.Bundle;
import androidx.lifecycle.AbstractC0618e;

/* renamed from: androidx.lifecycle.p */
/* loaded from: classes.dex */
public class FragmentC0633p extends Fragment {

    /* renamed from: a */
    private AbstractC0634a f3341a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.lifecycle.p$a */
    /* loaded from: classes.dex */
    public interface AbstractC0634a {
        /* renamed from: b */
        void m24963b();

        /* renamed from: c */
        void m24962c();

        void onResume();
    }

    /* renamed from: androidx.lifecycle.p$b */
    /* loaded from: classes.dex */
    static class C0635b implements Application.ActivityLifecycleCallbacks {
        C0635b() {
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
            FragmentC0633p.m24969a(activity, AbstractC0618e.EnumC0619a.ON_CREATE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            FragmentC0633p.m24969a(activity, AbstractC0618e.EnumC0619a.ON_RESUME);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            FragmentC0633p.m24969a(activity, AbstractC0618e.EnumC0619a.ON_START);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreDestroyed(Activity activity) {
            FragmentC0633p.m24969a(activity, AbstractC0618e.EnumC0619a.ON_DESTROY);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPrePaused(Activity activity) {
            FragmentC0633p.m24969a(activity, AbstractC0618e.EnumC0619a.ON_PAUSE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStopped(Activity activity) {
            FragmentC0633p.m24969a(activity, AbstractC0618e.EnumC0619a.ON_STOP);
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
    static void m24969a(Activity activity, AbstractC0618e.EnumC0619a enumC0619a) {
        if (activity instanceof AbstractC0627j) {
            ((AbstractC0627j) activity).getLifecycle().m24989i(enumC0619a);
        } else if (!(activity instanceof AbstractC0623h)) {
        } else {
            AbstractC0618e lifecycle = ((AbstractC0623h) activity).getLifecycle();
            if (!(lifecycle instanceof C0624i)) {
                return;
            }
            ((C0624i) lifecycle).m24989i(enumC0619a);
        }
    }

    /* renamed from: b */
    private void m24968b(AbstractC0618e.EnumC0619a enumC0619a) {
        if (Build.VERSION.SDK_INT < 29) {
            m24969a(getActivity(), enumC0619a);
        }
    }

    /* renamed from: c */
    private void m24967c(AbstractC0634a abstractC0634a) {
        if (abstractC0634a != null) {
            abstractC0634a.m24962c();
        }
    }

    /* renamed from: d */
    private void m24966d(AbstractC0634a abstractC0634a) {
        if (abstractC0634a != null) {
            abstractC0634a.onResume();
        }
    }

    /* renamed from: e */
    private void m24965e(AbstractC0634a abstractC0634a) {
        if (abstractC0634a != null) {
            abstractC0634a.m24963b();
        }
    }

    /* renamed from: f */
    public static void m24964f(Activity activity) {
        if (Build.VERSION.SDK_INT >= 29) {
            activity.registerActivityLifecycleCallbacks(new C0635b());
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new FragmentC0633p(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        m24967c(this.f3341a);
        m24968b(AbstractC0618e.EnumC0619a.ON_CREATE);
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        m24968b(AbstractC0618e.EnumC0619a.ON_DESTROY);
        this.f3341a = null;
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        m24968b(AbstractC0618e.EnumC0619a.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        m24966d(this.f3341a);
        m24968b(AbstractC0618e.EnumC0619a.ON_RESUME);
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        m24965e(this.f3341a);
        m24968b(AbstractC0618e.EnumC0619a.ON_START);
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        m24968b(AbstractC0618e.EnumC0619a.ON_STOP);
    }
}
