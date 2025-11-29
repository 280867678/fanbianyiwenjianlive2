package com;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Bundle;

/* compiled from: ۢۢۢۖۢۖۖۖۢۖۢۖۖۢۢۖۖۢۖۢۢۖۖۢۢۢۖۖۢۢ */
/* renamed from: com.hM */
/* loaded from: classes6.dex */
public class FragmentC7561hM extends Fragment {

    /* renamed from: a */
    public AbstractC7560hL f25291a;

    /* renamed from: a */
    public static void m44564a(Activity activity) {
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new FragmentC7561hM(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }

    /* renamed from: a */
    public final void m44563a(EnumC4314ct ctVar) {
        Activity activity = getActivity();
        if (activity instanceof AbstractC4556eJ) {
            ((AbstractC4556eJ) activity).mo34203a().m55374a(ctVar);
        } else if (activity instanceof AbstractC4529dj) {
            AbstractC4316cv a = ((AbstractC4529dj) activity).mo34203a();
            if (a instanceof C4587ee) {
                ((C4587ee) a).m55374a(ctVar);
            }
        }
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        AbstractC7560hL hLVar = this.f25291a;
        if (hLVar != null) {
            hLVar.m44566b();
        }
        m44563a(EnumC4314ct.ON_CREATE);
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        m44563a(EnumC4314ct.ON_DESTROY);
        this.f25291a = null;
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        m44563a(EnumC4314ct.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        AbstractC7560hL hLVar = this.f25291a;
        if (hLVar != null) {
            hLVar.m44565c();
        }
        m44563a(EnumC4314ct.ON_RESUME);
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        AbstractC7560hL hLVar = this.f25291a;
        if (hLVar != null) {
            hLVar.m44567a();
        }
        m44563a(EnumC4314ct.ON_START);
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        m44563a(EnumC4314ct.ON_STOP);
    }
}
