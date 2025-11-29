package cd;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.arch.lifecycle.Lifecycle;
import android.os.Bundle;
import android.support.annotation.RestrictTo;
import rxc.internal.operators.CryptoBox;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̗̗̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class FragmentC22850 extends Fragment {

    /* renamed from: ̗̗̙̖  reason: not valid java name and contains not printable characters */
    private static final String f69317 = "android.arch.lifecycle.LifecycleDispatcher.report_fragment_tag";

    /* renamed from: ̗̗̗̙  reason: not valid java name and contains not printable characters */
    private AbstractC22837 f69318;

    /* renamed from: ̗ */
    public static void m68937(Activity activity) {
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag(CryptoBox.decrypt("F955D6CD6E76262ABEC0401043274C59902C9D6E1E5FEC437810D9DB6A5205C2522A1680780B61577AA72164FEC669C12C9ECC6826808B39537D6E0872E89653")) == null) {
            fragmentManager.beginTransaction().add(new FragmentC22850(), CryptoBox.decrypt("F955D6CD6E76262ABEC0401043274C59902C9D6E1E5FEC437810D9DB6A5205C2522A1680780B61577AA72164FEC669C12C9ECC6826808B39537D6E0872E89653")).commit();
            fragmentManager.executePendingTransactions();
        }
    }

    /* renamed from: ̖ */
    static FragmentC22850 m68939(Activity activity) {
        return (FragmentC22850) activity.getFragmentManager().findFragmentByTag(CryptoBox.decrypt("F955D6CD6E76262ABEC0401043274C59902C9D6E1E5FEC437810D9DB6A5205C2522A1680780B61577AA72164FEC669C12C9ECC6826808B39537D6E0872E89653"));
    }

    /* renamed from: ̗ */
    private void m68936(AbstractC22837 r1) {
        if (r1 != null) {
            r1.onCreate();
        }
    }

    /* renamed from: ̖ */
    private void m68938(AbstractC22837 r1) {
        if (r1 != null) {
            r1.onStart();
        }
    }

    /* renamed from: ̗̙ */
    private void m68933(AbstractC22837 r1) {
        if (r1 != null) {
            r1.onResume();
        }
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        m68936(this.f69318);
        m68934(Lifecycle.Event.ON_CREATE);
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        m68938(this.f69318);
        m68934(Lifecycle.Event.ON_START);
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        m68933(this.f69318);
        m68934(Lifecycle.Event.ON_RESUME);
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        m68934(Lifecycle.Event.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        m68934(Lifecycle.Event.ON_STOP);
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        m68934(Lifecycle.Event.ON_DESTROY);
        this.f69318 = null;
    }

    /* renamed from: ̗̙ */
    private void m68934(Lifecycle.Event event) {
        Activity activity = getActivity();
        if (activity instanceof AbstractC22664) {
            ((AbstractC22664) activity).m73000().m68651(event);
        } else if (activity instanceof AbstractC23050) {
            Lifecycle lifecycle = ((AbstractC23050) activity).getLifecycle();
            if (lifecycle instanceof C23049) {
                ((C23049) lifecycle).m68651(event);
            }
        }
    }

    /* renamed from: ̗̗ */
    void m68935(AbstractC22837 r1) {
        this.f69318 = r1;
    }
}
