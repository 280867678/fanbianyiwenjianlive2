package com.gyf.immersionbar;

import android.app.Activity;
import android.app.Dialog;
import android.content.res.Configuration;
import android.os.Build;
import android.support.p019v4.app.DialogFragment;
import android.support.p019v4.app.Fragment;

/* renamed from: com.gyf.immersionbar.j */
/* loaded from: classes4.dex */
class C7536j {

    /* renamed from: a */
    private C7532h f25234a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7536j(Object obj) {
        if (obj instanceof Activity) {
            if (this.f25234a == null) {
                this.f25234a = new C7532h((Activity) obj);
            }
        } else if (obj instanceof Fragment) {
            if (this.f25234a != null) {
                return;
            }
            if (obj instanceof DialogFragment) {
                this.f25234a = new C7532h((DialogFragment) obj);
            } else {
                this.f25234a = new C7532h((Fragment) obj);
            }
        } else if ((obj instanceof android.app.Fragment) && this.f25234a == null) {
            if (obj instanceof android.app.DialogFragment) {
                this.f25234a = new C7532h((android.app.DialogFragment) obj);
            } else {
                this.f25234a = new C7532h((android.app.Fragment) obj);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7536j(Activity activity, Dialog dialog) {
        if (this.f25234a == null) {
            this.f25234a = new C7532h(activity, dialog);
        }
    }

    /* renamed from: a */
    public C7532h m44650a() {
        return this.f25234a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m44648b() {
        if (this.f25234a != null && C7541m.m44625h() && this.f25234a.m44690i() && !this.f25234a.m44695h() && this.f25234a.m44685j().f25115F) {
            this.f25234a.m44709f();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m44647c() {
        C7532h hVar = this.f25234a;
        if (hVar != null) {
            hVar.m44701g();
            this.f25234a = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m44649a(Configuration configuration) {
        if (this.f25234a == null) {
            return;
        }
        if ((C7541m.m44625h() || Build.VERSION.SDK_INT == 19) && this.f25234a.m44690i() && !this.f25234a.m44695h() && this.f25234a.m44685j().f25114E) {
            this.f25234a.m44709f();
        }
    }
}
