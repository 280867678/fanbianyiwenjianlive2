package com.google.android.exoplayer2.util;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import androidx.appcompat.widget.ActivityChooserModel;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.permissionx.guolindev.request.InvisibleFragment;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* renamed from: com.google.android.exoplayer2.util.cq */
/* loaded from: classes3.dex */
public final class C1295cq {
    public boolean OooO;
    public FragmentActivity OooO00o;
    public Fragment OooO0O0;
    public Dialog OooO0o;
    public Set<String> OooO0oO;
    public Set<String> OooO0oo;
    public boolean OooOO0;
    public AbstractC1471hp OooOOo;
    public AbstractC1577kp OooOOo0;
    public AbstractC1506ip OooOOoo;
    public AbstractC1542jp OooOo00;
    public int OooO0OO = -1;
    public int OooO0Oo = -1;
    public int OooO0o0 = -1;
    public Set<String> OooOO0O = new LinkedHashSet();
    public Set<String> OooOO0o = new LinkedHashSet();
    public Set<String> OooOOO0 = new LinkedHashSet();
    public Set<String> OooOOO = new LinkedHashSet();
    public Set<String> OooOOOO = new LinkedHashSet();
    public Set<String> OooOOOo = new LinkedHashSet();

    public C1295cq(FragmentActivity fragmentActivity, Fragment fragment, Set<String> set, Set<String> set2) {
        C1907tw.OooO0o0(set, "normalPermissions");
        C1907tw.OooO0o0(set2, "specialPermissions");
        if (fragmentActivity != null) {
            OooOOo(fragmentActivity);
        }
        if (fragmentActivity == null && fragment != null) {
            FragmentActivity requireActivity = fragment.requireActivity();
            C1907tw.OooO0Oo(requireActivity, "fragment.requireActivity()");
            OooOOo(requireActivity);
        }
        this.OooO0O0 = fragment;
        this.OooO0oO = set;
        this.OooO0oo = set2;
    }

    public static final void OooOoO(AbstractDialogC1684np npVar, boolean z, AbstractC2119zp zpVar, List list, C1295cq cqVar, View view) {
        C1907tw.OooO0o0(npVar, "$dialog");
        C1907tw.OooO0o0(zpVar, "$chainTask");
        C1907tw.OooO0o0(list, "$permissions");
        C1907tw.OooO0o0(cqVar, "this$0");
        npVar.dismiss();
        if (z) {
            zpVar.OooO0O0(list);
        } else {
            cqVar.OooO0O0(list);
        }
    }

    public static final void OooOoOO(AbstractDialogC1684np npVar, AbstractC2119zp zpVar, View view) {
        C1907tw.OooO0o0(npVar, "$dialog");
        C1907tw.OooO0o0(zpVar, "$chainTask");
        npVar.dismiss();
        zpVar.OooO0OO();
    }

    public static final void OooOoo0(C1295cq cqVar, DialogInterface dialogInterface) {
        C1907tw.OooO0o0(cqVar, "this$0");
        cqVar.OooO0o = null;
    }

    public final void OooO() {
        Fragment findFragmentByTag = OooO0Oo().findFragmentByTag("InvisibleFragment");
        if (findFragmentByTag != null) {
            OooO0Oo().beginTransaction().remove(findFragmentByTag).commitAllowingStateLoss();
        }
    }

    public final C1295cq OooO00o() {
        this.OooO = true;
        return this;
    }

    public final void OooO0O0(List<String> list) {
        this.OooOOOo.clear();
        this.OooOOOo.addAll(list);
        OooO0o0().OooO0o0();
    }

    public final FragmentActivity OooO0OO() {
        FragmentActivity fragmentActivity = this.OooO00o;
        if (fragmentActivity != null) {
            return fragmentActivity;
        }
        C1907tw.OooOo00(ActivityChooserModel.ATTRIBUTE_ACTIVITY);
        throw null;
    }

    public final FragmentManager OooO0Oo() {
        Fragment fragment = this.OooO0O0;
        FragmentManager childFragmentManager = fragment == null ? null : fragment.getChildFragmentManager();
        if (childFragmentManager != null) {
            return childFragmentManager;
        }
        FragmentManager supportFragmentManager = OooO0OO().getSupportFragmentManager();
        C1907tw.OooO0Oo(supportFragmentManager, "activity.supportFragmentManager");
        return supportFragmentManager;
    }

    public final int OooO0o() {
        return OooO0OO().getApplicationInfo().targetSdkVersion;
    }

    public final InvisibleFragment OooO0o0() {
        Fragment findFragmentByTag = OooO0Oo().findFragmentByTag("InvisibleFragment");
        if (findFragmentByTag != null) {
            return (InvisibleFragment) findFragmentByTag;
        }
        InvisibleFragment invisibleFragment = new InvisibleFragment();
        OooO0Oo().beginTransaction().add(invisibleFragment, "InvisibleFragment").commitNowAllowingStateLoss();
        return invisibleFragment;
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    public final void OooO0oO() {
        this.OooO0o0 = OooO0OO().getRequestedOrientation();
        int i = OooO0OO().getResources().getConfiguration().orientation;
        if (i == 1) {
            OooO0OO().setRequestedOrientation(7);
        } else if (i == 2) {
            OooO0OO().setRequestedOrientation(6);
        }
    }

    public final C1295cq OooO0oo(AbstractC1471hp hpVar) {
        this.OooOOo = hpVar;
        return this;
    }

    public final void OooOO0(AbstractC1577kp kpVar) {
        this.OooOOo0 = kpVar;
        OooO0oO();
        C1368eq eqVar = new C1368eq();
        eqVar.OooO00o(new C1472hq(this));
        eqVar.OooO00o(new C1331dq(this));
        eqVar.OooO00o(new C1507iq(this));
        eqVar.OooO00o(new C1543jq(this));
        eqVar.OooO00o(new C1438gq(this));
        eqVar.OooO00o(new C1403fq(this));
        eqVar.OooO0O0();
    }

    public final void OooOO0O(AbstractC2119zp zpVar) {
        C1907tw.OooO0o0(zpVar, "chainTask");
        OooO0o0().OooOOO0(this, zpVar);
    }

    public final void OooOO0o(AbstractC2119zp zpVar) {
        C1907tw.OooO0o0(zpVar, "chainTask");
        OooO0o0().OooOOOo(this, zpVar);
    }

    public final void OooOOO(Set<String> set, AbstractC2119zp zpVar) {
        C1907tw.OooO0o0(set, "permissions");
        C1907tw.OooO0o0(zpVar, "chainTask");
        OooO0o0().OooOo00(this, set, zpVar);
    }

    public final void OooOOO0(AbstractC2119zp zpVar) {
        C1907tw.OooO0o0(zpVar, "chainTask");
        OooO0o0().OooOOo(this, zpVar);
    }

    public final void OooOOOO(AbstractC2119zp zpVar) {
        C1907tw.OooO0o0(zpVar, "chainTask");
        OooO0o0().OooOo0O(this, zpVar);
    }

    public final void OooOOOo(AbstractC2119zp zpVar) {
        C1907tw.OooO0o0(zpVar, "chainTask");
        OooO0o0().OooOo(this, zpVar);
    }

    public final void OooOOo(FragmentActivity fragmentActivity) {
        C1907tw.OooO0o0(fragmentActivity, "<set-?>");
        this.OooO00o = fragmentActivity;
    }

    public final void OooOOo0() {
        OooO0OO().setRequestedOrientation(this.OooO0o0);
    }

    public final boolean OooOOoo() {
        return this.OooO0oo.contains("android.permission.ACCESS_BACKGROUND_LOCATION");
    }

    public final void OooOo(final AbstractC2119zp zpVar, final boolean z, final AbstractDialogC1684np npVar) {
        C1907tw.OooO0o0(zpVar, "chainTask");
        C1907tw.OooO0o0(npVar, "dialog");
        this.OooOO0 = true;
        final List<String> OooO0O0 = npVar.OooO0O0();
        C1907tw.OooO0Oo(OooO0O0, "dialog.permissionsToRequest");
        if (OooO0O0.isEmpty()) {
            zpVar.OooO0OO();
            return;
        }
        this.OooO0o = npVar;
        npVar.show();
        if ((npVar instanceof DialogC1612lp) && ((DialogC1612lp) npVar).OooO0o()) {
            npVar.dismiss();
            zpVar.OooO0OO();
        }
        View OooO0OO = npVar.OooO0OO();
        C1907tw.OooO0Oo(OooO0OO, "dialog.positiveButton");
        View OooO00o = npVar.OooO00o();
        npVar.setCancelable(false);
        npVar.setCanceledOnTouchOutside(false);
        OooO0OO.setClickable(true);
        OooO0OO.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.util.tp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C1295cq.OooOoO(AbstractDialogC1684np.this, z, zpVar, OooO0O0, this, view);
            }
        });
        if (OooO00o != null) {
            OooO00o.setClickable(true);
            OooO00o.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.util.rp
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C1295cq.OooOoOO(AbstractDialogC1684np.this, zpVar, view);
                }
            });
        }
        Dialog dialog = this.OooO0o;
        if (dialog != null) {
            dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.google.android.exoplayer2.util.pp
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    C1295cq.OooOoo0(C1295cq.this, dialogInterface);
                }
            });
        }
    }

    public final boolean OooOo0() {
        return this.OooO0oo.contains("android.permission.MANAGE_EXTERNAL_STORAGE");
    }

    public final boolean OooOo00() {
        return this.OooO0oo.contains("android.permission.REQUEST_INSTALL_PACKAGES");
    }

    public final boolean OooOo0O() {
        return this.OooO0oo.contains("android.permission.SYSTEM_ALERT_WINDOW");
    }

    public final boolean OooOo0o() {
        return this.OooO0oo.contains("android.permission.WRITE_SETTINGS");
    }

    public final void OooOoO0(AbstractC2119zp zpVar, boolean z, List<String> list, String str, String str2, String str3) {
        C1907tw.OooO0o0(zpVar, "chainTask");
        C1907tw.OooO0o0(list, "permissions");
        C1907tw.OooO0o0(str, "message");
        C1907tw.OooO0o0(str2, "positiveText");
        OooOo(zpVar, z, new DialogC1612lp(OooO0OO(), list, str, str2, str3, this.OooO0OO, this.OooO0Oo));
    }
}
