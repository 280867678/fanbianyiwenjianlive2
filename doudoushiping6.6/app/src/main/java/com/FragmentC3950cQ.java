package com;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.util.Log;
import arm.de;
import com.alipay.sdk.util.C2794j;
import java.util.HashSet;
import java.util.Set;

/* compiled from: ۖۢۢۢۖۢۢۖۢۢۖۢۢۢۢۖۖۖۢۢۢۢۖۢۖۖۖۖۖۖ */
@Deprecated
/* renamed from: com.cQ */
/* loaded from: classes6.dex */
public class FragmentC3950cQ extends Fragment {

    /* renamed from: a */
    public final C8578oL f11625a;

    /* renamed from: b */
    public final AbstractC3948cO f11626b = new C3949cP(this);

    /* renamed from: c */
    public final Set<de> f11627c = new HashSet();

    /* renamed from: d */
    public ComponentCallbacks2C11272po f11628d;

    /* renamed from: e */
    public FragmentC3950cQ f11629e;

    /* renamed from: f */
    public Fragment f11630f;

    public FragmentC3950cQ() {
        C8578oL oLVar = new C8578oL();
        this.f11625a = oLVar;
    }

    /* renamed from: a */
    public final void m57218a(Activity activity) {
        m57219a();
        C4369dI dIVar = ComponentCallbacks2C7966jp.m43692a((Context) activity).f26031f;
        if (dIVar != null) {
            FragmentC3950cQ a = dIVar.m56000a(activity.getFragmentManager(), (Fragment) null, C4369dI.m55995d(activity));
            this.f11629e = a;
            if (!equals(a)) {
                this.f11629e.f11627c.add(this);
                return;
            }
            return;
        }
        throw null;
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            m57218a(activity);
        } catch (IllegalStateException unused) {
            Log.isLoggable("RMFragment", 5);
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f11625a.m42110a();
        m57219a();
    }

    @Override // android.app.Fragment
    public void onDetach() {
        super.onDetach();
        m57219a();
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.f11625a.m42109b();
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.f11625a.m42108c();
    }

    @Override // android.app.Fragment
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("{parent=");
        Fragment parentFragment = getParentFragment();
        if (parentFragment == null) {
            parentFragment = this.f11630f;
        }
        sb.append(parentFragment);
        sb.append(C2794j.f5766d);
        return sb.toString();
    }

    /* renamed from: a */
    public final void m57219a() {
        FragmentC3950cQ cQVar = this.f11629e;
        if (cQVar != null) {
            cQVar.f11627c.remove(this);
            this.f11629e = null;
        }
    }
}
