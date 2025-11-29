package android.arch.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.arch.lifecycle.Lifecycle;
import android.os.Bundle;

/* loaded from: classes.dex */
public class ReportFragment extends Fragment {

    /* renamed from: a */
    private AbstractC0012a f48a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.arch.lifecycle.ReportFragment$a */
    /* loaded from: classes.dex */
    public interface AbstractC0012a {
        /* renamed from: a */
        void m26233a();

        /* renamed from: b */
        void m26232b();

        /* renamed from: c */
        void m26231c();
    }

    /* renamed from: a */
    public static void m26238a(Activity activity) {
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("android.arch.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new ReportFragment(), "android.arch.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }

    /* renamed from: a */
    private void m26237a(AbstractC0012a aVar) {
        if (aVar != null) {
            aVar.m26233a();
        }
    }

    /* renamed from: b */
    private void m26235b(AbstractC0012a aVar) {
        if (aVar != null) {
            aVar.m26232b();
        }
    }

    /* renamed from: c */
    private void m26234c(AbstractC0012a aVar) {
        if (aVar != null) {
            aVar.m26231c();
        }
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        m26237a(this.f48a);
        m26236a(Lifecycle.EnumC0015a.ON_CREATE);
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        m26235b(this.f48a);
        m26236a(Lifecycle.EnumC0015a.ON_START);
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        m26234c(this.f48a);
        m26236a(Lifecycle.EnumC0015a.ON_RESUME);
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        m26236a(Lifecycle.EnumC0015a.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        m26236a(Lifecycle.EnumC0015a.ON_STOP);
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        m26236a(Lifecycle.EnumC0015a.ON_DESTROY);
        this.f48a = null;
    }

    /* renamed from: a */
    private void m26236a(Lifecycle.EnumC0015a aVar) {
        Activity activity = getActivity();
        if (activity instanceof LifecycleRegistryOwner) {
            ((LifecycleRegistryOwner) activity).m26201a().m26218a(aVar);
        } else if (activity instanceof LifecycleOwner) {
            Lifecycle lifecycle = ((LifecycleOwner) activity).getLifecycle();
            if (lifecycle instanceof LifecycleRegistry) {
                ((LifecycleRegistry) lifecycle).m26218a(aVar);
            }
        }
    }
}
