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
    private static final String f6969a = "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag";

    /* renamed from: b */
    private AbstractC0805a f6970b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.lifecycle.ReportFragment$a */
    /* loaded from: classes.dex */
    public interface AbstractC0805a {
        /* renamed from: a */
        void m37178a();

        /* renamed from: b */
        void m37177b();

        /* renamed from: c */
        void m37176c();
    }

    /* renamed from: a */
    public static void m37185a(Activity activity) {
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag(f6969a) == null) {
            fragmentManager.beginTransaction().add(new ReportFragment(), f6969a).commit();
            fragmentManager.executePendingTransactions();
        }
    }

    /* renamed from: b */
    static ReportFragment m37182b(Activity activity) {
        return (ReportFragment) activity.getFragmentManager().findFragmentByTag(f6969a);
    }

    /* renamed from: b */
    private void m37181b(AbstractC0805a aVar) {
        if (aVar != null) {
            aVar.m37178a();
        }
    }

    /* renamed from: c */
    private void m37180c(AbstractC0805a aVar) {
        if (aVar != null) {
            aVar.m37177b();
        }
    }

    /* renamed from: d */
    private void m37179d(AbstractC0805a aVar) {
        if (aVar != null) {
            aVar.m37176c();
        }
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        m37181b(this.f6970b);
        m37184a(Lifecycle.Event.ON_CREATE);
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        m37180c(this.f6970b);
        m37184a(Lifecycle.Event.ON_START);
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        m37179d(this.f6970b);
        m37184a(Lifecycle.Event.ON_RESUME);
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        m37184a(Lifecycle.Event.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        m37184a(Lifecycle.Event.ON_STOP);
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        m37184a(Lifecycle.Event.ON_DESTROY);
        this.f6970b = null;
    }

    /* renamed from: a */
    private void m37184a(Lifecycle.Event event) {
        Activity activity = getActivity();
        if (activity instanceof LifecycleRegistryOwner) {
            ((LifecycleRegistryOwner) activity).m37139a().m37158a(event);
        } else if (activity instanceof LifecycleOwner) {
            Lifecycle lifecycle = ((LifecycleOwner) activity).getLifecycle();
            if (lifecycle instanceof LifecycleRegistry) {
                ((LifecycleRegistry) lifecycle).m37158a(event);
            }
        }
    }

    /* renamed from: a */
    void m37183a(AbstractC0805a aVar) {
        this.f6970b = aVar;
    }
}
