package com.gyf.immersionbar;

import android.app.Activity;
import android.app.Dialog;
import android.content.res.Configuration;
import android.support.p019v4.app.Fragment;

/* loaded from: classes4.dex */
public final class SupportRequestManagerFragment extends Fragment {

    /* renamed from: a */
    private C7536j f25101a;

    /* renamed from: a */
    public C7532h m44866a(Object obj) {
        if (this.f25101a == null) {
            this.f25101a = new C7536j(obj);
        }
        return this.f25101a.m44650a();
    }

    /* renamed from: a */
    public C7532h m44867a(Activity activity, Dialog dialog) {
        if (this.f25101a == null) {
            this.f25101a = new C7536j(activity, dialog);
        }
        return this.f25101a.m44650a();
    }

    @Override // android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        C7536j jVar = this.f25101a;
        if (jVar != null) {
            jVar.m44648b();
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C7536j jVar = this.f25101a;
        if (jVar != null) {
            jVar.m44647c();
        }
    }

    @Override // android.support.p019v4.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C7536j jVar = this.f25101a;
        if (jVar != null) {
            jVar.m44649a(configuration);
        }
    }
}
