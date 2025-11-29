package com.gyf.immersionbar;

import android.app.Activity;
import android.app.Dialog;
import android.app.Fragment;
import android.content.res.Configuration;

/* loaded from: classes4.dex */
public final class RequestManagerFragment extends Fragment {

    /* renamed from: a */
    private C7536j f25100a;

    /* renamed from: a */
    public C7532h m44868a(Object obj) {
        if (this.f25100a == null) {
            this.f25100a = new C7536j(obj);
        }
        return this.f25100a.m44650a();
    }

    /* renamed from: a */
    public C7532h m44869a(Activity activity, Dialog dialog) {
        if (this.f25100a == null) {
            this.f25100a = new C7536j(activity, dialog);
        }
        return this.f25100a.m44650a();
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        C7536j jVar = this.f25100a;
        if (jVar != null) {
            jVar.m44648b();
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C7536j jVar = this.f25100a;
        if (jVar != null) {
            jVar.m44647c();
        }
    }

    @Override // android.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C7536j jVar = this.f25100a;
        if (jVar != null) {
            jVar.m44649a(configuration);
        }
    }
}
