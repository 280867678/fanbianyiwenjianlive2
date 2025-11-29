package android.arch.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.arch.lifecycle.Lifecycle;
import android.os.Bundle;
import android.support.annotation.RestrictTo;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes3.dex */
public class ReportFragment extends Fragment {

    /* renamed from: a */
    private static final String f56a = "android.arch.lifecycle.LifecycleDispatcher.report_fragment_tag";

    /* renamed from: b */
    private AbstractC0021a f57b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.arch.lifecycle.ReportFragment$a */
    /* loaded from: classes2.dex */
    public interface AbstractC0021a {
        /* renamed from: a */
        void m72548a();

        /* renamed from: b */
        void m72547b();

        /* renamed from: c */
        void m72546c();
    }

    /* renamed from: a */
    public static void m72555a(Activity activity) {
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag(f56a) == null) {
            fragmentManager.beginTransaction().add(new ReportFragment(), f56a).commit();
            fragmentManager.executePendingTransactions();
        }
    }

    /* renamed from: b */
    static ReportFragment m72552b(Activity activity) {
        return (ReportFragment) activity.getFragmentManager().findFragmentByTag(f56a);
    }

    /* renamed from: b */
    private void m72551b(AbstractC0021a aVar) {
        if (aVar != null) {
            aVar.m72548a();
        }
    }

    /* renamed from: c */
    private void m72550c(AbstractC0021a aVar) {
        if (aVar != null) {
            aVar.m72547b();
        }
    }

    /* renamed from: d */
    private void m72549d(AbstractC0021a aVar) {
        if (aVar != null) {
            aVar.m72546c();
        }
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        m72551b(this.f57b);
        m72554a(Lifecycle.Event.ON_CREATE);
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        m72550c(this.f57b);
        m72554a(Lifecycle.Event.ON_START);
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        m72549d(this.f57b);
        m72554a(Lifecycle.Event.ON_RESUME);
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        m72554a(Lifecycle.Event.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        m72554a(Lifecycle.Event.ON_STOP);
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        m72554a(Lifecycle.Event.ON_DESTROY);
        this.f57b = null;
    }

    /* renamed from: a */
    private void m72554a(Lifecycle.Event event) {
        Activity activity = getActivity();
        if (activity instanceof AbstractC0038g) {
            ((AbstractC0038g) activity).m72509a().m72527a(event);
        } else if (activity instanceof AbstractC0034e) {
            Lifecycle lifecycle = ((AbstractC0034e) activity).getLifecycle();
            if (lifecycle instanceof C0035f) {
                ((C0035f) lifecycle).m72527a(event);
            }
        }
    }

    /* renamed from: a */
    void m72553a(AbstractC0021a aVar) {
        this.f57b = aVar;
    }
}
