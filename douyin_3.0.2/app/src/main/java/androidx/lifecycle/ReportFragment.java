package androidx.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Bundle;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.Lifecycle;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class ReportFragment extends Fragment {

    /* renamed from: a */
    private static final String f5514a = "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag";

    /* renamed from: b */
    private AbstractC0670a f5515b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.lifecycle.ReportFragment$a */
    /* loaded from: classes.dex */
    public interface AbstractC0670a {
        /* renamed from: a */
        void mo33434a();

        /* renamed from: b */
        void mo33433b();

        /* renamed from: c */
        void mo33432c();
    }

    /* renamed from: a */
    public static void m33504a(Activity activity) {
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag(f5514a) == null) {
            fragmentManager.beginTransaction().add(new ReportFragment(), f5514a).commit();
            fragmentManager.executePendingTransactions();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static ReportFragment m33501b(Activity activity) {
        return (ReportFragment) activity.getFragmentManager().findFragmentByTag(f5514a);
    }

    /* renamed from: b */
    private void m33500b(AbstractC0670a aVar) {
        if (aVar != null) {
            aVar.mo33434a();
        }
    }

    /* renamed from: c */
    private void m33499c(AbstractC0670a aVar) {
        if (aVar != null) {
            aVar.mo33433b();
        }
    }

    /* renamed from: d */
    private void m33498d(AbstractC0670a aVar) {
        if (aVar != null) {
            aVar.mo33432c();
        }
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        m33500b(this.f5515b);
        m33503a(Lifecycle.Event.ON_CREATE);
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        m33499c(this.f5515b);
        m33503a(Lifecycle.Event.ON_START);
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        m33498d(this.f5515b);
        m33503a(Lifecycle.Event.ON_RESUME);
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        m33503a(Lifecycle.Event.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        m33503a(Lifecycle.Event.ON_STOP);
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        m33503a(Lifecycle.Event.ON_DESTROY);
        this.f5515b = null;
    }

    /* renamed from: a */
    private void m33503a(Lifecycle.Event event) {
        Activity activity = getActivity();
        if (activity instanceof LifecycleRegistryOwner) {
            ((LifecycleRegistryOwner) activity).m33458a().m33477a(event);
        } else if (activity instanceof LifecycleOwner) {
            Lifecycle lifecycle = ((LifecycleOwner) activity).getLifecycle();
            if (lifecycle instanceof LifecycleRegistry) {
                ((LifecycleRegistry) lifecycle).m33477a(event);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m33502a(AbstractC0670a aVar) {
        this.f5515b = aVar;
    }
}
